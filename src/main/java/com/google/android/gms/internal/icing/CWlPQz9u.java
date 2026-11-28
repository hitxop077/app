package com.google.android.gms.internal.icing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CWlPQz9u extends IMpOqqn implements RandomAccess, DrXCNOo9, IGmZk {
    public static final CWlPQz9u zYD7SXW6;
    public int gmzPK;
    public double[] vo5p9AUA;

    static {
        CWlPQz9u cWlPQz9u = new CWlPQz9u(new double[0], 0);
        zYD7SXW6 = cWlPQz9u;
        cWlPQz9u.zzb();
    }

    public CWlPQz9u(double[] dArr, int i10) {
        this.vo5p9AUA = dArr;
        this.gmzPK = i10;
    }

    public static CWlPQz9u eLbhX59K() {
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
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        aXYSYCVY();
        if (i10 < 0 || i10 > (i11 = this.gmzPK)) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10));
        }
        double[] dArr = this.vo5p9AUA;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.vo5p9AUA, i10, dArr2, i10 + 1, this.gmzPK - i10);
            this.vo5p9AUA = dArr2;
        }
        this.vo5p9AUA[i10] = dDoubleValue;
        this.gmzPK++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aXYSYCVY();
        TPlO3.eszJ2B0a(collection);
        if (!(collection instanceof CWlPQz9u)) {
            return super.addAll(collection);
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) collection;
        int i10 = cWlPQz9u.gmzPK;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.gmzPK;
        if (IntCompanionObject.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.vo5p9AUA;
        if (i12 > dArr.length) {
            this.vo5p9AUA = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(cWlPQz9u.vo5p9AUA, 0, this.vo5p9AUA, this.gmzPK, cWlPQz9u.gmzPK);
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
        if (!(obj instanceof CWlPQz9u)) {
            return super.equals(obj);
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
        if (this.gmzPK != cWlPQz9u.gmzPK) {
            return false;
        }
        double[] dArr = cWlPQz9u.vo5p9AUA;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            if (Double.doubleToLongBits(this.vo5p9AUA[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        zDWsfFRp(i10);
        return Double.valueOf(this.vo5p9AUA[i10]);
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iIvfTYNl = 1;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            iIvfTYNl = (iIvfTYNl * 31) + TPlO3.ivfTYNl(Double.doubleToLongBits(this.vo5p9AUA[i10]));
        }
        return iIvfTYNl;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.gmzPK;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.vo5p9AUA[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        aXYSYCVY();
        zDWsfFRp(i10);
        double[] dArr = this.vo5p9AUA;
        double d10 = dArr[i10];
        int i11 = this.gmzPK;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.gmzPK--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        aXYSYCVY();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.vo5p9AUA;
        System.arraycopy(dArr, i11, dArr, i10, this.gmzPK - i11);
        this.gmzPK -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.icing.Db8eU7XV
    public final /* bridge */ /* synthetic */ Db8eU7XV rrOpSI(int i10) {
        if (i10 >= this.gmzPK) {
            return new CWlPQz9u(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        aXYSYCVY();
        zDWsfFRp(i10);
        double[] dArr = this.vo5p9AUA;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.gmzPK;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        aXYSYCVY();
        int i10 = this.gmzPK;
        double[] dArr = this.vo5p9AUA;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.vo5p9AUA = dArr2;
        }
        double[] dArr3 = this.vo5p9AUA;
        int i11 = this.gmzPK;
        this.gmzPK = i11 + 1;
        dArr3[i11] = dDoubleValue;
        return true;
    }
}
