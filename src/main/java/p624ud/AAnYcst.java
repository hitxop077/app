package p624ud;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.O0DWnU;
import p497q7.BgOcqi;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static boolean aXYSYCVY;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final int eLbhX59K = 8;

    public final boolean dUI84(CJRRechargePayment cJRRechargePayment) {
        return StringsKt.equals("1", cJRRechargePayment.isNativeEnabled(), true);
    }

    public final void eLbhX59K(Context context, CJRRechargePayment rechargePayment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargePayment, "rechargePayment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        O0DWnU.aXYSYCVY(context, rechargePayment, new MY3jR(context, rechargePayment, bundle));
    }

    public final String[] ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strELbhX59K = BgOcqi.eLbhX59K(context);
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getLanguage(...)");
        return new String[]{strELbhX59K, String.valueOf(SFMiYa.LANGUAGE_MAP_ID.get(strELbhX59K))};
    }

    public final void oZ7qYn(boolean z10) {
        aXYSYCVY = z10;
    }

    public final boolean osx7Pl0E() {
        boolean z10 = aXYSYCVY;
        if (z10) {
            aXYSYCVY = false;
        }
        return z10;
    }

    public final void q1ORKN(Context context, CJRRechargePayment cJRRechargePayment, Bundle bundle) {
        Iterator<String> it2 = bundle.keySet().iterator();
        while (it2.hasNext()) {
            Objects.toString(bundle.get(it2.next()));
        }
        String string = bundle.getString(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE);
        Intent intent = new Intent(context, (Class<?>) AJRRechargePaymentActivity.class);
        intent.putExtra(SFMiYa.TYPE_GOLD_IS_BUY_FLOW, true);
        if (string != null) {
            switch (string.hashCode()) {
                case -1103512252:
                    if (string.equals("existing_card")) {
                        cJRRechargePayment.setmPGUrlToHit(GTMLoader.pGHyP().eS7gMnr(cJRRechargePayment.getMID(), cJRRechargePayment.getOrderId()));
                    }
                    break;
                case 97926:
                    string.equals("buy");
                    break;
                case 3526482:
                    if (string.equals("sell")) {
                        intent.putExtra(SFMiYa.TYPE_GOLD_IS_BUY_FLOW, false);
                    }
                    break;
                case 1376816719:
                    if (string.equals("new_card") && cJRRechargePayment.getPGParams() != null) {
                        HashMap<String, String> pGParams = cJRRechargePayment.getPGParams();
                        Intrinsics.checkNotNullExpressionValue(pGParams, "getPGParams(...)");
                        pGParams.put(CJRPGTransactionRequestUtils.THEME, "merchantLow|ccdc");
                    }
                    break;
            }
        }
        if (bundle.containsKey("nativeSdkEnabled")) {
            intent.putExtra("nativeSdkEnabled", bundle.getBoolean("nativeSdkEnabled"));
            intent.putExtra("orderid", cJRRechargePayment.getOrderId());
            intent.putExtra("mid", cJRRechargePayment.getMID());
            intent.putExtra("price", cJRRechargePayment.getTxnAmount());
            intent.putExtra("txnToken", cJRRechargePayment.getmTxnToken());
        }
        intent.putExtra(SFMiYa.KEY_IS_INTERCEPT_SUMMARY_URL, true);
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        intent.putExtra("From", "gold");
        if (bundle.containsKey(SFMiYa.PARAM_TAB_NAME)) {
            intent.putExtra(SFMiYa.PARAM_TAB_NAME, bundle.getString(SFMiYa.PARAM_TAB_NAME));
        }
        if (bundle.containsKey("vertical_id")) {
            intent.putExtra("vertical_id", bundle.getString("vertical_id"));
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).startActivityForResult(intent, 1228);
    }

    public final void qLLw0g(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
        cJRRechargePayment.parseJSONObject(str);
        if (dUI84(cJRRechargePayment)) {
            zDWsfFRp(context, cJRRechargePayment, str2);
        } else {
            uYRSwDm(context, cJRRechargePayment, str2);
        }
    }

    public final void rjljd6i(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
        if (bundle.containsKey("data")) {
            cJRRechargePayment.parseJSONObject(bundle.getString("data"));
        }
        q1ORKN(context, cJRRechargePayment, bundle);
    }

    public final void uTIfLNK0(Context context, CJRRechargePayment cJRRechargePayment, Bundle bundle) {
        Intent intent = new Intent(context, (Class<?>) AJRRechargePaymentActivity.class);
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        intent.putExtra("From", bundle.getString("From", "lending"));
        if (bundle.containsKey(SFMiYa.PARAM_TAB_NAME)) {
            intent.putExtra(SFMiYa.PARAM_TAB_NAME, bundle.getString(SFMiYa.PARAM_TAB_NAME));
        }
        if (bundle.containsKey("vertical_id")) {
            intent.putExtra("vertical_id", bundle.getString("vertical_id"));
        }
        intent.putExtra("callback", bundle.getBoolean("callback", false));
        intent.putExtra(PaymentBankConstants.REDIRECT_TO, bundle.getString(PaymentBankConstants.REDIRECT_TO, ""));
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).startActivityForResult(intent, 1228);
    }

    public final void uYRSwDm(Context context, CJRRechargePayment cJRRechargePayment, String str) {
        Intent intent = new Intent(context, (Class<?>) AJRRechargePaymentActivity.class);
        if (TextUtils.isEmpty(cJRRechargePayment.getmTxnToken())) {
            intent.putExtra("nativeSdkEnabled", false);
        } else {
            intent.putExtra("txnToken", cJRRechargePayment.getmTxnToken());
            intent.putExtra("mid", cJRRechargePayment.getMID());
            intent.putExtra("orderid", cJRRechargePayment.getOrderId());
            intent.putExtra("nativeSdkEnabled", true);
            intent.putExtra("price", str);
        }
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        intent.putExtra("IS_FROM_EVENT", true);
        context.startActivity(intent);
    }

    public final void zDWsfFRp(Context context, CJRRechargePayment rechargePayment, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargePayment, "rechargePayment");
        O0DWnU.aXYSYCVY(context, rechargePayment, new C2280AAnYcst(context, rechargePayment, str));
    }

    public final void zPJpxWz(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
        if (bundle.containsKey("data")) {
            cJRRechargePayment.parseJSONObject(bundle.getString("data"));
        }
        if (dUI84(cJRRechargePayment)) {
            eLbhX59K(context, cJRRechargePayment, bundle);
        } else {
            uTIfLNK0(context, cJRRechargePayment, bundle);
        }
    }

    /* JADX INFO: renamed from: ud.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C2280AAnYcst implements FetchPayOptionsListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ CJRRechargePayment vo5p9AUA;

        public C2280AAnYcst(Context context, CJRRechargePayment cJRRechargePayment, String str) {
            this.njNibPNp = context;
            this.vo5p9AUA = cJRRechargePayment;
            this.gmzPK = str;
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onRequestEnd(CJPayMethodResponse cJPayMethodResponse, VpaFetch vpaFetch) {
            PaytmSDK.setResponse(cJPayMethodResponse, vpaFetch);
            AAnYcst.eszJ2B0a.uYRSwDm(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onPaymentOptionsError() {
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onRequestStart() {
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onPaymentOptionsReceived(CJPayMethodResponse cJPayMethodResponse) {
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onVpaReceived(VpaFetch vpaFetch) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class MY3jR implements FetchPayOptionsListener {
        public final /* synthetic */ Bundle gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ CJRRechargePayment vo5p9AUA;

        public MY3jR(Context context, CJRRechargePayment cJRRechargePayment, Bundle bundle) {
            this.njNibPNp = context;
            this.vo5p9AUA = cJRRechargePayment;
            this.gmzPK = bundle;
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onRequestEnd(CJPayMethodResponse cJPayMethodResponse, VpaFetch vpaFetch) {
            PaytmSDK.setResponse(cJPayMethodResponse, vpaFetch);
            AAnYcst.eszJ2B0a.uTIfLNK0(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onPaymentOptionsError() {
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onRequestStart() {
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onPaymentOptionsReceived(CJPayMethodResponse cJPayMethodResponse) {
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onVpaReceived(VpaFetch vpaFetch) {
        }
    }
}
