package R;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk {
    public static final long aXYSYCVY = TimeUnit.HOURS.toSeconds(1);
    public static final Pattern eLbhX59K = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static VI3TfJlk zDWsfFRp;
    public final U.MY3jR eszJ2B0a;

    public VI3TfJlk(U.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static boolean dUI84(String str) {
        return eLbhX59K.matcher(str).matches();
    }

    public static VI3TfJlk eLbhX59K() {
        return zDWsfFRp(U.AAnYcst.eszJ2B0a());
    }

    public static boolean oZ7qYn(String str) {
        return str.contains(p497q7.SFMiYa.COLON);
    }

    public static VI3TfJlk zDWsfFRp(U.MY3jR mY3jR) {
        if (zDWsfFRp == null) {
            zDWsfFRp = new VI3TfJlk(mY3jR);
        }
        return zDWsfFRp;
    }

    public long aXYSYCVY() {
        return TimeUnit.MILLISECONDS.toSeconds(eszJ2B0a());
    }

    public long eszJ2B0a() {
        return this.eszJ2B0a.currentTimeMillis();
    }

    public long ivfTYNl() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean osx7Pl0E(S.LNd998w lNd998w) {
        return TextUtils.isEmpty(lNd998w.aXYSYCVY()) || lNd998w.oZ7qYn() + lNd998w.eLbhX59K() < aXYSYCVY() + aXYSYCVY;
    }
}
