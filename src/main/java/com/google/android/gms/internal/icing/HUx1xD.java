package com.google.android.gms.internal.icing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HUx1xD extends IMpOqqn implements RandomAccess {
    public static final HUx1xD zYD7SXW6;
    public int gmzPK;
    public Object[] vo5p9AUA;

    static {
        HUx1xD hUx1xD = new HUx1xD(new Object[0], 0);
        zYD7SXW6 = hUx1xD;
        hUx1xD.zzb();
    }

    public HUx1xD(Object[] objArr, int i10) {
        this.vo5p9AUA = objArr;
        this.gmzPK = i10;
    }

    public static HUx1xD eLbhX59K() {
        return zYD7SXW6;
    }

    private final String ivfTYNl(int i10) {
        int i11 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append("Index:");
        sb2.append(i10);
        sb2.append(", Size:");
        sb2.append(i11);
        return sb2.toString();
    }

    private final void zDWsfFRp(int i10) {
        if (i10 < 0 || i10 >= this.gmzPK) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        aXYSYCVY();
        if (i10 < 0 || i10 > (i11 = this.gmzPK)) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10));
        }
        Object[] objArr = this.vo5p9AUA;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
        } else {
            Object[] objArr2 = new Object[((i11 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.vo5p9AUA, i10, objArr2, i10 + 1, this.gmzPK - i10);
            this.vo5p9AUA = objArr2;
        }
        this.vo5p9AUA[i10] = obj;
        this.gmzPK++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        zDWsfFRp(i10);
        return this.vo5p9AUA[i10];
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        aXYSYCVY();
        zDWsfFRp(i10);
        Object[] objArr = this.vo5p9AUA;
        Object obj = objArr[i10];
        int i11 = this.gmzPK;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.gmzPK--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.icing.Db8eU7XV
    public final /* bridge */ /* synthetic */ Db8eU7XV rrOpSI(int i10) {
        if (i10 >= this.gmzPK) {
            return new HUx1xD(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        aXYSYCVY();
        zDWsfFRp(i10);
        Object[] objArr = this.vo5p9AUA;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.gmzPK;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        aXYSYCVY();
        int i10 = this.gmzPK;
        Object[] objArr = this.vo5p9AUA;
        if (i10 == objArr.length) {
            this.vo5p9AUA = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.vo5p9AUA;
        int i11 = this.gmzPK;
        this.gmzPK = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
