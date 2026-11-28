package com.aa;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.ZKBAd;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import com.aa.beans.EventResponse;
import com.aa.common.Event;
import com.aa.cryptography.viewmodel.CryptographyViewModel;
import com.aa.perfiossdk.PerfiosUtil;
import com.aa.webview.AnumatiWebViewClient;
import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.security.Provider;
import java.security.Security;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.SdkException;
import net.one97.storefront.utils.GAUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0015J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/aa/AnumatiStartActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", RkpDetection.RKP_TAG, "", "cryptographyViewModel", "Lcom/aa/cryptography/viewmodel/CryptographyViewModel;", "getCryptographyViewModel", "()Lcom/aa/cryptography/viewmodel/CryptographyViewModel;", "cryptographyViewModel$delegate", "Lkotlin/Lazy;", "deepLinkStatus", "listener", "Lcom/aa/AnumatiCallback;", "mActivity", "Landroid/app/Activity;", "mCallbackUrl", "mEnv", "mFlowCompleted", "", "Ljava/lang/Boolean;", "mPhoneNumber", "mTransactionId", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "openDeepLink", "setObserver", "setupBouncyCastle", "showAppExitDialog", "AnumatiBridge", "Companion", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@AndroidEntryPoint
public final class AnumatiStartActivity extends Hilt_AnumatiStartActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MY_PERMISSION_REQUEST_CODE = 123;
    public static final String RESULT_INTENT = "resultIntent";
    public static final String _ON_AUTHENTICATION = "_on_authentication";
    public static final String _ON_COMPLETE = "_on_complete";
    public static final String _ON_CONSENT = "_on_consent";
    public static final String _ON_DISCOVERY = "_on_discovery";
    public static final String _ON_LINKING = "_on_linking";
    public static final String _ON_TIMEOUT = "_on_timeout";
    private static WebView myWebView;
    private static final HashMap<String, Integer> resultCodeHM;

    /* JADX INFO: renamed from: cryptographyViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cryptographyViewModel;
    private AnumatiCallback listener;
    private Activity mActivity;
    private String TAG = "AnumatiStartActivity";
    private String mPhoneNumber = "";
    private String mCallbackUrl = "";
    private String mTransactionId = "";
    private Boolean mFlowCompleted = Boolean.FALSE;
    private String deepLinkStatus = "FLOW_CANCELLED";
    private String mEnv = "UAT";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/aa/AnumatiStartActivity$Companion;", "", "()V", "MY_PERMISSION_REQUEST_CODE", "", "RESULT_INTENT", "", "_ON_AUTHENTICATION", "_ON_COMPLETE", "_ON_CONSENT", "_ON_DISCOVERY", "_ON_LINKING", "_ON_TIMEOUT", "myWebView", "Landroid/webkit/WebView;", "getMyWebView$annotations", "getMyWebView", "()Landroid/webkit/WebView;", "setMyWebView", "(Landroid/webkit/WebView;)V", "resultCodeHM", "Ljava/util/HashMap;", "getResultCodeHM", "()Ljava/util/HashMap;", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WebView getMyWebView() {
            return AnumatiStartActivity.myWebView;
        }

        public final HashMap<String, Integer> getResultCodeHM() {
            return AnumatiStartActivity.resultCodeHM;
        }

        public final void setMyWebView(WebView webView) {
            AnumatiStartActivity.myWebView = webView;
        }

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getMyWebView$annotations() {
        }
    }

    /* JADX INFO: renamed from: com.aa.AnumatiStartActivity$setObserver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000122\u0010\u0002\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004 \u0006*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/aa/common/Event;", "Landroid/util/Pair;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C24131 extends Lambda implements Function1<Event<Pair<String, String>>, Unit> {
        public static final C24131 INSTANCE = new C24131();

        public C24131() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Event<Pair<String, String>> event) {
            invoke2(event);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Event<Pair<String, String>> event) {
            Pair<String, String> contentIfNotHandled = event.getContentIfNotHandled();
            WebView myWebView = AnumatiStartActivity.INSTANCE.getMyWebView();
            if (myWebView != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("localStorage.setItem('");
                sb2.append(contentIfNotHandled != null ? (String) contentIfNotHandled.first : null);
                sb2.append("', '");
                sb2.append(contentIfNotHandled != null ? (String) contentIfNotHandled.second : null);
                sb2.append("');");
                myWebView.evaluateJavascript(sb2.toString(), new ValueCallback() { // from class: com.aa.XbU7b
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        AnumatiStartActivity.C24131.invoke$lambda$0((String) obj);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(String str) {
        }
    }

    /* JADX INFO: renamed from: com.aa.AnumatiStartActivity$setObserver$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/aa/common/Event;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C24142 extends Lambda implements Function1<Event<Double>, Unit> {
        public static final C24142 INSTANCE = new C24142();

        public C24142() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Event<Double> event) {
            invoke2(event);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Event<Double> event) {
            WebView myWebView = AnumatiStartActivity.INSTANCE.getMyWebView();
            if (myWebView != null) {
                myWebView.evaluateJavascript("localStorage.setItem('balance','" + event.getContentIfNotHandled() + "');", new ValueCallback() { // from class: com.aa.W7Cnq5
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        AnumatiStartActivity.C24142.invoke$lambda$0((String) obj);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(String str) {
        }
    }

    static {
        HashMap<String, Integer> map = new HashMap<>();
        resultCodeHM = map;
        map.put(_ON_AUTHENTICATION, 1);
        map.put(_ON_COMPLETE, 1);
        map.put(_ON_COMPLETE, 1);
        map.put(_ON_COMPLETE, 1);
        map.put(_ON_COMPLETE, 1);
    }

    public AnumatiStartActivity() {
        final Function0 function0 = null;
        this.cryptographyViewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(CryptographyViewModel.class), new Function0<PNhZ1c>() { // from class: com.aa.AnumatiStartActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final PNhZ1c invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<KpPYc30.RFQ3AA8>() { // from class: com.aa.AnumatiStartActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final KpPYc30.RFQ3AA8 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<giothpj5.MY3jR>() { // from class: com.aa.AnumatiStartActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final giothpj5.MY3jR invoke() {
                giothpj5.MY3jR mY3jR;
                Function0 function1 = function0;
                return (function1 == null || (mY3jR = (giothpj5.MY3jR) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : mY3jR;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CryptographyViewModel getCryptographyViewModel() {
        return (CryptographyViewModel) this.cryptographyViewModel.getValue();
    }

    public static final WebView getMyWebView() {
        return INSTANCE.getMyWebView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(AnumatiStartActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WebView webView = myWebView;
        if (webView != null) {
            webView.loadUrl(PerfiosUtil.getAnumatiEnvironementURL(this$0.mEnv) + this$0.getString(R.string.app_url));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openDeepLink() {
        if (Intrinsics.areEqual(this.mCallbackUrl, "")) {
            AnumatiCallback anumatiCallback = this.listener;
            if (anumatiCallback != null) {
                anumatiCallback.onAnumatiError(this.mTransactionId, "initiateAA: Callback URL not defined");
            }
            finish();
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.mCallbackUrl + "&transactionId=" + this.mTransactionId + "&status=" + this.deepLinkStatus));
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
            finish();
            return;
        }
        AnumatiCallback anumatiCallback2 = this.listener;
        if (anumatiCallback2 != null) {
            anumatiCallback2.onAnumatiError(this.mTransactionId, "initiateAA: Invalid Callback URL :" + this.mCallbackUrl);
        }
        finish();
    }

    public static final void setMyWebView(WebView webView) {
        INSTANCE.setMyWebView(webView);
    }

    private final void setObserver() {
        getCryptographyViewModel().getFetchError().observe(this, new AnumatiStartActivity$sam$androidx_lifecycle_Observer$0(C24131.INSTANCE));
        getCryptographyViewModel().getBalance().observe(this, new AnumatiStartActivity$sam$androidx_lifecycle_Observer$0(C24142.INSTANCE));
    }

    private final void setupBouncyCastle() {
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider == null || provider.getClass().equals(BouncyCastleProvider.class)) {
            return;
        }
        Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME);
        Security.insertProviderAt(new BouncyCastleProvider(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAppExitDialog() {
        Activity activity = this.mActivity;
        Intrinsics.checkNotNull(activity);
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(activity);
        mY3jR.setTitle("Please confirm");
        mY3jR.osx7Pl0E("Are you sure you want to cancel ?");
        mY3jR.aXYSYCVY(true);
        mY3jR.qLLw0g(SDKConstants.GA_YES, new DialogInterface.OnClickListener() { // from class: com.aa.AAnYcst
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                AnumatiStartActivity.showAppExitDialog$lambda$1(this.njNibPNp, dialogInterface, i10);
            }
        });
        mY3jR.dUI84(SDKConstants.GA_NO, new DialogInterface.OnClickListener() { // from class: com.aa.RFQ3AA8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                AnumatiStartActivity.showAppExitDialog$lambda$2(dialogInterface, i10);
            }
        });
        androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.create();
        Intrinsics.checkNotNullExpressionValue(aAnYcstCreate, "builder.create()");
        aAnYcstCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAppExitDialog$lambda$1(AnumatiStartActivity this$0, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openDeepLink();
        this$0.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupBouncyCastle();
        setContentView(R.layout.activity_perfios_sdk_start);
        Bundle extras = getIntent().getExtras();
        Intrinsics.checkNotNull(extras);
        this.mPhoneNumber = extras.getString(PassbookAppUtils.TYPE_PHONENUMBER);
        Bundle extras2 = getIntent().getExtras();
        Intrinsics.checkNotNull(extras2);
        this.mCallbackUrl = extras2.getString("CALLBACKURL");
        Serializable serializableExtra = getIntent().getSerializableExtra("CALLBACK");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.aa.AnumatiCallback");
        this.listener = (AnumatiCallback) serializableExtra;
        Bundle extras3 = getIntent().getExtras();
        Intrinsics.checkNotNull(extras3);
        this.mTransactionId = extras3.getString("TRANSACTIONID");
        Bundle extras4 = getIntent().getExtras();
        Intrinsics.checkNotNull(extras4);
        this.mEnv = extras4.getString("ENVIRONMENT");
        this.mFlowCompleted = Boolean.FALSE;
        this.mActivity = this;
        WebView webView = (WebView) findViewById(R.id.webview);
        myWebView = webView;
        if (webView != null) {
            webView.setWebViewClient(new AnumatiWebViewClient(getApplicationContext(), this.mPhoneNumber));
        }
        WebView webView2 = myWebView;
        WebSettings settings = webView2 != null ? webView2.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView3 = myWebView;
        WebSettings settings2 = webView3 != null ? webView3.getSettings() : null;
        if (settings2 != null) {
            settings2.setJavaScriptCanOpenWindowsAutomatically(true);
        }
        WebView webView4 = myWebView;
        WebSettings settings3 = webView4 != null ? webView4.getSettings() : null;
        if (settings3 != null) {
            settings3.setDomStorageEnabled(true);
        }
        AnumatiBridge anumatiBridge = new AnumatiBridge(myWebView);
        WebView webView5 = myWebView;
        if (webView5 != null) {
            webView5.addJavascriptInterface(anumatiBridge, "PerfiosSDKBridge");
        }
        WebView webView6 = myWebView;
        if (webView6 != null) {
            webView6.setWebChromeClient(new WebChromeClient() { // from class: com.aa.AnumatiStartActivity.onCreate.1
                @Override // android.webkit.WebChromeClient
                public boolean onConsoleMessage(ConsoleMessage cmsg) {
                    Intrinsics.checkNotNullParameter(cmsg, "cmsg");
                    cmsg.message();
                    return true;
                }
            });
        }
        setObserver();
        getOnBackPressedDispatcher().rjljd6i(this, new ZKBAd() { // from class: com.aa.AnumatiStartActivity.onCreate.2
            {
                super(true);
            }

            @Override // androidx.activity.ZKBAd
            public void handleOnBackPressed() {
                String url;
                WebView myWebView2;
                String url2;
                Companion companion = AnumatiStartActivity.INSTANCE;
                WebView myWebView3 = companion.getMyWebView();
                if (myWebView3 != null && myWebView3.canGoBack()) {
                    WebView myWebView4 = companion.getMyWebView();
                    if (myWebView4 == null || (url2 = myWebView4.getUrl()) == null || !StringsKt.contains$default((CharSequence) url2, (CharSequence) "privacy", false, 2, (Object) null)) {
                        WebView myWebView5 = companion.getMyWebView();
                        if (myWebView5 != null && (url = myWebView5.getUrl()) != null && StringsKt.contains$default((CharSequence) url, (CharSequence) "terms", false, 2, (Object) null) && (myWebView2 = companion.getMyWebView()) != null) {
                            myWebView2.goBack();
                        }
                    } else {
                        WebView myWebView6 = companion.getMyWebView();
                        if (myWebView6 != null) {
                            myWebView6.goBack();
                        }
                    }
                }
                AnumatiStartActivity.this.showAppExitDialog();
            }
        });
        WebView webView7 = myWebView;
        if (webView7 != null) {
            webView7.post(new Runnable() { // from class: com.aa.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AnumatiStartActivity.onCreate$lambda$0(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0007J\b\u0010\f\u001a\u00020\tH\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0007JH\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\tH\u0007J\u0012\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0007R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/aa/AnumatiStartActivity$AnumatiBridge;", "", "myWebView", "Landroid/webkit/WebView;", "(Lcom/aa/AnumatiStartActivity;Landroid/webkit/WebView;)V", "webView", "deleteAccount", "", "maskedAccountNumber", "", "deleteConsent", "consentId", "getBalance", "getBalanceFiltered", "consentIds", "getTransactions", "transactionId", "_session", "_c", "dataRangeToFetch", "", "masked_acc_no", "forceFetch", "onEvent", GAUtil.EVENT, "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class AnumatiBridge {
        private final WebView webView;

        public AnumatiBridge(WebView webView) {
            this.webView = webView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getTransactions$lambda$2(String str, String transactionId, String data) {
            Intrinsics.checkNotNullParameter(transactionId, "$transactionId");
            Intrinsics.checkNotNullParameter(data, "$data");
            List<String> listSplit$default = str != null ? StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null) : null;
            if (listSplit$default != null) {
                for (String str2 : listSplit$default) {
                    WebView myWebView = AnumatiStartActivity.INSTANCE.getMyWebView();
                    if (myWebView != null) {
                        myWebView.evaluateJavascript("localStorage.setItem('" + transactionId + "', '" + data + "');", new ValueCallback() { // from class: com.aa.N1vNRFSd
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                AnumatiStartActivity.AnumatiBridge.getTransactions$lambda$2$lambda$1$lambda$0((String) obj);
                            }
                        });
                    }
                }
            }
        }

        @JavascriptInterface
        public final void deleteAccount(String maskedAccountNumber) {
            Intrinsics.checkNotNullParameter(maskedAccountNumber, "maskedAccountNumber");
            String consentId = AnumatiStartActivity.this.getCryptographyViewModel().getConsentId(maskedAccountNumber);
            AnumatiStartActivity.this.getCryptographyViewModel().deleteAccount(maskedAccountNumber);
            if (consentId != null) {
                AnumatiStartActivity.this.getCryptographyViewModel().deleteAccountBasedOnConsent(consentId);
            }
        }

        @JavascriptInterface
        public final void deleteConsent(String consentId) {
            Intrinsics.checkNotNullParameter(consentId, "consentId");
            AnumatiStartActivity.this.getCryptographyViewModel().deleteAccountBasedOnConsent(consentId);
        }

        @JavascriptInterface
        public final String getBalance() {
            return AnumatiStartActivity.this.getCryptographyViewModel().getBalanceSum();
        }

        @JavascriptInterface
        public final String getBalanceFiltered(String consentIds) {
            Intrinsics.checkNotNullParameter(consentIds, "consentIds");
            return consentIds.length() == 0 ? "NAN" : AnumatiStartActivity.this.getCryptographyViewModel().getBalanceSumFiltered(consentIds);
        }

        @JavascriptInterface
        public final void getTransactions(final String transactionId, final String consentId, String _session, String _c, int dataRangeToFetch, String masked_acc_no, String forceFetch) {
            Intrinsics.checkNotNullParameter(transactionId, "transactionId");
            Intrinsics.checkNotNullParameter(forceFetch, "forceFetch");
            WebView webView = this.webView;
            if (webView != null) {
                final String str = "{\"state\": \"FETCH_STARTED\"}";
                webView.post(new Runnable() { // from class: com.aa.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnumatiStartActivity.AnumatiBridge.getTransactions$lambda$2(consentId, transactionId, str);
                    }
                });
            }
            AnumatiStartActivity.this.getCryptographyViewModel().callFIRequest(consentId, _session, _c, dataRangeToFetch, masked_acc_no, Boolean.parseBoolean(forceFetch), transactionId);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JavascriptInterface
        public final void onEvent(String event) {
            Object objFromJson = new Gson().fromJson(event, (Class<Object>) EventResponse.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(event, EventResponse::class.java)");
            EventResponse eventResponse = (EventResponse) objFromJson;
            AnumatiCallback anumatiCallback = AnumatiStartActivity.this.listener;
            if (anumatiCallback != null) {
                anumatiCallback.onAnumatiEvent(AnumatiStartActivity.this.mTransactionId, eventResponse);
            }
            String type = eventResponse.getType();
            if (type != null) {
                switch (type.hashCode()) {
                    case -2108630630:
                        if (type.equals("__on_consent") && !Intrinsics.areEqual(eventResponse.getCode(), "0")) {
                            AnumatiStartActivity.this.deepLinkStatus = "CONSENT_REJECTED";
                        }
                        break;
                    case -1664739080:
                        if (type.equals("__on_authentication")) {
                            if (Intrinsics.areEqual(eventResponse.getCode(), "1")) {
                                AnumatiStartActivity.this.deepLinkStatus = "OTP_VALIDATION_FAILED";
                            } else if (Intrinsics.areEqual(eventResponse.getCode(), "2")) {
                                AnumatiStartActivity.this.deepLinkStatus = "OTP_RESEND_LIMIT_EXCEEDED";
                            }
                            break;
                        }
                        break;
                    case -974239815:
                        if (type.equals("__on_complete")) {
                            AnumatiStartActivity.this.deepLinkStatus = "FLOW_COMPLETED";
                            break;
                        }
                        break;
                    case -436833284:
                        if (type.equals("__on_session_expired")) {
                            AnumatiStartActivity.this.deepLinkStatus = SdkException.SESSION_EXPIRED;
                            break;
                        }
                        break;
                    case 437734280:
                        if (type.equals("__on_error")) {
                            if (Intrinsics.areEqual(eventResponse.getCode(), "0")) {
                                AnumatiStartActivity.this.deepLinkStatus = "FETCH_COMPLETED_BUT_EMPTY_DATA";
                            } else if (Intrinsics.areEqual(eventResponse.getCode(), "1")) {
                                AnumatiStartActivity.this.deepLinkStatus = "POLLING_LIMIT_EXCEEDED";
                            } else if (Intrinsics.areEqual(eventResponse.getCode(), "2")) {
                                AnumatiStartActivity.this.deepLinkStatus = "FETCH_ERROR_OCCURRED";
                            } else if (Intrinsics.areEqual(eventResponse.getCode(), "3")) {
                                AnumatiStartActivity.this.deepLinkStatus = "TOO_MANY_LOGIN_ATTEMPTS";
                            } else if (Intrinsics.areEqual(eventResponse.getCode(), "4")) {
                                AnumatiStartActivity.this.deepLinkStatus = "LINKING_OTP_REQUEST_LIMIT_EXCEEDED";
                            } else if (Intrinsics.areEqual(eventResponse.getCode(), "5")) {
                                AnumatiStartActivity.this.deepLinkStatus = "LINKING_OTP_VALIDATION_FAILED";
                            }
                            break;
                        }
                        break;
                    case 611771642:
                        if (type.equals("__on_cancel")) {
                            AnumatiStartActivity.this.openDeepLink();
                            break;
                        }
                        break;
                    case 1145061168:
                        if (type.equals("__on_discovery") && !Intrinsics.areEqual(eventResponse.getCode(), "0")) {
                            AnumatiStartActivity.this.deepLinkStatus = "NO_ACCOUNTS_DISCOVERED";
                        }
                        break;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getTransactions$lambda$2$lambda$1$lambda$0(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAppExitDialog$lambda$2(DialogInterface dialogInterface, int i10) {
    }
}
