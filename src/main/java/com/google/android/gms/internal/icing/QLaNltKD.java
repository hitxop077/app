package com.google.android.gms.internal.icing;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QLaNltKD extends YcaGN {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final byte[] eszJ2B0a;
    public int zDWsfFRp;

    public /* synthetic */ QLaNltKD(byte[] bArr, int i10, int i11, boolean z10, O0DWnU o0DWnU) {
        super(null);
        this.zDWsfFRp = IntCompanionObject.MAX_VALUE;
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = 0;
    }

    public final int eszJ2B0a(int i10) {
        int i11 = this.zDWsfFRp;
        this.zDWsfFRp = 0;
        int i12 = this.aXYSYCVY + this.eLbhX59K;
        this.aXYSYCVY = i12;
        if (i12 <= 0) {
            this.eLbhX59K = 0;
            return i11;
        }
        this.eLbhX59K = i12;
        this.aXYSYCVY = 0;
        return i11;
    }
}
