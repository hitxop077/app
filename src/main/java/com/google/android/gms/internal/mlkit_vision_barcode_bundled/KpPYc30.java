package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KpPYc30 extends ROakya {
    private final int zzc;
    private final int zzd;

    public KpPYc30(byte[] bArr, int i10, int i11) {
        super(bArr);
        CPitRVD.zzo(i10, i10 + i11, bArr.length);
        this.zzc = i10;
        this.zzd = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ROakya, com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final byte zza(int i10) {
        CPitRVD.zzu(i10, this.zzd);
        return ((ROakya) this).zza[this.zzc + i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ROakya, com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final byte zzb(int i10) {
        return ((ROakya) this).zza[this.zzc + i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ROakya
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ROakya, com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.ROakya, com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final void zze(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(((ROakya) this).zza, this.zzc + i10, bArr, i11, i12);
    }
}
