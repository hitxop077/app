package b0p387t;

import android.content.Context;
import coil3.SFMiYa;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Map aXYSYCVY;
        public final String eszJ2B0a;

        public AAnYcst(String str, Map map) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = coil3.util.RFQ3AA8.zDWsfFRp(map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final Map eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Key(key=" + this.eszJ2B0a + ", extras=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY = true;
        public boolean eLbhX59K = true;
        public Function0 eszJ2B0a;

        public static final long ivfTYNl(double d10, Context context) {
            return (long) (d10 * coil3.util.LNd998w.dUI84(context));
        }

        public static /* synthetic */ MY3jR zDWsfFRp(MY3jR mY3jR, Context context, double d10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                d10 = coil3.util.LNd998w.eszJ2B0a(context);
            }
            return mY3jR.eLbhX59K(context, d10);
        }

        public final LNd998w aXYSYCVY() {
            HicDZW mY3jR;
            JQAVH gU39Hcg = this.eLbhX59K ? new GU39Hcg() : new b0p387t.AAnYcst();
            if (this.aXYSYCVY) {
                Function0 function0 = this.eszJ2B0a;
                if (function0 == null) {
                    throw new IllegalStateException("maxSizeBytesFactory == null");
                }
                long jLongValue = ((Number) function0.invoke()).longValue();
                mY3jR = jLongValue > 0 ? new W7Cnq5(jLongValue, gU39Hcg) : new b0p387t.MY3jR(gU39Hcg);
            } else {
                mY3jR = new b0p387t.MY3jR(gU39Hcg);
            }
            return new XbU7b(mY3jR, gU39Hcg);
        }

        public final MY3jR eLbhX59K(final Context context, final double d10) {
            if (0.0d > d10 || d10 > 1.0d) {
                throw new IllegalArgumentException("percent must be in the range [0.0, 1.0].");
            }
            this.eszJ2B0a = new Function0() { // from class: b0p387t.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(LNd998w.MY3jR.ivfTYNl(d10, context));
                }
            };
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final Map aXYSYCVY;
        public final SFMiYa eszJ2B0a;

        public RFQ3AA8(SFMiYa sFMiYa, Map map) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = coil3.util.RFQ3AA8.zDWsfFRp(map);
        }

        public final SFMiYa aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
        }

        public final Map eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Value(image=" + this.eszJ2B0a + ", extras=" + this.aXYSYCVY + ')';
        }
    }

    long aXYSYCVY();

    void clear();

    RFQ3AA8 eszJ2B0a(AAnYcst aAnYcst);

    void ivfTYNl(AAnYcst aAnYcst, RFQ3AA8 rfq3aa8);

    void zDWsfFRp(long j10);
}
