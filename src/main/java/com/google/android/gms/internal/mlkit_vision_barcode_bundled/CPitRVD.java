package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class CPitRVD implements Iterable, Serializable {
    public static final CPitRVD zzb = new ROakya(S104V.aXYSYCVY);
    private int zza = 0;

    static {
        int i10 = DrXCNOo9.eszJ2B0a;
    }

    private static CPitRVD zzc(Iterator it2, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i10)));
        }
        if (i10 == 1) {
            return (CPitRVD) it2.next();
        }
        int i11 = i10 >>> 1;
        CPitRVD cPitRVDZzc = zzc(it2, i11);
        CPitRVD cPitRVDZzc2 = zzc(it2, i10 - i11);
        if (IntCompanionObject.MAX_VALUE - cPitRVDZzc.zzd() >= cPitRVDZzc2.zzd()) {
            return LoLNhIF.zzy(cPitRVDZzc, cPitRVDZzc2);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + cPitRVDZzc.zzd() + ku.XbU7b.ANY_NON_NULL_MARKER + cPitRVDZzc2.zzd());
    }

    public static int zzo(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public static CPitRVD zzr(byte[] bArr, int i10, int i11) {
        zzo(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new ROakya(bArr2);
    }

    public static CPitRVD zzs(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                int i11 = inputStream.read(bArr, i10, iMin - i10);
                if (i11 == -1) {
                    break;
                }
                i10 += i11;
            }
            CPitRVD cPitRVDZzr = i10 == 0 ? null : zzr(bArr, 0, i10);
            if (cPitRVDZzr == null) {
                break;
            }
            arrayList.add(cPitRVDZzr);
            iMin = Math.min(iMin + iMin, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? zzb : zzc(arrayList.iterator(), size);
    }

    public static void zzu(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzi = this.zza;
        if (iZzi == 0) {
            int iZzd = zzd();
            iZzi = zzi(iZzd, 0, iZzd);
            if (iZzi == 0) {
                iZzi = 1;
            }
            this.zza = iZzi;
        }
        return iZzi;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zzd()), zzd() <= 50 ? ZzUok5.eszJ2B0a(this) : ZzUok5.eszJ2B0a(zzk(0, 47)).concat(p497q7.SFMiYa.ELLIPSIZE));
    }

    public abstract byte zza(int i10);

    public abstract byte zzb(int i10);

    public abstract int zzd();

    public abstract void zze(byte[] bArr, int i10, int i11, int i12);

    public abstract int zzf();

    public abstract boolean zzh();

    public abstract int zzi(int i10, int i11, int i12);

    public abstract int zzj(int i10, int i11, int i12);

    public abstract CPitRVD zzk(int i10, int i11);

    public abstract String zzl(Charset charset);

    public abstract void zzm(Q5YIo q5YIo) throws IOException;

    public abstract boolean zzn();

    public final int zzp() {
        return this.zza;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public FtRxP0tp iterator() {
        return new CuakH3s9(this);
    }

    public final String zzt() {
        return zzd() == 0 ? "" : zzl(S104V.eszJ2B0a);
    }

    @Deprecated
    public final void zzv(byte[] bArr, int i10, int i11, int i12) {
        zzo(0, i12, zzd());
        zzo(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            zze(bArr, 0, i11, i12);
        }
    }

    public final byte[] zzw() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return S104V.aXYSYCVY;
        }
        byte[] bArr = new byte[iZzd];
        zze(bArr, 0, 0, iZzd);
        return bArr;
    }
}
