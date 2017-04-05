package utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/***/
public final class Log {

    private static final String LOG_PATH = "log.txt";
    static final Log SINGLETON = new Log();

    private final List<String> history;
    private final Set<PrintStream> ps;

    private Log() {
        ps = new HashSet<>();
        ps.add(System.out);
        try {
            ps.add(new PrintStream(new FileOutputStream(new File(LOG_PATH))));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        history = new ArrayList<>();
    }

    /**
     * Permette di scrivere un messaggio di log in vari stream.
     * 
     * @param msg
     *            il messaggio che si vuole scrivere nei log
     */
    public void write(final String msg) {
        ps.stream().forEach(x -> x.println(getCurrentTime() + " " + msg));
    }

    /**
     * 
     * @return lo storico di tutto quello avvenuto nel gioco
     */
    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    /**
     * @return l'istanza singleton di questa classe
     */
    public static Log getSingleton() {
        return Log.SINGLETON;
    }

    private String getCurrentTime() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        return sdf.format(cal.getTime());
    }
}
