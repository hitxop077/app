package p669w;

import C.W7Cnq5;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS {
    public String aXYSYCVY = null;
    public String eLbhX59K = null;
    public final W7Cnq5 eszJ2B0a;
    public static final FilenameFilter zDWsfFRp = new FilenameFilter() { // from class: w.JQAVH
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };
    public static final Comparator ivfTYNl = new Comparator() { // from class: w.Lx1jI
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };

    public Bv3FS(W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
    }

    public static String ivfTYNl(W7Cnq5 w7Cnq5, String str) {
        List listJAM6dcNA = w7Cnq5.jAM6dcNA(str, zDWsfFRp);
        if (!listJAM6dcNA.isEmpty()) {
            return ((File) Collections.min(listJAM6dcNA, ivfTYNl)).getName().substring(4);
        }
        p579t.W7Cnq5.osx7Pl0E().qLLw0g("Unable to read App Quality Sessions session id.");
        return null;
    }

    public static void zDWsfFRp(W7Cnq5 w7Cnq5, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            w7Cnq5.rJCQt16(str, "aqs." + str2).createNewFile();
        } catch (IOException e10) {
            p579t.W7Cnq5.osx7Pl0E().q1ORKN("Failed to persist App Quality Sessions session id.", e10);
        }
    }

    public synchronized void dUI84(String str) {
        if (!Objects.equals(this.aXYSYCVY, str)) {
            zDWsfFRp(this.eszJ2B0a, str, this.eLbhX59K);
            this.aXYSYCVY = str;
        }
    }

    public synchronized String eLbhX59K(String str) {
        if (Objects.equals(this.aXYSYCVY, str)) {
            return this.eLbhX59K;
        }
        return ivfTYNl(this.eszJ2B0a, str);
    }

    public synchronized void osx7Pl0E(String str) {
        if (!Objects.equals(this.eLbhX59K, str)) {
            zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY, str);
            this.eLbhX59K = str;
        }
    }
}
