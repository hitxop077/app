package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BfwhFBL extends RuntimeException {
    private BfwhFBL(String str, String str2) {
        super(str);
    }

    public static BfwhFBL zza(String str, String str2, int i10) {
        return new BfwhFBL(zze(str, str2, i10, i10 + 1), str2);
    }

    public static BfwhFBL zzb(String str, String str2) {
        return new BfwhFBL(str, str2);
    }

    public static BfwhFBL zzc(String str, String str2, int i10, int i11) {
        return new BfwhFBL(zze(str, str2, i10, i11), str2);
    }

    public static BfwhFBL zzd(String str, String str2, int i10) {
        return new BfwhFBL(zze(str, str2, i10, -1), str2);
    }

    private static String zze(String str, String str2, int i10, int i11) {
        if (i11 < 0) {
            i11 = str2.length();
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(": ");
        if (i10 > 8) {
            sb2.append(p497q7.SFMiYa.ELLIPSIZE);
            sb2.append((CharSequence) str2, i10 - 5, i10);
        } else {
            sb2.append((CharSequence) str2, 0, i10);
        }
        sb2.append('[');
        sb2.append(str2.substring(i10, i11));
        sb2.append(']');
        if (str2.length() - i11 > 8) {
            sb2.append((CharSequence) str2, i11, i11 + 5);
            sb2.append(p497q7.SFMiYa.ELLIPSIZE);
        } else {
            sb2.append((CharSequence) str2, i11, str2.length());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
