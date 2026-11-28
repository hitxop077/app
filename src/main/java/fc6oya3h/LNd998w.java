package fc6oya3h;

import android.content.LocusId;
import android.os.Build;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public final LocusId aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static LocusId eszJ2B0a(String str) {
            return new LocusId(str);
        }
    }

    public LNd998w(String str) {
        this.eszJ2B0a = (String) HicDZW.qLLw0g(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.aXYSYCVY = MY3jR.eszJ2B0a(str);
        } else {
            this.aXYSYCVY = null;
        }
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a.length() + "_chars";
    }

    public LocusId eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LNd998w.class != obj.getClass()) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        String str = this.eszJ2B0a;
        if (str == null) {
            return lNd998w.eszJ2B0a == null;
        }
        return str.equals(lNd998w.eszJ2B0a);
    }

    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocusIdCompat[" + aXYSYCVY() + "]";
    }
}
