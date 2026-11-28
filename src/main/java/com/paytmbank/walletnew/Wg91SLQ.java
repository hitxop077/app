package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Wg91SLQ implements VI3TfJlk {
    public static Wg91SLQ eLbhX59K;
    public final VI3TfJlk aXYSYCVY;
    public final VI3TfJlk eszJ2B0a;

    public Wg91SLQ(VI3TfJlk vI3TfJlk, VI3TfJlk vI3TfJlk2) {
        this.eszJ2B0a = vI3TfJlk;
        this.aXYSYCVY = vI3TfJlk2;
    }

    public static Wg91SLQ wtGiK9b(VI3TfJlk vI3TfJlk, VI3TfJlk vI3TfJlk2) {
        if (eLbhX59K == null) {
            eLbhX59K = new Wg91SLQ(vI3TfJlk, vI3TfJlk2);
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        this.aXYSYCVY.a(str);
        this.eszJ2B0a.a(str);
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void aXYSYCVY(DuP75 duP75, String str) {
        this.aXYSYCVY.aXYSYCVY(duP75, str);
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
        this.aXYSYCVY.eszJ2B0a(duP75, str, str2, i10, str3);
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void oZ7qYn(String str, String str2, DuP75 duP75, String str3) {
        this.aXYSYCVY.oZ7qYn(str, str2, duP75, str3);
    }
}
