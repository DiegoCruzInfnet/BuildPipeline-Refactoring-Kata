package org.sammancoaching.pipeline.exceptions;

public class DeployFailedException extends PipelineException {
    public DeployFailedException() {
        super("Deployment failed.");
    }
}