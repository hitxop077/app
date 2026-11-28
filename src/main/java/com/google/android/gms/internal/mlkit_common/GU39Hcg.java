package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg {
    public W7Cnq5 eLbhX59K;
    public Object[] eszJ2B0a = new Object[8];
    public int aXYSYCVY = 0;

    public final HicDZW aXYSYCVY() {
        W7Cnq5 w7Cnq5 = this.eLbhX59K;
        if (w7Cnq5 != null) {
            throw w7Cnq5.eszJ2B0a();
        }
        Gyx10a gyx10aZzg = Gyx10a.zzg(this.aXYSYCVY, this.eszJ2B0a, this);
        W7Cnq5 w7Cnq6 = this.eLbhX59K;
        if (w7Cnq6 == null) {
            return gyx10aZzg;
        }
        throw w7Cnq6.eszJ2B0a();
    }

    public final GU39Hcg eszJ2B0a(Object obj, Object obj2) {
        int i10 = this.aXYSYCVY + 1;
        Object[] objArr = this.eszJ2B0a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.eszJ2B0a = Arrays.copyOf(objArr, AAnYcst.eszJ2B0a(length, i11));
        }
        ZTkvew3.eszJ2B0a(obj, obj2);
        Object[] objArr2 = this.eszJ2B0a;
        int i12 = this.aXYSYCVY;
        int i13 = i12 + i12;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.aXYSYCVY = i12 + 1;
        return this;
    }
}
