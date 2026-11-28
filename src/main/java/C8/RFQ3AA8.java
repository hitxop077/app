package C8;

import com.paytmbank.oauth.OauthModule;
import com.paytmbank.oauth.models.HawkEyeModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static /* synthetic */ void aXYSYCVY(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        if ((i10 & 8) != 0) {
            str4 = "";
        }
        rfq3aa8.eszJ2B0a(str, str2, str3, str4);
    }

    public static /* synthetic */ void zDWsfFRp(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        if ((i10 & 8) != 0) {
            str4 = "";
        }
        rfq3aa8.eLbhX59K(str, str2, str3, str4);
    }

    public final void eLbhX59K(String customMessage, String customMessage1, String errorMsg, String uri) {
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ivfTYNl(new HawkEyeModel("BankOauth_Login", "BankOauth_Login", customMessage, customMessage1, errorMsg, uri, null, 64, null));
    }

    public final void eszJ2B0a(String customMessage, String customMessage1, String errorMsg, String uri) {
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ivfTYNl(new HawkEyeModel("BankOauth_DEB", "BankOauth_DEB", customMessage, customMessage1, errorMsg, uri, null, 64, null));
    }

    public final void ivfTYNl(HawkEyeModel hawkEyeModel) {
        OauthModule.getOathDataProvider().logHawkEyeEvent(hawkEyeModel);
    }
}
