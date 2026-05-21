package com.sdev.common.email;

import com.alibaba.fastjson.JSONObject;
import com.google.common.base.Joiner;
import org.apache.log4j.Logger;
import weaver.email.MailCommonUtils;
import weaver.email.externalmail.send.EmailSend;
import weaver.email.externalmail.send.entity.EmailSendEntity;
import weaver.email.externalmail.send.entity.EmailSenderEntity;
import weaver.email.service.EmailWorkRemindService;
import weaver.general.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * 邮件操作工具类 — 封装 E9 邮件发送能力
 *
 * 功能：
 * - 支持收件人、抄送人、密送人
 * - 支持附件（配合 FileHandle 使用）
 * - 自动过滤无效邮箱地址
 * - 完整的发送日志记录
 *
 * 依赖（均为 E9 内置）：
 * - weaver.email.externalmail.send.EmailSend
 * - weaver.email.externalmail.send.entity.EmailSendEntity
 * - weaver.email.externalmail.send.entity.EmailSenderEntity
 * - weaver.email.service.EmailWorkRemindService
 * - com.google.common.base.Joiner（Guava，E9 自带）
 *
 * 使用示例：
 * <pre>
 *   EmailHandler handler = new EmailHandler();
 *   boolean ok = handler.emailCommonRemind(
 *       "a@test.com,b@test.com",  // 收件人
 *       "cc@test.com",             // 抄送人（可为空串）
 *       "",                        // 密送人（可为空串）
 *       "邮件主题",
 *       "<h1>HTML内容</h1>",
 *       filenames,                 // ArrayList 附件文件名列表
 *       filecontents               // ArrayList 附件内容（InputStream）列表
 *   );
 * </pre>
 */
public class EmailHandler {
    public Logger logs = Logger.getLogger(EmailHandler.class);

    /**
     * 邮件提醒公共实现方法
     *
     * @param sendTo      收件人，多个以英文逗号分割
     * @param sendCc      抄送人，多个以英文逗号分割（可为空串）
     * @param sendBcc     密送人，多个以英文逗号分割（可为空串）
     * @param subject     邮件主题
     * @param content     邮件内容（支持 HTML）
     * @param filenames   附件名列表 ArrayList
     * @param filecontents 附件内容列表 ArrayList（InputStream / BufferedInputStream）
     * @return true=发送成功, false=发送失败
     */
    public boolean emailCommonRemind(String sendTo, String sendCc, String sendBcc,
                                     String subject, String content,
                                     ArrayList filenames, ArrayList filecontents) {
        boolean flag = true;
        EmailWorkRemindService logService = new EmailWorkRemindService();
        logService.startLog(subject, sendTo, sendCc, sendBcc, content, "", "0", "1");

        String defmailfrom = "";
        StringBuffer errorInfo = new StringBuffer();
        try {
            // 1. 获取系统发件人
            EmailSenderEntity sender = EmailSend.getEmailSenderOfSystemSet();
            defmailfrom = sender.getEmailAddress();
            if ("".equals(Util.null2String(defmailfrom))) {
                errorInfo.append("群发邮箱发件人为空，未配置。请在群发参数设置中，正确配置邮箱。\n");
                logService.setError(errorInfo.toString());
                return flag = false;
            }
            logService.updateSendFromInfo(defmailfrom);

            // 2. 格式化主题和内容
            String finalSubject = Util.formatMultiLang(Util.toHtmlMode(subject));
            String finalContent = Util.formatMultiLang(Util.toHtmlMode(content));
            String finalTo = sendTo;
            String finalCc = sendCc;
            String finalBcc = sendBcc;
            int char_set = 3;     // 编码：3=UTF-8
            String priority = "3"; // 重要性：3=普通, 2=重要, 4=紧急

            // 3. 过滤无效收件人地址
            List<String> finalAddressList = new ArrayList<String>();
            for (String address : sendTo.split(",")) {
                if (Util.isEmail(address)) {
                    finalAddressList.add(address);
                } else {
                    errorInfo.append("过滤无效邮箱：" + address + "。\n");
                }
            }
            finalTo = Joiner.on(",").join(finalAddressList.iterator());
            logService.updateFinalToInfo(1, finalTo);

            // 4. 过滤无效抄送人地址
            if (!"".equals(sendCc)) {
                List<String> finalCcAddressList = new ArrayList<String>();
                for (String address : sendCc.split(",")) {
                    if (Util.isEmail(address)) {
                        finalCcAddressList.add(address);
                    } else {
                        errorInfo.append("过滤抄送人无效邮箱：" + address + "。\n");
                    }
                }
                finalCc = Joiner.on(",").join(finalCcAddressList.iterator());
                logService.updateFinalToInfo(2, finalCc);
            }

            // 5. 过滤无效密送人地址
            if (!"".equals(sendBcc)) {
                List<String> finalBccAddressList = new ArrayList<String>();
                for (String address : sendBcc.split(",")) {
                    if (Util.isEmail(address)) {
                        finalBccAddressList.add(address);
                    } else {
                        errorInfo.append("过滤密送人无效邮箱：" + address + "。\n");
                    }
                }
                finalBcc = Joiner.on(",").join(finalBccAddressList.iterator());
                logService.updateFinalToInfo(3, finalBcc);
            }

            // 6. 校验是否有有效收件人
            if (finalTo.isEmpty()) {
                errorInfo.append("没有收件人。结束发送。\n");
                logService.setError(errorInfo.toString());
                return flag = false;
            }

            if ("".equals(finalCc)) finalCc = null;
            if ("".equals(finalBcc)) finalBcc = null;

            // 7. 构建并发送邮件
            EmailSend emailSend = new EmailSend();
            EmailSendEntity entity = emailSend.packParameterToEntity(
                sender.getEmailAddress(), finalTo, finalCc, finalBcc, finalSubject,
                char_set, finalContent, null, filenames, filecontents,
                0, null, false, priority, "0", true);
            boolean re = emailSend.sendMail(sender, entity);

            if (re) {
                logService.setSuccess(errorInfo.toString());
            } else {
                flag = false;
                errorInfo.append("发送结果返回false。可能为发件人、收件人等为null。");
                logService.setError(errorInfo.toString());
            }
        } catch (Throwable e) {
            flag = false;
            logs.error("群发提醒失败。from=" + defmailfrom + ",subject=" + Util.toHtmlMode(subject));
            logs.error(e.getMessage());
            errorInfo.append(MailCommonUtils.getStackTrace(e) + "\n");
            logService.setError(errorInfo.toString());
        }
        return flag;
    }
}
