package Jf;

import android.content.Context;
import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RNKsLmd {
    public static final RNKsLmd eszJ2B0a = new RNKsLmd();
    public static final Gson aXYSYCVY = new Gson();
    public static final int eLbhX59K = 8;

    public static final String eszJ2B0a(String str, String str2) {
        Object objM429constructorimpl;
        String apiStatus;
        String status;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcstELbhX59K = NUIvmoc.eszJ2B0a.eLbhX59K(aXYSYCVY, (Context) objM429constructorimpl, str, str2);
        if (aAnYcstELbhX59K == null) {
            return null;
        }
        Object mobileAppData = aAnYcstELbhX59K.getMobileAppData();
        CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
        if (cWlPQz9u == null) {
            return null;
        }
        CWlPQz9u.MY3jR details = cWlPQz9u.getDetails();
        if (details != null && (status = details.getStatus()) != null) {
            if (StringsKt.isBlank(status)) {
                status = null;
            }
            if (status != null) {
                return status;
            }
        }
        CWlPQz9u.MY3jR details2 = cWlPQz9u.getDetails();
        if (details2 == null || (apiStatus = details2.getApiStatus()) == null || StringsKt.isBlank(apiStatus)) {
            return null;
        }
        return apiStatus;
    }
}
