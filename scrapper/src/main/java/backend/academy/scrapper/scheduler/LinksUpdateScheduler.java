package backend.academy.scrapper.scheduler;

import backend.academy.scrapper.database.orm.OrmUpdateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LinksUpdateScheduler {
    private final OrmUpdateService updateService;

    @Scheduled(fixedRateString = "${scheduler.update-rate}")
    public void checkUpdates() {
        log.info("Checking updates");
        updateService.checkAllSubscriptions();
    }
}
