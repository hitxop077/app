package net.one97.paytm.phoenix;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.AppData;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataObservable;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataProvider;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.TPlO3;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS implements PhoenixLaunchAppDataProvider {
    public final boolean eszJ2B0a() {
        boolean zEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.BACKEND_CONFIG_STATUS);
        net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a();
        return Lp.RFQ3AA8.eLbhX59K() && !zEszJ2B0a;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataProvider
    public AppData getAppData(String appUniqueId, String str) {
        AppData.AppDataPending appDataPending;
        AppData appDataIvfTYNl;
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), appUniqueId + " at entry : getMiniAppData: " + appUniqueId + " ");
        if (!eszJ2B0a() || str == null || str.length() == 0) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(appUniqueId, str);
            if (w7Cnq5.rjljd6i()) {
                appDataIvfTYNl = w7Cnq5.ivfTYNl();
                ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), appUniqueId + " at return : present in cache ");
            } else {
                if (w7Cnq5.zPJpxWz()) {
                    PhoenixLaunchAppDataObservable phoenixLaunchAppDataObservableDUI84 = w7Cnq5.dUI84();
                    ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), appUniqueId + " at return : isDataFetchInProgress ");
                    appDataPending = new AppData.AppDataPending(phoenixLaunchAppDataObservableDUI84);
                } else {
                    PhoenixLaunchAppDataObservable phoenixLaunchAppDataObservableAXYSYCVY = w7Cnq5.aXYSYCVY();
                    ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), appUniqueId + " at return : v2 user fetchAppData ");
                    appDataPending = new AppData.AppDataPending(phoenixLaunchAppDataObservableAXYSYCVY);
                }
                appDataIvfTYNl = appDataPending;
            }
        } else {
            W7Cnq5 w7Cnq6 = new W7Cnq5(appUniqueId, str);
            ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), appUniqueId + " at return : shouldByPassForStaging ");
            appDataIvfTYNl = w7Cnq6.oZ7qYn();
        }
        ycaGN.eszJ2B0a(net.one97.paytm.phoenix.containerBuilder.N1vNRFSd.eszJ2B0a(), appUniqueId + " returning : " + appDataIvfTYNl);
        return appDataIvfTYNl;
    }
}
