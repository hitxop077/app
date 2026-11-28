package p477pi;

import com.google.gson.JsonObject;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.uthlisting.ui.view.MY3jR;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final String aXYSYCVY(boolean z10, String uthSourceScreen) {
        Intrinsics.checkNotNullParameter(uthSourceScreen, "uthSourceScreen");
        return eLbhX59K(z10, Intrinsics.areEqual(uthSourceScreen, CJRConstants.PASS_UTH_SOURCE_SCREEN_UPI_PASSBOOK) ? MY3jR.UPI_PASSBOOK : MY3jR.PASSBOOK_HOME) + "/filter";
    }

    public final String eLbhX59K(boolean z10, MY3jR mY3jR) {
        if (z10) {
            return GTMLoader.eszJ2B0a.wsnPLH();
        }
        return mY3jR == MY3jR.UPI_PASSBOOK ? GTMLoader.eszJ2B0a.lAA5v0F() : GTMLoader.eszJ2B0a.m8rcW6();
    }

    public final String eszJ2B0a(HashMap routingInfo) {
        String strRJCQt16;
        Intrinsics.checkNotNullParameter(routingInfo, "routingInfo");
        JsonObject jsonObjectZDWsfFRp = HicDZW.eszJ2B0a.zDWsfFRp(MY3jR.PASSBOOK_HOME);
        if (jsonObjectZDWsfFRp == null || (strRJCQt16 = NUIvmoc.rJCQt16(jsonObjectZDWsfFRp, "bgAppSyncNextListingUrl")) == null) {
            return null;
        }
        return (String) routingInfo.get(strRJCQt16);
    }

    public final String ivfTYNl(HashMap map, String sourceScreen, boolean z10) {
        Intrinsics.checkNotNullParameter(sourceScreen, "sourceScreen");
        if (map != null) {
            JsonObject jsonObjectSMxPLer = HicDZW.eszJ2B0a.sMxPLer();
            String str = (String) map.get(jsonObjectSMxPLer != null ? NUIvmoc.rJCQt16(jsonObjectSMxPLer, "nextListingUrl") : null);
            if (str != null) {
                return str;
            }
        }
        return aXYSYCVY(z10, sourceScreen);
    }

    public final String osx7Pl0E(HashMap routingInfo, String key, MY3jR sourceScreen) {
        String strRJCQt16;
        Intrinsics.checkNotNullParameter(routingInfo, "routingInfo");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sourceScreen, "sourceScreen");
        JsonObject jsonObjectZDWsfFRp = HicDZW.eszJ2B0a.zDWsfFRp(sourceScreen);
        if (jsonObjectZDWsfFRp == null || (strRJCQt16 = NUIvmoc.rJCQt16(jsonObjectZDWsfFRp, key)) == null) {
            return null;
        }
        return (String) routingInfo.get(strRJCQt16);
    }

    public final String zDWsfFRp(HashMap map, MY3jR sourceScreen, boolean z10) {
        Intrinsics.checkNotNullParameter(sourceScreen, "sourceScreen");
        if (map != null) {
            JsonObject jsonObjectZDWsfFRp = HicDZW.eszJ2B0a.zDWsfFRp(sourceScreen);
            String str = (String) map.get(jsonObjectZDWsfFRp != null ? NUIvmoc.rJCQt16(jsonObjectZDWsfFRp, "nextListingUrl") : null);
            if (str != null) {
                return str;
            }
        }
        return eLbhX59K(z10, sourceScreen);
    }
}
