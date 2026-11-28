package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MGkQJbs implements ITZxuzlB {
    public static MGkQJbs eLbhX59K;
    public final JRn7sZ aXYSYCVY;
    public final YTT5ppK eszJ2B0a;

    public MGkQJbs(YTT5ppK yTT5ppK, JRn7sZ jRn7sZ) {
        this.eszJ2B0a = yTT5ppK;
        this.aXYSYCVY = jRn7sZ;
    }

    public static MGkQJbs wtGiK9b(YTT5ppK yTT5ppK, JRn7sZ jRn7sZ) {
        if (eLbhX59K == null) {
            eLbhX59K = new MGkQJbs(yTT5ppK, jRn7sZ);
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        this.eszJ2B0a.a(str);
        this.aXYSYCVY.a(str);
        eLbhX59K = null;
    }

    public void nyeBEo(DuP75 duP75, String str) {
        this.aXYSYCVY.nyeBEo(duP75, str);
    }
}
