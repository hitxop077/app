package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class PNhZ1c extends VaiTyLF {
    public boolean eLbhX59K;
    public Object[] eszJ2B0a = new Object[4];
    public int aXYSYCVY = 0;

    public PNhZ1c(int i10) {
    }

    public final PNhZ1c aXYSYCVY(Object obj) {
        obj.getClass();
        zDWsfFRp(this.aXYSYCVY + 1);
        Object[] objArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        this.aXYSYCVY = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    public final VaiTyLF eLbhX59K(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            zDWsfFRp(this.aXYSYCVY + collection.size());
            if (collection instanceof ROakya) {
                this.aXYSYCVY = ((ROakya) collection).zza(this.eszJ2B0a, this.aXYSYCVY);
                return this;
            }
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            eszJ2B0a(it2.next());
        }
        return this;
    }

    public final void zDWsfFRp(int i10) {
        Object[] objArr = this.eszJ2B0a;
        int length = objArr.length;
        if (length >= i10) {
            if (this.eLbhX59K) {
                this.eszJ2B0a = (Object[]) objArr.clone();
                this.eLbhX59K = false;
                return;
            }
            return;
        }
        int i11 = length + (length >> 1) + 1;
        if (i11 < i10) {
            int iHighestOneBit = Integer.highestOneBit(i10 - 1);
            i11 = iHighestOneBit + iHighestOneBit;
        }
        if (i11 < 0) {
            i11 = IntCompanionObject.MAX_VALUE;
        }
        this.eszJ2B0a = Arrays.copyOf(objArr, i11);
        this.eLbhX59K = false;
    }
}
