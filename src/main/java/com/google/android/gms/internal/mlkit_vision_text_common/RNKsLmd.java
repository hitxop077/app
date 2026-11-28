package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RNKsLmd extends ZKBAd {
    public RNKsLmd() {
        super(4);
    }

    public final QChIE25g aXYSYCVY() {
        this.eLbhX59K = true;
        return QChIE25g.zzg(this.eszJ2B0a, this.aXYSYCVY);
    }

    public final RNKsLmd eszJ2B0a(Object obj) {
        obj.getClass();
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        Object[] objArr = this.eszJ2B0a;
        int length = objArr.length;
        if (length < i11) {
            int i12 = length + (length >> 1) + 1;
            if (i12 < i11) {
                int iHighestOneBit = Integer.highestOneBit(i10);
                i12 = iHighestOneBit + iHighestOneBit;
            }
            if (i12 < 0) {
                i12 = IntCompanionObject.MAX_VALUE;
            }
            this.eszJ2B0a = Arrays.copyOf(objArr, i12);
            this.eLbhX59K = false;
        } else if (this.eLbhX59K) {
            this.eszJ2B0a = (Object[]) objArr.clone();
            this.eLbhX59K = false;
        }
        Object[] objArr2 = this.eszJ2B0a;
        int i13 = this.aXYSYCVY;
        this.aXYSYCVY = i13 + 1;
        objArr2[i13] = obj;
        return this;
    }
}
