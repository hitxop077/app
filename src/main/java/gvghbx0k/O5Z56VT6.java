package gvghbx0k;

import android.graphics.Paint;
import com.airbnb.lottie.QChIE25g;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class O5Z56VT6 implements gvghbx0k.RFQ3AA8 {
    public final ue0wz.AAnYcst aXYSYCVY;
    public final AAnYcst dUI84;
    public final List eLbhX59K;
    public final String eszJ2B0a;
    public final ue0wz.LNd998w ivfTYNl;
    public final RFQ3AA8 oZ7qYn;
    public final ue0wz.AAnYcst osx7Pl0E;
    public final float rjljd6i;
    public final ue0wz.MY3jR zDWsfFRp;
    public final boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i10 = MY3jR.eszJ2B0a[ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[RFQ3AA8.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[RFQ3AA8.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[RFQ3AA8.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AAnYcst.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[AAnYcst.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[AAnYcst.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[AAnYcst.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i10 = MY3jR.aXYSYCVY[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public O5Z56VT6(String str, ue0wz.AAnYcst aAnYcst, List list, ue0wz.MY3jR mY3jR, ue0wz.LNd998w lNd998w, ue0wz.AAnYcst aAnYcst2, AAnYcst aAnYcst3, RFQ3AA8 rfq3aa8, float f10, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = list;
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = lNd998w;
        this.osx7Pl0E = aAnYcst2;
        this.dUI84 = aAnYcst3;
        this.oZ7qYn = rfq3aa8;
        this.rjljd6i = f10;
        this.zPJpxWz = z10;
    }

    public AAnYcst aXYSYCVY() {
        return this.dUI84;
    }

    public float dUI84() {
        return this.rjljd6i;
    }

    public ue0wz.MY3jR eLbhX59K() {
        return this.zDWsfFRp;
    }

    @Override // gvghbx0k.RFQ3AA8
    public f3xyot.RFQ3AA8 eszJ2B0a(QChIE25g qChIE25g, com.airbnb.lottie.HicDZW hicDZW, qj7xas.AAnYcst aAnYcst) {
        return new f3xyot.AXWzg4r(qChIE25g, aAnYcst, this);
    }

    public RFQ3AA8 ivfTYNl() {
        return this.oZ7qYn;
    }

    public String oZ7qYn() {
        return this.eszJ2B0a;
    }

    public List osx7Pl0E() {
        return this.eLbhX59K;
    }

    public boolean qLLw0g() {
        return this.zPJpxWz;
    }

    public ue0wz.LNd998w rjljd6i() {
        return this.ivfTYNl;
    }

    public ue0wz.AAnYcst zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public ue0wz.AAnYcst zPJpxWz() {
        return this.osx7Pl0E;
    }
}
