package p1.project.util;

import java.time.LocalTime;

public class TimeUtils {

    public static String now() {

        return LocalTime.now().toString();

    }

}