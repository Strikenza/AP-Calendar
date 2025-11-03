public class APCalendar {
    private static boolean isLeapYear(int year) {
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    return true;
                }
                else return false;
            }
            else return true;
        }
        return false;
    }
    public static int numberOfLeapYears(int year1, int year2) {
        int tally = 0;
        for (int i = year1; i <= year2; i+=4) {
            if (isLeapYear(i)){
                tally++;
            }
            }
        return tally;
    }

    private static int firstDayOfYear(int year) {
        // we start in year 2000, when it started on a saturday
        int day = 6;
        int add = 0;
        if (year == 2000) return 6;
        if (year > 2000) {
            add = (numberOfLeapYears(2000, year - 1) + (year - 2000)) % 7;
            for (int i = 1; i <= add; i++) {
                day++;
                if (day == 7) day = 0;
            }
        }
        if (year < 2000) {
            add = (day - ((numberOfLeapYears(year, 1999) - (2000 - year)))) % 7 * -1;
            for (int i = 0; i <= add; i++) {
                day--;
                if (day == -1) day = 6;
            }

        }
        return day;
    }


    private static int dayOfYear(int month, int day, int year) {
        int n = day;
        if (month >= 2) n += 31;
        if (month >= 3) {
            if (APCalendar.isLeapYear(year)) {
                n += 29;
            }
            else n += 28;
         }
        if (month >= 4) n += 31;
        if (month >= 5) n += 30;
        if (month >= 6) n += 31;
        if (month >= 7) n += 30;
        if (month >= 8) n += 31;
        if (month >= 9) n += 31;
        if (month >= 10) n += 30;
        if (month >= 11) n += 31;
        if (month >= 12) n += 30;
        return n;
        }



    public static int dayOfWeek(int month, int day, int year) {
        int shift = (dayOfYear(month, day, year) % 7) - 1;
        int DayWeek = firstDayOfYear(year);
        for (int i = 1; i <= shift; i++) {
            DayWeek++;
            if (DayWeek == 7) DayWeek = 0;
        }
        return DayWeek;
    }
    }