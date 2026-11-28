package net.one97.paytm.postpaymentsdk.util;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static /* synthetic */ void zDWsfFRp(RFQ3AA8 rfq3aa8, Context context, String str, String str2, String str3, String str4, String str5, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, int i10, Object obj) throws wndzh.MY3jR {
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            postPaymentTransactionUIDataModel = null;
        }
        rfq3aa8.eLbhX59K(context, str, str2, str3, str4, str5, postPaymentTransactionUIDataModel);
    }

    public final String aXYSYCVY(String customMessage, String customMessage1, String customMessage2, String customMessage3, String message) {
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(customMessage2, "customMessage2");
        Intrinsics.checkNotNullParameter(customMessage3, "customMessage3");
        Intrinsics.checkNotNullParameter(message, "message");
        return customMessage + ";cm1=" + customMessage1 + ";cm2=" + customMessage2 + ";cm3=" + customMessage3 + ";em=" + message;
    }

    public final void eLbhX59K(Context context, String screenName, String flow, String customMessage, String str, String str2, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        if (!Wk.MY3jR.eszJ2B0a.tV9jQB5() || context == null) {
            return;
        }
        CLlibHawkeyeEventBuilder flow2 = new CLlibHawkeyeEventBuilder().setScreenName(screenName).setFlow(flow);
        if (str == null) {
            str = "";
        }
        CLlibHawkeyeEventBuilder sender = flow2.setSender(str);
        if (str2 == null) {
            str2 = "";
        }
        sender.setReceiver(str2).setVerticalId(PostPaymentConstants.INSTANCE.getVerticalName(postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getSource() : null)).setCustomMessage(customMessage).pushHawkEyeEvent(context);
    }

    public final CLlibHawkeyeEventBuilder eszJ2B0a(CLlibHawkeyeEventBuilder cLlibHawkeyeEventBuilder, String str, String str2, String str3, String str4, String str5) {
        return cLlibHawkeyeEventBuilder.setCustomMessage(aXYSYCVY(str, str2, str3, str4, str5));
    }

    public final void ivfTYNl(Context context, String screenName, String flow, String customMessage, String customMessage1, String customMessage2, String customMessage3, String message, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(customMessage2, "customMessage2");
        Intrinsics.checkNotNullParameter(customMessage3, "customMessage3");
        Intrinsics.checkNotNullParameter(message, "message");
        if (Wk.MY3jR.eszJ2B0a.tV9jQB5() && context != null) {
            eszJ2B0a.eszJ2B0a(new CLlibHawkeyeEventBuilder().setScreenName(screenName).setFlow(flow).setVerticalId(PostPaymentConstants.INSTANCE.getVerticalName(postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getSource() : null)), customMessage, customMessage1, customMessage2, customMessage3, message).pushHawkEyeEvent(context);
        }
    }
}
