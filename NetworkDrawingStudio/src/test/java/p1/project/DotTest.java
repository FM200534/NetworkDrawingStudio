package p1.project;

import org.junit.jupiter.api.Test;
import p1.project.model.Dot;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DotTest {

    @Test
    void shouldConvertToAndFromMessage() {

        Dot original =
                new Dot(
                        100,
                        200,
                        "RED",
                        50
                );

        String msg =
                original.toMessage();

        Dot restored =
                Dot.fromMessage(msg);

        assertEquals(original, restored);
    }
}