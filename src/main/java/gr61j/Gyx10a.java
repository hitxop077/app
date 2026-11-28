package gr61j;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final Map zDWsfFRp = new LinkedHashMap();
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Gyx10a(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a = key;
        this.aXYSYCVY = value;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(Gyx10a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.metrics.performance.StateInfo");
        Gyx10a gyx10a = (Gyx10a) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gyx10a.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gyx10a.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return this.eszJ2B0a + ": " + this.aXYSYCVY;
    }
}
