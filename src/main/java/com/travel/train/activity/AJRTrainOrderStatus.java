package com.travel.train.activity;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MenuItem;
import android.view.WindowInsetsController;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.window.OnBackInvokedCallback;
import androidx.appcompat.app.ActionBar;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.travel.train.CJRTrainBaseActivity;
import com.travel.train.model.CJRCancelRequest;
import com.travel.train.model.CJRTrainOrderStatus;
import com.travel.train.utils.CJRTrainUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRTrainOrderStatus extends CJRTrainBaseActivity implements PaytmCommonApiListener {
    private Map<String, String> additionalQueryParams;
    private OnBackInvokedCallback backInvokedCallback;
    private String deeplinkData;
    private Handler failedOrderStatusHandler;
    private String mOrderID;
    private String mTransactionId;
    private String osDeeplink;
    private ProgressDialog progressBar;
    private int iretry_count = 1;
    private int mRetryCount = 3;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            CJRTrainUtils.egsKh("irctc_awaiting_status_popup", "no", "back_arrow_button_clicked", "/trains/irctc-awaiting-page", AJRTrainOrderStatus.this);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            AJRTrainOrderStatus.this.checkPGStatus();
        }
    }

    private String addAdditionalQueryParamsToUrl(String str) {
        try {
            Map<String, String> map = this.additionalQueryParams;
            if (map == null || map.isEmpty()) {
                return str;
            }
            this.additionalQueryParams.remove("transaction_id");
            return CJRTrainUtils.zDWsfFRp(str, this.additionalQueryParams);
        } catch (Exception unused) {
            return str;
        }
    }

    private void callCancelRequest(String str) {
        if (isFinishing()) {
            return;
        }
        if (this.mTransactionId == null) {
            launchOrderList();
            return;
        }
        String str2 = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("CancelRequest", "") + "/" + this.mTransactionId + str;
        if (URLUtil.isValidUrl(str2)) {
            String strOsx7Pl0E = CJRTrainUtils.osx7Pl0E(this, p497q7.Lx1jI.eLbhX59K(this, str2));
            if (!p497q7.Lx1jI.eGN7m5(this)) {
                CJRTrainUtils.ydGaB1bU(this, getResources().getString(F9.W7Cnq5.no_connection), getResources().getString(F9.W7Cnq5.no_internet_train));
                return;
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_order_summary_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strOsx7Pl0E).setRequestHeaders(CJRTrainUtils.zPJpxWz(this)).setModel(new CJRCancelRequest()).setPaytmCommonApiListener(this).build();
            cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
            cJRCommonNetworkCallBuild.performNetworkRequest();
            if (isFinishing()) {
                return;
            }
            this.progressBar = ProgressDialog.show(this, getResources().getString(F9.W7Cnq5.please_wait_progress_msg), getResources().getString(F9.W7Cnq5.train_cancelling_request));
        }
    }

    private void checkForDeeplink() {
        CJRHomePageItem cJRHomePageItem;
        if (getIntent() == null || getIntent().getExtras() == null || !getIntent().hasExtra("extra_home_data") || getIntent().getSerializableExtra("extra_home_data") == null || !(getIntent().getSerializableExtra("extra_home_data") instanceof CJRHomePageItem) || (cJRHomePageItem = (CJRHomePageItem) getIntent().getExtras().getSerializable("extra_home_data")) == null) {
            return;
        }
        if (TextUtils.isEmpty(cJRHomePageItem.getURL())) {
            String deeplink = cJRHomePageItem.getDeeplink();
            if (!TextUtils.isEmpty(deeplink)) {
                cJRHomePageItem.setUrl(deeplink);
            }
        } else {
            String queryParameter = Uri.parse(cJRHomePageItem.getURL()).buildUpon().build().getQueryParameter("url");
            if (!TextUtils.isEmpty(queryParameter)) {
                cJRHomePageItem.setUrl(queryParameter);
            }
        }
        if (TextUtils.isEmpty(cJRHomePageItem.getURL())) {
            return;
        }
        Uri uri = Uri.parse(cJRHomePageItem.getURL());
        if (!TextUtils.isEmpty(uri.getQueryParameter("transaction_id"))) {
            this.mTransactionId = uri.getQueryParameter("transaction_id");
        }
        if (!TextUtils.isEmpty(uri.getQueryParameter("order_id"))) {
            this.mOrderID = uri.getQueryParameter("order_id");
        }
        Map<String, String> mapMTWLV = CJRTrainUtils.mTWLV(cJRHomePageItem.getURL());
        this.additionalQueryParams = mapMTWLV;
        if (mapMTWLV.isEmpty() || !this.additionalQueryParams.containsKey("data")) {
            return;
        }
        this.deeplinkData = this.additionalQueryParams.get("data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPGStatus() {
        String str = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("PaymentConfirmation", "") + this.mTransactionId;
        if (URLUtil.isValidUrl(str)) {
            String strOsx7Pl0E = CJRTrainUtils.osx7Pl0E(this, p497q7.Lx1jI.eLbhX59K(this, addAdditionalQueryParamsToUrl(str)));
            if (!p497q7.Lx1jI.eGN7m5(this)) {
                showSearchApiNetworkDialog();
                return;
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_order_summary_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strOsx7Pl0E).setRequestHeaders(CJRTrainUtils.zPJpxWz(this)).setModel(new CJRTrainOrderStatus()).setPaytmCommonApiListener(this).build();
            cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: displayCancelDialog, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$0() {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(getResources().getString(F9.W7Cnq5.train_cancel_transaction));
            builder.setMessage(getResources().getString(F9.W7Cnq5.train_cancel_transaction_message));
            builder.setPositiveButton(getResources().getString(F9.W7Cnq5.yes), new DialogInterface.OnClickListener() { // from class: com.travel.train.activity.QChIE25g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.njNibPNp.lambda$displayCancelDialog$1(dialogInterface, i10);
                }
            });
            builder.setNegativeButton(getResources().getString(F9.W7Cnq5.f57no), new AAnYcst());
            builder.setCancelable(false);
            builder.show();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void getDetailsFromIntent() {
        this.mOrderID = getIntent().getStringExtra("order_id");
        this.mTransactionId = (String) getIntent().getSerializableExtra("transaction_id");
    }

    private Map<String, Object> getUtmParamsMap() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.deeplinkData)) {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(this.deeplinkData, 2)));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.startsWith(p497q7.SFMiYa.UTM_PREFIX)) {
                        map.put(next, jSONObject.get(next));
                    }
                }
            } catch (JSONException unused) {
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayCancelDialog$1(DialogInterface dialogInterface, int i10) {
        CJRTrainUtils.egsKh("irctc_awaiting_status_popup", "yes", "back_arrow_button_clicked", "/trains/irctc-awaiting-page", this);
        dialogInterface.dismiss();
        callCancelRequest("?backButton=Y");
    }

    private void launchOrderList() {
        HashMap map = new HashMap();
        map.put("From", "Payment");
        map.put("source", "IRCTC Awaiting Page");
        if (!TextUtils.isEmpty(this.deeplinkData)) {
            map.put("data", this.deeplinkData);
        }
        CJRTrainUtils.eImdmIyv(this, this.osDeeplink, this.mOrderID, map);
        finish();
    }

    private void setStatusBarProperties() {
        if (Build.VERSION.SDK_INT < 30) {
            getWindow().getDecorView().setSystemUiVisibility(8448);
            return;
        }
        WindowInsetsController insetsController = getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.setSystemBarsAppearance(8, 8);
        }
    }

    private void showSearchApiNetworkDialog() {
        if (isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(F9.W7Cnq5.no_connection));
        builder.setMessage(getResources().getString(F9.W7Cnq5.no_internet_train));
        builder.setPositiveButton(getResources().getString(F9.W7Cnq5.network_retry_yes), new MY3jR());
        builder.show();
    }

    @Override // com.travel.train.CJRTrainBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        com.travel.train.utils.SFMiYa.eLbhX59K(context);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        ProgressDialog progressDialog = this.progressBar;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.progressBar.dismiss();
        }
        launchOrderList();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        if (!(iJRPaytmDataModel instanceof CJRTrainOrderStatus)) {
            if (iJRPaytmDataModel instanceof CJRCancelRequest) {
                if (this.progressBar.isShowing()) {
                    this.progressBar.dismiss();
                }
                launchOrderList();
                return;
            }
            return;
        }
        CJRTrainOrderStatus cJRTrainOrderStatus = (CJRTrainOrderStatus) iJRPaytmDataModel;
        if (cJRTrainOrderStatus.getOrderStatusBody() == null || cJRTrainOrderStatus.getOrderStatusBody().getOrderPaymentStatus() == null || cJRTrainOrderStatus.getOrderStatusBody().getOrderPaymentStatus().getPaymentStatus() == null) {
            return;
        }
        this.osDeeplink = cJRTrainOrderStatus.getOrderStatusBody().getOsDeeplink();
        if (!cJRTrainOrderStatus.getOrderStatusBody().getOrderPaymentStatus().getPaymentStatus().equalsIgnoreCase("SUCCESS") || cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect() == null) {
            if (!cJRTrainOrderStatus.getOrderStatusBody().getOrderPaymentStatus().getPaymentStatus().equalsIgnoreCase("PROCESSING") && !cJRTrainOrderStatus.getOrderStatusBody().getOrderPaymentStatus().getPaymentStatus().equalsIgnoreCase("PENDING")) {
                if (cJRTrainOrderStatus.getOrderStatusBody().getOrderPaymentStatus().getPaymentStatus().equalsIgnoreCase("FAILED")) {
                    CJRTrainUtils.egsKh("irctc_awaiting_status_popup", null, "payment_failed", "/trains/irctc-awaiting-page", this);
                    launchOrderList();
                    return;
                }
                return;
            }
            int i10 = this.iretry_count + 1;
            this.iretry_count = i10;
            if (i10 > this.mRetryCount) {
                CJRTrainUtils.egsKh("irctc_awaiting_status_popup", null, "cancelled_after_retry_attempts", "/trains/irctc-awaiting-page", this);
                callCancelRequest("?paymentPending=Y");
                return;
            } else {
                try {
                    Handler handler = new Handler();
                    this.failedOrderStatusHandler = handler;
                    handler.postDelayed(new Runnable() { // from class: com.travel.train.activity.UvR31Td
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.checkPGStatus();
                        }
                    }, 10000L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
        Intent intent = new Intent(this, (Class<?>) AJRTrainLoginActivity.class);
        intent.putExtra(p497q7.SFMiYa.IRCTC_REDIRECT, cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect());
        intent.putExtra("order_id", this.mOrderID);
        intent.putExtra("transaction_id", this.mTransactionId);
        intent.putExtra("irctc_login_page_error_card", cJRTrainOrderStatus.getOrderStatusBody().getErrorCard());
        intent.putExtra("intent_extra_irctc_user_id", cJRTrainOrderStatus.getOrderStatusBody().getmIrctcUserId());
        intent.putExtra("intent_extra_irctc_user_mobile_number", cJRTrainOrderStatus.getOrderStatusBody().getMobile());
        intent.putExtra("intent_extra_user_email_id", cJRTrainOrderStatus.getOrderStatusBody().getEmail());
        intent.putExtra("intent_extra_os_deeplink", this.osDeeplink);
        intent.putExtra("intent_extra_irctc_signup_deeplink", cJRTrainOrderStatus.getOrderStatusBody().getIrctcSignUpDeeplink());
        intent.putExtra("intent_extra_url_matching_text", cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect().getUrlMatchingText());
        if (!TextUtils.isEmpty(this.deeplinkData)) {
            intent.putExtra("intent_extra_irctc_deeplink_data", this.deeplinkData);
        }
        Map<String, Object> utmParamsMap = getUtmParamsMap();
        if (utmParamsMap != null && !utmParamsMap.isEmpty()) {
            intent.putExtra("intent_extra_utm_param_map", new Gson().toJson(utmParamsMap));
        }
        if (cJRTrainOrderStatus.getOrderStatusBody().getEventData() != null) {
            intent.putExtra("intent_extra_event_data", new Gson().toJson((JsonElement) cJRTrainOrderStatus.getOrderStatusBody().getEventData()));
        }
        if (cJRTrainOrderStatus.getOrderStatusBody().getAutofillPasswordConfig() != null) {
            intent.putExtra("intent_extra_autofill_password_config", new Gson().toJson(cJRTrainOrderStatus.getOrderStatusBody().getAutofillPasswordConfig()));
        }
        if (cJRTrainOrderStatus.getOrderStatusBody().getNativeButtons() != null) {
            intent.putExtra("intent_extra_native_buttons_config", new Gson().toJson(cJRTrainOrderStatus.getOrderStatusBody().getNativeButtons()));
        }
        startActivity(intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        lambda$onCreate$0();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(F9.XbU7b.pre_t_activity_train_bookin_confirmation);
        setStatusBarProperties();
        if (getSupportActionBar() != null) {
            getSupportActionBar().sMxPLer(true);
            getSupportActionBar().gA0EO(true);
            ActionBar supportActionBar = getSupportActionBar();
            int i10 = F9.LNd998w.pre_t_no_home;
            supportActionBar.z3luKc(i10);
            getSupportActionBar().fk0tr(i10);
            getSupportActionBar().d3penA(F9.W7Cnq5.train_confirmation);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            this.backInvokedCallback = new OnBackInvokedCallback() { // from class: com.travel.train.activity.O0DWnU
                public final void onBackInvoked() {
                    this.eszJ2B0a.lambda$onCreate$0();
                }
            };
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.backInvokedCallback);
        }
        com.travel.train.utils.VVpVRy.ivfTYNl((ImageView) findViewById(F9.N1vNRFSd.irctc_logo), "irctc_logo_1.png", false, false, com.travel.train.utils.W7Cnq5.MY3jR.V1);
        int appManagerIntegerValue = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerIntegerValue("trainOrderStatusRetryCount", 0);
        if (appManagerIntegerValue > 0) {
            this.mRetryCount = appManagerIntegerValue;
        }
        getDetailsFromIntent();
        checkForDeeplink();
        checkPGStatus();
        CJRTrainUtils.ceTXybVl("irctc_awaiting_status_popup", null, null, null, null, null, null, "screen_loaded", "/trains/irctc-awaiting-page", this, getUtmParamsMap());
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Handler handler = this.failedOrderStatusHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (Build.VERSION.SDK_INT >= 33 && this.backInvokedCallback != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.backInvokedCallback);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
