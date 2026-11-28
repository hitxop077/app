package p400n0;

import an89d.LNd998w;
import com.google.firebase.remoteconfig.internal.AAnYcst;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;
import p369m0.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS {
    public final Executor aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final Set eszJ2B0a = new HashSet();
    public final N1vNRFSd zDWsfFRp;
    public static final Charset ivfTYNl = Charset.forName("UTF-8");
    public static final Pattern osx7Pl0E = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
    public static final Pattern dUI84 = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    public Bv3FS(Executor executor, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        this.aXYSYCVY = executor;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = n1vNRFSd2;
    }

    public static AAnYcst ivfTYNl(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd.osx7Pl0E();
    }

    public static String oZ7qYn(N1vNRFSd n1vNRFSd, String str) {
        AAnYcst aAnYcstIvfTYNl = ivfTYNl(n1vNRFSd);
        if (aAnYcstIvfTYNl == null) {
            return null;
        }
        try {
            return aAnYcstIvfTYNl.dUI84().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static Set osx7Pl0E(N1vNRFSd n1vNRFSd) {
        HashSet hashSet = new HashSet();
        AAnYcst aAnYcstIvfTYNl = ivfTYNl(n1vNRFSd);
        if (aAnYcstIvfTYNl != null) {
            Iterator<String> itKeys = aAnYcstIvfTYNl.dUI84().keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    public static void zPJpxWz(String str, String str2) {
        String.format("No value of type '%s' exists for parameter key '%s'.", str2, str);
    }

    public void aXYSYCVY(LNd998w lNd998w) {
        synchronized (this.eszJ2B0a) {
            this.eszJ2B0a.add(lNd998w);
        }
    }

    public String dUI84(String str) {
        String strOZ7qYn = oZ7qYn(this.eLbhX59K, str);
        if (strOZ7qYn != null) {
            eLbhX59K(str, ivfTYNl(this.eLbhX59K));
            return strOZ7qYn;
        }
        String strOZ7qYn2 = oZ7qYn(this.zDWsfFRp, str);
        if (strOZ7qYn2 != null) {
            return strOZ7qYn2;
        }
        zPJpxWz(str, "String");
        return "";
    }

    public final void eLbhX59K(final String str, final AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            return;
        }
        synchronized (this.eszJ2B0a) {
            try {
                for (final LNd998w lNd998w : this.eszJ2B0a) {
                    this.aXYSYCVY.execute(new Runnable() { // from class: n0.Lx1jI
                        @Override // java.lang.Runnable
                        public final void run() {
                            lNd998w.accept(str, aAnYcst);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Gyx10a rjljd6i(String str) {
        String strOZ7qYn = oZ7qYn(this.eLbhX59K, str);
        if (strOZ7qYn != null) {
            eLbhX59K(str, ivfTYNl(this.eLbhX59K));
            return new Gyx10a(strOZ7qYn, 2);
        }
        String strOZ7qYn2 = oZ7qYn(this.zDWsfFRp, str);
        if (strOZ7qYn2 != null) {
            return new Gyx10a(strOZ7qYn2, 1);
        }
        zPJpxWz(str, "FirebaseRemoteConfigValue");
        return new Gyx10a("", 0);
    }

    public Map zDWsfFRp() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(osx7Pl0E(this.eLbhX59K));
        hashSet.addAll(osx7Pl0E(this.zDWsfFRp));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, rjljd6i(str));
        }
        return map;
    }
}
