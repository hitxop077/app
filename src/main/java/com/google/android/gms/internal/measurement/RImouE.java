package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RImouE extends WhHljYR implements VAi7Yi, NDCqtK, RandomAccess {
    public static final RImouE zYD7SXW6 = new RImouE(new int[0], 0, false);
    public int gmzPK;
    public int[] vo5p9AUA;

    public RImouE(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.vo5p9AUA = iArr;
        this.gmzPK = i10;
    }

    public static RImouE zDWsfFRp() {
        return zYD7SXW6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        aXYSYCVY();
        if (i10 < 0 || i10 > (i11 = this.gmzPK)) {
            throw new IndexOutOfBoundsException(dUI84(i10));
        }
        int[] iArr = this.vo5p9AUA;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.vo5p9AUA, i10, iArr2, i10 + 1, this.gmzPK - i10);
            this.vo5p9AUA = iArr2;
        }
        this.vo5p9AUA[i10] = iIntValue;
        this.gmzPK++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.WhHljYR, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aXYSYCVY();
        X7A0Z9c.ivfTYNl(collection);
        if (!(collection instanceof RImouE)) {
            return super.addAll(collection);
        }
        RImouE rImouE = (RImouE) collection;
        int i10 = rImouE.gmzPK;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.gmzPK;
        if (IntCompanionObject.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.vo5p9AUA;
        if (i12 > iArr.length) {
            this.vo5p9AUA = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(rImouE.vo5p9AUA, 0, this.vo5p9AUA, this.gmzPK, rImouE.gmzPK);
        this.gmzPK = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final String dUI84(int i10) {
        return "Index:" + i10 + ", Size:" + this.gmzPK;
    }

    public final int eLbhX59K(int i10) {
        qLLw0g(i10);
        return this.vo5p9AUA[i10];
    }

    @Override // com.google.android.gms.internal.measurement.WhHljYR, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RImouE)) {
            return super.equals(obj);
        }
        RImouE rImouE = (RImouE) obj;
        if (this.gmzPK != rImouE.gmzPK) {
            return false;
        }
        int[] iArr = rImouE.vo5p9AUA;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            if (this.vo5p9AUA[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        return Integer.valueOf(eLbhX59K(i10));
    }

    @Override // com.google.android.gms.internal.measurement.WhHljYR, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.gmzPK; i11++) {
            i10 = (i10 * 31) + this.vo5p9AUA[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.vo5p9AUA[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    public final void ivfTYNl(int i10) {
        aXYSYCVY();
        int i11 = this.gmzPK;
        int[] iArr = this.vo5p9AUA;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.vo5p9AUA = iArr2;
        }
        int[] iArr3 = this.vo5p9AUA;
        int i12 = this.gmzPK;
        this.gmzPK = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.android.gms.internal.measurement.ND6vh
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public final VAi7Yi osx7Pl0E(int i10) {
        if (i10 >= this.gmzPK) {
            return new RImouE(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK, true);
        }
        throw new IllegalArgumentException();
    }

    public final void qLLw0g(int i10) {
        if (i10 < 0 || i10 >= this.gmzPK) {
            throw new IndexOutOfBoundsException(dUI84(i10));
        }
    }

    @Override // com.google.android.gms.internal.measurement.WhHljYR, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i10) {
        aXYSYCVY();
        qLLw0g(i10);
        int[] iArr = this.vo5p9AUA;
        int i11 = iArr[i10];
        int i12 = this.gmzPK;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.gmzPK--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        aXYSYCVY();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.vo5p9AUA;
        System.arraycopy(iArr, i11, iArr, i10, this.gmzPK - i11);
        this.gmzPK -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        aXYSYCVY();
        qLLw0g(i10);
        int[] iArr = this.vo5p9AUA;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.gmzPK;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        ivfTYNl(((Integer) obj).intValue());
        return true;
    }
}
