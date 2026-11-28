package easypay.actions;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.CheckBox;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import easypay.entity.AssistDetailsResponse;
import easypay.entity.Operation;
import easypay.listeners.JavaScriptCallBacks;
import easypay.listeners.WebClientListener;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import easypay.utils.AssistLogs;
import easypay.utils.d;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class b implements WebClientListener, JavaScriptCallBacks {
    public EasypayBrowserFragment fdmP9GD;
    public easypay.utils.RFQ3AA8 i2VlO;
    public HashMap njNibPNp;
    public Operation pz7TsV;
    public String vo5p9AUA;
    public StringBuilder vskcqLTQ;
    public WebView xINpNt2d;
    public CheckBox zYD7SXW6;
    public Gson zigsCJW;
    public boolean gmzPK = false;
    public int dNE3s = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            HashMap map = bVar.njNibPNp;
            if (map != null) {
                bVar.q1ORKN(Constants.PASSWORD_FINDER, (Operation) map.get(Constants.PASSWORD_FINDER));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ String njNibPNp;

        /* JADX INFO: renamed from: easypay.actions.b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1345MY3jR implements ValueCallback {
            public C1345MY3jR() {
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
                AssistLogs.printLog("JS Injected. Value received:" + str, this);
            }
        }

        public MY3jR(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AssistLogs.printLog("Injecting JS", this);
            b.this.xINpNt2d.evaluateJavascript(this.njNibPNp, new C1345MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class a implements Runnable {

        /* JADX INFO: renamed from: easypay.actions.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1346a extends TypeToken<HashMap<String, ArrayList<String>>> {
            public C1346a() {
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = b.this.i2VlO.getString(Constants.USER_ID_NET_BANK_KEY, "");
            AssistLogs.printLog("inside fetch USerID" + string, this);
            try {
                HashMap map = (HashMap) new Gson().fromJson(string, new C1346a().getType());
                if (b.this.fdmP9GD == null || map == null) {
                    return;
                }
                AssistLogs.printLog("inside fetch USerID", this);
                ArrayList arrayList = (ArrayList) map.get(b.this.vo5p9AUA);
                if (arrayList != null) {
                    b.this.dNE3s = arrayList.size();
                    int i10 = b.this.dNE3s;
                    if (i10 > 0) {
                        b.this.fdmP9GD.a((String) arrayList.get(i10 - 1));
                        b bVar = b.this;
                        int i11 = bVar.dNE3s;
                        if (i11 > 1) {
                            bVar.fdmP9GD.jMuFaJ(i11, true);
                            b.this.fdmP9GD.h8vFiYqL(true);
                            b.this.fdmP9GD.qi41xwp(arrayList);
                        } else {
                            bVar.fdmP9GD.jMuFaJ(i11, false);
                            b.this.fdmP9GD.h8vFiYqL(false);
                        }
                        b bVar2 = b.this;
                        bVar2.qLLw0g((String) arrayList.get(bVar2.dNE3s - 1));
                        b.this.fdmP9GD.e();
                    }
                }
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
            }
        }
    }

    public b(HashMap map, WebView webView, Activity activity, AssistDetailsResponse assistDetailsResponse) {
        AssistMerchantDetails assistMerchantDetails;
        String url;
        if (map != null) {
            try {
                this.njNibPNp = map;
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
                return;
            }
        }
        if (assistDetailsResponse != null) {
            this.vo5p9AUA = assistDetailsResponse.getBank();
        }
        this.xINpNt2d = webView;
        this.zYD7SXW6 = (CheckBox) activity.findViewById(qu.RFQ3AA8.cb_nb_userId);
        AssistMerchantDetails.getInstance().getEasyPayHelper().addJsCallListener(this);
        this.fdmP9GD = AssistMerchantDetails.getInstance().getFragment();
        AssistMerchantDetails.getInstance().getWebClientInstance().addAssistWebClientListener(this);
        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_NET_BANKING, "true");
        boolean zIsEmpty = TextUtils.isEmpty(webView.getUrl());
        String str = Constants.EVENTS_NB_PAGE_URL;
        if (zIsEmpty) {
            assistMerchantDetails = AssistMerchantDetails.getInstance();
            url = "URl Not supported|couldnot invoke netbaking asssist";
        } else {
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_NB_PAGE_URL, webView.getUrl());
            assistMerchantDetails = AssistMerchantDetails.getInstance();
            str = Constants.EVENTS_ACS_URL;
            url = webView.getUrl();
        }
        assistMerchantDetails.setEventInEventMap(str, url);
        this.vskcqLTQ = new StringBuilder();
        this.fdmP9GD.c(true);
        this.i2VlO = new easypay.utils.RFQ3AA8(activity.getApplicationContext(), "PaytmAsist");
        this.zigsCJW = new Gson();
    }

    private void mTWLV(String str) {
        String str2;
        try {
            if (this.xINpNt2d != null && !TextUtils.isEmpty(str)) {
                this.xINpNt2d.post(new MY3jR(str));
                return;
            }
            if (this.xINpNt2d == null) {
                str2 = "Browser null";
            } else if (!TextUtils.isEmpty(str)) {
                return;
            } else {
                str2 = "Javascript Empty";
            }
            AssistLogs.printLog(str2, this);
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qLLw0g(String str) {
        String jsTemplate = this.pz7TsV.getJsTemplate();
        try {
            int iIndexOf = jsTemplate.indexOf("''");
            StringBuilder sb2 = new StringBuilder();
            int i10 = iIndexOf + 1;
            sb2.append(jsTemplate.substring(0, i10));
            sb2.append(str);
            sb2.append(jsTemplate.substring(i10));
            String string = sb2.toString();
            AssistLogs.printLog("Autofill JS After UserId" + string, this);
            if (this.fdmP9GD != null && AssistMerchantDetails.getInstance().isAdded(this.fdmP9GD)) {
                this.fdmP9GD.d(str);
            }
            AssistLogs.printLog("autofill js:" + string, this);
            mTWLV(string);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_AUTOFILL_USER_ID_SUCCESS, "true");
            easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(AssistMerchantDetails.getInstance(), Constants.EVENTS_IS_AUTOFILL_USER_ID_SUCCESS);
        } catch (Exception e10) {
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_AUTOFILL_USER_ID_SUCCESS, SDKConstants.FALSE);
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    private void rJCQt16(String str) {
        if ((AssistMerchantDetails.getInstance().getFragment() == null || AssistMerchantDetails.getInstance().getFragment().d()) && d.dUI84(AssistMerchantDetails.getInstance().getContext(), str, this.vo5p9AUA) == 1) {
            AssistLogs.printLog("Saving user id failed", this);
        }
    }

    private void rjljd6i() {
        AssistLogs.printLog("inside fetch USerID before run", this);
        new Thread(new a()).start();
    }

    private void zPJpxWz(int i10) {
        try {
            EasypayBrowserFragment easypayBrowserFragment = this.fdmP9GD;
            if (easypayBrowserFragment != null) {
                if (i10 == 154 || i10 == 156) {
                    easypayBrowserFragment.qCGxj(qu.RFQ3AA8.ll_nb_login, Boolean.TRUE);
                    this.fdmP9GD.bglEEIR("", 1);
                }
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageFinish(WebView webView, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                EasypayBrowserFragment easypayBrowserFragment = this.fdmP9GD;
                if (easypayBrowserFragment != null) {
                    easypayBrowserFragment.bglEEIR("", 3);
                    return;
                }
                return;
            }
            EasypayBrowserFragment easypayBrowserFragment2 = this.fdmP9GD;
            if (easypayBrowserFragment2 != null) {
                easypayBrowserFragment2.bglEEIR("", 4);
                this.fdmP9GD.bglEEIR("", 4);
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    @Override // easypay.listeners.WebClientListener
    public boolean WcshouldOverrideUrlLoading(WebView webView, Object obj) {
        return false;
    }

    @Override // easypay.listeners.JavaScriptCallBacks
    public void helperCallBack(String str, String str2, int i10) {
        Operation operation;
        String str3 = Constants.SUBMIT_BTN;
        try {
            if (i10 == 100) {
                HashMap map = this.njNibPNp;
                if (map == null) {
                    return;
                } else {
                    operation = (Operation) map.get(Constants.SUBMIT_BTN);
                }
            } else if (i10 == 106) {
                HashMap map2 = this.njNibPNp;
                if (map2 == null) {
                    return;
                }
                operation = (Operation) map2.get(Constants.PASSWORD_FINDER);
                str3 = Constants.PASSWORD_FINDER;
            } else {
                if (i10 != 154) {
                    if (i10 != 156) {
                        return;
                    }
                    zPJpxWz(Constants.ACTION_DELAY_PASSWORD_FOUND);
                    new Handler().postDelayed(new AAnYcst(), 500L);
                    return;
                }
                zPJpxWz(Constants.ACTION_PASSWORD_FOUND);
                HashMap map3 = this.njNibPNp;
                if (map3 == null) {
                    return;
                }
                operation = (Operation) map3.get(Constants.PASSWORD_INPUT_REGISTER);
                str3 = Constants.PASSWORD_INPUT_REGISTER;
            }
            q1ORKN(str3, operation);
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public void jAM6dcNA(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qLLw0g(str);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void q1ORKN(String str, Operation operation) {
        byte b10;
        if (operation != null) {
            try {
                if (TextUtils.isEmpty(operation.getJsTemplate())) {
                    return;
                }
                try {
                    switch (str.hashCode()) {
                        case -2086665488:
                            if (!str.equals(Constants.NEXT_BTN)) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case -1590453867:
                            if (!str.equals(Constants.SUBMIT_BTN)) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case -1063871464:
                            if (!str.equals(Constants.PASSWORD_PREVIOUS_BTN)) {
                                b10 = -1;
                            } else {
                                b10 = 5;
                            }
                            break;
                        case -469982381:
                            if (!str.equals(Constants.AUTOFILL_USERID)) {
                                b10 = -1;
                            } else {
                                b10 = 12;
                            }
                            break;
                        case -83625758:
                            if (!str.equals(Constants.READ_OTP)) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 64933036:
                            if (!str.equals(Constants.PASSWORD_INPUT_REGISTER)) {
                                b10 = -1;
                            } else {
                                b10 = 11;
                            }
                            break;
                        case 184296224:
                            if (!str.equals(Constants.USER_ID_NEXT_BTN)) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 794658489:
                            if (!str.equals(Constants.CAPTCHA_PREVIOUS_BTN)) {
                                b10 = -1;
                            } else {
                                b10 = 6;
                            }
                            break;
                        case 1110972755:
                            if (!str.equals(Constants.FILLER_FROM_CODE)) {
                                b10 = -1;
                            } else {
                                b10 = 8;
                            }
                            break;
                        case 1201244404:
                            if (!str.equals(Constants.PREVIOUS_BTN)) {
                                b10 = -1;
                            } else {
                                b10 = 7;
                            }
                            break;
                        case 1559877390:
                            if (!str.equals(Constants.FILLER_FROM_WEB)) {
                                b10 = -1;
                            } else {
                                b10 = 9;
                            }
                            break;
                        case 1682720788:
                            if (!str.equals(Constants.PASSWORD_NEXT_BTN)) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        case 1881123402:
                            if (!str.equals(Constants.PASSWORD_FINDER)) {
                                b10 = -1;
                            } else {
                                b10 = 10;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 1:
                            AssistLogs.printLog("Action  SUBMIT_BTN", this);
                            mTWLV(operation.getJsTemplate());
                            if (this.fdmP9GD == null || !AssistMerchantDetails.getInstance().isAdded(this.fdmP9GD)) {
                                return;
                            }
                            this.fdmP9GD.bglEEIR("", 3);
                            return;
                        case 2:
                        case 3:
                        case 4:
                            AssistLogs.printLog("Action  NEXT_BTN", this);
                            break;
                        case 5:
                        case 6:
                        case 7:
                        case 10:
                        case 11:
                            break;
                        case 8:
                        default:
                            return;
                        case 9:
                            AssistLogs.printLog(" called Action FILLER_FROM_WEB ", this);
                            break;
                        case 12:
                            AssistLogs.printLog("Inside AUTOFILL_USERID", this);
                            this.pz7TsV = operation;
                            rjljd6i();
                            return;
                    }
                    mTWLV(operation.getJsTemplate());
                } catch (Exception e10) {
                    AssistLogs.printError("EXCEPTION", this, e10);
                }
            } catch (Exception e11) {
                AssistLogs.printError("EXCEPTION", this, e11);
            }
        }
    }

    public void uTIfLNK0(HashMap map, AssistDetailsResponse assistDetailsResponse) {
        if (map != null) {
            try {
                this.njNibPNp = map;
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
                return;
            }
        }
        if (assistDetailsResponse != null) {
            this.vo5p9AUA = assistDetailsResponse.getBank();
        }
        HashMap map2 = this.njNibPNp;
        if (map2 == null || !map2.containsKey(Constants.FILLER_FROM_WEB)) {
            return;
        }
        q1ORKN(Constants.FILLER_FROM_WEB, (Operation) this.njNibPNp.get(Constants.FILLER_FROM_WEB));
    }

    public void uYRSwDm(boolean z10) {
        this.gmzPK = z10;
    }

    @Override // easypay.listeners.JavaScriptCallBacks
    public void uiCallBack(String str, String str2, int i10) {
        Operation operation;
        EasypayBrowserFragment easypayBrowserFragment;
        int i11;
        Boolean bool;
        String str3 = Constants.PASSWORD_FINDER;
        try {
            if (i10 != 106) {
                if (i10 == 157) {
                    CheckBox checkBox = this.zYD7SXW6;
                    if (checkBox == null || !checkBox.isChecked()) {
                        return;
                    }
                    rJCQt16(str);
                    return;
                }
                if (i10 == 223) {
                    easypayBrowserFragment = this.fdmP9GD;
                    if (easypayBrowserFragment == null) {
                        return;
                    }
                    i11 = qu.RFQ3AA8.ll_nb_login;
                    bool = Boolean.TRUE;
                } else if (i10 != 224) {
                    switch (i10) {
                        case Constants.ACTION_CAPTCHA_VIEWER /* 149 */:
                            EasypayBrowserFragment easypayBrowserFragment2 = this.fdmP9GD;
                            if (easypayBrowserFragment2 != null) {
                                easypayBrowserFragment2.e(str2);
                                return;
                            }
                            return;
                        case Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN /* 150 */:
                            this.vskcqLTQ.append(str2);
                            EasypayBrowserFragment easypayBrowserFragment3 = this.fdmP9GD;
                            if (easypayBrowserFragment3 != null) {
                                easypayBrowserFragment3.bglEEIR(str2, 6);
                                return;
                            }
                            return;
                        case Constants.ACTION_PASSWORD_VIEWER /* 151 */:
                            this.vskcqLTQ.append(str2);
                            EasypayBrowserFragment easypayBrowserFragment4 = this.fdmP9GD;
                            if (easypayBrowserFragment4 != null) {
                                easypayBrowserFragment4.bglEEIR(str2, 1);
                                return;
                            }
                            return;
                        case Constants.ACTION_UID_VIEWER /* 152 */:
                            EasypayBrowserFragment easypayBrowserFragment5 = this.fdmP9GD;
                            if (easypayBrowserFragment5 == null) {
                                return;
                            }
                            if (Constants.IS_RELEASE_8_1_0) {
                                easypayBrowserFragment5.bglEEIR(str2, 0);
                                return;
                            }
                            easypayBrowserFragment5.f();
                            this.fdmP9GD.qCGxj(qu.RFQ3AA8.ll_nb_login, Boolean.TRUE);
                            this.fdmP9GD.d(str2);
                            this.fdmP9GD.hPPIn++;
                            if (this.gmzPK) {
                                return;
                            }
                            uYRSwDm(true);
                            AssistLogs.printLog("Autofill called", this);
                            HashMap map = this.njNibPNp;
                            if (map == null) {
                                return;
                            }
                            operation = (Operation) map.get(Constants.AUTOFILL_USERID);
                            str3 = Constants.AUTOFILL_USERID;
                            break;
                        case Constants.ACTION_REMOVE_NB_LAYOUT /* 153 */:
                            EasypayBrowserFragment easypayBrowserFragment6 = this.fdmP9GD;
                            if (easypayBrowserFragment6 != null) {
                                easypayBrowserFragment6.bglEEIR(str2, 3);
                                return;
                            }
                            return;
                        default:
                            switch (i10) {
                                case Constants.ACTION_NB_NEXT_BTN_CLICKED /* 159 */:
                                    EasypayBrowserFragment easypayBrowserFragment7 = this.fdmP9GD;
                                    if (easypayBrowserFragment7 != null) {
                                        easypayBrowserFragment7.e();
                                    }
                                    break;
                                case Constants.ACTION_NB_PREVIOUS_BTN_CLICKED /* 160 */:
                                    EasypayBrowserFragment easypayBrowserFragment8 = this.fdmP9GD;
                                    if (easypayBrowserFragment8 != null) {
                                        easypayBrowserFragment8.f();
                                        if (this.dNE3s > 0) {
                                            this.fdmP9GD.h8vFiYqL(true);
                                        }
                                    }
                                    break;
                                case Constants.ACTION_NB_WV_LOGIN_CLICKED /* 161 */:
                                    EasypayBrowserFragment easypayBrowserFragment9 = this.fdmP9GD;
                                    if (easypayBrowserFragment9 != null) {
                                        easypayBrowserFragment9.bglEEIR("", 5);
                                    }
                                    break;
                            }
                            return;
                    }
                } else {
                    easypayBrowserFragment = this.fdmP9GD;
                    if (easypayBrowserFragment == null) {
                        return;
                    }
                    i11 = qu.RFQ3AA8.ll_nb_login;
                    bool = Boolean.FALSE;
                }
                easypayBrowserFragment.qCGxj(i11, bool);
                return;
            }
            HashMap map2 = this.njNibPNp;
            if (map2 == null) {
                return;
            } else {
                operation = (Operation) map2.get(Constants.PASSWORD_FINDER);
            }
            q1ORKN(str3, operation);
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public int yxejkub() {
        return this.dNE3s;
    }

    @Override // easypay.listeners.WebClientListener
    public void WcshouldInterceptRequest(WebView webView, String str) {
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
