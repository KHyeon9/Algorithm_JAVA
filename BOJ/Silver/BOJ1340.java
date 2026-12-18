import java.io.*;
import java.util.*;

public class BOJ1340 {
    static Map<String, Integer> monthMap = Map.ofEntries(
            Map.entry("January", 1), Map.entry("February", 2),
            Map.entry("March", 3), Map.entry("April", 4),
            Map.entry("May", 5), Map.entry("June", 6),
            Map.entry("July", 7), Map.entry("August", 8),
            Map.entry("September", 9), Map.entry("October", 10),
            Map.entry("November", 11), Map.entry("December", 12)
    );
    static int hourMin = 60;
    static int dayMin = 24 * hourMin;

    public static void main(String[] args) throws IOException {
        int[] monthDays = {
                31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31
        };

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine();
        String[] lineSplit = line.split(", ");
        String[] monthAndDay = lineSplit[0].split(" ");
        int month = monthMap.get(monthAndDay[0]) - 1;
        int day = Integer.parseInt(monthAndDay[1]) - 1;
        String[] yearAndTime = lineSplit[1].split(" ");
        int year = Integer.parseInt(yearAndTime[0]);

        int totalDays = 365;
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            totalDays = 366;
            monthDays[1] = 29;
        }

        String[] time = yearAndTime[1].split(":");
        int minute = Integer.parseInt(time[0]) * hourMin + Integer.parseInt(time[1]);
        minute += day * dayMin;
        for (int i = 0; i < month; i++) {
            minute += monthDays[i] * dayMin;
        }

        System.out.println((double) minute / (totalDays * dayMin) * 100);
    }
}