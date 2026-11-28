package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZT9LCB5 extends ZDPWXd {
    private final int zzc;
    private final int zzd;

    public ZT9LCB5(byte[] bArr, int i10, int i11) {
        super(bArr);
        QYn9P.zza(i10, i10 + i11, bArr.length);
        this.zzc = i10;
        this.zzd = i11;
    }

    @Override // com.google.android.gms.internal.measurement.ZDPWXd, com.google.android.gms.internal.measurement.QYn9P
    public final byte zza(int i10) {
        int iZzb = zzb();
        if (((iZzb - (i10 + 1)) | i10) >= 0) {
            return this.zzb[this.zzc + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + iZzb);
    }

    @Override // com.google.android.gms.internal.measurement.ZDPWXd, com.google.android.gms.internal.measurement.QYn9P
    public final byte zzb(int i10) {
        return this.zzb[this.zzc + i10];
    }

    @Override // com.google.android.gms.internal.measurement.ZDPWXd
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.ZDPWXd, com.google.android.gms.internal.measurement.QYn9P
    public final int zzb() {
        return this.zzd;
    }
}
