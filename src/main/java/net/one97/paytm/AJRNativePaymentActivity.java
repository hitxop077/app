package net.one97.paytm;

import Jk.lHPv.dmEsJK;
import Jq.nWf.npHpAFFKC;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J+\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lnet/one97/paytm/AJRNativePaymentActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "kbvYIwF", "", "jsCheckoutData", "nimiGA", "(Ljava/lang/String;)V", "ldrPnFf5", "Lorg/json/JSONObject;", "initTxtData", "fetchPayOptionData", "type", "z4RQA", "(Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/String;)V", "njNibPNp", "(Landroid/content/Intent;I)V", "Ljava/lang/String;", "mWebAppInvokeOrderId", "vo5p9AUA", "I", "REQUEST_CODE", "gmzPK", "zYD7SXW6", "Lorg/json/JSONObject;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRNativePaymentActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String data;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String mWebAppInvokeOrderId = "mWebAppInvokeOrderId";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int REQUEST_CODE = 100;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public JSONObject initTxtData;

    public final void kbvYIwF() {
        Intent intent = new Intent(this, (Class<?>) AJRPGAppLinkLauncherActivity.class);
        intent.putExtra("nativeSdkEnabled", true);
        intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, true);
        intent.putExtra("applink_intent_data", getIntent().getDataString());
        intent.putExtra("applink_uri_data", getIntent().getData());
        intent.putExtra("checkout_product", "mweb");
        intent.putExtra(p497q7.SFMiYa.EXTRA_OAUTH_APP_PUSHED_BG_TIMER, PaytmActivity.INSTANCE.aXYSYCVY());
        intent.addFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        intent.addFlags(268435456);
        if (getIntent().getDataString() != null) {
            startActivityForResult(intent, this.REQUEST_CODE);
        }
    }

    public final void nimiGA(String jsCheckoutData) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsCheckoutData);
        String strOptString = jSONObject.optString("type");
        this.initTxtData = jSONObject.getJSONObject("initTxnData");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("fetchPayOption");
        JSONObject jSONObject2 = this.initTxtData;
        JSONObject jSONObject3 = null;
        if (jSONObject2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initTxtData");
            jSONObject2 = null;
        }
        if (jSONObject2.has(SDKConstants.KEY_LINKID)) {
            JSONObject jSONObject4 = this.initTxtData;
            if (jSONObject4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initTxtData");
                jSONObject4 = null;
            }
            if (jSONObject4.has(SDKConstants.KEY_LINK_NAME)) {
                ldrPnFf5();
                return;
            }
        }
        JSONObject jSONObject5 = this.initTxtData;
        if (jSONObject5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initTxtData");
        } else {
            jSONObject3 = jSONObject5;
        }
        z4RQA(jSONObject3, jSONObjectOptJSONObject, strOptString);
    }

    public final void njNibPNp(Intent data, int resultCode) throws JSONException {
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        String str = SDKConstants.RESPONSE;
        jSONObject.put(str, data != null ? data.getStringExtra(str) : null);
        jSONObject.put(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, data != null ? data.getStringExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message) : null);
        Bundle bundle = new Bundle();
        bundle.putString("methodName", getResources().getStringArray(R.array.method_names)[0]);
        bundle.putString(p497q7.SFMiYa.KEY_DETAILS, jSONObject.toString());
        intent.putExtras(bundle);
        setResult(resultCode, intent);
        finishAndRemoveTask();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws JSONException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.REQUEST_CODE) {
            njNibPNp(data, resultCode);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws JSONException {
        String stringExtra;
        super.onCreate(savedInstanceState);
        setRequestedOrientation(Build.VERSION.SDK_INT == 26 ? -1 : 1);
        Bundle extras = getIntent().getExtras();
        if (extras == null || (stringExtra = extras.getString("data")) == null) {
            stringExtra = getIntent().getStringExtra("data");
        }
        this.data = stringExtra;
        if (stringExtra != null) {
            nimiGA(String.valueOf(stringExtra));
        } else {
            kbvYIwF();
        }
    }

    public final void ldrPnFf5() {
        JSONObject jSONObject = this.initTxtData;
        JSONObject jSONObject2 = null;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initTxtData");
            jSONObject = null;
        }
        String strOptString = jSONObject.optString(SDKConstants.KEY_LINKID);
        JSONObject jSONObject3 = this.initTxtData;
        if (jSONObject3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initTxtData");
            jSONObject3 = null;
        }
        String strOptString2 = jSONObject3.optString(SDKConstants.KEY_LINK_NAME);
        JSONObject jSONObject4 = this.initTxtData;
        if (jSONObject4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initTxtData");
            jSONObject4 = null;
        }
        String strOptString3 = jSONObject4.optString("orderId", "");
        JSONObject jSONObject5 = this.initTxtData;
        if (jSONObject5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initTxtData");
            jSONObject5 = null;
        }
        String strOptString4 = jSONObject5.optString("txnToken", "");
        JSONObject jSONObject6 = this.initTxtData;
        if (jSONObject6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initTxtData");
        } else {
            jSONObject2 = jSONObject6;
        }
        String strOptString5 = jSONObject2.optString("amount", "");
        Intent intent = new Intent(this, (Class<?>) AJRRechargePaymentActivity.class);
        intent.putExtra("nativeSdkEnabled", true);
        intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, true);
        intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_TRANSPARENT_INVOKE, true);
        intent.putExtra("isLinkPayment", true);
        intent.putExtra(npHpAFFKC.cQZjbt, "mweb");
        intent.putExtra(SDKConstants.KEY_LINKID, strOptString);
        intent.putExtra(SDKConstants.KEY_LINK_NAME, strOptString2);
        intent.putExtra("price", strOptString5);
        intent.putExtra("orderid", strOptString3);
        intent.putExtra("txnToken", strOptString4);
        intent.putExtra(SDKConstants.KEY_IS_LINK_PAYMENT_FROM_JS_CHECKOUT, true);
        startActivityForResult(intent, this.REQUEST_CODE);
    }

    public final void z4RQA(JSONObject initTxtData, JSONObject fetchPayOptionData, String type) throws JSONException {
        String strOptString = initTxtData.optString("mid", "");
        String strOptString2 = initTxtData.optString("orderId", "");
        String strOptString3 = initTxtData.optString("txnToken", "");
        String strOptString4 = initTxtData.optString("amount", "");
        Intent intent = new Intent(this, (Class<?>) AJRRechargePaymentActivity.class);
        intent.putExtra("amount", strOptString4);
        intent.putExtra("price", strOptString4);
        intent.putExtra("orderid", strOptString2);
        intent.putExtra("txnToken", strOptString3);
        intent.putExtra("mid", strOptString);
        intent.putExtra(ScanNPayPaymentsConstants.PAYMENT_MODE, 2);
        intent.putExtra("checkout_product", "mweb");
        String str = dmEsJK.AKLY;
        intent.putExtra(str, true);
        intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_TRANSPARENT_INVOKE, true);
        intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, true);
        if (type == null || !type.equals("FULL_APP_INVOKE")) {
            njNibPNp(null, 0);
        } else {
            Bundle bundle = new Bundle();
            bundle.putBoolean(str, true);
            bundle.putString("orderid", strOptString2);
            bundle.putString("txnToken", strOptString3);
            bundle.putString("mid", strOptString);
            bundle.putDouble("nativeSdkForMerchantAmount", AmountFormatUtils.parseDouble(strOptString4));
            Intrinsics.checkNotNull(intent.putExtra(ScanNPayPaymentsConstants.MERCHANT_DATA, bundle));
        }
        startActivityForResult(intent, this.REQUEST_CODE);
    }
}
