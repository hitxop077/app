package net.one97.paytm.phoenix;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.phoenix.provider.AppData;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataObservable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements net.one97.paytm.h5.provider.RFQ3AA8.MY3jR {
        public MY3jR() {
        }

        @Override // net.one97.paytm.h5.provider.RFQ3AA8.MY3jR
        public void onAppDataFetched(p712xd.MY3jR mY3jR, boolean z10) {
            W7Cnq5.this.qLLw0g(W7Cnq5.this.eLbhX59K(mY3jR));
        }

        @Override // net.one97.paytm.h5.provider.RFQ3AA8.MY3jR
        public void onError(net.one97.paytm.h5.provider.RFQ3AA8.AAnYcst miniAppDataError) {
            Intrinsics.checkNotNullParameter(miniAppDataError, "miniAppDataError");
            W7Cnq5.this.qLLw0g(W7Cnq5.this.osx7Pl0E(miniAppDataError));
        }
    }

    public W7Cnq5(String appUniqueId, String str) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        this.eszJ2B0a = appUniqueId;
        this.aXYSYCVY = str;
    }

    public final PhoenixLaunchAppDataObservable aXYSYCVY() {
        net.one97.paytm.h5.provider.RFQ3AA8.rtsRj(CJRJarvisApplication.INSTANCE.aXYSYCVY(), this.eszJ2B0a, new MY3jR());
        return dUI84();
    }

    public final PhoenixLaunchAppDataObservable dUI84() {
        return GU39Hcg.eszJ2B0a.aXYSYCVY(this.eszJ2B0a);
    }

    public final AppData eLbhX59K(p712xd.MY3jR mY3jR) {
        if (mY3jR == null) {
            return new AppData.AppDataInvalid(2, "H5 App Data Response Null", null);
        }
        Bundle bundleZDWsfFRp = zDWsfFRp(mY3jR);
        return bundleZDWsfFRp != null ? new AppData.AppDataValid(bundleZDWsfFRp) : new AppData.AppDataInvalid(2, "H5 App Data Response API URL Null", null);
    }

    public final AppData ivfTYNl() {
        return eLbhX59K(net.one97.paytm.h5.provider.RFQ3AA8.rJCQt16(this.eszJ2B0a));
    }

    public final AppData oZ7qYn() {
        net.one97.paytm.phoenix.util.VVpVRy vVpVRy = net.one97.paytm.phoenix.util.VVpVRy.eszJ2B0a;
        String str = this.aXYSYCVY;
        if (str == null) {
            str = "";
        }
        return new AppData.AppDataValid(vVpVRy.aXYSYCVY(str));
    }

    public final AppData.AppDataInvalid osx7Pl0E(net.one97.paytm.h5.provider.RFQ3AA8.AAnYcst miniAppDataError) {
        Intrinsics.checkNotNullParameter(miniAppDataError, "miniAppDataError");
        Bundle bundle = new Bundle();
        bundle.putString("apiErrorCode", String.valueOf(miniAppDataError.eszJ2B0a()));
        bundle.putString("apiErrorMessage", net.one97.paytm.h5.provider.RFQ3AA8.eszJ2B0a.c1pvtY(miniAppDataError.eszJ2B0a()));
        String strAXYSYCVY = miniAppDataError.aXYSYCVY();
        if (strAXYSYCVY != null) {
            int iHashCode = strAXYSYCVY.hashCode();
            if (iHashCode != 2093) {
                if (iHashCode != 2505) {
                    if (iHashCode == 2655 && strAXYSYCVY.equals("SR")) {
                        return new AppData.AppDataInvalid(6, "Miniapp backend API Error", bundle);
                    }
                } else if (strAXYSYCVY.equals("NW")) {
                    return new AppData.AppDataInvalid(5, "Miniapp backend API Error", bundle);
                }
            } else if (strAXYSYCVY.equals("AN")) {
                return new AppData.AppDataInvalid(2, "Miniapp backend API Error", bundle);
            }
        }
        return new AppData.AppDataInvalid(2, "Miniapp backend API Error", bundle);
    }

    public final void qLLw0g(AppData appData) {
        Intrinsics.checkNotNullParameter(appData, "appData");
        GU39Hcg.eszJ2B0a.zDWsfFRp(this.eszJ2B0a, appData);
    }

    public final boolean rjljd6i() {
        return net.one97.paytm.h5.provider.RFQ3AA8.rJCQt16(this.eszJ2B0a) != null;
    }

    public final Bundle zDWsfFRp(p712xd.MY3jR mY3jR) {
        if (mY3jR != null) {
            return net.one97.paytm.phoenix.util.VVpVRy.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, mY3jR);
        }
        return null;
    }

    public final boolean zPJpxWz() {
        return GU39Hcg.eszJ2B0a.eLbhX59K(this.eszJ2B0a) != null;
    }
}
