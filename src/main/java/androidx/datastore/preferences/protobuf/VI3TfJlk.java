package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk {
    public static volatile VI3TfJlk aXYSYCVY;
    public static final VI3TfJlk eLbhX59K = new VI3TfJlk(true);
    public final Map eszJ2B0a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final Object eszJ2B0a;

        public MY3jR(Object obj, int i10) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public int hashCode() {
            return (System.identityHashCode(this.eszJ2B0a) * 65535) + this.aXYSYCVY;
        }
    }

    public VI3TfJlk(boolean z10) {
    }

    public static VI3TfJlk aXYSYCVY() {
        VI3TfJlk vI3TfJlkEszJ2B0a;
        if (Db8eU7XV.zDWsfFRp) {
            return eLbhX59K;
        }
        VI3TfJlk vI3TfJlk = aXYSYCVY;
        if (vI3TfJlk != null) {
            return vI3TfJlk;
        }
        synchronized (VI3TfJlk.class) {
            try {
                vI3TfJlkEszJ2B0a = aXYSYCVY;
                if (vI3TfJlkEszJ2B0a == null) {
                    vI3TfJlkEszJ2B0a = U080F.eszJ2B0a();
                    aXYSYCVY = vI3TfJlkEszJ2B0a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vI3TfJlkEszJ2B0a;
    }

    public H8UuVVi.RFQ3AA8 eszJ2B0a(BgOcqi bgOcqi, int i10) {
        android.support.v4.media.MY3jR.eszJ2B0a(this.eszJ2B0a.get(new MY3jR(bgOcqi, i10)));
        return null;
    }
}
