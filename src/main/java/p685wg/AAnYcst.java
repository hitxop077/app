package p685wg;

import android.content.Context;
import android.os.SystemClock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.sprint.login.action.N1vNRFSd;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final String aXYSYCVY(Object obj) {
        String string;
        if (obj == null) {
            string = null;
        } else {
            string = obj instanceof String ? StringsKt.trim((CharSequence) obj).toString() : StringsKt.trim((CharSequence) obj.toString()).toString();
        }
        if (string == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final void eszJ2B0a(Context context) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Result.Companion companion = Result.INSTANCE;
            OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
            try {
                String strAXYSYCVY = aXYSYCVY(oAuthPreferenceHelper.dUI84().get("referral_unique_link"));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                boolean zEgsKh = oAuthPreferenceHelper.egsKh();
                MY3jR mY3jR = MY3jR.eszJ2B0a;
                mY3jR.ivfTYNl(context, "appsflyer_map_data", true, zEgsKh, strAXYSYCVY != null, jElapsedRealtime2, (64 & 64) != 0 ? "" : null);
                if (strAXYSYCVY != null) {
                    N1vNRFSd.eszJ2B0a.eImdmIyv(strAXYSYCVY);
                    mY3jR.mTWLV(strAXYSYCVY);
                }
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th3) {
            th = th3;
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            MY3jR mY3jR2 = MY3jR.eszJ2B0a;
            String message = thM432exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = thM432exceptionOrNullimpl.toString();
            }
            mY3jR2.ivfTYNl(context, "appsflyer_map_data", false, false, false, jElapsedRealtime3, message);
        }
    }
}
