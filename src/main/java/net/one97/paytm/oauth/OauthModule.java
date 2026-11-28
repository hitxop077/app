package net.one97.paytm.oauth;

import M7.JQAVH;
import M7.U080F;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.fragment.Jg4Z0Io9;
import net.one97.paytm.oauth.fragment.RkdvoZ;
import net.one97.paytm.oauth.utils.CuakH3s9;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.QChIE25g;
import net.one97.paytm.oauth.utils.TPlO3;
import net.one97.paytm.oauth.utils.UjGBKKw;
import net.one97.paytm.oauth.utils.VVpVRy;
import p261ig.HicDZW;
import p261ig.NUIvmoc;
import p475pg.AXWzg4r;
import p475pg.Gyx10a;
import p475pg.O5Z56VT6;
import p475pg.ZKBAd;
import p497q7.Lx1jI;
import p497q7.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class OauthModule {
    public static HicDZW aXYSYCVY;
    public static p261ig.N1vNRFSd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ PaytmCommonApiListener gmzPK;
        public final /* synthetic */ PaytmCommonApiListener njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AAnYcst(PaytmCommonApiListener paytmCommonApiListener, String str, PaytmCommonApiListener paytmCommonApiListener2) {
            this.njNibPNp = paytmCommonApiListener;
            this.vo5p9AUA = str;
            this.gmzPK = paytmCommonApiListener2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            p323kg.RFQ3AA8.eImdmIyv(OAuthPreferenceHelper.eszJ2B0a.gA0EO(), this.njNibPNp, this.vo5p9AUA);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof AXWzg4r) {
                if (((AXWzg4r) iJRPaytmDataModel).getLoggedout()) {
                    p323kg.RFQ3AA8.eImdmIyv(OAuthPreferenceHelper.eszJ2B0a.gA0EO(), this.njNibPNp, this.vo5p9AUA);
                    return;
                }
                PaytmCommonApiListener paytmCommonApiListener = this.gmzPK;
                if (paytmCommonApiListener != null) {
                    OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
                    paytmCommonApiListener.onApiSuccess(UjGBKKw.aXYSYCVY(oAuthPreferenceHelper.fk0tr(), Long.valueOf(oAuthPreferenceHelper.z3luKc())));
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class LNd998w implements Function1 {
        public final /* synthetic */ String[] njNibPNp;
        public final /* synthetic */ CountDownLatch vo5p9AUA;

        public LNd998w(String[] strArr, CountDownLatch countDownLatch) {
            this.njNibPNp = strArr;
            this.vo5p9AUA = countDownLatch;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(String str) {
            this.njNibPNp[0] = str;
            this.vo5p9AUA.countDown();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ PaytmCommonApiListener njNibPNp;

        public MY3jR(PaytmCommonApiListener paytmCommonApiListener) {
            this.njNibPNp = paytmCommonApiListener;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Integer num = QChIE25g.mTWLV;
            if (i10 == num.intValue()) {
                networkCustomError.setStatusCode(num.intValue());
                networkCustomError.setmAlertTitle(OauthModule.uTIfLNK0().getApplicationContext().getString(NUIvmoc.error_429_title));
                networkCustomError.setAlertMessage(OauthModule.uTIfLNK0().getApplicationContext().getString(NUIvmoc.error_429_text));
            }
            if (i10 == QChIE25g.qLLw0g.intValue()) {
                Integer num2 = QChIE25g.oZ7qYn;
                int iIntValue = num2.intValue();
                networkCustomError.setStatusCode(num2.intValue());
                i10 = iIntValue;
            }
            PaytmCommonApiListener paytmCommonApiListener = this.njNibPNp;
            if (paytmCommonApiListener != null) {
                paytmCommonApiListener.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof ZKBAd) {
                ZKBAd zKBAd = (ZKBAd) iJRPaytmDataModel;
                UjGBKKw.q1ORKN(zKBAd);
                PaytmCommonApiListener paytmCommonApiListener = this.njNibPNp;
                if (paytmCommonApiListener != null) {
                    paytmCommonApiListener.onApiSuccess(UjGBKKw.eszJ2B0a(zKBAd));
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class N1vNRFSd implements PaytmCommonApiListener {
        public final /* synthetic */ WeakReference gmzPK;
        public final /* synthetic */ Activity njNibPNp;
        public final /* synthetic */ FragmentManager vo5p9AUA;
        public final /* synthetic */ int xINpNt2d;
        public final /* synthetic */ int zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements DialogInterface.OnCancelListener {
            public final /* synthetic */ int njNibPNp;

            public AAnYcst(int i10) {
                this.njNibPNp = i10;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(CJRConstants.APP);
                Activity activity = N1vNRFSd.this.njNibPNp;
                int i10 = NUIvmoc.no_connection;
                arrayList.add(activity.getString(i10));
                OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(N1vNRFSd.this.njNibPNp, "login", "device_integrity_check_fail", arrayList, null, null, "oauth", null);
                OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("play_integrity_flow", "", "", N1vNRFSd.this.njNibPNp.getString(i10), "device_integrity_check_fail", this.njNibPNp, "oauth"));
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                OauthModule.zDWsfFRp(n1vNRFSd.vo5p9AUA, n1vNRFSd.gmzPK, 0);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements DialogInterface.OnClickListener {
            public final /* synthetic */ int njNibPNp;

            public MY3jR(int i10) {
                this.njNibPNp = i10;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(CJRConstants.APP);
                Activity activity = N1vNRFSd.this.njNibPNp;
                int i11 = NUIvmoc.no_connection;
                arrayList.add(activity.getString(i11));
                OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("play_integrity_flow", "", "", N1vNRFSd.this.njNibPNp.getString(i11), "device_integrity_check_fail", this.njNibPNp, "oauth"));
                OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(N1vNRFSd.this.njNibPNp, "login", "device_integrity_check_fail", arrayList, null, null, "oauth", null);
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                OauthModule.zDWsfFRp(n1vNRFSd.vo5p9AUA, n1vNRFSd.gmzPK, 0);
            }
        }

        public N1vNRFSd(Activity activity, FragmentManager fragmentManager, WeakReference weakReference, int i10, int i11) {
            this.njNibPNp = activity;
            this.vo5p9AUA = fragmentManager;
            this.gmzPK = weakReference;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = i11;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (i10 == -1 && networkCustomError != null && (networkCustomError.getErrorType() == NetworkCustomError.ErrorType.NetworkError || networkCustomError.getErrorType() == NetworkCustomError.ErrorType.NoConnectionError)) {
                Activity activity = this.njNibPNp;
                if (activity != null) {
                    OAuthUtils.gOqrBax(activity, activity.getString(NUIvmoc.no_connection), this.njNibPNp.getString(NUIvmoc.no_internet), new MY3jR(i10), new AAnYcst(i10));
                    return;
                }
                return;
            }
            if (i10 == QChIE25g.oZ7qYn.intValue() || i10 == QChIE25g.ivfTYNl.intValue()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("api");
                arrayList.add("session_expiry");
                OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("play_integrity_flow", "", "", "session_expiry", "device_integrity_check_fail", i10, "oauth"));
                OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this.njNibPNp, "login", "device_integrity_check_fail", arrayList, null, null, "oauth", null);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("api");
            arrayList2.add("4XX_5XX");
            arrayList2.add("status code:" + i10);
            arrayList2.add("retry count:" + this.zYD7SXW6);
            OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("play_integrity_flow", "", "retry count:" + this.zYD7SXW6, "4XX_5XX", "device_integrity_check_fail", i10, "oauth"));
            OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this.njNibPNp, "login", "device_integrity_check_fail", arrayList2, null, null, "oauth", null);
            int i11 = this.zYD7SXW6;
            int i12 = this.xINpNt2d;
            if (i11 < i12 && i12 > 0) {
                OauthModule.zDWsfFRp(this.vo5p9AUA, this.gmzPK, i11 + 1);
                return;
            }
            if (i11 == i12) {
                if (p261ig.LNd998w.bsO5Vo().zgyCN88q().booleanValue()) {
                    Jg4Z0Io9.oXxpXY(this.vo5p9AUA, true);
                } else if (OauthModule.uTIfLNK0().getNativeIntegrityCheckStatus()) {
                    Jg4Z0Io9.oXxpXY(this.vo5p9AUA, true);
                }
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof O5Z56VT6) {
                O5Z56VT6 o5z56vt6 = (O5Z56VT6) iJRPaytmDataModel;
                if (o5z56vt6.getIntegrityChecks() == null || o5z56vt6.getIntegrityChecks().getStatus() == null || !o5z56vt6.getIntegrityChecks().getStatus().equalsIgnoreCase("success")) {
                    Jg4Z0Io9.dxmdhl6(this.vo5p9AUA);
                    OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("play_integrity_flow", "", "", "", "device_integrity_check_fail", 200, "oauth"));
                    OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this.njNibPNp, "login", "device_integrity_check_fail", new ArrayList(), null, null, "oauth", null);
                } else {
                    OauthModule.uTIfLNK0().saveIntegrityHeadersAndResetIntegrityCheck(net.one97.paytm.oauth.utils.Jg4Z0Io9.eszJ2B0a.mTWLV(iJRPaytmDataModel.getNetworkResponse().allHeaders));
                    OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this.njNibPNp, "login", "device_integrity_check_pass", new ArrayList(), null, null, "oauth", null);
                    OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("play_integrity_flow", "", "", "", "device_integrity_check_pass", 200, "oauth"));
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ PaytmCommonApiListener njNibPNp;

        public RFQ3AA8(PaytmCommonApiListener paytmCommonApiListener) {
            this.njNibPNp = paytmCommonApiListener;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.njNibPNp.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp.onApiSuccess(iJRPaytmDataModel);
        }
    }

    public static /* synthetic */ Unit aXYSYCVY(AppCompatActivity appCompatActivity, com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
        TPlO3.eszJ2B0a.eszJ2B0a(hicDZW, appCompatActivity.getSupportFragmentManager(), appCompatActivity.getClass().getName(), p505qg.RFQ3AA8.class.getSimpleName());
        return null;
    }

    public static void bsO5Vo(FragmentActivity fragmentActivity, Bundle bundle) {
        if (Lx1jI.rJZoEBN(uTIfLNK0().getApplicationContext())) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("diy_flow_type", VVpVRy.UPDATE_PHONE_LOGGED_IN.toString());
            oyaOvpOs(fragmentActivity.getSupportFragmentManager(), bundle2);
            return;
        }
        String str = "&isBotFlow=" + bundle.getBoolean("isBotFlow");
        uTIfLNK0().invokeCustomFlow(fragmentActivity, OAuthUtils.mTWLV("DIY_PHONE_UPDATE_LOGGEDIN_V2", p261ig.LNd998w.bsO5Vo().n84TFkA9() + str));
    }

    public static void dUI84(PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        p323kg.RFQ3AA8.qLLw0g(paytmCommonApiListener, str, str2);
    }

    public static /* synthetic */ Unit eLbhX59K(Runnable runnable, com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
        runnable.run();
        return null;
    }

    public static void ivfTYNl() {
        OAuthPreferenceHelper.eszJ2B0a.eszJ2B0a();
    }

    public static void jAM6dcNA(XbU7b xbU7b, String str, Bundle bundle) {
        CuakH3s9.eszJ2B0a.oZ7qYn(xbU7b, str, bundle);
    }

    public static void mTWLV(FragmentManager fragmentManager, Boolean bool, Boolean bool2, p445og.N1vNRFSd n1vNRFSd, p445og.XbU7b xbU7b) {
        p505qg.RFQ3AA8 rfq3aa8ADAs2Wj = p505qg.RFQ3AA8.aDAs2Wj(bool.booleanValue(), bool2.booleanValue());
        rfq3aa8ADAs2Wj.wfoNLtWI(n1vNRFSd);
        rfq3aa8ADAs2Wj.iQdQxA(xbU7b);
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(rfq3aa8ADAs2Wj, p505qg.RFQ3AA8.class.getName());
        uvR31TdRtsRj.qLLw0g();
    }

    public static void n84TFkA9(final AppCompatActivity appCompatActivity, final p445og.N1vNRFSd n1vNRFSd, final p445og.XbU7b xbU7b, final boolean z10, final boolean z11) {
        if (OAuthUtils.eTQUrp() || p505qg.RFQ3AA8.qLTwSRg) {
            return;
        }
        rtsRj(appCompatActivity, new Runnable() { // from class: ig.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                OauthModule.mTWLV(appCompatActivity.getSupportFragmentManager(), Boolean.valueOf(z10), Boolean.valueOf(z11), n1vNRFSd, xbU7b);
            }
        });
    }

    public static String oZ7qYn(String str, String str2, String str3, String str4) {
        String[] strArr = {""};
        CountDownLatch countDownLatch = new CountDownLatch(1);
        net.one97.paytm.oauth.sdk.trustlogin.provider.LNd998w.eLbhX59K(str, str3, str4, str2, new LNd998w(strArr, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e10) {
            e10.getMessage();
        }
        return strArr[0];
    }

    public static void osx7Pl0E(HashMap map, PaytmCommonApiListener paytmCommonApiListener, Boolean bool) {
        String sSOToken = uTIfLNK0().getSSOToken();
        if (TextUtils.isEmpty(sSOToken)) {
            sSOToken = OAuthPreferenceHelper.eszJ2B0a.rtsRj();
        }
        if (TextUtils.isEmpty(sSOToken)) {
            return;
        }
        p323kg.RFQ3AA8.osx7Pl0E(map, sSOToken, paytmCommonApiListener, bool);
    }

    public static void oyaOvpOs(FragmentManager fragmentManager, Bundle bundle) {
        RkdvoZ rkdvoZEszJ2B0a = RkdvoZ.INSTANCE.eszJ2B0a(bundle);
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(rkdvoZEszJ2B0a, RkdvoZ.class.getName());
        uvR31TdRtsRj.qLLw0g();
    }

    public static HicDZW q1ORKN() {
        if (aXYSYCVY == null) {
            aXYSYCVY = eszJ2B0a.provideOathModuleConfig();
        }
        return aXYSYCVY;
    }

    public static void qLLw0g(PaytmCommonApiListener paytmCommonApiListener, String str) {
        MY3jR mY3jR = new MY3jR(paytmCommonApiListener);
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        if (oAuthPreferenceHelper.fk0tr().isEmpty()) {
            p323kg.RFQ3AA8.eImdmIyv(oAuthPreferenceHelper.gA0EO(), mY3jR, str);
        } else {
            p323kg.RFQ3AA8.rtsRj(oAuthPreferenceHelper.fk0tr(), new AAnYcst(mY3jR, str, paytmCommonApiListener), str);
        }
    }

    public static void rJCQt16(XbU7b xbU7b, String str) {
        CuakH3s9.eszJ2B0a.dUI84(xbU7b, str);
    }

    public static void rjljd6i(PaytmCommonApiListener paytmCommonApiListener, String str) {
        p323kg.RFQ3AA8.uTIfLNK0(new RFQ3AA8(paytmCommonApiListener), str, 0);
    }

    public static void rtsRj(final AppCompatActivity appCompatActivity, final Runnable runnable) {
        new U080F.MY3jR().uYRSwDm(CJRCommonNetworkCall.VerticalId.AUTH).q1ORKN(appCompatActivity.getClass().getSimpleName()).qLLw0g(M7.LNd998w.AUTH_SET_PASSWORD).rjljd6i(appCompatActivity).oZ7qYn(JQAVH.AJRMainActivity).dUI84(new Function1() { // from class: ig.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OauthModule.eLbhX59K(runnable, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).osx7Pl0E(new Function1() { // from class: ig.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OauthModule.aXYSYCVY(appCompatActivity, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).zDWsfFRp();
    }

    public static p261ig.N1vNRFSd uTIfLNK0() {
        if (eszJ2B0a == null) {
            yxejkub();
        }
        return eszJ2B0a;
    }

    public static void uYRSwDm(p261ig.N1vNRFSd n1vNRFSd) {
        eszJ2B0a = n1vNRFSd;
        p167fe.RFQ3AA8.eszJ2B0a.eLbhX59K(new p261ig.MY3jR());
    }

    public static void yxejkub() {
        try {
            OAuthDataProviderImpl.Companion mY3jR = OAuthDataProviderImpl.INSTANCE;
            OAuthDataProviderImpl.class.getMethod("initOAuthModule", null).invoke(null, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void zDWsfFRp(FragmentManager fragmentManager, WeakReference weakReference, int i10) {
        p323kg.RFQ3AA8.aXYSYCVY(new N1vNRFSd((Activity) weakReference.get(), fragmentManager, weakReference, i10, p261ig.LNd998w.bsO5Vo().c1pvtY()));
    }

    public static void zPJpxWz(PaytmCommonApiListener paytmCommonApiListener, String str) {
        p323kg.RFQ3AA8.yxejkub(paytmCommonApiListener, str);
    }
}
