package Xi;

import android.os.Bundle;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.containerBuilder.N1vNRFSd;
import net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final void aXYSYCVY(Bundle bundle) {
        Map mapYxejkub = PhoenixCommonUtils.eszJ2B0a.yxejkub();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapYxejkub.entrySet()) {
            if (bundle.get((String) entry.getKey()) == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        PhoenixCommonUtils.eszJ2B0a.osx7Pl0E(bundle, MapsKt.toMutableMap(linkedHashMap));
    }

    public final Bundle eszJ2B0a(String appUniqueId, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(N1vNRFSd.eszJ2B0a(), "Bundle received: " + bundle);
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle.getBundle("Phoenix SDK Params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        boolean z10 = bundle2.getBoolean("isFromDeeplink");
        boolean z11 = bundle2.getBoolean("isThisPushWindow", false);
        if (!z10 && !z11) {
            PaytmPhoenixWhitelistAppDataProvider paytmPhoenixWhitelistAppDataProvider = (PaytmPhoenixWhitelistAppDataProvider) LNd998w.eszJ2B0a.aXYSYCVY(PaytmPhoenixWhitelistAppDataProvider.class.getName());
            if (paytmPhoenixWhitelistAppDataProvider != null) {
                paytmPhoenixWhitelistAppDataProvider.setBackendDataToBundle(appUniqueId, bundle);
            }
            bundle2 = bundle.getBundle("Phoenix SDK Params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
        }
        Bundle bundle3 = bundle.getBundle("sParams");
        if (bundle3 == null) {
            bundle3 = new Bundle();
        }
        if (bundle3.isEmpty()) {
            bundle.putBundle("sParams", PhoenixManager.INSTANCE.createStartupParamBundleWithoutDeeplink$phoenix_release(bundle));
        } else {
            PhoenixManager phoenixManager = PhoenixManager.INSTANCE;
            Bundle sParamsBundle = phoenixManager.getSParamsBundle();
            if (sParamsBundle != null && !sParamsBundle.isEmpty()) {
                bundle.putBundle("sParams", phoenixManager.getSParamsBundle());
            }
        }
        aXYSYCVY(bundle);
        bundle2.putString("appUniqueId", appUniqueId);
        bundle.putString(KYCConstants.EXTRA_DEEPLINK_DATA, str);
        bundle.putBundle("Phoenix SDK Params", bundle2);
        ycaGN.eszJ2B0a(N1vNRFSd.eszJ2B0a(), "Final bundle modified internally: " + bundle);
        return bundle;
    }
}
