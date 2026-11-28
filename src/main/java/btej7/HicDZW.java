package btej7;

import com.google.android.exoplayer2.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public final LzHtV aXYSYCVY;
    public final LzHtV eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final int zDWsfFRp;

    public HicDZW(String str, LzHtV lzHtV, LzHtV lzHtV2, int i10, int i11) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 == 0 || i11 == 0);
        this.eszJ2B0a = t3jmd7k.MY3jR.zDWsfFRp(str);
        this.aXYSYCVY = (LzHtV) t3jmd7k.MY3jR.ivfTYNl(lzHtV);
        this.eLbhX59K = (LzHtV) t3jmd7k.MY3jR.ivfTYNl(lzHtV2);
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && HicDZW.class == obj.getClass()) {
            HicDZW hicDZW = (HicDZW) obj;
            if (this.zDWsfFRp == hicDZW.zDWsfFRp && this.ivfTYNl == hicDZW.ivfTYNl && this.eszJ2B0a.equals(hicDZW.eszJ2B0a) && this.aXYSYCVY.equals(hicDZW.aXYSYCVY) && this.eLbhX59K.equals(hicDZW.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.zDWsfFRp) * 31) + this.ivfTYNl) * 31) + this.eszJ2B0a.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }
}
