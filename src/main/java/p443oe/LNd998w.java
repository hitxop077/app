package p443oe;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.integrity.standard.StandardIntegrity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.auth.KYCStatusV2;
import net.one97.paytm.common.entity.paymentsbank.CustProductList;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.QChIE25g;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.UvR31Td;
import p184g0.JD.AKXHYEfN;
import p260ie.HomeICAStatusResponse;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class LNd998w {
    public Context aXYSYCVY;
    public net.one97.paytm.bank.bankutil.MY3jR dUI84;
    public net.one97.paytm.landingpage.utils.XbU7b eLbhX59K;
    public Activity eszJ2B0a;
    public CustProductList ivfTYNl;
    public boolean oZ7qYn;
    public HomeICAStatusResponse osx7Pl0E;
    public AJRMainActivity zDWsfFRp;
    public final int rjljd6i = 1;
    public int zPJpxWz = 1;
    public boolean qLLw0g = false;
    public final String q1ORKN = "MainPresenter";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ Context njNibPNp;

        public AAnYcst(Context context) {
            this.njNibPNp = context;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            LNd998w.this.zPJpxWz--;
            if (LNd998w.this.dUI84 != null) {
                LNd998w.this.mK94T();
            } else if (LNd998w.this.eszJ2B0a instanceof AJRMainActivity) {
                ((AJRMainActivity) LNd998w.this.eszJ2B0a).mTWLV(networkCustomError);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            LNd998w.this.zPJpxWz--;
            if (p497q7.LNd998w.iQPti(this.njNibPNp)) {
                LNd998w.this.ivfTYNl = (CustProductList) iJRPaytmDataModel;
                LNd998w.this.mK94T();
            }
        }
    }

    /* JADX INFO: renamed from: oe.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class C2140LNd998w implements PaytmCommonApiListener {
        public C2140LNd998w() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (LNd998w.this.ivfTYNl != null) {
                LNd998w.this.uTIfLNK0();
            } else if (LNd998w.this.eszJ2B0a instanceof AJRMainActivity) {
                ((AJRMainActivity) LNd998w.this.eszJ2B0a).mTWLV(networkCustomError);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            LNd998w.this.osx7Pl0E = (HomeICAStatusResponse) iJRPaytmDataModel;
            LNd998w.this.uTIfLNK0();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class MY3jR implements PaytmCommonApiListener {
        public MY3jR() {
        }

        public final /* synthetic */ Unit eLbhX59K(Bundle bundle, NetworkCustomError networkCustomError) {
            if (!Lx1jI.ywA25jds(LNd998w.this.eszJ2B0a)) {
                return null;
            }
            bundle.putBoolean("is_call_integrity_api", true);
            UvR31Td.eTQUrp(LNd998w.this.eszJ2B0a, "", bundle, networkCustomError);
            return null;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, final NetworkCustomError networkCustomError) {
            if (networkCustomError == null || networkCustomError.getStatusCode() != QChIE25g.oZ7qYn.intValue() || !(LNd998w.this.eszJ2B0a instanceof AJRMainActivity) || LNd998w.this.eszJ2B0a.isFinishing()) {
                return;
            }
            final Bundle bundle = new Bundle();
            bundle.putBoolean("is_call_v2_user_sv1", true);
            if (Q5.AAnYcst.eszJ2B0a.dUI84(LNd998w.this.eszJ2B0a)) {
                StandardIntegrity.ivfTYNl(LNd998w.this.eszJ2B0a).eszJ2B0a(new Function0() { // from class: oe.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return this.njNibPNp.eLbhX59K(bundle, networkCustomError);
                    }
                });
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRUserInfoV2) {
                if (((CJRUserInfoV2) iJRPaytmDataModel).getResponseCode() != QChIE25g.zPJpxWz.intValue()) {
                    if (LNd998w.this.eszJ2B0a instanceof AJRMainActivity) {
                        ((AJRMainActivity) LNd998w.this.eszJ2B0a).onResponse(iJRPaytmDataModel);
                    }
                } else {
                    if (!(LNd998w.this.eszJ2B0a instanceof AJRMainActivity) || LNd998w.this.eszJ2B0a.isFinishing()) {
                        return;
                    }
                    final Bundle bundle = new Bundle();
                    bundle.putBoolean("is_call_v2_user_sv1", true);
                    if (Q5.AAnYcst.eszJ2B0a.dUI84(LNd998w.this.eszJ2B0a)) {
                        StandardIntegrity.ivfTYNl(LNd998w.this.eszJ2B0a).eszJ2B0a(new Function0() { // from class: oe.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return this.njNibPNp.zDWsfFRp(bundle);
                            }
                        });
                    }
                }
            }
        }

        public final /* synthetic */ Unit zDWsfFRp(Bundle bundle) {
            if (Lx1jI.ywA25jds(LNd998w.this.eszJ2B0a)) {
                bundle.putBoolean("is_call_integrity_api", true);
                UvR31Td.eTQUrp(LNd998w.this.eszJ2B0a, "", bundle, null);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class N1vNRFSd implements PaytmCommonApiListener {
        public N1vNRFSd() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (LNd998w.this.eszJ2B0a instanceof AJRMainActivity) {
                ((AJRMainActivity) LNd998w.this.eszJ2B0a).mTWLV(networkCustomError);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (LNd998w.this.eszJ2B0a instanceof AJRMainActivity) {
                ((AJRMainActivity) LNd998w.this.eszJ2B0a).onResponse(iJRPaytmDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ Context njNibPNp;

        public RFQ3AA8(Context context) {
            this.njNibPNp = context;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            LNd998w.this.zPJpxWz--;
            if (LNd998w.this.ivfTYNl != null) {
                LNd998w.this.mK94T();
            } else if (LNd998w.this.eszJ2B0a instanceof AJRMainActivity) {
                ((AJRMainActivity) LNd998w.this.eszJ2B0a).mTWLV(networkCustomError);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            LNd998w.this.zPJpxWz--;
            if (p497q7.LNd998w.iQPti(this.njNibPNp)) {
                LNd998w.this.dUI84 = (net.one97.paytm.bank.bankutil.MY3jR) iJRPaytmDataModel;
                LNd998w.this.mK94T();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class XbU7b implements PaytmCommonApiListener {
        public XbU7b() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            LNd998w.this.c1pvtY(false);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (LNd998w.this.eszJ2B0a instanceof AJRMainActivity) {
                ((AJRMainActivity) LNd998w.this.eszJ2B0a).onResponse(iJRPaytmDataModel);
            }
        }
    }

    public LNd998w(AJRMainActivity aJRMainActivity, net.one97.paytm.landingpage.utils.XbU7b xbU7b) {
        this.zDWsfFRp = aJRMainActivity;
        this.eszJ2B0a = aJRMainActivity;
        this.aXYSYCVY = aJRMainActivity.getApplicationContext();
        this.eLbhX59K = xbU7b;
    }

    public void c1pvtY(boolean z10) {
        this.qLLw0g = z10;
    }

    public final void eImdmIyv(Context context) {
        p258ic.MY3jR mY3jR = p258ic.MY3jR.eszJ2B0a;
        mY3jR.osx7Pl0E(context);
        mY3jR.ivfTYNl(context, BankSharedPrefs.SOURCE_ICA);
        Activity activity = this.eszJ2B0a;
        if (activity instanceof AJRMainActivity) {
            ((AJRMainActivity) activity).znIff();
        }
    }

    public final void jAM6dcNA() {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("passcodeExistsURL");
        String str = ((TextUtils.isEmpty(GTMLoader.pGHyP().mO2eijT("getICALeadStatus")) && !TextUtils.isEmpty(strMO2eijT) && strMO2eijT.contains("origin-ite")) ? "https://goldengate-staging.paytmbank.com/MerchantService/v1/getLeadStatus" : "https://goldengate.paytmbank.com/MerchantService/v1/getLeadStatus") + "?entityType=INDIVIDUAL&solutionType=limited_ca";
        HashMap map = new HashMap();
        map.put("applanguage", "en");
        map.put("X-SRC", "B2C_ANDROID");
        map.put("channel", "B2C_ANDROID");
        map.put("session_token", p497q7.LNd998w.d3penA(appContext));
        map.put("deviceIdentifier", p497q7.LNd998w.yxejkub(appContext));
        HomeICAStatusResponse homeICAStatusResponse = new HomeICAStatusResponse();
        HashMap map2 = new HashMap();
        map2.put("screen_name", getClass().getSimpleName());
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this.aXYSYCVY, str, new C2140LNd998w(), map, map2, CJRCommonNetworkCall.MethodType.GET, null, homeICAStatusResponse, CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this.aXYSYCVY)) {
            AJRMainActivity aJRMainActivity = (AJRMainActivity) this.eszJ2B0a;
            Context context = this.aXYSYCVY;
            aJRMainActivity.showProgressDialog(context, context.getString(R.string.please_wait));
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public final synchronized void mK94T() {
        try {
            if (this.zPJpxWz > 0) {
                return;
            }
            Activity activity = this.eszJ2B0a;
            if (activity instanceof AJRMainActivity) {
                ((AJRMainActivity) activity).removeProgressDialog();
            }
            this.zPJpxWz = 2;
            CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
            CustProductList custProductList = this.ivfTYNl;
            if (custProductList != null && custProductList.getIsaStatus() != null) {
                if (TextUtils.isEmpty(this.ivfTYNl.getIsaStatus())) {
                    p258ic.MY3jR.eszJ2B0a.zDWsfFRp(appContext, net.one97.paytm.utils.MY3jR.NOT_APPLIED.getNumVal());
                    net.one97.paytm.bank.bankutil.MY3jR mY3jR = this.dUI84;
                    if (mY3jR == null || mY3jR.getIcaStatus() == null || TextUtils.isEmpty(this.dUI84.getIcaStatus())) {
                        sMxPLer();
                    } else if (this.dUI84.getIcaStatus().equals("ISSUED")) {
                        if (this.oZ7qYn) {
                            eImdmIyv(appContext);
                        } else {
                            sMxPLer();
                        }
                    } else if (this.oZ7qYn) {
                        jAM6dcNA();
                    } else {
                        sMxPLer();
                    }
                } else if (this.ivfTYNl.getIsaStatus().equals("NOT_APPLIED") || this.ivfTYNl.getIsaStatus().equals("LEAD")) {
                    p258ic.MY3jR.eszJ2B0a.zDWsfFRp(appContext, net.one97.paytm.utils.MY3jR.NOT_APPLIED.getNumVal());
                    net.one97.paytm.bank.bankutil.MY3jR mY3jR2 = this.dUI84;
                    if (mY3jR2 == null || mY3jR2.getIcaStatus() == null || TextUtils.isEmpty(this.dUI84.getIcaStatus())) {
                        sMxPLer();
                    } else if (this.dUI84.getIcaStatus().equals("ISSUED")) {
                        if (this.oZ7qYn) {
                            eImdmIyv(appContext);
                        } else {
                            sMxPLer();
                        }
                    } else if (this.oZ7qYn) {
                        jAM6dcNA();
                    } else {
                        sMxPLer();
                    }
                } else if (this.ivfTYNl.getIsaStatus().equals("FAILED") || this.ivfTYNl.getIsaStatus().equals("IN_PROGRESS") || this.ivfTYNl.getIsaStatus().equals("INITIATED") || this.ivfTYNl.getIsaStatus().equals("PENDING")) {
                    p258ic.MY3jR.eszJ2B0a.zDWsfFRp(appContext, net.one97.paytm.utils.MY3jR.PROCESSING.getNumVal());
                    p745yi.MY3jR.aXYSYCVY(appContext, "paytmmp://payment_bank?featuretype=open_acc_base&extraDefaultFrame=6");
                } else if (this.ivfTYNl.getIsaStatus().equals("ISSUED")) {
                    p258ic.MY3jR.eszJ2B0a.zDWsfFRp(appContext, net.one97.paytm.utils.MY3jR.ISSUED.getNumVal());
                    Activity activity2 = this.eszJ2B0a;
                    if (activity2 instanceof AJRMainActivity) {
                        ((AJRMainActivity) activity2).znIff();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean mTWLV() {
        return this.qLLw0g;
    }

    public void n84TFkA9(Intent intent) {
        if (intent != null) {
            try {
                if (intent.hasExtra(SFMiYa.EXTRA_INTENT_LOAD_BANNER_FROM_ORDERSUMMARY)) {
                    Bundle bundleExtra = intent.getBundleExtra(SFMiYa.EXTRA_INTENT_LOAD_BANNER_FROM_ORDERSUMMARY);
                    if (bundleExtra != null) {
                        this.zDWsfFRp.xINpNt2d(bundleExtra.getString("url_type"), (IJRDataModel) bundleExtra.getSerializable(SFMiYa.EXTRA_INTENT_LOAD_PAGE_DATAMODEL), bundleExtra.getString("parent_activity"), bundleExtra.getInt("extra_intent_item_position"), (ArrayList) bundleExtra.getSerializable("extra_intent_item_list"), bundleExtra.getBoolean("launched_from_catalog"), bundleExtra.getString("origin"));
                        return;
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        if (intent != null && intent.hasExtra(SFMiYa.INTENT_EXTRA_START_LOGIN) && intent.getBooleanExtra(SFMiYa.INTENT_EXTRA_START_LOGIN, false) && intent.getBooleanExtra("show_login", true)) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
            bundle.putString(SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, intent.getStringExtra(SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME));
            bundle.putBoolean(SFMiYa.OAUTH_EXTRA_FORGOT_PWD, intent.getBooleanExtra(SFMiYa.OAUTH_EXTRA_FORGOT_PWD, false));
            if (intent.hasExtra("mobileNumber")) {
                bundle.putString("mobileNumber", intent.getStringExtra("mobileNumber"));
            }
            this.eLbhX59K.eLbhX59K(bundle, this.eszJ2B0a);
        }
    }

    public void oyaOvpOs() {
        String strSMxPLer;
        if (VVpVRy.osx7Pl0E(this.aXYSYCVY.getApplicationContext()) && (strSMxPLer = net.one97.paytm.recharge.di.helper.GTMLoader.eszJ2B0a.sMxPLer()) != null) {
            String str = strSMxPLer + Bv3FS.eLbhX59K(this.aXYSYCVY, false);
            if (mTWLV()) {
                return;
            }
            c1pvtY(true);
            if (!p497q7.LNd998w.dhljW(this.aXYSYCVY)) {
                p497q7.LNd998w.rCZ0V("PVN", "----->>>>>>Frequent Order List Call Already Made");
                return;
            }
            CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this.aXYSYCVY, str, new XbU7b(), Lx1jI.nZaGFW(this.aXYSYCVY), null, CJRCommonNetworkCall.MethodType.GET, null, new CJRFrequentOrderList(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
            cJRCommonNetworkCallAXYSYCVY.setDefaultParamsNeeded(false);
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public void q1ORKN() {
        this.zPJpxWz = 1;
        boolean zMK94T = GTMLoader.pGHyP().mK94T(CJRConstants.PASS_ICA_ENABLED, false);
        this.oZ7qYn = zMK94T;
        if (zMK94T) {
            this.zPJpxWz = 2;
            rJCQt16();
        }
        yxejkub();
    }

    public void qLLw0g() {
        if (this.eszJ2B0a != null) {
            if (!VX4rr.dUI84()) {
                try {
                    Lb.MY3jR.aXYSYCVY(this.eszJ2B0a);
                    return;
                } catch (Exception e10) {
                    e10.getMessage();
                    return;
                }
            }
            if (VX4rr.ivfTYNl(this.eszJ2B0a)) {
                try {
                    Lb.MY3jR.aXYSYCVY(this.eszJ2B0a);
                } catch (Exception e11) {
                    e11.getMessage();
                }
            }
        }
    }

    public final void rJCQt16() {
        HashMap map = new HashMap();
        map.put("screen_name", getClass().getSimpleName());
        HashMap map2 = new HashMap();
        map2.put("User-Token", O0DWnU.oZ7qYn(this.eszJ2B0a));
        map2.put("Content-Type", "application/json");
        map2.put("channel", "B2C_ANDROID");
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this.aXYSYCVY, p258ic.MY3jR.eszJ2B0a.aXYSYCVY(GTMLoader.pGHyP().mO2eijT("ppb_get_fin_product"), true), new RFQ3AA8(CJRJarvisApplication.getAppContext()), map2, map, CJRCommonNetworkCall.MethodType.GET, null, new net.one97.paytm.bank.bankutil.MY3jR(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this.aXYSYCVY)) {
            AJRMainActivity aJRMainActivity = (AJRMainActivity) this.eszJ2B0a;
            Context context = this.aXYSYCVY;
            aJRMainActivity.showProgressDialog(context, context.getString(R.string.please_wait));
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public void rtsRj() {
        OauthModule.rjljd6i(new MY3jR(), "DEFAULT,USERID,USER_TYPE,USER_ATTRIBUTE,password_status,kyc_state,enc_user_id,psp_deb_info,external_user_id_b62");
    }

    public final void sMxPLer() {
        p745yi.MY3jR.aXYSYCVY(CJRJarvisApplication.getAppContext(), "paytmmp://payment_bank?featuretype=open_acc_base&extraDefaultFrame=3");
    }

    public final void uTIfLNK0() {
        Activity activity = this.eszJ2B0a;
        if (activity instanceof AJRMainActivity) {
            ((AJRMainActivity) activity).removeProgressDialog();
        }
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        HomeICAStatusResponse homeICAStatusResponse = this.osx7Pl0E;
        if (homeICAStatusResponse == null) {
            sMxPLer();
            return;
        }
        if ("NOT_APPLIED".equalsIgnoreCase(homeICAStatusResponse.getLeadStatus())) {
            sMxPLer();
            return;
        }
        if ("LEAD".equalsIgnoreCase(this.osx7Pl0E.getLeadStatus()) || "TRACK".equalsIgnoreCase(this.osx7Pl0E.getLeadStatus())) {
            if (this.oZ7qYn) {
                bsO5Vo(this.osx7Pl0E.getLeadStatus());
                return;
            } else {
                sMxPLer();
                return;
            }
        }
        if ("NOT_ALLOWED".equalsIgnoreCase(this.osx7Pl0E.getLeadStatus())) {
            sMxPLer();
        } else if ("ACTIVE".equalsIgnoreCase(this.osx7Pl0E.getLeadStatus())) {
            if (this.oZ7qYn) {
                eImdmIyv(appContext);
            } else {
                sMxPLer();
            }
        }
    }

    public void uYRSwDm() {
        String strCNOKsX = GTMLoader.pGHyP().cNOKsX();
        if (!TextUtils.isEmpty(O0DWnU.oZ7qYn(this.eszJ2B0a)) && URLUtil.isValidUrl(strCNOKsX)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(this.eszJ2B0a.getApplicationContext(), strCNOKsX);
            HashMap map = new HashMap();
            map.put("session_token", O0DWnU.oZ7qYn(this.eszJ2B0a.getApplicationContext()));
            KYCStatusV2 kYCStatusV2 = new KYCStatusV2();
            if (p497q7.LNd998w.dhljW(this.eszJ2B0a.getApplicationContext())) {
                p601tl.LNd998w.aXYSYCVY(this.aXYSYCVY, strAXYSYCVY, new N1vNRFSd(), map, null, CJRCommonNetworkCall.MethodType.GET, null, kYCStatusV2, CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
            }
        }
    }

    public void yxejkub() {
        HashMap map = new HashMap();
        map.put("screen_name", getClass().getSimpleName());
        HashMap map2 = new HashMap();
        map2.put("User-Token", O0DWnU.oZ7qYn(this.eszJ2B0a));
        map2.put("Content-Type", "application/json");
        map2.put("channel", "B2C_ANDROID");
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this.aXYSYCVY, GTMLoader.pGHyP().mO2eijT("ppb_get_fin_product"), new AAnYcst(CJRJarvisApplication.getAppContext()), map2, map, CJRCommonNetworkCall.MethodType.GET, null, new CustProductList(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this.aXYSYCVY)) {
            AJRMainActivity aJRMainActivity = (AJRMainActivity) this.eszJ2B0a;
            Context context = this.aXYSYCVY;
            aJRMainActivity.showProgressDialog(context, context.getString(R.string.please_wait));
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public final void bsO5Vo(String str) {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        Intent intent = new Intent();
        intent.setAction("open_ica_acc_opening");
        intent.putExtra(AKXHYEfN.YrJxVvbrpQkSzq, str);
        AL02fFI.eszJ2B0a.osx7Pl0E(appContext, intent);
    }
}
