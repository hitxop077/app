package androidx.compose.foundation.gestures;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn implements O5Z56VT6 {
    public final androidx.collection.QChIE25g eszJ2B0a;

    public IMpOqqn(androidx.collection.QChIE25g qChIE25g) {
        this.eszJ2B0a = qChIE25g;
    }

    @Override // androidx.compose.foundation.gestures.O5Z56VT6
    public Object aXYSYCVY(float f10) {
        androidx.collection.QChIE25g qChIE25g = this.eszJ2B0a;
        Object[] objArr = qChIE25g.aXYSYCVY;
        float[] fArr = qChIE25g.eLbhX59K;
        long[] jArr = qChIE25g.eszJ2B0a;
        int length = jArr.length - 2;
        Object obj = null;
        if (length >= 0) {
            float f11 = Float.POSITIVE_INFINITY;
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj2 = objArr[i13];
                            float fAbs = Math.abs(f10 - fArr[i13]);
                            if (fAbs <= f11) {
                                f11 = fAbs;
                                obj = obj2;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return obj;
                    }
                }
                if (i10 != length) {
                    i10++;
                }
            }
        }
        return obj;
    }

    @Override // androidx.compose.foundation.gestures.O5Z56VT6
    public boolean eLbhX59K(Object obj) {
        return this.eszJ2B0a.aXYSYCVY(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMpOqqn) {
            return Intrinsics.areEqual(this.eszJ2B0a, ((IMpOqqn) obj).eszJ2B0a);
        }
        return false;
    }

    @Override // androidx.compose.foundation.gestures.O5Z56VT6
    public Object eszJ2B0a(float f10, boolean z10) {
        androidx.collection.QChIE25g qChIE25g = this.eszJ2B0a;
        Object[] objArr = qChIE25g.aXYSYCVY;
        float[] fArr = qChIE25g.eLbhX59K;
        long[] jArr = qChIE25g.eszJ2B0a;
        int length = jArr.length - 2;
        Object obj = null;
        if (length >= 0) {
            float f11 = Float.POSITIVE_INFINITY;
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj2 = objArr[i13];
                            float f12 = fArr[i13];
                            float f13 = z10 ? f12 - f10 : f10 - f12;
                            if (f13 < 0.0f) {
                                f13 = Float.POSITIVE_INFINITY;
                            }
                            if (f13 <= f11) {
                                f11 = f13;
                                obj = obj2;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return obj;
                    }
                }
                if (i10 != length) {
                    i10++;
                }
            }
        }
        return obj;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() * 31;
    }

    @Override // androidx.compose.foundation.gestures.O5Z56VT6
    public float ivfTYNl(Object obj) {
        return this.eszJ2B0a.osx7Pl0E(obj, Float.NaN);
    }

    @Override // androidx.compose.foundation.gestures.O5Z56VT6
    public float osx7Pl0E() {
        return RFQ3AA8.mTWLV(this.eszJ2B0a);
    }

    public String toString() {
        return "MapDraggableAnchors(" + this.eszJ2B0a + ')';
    }

    @Override // androidx.compose.foundation.gestures.O5Z56VT6
    public float zDWsfFRp() {
        return RFQ3AA8.rJCQt16(this.eszJ2B0a);
    }
}
