package net.one97.paytm.landingpage.activity;

import M7.LandingScreen;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import androidx.core.view.ZIAa4n;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.LottieAnimationView;
import com.appsflyer.AppsFlyerLib;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.perf.metrics.Trace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pairip.VMRunner;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.integrity.standard.StandardIntegrity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRVolley;
import com.paytm.network.NetworkApiUtils;
import com.paytm.network.api.dispatcher.NetworkDispatcher;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.speed.InternetSpeed11;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.utility.imagelib.PaytmLibraryGlideModule;
import com.paytm.utility.permission.PermissionConsentDialog;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.utilitycommon.CJRWalletManager;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.Typography;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.bank.bankutil.ValidatePasscode;
import net.one97.paytm.chat.ChatInitFragment;
import net.one97.paytm.chat.MTERolloutManager;
import net.one97.paytm.common.entity.CJRContingency;
import net.one97.paytm.common.entity.CJRFlyoutCatalog;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.auth.KYCStatusV2;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.common.entity.paymentsbank.CustProductList;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.shopping.CJRCatalog;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.wallet.VerifyProfileCardResponse;
import net.one97.paytm.common.widgets.SmartViewPager;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.dynamic.module.h5sdk.PhoenixManagerImpl;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.DarkModeEventModel;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutSharedViewModel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.fragment.SFHomeFragment;
import net.one97.paytm.homepage.viewmodel.SharedHomeVM;
import net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity;
import net.one97.paytm.landingpage.fragment.FJRProfileVerifyBottomsheet;
import net.one97.paytm.locale.storage.LocaleDBQuery;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.pps.PpsImplProvider;
import net.one97.paytm.storefront.SFCommunicationListenerImpl;
import net.one97.paytm.upi.transaction.paytmhome.UpiHomeQREducation;
import net.one97.paytm.ups.listener.UpdateMultiConsentListener;
import net.one97.paytm.ups.network.model.consent.MultiPutConsentResponse;
import net.one97.paytm.ups.repository.UpsConsentRepository;
import net.one97.paytm.utils.AppShortcuts;
import net.one97.paytm.utils.CJRSplashInitLib;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.CpUzy;
import net.one97.paytm.utils.IGWlX;
import net.one97.paytm.utils.KPH7ZX6;
import net.one97.paytm.utils.KeEzd6Yp;
import net.one97.paytm.utils.SvaBAkIt;
import net.one97.paytm.utils.UtilityDataProviderImpl;
import net.one97.paytm.utils.Xad7syi;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.SFConstants;
import p475pg.SaveTNCConsentResponseModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class AJRMainActivity extends HomeBaseActivity implements com.paytm.eventflux.sdk.Lx1jI, p258ic.RFQ3AA8, TPlO3.MY3jR {
    public int b1ifR025;
    public final List cVesuPTl;
    public net.one97.paytm.homepage.fragment.UjGBKKw cVvgdo;
    public SharedHomeVM cYUiV;
    public final BroadcastReceiver cb8NZGY;
    public final Rk.MY3jR d2pAT;
    public boolean dJso1;
    public final Ra.AAnYcst dUMDR3;
    public Intent e6J7pX;
    public int egwiL;
    public D7.RFQ3AA8 fUgw8K;
    public Intent fhDfH;
    public List fl0uGCpi;
    public boolean fuOP47Cb;
    public String gCEutX;
    public boolean gWHlGdCk;
    public int gYrer6;
    public CJRHomePageItem hPPIn;
    public final BroadcastReceiver i1TWm;
    public p443oe.LNd998w iAc5tE;
    public FrameLayout iKLSkMU1;
    public boolean iSYsk6K;
    public boolean j22Ow9vN;
    public Bundle jG3Kcwxd;
    public int jLPNJQ;
    public final BroadcastReceiver jMJwZ;
    public ViewPager jac3rpKK;
    public float jbJcSKo;
    public Context jjhZYMmG;
    public final Handler kTQyJgB;
    public final BroadcastReceiver kZTVc;
    public View lCjgB6Qn;
    public boolean lMYBjm1Z;
    public float mC2esWGU;
    public final Handler mMP995;
    public net.one97.paytm.landingpage.utils.XbU7b mmRtg;
    public p740yc.JQAVH n9X1Hwmn;
    public boolean nQhc4EwB;
    public boolean p6iT88D;
    public String pJRO5;
    public TPlO3 pLwVUFgf;
    public final BroadcastReceiver pShAnnp;
    public boolean pl7gz;
    public boolean pnM8H;
    public Long qIFPdAS;
    public long qOG2riO;
    public Runnable qfNLGfG;
    public Q5YIo rIHX3;
    public boolean rNBr2J6;
    public boolean rVVCuD;
    public boolean rmtav5sj;
    public boolean rpQQ1bZ;
    public final BroadcastReceiver s7zrvy2V;
    public boolean sKXAQ1t;
    public String t6vEnjR;
    public final String tEbMphw;
    public String tsE7SX;
    public boolean unpHX = true;
    public int utI2b6;
    public final BroadcastReceiver uvpAZ;
    public long v5dmPkk;
    public String v89owQ;
    public final BroadcastReceiver v8p4FNN;
    public boolean vdTItb1;
    public View vuQglJb;
    public final String vzUOf;
    public boolean w8CBmK;
    public D7.RFQ3AA8 wF4dOnYr;
    public boolean x1WJE9FH;
    public boolean x7Pg0Y;
    public final Handler xDFeab8G;
    public boolean xKNXp;
    public final p413ne.XbU7b xcLzV;
    public boolean yTL1Gt;
    public static final Long zmu1x = Long.valueOf(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
    public static androidx.lifecycle.AfGFIA idA9qq = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AAnYcst implements p445og.XbU7b {
        public final /* synthetic */ Intent eszJ2B0a;

        public AAnYcst(Intent intent) {
            this.eszJ2B0a = intent;
        }

        public final /* synthetic */ void eLbhX59K(Intent intent) {
            AJRMainActivity.this.eQJA4mG(intent);
        }

        @Override // p445og.XbU7b
        public void eszJ2B0a() {
            Handler handler = AJRMainActivity.this.xDFeab8G;
            final Intent intent = this.eszJ2B0a;
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.ZQB7k
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eLbhX59K(intent);
                }
            }, 500L);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AXWzg4r implements p445og.N1vNRFSd {
        public AXWzg4r() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class Bv3FS extends BroadcastReceiver {
        public Bv3FS() {
        }

        public final /* synthetic */ void eLbhX59K(String str, String str2) {
            net.one97.paytm.home.LNd998w lNd998w = net.one97.paytm.home.LNd998w.eszJ2B0a;
            AJRMainActivity aJRMainActivity = AJRMainActivity.this;
            lNd998w.sMxPLer(aJRMainActivity, str, str2, aJRMainActivity.cYUiV);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !"app_icon_consent".equalsIgnoreCase(intent.getAction()) || !AJRMainActivity.this.eeNMl()) {
                return;
            }
            net.one97.paytm.home.LNd998w lNd998w = net.one97.paytm.home.LNd998w.eszJ2B0a;
            final String stringExtra = intent.getStringExtra(lNd998w.zPJpxWz());
            final String stringExtra2 = intent.getStringExtra(lNd998w.qLLw0g());
            Runnable runnable = new Runnable() { // from class: net.one97.paytm.landingpage.activity.AL02fFI
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.zDWsfFRp(stringExtra, stringExtra2);
                }
            };
            net.one97.paytm.dynamicSplash.VVpVRy vVpVRy = net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a;
            if (vVpVRy.mK94T().equals(net.one97.paytm.dynamicSplash.VVpVRy.MY3jR.NOT_STARTED) || vVpVRy.mK94T().equals(net.one97.paytm.dynamicSplash.VVpVRy.MY3jR.FINISHED)) {
                runnable.run();
            } else {
                AJRMainActivity.this.fl0uGCpi.add(runnable);
            }
        }

        public final /* synthetic */ void zDWsfFRp(final String str, final String str2) {
            if (str == null || str2 == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.landingpage.activity.VX4rr
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eLbhX59K(str, str2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class GU39Hcg implements UpdateMultiConsentListener {
        public GU39Hcg() {
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void onConsentUpdateFailure(boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
            net.one97.paytm.smssdk.U080F.eszJ2B0a.aXYSYCVY(p116dn.RFQ3AA8.C1322RFQ3AA8.eLbhX59K);
        }

        @Override // net.one97.paytm.ups.listener.UpdateMultiConsentListener
        public void onConsentUpdateSuccess(boolean z10, MultiPutConsentResponse multiPutConsentResponse) {
            net.one97.paytm.smssdk.U080F.eszJ2B0a.aXYSYCVY(p116dn.RFQ3AA8.C1322RFQ3AA8.eLbhX59K);
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void syncNotRequired() {
            net.one97.paytm.smssdk.U080F.eszJ2B0a.aXYSYCVY(p116dn.RFQ3AA8.C1322RFQ3AA8.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class Gyx10a extends BroadcastReceiver {
        public Gyx10a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!intent.getAction().equalsIgnoreCase("email_updated") || AJRMainActivity.this.isDestroyed() || AJRMainActivity.this.rIHX3 == null) {
                return;
            }
            AJRMainActivity.this.n9X1Hwmn.n84TFkA9(AJRMainActivity.this.rIHX3, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class H8UuVVi implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            AJRMainActivity.this.hb3ZhO();
            AJRMainActivity.this.ldrPnFf5();
        }

        public H8UuVVi() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class HicDZW implements Rk.MY3jR {
        public HicDZW() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class JQAVH implements Runnable {
        public JQAVH() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AJRMainActivity.this.isFinishing()) {
                return;
            }
            SharedPreferences sharedPreferences = AJRMainActivity.this.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0);
            String string = sharedPreferences.getString("deeplink", "");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            if (string.contains("encoded")) {
                DeepLinkData deepLinkDataEszJ2B0a = net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a(AJRMainActivity.this, string, null);
                string = "paytmmp://" + deepLinkDataEszJ2B0a.getUrlType() + "?" + new String(Base64.decode(deepLinkDataEszJ2B0a.getMDeepLinkUri().getQueryParameter("encoded"), 2));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(sharedPreferences.getString("deeplink", ""));
            arrayList.add(string);
            net.one97.paytm.gtm.LNd998w.iH2Sq1o7(AJRMainActivity.this, "google_ddl_event", "google_action_triggerd", arrayList, "", "/home", "growth");
            DeepLinkData deepLinkDataEszJ2B0a2 = net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a(AJRMainActivity.this, string, null);
            if (deepLinkDataEszJ2B0a2 != null && net.one97.paytm.deeplink.NUIvmoc.oZ7qYn(AJRMainActivity.this, deepLinkDataEszJ2B0a2)) {
                AJRAuthActivity.yx4qN1St(string);
                return;
            }
            net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(AJRMainActivity.this, string, net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a.osx7Pl0E(sharedPreferences.getString("deeplink", "")));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class Jg4Z0Io9 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            AJRMainActivity.this.ncaY0ovd();
            AJRMainActivity.this.kNsovV();
            AJRMainActivity.this.aIDER();
            if (AJRMainActivity.this.isFinishing() || net.one97.paytm.upi.ItX6BnZf.aXYSYCVY(AJRMainActivity.this.getApplicationContext()) <= 0) {
                return;
            }
            net.one97.paytm.upi.ItX6BnZf.zDWsfFRp(AJRMainActivity.this.getApplicationContext(), AJRMainActivity.this.d2pAT);
        }

        public Jg4Z0Io9() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class LNd998w extends com.paytm.utility.permission.JQAVH {
        public final /* synthetic */ Runnable eszJ2B0a;

        public LNd998w(Runnable runnable) {
            this.eszJ2B0a = runnable;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public boolean onBlocked(Context context, ArrayList arrayList) {
            return true;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            this.eszJ2B0a.run();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            this.eszJ2B0a.run();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            this.eszJ2B0a.run();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public interface LksRT6 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class Lx1jI implements androidx.lifecycle.RNKsLmd {
        public final /* synthetic */ ViewPager njNibPNp;

        public Lx1jI(ViewPager viewPager) {
            this.njNibPNp = viewPager;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            ViewPager viewPager = this.njNibPNp;
            if (viewPager instanceof SmartViewPager) {
                ((SmartViewPager) viewPager).setPagingEnabled(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class MY3jR implements p445og.N1vNRFSd {
        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class N1vNRFSd implements PaytmCommonApiListener {
        public final /* synthetic */ boolean njNibPNp;

        public N1vNRFSd(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (this.njNibPNp) {
                AJRMainActivity.this.removeProgressDialog();
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            try {
                if (AJRMainActivity.this.isFinishing() || AJRMainActivity.this.isDestroyed()) {
                    return;
                }
                if (this.njNibPNp) {
                    AJRMainActivity.this.removeProgressDialog();
                }
                if (((ValidatePasscode) iJRPaytmDataModel).getResponseCode() != 1100) {
                    if (this.njNibPNp) {
                        p601tl.LNd998w.osx7Pl0E(AJRMainActivity.this, PaymentBankConstants.REQUEST_CODE_SET_PASSCODE_9856);
                    }
                } else {
                    p258ic.MY3jR.eszJ2B0a.dUI84(AJRMainActivity.this, true);
                    if (this.njNibPNp) {
                        AJRMainActivity.this.frcMSIWS();
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class NUIvmoc extends BroadcastReceiver {
        public NUIvmoc() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AJRMainActivity.this.n9X1Hwmn.c1pvtY(AJRMainActivity.this.rIHX3, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class O5Z56VT6 implements Runnable {
        public O5Z56VT6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AJRMainActivity.this.dJso1 = true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class RFQ3AA8 extends BroadcastReceiver {
        public RFQ3AA8() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            p497q7.Lx1jI.ywA25jds(context);
            if (AJRMainActivity.this.vuQglJb != null && AJRMainActivity.this.vuQglJb.getParent() != null) {
                ((ViewGroup) AJRMainActivity.this.vuQglJb.getParent()).removeView(AJRMainActivity.this.vuQglJb);
                AJRMainActivity.this.vuQglJb = null;
            } else {
                if (!p497q7.Lx1jI.ywA25jds(context) || AJRMainActivity.this.vuQglJb == null || intent == null || intent.getAction() == null || !intent.getAction().equalsIgnoreCase("auth-started")) {
                    AJRMainActivity.this.vuQglJb = null;
                    return;
                }
                AJRMainActivity aJRMainActivity = AJRMainActivity.this;
                aJRMainActivity.njNibPNp.addView(aJRMainActivity.vuQglJb);
                ((LottieAnimationView) AJRMainActivity.this.njNibPNp.findViewById(R.id.progressLoader)).setAnimation("Payments-Loader.json");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class SFMiYa extends BroadcastReceiver {
        public SFMiYa() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null) {
                return;
            }
            if (intent.getAction().equalsIgnoreCase("action_update_login_status")) {
                DrawerLayout drawerLayout = AJRMainActivity.this.njNibPNp;
                if (drawerLayout != null) {
                    drawerLayout.zDWsfFRp(8388611);
                }
                if (p497q7.LNd998w.iQPti(context)) {
                    return;
                }
                AJRMainActivity.this.vxViW("User is not signed in, clearing Splash data");
                net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a.dUI84(context);
                return;
            }
            if (intent.getAction().equalsIgnoreCase("af_non_deferred_login_broadcast_event")) {
                String stringExtra = intent.getStringExtra(AJRMainActivity.this.v89owQ);
                AJRMainActivity aJRMainActivity = AJRMainActivity.this;
                aJRMainActivity.mr1fTNK(aJRMainActivity, stringExtra);
            } else if (intent.getAction().equalsIgnoreCase("af_login_time_out_broadcast_event")) {
                String stringExtra2 = intent.getStringExtra(AJRMainActivity.this.v89owQ);
                Bundle bundle = new Bundle();
                bundle.putString(AJRMainActivity.this.v89owQ, stringExtra2);
                net.one97.paytm.utils.UvR31Td.wtGiK9b(AJRMainActivity.this, null, bundle, new net.one97.paytm.app.U080F(), false, true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class U080F extends BroadcastReceiver {
        public U080F() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !"app_reset_tag".equalsIgnoreCase(intent.getAction()) || AJRMainActivity.this.eeNMl()) {
                return;
            }
            AJRMainActivity.this.startActivity(net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(AJRMainActivity.this));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class VI3TfJlk extends BroadcastReceiver {
        public VI3TfJlk() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction() != p497q7.SFMiYa.SEND_REMOTE_CONFIG_LOADED_MESSAGE || AJRMainActivity.this.isDestroyed()) {
                return;
            }
            AJRMainActivity.this.eHqOrL0f();
            AJRMainActivity.this.s8FtmDOZ();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static /* synthetic */ class VVpVRy {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.utility.pds.eventflux.GU39Hcg.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_FORCE_CLOSE_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_DISCARD_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_REQUEST_REJECTED_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class W7Cnq5 extends BroadcastReceiver {
        public W7Cnq5() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equalsIgnoreCase(SFConstants.UI_TYPE_DARK)) {
                AJRMainActivity.this.zYSqZs0r(false, true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class XR9Xco implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            AJRMainActivity.this.rTaR0();
        }

        public XR9Xco() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class XbU7b implements PaytmCommonApiListener {
        public final /* synthetic */ ArrayList njNibPNp;

        public XbU7b(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            OAuthPreferenceHelper.eszJ2B0a.dhljW(true);
            OAuthUtils.rjljd6i(this.njNibPNp, i10, iJRPaytmDataModel, networkCustomError, AJRMainActivity.this);
            OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(AJRMainActivity.this, "login_signup", "tnc_consent_failure", this.njNibPNp, null, "/home_screen", "oauth", null);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            SaveTNCConsentResponseModel saveTNCConsentResponseModel = (SaveTNCConsentResponseModel) iJRPaytmDataModel;
            OAuthPreferenceHelper.eszJ2B0a.dhljW(!saveTNCConsentResponseModel.getSuccess());
            if (saveTNCConsentResponseModel.getSuccess()) {
                OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(AJRMainActivity.this, "login_signup", "tnc_consent_success", this.njNibPNp, null, "/home_screen", "oauth", null);
            } else {
                OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(AJRMainActivity.this, "login_signup", "tnc_consent_failure", this.njNibPNp, null, "/home_screen", "oauth", null);
            }
        }
    }

    public AJRMainActivity() {
        String simpleName = AJRMainActivity.class.getSimpleName();
        this.tEbMphw = simpleName;
        this.vzUOf = simpleName;
        this.gWHlGdCk = false;
        this.xDFeab8G = new Handler();
        this.kTQyJgB = new Handler();
        this.qfNLGfG = null;
        this.dUMDR3 = new Ra.AAnYcst();
        this.utI2b6 = 0;
        this.qIFPdAS = 0L;
        this.rVVCuD = false;
        this.jG3Kcwxd = null;
        this.x7Pg0Y = false;
        this.lMYBjm1Z = false;
        this.fhDfH = null;
        this.xKNXp = false;
        this.w8CBmK = false;
        this.yTL1Gt = false;
        this.v89owQ = "referral_unique_link";
        this.pJRO5 = "campaign";
        this.t6vEnjR = "shortlink";
        this.gCEutX = p497q7.SFMiYa.DEEP_LINK_URL;
        this.fuOP47Cb = false;
        this.rpQQ1bZ = false;
        this.j22Ow9vN = false;
        this.e6J7pX = null;
        this.iSYsk6K = false;
        this.p6iT88D = false;
        this.mMP995 = new Handler();
        this.v5dmPkk = 0L;
        this.qOG2riO = 0L;
        this.b1ifR025 = 0;
        this.x1WJE9FH = false;
        this.vdTItb1 = true;
        this.d2pAT = new HicDZW();
        this.cb8NZGY = new SFMiYa();
        this.kZTVc = new U080F();
        this.jMJwZ = new VI3TfJlk();
        this.uvpAZ = new Gyx10a();
        this.v8p4FNN = new NUIvmoc();
        this.xcLzV = new p413ne.XbU7b(new p413ne.W7Cnq5() { // from class: net.one97.paytm.landingpage.activity.Qq2TyU2J
            @Override // p413ne.W7Cnq5
            public final void eszJ2B0a() {
                this.eszJ2B0a.yCg4C59z();
            }
        });
        this.dJso1 = false;
        this.sKXAQ1t = false;
        this.nQhc4EwB = false;
        this.gYrer6 = 0;
        this.i1TWm = new RFQ3AA8();
        this.pShAnnp = new W7Cnq5();
        this.pnM8H = false;
        this.rmtav5sj = false;
        this.jbJcSKo = 0.0f;
        this.mC2esWGU = 0.0f;
        this.s7zrvy2V = new Bv3FS();
        this.fl0uGCpi = new ArrayList();
        this.cVesuPTl = vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{EventType.DARK_MODE_TOGGLE});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bnJzqfq() {
        return CJRJarvisApplication.isPaytmProModeEnabled();
    }

    private void eHSR2Y6h(CJRFrequentOrderList cJRFrequentOrderList) {
        new net.one97.paytm.utils.GMtmhHQ(this, null, 112, cJRFrequentOrderList, p497q7.SFMiYa.FILE_HEADER_FREQUENT_ORDER_LIST).execute(new Void[0]);
        this.iAc5tE.c1pvtY(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eHqOrL0f() {
        TPlO3 tPlO3 = this.pLwVUFgf;
        if (tPlO3 == null || this.x7Pg0Y) {
            return;
        }
        this.x7Pg0Y = true;
        tPlO3.q1ORKN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fmcFfo9() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(this, this.cVesuPTl, new Function1() { // from class: net.one97.paytm.landingpage.activity.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.TRUE;
            }
        }, new Function1() { // from class: net.one97.paytm.landingpage.activity.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.odQfI1((com.paytm.eventflux.sdk.MY3jR) obj);
            }
        });
    }

    public static String gN3IwJ(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e10) {
            e10.getMessage();
            return "";
        }
    }

    private void hideLoader() {
        View view = this.vuQglJb;
        if (view != null) {
            this.njNibPNp.removeView(view);
            this.vuQglJb = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        if (this.nQhc4EwB) {
            return;
        }
        vxViW("Fallback case for splash screen timeout");
        xdu68();
    }

    public static /* synthetic */ void rIHX3(LottieAnimationView lottieAnimationView, com.airbnb.lottie.HicDZW hicDZW) {
        if (hicDZW != null) {
            lottieAnimationView.setComposition(hicDZW);
            lottieAnimationView.playAnimation();
        }
    }

    private void showLoader() {
        if (this.njNibPNp.indexOfChild(this.vuQglJb) == -1 && this.njNibPNp != null) {
            try {
                if (this.vuQglJb == null) {
                    this.vuQglJb = LayoutInflater.from(this).inflate(R.layout.onboarding_loader, (ViewGroup) null);
                }
                this.njNibPNp.addView(this.vuQglJb);
                final LottieAnimationView lottieAnimationView = (LottieAnimationView) this.vuQglJb.findViewById(R.id.progressLoader);
                com.airbnb.lottie.AXWzg4r.yxejkub(this, "Payments-Loader.json", "Payments-Loader").zDWsfFRp(new com.airbnb.lottie.YcaGN() { // from class: net.one97.paytm.landingpage.activity.RNKsLmd
                    @Override // com.airbnb.lottie.YcaGN
                    public final void onResult(Object obj) {
                        AJRMainActivity.rIHX3(lottieAnimationView, (com.airbnb.lottie.HicDZW) obj);
                    }
                });
            } catch (Exception e10) {
                e10.toString();
            }
        }
    }

    private void showProgress() {
        FrameLayout frameLayout = this.iKLSkMU1;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    public static /* synthetic */ Unit vzUOf(Runnable runnable) {
        runnable.run();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit x1WJE9FH(Map map) {
        if (map.isEmpty()) {
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("QA DRAWER TEST — signing returned empty headers (fail-open)");
        } else {
            net.one97.paytm.pps.XR9Xco.zDWsfFRp("QA DRAWER TEST — signing success headers=" + map);
        }
        net.one97.paytm.pps.XR9Xco.eszJ2B0a("QA DRAWER TEST END");
        return Unit.INSTANCE;
    }

    private void ybuvckV() {
        String strIvfTYNl = p497q7.BgOcqi.ivfTYNl(this, "en");
        CPitRVD.eszJ2B0a(getApplicationContext()).wtGiK9b(p497q7.SFMiYa.USER_SET_LANGUAGE, Resources.getSystem().getConfiguration().locale.getLanguage(), false);
        this.tsE7SX = strIvfTYNl;
    }

    private void zPJpxWz() {
        FrameLayout frameLayout = this.iKLSkMU1;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public final void aDAs2Wj(Intent intent) {
        ViewPager viewPager;
        if (intent == null) {
            return;
        }
        this.iAc5tE.n84TFkA9(intent);
        if (intent.hasExtra("tab_type")) {
            final String stringExtra = intent.getStringExtra("tab_type");
            final String stringExtra2 = intent.getStringExtra("deeplink");
            if (stringExtra == null) {
                stringExtra = "";
            }
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            Objects.toString(this.jac3rpKK);
            ViewPager viewPager2 = this.jac3rpKK;
            if (viewPager2 != null && viewPager2.getAdapter() != null && (this.jac3rpKK.getAdapter() instanceof Jd.AAnYcst)) {
                if (this.cYUiV == null) {
                    this.cYUiV = (SharedHomeVM) new KpPYc30(this).eszJ2B0a(SharedHomeVM.class);
                }
                if (Boolean.TRUE.equals(this.cYUiV.getHomeSettleLiveData().getValue())) {
                    net.one97.paytm.homepage.fragment.Lx1jI lx1jIDUI84 = ((Jd.AAnYcst) this.jac3rpKK.getAdapter()).dUI84();
                    Objects.toString(lx1jIDUI84);
                    if (lx1jIDUI84 != null) {
                        if (net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.m7KrVcu(stringExtra2) != -1) {
                            lKnpM7O();
                        }
                        lx1jIDUI84.bglEEIR(stringExtra, stringExtra2);
                    }
                } else {
                    net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
                    jg4Z0Io9.zlPyDfl();
                    if (!jg4Z0Io9.zlPyDfl()) {
                        this.cYUiV.getHomeSettleLiveData().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.AXWzg4r
                            @Override // androidx.lifecycle.RNKsLmd
                            public final void onChanged(Object obj) {
                                this.njNibPNp.pI1P8L2(stringExtra2, stringExtra, (Boolean) obj);
                            }
                        });
                    }
                }
            }
        }
        if (p497q7.SFMiYa.URL_TYPE_PRIMARY_HOMEPAGE.equalsIgnoreCase(intent.getStringExtra("url_type")) && (viewPager = this.jac3rpKK) != null && viewPager.getAdapter() != null && (this.jac3rpKK.getAdapter() instanceof Jd.AAnYcst)) {
            lKnpM7O();
        }
        if (intent.hasExtra("resultant fragment type")) {
            String stringExtra3 = intent.getStringExtra("resultant fragment type");
            p497q7.LNd998w.rCZ0V(this.vzUOf, "fragmentUrlType : " + stringExtra3);
        }
        if (intent.getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, false) && intent.hasExtra("resultant fragment type")) {
            String stringExtra4 = intent.getStringExtra("resultant fragment type");
            p497q7.LNd998w.rCZ0V(this.vzUOf, "fragmentUrlType : " + stringExtra4);
            loOdI(stringExtra4);
        }
    }

    public final /* synthetic */ void aDOYv(Boolean bool) {
        if (!bool.booleanValue() || !(getApplication() instanceof CJRJarvisApplication) || p497q7.Lx1jI.bbHLTg0(getApplicationContext()) || p497q7.LNd998w.iQPti(getApplicationContext())) {
            return;
        }
        net.one97.paytm.utils.AfGFIA.aXYSYCVY(this);
        this.xDFeab8G.postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.YcaGN
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.gQPRgpV();
            }
        }, 100L);
    }

    public final /* synthetic */ void aI4k8(Od.AAnYcst aAnYcst) {
        if (aAnYcst.aXYSYCVY() == SharedHomeVM.c7YX1WU9) {
            ytgMq(l67YuttP(aAnYcst.eszJ2B0a().get(SFConstants.CATEGORY_URL_MAP)), l67YuttP(aAnYcst.eszJ2B0a().get(SFConstants.CATEGORY_URLTYPE_MAP)));
        }
    }

    public final void aNX6Tlo() {
        if (!net.one97.paytm.utils.PGzD6265.bsO5Vo(this) && GTMLoader.pGHyP().roOlr() && OAuthPreferenceHelper.eszJ2B0a.bsO5Vo() && p497q7.LNd998w.iQPti(getApplicationContext())) {
            eKMa02P(getIntent());
            return;
        }
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        if (oAuthPreferenceHelper.bsO5Vo() && p497q7.LNd998w.iQPti(getApplicationContext())) {
            oAuthPreferenceHelper.rCZ0V(false);
            net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.nyeBEo(this, CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).qLLw0g(p497q7.SFMiYa.IS_FROM_SIGNUP, false, false), getIntent().getData() != null ? getIntent().getStringExtra("previous_screen") : "");
            return;
        }
        net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
        if (hicDZW.mK94T(this) && oAuthPreferenceHelper.ceTXybVl()) {
            return;
        }
        hicDZW.fIz14cTt(this, "/home_screen", KPH7ZX6.ivfTYNl(getIntent()));
    }

    public final /* synthetic */ void ag50RLn1() {
        ViewPager viewPager;
        if (this.njNibPNp == null || (viewPager = this.jac3rpKK) == null) {
            return;
        }
        if (viewPager.getCurrentItem() == 1) {
            this.njNibPNp.setDrawerLockMode(1, 8388611);
        } else if (this.lMYBjm1Z) {
            this.njNibPNp.setDrawerLockMode(0, 8388611);
        }
    }

    public final String awwDYus() {
        return p745yi.MY3jR.zDWsfFRp() + "homepage_secondary" + p497q7.SFMiYa.DEEPLINK_APPEND_URL + GTMLoader.pGHyP().mO2eijT("mall_homepage");
    }

    public void b2Rm3GCi() {
        AsyncTask.SERIAL_EXECUTOR.execute(new XR9Xco());
        if (this.fuOP47Cb) {
            return;
        }
        super.doIntegrityChecks();
    }

    public final void b4SuACK() {
        aedbszp.MY3jR.aXYSYCVY(this.jjhZYMmG).zDWsfFRp(new Intent("passbook_key_fresh_app_start"));
    }

    public final void bJbjytx9(LksRT6 lksRT6) {
        if (net.one97.paytm.landingpage.activity.darkmode.MY3jR.eszJ2B0a.aXYSYCVY()) {
            try {
                net.one97.paytm.wallet.newdesign.fastscan.ultra.MY3jR.zQo6G(this);
            } catch (Throwable th2) {
                Ac.HicDZW.zDWsfFRp(th2);
            }
        }
    }

    public final void bPMWP() {
        CJRJarvisApplication.getAppContext().appLaunchFinished("handle_deeplink_flow");
        p745yi.MY3jR.eszJ2B0a(this, awwDYus());
    }

    public void bbm3Ae8Q() {
        p740yc.RFQ3AA8.aXYSYCVY().zPJpxWz();
    }

    public final /* synthetic */ Unit bdisc7a(Integer num, Integer num2, Integer num3) {
        PaytmLibraryGlideModule.INSTANCE.osx7Pl0E();
        Ci.MY3jR.eszJ2B0a.eszJ2B0a(System.currentTimeMillis() - this.v5dmPkk, zHXKq7(), num.intValue(), num2.intValue(), num3.intValue(), System.currentTimeMillis() - this.qOG2riO);
        return null;
    }

    public final /* synthetic */ void bglEEIR() {
        try {
            ((SFCommunicationListenerImpl) SFArtifact.getInstance().getCommunicationListener()).i2VlO.run();
        } catch (Exception e10) {
            e10.getMessage();
        }
        C6.AAnYcst aAnYcstYxejkub = C6.AAnYcst.yxejkub(this, CJRCommonNetworkCall.VerticalId.CASHBACK);
        aAnYcstYxejkub.eImdmIyv("IS_FIRST_TIME_LAUNCH", true, false);
        aAnYcstYxejkub.qLLw0g("IS_FIRST_TIME_LAUNCH", true, false);
    }

    public final void cHqesYC() {
        p745yi.MY3jR.eszJ2B0a(this, "paytmmp://payment_bank?featuretype=bank_landing");
    }

    public final void cSdI7(boolean z10) {
        CPitRVD.aXYSYCVY(getApplicationContext()).eImdmIyv(p497q7.SFMiYa.KEY_PHONE_NO_ADDED, z10, true);
    }

    public final void dNJwzjp3() {
        if (this.xKNXp) {
            return;
        }
        this.xKNXp = true;
        hRM5qm3();
        eLTtT(this.jG3Kcwxd);
        b2Rm3GCi();
        xUx1Ru();
        izL1tQ93();
        aNX6Tlo();
        if (zLvhw()) {
            PaytmLibraryGlideModule.INSTANCE.dUI84(new Function3() { // from class: net.one97.paytm.landingpage.activity.Bv3FS
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return this.njNibPNp.bdisc7a((Integer) obj, (Integer) obj2, (Integer) obj3);
                }
            });
        }
    }

    public final void ddYrw(com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
        this.p6iT88D = true;
        int i10 = VVpVRy.eszJ2B0a[hicDZW.eLbhX59K().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            Objects.toString(hicDZW.ivfTYNl());
            Objects.toString(hicDZW.zDWsfFRp());
            return;
        }
        PermissionConsentDialog permissionConsentDialog = (PermissionConsentDialog) getSupportFragmentManager().iQPti(PermissionConsentDialog.class.getSimpleName());
        if (permissionConsentDialog == null || !permissionConsentDialog.isAdded()) {
            return;
        }
        permissionConsentDialog.dismiss();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.toString();
        this.iSYsk6K = true;
        SharedHomeVM sharedHomeVM = this.cYUiV;
        if (sharedHomeVM != null && sharedHomeVM.getDispatchTouchEventLiveData() != null && ((this.cYUiV.getDispatchTouchEventLiveData().getValue() == null || !((Boolean) this.cYUiV.getDispatchTouchEventLiveData().getValue()).booleanValue()) && (this.cYUiV.getDispatchTouchEventLiveData() instanceof androidx.lifecycle.AfGFIA))) {
            if (this.rmtav5sj) {
                this.rmtav5sj = false;
                return super.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.jbJcSKo = motionEvent.getX();
            } else if (action == 1) {
                float x10 = motionEvent.getX();
                this.mC2esWGU = x10;
                if (Math.abs(x10 - this.jbJcSKo) > 2.0f) {
                    ((androidx.lifecycle.AfGFIA) this.cYUiV.getDispatchTouchEventLiveData()).setValue(Boolean.TRUE);
                    this.rmtav5sj = true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void dmQvF(boolean z10) {
        zYSqZs0r(z10, false);
    }

    public final long dtqdTx(boolean z10) {
        LandingScreen landingScreen = M7.U080F.eszJ2B0a.uTIfLNK0().ivfTYNl().getLandingScreen();
        if (landingScreen == null) {
            return 200L;
        }
        if (z10 && landingScreen.getCacheWaitTime() != null) {
            landingScreen.getCacheWaitTime();
            return landingScreen.getCacheWaitTime().longValue();
        }
        if (z10 || landingScreen.getNetworkWaitTime() == null) {
            return 200L;
        }
        landingScreen.getNetworkWaitTime();
        return landingScreen.getNetworkWaitTime().longValue();
    }

    public final void dxmdhl6(String str) {
        if (CPitRVD.aXYSYCVY(getApplicationContext()) != null) {
            if (l9JoL()) {
                zDOLcbc();
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            String strVerQq = verQq();
            if (!TextUtils.isEmpty(strVerQq)) {
                net.one97.paytm.utils.AliKj1I.aXYSYCVY = false;
                boolean zRVUZ0kT = rVUZ0kT();
                Type type = new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.landingpage.activity.AJRMainActivity.19
                }.getType();
                Gson gson = new Gson();
                if (zRVUZ0kT) {
                    HashMap map = (HashMap) gson.fromJson(strVerQq, type);
                    net.one97.paytm.utils.AliKj1I.eszJ2B0a.rJCQt16(map, this);
                    if (map != null) {
                        if (map.containsKey("referral_unique_link")) {
                            arrayList.add("referral");
                        } else {
                            arrayList.add("non-referral");
                        }
                    }
                } else {
                    HashMap map2 = (HashMap) gson.fromJson(strVerQq, type);
                    net.one97.paytm.utils.AliKj1I.eszJ2B0a.bsO5Vo(map2, this, false);
                    if (map2 != null) {
                        if (map2.containsKey("referral_unique_link")) {
                            arrayList.add("referral");
                        } else {
                            arrayList.add("non-referral");
                        }
                    }
                }
                zDOLcbc();
            }
            net.one97.paytm.gtm.LNd998w.iH2Sq1o7(getApplicationContext(), "ReferralAppsFlyer", "af_action_after_login", arrayList, "", "Paytm landing", "growth");
        }
    }

    public final void eKMa02P(Intent intent) {
        boolean zQLLw0g = CPitRVD.eszJ2B0a(getApplicationContext()).qLLw0g(p497q7.SFMiYa.KEY_IS_PRIME, false, false);
        boolean zBsO5Vo = net.one97.paytm.utils.PGzD6265.bsO5Vo(this);
        if ((!GTMLoader.pGHyP().roOlr() && !zQLLw0g) || zBsO5Vo || isFinishing()) {
            eQJA4mG(intent);
        } else {
            OauthModule.n84TFkA9(this, new MY3jR(), new AAnYcst(intent), false, true);
        }
    }

    public void eQ6LSz5a() {
        M7.U080F.eszJ2B0a.bsO5Vo(M7.JQAVH.AJRMainActivity);
    }

    public final void eQJA4mG(Intent intent) {
        OAuthPreferenceHelper.eszJ2B0a.rCZ0V(false);
        net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.nyeBEo(this, CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).qLLw0g(p497q7.SFMiYa.IS_FROM_SIGNUP, false, false), intent != null ? intent.getStringExtra("previous_screen") : "");
    }

    public final void eYV4OT() {
        idA9qq.setValue(String.valueOf(hashCode()));
        idA9qq.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.s6YWl((String) obj);
            }
        });
    }

    public boolean eeNMl() {
        return this.gWHlGdCk;
    }

    public final void eg2JS(int i10) {
        try {
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.dynamic_splash);
            this.lCjgB6Qn = frameLayout;
            if (i10 == 8 && frameLayout != null && frameLayout.getParent() != null) {
                vxViW("finishSplashScreen() called removing splash from parent");
                ((ViewGroup) this.lCjgB6Qn.getParent()).removeView(this.lCjgB6Qn);
                this.lCjgB6Qn = null;
            }
            View view = this.lCjgB6Qn;
            if (view != null) {
                view.setVisibility(i10);
            }
        } catch (Error e10) {
            vxViW("finishSplashScreen() can not remove as error occurred " + e10);
        } catch (IllegalArgumentException e11) {
            vxViW("finishSplashScreen() can not remove as IllegalArgumentException occurred " + e11);
        } catch (Exception e12) {
            vxViW("finishSplashScreen() can not remove as exception occurred " + e12);
        }
    }

    public void egPsQi(Context context, String str, net.one97.paytm.deeplink.Jg4Z0Io9 jg4Z0Io9) {
        p745yi.MY3jR.eLbhX59K(context, str, jg4Z0Io9);
    }

    public final void f5ULtAb() {
        if (CJRSplashInitLib.getInstance().isNativeSdkAppInvoke()) {
            return;
        }
        CJRSplashInitLib.getInstance().onContainerReady(this, getIntent());
    }

    public final /* synthetic */ Unit fHcjTPEy(C6.AAnYcst aAnYcst, com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
        mEK9Xv(aAnYcst);
        return null;
    }

    public final /* synthetic */ void fXhhr6w() {
        this.qLTwSRg.osx7Pl0E();
    }

    public final void fqMRXWn() {
        String str;
        String strELbhX59K = p497q7.BgOcqi.eLbhX59K(getApplicationContext());
        if (strELbhX59K.equalsIgnoreCase("en")) {
            str = "ENGLISH";
        } else if (strELbhX59K.equalsIgnoreCase("hi")) {
            str = "HINDI";
        } else if (strELbhX59K.equalsIgnoreCase("ta") || strELbhX59K.equalsIgnoreCase("te")) {
            str = "TAMIL";
        } else if (strELbhX59K.equalsIgnoreCase("kn")) {
            str = "KANNADA";
        } else if (strELbhX59K.equalsIgnoreCase("pa")) {
            str = "PUNJABI";
        } else if (strELbhX59K.equalsIgnoreCase("mr")) {
            str = "MARATHI";
        } else if (strELbhX59K.equalsIgnoreCase("gu")) {
            str = "GUJARATI";
        } else if (strELbhX59K.equalsIgnoreCase("bn")) {
            str = "BANGALI";
        } else {
            strELbhX59K.equalsIgnoreCase("en_US");
            str = "ENGLISH";
        }
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_KEY_USER_ACCOUNT_LANGUAGE, str);
            map.put("dimension58", str);
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_KEY_USER_ACCOUNT_SELECT_LANGUGAGE, map, getApplicationContext());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void frcMSIWS() {
        this.unpHX = true;
        net.one97.paytm.deeplink.AL02fFI aL02fFI = net.one97.paytm.deeplink.AL02fFI.eszJ2B0a;
        if (aL02fFI.eLbhX59K() != null) {
            aL02fFI.eLbhX59K().logoutBank();
        }
        cHqesYC();
    }

    public final void gPR8wSDL() {
        waq9tYt(new Runnable() { // from class: net.one97.paytm.landingpage.activity.QChIE25g
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.hjl7J();
            }
        });
    }

    public final /* synthetic */ void gQPRgpV() {
        fdmP9GD();
    }

    public final /* synthetic */ void gVPJ4(CJRUserInfoV2 cJRUserInfoV2) {
        net.one97.paytm.common.utils.LNd998w.INSTANCE.resetUserDetailV2CachedTime(this);
        net.one97.paytm.utils.PGzD6265.fk0tr(cJRUserInfoV2, this);
        p601tl.LNd998w.qLLw0g(cJRUserInfoV2, this);
    }

    public final Fragment getCurrentFragment() {
        try {
            ViewPager viewPager = this.jac3rpKK;
            if (viewPager == null || viewPager.getCurrentItem() < 0 || !(this.jac3rpKK.getAdapter() instanceof androidx.fragment.app.AfGFIA)) {
                return null;
            }
            return ((androidx.fragment.app.AfGFIA) this.jac3rpKK.getAdapter()).getItem(this.jac3rpKK.getCurrentItem());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return AJRMainActivity.class.getSimpleName();
    }

    public final void gkH7cc5() {
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg("launch_trace", "home_launch_flow", vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{D7.MY3jR.PULSE, D7.MY3jR.HAWKEYE}), "/"));
        this.wF4dOnYr = rfq3aa8AXYSYCVY;
        rfq3aa8AXYSYCVY.uYRSwDm("activity_start_to_home_init", 1000L);
        IGWlX.eszJ2B0a.eszJ2B0a(this.wF4dOnYr);
    }

    public final /* synthetic */ void gqSXcI(String str, String str2) {
        net.one97.paytm.homepage.fragment.Lx1jI lx1jIDUI84 = ((Jd.AAnYcst) this.jac3rpKK.getAdapter()).dUI84();
        Objects.toString(lx1jIDUI84);
        if (lx1jIDUI84 != null) {
            if (net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.m7KrVcu(str) != -1) {
                lKnpM7O();
            }
            lx1jIDUI84.bglEEIR(str2, str);
        }
    }

    public final void gwhB7FAW() {
        p443oe.LNd998w lNd998w;
        if (!KeEzd6Yp.zDWsfFRp() || (lNd998w = this.iAc5tE) == null) {
            return;
        }
        lNd998w.qLLw0g();
    }

    public final void h0P4LE() {
        Boolean bool = (Boolean) this.cYUiV.getIsAdsSplashFinished().getValue();
        if (bool == null || !bool.booleanValue()) {
            this.cYUiV.getIsAdsSplashFinished().setValue(Boolean.TRUE);
        }
    }

    public final boolean hKDYFgjB() {
        if (getIntent() == null || getIntent().getData() == null) {
            return false;
        }
        return getIntent().getData().toString().contains("af_dp") || getIntent().getData().toString().contains("referral_unique_link") || getIntent().getData().toString().contains("xCTH");
    }

    public final void hRM5qm3() {
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg("launch_trace", "launch_render", vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{D7.MY3jR.FIREBASE}), "/"));
        this.fUgw8K = rfq3aa8AXYSYCVY;
        rfq3aa8AXYSYCVY.uTIfLNK0("appLaunch_render");
    }

    public boolean hTBFqFPh() {
        ViewPager viewPager = this.jac3rpKK;
        return viewPager != null && viewPager.getCurrentItem() == 0;
    }

    public final void hb3ZhO() {
        String strZ3luKc = p497q7.LNd998w.z3luKc(this);
        String networkOperatorName = ((TelephonyManager) getSystemService(p524r4.HicDZW.KEY_PHONE)).getNetworkOperatorName();
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_EVENT_NETWROK_TYPE, strZ3luKc);
            map.put(Ac.RFQ3AA8.GTM_EVENT_NETWROK_PROVIDER_NAME, networkOperatorName);
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_NETWORK_INFO_ON_FIRST_LAUNCH, map, getApplicationContext());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final /* synthetic */ void hjl7J() {
        if (this.sKXAQ1t) {
            return;
        }
        this.sKXAQ1t = true;
        net.one97.paytm.home.LNd998w lNd998w = net.one97.paytm.home.LNd998w.eszJ2B0a;
        lNd998w.gA0EO(this);
        lNd998w.jAM6dcNA(this);
    }

    public void i73tA(Item item) {
        if (item.getCustomProperties() == null) {
            return;
        }
        CPitRVD.eszJ2B0a(this).eImdmIyv("key_sms_sf_enable_fraud_detection", Boolean.parseBoolean(String.valueOf(item.getCustomProperties().get("enableFraudDetection"))), false);
    }

    public final boolean iQdQxA(Intent intent) {
        Uri uri;
        String queryParameter;
        if (intent != null && !intent.getBooleanExtra(p497q7.SFMiYa.WAS_LAUNCHED_FROM_RECENT, false) && !isFinishing()) {
            boolean booleanExtra = intent.getBooleanExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, false);
            String stringExtra = intent.getStringExtra("urlToCheck");
            if (stringExtra != null && !stringExtra.isEmpty()) {
                this.fuOP47Cb = true;
                if (stringExtra.equals("paytmmp://homepage_primary")) {
                    this.fuOP47Cb = false;
                }
            }
            net.one97.paytm.deeplink.AXWzg4r.MY3jR mY3jRRjljd6i = net.one97.paytm.deeplink.AXWzg4r.rjljd6i(intent, getReferrer(), true);
            String strAXYSYCVY = mY3jRRjljd6i.aXYSYCVY();
            net.one97.paytm.deeplink.AXWzg4r.ivfTYNl(this, !TextUtils.isEmpty(stringExtra) ? stringExtra : intent.getDataString(), mY3jRRjljd6i, "AJRMainActivity", "unknown_new_intent".equals(mY3jRRjljd6i.eszJ2B0a()) ? "new_intent" : "fresh");
            net.one97.paytm.deeplink.AXWzg4r.q1ORKN(this, intent, strAXYSYCVY);
            net.one97.paytm.deeplink.AXWzg4r.q1ORKN(this, getIntent(), strAXYSYCVY);
            if (booleanExtra) {
                this.fuOP47Cb = true;
                if (getIntent().getExtras() == null || intent.getExtras().getBundle(p497q7.SFMiYa.NOTIFICATION_BUNDLE) == null) {
                    return false;
                }
                Bundle bundle = intent.getExtras().getBundle(p497q7.SFMiYa.NOTIFICATION_BUNDLE);
                bundle.putBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
                bundle.putString(p497q7.SFMiYa.EXTRA_REFERRER, strAXYSYCVY);
                String stringExtra2 = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                if (stringExtra2 != null) {
                    bundle.putString("android.intent.extra.REFERRER_NAME", stringExtra2);
                }
                bundle.putBoolean(p497q7.SFMiYa.KEY_DEEPLINK_IS_INTERNAL, true);
                bundle.putString("ORIGINAL_URL", intent.getDataString());
                return net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, null, bundle);
            }
            if (TextUtils.isEmpty(stringExtra) || stringExtra.contains("af_dp") || stringExtra.contains("af_web_id") || (uri = Uri.parse(stringExtra.replace(Typography.dollar, Typography.amp))) == null) {
                return false;
            }
            try {
                queryParameter = uri.getQueryParameter("url");
            } catch (UnsupportedOperationException e10) {
                e10.getMessage();
                queryParameter = "";
            }
            if (!TextUtils.isEmpty(queryParameter) && !p497q7.Lx1jI.e6rmnLZn(GTMLoader.pGHyP().mnnFu(), queryParameter, this)) {
                return false;
            }
            if (intent.hasExtra("app_shortcut_title")) {
                AppShortcuts.dUI84(intent.getStringExtra("app_shortcut_title"));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
            bundle2.putString(p497q7.SFMiYa.EXTRA_REFERRER, strAXYSYCVY);
            String stringExtra3 = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
            if (stringExtra3 != null) {
                bundle2.putString("android.intent.extra.REFERRER_NAME", stringExtra3);
            }
            if (intent.hasExtra("mobile")) {
                bundle2.putString("mobile", intent.getStringExtra("mobile"));
            }
            if (!stringExtra.isEmpty() && !stringExtra.contains(p497q7.SFMiYa.KEY_DEEPLINK_IS_INTERNAL_PARAM)) {
                bundle2.putBoolean(p497q7.SFMiYa.KEY_DEEPLINK_IS_INTERNAL, false);
            }
            if (!TextUtils.isEmpty(intent.getDataString())) {
                bundle2.putString("ORIGINAL_URL", intent.getDataString());
            }
            return net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, stringExtra, bundle2);
        }
        return false;
    }

    public final boolean ii763sXT(Intent intent) {
        Objects.toString(getIntent());
        Intent splashIntent = CJRSplashInitLib.getInstance().getSplashIntent(this, intent);
        if (splashIntent != null) {
            setIntent(splashIntent);
        }
        return iQdQxA(intent);
    }

    public final void ilErYR() {
        vxViW("runAdsFinishRunnableList() called " + this.fl0uGCpi.size());
        for (int i10 = 0; i10 < this.fl0uGCpi.size(); i10++) {
            Runnable runnable = (Runnable) this.fl0uGCpi.get(i10);
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void initializeUI() {
        gwhB7FAW();
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public boolean isAppLaunchingActivity() {
        return true;
    }

    public final void izL1tQ93() {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(getApplicationContext());
        boolean z10 = Build.VERSION.SDK_INT >= 33;
        boolean zELbhX59K = com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.POST_NOTIFICATIONS");
        boolean zYx4qN1St = yx4qN1St(aAnYcstEszJ2B0a);
        if (!z10 || zELbhX59K || zYx4qN1St || this.p6iT88D || this.fuOP47Cb) {
            return;
        }
        uIJsixdt(aAnYcstEszJ2B0a);
    }

    public boolean jMuFaJ(String str) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(Long.valueOf(str).longValue());
        calendar.add(5, GTMLoader.pGHyP().mVdmkF());
        return Calendar.getInstance().getTimeInMillis() >= calendar.getTimeInMillis();
    }

    public final /* synthetic */ void k3ZBqHt3() {
        fdmP9GD();
    }

    public final boolean k5jtefQd() {
        boolean z10;
        if (hKDYFgjB()) {
            Bi.LNd998w.eszJ2B0a.mTWLV(Bi.LNd998w.MY3jR.SMARTLINK);
            vxViW("getAppLaunchFlow(): Setting Launch FLow Name to SMARTLINK");
            z10 = false;
        } else {
            Bi.LNd998w.eszJ2B0a.mTWLV(Bi.LNd998w.MY3jR.ICON);
            vxViW("getAppLaunchFlow(): Setting Launch FLow Name to ICON");
            z10 = true;
        }
        if (!KPH7ZX6.eLbhX59K(getIntent()) || getIntent() == null) {
            return z10;
        }
        if (getIntent().hasExtra("app_shortcut_title")) {
            Bi.LNd998w.eszJ2B0a.mTWLV(Bi.LNd998w.MY3jR.SHORTCUT);
            vxViW("getAppLaunchFlow(): Setting Launch FLow Name to shortcut");
            return false;
        }
        if (getIntent().getBooleanExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, false)) {
            Bi.LNd998w.eszJ2B0a.mTWLV(Bi.LNd998w.MY3jR.NOTIFICATION);
            vxViW("getAppLaunchFlow(): Setting Launch FLow Name to NOTIFICATION");
            return false;
        }
        Bi.LNd998w.eszJ2B0a.mTWLV(Bi.LNd998w.MY3jR.DEEPLINK);
        vxViW("getAppLaunchFlow(): Setting Launch FLow Name to DEEPLINK");
        return false;
    }

    public final void kNsovV() {
        if (p497q7.LNd998w.iQPti(this)) {
            C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(getApplicationContext());
            if (aAnYcstEszJ2B0a.qLLw0g(p497q7.SFMiYa.KEY_SHOULD_POSTCARD_FETCHED, true, false)) {
                aAnYcstEszJ2B0a.eImdmIyv(p497q7.SFMiYa.KEY_SHOULD_POSTCARD_FETCHED, false, false);
            }
        }
    }

    public void kizXFy(Boolean bool, Boolean bool2, Boolean bool3) {
        if (bool2.booleanValue() || CJRJarvisApplication.getAppContext().getShowCollectPopup()) {
            try {
                net.one97.paytm.utils.ZnYtB8l.osx7Pl0E(this, this, bool.booleanValue(), nXpFZpm(), bool3.booleanValue());
            } catch (LinkageError unused) {
            }
        }
    }

    public final Map l67YuttP(Object obj) {
        try {
            if (obj instanceof Map) {
                return (Map) obj;
            }
        } catch (ClassCastException unused) {
        }
        return new HashMap();
    }

    public final boolean l9JoL() {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(getApplicationContext());
        if (aAnYcstEszJ2B0a != null) {
            String strBsO5Vo = aAnYcstEszJ2B0a.bsO5Vo("h5_referral_unique_link", "", false);
            String strBsO5Vo2 = aAnYcstEszJ2B0a.bsO5Vo("login_referral_tag", "", false);
            String strBsO5Vo3 = aAnYcstEszJ2B0a.bsO5Vo("login_referral_code", "", false);
            if (!TextUtils.isEmpty(strBsO5Vo)) {
                net.one97.paytm.utils.AliKj1I.eszJ2B0a.eImdmIyv(this, strBsO5Vo, "H5", "h5_referral_unique_link", false, "Paytm", "");
                return true;
            }
            if (!TextUtils.isEmpty(strBsO5Vo2) && !TextUtils.isEmpty(strBsO5Vo3)) {
                net.one97.paytm.utils.AliKj1I.eszJ2B0a.c1pvtY(this, strBsO5Vo2, strBsO5Vo3);
                return true;
            }
        }
        return false;
    }

    public final void lF33E(Boolean bool) {
        M7.U080F u080f = M7.U080F.eszJ2B0a;
        u080f.nyeBEo(new M7.RFQ3AA8() { // from class: net.one97.paytm.landingpage.activity.O0DWnU
            @Override // M7.RFQ3AA8
            public final void eszJ2B0a() {
                this.eszJ2B0a.yCg4C59z();
            }
        });
        if (u080f.rtsRj()) {
            yCg4C59z();
        } else {
            this.xDFeab8G.postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.QLaNltKD
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.hmKWj3();
                }
            }, dtqdTx(bool.booleanValue()));
        }
    }

    public final boolean lJbmTkk() {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(getApplicationContext());
        boolean zQLLw0g = aAnYcstEszJ2B0a.qLLw0g(p497q7.SFMiYa.INSTALL_REFERRER, false, false);
        if (zQLLw0g) {
            aAnYcstEszJ2B0a.eImdmIyv(p497q7.SFMiYa.INSTALL_REFERRER, false, true);
        }
        return (zQLLw0g || p497q7.LNd998w.iQPti(getApplicationContext())) ? false : true;
    }

    public final void lKnpM7O() {
        if (this.jac3rpKK.getCurrentItem() != 0) {
            this.jac3rpKK.setCurrentItem(0, true);
        }
    }

    public final void lZ5kd() {
        this.dUMDR3.zDWsfFRp(Qa.Bv3FS.rjljd6i(new Callable() { // from class: net.one97.paytm.landingpage.activity.I1KGSb0S
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.njNibPNp.lJbmTkk());
            }
        }).oyaOvpOs(p014ab.MY3jR.zDWsfFRp()).q1ORKN(Pa.AAnYcst.zDWsfFRp()).mTWLV(new Ta.LNd998w() { // from class: net.one97.paytm.landingpage.activity.UjGBKKw
            @Override // Ta.LNd998w
            public final void accept(Object obj) {
                this.njNibPNp.aDOYv((Boolean) obj);
            }
        }));
    }

    public final void lgDOB() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("email_updated");
        aedbszp.MY3jR.aXYSYCVY(this.jjhZYMmG).eLbhX59K(this.uvpAZ, intentFilter);
    }

    public final void loOdI(String str) {
        if (str.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_SCAN)) {
            ofGNXQ6U();
            return;
        }
        if (str.equalsIgnoreCase("bank")) {
            vxfwH();
        } else if (!"mall".equalsIgnoreCase(str) && "updates".equalsIgnoreCase(str)) {
            y2LsG();
        }
    }

    public final /* synthetic */ void m4NIP(Boolean bool) {
        this.n9X1Hwmn.bsO5Vo(bool.booleanValue());
    }

    public final void m8HD8Uh() {
        CPitRVD.eszJ2B0a(this).eImdmIyv("isScrCapOn", GTMLoader.pGHyP().mK94T("isScrCapOn", false), false);
    }

    public final /* synthetic */ Unit mCGnzV2j(com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
        ddYrw(hicDZW);
        return null;
    }

    public final void mEK9Xv(final C6.AAnYcst aAnYcst) {
        this.p6iT88D = true;
        qYChtxHu(new Runnable() { // from class: net.one97.paytm.landingpage.activity.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.uQYm2Wum(aAnYcst);
            }
        });
    }

    public final void mJ8rD82V(SharedHomeVM sharedHomeVM, ViewPager viewPager) {
        sharedHomeVM.getSecondaryTabSwipeEnabled().observe(this, new Lx1jI(viewPager));
    }

    public void mQ7QZuNA(boolean z10) {
        if (this.lMYBjm1Z) {
            PDDeeplinkHandler.eszJ2B0a.dUI84(this).zDWsfFRp(z10);
        }
    }

    public void mTWLV(NetworkCustomError networkCustomError) {
        try {
            removeProgressDialog();
            String strMO2eijT = GTMLoader.pGHyP().mO2eijT("min_kyc_status_v3_url");
            if (networkCustomError == null || TextUtils.isEmpty(networkCustomError.getFullUrl()) || !URLUtil.isValidUrl(strMO2eijT) || !networkCustomError.getFullUrl().contains(strMO2eijT)) {
                if (networkCustomError != null) {
                    if (networkCustomError.getMessage() != null) {
                        networkCustomError.getMessage();
                    }
                    if (!TextUtils.isEmpty(networkCustomError.getMessage()) && (networkCustomError.getMessage().equalsIgnoreCase("410") || networkCustomError.getMessage().equalsIgnoreCase("401"))) {
                        net.one97.paytm.utils.UvR31Td.uTIfLNK0(this, networkCustomError, AJRMainActivity.class.getName(), null, false);
                    } else if (networkCustomError.getMessage() != null && !net.one97.paytm.utils.UvR31Td.ivfTYNl(this, networkCustomError)) {
                        if (networkCustomError.getMessage() == null || !networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
                            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.network_error_heading), getResources().getString(R.string.network_error_message));
                        } else {
                            p497q7.Lx1jI.dalcauvV(this, networkCustomError.getUrl(), "" + networkCustomError.getStatusCode());
                        }
                    }
                }
                zPJpxWz();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void mfomz4e(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            net.one97.paytm.gtm.XbU7b.aXYSYCVY(context, str, str2, str3, str4, str5, str6);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void mr1fTNK(Activity activity, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(this.v89owQ, str);
        Intent intent = new Intent(activity, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("resultant activity_bundle", bundle);
        intent.addFlags(536870912);
        activity.startActivityForResult(intent, 3);
    }

    public final boolean nXpFZpm() {
        CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) getIntent().getSerializableExtra(p497q7.SFMiYa.EXTRA_DEEP_LINK_DATA);
        return (cJRHomePageItem == null || cJRHomePageItem.getDeeplink() == null || !cJRHomePageItem.getDeeplink().startsWith("paytmmp://upi_passbook")) ? false : true;
    }

    public final void nZA6mbkU() {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(getApplicationContext());
        aAnYcstEszJ2B0a.wtGiK9b("appsflyer_map_data", "", false);
        aAnYcstEszJ2B0a.eImdmIyv("af_is_deferred", false, false);
    }

    public final void ncaY0ovd() {
        if (eeNMl()) {
            if (LocaleDBQuery.isToUpdateLangByPush()) {
                ybuvckV();
                return;
            }
            if (this.pl7gz) {
                this.pl7gz = false;
                dmQvF(true);
                return;
            }
            String strELbhX59K = p497q7.BgOcqi.eLbhX59K(this);
            runOnUiThread(new Runnable() { // from class: net.one97.paytm.landingpage.activity.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.ag50RLn1();
                }
            });
            if (TextUtils.isEmpty(strELbhX59K)) {
                return;
            }
            if (!TextUtils.isEmpty(this.tsE7SX) && this.tsE7SX.equalsIgnoreCase(strELbhX59K)) {
                ybuvckV();
            } else {
                oXxpXY();
                dmQvF(true);
            }
        }
    }

    public final void nixfT0() {
        View view = this.vuQglJb;
        if (view != null) {
            this.njNibPNp.removeView(view);
            this.vuQglJb = null;
        }
        View mainActivityView = CJRJarvisApplication.getAppContext().getMainActivityView();
        Yc.XbU7b.eszJ2B0a.aXYSYCVY(this, R.attr.surface1, "'home_activity_main -> background_color' @ AJRMainActivity");
        this.zigsCJW.addView(mainActivityView);
        CJRJarvisApplication.getAppContext().resetMainActivityView();
        this.iKLSkMU1 = (FrameLayout) findViewById(R.id.frame_homepage_loading);
        zrwc2M8();
        net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
        if (((Integer) jg4Z0Io9.n84TFkA9().getValue()) != null) {
            zqnm7T(true);
            return;
        }
        showLoader();
        jg4Z0Io9.n84TFkA9().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.Jg4Z0Io9
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.xpUQKT((Integer) obj);
            }
        });
        this.n9X1Hwmn.jAM6dcNA(false);
    }

    public final void o4gzeD() {
        CJRJarvisApplication.isPaytmDarkModeEnabled();
        if (CJRJarvisApplication.isPaytmDarkModeEnabled()) {
            p544rp.MY3jR.eLbhX59K(this, false);
        } else {
            p544rp.MY3jR.eLbhX59K(this, true);
        }
    }

    public final void o5jRF(Intent intent) {
        boolean z10 = false;
        if (intent != null && intent.getBooleanExtra("home_chat_click", false)) {
            z10 = true;
        }
        this.rVVCuD = z10;
    }

    public void oBgel() {
        if (!this.rNBr2J6) {
            this.rNBr2J6 = true;
            Toast.makeText(this, getString(R.string.press_again_to_close), 0).show();
            return;
        }
        HomeUtils.INSTANCE.resetLiveData();
        CJRJarvisApplication.getAppContext().setExitFromDoublePress(true);
        CJRJarvisApplication.getAppContext().setUtmData(null);
        net.one97.paytm.upi.ItX6BnZf.eszJ2B0a = false;
        net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.sVizei(-1L);
        ContactsSdk.INSTANCE.unRegisterContactObserver();
        super.onBackPressed();
    }

    public final void oOerG9Fl() {
        net.one97.paytm.upi.QChIE25g.zDWsfFRp().yxejkub();
    }

    public final /* synthetic */ void oUtADv(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        o4gzeD();
    }

    public final void oXxpXY() {
        androidx.viewpager.widget.MY3jR adapter;
        ViewPager viewPager = this.jac3rpKK;
        if (viewPager == null || (adapter = viewPager.getAdapter()) == null || !(adapter instanceof Jd.AAnYcst)) {
            return;
        }
        Fragment item = ((Jd.AAnYcst) adapter).getItem(0);
        if (item != null && (item instanceof SFHomeFragment)) {
            ((SFHomeFragment) item).ndr3tYv(true);
        }
        if (item == null || !(item instanceof net.one97.paytm.homepage.fragment.Lx1jI)) {
            return;
        }
        ((net.one97.paytm.homepage.fragment.Lx1jI) item).qCGxj(true);
    }

    public final /* synthetic */ void oc8Tbfa(Intent intent) {
        kbvYIwF();
        finish();
        startActivity(intent);
        overridePendingTransition(0, 0);
    }

    public final /* synthetic */ Boolean odQfI1(com.paytm.eventflux.sdk.MY3jR mY3jR) {
        Objects.toString(mY3jR);
        Objects.toString(mY3jR.eszJ2B0a());
        if (mY3jR.eszJ2B0a() instanceof DarkModeEventModel) {
            ((DarkModeEventModel) mY3jR.eszJ2B0a()).getIsDark();
            CJRJarvisApplication.isPaytmDarkModeEnabled();
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.landingpage.activity.RkdvoZ
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.uwVTjyq();
                }
            });
        }
        return Boolean.TRUE;
    }

    public final void odvXYK9(Boolean bool, Boolean bool2, FragmentManager fragmentManager) {
        FJRProfileVerifyBottomsheet fJRProfileVerifyBottomsheet = new FJRProfileVerifyBottomsheet();
        if (fJRProfileVerifyBottomsheet.isVisible() || bool2.booleanValue() || fragmentManager == null) {
            return;
        }
        fJRProfileVerifyBottomsheet.show(fragmentManager, "verify_profile");
    }

    public void ofGNXQ6U() {
        p740yc.RFQ3AA8.aXYSYCVY().zPJpxWz();
        Intent intentEszJ2B0a = net.one97.paytm.scanner.utils.GU39Hcg.eszJ2B0a.eszJ2B0a(this);
        intentEszJ2B0a.putExtra("scan_only", true);
        intentEszJ2B0a.putExtra("TRIGGER", "MIDDLE_SCAN");
        startActivity(intentEszJ2B0a);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Bundle extras;
        ViewPager viewPager;
        net.one97.paytm.homepage.fragment.Lx1jI lx1jIDUI84;
        Intent intent2;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 2001) {
            net.one97.paytm.utils.AliKj1I.aXYSYCVY = false;
            if (i11 != -1) {
                zDOLcbc();
                if (this.e6J7pX != null && r3XKhbvb()) {
                    finish();
                    startActivity(this.e6J7pX);
                    return;
                } else {
                    if (i11 == 0) {
                        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this, "verify_app_lock", "back_clicked", null, null, "/verify_app_lock", "oauth", null);
                    }
                    finish();
                    return;
                }
            }
            OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this, "verify_app_lock", "app_lock_verified", null, null, "/verify_app_lock", "oauth", null);
            if (KPH7ZX6.ivfTYNl(getIntent()) && ii763sXT(getIntent())) {
                veWbWp();
                this.j22Ow9vN = false;
            } else {
                dNJwzjp3();
                this.j22Ow9vN = true;
            }
            h0P4LE();
            if (hKDYFgjB()) {
                dxmdhl6("appLock");
                return;
            }
            return;
        }
        if (i10 == 7000 && i11 == -1 && (intent2 = this.fhDfH) != null) {
            iQdQxA(intent2);
            this.fhDfH = null;
        }
        if (CJRSplashInitLib.getInstance().isPaywithPaytmRequestCode(i10)) {
            setResult(-1, intent);
            finish();
        } else if (CJRSplashInitLib.getInstance().isPayWithPaytmSignInRequestCode(i10)) {
            if (p497q7.LNd998w.iQPti(getApplicationContext())) {
                if (getIntent() != null) {
                    CJRSplashInitLib.getInstance().sendAppInvokeLoginEvent(getIntent(), this, SDKConstants.AI_LOGIN_SCREEN);
                }
                CJRSplashInitLib.getInstance().openPaymentActivity(this, getIntent());
            } else {
                setResult(-1, intent);
                finish();
            }
        } else if (CJRSplashInitLib.getInstance().isPaywithDeepLinkSignInRequestCode(i10)) {
            if (p497q7.LNd998w.iQPti(getApplicationContext())) {
                CJRSplashInitLib.getInstance().deepLinkHandel(this, getIntent());
            } else {
                setResult(-1, intent);
                finish();
            }
        } else if (CJRSplashInitLib.getInstance().isPaywithNativeSDKRequestCode(i10) && intent != null) {
            Intent intent3 = new Intent();
            String str = SDKConstants.RESPONSE;
            intent3.putExtra(str, intent.getStringExtra(str));
            intent3.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, intent.getStringExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message));
            setResult(i11, intent3);
            finish();
        } else if (i10 == 5554) {
            ((LeftFlyoutSharedViewModel) this.rIHX3).pRC4y(i11 != -1);
            OAuthPreferenceHelper.eszJ2B0a.gOqrBax(i11 != -1);
            net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.yiLiUsMh(i11 != -1, true, true);
        } else if (i10 == 5556 || i10 == 2003) {
            ((LeftFlyoutSharedViewModel) this.rIHX3).pRC4y(i11 == -1);
        } else if (i10 == 5555 || i10 == 2002) {
            ((LeftFlyoutSharedViewModel) this.rIHX3).pRC4y(i11 == -1);
        }
        if (i10 == 233 || i10 == 111) {
            rXpArQh();
            if (!this.xKNXp && i11 == -1) {
                net.one97.paytm.homepage.helper.N1vNRFSd n1vNRFSdJdF33N = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.jdF33N();
                net.one97.paytm.homepage.helper.LNd998w lNd998w = net.one97.paytm.homepage.helper.LNd998w.INIT_HOME_API_CALL;
                net.one97.paytm.network.SFMiYa sFMiYa = net.one97.paytm.network.SFMiYa.eszJ2B0a;
                n1vNRFSdJdF33N.eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(lNd998w, p497q7.SFMiYa.URL_TYPE_MAIN));
            }
            dNJwzjp3();
            if (i11 == -1) {
                this.rpQQ1bZ = true;
                OAuthPreferenceHelper.eszJ2B0a.rCZ0V(true);
                eKMa02P(intent);
                izL1tQ93();
                CPitRVD.eszJ2B0a(this.jjhZYMmG).nyeBEo("last_login_ts", System.currentTimeMillis(), true);
            }
            if (i11 == -1) {
                dxmdhl6("normal");
            } else {
                zDOLcbc();
            }
        }
        if (intent != null && intent.getExtras() != null && intent.getExtras().getBoolean("isLeftNavSessionTimeout") && this.qLTwSRg != null) {
            this.xDFeab8G.postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.FsJiNjAN
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.fXhhr6w();
                }
            }, 2000L);
        }
        if (i10 == 800 && i11 == -1) {
            this.iAc5tE.c1pvtY(false);
            this.iAc5tE.oyaOvpOs();
            return;
        }
        int iZDWsfFRp = K7.AAnYcst.eszJ2B0a.zDWsfFRp(this);
        if (i11 == -1 && iZDWsfFRp == -1) {
            this.iAc5tE.uYRSwDm();
        }
        if (i10 == 5123 && i11 == -1) {
            vxfwH();
        }
        if (i10 == 115) {
            try {
                if (this.egwiL == 1) {
                    Intent intent4 = new Intent("channels_location");
                    intent4.putExtra(CJRWalletConstants.REQUEST_CODE, i10);
                    intent4.putExtra(SDKConstants.GA_KEY_RESULT_CODE, i11);
                    aedbszp.MY3jR.aXYSYCVY(this.jjhZYMmG).zDWsfFRp(intent4);
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (1006 == i10) {
            if (i11 != 0 && i11 != -1) {
                Vd.U080F.mTWLV(this, this.tEbMphw);
            }
            Vd.U080F.eImdmIyv(i11, this);
        }
        if (i10 == 9856 && i11 == -1) {
            vxfwH();
        }
        if (3 == i10 && i11 == 0 && (viewPager = this.jac3rpKK) != null && viewPager.getAdapter() != null && (this.jac3rpKK.getAdapter() instanceof Jd.AAnYcst) && (lx1jIDUI84 = ((Jd.AAnYcst) this.jac3rpKK.getAdapter()).dUI84()) != null) {
            if ("referral".equals(((Nd.N1vNRFSd) net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.ceTXybVl().get(lx1jIDUI84.getCurrentPosition())).getUrlType())) {
                lx1jIDUI84.bglEEIR("homepage", "paytmmp://homepage_primary");
            }
        }
        if (i11 != -1) {
            return;
        }
        if (i10 == 3) {
            this.cYUiV.getReloadAfterReloginLiveData().postValue(Boolean.TRUE);
            if (intent != null && intent.hasExtra("isCallIntegrityAPI") && intent.getBooleanExtra("isCallIntegrityAPI", false) && p497q7.Lx1jI.ywA25jds(this) && Q5.AAnYcst.eszJ2B0a.dUI84(getApplicationContext())) {
                OauthModule.zDWsfFRp(getSupportFragmentManager(), new WeakReference(this), 0);
            }
        }
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 100 || i10 == 200 || i10 == 201 || i10 == 202 || i10 == 4 || i10 == 500 || i10 == 205 || i10 == 7) {
            if (this.egwiL == 1 && getCurrentFragment() != null) {
                getCurrentFragment().onActivityResult(i10, -1, intent);
            }
            if (intent == null || intent.getExtras() == null || TextUtils.isEmpty(intent.getExtras().getString(this.v89owQ))) {
                return;
            }
            dxmdhl6("relogin");
            return;
        }
        if (i10 != 3116 || intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String string = extras.containsKey("QR_result") ? extras.getString("QR_result") : "";
        if (TextUtils.isEmpty(string)) {
            return;
        }
        Ec.MY3jR.eszJ2B0a().openEAS(this, string, extras.getBoolean("isGalleryScan", false), Long.valueOf(extras.getLong("payClickTime")), extras.getBoolean("isMidScan", false), Long.valueOf(extras.getLong("tScanTime")), extras.getBoolean("isProprietaryQrScan", false), extras.getBoolean("isFromFragment", false), 0L, extras.getBoolean("isPaytmMerchant", false), "");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment currentFragment = getCurrentFragment();
        DrawerLayout drawerLayout = this.njNibPNp;
        if (drawerLayout != null && drawerLayout.wtGiK9b(8388611)) {
            p502qd.LNd998w lNd998w = this.qLTwSRg;
            if (lNd998w != null) {
                lNd998w.dUI84();
            }
            this.njNibPNp.zDWsfFRp(8388611);
            return;
        }
        if (!(currentFragment instanceof ChatInitFragment) || ((ChatInitFragment) currentFragment).tGEOvI2()) {
            ViewPager viewPager = this.jac3rpKK;
            if (viewPager != null && viewPager.getCurrentItem() != 0) {
                this.jac3rpKK.setCurrentItem(0, true);
            } else {
                if ((currentFragment instanceof net.one97.paytm.homepage.fragment.Lx1jI) && ((net.one97.paytm.homepage.fragment.Lx1jI) currentFragment).onBackPressed()) {
                    return;
                }
                oBgel();
            }
        }
    }

    @Override // net.one97.paytm.landingpage.activity.HomeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        VMRunner.invoke("yCdGkxEE3b5dYMEa", new Object[]{this, bundle});
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        toString();
        Ra.AAnYcst aAnYcst = this.dUMDR3;
        if (aAnYcst != null) {
            aAnYcst.ivfTYNl();
        }
        Handler handler = this.mMP995;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.xDFeab8G;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        Handler handler3 = this.kTQyJgB;
        if (handler3 != null) {
            handler3.removeCallbacksAndMessages(null);
        }
        if (this.qfNLGfG != null) {
            this.qfNLGfG = null;
        }
        aedbszp.MY3jR.aXYSYCVY(this.jjhZYMmG).osx7Pl0E(this.jMJwZ);
        aedbszp.MY3jR.aXYSYCVY(this.jjhZYMmG).osx7Pl0E(this.uvpAZ);
        net.one97.paytm.deeplink.AL02fFI aL02fFI = net.one97.paytm.deeplink.AL02fFI.eszJ2B0a;
        if (aL02fFI.eLbhX59K() != null) {
            aL02fFI.eLbhX59K().logoutBank();
        }
        NetworkApiUtils.performCleanup();
        NetworkDispatcher.performCleanup();
        p497q7.SFMiYa.firstDealsCloseTime = 0.0d;
        if (this.pLwVUFgf != null) {
            getLifecycle().zDWsfFRp(this.pLwVUFgf);
        }
        this.n9X1Hwmn = null;
        CJRSplashInitLib.clear();
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).osx7Pl0E(this.cb8NZGY);
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).osx7Pl0E(this.v8p4FNN);
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).osx7Pl0E(this.i1TWm);
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).osx7Pl0E(this.kZTVc);
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).osx7Pl0E(this.s7zrvy2V);
        net.one97.paytm.profilecard.viewmodel.MY3jR.zPJpxWz.eszJ2B0a(getApplication()).mTWLV();
        net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a.osx7Pl0E();
        InternetSpeed11.INSTANCE.unregisterConnectionChangedListener();
        Bi.LNd998w.eszJ2B0a.rJCQt16("HOT");
        Op.RFQ3AA8.njNibPNp.rjljd6i();
        Op.XbU7b.njNibPNp.rjljd6i();
        super.onDestroy();
    }

    @Override // net.one97.paytm.landingpage.activity.HomeBaseActivity, androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
    public void onDrawerClosed(View view) {
        super.onDrawerClosed(view);
        if (this.cYUiV == null) {
            this.cYUiV = (SharedHomeVM) new KpPYc30(this).eszJ2B0a(SharedHomeVM.class);
        }
        this.cYUiV.aaT6EaG(true);
        this.cYUiV.cS1hSU(true);
    }

    @Override // net.one97.paytm.landingpage.activity.HomeBaseActivity, androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
    public void onDrawerOpened(View view) {
        super.onDrawerOpened(view);
        if (this.cYUiV == null) {
            this.cYUiV = (SharedHomeVM) new KpPYc30(this).eszJ2B0a(SharedHomeVM.class);
        }
        this.cYUiV.aaT6EaG(false);
        this.cYUiV.cS1hSU(false);
        if (this.n9X1Hwmn == null) {
            this.n9X1Hwmn = CJRJarvisApplication.getHomeCommunicator();
        }
        this.n9X1Hwmn.sMxPLer(false);
        net.one97.paytm.pps.XR9Xco.eszJ2B0a("QA DRAWER TEST START (MainActivity)");
        net.one97.paytm.pps.XR9Xco.eLbhX59K("Step A: warm-up init via ensureInitializedOnLaunch");
        net.one97.paytm.pps.Jg4Z0Io9.c1pvtY();
        net.one97.paytm.pps.XR9Xco.eLbhX59K("Step B: sign test via getRequestSigned");
        zMO5wV();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        DrawerLayout drawerLayout;
        super.onNewIntent(intent);
        toString();
        net.one97.paytm.utils.AliKj1I.aXYSYCVY = false;
        if (r3XKhbvb()) {
            this.e6J7pX = intent;
        }
        if (isFinishing()) {
            startActivity(intent);
            return;
        }
        net.one97.paytm.deeplink.AXWzg4r.MY3jR mY3jRELbhX59K = net.one97.paytm.deeplink.AXWzg4r.eLbhX59K(intent);
        net.one97.paytm.deeplink.AXWzg4r.q1ORKN(this, intent, mY3jRELbhX59K.aXYSYCVY());
        Intent splashIntent = CJRSplashInitLib.getInstance().getSplashIntent(this, intent);
        if (splashIntent != null) {
            net.one97.paytm.deeplink.AXWzg4r.q1ORKN(this, splashIntent, mY3jRELbhX59K.aXYSYCVY());
            setIntent(splashIntent);
        }
        if (Objects.equals(intent.getAction(), "expand_dark_mode_shutter")) {
            yxYvjLW();
            zYX19F2d();
        }
        if (intent.getData() != null && (intent.getData().toString().contains("p.paytm.me") || intent.getData().toString().contains("paytm.onelink.me"))) {
            AppsFlyerLib.getInstance().performOnDeepLinking(getIntent(), this);
        }
        if (intent.getBooleanExtra("key_restart_AjrMainActivity", false)) {
            dmQvF(false);
        }
        if (intent.getBooleanExtra("open_hamburger", false)) {
            if (this.qLTwSRg == null) {
                this.qLTwSRg = new p502qd.LNd998w(this);
            }
            try {
                Objects.toString(this.qLTwSRg);
                if (this.njNibPNp != null) {
                    if (this.cYUiV == null) {
                        zrwc2M8();
                    }
                    this.cYUiV.hOufK(true);
                    this.njNibPNp.setDrawerLockMode(0);
                }
                this.qLTwSRg.ivfTYNl();
            } catch (Exception e10) {
                e10.getMessage();
            }
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.CWlPQz9u
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.yhHcx();
                }
            }, 500L);
            return;
        }
        if (p497q7.SFMiYa.INTENT_EXTRA_OPEN_DRAWER.equals(intent.getStringExtra(p497q7.SFMiYa.INTENT_EXTRA_KEY_ACTION)) && (drawerLayout = this.njNibPNp) != null && !drawerLayout.wtGiK9b(8388611)) {
            this.njNibPNp.myMyVU(8388611);
        }
        this.hPPIn = (CJRHomePageItem) intent.getSerializableExtra("extra_home_data");
        if (intent.hasExtra(p497q7.SFMiYa.OPEN_MALL_TAB)) {
            bPMWP();
        }
        if (intent.hasExtra(p497q7.SFMiYa.OPEN_BANK_TAB)) {
            if (intent.getBooleanExtra(p497q7.SFMiYa.OPEN_BANK_TAB, false)) {
                cHqesYC();
            }
        } else if (intent.hasExtra(p497q7.SFMiYa.OPEN_MALL_TAB)) {
            if (intent.getBooleanExtra(p497q7.SFMiYa.OPEN_MALL_TAB, false)) {
                bPMWP();
            }
        } else if (intent.hasExtra(p497q7.SFMiYa.EXTRA_OPEN_GAME_FEED_TAB) || intent.hasExtra(p497q7.SFMiYa.EXTRA_OPEN_CHAT_FEED_TAB)) {
            o5jRF(intent);
            y2LsG();
            return;
        }
        aDAs2Wj(intent);
        this.fhDfH = intent;
        if (PaytmActivity.INSTANCE.eLbhX59K()) {
            return;
        }
        iQdQxA(intent);
    }

    @Override // net.one97.paytm.landingpage.activity.HomeBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.gWHlGdCk = false;
        super.onPause();
        p497q7.LNd998w.ivfTYNl();
        if (bnJzqfq()) {
            wt5kWWR(false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (strArr.length > 0 && iArr.length > 0) {
            int i11 = 0;
            for (int i12 = 0; i12 < strArr.length; i12++) {
                if (strArr[i12].equalsIgnoreCase("android.permission.READ_CONTACTS")) {
                    i11 = i12;
                    break;
                }
            }
            if (i10 == 101) {
                if (iArr[i11] == 0 && strArr[i11].equalsIgnoreCase("android.permission.READ_CONTACTS")) {
                    gwhB7FAW();
                    mfomz4e(this, "app_permissions", "app_permissions_provided", "contact=true", null, "main starting screen", "app_permission");
                } else {
                    mfomz4e(this, "app_permissions", "app_permissions_provided", "contact=false", null, "main starting screen", "app_permission");
                }
            }
            p066c2.MY3jR.zPJpxWz(i10, strArr, iArr);
        }
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel == null || isFinishing()) {
            return;
        }
        if (iJRPaytmDataModel instanceof CJRFrequentOrderList) {
            this.iAc5tE.c1pvtY(false);
            CJRFrequentOrderList cJRFrequentOrderList = (CJRFrequentOrderList) iJRPaytmDataModel;
            eHSR2Y6h(cJRFrequentOrderList);
            CJRJarvisApplication.getAppContext().setFrequentOrderList(cJRFrequentOrderList);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRFlyoutCatalog) {
            CJRCatalog flyoutCatalog = ((CJRFlyoutCatalog) iJRPaytmDataModel).getFlyoutCatalog();
            this.gmzPK = flyoutCatalog;
            this.mmRtg.zDWsfFRp(flyoutCatalog);
            this.gmzPK.setParentNameItems(new ArrayList<>());
            p740yc.JQAVH.eLbhX59K.aXYSYCVY(this.gmzPK);
            if (isFinishing()) {
                return;
            }
            uGqEAGg(this.gmzPK);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRContingency) {
            CJRContingency cJRContingency = (CJRContingency) iJRPaytmDataModel;
            if (cJRContingency.getStatus()) {
                Intent intent = new Intent(this, (Class<?>) AJREmbedWebView.class);
                intent.putExtra("url", cJRContingency.getUrl());
                intent.putExtra("title", cJRContingency.getMessage());
                intent.putExtra("From", "Contingency");
                intent.putExtra(p497q7.SFMiYa.MAINTENANCE, true);
                intent.putExtra("Close", cJRContingency.getClose());
                startActivity(intent);
                if (cJRContingency.getClose()) {
                    return;
                }
                finish();
                return;
            }
            return;
        }
        if (iJRPaytmDataModel instanceof CJRUserInfoV2) {
            if (isFinishing()) {
                return;
            }
            final CJRUserInfoV2 cJRUserInfoV2 = (CJRUserInfoV2) iJRPaytmDataModel;
            if (cJRUserInfoV2.getUserDefaultInfo() != null) {
                if ((GTMLoader.pGHyP().roOlr() || cJRUserInfoV2.getUserDefaultInfo().isKyc()) && !cJRUserInfoV2.isPasswordSet()) {
                    uwfLmJn();
                }
                cSdI7(true);
            }
            if (cJRUserInfoV2.getUserId() != null) {
                AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.landingpage.activity.LksRT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.gVPJ4(cJRUserInfoV2);
                    }
                });
                return;
            }
            return;
        }
        if ((iJRPaytmDataModel instanceof CJRHomePageV2) || (iJRPaytmDataModel instanceof KYCStatusV2)) {
            return;
        }
        if (iJRPaytmDataModel instanceof CustProductList) {
            removeProgressDialog();
            p258ic.AAnYcst.eszJ2B0a.eszJ2B0a((CustProductList) iJRPaytmDataModel, this, this);
            tGEOvI2();
        } else if ((iJRPaytmDataModel instanceof VerifyProfileCardResponse) && WebLogin.RESPONSE_CODE_SUCCESS.equalsIgnoreCase(((VerifyProfileCardResponse) iJRPaytmDataModel).getResponseCode()) && this.jjhZYMmG != null) {
            odvXYK9(Boolean.TRUE, Boolean.valueOf(isFinishing()), getSupportFragmentManager());
        }
    }

    @Override // net.one97.paytm.landingpage.activity.HomeBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        if (this.xKNXp) {
            xUx1Ru();
        }
        if (bnJzqfq()) {
            wt5kWWR(true);
            rDW7xvU();
        }
        super.onResume();
        if (CJRJarvisApplication.isPaytmDarkModeEnabled()) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.BgOcqi
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.o4gzeD();
                }
            }, 100L);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.xKNXp) {
            b2Rm3GCi();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.landingpage.activity.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                p740yc.RFQ3AA8.aXYSYCVY().zPJpxWz();
            }
        });
        super.onStop();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10 && !this.w8CBmK && !this.xKNXp) {
            this.w8CBmK = true;
            this.xDFeab8G.post(new Runnable() { // from class: net.one97.paytm.landingpage.activity.ZTkvew3
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.wfoNLtWI();
                }
            });
        } else if (OAuthPreferenceHelper.eszJ2B0a.ceTXybVl()) {
            net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
            if (!hicDZW.mK94T(this)) {
                hicDZW.q1ORKN();
            }
        }
        if (this.xcLzV.osx7Pl0E() == net.one97.paytm.landingpage.utils.JmXmcSi.PENDING) {
            yCg4C59z();
        }
    }

    public final /* synthetic */ void ot8ywK(Boolean bool) {
        wPmIc(bool.booleanValue());
    }

    public final /* synthetic */ void pI1P8L2(final String str, final String str2, Boolean bool) {
        if (bool.booleanValue()) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.H8UuVVi
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.gqSXcI(str, str2);
                }
            }, 800L);
        }
    }

    public final void pjQhqb() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(p497q7.SFMiYa.SEND_REMOTE_CONFIG_LOADED_MESSAGE);
        aedbszp.MY3jR.aXYSYCVY(this.jjhZYMmG).eLbhX59K(this.jMJwZ, intentFilter);
    }

    public final void pkC1aPfm() {
        ArrayList arrayList = new ArrayList();
        if (getIntent() == null || !KPH7ZX6.ivfTYNl(getIntent()) || getIntent() == null || getIntent().getData() == null) {
            return;
        }
        String string = getIntent().getData().toString();
        if (string == null || com.paytm.network.MY3jR.eszJ2B0a(string) || !string.contains("af_dp")) {
            arrayList.add("normalFlow");
            net.one97.paytm.gtm.LNd998w.iH2Sq1o7(getApplicationContext(), "CentralAppsFlyer", "app_launch_tracking", arrayList, "", "Paytm landing", "growth");
            return;
        }
        arrayList.add("afFlow");
        if (string.contains("referral_unique_link")) {
            arrayList.add("referral");
        } else {
            arrayList.add("nonReferral");
        }
        net.one97.paytm.gtm.LNd998w.iH2Sq1o7(getApplicationContext(), "CentralAppsFlyer", "app_launch_tracking", arrayList, "", "Paytm landing", "growth");
    }

    public final boolean qCGxj() {
        String strVerQq = verQq();
        if (TextUtils.isEmpty(strVerQq)) {
            return false;
        }
        return strVerQq.contains(this.v89owQ);
    }

    public final void qD9SsQx() {
        MTERolloutManager mTERolloutManager = MTERolloutManager.eszJ2B0a;
        CPitRVD.eszJ2B0a(this).eImdmIyv("autScrBrtStatus", mTERolloutManager.eszJ2B0a(this, "brtRollout"), false);
        CPitRVD.eszJ2B0a(this).eImdmIyv("autScrBrtSkipStatus", mTERolloutManager.eszJ2B0a(this, "brtSkipRollout"), false);
    }

    public final void qYChtxHu(Runnable runnable) {
        com.paytm.utility.permission.VVpVRy.dUI84(this, "android.permission.POST_NOTIFICATIONS", com.paytm.utility.permission.VVpVRy.MY3jR.DEFAULT, CJRCommonNetworkCall.VerticalId.HOME.value, "Home", null, new LNd998w(runnable), Boolean.FALSE);
    }

    public final /* synthetic */ Unit qi41xwp() {
        if (!p497q7.Lx1jI.ywA25jds(this)) {
            return null;
        }
        OauthModule.zDWsfFRp(getSupportFragmentManager(), new WeakReference(this), 0);
        return null;
    }

    public final /* synthetic */ void qxaeMne0(Pair pair) {
        if (pair == null || !((Boolean) pair.getFirst()).booleanValue()) {
            return;
        }
        vxViW("getHomeSettleAfterAdsSplashLiveData update received");
        Objects.toString(pair.getFirst());
        Objects.toString(pair.getSecond());
        UiModeChangeLauncherActivity.INSTANCE.eszJ2B0a();
        if (((Boolean) pair.getFirst()).booleanValue()) {
            this.cYUiV.getIsScanBtnVisible().removeObservers(this);
            new Handler().postDelayed(new O5Z56VT6(), zmu1x.longValue());
            PrintStream printStream = System.out;
            System.currentTimeMillis();
            printStream.getClass();
            try {
                reportFullyDrawn();
            } catch (Exception unused) {
            }
            this.qOG2riO = System.currentTimeMillis();
            Bi.LNd998w lNd998w = Bi.LNd998w.eszJ2B0a;
            lNd998w.jAM6dcNA();
            lNd998w.qLLw0g(this.jjhZYMmG, "applaunchtime", lNd998w.ivfTYNl(), lNd998w.zDWsfFRp(), ((Boolean) pair.getSecond()).booleanValue());
            lNd998w.qLLw0g(this.jjhZYMmG, "homelaunchtime", System.currentTimeMillis() - this.qIFPdAS.longValue(), 0L, ((Boolean) pair.getSecond()).booleanValue());
            yxMZMDE();
            appLaunchFinished("render_homescreen_flow");
        }
    }

    public final boolean r3XKhbvb() {
        return Settings.System.getInt(getApplicationContext().getContentResolver(), "always_finish_activities", 0) == 1;
    }

    public final void rDW7xvU() {
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.CAMERA") || this.pnM8H) {
            return;
        }
        this.pnM8H = true;
    }

    public final void rTaR0() {
        initializeUI();
    }

    public final boolean rVUZ0kT() {
        return CPitRVD.eszJ2B0a(getApplicationContext()).qLLw0g("af_is_deferred", false, false);
    }

    public final void rXpArQh() {
        if (CJRJarvisApplication.isPaytmProModeEnabled() && OAuthUtils.fk0tr() && !Q7.N1vNRFSd.rjljd6i().yxejkub(getApplication())) {
            Q7.N1vNRFSd.rjljd6i().rtsRj(false);
            net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
            jg4Z0Io9.uYRSwDm();
            jg4Z0Io9.n84TFkA9().oZ7qYn();
            net.one97.paytm.profilecard.viewmodel.MY3jR.zPJpxWz.eszJ2B0a(getApplication()).mTWLV();
            jg4Z0Io9.wZvYQ(false, "validateNewUserSessionForDarkMode()");
            net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().eszJ2B0a();
            new p502qd.N1vNRFSd().bsO5Vo();
            zYSqZs0r(false, true);
        }
    }

    public final void rqdlQdup() {
        DrawerLayout drawerLayout = this.njNibPNp;
        if (drawerLayout == null || drawerLayout.wtGiK9b(8388611)) {
            return;
        }
        this.njNibPNp.myMyVU(8388611);
    }

    public final /* synthetic */ void s6YWl(String str) {
        hashCode();
        toString();
        if (String.valueOf(hashCode()).equalsIgnoreCase(str)) {
            return;
        }
        finish();
    }

    public final void s8FtmDOZ() {
        if (CJRJarvisApplication.getAppContext().getIsFirebaseRemoteConfigLoaded() && this.lMYBjm1Z) {
            CJRJarvisApplication.getAppContext().updatePaytmNotificationSDKUserConfig();
            CJRJarvisApplication.getAppContext().updatePaytmAnalyticsSDKUserConfig();
            CJRJarvisApplication.getAppContext().updatePaytmErrorSDKUserConfig();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public void showNoInternetBanner(Runnable runnable) {
        vxViW("showNoInternetBanner() : method called");
        this.fl0uGCpi.add(runnable);
    }

    public final void sxFvHXY() {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(getApplicationContext());
        if (aAnYcstEszJ2B0a.qLLw0g("is_ddl_google", false, true)) {
            return;
        }
        new Handler().postDelayed(new JQAVH(), 2000L);
        aAnYcstEszJ2B0a.eImdmIyv("is_ddl_google", true, true);
    }

    public final void t9z87atr() {
        if (!hKDYFgjB() && p497q7.LNd998w.iQPti(getApplicationContext()) && !this.rpQQ1bZ) {
            dxmdhl6("retry");
        } else if (p497q7.LNd998w.iQPti(getApplicationContext()) && !this.rpQQ1bZ && l9JoL()) {
            nZA6mbkU();
        }
        this.rpQQ1bZ = false;
    }

    public void tGEOvI2() {
        try {
            if (isFinishing()) {
                return;
            }
            p601tl.LNd998w.eszJ2B0a(this, getSupportFragmentManager());
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.landingpage.activity.TPlO3.MY3jR
    public void tLvuDX9() {
        zqnm7T(false);
    }

    public void te3k8() {
        vxViW("setNavigationBarToDefault Called");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            return;
        }
        if (i10 >= 30) {
            getWindow().setDecorFitsSystemWindows(true);
            WindowInsetsController insetsController = getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.show(WindowInsets.Type.systemBars());
                insetsController.setSystemBarsBehavior(0);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(0);
        }
        getWindow().clearFlags(RedirectTrail.MAX_SERIALIZED_LEN);
        getWindow().clearFlags(134217728);
        getWindow().clearFlags(67108864);
        ZIAa4n.eLbhX59K(getWindow(), true);
        getWindow().setNavigationBarColor(this.b1ifR025);
        getWindow().setStatusBarColor(0);
    }

    public final void tfU2Um2C() {
        Ac.HicDZW.ivfTYNl("homeUiVariant", net.one97.paytm.landingpage.activity.darkmode.MY3jR.eszJ2B0a.eszJ2B0a());
        Ac.HicDZW.ivfTYNl("isChangingUiMode", SDKConstants.FALSE);
        net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
        jg4Z0Io9.z3luKc().name();
        ArrayList arrayList = new ArrayList();
        if (((Integer) jg4Z0Io9.n84TFkA9().getValue()).intValue() == 1) {
            arrayList.add(new net.one97.paytm.homepage.fragment.Lx1jI());
        } else {
            arrayList.add(jg4Z0Io9.gA0EO());
        }
        net.one97.paytm.homepage.fragment.UjGBKKw ujGBKKw = new net.one97.paytm.homepage.fragment.UjGBKKw();
        this.cVvgdo = ujGBKKw;
        arrayList.add(ujGBKKw);
        this.utI2b6 = 0;
        if (isFinishing()) {
            return;
        }
        this.qIFPdAS = Long.valueOf(System.currentTimeMillis());
        this.jac3rpKK.setAdapter(this.n9X1Hwmn.oZ7qYn(getSupportFragmentManager(), this, arrayList));
    }

    public final void uGqEAGg(IJRDataModel iJRDataModel) {
        if (this.pz7TsV != null) {
            this.gmzPK = (CJRCatalog) iJRDataModel;
            CJRCatalog cJRCatalog = new CJRCatalog();
            cJRCatalog.setSearchQueryUrl(this.gmzPK.getSearchQueryUrl());
            cJRCatalog.setAllCatalogList(this.gmzPK.getAllCatalogList());
            this.pz7TsV.oZ7qYn(cJRCatalog);
        }
    }

    public final void uIJsixdt(final C6.AAnYcst aAnYcst) {
        new M7.U080F.MY3jR().uYRSwDm(CJRCommonNetworkCall.VerticalId.JARVIS).q1ORKN(AJRMainActivity.class.getSimpleName()).oZ7qYn(M7.JQAVH.AJRMainActivity).qLLw0g(M7.LNd998w.PUSH_NOTIFICATION).rjljd6i(this).dUI84(new Function1() { // from class: net.one97.paytm.landingpage.activity.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.fHcjTPEy(aAnYcst, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).osx7Pl0E(new Function1() { // from class: net.one97.paytm.landingpage.activity.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.mCGnzV2j((com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).zDWsfFRp();
    }

    public final /* synthetic */ void uQYm2Wum(C6.AAnYcst aAnYcst) {
        this.p6iT88D = false;
        aAnYcst.eImdmIyv("notification_permission_dialog_displayed", true, false);
    }

    public void ujRx4Hw0(Context context, String str) {
        p745yi.MY3jR.aXYSYCVY(context, str);
    }

    public final /* synthetic */ void uwVTjyq() {
        net.one97.paytm.utils.Qq2TyU2J.eszJ2B0a.uTIfLNK0(CJRJarvisApplication.isPaytmDarkModeEnabled(), this);
    }

    public final void uwfLmJn() {
        if (isFinishing()) {
            return;
        }
        OauthModule.n84TFkA9(this, new AXWzg4r(), null, false, true);
    }

    public void uyFebS() {
        D7.RFQ3AA8 rfq3aa8 = this.wF4dOnYr;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
            this.wF4dOnYr = null;
        }
    }

    public final void uzOFe9() {
        FirebaseAnalytics.getInstance(this).eLbhX59K("device_perf_class", p763z6.AAnYcst.get().toString());
        FirebaseAnalytics.getInstance(this).eLbhX59K("device_gpu_class", p763z6.MY3jR.get(getApplicationContext()).toString());
        if (p497q7.LNd998w.iQPti(getApplicationContext())) {
            FirebaseAnalytics.getInstance(this).eLbhX59K(p497q7.SFMiYa.IS_MERCHANT, String.valueOf(p497q7.Lx1jI.kYt7w(getApplicationContext())));
        }
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(getApplicationContext());
        net.one97.paytm.landingpage.activity.darkmode.MY3jR mY3jR = net.one97.paytm.landingpage.activity.darkmode.MY3jR.eszJ2B0a;
        aAnYcstEszJ2B0a.wtGiK9b("home_ui_variant", mY3jR.eszJ2B0a(), false);
        FirebaseAnalytics.getInstance(this).eLbhX59K("home_ui_variant", mY3jR.eszJ2B0a());
        FirebaseAnalytics.getInstance(this).eLbhX59K("device_id", p497q7.LNd998w.yxejkub(getApplicationContext()));
    }

    public final void v0f69u99(boolean z10) {
        ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(z10);
    }

    public final void veWbWp() {
        this.xDFeab8G.postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.dNJwzjp3();
            }
        }, 500L);
    }

    public final String verQq() {
        return CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("appsflyer_map_data", "", false);
    }

    public final /* synthetic */ void vpxfL5() {
        net.one97.paytm.utils.CWlPQz9u.eszJ2B0a.eLbhX59K(getApplicationContext());
    }

    public void vxfwH() {
        if (!p497q7.LNd998w.iQPti(getApplicationContext())) {
            Intent intent = new Intent(this, (Class<?>) AJRAuthActivity.class);
            intent.setFlags(67108864);
            startActivityForResult(intent, 5123);
            return;
        }
        if (KeEzd6Yp.eLbhX59K() && GTMLoader.pGHyP().mK94T("paytmPaymentBankEnabled", false)) {
            if (p484pp.MY3jR.eLbhX59K(this) == net.one97.paytm.utils.MY3jR.ISSUED) {
                net.one97.paytm.gtm.LNd998w.tV9jQB5(this, "bank_saving_account", "bank_user_status", "bank_user_isa_status_", "ISSUED", "/bank/savings-account/landing", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
                p258ic.MY3jR.eszJ2B0a.ivfTYNl(this, BankSharedPrefs.SOURCE_SAVINGS);
                znIff();
            } else {
                if (!p497q7.LNd998w.dhljW(this)) {
                    p497q7.Lx1jI.jeZdGEk(getApplicationContext(), getResources().getString(R.string.check_your_network));
                    return;
                }
                showProgressDialog(this, getString(R.string.please_wait));
                ProgressDialog progressDialog = this.bBHqyf;
                if (progressDialog != null) {
                    progressDialog.setCancelable(true);
                }
                this.iAc5tE.q1ORKN();
            }
        }
    }

    public void wPmIc(final boolean z10) {
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("appLaunch_postRender");
        long jZHXKq7 = zHXKq7();
        Runnable runnable = new Runnable() { // from class: net.one97.paytm.landingpage.activity.IMpOqqn
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.ydWkWRd(z10);
            }
        };
        if (jZHXKq7 <= 0) {
            runnable.run();
        } else {
            this.xDFeab8G.postDelayed(runnable, jZHXKq7);
        }
        Op.RFQ3AA8.njNibPNp.osx7Pl0E(this);
        Op.XbU7b.njNibPNp.osx7Pl0E(this);
        if (PpsImplProvider.INSTANCE.isScratchCardFeatureApplicableForRollout(this)) {
            net.one97.paytm.vipcashback.utils.GMtmhHQ.eszJ2B0a.aXYSYCVY(this, true);
        }
        com.paytm.paicommon.HicDZW.rCZ0V(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SFConstants.UI_TYPE_DARK);
        aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.pShAnnp, intentFilter);
        p261ig.RFQ3AA8 rfq3aa8 = p261ig.RFQ3AA8.eszJ2B0a;
        if (rfq3aa8.aXYSYCVY().equalsIgnoreCase("3") && p497q7.Lx1jI.ywA25jds(this)) {
            rfq3aa8.eszJ2B0a();
        }
        traceOsx7Pl0E.stop();
    }

    public final void waq9tYt(final Runnable runnable) {
        com.paytm.utility.storage.MY3jR.eszJ2B0a(new Function0() { // from class: net.one97.paytm.landingpage.activity.UvR31Td
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AJRMainActivity.vzUOf(runnable);
            }
        });
    }

    public final void wfoNLtWI() {
        boolean z10;
        Bi.LNd998w lNd998w = Bi.LNd998w.eszJ2B0a;
        lNd998w.rtsRj();
        CJRJarvisApplication.getAppContext().putAppLaunchPreRenderTraceAttributeAndStop(getClass().getSimpleName());
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_IS_FROM_UI_MODE_CHANGE")) {
            z10 = true;
        } else {
            z10 = !getIntent().getBooleanExtra("EXTRA_IS_FROM_UI_MODE_CHANGE", false);
            getIntent().removeExtra("EXTRA_IS_FROM_UI_MODE_CHANGE");
        }
        if (this.vdTItb1 && z10) {
            net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
            if (!hicDZW.m7KrVcu(this, false, true) && hicDZW.rrOpSI(this)) {
                CJRJarvisApplication.getAppContext().appLaunchFinished("app_lock_flow");
                net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(net.one97.paytm.homepage.helper.LNd998w.ADD_ATTRIBUTE_NETWORK_TRACE, "launchFlow", "app_lock_flow"));
                return;
            }
        }
        if (KPH7ZX6.eLbhX59K(getIntent()) && ii763sXT(getIntent())) {
            if (getIntent() != null) {
                if (getIntent().hasExtra("app_shortcut_title")) {
                    lNd998w.mTWLV(Bi.LNd998w.MY3jR.SHORTCUT);
                } else if (getIntent().getBooleanExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, false)) {
                    lNd998w.mTWLV(Bi.LNd998w.MY3jR.NOTIFICATION);
                } else {
                    lNd998w.mTWLV(Bi.LNd998w.MY3jR.DEEPLINK);
                }
            }
            veWbWp();
            net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(net.one97.paytm.homepage.helper.LNd998w.ADD_ATTRIBUTE_NETWORK_TRACE, "launchFlow", "deeplink_flow"));
            return;
        }
        if (!lJbmTkk()) {
            net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(net.one97.paytm.homepage.helper.LNd998w.ADD_ATTRIBUTE_NETWORK_TRACE, "launchFlow", "regular_flow"));
            dNJwzjp3();
            return;
        }
        try {
            this.vuQglJb = LayoutInflater.from(this).inflate(R.layout.onboarding_loader, (ViewGroup) null);
        } catch (Exception e10) {
            e10.toString();
        }
        net.one97.paytm.utils.AfGFIA.aXYSYCVY(this);
        this.xDFeab8G.postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.k3ZBqHt3();
            }
        }, 100L);
        CJRJarvisApplication.getAppContext().appLaunchFinished("show_login_flow");
        net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(net.one97.paytm.homepage.helper.LNd998w.ADD_ATTRIBUTE_NETWORK_TRACE, "launchFlow", "show_login_flow"));
        sxFvHXY();
        pkC1aPfm();
    }

    public void wt5kWWR(boolean z10) {
        final boolean z11 = z10 && this.gYrer6 == 0;
        bJbjytx9(new LksRT6() { // from class: net.one97.paytm.landingpage.activity.ECK8f
        });
    }

    /* JADX INFO: renamed from: xDJjduz, reason: merged with bridge method [inline-methods] */
    public final void hYBrF(boolean z10) {
        PBNetworkModule.setHomeSettled(true);
        net.one97.paytm.bank.appmanager.MY3jR.ivfTYNl();
        net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.dUI84(this);
        if (this.cYUiV == null) {
            zrwc2M8();
        }
        SharedHomeVM sharedHomeVM = this.cYUiV;
        if (sharedHomeVM != null) {
            sharedHomeVM.hOufK(true);
        }
        if (hTBFqFPh()) {
            this.njNibPNp.setDrawerLockMode(0);
        }
        if (this.qLTwSRg == null) {
            this.qLTwSRg = new p502qd.LNd998w(this);
        }
        try {
            this.qLTwSRg.ivfTYNl();
        } catch (Exception e10) {
            e10.getMessage();
        }
        AppShortcuts.eszJ2B0a(getApplicationContext());
        NetworkModule.setPaymentUrlDomain(GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
        CpUzy.MY3jR mY3jR = CpUzy.eszJ2B0a;
        mY3jR.eLbhX59K(this.jjhZYMmG);
        mY3jR.zDWsfFRp(this.jjhZYMmG);
        mY3jR.aXYSYCVY(this.jjhZYMmG);
        this.iAc5tE.uYRSwDm();
        if (p497q7.LNd998w.iQPti(this.jjhZYMmG)) {
            this.iAc5tE.rtsRj();
        }
        s8FtmDOZ();
        oTNo2();
        UtilityDataProviderImpl.initUtilityModule();
        if (z10) {
            net.one97.paytm.h5.provider.RFQ3AA8.ydGaB1bU("After home settle");
            net.one97.paytm.base.JQAVH.ivfTYNl.eszJ2B0a();
            net.one97.paytm.deeplink.UvR31Td.eszJ2B0a.qLLw0g();
        }
        PhoenixManagerImpl.INSTANCE.init(getApplication(), net.one97.paytm.deeplink.UjGBKKw.eLbhX59K);
        Xad7syi.eszJ2B0a.uYRSwDm(this);
        p497q7.Lx1jI.vOPeUOp(this, Boolean.TRUE);
        p066c2.MY3jR.q1ORKN(new p6.AAnYcst.MY3jR(Integer.parseInt(GTMLoader.pGHyP().kHUok5hr("sigAppBatchSizeUpload", "10"))).eszJ2B0a());
        if (p497q7.Lx1jI.gUh8W(this.jjhZYMmG)) {
            p497q7.Lx1jI.ewis9(this.jjhZYMmG);
        }
        NetworkModule.logCronetAvailability();
        if (!CJRJarvisApplication.getAppContext().getIsBackgroundLaunch()) {
            net.one97.paytm.smssdk.common.receiver.MY3jR.eszJ2B0a.qLLw0g(this);
        }
        uzOFe9();
        UpsConsentRepository.INSTANCE.syncConsentsWithServer(new GU39Hcg());
        p026an.LNd998w.eszJ2B0a.uTIfLNK0(this.jjhZYMmG);
        new net.one97.paytm.perf.macro.MY3jR().zDWsfFRp(this.jjhZYMmG);
        if (Ai.AAnYcst.eLbhX59K(this.jjhZYMmG, "gpu_class", GTMLoader.pGHyP().mO2eijT("gpuConfig"))) {
            p763z6.MY3jR.setConfig(this.jjhZYMmG, Ai.AAnYcst.aXYSYCVY(getApplicationContext(), "gpu_class", "{\"high\":[\".*Adreno.*[6-8][0-9][0-9].*\",\".*Adreno.*5[3-9][0-9].*\",\".*Mali-G7[0-9].*\",\".*Mali-G8[0-9].*\",\".*Mali-G9[0-9].*\",\".*Mali-T8[8-9][0-9].*\",\".*Immortalis.*\",\".*PowerVR.*GT[7-9].*\",\".*PowerVR.*XT.*\",\".*Xclipse\\\\s?5[3-9][0-9].*\",\".*Xclipse\\\\s?9[2-4][0-9].*\",\".*Xclipse.*\"],\"average\":[\".*Adreno.*[4-5][0-5][0-9].*\",\".*Mali-G[3-6][0-9].*\",\".*Mali-T7[6-8][0-9].*\",\".*Mali-T830.*\",\".*PowerVR.*GE.*\",\".*PowerVR.*GM.*\",\".*PowerVR.*BXM-8-256.*\"],\"low\":[\".*Adreno.*[3-4][0-2][0-9].*\",\".*Mali-[4-5][0-9][0-9].*\",\".*Mali-T6[0-5][0-9].*\",\".*PowerVR.*SGX.*\",\".*VideoCore.*\"]}"));
            p763z6.MY3jR.get(this.jjhZYMmG, true);
        }
        net.one97.paytm.integrity.Bv3FS.eszJ2B0a.rjljd6i();
        MoneyTransferImplProvider.INSTANCE.eszJ2B0a().pv6OM(this);
    }

    public void xUx1Ru() {
        this.gWHlGdCk = true;
        AsyncTask.SERIAL_EXECUTOR.execute(new Jg4Z0Io9());
        if (!isFinishing()) {
            p533re.AAnYcst.kizXFy(this, getSupportFragmentManager());
        }
        net.one97.paytm.deeplink.AL02fFI aL02fFI = net.one97.paytm.deeplink.AL02fFI.eszJ2B0a;
        if (aL02fFI.eLbhX59K() != null) {
            aL02fFI.eLbhX59K().resetBankLogin(true);
        }
    }

    public void xdu68() {
        vxViW("finishSplashScreen() called");
        this.nQhc4EwB = true;
        this.vdTItb1 = true;
        zrwc2M8();
        net.one97.paytm.dynamicSplash.VVpVRy vVpVRy = net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a;
        if (vVpVRy.ceTXybVl()) {
            te3k8();
        }
        eg2JS(8);
        vVpVRy.gbFHS2(net.one97.paytm.dynamicSplash.VVpVRy.MY3jR.FINISHED);
        vxViW("finishSplashScreen() called:Now calling AppLockVerifier");
        if (!zQo6G()) {
            h0P4LE();
        }
        vxViW("finishSplashScreen() called: called AppLockVerifier");
        TPlO3 tPlO3 = this.pLwVUFgf;
        if (tPlO3 != null) {
            tPlO3.uYRSwDm();
        }
        ilErYR();
    }

    public final /* synthetic */ void xpUQKT(Integer num) {
        if (num != null) {
            hideLoader();
            zqnm7T(true);
            if (num.intValue() == -1) {
                this.n9X1Hwmn.jAM6dcNA(true);
            }
            net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.n84TFkA9().removeObservers(this);
        }
    }

    /* JADX INFO: renamed from: xpah1X, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void yCg4C59z() {
        if (!hasWindowFocus() || njNibPNp().fk0tr(8388611) || this.xcLzV.osx7Pl0E() == net.one97.paytm.landingpage.utils.JmXmcSi.DECLARED) {
            if (this.xcLzV.osx7Pl0E() != net.one97.paytm.landingpage.utils.JmXmcSi.DECLARED) {
                this.xcLzV.q1ORKN();
            }
        } else if (M7.U080F.eszJ2B0a.sMxPLer(M7.JQAVH.AJRMainActivity)) {
            this.xcLzV.qLLw0g();
        }
    }

    public final void y2LsG() {
        if (!this.rVVCuD) {
            if (!this.cVvgdo.getEmbeddedChildName().equalsIgnoreCase("chat")) {
                net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, "paytmmp://chat?featuretype=start_chat&source=chat_flows", net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a.osx7Pl0E("paytmmp://chat?featuretype=start_chat&source=chat_flows"));
                return;
            }
            ViewPager viewPager = this.jac3rpKK;
            if (viewPager == null || viewPager.getAdapter() == null || this.jac3rpKK.getAdapter().getCount() <= 1) {
                return;
            }
            CJRJarvisApplication.getAppContext().appLaunchFinished("handle_deeplink_flow");
            this.jac3rpKK.setCurrentItem(1, this.dJso1);
            return;
        }
        String strTrim = GTMLoader.pGHyP().kHUok5hr("home_slot1_deeplink", "paytmmp://chat?featuretype=start_chat&source=bell_icon").trim();
        this.rVVCuD = false;
        if (!strTrim.startsWith("paytmmp://chat?featuretype=start_chat") || !this.cVvgdo.getEmbeddedChildName().equalsIgnoreCase("chat")) {
            net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, strTrim, net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a.osx7Pl0E(strTrim));
            return;
        }
        ViewPager viewPager2 = this.jac3rpKK;
        if (viewPager2 == null || viewPager2.getAdapter() == null || this.jac3rpKK.getAdapter().getCount() <= 1) {
            return;
        }
        CJRJarvisApplication.getAppContext().appLaunchFinished("handle_deeplink_flow");
        this.jac3rpKK.setCurrentItem(1, this.dJso1);
    }

    public void ydGOtm8() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            return;
        }
        this.jLPNJQ = getWindow().getDecorView().getSystemUiVisibility();
        this.b1ifR025 = getWindow().getNavigationBarColor();
        if (i10 >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
            WindowInsetsController insetsController = getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.hide(WindowInsets.Type.navigationBars());
                insetsController.setSystemBarsBehavior(2);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(5890);
        }
        getWindow().setNavigationBarColor(0);
        getWindow().setStatusBarColor(0);
    }

    public final /* synthetic */ void ydWkWRd(boolean z10) {
        Ai.MY3jR mY3jR = Ai.MY3jR.APPLICATION_ON_CREATE;
        CJRVolley.getTimeDiffFromStart();
        fdmP9GD();
        this.lMYBjm1Z = true;
        CJRJarvisApplication.getAppContext().setAfterHomeSettleExecuted(true);
        p497q7.Lx1jI.mO2eijT(this);
        NetworkModule.setHomeSettled(true);
        final boolean isFirstLaunch = CJRJarvisApplication.getAppContext().getIsFirstLaunch();
        if (isFirstLaunch) {
            CJRJarvisApplication.getAppContext().resetIsFirstLaunch();
        }
        waq9tYt(new Runnable() { // from class: net.one97.paytm.landingpage.activity.PGzD6265
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.bglEEIR();
            }
        });
        this.xDFeab8G.post(new Runnable() { // from class: net.one97.paytm.landingpage.activity.AliKj1I
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lZ5kd();
            }
        });
        if (Q5.AAnYcst.eszJ2B0a.dUI84(getApplicationContext())) {
            StandardIntegrity.ivfTYNl(getApplicationContext()).eszJ2B0a(new Function0() { // from class: net.one97.paytm.landingpage.activity.ItX6BnZf
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.qi41xwp();
                }
            });
        }
        this.mmRtg.eszJ2B0a(this);
        SvaBAkIt.eLbhX59K(this);
        b4SuACK();
        Vj.MY3jR.rjljd6i(this, Vj.MY3jR.aXYSYCVY(this, null)).dUI84();
        MoneyTransferImplProvider.Companion mY3jR2 = MoneyTransferImplProvider.INSTANCE;
        if (mY3jR2.eszJ2B0a() != null) {
            mY3jR2.eszJ2B0a().sgCXktTD();
        }
        boolean zEImdmIyv = Zj.GU39Hcg.mTWLV().rtsRj().eImdmIyv(getApplicationContext());
        if (net.one97.paytm.upi.ItX6BnZf.eszJ2B0a(this) && zEImdmIyv) {
            UpiHomeQREducation.INSTANCE.eszJ2B0a(this);
            net.one97.paytm.upi.ItX6BnZf.ivfTYNl(this);
        }
        OauthModule.uTIfLNK0().checkSignUpReminder(this);
        boolean booleanExtra = getIntent().getBooleanExtra(p497q7.SFMiYa.WAS_LAUNCHED_FROM_RECENT, false);
        boolean booleanExtra2 = getIntent().getBooleanExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, false);
        if (booleanExtra || booleanExtra2) {
            hasWindowFocus();
        } else {
            OauthModule.uTIfLNK0().checkSimCardChanged(getSupportFragmentManager(), this);
        }
        waq9tYt(new Runnable() { // from class: net.one97.paytm.landingpage.activity.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.hYBrF(isFirstLaunch);
            }
        });
        net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        hicDZW.zPJpxWz(supportFragmentManager, oAuthPreferenceHelper.ceTXybVl());
        if (!this.fuOP47Cb) {
            Vd.U080F.mTWLV(this, this.tEbMphw);
        }
        waq9tYt(new Runnable() { // from class: net.one97.paytm.landingpage.activity.ZKBAd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.t9z87atr();
            }
        });
        if (oAuthPreferenceHelper.aNB31q()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_CREDIT);
            p323kg.RFQ3AA8.zPJpxWz(new XbU7b(arrayList));
        }
        net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a.uYRSwDm(this);
        if (Sm.W7Cnq5.qLLw0g()) {
            net.one97.paytm.pd.RkdvoZ.eszJ2B0a.dUI84(this);
        }
        CJRVolley.getTimeDiffFromStart();
        lF33E(Boolean.valueOf(z10));
        if (p497q7.Lx1jI.ywA25jds(this)) {
            CJRWalletManager.appLaunch();
            net.one97.paytm.utils.CWlPQz9u.eszJ2B0a.osx7Pl0E(getApplicationContext());
            if (GTMLoader.pGHyP().mK94T("isAuthEventSendToAF", false)) {
                this.mMP995.postDelayed(new Runnable() { // from class: net.one97.paytm.landingpage.activity.EY5bX
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.vpxfL5();
                    }
                }, 2000L);
            }
        }
        oOerG9Fl();
        net.one97.paytm.utils.facebook.RFQ3AA8.eszJ2B0a.zDWsfFRp(this);
        if (!this.fuOP47Cb) {
            net.one97.paytm.utils.facebook.MY3jR.eszJ2B0a.eszJ2B0a(this);
        }
        qD9SsQx();
        m8HD8Uh();
        gPR8wSDL();
    }

    public final /* synthetic */ void yhHcx() {
        try {
            lKnpM7O();
        } catch (Throwable unused) {
        }
        rqdlQdup();
    }

    public final void yhZm6(boolean z10) {
        if (p484pp.MY3jR.dUI84(this) || !p497q7.LNd998w.iQPti(this)) {
            return;
        }
        if (z10) {
            showProgressDialog(this, getString(R.string.please_wait));
        }
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = p258ic.MY3jR.eszJ2B0a.eszJ2B0a(this, new N1vNRFSd(z10), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.USER_FACING, "Home");
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        } else if (z10) {
            removeProgressDialog();
        }
    }

    public final void yuVF0a(boolean z10) {
        if (z10) {
            ViewPager viewPager = (ViewPager) findViewById(R.id.home_central_pager);
            this.jac3rpKK = viewPager;
            viewPager.setOverScrollMode(2);
            tfU2Um2C();
            this.jac3rpKK.setCurrentItem(this.utI2b6);
            if (this.cYUiV == null) {
                this.cYUiV = (SharedHomeVM) new KpPYc30(this).eszJ2B0a(SharedHomeVM.class);
            }
            mJ8rD82V(this.cYUiV, this.jac3rpKK);
            this.cYUiV.cS1hSU(true);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(2, R.id.home_central_pager);
            this.jac3rpKK.setLayoutParams(layoutParams);
            this.jac3rpKK.addOnPageChangeListener(new JmXmcSi());
        }
        zPJpxWz();
    }

    public final boolean yx4qN1St(C6.AAnYcst aAnYcst) {
        try {
            return aAnYcst.qLLw0g("notification_permission_dialog_displayed", false, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public void yxMZMDE() {
        D7.RFQ3AA8 rfq3aa8 = this.fUgw8K;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
            this.fUgw8K = null;
        }
    }

    public void yxYvjLW() {
        ViewPager viewPager = this.jac3rpKK;
        if (viewPager != null) {
            viewPager.setCurrentItem(0, true);
        }
    }

    public final void zDOLcbc() {
        if (!qCGxj()) {
            nZA6mbkU();
            return;
        }
        String strVerQq = verQq();
        if (TextUtils.isEmpty(strVerQq)) {
            return;
        }
        boolean zRVUZ0kT = rVUZ0kT();
        Type type = new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.landingpage.activity.AJRMainActivity.18
        }.getType();
        Gson gson = new Gson();
        if (zRVUZ0kT) {
            HashMap map = (HashMap) gson.fromJson(strVerQq, type);
            if (map != null && map.containsKey("appsflyer_current_date_time") && jMuFaJ(map.get("appsflyer_current_date_time").toString())) {
                nZA6mbkU();
                return;
            }
            return;
        }
        HashMap map2 = (HashMap) gson.fromJson(strVerQq, type);
        if (map2 != null && map2.containsKey("appsflyer_current_date_time") && jMuFaJ((String) map2.get("appsflyer_current_date_time"))) {
            nZA6mbkU();
        }
    }

    public final void zECWbFJ() {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            if (decorView != null) {
                if (CJRJarvisApplication.isPaytmDarkModeEnabled()) {
                    decorView.setSystemUiVisibility(RedirectTrail.MAX_SERIALIZED_LEN);
                    p544rp.MY3jR.eLbhX59K(this, false);
                } else {
                    decorView.setSystemUiVisibility(9216);
                }
                window.setStatusBarColor(0);
            }
        }
    }

    public final long zHXKq7() {
        return GTMLoader.pGHyP().r5PETn("hmStlDly", 0L);
    }

    public final boolean zLvhw() {
        return GTMLoader.pGHyP().mK94T("enbHmDef", false);
    }

    public final void zMO5wV() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String strGN3IwJ = gN3IwJ("{\"qa\":\"ats2-drawer-test\"}");
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strValueOf2 = String.valueOf(System.currentTimeMillis() / 1000);
        net.one97.paytm.pps.XR9Xco.eLbhX59K("QA requestBody={\"qa\":\"ats2-drawer-test\"} payloadSha256=" + strGN3IwJ + " nonce=" + strValueOf + " timestamp=" + strValueOf2);
        new net.one97.paytm.network.VVpVRy().dUI84(strGN3IwJ, "/qa/ats2-sign-test", "POST", map, strValueOf, strValueOf2, new Function1() { // from class: net.one97.paytm.landingpage.activity.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AJRMainActivity.x1WJE9FH((Map) obj);
            }
        });
    }

    public final boolean zQo6G() {
        vxViW("checkAppLockVerifier called");
        boolean z10 = false;
        if (this.vdTItb1) {
            net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
            if (!hicDZW.m7KrVcu(this, false, true) && hicDZW.rrOpSI(this)) {
                z10 = true;
            }
        }
        if (z10) {
            CJRJarvisApplication.getAppContext().appLaunchFinished("app_lock_flow");
            net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(net.one97.paytm.homepage.helper.LNd998w.ADD_ATTRIBUTE_NETWORK_TRACE, "launchFlow", "app_lock_flow"));
        }
        return z10;
    }

    public void zYSqZs0r(boolean z10, boolean z11) {
        final Intent intent = getIntent();
        if (z11) {
            intent = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(this);
        }
        intent.removeExtra("urlToCheck");
        intent.putExtra("show_login", false);
        if (!z11) {
            intent.putExtra("EXTRA_IS_FROM_LANGUAGE_CHANGE", z10);
        }
        intent.setData(null);
        intent.removeExtra("home_chat_click");
        intent.removeExtra(p497q7.SFMiYa.EXTRA_OPEN_GAME_FEED_TAB);
        intent.putExtra("EXTRA_IS_FROM_UI_MODE_CHANGE", z11);
        intent.removeExtra(p497q7.SFMiYa.EXTRA_OPEN_CHAT_FEED_TAB);
        net.one97.paytm.utils.PGzD6265.ivfTYNl(this);
        runOnUiThread(new Runnable() { // from class: net.one97.paytm.landingpage.activity.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.oc8Tbfa(intent);
            }
        });
    }

    public void zYX19F2d() {
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.CAMERA")) {
            return;
        }
        bJbjytx9(new LksRT6() { // from class: net.one97.paytm.landingpage.activity.VVpVRy
        });
    }

    @Override // p258ic.RFQ3AA8
    public void znIff() {
        if (p484pp.MY3jR.dUI84(getApplicationContext())) {
            frcMSIWS();
        } else {
            yhZm6(true);
        }
    }

    public void zqnm7T(boolean z10) {
        try {
            showProgress();
            this.unpHX = true;
            yuVF0a(z10);
            aDAs2Wj(getIntent());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void zrwc2M8() {
        if (this.cYUiV == null) {
            this.cYUiV = (SharedHomeVM) new KpPYc30(this).eszJ2B0a(SharedHomeVM.class);
        }
    }

    public void eLTtT(Bundle bundle) {
        this.v5dmPkk = System.currentTimeMillis();
        this.jjhZYMmG = getApplicationContext();
        this.pLwVUFgf = new TPlO3(this);
        getLifecycle().eszJ2B0a(this.pLwVUFgf);
        CJRSplashInitLib.getInstance().initAllLib(this, getIntent());
        f5ULtAb();
        if (p480pl.MY3jR.mTWLV() || (CJRJarvisApplication.getAppContext().getIsFirebaseRemoteConfigLoaded() && !this.x7Pg0Y)) {
            this.x7Pg0Y = true;
            this.pLwVUFgf.q1ORKN();
        }
        fqMRXWn();
        AsyncTask.SERIAL_EXECUTOR.execute(new H8UuVVi());
        nixfT0();
        zECWbFJ();
        this.tsE7SX = p497q7.BgOcqi.eLbhX59K(this.jjhZYMmG);
        if (getIntent() != null && (getIntent().hasExtra(p497q7.SFMiYa.EXTRA_OPEN_CHAT_FEED_TAB) || getIntent().hasExtra(YXAkFhvmrjl.LIOOVsYmME))) {
            if (getIntent().hasExtra("extra_home_data")) {
                this.hPPIn = (CJRHomePageItem) getIntent().getSerializableExtra("extra_home_data");
            }
            o5jRF(getIntent());
            y2LsG();
        }
        try {
            if (getIntent() != null && !getIntent().getBooleanExtra(p497q7.SFMiYa.WAS_LAUNCHED_FROM_RECENT, false)) {
                this.hPPIn = (CJRHomePageItem) getIntent().getSerializableExtra(p497q7.SFMiYa.EXTRA_DEEP_LINK_DATA);
                if (getIntent().getBundleExtra(p497q7.SFMiYa.NOTIFICATION_BUNDLE) != null && getIntent().getBundleExtra(p497q7.SFMiYa.NOTIFICATION_BUNDLE).getString(this.gCEutX, "").equalsIgnoreCase("chat")) {
                    o5jRF(getIntent());
                    y2LsG();
                }
                if (getIntent().getStringExtra(this.gCEutX) != null && getIntent().getStringExtra(this.gCEutX).equalsIgnoreCase("mall")) {
                    bPMWP();
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        Q5YIo q5YIoZPJpxWz = this.n9X1Hwmn.zPJpxWz(this);
        this.rIHX3 = q5YIoZPJpxWz;
        if (q5YIoZPJpxWz != null) {
            this.n9X1Hwmn.q1ORKN(q5YIoZPJpxWz, this);
            this.n9X1Hwmn.mTWLV(this.rIHX3, this);
            this.n9X1Hwmn.uYRSwDm(this.rIHX3, this);
        }
        this.cYUiV.getIsHomeFragmentAtTop().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.SFMiYa
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.oUtADv((Boolean) obj);
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_update_login_status");
        intentFilter.addAction("af_non_deferred_login_broadcast_event");
        intentFilter.addAction("af_login_time_out_broadcast_event");
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).eLbhX59K(this.cb8NZGY, intentFilter);
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).eLbhX59K(this.v8p4FNN, new IntentFilter(SFConstants.ACTION_UPDATE_PROFILE_PIC_FLYOUT));
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("app_reset_tag");
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).eLbhX59K(this.kZTVc, intentFilter2);
        this.cYUiV.getIsScanBtnVisible().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.U080F
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.qxaeMne0((Pair) obj);
            }
        });
        this.cYUiV.getIsHomeFullySettle().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.VI3TfJlk
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.ot8ywK((Boolean) obj);
            }
        });
        this.cYUiV.getParentActionLiveData().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.Gyx10a
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.aI4k8((Od.AAnYcst) obj);
            }
        });
        this.cYUiV.getIsSFHomeFragmentOnResumed().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.NUIvmoc
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.m4NIP((Boolean) obj);
            }
        });
        this.cYUiV.getIsHeaderReminderEnabled().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.landingpage.activity.O5Z56VT6
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                CJRJarvisApplication.getAppContext().setHeaderReminderEnabled(((Boolean) obj).booleanValue());
            }
        });
        IntentFilter intentFilter3 = new IntentFilter();
        intentFilter3.addAction("app_icon_consent");
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).eLbhX59K(this.s7zrvy2V, intentFilter3);
    }

    public final void aIDER() {
    }

    public final void cAStK() {
    }

    public final void oTNo2() {
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // net.one97.paytm.landingpage.activity.HomeBaseActivity, net.one97.paytm.landingpage.widgets.CartMenuView.AAnYcst
    public void setCartMenuViewClick(View view) {
    }

    public final void vxViW(String str) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class JmXmcSi implements ViewPager.HicDZW {
        public JmXmcSi() {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
            String unused = AJRMainActivity.this.vzUOf;
            if (i10 == 1) {
                M7.U080F.eszJ2B0a.bsO5Vo(M7.JQAVH.AJRMainActivity);
                AJRMainActivity.this.cYUiV.lJEvO(1);
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003d  */
        /* JADX WARN: Code duplicated, block: B:12:0x0045  */
        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
            AJRMainActivity.this.n9X1Hwmn.sMxPLer(false);
            AJRMainActivity.this.gYrer6 = i10;
            if (i10 == 1) {
                AJRMainActivity aJRMainActivity = AJRMainActivity.this;
                if (aJRMainActivity.njNibPNp != null) {
                    if (!aJRMainActivity.rVVCuD) {
                        AJRMainActivity.this.n9X1Hwmn.oyaOvpOs(AJRMainActivity.this, Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY, "update_section_clicked", "swipe_left");
                    }
                    AJRMainActivity.this.njNibPNp.setDrawerLockMode(1, 8388611);
                } else if (AJRMainActivity.this.lMYBjm1Z) {
                    AJRMainActivity.this.njNibPNp.setDrawerLockMode(0, 8388611);
                }
            } else if (AJRMainActivity.this.lMYBjm1Z) {
                AJRMainActivity.this.njNibPNp.setDrawerLockMode(0, 8388611);
            }
            AJRMainActivity aJRMainActivity2 = AJRMainActivity.this;
            if (aJRMainActivity2.cYUiV == null) {
                aJRMainActivity2.cYUiV = (SharedHomeVM) new KpPYc30(AJRMainActivity.this).eszJ2B0a(SharedHomeVM.class);
            }
            AJRMainActivity.this.cYUiV.aaT6EaG(i10 == 0);
            AJRMainActivity.this.cYUiV.cS1hSU(i10 == 0);
            AJRMainActivity.this.rVVCuD = false;
            if (AJRMainActivity.this.bnJzqfq()) {
                AJRMainActivity.this.wt5kWWR(true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
