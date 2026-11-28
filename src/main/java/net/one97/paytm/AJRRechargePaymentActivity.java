package net.one97.paytm;

import Oa.zP.COsHXoE;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.listeners.AssistBuilderCallBack;
import easypay.listeners.WebClientListener;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.EasypayWebViewClient;
import easypay.manager.PaytmAssist;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRParcelTrackingInfo;
import net.one97.paytm.common.entity.trustlist.MessageInfo;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.NativeSDKHelper;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.RiskExtendedInfoHolder;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.listeners.NativeSDKListener;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.uilogger.UiLoggerEvent;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener;
import net.one97.paytm.nativesdk.trace.NativeSdkLoadTimeTrace;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class AJRRechargePaymentActivity extends CJRActionBarBaseActivity implements WebClientListener, NativeSDKListener {
    public String[] a3NdtE;
    public ShimmerFrameLayout aDAs2Wj;
    public String aIDER;
    public Map aYNvW;
    public boolean awwDYus;
    public boolean b1ifR025;
    public String b2Rm3GCi;
    public boolean bHQIPFRl;
    public ImageView bPMWP;
    public boolean baCZg;
    public String bbm3Ae8Q;
    public Dialog bnJzqfq;
    public RelativeLayout cHqesYC;
    public boolean cVesuPTl;
    public boolean cVvgdo;
    public Boolean cYUiV;
    public String catQJwg;
    public boolean cb8NZGY;
    public boolean d2pAT;
    public boolean dJso1;
    public boolean dq5uT66;
    public ProgressBar dtqdTx;
    public boolean dxmdhl6;
    public boolean e6J7pX;
    public String eKMa02P;
    public Timer eLTtT;
    public boolean eYV4OT;
    public String eeNMl;
    public String egPsQi;
    public AlertDialog ekiPo;
    public String f6F84m;
    public Mxizm49z fNlKEW8;
    public boolean fUgw8K;
    public boolean fhuc3;
    public boolean fl0uGCpi;
    public CJRParcelTrackingInfo fuOP47Cb;
    public CJRRechargePayment gCEutX;
    public String gPR8wSDL;
    public String gTWZq6s;
    public boolean gYrer6;
    public String h8vFiYqL;
    public String hKDYFgjB;
    public boolean hTBFqFPh;
    public final String hbAvDA5;
    public boolean i1TWm;
    public String iQdQxA;
    public boolean iSYsk6K;
    public boolean idA9qq;
    public boolean ii763sXT;
    public CJRRechargeCart j22Ow9vN;
    public String jHUNSAOY;
    public boolean jLPNJQ;
    public boolean jMJwZ;
    public boolean jbJcSKo;
    public boolean jm5yZfKh;
    public boolean jpIDt;
    public String k1LND7E1;
    public TextView k5jtefQd;
    public String kNsovV;
    public boolean kZTVc;
    public int kizXFy;
    public LottieAnimationView l67YuttP;
    public boolean l9JoL;
    public boolean lCjgB6Qn;
    public boolean lF33E;
    public String loUCr;
    public boolean mC2esWGU;
    public BroadcastReceiver mEx3H;
    public String mMP995;
    public String mOqPmzTu;
    public Intent mWpOmnr5;
    public String n9X1Hwmn;
    public boolean nQhc4EwB;
    public ImageView nZA6mbkU;
    public Map nZssKt;
    public long ncaY0ovd;
    public String ngYtJ1cC;
    public String nixfT0;
    public final String o5jRF;
    public boolean oBgel;
    public TextView oTNo2;
    public HashMap oXeC8;
    public final String oXxpXY;
    public boolean p6iT88D;
    public String pJRO5;
    public boolean pShAnnp;
    public String pWVfDNv;
    public boolean pnM8H;
    public final String qH1ZRC;
    public boolean qOG2riO;
    public boolean qg4zObi;
    public String r3XKhbvb;
    public String rVUZ0kT;
    public boolean rezJjFJo;
    public boolean rmtav5sj;
    public String rnrPz2FW;
    public String rpQQ1bZ;
    public boolean s7zrvy2V;
    public boolean sKXAQ1t;
    public String sxFvHXY;
    public boolean t6vEnjR;
    public String tGEOvI2;
    public String ujRx4Hw0;
    public String ut8kMkOs;
    public boolean uvpAZ;
    public String v5dmPkk;
    public Boolean v89owQ;
    public boolean v8p4FNN;
    public boolean vdTItb1;
    public TextView verQq;
    public boolean vjNfR5j;
    public String vuQglJb;
    public WebView w8CBmK;
    public boolean wF4dOnYr;
    public AssistMerchantDetails wPmIc;
    public boolean wfoNLtWI;
    public boolean x1WJE9FH;
    public TimerTask xUx1Ru;
    public boolean xcLzV;
    public RelativeLayout xdu68;
    public RelativeLayout y2LsG;
    public ImageView yTL1Gt;
    public boolean yfybksym;
    public long yhZm6;
    public boolean ymaVJO;
    public String yuVF0a;
    public net.one97.paytm.widget.ItX6BnZf yx4qN1St;
    public String z8FYmQ;
    public String zECWbFJ;
    public boolean zHXKq7;
    public HashMap zJbzlQN;
    public boolean zLvhw;
    public long zQo6G;
    public boolean zmu1x;
    public String zqnm7T;
    public final String pLwVUFgf = "MID";
    public final String x7Pg0Y = "ORDER_ID";
    public final String lMYBjm1Z = "JsonData";
    public final String fhDfH = AJRRechargePaymentActivity.class.getName();
    public final String xKNXp = "^[0-9]{6,8}$";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class AAnYcst extends TimerTask {
        public AAnYcst() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AJRRechargePaymentActivity.this.eHqOrL0f("before_login");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class Bv3FS implements Runnable {
        public Bv3FS() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AJRRechargePaymentActivity.this.zDOLcbc(true);
            AJRRechargePaymentActivity.this.dJso1 = true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class GU39Hcg implements Runnable {
        public GU39Hcg() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AJRRechargePaymentActivity.this.yCg4C59z();
            AJRRechargePaymentActivity.this.zDOLcbc(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class Gyx10a implements Runnable {
        public final /* synthetic */ CJRRechargePayment njNibPNp;
        public final /* synthetic */ byte[] vo5p9AUA;

        public Gyx10a(CJRRechargePayment cJRRechargePayment, byte[] bArr) {
            this.njNibPNp = cJRRechargePayment;
            this.vo5p9AUA = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strAddAuthDefaultParams = this.njNibPNp.getmPGUrlToHit();
                if (strAddAuthDefaultParams.contains("theia/processTransaction")) {
                    strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(AJRRechargePaymentActivity.this, strAddAuthDefaultParams);
                }
                AJRRechargePaymentActivity.this.w8CBmK.postUrl(strAddAuthDefaultParams, this.vo5p9AUA);
            } catch (NullPointerException e10) {
                AJRRechargePaymentActivity aJRRechargePaymentActivity = AJRRechargePaymentActivity.this;
                p497q7.Lx1jI.iu8f9oI(aJRRechargePaymentActivity, aJRRechargePaymentActivity.getResources().getString(R.string.pg_error_cart_url_heading), AJRRechargePaymentActivity.this.getResources().getString(R.string.pg_encoding_cart_url_exception));
                Ac.HicDZW.zDWsfFRp(e10);
                Ac.HicDZW.aXYSYCVY(6, "Cart Response :- ", this.njNibPNp.toString());
                String unused = AJRRechargePaymentActivity.this.sxFvHXY;
                e10.getMessage();
            } catch (Exception e11) {
                AJRRechargePaymentActivity aJRRechargePaymentActivity2 = AJRRechargePaymentActivity.this;
                p497q7.Lx1jI.iu8f9oI(aJRRechargePaymentActivity2, aJRRechargePaymentActivity2.getResources().getString(R.string.pg_error_cart_invalid_response_heading), AJRRechargePaymentActivity.this.getResources().getString(R.string.pg_error_cart_invalid_response_desc));
                Ac.HicDZW.zDWsfFRp(e11);
                Ac.HicDZW.aXYSYCVY(6, "Post Url Exception :- ", e11.getMessage());
                String unused2 = AJRRechargePaymentActivity.this.sxFvHXY;
                e11.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class H8UuVVi {
        public Activity eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ String njNibPNp;

            public MY3jR(String str) {
                this.njNibPNp = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                AJRRechargePaymentActivity.this.w8CBmK.evaluateJavascript("(function() { setUpiConsentData('" + this.njNibPNp + AJRRechargePaymentActivity.this.ngYtJ1cC, null);
            }
        }

        public H8UuVVi(Activity activity) {
            this.eszJ2B0a = activity;
        }

        public final String aXYSYCVY(Context context) {
            if (context == null) {
                return "";
            }
            try {
                Gson gson = new Gson();
                Uri.Builder builder = new Uri.Builder();
                builder.scheme("upi").authority("pay");
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(builder.toString()));
                PackageManager packageManager = context.getPackageManager();
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
                    AJRRechargePaymentActivity.this.nZssKt.put(resolveInfo.loadLabel(packageManager).toString(), resolveInfo.activityInfo.packageName);
                    AJRRechargePaymentActivity.this.zJbzlQN.put(resolveInfo.activityInfo.packageName, resolveInfo);
                }
                return gson.toJson(AJRRechargePaymentActivity.this.nZssKt);
            } catch (Exception e10) {
                String unused = AJRRechargePaymentActivity.this.sxFvHXY;
                e10.getMessage();
                return "";
            }
        }

        public final /* synthetic */ void eLbhX59K(String str) {
            AJRRechargePaymentActivity.this.w8CBmK.loadUrl(str);
        }

        @JavascriptInterface
        public void getUpiConsentData() {
            AJRRechargePaymentActivity.this.w8CBmK.post(new MY3jR(AJRRechargePaymentActivity.this.kNsovV()));
        }

        @JavascriptInterface
        public synchronized void inVokeUpiFlow(String str) {
            try {
                if (AJRRechargePaymentActivity.this.getApplicationContext() != null) {
                    final String str2 = "javascript:window.upiIntent.setUpiIntentApps('" + aXYSYCVY(AJRRechargePaymentActivity.this.getApplicationContext()) + "')";
                    this.eszJ2B0a.runOnUiThread(new Runnable() { // from class: net.one97.paytm.ZKBAd
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.eLbhX59K(str2);
                        }
                    });
                }
            } catch (Exception e10) {
                String unused = AJRRechargePaymentActivity.this.sxFvHXY;
                e10.getMessage();
            }
        }

        @JavascriptInterface
        public synchronized void processResponse(String str) {
            try {
                if (AJRRechargePaymentActivity.this.getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false)) {
                    Intent intent = new Intent();
                    intent.putExtra(SDKConstants.RESPONSE, str);
                    intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "");
                    AJRRechargePaymentActivity.this.setResult(-1, intent);
                    AJRRechargePaymentActivity.this.finish();
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("extra_data", str);
                    AJRRechargePaymentActivity.this.setResult(-1, intent2);
                    AJRRechargePaymentActivity.this.finish();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @JavascriptInterface
        public synchronized void upiAppClicked(String str, String str2) {
            try {
                if (AJRRechargePaymentActivity.this.getApplicationContext() != null) {
                    AJRRechargePaymentActivity.this.getBaseContext().getPackageManager();
                    Intent intent = new Intent("android.intent.action.VIEW");
                    if (!AJRRechargePaymentActivity.this.zJbzlQN.isEmpty()) {
                        ActivityInfo activityInfo = ((ResolveInfo) AJRRechargePaymentActivity.this.zJbzlQN.get(str)).activityInfo;
                        ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
                        new Uri.Builder().scheme("upi").authority("pay");
                        intent.setData(Uri.parse(Uri.parse(str2).buildUpon().toString()));
                        intent.addCategory("android.intent.category.LAUNCHER");
                        intent.setComponent(componentName);
                        AJRRechargePaymentActivity.this.startActivityForResult(intent, 105);
                    }
                }
            } catch (Exception unused) {
                String unused2 = AJRRechargePaymentActivity.this.sxFvHXY;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class HicDZW implements Runnable {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public HicDZW(String str, String str2) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AJRRechargePaymentActivity.this.w8CBmK.stopLoading();
                AJRRechargePaymentActivity.this.vxViW("", false, this.njNibPNp, this.vo5p9AUA);
            } catch (Exception e10) {
                String unused = AJRRechargePaymentActivity.this.sxFvHXY;
                e10.toString();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class JQAVH implements Runnable {
        public JQAVH() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AJRRechargePaymentActivity.this.zYSqZs0r();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class Jg4Z0Io9 {
        public Jg4Z0Io9() {
        }

        @JavascriptInterface
        public void otpFound(String str) {
            if (TextUtils.isEmpty(str) || !str.matches("^[0-9]{6,8}$")) {
                AJRRechargePaymentActivity.this.ut8kMkOs = "";
            } else {
                AJRRechargePaymentActivity.this.ut8kMkOs = str;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class JmXmcSi {
        public JmXmcSi() {
        }

        @JavascriptInterface
        public void showHTML(String str) {
            try {
                str.replaceAll("<script.*?script>", "");
                str.replaceAll("<style.*?style>", "");
                Matcher matcher = Pattern.compile(GTMLoader.pGHyP().rGuJugJ()).matcher(str.replaceAll("<(.*?)\\>", "").replaceAll("<(.*?)\\\n", "").replaceFirst("(.*?)\\>", "").replaceFirst("&.*? ", "").replace("\\r\\n", "").replace("\\n", "").replace("\\r", "").replaceAll("\\s+", "").toLowerCase());
                matcher.find();
                if (AJRRechargePaymentActivity.this.rnrPz2FW == null) {
                    AJRRechargePaymentActivity.this.rnrPz2FW = matcher.group(0);
                    if (TextUtils.isEmpty(AJRRechargePaymentActivity.this.rnrPz2FW)) {
                        return;
                    }
                    Matcher matcher2 = Pattern.compile("[x|\\d]{3,10}").matcher(AJRRechargePaymentActivity.this.rnrPz2FW);
                    if (matcher2.find()) {
                        AJRRechargePaymentActivity.this.rnrPz2FW = matcher2.group(0);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class LNd998w implements AssistBuilderCallBack {
        public LNd998w() {
        }

        @Override // easypay.listeners.AssistBuilderCallBack
        public void onBuilderStartFailure(String str, Exception exc) {
            net.one97.paytm.utils.UvR31Td.rjljd6i(getClass().getSimpleName(), str);
            net.one97.paytm.utils.UvR31Td.rJCQt16(getClass().getSimpleName(), str, exc);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class Lx1jI extends BroadcastReceiver {
        public Lx1jI() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (p497q7.SFMiYa.EXTRA_ACTION_UPI_SELF_ORDER.equalsIgnoreCase(intent.getAction())) {
                AJRRechargePaymentActivity.this.r3XKhbvb();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class MY3jR implements DialogInterface.OnClickListener {
        public final /* synthetic */ Boolean njNibPNp;

        public MY3jR(Boolean bool) {
            this.njNibPNp = bool;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            if (this.njNibPNp.booleanValue() && AJRRechargePaymentActivity.this.dtqdTx != null) {
                AJRRechargePaymentActivity.this.dtqdTx.setVisibility(0);
            }
            AJRRechargePaymentActivity.this.e6J7pX = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class N1vNRFSd implements Runnable {
        public final /* synthetic */ ArrayList njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ net.one97.paytm.pluginupi.common.model.transaction.QChIE25g njNibPNp;

            public MY3jR(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
                this.njNibPNp = qChIE25g;
            }

            @Override // java.lang.Runnable
            public void run() {
                AJRRechargePaymentActivity.this.wF4dOnYr = true;
                net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.aXYSYCVY(AJRRechargePaymentActivity.this, net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a.aXYSYCVY(this.njNibPNp), net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst.INSTANCE, null);
            }
        }

        public N1vNRFSd(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!AJRRechargePaymentActivity.this.z8FYmQ.startsWith("https://securegw")) {
                AJRRechargePaymentActivity.this.ofGNXQ6U(this.njNibPNp);
                return;
            }
            AJRRechargePaymentActivity aJRRechargePaymentActivity = AJRRechargePaymentActivity.this;
            String strEeNMl = aJRRechargePaymentActivity.eeNMl(aJRRechargePaymentActivity.z8FYmQ);
            if (TextUtils.isEmpty(strEeNMl)) {
                return;
            }
            for (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g : this.njNibPNp) {
                String note = qChIE25g.getNote();
                if (!TextUtils.isEmpty(note) && !AJRRechargePaymentActivity.this.wF4dOnYr && note.toLowerCase().contains(strEeNMl.toLowerCase())) {
                    AJRRechargePaymentActivity.this.runOnUiThread(new MY3jR(qChIE25g));
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class O5Z56VT6 implements DialogInterface.OnClickListener {
        public O5Z56VT6() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) throws Throwable {
            dialogInterface.dismiss();
            if (AJRRechargePaymentActivity.this.gCEutX != null && AJRRechargePaymentActivity.this.gCEutX.getOrderId() != null) {
                AJRRechargePaymentActivity aJRRechargePaymentActivity = AJRRechargePaymentActivity.this;
                aJRRechargePaymentActivity.ybuvckV(aJRRechargePaymentActivity.gCEutX.getOrderId(), true);
                if (AJRRechargePaymentActivity.this.gCEutX.getMID() != null) {
                    AJRRechargePaymentActivity aJRRechargePaymentActivity2 = AJRRechargePaymentActivity.this;
                    aJRRechargePaymentActivity2.xUx1Ru(aJRRechargePaymentActivity2.gCEutX.getOrderId(), AJRRechargePaymentActivity.this.gCEutX.getMID());
                }
            }
            if (!AJRRechargePaymentActivity.this.fUgw8K || AJRRechargePaymentActivity.this.gCEutX == null) {
                AJRRechargePaymentActivity.this.finish();
            } else {
                AJRRechargePaymentActivity aJRRechargePaymentActivity3 = AJRRechargePaymentActivity.this;
                aJRRechargePaymentActivity3.i73tA(aJRRechargePaymentActivity3.gCEutX.getOrderId());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class RFQ3AA8 implements View.OnClickListener {
        public final /* synthetic */ p497q7.JmXmcSi njNibPNp;

        public RFQ3AA8(p497q7.JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            if (AJRRechargePaymentActivity.this.s6YWl()) {
                AJRRechargePaymentActivity.this.finish();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class SFMiYa implements View.OnClickListener {
        public final /* synthetic */ EditText njNibPNp;

        public SFMiYa(EditText editText) {
            this.njNibPNp = editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJRRechargePaymentActivity.this.eKMa02P = this.njNibPNp.getText().toString().trim();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class U080F implements View.OnClickListener {
        public U080F() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AJRRechargePaymentActivity.this.oBgel) {
                AJRRechargePaymentActivity.this.dmQvF(8);
                AJRRechargePaymentActivity.this.oBgel = false;
            } else {
                AJRRechargePaymentActivity.this.dmQvF(0);
                AJRRechargePaymentActivity.this.oBgel = true;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class VI3TfJlk implements View.OnClickListener {
        public VI3TfJlk() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            AJRRechargePaymentActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class VVpVRy implements View.OnClickListener {
        public VVpVRy() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJRRechargePaymentActivity.this.dmQvF(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class W7Cnq5 implements ValueCallback {
        public W7Cnq5() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            if ("true".equalsIgnoreCase(str)) {
                AJRRechargePaymentActivity.this.r3XKhbvb();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class XR9Xco {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ String njNibPNp;

            public MY3jR(String str) {
                this.njNibPNp = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                AJRRechargePaymentActivity.this.w8CBmK.evaluateJavascript("(function() { setUpiConsentData('" + this.njNibPNp + AJRRechargePaymentActivity.this.ngYtJ1cC, null);
            }
        }

        @JavascriptInterface
        public String getRiskParamsFromAndroid() {
            return RiskExtendedInfoHolder.INSTANCE.getJSONRiskParamsForRedirection();
        }

        @JavascriptInterface
        public void getUpiConsentData() {
            AJRRechargePaymentActivity.this.w8CBmK.post(new MY3jR(AJRRechargePaymentActivity.this.kNsovV()));
        }

        @JavascriptInterface
        public synchronized void processResponse(String str) {
            try {
                if (AJRRechargePaymentActivity.this.getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false)) {
                    Intent intent = new Intent();
                    intent.putExtra(SDKConstants.RESPONSE, str);
                    intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "");
                    AJRRechargePaymentActivity.this.setResult(-1, intent);
                    AJRRechargePaymentActivity.this.finish();
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("extra_data", str);
                    AJRRechargePaymentActivity.this.setResult(-1, intent2);
                    AJRRechargePaymentActivity.this.finish();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public XR9Xco() {
        }
    }

    public AJRRechargePaymentActivity() {
        Boolean bool = Boolean.FALSE;
        this.cYUiV = bool;
        this.v89owQ = bool;
        this.t6vEnjR = false;
        this.j22Ow9vN = null;
        this.fUgw8K = false;
        this.p6iT88D = false;
        this.wF4dOnYr = false;
        this.v5dmPkk = "";
        this.jHUNSAOY = "";
        this.dq5uT66 = false;
        this.aYNvW = new HashMap();
        this.pWVfDNv = null;
        this.f6F84m = null;
        this.gTWZq6s = null;
        this.z8FYmQ = null;
        this.vjNfR5j = false;
        this.jpIDt = false;
        this.jm5yZfKh = false;
        this.qg4zObi = false;
        this.rezJjFJo = false;
        this.baCZg = false;
        this.bHQIPFRl = false;
        this.fhuc3 = false;
        this.ymaVJO = false;
        this.h8vFiYqL = null;
        this.zJbzlQN = new HashMap();
        this.nZssKt = new HashMap();
        this.hbAvDA5 = "paytmmp://homepage_primary";
        this.qH1ZRC = "isH5PaytmPaymentBridgeFlow";
        this.a3NdtE = new String[]{"jpg", "jpeg", "png", "gif", "JPG", "JPEG", "PNG", "GIF"};
        this.ngYtJ1cC = "'); } )();";
        this.yfybksym = false;
        this.loUCr = "javascript:function myFunction() {try {var firstInput = document.querySelectorAll('input[type=text],input[type=password],input[type=tel]');for(var x=0; x < firstInput.length; x++) {firstInput[x].addEventListener('change', function () {try{var lastOtp=this.value;OTPInterface.otpFound(lastOtp);} catch(err){}});}} catch(err){} } myFunction();";
        this.catQJwg = "";
        this.fNlKEW8 = new Mxizm49z();
        this.mEx3H = new Lx1jI();
        this.oXxpXY = AJRRechargePaymentActivity.class.getSimpleName();
        this.sxFvHXY = getClass().getName();
        this.eYV4OT = false;
        this.wfoNLtWI = false;
        this.iQdQxA = "";
        this.ii763sXT = false;
        this.b2Rm3GCi = "response";
        this.bbm3Ae8Q = "TXN_AMOUNT";
        this.nixfT0 = "UTF-8";
        this.zqnm7T = "paytm.in";
        this.gPR8wSDL = p497q7.SFMiYa.PAYTM_COM;
        this.kNsovV = "retryAllowed";
        this.aIDER = "errorMessage";
        this.yuVF0a = ScanNPayPaymentsConstants.EXTRA_PAYER_VPA;
        this.eeNMl = "upi_bankAccount_details_json";
        this.r3XKhbvb = "statusCode";
        this.hKDYFgjB = "statusMsg";
        this.o5jRF = "TrustList";
    }

    public static /* synthetic */ boolean dJso1(View view) {
        return true;
    }

    private void initViews() {
        this.xdu68 = (RelativeLayout) findViewById(R.id.rl_toolbar);
        this.bPMWP = (ImageView) findViewById(R.id.iv_back_arrow_ajr);
        this.cHqesYC = (RelativeLayout) findViewById(R.id.cv_progressView);
        this.k5jtefQd = (TextView) findViewById(R.id.tv_progressMsg);
        this.oTNo2 = (TextView) findViewById(R.id.tv_progressMsgSub);
        this.l67YuttP = (LottieAnimationView) findViewById(R.id.ltv_loading);
        this.dtqdTx = (ProgressBar) findViewById(R.id.payment_load_indicator);
        this.y2LsG = (RelativeLayout) findViewById(R.id.header_view);
        this.verQq = (TextView) findViewById(R.id.txt_amount);
        this.aDAs2Wj = (ShimmerFrameLayout) findViewById(R.id.shimmer_layout);
    }

    private String l9JoL() {
        if (getIntent() != null) {
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_CART) && TextUtils.isEmpty("")) {
                CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) getIntent().getSerializableExtra(p497q7.SFMiYa.INTENT_CART);
                this.j22Ow9vN = cJRRechargeCart;
                if (cJRRechargeCart != null && cJRRechargeCart.getCart() != null) {
                    return this.j22Ow9vN.getCart().getOrderTotal();
                }
            } else if (getIntent().hasExtra("price") && TextUtils.isEmpty("")) {
                return getIntent().getStringExtra("price");
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchOrderList() {
        p745yi.MY3jR.eszJ2B0a(this, GTMLoader.pGHyP().oZuW0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yCg4C59z() {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2 = this.cHqesYC;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        TextView textView = this.k5jtefQd;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.oTNo2;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.ltv_loading);
        this.l67YuttP = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        if (GTMLoader.pGHyP().um2Aw() && aNX6Tlo() && (relativeLayout = this.xdu68) != null) {
            relativeLayout.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ybuvckV(String str, boolean z10) {
        String strSubstring;
        boolean z11;
        boolean z12;
        WebView webView;
        String str2;
        try {
            if (isFinishing()) {
                return;
            }
            this.fNlKEW8.setPaytmAssistFinalUrlKey(this.catQJwg);
            if (this.catQJwg.length() > 1) {
                String str3 = this.catQJwg;
                strSubstring = str3.substring(str3.lastIndexOf("|") + 1);
            } else {
                strSubstring = "";
            }
            this.fNlKEW8.setPaytmAssistLastUrl(strSubstring);
            boolean z13 = false;
            if (this.fUgw8K) {
                if (z10) {
                    i73tA(str);
                    On.RFQ3AA8.eszJ2B0a().eLbhX59K(false);
                } else {
                    On.RFQ3AA8 rfq3aa8EszJ2B0a = On.RFQ3AA8.eszJ2B0a();
                    Objects.toString(rfq3aa8EszJ2B0a.aXYSYCVY());
                    if ((rfq3aa8EszJ2B0a.aXYSYCVY() != null && rfq3aa8EszJ2B0a.aXYSYCVY().size() > 0 && !TextUtils.isEmpty(this.ut8kMkOs)) || !TextUtils.isEmpty(this.rnrPz2FW)) {
                        rfq3aa8EszJ2B0a.aXYSYCVY().size();
                        rfq3aa8EszJ2B0a.zDWsfFRp(this.ut8kMkOs);
                        long jCurrentTimeMillis = System.currentTimeMillis() - 30000;
                        if (rfq3aa8EszJ2B0a.aXYSYCVY() == null || rfq3aa8EszJ2B0a.aXYSYCVY().size() <= 0) {
                            On.LNd998w.aXYSYCVY(this.mOqPmzTu, jCurrentTimeMillis + "", this.ut8kMkOs, null, this.rnrPz2FW);
                        } else {
                            On.LNd998w.aXYSYCVY(this.mOqPmzTu, jCurrentTimeMillis + "", this.ut8kMkOs, (MessageInfo) rfq3aa8EszJ2B0a.aXYSYCVY().get(0), this.rnrPz2FW);
                        }
                    }
                    rfq3aa8EszJ2B0a.eLbhX59K(false);
                    dNJwzjp3(str);
                }
            } else if (this.qOG2riO || this.x1WJE9FH || this.vdTItb1 || this.jLPNJQ || this.b1ifR025) {
                fXhhr6w(str, z10);
            } else if (this.idA9qq) {
                pjQhqb(str, z10);
            } else if (this.gYrer6) {
                aI4k8(str, z10);
            } else if (this.cVvgdo) {
                oc8Tbfa(str);
            } else if (this.pnM8H) {
                vxfwH(str);
            } else if (this.rmtav5sj) {
                mCGnzV2j(str);
            } else if (!TextUtils.isEmpty(this.pJRO5) && this.pJRO5.equalsIgnoreCase("gold")) {
                fHcjTPEy(str, z10);
            } else if (this.d2pAT) {
                ot8ywK(str);
            } else if (this.jbJcSKo) {
                bdisc7a(str, z10);
            } else if (this.cb8NZGY) {
                if (z10) {
                    h0P4LE();
                } else {
                    mJ8rD82V();
                }
            } else if (this.kZTVc) {
                k3ZBqHt3(z10);
            } else if (this.jMJwZ) {
                if (z10) {
                    oUtADv(true);
                } else {
                    oUtADv(false);
                }
            } else if (this.dxmdhl6) {
                aDOYv(str, z10);
            } else if (this.lF33E) {
                yhHcx(str, z10);
            } else if (this.uvpAZ) {
                gVPJ4(str, z10);
            } else if (this.v8p4FNN) {
                odQfI1(str, z10);
            } else if (this.mC2esWGU) {
                mr1fTNK(str, z10);
            } else if (this.s7zrvy2V) {
                uwVTjyq(str, z10);
            } else if (this.lCjgB6Qn) {
                hjl7J(str, z10);
            } else if (this.l9JoL) {
                gQPRgpV(str, z10);
            } else if (this.fl0uGCpi) {
                xpUQKT(str, z10);
            } else if (this.cVesuPTl) {
                m4NIP(str, z10);
            } else if ("channel".equalsIgnoreCase(this.pJRO5)) {
                rTaR0(str, z10);
            } else if (("postpaid".equalsIgnoreCase(this.pJRO5) || "lending".equalsIgnoreCase(this.pJRO5)) && (this.wfoNLtWI || !TextUtils.isEmpty(this.iQdQxA))) {
                uQYm2Wum(str, z10);
            } else {
                CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) getIntent().getSerializableExtra(p497q7.SFMiYa.INTENT_CART);
                Intent intent = new Intent(this, (Class<?>) o5jRF(cJRRechargeCart));
                intent.putExtra(p497q7.SFMiYa.INTENT_CART, cJRRechargeCart);
                intent.putExtra(p497q7.SFMiYa.RECHARGE_GA_DATA_FOR_SUMMARY, (Serializable) this.aYNvW);
                if (TextUtils.isEmpty(this.pJRO5) || !this.pJRO5.equalsIgnoreCase("Shopping_cart")) {
                    if (!TextUtils.isEmpty(this.pJRO5) && this.pJRO5.equalsIgnoreCase("Recharge")) {
                        intent.putExtra("Recharge", true);
                    } else if (!TextUtils.isEmpty(this.pJRO5) && this.pJRO5.equalsIgnoreCase(p497q7.SFMiYa.ADD_TO_PAYTM_CASH)) {
                        intent.putExtra(p497q7.SFMiYa.ADD_TO_PAYTM_CASH, true);
                    }
                    z11 = false;
                } else {
                    intent = new Intent();
                    intent.addFlags(67108864);
                    intent.addFlags(268435456);
                    intent.putExtra("order_id", str);
                    if (getIntent() != null && getIntent().hasExtra("key_source")) {
                        intent.putExtra("key_source", getIntent().getStringExtra("key_source"));
                    }
                    if (this.fuOP47Cb != null && (str2 = this.rpQQ1bZ) != null) {
                        intent.putExtra("tracking_info", str2);
                    }
                    z11 = true;
                }
                String str4 = this.pWVfDNv;
                if (str4 != null && !TextUtils.isEmpty(str4)) {
                    intent.putExtra(p497q7.SFMiYa.PARAM_TAB_NAME, this.pWVfDNv);
                }
                String str5 = this.f6F84m;
                if (str5 != null && !TextUtils.isEmpty(str5)) {
                    intent.putExtra("origin", this.f6F84m);
                }
                if (getIntent().hasExtra("amount")) {
                    String stringExtra = getIntent().getStringExtra("amount");
                    if (!TextUtils.isEmpty(stringExtra)) {
                        intent.putExtra("amount", stringExtra);
                    }
                }
                String str6 = this.gTWZq6s;
                if (str6 != null && !TextUtils.isEmpty(str6)) {
                    intent.putExtra("product_id", this.gTWZq6s);
                }
                intent.putExtra("From", "Payment");
                if (TextUtils.isEmpty(this.v5dmPkk)) {
                    intent.putExtra("order_id", str);
                } else {
                    intent.putExtra("order_id", this.v5dmPkk);
                }
                if ("Education".equalsIgnoreCase(getIntent().getStringExtra("From"))) {
                    intent.putExtra("isEducationVertical", true);
                }
                intent.putExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_BUS_TICKET, this.x1WJE9FH);
                intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE, this.n9X1Hwmn);
                intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
                intent.putExtra("intent_extra_wallet_paytm_assist_gtmevents", this.fNlKEW8);
                if (this.e6J7pX && (webView = this.w8CBmK) != null && webView.getUrl() != null) {
                    if (this.w8CBmK.getUrl().contains(this.zqnm7T) || this.w8CBmK.getUrl().contains(this.gPR8wSDL)) {
                        intent.putExtra("pg_screen", "1");
                    } else {
                        intent.putExtra("pg_screen", "2");
                    }
                }
                if (z11) {
                    if (getIntent() != null) {
                        boolean booleanExtra = getIntent().getBooleanExtra("isMGV", false);
                        boolean booleanExtra2 = getIntent().getBooleanExtra(CJRConstants.IS_PAYTMSTORE, false);
                        intent.putExtra("isMGV", booleanExtra);
                        intent.putExtra(CJRConstants.IS_PAYTMSTORE, booleanExtra2);
                        z13 = booleanExtra;
                        z12 = booleanExtra2;
                    } else {
                        z12 = false;
                    }
                    if (!p594te.MY3jR.eImdmIyv(str + "?isMGV=" + z13, z12)) {
                        intent.putExtra("target_activity_tag", "OrderSummaryActivityTag");
                        p594te.MY3jR.ceTXybVl(this, intent);
                    }
                } else {
                    startActivity(intent);
                }
                finish();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zYSqZs0r() {
        if (this.dJso1) {
            return;
        }
        RelativeLayout relativeLayout = this.cHqesYC;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        TextView textView = this.k5jtefQd;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.oTNo2;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.ltv_loading);
        this.l67YuttP = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            this.l67YuttP.setAnimation("Payments-Loader.json");
            this.l67YuttP.loop(true);
            this.l67YuttP.playAnimation();
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageFinish(WebView webView, String str) {
        this.tGEOvI2 = p497q7.Lx1jI.u4hrVG5i(System.currentTimeMillis());
        this.yhZm6 -= this.zQo6G;
        lgDOB(str);
        eQ6LSz5a(this, str, this.yhZm6 - this.zQo6G);
        try {
            if (isFinishing()) {
                return;
            }
            yCg4C59z();
            zDOLcbc(false);
            uIJsixdt(false);
            webView.loadUrl("javascript:try{window.HtmlViewer.showHTML('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>');}catch(err){}");
            this.w8CBmK.loadUrl(this.loUCr);
            C6.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext());
            boolean zEImdmIyv = Zj.GU39Hcg.mTWLV().rtsRj().eImdmIyv(getApplicationContext());
            boolean zQLLw0g = aAnYcstEszJ2B0a.qLLw0g(AddMoneyConstants.PREF_KEY_IS_SAME_DEVICE, false, false);
            if (GTMLoader.pGHyP().mam7B() && zEImdmIyv && zQLLw0g) {
                webView.evaluateJavascript("(function() { try{ return checkSelfPushFlag(); } catch(err){ return false;} } )();", new W7Cnq5());
            }
            if ((this.pShAnnp || this.vjNfR5j) && str != null && str.toLowerCase().contains(p497q7.SFMiYa.OFFLIEN_PG_CALL_BACK)) {
                webView.loadUrl("javascript:try{window.HTMLOUT.processResponse(document.getElementById('response').value);}catch(err){}");
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageStart(WebView webView, String str, Bitmap bitmap) {
        this.zQo6G = System.currentTimeMillis();
        this.zECWbFJ = p497q7.Lx1jI.u4hrVG5i(System.currentTimeMillis());
        try {
            if (isFinishing()) {
                return;
            }
            this.z8FYmQ = str;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.gCEutX.getPGUrlToHit()) || !str.contains(this.gCEutX.getPGUrlToHit())) {
                uIJsixdt(true);
            } else {
                this.zQo6G = System.currentTimeMillis();
                if (this.yfybksym || this.pShAnnp || this.jMJwZ || this.cb8NZGY) {
                    zYSqZs0r();
                    zDOLcbc(false);
                } else {
                    yCg4C59z();
                    zDOLcbc(true);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.catQJwg);
            sb2.append(this.catQJwg.length() > 0 ? "|" : "");
            sb2.append(str);
            this.catQJwg = sb2.toString();
            p497q7.LNd998w.rCZ0V(RkpDetection.RKP_TAG, str);
            if (str == null || !str.toLowerCase().contains("http://trans-")) {
                if (TextUtils.isEmpty(str) || !str.toLowerCase().contains(p497q7.SFMiYa.PG_CALL_BACK_RISK)) {
                    return;
                }
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter(this.kNsovV);
                String queryParameter2 = uri.getQueryParameter(this.aIDER);
                if (TextUtils.isEmpty(queryParameter)) {
                    return;
                }
                pI1P8L2("", false, queryParameter, queryParameter2);
                return;
            }
            if (this.iSYsk6K) {
                bJbjytx9("");
                return;
            }
            if (!str.equalsIgnoreCase(p497q7.SFMiYa.PG_CALL_BACK_NULL) && !str.equalsIgnoreCase(p497q7.SFMiYa.PG_CALL_BACK_ZERO)) {
                String strReplace = str.substring((str.indexOf("http://trans-") > -1 ? str.indexOf("http://trans-") : 0) + 13).replace("/", "");
                Boolean bool = Boolean.TRUE;
                this.cYUiV = bool;
                if (this.v89owQ.booleanValue()) {
                    return;
                }
                this.v89owQ = bool;
                ybuvckV(strReplace, false);
                return;
            }
            Boolean bool2 = Boolean.TRUE;
            this.cYUiV = bool2;
            if (this.v89owQ.booleanValue()) {
                return;
            }
            this.v89owQ = bool2;
            launchOrderList();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void WcshouldInterceptRequest(WebView webView, String str) {
        String strWzitIAJ8 = GTMLoader.pGHyP().wzitIAJ8();
        if (!TextUtils.isEmpty(strWzitIAJ8) && str.equalsIgnoreCase(strWzitIAJ8)) {
            runOnUiThread(new GU39Hcg());
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase().contains(p497q7.SFMiYa.PG_CALL_BACK_RISK)) {
            return;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter(this.kNsovV);
        String queryParameter2 = uri.getQueryParameter(this.aIDER);
        if (TextUtils.isEmpty(queryParameter) || !Boolean.valueOf(queryParameter).booleanValue()) {
            runOnUiThread(new JQAVH());
        } else {
            runOnUiThread(new HicDZW(queryParameter, queryParameter2));
        }
    }

    @Override // easypay.listeners.WebClientListener
    public boolean WcshouldOverrideUrlLoading(WebView webView, Object obj) {
        if (!(obj instanceof String)) {
        }
        try {
            this.w8CBmK.loadUrl(this.loUCr);
            return isFinishing() || this.cYUiV.booleanValue();
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return false;
            }
            e10.getMessage();
            return false;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void aDOYv(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("From", "Insurance");
        if (getIntent() != null) {
            intent.putExtra(p497q7.SFMiYa.INSURANCE_TYPE, getIntent().getIntExtra(p497q7.SFMiYa.INSURANCE_TYPE, 0));
            CJRRechargePayment cJRRechargePayment = (CJRRechargePayment) getIntent().getSerializableExtra("Recharge_Payment_info");
            intent.putExtra(p497q7.SFMiYa.KEY_PRODUCT_NAME, getIntent().getStringExtra(p497q7.SFMiYa.KEY_PRODUCT_NAME));
            intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
            net.one97.paytm.deeplink.ZKBAd.eszJ2B0a.oZ7qYn(intent, cJRRechargePayment);
        }
        if (z10) {
            intent.putExtra("order_id", str);
            intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
            setResult(-1, intent);
        } else {
            intent.putExtra("is_my_order_screen", false);
            intent.putExtra("show_home", true);
            intent.putExtra("order_id", str);
            net.one97.paytm.deeplink.ZKBAd.eszJ2B0a.qLLw0g(this, intent);
        }
        finish();
    }

    public final void aI4k8(String str, boolean z10) {
        net.one97.paytm.utils.HUwff.oZ7qYn(str, "");
        finish();
    }

    public final String aIDER(Uri uri) {
        return "https://staticpg.paytm.in" + uri.getPath();
    }

    public final boolean aNX6Tlo() {
        return true;
    }

    public final boolean ag50RLn1(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String str2 = this.pJRO5;
            return str2 != null && jSONObject.has(str2.toLowerCase());
        } catch (JSONException e10) {
            e10.getMessage();
            return false;
        }
    }

    public final void b2Rm3GCi() {
        zDOLcbc(false);
        zYSqZs0r();
        TextView textView = this.oTNo2;
        if (textView != null) {
            textView.setText(getString(R.string.native_please_do_not));
        }
    }

    public final void b4SuACK(String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("order_id", this.gCEutX.getOrderId());
        intent.putExtra("merchant_id", this.gCEutX.getMID());
        intent.putExtra("retry_allowed", str);
        intent.putExtra("error_message", str2);
        setResult(-1, intent);
        finish();
    }

    public final void bJbjytx9(String str) {
        Intent intentOsx7Pl0E = net.one97.paytm.utils.Wl27nX2.osx7Pl0E(this);
        if (TextUtils.isEmpty(str)) {
            intentOsx7Pl0E.putExtra("order_id", this.gCEutX.getOrderId());
        } else {
            intentOsx7Pl0E.putExtra("order_id", str);
        }
        intentOsx7Pl0E.putExtra("transaction_id", this.vuQglJb);
        startActivity(intentOsx7Pl0E);
        finish();
    }

    public boolean bbm3Ae8Q(File file) {
        if (file != null && file.isDirectory()) {
            for (String str : file.list()) {
                if (!bbm3Ae8Q(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public final void bdisc7a(String str, boolean z10) {
        Intent intent = new Intent();
        if (!z10) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ORDERID", str);
            } catch (JSONException unused) {
            }
            intent.putExtra(SDKConstants.RESPONSE, jSONObject.toString());
        }
        setResult(-1, intent);
        finish();
    }

    public void bnJzqfq(boolean z10, String str, PaytmSDKRequestClient paytmSDKRequestClient, ISubventionProvider iSubventionProvider) {
        qCGxj(z10, str, paytmSDKRequestClient, iSubventionProvider, Boolean.FALSE);
    }

    public final void checkUpiInitialisation() {
        veWbWp("not_supported");
        Intent intent = new Intent();
        intent.putExtra(SDKConstants.RESPONSE, "");
        intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "This is not supported in current version");
        setResult(0, intent);
        finish();
    }

    public final void dNJwzjp3(String str) {
        hideKeyboard();
        Intent intent = new Intent();
        if (getIntent() != null) {
            intent.putExtra("intent_extra_wallet_order_id", str);
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_EMAIL, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_EMAIL));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PHONE_NUMBER, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PHONE_NUMBER));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PAYEE_SSO_ID, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PAYEE_SSO_ID));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_SEND_MONEY_AMOUNT, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_SEND_MONEY_AMOUNT));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_COMMENT, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_COMMENT));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_REQUEST_CODE, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_REQUEST_CODE));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_TO_VERIFY, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_TO_VERIFY));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_LIMIT_APPLICABLE, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_LIMIT_APPLICABLE));
            intent.putExtra("intent_extra_wallet_paytm_assist_gtmevents", this.fNlKEW8);
            intent.putExtra("is_bank_add_money", getIntent().getBooleanExtra("is_bank_add_money", false));
            intent.putExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, getIntent().getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false));
        }
        setResult(-1, intent);
        finish();
    }

    public final void displayCancelDialog() {
        String string;
        String string2;
        String string3;
        String string4;
        try {
            if (qi41xwp()) {
                string = getResources().getString(R.string.bank_pg_cancel_title);
                string2 = getResources().getString(R.string.bank_pg_cancel_message);
                string3 = getResources().getString(R.string.leave_page);
                string4 = getResources().getString(R.string.stay_page);
            } else {
                string = getResources().getString(R.string.cancel_transaction);
                string2 = getResources().getString(R.string.cancel_transaction_alert_msg);
                string3 = getResources().getString(R.string.yes);
                string4 = getResources().getString(R.string.f3882no);
            }
            View viewFindViewById = findViewById(R.id.payment_load_indicator);
            Boolean bool = Boolean.FALSE;
            if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                viewFindViewById.setVisibility(8);
                bool = Boolean.TRUE;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(string);
            builder.setMessage(string2);
            builder.setPositiveButton(string3, new O5Z56VT6());
            builder.setNegativeButton(string4, new MY3jR(bool));
            builder.setCancelable(false);
            AlertDialog alertDialogCreate = builder.create();
            this.ekiPo = alertDialogCreate;
            alertDialogCreate.show();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void dmQvF(int i10) {
        ((FrameLayout) findViewById(R.id.fl_web_info)).setVisibility(i10);
        TextView textView = (TextView) findViewById(R.id.tv_deviceIfo);
        textView.setVisibility(i10);
        TextView textView2 = (TextView) findViewById(R.id.tv_networkInfo);
        textView2.setVisibility(i10);
        TextView textView3 = (TextView) findViewById(R.id.tv_webInfo);
        textView3.setVisibility(i10);
        String str = "DeviceInfo:\n" + Build.MANUFACTURER + "|" + Build.MODEL + "|" + Build.DEVICE + "|" + Build.BRAND;
        textView.setText(str);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        textView.setText(str + "\n\nDisplayInfo:\n" + displayMetrics.heightPixels + "X" + displayMetrics.widthPixels);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NetworkInfo : \n");
        sb2.append(yuVF0a(this));
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            textView2.setText("Something went wrong");
        } else {
            textView2.setText(string);
        }
        if (TextUtils.isEmpty(this.tGEOvI2) || TextUtils.isEmpty(this.tGEOvI2)) {
            textView3.setText("Something went wrong");
            return;
        }
        textView3.setText("Page Started Loading:\n" + this.zECWbFJ + "\nPage Finished Loading:\n" + this.tGEOvI2 + "\nPage Loading time :" + this.yhZm6 + "ms\nPage visible time:" + this.ncaY0ovd);
    }

    public final void eHqOrL0f(String str) {
        if (getIntent() == null || isFinishing()) {
            return;
        }
        String stringExtra = getIntent().getStringExtra(SDKConstants.MID);
        String stringExtra2 = getIntent().getStringExtra("orderid");
        Map<String, Object> allInOneEventParams = AnalyticsEventUtils.getAllInOneEventParams(str, "");
        if (!TextUtils.isEmpty(stringExtra2)) {
            allInOneEventParams.put("event_label", stringExtra2);
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            allInOneEventParams.put("event_label3", stringExtra);
        }
        tfU2Um2C(allInOneEventParams);
    }

    public final void eQ6LSz5a(Context context, String str, long j10) {
        net.one97.paytm.utils.PI2oT3rO.N1vNRFSd n1vNRFSd = new net.one97.paytm.utils.PI2oT3rO.N1vNRFSd();
        n1vNRFSd.iqeJCB(200);
        n1vNRFSd.hykDcAq(p497q7.Lx1jI.sgsBv(str));
        n1vNRFSd.tF6en9aP(j10);
        n1vNRFSd.tV9jQB5("process transcation");
        CJRRechargePayment cJRRechargePayment = this.gCEutX;
        if (cJRRechargePayment != null) {
            n1vNRFSd.bYzRfh(cJRRechargePayment.getMID());
            n1vNRFSd.iH2Sq1o7(this.gCEutX.getmOrderId());
        }
        n1vNRFSd.qTUhfZ(this.sxFvHXY);
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.PAYMENTS.toString());
        net.one97.paytm.utils.PI2oT3rO.qLLw0g(n1vNRFSd, net.one97.paytm.utils.PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    public final String eeNMl(String str) {
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("ORDER_ID");
            return TextUtils.isEmpty(queryParameter) ? uri.getQueryParameter("orderId") : queryParameter;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a0 A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00ad A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c3 A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d9 A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x010d A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0185 A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x018d A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x01a3 A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01cb A[Catch: Exception -> 0x001d, TRY_LEAVE, TryCatch #1 {Exception -> 0x001d, blocks: (B:7:0x000e, B:10:0x0020, B:12:0x0045, B:14:0x004f, B:15:0x0055, B:17:0x005b, B:19:0x0065, B:20:0x006b, B:22:0x00a0, B:24:0x00b0, B:26:0x00c3, B:28:0x00ed, B:30:0x010d, B:31:0x011c, B:36:0x0163, B:38:0x016e, B:40:0x0178, B:47:0x01af, B:49:0x01b9, B:51:0x01bf, B:52:0x01c7, B:54:0x01cb, B:41:0x0185, B:43:0x018d, B:45:0x0197, B:46:0x01a3, B:35:0x0160, B:27:0x00d9, B:23:0x00ad, B:32:0x0151), top: B:63:0x000e, inners: #0 }] */
    public void f5ULtAb(boolean z10) {
        String orderId;
        CJRRechargePayment cJRRechargePayment;
        String mid;
        CJRRechargePayment cJRRechargePayment2;
        C6.AAnYcst aAnYcstAXYSYCVY;
        PaytmAssist.Builder builder;
        boolean booleanExtra;
        Intent intent;
        if (isFinishing()) {
            return;
        }
        if (z10) {
            WebView webView = (WebView) findViewById(R.id.payment_webview);
            this.w8CBmK = webView;
            webView.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.one97.paytm.ItX6BnZf
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return AJRRechargePaymentActivity.dJso1(view);
                }
            });
            this.w8CBmK.setHapticFeedbackEnabled(false);
            this.wPmIc = AssistMerchantDetails.getInstance();
            orderId = "OrderID N/A";
            cJRRechargePayment = this.gCEutX;
            if (cJRRechargePayment != null) {
                orderId = this.gCEutX.getOrderId();
            }
            mid = "MID N/A";
            cJRRechargePayment2 = this.gCEutX;
            if (cJRRechargePayment2 != null) {
                mid = this.gCEutX.getMID();
            }
            aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext());
            builder = new PaytmAssist.Builder(this, orderId, mid);
            builder.setNativeEnabled(false);
            builder.setWebView(this.w8CBmK);
            builder.setViewId(Integer.valueOf(R.id.easypayBrowserFragment));
            builder.setServer("PRODUCTION");
            builder.setEnableLogging(true);
            builder.setCallBackListener(new LNd998w());
            if (zYX19F2d()) {
                zYX19F2d();
                builder.setAssistEnabled(aAnYcstAXYSYCVY.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
            } else {
                builder.setAssistEnabled(false);
            }
            PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.isPaytmDarkModeEnabled());
            builder.build();
            PaytmAssist.startAssist();
            if (hTBFqFPh()) {
                this.wPmIc.setWebViewClient(new AXWzg4r(this));
                this.w8CBmK.setWebViewClient(this.wPmIc.getWebClientInstance());
            } else {
                this.w8CBmK.setWebViewClient(this.wPmIc.getWebClientInstance());
                this.wPmIc.getWebClientInstance().addAssistWebClientListener(this);
            }
            this.w8CBmK.getSettings().setJavaScriptEnabled(true);
            this.w8CBmK.getSettings().setDomStorageEnabled(true);
            booleanExtra = getIntent().getBooleanExtra(p497q7.SFMiYa.FROM_TRAIN_MODULE, false);
            this.iSYsk6K = booleanExtra;
            if (booleanExtra) {
                this.vuQglJb = (String) getIntent().getSerializableExtra("transaction_id");
            }
            this.fuOP47Cb = (CJRParcelTrackingInfo) getIntent().getParcelableExtra("tracking_info");
            this.rpQQ1bZ = getIntent().getStringExtra(p497q7.SFMiYa.GTM_TRACKING_INFO_STRING);
            this.w8CBmK.getSettings().setJavaScriptEnabled(true);
            this.w8CBmK.getSettings().setDomStorageEnabled(true);
            this.w8CBmK.requestFocus(130);
            this.n9X1Hwmn = getIntent().getStringExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE);
            if (!TextUtils.isEmpty(this.pJRO5)) {
                if (TextUtils.isEmpty(this.pJRO5)) {
                    ((ImageView) findViewById(R.id.recharge_tab_view)).setImageResource(R.drawable.express_cart_pg_header);
                } else {
                    ((ImageView) findViewById(R.id.recharge_tab_view)).setImageResource(R.drawable.express_cart_pg_header);
                }
            } else if (TextUtils.isEmpty(this.pJRO5)) {
                ((ImageView) findViewById(R.id.recharge_tab_view)).setImageResource(R.drawable.express_cart_pg_header);
            } else {
                ((ImageView) findViewById(R.id.recharge_tab_view)).setImageResource(R.drawable.express_cart_pg_header);
            }
            this.v89owQ = Boolean.FALSE;
            intent = getIntent();
            if (intent != null) {
                this.j22Ow9vN = (CJRRechargeCart) intent.getSerializableExtra(p497q7.SFMiYa.INTENT_CART);
            }
            if (this.gCEutX != null) {
                xDJjduz(this);
                rqdlQdup(this.gCEutX);
            }
        } else {
            try {
                this.gCEutX = (CJRRechargePayment) getIntent().getSerializableExtra("Recharge_Payment_info");
                WebView webView2 = (WebView) findViewById(R.id.payment_webview);
                this.w8CBmK = webView2;
                webView2.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.one97.paytm.ItX6BnZf
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return AJRRechargePaymentActivity.dJso1(view);
                    }
                });
                this.w8CBmK.setHapticFeedbackEnabled(false);
                this.wPmIc = AssistMerchantDetails.getInstance();
                orderId = "OrderID N/A";
                cJRRechargePayment = this.gCEutX;
                if (cJRRechargePayment != null && !TextUtils.isEmpty(cJRRechargePayment.getOrderId())) {
                    orderId = this.gCEutX.getOrderId();
                }
                mid = "MID N/A";
                cJRRechargePayment2 = this.gCEutX;
                if (cJRRechargePayment2 != null && !TextUtils.isEmpty(cJRRechargePayment2.getMID())) {
                    mid = this.gCEutX.getMID();
                }
                aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext());
                builder = new PaytmAssist.Builder(this, orderId, mid);
                builder.setNativeEnabled(false);
                builder.setWebView(this.w8CBmK);
                builder.setViewId(Integer.valueOf(R.id.easypayBrowserFragment));
                builder.setServer("PRODUCTION");
                builder.setEnableLogging(true);
                builder.setCallBackListener(new LNd998w());
                if (zYX19F2d()) {
                    zYX19F2d();
                    builder.setAssistEnabled(aAnYcstAXYSYCVY.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                } else {
                    builder.setAssistEnabled(false);
                }
                PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.isPaytmDarkModeEnabled());
                builder.build();
                PaytmAssist.startAssist();
                if (hTBFqFPh()) {
                    this.wPmIc.setWebViewClient(new AXWzg4r(this));
                    this.w8CBmK.setWebViewClient(this.wPmIc.getWebClientInstance());
                } else {
                    this.w8CBmK.setWebViewClient(this.wPmIc.getWebClientInstance());
                    this.wPmIc.getWebClientInstance().addAssistWebClientListener(this);
                }
                this.w8CBmK.getSettings().setJavaScriptEnabled(true);
                this.w8CBmK.getSettings().setDomStorageEnabled(true);
                booleanExtra = getIntent().getBooleanExtra(p497q7.SFMiYa.FROM_TRAIN_MODULE, false);
                this.iSYsk6K = booleanExtra;
                if (booleanExtra) {
                    this.vuQglJb = (String) getIntent().getSerializableExtra("transaction_id");
                }
                this.fuOP47Cb = (CJRParcelTrackingInfo) getIntent().getParcelableExtra("tracking_info");
                this.rpQQ1bZ = getIntent().getStringExtra(p497q7.SFMiYa.GTM_TRACKING_INFO_STRING);
                this.w8CBmK.getSettings().setJavaScriptEnabled(true);
                this.w8CBmK.getSettings().setDomStorageEnabled(true);
                this.w8CBmK.requestFocus(130);
                try {
                    this.n9X1Hwmn = getIntent().getStringExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE);
                } catch (Exception e10) {
                    e10.getMessage();
                }
                if (!TextUtils.isEmpty(this.pJRO5) && this.pJRO5.equalsIgnoreCase("Shopping_cart")) {
                    ((ImageView) findViewById(R.id.recharge_tab_view)).setImageResource(R.drawable.cart_icon_inpayment);
                } else if (TextUtils.isEmpty(this.pJRO5) || !this.pJRO5.equalsIgnoreCase(p497q7.SFMiYa.AUTO_RECHARGE)) {
                    ((ImageView) findViewById(R.id.recharge_tab_view)).setImageResource(R.drawable.express_cart_pg_header);
                } else {
                    ((ImageView) findViewById(R.id.recharge_tab_view)).setVisibility(8);
                }
                this.v89owQ = Boolean.FALSE;
                intent = getIntent();
                if (intent != null && intent.hasExtra(p497q7.SFMiYa.INTENT_CART)) {
                    this.j22Ow9vN = (CJRRechargeCart) intent.getSerializableExtra(p497q7.SFMiYa.INTENT_CART);
                }
                if (this.gCEutX != null) {
                    xDJjduz(this);
                    rqdlQdup(this.gCEutX);
                }
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
        WebView webView3 = this.w8CBmK;
        if (webView3 != null) {
            webView3.clearCache(true);
            this.w8CBmK.clearHistory();
            this.w8CBmK.addJavascriptInterface(new H8UuVVi(this), "HTMLOUT");
            this.w8CBmK.addJavascriptInterface(new XR9Xco(), "HtmlOut");
            this.w8CBmK.addJavascriptInterface(new Jg4Z0Io9(), "OTPInterface");
            this.w8CBmK.addJavascriptInterface(new JmXmcSi(), "HtmlViewer");
        }
    }

    public final void fHcjTPEy(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        intent.putExtra("order_id", str);
        if (z10) {
            setResult(0, intent);
        } else {
            setResult(-1, intent);
        }
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b8  */
    public final void fXhhr6w(String str, boolean z10) {
        AJRRechargePaymentActivity aJRRechargePaymentActivity;
        Intent intentZqnm7T;
        CJRParcelTrackingInfo cJRParcelTrackingInfo;
        if (!this.qOG2riO) {
            if (this.b1ifR025) {
                intentZqnm7T = net.one97.paytm.utils.Wl27nX2.dUI84(getApplicationContext());
            } else if (this.vdTItb1) {
                intentZqnm7T = new Intent();
                net.one97.paytm.deeplink.Ctz0A ctz0A = net.one97.paytm.deeplink.Ctz0A.eszJ2B0a;
                String strOyaOvpOs = ctz0A.oyaOvpOs(p497q7.SFMiYa.URL_TYPE_FLIGHT_ORDER_SUMMARY, null);
                String strJAM6dcNA = ctz0A.jAM6dcNA(p497q7.SFMiYa.URL_TYPE_FLIGHT_ORDER_SUMMARY);
                if (TextUtils.isEmpty(strOyaOvpOs) || TextUtils.isEmpty(strJAM6dcNA) || !Mn.MY3jR.zDWsfFRp().zPJpxWz(this, p497q7.SFMiYa.URL_TYPE_FLIGHT_ORDER_SUMMARY)) {
                    aJRRechargePaymentActivity = this;
                    intentZqnm7T = net.one97.paytm.utils.Wl27nX2.mTWLV(getApplicationContext());
                    intentZqnm7T.putExtra(p497q7.SFMiYa.ORDER_SUMMARY_TYPE, "flight");
                    intentZqnm7T.putExtra(p497q7.SFMiYa.FROM_PAYMENT, true);
                    intentZqnm7T.putExtra(p497q7.SFMiYa.GA_EVENTS_FLAG, true);
                } else {
                    aJRRechargePaymentActivity = this;
                    ctz0A.egsKh(aJRRechargePaymentActivity, null, strOyaOvpOs + "/" + str, strJAM6dcNA, null, false, p497q7.SFMiYa.URL_TYPE_FLIGHTTICKET);
                    finish();
                }
            } else {
                aJRRechargePaymentActivity = this;
                if (!aJRRechargePaymentActivity.x1WJE9FH) {
                    Sf.Bv3FS.eszJ2B0a.ivfTYNl(str);
                    finish();
                    return;
                } else {
                    intentZqnm7T = zqnm7T();
                    intentZqnm7T.putExtra(p497q7.SFMiYa.ORDER_SUMMARY_TYPE, "bus");
                    intentZqnm7T.putExtra(p497q7.SFMiYa.FROM_PAYMENT, true);
                    intentZqnm7T.putExtra(p497q7.SFMiYa.GA_EVENTS_FLAG, true);
                }
            }
            intentZqnm7T.putExtra("From", "Payment");
            intentZqnm7T.putExtra("order_id", str);
            intentZqnm7T.putExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE, aJRRechargePaymentActivity.n9X1Hwmn);
            intentZqnm7T.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
            cJRParcelTrackingInfo = aJRRechargePaymentActivity.fuOP47Cb;
            if (cJRParcelTrackingInfo != null) {
                intentZqnm7T.putExtra("tracking_info", cJRParcelTrackingInfo);
            }
            intentZqnm7T.putExtra("intent_extra_wallet_paytm_assist_gtmevents", aJRRechargePaymentActivity.fNlKEW8);
            startActivity(intentZqnm7T);
            finish();
        }
        intentZqnm7T = net.one97.paytm.utils.HUwff.zDWsfFRp(this, "");
        aJRRechargePaymentActivity = this;
        intentZqnm7T.putExtra("From", "Payment");
        intentZqnm7T.putExtra("order_id", str);
        intentZqnm7T.putExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE, aJRRechargePaymentActivity.n9X1Hwmn);
        intentZqnm7T.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        cJRParcelTrackingInfo = aJRRechargePaymentActivity.fuOP47Cb;
        if (cJRParcelTrackingInfo != null) {
            intentZqnm7T.putExtra("tracking_info", cJRParcelTrackingInfo);
        }
        intentZqnm7T.putExtra("intent_extra_wallet_paytm_assist_gtmevents", aJRRechargePaymentActivity.fNlKEW8);
        startActivity(intentZqnm7T);
        finish();
    }

    public byte[] gPR8wSDL(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public final void gQPRgpV(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", str);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        intent.putExtra("From", "Payment");
        if (z10) {
            setResult(0);
        } else {
            setResult(-1, intent);
        }
        finish();
    }

    public final void gVPJ4(String str, boolean z10) {
        Intent intentUTIfLNK0 = net.one97.paytm.utils.Wl27nX2.uTIfLNK0(this);
        intentUTIfLNK0.putExtra("From", "Payment");
        intentUTIfLNK0.putExtra("order_id", str);
        intentUTIfLNK0.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        startActivity(intentUTIfLNK0);
        finish();
    }

    public final String getH5JsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_msg", "session_timeout");
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 20);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public final /* synthetic */ void gqSXcI(DialogInterface dialogInterface, int i10) {
        finish();
    }

    public final void h0P4LE() {
        Intent intent = new Intent();
        intent.putExtra("order_id", this.gCEutX.getOrderId());
        intent.putExtra("merchant_id", this.gCEutX.getMID());
        setResult(0, intent);
        finish();
    }

    public final byte[] hKDYFgjB(CJRRechargePayment cJRRechargePayment) {
        HashMap<String, String> pGParams = cJRRechargePayment.getPGParams();
        StringBuffer stringBuffer = new StringBuffer();
        int size = pGParams.size();
        if (pGParams.get(this.bbm3Ae8Q) != null) {
            this.mOqPmzTu = pGParams.get(this.bbm3Ae8Q);
            On.RFQ3AA8.eszJ2B0a().eLbhX59K(true);
        }
        int i10 = 0;
        for (String str : pGParams.keySet()) {
            if (pGParams.get(str) != null) {
                stringBuffer.append(URLEncoder.encode(str, this.nixfT0) + p497q7.SFMiYa.EQUAL_TO + URLEncoder.encode(pGParams.get(str), this.nixfT0));
                if (i10 < size - 1) {
                    stringBuffer.append("&");
                }
                i10++;
            }
        }
        if (this.i1TWm) {
            stringBuffer.append("&");
            stringBuffer.append(URLEncoder.encode("PAYMENT_DETAILS", this.nixfT0) + p497q7.SFMiYa.EQUAL_TO + URLEncoder.encode(cJRRechargePayment.getPaymentDetails(), this.nixfT0));
        }
        stringBuffer.append("&");
        stringBuffer.append(URLEncoder.encode("appVersion", this.nixfT0));
        stringBuffer.append(p497q7.SFMiYa.EQUAL_TO);
        stringBuffer.append(URLEncoder.encode(p497q7.Lx1jI.aNB31q(this), this.nixfT0));
        return stringBuffer.toString().getBytes();
    }

    public final boolean hTBFqFPh() {
        return !this.iSYsk6K;
    }

    public final boolean hYBrF(String str) {
        if (TextUtils.isEmpty(this.pJRO5) || !this.pJRO5.equalsIgnoreCase("gold") || !this.ii763sXT || TextUtils.isEmpty(this.ujRx4Hw0) || !str.contains(this.ujRx4Hw0)) {
            return false;
        }
        ybuvckV(str.replace(this.ujRx4Hw0, "").replace("/", ""), false);
        return true;
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        if (networkCustomError == null || networkCustomError.getMessage() == null || net.one97.paytm.utils.UvR31Td.ivfTYNl(this, networkCustomError)) {
            return;
        }
        if (networkCustomError.getMessage() != null && networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
            p497q7.Lx1jI.dalcauvV(this, networkCustomError.getUrl(), String.valueOf(networkCustomError.getStatusCode()));
            return;
        }
        p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.network_error_heading), getResources().getString(R.string.network_error_message) + " " + networkCustomError.getUrl());
    }

    public final void hjl7J(String str, boolean z10) {
        Intent intentELbhX59K = net.one97.paytm.deeplink.XR9Xco.eLbhX59K(this);
        intentELbhX59K.putExtra("order_id", str);
        intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        intentELbhX59K.putExtra("From", "Payment");
        if (z10) {
            setResult(0);
        } else if (!TextUtils.isEmpty(this.jHUNSAOY)) {
            net.one97.paytm.deeplink.XR9Xco.dUI84(this, this.jHUNSAOY + str);
        } else if (this.dq5uT66) {
            setResult(-1, intentELbhX59K);
        } else {
            startActivity(intentELbhX59K);
        }
        finish();
    }

    public final void hmKWj3() {
        ImageView imageView = (ImageView) findViewById(R.id.img_debug_info);
        this.yTL1Gt = imageView;
        imageView.setVisibility(0);
        EditText editText = (EditText) findViewById(R.id.et_url_checker);
        Button button = (Button) findViewById(R.id.but_set_url);
        ImageView imageView2 = (ImageView) findViewById(R.id.img_close);
        this.nZA6mbkU = imageView2;
        imageView2.setOnClickListener(new VVpVRy());
        button.setOnClickListener(new SFMiYa(editText));
        this.yTL1Gt.setOnClickListener(new U080F());
    }

    public final void ilErYR() {
        ProgressBar progressBar = new ProgressBar(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        progressBar.setLayoutParams(layoutParams);
        progressBar.setIndeterminateDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, R.drawable.paytm_progress_blue));
        this.dNE3s.addView(progressBar);
        progressBar.setVisibility(0);
    }

    @JavascriptInterface
    public void isSelfPush(boolean z10) {
        if (z10) {
            r3XKhbvb();
        }
    }

    public void jMuFaJ(boolean z10, String str, PaytmSDKRequestClient paytmSDKRequestClient, ISubventionProvider iSubventionProvider, Boolean bool, CommonReviewViewListener commonReviewViewListener) {
        try {
            if (this.jpIDt || s6YWl() || this.zmu1x || this.baCZg) {
                if (!p497q7.LNd998w.iQPti(this) && (!GTMLoader.pGHyP().mK94T(SDKConstants.IS_AIO_REDIRECTION_ENABLED, false) || ((getIntent() != null && !getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false)) || (getIntent() != null && !getIntent().getBooleanExtra("mWebInvoke", false))))) {
                    this.eLTtT = new Timer();
                    AAnYcst aAnYcst = new AAnYcst();
                    this.xUx1Ru = aAnYcst;
                    this.eLTtT.schedule(aAnYcst, SprintConfig.DEFAULT_CACHE_TIMEOUT);
                    startActivityForResult(new Intent(this, (Class<?>) AJRAuthActivity.class), 3);
                    return;
                }
            }
            if (this.bHQIPFRl && this.mWpOmnr5 == null) {
                checkUpiInitialisation();
                return;
            }
            if (!this.fhuc3 && !this.ymaVJO) {
                this.gCEutX = (CJRRechargePayment) getIntent().getSerializableExtra("Recharge_Payment_info");
                this.fuOP47Cb = (CJRParcelTrackingInfo) getIntent().getParcelableExtra("tracking_info");
                this.rpQQ1bZ = getIntent().getStringExtra(p497q7.SFMiYa.GTM_TRACKING_INFO_STRING);
                this.n9X1Hwmn = getIntent().getStringExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE);
                NativeSDKHelper nativeSDKHelper = new NativeSDKHelper(this);
                nativeSDKHelper.setSDKListener(this);
                nativeSDKHelper.initializeSDK(z10, str, getIntent(), paytmSDKRequestClient, this.mWpOmnr5, iSubventionProvider, (getIntent().hasExtra(CJRWalletConstants.IS_BANK_OFFER_NEW) ? Boolean.valueOf(getIntent().getBooleanExtra(CJRWalletConstants.IS_BANK_OFFER_NEW, false)) : bool).booleanValue(), commonReviewViewListener);
                return;
            }
            checkUpiInitialisation();
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            qYChtxHu(getResources().getString(R.string.message_504), "", true);
        }
    }

    public final void k3ZBqHt3(boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", this.gCEutX.getOrderId());
        intent.putExtra("merchant_id", this.gCEutX.getMID());
        if (z10) {
            setResult(0, intent);
        } else {
            setResult(-1, intent);
        }
        finish();
    }

    public final String kNsovV() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("custId", p497q7.LNd998w.gOqrBax(this));
            jSONObject.put(SDKConstants.SEQUENCE_NUMBER, net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt());
            jSONObject.put("deviceId", net.one97.paytm.pluginupi.common.utils.ZTkvew3.c1pvtY(getApplicationContext()));
            jSONObject.put("originChannel", "PAYTM");
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void lJbmTkk() throws Throwable {
        CJRRechargePayment cJRRechargePayment;
        CJRRechargePayment cJRRechargePayment2 = this.gCEutX;
        if (cJRRechargePayment2 != null && cJRRechargePayment2.getOrderId() != null) {
            if (this.fUgw8K) {
                i73tA(this.gCEutX.getOrderId());
            }
            if (this.gCEutX.getMID() != null) {
                xUx1Ru(this.gCEutX.getOrderId(), this.gCEutX.getMID());
            }
        }
        if (this.fUgw8K && (cJRRechargePayment = this.gCEutX) != null) {
            i73tA(cJRRechargePayment.getOrderId());
            return;
        }
        if (!TextUtils.isEmpty(this.pJRO5) && (this.pJRO5.equalsIgnoreCase("Shopping_cart") || this.pJRO5.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS))) {
            setResult(-1);
        }
        finish();
    }

    public final void lgDOB(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.gCEutX.getPGUrlToHit()) || !str.contains(this.gCEutX.getPGUrlToHit())) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.yhZm6 = jCurrentTimeMillis;
        long j10 = this.zQo6G;
        if (j10 > 0) {
            this.yhZm6 = jCurrentTimeMillis - j10;
            net.one97.paytm.gtm.LNd998w.tLvuDX9(this, "payment_gateway", this.gCEutX.getmMID(), "processTransaction", "", this.yhZm6 + "", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "payment_gateway");
        }
    }

    public final void m4NIP(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", str);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        intent.putExtra("From", "Payment");
        if (z10) {
            setResult(0);
        } else {
            setResult(-1, intent);
            if (!TextUtils.isEmpty(this.jHUNSAOY)) {
                net.one97.paytm.deeplink.XR9Xco.dUI84(this, this.jHUNSAOY + str);
            }
        }
        finish();
    }

    public final void mCGnzV2j(String str) {
        new Intent().putExtra(p497q7.SFMiYa.EXTRA_CITY_BUS_IS_FROM_PAYMENT, true);
        finish();
    }

    public final void mJ8rD82V() {
        Intent intent = new Intent();
        intent.putExtra("order_id", this.gCEutX.getOrderId());
        intent.putExtra("merchant_id", this.gCEutX.getMID());
        setResult(-1, intent);
        finish();
    }

    public final void mr1fTNK(String str, boolean z10) {
        boolean z11;
        WebView webView;
        String str2;
        if (getIntent().hasExtra(p497q7.SFMiYa.REDIRECT_TO_SCREEN)) {
            Intent className = new Intent().setClassName(this, getIntent().getStringExtra(p497q7.SFMiYa.REDIRECT_TO_SCREEN));
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_CART)) {
                className.putExtra(p497q7.SFMiYa.INTENT_CART, (CJRRechargeCart) getIntent().getSerializableExtra(p497q7.SFMiYa.INTENT_CART));
            }
            className.putExtra(p497q7.SFMiYa.RECHARGE_GA_DATA_FOR_SUMMARY, (Serializable) this.aYNvW);
            if (TextUtils.isEmpty(this.pJRO5) || !this.pJRO5.equalsIgnoreCase("Shopping_cart")) {
                if (!TextUtils.isEmpty(this.pJRO5) && this.pJRO5.equalsIgnoreCase("Recharge")) {
                    className.putExtra("Recharge", true);
                } else if (!TextUtils.isEmpty(this.pJRO5) && this.pJRO5.equalsIgnoreCase(p497q7.SFMiYa.ADD_TO_PAYTM_CASH)) {
                    className.putExtra(p497q7.SFMiYa.ADD_TO_PAYTM_CASH, true);
                }
                z11 = false;
            } else {
                className = new Intent();
                className.addFlags(67108864);
                className.addFlags(268435456);
                className.putExtra("order_id", str);
                if (getIntent() != null && getIntent().hasExtra("key_source")) {
                    className.putExtra("key_source", getIntent().getStringExtra("key_source"));
                }
                if (this.fuOP47Cb != null && (str2 = this.rpQQ1bZ) != null) {
                    className.putExtra("tracking_info", str2);
                }
                z11 = true;
            }
            if (this.eYV4OT) {
                className.addFlags(268468224);
            }
            String str3 = this.pWVfDNv;
            if (str3 != null && !TextUtils.isEmpty(str3)) {
                className.putExtra(p497q7.SFMiYa.PARAM_TAB_NAME, this.pWVfDNv);
            }
            String str4 = this.f6F84m;
            if (str4 != null && !TextUtils.isEmpty(str4)) {
                className.putExtra("origin", this.f6F84m);
            }
            if (getIntent().hasExtra("amount")) {
                String stringExtra = getIntent().getStringExtra("amount");
                if (!TextUtils.isEmpty(stringExtra)) {
                    className.putExtra("amount", stringExtra);
                }
            }
            String str5 = this.gTWZq6s;
            if (str5 != null && !TextUtils.isEmpty(str5)) {
                className.putExtra("product_id", this.gTWZq6s);
            }
            className.putExtra("From", "Payment");
            if (TextUtils.isEmpty(this.v5dmPkk)) {
                className.putExtra("order_id", str);
            } else {
                className.putExtra("order_id", this.v5dmPkk);
            }
            className.putExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE, this.n9X1Hwmn);
            className.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
            className.putExtra("intent_extra_wallet_paytm_assist_gtmevents", this.fNlKEW8);
            if (this.e6J7pX && (webView = this.w8CBmK) != null && webView.getUrl() != null) {
                if (this.w8CBmK.getUrl().contains(this.zqnm7T) || this.w8CBmK.getUrl().contains(this.gPR8wSDL)) {
                    className.putExtra("pg_screen", "1");
                } else {
                    className.putExtra("pg_screen", "2");
                }
            }
            if (!z11) {
                startActivity(className);
            } else if (!p594te.MY3jR.eImdmIyv(str, true)) {
                className.putExtra("target_activity_tag", "OrderSummaryActivityTag");
                p594te.MY3jR.ceTXybVl(this, className);
            }
            finish();
        }
    }

    public final void nXpFZpm() {
        if (!GTMLoader.pGHyP().l7N8t()) {
            qLTwSRg();
            RelativeLayout relativeLayout = this.xdu68;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            ImageView imageView = this.bPMWP;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (GTMLoader.pGHyP().um2Aw()) {
            RelativeLayout relativeLayout2 = this.xdu68;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            qLTwSRg();
            ImageView imageView2 = this.bPMWP;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
                this.bPMWP.setOnClickListener(new VI3TfJlk());
                return;
            }
            return;
        }
        RelativeLayout relativeLayout3 = this.xdu68;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        ImageView imageView3 = this.bPMWP;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        String stringExtra = getIntent().getStringExtra(CJRWalletConstants.KEY_ADD_MONEY_TITLE);
        String strFDw2PHn = GTMLoader.pGHyP().fDw2PHn(getResources().getString(R.string.payment));
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = strFDw2PHn;
        }
        setTitle(stringExtra);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void networkError(String str) {
        if (!getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false)) {
            ybuvckV(str, true);
            Toast.makeText(this, "networkError", 0).show();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(SDKConstants.RESPONSE, "");
        intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "networkError");
        setResult(0, intent);
        finish();
    }

    public final String nixfT0() {
        if (getIntent() == null) {
            return "";
        }
        if (!getIntent().hasExtra("Recharge_Payment_info")) {
            return l9JoL();
        }
        CJRRechargePayment cJRRechargePayment = (CJRRechargePayment) getIntent().getSerializableExtra("Recharge_Payment_info");
        return cJRRechargePayment != null ? p497q7.Lx1jI.rJf1uA1G(cJRRechargePayment.getPGParams().get(this.bbm3Ae8Q)) : l9JoL();
    }

    public Class o5jRF(CJRRechargeCart cJRRechargeCart) {
        return AJROrderSummaryActivity.class;
    }

    public final void oUtADv(boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", this.gCEutX.getOrderId());
        intent.putExtra("merchant_id", this.gCEutX.getMID());
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        setResult(-1, intent);
        finish();
    }

    public final void oc8Tbfa(String str) {
        Intent intentRJCQt16 = net.one97.paytm.utils.Wl27nX2.rJCQt16(this);
        if (intentRJCQt16 != null) {
            intentRJCQt16.putExtra(p497q7.SFMiYa.INTENT_EXTRA_HOTEL_BOOKING_ID, str);
            intentRJCQt16.putExtra(p497q7.SFMiYa.FROM_PAYMENT_HOTEL, true);
            startActivity(intentRJCQt16);
            finish();
        }
    }

    public final void odQfI1(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", str);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        setResult(-1, intent);
        finish();
    }

    public final void ofGNXQ6U(ArrayList arrayList) {
        if (TextUtils.isEmpty(this.z8FYmQ)) {
            return;
        }
        new Handler().post(new N1vNRFSd(arrayList));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Objects.toString(intent);
        String stringExtra = "";
        if (this.hTBFqFPh && i10 == 7000) {
            this.hTBFqFPh = false;
            super.onActivityResult(i10, i11, intent);
            if (i11 == -1) {
                bglEEIR();
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra(SDKConstants.RESPONSE, "");
            intent2.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "AppLock Cancelled");
            setResult(0, intent2);
            finish();
            return;
        }
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1001) {
            stringExtra = i11 == -1 ? intent.getStringExtra(SDKConstants.EXTRA_UPI_MPIN) : "";
            WebView webView = this.w8CBmK;
            if (webView != null) {
                webView.evaluateJavascript("(function() { return setMpinAndSubmit('" + stringExtra + "', '" + net.one97.paytm.pluginupi.common.utils.ZTkvew3.c1pvtY(getApplicationContext()) + "', '" + this.k1LND7E1 + this.ngYtJ1cC, new NUIvmoc());
                return;
            }
            return;
        }
        if (i10 == 1002) {
            if (i11 == -1) {
                stringExtra = intent.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
            } else if (this.bHQIPFRl) {
                Intent intent3 = new Intent();
                intent3.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "Error fetching mpin");
                setResult(0, intent3);
                if (i11 == 0) {
                    veWbWp(SDKConstants.CUI_ACTION_MPIN_BACK_PRESSED);
                } else {
                    veWbWp(SDKConstants.CUI_ACTION_ERROR_FETCHING_MPIN);
                }
                finish();
                return;
            }
            if (TextUtils.isEmpty(stringExtra)) {
                veWbWp(SDKConstants.CUI_ACTION_FETCHED_MPIN_EMPTY);
                zLvhw();
                return;
            }
            if (this.bHQIPFRl) {
                if (!TextUtils.isEmpty(stringExtra)) {
                    veWbWp(SDKConstants.CUI_ACTION_FETCHED_MPIN);
                    this.mWpOmnr5 = intent;
                    zLvhw();
                    return;
                } else {
                    veWbWp(SDKConstants.CUI_ACTION_ERROR_FETCHING_MPIN);
                    Intent intent4 = new Intent();
                    intent4.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "Error fetching mpin");
                    setResult(0, intent4);
                    finish();
                    return;
                }
            }
            veWbWp(SDKConstants.CUI_ACTION_FETCHED_MPIN);
            veWbWp(SDKConstants.CUI_ACTION_PTC_CALLED_FORM_POST);
            HashMap map = this.oXeC8;
            if (map != null) {
                map.put("mpin", stringExtra);
                this.oXeC8.put(PayUtility.SEQ_NUMBER, this.k1LND7E1);
                this.oXeC8.put("device_id", net.one97.paytm.pluginupi.common.utils.ZTkvew3.c1pvtY(this));
            }
            this.gCEutX.setmPGParams(this.oXeC8);
            b2Rm3GCi();
            f5ULtAb(true);
            return;
        }
        if (i10 == 3) {
            if (i11 != -1) {
                if (this.vjNfR5j || this.jpIDt || this.zmu1x || this.baCZg) {
                    if (!p497q7.LNd998w.iQPti(this)) {
                        finish();
                        return;
                    } else {
                        eHqOrL0f(SDKConstants.AI_LOGIN_SCREEN);
                        zLvhw();
                        return;
                    }
                }
                return;
            }
            Activity topActivity = SDKUtility.getTopActivity();
            if (topActivity instanceof InstrumentActivity) {
                topActivity.finish();
            }
            NativeSDKHelper.INSTANCE.closePGScreen(this, "none");
            TextView textView = (TextView) findViewById(R.id.tv_loggedOut);
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (!p497q7.LNd998w.iQPti(this) || (!this.vjNfR5j && !this.jpIDt && !this.baCZg)) {
                finish();
                return;
            }
            eHqOrL0f(SDKConstants.AI_LOGIN_SCREEN);
            NativeSdkLoadTimeTrace.INSTANCE.nativeSdkLoadInit();
            zLvhw();
            return;
        }
        if (i10 != 1004) {
            if (i10 == 105) {
                String str = "javascript:window.upiIntent.intentAppClosed(" + i11 + ");";
                WebView webView2 = this.w8CBmK;
                if (webView2 != null) {
                    webView2.loadUrl(str);
                    return;
                }
                return;
            }
            return;
        }
        if (i11 == -1) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(this.r3XKhbvb, 100);
                jSONObject.put(this.hKDYFgjB, "SUCCESS");
            } catch (Exception e10) {
                e10.getMessage();
            }
            Intent intent5 = new Intent();
            intent5.putExtra(this.b2Rm3GCi, jSONObject.toString());
            setResult(-1, intent5);
            finish();
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(this.r3XKhbvb, 104);
            jSONObject2.put(this.hKDYFgjB, "FAILURE");
        } catch (Exception e11) {
            e11.getMessage();
        }
        Intent intent6 = new Intent();
        intent6.putExtra(this.b2Rm3GCi, jSONObject2.toString());
        setResult(-1, intent6);
        finish();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        isFinishing();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws Throwable {
        boolean z10;
        if (AssistMerchantDetails.getInstance() != null) {
            AssistMerchantDetails.getInstance().OnBackPressClicked(Boolean.TRUE);
        }
        if (this.e6J7pX) {
            return;
        }
        this.e6J7pX = true;
        boolean z11 = false;
        if (TextUtils.isEmpty(this.pJRO5)) {
            z10 = false;
        } else if (this.pJRO5.equalsIgnoreCase("MoviesPage")) {
            z10 = false;
            z11 = true;
        } else if (this.pJRO5.equalsIgnoreCase("MoviesFnBPage")) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z11) {
            setResult(-1);
            finish();
            return;
        }
        if (qi41xwp() || this.pShAnnp || this.cb8NZGY || this.kZTVc || z10 || this.jMJwZ) {
            displayCancelDialog();
            return;
        }
        if (this.v8p4FNN) {
            odQfI1(this.gCEutX.getOrderId(), true);
        } else if (this.dxmdhl6) {
            aDOYv(this.gCEutX.getOrderId(), true);
        } else {
            lJbmTkk();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onBackPressedCancelTransaction(String str) {
        if (this.zmu1x && !getIntent().getBooleanExtra(SDKConstants.KEY_IS_LINK_PAYMENT_FROM_JS_CHECKOUT, false)) {
            openScreenViaDeeplink(this, "paytmmp://homepage_primary");
            return;
        }
        if (getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false)) {
            Intent intent = new Intent();
            intent.putExtra(SDKConstants.RESPONSE, "");
            intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "onBackPressedCancelTransaction");
            setResult(0, intent);
        }
        if (str != null && !TextUtils.isEmpty(this.pJRO5) && this.pJRO5.equalsIgnoreCase("Shopping_cart")) {
            ybuvckV(str, true);
        } else {
            finish();
            overridePendingTransition(R.anim.anim_transparent, R.anim.anim_transparent);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onBackPressedFinish() {
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            PaytmSDK.setCheckoutCallbackListener(null);
        }
        finish();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.initForegroundRequiredLibrary();
        p497q7.Lx1jI.uYRSwDm(this);
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        System.currentTimeMillis();
        NativeSdkLoadTimeTrace.INSTANCE.nativeSdkLoadInit();
        if (getIntent() == null || !getIntent().getBooleanExtra("nativeSdkEnabled", false)) {
            setTheme(R.style.JarvisAppBaseTheme);
        } else {
            this.awwDYus = getIntent().getBooleanExtra(SDKConstants.IS_BANK_OFFER, false);
            this.vjNfR5j = getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false);
            this.jpIDt = getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_TRANSPARENT_INVOKE, false);
            this.jm5yZfKh = getIntent().getBooleanExtra("mWebInvoke", false);
            this.rezJjFJo = getIntent().getBooleanExtra("isFromScan", false);
            this.rVUZ0kT = getIntent().getStringExtra("vertical_name");
            this.bHQIPFRl = getIntent().getBooleanExtra("upi_push_native_token", false);
            this.fhuc3 = getIntent().getBooleanExtra("upi_check_balance", false);
            this.ymaVJO = getIntent().getBooleanExtra("upi_set_mpin", false);
            this.qg4zObi = getIntent().getBooleanExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_STO_CB_H5, false);
            this.zmu1x = getIntent().getBooleanExtra("isLinkPayment", false);
            this.baCZg = getIntent().getBooleanExtra("isH5PaytmPaymentBridgeFlow", false);
            setTheme(2132083414);
            if (this instanceof DeferredCheckoutPaymentActivity) {
                xpah1X();
            }
            System.currentTimeMillis();
        }
        System.currentTimeMillis();
        super.onCreate(bundle);
        if (this.hTBFqFPh) {
            return;
        }
        bglEEIR();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        String strSubstring;
        try {
            aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).osx7Pl0E(this.mEx3H);
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_FINAL_URL_KEY, this.catQJwg);
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_FINAL_URLS, map, this);
            if (this.wPmIc != null) {
                PaytmAssist.removeAssist();
            }
            Timer timer = this.eLTtT;
            if (timer != null) {
                timer.cancel();
                this.eLTtT = null;
            }
            TimerTask timerTask = this.xUx1Ru;
            if (timerTask != null) {
                timerTask.cancel();
                this.xUx1Ru = null;
            }
            HashMap map2 = new HashMap();
            if (this.catQJwg.length() > 1) {
                String str = this.catQJwg;
                strSubstring = str.substring(str.lastIndexOf("|") + 1);
            } else {
                strSubstring = "";
            }
            map2.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_LAST_URL, strSubstring);
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_LAST_URL, map2, this);
        } catch (Exception e10) {
            e10.getMessage();
        }
        NativeSDKHelper.INSTANCE.onDestroy();
        super.onDestroy();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setSearchButtonVisibility(false);
        setNotificationViewVisibility(false);
        setEditViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // easypay.listeners.WebClientListener
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        try {
            webView.loadData("<html><body>Please wait...</body></html>", SFConstants.MIME_TYPE_HTML, this.nixfT0);
            if (this.v89owQ.booleanValue()) {
                return;
            }
            this.v89owQ = Boolean.TRUE;
            CJRRechargePayment cJRRechargePayment = this.gCEutX;
            if (cJRRechargePayment == null || cJRRechargePayment.getOrderId() == null) {
                return;
            }
            ybuvckV(this.gCEutX.getOrderId(), false);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.e6J7pX = false;
        super.onResume();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onSessionExpire(CustomVolleyError customVolleyError) {
        NetworkCustomError networkCustomError;
        if (this.qg4zObi) {
            Intent intent = new Intent();
            intent.putExtra(this.b2Rm3GCi, getH5JsonString());
            setResult(0, intent);
            SDKUtility.closePGScreen(this);
            return;
        }
        if (customVolleyError != null) {
            networkCustomError = new NetworkCustomError(customVolleyError.getErrorMsg());
            networkCustomError.setUrl(customVolleyError.getUrl());
            NetworkResponse networkResponse = customVolleyError.networkResponse;
            if (networkResponse != null) {
                networkCustomError.setStatusCode(networkResponse.statusCode);
            } else {
                networkCustomError.setStatusCode(401);
            }
        } else {
            networkCustomError = new NetworkCustomError(String.valueOf(401));
            networkCustomError.setStatusCode(401);
        }
        NetworkCustomError networkCustomError2 = networkCustomError;
        eHqOrL0f("before_login");
        if (SDKUtility.isAppInvokeFlow() || DirectPaymentBL.getInstance().isLinkPaymentFlow()) {
            Activity topActivity = SDKUtility.getTopActivity();
            if (topActivity instanceof InstrumentActivity) {
                topActivity.finish();
            }
            NativeSDKHelper.INSTANCE.closePGScreen(this, "none");
        }
        net.one97.paytm.utils.UvR31Td.wtGiK9b(this, null, null, networkCustomError2, false, true);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public void onThirdPartyPaymentAppLockVerificationStarting() {
        this.hTBFqFPh = true;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onTransactionCancel(String str, String str2) {
        if (this.zmu1x && !getIntent().getBooleanExtra(SDKConstants.KEY_IS_LINK_PAYMENT_FROM_JS_CHECKOUT, false)) {
            openScreenViaDeeplink(this, "paytmmp://homepage_primary");
            return;
        }
        if (!getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false)) {
            ybuvckV(str2, true);
            Toast.makeText(this, "onTransactionCancel: " + str, 0).show();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(SDKConstants.RESPONSE, "");
        if (TextUtils.isEmpty(str)) {
            intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "onTransactionCancel");
        } else {
            intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, str);
        }
        setResult(0, intent);
        if (this.rezJjFJo) {
            DialogUtility.showDialog(this, str, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.GMtmhHQ
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.njNibPNp.gqSXcI(dialogInterface, i10);
                }
            });
        } else {
            finish();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onTransactionResponse(Bundle bundle, String str) {
        if (bundle == null) {
            if (this.b1ifR025) {
                bJbjytx9(str);
                return;
            } else {
                pkC1aPfm(bundle, str, false);
                return;
            }
        }
        this.xcLzV = true;
        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
        this.gCEutX = cJRRechargePayment;
        cJRRechargePayment.setmMID(bundle.getString(SDKConstants.MID));
        this.gCEutX.setmOrderId(bundle.getString("ORDER_ID"));
        this.gCEutX.setmPGUrlToHit(bundle.getString(SDKConstants.WEB_VIEW_URL));
        bundle.getBoolean("UPIPUSH", false);
        boolean z10 = bundle.getBoolean(SDKConstants.UPI_COLLECT, false);
        HashMap<String, String> map = (HashMap) bundle.getSerializable(SDKConstants.WEB_VIEW_PARAMS);
        this.oXeC8 = map;
        if (z10) {
            this.gCEutX.setmPGParams(map);
            b2Rm3GCi();
            this.yfybksym = true;
            f5ULtAb(true);
            return;
        }
        if (!this.zmu1x || getIntent().getBooleanExtra(SDKConstants.KEY_IS_LINK_PAYMENT_FROM_JS_CHECKOUT, false)) {
            if (this.vjNfR5j || this.bHQIPFRl) {
                pkC1aPfm(bundle, str, false);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(bundle.getString(SDKConstants.RESPONSE));
            if (jSONObject.has(SDKConstants.KEY_REDIRECTION_FAILURE) || jSONObject.has(SDKConstants.KEY_REDIRECTION_SUCCESS)) {
                Intent intent = new Intent();
                String str2 = SDKConstants.RESPONSE;
                intent.putExtra(str2, bundle.getString(str2));
                setResult(-1, intent);
                finish();
            }
        } catch (JSONException unused) {
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void openScreenViaDeeplink(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            p745yi.MY3jR.aXYSYCVY(context, "paytmmp://homepage_primary");
        } else {
            p745yi.MY3jR.aXYSYCVY(context, str);
        }
    }

    public final void ot8ywK(String str) {
        Intent intent = new Intent();
        intent.putExtra("From", "Payment");
        intent.putExtra("order_id", str);
        intent.putExtra(PaymentBankConstants.REDIRECT_TO, "manage_debit");
        intent.putExtra(p497q7.SFMiYa.EXTRA_CUST_PRODUCT, getIntent().getSerializableExtra(p497q7.SFMiYa.EXTRA_CUST_PRODUCT));
        setResult(-1, intent);
        finish();
    }

    public final synchronized void pI1P8L2(String str, boolean z10, String str2, String str3) {
        try {
            if (this.cb8NZGY) {
                b4SuACK(str2, str3);
            } else if (this.jMJwZ) {
                qxaeMne0(false, str2, str3);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void pjQhqb(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", str);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        setResult(-1, intent);
        finish();
    }

    public final synchronized void pkC1aPfm(Bundle bundle, String str, boolean z10) {
        if (isFinishing()) {
            return;
        }
        if (!this.vjNfR5j && !this.bHQIPFRl) {
            ybuvckV(str, z10);
            return;
        }
        if (!getIntent().getBooleanExtra("key_pay_and_subscribe_flow_enable", false) && (!this.jbJcSKo || bundle != null)) {
            Intent intent = new Intent();
            if (bundle != null) {
                String str2 = SDKConstants.RESPONSE;
                intent.putExtra(str2, bundle.getString(str2));
            }
            intent.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, "");
            setResult(-1, intent);
            finish();
            return;
        }
        ybuvckV(str, z10);
    }

    public void qCGxj(boolean z10, String str, PaytmSDKRequestClient paytmSDKRequestClient, ISubventionProvider iSubventionProvider, Boolean bool) {
        jMuFaJ(z10, str, paytmSDKRequestClient, iSubventionProvider, bool, null);
    }

    public final void qYChtxHu(String str, String str2, boolean z10) {
        p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(this);
        jmXmcSi.setTitle(str);
        jmXmcSi.zDWsfFRp(str2);
        jmXmcSi.setCancelable(z10);
        jmXmcSi.eLbhX59K(-3, getString(R.string.f3883ok), new RFQ3AA8(jmXmcSi));
        jmXmcSi.show();
    }

    public final boolean qi41xwp() {
        WebView webView;
        return (!this.e6J7pX || (webView = this.w8CBmK) == null || webView.getUrl() == null || this.w8CBmK.getUrl().contains(this.zqnm7T) || this.w8CBmK.getUrl().contains(this.gPR8wSDL)) ? false : true;
    }

    public final void qxaeMne0(boolean z10, String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("order_id", this.gCEutX.getOrderId());
        intent.putExtra("merchant_id", this.gCEutX.getMID());
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        intent.putExtra("retry_allowed", str);
        intent.putExtra("error_message", str2);
        setResult(-1, intent);
        finish();
    }

    public final void r3XKhbvb() {
        p332kp.Gyx10a.mK94T(getApplicationContext()).nyeBEo(new XbU7b(), this.fhDfH, 0, this.oXxpXY);
    }

    public final void rDW7xvU() {
        hmKWj3();
    }

    public final void rTaR0(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", str);
        intent.putExtra("CANCELLED", z10);
        setResult(-1, intent);
        finish();
    }

    public final void rqdlQdup(CJRRechargePayment cJRRechargePayment) {
        try {
            runOnUiThread(new Gyx10a(cJRRechargePayment, hKDYFgjB(cJRRechargePayment)));
        } catch (UnsupportedEncodingException e10) {
            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.pg_error_heading), getResources().getString(R.string.pg_encoding_exception));
            Ac.HicDZW.zDWsfFRp(e10);
            Ac.HicDZW.aXYSYCVY(6, "UnsupportedEncodingException :- ", e10.getMessage() + "\n\n Cart Response :- " + cJRRechargePayment.toString());
            e10.getMessage();
        } catch (NullPointerException e11) {
            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.pg_error_cart_heading), getResources().getString(R.string.pg_encoding_cart_exception));
            Ac.HicDZW.zDWsfFRp(e11);
            Ac.HicDZW.aXYSYCVY(6, "Cart Response :- ", cJRRechargePayment.toString());
            e11.getMessage();
        } catch (Exception e12) {
            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.error), getResources().getString(R.string.some_went_wrong));
            Ac.HicDZW.zDWsfFRp(e12);
            Ac.HicDZW.aXYSYCVY(6, "Generic Exception  :- ", e12.getMessage() + "\n\n Cart Response :- " + cJRRechargePayment.toString());
            e12.getMessage();
        }
    }

    public final boolean s6YWl() {
        return this.bHQIPFRl || this.ymaVJO || this.fhuc3;
    }

    public final void t9z87atr(String str) {
        if (str != null) {
            try {
                boolean zZDWsfFRp = net.one97.paytm.utils.PGzD6265.zDWsfFRp(str, this);
                String strKYt7w = GTMLoader.pGHyP().kYt7w();
                if (zZDWsfFRp) {
                    net.one97.paytm.gtm.LNd998w.pRC4y(str, zZDWsfFRp, this, strKYt7w, this.mMP995);
                    return;
                }
                if (ag50RLn1(strKYt7w)) {
                    net.one97.paytm.gtm.LNd998w.pRC4y(str, zZDWsfFRp, this, strKYt7w, this.mMP995);
                    return;
                }
                if (p497q7.SFMiYa.ADD_TO_PAYTM_CASH.equalsIgnoreCase(str)) {
                    net.one97.paytm.gtm.LNd998w.pRC4y("Wallet", zZDWsfFRp, this, strKYt7w, this.mMP995);
                } else {
                    if (p497q7.SFMiYa.FS_NAME_TICKETS.equalsIgnoreCase(str)) {
                        return;
                    }
                    if (p497q7.SFMiYa.FS_NAME_HOTELS.equalsIgnoreCase(str)) {
                        net.one97.paytm.gtm.LNd998w.pRC4y(p497q7.SFMiYa.FS_NAME_HOTELS, zZDWsfFRp, this, strKYt7w, this.mMP995);
                    } else {
                        net.one97.paytm.gtm.LNd998w.pRC4y("Default", zZDWsfFRp, this, strKYt7w, this.mMP995);
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public final void tfU2Um2C(Map map) {
        try {
            map.put("user_id", p497q7.LNd998w.gOqrBax(this));
            net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, this);
        } catch (Exception e10) {
            net.one97.paytm.utils.UvR31Td.rJCQt16(this.sxFvHXY, "sendCustomGAEvent", e10);
        }
    }

    public void uIJsixdt(boolean z10) {
        if (!z10) {
            try {
                Dialog dialog = this.bnJzqfq;
                if (dialog == null || !dialog.isShowing()) {
                    return;
                }
                this.bnJzqfq.dismiss();
                return;
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                    return;
                }
                return;
            }
        }
        try {
            if (this.bnJzqfq == null) {
                this.bnJzqfq = p454op.MY3jR.ivfTYNl(this);
            }
            Dialog dialog2 = this.bnJzqfq;
            if (dialog2 == null || dialog2.isShowing() || isFinishing()) {
                return;
            }
            this.bnJzqfq.show();
        } catch (Exception e11) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e11.getMessage();
            }
        }
    }

    public final void uQYm2Wum(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", str);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        intent.putExtra("From", "Payment");
        if (z10) {
            setResult(0);
        } else if (this.wfoNLtWI) {
            setResult(-1, intent);
        } else if (!TextUtils.isEmpty(this.iQdQxA)) {
            net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, "paytmmp://paytm-postpaid?postpaidh5url=" + this.iQdQxA + str, null);
        }
        finish();
    }

    public final void uwVTjyq(String str, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("order_id", str);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        setResult(-1, intent);
        finish();
    }

    public final void veWbWp(String str) {
        String stringExtra = getIntent().getStringExtra("orderid");
        UiLoggerEvent uiLoggerEvent = UiLoggerEvent.INSTANCE;
        uiLoggerEvent.initializeLogger(this, stringExtra, this.egPsQi);
        uiLoggerEvent.setCustSDKVersion(this.h8vFiYqL);
        uiLoggerEvent.setSdkFlow(SDKConstants.CUI_EVENT_CATEGORY);
        uiLoggerEvent.setEventAction(str);
        uiLoggerEvent.sendLog(null);
    }

    public final boolean vpxfL5(String str) {
        for (String str2 : this.a3NdtE) {
            if (str.endsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void vxViW(String str, boolean z10, String str2, String str3) {
        try {
            if (this.cb8NZGY) {
                b4SuACK(str2, str3);
            } else if (this.jMJwZ) {
                qxaeMne0(false, str2, str3);
            } else if (this.xcLzV) {
                this.xcLzV = false;
                bnJzqfq(true, str3, null, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void vxfwH(String str) {
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, "paytmmp://citybus?url=" + net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.eszJ2B0a() + str, null);
        finish();
    }

    public final boolean waq9tYt() {
        WebView webView;
        if (!this.e6J7pX || (webView = this.w8CBmK) == null || webView.getUrl() == null) {
            return false;
        }
        return this.w8CBmK.getUrl().contains("paytm.in/theia/payment/request");
    }

    public void xDJjduz(Context context) {
        try {
            File cacheDir = context.getCacheDir();
            if (cacheDir == null || !cacheDir.isDirectory()) {
                return;
            }
            bbm3Ae8Q(cacheDir);
        } catch (Exception unused) {
        }
    }

    public final synchronized void xUx1Ru(String str, String str2) throws Throwable {
        Throwable th2;
        try {
            try {
                if (!qi41xwp() && !waq9tYt()) {
                    String strNCkWf = GTMLoader.pGHyP().nCkWf();
                    if (TextUtils.isEmpty(strNCkWf)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        try {
                            jSONObject.put("MID", str2);
                            jSONObject.put("ORDER_ID", str);
                            jSONObject.put("USER_TOKEN", p497q7.LNd998w.d3penA(this));
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    } catch (Exception e10) {
                        if (p497q7.Lx1jI.jAM6dcNA) {
                            e10.getMessage();
                        }
                    }
                    p601tl.LNd998w.aXYSYCVY(this, strNCkWf, this, null, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRRechargePayment(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void xpUQKT(String str, boolean z10) {
        Intent intentAXYSYCVY = net.one97.paytm.deeplink.XR9Xco.aXYSYCVY(this);
        intentAXYSYCVY.putExtra("order_id", str);
        intentAXYSYCVY.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        intentAXYSYCVY.putExtra("From", "Payment");
        startActivity(intentAXYSYCVY);
        finish();
    }

    public final void xpah1X() {
        if (getIntent() == null || isFinishing()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
        map.put("event_category", "payment_gateway");
        map.put("vertical_name", this.rVUZ0kT);
        map.put("event_action", SDKConstants.GA_H5_DEFERRED_REQUEST);
        map.put("event_label6", this.egPsQi);
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME);
        tfU2Um2C(map);
    }

    public final boolean ydWkWRd(String str) {
        return str.endsWith(SFConstants.ADS_TYPE_JS);
    }

    public final void yhHcx(String str, boolean z10) {
        hideKeyboard();
        Intent intent = new Intent();
        intent.putExtra(p497q7.SFMiYa.KEY_ORDER_ID_TO_TRACK, str);
        setResult(-1, intent);
        finish();
    }

    public String yuVF0a(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "WIFI";
                }
                if (activeNetworkInfo.getType() == 0) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return "2G";
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return "3G";
                        case 13:
                            return "4G";
                        default:
                            return null;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void yx4qN1St(boolean z10, String str, PaytmSDKRequestClient paytmSDKRequestClient) {
        bnJzqfq(z10, str, paytmSDKRequestClient, null);
    }

    public final void zDOLcbc(boolean z10) {
        int i10 = z10 ? 0 : 8;
        RelativeLayout relativeLayout = this.cHqesYC;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(i10);
        }
        if (this.y2LsG != null) {
            if (TextUtils.isEmpty(this.pJRO5) || !this.pJRO5.equalsIgnoreCase("gold") || this.t6vEnjR) {
                this.y2LsG.setVisibility(i10);
            } else {
                this.y2LsG.setVisibility(8);
            }
        }
        ShimmerFrameLayout shimmerFrameLayout = this.aDAs2Wj;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setVisibility(i10);
        }
        if (!z10) {
            this.dJso1 = false;
            ShimmerFrameLayout shimmerFrameLayout2 = this.aDAs2Wj;
            if (shimmerFrameLayout2 != null) {
                shimmerFrameLayout2.mTWLV();
                return;
            }
            return;
        }
        if (this.dJso1) {
            return;
        }
        String strNixfT0 = nixfT0();
        if (this.verQq != null) {
            if (TextUtils.isEmpty(strNixfT0)) {
                this.verQq.setVisibility(8);
            } else {
                this.verQq.setText(getString(R.string.rupee, strNixfT0));
            }
        }
        ShimmerFrameLayout shimmerFrameLayout3 = this.aDAs2Wj;
        if (shimmerFrameLayout3 != null) {
            shimmerFrameLayout3.yxejkub();
        }
    }

    public void zLvhw() {
        yx4qN1St(false, "", null);
    }

    public final boolean zYX19F2d() {
        return GTMLoader.pGHyP().kHUok5hr("isAssistOnRedirection", "").equals("enable");
    }

    public Intent zqnm7T() {
        Intent intentYxejkub = net.one97.paytm.utils.Wl27nX2.yxejkub(getApplicationContext());
        if (722046 >= GTMLoader.pGHyP().eTQUrp().intValue()) {
            return intentYxejkub;
        }
        Intent intent = new Intent(getApplicationContext(), (Class<?>) AJROrderSummaryActivity.class);
        intent.putExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_BUS_TICKET, true);
        return intent;
    }

    public final void bglEEIR() {
        if (this.zLvhw) {
            return;
        }
        this.zLvhw = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (getIntent() != null && getIntent().getBooleanExtra("nativeSdkEnabled", false)) {
            zLvhw();
        }
        this.yx4qN1St = new net.one97.paytm.widget.ItX6BnZf(getApplicationContext());
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content_frame);
        this.dNE3s = frameLayout;
        try {
            frameLayout.addView(getLayoutInflater().inflate(R.layout.recharge_payment_view, (ViewGroup) null));
        } catch (Exception e10) {
            net.one97.paytm.utils.UvR31Td.rJCQt16(this.sxFvHXY, "onCreate", e10);
        }
        initViews();
        if (getIntent() != null && !getIntent().getBooleanExtra("nativeSdkEnabled", false) && !getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_OFFLINE_PG, false) && !getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_AUTO_ADD_MONEY, false) && !getIntent().getBooleanExtra("uam_add_money", false)) {
            nXpFZpm();
            this.dNE3s.post(new Bv3FS());
        }
        if (getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_OFFLINE_PG, false) || getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_AUTO_ADD_MONEY, false) || getIntent().getBooleanExtra("uam_add_money", false)) {
            zDOLcbc(false);
            zYSqZs0r();
        }
        this.pJRO5 = getIntent().getStringExtra("From");
        this.zHXKq7 = getIntent().getBooleanExtra("is_from_app_evoke", false);
        if (getIntent().hasExtra(p497q7.SFMiYa.TYPE_GOLD_IS_BUY_FLOW)) {
            this.t6vEnjR = getIntent().getBooleanExtra(p497q7.SFMiYa.TYPE_GOLD_IS_BUY_FLOW, false);
        }
        if (getIntent().hasExtra("vertical_id")) {
            this.mMP995 = getIntent().getStringExtra("vertical_id");
        }
        String str = this.pJRO5;
        this.cVvgdo = str != null && str.equals(p497q7.SFMiYa.FS_NAME_HOTELS);
        String str2 = this.pJRO5;
        this.pnM8H = str2 != null && str2.equals(p497q7.SFMiYa.FS_NAME_BUS_TICKETS);
        String str3 = this.pJRO5;
        if (str3 != null && str3.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TOURIST_BUS_PASS)) {
            this.rmtav5sj = true;
        }
        String str4 = this.pJRO5;
        if (str4 != null && str4.equalsIgnoreCase("h5_onus_flow")) {
            this.jbJcSKo = true;
        }
        this.fuOP47Cb = (CJRParcelTrackingInfo) getIntent().getParcelableExtra("tracking_info");
        this.rpQQ1bZ = getIntent().getStringExtra(p497q7.SFMiYa.GTM_TRACKING_INFO_STRING);
        if (getIntent().hasExtra(p497q7.SFMiYa.REPLACEMENT_PARENT_ORDER)) {
            this.v5dmPkk = getIntent().getStringExtra(p497q7.SFMiYa.REPLACEMENT_PARENT_ORDER);
        }
        this.i1TWm = getIntent().getBooleanExtra(p497q7.SFMiYa.ADD_MONEY_EXTRA_PARAMETER, false);
        if (getIntent() != null && getIntent().hasExtra(p497q7.SFMiYa.PARAM_TAB_NAME)) {
            this.pWVfDNv = getIntent().getStringExtra(p497q7.SFMiYa.PARAM_TAB_NAME);
        }
        if (getIntent() != null && getIntent().hasExtra("origin")) {
            this.f6F84m = getIntent().getStringExtra("origin");
        }
        if (getIntent() != null && getIntent().hasExtra("product_id")) {
            this.gTWZq6s = getIntent().getStringExtra("product_id");
        }
        if (getIntent() != null && getIntent().hasExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE)) {
            this.vjNfR5j = getIntent().getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false);
        }
        if (getIntent() != null && getIntent().hasExtra(p497q7.SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE)) {
            this.eYV4OT = getIntent().getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, false);
        }
        if (getIntent() != null && getIntent().hasExtra(p497q7.SFMiYa.KEY_IS_INTERCEPT_SUMMARY_URL)) {
            this.ii763sXT = getIntent().getBooleanExtra(p497q7.SFMiYa.KEY_IS_INTERCEPT_SUMMARY_URL, false);
            if (getApplicationContext() != null) {
                this.ujRx4Hw0 = GTMLoader.pGHyP().vY04b();
            }
        }
        t9z87atr(this.pJRO5);
        String stringExtra = getIntent().getStringExtra(CJRWalletConstants.KEY_ADD_MONEY_TITLE);
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = getResources().getString(R.string.payment);
        }
        setTitle(stringExtra);
        qfNLGfG(true);
        if (getIntent() == null || !getIntent().getBooleanExtra("nativeSdkEnabled", false)) {
            utI2b6(false);
        } else {
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.parentLayout);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        }
        nXpFZpm();
        if (p480pl.MY3jR.eLbhX59K().equals(Boolean.valueOf(p497q7.Lx1jI.jAM6dcNA))) {
            rDW7xvU();
        }
        if ("Shopping_cart".equalsIgnoreCase(this.pJRO5)) {
            net.one97.paytm.gtm.LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_KEY_SCREEN_PAYMENT, "marketplace", this);
            net.one97.paytm.gtm.LNd998w.xAepMXB(Ac.RFQ3AA8.GTM_EVENT_SCREEN_LOADED_MARKETPLACE_PAYMENT, Ac.RFQ3AA8.GTM_KEY_SCREEN_PAYMENT, this);
        }
        if (getIntent() != null) {
            this.fUgw8K = getIntent().getBooleanExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_SEND_MONEY_INSUFFICIENT_BALANCE_ERROR, false);
            if (getIntent().hasExtra("IS_FROM_NEW_SCREEN")) {
                this.p6iT88D = getIntent().getBooleanExtra("IS_FROM_NEW_SCREEN", false);
            } else {
                this.p6iT88D = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FLIGHT_TICKET)) {
                this.vdTItb1 = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FLIGHT_TICKET, false);
            } else {
                this.vdTItb1 = false;
            }
            if (getIntent().hasExtra("IS_FROM_EVENT")) {
                this.qOG2riO = getIntent().getBooleanExtra("IS_FROM_EVENT", false);
            } else {
                this.qOG2riO = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_OFFLINE_PG)) {
                this.pShAnnp = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_OFFLINE_PG, false);
            } else {
                this.pShAnnp = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_TRAIN_TICKET)) {
                this.b1ifR025 = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_TRAIN_TICKET, false);
            } else {
                this.b1ifR025 = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.FROM_TRAIN_MODULE)) {
                this.iSYsk6K = getIntent().getBooleanExtra(p497q7.SFMiYa.FROM_TRAIN_MODULE, false);
            } else {
                this.iSYsk6K = false;
            }
            if (getIntent().hasExtra("transaction_id")) {
                this.vuQglJb = (String) getIntent().getSerializableExtra("transaction_id");
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_MOVIE_TICKET)) {
                this.jLPNJQ = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_MOVIE_TICKET, false);
            } else {
                this.jLPNJQ = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_RECHARGE)) {
                this.mC2esWGU = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_RECHARGE, false);
            } else {
                this.mC2esWGU = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_BUS_TICKET)) {
                this.x1WJE9FH = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_BUS_TICKET, false);
            } else {
                this.x1WJE9FH = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.EXTRA_CITY_BUS_ADD_MONEY)) {
                this.idA9qq = getIntent().getBooleanExtra(p497q7.SFMiYa.EXTRA_CITY_BUS_ADD_MONEY, false);
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_BANK_PDC)) {
                this.d2pAT = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_BANK_PDC, false);
            } else {
                this.d2pAT = false;
            }
            if (getIntent().hasExtra("uam_add_money")) {
                this.cb8NZGY = getIntent().getBooleanExtra("uam_add_money", false);
            } else {
                this.cb8NZGY = false;
            }
            if (getIntent().hasExtra("add_money_to_gv")) {
                this.kZTVc = getIntent().getBooleanExtra("add_money_to_gv", false);
            } else {
                this.kZTVc = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_AUTO_ADD_MONEY)) {
                this.jMJwZ = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_AUTO_ADD_MONEY, false);
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FASTAG_BUY)) {
                this.lF33E = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FASTAG_BUY, false);
            } else {
                this.lF33E = false;
            }
            if (getIntent().hasExtra(gVZkz.HsevngANh)) {
                this.nQhc4EwB = getIntent().getBooleanExtra(gVZkz.HsevngANh, false);
            } else {
                this.nQhc4EwB = false;
            }
            if (getIntent().hasExtra("IS_FROM_DEALS")) {
                this.gYrer6 = getIntent().getBooleanExtra("IS_FROM_DEALS", false);
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.FROM_INSURANCE_SCREEN)) {
                this.dxmdhl6 = getIntent().getBooleanExtra(p497q7.SFMiYa.FROM_INSURANCE_SCREEN, false);
            } else {
                this.dxmdhl6 = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.FROM_FOREX_MODULE)) {
                this.uvpAZ = getIntent().getBooleanExtra(p497q7.SFMiYa.FROM_FOREX_MODULE, false);
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.IS_PRIME_REQUEST)) {
                this.v8p4FNN = getIntent().getBooleanExtra(p497q7.SFMiYa.IS_PRIME_REQUEST, false);
            } else {
                this.v8p4FNN = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_P2B_VIA_CC)) {
                this.s7zrvy2V = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_P2B_VIA_CC, false);
            } else {
                this.s7zrvy2V = false;
            }
            if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_EDUFORM)) {
                this.lCjgB6Qn = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_EDUFORM, false);
            } else {
                this.lCjgB6Qn = false;
            }
            if (getIntent().hasExtra("intent_extra_is_from_kyc")) {
                this.l9JoL = getIntent().getBooleanExtra("intent_extra_is_from_kyc", false);
            } else {
                this.l9JoL = false;
            }
            if (getIntent().hasExtra("intent_extra_is_from_edu_predictor")) {
                this.fl0uGCpi = getIntent().getBooleanExtra("intent_extra_is_from_edu_predictor", false);
            } else {
                this.fl0uGCpi = false;
            }
            this.cVesuPTl = getIntent().getBooleanExtra("intent_extra_is_from_edu_merchant", false);
            if (getIntent().hasExtra("intent_extra_edu_redirect_url")) {
                this.jHUNSAOY = getIntent().getStringExtra("intent_extra_edu_redirect_url");
            }
            if (getIntent().hasExtra("intent_extra_edu_callback")) {
                this.dq5uT66 = getIntent().getBooleanExtra("intent_extra_edu_callback", false);
            }
            if (getIntent().hasExtra(PaymentBankConstants.REDIRECT_TO)) {
                this.iQdQxA = getIntent().getStringExtra(PaymentBankConstants.REDIRECT_TO);
            }
            this.wfoNLtWI = getIntent().getBooleanExtra("callback", false);
            if (getIntent().hasExtra("is_rewards_pay")) {
                this.sKXAQ1t = getIntent().getBooleanExtra("is_rewards_pay", false);
            }
        }
        p497q7.LNd998w.rCZ0V("PG_TR", "PG Loaded");
        this.aYNvW = (Map) getIntent().getSerializableExtra(p497q7.SFMiYa.RECHARGE_GA_DATA_FOR_SUMMARY);
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).eLbhX59K(this.mEx3H, new IntentFilter(p497q7.SFMiYa.EXTRA_ACTION_UPI_SELF_ORDER));
        if (s6YWl()) {
            ilErYR();
        }
        if (getIntent() != null && getIntent().getBooleanExtra("nativeSdkEnabled", false)) {
            yCg4C59z();
        }
        if (getIntent() == null || !getIntent().getBooleanExtra("nativeSdkEnabled", false)) {
            f5ULtAb(false);
        } else {
            qLTwSRg();
            zDOLcbc(false);
        }
        NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent("Time taken for ajrrecharge oncreate", System.currentTimeMillis() - jCurrentTimeMillis);
        System.currentTimeMillis();
        cAStK();
    }

    public final void i73tA(String str) {
        hideKeyboard();
        Intent intent = new Intent();
        if (getIntent() != null) {
            intent.putExtra("intent_extra_wallet_order_id", str);
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_EMAIL, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_EMAIL));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PHONE_NUMBER, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PHONE_NUMBER));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PAYEE_SSO_ID, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PAYEE_SSO_ID));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_SEND_MONEY_AMOUNT, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_SEND_MONEY_AMOUNT));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_COMMENT, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_COMMENT));
            Intent intent2 = getIntent();
            String str2 = COsHXoE.vMVNfSwBmeJ;
            intent.putExtra(str2, intent2.getStringExtra(str2));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_TO_VERIFY, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_TO_VERIFY));
            intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_LIMIT_APPLICABLE, getIntent().getStringExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_LIMIT_APPLICABLE));
            intent.putExtra("intent_extra_wallet_is_payment_cancelled", true);
            intent.putExtra("intent_extra_wallet_paytm_assist_gtmevents", this.fNlKEW8);
            intent.putExtra("is_bank_add_money", getIntent().getBooleanExtra("is_bank_add_money", false));
            intent.putExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, getIntent().getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false));
            WebView webView = this.w8CBmK;
            if (webView != null && webView.getUrl() != null) {
                if (!this.w8CBmK.getUrl().contains(this.zqnm7T) && !this.w8CBmK.getUrl().contains(this.gPR8wSDL)) {
                    intent.putExtra("pg_screen", "2");
                } else {
                    intent.putExtra("pg_screen", "1");
                }
            }
        }
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class AXWzg4r extends EasypayWebViewClient {
        private final String TAG;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Runnable {
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public AAnYcst(String str, String str2) {
                this.njNibPNp = str;
                this.vo5p9AUA = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AJRRechargePaymentActivity.this.w8CBmK.stopLoading();
                    AJRRechargePaymentActivity.this.vxViW("", false, this.njNibPNp, this.vo5p9AUA);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w implements ValueCallback {
            public LNd998w() {
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
                if ("true".equalsIgnoreCase(str)) {
                    AJRRechargePaymentActivity.this.r3XKhbvb();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AJRRechargePaymentActivity.this.yCg4C59z();
                AJRRechargePaymentActivity.this.zDOLcbc(false);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements Runnable {
            public RFQ3AA8() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AJRRechargePaymentActivity.this.zYSqZs0r();
                } catch (Exception unused) {
                }
            }
        }

        public AXWzg4r(Activity activity) {
            super(activity);
            this.TAG = getClass().getSimpleName();
        }

        @Override // easypay.manager.EasypayWebViewClient, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            AJRRechargePaymentActivity.this.yhZm6 = System.currentTimeMillis();
            AJRRechargePaymentActivity.this.yhZm6 -= AJRRechargePaymentActivity.this.zQo6G;
            AJRRechargePaymentActivity.this.tGEOvI2 = p497q7.Lx1jI.u4hrVG5i(System.currentTimeMillis());
            AJRRechargePaymentActivity.this.lgDOB(str);
            try {
                if (AJRRechargePaymentActivity.this.isFinishing()) {
                    return;
                }
                AJRRechargePaymentActivity.this.yCg4C59z();
                AJRRechargePaymentActivity.this.zDOLcbc(false);
                AJRRechargePaymentActivity.this.uIJsixdt(false);
                webView.loadUrl("javascript:try{window.HtmlViewer.showHTML('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>');}catch(err){}");
                AJRRechargePaymentActivity.this.w8CBmK.loadUrl(AJRRechargePaymentActivity.this.loUCr);
                C6.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.utils.CPitRVD.eszJ2B0a(AJRRechargePaymentActivity.this.getApplicationContext());
                boolean zEImdmIyv = Zj.GU39Hcg.mTWLV().rtsRj().eImdmIyv(AJRRechargePaymentActivity.this.getApplicationContext());
                boolean zQLLw0g = aAnYcstEszJ2B0a.qLLw0g(AddMoneyConstants.PREF_KEY_IS_SAME_DEVICE, false, false);
                if (GTMLoader.pGHyP().mam7B() && zEImdmIyv && zQLLw0g) {
                    webView.evaluateJavascript("(function() { try{ return checkSelfPushFlag(); } catch(err){ return false;} } )();", new LNd998w());
                }
                if ((AJRRechargePaymentActivity.this.pShAnnp || AJRRechargePaymentActivity.this.vjNfR5j) && str != null && str.toLowerCase().contains(p497q7.SFMiYa.OFFLIEN_PG_CALL_BACK)) {
                    webView.loadUrl("javascript:try{window.HTMLOUT.processResponse(document.getElementById('response').value);}catch(err){}");
                }
            } catch (Exception unused) {
            }
            super.onPageFinished(webView, str);
        }

        @Override // easypay.manager.EasypayWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            AJRRechargePaymentActivity.this.zQo6G = System.currentTimeMillis();
            AJRRechargePaymentActivity.this.zECWbFJ = p497q7.Lx1jI.u4hrVG5i(System.currentTimeMillis());
            try {
                if (AJRRechargePaymentActivity.this.isFinishing()) {
                    return;
                }
                AJRRechargePaymentActivity.this.z8FYmQ = str;
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(AJRRechargePaymentActivity.this.gCEutX.getPGUrlToHit()) || !str.contains(AJRRechargePaymentActivity.this.gCEutX.getPGUrlToHit())) {
                    AJRRechargePaymentActivity.this.uIJsixdt(true);
                } else {
                    AJRRechargePaymentActivity.this.zQo6G = System.currentTimeMillis();
                    if (AJRRechargePaymentActivity.this.yfybksym || AJRRechargePaymentActivity.this.pShAnnp || AJRRechargePaymentActivity.this.jMJwZ || AJRRechargePaymentActivity.this.cb8NZGY) {
                        AJRRechargePaymentActivity.this.zYSqZs0r();
                        AJRRechargePaymentActivity.this.zDOLcbc(false);
                    } else {
                        AJRRechargePaymentActivity.this.yCg4C59z();
                        AJRRechargePaymentActivity.this.zDOLcbc(true);
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                AJRRechargePaymentActivity aJRRechargePaymentActivity = AJRRechargePaymentActivity.this;
                sb2.append(aJRRechargePaymentActivity.catQJwg);
                sb2.append(AJRRechargePaymentActivity.this.catQJwg.length() > 0 ? "|" : "");
                sb2.append(str);
                aJRRechargePaymentActivity.catQJwg = sb2.toString();
                p497q7.LNd998w.rCZ0V(RkpDetection.RKP_TAG, str);
                if (str == null || !str.toLowerCase().contains("http://trans-")) {
                    if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(p497q7.SFMiYa.PG_CALL_BACK_RISK)) {
                        Uri uri = Uri.parse(str);
                        String queryParameter = uri.getQueryParameter(AJRRechargePaymentActivity.this.kNsovV);
                        String queryParameter2 = uri.getQueryParameter(AJRRechargePaymentActivity.this.aIDER);
                        if (!TextUtils.isEmpty(queryParameter)) {
                            AJRRechargePaymentActivity.this.pI1P8L2("", false, queryParameter, queryParameter2);
                        }
                    }
                } else if (AJRRechargePaymentActivity.this.iSYsk6K) {
                    AJRRechargePaymentActivity.this.bJbjytx9("");
                } else if (str.equalsIgnoreCase(p497q7.SFMiYa.PG_CALL_BACK_NULL) || str.equalsIgnoreCase(p497q7.SFMiYa.PG_CALL_BACK_ZERO)) {
                    AJRRechargePaymentActivity aJRRechargePaymentActivity2 = AJRRechargePaymentActivity.this;
                    Boolean bool = Boolean.TRUE;
                    aJRRechargePaymentActivity2.cYUiV = bool;
                    if (!AJRRechargePaymentActivity.this.v89owQ.booleanValue()) {
                        AJRRechargePaymentActivity.this.v89owQ = bool;
                        AJRRechargePaymentActivity.this.launchOrderList();
                    }
                } else {
                    String strReplace = str.substring((str.indexOf("http://trans-") > -1 ? str.indexOf("http://trans-") : 0) + 13).replace("/", "");
                    AJRRechargePaymentActivity aJRRechargePaymentActivity3 = AJRRechargePaymentActivity.this;
                    Boolean bool2 = Boolean.TRUE;
                    aJRRechargePaymentActivity3.cYUiV = bool2;
                    if (!AJRRechargePaymentActivity.this.v89owQ.booleanValue()) {
                        AJRRechargePaymentActivity.this.v89owQ = bool2;
                        AJRRechargePaymentActivity.this.ybuvckV(strReplace, false);
                    }
                }
                super.onPageStarted(webView, str, bitmap);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        @Override // easypay.manager.EasypayWebViewClient, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            super.shouldInterceptRequest(webView, str);
            String strWzitIAJ8 = GTMLoader.pGHyP().wzitIAJ8();
            if (!TextUtils.isEmpty(strWzitIAJ8) && str.equalsIgnoreCase(strWzitIAJ8)) {
                AJRRechargePaymentActivity.this.runOnUiThread(new MY3jR());
            }
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(p497q7.SFMiYa.PG_CALL_BACK_RISK)) {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter(AJRRechargePaymentActivity.this.kNsovV);
                String queryParameter2 = uri.getQueryParameter(AJRRechargePaymentActivity.this.aIDER);
                if (TextUtils.isEmpty(queryParameter) || !Boolean.valueOf(queryParameter).booleanValue()) {
                    AJRRechargePaymentActivity.this.runOnUiThread(new RFQ3AA8());
                } else {
                    AJRRechargePaymentActivity.this.runOnUiThread(new AAnYcst(queryParameter, queryParameter2));
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // easypay.manager.EasypayWebViewClient, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            super.shouldOverrideUrlLoading(webView, str);
            try {
                if (AJRRechargePaymentActivity.this.hYBrF(str)) {
                    return false;
                }
                AJRRechargePaymentActivity.this.w8CBmK.loadUrl(AJRRechargePaymentActivity.this.loUCr);
                if (AJRRechargePaymentActivity.this.isFinishing() || AJRRechargePaymentActivity.this.cYUiV.booleanValue()) {
                    return true;
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            return false;
        }

        @Override // easypay.manager.EasypayWebViewClient, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            super.shouldOverrideUrlLoading(webView, webResourceRequest);
            try {
                if (AJRRechargePaymentActivity.this.hYBrF(webResourceRequest.getUrl().toString())) {
                    return false;
                }
                AJRRechargePaymentActivity.this.w8CBmK.loadUrl(AJRRechargePaymentActivity.this.loUCr);
                if (AJRRechargePaymentActivity.this.isFinishing() || AJRRechargePaymentActivity.this.cYUiV.booleanValue()) {
                    return true;
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            super.shouldInterceptRequest(webView, webResourceRequest);
            Uri url = webResourceRequest.getUrl();
            String strAIDER = AJRRechargePaymentActivity.this.aIDER(url);
            if (url.getPath() != null) {
                try {
                    if (AJRRechargePaymentActivity.this.vpxfL5(strAIDER)) {
                        try {
                            if (AJRRechargePaymentActivity.this.yx4qN1St.eLbhX59K(strAIDER) == null) {
                                AJRRechargePaymentActivity.this.yx4qN1St.zDWsfFRp(strAIDER, AJRRechargePaymentActivity.this.gPR8wSDL(BitmapFactory.decodeStream(FirebasePerfUrlConnection.openStream(new URL(strAIDER)))), "image");
                                super.shouldInterceptRequest(webView, webResourceRequest);
                            } else {
                                return new WebResourceResponse("image/jpeg", AJRRechargePaymentActivity.this.nixfT0, new ByteArrayInputStream(AJRRechargePaymentActivity.this.yx4qN1St.eLbhX59K(strAIDER).data));
                            }
                        } catch (Exception e10) {
                            e10.getMessage();
                            return new WebResourceResponse("image/jpeg", AJRRechargePaymentActivity.this.nixfT0, new ByteArrayInputStream(AJRRechargePaymentActivity.this.gPR8wSDL(BitmapFactory.decodeStream(FirebasePerfUrlConnection.openStream(new URL(strAIDER))))));
                        }
                    } else if (AJRRechargePaymentActivity.this.ydWkWRd(strAIDER)) {
                        AJRRechargePaymentActivity.this.kizXFy++;
                        try {
                            if (AJRRechargePaymentActivity.this.yx4qN1St.eLbhX59K(strAIDER) == null) {
                                AJRRechargePaymentActivity.this.yx4qN1St.zDWsfFRp(strAIDER, an89d.Bv3FS.aXYSYCVY(FirebasePerfUrlConnection.openStream(new URL(strAIDER))), SFConstants.ADS_TYPE_JS);
                                super.shouldInterceptRequest(webView, webResourceRequest);
                            } else {
                                return new WebResourceResponse("text/javascript", AJRRechargePaymentActivity.this.nixfT0, new ByteArrayInputStream(AJRRechargePaymentActivity.this.yx4qN1St.eLbhX59K(strAIDER).data));
                            }
                        } catch (Exception e11) {
                            e11.getMessage();
                            InputStream inputStreamOpenStream = FirebasePerfUrlConnection.openStream(new URL(strAIDER));
                            new ByteArrayInputStream(an89d.Bv3FS.aXYSYCVY(inputStreamOpenStream));
                            new WebResourceResponse("text/javascript", AJRRechargePaymentActivity.this.nixfT0, inputStreamOpenStream);
                        }
                    } else {
                        super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                } catch (FileNotFoundException e12) {
                    e12.getMessage();
                } catch (MalformedURLException e13) {
                    e13.getMessage();
                } catch (IOException e14) {
                    e14.getMessage();
                } catch (Exception e15) {
                    e15.getMessage();
                }
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class NUIvmoc implements ValueCallback {
        public NUIvmoc() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class XbU7b implements p270ip.MY3jR.InterfaceC1457MY3jR {
        public XbU7b() {
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            p780zo.AAnYcst aAnYcst;
            ArrayList<net.one97.paytm.pluginupi.common.model.transaction.QChIE25g> pendingRequests;
            if (AJRRechargePaymentActivity.this.isFinishing()) {
                return;
            }
            try {
                if (AJRRechargePaymentActivity.this.ekiPo != null && AJRRechargePaymentActivity.this.ekiPo.isShowing()) {
                    AJRRechargePaymentActivity.this.ekiPo.dismiss();
                }
            } catch (Exception unused) {
            }
            if (!(sFMiYa instanceof p780zo.AAnYcst) || (aAnYcst = (p780zo.AAnYcst) sFMiYa) == null || (pendingRequests = aAnYcst.getPendingRequests()) == null || pendingRequests.size() <= 0) {
                return;
            }
            AJRRechargePaymentActivity.this.ofGNXQ6U(pendingRequests);
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }

    public void cAStK() {
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
    }
}
