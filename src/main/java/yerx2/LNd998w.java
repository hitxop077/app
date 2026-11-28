package yerx2;

import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final Locale eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w eszJ2B0a() {
            return W7Cnq5.eszJ2B0a().aXYSYCVY().dUI84(0);
        }

        public MY3jR() {
        }
    }

    public LNd998w(Locale locale) {
        this.eszJ2B0a = locale;
    }

    public final Locale aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return GU39Hcg.aXYSYCVY(this.eszJ2B0a);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof LNd998w)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Intrinsics.areEqual(zDWsfFRp(), ((LNd998w) obj).zDWsfFRp());
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a.getLanguage();
    }

    public int hashCode() {
        return zDWsfFRp().hashCode();
    }

    public String toString() {
        return zDWsfFRp();
    }

    public final String zDWsfFRp() {
        return GU39Hcg.eszJ2B0a(this.eszJ2B0a);
    }

    public LNd998w(String str) {
        this(W7Cnq5.eszJ2B0a().eszJ2B0a(str));
    }
}
