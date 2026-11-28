package net.one97.paytm.base;

import Vd.U080F;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.CommonUtils;
import com.paytm.network.utils.ErrorUtility;
import com.paytm.network.utils.NetworkModule;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.PEHS84h;
import net.one97.paytm.R;
import net.one97.paytm.addmoney.AddMoneyDataProvider;
import net.one97.paytm.addmoney.bankcontactdiscovery.BankContactCommunicator;
import net.one97.paytm.addmoney.bankmoneytransfer.BankMTCommunicator;
import net.one97.paytm.addmoney.bankpps.BankPPSCommunicator;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.dynamic.module.h5sdk.PhoenixManagerImpl;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.integrity.Bv3FS;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.p414p2b.P2BDataProvider;
import net.one97.paytm.passbook.PassbookImplProvider;
import net.one97.paytm.recharge.XR9Xco;
import net.one97.paytm.smssdk.SmsSdkProviderImpl;
import net.one97.paytm.sprintSdk.JmXmcSi;
import net.one97.paytm.storefront.SFCommunicationListenerImpl;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.S9Hj6Bxi;
import net.one97.paytm.walletpassbook.WalletPassbookImplProvider;
import net.one97.storefront.common.SFArtifact;
import p475pg.Gyx10a;
import p497q7.BgOcqi;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH implements PEHS84h {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public boolean eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.upi.MY3jR.dUI84(this.$context);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            ujGBKKwQLLw0g.bsO5Vo(companion.aXYSYCVY());
            Ec.MY3jR.aXYSYCVY();
            net.one97.paytm.upgradeKyc.helper.MY3jR.eszJ2B0a.eszJ2B0a();
            WalletPassbookImplProvider.init();
            PassbookImplProvider.INSTANCE.aXYSYCVY();
            AddMoneyDataProvider.INSTANCE.aXYSYCVY();
            BankContactCommunicator.INSTANCE.eszJ2B0a();
            P2BDataProvider.INSTANCE.eszJ2B0a();
            BankMTCommunicator.INSTANCE.eszJ2B0a();
            BankPPSCommunicator.INSTANCE.eszJ2B0a();
            XR9Xco.aXYSYCVY();
            SmsSdkProviderImpl.INSTANCE.eLbhX59K();
            if (p497q7.LNd998w.iQPti(companion.aXYSYCVY())) {
                ContactsSdk.INSTANCE.startWorkerSync();
            }
            UjGBKKw.qLLw0g().uYRSwDm(companion.aXYSYCVY());
        }

        public MY3jR() {
        }
    }

    public static final void kOOHmYh() {
        net.one97.paytm.h5.provider.RFQ3AA8.ydGaB1bU("Splash Screen");
        ivfTYNl.eszJ2B0a();
    }

    @Override // net.one97.paytm.PEHS84h
    public int aNB31q(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().pIeOLUO0(key, i10);
    }

    @Override // net.one97.paytm.PEHS84h
    public void aXYSYCVY(String erroMsg) {
        Intrinsics.checkNotNullParameter(erroMsg, "erroMsg");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("Build verification logs");
        n1vNRFSd.jAMNa31d(erroMsg);
        CommonUtils commonUtils = CommonUtils.INSTANCE;
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        n1vNRFSd.hdY4U1I(commonUtils.checkVPN(companion.aXYSYCVY()) ? 1 : 0);
        n1vNRFSd.aB0u11 = Bv3FS.eszJ2B0a.uYRSwDm(companion.aXYSYCVY());
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.HealthLog.stringValue, companion.aXYSYCVY());
    }

    public final void akPTh9t() {
        if (this.eLbhX59K) {
            return;
        }
        this.eLbhX59K = true;
        p740yc.RFQ3AA8.zDWsfFRp(new net.one97.paytm.landingpage.utils.RFQ3AA8());
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean bsO5Vo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C6.AAnYcst.q1ORKN(CPitRVD.eszJ2B0a.eszJ2B0a(context), "autScrBrtStatus", false, false, 4, null);
    }

    @Override // net.one97.paytm.PEHS84h
    public int c1pvtY() {
        return p261ig.LNd998w.bsO5Vo().eLbhX59K();
    }

    @Override // net.one97.paytm.PEHS84h
    public void ceTXybVl() {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.base.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.kOOHmYh();
            }
        });
    }

    @Override // net.one97.paytm.PEHS84h
    public void d3penA(Activity activity, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        p503qe.HicDZW hicDZW = new p503qe.HicDZW(activity, new p503qe.JQAVH() { // from class: net.one97.paytm.base.HicDZW
            @Override // p503qe.JQAVH
            public final void eszJ2B0a(boolean z10, boolean z11) {
                JQAVH.wZvYQ(z10, z11);
            }
        });
        hicDZW.egsKh(BgOcqi.eLbhX59K(activity));
        hicDZW.jdF33N(fragmentManager);
        hicDZW.z3luKc(BgOcqi.eLbhX59K(activity), true);
    }

    @Override // net.one97.paytm.PEHS84h
    public void dUI84(Activity activity, String category, String action, String screenName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        net.one97.paytm.gtm.LNd998w.tV9jQB5(activity, category, action, "", "", screenName, CJRCommonNetworkCall.VerticalId.HOME.toString());
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean eImdmIyv() {
        return p261ig.LNd998w.bsO5Vo().elpzZmY();
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
        boolean zQ1ORKN = C6.AAnYcst.q1ORKN(aAnYcstEszJ2B0a, SFMiYa.IS_HAWKEYE_SENT_FOR_CLONE_ENV, false, false, 4, null);
        if (!zQ1ORKN) {
            aAnYcstEszJ2B0a.eImdmIyv(SFMiYa.IS_HAWKEYE_SENT_FOR_CLONE_ENV, true, false);
        }
        return zQ1ORKN;
    }

    @Override // net.one97.paytm.PEHS84h
    public void eTQUrp(boolean z10) {
        if (this.eszJ2B0a) {
            return;
        }
        this.eszJ2B0a = true;
        if (z10) {
            return;
        }
        akPTh9t();
        SFArtifact.init(CJRJarvisApplication.INSTANCE.aXYSYCVY(), new SFCommunicationListenerImpl());
        SFArtifact.getInstance().doBGTask();
        JmXmcSi.eszJ2B0a.eLbhX59K();
    }

    @Override // net.one97.paytm.PEHS84h
    public void egsKh(Activity activity, int i10, String label, Boolean bool) {
        Intrinsics.checkNotNullParameter(label, "label");
        net.one97.paytm.oauth.utils.HicDZW.rtsRj(net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a, activity, i10, "confirm", false, true, label, false, null, bool, null, null, null, null, null, 16008, null);
    }

    @Override // net.one97.paytm.PEHS84h
    public void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(context));
    }

    @Override // net.one97.paytm.PEHS84h
    public void f4bPf() {
        CJRJarvisApplication.INSTANCE.aXYSYCVY().resetIsFirstLaunch();
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean fIz14cTt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C6.AAnYcst.q1ORKN(CPitRVD.eszJ2B0a.eszJ2B0a(context), "isScrCapOn", false, false, 4, null);
    }

    @Override // net.one97.paytm.PEHS84h
    public void fk0tr(String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        CJRJarvisApplication.INSTANCE.aXYSYCVY().putAppLaunchPreRenderTraceAttributeAndStop(flowName);
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean gA0EO() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsFirstLaunch();
    }

    @Override // net.one97.paytm.PEHS84h
    public void gOqrBax(Activity activity, String screenName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        U080F.mTWLV(activity, screenName);
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean hOK23P5(Activity activity, boolean z10) {
        return net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.m7KrVcu(activity, z10, false);
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean isDebugOrQaBuild() {
        return p480pl.MY3jR.q1ORKN();
    }

    @Override // net.one97.paytm.PEHS84h
    public String ivfTYNl(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z10) {
            String string = context.getString(R.string.upi_rooted_ok);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.upi_rooted_understood);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // net.one97.paytm.PEHS84h
    public void jAM6dcNA() {
        Bi.LNd998w.eszJ2B0a.uTIfLNK0(System.currentTimeMillis());
    }

    @Override // net.one97.paytm.PEHS84h
    public void jdF33N(int i10, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        U080F.eImdmIyv(i10, activity);
    }

    @Override // net.one97.paytm.PEHS84h
    public String m7KrVcu() {
        String strZDWsfFRp = p261ig.LNd998w.bsO5Vo().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getAppLockSkipList(...)");
        return strZDWsfFRp;
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean mK94T() {
        net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        return hicDZW.mK94T(companion.aXYSYCVY()) && OAuthPreferenceHelper.eszJ2B0a.ceTXybVl() && p497q7.LNd998w.iQPti(companion.aXYSYCVY());
    }

    @Override // net.one97.paytm.PEHS84h
    public String mTWLV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.clone_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean myMyVU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C6.AAnYcst.q1ORKN(CPitRVD.eszJ2B0a.eszJ2B0a(context), "autScrBrtSkipStatus", false, false, 4, null);
    }

    @Override // net.one97.paytm.PEHS84h
    public void n84TFkA9() {
        if (this.zDWsfFRp) {
            return;
        }
        akPTh9t();
        SFArtifact.init(CJRJarvisApplication.INSTANCE.aXYSYCVY(), new SFCommunicationListenerImpl());
        SFArtifact.getInstance().doBGTask();
        JmXmcSi.eszJ2B0a.eLbhX59K();
        this.zDWsfFRp = true;
    }

    @Override // net.one97.paytm.PEHS84h
    public void nyeBEo(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        PhoenixManagerImpl phoenixManagerImpl = PhoenixManagerImpl.INSTANCE;
        String H5_PUBLIC_KEY = UjGBKKw.eLbhX59K;
        Intrinsics.checkNotNullExpressionValue(H5_PUBLIC_KEY, "H5_PUBLIC_KEY");
        phoenixManagerImpl.init(application, H5_PUBLIC_KEY);
        Om.AAnYcst.eszJ2B0a.aXYSYCVY(new p455oq.AAnYcst());
    }

    @Override // net.one97.paytm.PEHS84h
    public String oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.clone_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // net.one97.paytm.PEHS84h
    public void osx7Pl0E(Activity activity, String event, Map dataMap, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        dataMap.put("vertical_name", CJRCommonNetworkCall.VerticalId.HOME.toString());
        net.one97.paytm.gtm.XbU7b.eszJ2B0a(event, dataMap, activity);
    }

    @Override // net.one97.paytm.PEHS84h
    public void oyaOvpOs(WeakReference currentActivityContext, int i10, String str, Intent intent) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(currentActivityContext, "currentActivityContext");
        Objects.toString(intent);
        AppCompatActivity appCompatActivity = (AppCompatActivity) currentActivityContext.get();
        if (appCompatActivity != null) {
            if (intent != null) {
                intent.getStringExtra("appUniqueId");
            }
            if (intent == null || (stringExtra = intent.getStringExtra("appUniqueId")) == null) {
                stringExtra = "";
            }
            if (intent != null) {
                intent.putExtra("source", p4g65ppv.LNd998w.aXYSYCVY(new Pair(SFMiYa.SOURCE_ID_KEY, stringExtra)));
            }
            if (intent != null) {
                String localClassName = appCompatActivity.getLocalClassName();
                if (localClassName == null) {
                    localClassName = "";
                }
                intent.putExtra("flowName", localClassName);
            }
            String strOyaOvpOs = OAuthUtils.oyaOvpOs(i10, intent);
            if (intent != null) {
                intent.putExtra("login_reason", strOyaOvpOs);
            }
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            String localClassName2 = appCompatActivity.getLocalClassName();
            if (localClassName2 == null) {
                localClassName2 = "";
            }
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf("", strOyaOvpOs, localClassName2, str == null ? "" : str);
            String localClassName3 = appCompatActivity.getLocalClassName();
            n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(appCompatActivity, "login_signup", "login_screen_invoked", arrayListArrayListOf, null, localClassName3 == null ? "" : localClassName3, "oauth", null);
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK1 = OauthModule.uTIfLNK0();
            String localClassName4 = appCompatActivity.getLocalClassName();
            String str2 = localClassName4 == null ? "" : localClassName4;
            String str3 = "deeplink:" + (intent != null ? intent.getStringExtra("deeplink") : null);
            Intrinsics.checkNotNull(strOyaOvpOs);
            String str4 = str == null ? "" : str;
            n1vNRFSdUTIfLNK1.logHawEyeEvent(new Gyx10a(str2, str3, strOyaOvpOs, str4, "signin_screen_requested", 200, ErrorUtility.AUTH, stringExtra, "first_app_install_time:" + p497q7.MY3jR.eszJ2B0a.eszJ2B0a(appCompatActivity)));
        }
    }

    @Override // net.one97.paytm.PEHS84h
    public String q1ORKN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.temp_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean qLLw0g() {
        return GTMLoader.pGHyP().mK94T(SFMiYa.FORCE_EXIT_CLONE_ENV, false);
    }

    @Override // net.one97.paytm.PEHS84h
    public void rJCQt16() {
        if (CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsBackgroundLaunch()) {
            akPTh9t();
        }
    }

    @Override // net.one97.paytm.PEHS84h
    public String rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.temper_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean rrOpSI() {
        return this.aXYSYCVY;
    }

    @Override // net.one97.paytm.PEHS84h
    public void rtsRj() {
        if (this.aXYSYCVY) {
            return;
        }
        this.aXYSYCVY = true;
        CJRJarvisApplication.INSTANCE.aXYSYCVY().initForegroundRequiredLibrary();
    }

    @Override // net.one97.paytm.PEHS84h
    public String sMxPLer() {
        String strJwHWK = p261ig.LNd998w.bsO5Vo().jwHWK();
        Intrinsics.checkNotNullExpressionValue(strJwHWK, "getThirdPartyPaymentActivityList(...)");
        return strJwHWK;
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean sVizei() {
        return this.eszJ2B0a;
    }

    @Override // net.one97.paytm.PEHS84h
    public void sgXstV(String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        CJRJarvisApplication.INSTANCE.aXYSYCVY().appLaunchFinished(flowName);
    }

    @Override // net.one97.paytm.PEHS84h
    public List uTIfLNK0() {
        List listZPJpxWz = GTMLoader.pGHyP().zPJpxWz();
        Intrinsics.checkNotNullExpressionValue(listZPJpxWz, "getAppTemperShaKeyList(...)");
        return listZPJpxWz;
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean uYRSwDm() {
        return GTMLoader.pGHyP().mK94T(SFMiYa.ENABLE_CLONE_DETECTION, true);
    }

    @Override // net.one97.paytm.PEHS84h
    public void wtGiK9b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(context, null), 3, null);
    }

    @Override // net.one97.paytm.PEHS84h
    public String ydGaB1bU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.resync_contact);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // net.one97.paytm.PEHS84h
    public void yiLiUsMh(Context context, String category, String action, String label, String label2, String label3, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(label2, "label2");
        Intrinsics.checkNotNullParameter(label3, "label3");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        net.one97.paytm.gtm.LNd998w.dSqtT(context, category, action, "", label, label2, label3, value, screenName, verticalId);
    }

    @Override // net.one97.paytm.PEHS84h
    public void yxejkub(String cloneApp, String str, String clonePath) {
        Intrinsics.checkNotNullParameter(cloneApp, "cloneApp");
        Intrinsics.checkNotNullParameter(str, "native");
        Intrinsics.checkNotNullParameter(clonePath, "clonePath");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("clone_app_verdict");
        n1vNRFSd.jAMNa31d(cloneApp);
        n1vNRFSd.rxiMtKDl(str);
        n1vNRFSd.elpzZmY(clonePath);
        String str2 = PI2oT3rO.RFQ3AA8.HealthLog.stringValue;
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        PI2oT3rO.qLLw0g(n1vNRFSd, str2, companion.aXYSYCVY());
        HashMap map = new HashMap();
        map.put("event_label3", cloneApp);
        map.put("event_category", str);
        map.put("event_action", clonePath);
        map.put("vertical_name", CJRCommonNetworkCall.VerticalId.HOME.toString());
        net.one97.paytm.gtm.XbU7b.eszJ2B0a("clone_app_verdict", map, companion.aXYSYCVY());
    }

    @Override // net.one97.paytm.PEHS84h
    public void z3luKc() {
        CJRJarvisApplication.INSTANCE.aXYSYCVY().cancelAppLaunchAppReadyTrace();
    }

    @Override // net.one97.paytm.PEHS84h
    public void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CPitRVD.eszJ2B0a.eszJ2B0a(context).eImdmIyv("is_app_tampered", true, false);
    }

    @Override // net.one97.paytm.PEHS84h
    public boolean zPJpxWz() {
        if (p480pl.MY3jR.oZ7qYn() || p480pl.MY3jR.rjljd6i()) {
            return false;
        }
        return GTMLoader.pGHyP().mK94T("temp_verification_enable", false);
    }

    public static final void wZvYQ(boolean z10, boolean z11) {
    }
}
