package net.one97.paytm.phoenix.util;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.CustomJsInterfaceProvider;
import net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AXWzg4r {
    public static final String aXYSYCVY;
    public static final int dUI84;
    public static Boolean eLbhX59K;
    public static final AXWzg4r eszJ2B0a;
    public static PhoenixGtmDataProvider ivfTYNl;
    public static CustomJsInterfaceProvider osx7Pl0E;
    public static String zDWsfFRp;

    static {
        AXWzg4r aXWzg4r = new AXWzg4r();
        eszJ2B0a = aXWzg4r;
        aXYSYCVY = aXWzg4r.getClass().getName();
        net.one97.paytm.phoenix.core.RFQ3AA8 rfq3aa8 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a;
        Fi.JQAVH jqavhAXYSYCVY = rfq3aa8.aXYSYCVY();
        String name = PhoenixGtmDataProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ivfTYNl = (PhoenixGtmDataProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        Fi.JQAVH jqavhAXYSYCVY2 = rfq3aa8.aXYSYCVY();
        String name2 = CustomJsInterfaceProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        osx7Pl0E = (CustomJsInterfaceProvider) jqavhAXYSYCVY2.eszJ2B0a(name2);
        dUI84 = 8;
    }

    public final Map aXYSYCVY() {
        CustomJsInterfaceProvider customJsInterfaceProvider = osx7Pl0E;
        if (customJsInterfaceProvider != null) {
            return customJsInterfaceProvider.getJSInterfaceForInjection();
        }
        return null;
    }

    public final String eLbhX59K() {
        String gtmData;
        if (zDWsfFRp == null) {
            PhoenixGtmDataProvider phoenixGtmDataProviderJdF33N = PhoenixCommonUtils.eszJ2B0a.jdF33N();
            String str = "";
            if (phoenixGtmDataProviderJdF33N != null && (gtmData = phoenixGtmDataProviderJdF33N.getGtmData("phoenix_telemetry_enabled_bridges", "")) != null) {
                str = gtmData;
            }
            zDWsfFRp = str;
            YcaGN.eszJ2B0a.eszJ2B0a("BridgeTelemetryDataHandler", "Call to App manager for telemetry data is " + zDWsfFRp);
        }
        String str2 = zDWsfFRp;
        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
        return str2;
    }

    public final boolean eszJ2B0a() {
        if (eLbhX59K == null) {
            PhoenixGtmDataProvider phoenixGtmDataProvider = ivfTYNl;
            if (phoenixGtmDataProvider == null) {
                return false;
            }
            eLbhX59K = Boolean.valueOf(Boolean.parseBoolean(phoenixGtmDataProvider != null ? phoenixGtmDataProvider.getGtmData("isDAPPrecon", SDKConstants.FALSE) : null));
        }
        Boolean bool = eLbhX59K;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean zDWsfFRp() {
        return PhoenixConfigUtils.eszJ2B0a.yxejkub("phoenix_clear_cache_disable");
    }
}
