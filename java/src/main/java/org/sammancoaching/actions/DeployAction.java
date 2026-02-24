package org.sammancoaching.pipeline.actions;

import org.sammancoaching.dependencies.Logger;
import org.sammancoaching.dependencies.Project;
import org.sammancoaching.pipeline.PipelineAction;
import org.sammancoaching.pipeline.exceptions.DeployFailedException;

public class DeployAction implements PipelineAction {
    private final Logger log;

    public DeployAction(Logger log) {
        this.log = log;
    }

    @Override
    public boolean execute(Project project) {
        boolean success = "success".equals(project.deploy());
        if (success) {
            log.info("Deployment successful");
            return true;
        } else {
            log.error("Deployment failed");
            throw new DeployFailedException();
        }
    }
}