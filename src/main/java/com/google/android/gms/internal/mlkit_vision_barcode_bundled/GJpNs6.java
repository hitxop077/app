package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GJpNs6 extends ZnYtB8l implements RandomAccess, UhFXwfhx {
    public static final GJpNs6 zYD7SXW6 = new GJpNs6(new float[0], 0, false);
    public int gmzPK;
    public float[] vo5p9AUA;

    public GJpNs6(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.vo5p9AUA = fArr;
        this.gmzPK = i10;
    }

    public static GJpNs6 zDWsfFRp() {
        return zYD7SXW6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        aXYSYCVY();
        if (i10 < 0 || i10 > (i11 = this.gmzPK)) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10));
        }
        int i12 = i10 + 1;
        float[] fArr = this.vo5p9AUA;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.vo5p9AUA, i10, fArr2, i12, this.gmzPK - i10);
            this.vo5p9AUA = fArr2;
        }
        this.vo5p9AUA[i10] = fFloatValue;
        this.gmzPK++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ZnYtB8l, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        aXYSYCVY();
        Charset charset = S104V.eszJ2B0a;
        collection.getClass();
        if (!(collection instanceof GJpNs6)) {
            return super.addAll(collection);
        }
        GJpNs6 gJpNs6 = (GJpNs6) collection;
        int i10 = gJpNs6.gmzPK;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.gmzPK;
        if (IntCompanionObject.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.vo5p9AUA;
        if (i12 > fArr.length) {
            this.vo5p9AUA = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(gJpNs6.vo5p9AUA, 0, this.vo5p9AUA, this.gmzPK, gJpNs6.gmzPK);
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

    public final float eLbhX59K(int i10) {
        dUI84(i10);
        return this.vo5p9AUA[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ZnYtB8l, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GJpNs6)) {
            return super.equals(obj);
        }
        GJpNs6 gJpNs6 = (GJpNs6) obj;
        if (this.gmzPK != gJpNs6.gmzPK) {
            return false;
        }
        float[] fArr = gJpNs6.vo5p9AUA;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            if (Float.floatToIntBits(this.vo5p9AUA[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        dUI84(i10);
        return Float.valueOf(this.vo5p9AUA[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ZnYtB8l, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.vo5p9AUA[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.gmzPK;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.vo5p9AUA[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    public final String ivfTYNl(int i10) {
        return "Index:" + i10 + ", Size:" + this.gmzPK;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.QeEV5ji
    /* JADX INFO: renamed from: k1RnCK1W, reason: merged with bridge method [inline-methods] */
    public final UhFXwfhx rtsRj(int i10) {
        if (i10 >= this.gmzPK) {
            return new GJpNs6(Arrays.copyOf(this.vo5p9AUA, i10), this.gmzPK, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.UhFXwfhx
    public final void pIeOLUO0(float f10) {
        aXYSYCVY();
        int i10 = this.gmzPK;
        float[] fArr = this.vo5p9AUA;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.vo5p9AUA = fArr2;
        }
        float[] fArr3 = this.vo5p9AUA;
        int i11 = this.gmzPK;
        this.gmzPK = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ZnYtB8l, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        aXYSYCVY();
        dUI84(i10);
        float[] fArr = this.vo5p9AUA;
        float f10 = fArr[i10];
        int i11 = this.gmzPK;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.gmzPK--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        aXYSYCVY();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.vo5p9AUA;
        System.arraycopy(fArr, i11, fArr, i10, this.gmzPK - i11);
        this.gmzPK -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        aXYSYCVY();
        dUI84(i10);
        float[] fArr = this.vo5p9AUA;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.gmzPK;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        pIeOLUO0(((Float) obj).floatValue());
        return true;
    }
}
