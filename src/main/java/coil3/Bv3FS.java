package coil3;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public static final AAnYcst aXYSYCVY = new AAnYcst(null);
    public static final Bv3FS eLbhX59K = new MY3jR().eszJ2B0a();
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final MY3jR aXYSYCVY = new MY3jR(null);
        public final Object eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public RFQ3AA8(Object obj) {
            this.eszJ2B0a = obj;
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public /* synthetic */ Bv3FS(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public final Map aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Object eLbhX59K(RFQ3AA8 rfq3aa8) {
        return this.eszJ2B0a.get(rfq3aa8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Bv3FS) && Intrinsics.areEqual(this.eszJ2B0a, ((Bv3FS) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "Extras(data=" + this.eszJ2B0a + ')';
    }

    public final MY3jR zDWsfFRp() {
        return new MY3jR(this);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Map eszJ2B0a;

        public MY3jR() {
            this.eszJ2B0a = new LinkedHashMap();
        }

        public final MY3jR aXYSYCVY(RFQ3AA8 rfq3aa8, Object obj) {
            if (obj != null) {
                this.eszJ2B0a.put(rfq3aa8, obj);
                return this;
            }
            this.eszJ2B0a.remove(rfq3aa8);
            return this;
        }

        public final Bv3FS eszJ2B0a() {
            return new Bv3FS(coil3.util.RFQ3AA8.zDWsfFRp(this.eszJ2B0a), null);
        }

        public MY3jR(Map map) {
            this.eszJ2B0a = MapsKt.toMutableMap(map);
        }

        public MY3jR(Bv3FS bv3FS) {
            this.eszJ2B0a = MapsKt.toMutableMap(bv3FS.eszJ2B0a);
        }
    }

    public Bv3FS(Map map) {
        this.eszJ2B0a = map;
    }
}
