package bcbyb2;

import android.os.Bundle;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qx6rZux1 {
    public final RwTuuqnz eszJ2B0a;

    public Qx6rZux1(YTT5ppK yTT5ppK) {
        this.eszJ2B0a = yTT5ppK.pGHyP();
    }

    public final boolean aXYSYCVY() {
        try {
            d3ujkzn.RFQ3AA8 rfq3aa8EszJ2B0a = d3ujkzn.LNd998w.eszJ2B0a(this.eszJ2B0a.zza());
            if (rfq3aa8EszJ2B0a != null) {
                return rfq3aa8EszJ2B0a.ivfTYNl(SFConstants.COM_ANDROID_VENDING, 128).versionCode >= 80837300;
            }
            this.eszJ2B0a.dUI84().ceTXybVl().eszJ2B0a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e10) {
            this.eszJ2B0a.dUI84().ceTXybVl().aXYSYCVY("Failed to retrieve Play Store version for Install Referrer", e10);
            return false;
        }
    }

    public final Bundle eszJ2B0a(String str, com.google.android.gms.internal.measurement.B7egvu b7egvu) {
        this.eszJ2B0a.qLLw0g().q1ORKN();
        if (b7egvu == null) {
            this.eszJ2B0a.dUI84().d3penA().eszJ2B0a("Attempting to use Install Referrer Service while it is not initialized");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(p497q7.SFMiYa.KEY_PACKAGE_NAME, str);
        try {
            Bundle bundleZPJpxWz = b7egvu.zPJpxWz(bundle);
            if (bundleZPJpxWz != null) {
                return bundleZPJpxWz;
            }
            this.eszJ2B0a.dUI84().gA0EO().eszJ2B0a("Install Referrer Service returned a null response");
            return null;
        } catch (Exception e10) {
            this.eszJ2B0a.dUI84().gA0EO().aXYSYCVY("Exception occurred while retrieving the Install Referrer", e10.getMessage());
            return null;
        }
    }
}
