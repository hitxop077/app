package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class B7egvu extends RFQ3AA8 implements RandomAccess {
    public static final B7egvu zYD7SXW6;
    public int gmzPK;
    public Object[] vo5p9AUA;

    static {
        B7egvu b7egvu = new B7egvu(new Object[0], 0);
        zYD7SXW6 = b7egvu;
        b7egvu.uTIfLNK0();
    }

    public B7egvu(Object[] objArr, int i10) {
        this.vo5p9AUA = objArr;
        this.gmzPK = i10;
    }

    private String dUI84(int i10) {
        return "Index:" + i10 + ", Size:" + this.gmzPK;
    }

    public static Object[] eLbhX59K(int i10) {
        return new Object[i10];
    }

    private void ivfTYNl(int i10) {
        if (i10 < 0 || i10 >= this.gmzPK) {
            throw new IndexOutOfBoundsException(dUI84(i10));
        }
    }

    public static B7egvu zDWsfFRp() {
        return zYD7SXW6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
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

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        ivfTYNl(i10);
        return this.vo5p9AUA[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.IMpOqqn.LNd998w
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public B7egvu zPJpxWz(int i10) {
        if (i10 >= this.gmzPK) {
            return new B7egvu(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        aXYSYCVY();
        ivfTYNl(i10);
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

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        aXYSYCVY();
        ivfTYNl(i10);
        Object[] objArr = this.vo5p9AUA;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.gmzPK;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        aXYSYCVY();
        if (i10 >= 0 && i10 <= (i11 = this.gmzPK)) {
            Object[] objArr = this.vo5p9AUA;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrELbhX59K = eLbhX59K(((i11 * 3) / 2) + 1);
                System.arraycopy(this.vo5p9AUA, 0, objArrELbhX59K, 0, i10);
                System.arraycopy(this.vo5p9AUA, i10, objArrELbhX59K, i10 + 1, this.gmzPK - i10);
                this.vo5p9AUA = objArrELbhX59K;
            }
            this.vo5p9AUA[i10] = obj;
            this.gmzPK++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(dUI84(i10));
    }
}
