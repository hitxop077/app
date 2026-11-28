package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AjKBk extends ZIAa4n {
    public int aXYSYCVY;
    public int eLbhX59K;
    public int zDWsfFRp;

    public /* synthetic */ AjKBk(byte[] bArr, int i10, int i11, boolean z10, BcXKTU bcXKTU) {
        super(null);
        this.zDWsfFRp = IntCompanionObject.MAX_VALUE;
        this.aXYSYCVY = 0;
    }

    public final int eLbhX59K(int i10) {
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
