package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Lz95qjo implements LY3N1znH {
    public static Lz95qjo eLbhX59K;
    public final LY3N1znH aXYSYCVY;
    public final LY3N1znH eszJ2B0a;

    public Lz95qjo(LY3N1znH lY3N1znH, LY3N1znH lY3N1znH2) {
        this.eszJ2B0a = lY3N1znH;
        this.aXYSYCVY = lY3N1znH2;
    }

    public static Lz95qjo wtGiK9b(LY3N1znH lY3N1znH, LY3N1znH lY3N1znH2) {
        if (eLbhX59K == null) {
            eLbhX59K = new Lz95qjo(lY3N1znH, lY3N1znH2);
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        this.eszJ2B0a.a(str);
        this.aXYSYCVY.a(str);
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.LY3N1znH
    public void oyaOvpOs(String str, String str2, String str3, String str4, DuP75 duP75) {
        this.aXYSYCVY.oyaOvpOs(str, str2, str3, str4, duP75);
    }
}
