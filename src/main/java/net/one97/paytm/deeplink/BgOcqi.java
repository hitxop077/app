package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BankOTPPageRedirection;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankForm;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankFormItem;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body;
import net.one97.paytm.nativesdk.transcation.PayActivityNew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class BgOcqi {
    public static final BgOcqi eszJ2B0a = new BgOcqi();
    public static String aXYSYCVY = "P";
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends TimerTask {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ Intent vo5p9AUA;

        public MY3jR(Context context, Intent intent) {
            this.njNibPNp = context;
            this.vo5p9AUA = intent;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Context context = this.njNibPNp;
            if (context instanceof Activity) {
                ((Activity) context).startActivityForResult(this.vo5p9AUA, 112);
            } else {
                context.startActivity(this.vo5p9AUA);
            }
        }
    }

    public static final Intent eLbhX59K(Context context, BankOTPPageRedirection bankOTPPageRedirection) {
        BankForm bankForm;
        BankForm bankForm2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bankOTPPageRedirection, "bankOTPPageRedirection");
        Body body = bankOTPPageRedirection.getProcessTransactionInfo().getBody();
        BankFormItem redirectForm = null;
        if (((body == null || (bankForm2 = body.getBankForm()) == null) ? null : bankForm2.getRedirectForm()) == null) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) PayActivityNew.class);
        intent.putExtra(SDKConstants.EXTRA_NEW_FLOW, true);
        intent.putExtra(SDKConstants.BANK_OTP_PAGE_VERTICAL, bankOTPPageRedirection.getVertical());
        intent.putExtra(SDKConstants.KEY_PAYMODE, bankOTPPageRedirection.getPayMode());
        Body body2 = bankOTPPageRedirection.getProcessTransactionInfo().getBody();
        if (body2 != null && (bankForm = body2.getBankForm()) != null) {
            redirectForm = bankForm.getRedirectForm();
        }
        intent.putExtra(SDKConstants.EXTRA_BANK_FORM_ITEM, redirectForm);
        return intent;
    }

    public final Intent aXYSYCVY(Context context) {
        Intent intent = new Intent(context, (Class<?>) AJRRechargePaymentActivity.class);
        intent.putExtra("nativeSdkEnabled", true);
        intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, true);
        intent.putExtra("isFromDeepLinkHandler", true);
        intent.putExtra(SDKConstants.KEY_MERCHANT_TYPE, aXYSYCVY);
        return intent;
    }

    public final JmXmcSi dUI84(Context context, Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return osx7Pl0E(context, uri, false, bundle);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String mUrlType = deepLinkData.getMUrlType();
        if (mUrlType != null && !StringsKt.isBlank(mUrlType)) {
            String lowerCase = mUrlType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "merchantpayment") || Intrinsics.areEqual(lowerCase, "subscriptionpayment")) {
                return true;
            }
        }
        return false;
    }

    public final void ivfTYNl(String str, String str2, String str3, String str4, String str5, String str6, Context context, boolean z10, boolean z11) {
        Intent intentAXYSYCVY = aXYSYCVY(context);
        intentAXYSYCVY.putExtra("orderid", str2);
        intentAXYSYCVY.putExtra("mid", str3);
        intentAXYSYCVY.putExtra("mWebInvoke", z10);
        intentAXYSYCVY.putExtra("price", str4);
        intentAXYSYCVY.putExtra("txnToken", str);
        intentAXYSYCVY.putExtra("hostName", str6);
        intentAXYSYCVY.putExtra("isFromScan", z11);
        if (z10) {
            intentAXYSYCVY.putExtra("checkout_product", "mweb");
        }
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intentAXYSYCVY, 112);
        } else {
            context.startActivity(intentAXYSYCVY);
        }
    }

    public final void oZ7qYn(Context context, Uri uri, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        osx7Pl0E(context, uri, z10, null);
    }

    public final JmXmcSi osx7Pl0E(Context context, Uri uri, boolean z10, Bundle bundle) {
        String str;
        String str2;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("txnToken");
        String queryParameter2 = uri.getQueryParameter("orderId");
        String queryParameter3 = uri.getQueryParameter("mid");
        String queryParameter4 = uri.getQueryParameter("amount");
        String queryParameter5 = uri.getQueryParameter("appInvokeFrom");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String queryParameter6 = uri.getQueryParameter(SDKConstants.KEY_LINKID);
        if (queryParameter6 != null) {
            aXYSYCVY = "O";
            str = "appInvokeFrom";
            str2 = queryParameter5;
            if (StringsKt.contains$default((CharSequence) queryParameter6, (CharSequence) "LL_", false, 2, (Object) null)) {
                queryParameter6 = queryParameter6.substring(3);
                Intrinsics.checkNotNullExpressionValue(queryParameter6, "substring(...)");
            }
        } else {
            str = "appInvokeFrom";
            str2 = queryParameter5;
            queryParameter6 = null;
        }
        String queryParameter7 = uri.getQueryParameter(SDKConstants.KEY_MERCHANT_TYPE);
        if (queryParameter7 == null) {
            queryParameter7 = null;
        }
        aXYSYCVY = String.valueOf(queryParameter7);
        String lowerCase = SDKConstants.KEY_MERCHANT_TYPE.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String queryParameter8 = uri.getQueryParameter(lowerCase);
        if (queryParameter8 == null) {
            queryParameter8 = null;
        }
        aXYSYCVY = String.valueOf(queryParameter8);
        String queryParameter9 = uri.getQueryParameter(SDKConstants.KEY_LINK_NAME);
        boolean z11 = (bundle == null || !bundle.containsKey("isFromScan")) ? false : bundle.getBoolean("isFromScan", false);
        if ((queryParameter6 == null || StringsKt.isBlank(queryParameter6)) && (queryParameter == null || StringsKt.isBlank(queryParameter) || queryParameter2 == null || StringsKt.isBlank(queryParameter2) || queryParameter3 == null || StringsKt.isBlank(queryParameter3) || queryParameter4 == null || StringsKt.isBlank(queryParameter4))) {
            return new JmXmcSi.MY3jR("Invalid deeplink data");
        }
        String host = uri.getHost();
        boolean z12 = z11;
        if (StringsKt.contains$default((CharSequence) string, (CharSequence) "appInvokeDevice", false, 2, (Object) null) || !z10) {
            ivfTYNl(queryParameter, queryParameter2, queryParameter3, queryParameter4, uri.getQueryParameter("appInvokeDevice"), host, context2, z10, z12);
        } else {
            if (!TextUtils.isEmpty(queryParameter6)) {
                if (StringsKt.contains$default((CharSequence) string, (CharSequence) "onlinePayment", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) "emiPayment", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) "showPaymentPage", false, 2, (Object) null)) {
                    Intent intentAXYSYCVY = aXYSYCVY(context);
                    intentAXYSYCVY.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_TRANSPARENT_INVOKE, true);
                    intentAXYSYCVY.putExtra("isLinkPayment", true);
                    intentAXYSYCVY.putExtra("app_invoke_url", uri.toString());
                    intentAXYSYCVY.putExtra("checkout_product", "mweb");
                    intentAXYSYCVY.putExtra(SDKConstants.KEY_LINKID, queryParameter6);
                    intentAXYSYCVY.putExtra(SDKConstants.KEY_LINK_NAME, queryParameter9);
                    intentAXYSYCVY.putExtra(SDKConstants.KEY_LINK_QUERY, uri.getQuery());
                    intentAXYSYCVY.putExtra("price", queryParameter4);
                    intentAXYSYCVY.putExtra("orderid", queryParameter2);
                    intentAXYSYCVY.putExtra("txnToken", queryParameter);
                    intentAXYSYCVY.putExtra(SDKConstants.KEY_IS_LINK_PAYMENT_FROM_JS_CHECKOUT, !TextUtils.isEmpty(queryParameter));
                    if (context instanceof Activity) {
                        ((Activity) context).startActivityForResult(intentAXYSYCVY, 112);
                    } else {
                        context.startActivity(intentAXYSYCVY);
                    }
                } else {
                    context2 = context;
                }
            }
            Intent intentAXYSYCVY2 = aXYSYCVY(context);
            intentAXYSYCVY2.putExtra("orderid", queryParameter2);
            intentAXYSYCVY2.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_TRANSPARENT_INVOKE, true);
            intentAXYSYCVY2.putExtra("mid", queryParameter3);
            intentAXYSYCVY2.putExtra(str, str2);
            intentAXYSYCVY2.putExtra("mWebInvoke", z10);
            intentAXYSYCVY2.putExtra("price", queryParameter4);
            intentAXYSYCVY2.putExtra("txnToken", queryParameter);
            intentAXYSYCVY2.putExtra("hostName", host);
            new Timer().schedule(new MY3jR(context2, intentAXYSYCVY2), 150L);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final JmXmcSi zDWsfFRp(Context context, DeepLinkData deepLinkData, Bundle bundle) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
        String mUrlType = deepLinkData.getMUrlType();
        if (mUrlType != null) {
            lowerCase = mUrlType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "merchantpayment")) {
            Intrinsics.checkNotNull(uri);
            return dUI84(context, uri, bundle);
        }
        if (!Intrinsics.areEqual(lowerCase, "subscriptionpayment")) {
            return new JmXmcSi.MY3jR("Invalid deeplink urlType");
        }
        Intrinsics.checkNotNull(uri);
        return dUI84(context, uri, bundle);
    }
}
