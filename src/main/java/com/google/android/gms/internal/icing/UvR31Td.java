package com.google.android.gms.internal.icing;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class UvR31Td implements Iterable, Serializable {
    public static final UvR31Td zzb = new UjGBKKw(TPlO3.eLbhX59K);
    private static final Comparator<UvR31Td> zzc;
    private static final QChIE25g zzd;
    private int zza = 0;

    static {
        int i10 = PGzD6265.eszJ2B0a;
        zzd = new QChIE25g(null);
        zzc = new ZKBAd();
    }

    public static UvR31Td zzj(String str) {
        return new UjGBKKw(str.getBytes(TPlO3.eszJ2B0a));
    }

    public static int zzm(int i10, int i11, int i12) {
        if (((i12 - i11) | i11) >= 0) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(37);
        sb2.append("End index: ");
        sb2.append(i11);
        sb2.append(" >= ");
        sb2.append(i12);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzi = this.zza;
        if (iZzi == 0) {
            int iZzc = zzc();
            iZzi = zzi(iZzc, 0, iZzc);
            if (iZzi == 0) {
                iZzi = 1;
            }
            this.zza = iZzi;
        }
        return iZzi;
    }

    @Override // java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return new GMtmhHQ(this);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zzc()), zzc() <= 50 ? C7hy1o.eszJ2B0a(this) : String.valueOf(C7hy1o.eszJ2B0a(zze(0, 47))).concat(p497q7.SFMiYa.ELLIPSIZE));
    }

    public abstract byte zza(int i10);

    public abstract byte zzb(int i10);

    public abstract int zzc();

    public abstract UvR31Td zze(int i10, int i11);

    public abstract void zzf(ItX6BnZf itX6BnZf) throws IOException;

    public abstract String zzg(Charset charset);

    public abstract boolean zzh();

    public abstract int zzi(int i10, int i11, int i12);

    public final String zzk(Charset charset) {
        return zzc() == 0 ? "" : zzg(charset);
    }

    public final int zzl() {
        return this.zza;
    }
}
