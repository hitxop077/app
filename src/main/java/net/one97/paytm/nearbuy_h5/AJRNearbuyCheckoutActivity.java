package net.one97.paytm.nearbuy_h5;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ProgressBar;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.GzipUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.R;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.base.BaseActivity;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.UvR31Td;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AJRNearbuyCheckoutActivity extends BaseActivity {
    private static final String TAG = "AJRNearbuyCheckoutActivity";
    private ProgressBar progressBar;
    private String receivedData;
    private boolean isCheckoutInProgress = false;
    private boolean isFastForward = false;
    private boolean hasEnoughBalance = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ JSONObject njNibPNp;

        public AAnYcst(JSONObject jSONObject) {
            this.njNibPNp = jSONObject;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            AJRNearbuyCheckoutActivity.this.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            try {
                if (iJRPaytmDataModel instanceof p200gg.AAnYcst) {
                    String str = iJRPaytmDataModel.getNetworkResponse().headers.get("Content-Encoding");
                    AJRNearbuyCheckoutActivity.this.getWalletTokenAndCheckout(this.njNibPNp, new JSONObject((TextUtils.isEmpty(str) || !"gzip".equalsIgnoreCase(str)) ? new String(iJRPaytmDataModel.getNetworkResponse().data) : GzipUtils.convertString(GzipUtils.convertReader(iJRPaytmDataModel.getNetworkResponse().data))));
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements PaytmCommonApiListener {
        public LNd998w() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            AJRNearbuyCheckoutActivity.this.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            try {
                if (iJRPaytmDataModel instanceof CJRRechargePayment) {
                    AJRNearbuyCheckoutActivity.this.handleCheckoutResponse((CJRRechargePayment) iJRPaytmDataModel);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public MY3jR() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            AJRNearbuyCheckoutActivity.this.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            try {
                if (iJRPaytmDataModel instanceof p200gg.AAnYcst) {
                    String str = iJRPaytmDataModel.getNetworkResponse().headers.get("Content-Encoding");
                    AJRNearbuyCheckoutActivity.this.handleVerificationResponse(new JSONObject((TextUtils.isEmpty(str) || !"gzip".equalsIgnoreCase(str)) ? new String(iJRPaytmDataModel.getNetworkResponse().data) : GzipUtils.convertString(GzipUtils.convertReader(iJRPaytmDataModel.getNetworkResponse().data))));
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ JSONObject njNibPNp;
        public final /* synthetic */ JSONObject vo5p9AUA;

        public RFQ3AA8(JSONObject jSONObject, JSONObject jSONObject2) {
            this.njNibPNp = jSONObject;
            this.vo5p9AUA = jSONObject2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            AJRNearbuyCheckoutActivity.this.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRPGTokenList) {
                AJRNearbuyCheckoutActivity.this.handleWalletTokenResponse((CJRPGTokenList) iJRPaytmDataModel, this.njNibPNp, this.vo5p9AUA);
            }
        }
    }

    private String appendPGWithdrawParam(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        double d10;
        double d11;
        if (this.isFastForward && jSONObject2 != null) {
            try {
                d10 = jSONObject2.getJSONObject("response").getDouble("amount");
                d11 = Double.parseDouble(jSONObject.getString("final_price"));
            } catch (Exception unused) {
                d10 = -1.0d;
                d11 = 0.0d;
            }
            if (d10 > 0.0d && d11 <= d10) {
                this.hasEnoughBalance = true;
                return str + "&withdraw=1";
            }
        }
        return str + "&native_withdraw=1";
    }

    private String constructCheckoutUrl(String str, Map<String, String> map) {
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            Map<String, String> mapZDWsfFRp = Bv3FS.zDWsfFRp(this, false);
            populateRequestQueryParams(str, builderBuildUpon, map);
            if (mapZDWsfFRp != null) {
                populateRequestQueryParams(str, builderBuildUpon, mapZDWsfFRp);
            }
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private String constructSignatureUrl(String str, String str2, Map<String, String> map) {
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
            Map<String, String> mapZDWsfFRp = Bv3FS.zDWsfFRp(this, false);
            populateRequestQueryParams(str, builderBuildUpon, map);
            if (mapZDWsfFRp != null) {
                populateRequestQueryParams(str, builderBuildUpon, mapZDWsfFRp);
            }
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private void doApiCallForDealExpressCheckout(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        String strOptString = jSONObject.optString("place_order_url", "");
        HashMap map = new HashMap();
        map.put(SFMiYa.KEY_WALLET_TOKEN, str);
        map.put("client_id", "nearbuy");
        String string = jSONObject.toString();
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(new HashMap(), this);
        if (!TextUtils.isEmpty(str)) {
            mapAXYSYCVY.put(SFMiYa.KEY_WALLET_TOKEN, str);
        }
        mapAXYSYCVY.put("Content-Type", "application/json");
        new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.EDUCATION).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(AJRNearbuyCheckoutActivity.class.getSimpleName()).setRequestHeaders(mapAXYSYCVY).setRequestQueryParamsMap(map).setRequestBody(string).setUrl(appendPGWithdrawParam(jSONObject, jSONObject2, Lx1jI.iH2Sq1o7(constructCheckoutUrl(strOptString, map), constructSignatureUrl(strOptString, jSONObject.optString("signature_url", ""), map), "POST"))).setModel(new CJRRechargePayment()).setPaytmCommonApiListener(new LNd998w()).build().performNetworkRequest();
    }

    private void doApiCallLoginRequest() {
        startActivityForResult(new Intent(this, (Class<?>) AJRAuthActivity.class), 111);
    }

    private void doApiCallVerificationApi(String str) {
        String strBzHsCEa = Lx1jI.bzHsCEa();
        String strJAMNa31d = Lx1jI.jAMNa31d(Bv3FS.osx7Pl0E(GTMLoader.pGHyP().mO2eijT("nearbuyCartVerify"), this) + "&token_type=oauth&client_id=" + strBzHsCEa + "&networktype=" + p497q7.LNd998w.z3luKc(this), "POST");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("accept-encoding", "deflate");
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(map, this);
        new JSONObject();
        try {
            new JSONObject(str);
        } catch (JSONException unused) {
        }
        showProgress();
        this.isCheckoutInProgress = true;
        new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.EDUCATION).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(AJRNearbuyCheckoutActivity.class.getSimpleName()).setRequestBody(this.receivedData).setRequestHeaders(mapAXYSYCVY).setUrl(strJAMNa31d).setModel(new p200gg.AAnYcst()).setPaytmCommonApiListener(new MY3jR()).build().performNetworkRequest();
    }

    private void finishProgress() {
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        this.isCheckoutInProgress = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getWalletTokenAndCheckout(JSONObject jSONObject, JSONObject jSONObject2) {
        O0DWnU.zPJpxWz(this, new RFQ3AA8(jSONObject, jSONObject2), CJRCommonNetworkCall.VerticalId.EDUCATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCheckoutResponse(CJRRechargePayment cJRRechargePayment) {
        if (cJRRechargePayment == null || !"SUCCESS".equalsIgnoreCase(cJRRechargePayment.getStatus())) {
            showUnknownApiErrorAlert();
        } else if (this.hasEnoughBalance && this.isFastForward && !TextUtils.isEmpty(cJRRechargePayment.getOrderId())) {
            p200gg.MY3jR.eszJ2B0a.zDWsfFRp(this, "https://paytmmall.com/shop/summary/" + cJRRechargePayment.getOrderId());
            if (!isFinishing()) {
                finish();
            }
        } else {
            startPaymentActivity(cJRRechargePayment);
        }
        finishProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        finishProgress();
        if (i10 == 401 || i10 == 410) {
            UvR31Td.eTQUrp(this, null, null, null);
            finish();
        } else if (TextUtils.isEmpty(networkCustomError.getAlertTitle()) || TextUtils.isEmpty(networkCustomError.getAlertMessage())) {
            showUnknownApiErrorAlert();
        } else {
            Lx1jI.iu8f9oI(this, networkCustomError.getAlertTitle(), networkCustomError.getAlertMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleVerificationResponse(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("status");
            JSONObject jSONObject3 = jSONObject.getJSONObject("cart");
            if (jSONObject3 != null && jSONObject2 != null) {
                String strOptString = jSONObject3.optString("promostatus", "");
                String strOptString2 = jSONObject3.optString("promofailuretext", "");
                if ("failure".equalsIgnoreCase(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    onPromoAppliedError(strOptString2);
                    finishProgress();
                    return;
                }
                String strOptString3 = jSONObject2.optString("result", "");
                String strOptString4 = jSONObject3.optString("place_order_url", "");
                if (!"SUCCESS".equalsIgnoreCase(strOptString3) || TextUtils.isEmpty(strOptString4)) {
                    showUnknownApiErrorAlert();
                    finishProgress();
                    return;
                } else if (this.isFastForward) {
                    walletBalanceApiCall(jSONObject3);
                    return;
                } else {
                    getWalletTokenAndCheckout(jSONObject3, null);
                    return;
                }
            }
            showUnknownApiErrorAlert();
            finishProgress();
        } catch (JSONException unused) {
            finishProgress();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWalletTokenResponse(CJRPGTokenList cJRPGTokenList, JSONObject jSONObject, JSONObject jSONObject2) {
        String strOsx7Pl0E = O0DWnU.osx7Pl0E(cJRPGTokenList);
        if (!TextUtils.isEmpty(strOsx7Pl0E)) {
            doApiCallForDealExpressCheckout(jSONObject, jSONObject2, strOsx7Pl0E);
        } else {
            finishProgress();
            Lx1jI.iu8f9oI(this, getString(R.string.error), getString(R.string.oops_something_went_wrong));
        }
    }

    private void onPromoAppliedError(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "Aw snap! Looks like this promo code is not valid. Please check.";
        }
        Lx1jI.iu8f9oI(this, getString(R.string.error), str);
    }

    private void populateRequestQueryParams(String str, Uri.Builder builder, Map<String, String> map) {
        if (builder == null || map == null) {
            return;
        }
        Set<String> setKeySet = map.keySet();
        Set<String> queryParameterNames = Uri.parse(str).getQueryParameterNames();
        for (String str2 : setKeySet) {
            if (TextUtils.isEmpty(str2) || !str2.equalsIgnoreCase("sso_token")) {
                if (queryParameterNames == null || !queryParameterNames.contains(str2)) {
                    builder.appendQueryParameter(str2, URLEncoder.encode(map.get(str2)));
                }
            }
        }
    }

    private void showProgress() {
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
    }

    private void showUnknownApiErrorAlert() {
        Lx1jI.iu8f9oI(this, getString(R.string.error), getString(R.string.oops_something_went_wrong));
    }

    private void startPaymentActivity(CJRRechargePayment cJRRechargePayment) {
        Intent intent = new Intent(this, (Class<?>) AJRRechargePaymentActivity.class);
        p200gg.MY3jR.eszJ2B0a.eLbhX59K(cJRRechargePayment, intent);
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        intent.putExtra("From", "Shopping_cart");
        startActivity(intent);
        finish();
    }

    private void walletBalanceApiCall(JSONObject jSONObject) {
        p497q7.LNd998w.rCZ0V(TAG, "walletBalanceApiCall");
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(GTMLoader.pGHyP().kHUok5hr(SDKConstants.CTA_ID_CHECK_BALANCE, ""), this);
        HashMap map = new HashMap();
        map.put("ssotoken", O0DWnU.oZ7qYn(this));
        new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.EDUCATION).setType(CJRCommonNetworkCall.MethodType.GET).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(AJRNearbuyCheckoutActivity.class.getSimpleName()).setRequestHeaders(map).setUrl(strOsx7Pl0E).setModel(new p200gg.AAnYcst()).setPaytmCommonApiListener(new AAnYcst(jSONObject)).build().performNetworkRequest();
    }

    @Override // net.one97.paytm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // net.one97.paytm.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 111) {
            if (i11 != -1) {
                finish();
                return;
            }
            String str = this.receivedData;
            if (str != null) {
                doApiCallVerificationApi(str);
                return;
            } else {
                showUnknownApiErrorAlert();
                return;
            }
        }
        if (i10 == 112) {
            if (i11 == -1 && !intent.getBooleanExtra("CANCELLED", false)) {
                p200gg.MY3jR.eszJ2B0a.zDWsfFRp(this, "https://paytmmall.com/shop/summary/" + intent.getStringExtra("order_id"));
            }
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isCheckoutInProgress) {
            return;
        }
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT < 26) {
            setRequestedOrientation(1);
        }
        super.onCreate(bundle);
        setContentView(R.layout.nearbuy_checkout);
        try {
            getSupportActionBar().uTIfLNK0();
        } catch (Exception e10) {
            e10.getMessage();
        }
        this.progressBar = (ProgressBar) findViewById(R.id.progress);
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("data");
            this.receivedData = stringExtra;
            if (stringExtra != null) {
                try {
                    this.isFastForward = new JSONObject(this.receivedData).getBoolean(SFMiYa.KEY_IS_FAST_FORWARD);
                } catch (JSONException unused) {
                }
            }
            if (p497q7.LNd998w.iQPti(this)) {
                doApiCallVerificationApi(this.receivedData);
            } else {
                doApiCallLoginRequest();
            }
        }
    }
}
