package androidx.compose.ui.node;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ItX6BnZf {
    public static final int aXYSYCVY(QLaNltKD qLaNltKD, androidx.compose.ui.layout.MY3jR mY3jR) {
        QLaNltKD qLaNltKDJAMNa31d = qLaNltKD.jAMNa31d();
        if (!(qLaNltKDJAMNa31d != null)) {
            hery3p.MY3jR.aXYSYCVY("Child of " + qLaNltKD + " cannot be null when calculating alignment line");
        }
        if (qLaNltKD.mdZSo().jAM6dcNA().containsKey(mY3jR)) {
            Integer num = (Integer) qLaNltKD.mdZSo().jAM6dcNA().get(mY3jR);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iCNOKsX = qLaNltKDJAMNa31d.cNOKsX(mY3jR);
        if (iCNOKsX == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        qLaNltKDJAMNa31d.rOicYIrx(true);
        qLaNltKD.vtWRdB6(true);
        qLaNltKD.lRish();
        qLaNltKDJAMNa31d.rOicYIrx(false);
        qLaNltKD.vtWRdB6(false);
        return iCNOKsX + (mY3jR instanceof androidx.compose.ui.layout.VI3TfJlk ? fxz8mb.SFMiYa.qLLw0g(qLaNltKDJAMNa31d.pYrsb()) : fxz8mb.SFMiYa.zPJpxWz(qLaNltKDJAMNa31d.pYrsb()));
    }
}
