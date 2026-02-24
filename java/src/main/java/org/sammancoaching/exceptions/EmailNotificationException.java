package org.sammancoaching.pipeline.exceptions;

public class EmailNotificationException extends PipelineException {
    public EmailNotificationException(Throwable cause) {
        super("Error while sending email summary.", cause);
    }
}