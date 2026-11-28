package Y7;

import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.appmanager.model.AppManagerHawkEyeModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class QChIE25g {
    public static void eszJ2B0a(String customMessage, String str, String str2, String str3, String str4, int i10) {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        String customMessage1 = (i10 & 2) != 0 ? "" : str;
        String errorMsg = (i10 & 4) != 0 ? "" : str2;
        String flowName = (i10 & 16) != 0 ? "BankAppManagerFlow" : str3;
        String screenName = (i10 & 32) != 0 ? "BankAppManagerFlow" : str4;
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter("", "uri");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        AppManagerHawkEyeModel appManagerHawkEyeModel = new AppManagerHawkEyeModel(flowName, screenName, customMessage, customMessage1, errorMsg, "", null, 64, null);
        RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
        if (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null) {
            return;
        }
        bankAppManagerDataProvider.logHawkEyeEvent(appManagerHawkEyeModel);
    }
}
