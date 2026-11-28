package Cb;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements p739yb.AAnYcst {
    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void zPJpxWz(MY3jR mY3jR, Bb.RFQ3AA8 rfq3aa8, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        mY3jR.rjljd6i(rfq3aa8, i10, obj, z10);
    }

    public abstract Object aXYSYCVY();

    public final Object dUI84(Bb.N1vNRFSd decoder, Object obj) {
        Object objAXYSYCVY;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (obj == null || (objAXYSYCVY = q1ORKN(obj)) == null) {
            objAXYSYCVY = aXYSYCVY();
        }
        Object obj2 = objAXYSYCVY;
        int iELbhX59K = eLbhX59K(obj2);
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(getDescriptor());
        if (!rfq3aa8ELbhX59K.rjljd6i()) {
            while (true) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(getDescriptor());
                if (iC1pvtY == -1) {
                    break;
                }
                zPJpxWz(this, rfq3aa8ELbhX59K, iELbhX59K + iC1pvtY, obj2, false, 8, null);
            }
        } else {
            oZ7qYn(rfq3aa8ELbhX59K, obj2, iELbhX59K, qLLw0g(rfq3aa8ELbhX59K, obj2));
        }
        rfq3aa8ELbhX59K.aXYSYCVY(getDescriptor());
        return uTIfLNK0(obj2);
    }

    public Object deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return dUI84(decoder, null);
    }

    public abstract int eLbhX59K(Object obj);

    public abstract Iterator ivfTYNl(Object obj);

    public abstract void oZ7qYn(Bb.RFQ3AA8 rfq3aa8, Object obj, int i10, int i11);

    public abstract int osx7Pl0E(Object obj);

    public abstract Object q1ORKN(Object obj);

    public final int qLLw0g(Bb.RFQ3AA8 rfq3aa8, Object obj) {
        int iN84TFkA9 = rfq3aa8.n84TFkA9(getDescriptor());
        zDWsfFRp(obj, iN84TFkA9);
        return iN84TFkA9;
    }

    public abstract void rjljd6i(Bb.RFQ3AA8 rfq3aa8, int i10, Object obj, boolean z10);

    public abstract Object uTIfLNK0(Object obj);

    public abstract void zDWsfFRp(Object obj, int i10);

    public MY3jR() {
    }
}
