package easypay.actions;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.google.gson.Gson;
import easypay.entity.AssistMetaData;
import easypay.entity.Operation;
import easypay.listeners.AppCallbacks;
import easypay.listeners.JavaScriptCallBacks;
import easypay.listeners.WebClientListener;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import easypay.manager.EasypayWebViewClient;
import easypay.utils.AssistLogs;
import easypay.utils.d;
import easypay.widget.PinEntryEditText;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 implements WebClientListener, JavaScriptCallBacks, AppCallbacks {
    public boolean fdmP9GD;
    public WebView gmzPK;
    public EasypayWebViewClient njNibPNp;
    public boolean pz7TsV;
    public Activity vo5p9AUA;
    public boolean vskcqLTQ = false;
    public HashMap xINpNt2d;
    public EasypayBrowserFragment zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ String njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements ValueCallback {
            public MY3jR() {
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
                AssistLogs.printLog("JS Injected. Value received:" + str, this);
            }
        }

        public AAnYcst(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AssistLogs.printLog("Injecting Js", this);
            RFQ3AA8.this.gmzPK.evaluateJavascript(this.njNibPNp, new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            if (rfq3aa8.vo5p9AUA != null) {
                rfq3aa8.q1ORKN();
            }
        }
    }

    public RFQ3AA8(Activity activity, WebView webView, EasypayBrowserFragment easypayBrowserFragment, EasypayWebViewClient easypayWebViewClient, HashMap map) {
        if (activity != null) {
            try {
                this.vo5p9AUA = activity;
                this.zYD7SXW6 = easypayBrowserFragment;
                this.gmzPK = webView;
                if (map != null) {
                    this.xINpNt2d = map;
                } else {
                    this.xINpNt2d = new HashMap();
                }
                if (easypayWebViewClient == null) {
                    this.njNibPNp = AssistMerchantDetails.getInstance().getWebClientInstance();
                } else {
                    this.njNibPNp = easypayWebViewClient;
                }
                AssistMerchantDetails.getInstance().getEasyPayHelper().addJsCallListener(this);
                AssistMerchantDetails.getInstance().setListener(this);
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
            }
            EasypayWebViewClient easypayWebViewClient2 = this.njNibPNp;
            if (easypayWebViewClient2 != null) {
                easypayWebViewClient2.addAssistWebClientListener(this);
            }
        }
    }

    private void mTWLV(String str) {
        try {
            EasypayBrowserFragment easypayBrowserFragment = this.zYD7SXW6;
            if (easypayBrowserFragment == null || !easypayBrowserFragment.isResumed()) {
                return;
            }
            AssistLogs.printLog("Show Log Called :Minimizing Assist:" + str, this);
            this.zYD7SXW6.removeAssist();
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1ORKN() {
        if (!this.vo5p9AUA.isFinishing() && AssistMerchantDetails.getInstance().isAdded(this.zYD7SXW6) && !this.fdmP9GD) {
            N1vNRFSd.oZ7qYn().uYRSwDm();
            AssistLogs.printLog("Going to sms inbox for getting otp ", this);
            N1vNRFSd.oZ7qYn().eLbhX59K(AssistMerchantDetails.getInstance().getContext());
        }
        if (this.vo5p9AUA.isFinishing() || !AssistMerchantDetails.getInstance().isAdded(this.zYD7SXW6) || this.fdmP9GD || N1vNRFSd.oZ7qYn().zPJpxWz()) {
            return;
        }
        AssistLogs.printLog("About to fire OTP not detected and broadcast received = " + this.fdmP9GD, this);
        AssistLogs.printLog("OTP not detected ", this);
        AssistMerchantDetails.getInstance().logNewEvents(Constants.TIMESTAMP_OTP_NOT_AUTO_READ, d.zPJpxWz());
        zPJpxWz();
    }

    private void qLLw0g(String str) {
        if (this.gmzPK == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.gmzPK.post(new AAnYcst(str));
    }

    private void rjljd6i(boolean z10, String str) {
        try {
            AssistLogs.printLog("insideSuccessEvent", this);
            AssistLogs.printLog("Logging wrapper page event:" + z10, this);
            if (z10) {
                AssistMerchantDetails.getInstance().setBankPageType(Constants.EXTRA_BANK_PAGE_WRAPPER);
            }
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_WRAPPER_PAGER, z10 + "");
            if (TextUtils.isEmpty(str)) {
                AssistMerchantDetails.getInstance().logNewEvents(Constants.EVENTS_CALLBACK_FUNCTION, "callback function empty ");
            } else {
                AssistMerchantDetails.getInstance().logNewEvents(Constants.EVENTS_CALLBACK_FUNCTION, "callback function passed " + str);
                qLLw0g("javascript:" + str);
            }
            if (z10) {
                this.vskcqLTQ = true;
            } else {
                zDWsfFRp();
            }
            N1vNRFSd.oZ7qYn().uTIfLNK0();
            osx7Pl0E(Constants.SUBMIT_BTN);
            osx7Pl0E(Constants.FILLER_FROM_CODE);
            osx7Pl0E(Constants.RESEND_BTN);
        } catch (Exception e10) {
            AssistLogs.printLog("Any Exception in OTP Flow" + e10.getMessage(), this);
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    private void uTIfLNK0(String str) {
        try {
            AssistLogs.printLog("After Sms :fill otp on assist:isAssistVisible" + this.zYD7SXW6.zigsCJW, this);
            if (this.zYD7SXW6 != null && AssistMerchantDetails.getInstance().isAdded(this.zYD7SXW6)) {
                EasypayBrowserFragment easypayBrowserFragment = this.zYD7SXW6;
                if (easypayBrowserFragment.zigsCJW) {
                    try {
                        easypayBrowserFragment.a(Constants.DETECTED, true);
                        EasypayBrowserFragment easypayBrowserFragment2 = this.zYD7SXW6;
                        if (easypayBrowserFragment2.w8CBmK != null) {
                            easypayBrowserFragment2.b(str);
                            AssistMerchantDetails.getInstance().logNewEvents(Constants.TIMESTAMP_OTP_AUTO_READ, d.zPJpxWz());
                            AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_AUTOFILL_SUCCESS, "true");
                            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_AUTOFILL_SUCCESS, "true");
                            easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(AssistMerchantDetails.getInstance(), Constants.EVENTS_IS_AUTOFILL_SUCCESS);
                        }
                        this.zYD7SXW6.b(this.pz7TsV);
                        return;
                    } catch (Exception e10) {
                        AssistLogs.printError("EXCEPTION", this, e10);
                        return;
                    }
                }
            }
            AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_AUTOFILL_SUCCESS, SDKConstants.FALSE);
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_AUTOFILL_SUCCESS, SDKConstants.FALSE);
        } catch (Exception e11) {
            AssistLogs.printError("EXCEPTION", this, e11);
        }
    }

    private void uYRSwDm(String str) {
        JSONObject jSONObject;
        PinEntryEditText pinEntryEditText = this.zYD7SXW6.w8CBmK;
        if ((pinEntryEditText != null ? pinEntryEditText.getTag() : null) != null) {
            Operation operation = (Operation) this.zYD7SXW6.w8CBmK.getTag();
            try {
                jSONObject = new JSONObject(operation.getActionMetadata());
            } catch (JSONException e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
                jSONObject = null;
            }
            dUI84(((AssistMetaData) new Gson().fromJson(jSONObject != null ? jSONObject.toString() : null, AssistMetaData.class)).getJsField(), operation.getJsTemplate(), str);
        }
    }

    private void zDWsfFRp() {
        try {
            if (this.zYD7SXW6 == null || !AssistMerchantDetails.getInstance().isAdded(this.zYD7SXW6)) {
                return;
            }
            AssistLogs.printLog("Activating otphelper", this);
            this.zYD7SXW6.qCGxj(qu.RFQ3AA8.otpHelper, Boolean.TRUE);
            new Handler().postDelayed(new MY3jR(), 10000L);
        } catch (Exception e10) {
            try {
                AssistLogs.printError("EXCEPTION", this, e10);
            } catch (Exception e11) {
                AssistLogs.printError("EXCEPTION", this, e11);
            }
        }
    }

    private void zPJpxWz() {
        try {
            EasypayBrowserFragment easypayBrowserFragment = this.zYD7SXW6;
            if (easypayBrowserFragment != null && easypayBrowserFragment.isVisible() && AssistMerchantDetails.getInstance().isAdded(this.zYD7SXW6)) {
                this.zYD7SXW6.a(Constants.NOT_DETECTED, true);
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_SMS_DETECTED, SDKConstants.FALSE);
                AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_SMS_DETECTED, SDKConstants.FALSE);
                this.zYD7SXW6.pXVfQS(false);
                EasypayBrowserFragment easypayBrowserFragment2 = this.zYD7SXW6;
                easypayBrowserFragment2.pJRO5 = true;
                easypayBrowserFragment2.n();
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    @Override // easypay.listeners.WebClientListener
    public boolean WcshouldOverrideUrlLoading(WebView webView, Object obj) {
        return false;
    }

    public void dUI84(String str, String str2, String str3) {
        String strReplace = str2.replace(str, str3);
        AssistLogs.printLog("Filler from Code " + strReplace, this);
        qLLw0g(strReplace);
    }

    @Override // easypay.listeners.JavaScriptCallBacks
    public void helperCallBack(String str, String str2, int i10) {
        if (i10 == 300) {
            try {
                this.pz7TsV = true;
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
            }
        }
    }

    public void ivfTYNl(Operation operation) {
        if (AssistMerchantDetails.getInstance().isFragmentPaused() || this.zYD7SXW6.dNE3s) {
            return;
        }
        try {
            if (operation == null) {
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SUBMITTED, SDKConstants.FALSE);
                AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_SUBMITTED, SDKConstants.FALSE);
            } else {
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SUBMITTED, "true");
                AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_SUBMITTED, "true");
                qLLw0g(operation.getJsTemplate());
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public void oZ7qYn(HashMap map) {
        if (map != null) {
            this.xINpNt2d = map;
        }
    }

    public void osx7Pl0E(String str) {
        Operation operation = (Operation) this.xINpNt2d.get(str);
        if (operation == null || TextUtils.isEmpty(operation.getActionMetadata())) {
            return;
        }
        str.getClass();
        if (str.equals(Constants.FILLER_FROM_WEB)) {
            AssistLogs.printLog("New otphelper:FILLER_FROM_WEB", this);
            qLLw0g(operation.getJsTemplate());
        }
    }

    @Override // easypay.listeners.AppCallbacks
    public void smsReceivedCallback(String str, boolean z10) {
        if (!z10) {
            AssistMerchantDetails.getInstance().logNewEvents(Constants.TIMESTAMP_OTP_NOT_AUTO_READ, d.zPJpxWz());
            zPJpxWz();
        } else {
            if (this.vskcqLTQ) {
                uYRSwDm(str);
            }
            this.fdmP9GD = true;
            uTIfLNK0(str);
        }
    }

    @Override // easypay.listeners.JavaScriptCallBacks
    public void uiCallBack(String str, String str2, int i10) {
        try {
            if (i10 == 112) {
                AssistLogs.printLog("Success Event called for wrapper page", this);
                rjljd6i(true, str2);
                return;
            }
            if (i10 == 158) {
                EasypayBrowserFragment easypayBrowserFragment = this.zYD7SXW6;
                if (easypayBrowserFragment != null) {
                    easypayBrowserFragment.c();
                    return;
                }
                return;
            }
            if (i10 == 201) {
                this.vskcqLTQ = true;
                return;
            }
            switch (i10) {
                case 107:
                    AssistLogs.printLog("Success Event called for ACS page", this);
                    rjljd6i(false, "");
                    break;
                case 108:
                    yxejkub(str2);
                    break;
                case 109:
                    mTWLV(str2);
                    break;
                default:
                    switch (i10) {
                        case Constants.EASY_PAY_MINIMIZE_ASSIST /* 221 */:
                            EasypayBrowserFragment easypayBrowserFragment2 = this.zYD7SXW6;
                            if (easypayBrowserFragment2 != null) {
                                easypayBrowserFragment2.minimizeAssist();
                            }
                            break;
                        case 222:
                            EasypayBrowserFragment easypayBrowserFragment3 = this.zYD7SXW6;
                            if (easypayBrowserFragment3 != null) {
                                easypayBrowserFragment3.i();
                            }
                            break;
                        case 223:
                            EasypayBrowserFragment easypayBrowserFragment4 = this.zYD7SXW6;
                            if (easypayBrowserFragment4 != null) {
                                easypayBrowserFragment4.qCGxj(qu.RFQ3AA8.otpHelper, Boolean.TRUE);
                            }
                            break;
                        case 224:
                            EasypayBrowserFragment easypayBrowserFragment5 = this.zYD7SXW6;
                            if (easypayBrowserFragment5 != null) {
                                easypayBrowserFragment5.qCGxj(qu.RFQ3AA8.otpHelper, Boolean.FALSE);
                                this.zYD7SXW6.pXVfQS(false);
                            }
                            break;
                        case Constants.EASY_PAY_GENERIC_CALLBACK /* 225 */:
                            qLLw0g("javascript:" + str2);
                            break;
                    }
                    N1vNRFSd.oZ7qYn().rjljd6i(false);
                    break;
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public void yxejkub(String str) {
        AssistLogs.printLog("OTP value change requested. New Value:" + str, this);
    }

    @Override // easypay.listeners.AppCallbacks
    public void onApiError(String str) {
    }

    @Override // easypay.listeners.AppCallbacks
    public void onNetworkError(String str) {
    }

    @Override // easypay.listeners.AppCallbacks
    public void onTerminateAssistLib(String str) {
    }

    @Override // easypay.listeners.AppCallbacks
    public void smsNotDetected(String str) {
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageFinish(WebView webView, String str) {
    }

    @Override // easypay.listeners.WebClientListener
    public void WcshouldInterceptRequest(WebView webView, String str) {
    }

    @Override // easypay.listeners.AppCallbacks
    public void onSmsReceived(String str, String str2) {
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageStart(WebView webView, String str, Bitmap bitmap) {
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
    }

    @Override // easypay.listeners.WebClientListener
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
    }
}
