package backend.academy.scrapper.client;

import backend.academy.dto.LinkUpdate;

public interface UpdateSender {
    void sendUpdate(LinkUpdate linkUpdate);
}
