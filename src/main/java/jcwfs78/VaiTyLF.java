package jcwfs78;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VaiTyLF implements Runnable {
    public final /* synthetic */ ConnectionResult njNibPNp;
    public final /* synthetic */ ROakya vo5p9AUA;

    public VaiTyLF(ROakya rOakya, ConnectionResult connectionResult) {
        this.vo5p9AUA = rOakya;
        this.njNibPNp = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ROakya rOakya = this.vo5p9AUA;
        KpPYc30 kpPYc30 = (KpPYc30) rOakya.osx7Pl0E.i2VlO.get(rOakya.aXYSYCVY);
        if (kpPYc30 == null) {
            return;
        }
        if (!this.njNibPNp.zlPyDfl()) {
            kpPYc30.gA0EO(this.njNibPNp, null);
            return;
        }
        this.vo5p9AUA.ivfTYNl = true;
        if (this.vo5p9AUA.eszJ2B0a.dUI84()) {
            this.vo5p9AUA.rjljd6i();
            return;
        }
        try {
            ROakya rOakya2 = this.vo5p9AUA;
            rOakya2.eszJ2B0a.zPJpxWz(null, rOakya2.eszJ2B0a.rjljd6i());
        } catch (SecurityException unused) {
            this.vo5p9AUA.eszJ2B0a.zDWsfFRp("Failed to get service from broker.");
            kpPYc30.gA0EO(new ConnectionResult(10), null);
        }
    }
}
