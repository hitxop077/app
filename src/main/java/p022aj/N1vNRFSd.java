package p022aj;

import Fi.JQAVH;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.core.RFQ3AA8;
import net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: aj.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.oZ7qYn();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: aj.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.qLLw0g();
        }
    });
    public static final int zDWsfFRp = 8;

    public static final PhoenixDomainControlPermissionProvider oZ7qYn() {
        JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixDomainControlPermissionProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (PhoenixDomainControlPermissionProvider) jqavhAXYSYCVY.eszJ2B0a(name);
    }

    public static final PaytmPhoenixWhitelistAppDataProvider qLLw0g() {
        JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PaytmPhoenixWhitelistAppDataProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (PaytmPhoenixWhitelistAppDataProvider) jqavhAXYSYCVY.eszJ2B0a(name);
    }

    public final PaytmPhoenixWhitelistAppDataProvider dUI84() {
        return (PaytmPhoenixWhitelistAppDataProvider) eLbhX59K.getValue();
    }

    public final boolean eLbhX59K(String urlOrAssetPath) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        PaytmPhoenixWhitelistAppDataProvider paytmPhoenixWhitelistAppDataProviderDUI84 = dUI84();
        if (paytmPhoenixWhitelistAppDataProviderDUI84 != null) {
            return paytmPhoenixWhitelistAppDataProviderDUI84.isDomainWhitelisted(urlOrAssetPath);
        }
        return false;
    }

    public final boolean ivfTYNl(String urlOrAssetPath, String appType) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        Intrinsics.checkNotNullParameter(appType, "appType");
        if (PhoenixCommonUtils.eszJ2B0a.oFBLnx7(appType)) {
            return zDWsfFRp(urlOrAssetPath);
        }
        return true;
    }

    public final PhoenixDomainControlPermissionProvider osx7Pl0E() {
        return (PhoenixDomainControlPermissionProvider) aXYSYCVY.getValue();
    }

    public final boolean rjljd6i(String urlOrAssetPath) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        return !StringsKt.startsWith$default(urlOrAssetPath, "http://", false, 2, (Object) null);
    }

    public final boolean zDWsfFRp(String urlOrAssetPath) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        String strSMxPLer = PhoenixCommonUtils.eszJ2B0a.sMxPLer(urlOrAssetPath);
        PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProviderOsx7Pl0E = osx7Pl0E();
        return phoenixDomainControlPermissionProviderOsx7Pl0E == null || !((Boolean) PhoenixDomainControlPermissionProvider.DefaultImpls.doesAppHasPermissionToOpenThisDomain$default(phoenixDomainControlPermissionProviderOsx7Pl0E, strSMxPLer, null, urlOrAssetPath, 2, null).getFirst()).booleanValue();
    }

    public final boolean zPJpxWz(String urlOrAssetPath) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        try {
            return new URL(urlOrAssetPath).getUserInfo() == null;
        } catch (MalformedURLException unused) {
            return true;
        }
    }
}
