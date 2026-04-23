import java.util.GregorianCalendar;

class Logbook
{
    // Data members
    private int logMonth, logYear;
    private int[] entry = new int[31];
    private GregorianCalendar logCalendar;

    // Constructor
    public Logbook(int month, int year)
    {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Mes inválido");
        }

        logMonth = month;
        logYear = year;

        logCalendar = new GregorianCalendar(year, month - 1, 1);
    }

    // Store entry for day
    public void putEntry(int day, int value)
    {
        if (day >= 1 && day <= daysInMonth()) {
            entry[day - 1] = value;
        } else {
            throw new IllegalArgumentException("Día inválido");
        }
    }

    // Return entry for day
    public int getEntry(int day)
    {
        if (day >= 1 && day <= daysInMonth()) {
            return entry[day - 1];
        } else {
            throw new IllegalArgumentException("Día inválido");
        }
    }

    // Return the month
    public int month()
    {
        return logMonth;
    }

    // Return the year
    public int year()
    {
        return logYear;
    }

    // Number of days in month
    public int daysInMonth()
    {
        switch (logMonth)
        {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;

            case 4: case 6: case 9: case 11:
                return 30;

            case 2:
                if (leapYear()) return 29;
                else return 28;

            default:
                return 0; // nunca debería pasar
        }
    }

    // Leap year?
    private boolean leapYear()
    {
        return (logYear % 4 == 0 && logYear % 100 != 0) || (logYear % 400 == 0);
    }
}