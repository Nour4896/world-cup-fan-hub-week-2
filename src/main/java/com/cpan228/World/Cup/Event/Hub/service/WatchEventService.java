package com.cpan228.World.Cup.Event.Hub.service;

import java.util.ArrayList;
import java.util.List;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
@Getter
public class WatchEventService {
    private List<WatchEvent> watchEvents = new ArrayList<>();
    private long watchEventId = 1;

    public void addWatchEvent(WatchEvent watchEvent) {
        watchEvent.setId(watchEventId++);
        watchEvents.add(watchEvent);
    }
}
