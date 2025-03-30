package backend.academy.scrapper.scheduler;

import backend.academy.scrapper.UpdateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LinksUpdateScheduler {
    private final UpdateService updateService;

    @Scheduled(fixedRate = 10000)
    public void checkUpdates() {
        log.info("Checking updates");
        updateService.checkAllSubscriptions();
    }
}
