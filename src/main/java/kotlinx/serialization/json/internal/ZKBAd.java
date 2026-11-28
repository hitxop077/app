package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZKBAd {
    public int[] aXYSYCVY;
    public int eLbhX59K;
    public Object[] eszJ2B0a = new Object[8];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();
    }

    public ZKBAd() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.aXYSYCVY = iArr;
        this.eLbhX59K = -1;
    }

    public final void aXYSYCVY() {
        int i10 = this.eLbhX59K;
        int[] iArr = this.aXYSYCVY;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.eLbhX59K = i10 - 1;
        }
        int i11 = this.eLbhX59K;
        if (i11 != -1) {
            this.eLbhX59K = i11 - 1;
        }
    }

    public final void dUI84(int i10) {
        this.aXYSYCVY[this.eLbhX59K] = i10;
    }

    public final void eLbhX59K(Ab.XbU7b sd2) {
        Intrinsics.checkNotNullParameter(sd2, "sd");
        int i10 = this.eLbhX59K + 1;
        this.eLbhX59K = i10;
        if (i10 == this.eszJ2B0a.length) {
            ivfTYNl();
        }
        this.eszJ2B0a[i10] = sd2;
    }

    public final String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$");
        int i10 = this.eLbhX59K + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.eszJ2B0a[i11];
            if (obj instanceof Ab.XbU7b) {
                Ab.XbU7b xbU7b = (Ab.XbU7b) obj;
                if (!Intrinsics.areEqual(xbU7b.getKind(), Ab.SFMiYa.AAnYcst.eszJ2B0a)) {
                    int i12 = this.aXYSYCVY[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(xbU7b.osx7Pl0E(i12));
                    }
                } else if (this.aXYSYCVY[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.aXYSYCVY[i11]);
                    sb2.append("]");
                }
            } else if (obj != MY3jR.eszJ2B0a) {
                sb2.append("[");
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append("]");
            }
        }
        return sb2.toString();
    }

    public final void ivfTYNl() {
        int i10 = this.eLbhX59K * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.eszJ2B0a, i10);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.eszJ2B0a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.aXYSYCVY, i10);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.aXYSYCVY = iArrCopyOf;
    }

    public final void osx7Pl0E(Object obj) {
        int[] iArr = this.aXYSYCVY;
        int i10 = this.eLbhX59K;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.eLbhX59K = i11;
            if (i11 == this.eszJ2B0a.length) {
                ivfTYNl();
            }
        }
        Object[] objArr = this.eszJ2B0a;
        int i12 = this.eLbhX59K;
        objArr[i12] = obj;
        this.aXYSYCVY[i12] = -2;
    }

    public String toString() {
        return eszJ2B0a();
    }

    public final void zDWsfFRp() {
        int[] iArr = this.aXYSYCVY;
        int i10 = this.eLbhX59K;
        if (iArr[i10] == -2) {
            this.eszJ2B0a[i10] = MY3jR.eszJ2B0a;
        }
    }
}
