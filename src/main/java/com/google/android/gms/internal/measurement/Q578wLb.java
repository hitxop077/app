package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Q578wLb implements TBnnG9V {
    public final String aXYSYCVY;
    public final Object[] eLbhX59K;
    public final Si68Zh eszJ2B0a;
    public final int zDWsfFRp;

    public Q578wLb(Si68Zh si68Zh, String str, Object[] objArr) {
        this.eszJ2B0a = si68Zh;
        this.aXYSYCVY = str;
        this.eLbhX59K = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.zDWsfFRp = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.zDWsfFRp = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Object[] eLbhX59K() {
        return this.eLbhX59K;
    }

    @Override // com.google.android.gms.internal.measurement.TBnnG9V
    public final boolean eszJ2B0a() {
        return (this.zDWsfFRp & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.TBnnG9V
    public final Si68Zh zza() {
        return this.eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.measurement.TBnnG9V
    public final Xug4N zzb() {
        int i10 = this.zDWsfFRp;
        if ((i10 & 1) != 0) {
            return Xug4N.PROTO2;
        }
        return (i10 & 4) == 4 ? Xug4N.EDITIONS : Xug4N.PROTO3;
    }
}
