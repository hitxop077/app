package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ND6vh extends FL9zl3 {
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public String eszJ2B0a;
    public byte zDWsfFRp;

    @Override // com.google.android.gms.internal.mlkit_vision_common.FL9zl3
    public final FL9zl3 aXYSYCVY(int i10) {
        this.eLbhX59K = 1;
        this.zDWsfFRp = (byte) (this.zDWsfFRp | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.FL9zl3
    public final RnbdIhH eLbhX59K() {
        String str;
        if (this.zDWsfFRp == 3 && (str = this.eszJ2B0a) != null) {
            return new DVE5E(str, this.aXYSYCVY, this.eLbhX59K, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.eszJ2B0a == null) {
            sb2.append(" libraryName");
        }
        if ((this.zDWsfFRp & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.zDWsfFRp & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.FL9zl3
    public final FL9zl3 eszJ2B0a(boolean z10) {
        this.aXYSYCVY = true;
        this.zDWsfFRp = (byte) (1 | this.zDWsfFRp);
        return this;
    }

    public final FL9zl3 zDWsfFRp(String str) {
        this.eszJ2B0a = "vision-common";
        return this;
    }
}
