package org.sammancoaching.pipeline.actions;

import org.sammancoaching.dependencies.Logger;
import org.sammancoaching.dependencies.Project;
import org.sammancoaching.pipeline.PipelineAction;
import org.sammancoaching.pipeline.exceptions.TestFailedException;

public class TestAction implements PipelineAction {
    private final Logger log;

    public TestAction(Logger log) {
        this.log = log;
    }

    @Override
    public boolean execute(Project project) {
        if (!project.hasTests()) {
            log.info("No tests");
            return true;
        }

        boolean success = "success".equals(project.runTests());
        if (success) {
            log.info("Tests passed");
            return true;
        } else {
            log.error("Tests failed");
            throw new TestFailedException();
        }
    }
}