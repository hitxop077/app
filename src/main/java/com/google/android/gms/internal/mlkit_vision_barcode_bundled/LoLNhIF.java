package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LoLNhIF extends CPitRVD {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, IntCompanionObject.MAX_VALUE};
    private final int zzc;
    private final CPitRVD zzd;
    private final CPitRVD zze;
    private final int zzf;
    private final int zzg;

    public static int zzc(int i10) {
        int[] iArr = zza;
        int length = iArr.length;
        return i10 >= 47 ? IntCompanionObject.MAX_VALUE : iArr[i10];
    }

    public static CPitRVD zzy(CPitRVD cPitRVD, CPitRVD cPitRVD2) {
        if (cPitRVD2.zzd() == 0) {
            return cPitRVD;
        }
        if (cPitRVD.zzd() == 0) {
            return cPitRVD2;
        }
        int iZzd = cPitRVD.zzd() + cPitRVD2.zzd();
        if (iZzd < 128) {
            return zzz(cPitRVD, cPitRVD2);
        }
        if (cPitRVD instanceof LoLNhIF) {
            LoLNhIF loLNhIF = (LoLNhIF) cPitRVD;
            if (loLNhIF.zze.zzd() + cPitRVD2.zzd() < 128) {
                return new LoLNhIF(loLNhIF.zzd, zzz(loLNhIF.zze, cPitRVD2));
            }
            if (loLNhIF.zzd.zzf() > loLNhIF.zze.zzf() && loLNhIF.zzg > cPitRVD2.zzf()) {
                return new LoLNhIF(loLNhIF.zzd, new LoLNhIF(loLNhIF.zze, cPitRVD2));
            }
        }
        return iZzd >= zzc(Math.max(cPitRVD.zzf(), cPitRVD2.zzf()) + 1) ? new LoLNhIF(cPitRVD, cPitRVD2) : JmDWKvbs.eszJ2B0a(new JmDWKvbs(null), cPitRVD, cPitRVD2);
    }

    private static CPitRVD zzz(CPitRVD cPitRVD, CPitRVD cPitRVD2) {
        int iZzd = cPitRVD.zzd();
        int iZzd2 = cPitRVD2.zzd();
        byte[] bArr = new byte[iZzd + iZzd2];
        cPitRVD.zzv(bArr, 0, 0, iZzd);
        cPitRVD2.zzv(bArr, 0, iZzd, iZzd2);
        return new ROakya(bArr);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CPitRVD)) {
            return false;
        }
        CPitRVD cPitRVD = (CPitRVD) obj;
        if (this.zzc != cPitRVD.zzd()) {
            return false;
        }
        if (this.zzc == 0) {
            return true;
        }
        int iZzp = zzp();
        int iZzp2 = cPitRVD.zzp();
        if (iZzp != 0 && iZzp2 != 0 && iZzp != iZzp2) {
            return false;
        }
        ZwLPSrZ zwLPSrZ = null;
        TYys0Y tYys0Y = new TYys0Y(this, zwLPSrZ);
        VaiTyLF vaiTyLFEszJ2B0a = tYys0Y.next();
        TYys0Y tYys0Y2 = new TYys0Y(cPitRVD, zwLPSrZ);
        VaiTyLF vaiTyLFEszJ2B0a2 = tYys0Y2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int iZzd = vaiTyLFEszJ2B0a.zzd() - i10;
            int iZzd2 = vaiTyLFEszJ2B0a2.zzd() - i11;
            int iMin = Math.min(iZzd, iZzd2);
            if (!(i10 == 0 ? vaiTyLFEszJ2B0a.zzg(vaiTyLFEszJ2B0a2, i11, iMin) : vaiTyLFEszJ2B0a2.zzg(vaiTyLFEszJ2B0a, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.zzc;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iZzd) {
                vaiTyLFEszJ2B0a = tYys0Y.next();
                i10 = 0;
            } else {
                i10 += iMin;
                vaiTyLFEszJ2B0a = vaiTyLFEszJ2B0a;
            }
            if (iMin == iZzd2) {
                vaiTyLFEszJ2B0a2 = tYys0Y2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new Uax1Qkb(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final byte zza(int i10) {
        CPitRVD.zzu(i10, this.zzc);
        return zzb(i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final byte zzb(int i10) {
        int i11 = this.zzf;
        return i10 < i11 ? this.zzd.zzb(i10) : this.zze.zzb(i10 - i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final void zze(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            this.zzd.zze(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.zze.zze(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.zzd.zze(bArr, i10, i11, i15);
            this.zze.zze(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final int zzi(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            return this.zzd.zzi(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.zze.zzi(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.zze.zzi(this.zzd.zzi(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final int zzj(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            return this.zzd.zzj(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.zze.zzj(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.zze.zzj(this.zzd.zzj(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final CPitRVD zzk(int i10, int i11) {
        int iZzo = CPitRVD.zzo(i10, i11, this.zzc);
        if (iZzo == 0) {
            return CPitRVD.zzb;
        }
        if (iZzo == this.zzc) {
            return this;
        }
        int i12 = this.zzf;
        if (i11 <= i12) {
            return this.zzd.zzk(i10, i11);
        }
        if (i10 >= i12) {
            return this.zze.zzk(i10 - i12, i11 - i12);
        }
        CPitRVD cPitRVD = this.zzd;
        return new LoLNhIF(cPitRVD.zzk(i10, cPitRVD.zzd()), this.zze.zzk(0, i11 - this.zzf));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final String zzl(Charset charset) {
        return new String(zzw(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final void zzm(Q5YIo q5YIo) throws IOException {
        this.zzd.zzm(q5YIo);
        this.zze.zzm(q5YIo);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    public final boolean zzn() {
        CPitRVD cPitRVD = this.zzd;
        CPitRVD cPitRVD2 = this.zze;
        return cPitRVD2.zzj(cPitRVD.zzj(0, 0, this.zzf), 0, cPitRVD2.zzd()) == 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
    /* JADX INFO: renamed from: zzq */
    public final FtRxP0tp iterator() {
        return new Uax1Qkb(this);
    }

    private LoLNhIF(CPitRVD cPitRVD, CPitRVD cPitRVD2) {
        this.zzd = cPitRVD;
        this.zze = cPitRVD2;
        int iZzd = cPitRVD.zzd();
        this.zzf = iZzd;
        this.zzc = iZzd + cPitRVD2.zzd();
        this.zzg = Math.max(cPitRVD.zzf(), cPitRVD2.zzf()) + 1;
    }
}
