package Xi;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider;
import net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final Object aXYSYCVY(String providerName) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        return net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY().eszJ2B0a(providerName);
    }

    public final boolean eLbhX59K(String gtmKey, String appUniqueId) {
        Intrinsics.checkNotNullParameter(gtmKey, "gtmKey");
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) aXYSYCVY(PhoenixGtmDataProvider.class.getName());
        if (phoenixGtmDataProvider != null) {
            return phoenixGtmDataProvider.isAidWhitelisted(gtmKey, appUniqueId);
        }
        return false;
    }

    public final Object eszJ2B0a(String providerName, String str) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        return net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY().eszJ2B0a(providerName);
    }

    public final boolean zDWsfFRp(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        PaytmPhoenixWhitelistAppDataProvider paytmPhoenixWhitelistAppDataProvider = (PaytmPhoenixWhitelistAppDataProvider) aXYSYCVY(PaytmPhoenixWhitelistAppDataProvider.class.getName());
        if (paytmPhoenixWhitelistAppDataProvider == null) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixSDK", " whitelistAppDataProvider null");
            return false;
        }
        boolean zIsDomainWhitelisted = paytmPhoenixWhitelistAppDataProvider.isDomainWhitelisted(url);
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixSDK", " isDomainWhitelisted: " + zIsDomainWhitelisted);
        return zIsDomainWhitelisted;
    }
}
