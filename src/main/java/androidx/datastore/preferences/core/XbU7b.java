package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String eszJ2B0a;

        public MY3jR(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.eszJ2B0a = name;
        }

        public boolean equals(Object obj) {
            if (obj instanceof MY3jR) {
                return Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
            }
            return false;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return this.eszJ2B0a;
        }
    }

    public abstract Object aXYSYCVY(MY3jR mY3jR);

    public final RFQ3AA8 eLbhX59K() {
        return new RFQ3AA8(MapsKt.toMutableMap(eszJ2B0a()), false);
    }

    public abstract Map eszJ2B0a();

    public final XbU7b zDWsfFRp() {
        return new RFQ3AA8(MapsKt.toMutableMap(eszJ2B0a()), true);
    }
}
