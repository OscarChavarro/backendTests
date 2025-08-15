package co.cubestudio.api;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Slf4j
public class CustomWebSocketHandler extends TextWebSocketHandler {
    private static final int N = 10;
    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        scheduler.scheduleAtFixedRate(new Runnable() {
            int count = 1;

            @Override
            public void run() {
                try {
                    if (count <= N && session.isOpen()) {
                        session.sendMessage(new TextMessage("Async " + count));
                        count++;
                    } else {
                        session.close();
                    }
                } catch (Exception e) {
                    log.error(e.getMessage());
                    try {
                        session.close(CloseStatus.SERVER_ERROR);
                    } catch (Exception e2) {
                        log.error(e2.getMessage());
                    }
                }
            }
        }, 0, 1, TimeUnit.SECONDS);
    }
}
