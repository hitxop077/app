package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 extends RFQ3AA8 implements RkdvoZ.LNd998w, RandomAccess, B7egvu {
    public static final LksRT6 zYD7SXW6;
    public int gmzPK;
    public int[] vo5p9AUA;

    static {
        LksRT6 lksRT6 = new LksRT6(new int[0], 0);
        zYD7SXW6 = lksRT6;
        lksRT6.uTIfLNK0();
    }

    public LksRT6(int[] iArr, int i10) {
        this.vo5p9AUA = iArr;
        this.gmzPK = i10;
    }

    public static LksRT6 dUI84() {
        return zYD7SXW6;
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        aXYSYCVY();
        RkdvoZ.eszJ2B0a(collection);
        if (!(collection instanceof LksRT6)) {
            return super.addAll(collection);
        }
        LksRT6 lksRT6 = (LksRT6) collection;
        int i10 = lksRT6.gmzPK;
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
        System.arraycopy(lksRT6.vo5p9AUA, 0, this.vo5p9AUA, this.gmzPK, lksRT6.gmzPK);
        this.gmzPK = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public int c1pvtY(int i10, int i11) {
        aXYSYCVY();
        qLLw0g(i10);
        int[] iArr = this.vo5p9AUA;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Integer num) {
        ivfTYNl(i10, num.intValue());
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return super.equals(obj);
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        if (this.gmzPK != lksRT6.gmzPK) {
            return false;
        }
        int[] iArr = lksRT6.vo5p9AUA;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            if (this.vo5p9AUA[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.RkdvoZ.LNd998w
    public int getInt(int i10) {
        qLLw0g(i10);
        return this.vo5p9AUA[i10];
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.gmzPK; i11++) {
            i10 = (i10 * 31) + this.vo5p9AUA[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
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

    public final void ivfTYNl(int i10, int i11) {
        int i12;
        aXYSYCVY();
        if (i10 < 0 || i10 > (i12 = this.gmzPK)) {
            throw new IndexOutOfBoundsException(yxejkub(i10));
        }
        int[] iArr = this.vo5p9AUA;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.vo5p9AUA, i10, iArr2, i10 + 1, this.gmzPK - i10);
            this.vo5p9AUA = iArr2;
        }
        this.vo5p9AUA[i10] = i11;
        this.gmzPK++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.RkdvoZ.LNd998w
    public void lJEvO(int i10) {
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

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i10) {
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

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public Integer get(int i10) {
        return Integer.valueOf(getInt(i10));
    }

    public final void qLLw0g(int i10) {
        if (i10 < 0 || i10 >= this.gmzPK) {
            throw new IndexOutOfBoundsException(yxejkub(i10));
        }
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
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
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(c1pvtY(i10, num.intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.gmzPK;
    }

    public final String yxejkub(int i10) {
        return "Index:" + i10 + ", Size:" + this.gmzPK;
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        lJEvO(num.intValue());
        return true;
    }

    @Override // com.google.protobuf.RkdvoZ.N1vNRFSd
    public RkdvoZ.LNd998w zPJpxWz(int i10) {
        if (i10 >= this.gmzPK) {
            return new LksRT6(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK);
        }
        throw new IllegalArgumentException();
    }
}
