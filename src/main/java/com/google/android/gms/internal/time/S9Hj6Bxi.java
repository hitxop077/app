package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class S9Hj6Bxi {
    public static final S9Hj6Bxi ivfTYNl;
    public static final long zDWsfFRp;
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;

    static {
        long jCharAt = 0;
        for (int i10 = 0; i10 < 7; i10++) {
            jCharAt |= (((long) i10) + 1) << ((int) (((long) (" #(+,-0".charAt(i10) - ' ')) * 3));
        }
        zDWsfFRp = jCharAt;
        ivfTYNl = new S9Hj6Bxi(0, -1, -1);
    }

    public S9Hj6Bxi(int i10, int i11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
    }

    public static S9Hj6Bxi dUI84(String str, int i10, int i11, boolean z10) {
        if (i10 == i11 && !z10) {
            return ivfTYNl;
        }
        int i12 = true != z10 ? 0 : 128;
        while (i10 != i11) {
            int i13 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt < ' ' || cCharAt > '0') {
                if (cCharAt > '9') {
                    throw BfwhFBL.zza("invalid flag", str, i10);
                }
                int i14 = cCharAt - '0';
                while (i13 != i11) {
                    int i15 = i13 + 1;
                    char cCharAt2 = str.charAt(i13);
                    if (cCharAt2 == '.') {
                        return new S9Hj6Bxi(i12, i14, uYRSwDm(str, i15, i11));
                    }
                    char c10 = (char) (cCharAt2 - '0');
                    if (c10 >= '\n') {
                        throw BfwhFBL.zza("invalid width character", str, i13);
                    }
                    i14 = (i14 * 10) + c10;
                    if (i14 > 999999) {
                        throw BfwhFBL.zzc("width too large", str, i10, i11);
                    }
                    i13 = i15;
                }
                return new S9Hj6Bxi(i12, i14, -1);
            }
            int iUTIfLNK0 = uTIfLNK0(cCharAt);
            if (iUTIfLNK0 < 0) {
                if (cCharAt == '.') {
                    return new S9Hj6Bxi(i12, -1, uYRSwDm(str, i13, i11));
                }
                throw BfwhFBL.zza("invalid flag", str, i10);
            }
            int i16 = 1 << iUTIfLNK0;
            if ((i12 & i16) != 0) {
                throw BfwhFBL.zza("repeated flag", str, i10);
            }
            i12 |= i16;
            i10 = i13;
        }
        return new S9Hj6Bxi(i12, -1, -1);
    }

    public static S9Hj6Bxi osx7Pl0E() {
        return ivfTYNl;
    }

    public static int uTIfLNK0(char c10) {
        return ((int) ((zDWsfFRp >>> ((c10 - ' ') * 3)) & 7)) - 1;
    }

    public static int uYRSwDm(String str, int i10, int i11) {
        if (i10 == i11) {
            throw BfwhFBL.zza("missing precision", str, i10 - 1);
        }
        int i12 = 0;
        for (int i13 = i10; i13 < i11; i13++) {
            char cCharAt = (char) (str.charAt(i13) - '0');
            if (cCharAt >= '\n') {
                throw BfwhFBL.zza("invalid precision character", str, i13);
            }
            i12 = (i12 * 10) + cCharAt;
            if (i12 > 999999) {
                throw BfwhFBL.zzc("precision too large", str, i10, i11);
            }
        }
        if (i12 != 0) {
            return i12;
        }
        if (i11 == i10 + 1) {
            return 0;
        }
        throw BfwhFBL.zzc("invalid precision", str, i10, i11);
    }

    public static int zDWsfFRp(String str, boolean z10) {
        int i10 = true != z10 ? 0 : 128;
        for (int i11 = 0; i11 < str.length(); i11++) {
            int iUTIfLNK0 = uTIfLNK0(str.charAt(i11));
            if (iUTIfLNK0 < 0) {
                throw new IllegalArgumentException("invalid flags: ".concat(str));
            }
            i10 |= 1 << iUTIfLNK0;
        }
        return i10;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof S9Hj6Bxi) {
            S9Hj6Bxi s9Hj6Bxi = (S9Hj6Bxi) obj;
            if (s9Hj6Bxi.eszJ2B0a == this.eszJ2B0a && s9Hj6Bxi.aXYSYCVY == this.aXYSYCVY && s9Hj6Bxi.eLbhX59K == this.eLbhX59K) {
                return true;
            }
        }
        return false;
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        return (((this.eszJ2B0a * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K;
    }

    public final S9Hj6Bxi ivfTYNl(int i10, boolean z10, boolean z11) {
        if (!zPJpxWz()) {
            int i11 = this.eszJ2B0a;
            int i12 = i11 & 128;
            if (i12 == 0) {
                return ivfTYNl;
            }
            if (i12 != i11 || this.aXYSYCVY != -1 || this.eLbhX59K != -1) {
                return new S9Hj6Bxi(i12, -1, -1);
            }
        }
        return this;
    }

    public final StringBuilder oZ7qYn(StringBuilder sb2) {
        if (!zPJpxWz()) {
            int i10 = this.eszJ2B0a;
            int i11 = 0;
            while (true) {
                int i12 = i10 & (-129);
                int i13 = 1 << i11;
                if (i13 > i12) {
                    break;
                }
                if ((i12 & i13) != 0) {
                    sb2.append(" #(+,-0".charAt(i11));
                }
                i11++;
            }
            int i14 = this.aXYSYCVY;
            if (i14 != -1) {
                sb2.append(i14);
            }
            if (this.eLbhX59K != -1) {
                sb2.append('.');
                sb2.append(this.eLbhX59K);
            }
        }
        return sb2;
    }

    public final boolean q1ORKN(int i10, boolean z10) {
        int i11;
        if (zPJpxWz()) {
            return true;
        }
        int i12 = this.eszJ2B0a;
        if (((~i10) & i12) != 0) {
            return false;
        }
        if (!z10 && this.eLbhX59K != -1) {
            return false;
        }
        int i13 = this.aXYSYCVY;
        if ((i12 & 9) == 9 || (i11 = i12 & 96) == 96) {
            return false;
        }
        return i11 == 0 || i13 != -1;
    }

    public final boolean qLLw0g() {
        return (this.eszJ2B0a & 128) != 0;
    }

    public final boolean rjljd6i(KPH7ZX6 kph7zx6) {
        return q1ORKN(kph7zx6.zzb(), kph7zx6.zzd().zza());
    }

    public final boolean zPJpxWz() {
        return this == ivfTYNl;
    }
}
