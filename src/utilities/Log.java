package utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.HashSet;
import java.util.Set;

/***/
public final class Log {

    private static final String LOG_PATH = "log.txt";
    static final Log SINGLETON = new Log();

    private final Set<PrintStream> ps;

    private Log() {
        ps = new HashSet<>();
        ps.add(System.out);
        try {
            ps.add(new PrintStream(new FileOutputStream(new File(LOG_PATH))));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Permette di scrivere un messaggio di log in vari stream.
     * @param msg il messaggio che si vuole scrivere nei log
     */
    public void write(final String msg) {
        ps.stream().forEach(x-> x.println(msg));
    }

    /**
     * @return l'istanza singleton di questa classe
     */
    public static Log getSingleton() {
        return Log.SINGLETON;
    }
}
