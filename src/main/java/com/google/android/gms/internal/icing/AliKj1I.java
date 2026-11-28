package com.google.android.gms.internal.icing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I extends IMpOqqn implements RandomAccess, ZnYtB8l, IGmZk {
    public static final AliKj1I zYD7SXW6;
    public int gmzPK;
    public boolean[] vo5p9AUA;

    static {
        AliKj1I aliKj1I = new AliKj1I(new boolean[0], 0);
        zYD7SXW6 = aliKj1I;
        aliKj1I.zzb();
    }

    public AliKj1I(boolean[] zArr, int i10) {
        this.vo5p9AUA = zArr;
        this.gmzPK = i10;
    }

    public static AliKj1I eLbhX59K() {
        return zYD7SXW6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        aXYSYCVY();
        if (i10 < 0 || i10 > (i11 = this.gmzPK)) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10));
        }
        boolean[] zArr = this.vo5p9AUA;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.vo5p9AUA, i10, zArr2, i10 + 1, this.gmzPK - i10);
            this.vo5p9AUA = zArr2;
        }
        this.vo5p9AUA[i10] = zBooleanValue;
        this.gmzPK++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aXYSYCVY();
        TPlO3.eszJ2B0a(collection);
        if (!(collection instanceof AliKj1I)) {
            return super.addAll(collection);
        }
        AliKj1I aliKj1I = (AliKj1I) collection;
        int i10 = aliKj1I.gmzPK;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.gmzPK;
        if (IntCompanionObject.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.vo5p9AUA;
        if (i12 > zArr.length) {
            this.vo5p9AUA = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(aliKj1I.vo5p9AUA, 0, this.vo5p9AUA, this.gmzPK, aliKj1I.gmzPK);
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
        if (!(obj instanceof AliKj1I)) {
            return super.equals(obj);
        }
        AliKj1I aliKj1I = (AliKj1I) obj;
        if (this.gmzPK != aliKj1I.gmzPK) {
            return false;
        }
        boolean[] zArr = aliKj1I.vo5p9AUA;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            if (this.vo5p9AUA[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        zDWsfFRp(i10);
        return Boolean.valueOf(this.vo5p9AUA[i10]);
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iOsx7Pl0E = 1;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            iOsx7Pl0E = (iOsx7Pl0E * 31) + TPlO3.osx7Pl0E(this.vo5p9AUA[i10]);
        }
        return iOsx7Pl0E;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.gmzPK;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.vo5p9AUA[i11] == zBooleanValue) {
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
        boolean[] zArr = this.vo5p9AUA;
        boolean z10 = zArr[i10];
        int i11 = this.gmzPK;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.gmzPK--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        aXYSYCVY();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.vo5p9AUA;
        System.arraycopy(zArr, i11, zArr, i10, this.gmzPK - i11);
        this.gmzPK -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.icing.Db8eU7XV
    public final /* bridge */ /* synthetic */ Db8eU7XV rrOpSI(int i10) {
        if (i10 >= this.gmzPK) {
            return new AliKj1I(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        aXYSYCVY();
        zDWsfFRp(i10);
        boolean[] zArr = this.vo5p9AUA;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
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
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        aXYSYCVY();
        int i10 = this.gmzPK;
        boolean[] zArr = this.vo5p9AUA;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.vo5p9AUA = zArr2;
        }
        boolean[] zArr3 = this.vo5p9AUA;
        int i11 = this.gmzPK;
        this.gmzPK = i11 + 1;
        zArr3[i11] = zBooleanValue;
        return true;
    }
}
