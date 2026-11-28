package p154f0;

import p307k0.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR extends N1vNRFSd {
    public static final p094d0.MY3jR aXYSYCVY = p094d0.MY3jR.ivfTYNl();
    public final RFQ3AA8 eszJ2B0a;

    public MY3jR(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }

    public final boolean dUI84() {
        RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        if (rfq3aa8 == null) {
            aXYSYCVY.zPJpxWz("ApplicationInfo is null");
            return false;
        }
        if (!rfq3aa8.cn2fu()) {
            aXYSYCVY.zPJpxWz("GoogleAppId is null");
            return false;
        }
        if (!this.eszJ2B0a.gbFHS2()) {
            aXYSYCVY.zPJpxWz("AppInstanceId is null");
            return false;
        }
        if (!this.eszJ2B0a.supclA()) {
            aXYSYCVY.zPJpxWz("ApplicationProcessState is null");
            return false;
        }
        if (!this.eszJ2B0a.oFBLnx7()) {
            return true;
        }
        if (!this.eszJ2B0a.pXVfQS().dhljW()) {
            aXYSYCVY.zPJpxWz("AndroidAppInfo.packageName is null");
            return false;
        }
        if (this.eszJ2B0a.pXVfQS().pXVfQS()) {
            return true;
        }
        aXYSYCVY.zPJpxWz("AndroidAppInfo.sdkVersion is null");
        return false;
    }

    @Override // p154f0.N1vNRFSd
    public boolean eLbhX59K() {
        if (dUI84()) {
            return true;
        }
        aXYSYCVY.zPJpxWz("ApplicationInfo is invalid");
        return false;
    }
}
