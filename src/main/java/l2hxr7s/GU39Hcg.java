package l2hxr7s;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final GU39Hcg zDWsfFRp;
    public final RFQ3AA8 aXYSYCVY;
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        RFQ3AA8.AAnYcst aAnYcst = RFQ3AA8.AAnYcst.eszJ2B0a;
        zDWsfFRp = new GU39Hcg(aAnYcst, aAnYcst);
    }

    public GU39Hcg(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = rfq3aa9;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final RFQ3AA8 eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY);
    }

    public final RFQ3AA8 eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "Size(width=" + this.eszJ2B0a + ", height=" + this.aXYSYCVY + ')';
    }

    public final RFQ3AA8 zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
