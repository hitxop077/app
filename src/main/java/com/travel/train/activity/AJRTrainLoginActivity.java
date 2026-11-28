package com.travel.train.activity;

import Jk.lHPv.dmEsJK;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Telephony;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.travel.train.CJRTrainBaseActivity;
import com.travel.train.databinding.PreTAccountCheckingDialogBinding;
import com.travel.train.databinding.PreTIrctcLoadingProgressBottomsheetLayoutBinding;
import com.travel.train.databinding.PreTIrctcLoginToolbarBinding;
import com.travel.train.databinding.PreTTrainIrctcBackOptionsDialogBinding;
import com.travel.train.helper.CJRSmsReceiver;
import com.travel.train.model.CJRCancelRequest;
import com.travel.train.model.CJRIRCTCRedirect;
import com.travel.train.model.CJRIRCTCUserStatus;
import com.travel.train.model.CJRIRCTCuserId;
import com.travel.train.model.CJRNewErrorFormat;
import com.travel.train.model.CJRTrainForgotPassword;
import com.travel.train.model.CJRTrainIRCTCHawkeyeLog;
import com.travel.train.model.CJRTrainIrctcPageReloadConfig;
import com.travel.train.model.CJRTrainMsgResponse;
import com.travel.train.model.CJRTrainNetworkErrorModel;
import com.travel.train.model.CJRTrainOrderStatus;
import com.travel.train.model.CJRTrainRecentBooking;
import com.travel.train.model.CJRTrainTrackingInfo;
import com.travel.train.model.SmsItem;
import com.travel.train.model.irctc.request.CJRTrainIrctcBackOptionsApiRequest;
import com.travel.train.model.irctc.request.CJRTrainIrctcChangeUserIdApiRequest;
import com.travel.train.model.irctc.response.CJRIrctcBackOptions;
import com.travel.train.model.irctc.response.CJRTrainIrctcBackOptionsApiResponse;
import com.travel.train.utils.CJRTrainUtils;
import com.travel.train.view.CustomBannerView;
import com.travel.train.viewmodel.CJRTrainIrctcPageViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRTrainLoginActivity extends CJRTrainBaseActivity implements PaytmCommonApiListener, L9.AAnYcst, com.travel.train.utils.N1vNRFSd.Lx1jI, L9.RFQ3AA8, L9.MY3jR, K9.AXWzg4r.RFQ3AA8 {
    public String aunfN;
    public AlertDialog bBHqyf;
    public CJRSmsReceiver cOkM2;
    public J9.VI3TfJlk ca3iT;
    public String dNE3s;
    public String dUMDR3;
    public CJRTrainOrderStatus.NativeButtonConfig e6J7pX;
    public Dialog egwiL;
    public String fdmP9GD;
    public String fuOP47Cb;
    public String gCEutX;
    public CJRTrainOrderStatus.CJRErrorCard gWHlGdCk;
    public String gmzPK;
    public String gzG2nSGx;
    public PreTTrainIrctcBackOptionsDialogBinding hPPIn;
    public String iAc5tE;
    public CJRTrainRecentBooking.RecentBookingBody iKLSkMU1;
    public CJRTrainOrderStatus.CJRAutofillPasswordConfig j22Ow9vN;
    public PreTIrctcLoadingProgressBottomsheetLayoutBinding jG3Kcwxd;
    public CJRTrainIrctcPageViewModel jac3rpKK;
    public String jjhZYMmG;
    public String mmRtg;
    public OnBackInvokedCallback n9X1Hwmn;
    public String nhkrxQ;
    public WebView njNibPNp;
    public CJRTrainIrctcPageReloadConfig pLwVUFgf;
    public CJRIRCTCuserId pl7gz;
    public String pz7TsV;
    public p562sd.W7Cnq5 qIFPdAS;
    public String rIHX3;
    public G9.N1vNRFSd rNBr2J6;
    public CustomBannerView rpQQ1bZ;
    public AlertDialog sRtu3PUY;
    public boolean t6vEnjR;
    public Dialog tEbMphw;
    public CJRTrainIrctcBackOptionsApiResponse tsE7SX;
    public Handler unpHX;
    public com.travel.train.utils.N1vNRFSd utI2b6;
    public Dialog vo5p9AUA;
    public String vskcqLTQ;
    public PreTAccountCheckingDialogBinding vzUOf;
    public long w8CBmK;
    public String xDFeab8G;
    public CJRIRCTCRedirect xINpNt2d;
    public K9.Bv3FS yTL1Gt;
    public String zYD7SXW6;
    public int i2VlO = 0;
    public boolean zigsCJW = false;
    public GU39Hcg xnFvJEz = GU39Hcg.AutoTryWithEnteredNumber;
    public boolean ytgMq = false;
    public boolean lw3QOa = false;
    public boolean qLTwSRg = false;
    public final String kEFka3 = "AJRTrainLoginActivity";
    public boolean lxTJQA = false;
    public long c7YX1WU9 = 0;
    public int kTQyJgB = 0;
    public boolean qfNLGfG = false;
    public boolean rVVCuD = false;
    public final Handler x7Pg0Y = new Handler();
    public boolean lMYBjm1Z = false;
    public boolean fhDfH = false;
    public int xKNXp = 0;
    public Map cYUiV = new HashMap();
    public Map v89owQ = new HashMap();
    public final Map pJRO5 = new HashMap();
    public final BroadcastReceiver fUgw8K = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends com.paytm.utility.permission.JQAVH {
        public AAnYcst() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            if (arrayList.contains("android.permission.READ_SMS")) {
                CJRTrainUtils.d3penA("train_irctc_page", AJRTrainLoginActivity.this.qH1ZRC("sourceStationCode"), AJRTrainLoginActivity.this.qH1ZRC("destinationStationCode"), AJRTrainLoginActivity.this.qH1ZRC("departureDate"), AJRTrainLoginActivity.this.qH1ZRC(Item.KEY_CLASS), "dont_allow", null, AJRTrainLoginActivity.this.qH1ZRC(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_permission_dialogbox", "/trains/irctc", AJRTrainLoginActivity.this, null);
            }
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            if (arrayList.contains("android.permission.READ_SMS")) {
                CJRTrainUtils.d3penA("train_irctc_page", AJRTrainLoginActivity.this.qH1ZRC("sourceStationCode"), AJRTrainLoginActivity.this.qH1ZRC("destinationStationCode"), AJRTrainLoginActivity.this.qH1ZRC("departureDate"), AJRTrainLoginActivity.this.qH1ZRC(Item.KEY_CLASS), "allow", null, AJRTrainLoginActivity.this.qH1ZRC(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_permission_dialogbox", "/trains/irctc", AJRTrainLoginActivity.this, null);
                AJRTrainLoginActivity.this.zHXKq7();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum GU39Hcg {
        AutoTryWithEnteredNumber,
        AutoTryWithPaytmNumber,
        AutoTryWithEmailId,
        NoAutoTry
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements ValueCallback {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String[] eszJ2B0a;

        public LNd998w(String[] strArr, String str) {
            this.eszJ2B0a = strArr;
            this.aXYSYCVY = str;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            this.eszJ2B0a[0] = str.replace("\"", "");
            if (TextUtils.isEmpty(this.eszJ2B0a[0]) || this.eszJ2B0a[0].equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                return;
            }
            CJRTrainIRCTCHawkeyeLog cJRTrainIRCTCHawkeyeLog = new CJRTrainIRCTCHawkeyeLog();
            cJRTrainIRCTCHawkeyeLog.setOrderId(AJRTrainLoginActivity.this.dNE3s);
            cJRTrainIRCTCHawkeyeLog.setIrctcUserId(AJRTrainLoginActivity.this.fdmP9GD);
            cJRTrainIRCTCHawkeyeLog.setTransactionText(this.eszJ2B0a[0]);
            cJRTrainIRCTCHawkeyeLog.setAction(this.aXYSYCVY);
            com.travel.train.utils.SFMiYa.eszJ2B0a().logHawkeyeEvent(AJRTrainLoginActivity.this, p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS, SDKConstants.EventType.ApiLog, "irctcLogin", "cancelAction", new Gson().toJson(cJRTrainIRCTCHawkeyeLog));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BroadcastReceiver {
        public MY3jR() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AJRTrainLoginActivity.this.catQJwg();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements DialogInterface.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AJRTrainLoginActivity.this.bHQIPFRl();
            dialogInterface.cancel();
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends J9.Gyx10a {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements DialogInterface.OnClickListener {
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public AAnYcst(String str, String str2) {
                this.njNibPNp = str;
                this.vo5p9AUA = str2;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                CJRTrainUtils.ceTXybVl("train_irctc_page", this.njNibPNp, AJRTrainLoginActivity.this.dNE3s, this.vo5p9AUA, com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, "page_error_retry_button_clicked", "/trains/irctc", AJRTrainLoginActivity.this, null);
                if (AJRTrainLoginActivity.this.i2VlO < 2) {
                    AJRTrainLoginActivity.this.i2VlO++;
                    AJRTrainLoginActivity.this.ii763sXT();
                } else {
                    AJRTrainLoginActivity.this.l67YuttP("Web-view error loading");
                }
                W7Cnq5 w7Cnq5 = W7Cnq5.this;
                w7Cnq5.osx7Pl0E(false, this.vo5p9AUA, "NA", this.njNibPNp, String.valueOf(AJRTrainLoginActivity.this.i2VlO));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements ValueCallback {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ String[] eszJ2B0a;

            public MY3jR(String[] strArr, String str) {
                this.eszJ2B0a = strArr;
                this.aXYSYCVY = str;
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
                this.eszJ2B0a[0] = str.replace("\"", "");
                if (TextUtils.isEmpty(this.eszJ2B0a[0]) || this.eszJ2B0a[0].equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    AJRTrainLoginActivity.this.t6vEnjR = false;
                    AJRTrainLoginActivity.this.gCEutX = "Blank Page Error";
                    AJRTrainLoginActivity.this.gPR8wSDL(false);
                    W7Cnq5 w7Cnq5 = W7Cnq5.this;
                    w7Cnq5.osx7Pl0E(false, this.aXYSYCVY, "NA", "Blank Page Error", String.valueOf(AJRTrainLoginActivity.this.i2VlO));
                    String str2 = AJRTrainLoginActivity.this.dNE3s;
                    String str3 = this.aXYSYCVY;
                    String strMdZSo = p497q7.Lx1jI.mdZSo(AJRTrainLoginActivity.this);
                    String strELbhX59K = com.travel.train.utils.W7Cnq5.eLbhX59K();
                    AJRTrainLoginActivity aJRTrainLoginActivity = AJRTrainLoginActivity.this;
                    CJRTrainUtils.ceTXybVl("train_irctc_page", str2, str3, strMdZSo, strELbhX59K, "failure", "Blank Page Error", "screen_loaded", "/trains/irctc", aJRTrainLoginActivity, aJRTrainLoginActivity.rnrPz2FW());
                    AJRTrainLoginActivity.this.xUx1Ru();
                    return;
                }
                AJRTrainLoginActivity.this.t6vEnjR = true;
                AJRTrainLoginActivity.this.gCEutX = "";
                AJRTrainLoginActivity.this.gPR8wSDL(true);
                W7Cnq5 w7Cnq6 = W7Cnq5.this;
                w7Cnq6.osx7Pl0E(true, this.aXYSYCVY, this.eszJ2B0a[0], null, String.valueOf(AJRTrainLoginActivity.this.i2VlO));
                String str4 = AJRTrainLoginActivity.this.dNE3s;
                String str5 = this.aXYSYCVY;
                String strMdZSo2 = p497q7.Lx1jI.mdZSo(AJRTrainLoginActivity.this);
                String strELbhX59K2 = com.travel.train.utils.W7Cnq5.eLbhX59K();
                AJRTrainLoginActivity aJRTrainLoginActivity2 = AJRTrainLoginActivity.this;
                CJRTrainUtils.ceTXybVl("train_irctc_page", str4, str5, strMdZSo2, strELbhX59K2, "success", null, "screen_loaded", "/trains/irctc", aJRTrainLoginActivity2, aJRTrainLoginActivity2.rnrPz2FW());
                AJRTrainLoginActivity.this.xUx1Ru();
            }
        }

        public W7Cnq5(J9.VI3TfJlk vI3TfJlk) {
            super(vI3TfJlk);
        }

        public final /* synthetic */ void ivfTYNl(SslErrorHandler sslErrorHandler, DialogInterface dialogInterface, int i10) {
            sslErrorHandler.cancel();
            AJRTrainLoginActivity.this.finish();
        }

        @Override // J9.Gyx10a, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (AJRTrainLoginActivity.this.isFinishing()) {
                return;
            }
            if (!AJRTrainLoginActivity.this.fhDfH) {
                AJRTrainLoginActivity.this.hideProgressBar();
            }
            AJRTrainLoginActivity.this.fhDfH = false;
            String strValueOf = String.valueOf(Calendar.getInstance(Locale.ENGLISH).getTimeInMillis() - AJRTrainLoginActivity.this.c7YX1WU9);
            ProgressBar progressBar = (ProgressBar) AJRTrainLoginActivity.this.findViewById(F9.N1vNRFSd.login_load_indicator);
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            if (!AJRTrainLoginActivity.this.zigsCJW) {
                AJRTrainLoginActivity.this.zigsCJW = true;
                AJRTrainLoginActivity.this.hTBFqFPh("", "SUCCESS");
            }
            if (str == null || !str.contains("wsapplogin")) {
                AJRTrainLoginActivity.this.gPR8wSDL(false);
            } else {
                webView.evaluateJavascript("(function() { return (document.getElementById('time').textContent); })();", new MY3jR(new String[]{""}, strValueOf));
            }
            super.onPageFinished(webView, str);
        }

        @Override // J9.Gyx10a, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                if (AJRTrainLoginActivity.this.isFinishing()) {
                    return;
                }
                AJRTrainLoginActivity.this.c7YX1WU9 = Calendar.getInstance(Locale.ENGLISH).getTimeInMillis();
                AJRTrainLoginActivity aJRTrainLoginActivity = AJRTrainLoginActivity.this;
                if (aJRTrainLoginActivity.qLTwSRg && str.equalsIgnoreCase(aJRTrainLoginActivity.xINpNt2d.getMurl())) {
                    AJRTrainLoginActivity.this.ytgMq = false;
                    AJRTrainLoginActivity.this.lw3QOa = false;
                }
                ProgressBar progressBar = (ProgressBar) AJRTrainLoginActivity.this.findViewById(F9.N1vNRFSd.login_load_indicator);
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                }
                p497q7.Lx1jI.cSLNcU(RkpDetection.RKP_TAG, str);
                p497q7.Lx1jI.cSLNcU("TrainLogin", "--------------onPageStarted-----1----------" + str);
                if (str != null && !str.contains("<html>") && str.contains("irctc") && !str.contains("CancelButton=F") && !str.contains("CancelButton=Y")) {
                    if (str.contains("wsapplogin")) {
                        CJRTrainUtils.ceTXybVl("train_irctc_page", AJRTrainLoginActivity.this.lxTJQA ? "retry_cards" : "normal_flow", com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, null, "screen_load_started", "/trains/irctc", AJRTrainLoginActivity.this, null);
                    } else {
                        AJRTrainLoginActivity.this.zqnm7T(Ac.RFQ3AA8.GTM_EVENT_TRAIN_IRCTC_BUTTON_CLICKED, Boolean.TRUE, DirectFormItemType.SUBMIT);
                        CJRTrainUtils.ceTXybVl("train_irctc_page", AJRTrainLoginActivity.this.fdmP9GD, com.travel.train.utils.W7Cnq5.eLbhX59K(), com.travel.train.utils.W7Cnq5.osx7Pl0E(), null, AJRTrainLoginActivity.this.dNE3s, null, "irctc_page_submit", "/trains/irctc", AJRTrainLoginActivity.this, null);
                    }
                }
                if (str != null && !str.contains("<html>") && (str.toLowerCase().contains(p497q7.SFMiYa.IRCTC_LOGIN_CALL_BACK) || str.toLowerCase().contains(p497q7.SFMiYa.IRCTC_CANCEL_CALL_BACK))) {
                    AJRTrainLoginActivity.this.l67YuttP((str.contains("CancelButton=Y") || str.contains("backButton=Y")) ? "By Proceed with cancellation" : "Web-view submit button click");
                }
                super.onPageStarted(webView, str, bitmap);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            AJRTrainLoginActivity.this.t6vEnjR = false;
            AJRTrainLoginActivity.this.gCEutX = str;
            String strValueOf = String.valueOf(Calendar.getInstance(Locale.ENGLISH).getTimeInMillis() - AJRTrainLoginActivity.this.c7YX1WU9);
            String str3 = AJRTrainLoginActivity.this.dNE3s;
            String strMdZSo = p497q7.Lx1jI.mdZSo(AJRTrainLoginActivity.this);
            String strELbhX59K = com.travel.train.utils.W7Cnq5.eLbhX59K();
            AJRTrainLoginActivity aJRTrainLoginActivity = AJRTrainLoginActivity.this;
            CJRTrainUtils.ceTXybVl("train_irctc_page", str3, strValueOf, strMdZSo, strELbhX59K, "failure", str, "screen_loaded", "/trains/irctc", aJRTrainLoginActivity, aJRTrainLoginActivity.rnrPz2FW());
            AJRTrainLoginActivity.this.xUx1Ru();
            zDWsfFRp(str, strValueOf);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
            AlertDialog.Builder builder = new AlertDialog.Builder(AJRTrainLoginActivity.this);
            String string = AJRTrainLoginActivity.this.getString(F9.W7Cnq5.pre_t_ssl_error_msg);
            builder.setTitle(F9.W7Cnq5.pre_t_ssl_error_title);
            builder.setMessage(string);
            builder.setPositiveButton(AJRTrainLoginActivity.this.getString(F9.W7Cnq5.continue_text), new DialogInterface.OnClickListener() { // from class: com.travel.train.activity.RNKsLmd
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    sslErrorHandler.proceed();
                }
            });
            builder.setNegativeButton(AJRTrainLoginActivity.this.getString(F9.W7Cnq5.alert_button_cancel), new DialogInterface.OnClickListener() { // from class: com.travel.train.activity.I1KGSb0S
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.njNibPNp.ivfTYNl(sslErrorHandler, dialogInterface, i10);
                }
            });
            builder.create().show();
        }

        public final void osx7Pl0E(boolean z10, String str, String str2, String str3, String str4) {
            CJRTrainIRCTCHawkeyeLog cJRTrainIRCTCHawkeyeLog = new CJRTrainIRCTCHawkeyeLog();
            cJRTrainIRCTCHawkeyeLog.setOrderId(AJRTrainLoginActivity.this.dNE3s);
            cJRTrainIRCTCHawkeyeLog.setIrctcUserId(AJRTrainLoginActivity.this.fdmP9GD);
            cJRTrainIRCTCHawkeyeLog.setPageLoaded(z10 ? "success" : "failure");
            cJRTrainIRCTCHawkeyeLog.setTimeToLoad(str);
            cJRTrainIRCTCHawkeyeLog.setErrorDescription(str3);
            cJRTrainIRCTCHawkeyeLog.setRetryCount(str4);
            cJRTrainIRCTCHawkeyeLog.setPaytmPhoneNumber(p497q7.Lx1jI.jQ1un5PA(AJRTrainLoginActivity.this));
            cJRTrainIRCTCHawkeyeLog.setBookingNumber(AJRTrainLoginActivity.this.pz7TsV);
            cJRTrainIRCTCHawkeyeLog.setTransactionText(str2);
            com.travel.train.utils.SFMiYa.eszJ2B0a().logHawkeyeEvent(AJRTrainLoginActivity.this, p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS, SDKConstants.EventType.ApiLog, "irctcLogin", "pageLoad", new Gson().toJson(cJRTrainIRCTCHawkeyeLog));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            try {
                if (AJRTrainLoginActivity.this.isFinishing()) {
                    return true;
                }
                if (AJRTrainLoginActivity.this.qLTwSRg && str.contains("CancelButton=F")) {
                    com.travel.train.utils.W7Cnq5.uYRSwDm("irctc_web_view_option");
                    AJRTrainLoginActivity.this.b2Rm3GCi("forgot_password_clicked", "IRCTCpage");
                    AJRTrainLoginActivity.this.catQJwg();
                    AJRTrainLoginActivity.this.lw3QOa = true;
                    return true;
                }
                if (!AJRTrainLoginActivity.this.qLTwSRg || !str.contains("CancelButton=Y") || AJRTrainLoginActivity.this.ytgMq) {
                    if (AJRTrainLoginActivity.this.qLTwSRg && str.contains(p497q7.SFMiYa.IRCTC_LOGIN_CALL_BACK)) {
                        AJRTrainLoginActivity.this.zqnm7T(Ac.RFQ3AA8.GTM_EVENT_TRAIN_IRCTC_BUTTON_CLICKED, Boolean.TRUE, DirectFormItemType.SUBMIT);
                    }
                    return false;
                }
                CJRTrainUtils.ceTXybVl("train_irctc_page", p497q7.Lx1jI.mdZSo(AJRTrainLoginActivity.this), com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, null, "irctc_page_cancel", "/trains/irctc", AJRTrainLoginActivity.this, null);
                AJRTrainLoginActivity.this.zqnm7T(Ac.RFQ3AA8.GTM_EVENT_TRAIN_IRCTC_BUTTON_CLICKED, Boolean.TRUE, DirectFormItemType.CANCEL);
                com.travel.train.utils.W7Cnq5.uYRSwDm("irctc_cancel_options");
                AJRTrainLoginActivity.this.rVVCuD = false;
                AJRTrainLoginActivity.this.w8CBmK = System.currentTimeMillis();
                AJRTrainLoginActivity.this.r3XKhbvb();
                AJRTrainLoginActivity.this.ytgMq = true;
                AJRTrainLoginActivity.this.nixfT0(DirectFormItemType.CANCEL);
                return true;
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }

        public final void zDWsfFRp(String str, String str2) {
            AJRTrainLoginActivity aJRTrainLoginActivity = AJRTrainLoginActivity.this;
            if (aJRTrainLoginActivity == null || aJRTrainLoginActivity.isFinishing()) {
                return;
            }
            AJRTrainLoginActivity.this.hideProgressBar();
            AJRTrainLoginActivity.this.fhDfH = false;
            AJRTrainLoginActivity.this.zigsCJW = false;
            AJRTrainLoginActivity.this.hTBFqFPh(str, "ERROR");
            AJRTrainLoginActivity.this.njNibPNp.loadUrl("about:blank");
            AJRTrainLoginActivity.this.bBHqyf.setTitle("Error");
            AJRTrainLoginActivity.this.bBHqyf.setMessage(str);
            AJRTrainLoginActivity.this.bBHqyf.setButton(p497q7.SFMiYa.RETRY, new AAnYcst(str, str2));
            AJRTrainLoginActivity.this.bBHqyf.show();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class XbU7b {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GU39Hcg.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[GU39Hcg.AutoTryWithEnteredNumber.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[GU39Hcg.AutoTryWithPaytmNumber.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[GU39Hcg.AutoTryWithEmailId.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void a3NdtE() {
        if (getIntent() != null) {
            this.nhkrxQ = getIntent().getStringExtra("intent_extra_irctc_user_id");
            this.gzG2nSGx = getIntent().getStringExtra("intent_extra_irctc_user_mobile_number");
            this.aunfN = getIntent().getStringExtra("intent_extra_user_email_id");
            this.iAc5tE = getIntent().getStringExtra("intent_extra_os_deeplink");
            this.jjhZYMmG = getIntent().getStringExtra("intent_extra_irctc_signup_deeplink");
            this.lxTJQA = getIntent().getBooleanExtra("intent_extra_is_from_retry_cards", false);
            this.fuOP47Cb = getIntent().getStringExtra("intent_extra_url_matching_text");
            if (getIntent().hasExtra("intent_extra_irctc_deeplink_data")) {
                String stringExtra = getIntent().getStringExtra("intent_extra_irctc_deeplink_data");
                this.mmRtg = stringExtra;
                ymaVJO(stringExtra);
            }
            if (getIntent().hasExtra("intent_extra_utm_param_map")) {
                this.cYUiV = CJRTrainUtils.dUI84(getIntent().getStringExtra("intent_extra_utm_param_map"));
            }
            if (getIntent().hasExtra("intent_extra_event_data")) {
                this.v89owQ = CJRTrainUtils.dUI84(getIntent().getStringExtra("intent_extra_event_data"));
            }
            if (getIntent().hasExtra("intent_extra_autofill_password_config")) {
                String stringExtra2 = getIntent().getStringExtra("intent_extra_autofill_password_config");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    try {
                        this.j22Ow9vN = (CJRTrainOrderStatus.CJRAutofillPasswordConfig) new Gson().fromJson(stringExtra2, CJRTrainOrderStatus.CJRAutofillPasswordConfig.class);
                        jm5yZfKh();
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
            }
            if (getIntent().hasExtra("intent_extra_native_buttons_config")) {
                String stringExtra3 = getIntent().getStringExtra("intent_extra_native_buttons_config");
                if (!TextUtils.isEmpty(stringExtra3)) {
                    try {
                        this.e6J7pX = (CJRTrainOrderStatus.NativeButtonConfig) new Gson().fromJson(stringExtra3, CJRTrainOrderStatus.NativeButtonConfig.class);
                        qg4zObi();
                    } catch (Exception e11) {
                        e11.getMessage();
                    }
                }
            }
            String strQ1ORKN = this.nhkrxQ;
            if (strQ1ORKN == null) {
                strQ1ORKN = CJRTrainUtils.q1ORKN(this);
            }
            this.fdmP9GD = strQ1ORKN;
            this.gWHlGdCk = (CJRTrainOrderStatus.CJRErrorCard) getIntent().getSerializableExtra("irctc_login_page_error_card");
        }
        if (com.travel.train.utils.W7Cnq5.zDWsfFRp() == null || com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody() == null) {
            this.iKLSkMU1 = CJRTrainUtils.sgXstV(this, true);
            this.jac3rpKK.bbHLTg0(CJRTrainUtils.zPJpxWz(this));
        } else {
            this.iKLSkMU1 = com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody();
        }
        this.lMYBjm1Z = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerBooleanValue("irctc_progress_dialog_enabled", false);
    }

    private void dxmdhl6() {
        this.jac3rpKK = (CJRTrainIrctcPageViewModel) new KpPYc30(this, new N9.JQAVH(new N9.JQAVH.MY3jR(N9.JQAVH.AAnYcst.IRCTC_PAGE).eLbhX59K(H9.MY3jR.rjljd6i(new I9.MY3jR(this))))).eszJ2B0a(CJRTrainIrctcPageViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideProgressBar() {
        if (this.lMYBjm1Z) {
            Dialog dialog = this.vo5p9AUA;
            if (dialog != null && dialog.isShowing()) {
                this.vo5p9AUA.dismiss();
            }
            Handler handler = this.x7Pg0Y;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        }
    }

    public static /* synthetic */ void jac3rpKK(LottieAnimationView lottieAnimationView, com.airbnb.lottie.HicDZW hicDZW) {
        if (hicDZW == null || lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.setComposition(hicDZW);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
    }

    private void jm5yZfKh() {
        J9.VI3TfJlk vI3TfJlk = this.ca3iT;
        if (vI3TfJlk != null) {
            vI3TfJlk.xdu68();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String qH1ZRC(String str) {
        Object obj = this.v89owQ.get(str);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public static /* synthetic */ void qfNLGfG(CJRTrainMsgResponse cJRTrainMsgResponse) {
        if (cJRTrainMsgResponse == null || cJRTrainMsgResponse.getBody() == null || cJRTrainMsgResponse.getBody().getConfig() == null) {
            return;
        }
        com.travel.train.utils.W7Cnq5.mTWLV(cJRTrainMsgResponse.getBody().getConfig());
    }

    private void showProgressBar() {
        Dialog dialog;
        if (!this.lMYBjm1Z || (dialog = this.vo5p9AUA) == null || this.jG3Kcwxd == null || this.pLwVUFgf == null) {
            return;
        }
        dialog.show();
        CJRTrainUtils.ceTXybVl("train_irctc_page", com.travel.train.utils.W7Cnq5.eLbhX59K(), this.fdmP9GD, this.dNE3s, null, null, null, "irctc_load_popup", "/trains/irctc", this, null);
        if (this.pLwVUFgf.getRetryAllowed()) {
            this.x7Pg0Y.postDelayed(new Runnable() { // from class: com.travel.train.activity.PGzD6265
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.verQq();
                }
            }, ((long) this.pLwVUFgf.getRetryShowTime()) * 1000);
        }
    }

    private void wPmIc() {
        setStatusBarProperties();
        this.rpQQ1bZ = (CustomBannerView) findViewById(F9.N1vNRFSd.custom_banner);
        PreTIrctcLoginToolbarBinding preTIrctcLoginToolbarBindingBind = PreTIrctcLoginToolbarBinding.bind(findViewById(F9.N1vNRFSd.include_irctc_login_toolbar));
        preTIrctcLoginToolbarBindingBind.ivBack.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.activity.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.ncaY0ovd(view);
            }
        });
        preTIrctcLoginToolbarBindingBind.tvReload.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.activity.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.kizXFy(view);
            }
        });
        preTIrctcLoginToolbarBindingBind.tvHelp.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.activity.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.eKMa02P(view);
            }
        });
        ProgressBar progressBar = (ProgressBar) findViewById(F9.N1vNRFSd.login_load_indicator);
        if (progressBar != null) {
            progressBar.setIndeterminateTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(this, F9.AAnYcst.color_1145e2)));
        }
    }

    public final void aDAs2Wj() {
        if (this.tsE7SX.getBody() == null) {
            o5jRF();
            return;
        }
        if (this.tsE7SX.getBody().getOptions() == null || this.tsE7SX.getBody().getOptions().isEmpty()) {
            o5jRF();
            return;
        }
        if (TextUtils.isEmpty(this.tsE7SX.getBody().getTitle())) {
            this.hPPIn.tvTitle.setVisibility(4);
        } else {
            this.hPPIn.tvTitle.setText(this.tsE7SX.getBody().getTitle());
        }
        if (TextUtils.isEmpty(this.tsE7SX.getBody().getDescription())) {
            this.hPPIn.tvDescription.setVisibility(8);
        } else {
            this.hPPIn.tvDescription.setText(this.tsE7SX.getBody().getDescription());
        }
        this.rNBr2J6 = new G9.N1vNRFSd(this.tsE7SX.getBody().getOptions(), new Function1() { // from class: com.travel.train.activity.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.nZA6mbkU((CJRIrctcBackOptions) obj);
            }
        });
        this.hPPIn.rvOptions.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.hPPIn.rvOptions.setAdapter(this.rNBr2J6);
        if (this.rNBr2J6.q1ORKN()) {
            final CJRIrctcBackOptions cJRIrctcBackOptionsQLLw0g = this.rNBr2J6.qLLw0g();
            if (cJRIrctcBackOptionsQLLw0g != null && !TextUtils.isEmpty(cJRIrctcBackOptionsQLLw0g.getTitle())) {
                this.hPPIn.btnReload.setText(cJRIrctcBackOptionsQLLw0g.getTitle());
            }
            this.hPPIn.btnReload.setVisibility(0);
            this.hPPIn.btnReload.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.activity.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.awwDYus(cJRIrctcBackOptionsQLLw0g, view);
                }
            });
        } else {
            this.hPPIn.btnReload.setVisibility(8);
        }
        CJRTrainUtils.ceTXybVl("train_irctc_page", p497q7.Lx1jI.mdZSo(this), com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, null, "cancel_booking_popup_successfully_loads", "/trains/irctc", this, null);
    }

    public final void aIDER() {
        if (com.travel.train.utils.W7Cnq5.dUI84() == null || com.travel.train.utils.W7Cnq5.dUI84().getTrainIrctcPageReloadConfig() == null) {
            this.pLwVUFgf = CJRTrainUtils.myMyVU(this);
        } else {
            this.pLwVUFgf = com.travel.train.utils.W7Cnq5.dUI84().getTrainIrctcPageReloadConfig();
        }
        CJRTrainIrctcPageReloadConfig cJRTrainIrctcPageReloadConfig = this.pLwVUFgf;
        if (cJRTrainIrctcPageReloadConfig == null || this.jG3Kcwxd == null) {
            return;
        }
        if (TextUtils.isEmpty(cJRTrainIrctcPageReloadConfig.getImageUrl())) {
            this.jG3Kcwxd.ivProgress.setVisibility(8);
        } else {
            com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this).aXYSYCVY().pIeOLUO0(this.pLwVUFgf.getImageUrl()).oFBLnx7(this.jG3Kcwxd.ivProgress);
        }
        if (TextUtils.isEmpty(this.pLwVUFgf.getRetryTitle())) {
            this.jG3Kcwxd.tvTitle.setText(getString(F9.W7Cnq5.pre_t_irctc_progress_bar_title));
        } else {
            this.jG3Kcwxd.tvTitle.setText(this.pLwVUFgf.getRetryTitle());
        }
        if (TextUtils.isEmpty(this.pLwVUFgf.getRetryFirstMessage())) {
            this.jG3Kcwxd.tvMessage.setText(getString(F9.W7Cnq5.pre_t_irctc_progress_bar_message));
        } else {
            this.jG3Kcwxd.tvMessage.setText(this.pLwVUFgf.getRetryFirstMessage());
        }
    }

    @Override // L9.RFQ3AA8
    public void aJzbOa5L() {
        if (!TextUtils.isEmpty(this.jjhZYMmG)) {
            com.travel.train.utils.SFMiYa.eszJ2B0a().handleDeeplink(this, this.jjhZYMmG, new Bundle());
        } else {
            if (com.travel.train.utils.W7Cnq5.dUI84() == null || TextUtils.isEmpty(com.travel.train.utils.W7Cnq5.dUI84().getCreateIrctcAccountWebpageUrl())) {
                return;
            }
            CJRTrainUtils.wtGiK9b(this, com.travel.train.utils.W7Cnq5.dUI84().getCreateIrctcAccountWebpageUrl(), "/trains/irctc");
        }
    }

    public boolean aYNvW() {
        this.xnFvJEz = GU39Hcg.AutoTryWithPaytmNumber;
        String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(getApplicationContext());
        if (TextUtils.isEmpty(strJQ1un5PA)) {
            eLTtT();
            return false;
        }
        CJRTrainUtils.ceTXybVl("train_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), strJQ1un5PA, this.fdmP9GD, com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, "reset_password_auto_retry_popup_loaded", "/trains/irctc", this, null);
        dtqdTx(strJQ1un5PA);
        return false;
    }

    @Override // com.travel.train.CJRTrainBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        com.travel.train.utils.SFMiYa.eLbhX59K(context);
    }

    public final /* synthetic */ void awwDYus(CJRIrctcBackOptions cJRIrctcBackOptions, View view) {
        if (cJRIrctcBackOptions != null) {
            ekiPo(cJRIrctcBackOptions);
        }
    }

    public void b2Rm3GCi(String str, String str2) {
        try {
            String strMdZSo = p497q7.Lx1jI.mdZSo(this);
            HashMap map = new HashMap();
            map.put("event_action", str);
            if (strMdZSo == null) {
                strMdZSo = "";
            }
            map.put(Ac.RFQ3AA8.GTM_EVENT_TRAIN_USER_ID, strMdZSo);
            map.put("event_category", "train_irctc_page");
            map.put("screenName", "/trains/irctc");
            map.put("event_label", this.dNE3s);
            map.put("event_label2", this.fdmP9GD);
            map.put("event_label3", com.travel.train.utils.W7Cnq5.eLbhX59K());
            map.put("event_label4", str2);
            map.put(Ac.RFQ3AA8.GTM_KEY_VERTICAL_NAME_NEW, CJRTrainUtils.n84TFkA9(this));
            com.travel.train.utils.SFMiYa.eszJ2B0a().sendCustomEventWithMap("custom_event", map, this);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void bHQIPFRl() {
        J9.VI3TfJlk vI3TfJlk = this.ca3iT;
        if (vI3TfJlk != null) {
            vI3TfJlk.aIDER();
        }
        this.lw3QOa = false;
        this.ytgMq = false;
        this.njNibPNp.loadUrl("javascript:document.getElementById('loginbutton').disabled = false");
        this.njNibPNp.loadUrl("javascript:document.getElementById('loginbuttonw').disabled = false");
        this.njNibPNp.loadUrl("javascript:document.getElementById('loginCancel').disabled = false");
        this.njNibPNp.loadUrl("javascript:document.getElementById('loginForget').disabled = false");
        this.njNibPNp.loadUrl("javascript:document:enableForm()");
    }

    public final /* synthetic */ void bPMWP(View view) {
        this.egwiL.dismiss();
        CJRTrainUtils.egsKh("train_irctc_page", com.travel.train.utils.W7Cnq5.eLbhX59K(), "go_to_order_summary_clicked", "/trains/irctc", this);
        l67YuttP("Back options api error dialog label click");
    }

    public final void bbm3Ae8Q(String str) {
        try {
            CJRTrainUtils.ceTXybVl("train_irctc_page", str, com.travel.train.utils.W7Cnq5.eLbhX59K(), this.fdmP9GD, "", "", "", "train_irctc_back_popup_clicked", "/trains/irctc", this, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final /* synthetic */ void cHqesYC(View view) {
        if (this.hPPIn.btnReload.getVisibility() == 0) {
            CJRTrainUtils.ceTXybVl("train_irctc_page", p497q7.Lx1jI.mdZSo(this), com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, null, "error_while_loading_popup_cross_clicked", "/trains/irctc", this, null);
        } else {
            CJRTrainUtils.ceTXybVl("train_irctc_page", com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, null, null, "cancel_booking_popup_cross", "/trains/irctc", this, null);
        }
        this.egwiL.dismiss();
        bHQIPFRl();
        ii763sXT();
    }

    public boolean cVesuPTl() {
        this.xnFvJEz = GU39Hcg.AutoTryWithEmailId;
        String strBsO5Vo = this.aunfN;
        if (strBsO5Vo == null) {
            strBsO5Vo = com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext()).bsO5Vo(p497q7.SFMiYa.IRCTC_REGISTERED_EMAIL_ID, "", false);
        }
        String str = strBsO5Vo;
        if (TextUtils.isEmpty(str)) {
            eLTtT();
            return false;
        }
        CJRTrainUtils.ceTXybVl("train_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), str, this.fdmP9GD, com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, "reset_password_auto_retry_popup_loaded", "/trains/irctc", this, null);
        dtqdTx(str);
        return false;
    }

    public final void catQJwg() {
        if (this.xnFvJEz == GU39Hcg.AutoTryWithEnteredNumber && com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerBooleanValue("enableTrainAssistAutoRetry", false)) {
            idA9qq();
        } else {
            eLTtT();
        }
    }

    public void dtqdTx(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isDigitsOnly(str)) {
            str2 = str;
            str = "";
        } else {
            str2 = "";
        }
        String strBsO5Vo = this.nhkrxQ;
        if (strBsO5Vo == null) {
            strBsO5Vo = com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext()).bsO5Vo(p497q7.SFMiYa.IRCTC_REGISTERED_USER_ID, "", false);
        }
        z8FYmQ(str, str2, strBsO5Vo);
    }

    public final /* synthetic */ void eKMa02P(View view) {
        CJRTrainUtils.d3penA("train_irctc_page", qH1ZRC("sourceStationCode"), qH1ZRC("destinationStationCode"), qH1ZRC("departureDate"), qH1ZRC(Item.KEY_CLASS), null, null, qH1ZRC(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_help_cta_clicked", "/trains/irctc", this, null);
        com.travel.train.utils.W7Cnq5.uYRSwDm("irctc_cancel_options");
        this.rVVCuD = false;
        this.w8CBmK = System.currentTimeMillis();
        r3XKhbvb();
        this.ytgMq = true;
    }

    public void eLTtT() {
        this.xnFvJEz = GU39Hcg.NoAutoTry;
        if (TextUtils.isEmpty(this.fdmP9GD)) {
            return;
        }
        ii763sXT();
        K9.Bv3FS bv3FSWfoNLtWI = K9.Bv3FS.wfoNLtWI(this.fdmP9GD, this.v89owQ);
        this.yTL1Gt = bv3FSWfoNLtWI;
        bv3FSWfoNLtWI.show(getSupportFragmentManager(), "FJRIrctcGeneratePasswordBottomSheetFragment");
    }

    public final /* synthetic */ void eYV4OT() {
        PreTIrctcLoadingProgressBottomsheetLayoutBinding preTIrctcLoadingProgressBottomsheetLayoutBinding = this.jG3Kcwxd;
        if (preTIrctcLoadingProgressBottomsheetLayoutBinding != null) {
            preTIrctcLoadingProgressBottomsheetLayoutBinding.btnRetry.setVisibility(0);
        }
    }

    public final void eeNMl(String str, String str2, String str3) {
        if (isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(str);
        builder.setMessage(str2);
        builder.setPositiveButton(str3, new RFQ3AA8());
        builder.create().show();
    }

    public final void egPsQi() {
        Handler handler = this.x7Pg0Y;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.x7Pg0Y.postDelayed(new Runnable() { // from class: com.travel.train.activity.IMpOqqn
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eYV4OT();
                }
            }, ((long) this.pLwVUFgf.getRetryShowTime()) * 1000);
        }
    }

    public final void ekiPo(CJRIrctcBackOptions cJRIrctcBackOptions) {
        WebView webView;
        if (TextUtils.isEmpty(cJRIrctcBackOptions.getOptionType())) {
            return;
        }
        String optionType = cJRIrctcBackOptions.getOptionType();
        optionType.getClass();
        switch (optionType) {
            case "cancel":
                CJRTrainUtils.egsKh("train_irctc_page", com.travel.train.utils.W7Cnq5.eLbhX59K(), "proceed_with_cancellation", "/trains/irctc", this);
                bbm3Ae8Q(cJRIrctcBackOptions.getEventLabel());
                if (!TextUtils.isEmpty(cJRIrctcBackOptions.getCallbackUrl()) && (webView = this.njNibPNp) != null) {
                    webView.loadUrl(cJRIrctcBackOptions.getCallbackUrl());
                    this.egwiL.dismiss();
                    break;
                } else {
                    this.egwiL.dismiss();
                    l67YuttP("By Proceed with cancellation");
                    break;
                }
                break;
            case "changeUserId":
                CJRTrainUtils.egsKh("train_irctc_page", com.travel.train.utils.W7Cnq5.eLbhX59K(), "forgot_irctc_userid", "/trains/irctc", this);
                bbm3Ae8Q(cJRIrctcBackOptions.getEventLabel());
                fNlKEW8();
                break;
            case "deeplink":
                if (!TextUtils.isEmpty(cJRIrctcBackOptions.getCallbackUrl())) {
                    bbm3Ae8Q(cJRIrctcBackOptions.getEventLabel());
                    this.egwiL.dismiss();
                    ii763sXT();
                    Bundle bundle = new Bundle();
                    bundle.putString("origin", "deeplinking");
                    bundle.putString("From", "irctcLogin");
                    com.travel.train.utils.SFMiYa.eszJ2B0a().handleDeeplink(this, cJRIrctcBackOptions.getCallbackUrl(), bundle);
                    break;
                }
                break;
            case "pageLoad":
                CJRTrainUtils.egsKh("train_irctc_page", com.travel.train.utils.W7Cnq5.eLbhX59K(), "capcha_didnt_load", "/trains/irctc", this);
                bbm3Ae8Q(cJRIrctcBackOptions.getEventLabel());
                this.egwiL.dismiss();
                ii763sXT();
                break;
            case "webview":
                if (!TextUtils.isEmpty(cJRIrctcBackOptions.getCallbackUrl())) {
                    bbm3Ae8Q(cJRIrctcBackOptions.getEventLabel());
                    this.egwiL.dismiss();
                    ii763sXT();
                    Intent intent = new Intent(this, (Class<?>) AJREmbedWebView.class);
                    intent.putExtra("url", cJRIrctcBackOptions.getCallbackUrl());
                    intent.putExtra("From", "irctcLogin");
                    startActivity(intent);
                    break;
                }
                break;
            case "forgotPwd":
                bbm3Ae8Q(cJRIrctcBackOptions.getEventLabel());
                this.egwiL.dismiss();
                ii763sXT();
                aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this);
                Intent intent2 = new Intent();
                intent2.setAction("reset-password-action");
                mY3jRAXYSYCVY.zDWsfFRp(intent2);
                break;
        }
    }

    @Override // com.travel.train.utils.N1vNRFSd.Lx1jI
    public void elpzZmY() {
        p562sd.W7Cnq5 w7Cnq5 = this.qIFPdAS;
        if (w7Cnq5 != null) {
            w7Cnq5.dismissAllowingStateLoss();
            iqeJCB(null, this.rIHX3);
        }
    }

    public final void fNlKEW8() {
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.iKLSkMU1;
        if (recentBookingBody != null) {
            if (recentBookingBody.getmUserIdList() == null || this.iKLSkMU1.getmUserIdList().isEmpty()) {
                com.travel.train.utils.W7Cnq5.uYRSwDm(this.rVVCuD ? "irctc_back_forgot_userid_enter_irctc_user_id_new_user_pop_up" : "irctc_cancel_forgot_userid_enter_irctc_user_id_new_user_pop_up");
                com.travel.train.utils.W7Cnq5.zPJpxWz(this.rVVCuD ? "irctc_back_forgot_userid_enter_irctc_user_id_new_user_pop_up" : "irctc_cancel_forgot_userid_enter_irctc_user_id_new_user_pop_up");
                CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.eszJ2B0a(), com.travel.train.utils.W7Cnq5.eLbhX59K(), com.travel.train.utils.W7Cnq5.osx7Pl0E(), CJRTrainUtils.sMxPLer(), null, null, "enter_irctc_userid_loaded", "/trains/irctc", this, CJRTrainUtils.oyaOvpOs(this));
                Bundle bundle = new Bundle();
                bundle.putSerializable("train_recent_bookings", this.iKLSkMU1);
                K9.ItX6BnZf itX6BnZfUjRx4Hw0 = K9.ItX6BnZf.ujRx4Hw0(bundle);
                this.qIFPdAS = itX6BnZfUjRx4Hw0;
                itX6BnZfUjRx4Hw0.show(getSupportFragmentManager(), "FJRNewUserIrctcDetailsBottomSheetFragment");
                return;
            }
            com.travel.train.utils.W7Cnq5.uYRSwDm(this.rVVCuD ? "irctc_back_forgot_userid_confirm_irctc_details_old_user_pop_up" : "irctc_cancel_forgot_userid_confirm_irctc_details_old_user_pop_up");
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), String.valueOf(this.iKLSkMU1.getmUserIdList().size()), com.travel.train.utils.W7Cnq5.eLbhX59K(), com.travel.train.utils.W7Cnq5.osx7Pl0E(), null, null, "irctc_user_list_loaded", "/trains/irctc", this, CJRTrainUtils.oyaOvpOs(this));
            hbAvDA5();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("train_recent_bookings", this.iKLSkMU1);
            K9.BgOcqi bgOcqiZLvhw = K9.BgOcqi.zLvhw(bundle2);
            this.qIFPdAS = bgOcqiZLvhw;
            bgOcqiZLvhw.show(getSupportFragmentManager(), "FJRTrainConfirmIrctcDetailsBottomSheetFragment");
        }
    }

    public final void gPR8wSDL(boolean z10) {
        if (this.qfNLGfG) {
            return;
        }
        sendScreenLoadTimeEvent("train_irctc_page", "/trains/irctc", com.travel.train.utils.W7Cnq5.eLbhX59K(), z10);
        this.qfNLGfG = true;
    }

    @Override // L9.RFQ3AA8
    public void gbFHS2(CJRIRCTCUserStatus cJRIRCTCUserStatus) {
        this.utI2b6 = new com.travel.train.utils.N1vNRFSd(this, this, null, getSupportFragmentManager(), false, false, this.jjhZYMmG);
        this.rIHX3 = cJRIRCTCUserStatus.getUserBody().getUserId();
        this.utI2b6.sgXstV(cJRIRCTCUserStatus);
    }

    public final void h8vFiYqL(JSONObject jSONObject) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next.startsWith("event_label") || next.startsWith("pulse_hc") || next.startsWith("dimension")) {
                    this.pJRO5.put(next, jSONObject.get(next));
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void hKDYFgjB() {
        this.hPPIn.tvTitle.setVisibility(4);
        this.hPPIn.tvDescription.setVisibility(4);
        this.hPPIn.rvOptions.setVisibility(8);
        this.hPPIn.btnReload.setVisibility(8);
        this.hPPIn.tvGoToOrderSummary.setVisibility(8);
        this.hPPIn.llLottieProgressBar.setVisibility(0);
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.hPPIn.lavProgressBar);
    }

    public final void hTBFqFPh(String str, String str2) {
        if (p497q7.Lx1jI.eGN7m5(this)) {
            String appManagerStringValue = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("trainRedirectionTrackUrl", "");
            if (TextUtils.isEmpty(appManagerStringValue)) {
                return;
            }
            String str3 = appManagerStringValue + "transaction_id" + p497q7.SFMiYa.EQUAL_TO + this.zYD7SXW6 + "&type=irctc_redirect&status" + p497q7.SFMiYa.EQUAL_TO + str2;
            if (!TextUtils.isEmpty(str)) {
                str3 = str3 + "&info=" + str;
            }
            p497q7.Lx1jI.cSLNcU("TR", str3);
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_irctc_login_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(CJRTrainUtils.osx7Pl0E(this, p497q7.Lx1jI.eLbhX59K(this, str3))).setRequestHeaders(CJRTrainUtils.zPJpxWz(this)).setModel(new CJRTrainTrackingInfo()).setPaytmCommonApiListener(this).build();
            cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    /* JADX INFO: renamed from: handleBackPress, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$0() {
        CJRTrainUtils.ceTXybVl("train_irctc_page", this.dNE3s, p497q7.Lx1jI.mdZSo(this), null, null, null, null, Ac.RFQ3AA8.GTM_EVENT_TRAIN_IRCTC_BACK_BUTTON_CLICKED, "/trains/irctc", this, null);
        com.travel.train.utils.W7Cnq5.uYRSwDm("irctc_back_options");
        this.rVVCuD = true;
        r3XKhbvb();
        nixfT0("back");
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        String string;
        String string2;
        byte[] bArr;
        if (isDestroyed() || isFinishing()) {
            return;
        }
        rezJjFJo();
        int i11 = XbU7b.eszJ2B0a[this.xnFvJEz.ordinal()];
        if (i11 == 1) {
            aYNvW();
            return;
        }
        if (i11 == 2) {
            cVesuPTl();
            return;
        }
        if (i11 == 3) {
            CJRTrainUtils.ceTXybVl("train_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), this.fdmP9GD, com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, "reset_password_auto_retry_fails", "/trains/irctc", this, null);
            eLTtT();
            return;
        }
        CJRNewErrorFormat cJRNewErrorFormat = new CJRNewErrorFormat();
        NetworkResponse networkResponse = networkCustomError.networkResponse;
        if (networkResponse != null && (bArr = networkResponse.data) != null) {
            try {
                cJRNewErrorFormat = (CJRNewErrorFormat) new Gson().fromJson(new String(bArr), CJRNewErrorFormat.class);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        if (cJRNewErrorFormat != null && cJRNewErrorFormat.getStatus() != null && cJRNewErrorFormat.getStatus().getMessage() != null && !TextUtils.isEmpty(cJRNewErrorFormat.getStatus().getMessage().getTitle()) && !TextUtils.isEmpty(cJRNewErrorFormat.getStatus().getMessage().getMessage())) {
            string = cJRNewErrorFormat.getStatus().getMessage().getTitle();
            string2 = cJRNewErrorFormat.getStatus().getMessage().getMessage();
        } else if (TextUtils.isEmpty(networkCustomError.getMessage()) || networkCustomError.getAlertTitle() == null || networkCustomError.getAlertMessage() == null) {
            string = getResources().getString(F9.W7Cnq5.network_error_heading);
            string2 = getResources().getString(F9.W7Cnq5.network_error_message_train);
        } else {
            string = networkCustomError.getAlertTitle();
            string2 = networkCustomError.getAlertMessage();
        }
        eeNMl(string, string2, getResources().getString(F9.W7Cnq5.continue_text));
    }

    public final void hbAvDA5() {
        if (this.pl7gz != null && this.iKLSkMU1.getmUserIdList() != null && !this.iKLSkMU1.getmUserIdList().isEmpty()) {
            Iterator<CJRIRCTCuserId> it2 = this.iKLSkMU1.getmUserIdList().iterator();
            while (it2.hasNext()) {
                if (it2.next().getmUserId().equals(this.pl7gz.getmUserId())) {
                    this.pl7gz.setChecked(true);
                }
            }
            return;
        }
        String strQ1ORKN = CJRTrainUtils.q1ORKN(this);
        CJRIRCTCuserId cJRIRCTCuserIdJpIDt = jpIDt(strQ1ORKN);
        this.pl7gz = cJRIRCTCuserIdJpIDt;
        if (cJRIRCTCuserIdJpIDt != null) {
            cJRIRCTCuserIdJpIDt.setChecked(true);
        } else {
            this.iKLSkMU1.setNewExistingUserId(strQ1ORKN);
        }
    }

    public final void iQdQxA() {
        try {
            if (!isFinishing() && this.xnFvJEz != GU39Hcg.AutoTryWithEmailId && com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.READ_SMS") && this.cOkM2 == null) {
                CJRSmsReceiver cJRSmsReceiver = new CJRSmsReceiver();
                this.cOkM2 = cJRSmsReceiver;
                cJRSmsReceiver.eszJ2B0a(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
                intentFilter.setPriority(1000);
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        registerReceiver(this.cOkM2, intentFilter, "android.permission.RECEIVE_SMS", null, 2);
                    } else {
                        registerReceiver(this.cOkM2, intentFilter, "android.permission.RECEIVE_SMS", null);
                    }
                    p497q7.Lx1jI.cSLNcU("SmsReceiver", getClass().getSimpleName() + " : register");
                } catch (Exception e10) {
                    e = e10;
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e.getMessage();
                    }
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public boolean idA9qq() {
        this.xnFvJEz = GU39Hcg.AutoTryWithEnteredNumber;
        String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(getApplicationContext());
        String strBsO5Vo = this.gzG2nSGx;
        if (strBsO5Vo == null) {
            strBsO5Vo = com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext()).bsO5Vo(p497q7.SFMiYa.IRCTC_REGISTERED_MOBILE_NUMBER, "", false);
        }
        String str = strBsO5Vo;
        if (TextUtils.isEmpty(strJQ1un5PA)) {
            return false;
        }
        if (!TextUtils.isEmpty(str) && strJQ1un5PA.equals(str)) {
            aYNvW();
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            aYNvW();
            return false;
        }
        CJRTrainUtils.ceTXybVl("train_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), str, this.fdmP9GD, com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, "reset_password_auto_retry_popup_loaded", "/trains/irctc", this, null);
        dtqdTx(str);
        return false;
    }

    @Override // L9.RFQ3AA8
    public void iqeJCB(CJRIRCTCuserId cJRIRCTCuserId, String str) {
        if (cJRIRCTCuserId != null) {
            this.pl7gz = cJRIRCTCuserId;
            this.dUMDR3 = cJRIRCTCuserId.getmUserId();
            pWVfDNv();
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            CJRIRCTCuserId cJRIRCTCuserIdJpIDt = jpIDt(str);
            this.pl7gz = cJRIRCTCuserIdJpIDt;
            this.dUMDR3 = str;
            if (cJRIRCTCuserIdJpIDt == null) {
                pWVfDNv();
            } else if (cJRIRCTCuserIdJpIDt.getCanProceed()) {
                pWVfDNv();
            } else {
                fNlKEW8();
            }
        }
    }

    public CJRIRCTCuserId jpIDt(String str) {
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.iKLSkMU1;
        if (recentBookingBody == null || recentBookingBody.getmUserIdList() == null || this.iKLSkMU1.getmUserIdList().isEmpty()) {
            return null;
        }
        for (CJRIRCTCuserId cJRIRCTCuserId : this.iKLSkMU1.getmUserIdList()) {
            if (str.equals(cJRIRCTCuserId.getmUserId())) {
                return cJRIRCTCuserId;
            }
        }
        return null;
    }

    public final void k1LND7E1() {
        if (this.hPPIn.llLottieProgressBar.getVisibility() == 0) {
            this.hPPIn.llLottieProgressBar.setVisibility(8);
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(this.hPPIn.lavProgressBar);
            this.hPPIn.tvTitle.setVisibility(0);
            this.hPPIn.tvDescription.setVisibility(0);
            this.hPPIn.rvOptions.setVisibility(0);
        }
    }

    public final /* synthetic */ void k5jtefQd(DialogInterface dialogInterface, int i10) {
        l67YuttP("");
    }

    public final void kNsovV() {
        Dialog dialog = new Dialog(this);
        this.egwiL = dialog;
        dialog.requestWindowFeature(1);
        this.egwiL.setCanceledOnTouchOutside(false);
        this.egwiL.setCancelable(false);
        PreTTrainIrctcBackOptionsDialogBinding preTTrainIrctcBackOptionsDialogBindingInflate = PreTTrainIrctcBackOptionsDialogBinding.inflate(getLayoutInflater(), null, false);
        this.hPPIn = preTTrainIrctcBackOptionsDialogBindingInflate;
        this.egwiL.setContentView(preTTrainIrctcBackOptionsDialogBindingInflate.getRoot());
        Window window = this.egwiL.getWindow();
        window.setLayout(-1, -2);
        window.setGravity(80);
        window.setBackgroundDrawable(new ColorDrawable(0));
        this.egwiL.show();
    }

    public final /* synthetic */ void kizXFy(View view) {
        CJRTrainUtils.d3penA("train_irctc_page", qH1ZRC("sourceStationCode"), qH1ZRC("destinationStationCode"), qH1ZRC("departureDate"), qH1ZRC(Item.KEY_CLASS), null, null, qH1ZRC(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_reload_cta_clicked", "/trains/irctc", this, null);
        ii763sXT();
    }

    public final void l67YuttP(String str) {
        HashMap map = new HashMap();
        map.put("From", "Payment");
        map.put("source", str);
        if (!TextUtils.isEmpty(this.mmRtg)) {
            map.put("data", this.mmRtg);
        }
        this.screenName = "/trains/order-summary";
        CJRTrainUtils.eImdmIyv(this, this.iAc5tE, this.dNE3s, map);
        finish();
    }

    public void l9JoL(final CJRCommonNetworkCall cJRCommonNetworkCall, final String str, final String str2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(str);
        builder.setMessage(str2);
        builder.setPositiveButton(getString(F9.W7Cnq5.network_retry_yes), new DialogInterface.OnClickListener() { // from class: com.travel.train.activity.ItX6BnZf
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.njNibPNp.rVUZ0kT(cJRCommonNetworkCall, str, str2, dialogInterface, i10);
            }
        });
        builder.setNegativeButton(getString(F9.W7Cnq5.back_text), new DialogInterface.OnClickListener() { // from class: com.travel.train.activity.GMtmhHQ
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.njNibPNp.k5jtefQd(dialogInterface, i10);
            }
        });
        builder.setCancelable(false);
        builder.show();
    }

    public final void lF33E() {
        try {
            Dialog dialog = new Dialog(this);
            this.vo5p9AUA = dialog;
            dialog.requestWindowFeature(1);
            this.vo5p9AUA.setCanceledOnTouchOutside(false);
            this.vo5p9AUA.setCancelable(false);
            PreTIrctcLoadingProgressBottomsheetLayoutBinding preTIrctcLoadingProgressBottomsheetLayoutBindingInflate = PreTIrctcLoadingProgressBottomsheetLayoutBinding.inflate(getLayoutInflater(), null, false);
            this.jG3Kcwxd = preTIrctcLoadingProgressBottomsheetLayoutBindingInflate;
            this.vo5p9AUA.setContentView(preTIrctcLoadingProgressBottomsheetLayoutBindingInflate.getRoot());
            Window window = this.vo5p9AUA.getWindow();
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            aIDER();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final /* synthetic */ void lambda$onCreate$1() {
        wfoNLtWI(this.fdmP9GD);
    }

    public String loUCr() {
        return this.vskcqLTQ;
    }

    public final void mEx3H() {
        this.jac3rpKK.zY0gbzI().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.travel.train.activity.AXWzg4r
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.zECWbFJ((CJRTrainIrctcBackOptionsApiResponse) obj);
            }
        });
        this.jac3rpKK.fxjjp3L().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.travel.train.activity.JmXmcSi
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.tGEOvI2((CJRTrainOrderStatus) obj);
            }
        });
        this.jac3rpKK.m8rcW6().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.travel.train.activity.Jg4Z0Io9
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AJRTrainLoginActivity.qfNLGfG((CJRTrainMsgResponse) obj);
            }
        });
        this.jac3rpKK.lJEvO().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.travel.train.activity.XR9Xco
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.zQo6G((CJRTrainRecentBooking) obj);
            }
        });
        this.jac3rpKK.cS1hSU().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.travel.train.activity.H8UuVVi
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.yhZm6((Boolean) obj);
            }
        });
        this.jac3rpKK.hOufK().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.travel.train.activity.LksRT6
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.oXxpXY((Boolean) obj);
            }
        });
        this.jac3rpKK.mO2eijT().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.travel.train.activity.RkdvoZ
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.oBgel((CJRTrainNetworkErrorModel) obj);
            }
        });
    }

    public final void mOqPmzTu() {
        String strNgYtJ1cC = ngYtJ1cC();
        if (TextUtils.isEmpty(this.zYD7SXW6) || TextUtils.isEmpty(this.dNE3s) || TextUtils.isEmpty(strNgYtJ1cC)) {
            o5jRF();
            return;
        }
        CJRTrainIrctcBackOptionsApiRequest cJRTrainIrctcBackOptionsApiRequest = new CJRTrainIrctcBackOptionsApiRequest();
        cJRTrainIrctcBackOptionsApiRequest.setTransactionId(this.zYD7SXW6);
        cJRTrainIrctcBackOptionsApiRequest.setOrderId(this.dNE3s);
        cJRTrainIrctcBackOptionsApiRequest.setVersion(p497q7.Lx1jI.aNB31q(this));
        cJRTrainIrctcBackOptionsApiRequest.setClient(p497q7.Bv3FS.zDWsfFRp);
        this.jac3rpKK.p5ixf7A(strNgYtJ1cC, CJRTrainUtils.qLLw0g(this), cJRTrainIrctcBackOptionsApiRequest);
    }

    public final /* synthetic */ Unit nZA6mbkU(CJRIrctcBackOptions cJRIrctcBackOptions) {
        ekiPo(cJRIrctcBackOptions);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ void ncaY0ovd(View view) {
        onBackPressed();
    }

    public final String ngYtJ1cC() {
        String appManagerStringValue = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("trainIrctcBackOptionsApiUrl", "");
        return (!TextUtils.isEmpty(appManagerStringValue) && URLUtil.isValidUrl(appManagerStringValue) && p497q7.Lx1jI.ywA25jds(this)) ? CJRTrainUtils.osx7Pl0E(this, p497q7.Lx1jI.eLbhX59K(this, appManagerStringValue)) : "";
    }

    public final void nixfT0(String str) {
        this.njNibPNp.evaluateJavascript("(function() { return (document.getElementById('time').textContent); })();", new LNd998w(new String[]{""}, str));
    }

    public final void o5jRF() {
        CJRTrainOrderStatus.CJRErrorCard cJRErrorCard = this.gWHlGdCk;
        if (cJRErrorCard != null) {
            this.hPPIn.tvTitle.setText(cJRErrorCard.getTitle());
            this.hPPIn.tvDescription.setText(this.gWHlGdCk.getDescription());
            this.hPPIn.btnReload.setText(this.gWHlGdCk.getButton1Text());
            this.hPPIn.tvGoToOrderSummary.setText(this.gWHlGdCk.getButton2Text());
        } else {
            this.hPPIn.tvTitle.setText(getString(F9.W7Cnq5.pre_t_error_while_loading));
            this.hPPIn.tvDescription.setText(getString(F9.W7Cnq5.pre_t_error_while_loading_description));
            this.hPPIn.btnReload.setText(F9.W7Cnq5.pre_t_reload);
            this.hPPIn.tvGoToOrderSummary.setText(F9.W7Cnq5.pre_t_go_to_order_summary);
        }
        this.hPPIn.rvOptions.setVisibility(8);
        this.hPPIn.btnReload.setVisibility(0);
        CJRTrainUtils.eTQUrp(this.hPPIn.btnReload, new Function0() { // from class: com.travel.train.activity.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.njNibPNp.y2LsG();
            }
        });
        this.hPPIn.tvGoToOrderSummary.setVisibility(0);
        TextView textView = this.hPPIn.tvGoToOrderSummary;
        textView.setPaintFlags(8 | textView.getPaintFlags());
        this.hPPIn.tvGoToOrderSummary.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.activity.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.bPMWP(view);
            }
        });
        CJRTrainUtils.ceTXybVl("train_irctc_page", String.valueOf(CJRTrainUtils.jAM6dcNA(this.w8CBmK)), p497q7.Lx1jI.mdZSo(this), com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, "error_while_loading_popup_appeared", "/trains/irctc", this, null);
    }

    @Override // L9.RFQ3AA8
    public void o8XBpFs() {
        com.travel.train.utils.N1vNRFSd n1vNRFSd = new com.travel.train.utils.N1vNRFSd(this, this, null, getSupportFragmentManager(), false, true, this.jjhZYMmG);
        this.utI2b6 = n1vNRFSd;
        n1vNRFSd.oFBLnx7();
    }

    public final /* synthetic */ void oBgel(CJRTrainNetworkErrorModel cJRTrainNetworkErrorModel) {
        if (cJRTrainNetworkErrorModel != null) {
            if (TextUtils.isEmpty(cJRTrainNetworkErrorModel.getmErrorTitle())) {
                cJRTrainNetworkErrorModel.setmErrorTitle(getString(F9.W7Cnq5.network_error_heading));
            }
            if (TextUtils.isEmpty(cJRTrainNetworkErrorModel.getmErrorMessage())) {
                cJRTrainNetworkErrorModel.setmErrorMessage(getString(F9.W7Cnq5.network_error_message_train));
            }
            if (cJRTrainNetworkErrorModel.getmDataModel() != null && (cJRTrainNetworkErrorModel.getmDataModel() instanceof CJRTrainIrctcBackOptionsApiResponse)) {
                o5jRF();
                this.hPPIn.tvTitle.setText(cJRTrainNetworkErrorModel.getmErrorTitle());
                this.hPPIn.tvDescription.setText(cJRTrainNetworkErrorModel.getmErrorMessage());
                return;
            }
            eeNMl(cJRTrainNetworkErrorModel.getmErrorTitle(), cJRTrainNetworkErrorModel.getmErrorMessage(), getResources().getString(F9.W7Cnq5.continue_text));
            if (cJRTrainNetworkErrorModel.getmDataModel() == null || !(cJRTrainNetworkErrorModel.getmDataModel() instanceof CJRTrainOrderStatus)) {
                return;
            }
            CJRTrainUtils.eLbhX59K(this, this.fdmP9GD);
            this.pl7gz = null;
            this.dUMDR3 = "";
        }
    }

    @Override // K9.AXWzg4r.RFQ3AA8
    public void oFBLnx7(boolean z10) {
        ii763sXT();
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.READ_SMS")) {
            zHXKq7();
        } else if (z10) {
            ujRx4Hw0();
        }
    }

    public final /* synthetic */ Unit oTNo2() {
        int i10 = this.xKNXp + 1;
        this.xKNXp = i10;
        if (i10 <= this.pLwVUFgf.getRetryCount()) {
            this.fhDfH = true;
            this.jG3Kcwxd.btnRetry.setVisibility(8);
            egPsQi();
            ii763sXT();
        } else {
            l67YuttP("Irctc progress dialog retry click");
        }
        CJRTrainUtils.ceTXybVl("train_irctc_page", com.travel.train.utils.W7Cnq5.eLbhX59K(), this.fdmP9GD, this.dNE3s, String.valueOf(this.xKNXp), null, null, "irctc_load_popup_retry_clicked", "/trains/irctc", this, null);
        return Unit.INSTANCE;
    }

    public final void oXeC8() {
        if (com.travel.train.utils.W7Cnq5.dUI84() == null) {
            this.jac3rpKK.t6NhO2(CJRTrainUtils.zPJpxWz(this), p497q7.Lx1jI.eS7gMnr(this).equals(q7.SFMiYa.RFQ3AA8.RESELLER.name()));
        }
    }

    public final /* synthetic */ void oXxpXY(Boolean bool) {
        if (bool.booleanValue()) {
            showProgressDialog(this, getString(F9.W7Cnq5.please_wait_progress_msg));
        } else {
            removeProgressDialog();
        }
    }

    @Override // com.travel.train.CJRTrainBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == p497q7.SFMiYa.INTENT_IRCTCT_SIGN_UP_SUCCESS && i11 == -1 && intent != null && !TextUtils.isEmpty(intent.getStringExtra("intent_extra_created_irctc_id"))) {
            this.dUMDR3 = intent.getStringExtra("intent_extra_created_irctc_id");
            p562sd.W7Cnq5 w7Cnq5 = this.qIFPdAS;
            if (w7Cnq5 != null) {
                w7Cnq5.dismissAllowingStateLoss();
                pWVfDNv();
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        String strJQ1un5PA = "";
        if (iJRPaytmDataModel instanceof CJRCancelRequest) {
            CJRCancelRequest cJRCancelRequest = (CJRCancelRequest) iJRPaytmDataModel;
            if (cJRCancelRequest.getmStatus() != null && cJRCancelRequest.getmStatus().getmResult().equalsIgnoreCase("success")) {
                l67YuttP("");
            }
        } else if (iJRPaytmDataModel instanceof CJRTrainForgotPassword) {
            CJRTrainForgotPassword cJRTrainForgotPassword = (CJRTrainForgotPassword) iJRPaytmDataModel;
            rezJjFJo();
            if (cJRTrainForgotPassword.getForgotPasswordStatus() == null || cJRTrainForgotPassword.getForgotPasswordStatus().getResult() == null || !cJRTrainForgotPassword.getForgotPasswordStatus().getResult().equalsIgnoreCase("success")) {
                return;
            }
            com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext()).wtGiK9b("forgot_password_irctc_user_id", this.fdmP9GD, false);
            int i10 = XbU7b.eszJ2B0a[this.xnFvJEz.ordinal()];
            if (i10 == 1) {
                String strBsO5Vo = this.gzG2nSGx;
                if (strBsO5Vo == null) {
                    strBsO5Vo = com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext()).bsO5Vo(p497q7.SFMiYa.IRCTC_REGISTERED_MOBILE_NUMBER, "", false);
                }
                strJQ1un5PA = strBsO5Vo;
            } else if (i10 == 2) {
                strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(getApplicationContext());
            } else if (i10 == 3) {
                strJQ1un5PA = com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext()).bsO5Vo(p497q7.SFMiYa.IRCTC_REGISTERED_EMAIL_ID, "", false);
            }
            String str = strJQ1un5PA;
            CJRTrainUtils.ceTXybVl("train_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), str, this.fdmP9GD, com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, "reset_password_auto_retry_succeeds", "/trains/irctc", this, null);
            if (!TextUtils.isEmpty(str)) {
                K9.AXWzg4r.cHqesYC(K9.AXWzg4r.LNd998w.SENDING_PASSWORD, str, this.xnFvJEz == GU39Hcg.AutoTryWithEmailId ? K9.AXWzg4r.AAnYcst.EMAIL : K9.AXWzg4r.AAnYcst.PHONE, this.v89owQ).show(getSupportFragmentManager(), "FJRIrctcPasswordBottomSheetFragment");
                return;
            }
            iQdQxA();
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle((CharSequence) null);
            builder.setMessage(cJRTrainForgotPassword.getPasswordBody().getStatus());
            builder.setPositiveButton("Ok", new N1vNRFSd());
            AlertDialog alertDialogCreate = builder.create();
            this.sRtu3PUY = alertDialogCreate;
            alertDialogCreate.setCancelable(false);
            this.sRtu3PUY.setCanceledOnTouchOutside(false);
            this.sRtu3PUY.show();
            return;
        }
        this.ca3iT.l67YuttP();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        lambda$onCreate$0();
    }

    @Override // com.travel.train.utils.N1vNRFSd.Lx1jI
    public void onCancelClick() {
        p562sd.W7Cnq5 w7Cnq5;
        com.travel.train.utils.N1vNRFSd n1vNRFSd = this.utI2b6;
        if (n1vNRFSd == null || !n1vNRFSd.z3luKc() || (w7Cnq5 = this.qIFPdAS) == null || this.egwiL == null) {
            return;
        }
        w7Cnq5.dismissAllowingStateLoss();
        this.egwiL.dismiss();
        ii763sXT();
        wfoNLtWI(this.dUMDR3);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
        setContentView(F9.XbU7b.pre_t_train_login);
        if (Build.VERSION.SDK_INT >= 33) {
            this.n9X1Hwmn = new OnBackInvokedCallback() { // from class: com.travel.train.activity.AfGFIA
                public final void onBackInvoked() {
                    this.eszJ2B0a.lambda$onCreate$0();
                }
            };
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.n9X1Hwmn);
        }
        wPmIc();
        dxmdhl6();
        mEx3H();
        oXeC8();
        a3NdtE();
        if (this.lMYBjm1Z) {
            lF33E();
        }
        Handler handler = new Handler();
        this.unpHX = handler;
        handler.post(new Runnable() { // from class: com.travel.train.activity.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$onCreate$1();
            }
        });
        this.qLTwSRg = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerBooleanValue("TrainIRCTCPaymentNativeButtons", true);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int i10 = F9.N1vNRFSd.easypayBrowserFragment;
        J9.VI3TfJlk vI3TfJlk = (J9.VI3TfJlk) supportFragmentManager.yRhi0ouT(i10);
        this.ca3iT = vI3TfJlk;
        if (vI3TfJlk == null) {
            this.ca3iT = new J9.VI3TfJlk(this.qLTwSRg);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("enable-travel-helper", com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerBooleanValue("enableTrainAssist", true));
            bundle2.putString("bundle_extra_url_matching_text", this.fuOP47Cb);
            bundle2.putBoolean("is-new-flow", this.qLTwSRg);
            this.ca3iT.setArguments(bundle2);
            getSupportFragmentManager().rtsRj().oyaOvpOs(i10, this.ca3iT).zPJpxWz();
            return;
        }
        Bundle arguments = vI3TfJlk.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("enable-travel-helper", com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerBooleanValue("enableTrainAssist", false));
        arguments.putString("bundle_extra_url_matching_text", this.fuOP47Cb);
        arguments.putBoolean("is-new-flow", this.qLTwSRg);
        this.ca3iT.setArguments(arguments);
        this.ca3iT.l9JoL(this.qLTwSRg);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.fUgw8K != null) {
            aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).osx7Pl0E(this.fUgw8K);
        }
        zLvhw();
        Handler handler = this.unpHX;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Dialog dialog = this.egwiL;
        if (dialog != null && dialog.isShowing()) {
            this.egwiL.dismiss();
            this.egwiL = null;
        }
        if (this.hPPIn != null) {
            this.hPPIn = null;
        }
        if (this.rNBr2J6 != null) {
            this.rNBr2J6 = null;
        }
        hideProgressBar();
        if (Build.VERSION.SDK_INT < 33 || this.n9X1Hwmn == null) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n9X1Hwmn);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        WebView webViewK5jtefQd = this.ca3iT.k5jtefQd("");
        this.njNibPNp = webViewK5jtefQd;
        webViewK5jtefQd.setWebChromeClient(new WebChromeClient());
        this.njNibPNp.setWebViewClient(new W7Cnq5(this.ca3iT));
        this.njNibPNp.getSettings().setJavaScriptEnabled(true);
        this.njNibPNp.getSettings().setDomStorageEnabled(true);
        this.njNibPNp.requestFocus(130);
        this.njNibPNp.setScrollBarStyle(33554432);
        this.njNibPNp.getSettings().setUseWideViewPort(true);
        this.njNibPNp.getSettings().setLoadWithOverviewMode(true);
        this.njNibPNp.getSettings().setMixedContentMode(0);
        this.bBHqyf = new AlertDialog.Builder(this).create();
        String strBsO5Vo = this.gzG2nSGx;
        if (strBsO5Vo == null) {
            strBsO5Vo = com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext()).bsO5Vo(p497q7.SFMiYa.IRCTC_REGISTERED_MOBILE_NUMBER, "", false);
        }
        this.pz7TsV = strBsO5Vo;
        this.xINpNt2d = (CJRIRCTCRedirect) getIntent().getSerializableExtra(p497q7.SFMiYa.IRCTC_REDIRECT);
        this.zYD7SXW6 = getIntent().getStringExtra("transaction_id");
        this.dNE3s = getIntent().getStringExtra("order_id");
        CJRIRCTCRedirect cJRIRCTCRedirect = this.xINpNt2d;
        if (cJRIRCTCRedirect == null || TextUtils.isEmpty(cJRIRCTCRedirect.getMwsTxnId()) || TextUtils.isEmpty(this.xINpNt2d.getMwsReturnUrl()) || this.fdmP9GD == null) {
            return;
        }
        this.gmzPK = "<html>\n<body>\n<form action=\"" + this.xINpNt2d.getMurl() + "\"\nmethod=\"post\">\n<input type=\"hidden\" name=\"wsloginId\" value=\"" + this.fdmP9GD + "\"\n/>\n<input type=\"hidden\" name=\"wsTxnId\" value=\"" + this.xINpNt2d.getMwsTxnId() + "\" />\n<input type=\"hidden\" name=\"wsReturnUrl\" value=\"" + this.xINpNt2d.getMwsReturnUrl() + "\" />\n</form>\n</body>\n<script type=\"text/javascript\">\ndocument.forms[0].submit()\n</script>\n</html>\n";
        showProgressBar();
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).eLbhX59K(this.fUgw8K, new IntentFilter("reset-password-action"));
        this.njNibPNp.loadData(this.gmzPK, "text/html; charset=UTF-8", null);
    }

    @Override // L9.AAnYcst
    public void onSmsReceived(String str, String str2) {
        J9.VI3TfJlk vI3TfJlk;
        if (isFinishing()) {
            return;
        }
        String strJdF33N = CJRTrainUtils.jdF33N(str, str2);
        if (TextUtils.isEmpty(strJdF33N) || (vI3TfJlk = this.ca3iT) == null) {
            return;
        }
        vI3TfJlk.verQq(strJdF33N);
        zLvhw();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        sendScreenTimeSpentEvent("train_irctc_page", "/trains/irctc", this.screenName, com.travel.train.utils.W7Cnq5.eLbhX59K());
        super.onStop();
    }

    @Override // L9.RFQ3AA8
    public void oqgjooY(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.travel.train.utils.N1vNRFSd n1vNRFSd = new com.travel.train.utils.N1vNRFSd(this, this, str, getSupportFragmentManager(), true, false, this.jjhZYMmG);
        this.utI2b6 = n1vNRFSd;
        n1vNRFSd.oFBLnx7();
    }

    public final void pWVfDNv() {
        String strYfybksym = yfybksym();
        if (TextUtils.isEmpty(this.dUMDR3) || TextUtils.isEmpty(this.dNE3s) || TextUtils.isEmpty(strYfybksym)) {
            return;
        }
        CJRTrainIrctcChangeUserIdApiRequest cJRTrainIrctcChangeUserIdApiRequest = new CJRTrainIrctcChangeUserIdApiRequest();
        cJRTrainIrctcChangeUserIdApiRequest.setWsUserLogin(this.dUMDR3);
        cJRTrainIrctcChangeUserIdApiRequest.setOrderId(this.dNE3s);
        cJRTrainIrctcChangeUserIdApiRequest.setClient(p497q7.Bv3FS.zDWsfFRp);
        cJRTrainIrctcChangeUserIdApiRequest.setVersion(p497q7.Lx1jI.aNB31q(this));
        this.jac3rpKK.vZ7b2(strYfybksym, CJRTrainUtils.qLLw0g(this), cJRTrainIrctcChangeUserIdApiRequest);
    }

    public final void qg4zObi() {
        J9.VI3TfJlk vI3TfJlk = this.ca3iT;
        if (vI3TfJlk != null) {
            vI3TfJlk.y2LsG();
        }
    }

    public final void r3XKhbvb() {
        try {
            kNsovV();
            if (this.tsE7SX != null) {
                aDAs2Wj();
            } else {
                mOqPmzTu();
            }
            this.hPPIn.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.activity.AliKj1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.cHqesYC(view);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final /* synthetic */ void rVUZ0kT(CJRCommonNetworkCall cJRCommonNetworkCall, String str, String str2, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (!p497q7.Lx1jI.eGN7m5(this)) {
            l9JoL(cJRCommonNetworkCall, str, str2);
        } else {
            yuVF0a();
            cJRCommonNetworkCall.performNetworkRequest();
        }
    }

    public final void rezJjFJo() {
        LottieAnimationView lottieAnimationView;
        try {
            Dialog dialog = this.tEbMphw;
            if (dialog != null && dialog.isShowing()) {
                PreTAccountCheckingDialogBinding preTAccountCheckingDialogBinding = this.vzUOf;
                if (preTAccountCheckingDialogBinding != null && (lottieAnimationView = preTAccountCheckingDialogBinding.lavAccountCheckingLoader) != null) {
                    lottieAnimationView.cancelAnimation();
                }
                this.tEbMphw.dismiss();
            }
            this.tEbMphw = null;
            this.vzUOf = null;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final Map rnrPz2FW() {
        Map map = this.pJRO5;
        if (map == null || map.isEmpty()) {
            Map map2 = this.cYUiV;
            if (map2 == null || map2.isEmpty()) {
                return null;
            }
            return this.cYUiV;
        }
        Map map3 = this.cYUiV;
        if (map3 != null && !map3.isEmpty()) {
            this.pJRO5.putAll(this.cYUiV);
        }
        return this.pJRO5;
    }

    public final void setStatusBarProperties() {
        if (Build.VERSION.SDK_INT < 30) {
            getWindow().getDecorView().setSystemUiVisibility(8448);
            return;
        }
        WindowInsetsController insetsController = getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.setSystemBarsAppearance(8, 8);
        }
    }

    public final /* synthetic */ void sxFvHXY() {
        wfoNLtWI(this.fdmP9GD);
    }

    public final /* synthetic */ void tGEOvI2(CJRTrainOrderStatus cJRTrainOrderStatus) {
        if (cJRTrainOrderStatus == null || cJRTrainOrderStatus.getOrderStatusBody() == null || cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect() == null || TextUtils.isEmpty(cJRTrainOrderStatus.getOrderStatusBody().getmIrctcUserId())) {
            return;
        }
        this.egwiL.dismiss();
        this.gmzPK = "<html>\n<body>\n<form action=\"" + cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect().getMurl() + "\"\nmethod=\"post\">\n<input type=\"hidden\" name=\"wsloginId\" value=\"" + cJRTrainOrderStatus.getOrderStatusBody().getmIrctcUserId() + "\"\n/>\n<input type=\"hidden\" name=\"wsTxnId\" value=\"" + cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect().getMwsTxnId() + "\" />\n<input type=\"hidden\" name=\"wsReturnUrl\" value=\"" + cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect().getMwsReturnUrl() + "\" />\n</form>\n</body>\n<script type=\"text/javascript\">\ndocument.forms[0].submit()\n</script>\n</html>\n";
        ii763sXT();
        this.fdmP9GD = cJRTrainOrderStatus.getOrderStatusBody().getmIrctcUserId();
        this.zYD7SXW6 = cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect().getMwsTxnId();
        this.xINpNt2d = cJRTrainOrderStatus.getOrderStatusBody().getIRCTCRedirect();
        this.dNE3s = cJRTrainOrderStatus.getOrderStatusBody().getmOrderId();
        this.tsE7SX = null;
    }

    public final void ujRx4Hw0() {
        com.paytm.utility.permission.VVpVRy.osx7Pl0E(this, "android.permission.READ_SMS", com.paytm.utility.permission.VVpVRy.MY3jR.SMS, p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS, "AJRTrainLoginActivity", "train_runtime_permission", new AAnYcst());
    }

    public SmsItem ut8kMkOs() {
        SmsItem smsItem;
        try {
            ContentResolver contentResolver = getContentResolver();
            Uri uri = Telephony.Sms.Inbox.CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"thread_id"}, "lower(address) LIKE ? OR lower(address) LIKE ? OR lower(address) LIKE ?", new String[]{"%irctci%", "%-irctci%", "%- irctci%"}, "date DESC LIMIT 1");
            long j10 = (cursorQuery == null || !cursorQuery.moveToFirst()) ? -1L : cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("thread_id"));
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (j10 == -1) {
                return null;
            }
            Cursor cursorQuery2 = getContentResolver().query(uri, new String[]{"_id", "address", ScanNPayPaymentsConstants.BODY, "date"}, "thread_id = ?", new String[]{String.valueOf(j10)}, "date DESC");
            if (cursorQuery2 == null) {
                return null;
            }
            while (cursorQuery2.moveToNext()) {
                long j11 = cursorQuery2.getLong(cursorQuery2.getColumnIndexOrThrow("_id"));
                String string = cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow("address"));
                String string2 = cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow(ScanNPayPaymentsConstants.BODY));
                long j12 = cursorQuery2.getLong(cursorQuery2.getColumnIndexOrThrow("date"));
                if (!TextUtils.isEmpty(CJRTrainUtils.jdF33N(string, string2))) {
                    smsItem = new SmsItem(j11, string, string2, j12);
                    cursorQuery2.close();
                    return smsItem;
                }
            }
            smsItem = null;
            cursorQuery2.close();
            return smsItem;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final /* synthetic */ void verQq() {
        if (TextUtils.isEmpty(this.pLwVUFgf.getRetrySecondMessage())) {
            this.jG3Kcwxd.tvMessage.setText(getString(F9.W7Cnq5.pre_t_irctc_progress_bar_message));
        } else {
            this.jG3Kcwxd.tvMessage.setText(this.pLwVUFgf.getRetrySecondMessage());
        }
        if (TextUtils.isEmpty(this.pLwVUFgf.getRetryBtn())) {
            this.jG3Kcwxd.btnRetry.setText(getString(F9.W7Cnq5.retry));
        } else {
            this.jG3Kcwxd.btnRetry.setText(this.pLwVUFgf.getRetryBtn());
        }
        CJRTrainUtils.eTQUrp(this.jG3Kcwxd.btnRetry, new Function0() { // from class: com.travel.train.activity.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.njNibPNp.oTNo2();
            }
        });
        this.jG3Kcwxd.btnRetry.setVisibility(0);
    }

    public final void xUx1Ru() {
        Map map = this.v89owQ;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            this.v89owQ.put(p497q7.SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, p497q7.Lx1jI.mdZSo(this));
            this.v89owQ.put("channel", "ANDROID " + p497q7.Lx1jI.aNB31q(this));
            this.v89owQ.put("status", this.t6vEnjR ? "Success" : "Failure");
            this.v89owQ.put("afVerifier", "train");
            if (!TextUtils.isEmpty(this.gCEutX)) {
                this.v89owQ.put("error_message", this.gCEutX);
            }
            com.travel.train.utils.SFMiYa.eszJ2B0a().sendAppsFlyerEvent(this, "train_irctc_page_load", this.v89owQ);
        } catch (Exception unused) {
        }
    }

    public final /* synthetic */ void xdu68(Throwable th2) {
        th2.getMessage();
    }

    public final /* synthetic */ Unit y2LsG() {
        CJRTrainUtils.ceTXybVl("train_irctc_page", String.valueOf(this.kTQyJgB + 1), p497q7.Lx1jI.mdZSo(this), com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, "error_while_loading_popup_reload_clicked", "/trains/irctc", this, null);
        if (this.kTQyJgB < 2) {
            mOqPmzTu();
            this.kTQyJgB++;
        } else {
            this.egwiL.dismiss();
            l67YuttP("Back options api error dialog label click");
        }
        return Unit.INSTANCE;
    }

    public final String yfybksym() {
        String appManagerStringValue = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("trainIrctcChangeUserIdApiUrl", "");
        return (!TextUtils.isEmpty(appManagerStringValue) && URLUtil.isValidUrl(appManagerStringValue) && p497q7.Lx1jI.ywA25jds(this)) ? CJRTrainUtils.osx7Pl0E(this, p497q7.Lx1jI.eLbhX59K(this, appManagerStringValue)) : "";
    }

    public final /* synthetic */ void yhZm6(Boolean bool) {
        if (bool.booleanValue()) {
            hKDYFgjB();
        } else {
            k1LND7E1();
        }
    }

    public final void ymaVJO(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(str, 2)));
            com.travel.train.utils.W7Cnq5.q1ORKN(jSONObject.optString("journey_type", "home_normal"));
            com.travel.train.utils.W7Cnq5.yxejkub(jSONObject.optString("srp_journey_type", "srp_normal"));
            com.travel.train.utils.W7Cnq5.qLLw0g(jSONObject.optString("is_dynamic_pricing", ""));
            com.travel.train.utils.W7Cnq5.rJCQt16(jSONObject.optString("user_type", ""));
            this.xDFeab8G = jSONObject.optString("forgot_password_irctc_user_id");
            this.lxTJQA = jSONObject.optBoolean("is_from_retry_cards");
            h8vFiYqL(jSONObject);
        } catch (JSONException unused) {
        }
    }

    public final void yuVF0a() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        try {
            Dialog dialog = this.tEbMphw;
            if (dialog == null || !dialog.isShowing()) {
                Dialog dialog2 = new Dialog(this);
                this.tEbMphw = dialog2;
                dialog2.requestWindowFeature(1);
                this.tEbMphw.setCanceledOnTouchOutside(false);
                this.tEbMphw.setCancelable(false);
                PreTAccountCheckingDialogBinding preTAccountCheckingDialogBindingInflate = PreTAccountCheckingDialogBinding.inflate(getLayoutInflater(), null, false);
                this.vzUOf = preTAccountCheckingDialogBindingInflate;
                this.tEbMphw.setContentView(preTAccountCheckingDialogBindingInflate.getRoot());
                Window window = this.tEbMphw.getWindow();
                if (window != null) {
                    window.setLayout(-1, -2);
                    window.setGravity(80);
                    window.setBackgroundDrawable(new ColorDrawable(0));
                }
                final LottieAnimationView lottieAnimationView = this.vzUOf.lavAccountCheckingLoader;
                com.airbnb.lottie.AXWzg4r.fk0tr(this, "https://paytm-travel-mum-akamai.paytm.com/trains/images/blue_dot_loader.json").zDWsfFRp(new com.airbnb.lottie.YcaGN() { // from class: com.travel.train.activity.ZKBAd
                    @Override // com.airbnb.lottie.YcaGN
                    public final void onResult(Object obj) {
                        AJRTrainLoginActivity.jac3rpKK(lottieAnimationView, (com.airbnb.lottie.HicDZW) obj);
                    }
                }).eLbhX59K(new com.airbnb.lottie.YcaGN() { // from class: com.travel.train.activity.EY5bX
                    @Override // com.airbnb.lottie.YcaGN
                    public final void onResult(Object obj) {
                        this.njNibPNp.xdu68((Throwable) obj);
                    }
                });
                this.tEbMphw.show();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void z8FYmQ(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str3)) {
            eeNMl(getResources().getString(F9.W7Cnq5.error), getResources().getString(F9.W7Cnq5.irctc_userid_incorrect), getResources().getString(F9.W7Cnq5.f58ok));
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            str4 = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("forgotIRCTCpassword", "") + "email=" + str + "&userLoginId=" + str3 + "&otpType=E";
        } else if (TextUtils.isEmpty(str2)) {
            str4 = null;
        } else {
            str4 = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("forgotIRCTCpassword", "") + "mobile=" + str2 + "&userLoginId=" + str3 + "&otpType=M";
        }
        String strOsx7Pl0E = CJRTrainUtils.osx7Pl0E(getApplicationContext(), str4);
        if (URLUtil.isValidUrl(strOsx7Pl0E)) {
            strOsx7Pl0E = p497q7.Lx1jI.eLbhX59K(getApplicationContext(), strOsx7Pl0E);
        }
        if (!p497q7.Lx1jI.eGN7m5(getApplicationContext())) {
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_irctc_login_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strOsx7Pl0E).setRequestHeaders(CJRTrainUtils.zPJpxWz(this)).setModel(new CJRTrainForgotPassword()).setPaytmCommonApiListener(this).build();
            cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
            l9JoL(cJRCommonNetworkCallBuild, getResources().getString(F9.W7Cnq5.no_connection), getResources().getString(F9.W7Cnq5.no_internet));
        } else {
            yuVF0a();
            CJRCommonNetworkCall cJRCommonNetworkCallBuild2 = new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_irctc_login_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strOsx7Pl0E).setRequestHeaders(CJRTrainUtils.zPJpxWz(this)).setModel(new CJRTrainForgotPassword()).setPaytmCommonApiListener(this).build();
            cJRCommonNetworkCallBuild2.setDefaultParamsNeeded(false);
            cJRCommonNetworkCallBuild2.performNetworkRequest();
        }
    }

    public final /* synthetic */ void zECWbFJ(CJRTrainIrctcBackOptionsApiResponse cJRTrainIrctcBackOptionsApiResponse) {
        if (cJRTrainIrctcBackOptionsApiResponse != null) {
            this.tsE7SX = cJRTrainIrctcBackOptionsApiResponse;
            aDAs2Wj();
        }
    }

    public final void zHXKq7() {
        SmsItem smsItemUt8kMkOs = ut8kMkOs();
        if (smsItemUt8kMkOs == null) {
            if (this.rpQQ1bZ != null) {
                CJRTrainUtils.d3penA("train_irctc_page", qH1ZRC("sourceStationCode"), qH1ZRC("destinationStationCode"), qH1ZRC("departureDate"), qH1ZRC(Item.KEY_CLASS), null, null, qH1ZRC(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_autofill_from_sms_failed", "/trains/irctc", this, null);
                String string = getString(F9.W7Cnq5.irctc_password_autofill_error_message);
                CJRTrainOrderStatus.CJRAutofillPasswordConfig cJRAutofillPasswordConfig = this.j22Ow9vN;
                if (cJRAutofillPasswordConfig != null && !TextUtils.isEmpty(cJRAutofillPasswordConfig.getErrorText())) {
                    string = this.j22Ow9vN.getErrorText();
                }
                this.rpQQ1bZ.qLLw0g(this, string);
                return;
            }
            return;
        }
        String strJdF33N = CJRTrainUtils.jdF33N(smsItemUt8kMkOs.getAddress(), smsItemUt8kMkOs.getBody());
        if (this.ca3iT == null || TextUtils.isEmpty(strJdF33N)) {
            if (this.rpQQ1bZ != null) {
                CJRTrainUtils.d3penA("train_irctc_page", qH1ZRC("sourceStationCode"), qH1ZRC("destinationStationCode"), qH1ZRC("departureDate"), qH1ZRC(Item.KEY_CLASS), null, null, qH1ZRC(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_autofill_from_sms_failed", "/trains/irctc", this, null);
                String string2 = getString(F9.W7Cnq5.irctc_password_autofill_error_message);
                CJRTrainOrderStatus.CJRAutofillPasswordConfig cJRAutofillPasswordConfig2 = this.j22Ow9vN;
                if (cJRAutofillPasswordConfig2 != null && !TextUtils.isEmpty(cJRAutofillPasswordConfig2.getErrorText())) {
                    string2 = this.j22Ow9vN.getErrorText();
                }
                this.rpQQ1bZ.qLLw0g(this, string2);
                return;
            }
            return;
        }
        this.ca3iT.verQq(strJdF33N);
        if (this.rpQQ1bZ != null) {
            CJRTrainUtils.d3penA("train_irctc_page", qH1ZRC("sourceStationCode"), qH1ZRC("destinationStationCode"), qH1ZRC("departureDate"), qH1ZRC(Item.KEY_CLASS), null, null, qH1ZRC(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_autofill_from_sms_success", "/trains/irctc", this, null);
            String string3 = getString(F9.W7Cnq5.irctc_password_autofill_success_message);
            CJRTrainOrderStatus.CJRAutofillPasswordConfig cJRAutofillPasswordConfig3 = this.j22Ow9vN;
            if (cJRAutofillPasswordConfig3 != null && !TextUtils.isEmpty(cJRAutofillPasswordConfig3.getSuccessText())) {
                string3 = this.j22Ow9vN.getSuccessText();
            }
            this.rpQQ1bZ.zPJpxWz(this, string3);
        }
    }

    public final void zLvhw() {
        try {
            CJRSmsReceiver cJRSmsReceiver = this.cOkM2;
            if (cJRSmsReceiver != null) {
                unregisterReceiver(cJRSmsReceiver);
                this.cOkM2.eszJ2B0a(null);
                this.cOkM2 = null;
                p497q7.Lx1jI.cSLNcU("SmsReceiver", getClass().getSimpleName() + " : unregister");
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final /* synthetic */ void zQo6G(CJRTrainRecentBooking cJRTrainRecentBooking) {
        if (cJRTrainRecentBooking == null || cJRTrainRecentBooking.getRecentBookingBody() == null) {
            return;
        }
        this.iKLSkMU1 = cJRTrainRecentBooking.getRecentBookingBody();
        com.travel.train.utils.W7Cnq5.uTIfLNK0(cJRTrainRecentBooking);
    }

    @Override // L9.MY3jR
    public void zY0gbzI() {
        CJRTrainUtils.d3penA("train_irctc_page", qH1ZRC("sourceStationCode"), qH1ZRC("destinationStationCode"), qH1ZRC("departureDate"), qH1ZRC(Item.KEY_CLASS), null, null, qH1ZRC(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_autofill_from_sms_clicked", "/trains/irctc", this, null);
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.READ_SMS")) {
            zHXKq7();
        } else {
            ujRx4Hw0();
        }
    }

    public final void zqnm7T(String str, Boolean bool, String str2) {
        try {
            String strMdZSo = p497q7.Lx1jI.mdZSo(this);
            HashMap map = new HashMap();
            if (!bool.booleanValue()) {
                str2 = strMdZSo != null ? strMdZSo : "";
            }
            map.put("event_label2", str2);
            if (strMdZSo == null) {
                strMdZSo = "";
            }
            map.put(Ac.RFQ3AA8.GTM_EVENT_TRAIN_USER_ID, strMdZSo);
            map.put("event_label", this.dNE3s);
            com.travel.train.utils.SFMiYa.eszJ2B0a().sendCustomEventWithMap(str, map, this);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void ii763sXT() {
        Handler handler;
        WebView webView = this.njNibPNp;
        if (webView != null) {
            webView.clearHistory();
            this.njNibPNp.clearView();
            this.njNibPNp.clearFormData();
            this.njNibPNp.loadData(this.gmzPK, dmEsJK.PVNv, null);
            if (TextUtils.isEmpty(this.fdmP9GD) || (handler = this.unpHX) == null) {
                return;
            }
            handler.post(new Runnable() { // from class: com.travel.train.activity.Qq2TyU2J
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.sxFvHXY();
                }
            });
        }
    }

    public final void wfoNLtWI(String str) {
        SmsItem smsItemUt8kMkOs;
        C6.AAnYcst aAnYcstAXYSYCVY = com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext());
        String str2 = lOwuPvixBgDWa.PAN;
        if (aAnYcstAXYSYCVY.dUI84(str2, false) || !TextUtils.isEmpty(this.xDFeab8G)) {
            String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo(str2, this.xDFeab8G, false);
            if (!TextUtils.isEmpty(strBsO5Vo) && !TextUtils.isEmpty(str) && strBsO5Vo.equalsIgnoreCase(str)) {
                try {
                    if (com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.READ_SMS") && (smsItemUt8kMkOs = ut8kMkOs()) != null) {
                        String strJdF33N = CJRTrainUtils.jdF33N(smsItemUt8kMkOs.getAddress(), smsItemUt8kMkOs.getBody());
                        if (this.ca3iT != null && !TextUtils.isEmpty(strJdF33N)) {
                            CJRTrainUtils.egsKh("train_irctc_page", com.travel.train.utils.W7Cnq5.eLbhX59K(), "auto_read_password", "/trains/irctc", this);
                            this.vskcqLTQ = strJdF33N;
                            this.ca3iT.verQq(strJdF33N);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // L9.RFQ3AA8
    public void i8UtiT() {
    }
}
