package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ZDPWXd extends F0vTb {
    protected final byte[] zzb;

    public ZDPWXd(byte[] bArr) {
        super();
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.QYn9P
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof QYn9P) || zzb() != ((QYn9P) obj).zzb()) {
            return false;
        }
        if (zzb() == 0) {
            return true;
        }
        if (!(obj instanceof ZDPWXd)) {
            return obj.equals(this);
        }
        ZDPWXd zDPWXd = (ZDPWXd) obj;
        int iZza = zza();
        int iZza2 = zDPWXd.zza();
        if (iZza == 0 || iZza2 == 0 || iZza == iZza2) {
            return zza(zDPWXd, 0, zzb());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.QYn9P
    public byte zza(int i10) {
        return this.zzb[i10];
    }

    @Override // com.google.android.gms.internal.measurement.QYn9P
    public byte zzb(int i10) {
        return this.zzb[i10];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.QYn9P
    public final QYn9P zza(int i10, int i11) {
        int iZza = QYn9P.zza(0, i11, zzb());
        return iZza == 0 ? QYn9P.zza : new ZT9LCB5(this.zzb, zzc(), iZza);
    }

    @Override // com.google.android.gms.internal.measurement.QYn9P
    public final int zzb(int i10, int i11, int i12) {
        return X7A0Z9c.eszJ2B0a(i10, this.zzb, zzc(), i12);
    }

    @Override // com.google.android.gms.internal.measurement.QYn9P
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.QYn9P
    public final void zza(PwmNtje pwmNtje) throws IOException {
        pwmNtje.eszJ2B0a(this.zzb, zzc(), zzb());
    }

    @Override // com.google.android.gms.internal.measurement.F0vTb
    public final boolean zza(QYn9P qYn9P, int i10, int i11) {
        if (i11 <= qYn9P.zzb()) {
            if (i11 <= qYn9P.zzb()) {
                if (qYn9P instanceof ZDPWXd) {
                    ZDPWXd zDPWXd = (ZDPWXd) qYn9P;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zDPWXd.zzb;
                    int iZzc = zzc() + i11;
                    int iZzc2 = zzc();
                    int iZzc3 = zDPWXd.zzc();
                    while (iZzc2 < iZzc) {
                        if (bArr[iZzc2] != bArr2[iZzc3]) {
                            return false;
                        }
                        iZzc2++;
                        iZzc3++;
                    }
                    return true;
                }
                return qYn9P.zza(0, i11).equals(zza(0, i11));
            }
            throw new IllegalArgumentException("Ran off end of other: 0, " + i11 + ", " + qYn9P.zzb());
        }
        throw new IllegalArgumentException("Length too large: " + i11 + zzb());
    }
}
