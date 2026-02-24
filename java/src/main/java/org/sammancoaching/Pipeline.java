package org.sammancoaching.pipeline;

import org.sammancoaching.dependencies.Config;
import org.sammancoaching.dependencies.Emailer;
import org.sammancoaching.dependencies.Logger;
import org.sammancoaching.dependencies.Project;
import org.sammancoaching.pipeline.actions.DeployAction;
import org.sammancoaching.pipeline.actions.EmailAction;
import org.sammancoaching.pipeline.actions.TestAction;
import org.sammancoaching.pipeline.exceptions.DeployFailedException;
import org.sammancoaching.pipeline.exceptions.PipelineException;
import org.sammancoaching.pipeline.exceptions.TestFailedException;

import java.util.LinkedHashMap;
import java.util.Map;

public class Pipeline {
    private final Map<String, PipelineAction> actions = new LinkedHashMap<>();
    private final Logger log;
    private final EmailAction emailAction;

    public Pipeline(Config config, Emailer emailer, Logger log) {
        this.log = log;

        // Registra ações em ordem
        actions.put("test", new TestAction(log));
        actions.put("deploy", new DeployAction(log));
        emailAction = new EmailAction(config, emailer, log);
    }

    public void run(Project project) {
        boolean testsPassed = false;
        boolean deploySuccessful = false;

        try {
            testsPassed = actions.get("test").execute(project);
            deploySuccessful = actions.get("deploy").execute(project);
        } catch (TestFailedException e) {
            log.error(e.getMessage());
        } catch (DeployFailedException e)
            log.error(e.getMessage());
        } catch (PipelineException e) {
            log.error("Pipeline error: " + e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error: " + e.getMessage());
        } finally {
            emailAction.setContext(testsPassed, deploySuccessful);
            emailAction.execute(project);
        }
    }
}