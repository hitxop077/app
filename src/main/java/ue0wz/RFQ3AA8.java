package ue0wz;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 extends VI3TfJlk {
    public RFQ3AA8(List list) {
        super(ivfTYNl(list));
    }

    public static List ivfTYNl(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.set(i10, zDWsfFRp((j87p84j.MY3jR) list.get(i10)));
        }
        return list;
    }

    public static float[] osx7Pl0E(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f10 = Float.NaN;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr3[i11];
            if (f11 != f10) {
                fArr3[i10] = f11;
                i10++;
                f10 = fArr3[i11];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i10);
    }

    public static j87p84j.MY3jR zDWsfFRp(j87p84j.MY3jR mY3jR) {
        gvghbx0k.LNd998w lNd998w = (gvghbx0k.LNd998w) mY3jR.aXYSYCVY;
        gvghbx0k.LNd998w lNd998w2 = (gvghbx0k.LNd998w) mY3jR.eLbhX59K;
        if (lNd998w == null || lNd998w2 == null || lNd998w.ivfTYNl().length == lNd998w2.ivfTYNl().length) {
            return mY3jR;
        }
        float[] fArrOsx7Pl0E = osx7Pl0E(lNd998w.ivfTYNl(), lNd998w2.ivfTYNl());
        return mY3jR.aXYSYCVY(lNd998w.aXYSYCVY(fArrOsx7Pl0E), lNd998w2.aXYSYCVY(fArrOsx7Pl0E));
    }

    @Override // ue0wz.VI3TfJlk, ue0wz.U080F
    public /* bridge */ /* synthetic */ List aXYSYCVY() {
        return super.aXYSYCVY();
    }

    @Override // ue0wz.VI3TfJlk, ue0wz.U080F
    public /* bridge */ /* synthetic */ boolean eLbhX59K() {
        return super.eLbhX59K();
    }

    @Override // ue0wz.U080F
    public bdf11f7.MY3jR eszJ2B0a() {
        return new bdf11f7.N1vNRFSd(this.eszJ2B0a);
    }

    @Override // ue0wz.VI3TfJlk
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
