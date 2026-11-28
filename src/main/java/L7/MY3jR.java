package L7;

import android.os.SystemClock;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class MY3jR {
    public String aXYSYCVY;
    public ArrayList dUI84;
    public ArrayList eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public String oZ7qYn;
    public final SimpleDateFormat osx7Pl0E;
    public ArrayList zDWsfFRp;

    public MY3jR(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);
        this.osx7Pl0E = simpleDateFormat;
        this.oZ7qYn = simpleDateFormat.format(new Date(System.currentTimeMillis()));
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.ivfTYNl = Thread.currentThread().getName();
        aXYSYCVY();
    }

    public final void aXYSYCVY() {
        ArrayList arrayList = this.eLbhX59K;
        if (arrayList == null) {
            this.eLbhX59K = new ArrayList();
            this.zDWsfFRp = new ArrayList();
            this.dUI84 = new ArrayList();
        } else {
            arrayList.clear();
            this.zDWsfFRp.clear();
            this.dUI84.clear();
        }
        eszJ2B0a(null);
    }

    public void eszJ2B0a(String str) {
        this.eLbhX59K.add(Long.valueOf(SystemClock.elapsedRealtime()));
        this.zDWsfFRp.add(str);
        this.dUI84.add(this.osx7Pl0E.format(new Date(System.currentTimeMillis())));
    }
}
