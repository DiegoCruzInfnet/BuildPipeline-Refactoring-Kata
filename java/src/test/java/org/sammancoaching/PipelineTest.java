package org.sammancoaching;

import org.junit.jupiter.api.Test;
import org.sammancoaching.dependencies.Config;
import org.sammancoaching.dependencies.Emailer;
import org.sammancoaching.dependencies.Project;
import org.sammancoaching.dependencies.TestStatus;
import org.sammancoaching.pipeline.Pipeline;
import org.sammancoaching.dependencies.Logger;
import org.sammancoaching.pipeline.actions.TestAction;
import org.sammancoaching.pipeline.exceptions.TestFailedException;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PipelineTest {

    @Test
    void deveExecutarComSucessoQuandoTestesPassamEDeployOk() {
        // Arrange (configuração do cenário)
        Config config = () -> true; // envia e-mail no final
        Emailer emailer = mock(Emailer.class);
        CapturingLogger logger = new CapturingLogger();

        Project project = Project.builder()
                .setTestStatus(TestStatus.PASSING_TESTS)
                .setDeploysSuccessfully(true)
                .build();

        Pipeline pipeline = new Pipeline(config, emailer, logger);

        // Act (executa o método principal)
        pipeline.run(project);

        // Assert (verifica comportamento)
        assertTrue(logger.getLoggedLines().contains("INFO: Tests passed"));
        assertTrue(logger.getLoggedLines().contains("INFO: Deployment successful"));
        verify(emailer).send("Deployment completed successfully");
    }
    @Test
    void deveFalharQuandoTestesFalhamEEnviarEmailDeFalha() {
        Config config = () -> true; // envia e-mail
        Emailer emailer = mock(Emailer.class);
        CapturingLogger logger = new CapturingLogger();

        Project project = Project.builder()
                .setTestStatus(TestStatus.FAILING_TESTS)
                .setDeploysSuccessfully(true)
                .build();

        Pipeline pipeline = new Pipeline(config, emailer, logger);
        pipeline.run(project);

        assertTrue(logger.getLoggedLines().contains("ERROR: Tests failed"));
        assertFalse(logger.getLoggedLines().contains("INFO: Deployment successful"));
        verify(emailer).send("Tests failed");
    }

    @Test
    void deveFalharNoDeployQuandoTestesPassamMasDeployFalha() {
        Config config = () -> true;
        Emailer emailer = mock(Emailer.class);
        CapturingLogger logger = new CapturingLogger();

        Project project = Project.builder()
                .setTestStatus(TestStatus.PASSING_TESTS)
                .setDeploysSuccessfully(false)
                .build();

        Pipeline pipeline = new Pipeline(config, emailer, logger);
        pipeline.run(project);

        assertTrue(logger.getLoggedLines().contains("INFO: Tests passed"));
        assertTrue(logger.getLoggedLines().contains("ERROR: Deployment failed"));
        verify(emailer).send("Deployment failed");
    }

    @Test
    void deveIgnorarEnvioDeEmailQuandoEmailDesativado() {
        Config config = () -> false; // e-mail desativado
        Emailer emailer = mock(Emailer.class);
        CapturingLogger logger = new CapturingLogger();

        Project project = Project.builder()
                .setTestStatus(TestStatus.PASSING_TESTS)
                .setDeploysSuccessfully(true)
                .build();

        Pipeline pipeline = new Pipeline(config, emailer, logger);
        pipeline.run(project);

        assertTrue(logger.getLoggedLines().contains("INFO: Email disabled"));
        verify(emailer, never()).send(any());
    }

    @Test
    void deveExecutarComSucessoQuandoNaoHaTestes() {
        Config config = () -> true; // envia e-mail
        Emailer emailer = mock(Emailer.class);
        CapturingLogger logger = new CapturingLogger();

        Project project = Project.builder()
                .setTestStatus(TestStatus.NO_TESTS)
                .setDeploysSuccessfully(true)
                .build();

        Pipeline pipeline = new Pipeline(config, emailer, logger);
        pipeline.run(project);

        assertTrue(logger.getLoggedLines().contains("INFO: No tests"));
        assertTrue(logger.getLoggedLines().contains("INFO: Deployment successful"));
        verify(emailer).send("Deployment completed successfully");
    }

    @Test
    void deveLancarExcecaoQuandoTestesFalham() {
        Logger log = mock(Logger.class);
        Project project = Project.builder()
                .setTestStatus(TestStatus.FAILING_TESTS)
                .build();

        TestAction action = new TestAction(log);

        assertThrows(TestFailedException.class, () -> action.execute(project));
        verify(log).error("Tests failed");
    }


}