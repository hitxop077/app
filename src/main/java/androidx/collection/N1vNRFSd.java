package androidx.collection;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public int aXYSYCVY;
    public int eLbhX59K;
    public Object[] eszJ2B0a;
    public int zDWsfFRp;

    public N1vNRFSd(int i10) {
        if (!(i10 >= 1)) {
            z4fg5.LNd998w.eszJ2B0a("capacity must be >= 1");
        }
        if (!(i10 <= 1073741824)) {
            z4fg5.LNd998w.eszJ2B0a("capacity must be <= 2^30");
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.zDWsfFRp = i10 - 1;
        this.eszJ2B0a = new Object[i10];
    }

    public final void aXYSYCVY() {
        Object[] objArr = this.eszJ2B0a;
        int length = objArr.length;
        int i10 = this.aXYSYCVY;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        Object[] objArr2 = new Object[i12];
        ArraysKt.copyInto(objArr, objArr2, 0, i10, length);
        ArraysKt.copyInto(this.eszJ2B0a, objArr2, i11, 0, this.aXYSYCVY);
        this.eszJ2B0a = objArr2;
        this.aXYSYCVY = 0;
        this.eLbhX59K = length;
        this.zDWsfFRp = i12 - 1;
    }

    public final Object eLbhX59K(int i10) {
        if (i10 < 0 || i10 >= osx7Pl0E()) {
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object obj = this.eszJ2B0a[this.zDWsfFRp & (this.aXYSYCVY + i10)];
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    public final void eszJ2B0a(Object obj) {
        Object[] objArr = this.eszJ2B0a;
        int i10 = this.eLbhX59K;
        objArr[i10] = obj;
        int i11 = this.zDWsfFRp & (i10 + 1);
        this.eLbhX59K = i11;
        if (i11 == this.aXYSYCVY) {
            aXYSYCVY();
        }
    }

    public final Object ivfTYNl() {
        int i10 = this.aXYSYCVY;
        if (i10 == this.eLbhX59K) {
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object[] objArr = this.eszJ2B0a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.aXYSYCVY = (i10 + 1) & this.zDWsfFRp;
        return obj;
    }

    public final int osx7Pl0E() {
        return (this.eLbhX59K - this.aXYSYCVY) & this.zDWsfFRp;
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY == this.eLbhX59K;
    }
}
