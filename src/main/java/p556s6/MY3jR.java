package p556s6;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.KpPYc30;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR aXYSYCVY = new MY3jR();
    public static Context eszJ2B0a;

    public final CJRCommonNetworkCallBuilder aXYSYCVY(Context context) {
        CJRCommonNetworkCallBuilder userFacing = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.AUTH).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT);
        Intrinsics.checkExpressionValueIsNotNull(userFacing, "CJRCommonNetworkCallBuil…rkCall.UserFacing.SILENT)");
        return userFacing;
    }

    public final com.paytm.paymentsettings.common.data.MY3jR eLbhX59K(Context context) {
        return new com.paytm.paymentsettings.common.data.MY3jR(context, aXYSYCVY(context));
    }

    public final void eszJ2B0a(Context mContext) {
        Intrinsics.checkParameterIsNotNull(mContext, "mContext");
        eszJ2B0a = mContext;
    }

    public final KpPYc30.RFQ3AA8 zDWsfFRp(Context context, Application application) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(application, "application");
        return new AAnYcst(eLbhX59K(context), application, context.getClass().getCanonicalName());
    }
}
