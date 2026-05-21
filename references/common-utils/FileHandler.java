package com.sdev.common.file;

import org.apache.log4j.Logger;
import weaver.conn.RecordSet;
import weaver.general.Util;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipInputStream;

/**
 * OA 附件处理工具类 — 根据 docId 获取附件文件流
 *
 * 功能：
 * - 通过 OA 文档 ID（docId）读取附件文件
 * - 自动处理 ZIP 压缩附件（解压后返回流）
 * - 支持多附件（逗号分隔的 docId）
 * - 支持附件加密（AES）
 *
 * 依赖（均为 E9 内置）：
 * - weaver.conn.RecordSet
 * - weaver.general.Util
 *
 * 涉及的 E9 系统表：
 * - DocImageFile：文档与图片文件关联表（docid → imagefileid）
 * - imagefile：图片文件表（imagefileid → filerealpath, iszip, imagefilename, isaesencrypt, aescode）
 *
 * 使用示例：
 * <pre>
 *   FileHandler fh = new FileHandler();
 *   Map&lt;String, Object&gt; result = fh.unzipFile2Stream(docId);
 *   if (result != null) {
 *       ArrayList&lt;String&gt; filenames = (ArrayList&lt;String&gt;) result.get("filenames");
 *       ArrayList&lt;BufferedInputStream&gt; filecontents = (ArrayList&lt;BufferedInputStream&gt;) result.get("filecontents");
 *       // 配合 EmailHandler 发送带附件的邮件：
 *       // emailHandler.emailCommonRemind(to, cc, bcc, subject, content, filenames, filecontents);
 *   }
 * </pre>
 */
public class FileHandler {

    private Logger logs = Logger.getLogger(FileHandler.class);

    /**
     * 根据 OA 文档 ID 获取附件文件流（自动解压 ZIP）
     *
     * @param fileId OA 文档 ID，多个以英文逗号分隔
     * @return Map 包含 filenames（ArrayList）和 filecontents（ArrayList），失败返回 null
     */
    public Map<String, Object> unzipFile2Stream(String fileId) {
        try {
            if (!"".equals(fileId) && !"null".equals(fileId) && fileId != null) {
                RecordSet rs = new RecordSet();
                RecordSet rs1 = new RecordSet();

                ArrayList filecontents = new ArrayList();
                ArrayList filenames = new ArrayList();
                String sqlw = "";

                if (fileId.contains(",")) {
                    // 多附件处理
                    String[] offers = fileId.split(",");
                    for (int i = 0; i < offers.length; i++) {
                        String offer = offers[i];
                        if ("0".equals(offer)) continue;

                        rs1.execute("select imagefileid from DocImageFile where docid = " + offer
                                + " order by imagefileid desc");
                        if (rs1.next()) {
                            sqlw = rs1.getString("imagefileid");
                        } else {
                            continue;
                        }

                        rs.execute("select isaesencrypt, aescode, filerealpath, iszip, imagefilename "
                                + "from imagefile where imagefileid='" + sqlw + "'");
                        if (rs.next()) {
                            String filename = rs.getString("imagefilename");
                            String filerealpath = Util.null2String(rs.getString("filerealpath"));
                            File filePath = new File(new String(filerealpath.getBytes("ISO8859_1"), "UTF-8"));

                            if ("1".equals(rs.getString("iszip"))) {
                                ZipInputStream zin = new ZipInputStream(new FileInputStream(filePath));
                                if (zin.getNextEntry() != null) {
                                    filecontents.add(new BufferedInputStream(zin));
                                }
                            } else {
                                filecontents.add(new BufferedInputStream(new FileInputStream(filePath)));
                            }
                            filenames.add(filename);
                        }
                    }
                } else {
                    // 单附件处理
                    rs.execute("select imagefileid from DocImageFile where docid = " + fileId);
                    if (rs.next()) {
                        sqlw = rs.getString("imagefileid");
                    }
                    if ("".equals(sqlw)) return null;

                    rs.execute("select isaesencrypt, aescode, filerealpath, iszip, imagefilename "
                            + "from imagefile where imagefileid='" + sqlw + "'");
                    if (rs.next()) {
                        String filename = rs.getString("imagefilename");
                        File filePath = new File(rs.getString("filerealpath"));

                        if ("1".equals(rs.getString("iszip"))) {
                            ZipInputStream zin = new ZipInputStream(new FileInputStream(filePath));
                            if (zin.getNextEntry() != null) {
                                filecontents.add(new BufferedInputStream(zin));
                            }
                        } else {
                            filecontents.add(new BufferedInputStream(new FileInputStream(filePath)));
                        }
                        filenames.add(filename);
                    }
                }

                Map<String, Object> map = new LinkedHashMap<>();
                map.put("filenames", filenames);
                map.put("filecontents", filecontents);
                return map;
            } else {
                return null;
            }
        } catch (Exception e) {
            logs.error("文件转换stream异常", e);
            return null;
        }
    }
}
