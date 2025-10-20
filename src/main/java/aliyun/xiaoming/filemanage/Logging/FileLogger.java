package aliyun.xiaoming.filemanage.Logging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 文件操作日志记录模块（使用 @Slf4j 注解）
 */
@Slf4j
@Component
public class FileLogger {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 记录文件上传日志
     * @param fileName 文件名
     * @param userId 用户ID
     * @param status 状态（成功/失败）
     * @param message 附加信息
     */
    public void logFileUpload(String fileName, Long userId, String status, String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String logMessage = String.format("[%s] 文件上传 - 文件名: %s, 用户ID: %d, 状态: %s, 信息: %s",
                timestamp, fileName, userId, status, message);
        log.info(logMessage);
    }

    /**
     * 记录错误日志
     * @param errorMessage 错误信息
     * @param exception 异常对象
     */
    public void logError(String errorMessage, Exception exception) {
        String timestamp = LocalDateTime.now().format(formatter);
        String logMessage = String.format("[%s] 错误 - 信息: %s", timestamp, errorMessage);
        log.error(logMessage, exception);
    }
}
