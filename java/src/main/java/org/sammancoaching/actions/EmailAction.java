package org.sammancoaching.pipeline.actions;

import org.sammancoaching.dependencies.Config;
import org.sammancoaching.dependencies.Emailer;
import org.sammancoaching.dependencies.Logger;
import org.sammancoaching.dependencies.Project;
import org.sammancoaching.pipeline.PipelineAction;
import org.sammancoaching.pipeline.exceptions.EmailNotificationException;

public class EmailAction implements PipelineAction {
    private final Config config;
    private final Emailer emailer;
    private final Logger log;
    private boolean testsPassed;
    private boolean deploySuccessful;

    public EmailAction(Config config, Emailer emailer, Logger log) {
        this.config = config;
        this.emailer = emailer;
        this.log = log;
    }

    public void setContext(boolean testsPassed, boolean deploySuccessful) {
        this.testsPassed = testsPassed;
        this.deploySuccessful = deploySuccessful;
    }

    @Override
    public boolean execute(Project project) {
        if (!config.sendEmailSummary()) {
            log.info("Email disabled");
            return true;
        }

        try {
            log.info("Sending email");
            if (!testsPassed) {
                emailer.send("Tests failed");
            } else if (deploySuccessful) {
                emailer.send("Deployment completed successfully");
            } else {
                emailer.send("Deployment failed");
            }
        } catch (Exception e) {
            log.error("Error sending email: " + e.getMessage());
            throw new EmailNotificationException(e);
        }

        return true;
    }
}