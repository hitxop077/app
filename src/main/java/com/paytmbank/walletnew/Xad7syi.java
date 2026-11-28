package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Xad7syi implements H8UuVVi {
    public static Xad7syi eLbhX59K;
    public final H8UuVVi aXYSYCVY;
    public final H8UuVVi eszJ2B0a;

    public Xad7syi(H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2) {
        this.eszJ2B0a = h8UuVVi;
        this.aXYSYCVY = h8UuVVi2;
    }

    public static Xad7syi wtGiK9b(H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2) {
        if (eLbhX59K == null) {
            eLbhX59K = new Xad7syi(h8UuVVi, h8UuVVi2);
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        this.eszJ2B0a.a(str);
        this.aXYSYCVY.a(str);
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.H8UuVVi
    public void aXYSYCVY(DuP75 duP75, String str) {
        this.aXYSYCVY.aXYSYCVY(duP75, str);
    }

    @Override // com.paytmbank.walletnew.H8UuVVi
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
        this.aXYSYCVY.eszJ2B0a(duP75, str, str2, i10, str3);
    }
}
