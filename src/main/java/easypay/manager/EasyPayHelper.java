package easypay.manager;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.google.gson.Gson;
import easypay.entity.AssistRequest;
import easypay.listeners.JavaScriptCallBacks;
import easypay.utils.AssistLogs;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class EasyPayHelper {
    private ArrayList<JavaScriptCallBacks> mJsCallListListener = new ArrayList<>();

    public EasyPayHelper() {
        if (AssistMerchantDetails.getInstance().getWebView() != null) {
            AssistMerchantDetails.getInstance().getWebView().addJavascriptInterface(this, Constants.TAG);
        }
    }

    @JavascriptInterface
    public void NBWatcher(String str, String str2, int i10) {
        if (str == null || str2 == null) {
            return;
        }
        if (i10 == 106) {
            Iterator<JavaScriptCallBacks> it2 = this.mJsCallListListener.iterator();
            while (it2.hasNext()) {
                it2.next().helperCallBack("", str, i10);
            }
            return;
        }
        if (i10 == 156) {
            Iterator<JavaScriptCallBacks> it3 = this.mJsCallListListener.iterator();
            while (it3.hasNext()) {
                it3.next().helperCallBack(str, str2, i10);
            }
            return;
        }
        if (i10 != 157) {
            if (i10 == 223) {
                AssistLogs.printLog("Assist made visible", this);
                Iterator<JavaScriptCallBacks> it4 = this.mJsCallListListener.iterator();
                while (it4.hasNext()) {
                    it4.next().uiCallBack(str2, str, i10);
                }
                return;
            }
            if (i10 == 224) {
                AssistLogs.printLog("Assist made invisible", this);
                Iterator<JavaScriptCallBacks> it5 = this.mJsCallListListener.iterator();
                while (it5.hasNext()) {
                    it5.next().uiCallBack(str2, str, i10);
                }
                return;
            }
            switch (i10) {
                case Constants.ACTION_CAPTCHA_VIEWER /* 149 */:
                case Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN /* 150 */:
                case Constants.ACTION_PASSWORD_VIEWER /* 151 */:
                case Constants.ACTION_UID_VIEWER /* 152 */:
                case Constants.ACTION_REMOVE_NB_LAYOUT /* 153 */:
                    break;
                default:
                    switch (i10) {
                        case Constants.ACTION_NB_NEXT_BTN_CLICKED /* 159 */:
                        case Constants.ACTION_NB_PREVIOUS_BTN_CLICKED /* 160 */:
                        case Constants.ACTION_NB_WV_LOGIN_CLICKED /* 161 */:
                            break;
                        default:
                            switch (i10) {
                                case 165:
                                    AssistLogs.printLog("Bank Bage optimized called", this);
                                    if (AssistMerchantDetails.getInstance().getEventMap() != null) {
                                        AssistMerchantDetails.getInstance().getEventMap().put("isWebPageOptimized", Boolean.TRUE);
                                        AssistLogs.printLog("Bank Bage optimized called" + AssistMerchantDetails.getInstance().getEventMap(), this);
                                    }
                                    break;
                            }
                            return;
                    }
                    break;
            }
        }
        Iterator<JavaScriptCallBacks> it6 = this.mJsCallListListener.iterator();
        while (it6.hasNext()) {
            it6.next().uiCallBack(str2, str, i10);
        }
    }

    @JavascriptInterface
    public void OTPWatcher(String str, String str2, int i10) {
        if (i10 != 108) {
            if (i10 == 158) {
                AssistLogs.printLog("Incorrect OTP", this);
                Iterator<JavaScriptCallBacks> it2 = this.mJsCallListListener.iterator();
                while (it2.hasNext()) {
                    it2.next().uiCallBack(str2, str, i10);
                }
                return;
            }
            if (i10 != 201) {
                if (i10 == 300) {
                    Iterator<JavaScriptCallBacks> it3 = this.mJsCallListListener.iterator();
                    while (it3.hasNext()) {
                        it3.next().helperCallBack(str2, str, i10);
                    }
                    return;
                }
                switch (i10) {
                    case Constants.EASY_PAY_MINIMIZE_ASSIST /* 221 */:
                        AssistLogs.printLog("Assist minimized programmatically", this);
                        Iterator<JavaScriptCallBacks> it4 = this.mJsCallListListener.iterator();
                        while (it4.hasNext()) {
                            it4.next().uiCallBack(str2, str, i10);
                        }
                        break;
                    case 222:
                        AssistLogs.printLog("Assist maximized programmatically", this);
                        Iterator<JavaScriptCallBacks> it5 = this.mJsCallListListener.iterator();
                        while (it5.hasNext()) {
                            it5.next().uiCallBack(str2, str, i10);
                        }
                        break;
                    case 223:
                        AssistLogs.printLog("Assist made visible", this);
                        Iterator<JavaScriptCallBacks> it6 = this.mJsCallListListener.iterator();
                        while (it6.hasNext()) {
                            it6.next().uiCallBack(str2, str, i10);
                        }
                        break;
                    case 224:
                        AssistLogs.printLog("Assist made invisible", this);
                        Iterator<JavaScriptCallBacks> it7 = this.mJsCallListListener.iterator();
                        while (it7.hasNext()) {
                            it7.next().uiCallBack(str2, str, i10);
                        }
                        break;
                }
                return;
            }
        }
        Iterator<JavaScriptCallBacks> it8 = this.mJsCallListListener.iterator();
        while (it8.hasNext()) {
            it8.next().uiCallBack(str2, str, i10);
        }
    }

    public void addJsCallListener(JavaScriptCallBacks javaScriptCallBacks) {
        ArrayList<JavaScriptCallBacks> arrayList = this.mJsCallListListener;
        if (arrayList != null) {
            arrayList.add(javaScriptCallBacks);
        }
    }

    @JavascriptInterface
    public void logError(String str) {
        AssistMerchantDetails.getInstance().getEventMap().put(Constants.EVENTS_IS_JS_ERROR, Boolean.TRUE);
        Iterator<JavaScriptCallBacks> it2 = this.mJsCallListListener.iterator();
        while (it2.hasNext()) {
            it2.next().uiCallBack("", str, 110);
        }
        AssistLogs.printLog("Log error from JS: " + str, this);
        AssistMerchantDetails.getInstance().getEventMap().put(Constants.EVENTS_JS_ERROR, str);
        if (TextUtils.isEmpty(AssistMerchantDetails.getInstance().getCardDetails())) {
            return;
        }
        AssistMerchantDetails.getInstance().getEventMap().put(Constants.EVENTS_JS_ERROR, str + "bank Details" + AssistMerchantDetails.getInstance().getCardDetails());
    }

    @JavascriptInterface
    public void sendBnkDtlToApp(String str) {
        AssistLogs.printLog("Json From UI:" + str, this);
        AssistRequest assistRequest = (AssistRequest) new Gson().fromJson(str, AssistRequest.class);
        AssistMerchantDetails.getInstance().setBankInfo(assistRequest.getBank(), assistRequest.getPayType(), assistRequest.getCardScheme());
    }

    @JavascriptInterface
    public void successEvent(int i10, String str) {
        if (i10 != 100 && i10 != 101) {
            if (i10 == 107 || i10 == 112) {
                AssistLogs.printLog("Event received :" + i10 + ". Calling for each subscriber", this);
                for (JavaScriptCallBacks javaScriptCallBacks : this.mJsCallListListener) {
                    AssistLogs.printLog("EasyPayHelper :Web success Ui callback" + javaScriptCallBacks.toString(), this);
                    javaScriptCallBacks.uiCallBack("", str, i10);
                }
                return;
            }
            if (i10 != 225) {
                switch (i10) {
                }
                return;
            }
            AssistLogs.printLog("Event received :" + i10, this);
            for (JavaScriptCallBacks javaScriptCallBacks2 : this.mJsCallListListener) {
                AssistLogs.printLog("EasyPayHelper : Generic Callback" + javaScriptCallBacks2.toString(), this);
                javaScriptCallBacks2.uiCallBack("", str, i10);
            }
            return;
        }
        Iterator<JavaScriptCallBacks> it2 = this.mJsCallListListener.iterator();
        while (it2.hasNext()) {
            it2.next().helperCallBack("", str, i10);
        }
    }
}
