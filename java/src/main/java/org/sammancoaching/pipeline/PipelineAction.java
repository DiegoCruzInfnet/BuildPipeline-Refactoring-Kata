package org.sammancoaching.pipeline;

import org.sammancoaching.dependencies.Project;

public interface PipelineAction {

    boolean execute(Project project);
}