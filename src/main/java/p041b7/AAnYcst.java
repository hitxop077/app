package p041b7;

import D0.LNd998w;
import com.paytm.scanosaur.camera.core.RFQ3AA8;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p134eb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements LNd998w.AAnYcst {
    public final RFQ3AA8 aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final M6.MY3jR.RFQ3AA8 eszJ2B0a;

    public AAnYcst(M6.MY3jR.RFQ3AA8 rfq3aa8, RFQ3AA8 cameraManager, MY3jR listener) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = cameraManager;
        this.eLbhX59K = listener;
    }

    public static final int ivfTYNl(AAnYcst aAnYcst, int i10, int i11) {
        M6.MY3jR.RFQ3AA8 rfq3aa8 = aAnYcst.eszJ2B0a;
        return RangesKt.coerceAtLeast(i11, rfq3aa8 != null ? (int) rfq3aa8.getValue() : 1);
    }

    @Override // D0.LNd998w.AAnYcst
    public boolean aXYSYCVY(float f10) {
        this.aXYSYCVY.akPTh9t(f10, new Function2() { // from class: b7.MY3jR
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AAnYcst.ivfTYNl(this.njNibPNp, ((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
        });
        zDWsfFRp(f10);
        return eLbhX59K(f10);
    }

    public final boolean eLbhX59K(float f10) {
        Integer numWtGiK9b = this.aXYSYCVY.wtGiK9b();
        return numWtGiK9b != null && f10 * ((float) 100) < ((float) numWtGiK9b.intValue());
    }

    public final void zDWsfFRp(float f10) {
        R6.MY3jR mY3jR = (R6.MY3jR) this.eLbhX59K.get();
        if (mY3jR != null) {
            mY3jR.ivfTYNl(f10);
        }
        Integer numWtGiK9b = this.aXYSYCVY.wtGiK9b();
        if (numWtGiK9b != null) {
            I6.RFQ3AA8.eszJ2B0a().zPJpxWz(new J6.AAnYcst.C0088AAnYcst(f10, RangesKt.rangeTo(1.0f, numWtGiK9b.intValue())));
        }
    }
}
