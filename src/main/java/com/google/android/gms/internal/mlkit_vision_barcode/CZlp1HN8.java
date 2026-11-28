package com.google.android.gms.internal.mlkit_vision_barcode;

import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class CZlp1HN8 extends CiTWua {
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public String eszJ2B0a;
    public byte zDWsfFRp;

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.CiTWua
    public final CiTWua aXYSYCVY(int i10) {
        this.eLbhX59K = 1;
        this.zDWsfFRp = (byte) (this.zDWsfFRp | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.CiTWua
    public final CiTWua eszJ2B0a(boolean z10) {
        this.aXYSYCVY = true;
        this.zDWsfFRp = (byte) (1 | this.zDWsfFRp);
        return this;
    }

    public final CiTWua zDWsfFRp(String str) {
        this.eszJ2B0a = str;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.CiTWua
    public final U29Z6dm eLbhX59K() {
        String str;
        if (this.zDWsfFRp == 3 && (str = this.eszJ2B0a) != null) {
            return new KFGW4MXH(str, this.aXYSYCVY, this.eLbhX59K, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.eszJ2B0a == null) {
            sb2.append(" libraryName");
        }
        if ((this.zDWsfFRp & 1) == 0) {
            sb2.append(unxpZGuGQEiNMG.OjVca);
        }
        if ((this.zDWsfFRp & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
