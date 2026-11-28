package spfdptq;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final C2248MY3jR zDWsfFRp = new C2248MY3jR(null);
    public int aXYSYCVY;
    public float[] eLbhX59K;
    public int[] eszJ2B0a;

    /* JADX INFO: renamed from: spfdptq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2248MY3jR {
        public /* synthetic */ C2248MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY(int[] iArr) {
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i10 = iArr[0];
            int lastIndex = ArraysKt.getLastIndex(iArr);
            int i11 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    i10 *= iArr[i11];
                    if (i11 == lastIndex) {
                        break;
                    }
                    i11++;
                }
            }
            return i10;
        }

        public C2248MY3jR() {
        }
    }

    public MY3jR(int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.eszJ2B0a = shape;
        int iAXYSYCVY = zDWsfFRp.aXYSYCVY(shape);
        this.aXYSYCVY = iAXYSYCVY;
        this.eLbhX59K = new float[iAXYSYCVY];
    }

    public final int aXYSYCVY(int i10) {
        return this.eszJ2B0a[i10];
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a.length;
    }

    public final float[] eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final void zDWsfFRp(int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.eszJ2B0a = shape;
        int iAXYSYCVY = zDWsfFRp.aXYSYCVY(shape);
        float[] fArr = new float[iAXYSYCVY];
        System.arraycopy(this.eLbhX59K, 0, fArr, 0, Math.min(this.aXYSYCVY, iAXYSYCVY));
        this.eLbhX59K = fArr;
        this.aXYSYCVY = iAXYSYCVY;
    }
}
