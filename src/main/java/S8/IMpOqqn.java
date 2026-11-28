package S8;

import android.net.Uri;
import com.paytmbank.upgradeKyc.utils.DeeplinkManager;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.DeepLinkData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn {
    public static final String aXYSYCVY;
    public static final IMpOqqn eszJ2B0a = new IMpOqqn();

    static {
        String name = IMpOqqn.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        aXYSYCVY = name;
    }

    public static final DeepLinkData aXYSYCVY(String additionalParams) {
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        DeepLinkData deepLinkData = new DeepLinkData();
        String str = DeeplinkManager.deeplinkSchemaName() + "kyc_module?featuretype=common_mini&open_screen=";
        deepLinkData.setMDeepLinkUrl(str + additionalParams);
        deepLinkData.setMDeepLinkUri(Uri.parse(str + additionalParams));
        deepLinkData.setMUrlType("kyc_module");
        deepLinkData.setMFeatureType("common_mini");
        return deepLinkData;
    }

    public static final DeepLinkData eszJ2B0a(String additionalParams) {
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        DeepLinkData deepLinkData = new DeepLinkData();
        String str = DeeplinkManager.deeplinkSchemaName() + "kyc_module?featuretype=common&open_screen=";
        deepLinkData.setMDeepLinkUrl(str + additionalParams);
        deepLinkData.setMDeepLinkUri(Uri.parse(str + additionalParams));
        deepLinkData.setMUrlType("kyc_module");
        deepLinkData.setMFeatureType("common");
        return deepLinkData;
    }
}
