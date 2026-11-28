package com.google.android.gms.internal.icing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VaiTyLF extends IMpOqqn implements RandomAccess, B7egvu, IGmZk {
    public static final VaiTyLF zYD7SXW6;
    public int gmzPK;
    public long[] vo5p9AUA;

    static {
        VaiTyLF vaiTyLF = new VaiTyLF(new long[0], 0);
        zYD7SXW6 = vaiTyLF;
        vaiTyLF.zzb();
    }

    public VaiTyLF(long[] jArr, int i10) {
        this.vo5p9AUA = jArr;
        this.gmzPK = i10;
    }

    public static VaiTyLF eLbhX59K() {
        return zYD7SXW6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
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

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aXYSYCVY();
        TPlO3.eszJ2B0a(collection);
        if (!(collection instanceof VaiTyLF)) {
            return super.addAll(collection);
        }
        VaiTyLF vaiTyLF = (VaiTyLF) collection;
        int i10 = vaiTyLF.gmzPK;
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
        System.arraycopy(vaiTyLF.vo5p9AUA, 0, this.vo5p9AUA, this.gmzPK, vaiTyLF.gmzPK);
        this.gmzPK = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VaiTyLF)) {
            return super.equals(obj);
        }
        VaiTyLF vaiTyLF = (VaiTyLF) obj;
        if (this.gmzPK != vaiTyLF.gmzPK) {
            return false;
        }
        long[] jArr = vaiTyLF.vo5p9AUA;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            if (this.vo5p9AUA[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        zDWsfFRp(i10);
        return Long.valueOf(this.vo5p9AUA[i10]);
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iIvfTYNl = 1;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            iIvfTYNl = (iIvfTYNl * 31) + TPlO3.ivfTYNl(this.vo5p9AUA[i10]);
        }
        return iIvfTYNl;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.gmzPK;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.vo5p9AUA[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    public final String ivfTYNl(int i10) {
        int i11 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append("Index:");
        sb2.append(i10);
        sb2.append(", Size:");
        sb2.append(i11);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        aXYSYCVY();
        zDWsfFRp(i10);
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

    @Override // com.google.android.gms.internal.icing.Db8eU7XV
    public final /* bridge */ /* synthetic */ Db8eU7XV rrOpSI(int i10) {
        if (i10 >= this.gmzPK) {
            return new VaiTyLF(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        aXYSYCVY();
        zDWsfFRp(i10);
        long[] jArr = this.vo5p9AUA;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.gmzPK;
    }

    public final void zDWsfFRp(int i10) {
        if (i10 < 0 || i10 >= this.gmzPK) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10));
        }
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        long jLongValue = ((Long) obj).longValue();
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
        jArr3[i11] = jLongValue;
        return true;
    }
}
