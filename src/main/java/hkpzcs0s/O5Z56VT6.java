package hkpzcs0s;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class O5Z56VT6 {
    public static final vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("x", "y");

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[vl88n6.RFQ3AA8.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[vl88n6.RFQ3AA8.AAnYcst.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[vl88n6.RFQ3AA8.AAnYcst.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[vl88n6.RFQ3AA8.AAnYcst.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PointF aXYSYCVY(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        float fQLLw0g = (float) rfq3aa8.qLLw0g();
        float fQLLw0g2 = (float) rfq3aa8.qLLw0g();
        while (rfq3aa8.rjljd6i()) {
            rfq3aa8.n84TFkA9();
        }
        return new PointF(fQLLw0g * f10, fQLLw0g2 * f10);
    }

    public static float dUI84(vl88n6.RFQ3AA8 rfq3aa8) {
        vl88n6.RFQ3AA8.AAnYcst aAnYcstRJCQt16 = rfq3aa8.rJCQt16();
        int i10 = MY3jR.eszJ2B0a[aAnYcstRJCQt16.ordinal()];
        if (i10 == 1) {
            return (float) rfq3aa8.qLLw0g();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + aAnYcstRJCQt16);
        }
        rfq3aa8.ivfTYNl();
        float fQLLw0g = (float) rfq3aa8.qLLw0g();
        while (rfq3aa8.rjljd6i()) {
            rfq3aa8.n84TFkA9();
        }
        rfq3aa8.dUI84();
        return fQLLw0g;
    }

    public static PointF eLbhX59K(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        rfq3aa8.osx7Pl0E();
        float fDUI84 = 0.0f;
        float fDUI85 = 0.0f;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(eszJ2B0a);
            if (iRtsRj == 0) {
                fDUI84 = dUI84(rfq3aa8);
            } else if (iRtsRj != 1) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                fDUI85 = dUI84(rfq3aa8);
            }
        }
        rfq3aa8.oZ7qYn();
        return new PointF(fDUI84 * f10, fDUI85 * f10);
    }

    public static PointF eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        rfq3aa8.ivfTYNl();
        float fQLLw0g = (float) rfq3aa8.qLLw0g();
        float fQLLw0g2 = (float) rfq3aa8.qLLw0g();
        while (rfq3aa8.rJCQt16() != vl88n6.RFQ3AA8.AAnYcst.END_ARRAY) {
            rfq3aa8.n84TFkA9();
        }
        rfq3aa8.dUI84();
        return new PointF(fQLLw0g * f10, fQLLw0g2 * f10);
    }

    public static PointF ivfTYNl(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        int i10 = MY3jR.eszJ2B0a[rfq3aa8.rJCQt16().ordinal()];
        if (i10 == 1) {
            return aXYSYCVY(rfq3aa8, f10);
        }
        if (i10 == 2) {
            return eszJ2B0a(rfq3aa8, f10);
        }
        if (i10 == 3) {
            return eLbhX59K(rfq3aa8, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + rfq3aa8.rJCQt16());
    }

    public static List osx7Pl0E(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        ArrayList arrayList = new ArrayList();
        rfq3aa8.ivfTYNl();
        while (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.BEGIN_ARRAY) {
            rfq3aa8.ivfTYNl();
            arrayList.add(ivfTYNl(rfq3aa8, f10));
            rfq3aa8.dUI84();
        }
        rfq3aa8.dUI84();
        return arrayList;
    }

    public static int zDWsfFRp(vl88n6.RFQ3AA8 rfq3aa8) {
        rfq3aa8.ivfTYNl();
        int iQLLw0g = (int) (rfq3aa8.qLLw0g() * 255.0d);
        int iQLLw0g2 = (int) (rfq3aa8.qLLw0g() * 255.0d);
        int iQLLw0g3 = (int) (rfq3aa8.qLLw0g() * 255.0d);
        while (rfq3aa8.rjljd6i()) {
            rfq3aa8.n84TFkA9();
        }
        rfq3aa8.dUI84();
        return Color.argb(255, iQLLw0g, iQLLw0g2, iQLLw0g3);
    }
}
