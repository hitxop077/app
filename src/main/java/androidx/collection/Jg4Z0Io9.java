package androidx.collection;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Jg4Z0Io9 implements Cloneable {
    public /* synthetic */ Object[] gmzPK;
    public /* synthetic */ boolean njNibPNp;
    public /* synthetic */ long[] vo5p9AUA;
    public /* synthetic */ int zYD7SXW6;

    public Jg4Z0Io9() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) objClone;
        jg4Z0Io9.vo5p9AUA = (long[]) this.vo5p9AUA.clone();
        jg4Z0Io9.gmzPK = (Object[]) this.gmzPK.clone();
        return jg4Z0Io9;
    }

    public boolean eLbhX59K(long j10) {
        return ivfTYNl(j10) >= 0;
    }

    public void eszJ2B0a() {
        int i10 = this.zYD7SXW6;
        Object[] objArr = this.gmzPK;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.zYD7SXW6 = 0;
        this.njNibPNp = false;
    }

    public int ivfTYNl(long j10) {
        if (this.njNibPNp) {
            int i10 = this.zYD7SXW6;
            long[] jArr = this.vo5p9AUA;
            Object[] objArr = this.gmzPK;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != XR9Xco.eszJ2B0a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.njNibPNp = false;
            this.zYD7SXW6 = i11;
        }
        return z4fg5.MY3jR.aXYSYCVY(this.vo5p9AUA, this.zYD7SXW6, j10);
    }

    public int mTWLV() {
        if (this.njNibPNp) {
            int i10 = this.zYD7SXW6;
            long[] jArr = this.vo5p9AUA;
            Object[] objArr = this.gmzPK;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != XR9Xco.eszJ2B0a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.njNibPNp = false;
            this.zYD7SXW6 = i11;
        }
        return this.zYD7SXW6;
    }

    public long oZ7qYn(int i10) {
        if (!(i10 >= 0 && i10 < this.zYD7SXW6)) {
            z4fg5.LNd998w.eszJ2B0a("Expected index to be within 0..size()-1, but was " + i10);
        }
        if (this.njNibPNp) {
            int i11 = this.zYD7SXW6;
            long[] jArr = this.vo5p9AUA;
            Object[] objArr = this.gmzPK;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != XR9Xco.eszJ2B0a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.njNibPNp = false;
            this.zYD7SXW6 = i12;
        }
        return this.vo5p9AUA[i10];
    }

    public boolean osx7Pl0E() {
        return mTWLV() == 0;
    }

    public Object rJCQt16(int i10) {
        if (!(i10 >= 0 && i10 < this.zYD7SXW6)) {
            z4fg5.LNd998w.eszJ2B0a("Expected index to be within 0..size()-1, but was " + i10);
        }
        if (this.njNibPNp) {
            int i11 = this.zYD7SXW6;
            long[] jArr = this.vo5p9AUA;
            Object[] objArr = this.gmzPK;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != XR9Xco.eszJ2B0a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.njNibPNp = false;
            this.zYD7SXW6 = i12;
        }
        return this.gmzPK[i10];
    }

    public void rjljd6i(long j10, Object obj) {
        int iAXYSYCVY = z4fg5.MY3jR.aXYSYCVY(this.vo5p9AUA, this.zYD7SXW6, j10);
        if (iAXYSYCVY >= 0) {
            this.gmzPK[iAXYSYCVY] = obj;
            return;
        }
        int i10 = ~iAXYSYCVY;
        if (i10 < this.zYD7SXW6 && this.gmzPK[i10] == XR9Xco.eszJ2B0a) {
            this.vo5p9AUA[i10] = j10;
            this.gmzPK[i10] = obj;
            return;
        }
        if (this.njNibPNp) {
            int i11 = this.zYD7SXW6;
            long[] jArr = this.vo5p9AUA;
            if (i11 >= jArr.length) {
                Object[] objArr = this.gmzPK;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr[i13];
                    if (obj2 != XR9Xco.eszJ2B0a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj2;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.njNibPNp = false;
                this.zYD7SXW6 = i12;
                i10 = ~z4fg5.MY3jR.aXYSYCVY(this.vo5p9AUA, i12, j10);
            }
        }
        int i14 = this.zYD7SXW6;
        if (i14 >= this.vo5p9AUA.length) {
            int iOsx7Pl0E = z4fg5.MY3jR.osx7Pl0E(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.vo5p9AUA, iOsx7Pl0E);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.vo5p9AUA = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.gmzPK, iOsx7Pl0E);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.gmzPK = objArrCopyOf;
        }
        int i15 = this.zYD7SXW6;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.vo5p9AUA;
            int i16 = i10 + 1;
            ArraysKt.copyInto(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.gmzPK;
            ArraysKt.copyInto(objArr2, objArr2, i16, i10, this.zYD7SXW6);
        }
        this.vo5p9AUA[i10] = j10;
        this.gmzPK[i10] = obj;
        this.zYD7SXW6++;
    }

    public String toString() {
        if (mTWLV() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.zYD7SXW6 * 28);
        sb2.append('{');
        int i10 = this.zYD7SXW6;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(oZ7qYn(i11));
            sb2.append('=');
            Object objRJCQt16 = rJCQt16(i11);
            if (objRJCQt16 != sb2) {
                sb2.append(objRJCQt16);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public void uTIfLNK0(long j10) {
        int iAXYSYCVY = z4fg5.MY3jR.aXYSYCVY(this.vo5p9AUA, this.zYD7SXW6, j10);
        if (iAXYSYCVY < 0 || this.gmzPK[iAXYSYCVY] == XR9Xco.eszJ2B0a) {
            return;
        }
        this.gmzPK[iAXYSYCVY] = XR9Xco.eszJ2B0a;
        this.njNibPNp = true;
    }

    public void uYRSwDm(int i10) {
        if (this.gmzPK[i10] != XR9Xco.eszJ2B0a) {
            this.gmzPK[i10] = XR9Xco.eszJ2B0a;
            this.njNibPNp = true;
        }
    }

    public Object zDWsfFRp(long j10) {
        int iAXYSYCVY = z4fg5.MY3jR.aXYSYCVY(this.vo5p9AUA, this.zYD7SXW6, j10);
        if (iAXYSYCVY < 0 || this.gmzPK[iAXYSYCVY] == XR9Xco.eszJ2B0a) {
            return null;
        }
        return this.gmzPK[iAXYSYCVY];
    }

    public void zPJpxWz(Jg4Z0Io9 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iMTWLV = other.mTWLV();
        for (int i10 = 0; i10 < iMTWLV; i10++) {
            rjljd6i(other.oZ7qYn(i10), other.rJCQt16(i10));
        }
    }

    public Jg4Z0Io9(int i10) {
        if (i10 == 0) {
            this.vo5p9AUA = z4fg5.MY3jR.aXYSYCVY;
            this.gmzPK = z4fg5.MY3jR.eLbhX59K;
        } else {
            int iOsx7Pl0E = z4fg5.MY3jR.osx7Pl0E(i10);
            this.vo5p9AUA = new long[iOsx7Pl0E];
            this.gmzPK = new Object[iOsx7Pl0E];
        }
    }

    public /* synthetic */ Jg4Z0Io9(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
