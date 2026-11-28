package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ROakya extends VaiTyLF {
    protected final byte[] zza;

    public ROakya(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CPitRVD) || zzd() != ((CPitRVD) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof ROakya)) {
            return obj.equals(this);
        }
        ROakya rOakya = (ROakya) obj;
        int iZzp = zzp();
        int iZzp2 = rOakya.zzp();
        if (iZzp == 0 || iZzp2 == 0 || iZzp == iZzp2) {
            return zzg(rOakya, 0, zzd());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public byte zzb(int i10) {
        return this.zza[i10];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public void zze(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.zza, i10, bArr, i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.VaiTyLF
    public final boolean zzg(CPitRVD cPitRVD, int i10, int i11) {
        if (i11 > cPitRVD.zzd()) {
            throw new IllegalArgumentException("Length too large: " + i11 + zzd());
        }
        int i12 = i10 + i11;
        if (i12 > cPitRVD.zzd()) {
            throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + cPitRVD.zzd());
        }
        if (!(cPitRVD instanceof ROakya)) {
            return cPitRVD.zzk(i10, i12).equals(zzk(0, i11));
        }
        ROakya rOakya = (ROakya) cPitRVD;
        byte[] bArr = this.zza;
        byte[] bArr2 = rOakya.zza;
        int iZzc = zzc() + i11;
        int iZzc2 = zzc();
        int iZzc3 = rOakya.zzc() + i10;
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final int zzi(int i10, int i11, int i12) {
        return S104V.aXYSYCVY(i10, this.zza, zzc() + i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final int zzj(int i10, int i11, int i12) {
        int iZzc = zzc() + i11;
        return SSStvurU.osx7Pl0E(i10, this.zza, iZzc, i12 + iZzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final CPitRVD zzk(int i10, int i11) {
        int iZzo = CPitRVD.zzo(i10, i11, zzd());
        return iZzo == 0 ? CPitRVD.zzb : new KpPYc30(this.zza, zzc() + i10, iZzo);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final String zzl(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final void zzm(Q5YIo q5YIo) throws IOException {
        ((FjjWA4N) q5YIo).jdF33N(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final boolean zzn() {
        int iZzc = zzc();
        return SSStvurU.dUI84(this.zza, iZzc, zzd() + iZzc);
    }
}
