package com.example.bfh;

import com.example.bfh.dto.WebhookResponse;
import com.example.bfh.model.FinalQueryRecord;
import com.example.bfh.repo.FinalQueryRecordRepository;
import com.example.bfh.service.SolverService;
import com.example.bfh.service.WebhookClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    private final WebhookClient webhookClient;
    private final SolverService solverService;
    private final FinalQueryRecordRepository repo;
    private final AppProperties props;

    public StartupRunner(WebhookClient webhookClient, SolverService solverService,
                         FinalQueryRecordRepository repo, AppProperties props) {
        this.webhookClient = webhookClient;
        this.solverService = solverService;
        this.repo = repo;
        this.props = props;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 1) Generate webhook + token
        WebhookResponse response = webhookClient.generateWebhook();

        // 2) Decide question by regNo last two digits
        int qn = solverService.decideQuestionNumber();
        log.info("Determined question number: {}", qn);

        // 3) Compute final SQL query (placeholder logic; replace with real answer)
        String finalQuery = solverService.computeFinalQuery(qn);
        log.info("Final query computed: {}", finalQuery);

        // 4) Store the result locally (H2)
        FinalQueryRecord rec = new FinalQueryRecord(props.getRegNo(), qn, finalQuery);
        repo.save(rec);
        log.info("Stored FinalQueryRecord with id={}", rec.getId());

        // 5) Submit to webhook URL using JWT token in Authorization header
        String targetUrl = (response.getWebhook() != null && !response.getWebhook().isBlank())
                ? response.getWebhook()
                : props.submitUrl();

        webhookClient.submitFinalQuery(targetUrl, response.getAccessToken(), finalQuery);

        log.info("Flow complete.");
    }
}
