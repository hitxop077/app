package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RnbdIhH extends WhHljYR implements ITxD9, NDCqtK, RandomAccess {
    public static final RnbdIhH zYD7SXW6 = new RnbdIhH(new long[0], 0, false);
    public int gmzPK;
    public long[] vo5p9AUA;

    public RnbdIhH(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.vo5p9AUA = jArr;
        this.gmzPK = i10;
    }

    public static RnbdIhH zDWsfFRp() {
        return zYD7SXW6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        aXYSYCVY();
        if (i10 < 0 || i10 > (i11 = this.gmzPK)) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10));
        }
        long[] jArr = this.vo5p9AUA;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.vo5p9AUA, i10, jArr2, i10 + 1, this.gmzPK - i10);
            this.vo5p9AUA = jArr2;
        }
        this.vo5p9AUA[i10] = jLongValue;
        this.gmzPK++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.WhHljYR, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aXYSYCVY();
        X7A0Z9c.ivfTYNl(collection);
        if (!(collection instanceof RnbdIhH)) {
            return super.addAll(collection);
        }
        RnbdIhH rnbdIhH = (RnbdIhH) collection;
        int i10 = rnbdIhH.gmzPK;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.gmzPK;
        if (IntCompanionObject.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.vo5p9AUA;
        if (i12 > jArr.length) {
            this.vo5p9AUA = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(rnbdIhH.vo5p9AUA, 0, this.vo5p9AUA, this.gmzPK, rnbdIhH.gmzPK);
        this.gmzPK = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void dUI84(int i10) {
        if (i10 < 0 || i10 >= this.gmzPK) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10));
        }
    }

    public final void eLbhX59K(long j10) {
        aXYSYCVY();
        int i10 = this.gmzPK;
        long[] jArr = this.vo5p9AUA;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.vo5p9AUA = jArr2;
        }
        long[] jArr3 = this.vo5p9AUA;
        int i11 = this.gmzPK;
        this.gmzPK = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.android.gms.internal.measurement.WhHljYR, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RnbdIhH)) {
            return super.equals(obj);
        }
        RnbdIhH rnbdIhH = (RnbdIhH) obj;
        if (this.gmzPK != rnbdIhH.gmzPK) {
            return false;
        }
        long[] jArr = rnbdIhH.vo5p9AUA;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            if (this.vo5p9AUA[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        return Long.valueOf(rjljd6i(i10));
    }

    @Override // com.google.android.gms.internal.measurement.WhHljYR, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iAXYSYCVY = 1;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            iAXYSYCVY = (iAXYSYCVY * 31) + X7A0Z9c.aXYSYCVY(this.vo5p9AUA[i10]);
        }
        return iAXYSYCVY;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.vo5p9AUA[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    public final String ivfTYNl(int i10) {
        return "Index:" + i10 + ", Size:" + this.gmzPK;
    }

    @Override // com.google.android.gms.internal.measurement.ND6vh
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public final ITxD9 osx7Pl0E(int i10) {
        if (i10 >= this.gmzPK) {
            return new RnbdIhH(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.WhHljYR, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        aXYSYCVY();
        dUI84(i10);
        long[] jArr = this.vo5p9AUA;
        long j10 = jArr[i10];
        int i11 = this.gmzPK;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.gmzPK--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        aXYSYCVY();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.vo5p9AUA;
        System.arraycopy(jArr, i11, jArr, i10, this.gmzPK - i11);
        this.gmzPK -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.ITxD9
    public final long rjljd6i(int i10) {
        dUI84(i10);
        return this.vo5p9AUA[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        aXYSYCVY();
        dUI84(i10);
        long[] jArr = this.vo5p9AUA;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.gmzPK;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        eLbhX59K(((Long) obj).longValue());
        return true;
    }
}
