package com.google.android.gms.internal.icing;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class UjGBKKw extends I1KGSb0S {
    protected final byte[] zza;

    public UjGBKKw(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UvR31Td) || zzc() != ((UvR31Td) obj).zzc()) {
            return false;
        }
        if (zzc() == 0) {
            return true;
        }
        if (!(obj instanceof UjGBKKw)) {
            return obj.equals(this);
        }
        UjGBKKw ujGBKKw = (UjGBKKw) obj;
        int iZzl = zzl();
        int iZzl2 = ujGBKKw.zzl();
        if (iZzl != 0 && iZzl2 != 0 && iZzl != iZzl2) {
            return false;
        }
        int iZzc = zzc();
        if (iZzc > ujGBKKw.zzc()) {
            int iZzc2 = zzc();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(iZzc);
            sb2.append(iZzc2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (iZzc > ujGBKKw.zzc()) {
            int iZzc3 = ujGBKKw.zzc();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: 0, ");
            sb3.append(iZzc);
            sb3.append(", ");
            sb3.append(iZzc3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = ujGBKKw.zza;
        ujGBKKw.zzd();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iZzc) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public byte zzb(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public int zzc() {
        return this.zza.length;
    }

    public int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public final UvR31Td zze(int i10, int i11) {
        UvR31Td.zzm(0, i11, zzc());
        return i11 == 0 ? UvR31Td.zzb : new AfGFIA(this.zza, 0, i11);
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public final void zzf(ItX6BnZf itX6BnZf) throws IOException {
        zzc();
        android.support.v4.media.MY3jR.eszJ2B0a(itX6BnZf);
        throw null;
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public final String zzg(Charset charset) {
        return new String(this.zza, 0, zzc(), charset);
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public final boolean zzh() {
        return Xad7syi.aXYSYCVY(this.zza, 0, zzc());
    }

    @Override // com.google.android.gms.internal.icing.UvR31Td
    public final int zzi(int i10, int i11, int i12) {
        return TPlO3.oZ7qYn(i10, this.zza, 0, i12);
    }
}
