package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class L6ItbIS extends SQB1Upd {
    public boolean eLbhX59K;
    public Object[] eszJ2B0a = new Object[4];
    public int aXYSYCVY = 0;

    public L6ItbIS(int i10) {
    }

    public final void aXYSYCVY(int i10) {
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

    public final L6ItbIS eszJ2B0a(Object obj) {
        obj.getClass();
        aXYSYCVY(this.aXYSYCVY + 1);
        Object[] objArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        this.aXYSYCVY = i10 + 1;
        objArr[i10] = obj;
        return this;
    }
}
