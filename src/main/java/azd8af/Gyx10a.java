package azd8af;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final Gyx10a eLbhX59K = new Gyx10a(MapsKt.emptyMap());
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gyx10a eszJ2B0a(Map map) {
            return new Gyx10a(coil.util.RFQ3AA8.aXYSYCVY(map), null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Gyx10a(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Gyx10a) && Intrinsics.areEqual(this.eszJ2B0a, ((Gyx10a) obj).eszJ2B0a);
    }

    public final Map eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "Tags(tags=" + this.eszJ2B0a + ')';
    }

    public Gyx10a(Map map) {
        this.eszJ2B0a = map;
    }
}
