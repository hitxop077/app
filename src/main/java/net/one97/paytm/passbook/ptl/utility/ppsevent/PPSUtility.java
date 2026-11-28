package net.one97.paytm.passbook.ptl.utility.ppsevent;

import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.model.PassbookEventFluxGenericModel;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class PPSUtility {
    public static final PPSUtility eszJ2B0a = new PPSUtility();

    public final Map aXYSYCVY(String str) {
        try {
            Object objFromJson = RNKsLmd.eszJ2B0a.zgyCN88q().fromJson(str, new TypeToken<Map<String, ? extends String>>() { // from class: net.one97.paytm.passbook.ptl.utility.ppsevent.PPSUtility$getMetaData$1
            }.getType());
            if (objFromJson instanceof Map) {
                return (Map) objFromJson;
            }
            return null;
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            return null;
        }
    }

    public final MY3jR eLbhX59K(int i10) {
        if (i10 == 0) {
            return MY3jR.AAnYcst.eszJ2B0a;
        }
        if (i10 != 1) {
            return i10 != 2 ? MY3jR.AAnYcst.eszJ2B0a : MY3jR.RFQ3AA8.eszJ2B0a;
        }
        return MY3jR.C1752MY3jR.eszJ2B0a;
    }

    public final String eszJ2B0a(PassbookEventFluxGenericModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            String json = RNKsLmd.eszJ2B0a.zgyCN88q().toJson(data);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            return "";
        }
    }

    public final AAnYcst zDWsfFRp(String str) {
        return (Intrinsics.areEqual(str, BgOcqi.eszJ2B0a.ivfTYNl().name()) || str == null) ? AAnYcst.C1751AAnYcst.eszJ2B0a : AAnYcst.MY3jR.eszJ2B0a;
    }
}
