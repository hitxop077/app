package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PUGL0nwi implements A1EmNsWL {
    public final String aXYSYCVY;
    public final Object[] eLbhX59K;
    public final FgkUs1 eszJ2B0a;
    public final int zDWsfFRp;

    public PUGL0nwi(FgkUs1 fgkUs1, String str, Object[] objArr) {
        this.eszJ2B0a = fgkUs1;
        this.aXYSYCVY = str;
        this.eLbhX59K = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.zDWsfFRp = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.zDWsfFRp = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Object[] eLbhX59K() {
        return this.eLbhX59K;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.A1EmNsWL
    public final int eszJ2B0a() {
        int i10 = this.zDWsfFRp;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.A1EmNsWL
    public final FgkUs1 zza() {
        return this.eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.A1EmNsWL
    public final boolean zzb() {
        return (this.zDWsfFRp & 2) == 2;
    }
}
