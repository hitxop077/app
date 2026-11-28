package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HTDmd implements Ctz0A {
    public final String aXYSYCVY;
    public final Object[] eLbhX59K;
    public final HUwff eszJ2B0a;
    public final int zDWsfFRp;

    public HTDmd(HUwff hUwff, String str, Object[] objArr) {
        char cCharAt;
        this.eszJ2B0a = hUwff;
        this.aXYSYCVY = str;
        this.eLbhX59K = objArr;
        try {
            cCharAt = str.charAt(0);
        } catch (StringIndexOutOfBoundsException unused) {
            char[] charArray = str.toCharArray();
            String str2 = new String(charArray);
            try {
                try {
                    cCharAt = str2.charAt(0);
                    str = str2;
                } catch (ArrayIndexOutOfBoundsException e10) {
                    e = e10;
                    throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
                } catch (StringIndexOutOfBoundsException e11) {
                    e = e11;
                    throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
                }
            } catch (StringIndexOutOfBoundsException unused2) {
                char[] cArr = new char[str2.length()];
                str2.getChars(0, str2.length(), cArr, 0);
                String str3 = new String(cArr);
                try {
                    cCharAt = str3.charAt(0);
                    str = str3;
                } catch (ArrayIndexOutOfBoundsException | StringIndexOutOfBoundsException e12) {
                    e = e12;
                    str2 = str3;
                    throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
                }
            }
        }
        if (cCharAt < 55296) {
            this.zDWsfFRp = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.zDWsfFRp = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Object[] eLbhX59K() {
        return this.eLbhX59K;
    }

    @Override // com.google.android.gms.internal.icing.Ctz0A
    public final int eszJ2B0a() {
        return (this.zDWsfFRp & 1) == 1 ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.icing.Ctz0A
    public final boolean zza() {
        return (this.zDWsfFRp & 2) == 2;
    }

    @Override // com.google.android.gms.internal.icing.Ctz0A
    public final HUwff zzb() {
        return this.eszJ2B0a;
    }
}
