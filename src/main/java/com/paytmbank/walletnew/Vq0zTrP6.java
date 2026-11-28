package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Vq0zTrP6 implements EcP69 {
    public static Vq0zTrP6 eLbhX59K;
    public final EcP69 aXYSYCVY;
    public final EcP69 eszJ2B0a;

    public Vq0zTrP6(EcP69 ecP69, EcP69 ecP610) {
        this.eszJ2B0a = ecP69;
        this.aXYSYCVY = ecP610;
    }

    public static Vq0zTrP6 wtGiK9b(EcP69 ecP69, EcP69 ecP610) {
        if (eLbhX59K == null) {
            eLbhX59K = new Vq0zTrP6(ecP69, ecP610);
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        this.eszJ2B0a.a(str);
        this.aXYSYCVY.a(str);
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.EcP69
    public void sMxPLer(DuP75 duP75, String str) {
        this.aXYSYCVY.sMxPLer(duP75, str);
    }
}
