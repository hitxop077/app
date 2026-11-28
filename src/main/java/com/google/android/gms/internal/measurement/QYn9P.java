package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.WRf.SMGb;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QYn9P implements Serializable, Iterable {
    public static final QYn9P zza = new ZDPWXd(X7A0Z9c.aXYSYCVY);
    private static final RB7yZ zzb = new QBYFX();
    private int zzc = 0;

    static {
        new UWNdZ28P();
    }

    public static /* synthetic */ int zza(byte b10) {
        return b10 & UByte.MAX_VALUE;
    }

    public static QYn9P zzb(byte[] bArr) {
        return new ZDPWXd(bArr);
    }

    public static LDeUE zzc(int i10) {
        return new LDeUE(i10);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzb = this.zzc;
        if (iZzb == 0) {
            int iZzb2 = zzb();
            iZzb = zzb(iZzb2, 0, iZzb2);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzc = iZzb;
        }
        return iZzb;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator iterator() {
        return new W5mV2ako(this);
    }

    public final String toString() {
        String strEszJ2B0a;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        Integer numValueOf = Integer.valueOf(zzb());
        if (zzb() <= 50) {
            strEszJ2B0a = THwNv.eszJ2B0a(this);
        } else {
            strEszJ2B0a = THwNv.eszJ2B0a(zza(0, 47)) + p497q7.SFMiYa.ELLIPSIZE;
        }
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, numValueOf, strEszJ2B0a);
    }

    public abstract byte zza(int i10);

    public abstract QYn9P zza(int i10, int i11);

    public abstract void zza(PwmNtje pwmNtje) throws IOException;

    public abstract byte zzb(int i10);

    public abstract int zzb();

    public abstract int zzb(int i10, int i11, int i12);

    public static int zza(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + SMGb.HOHGXGRAB);
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public final int zza() {
        return this.zzc;
    }

    public static QYn9P zza(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    public static QYn9P zza(byte[] bArr, int i10, int i11) {
        zza(i10, i10 + i11, bArr.length);
        return new ZDPWXd(zzb.eszJ2B0a(bArr, i10, i11));
    }

    public static QYn9P zza(String str) {
        return new ZDPWXd(str.getBytes(X7A0Z9c.eszJ2B0a));
    }
}
