package org.sammancoaching.pipeline.exceptions;

public class TestFailedException extends PipelineException {
    public TestFailedException() {
        super("Unit tests failed.");
    }
}