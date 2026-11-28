package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback;

import java.util.Map;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Lx1jI {
    public final Double eszJ2B0a(boolean z10, String str, String str2, boolean z11, Map map) {
        Double d10;
        if (z11) {
            if (!(str == null || StringsKt.isBlank(str))) {
                if (str2 == null) {
                    str2 = "-1";
                }
                String str3 = str + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str2;
                String str4 = str + "--1";
                if (map == null || (d10 = (Double) map.get(str3)) == null) {
                    d10 = map != null ? (Double) map.get(str4) : null;
                }
                if (d10 != null) {
                    return d10;
                }
                if (z10) {
                    return Double.valueOf(ZTkvew3.jdF33N(null));
                }
            } else if (z10) {
                return Double.valueOf(ZTkvew3.jdF33N(null));
            }
        }
        return null;
    }
}
