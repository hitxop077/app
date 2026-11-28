package net.one97.paytm.moneytransfer.sprint.bioauth;

import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class VI3TfJlk {
    public static final Mf.RFQ3AA8 dUI84(String str) {
        if (Intrinsics.areEqual(str, "continue_with_upi_pin")) {
            return Mf.RFQ3AA8.LNd998w.eszJ2B0a;
        }
        if (Intrinsics.areEqual(str, "continue_with_payment")) {
            return Mf.RFQ3AA8.C0123RFQ3AA8.eszJ2B0a;
        }
        return null;
    }

    public static final void eLbhX59K(PlatformContext platformContext, String resultAction) {
        Intrinsics.checkNotNullParameter(resultAction, "resultAction");
        Mf.LNd998w lNd998w = Mf.LNd998w.eszJ2B0a;
        String strAXYSYCVY = lNd998w.aXYSYCVY();
        if (strAXYSYCVY == null) {
            strAXYSYCVY = "";
        }
        Mf.RFQ3AA8 rfq3aa8DUI84 = dUI84(resultAction);
        if (!StringsKt.isBlank(strAXYSYCVY) && rfq3aa8DUI84 != null) {
            lNd998w.eszJ2B0a(strAXYSYCVY, rfq3aa8DUI84);
        }
        Mf.AAnYcst.eLbhX59K(platformContext);
    }

    public static final Mf.RFQ3AA8 ivfTYNl(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!Intrinsics.areEqual((String) entry.getKey(), "requestKey")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Mf.RFQ3AA8 rfq3aa8DUI84 = dUI84((String) linkedHashMap.get("action"));
        return rfq3aa8DUI84 == null ? new Mf.RFQ3AA8.AAnYcst(linkedHashMap) : rfq3aa8DUI84;
    }

    public static final String osx7Pl0E(p168ff.MY3jR sheetVariant) {
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        return sheetVariant == p168ff.MY3jR.CHECK_BALANCE ? "continue_with_upi_pin" : "continue_with_payment";
    }

    public static final String zDWsfFRp(Map map) {
        String str = (String) map.get("requestKey");
        if (str == null) {
            str = "";
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        return (StringsKt.isBlank(string) && (string = Mf.LNd998w.eszJ2B0a.aXYSYCVY()) == null) ? "" : string;
    }
}
