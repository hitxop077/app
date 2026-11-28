package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 extends ItX6BnZf {
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public String eszJ2B0a;
    public byte zDWsfFRp;

    @Override // com.google.android.gms.internal.mlkit_common.ItX6BnZf
    public final ItX6BnZf aXYSYCVY(int i10) {
        this.eLbhX59K = 1;
        this.zDWsfFRp = (byte) (this.zDWsfFRp | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.ItX6BnZf
    public final GMtmhHQ eLbhX59K() {
        String str;
        if (this.zDWsfFRp == 3 && (str = this.eszJ2B0a) != null) {
            return new IMpOqqn(str, this.aXYSYCVY, this.eLbhX59K, null);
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

    @Override // com.google.android.gms.internal.mlkit_common.ItX6BnZf
    public final ItX6BnZf eszJ2B0a(boolean z10) {
        this.aXYSYCVY = true;
        this.zDWsfFRp = (byte) (1 | this.zDWsfFRp);
        return this;
    }

    public final ItX6BnZf zDWsfFRp(String str) {
        this.eszJ2B0a = "common";
        return this;
    }
}
