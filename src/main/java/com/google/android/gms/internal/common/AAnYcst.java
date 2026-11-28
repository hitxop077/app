package com.google.android.gms.internal.common;

import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst extends RFQ3AA8 {
    public boolean eLbhX59K;
    public Object[] eszJ2B0a = new Object[4];
    public int aXYSYCVY = 0;

    public AAnYcst(int i10) {
    }

    public final AAnYcst eszJ2B0a(Object obj) {
        int i10;
        obj.getClass();
        int length = this.eszJ2B0a.length;
        int i11 = this.aXYSYCVY;
        int i12 = i11 + 1;
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i12 <= length) {
            i10 = length;
        } else {
            i10 = (length >> 1) + length + 1;
            if (i10 < i12) {
                int iHighestOneBit = Integer.highestOneBit(i11);
                i10 = iHighestOneBit + iHighestOneBit;
            }
            if (i10 < 0) {
                i10 = IntCompanionObject.MAX_VALUE;
            }
        }
        if (i10 > length || this.eLbhX59K) {
            this.eszJ2B0a = Arrays.copyOf(this.eszJ2B0a, i10);
            this.eLbhX59K = false;
        }
        Object[] objArr = this.eszJ2B0a;
        int i13 = this.aXYSYCVY;
        this.aXYSYCVY = i13 + 1;
        objArr[i13] = obj;
        return this;
    }
}
