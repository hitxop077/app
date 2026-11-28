package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LuF0Mbnr;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final H2DWl eLbhX59K = zDWsfFRp(LuF0Mbnr.eszJ2B0a());
    public static final H2DWl zDWsfFRp = zDWsfFRp(null);
    public final H2DWl eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final H2DWl aXYSYCVY() {
            return RFQ3AA8.zDWsfFRp;
        }

        public final H2DWl eszJ2B0a() {
            return RFQ3AA8.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(H2DWl h2DWl) {
        this.eszJ2B0a = h2DWl;
    }

    public static String dUI84(H2DWl h2DWl) {
        return "BlurredEdgeTreatment(shape=" + h2DWl + ')';
    }

    public static final /* synthetic */ RFQ3AA8 eLbhX59K(H2DWl h2DWl) {
        return new RFQ3AA8(h2DWl);
    }

    public static boolean ivfTYNl(H2DWl h2DWl, Object obj) {
        return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(h2DWl, ((RFQ3AA8) obj).oZ7qYn());
    }

    public static int osx7Pl0E(H2DWl h2DWl) {
        if (h2DWl == null) {
            return 0;
        }
        return h2DWl.hashCode();
    }

    public boolean equals(Object obj) {
        return ivfTYNl(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return osx7Pl0E(this.eszJ2B0a);
    }

    public final /* synthetic */ H2DWl oZ7qYn() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return dUI84(this.eszJ2B0a);
    }

    public static H2DWl zDWsfFRp(H2DWl h2DWl) {
        return h2DWl;
    }
}
