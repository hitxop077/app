package net.one97.paytm.auth.activity;

import Ij.UpiAvailabilityRespDetails;
import Ij.UpiMultiPspAvailabilityModel;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.ZIAa4n;
import androidx.drawerlayout.widget.DrawerLayout;
import com.pairip.VMRunner;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.integrity.standard.StandardIntegrity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.NetworkModule;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.walletnew.utilitycommon.CJRWalletManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Observable;
import java.util.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.CJRActionBarBaseActivity;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.EnrichmentModel;
import net.one97.paytm.common.entity.shopping.CJRDetailProduct;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.ECK8f;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.NUIvmoc;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.fragment.H8UuVVi;
import net.one97.paytm.oauth.fragment.ProgressView;
import net.one97.paytm.oauth.h5.AliKj1I;
import net.one97.paytm.oauth.sprint.login.host.BgOcqi;
import net.one97.paytm.oauth.sprint.login.host.FsJiNjAN;
import net.one97.paytm.oauth.sprint.login.host.O0DWnU;
import net.one97.paytm.oauth.sprint.login.host.UvR31Td;
import net.one97.paytm.oauth.utils.EY5bX;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.QChIE25g;
import net.one97.paytm.oauth.utils.Qq2TyU2J;
import net.one97.paytm.oauth.utils.ROakya;
import net.one97.paytm.oauth.utils.ZnYtB8l;
import net.one97.paytm.recharge.model.CJRInstantOperator;
import net.one97.paytm.sprintSdk.JmXmcSi;
import net.one97.paytm.upi.onboarding.registration.view.UpiLandingPageActivity;
import net.one97.paytm.ups.listener.UpdateMultiConsentListener;
import net.one97.paytm.ups.network.model.consent.MultiPutConsentResponse;
import net.one97.paytm.ups.repository.UpsConsentRepository;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.CWlPQz9u;
import net.one97.paytm.utils.LzHtV;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.S9Hj6Bxi;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p475pg.SaveTNCConsentResponseModel;
import p497q7.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class AJRAuthActivity extends CJRActionBarBaseActivity implements O0DWnU, net.one97.paytm.oauth.sprint.login.host.AAnYcst, BgOcqi, net.one97.paytm.oauth.sprint.login.host.LNd998w, FsJiNjAN, net.one97.paytm.oauth.sprint.login.host.XbU7b, net.one97.paytm.oauth.sprint.login.host.N1vNRFSd, net.one97.paytm.oauth.sprint.login.host.HicDZW {
    public static String pnM8H = "";
    public boolean b1ifR025;
    public ProgressBar cYUiV;
    public boolean dJso1;
    public ViewGroup e6J7pX;
    public boolean fUgw8K;
    public CJRDetailProduct fhDfH;
    public androidx.fragment.app.VVpVRy i1TWm;
    public String iSYsk6K;
    public ProgressView j22Ow9vN;
    public p497q7.N1vNRFSd jLPNJQ;
    public p196gc.RFQ3AA8 jMJwZ;
    public String kZTVc;
    public String mMP995;
    public String n9X1Hwmn;
    public net.one97.paytm.oauth.sprint.login.host.GU39Hcg nQhc4EwB;
    public String p6iT88D;
    public boolean pLwVUFgf;
    public String qOG2riO;
    public boolean sKXAQ1t;
    public boolean t6vEnjR;
    public String v5dmPkk;
    public boolean v8p4FNN;
    public Qq2TyU2J vuQglJb;
    public boolean w8CBmK;
    public String wF4dOnYr;
    public boolean x7Pg0Y;
    public boolean xKNXp;
    public boolean xcLzV;
    public boolean yTL1Gt;
    public final String lMYBjm1Z = AJRAuthActivity.class.getName();
    public String v89owQ = "";
    public String pJRO5 = CJRCommonNetworkCall.VerticalId.AUTH.name();
    public int gCEutX = 1001;
    public String fuOP47Cb = AJRAuthActivity.class.getSimpleName();
    public boolean rpQQ1bZ = true;
    public Boolean x1WJE9FH = null;
    public boolean vdTItb1 = false;
    public boolean cVvgdo = true;
    public boolean d2pAT = false;
    public boolean cb8NZGY = false;
    public int uvpAZ = -1;
    public AXWzg4r.U080F gYrer6 = new AXWzg4r.U080F() { // from class: ec.MY3jR
        @Override // q7.AXWzg4r.U080F
        public final void onDialogDismissed() {
            this.eszJ2B0a.dtqdTx();
        }
    };
    public Function1 pShAnnp = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class Bv3FS implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public Bv3FS() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            AJRAuthActivity aJRAuthActivity = AJRAuthActivity.this;
            aJRAuthActivity.cHqesYC(aJRAuthActivity.getIntent().getStringExtra("deeplink"), AJRAuthActivity.this.getIntent().getBundleExtra(p497q7.SFMiYa.DEEPLINK_BUNDLE));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            AJRAuthActivity aJRAuthActivity = AJRAuthActivity.this;
            aJRAuthActivity.cHqesYC(aJRAuthActivity.getIntent().getStringExtra("deeplink"), AJRAuthActivity.this.getIntent().getBundleExtra(p497q7.SFMiYa.DEEPLINK_BUNDLE));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class GU39Hcg implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public GU39Hcg(ArrayList arrayList, String str, String str2) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            OAuthUtils.rjljd6i(this.njNibPNp, i10, iJRPaytmDataModel, networkCustomError, AJRAuthActivity.this);
            OAuthPreferenceHelper.eszJ2B0a.dhljW(true);
            AJRAuthActivity.this.hTBFqFPh("tnc_consent_failure", this.njNibPNp, null, this.vo5p9AUA, this.gmzPK);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            SaveTNCConsentResponseModel saveTNCConsentResponseModel = (SaveTNCConsentResponseModel) iJRPaytmDataModel;
            OAuthPreferenceHelper.eszJ2B0a.dhljW(!saveTNCConsentResponseModel.getSuccess());
            if (saveTNCConsentResponseModel.getSuccess()) {
                AJRAuthActivity.this.hTBFqFPh("tnc_consent_success", this.njNibPNp, null, this.vo5p9AUA, this.gmzPK);
            } else {
                AJRAuthActivity.this.hTBFqFPh("tnc_consent_failure", this.njNibPNp, null, this.vo5p9AUA, this.gmzPK);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class HicDZW implements p252i6.LNd998w {
        public HicDZW() {
        }

        @Override // p252i6.LNd998w
        public boolean eszJ2B0a(String str, Bundle bundle) {
            if (!str.equalsIgnoreCase("paytmmp://homepage_primary")) {
                Gyx10a.eszJ2B0a.rjljd6i(AJRAuthActivity.this, str, bundle);
                return true;
            }
            if (bundle != null && bundle.getString("display_screen") != null) {
                AJRAuthActivity.this.v5dmPkk = bundle.getString("display_screen");
            }
            if (bundle != null && bundle.containsKey("exp4_data")) {
                String string = bundle.getString("exp4_data");
                PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
                n1vNRFSd.pIeOLUO0("onboarding");
                n1vNRFSd.cNOKsX(string);
                n1vNRFSd.vBYu1("Onboarding");
                n1vNRFSd.xAepMXB(PI2oT3rO.RFQ3AA8.LocalError.stringValue);
                PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiLog.stringValue, AJRAuthActivity.this.getApplicationContext());
            }
            AJRAuthActivity.this.zHXKq7();
            return true;
        }

        @Override // p252i6.LNd998w
        public String getStringFromGTM(String str, String str2) {
            return GTMLoader.pGHyP().kHUok5hr(str, str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class LNd998w implements Observer {
        public final /* synthetic */ boolean eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ Bundle njNibPNp;

            public MY3jR(Bundle bundle) {
                this.njNibPNp = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                String string = this.njNibPNp.getString("redirectionType", "");
                boolean z10 = LNd998w.this.eszJ2B0a;
                AJRAuthActivity.this.cVvgdo = true;
                LNd998w lNd998w = LNd998w.this;
                if (lNd998w.eszJ2B0a) {
                    AJRAuthActivity.this.ii763sXT("h5_login_failure");
                }
                string.getClass();
                switch (string) {
                    case "refresh_token_success":
                        AJRAuthActivity.this.b1ifR025 = true;
                        boolean z11 = this.njNibPNp.getBoolean("is_token_refreshed", false);
                        AJRAuthActivity.this.x1WJE9FH = Boolean.valueOf(z11);
                        boolean zJ7Fl83 = p497q7.Lx1jI.j7Fl83(AJRAuthActivity.this);
                        if (zJ7Fl83) {
                            AJRAuthActivity.this.o5jRF();
                            aedbszp.MY3jR.aXYSYCVY(AJRAuthActivity.this).zDWsfFRp(new Intent("action_update_login_status"));
                        }
                        AJRAuthActivity.this.hYBrF(true);
                        if (!z11 && !AJRAuthActivity.this.yTL1Gt && !zJ7Fl83) {
                            AJRAuthActivity.this.bnJzqfq("USER_ALREADY_LOGGED_IN");
                            break;
                        } else {
                            AJRAuthActivity.this.xUx1Ru();
                            break;
                        }
                        break;
                    case "h5_login_success":
                        AJRAuthActivity.this.o5jRF();
                        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("LoginSignupPulse", "AJRAuthActivity", "isTokenRefreshSuccessCall: " + AJRAuthActivity.this.b1ifR025, "", "h5_login_success", 200, CJRCommonNetworkCall.VerticalId.AUTH.name()));
                        AJRAuthActivity.this.b2Rm3GCi(this.njNibPNp, true);
                        break;
                    case "refresh_token_failure":
                        int i10 = this.njNibPNp.getInt("rt_status_code", 0);
                        if (i10 != -1) {
                            if (i10 == 429) {
                            }
                            AJRAuthActivity.this.bnJzqfq("ERROR_4XX_5XX");
                            break;
                        } else {
                            AJRAuthActivity.this.bnJzqfq("REFRESH_TOKEN_NO_INTERNET_POPUP_DISMISSED");
                        }
                        AJRAuthActivity.this.bnJzqfq("ERROR_429_POPUP_DISMISSED");
                        AJRAuthActivity.this.bnJzqfq("ERROR_4XX_5XX");
                        break;
                    case "h5_login_failure":
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN(net.one97.paytm.oauth.utils.helper.N1vNRFSd.MY3jR.n84TFkA9, "login_failed");
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.rJCQt16();
                        AJRAuthActivity.this.bPMWP();
                        String string2 = this.njNibPNp.getString(SprintAnalyticsParams.ERROR_TYPE);
                        if (string2 != null && string2.equalsIgnoreCase("close_pop_up")) {
                            AJRAuthActivity.this.bnJzqfq("LOGIN_POPUP_CLOSED");
                            break;
                        } else {
                            AJRAuthActivity.this.bnJzqfq("LOGIN_SKIPPED_OR_CANCELLED");
                            break;
                        }
                        break;
                }
            }
        }

        public LNd998w(boolean z10) {
            this.eszJ2B0a = z10;
        }

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            AJRAuthActivity.this.runOnUiThread(new MY3jR((Bundle) obj));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class Lx1jI implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public Lx1jI() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (AJRAuthActivity.this.verQq()) {
                AJRAuthActivity.this.zHXKq7();
                return;
            }
            if (AJRAuthActivity.this.fUgw8K) {
                UpiMultiPspAvailabilityModel aAnYcst = (UpiMultiPspAvailabilityModel) sFMiYa;
                if (aAnYcst == null || TextUtils.isEmpty(aAnYcst.getStatus()) || !"success".equalsIgnoreCase(aAnYcst.getStatus().toLowerCase().trim())) {
                    AJRAuthActivity.this.zHXKq7();
                    return;
                }
                UpiAvailabilityRespDetails response = aAnYcst.getResponse();
                if (response == null || !response.isUpiUser()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("yes");
                    p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
                    AJRAuthActivity aJRAuthActivity = AJRAuthActivity.this;
                    n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(aJRAuthActivity, "onboarding", "upi_exists", arrayList, aJRAuthActivity.wF4dOnYr, "/onboarding", "oauth", null);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("no");
                    p261ig.N1vNRFSd n1vNRFSdUTIfLNK1 = OauthModule.uTIfLNK0();
                    AJRAuthActivity aJRAuthActivity2 = AJRAuthActivity.this;
                    n1vNRFSdUTIfLNK1.sendGAMultipleLabelEvent(aJRAuthActivity2, "onboarding", "upi_exists", arrayList2, aJRAuthActivity2.wF4dOnYr, "/onboarding", "oauth", null);
                }
                ArrayList arrayList3 = new ArrayList();
                p261ig.N1vNRFSd n1vNRFSdUTIfLNK2 = OauthModule.uTIfLNK0();
                AJRAuthActivity aJRAuthActivity3 = AJRAuthActivity.this;
                n1vNRFSdUTIfLNK2.sendGAMultipleLabelEvent(aJRAuthActivity3, "onboarding", "min_kyc_exists", arrayList3, aJRAuthActivity3.wF4dOnYr, "/onboarding", "oauth", null);
                if (!response.isUpiUser() || response.isBankAccountAdded()) {
                    AJRAuthActivity.this.eeNMl(true);
                } else {
                    AJRAuthActivity.this.eeNMl(false);
                }
                AJRAuthActivity.this.yuVF0a(response.getUpiProfileStatus());
                p475pg.JQAVH jqavhJAM6dcNA = net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a.jAM6dcNA(CJRCommonNetworkCall.VerticalId.TPAP_UPI.name(), "");
                if (AJRAuthActivity.this.jMJwZ != null) {
                    AJRAuthActivity.this.jMJwZ.zDWsfFRp();
                }
                com.paytm.onboarding.XbU7b.nyeBEo.eszJ2B0a().sMxPLer(-1, response.isUpiUser(), response.isUpiUser(), response.isBankAccountAdded(), jqavhJAM6dcNA.getSuccess(), p497q7.Lx1jI.iQPti(AJRAuthActivity.this));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            AJRAuthActivity.this.zHXKq7();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class MY3jR implements p497q7.XbU7b {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements DialogInterface.OnClickListener {
            public AAnYcst() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                AJRAuthActivity.this.nixfT0();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w implements DialogInterface.OnClickListener {
            public LNd998w() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                AJRAuthActivity.this.nixfT0();
                dialogInterface.dismiss();
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.auth.activity.AJRAuthActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1587MY3jR implements Runnable {
            public RunnableC1587MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AJRAuthActivity.this.cYUiV.setVisibility(8);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class N1vNRFSd implements DialogInterface.OnClickListener {
            public N1vNRFSd() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                Gyx10a.eszJ2B0a.rjljd6i(AJRAuthActivity.this, "paytmmp://embed?url=https://m.paytm.me/prof_set", null);
                dialogInterface.dismiss();
                AJRAuthActivity.this.bnJzqfq("ERROR_4XX_5XX");
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements DialogInterface.OnCancelListener {
            public RFQ3AA8() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                AJRAuthActivity.this.bnJzqfq("REFRESH_TOKEN_NO_INTERNET_POPUP_DISMISSED");
            }
        }

        public MY3jR() {
        }

        public final /* synthetic */ void eLbhX59K(View view) {
            AJRAuthActivity.this.hmKWj3(net.one97.paytm.oauth.utils.JQAVH.SESSION_EXPIRY);
        }

        @Override // p497q7.XbU7b
        public void onFailure(p497q7.N1vNRFSd n1vNRFSd) {
            AJRAuthActivity.this.runOnUiThread(new RunnableC1587MY3jR());
            AJRAuthActivity.this.jLPNJQ = n1vNRFSd;
            AJRAuthActivity.this.jLPNJQ.aXYSYCVY();
            if (AJRAuthActivity.this.jLPNJQ.aXYSYCVY()) {
                if (n1vNRFSd.eszJ2B0a() != QChIE25g.qLLw0g.intValue()) {
                    p227hc.LNd998w.uYRSwDm(AJRAuthActivity.this, null);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add("login_screen_invoked");
                arrayList.add(AJRAuthActivity.this.getIntent().getStringExtra("flowName"));
                arrayList.add("rt_invalid");
                p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
                AJRAuthActivity aJRAuthActivity = AJRAuthActivity.this;
                n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(aJRAuthActivity, "login_signup", "logout_done", arrayList, null, aJRAuthActivity.qOG2riO, "oauth", null);
                if (TextUtils.isEmpty(AJRAuthActivity.this.n9X1Hwmn)) {
                    AJRAuthActivity.this.hmKWj3(net.one97.paytm.oauth.utils.JQAVH.SESSION_EXPIRY);
                    return;
                } else {
                    OAuthUtils.bzHsCEa(AJRAuthActivity.this.getSupportFragmentManager(), new View.OnClickListener() { // from class: ec.RFQ3AA8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.njNibPNp.eLbhX59K(view);
                        }
                    });
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ec.LNd998w
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.zDWsfFRp();
                        }
                    }, 500L);
                    return;
                }
            }
            if (n1vNRFSd.eszJ2B0a() == -1) {
                if (p497q7.Lx1jI.eGN7m5(AJRAuthActivity.this)) {
                    return;
                }
                OAuthUtils.gOqrBax(AJRAuthActivity.this, AJRAuthActivity.this.getString(R.string.no_connection), AJRAuthActivity.this.getString(R.string.no_internet), new AAnYcst(), new RFQ3AA8());
                return;
            }
            if (n1vNRFSd.eszJ2B0a() != QChIE25g.mTWLV.intValue()) {
                AJRAuthActivity aJRAuthActivity2 = AJRAuthActivity.this;
                OAuthUtils.m7KrVcu(aJRAuthActivity2, aJRAuthActivity2.getString(R.string.error_4XX_title), AJRAuthActivity.this.getString(R.string.error_4XX_text), AJRAuthActivity.this.getString(R.string.error_4XX_cta_positive), new LNd998w(), AJRAuthActivity.this.getString(R.string.error_4XX_cta_negative), new N1vNRFSd(), null);
                return;
            }
            AJRAuthActivity aJRAuthActivity3 = AJRAuthActivity.this;
            net.one97.paytm.gtm.LNd998w.sgCXktTD(p497q7.SFMiYa.AUTH_EVENT_ACTION_POPUP_SHOW, aJRAuthActivity3.kizXFy(aJRAuthActivity3.jLPNJQ), AJRAuthActivity.this.pJRO5);
            AJRAuthActivity aJRAuthActivity4 = AJRAuthActivity.this;
            String string = aJRAuthActivity4.getString(R.string.error_429_title);
            AJRAuthActivity aJRAuthActivity5 = AJRAuthActivity.this;
            AXWzg4r.uYRSwDm(aJRAuthActivity4, string, aJRAuthActivity5.eKMa02P(aJRAuthActivity5.jLPNJQ), AJRAuthActivity.this.getString(R.string.error_429_cta), AJRAuthActivity.this.gYrer6);
        }

        @Override // p497q7.XbU7b
        public void onSuccess(boolean z10) {
            AJRAuthActivity.this.b1ifR025 = true;
            AJRAuthActivity.this.x1WJE9FH = Boolean.valueOf(z10);
            if (z10 || AJRAuthActivity.this.yTL1Gt) {
                AJRAuthActivity.this.xUx1Ru();
            } else {
                AJRAuthActivity.this.bnJzqfq("USER_ALREADY_LOGGED_IN");
            }
        }

        public final /* synthetic */ void zDWsfFRp() {
            p227hc.LNd998w.rJCQt16(AJRAuthActivity.this, true, null, false);
            OauthModule.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class N1vNRFSd implements OAuthUtils.XbU7b {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ Bundle zDWsfFRp;

        public N1vNRFSd(String str, String str2, String str3, Bundle bundle) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = str3;
            this.zDWsfFRp = bundle;
        }

        @Override // net.one97.paytm.oauth.utils.OAuthUtils.XbU7b
        public void eszJ2B0a() {
            String strWsnPLH = p497q7.Lx1jI.wsnPLH(AJRAuthActivity.this);
            AJRAuthActivity aJRAuthActivity = AJRAuthActivity.this;
            String str = this.eszJ2B0a;
            String str2 = this.aXYSYCVY;
            boolean zWtGiK9b = OAuthUtils.wtGiK9b(aJRAuthActivity);
            String str3 = strWsnPLH != null ? strWsnPLH : "";
            String str4 = this.eLbhX59K;
            AliKj1I.rtsRj(aJRAuthActivity, false, "", false, str, str2, zWtGiK9b, str3, "", str4 != null ? str4 : "", this.zDWsfFRp);
            AJRAuthActivity.this.egPsQi(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class RFQ3AA8 implements Function1 {
        public RFQ3AA8() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Object invoke(String str) {
            String strNZA6mbkU = AJRAuthActivity.this.nZA6mbkU();
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strNZA6mbkU)) {
                return null;
            }
            AJRAuthActivity.this.l9JoL(strNZA6mbkU, str);
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class VVpVRy implements Function1 {
        public VVpVRy() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                return null;
            }
            AJRAuthActivity.this.finish();
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class XbU7b implements OAuthUtils.W7Cnq5 {
        public XbU7b() {
        }

        @Override // net.one97.paytm.oauth.utils.OAuthUtils.W7Cnq5
        public void eszJ2B0a() {
            AJRAuthActivity.this.bnJzqfq("LOGIN_SKIPPED_OR_CANCELLED");
        }
    }

    public static String awwDYus() {
        return pnM8H;
    }

    private void y2LsG(CJRUserInfoV2 cJRUserInfoV2) {
        net.one97.paytm.utils.O0DWnU.rtsRj(cJRUserInfoV2.getUserId());
        net.one97.paytm.utils.O0DWnU.oyaOvpOs(cJRUserInfoV2.getUserId());
        PGzD6265.fk0tr(cJRUserInfoV2, this);
        if (!this.b1ifR025) {
            zLvhw(cJRUserInfoV2.getUserId());
        }
        if (!TextUtils.isEmpty(cJRUserInfoV2.getUserId()) && !CPitRVD.aXYSYCVY(getApplicationContext()).qLLw0g(sxFvHXY(cJRUserInfoV2.getUserId()), false, false)) {
            Ac.Bv3FS.eszJ2B0a.eLbhX59K(this, this.pShAnnp);
        }
        String strFk0tr = p497q7.LNd998w.fk0tr(this);
        if (this.w8CBmK) {
            ydWkWRd(cJRUserInfoV2);
        } else {
            k5jtefQd();
        }
        yhZm6(strFk0tr);
    }

    public static void yx4qN1St(String str) {
        pnM8H = str;
    }

    public final void aDAs2Wj() {
        SprintSDK sprintSDK = SprintSDK.INSTANCE;
        if (!sprintSDK.isInitialized()) {
            JmXmcSi.eszJ2B0a.eLbhX59K();
            sprintSDK.isInitialized();
        }
        this.jMJwZ.dUI84();
    }

    public final void aIDER() {
        CPitRVD.eszJ2B0a(this).wtGiK9b("appEventTriggerdState1", "event triggerd from oauth", false);
    }

    public final void b2Rm3GCi(Bundle bundle, boolean z10) {
        this.xKNXp = bundle.getBoolean("is_new_signup", false);
        xUx1Ru();
        if (bundle.getBoolean("is_session_login", false)) {
            this.iSYsk6K = "ind_vertical";
        } else {
            this.iSYsk6K = "full_page";
        }
        this.mMP995 = bundle.getString("is_device_binding_2fa", "");
        this.p6iT88D = bundle.getString("otp_read_type", "");
        r3XKhbvb(bundle.getString("login_mobile", ""));
        if (!p535rg.W7Cnq5.eszJ2B0a(this)) {
            nXpFZpm(getResources().getString(R.string.txt_verifying_details));
        }
        if (z10) {
            this.vuQglJb = Qq2TyU2J.DEFAULT;
        } else {
            this.vuQglJb = (Qq2TyU2J) bundle.getSerializable("flow_type");
        }
        this.v5dmPkk = bundle.getString("previous_screen", "");
        if (this.xKNXp) {
            if (this.vuQglJb == Qq2TyU2J.CLAIM) {
                this.wF4dOnYr = "claim_signup";
            } else {
                this.wF4dOnYr = "signup";
            }
            net.one97.paytm.utils.facebook.RFQ3AA8.eszJ2B0a.osx7Pl0E(this);
        } else {
            if (this.vuQglJb == Qq2TyU2J.CLAIM) {
                this.wF4dOnYr = "claim_login";
            } else {
                this.wF4dOnYr = "login";
            }
            net.one97.paytm.utils.facebook.RFQ3AA8.eszJ2B0a.ivfTYNl(this);
        }
        jMuFaJ();
        this.qOG2riO = bundle.getString("previous_screen", "");
        gc.LNd998w.MY3jR mY3jREszJ2B0a = p196gc.LNd998w.eszJ2B0a.eszJ2B0a(bundle);
        boolean zELbhX59K = mY3jREszJ2B0a.eLbhX59K();
        boolean zAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY();
        boolean zEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a();
        hKDYFgjB(Boolean.valueOf(zELbhX59K), Boolean.valueOf(zAXYSYCVY), bundle.getBoolean("is_session_login", false), zEszJ2B0a);
        hYBrF(true);
    }

    public void bPMWP() {
        ProgressView progressView = this.j22Ow9vN;
        if (progressView != null) {
            progressView.setVisibility(8);
        }
        kNsovV();
        p196gc.RFQ3AA8 rfq3aa8 = this.jMJwZ;
        if (rfq3aa8 == null || !rfq3aa8.osx7Pl0E()) {
            return;
        }
        UvR31Td.eszJ2B0a.eszJ2B0a(this);
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.XbU7b
    public void bYzRfh(String str) {
        this.jMJwZ.bYzRfh(str);
    }

    public final void bbm3Ae8Q(String str, String str2, String str3, Bundle bundle) {
        OAuthUtils.q1ORKN(this, new N1vNRFSd(str, str2, str3, bundle), new XbU7b());
    }

    public void bglEEIR() {
        qi41xwp("fullscreen_login");
    }

    public final void bnJzqfq(String str) {
        Intent intent = new Intent();
        intent.putExtra("error_msg", str);
        oXxpXY(intent);
        setResult(0, intent);
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("ajr_auth_activity_finish", "AJRAuthActivity", "", str, "", 0, CJRCommonNetworkCall.VerticalId.AUTH.name()));
        finish();
    }

    public final void cHqesYC(String str, Bundle bundle) {
        ECK8f eCK8f = ECK8f.eszJ2B0a;
        if (!str.contains(eCK8f.ivfTYNl())) {
            if (Gyx10a.eszJ2B0a.rjljd6i(this, str, bundle)) {
                bnJzqfq("HANDLE_DEEPLINK");
            }
        } else {
            DeepLinkData deepLinkDataEszJ2B0a = NUIvmoc.eszJ2B0a(this, str, bundle);
            if (deepLinkDataEszJ2B0a != null) {
                eCK8f.eLbhX59K(this, deepLinkDataEszJ2B0a, new VVpVRy());
            } else {
                finish();
            }
        }
    }

    public final /* synthetic */ void dtqdTx() {
        net.one97.paytm.gtm.LNd998w.sgCXktTD(p497q7.SFMiYa.AUTH_EVENT_ACTION_POPUP_CLOSE, kizXFy(this.jLPNJQ), this.pJRO5);
        bnJzqfq("ERROR_429_POPUP_DISMISSED");
    }

    public final String eKMa02P(p497q7.N1vNRFSd n1vNRFSd) {
        return getString((n1vNRFSd == null || n1vNRFSd.eszJ2B0a() != 429) ? R.string.error_akamai_403_text : R.string.error_429_text);
    }

    public final void eLTtT() {
        com.paytm.onboarding.XbU7b.nyeBEo.eszJ2B0a().bsO5Vo(getApplicationContext(), "10.86.13", GTMLoader.pGHyP().kHUok5hr("sfOnboardingUrl", "https://storefront.paytm.com/v2/h/user-onboarding"), new HicDZW());
        net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.dUI84(this);
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.AAnYcst
    public void eS7gMnr() {
        net.one97.paytm.oauth.sprint.login.host.GU39Hcg gU39Hcg = this.nQhc4EwB;
        if (gU39Hcg != null) {
            gU39Hcg.ivfTYNl();
        }
    }

    public final String eYV4OT() {
        if (OAuthUtils.eTQUrp()) {
            return "/login_signup";
        }
        boolean z10 = this.xKNXp;
        if (z10 && this.fUgw8K) {
            return "/signup_otp";
        }
        return ((!z10 || this.fUgw8K) && (z10 || this.fUgw8K)) ? "/login_otp" : this.qOG2riO;
    }

    public final void eeNMl(boolean z10) {
        CPitRVD.eszJ2B0a(this).eImdmIyv("is-upi-user", z10, true);
    }

    public void egPsQi(boolean z10) {
        net.one97.paytm.oauth.h5.Qq2TyU2J.ivfTYNl().deleteObservers();
        net.one97.paytm.oauth.h5.Qq2TyU2J.ivfTYNl().addObserver(new LNd998w(z10));
    }

    public final boolean gPR8wSDL() {
        try {
            return p497q7.LNd998w.akPTh9t().booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void hKDYFgjB(Boolean bool, Boolean bool2, boolean z10, boolean z11) {
        String str = z10 ? "session_expiry" : "login_signup";
        String str2 = z10 ? "/session_expiry" : "";
        if (bool2.booleanValue()) {
            HashMap<String, Boolean> map = new HashMap<>();
            map.put("ocl.permission.universal.whatsapp_consent", bool);
            map.put("ocl.permission.universal.sms_read_consent", bool);
            if (p261ig.LNd998w.bsO5Vo().rjljd6i()) {
                map.put(ContactsConstant.CONTACTS_CONSENT_KEY, Boolean.TRUE);
            }
            UpsConsentRepository.INSTANCE.updateConsent(map, false, (UpdateMultiConsentListener) new W7Cnq5(str, str2, map));
        }
        if (ROakya.eszJ2B0a(p261ig.LNd998w.bsO5Vo().e13FQ6(), z11)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_CREDIT);
            arrayList.add("");
            p323kg.RFQ3AA8.zPJpxWz(new GU39Hcg(arrayList, str, str2));
        }
    }

    public final void hTBFqFPh(String str, ArrayList arrayList, String str2, String str3, String str4) {
        String str5;
        OAuthUtils.d3penA(arrayList, str3, ZnYtB8l.eszJ2B0a.aXYSYCVY(), false);
        String strEYV4OT = eYV4OT();
        HashMap map = new HashMap();
        if (str3.isEmpty()) {
            map.put("event_category", "login_signup");
        } else {
            map.put("event_category", str3);
        }
        if (str4.isEmpty()) {
            map.put("screenName", strEYV4OT);
        } else {
            map.put("screenName", str4);
        }
        map.put("event_action", str);
        map.put("event_value", str2);
        map.put("VERTICAL_NAME".toLowerCase(), "oauth");
        if (arrayList == null || arrayList.size() <= 0) {
            map.put("event_label", "");
        } else {
            Iterator it2 = arrayList.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                String str6 = (String) it2.next();
                if (i10 == 1) {
                    str5 = "";
                } else {
                    str5 = i10 + "";
                }
                map.put("event_label" + str5, str6);
                i10++;
            }
        }
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        map.put(p497q7.SFMiYa.ACQUISITION_SOURCE, oAuthPreferenceHelper.uTIfLNK0());
        map.put(p497q7.SFMiYa.ACQUISITION_MEDIUM, oAuthPreferenceHelper.q1ORKN());
        map.put(p497q7.SFMiYa.ACQUISITION_CAMPAIGN, oAuthPreferenceHelper.qLLw0g());
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, getApplicationContext());
    }

    public final void hYBrF(boolean z10) {
        OAuthPreferenceHelper.eszJ2B0a.pXVfQS(!z10);
        OauthModule.uTIfLNK0().publishEventFluxEvent(EventType.OAUTH_USER_LOGGED_IN, z10);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        super.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        bPMWP();
        if (this.b1ifR025) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("ajr_auth_activity_finish", "AJRAuthActivity", "", "User SV1 handleErrorCode Response Code : " + i10, "", 0, CJRCommonNetworkCall.VerticalId.AUTH.name()));
            zHXKq7();
            return;
        }
        if (!TextUtils.isEmpty(networkCustomError.getMessage()) && (networkCustomError.getMessage().equalsIgnoreCase("410") || networkCustomError.getMessage().equalsIgnoreCase("401"))) {
            networkCustomError.getMessage();
            return;
        }
        if (networkCustomError.getMessage() == null || net.one97.paytm.utils.UvR31Td.ivfTYNl(this, networkCustomError)) {
            Intent intent = new Intent();
            oXxpXY(intent);
            setResult(-1, intent);
            finish();
            return;
        }
        if (networkCustomError.getMessage() != null && networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
            p497q7.Lx1jI.dalcauvV(this, networkCustomError.getUrl(), String.valueOf(networkCustomError.getStatusCode()));
            return;
        }
        String string = getResources().getString(R.string.network_error_message);
        if (URLUtil.isValidUrl(networkCustomError.getUrl())) {
            string = getResources().getString(R.string.network_error_message) + " " + networkCustomError.getUrl();
        }
        p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.network_error_heading), string);
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.BgOcqi
    public void hdY4U1I() {
        if (this.v8p4FNN) {
            bPMWP();
        }
    }

    public final void hmKWj3(net.one97.paytm.oauth.utils.JQAVH jqavh) {
        StandardIntegrity.ivfTYNl(getApplicationContext()).aXYSYCVY(P5.MY3jR.AUTH_BOTTOM_SHEET);
        Bundle bundle = new Bundle();
        Bundle bundleExtra = getIntent().getBundleExtra("resultant activity_bundle");
        bundle.putSerializable("auth_flow", jqavh);
        if (bundleExtra != null) {
            bundle.putBoolean("close_pop_up", bundleExtra.getBoolean("close_pop_up", false));
        }
        String strIQPti = p497q7.Lx1jI.iQPti(this);
        String stringExtra = "";
        if (strIQPti == null) {
            strIQPti = "";
        }
        bundle.putString("login_reason", getIntent().getStringExtra("login_reason"));
        if (getIntent() != null && getIntent().hasExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME) && getIntent().getStringExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME) != null) {
            stringExtra = getIntent().getStringExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME);
        }
        this.vdTItb1 = true;
        bbm3Ae8Q("session_login", strIQPti, stringExtra, bundle);
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.LNd998w
    public void htsFy() {
        p196gc.RFQ3AA8 rfq3aa8 = this.jMJwZ;
        if (rfq3aa8 == null || !rfq3aa8.osx7Pl0E()) {
            return;
        }
        this.vdTItb1 = false;
    }

    public final void iQdQxA(String str, String str2) {
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("auth_token_queue", "", str2, "", "", 0, str));
    }

    public final void ii763sXT(String str) {
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("force_restart_callback", "", str, "", "", 0, CJRCommonNetworkCall.VerticalId.AUTH.name()));
    }

    public final void jMuFaJ() {
        CPitRVD.eszJ2B0a(getApplicationContext()).eImdmIyv(p497q7.SFMiYa.IS_FROM_SIGNUP, this.xKNXp, false);
    }

    public final void k5jtefQd() {
        rVUZ0kT();
        if (verQq() || this.fUgw8K) {
            return;
        }
        zHXKq7();
    }

    public final void kNsovV() {
        if (this.x7Pg0Y) {
            this.x7Pg0Y = false;
            getWindow().setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, android.R.color.transparent));
            if (CJRJarvisApplication.isPaytmProModeEnabled()) {
                ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(true);
                getWindow().setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, android.R.color.white));
            }
        }
    }

    public final String kizXFy(p497q7.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null) {
            return SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
        }
        return n1vNRFSd.eszJ2B0a() == 429 ? p497q7.SFMiYa.AUTH_429_EVENT_LABEL : p497q7.SFMiYa.AKAMAI_403_EVENT_LABEL;
    }

    public final /* synthetic */ void l67YuttP(boolean z10) {
        LzHtV.eLbhX59K().aXYSYCVY();
        if (z10) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("ajr_auth_activity_finish", "AJRAuthActivity", "", "FINISH_REDIRECT_ACTIVITY_WITH_AJR", "", 0, CJRCommonNetworkCall.VerticalId.AUTH.name()));
        }
        finish();
    }

    public final void l9JoL(String str, String str2) {
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(new HashMap(), this);
        mapAXYSYCVY.put("Content-Type", "application/json");
        mapAXYSYCVY.put("x-user-id", str);
        String strAkPTh9t = GTMLoader.pGHyP().akPTh9t();
        if (URLUtil.isValidUrl(strAkPTh9t)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(p497q7.SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, str);
                jSONObject.put(p497q7.SFMiYa.KEY_FIREBASE_ID, str2);
                jSONObject.put(p497q7.SFMiYa.KEY_EVENT_NAME, p497q7.SFMiYa.FIREBASE_ENRICHMENT_EVENT_NAME);
            } catch (Exception unused) {
            }
            p601tl.LNd998w.aXYSYCVY(this, strAkPTh9t, new AAnYcst(str), mapAXYSYCVY, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new EnrichmentModel(), CJRCommonNetworkCall.VerticalId.CASHBACK, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public final boolean lJbmTkk() {
        return this.sKXAQ1t && this.fUgw8K && !p497q7.LNd998w.iQPti(this) && !this.vdTItb1;
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.BgOcqi
    public void nTsRtF9(boolean z10) {
        this.v8p4FNN = z10;
    }

    public void nXpFZpm(String str) {
        ProgressView progressView = this.j22Ow9vN;
        if (progressView != null && progressView.getVisibility() == 0) {
            this.j22Ow9vN.bringToFront();
            return;
        }
        if (this.pLwVUFgf) {
            oBgel();
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        if (this.pLwVUFgf) {
            layoutInflaterFrom = layoutInflaterFrom.cloneInContext(new ContextThemeWrapper(this, R.style.PaytmThemeDarkV3));
        }
        ProgressView progressView2 = (ProgressView) layoutInflaterFrom.inflate(R.layout.progress_view, this.e6J7pX, false);
        this.j22Ow9vN = progressView2;
        this.e6J7pX.addView(progressView2, new RelativeLayout.LayoutParams(-1, -1));
        this.j22Ow9vN.bringToFront();
        this.j22Ow9vN.setAlpha(1.0f);
        this.j22Ow9vN.setVisibility(0);
        this.j22Ow9vN.zDWsfFRp();
    }

    public final String nZA6mbkU() {
        return CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("userId", "", false);
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.HicDZW
    public void nZaGFW() {
        this.jMJwZ.nZaGFW();
    }

    public final void ncaY0ovd(final boolean z10) {
        androidx.fragment.app.VVpVRy vVpVRy = this.i1TWm;
        if (vVpVRy != null) {
            vVpVRy.dismissAllowingStateLoss();
        }
        if (getIntent().getBooleanExtra(p497q7.SFMiYa.EXTRA_FINISH_CURRENT, false) && LzHtV.eLbhX59K().zDWsfFRp() != null) {
            new Handler().postDelayed(new Runnable() { // from class: ec.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.l67YuttP(z10);
                }
            }, 100L);
            return;
        }
        LzHtV.eLbhX59K().eszJ2B0a();
        if (z10) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("ajr_auth_activity_finish", "AJRAuthActivity", "", "FINISH_WITH_CLEAR_REDIRECT_ACTIVITY_INSTANCE", "", 0, CJRCommonNetworkCall.VerticalId.AUTH.name()));
        }
        finish();
    }

    public final void nixfT0() {
        iQdQxA(this.pJRO5, "Added to refresh token queue");
        Bundle bundleExtra = getIntent().getBundleExtra("resultant activity_bundle");
        if (bundleExtra != null ? bundleExtra.getBoolean("extra_show_circular_progress", true) : true) {
            this.cYUiV.setVisibility(0);
        } else {
            this.cYUiV.setVisibility(8);
        }
        OauthModule.jAM6dcNA(new MY3jR(), this.pJRO5, xdu68(bundleExtra));
        this.iSYsk6K = "session_expiry";
    }

    public final void o5jRF() {
        Intent intent = new Intent();
        intent.setAction("auth-started");
        intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, this.fUgw8K);
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).zDWsfFRp(intent);
        this.rpQQ1bZ = false;
    }

    public final void oBgel() {
        if (!this.pLwVUFgf || this.x7Pg0Y) {
            return;
        }
        this.x7Pg0Y = true;
        ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(false);
    }

    public boolean oTNo2() {
        return this.fUgw8K;
    }

    public final void oXxpXY(Intent intent) {
        Boolean bool = this.x1WJE9FH;
        if (bool != null) {
            intent.putExtra("isTokenRefreshed", bool);
        }
        intent.putExtra("isCallIntegrityAPI", this.cb8NZGY);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        com.paytm.onboarding.XbU7b.MY3jR mY3jR = com.paytm.onboarding.XbU7b.nyeBEo;
        if (mY3jR.eszJ2B0a().eImdmIyv(i10) && GTMLoader.pGHyP().mK94T("is_onboarding_result_supported", false)) {
            mY3jR.eszJ2B0a().jdF33N(i10, i11, intent);
            return;
        }
        p497q7.LNd998w.rCZ0V("AJRAuthActivity", "onActivityResult");
        if (i10 != this.gCEutX) {
            if (i10 == 113) {
                oXxpXY(intent);
                setResult(-1, intent);
                finish();
                return;
            }
            return;
        }
        this.cVvgdo = true;
        o5jRF();
        if (i11 != -1 || intent == null) {
            bnJzqfq("LOGIN_SKIPPED_OR_CANCELLED");
        } else {
            b2Rm3GCi(intent.getExtras(), false);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        super.onApiSuccess(iJRPaytmDataModel);
        if (!isFinishing() && (iJRPaytmDataModel instanceof CJRUserInfoV2)) {
            CJRUserInfoV2 cJRUserInfoV2 = (CJRUserInfoV2) iJRPaytmDataModel;
            if (cJRUserInfoV2 != null && cJRUserInfoV2.getUserDefaultInfo() != null && !TextUtils.isEmpty(cJRUserInfoV2.getUserDefaultInfo().getPhone())) {
                CPitRVD.aXYSYCVY(getApplicationContext()).eImdmIyv(p497q7.SFMiYa.KEY_PHONE_NO_ADDED, true, true);
            }
            y2LsG(cJRUserInfoV2);
            ArrayList<String> userTypes = cJRUserInfoV2.getUserTypes();
            if (GTMLoader.pGHyP().zDWsfFRp()) {
                if (userTypes == null || userTypes.size() <= 0) {
                    p484pp.MY3jR.rjljd6i(this, true);
                } else if (userTypes.contains(p497q7.SFMiYa.BANK_LEAD) && !userTypes.contains(p497q7.SFMiYa.BANK_CUSTOMER)) {
                    p484pp.MY3jR.zPJpxWz(this, true);
                    p484pp.MY3jR.rjljd6i(this, false);
                } else if (!userTypes.contains(p497q7.SFMiYa.BANK_LEAD) && !userTypes.contains(p497q7.SFMiYa.BANK_CUSTOMER)) {
                    p484pp.MY3jR.rjljd6i(this, true);
                }
            } else if (userTypes == null || userTypes.size() <= 0 || !userTypes.contains(p497q7.SFMiYa.BANK_CUSTOMER)) {
                p484pp.MY3jR.rjljd6i(this, false);
                p484pp.MY3jR.zPJpxWz(this, true);
            }
            if (userTypes != null) {
                p484pp.MY3jR.qLLw0g(this, userTypes.contains(p497q7.SFMiYa.PPB_CUSTOMER));
            }
            if (userTypes == null || userTypes.size() <= 0) {
                PGzD6265.ceTXybVl(this, false);
                PGzD6265.egsKh(this, false);
            } else {
                if (userTypes.contains(p497q7.SFMiYa.PAYTM_PRIME_USER)) {
                    PGzD6265.ceTXybVl(this, true);
                } else {
                    PGzD6265.ceTXybVl(this, false);
                }
                if (userTypes.contains(p497q7.SFMiYa.PAYTM_POST_PAID_USER)) {
                    PGzD6265.egsKh(this, true);
                } else {
                    PGzD6265.egsKh(this, false);
                }
            }
            if (!this.b1ifR025) {
                aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(new Intent("action_update_login_status"));
                if (p497q7.LNd998w.iQPti(getApplicationContext())) {
                    ContactsSdk.INSTANCE.startWorkerSync();
                }
                if (p497q7.LNd998w.iQPti(this)) {
                    net.one97.paytm.utils.BgOcqi.zDWsfFRp(this);
                }
                if (OAuthPreferenceHelper.eszJ2B0a.nyeBEo() != null && OAuthUtils.eTQUrp()) {
                    net.one97.paytm.oauth.utils.helper.JQAVH jqavh = net.one97.paytm.oauth.utils.helper.JQAVH.eszJ2B0a;
                    jqavh.yxejkub(jqavh.oZ7qYn(this), getClass().getSimpleName(), true);
                }
                CJRWalletManager.userLogin();
            }
            p497q7.Lx1jI.jHZuq(getApplicationContext(), q7.SFMiYa.RFQ3AA8.CONSUMER.name());
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        vpxfL5();
        p497q7.Lx1jI.mO2eijT(this);
        if (this.yTL1Gt) {
            super.onBackPressed();
        } else if (u4hrVG5i()) {
            nZaGFW();
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p196gc.RFQ3AA8 rfq3aa8 = this.jMJwZ;
        if (rfq3aa8 == null || !rfq3aa8.osx7Pl0E()) {
            return;
        }
        UvR31Td.eszJ2B0a.eszJ2B0a(this);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        VMRunner.invoke("RRG9qEYiA8adUA5f", new Object[]{this, bundle});
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        net.one97.paytm.oauth.sprint.login.host.GU39Hcg gU39Hcg = this.nQhc4EwB;
        if ((gU39Hcg == null || !gU39Hcg.eLbhX59K()) && p535rg.AAnYcst.ivfTYNl()) {
            p535rg.AAnYcst.aXYSYCVY(SFConstants.ACTIVITY_DESTROYED, this);
        }
        net.one97.paytm.oauth.sprint.login.host.GU39Hcg gU39Hcg2 = this.nQhc4EwB;
        if (gU39Hcg2 != null) {
            gU39Hcg2.zDWsfFRp();
        }
        this.v8p4FNN = true;
        hdY4U1I();
        AXWzg4r.rjljd6i(null);
        this.i1TWm = null;
        pnM8H = "";
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String stringExtra = getIntent().getStringExtra("VERTICAL_NAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        iQdQxA(stringExtra, "Ignoring intent. Not adding to queue");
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
        jLPNJQ(false);
        b1ifR025(this.v89owQ);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        p196gc.RFQ3AA8 rfq3aa8;
        super.onResume();
        wfoNLtWI();
        net.one97.paytm.oauth.sprint.login.host.GU39Hcg gU39Hcg = this.nQhc4EwB;
        if (gU39Hcg != null) {
            gU39Hcg.dUI84(lJbmTkk());
        }
        p196gc.RFQ3AA8 rfq3aa9 = this.jMJwZ;
        if (rfq3aa9 != null && rfq3aa9.osx7Pl0E()) {
            this.jMJwZ.zPJpxWz();
        }
        if (p497q7.LNd998w.iQPti(this) && this.rpQQ1bZ) {
            bnJzqfq("USER_ALREADY_LOGGED_IN");
        } else if (this.vdTItb1 && !this.cVvgdo && ((rfq3aa8 = this.jMJwZ) == null || !rfq3aa8.osx7Pl0E())) {
            bnJzqfq("LOGIN_SKIPPED_OR_CANCELLED");
        }
        this.cVvgdo = false;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("IS_FORCE_RESTART", true);
        boolean z10 = this.vdTItb1;
        if (z10) {
            bundle.putBoolean("isRedirectedToH5", z10);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        p497q7.Lx1jI.mO2eijT(this);
        LzHtV.eLbhX59K().eszJ2B0a();
        super.onStop();
    }

    public final void qCGxj(String str) {
        if (TextUtils.isEmpty(str)) {
            Ac.HicDZW.zDWsfFRp(new IllegalAccessError("userInfo is null in case of setSignupEvent"));
        } else {
            CWlPQz9u.eszJ2B0a.q1ORKN(getApplicationContext(), str);
        }
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.N1vNRFSd
    public boolean qCP0O(net.one97.paytm.oauth.sprint.login.handoff.LNd998w lNd998w) {
        return this.jMJwZ.qCP0O(lNd998w);
    }

    public final void qi41xwp(String str) {
        String str2 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.aXYSYCVY;
        String str3 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.XbU7b.aXYSYCVY;
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.uYRSwDm(new D7.AAnYcst(str2, str3, str2, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.eImdmIyv));
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.yxejkub();
        if (str.equals("session_login")) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN(net.one97.paytm.oauth.utils.helper.N1vNRFSd.MY3jR.mTWLV, "true");
        }
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.ivfTYNl(new D7.AAnYcst(str2, str3, str2, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.sVizei));
    }

    public final void r3XKhbvb(String str) {
        CPitRVD.eszJ2B0a(this).wtGiK9b("mobile", str, false);
    }

    public final void rVUZ0kT() {
        if (TextUtils.isEmpty(p497q7.LNd998w.fk0tr(this))) {
            p497q7.Lx1jI.iQPti(this);
        }
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        mY3jR.eszJ2B0a(getApplicationContext()).rjljd6i(new JQAVH(), this.lMYBjm1Z, this.fuOP47Cb, "");
        mY3jR.eszJ2B0a(getApplicationContext()).uTIfLNK0(new Lx1jI(), this.lMYBjm1Z, this.fuOP47Cb);
    }

    public final String sxFvHXY(String str) {
        return "fireBaseId-" + str;
    }

    public int tGEOvI2() {
        net.one97.paytm.oauth.sprint.login.host.QChIE25g.eszJ2B0a.aXYSYCVY(this);
        int i10 = this.uvpAZ;
        if (i10 != -1) {
            return i10;
        }
        FrameLayout frameLayout = new FrameLayout(this);
        int iGenerateViewId = View.generateViewId();
        this.uvpAZ = iGenerateViewId;
        frameLayout.setId(iGenerateViewId);
        frameLayout.setBackgroundColor(UvR31Td.eszJ2B0a.zDWsfFRp(this));
        ViewGroup viewGroup = this.e6J7pX;
        if (viewGroup != null) {
            viewGroup.addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
        } else {
            this.dNE3s.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        }
        net.one97.paytm.oauth.sprint.login.host.CWlPQz9u.eszJ2B0a.eLbhX59K(this, frameLayout);
        return this.uvpAZ;
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.LNd998w
    public boolean u4hrVG5i() {
        p196gc.RFQ3AA8 rfq3aa8 = this.jMJwZ;
        return (rfq3aa8 == null || !rfq3aa8.osx7Pl0E() || this.vdTItb1) ? false : true;
    }

    public void ujRx4Hw0() {
        this.vdTItb1 = true;
    }

    public final boolean verQq() {
        return UpiLandingPageActivity.class.getName().equalsIgnoreCase(getIntent().getStringExtra("resultant activity"));
    }

    public void vpxfL5() {
        CPitRVD.eszJ2B0a(getApplicationContext()).eImdmIyv(p497q7.SFMiYa.KEY_USER_TYPE_SIGN_IN_SHOWN, true, false);
    }

    public final void wfoNLtWI() {
        DrawerLayout drawerLayout = this.sRtu3PUY;
        if (drawerLayout == null) {
            return;
        }
        drawerLayout.zDWsfFRp(8388611);
        this.sRtu3PUY.zDWsfFRp(8388613);
        this.sRtu3PUY.setDrawerLockMode(1, 8388611);
        this.sRtu3PUY.setDrawerLockMode(1, 8388613);
    }

    public final void xUx1Ru() {
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.rJCQt16();
        if (!this.b1ifR025) {
            zECWbFJ();
            jac3rpKK();
            zqnm7T();
        } else if (p497q7.Lx1jI.mdZSo(this) == null || TextUtils.isEmpty(p497q7.Lx1jI.mdZSo(this)) || this.d2pAT) {
            zECWbFJ();
        } else {
            zHXKq7();
        }
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.O0DWnU
    public int xaBTL6e() {
        return this.uvpAZ;
    }

    public final Bundle xdu68(Bundle bundle) {
        if (bundle != null && bundle.containsKey("source") && (bundle.get("source") instanceof Bundle)) {
            return bundle.getBundle("source");
        }
        return null;
    }

    public void yCg4C59z() {
        this.v8p4FNN = false;
        p535rg.LNd998w.eszJ2B0a.aXYSYCVY(this);
        OAuthUtils.sgXstV(getApplicationContext());
        p535rg.AAnYcst.osx7Pl0E("paytm_fullscreen_loader_shown", "");
        nXpFZpm("");
    }

    @Override // net.one97.paytm.oauth.sprint.login.host.FsJiNjAN
    public void ydGaB1bU() {
        if (this.xcLzV) {
            this.xcLzV = false;
            net.one97.paytm.integrity.Bv3FS.eszJ2B0a.zPJpxWz(getApplicationContext());
        }
        if (this.dJso1) {
            this.dJso1 = false;
            eLTtT();
        }
    }

    public final void ydWkWRd(CJRUserInfoV2 cJRUserInfoV2) {
        if (cJRUserInfoV2 == null || cJRUserInfoV2.getUserDefaultInfo() == null) {
            return;
        }
        if (!GTMLoader.pGHyP().sgsBv()) {
            k5jtefQd();
            return;
        }
        if (cJRUserInfoV2.getUserDefaultInfo().isPhoneVerificationStatus()) {
            k5jtefQd();
            return;
        }
        Intent intent = new Intent();
        oXxpXY(intent);
        setResult(-1, intent);
        finish();
    }

    public void yhZm6(String str) {
        if (str == null) {
            str = "";
        }
        Dl.AAnYcst.eLbhX59K(this).aXYSYCVY("requestMNP", new SFMiYa(), str, p481pm.AAnYcst.eszJ2B0a.rtsRj());
    }

    public final void yuVF0a(String str) {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(this);
        aAnYcstEszJ2B0a.wtGiK9b("upi_profile_status", str, false);
        aAnYcstEszJ2B0a.eImdmIyv("is_upi_profile_status_null", str == null, false);
    }

    public final void zECWbFJ() {
        OauthModule.rjljd6i(this, "DEFAULT,USERID,USER_TYPE,USER_ATTRIBUTE,password_status,kyc_state,enc_user_id,psp_deb_info,external_user_id_b62");
    }

    public final void zHXKq7() {
        String str;
        String str2;
        Bundle bundleExtra;
        String string;
        p497q7.SFMiYa.needToRefreshLeftNavigation = true;
        net.one97.paytm.utils.Bv3FS.eszJ2B0a(this, false);
        jMuFaJ();
        if (getIntent().hasExtra("deeplink") || getIntent().hasExtra(p497q7.SFMiYa.DEEPLINK_BUNDLE) || !TextUtils.isEmpty(pnM8H)) {
            if (!TextUtils.isEmpty(getIntent().getStringExtra("deeplink")) && getIntent().getStringExtra("deeplink").contains(p497q7.SFMiYa.URL_TYPE_UPI_LANDING)) {
                net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.eszJ2B0a(getApplicationContext()).uTIfLNK0(new Bv3FS(), "", "");
                return;
            }
            String stringExtra = getIntent().getStringExtra("deeplink");
            if (TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(pnM8H)) {
                stringExtra = pnM8H;
            }
            Bundle bundleExtra2 = getIntent().getBundleExtra(p497q7.SFMiYa.DEEPLINK_BUNDLE);
            if (bundleExtra2 == null) {
                bundleExtra2 = new Bundle();
            }
            cHqesYC(stringExtra, bundleExtra2);
        }
        if (getIntent().getStringExtra("resultant activity") == null) {
            if (this.fhDfH != null) {
                Intent intent = new Intent();
                intent.putExtra(p497q7.SFMiYa.KEY_PRODUCT_DETAILS, this.fhDfH);
                oXxpXY(intent);
                setResult(-1, intent);
            } else if (getIntent().hasExtra(p497q7.SFMiYa.EXTRA_BRANCH_URL)) {
                Intent intent2 = new Intent();
                intent2.putExtra(p497q7.SFMiYa.EXTRA_BRANCH_URL, getIntent().getStringExtra(p497q7.SFMiYa.EXTRA_BRANCH_URL));
                oXxpXY(intent2);
                setResult(-1, intent2);
            } else if (getIntent().hasExtra(p497q7.SFMiYa.BRANCH_DEEPLINK_KEY)) {
                String stringExtra2 = getIntent().getStringExtra(p497q7.SFMiYa.BRANCH_DEEPLINK_KEY);
                try {
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        Gyx10a.eszJ2B0a.rjljd6i(this, stringExtra2, null);
                    }
                } catch (Exception e10) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e10.getMessage();
                    }
                }
            } else {
                Intent intent3 = new Intent();
                intent3.putExtra("previous_screen", this.v5dmPkk);
                Bundle bundleExtra3 = getIntent().getBundleExtra("resultant activity_bundle");
                if (bundleExtra3 != null) {
                    intent3.putExtras(bundleExtra3);
                }
                oXxpXY(intent3);
                setResult(-1, intent3);
            }
            LzHtV.eLbhX59K().eszJ2B0a();
            String stringExtra3 = getIntent().getStringExtra("deeplink");
            if (stringExtra3 == null || !stringExtra3.contains(ECK8f.eszJ2B0a.ivfTYNl())) {
                finish();
                return;
            }
            return;
        }
        String stringExtra4 = getIntent().getStringExtra("resultant activity");
        String stringExtra5 = getIntent().hasExtra("resultant fragment type") ? getIntent().getStringExtra("resultant fragment type") : null;
        StringBuilder sb2 = new StringBuilder();
        String str3 = stringExtra5;
        sb2.append("TargetClass ");
        sb2.append(stringExtra4);
        PGzD6265.zPJpxWz("AJRAuthActivity", sb2.toString());
        try {
            Intent intent4 = new Intent(this, Class.forName(stringExtra4));
            if (this.yTL1Gt) {
                intent4.addFlags(65536);
            }
            if (!getIntent().hasExtra("resultant activity_bundle") || (bundleExtra = getIntent().getBundleExtra("resultant activity_bundle")) == null) {
                str2 = stringExtra4;
            } else {
                try {
                    if (!bundleExtra.containsKey("origin") || (string = bundleExtra.getString("origin")) == null) {
                        str2 = stringExtra4;
                    } else {
                        str2 = stringExtra4;
                        try {
                            if (string.equalsIgnoreCase("deeplinking") || string.equalsIgnoreCase(p497q7.SFMiYa.ORIGIN_PUSH_NOTIFICATION)) {
                                intent4.putExtra("origin", string);
                                intent4.putExtra("extra_home_data", bundleExtra.getSerializable("extra_home_data"));
                                intent4.putExtra(p497q7.SFMiYa.ORDER_DETAIL_DEEPLINK, getIntent().getStringExtra(p497q7.SFMiYa.ORDER_DETAIL_DEEPLINK));
                                intent4.putExtra(p497q7.SFMiYa.MP_ORDER_SUMMARY_URL, getIntent().getStringExtra(p497q7.SFMiYa.MP_ORDER_SUMMARY_URL));
                                if (bundleExtra.containsKey(p497q7.SFMiYa.KYC_DEEPLINK_PAN)) {
                                    intent4.putExtra(p497q7.SFMiYa.KYC_DEEPLINK_PAN, true);
                                } else if (bundleExtra.containsKey("passcode")) {
                                    intent4.putExtra("passcode", true);
                                } else if (bundleExtra.containsKey(p497q7.SFMiYa.IS_BENEFICIARY_DEEPLINK)) {
                                    intent4.putExtra(p497q7.SFMiYa.IS_BENEFICIARY_DEEPLINK, true);
                                } else if (bundleExtra.containsKey(p497q7.SFMiYa.PRIME_LOGIN)) {
                                    intent4.putExtra(p497q7.SFMiYa.PRIME_LOGIN, true);
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            try {
                                if (p497q7.Lx1jI.jAM6dcNA) {
                                    e.getMessage();
                                }
                            } catch (ActivityNotFoundException unused) {
                                Ac.HicDZW.zDWsfFRp(new ActivityNotFoundException("ANFE " + str2));
                                ncaY0ovd(true);
                                return;
                            } catch (ClassNotFoundException unused2) {
                                str = str2;
                                Ac.HicDZW.zDWsfFRp(new ClassNotFoundException("CNFE " + str));
                                ncaY0ovd(true);
                                return;
                            }
                        }
                    }
                    if (bundleExtra.containsKey("is_deep_linking_data")) {
                        intent4.putExtra("is_deep_linking_data", bundleExtra.getBoolean("is_deep_linking_data"));
                    }
                    if (bundleExtra.containsKey("order_id")) {
                        intent4.putExtra("order_id", getIntent().getStringExtra("order_id"));
                    }
                } catch (Exception e12) {
                    e = e12;
                    str2 = stringExtra4;
                }
                intent4.putExtras(bundleExtra);
            }
            if (str3 != null) {
                intent4.putExtra("resultant fragment type", str3);
            }
            intent4.putExtra("current_catalog", this.pz7TsV);
            intent4.putExtra(p497q7.SFMiYa.EXTRA_INTENT_FREQUENT_ORDERS, this.ca3iT);
            intent4.putExtra(p497q7.SFMiYa.IS_FROM_SIGNUP, this.xKNXp);
            oXxpXY(intent4);
            startActivity(intent4);
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("ajr_auth_activity_finish", "AJRAuthActivity", "", "FINISH_WITH_START_TARGET_ACTIVITY", "", 0, CJRCommonNetworkCall.VerticalId.AUTH.name()));
            ncaY0ovd(false);
        } catch (ActivityNotFoundException unused3) {
            str2 = stringExtra4;
        } catch (ClassNotFoundException unused4) {
            str = stringExtra4;
        }
    }

    public final void zLvhw(String str) {
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UserIdPresent: ");
        sb2.append(!TextUtils.isEmpty(str));
        n1vNRFSdUTIfLNK0.logHawEyeEvent(new p475pg.Gyx10a("LoginSignupPulse", sb2.toString(), "", "", "sendLoginSignupEvents", 200, CJRCommonNetworkCall.VerticalId.AUTH.name()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.iSYsk6K);
        arrayList.add(this.p6iT88D);
        arrayList.add(this.mMP995);
        if (H8UuVVi.eszJ2B0a.eszJ2B0a(this, OAuthPreferenceHelper.eszJ2B0a.oZ7qYn())) {
            arrayList.add(0, "location_flow_enabled");
        } else {
            arrayList.add(0, "location_flow_disabled");
        }
        EY5bX.eszJ2B0a(arrayList);
        aIDER();
        if (this.xKNXp) {
            hTBFqFPh(Ac.RFQ3AA8.GTM_EVENT_SIGN_UP_SUCCESSFUL, arrayList, this.vuQglJb == Qq2TyU2J.CLAIM ? "claim_signup" : "signup", "login_signup", "");
            qCGxj(str);
            return;
        }
        hTBFqFPh(Ac.RFQ3AA8.GTM_EVENT_LOGIN_SUCCESSFUL, arrayList, this.vuQglJb == Qq2TyU2J.CLAIM ? "claim_login" : "login", "login_signup", "");
        if (TextUtils.isEmpty(str)) {
            Ac.HicDZW.zDWsfFRp(new IllegalAccessError("userInfo is null in case of loginEvent"));
        } else {
            CWlPQz9u.eszJ2B0a.oZ7qYn(getApplicationContext(), str);
        }
    }

    public void zQo6G() {
        this.vdTItb1 = true;
        String strIQPti = p497q7.Lx1jI.iQPti(this);
        String str = this.kZTVc;
        if (str != null) {
            strIQPti = str;
        }
        String stringExtra = "";
        if (strIQPti == null) {
            strIQPti = "";
        }
        if (getIntent() != null && getIntent().hasExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME) && getIntent().getStringExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME) != null) {
            stringExtra = getIntent().getStringExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME);
        }
        String stringExtra2 = getIntent().getStringExtra("login_reason");
        Bundle bundle = new Bundle();
        bundle.putString("login_reason", stringExtra2);
        bbm3Ae8Q("fullscreen_login", strIQPti, stringExtra, bundle);
    }

    public final void zqnm7T() {
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(this));
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class W7Cnq5 implements UpdateMultiConsentListener {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ HashMap eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;

        public W7Cnq5(String str, String str2, HashMap map) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = map;
        }

        @Override // net.one97.paytm.ups.listener.UpdateMultiConsentListener
        public void onConsentUpdateSuccess(boolean z10, MultiPutConsentResponse multiPutConsentResponse) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("whatsapp and sms");
            AJRAuthActivity.this.hTBFqFPh("ups_consent_success", arrayList, null, this.eszJ2B0a, this.aXYSYCVY);
            HashMap map = new HashMap(this.eLbhX59K);
            map.remove(ContactsConstant.CONTACTS_CONSENT_KEY);
            net.one97.paytm.smssdk.JQAVH.eszJ2B0a.d3penA(map);
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void syncNotRequired() {
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void onConsentUpdateFailure(boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class JQAVH implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public JQAVH() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ String njNibPNp;

        public AAnYcst(String str) {
            this.njNibPNp = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if ((iJRPaytmDataModel instanceof EnrichmentModel) && "SUCCESS".equals(((EnrichmentModel) iJRPaytmDataModel).getStatus())) {
                CPitRVD.aXYSYCVY(AJRAuthActivity.this.getApplicationContext()).eImdmIyv(AJRAuthActivity.this.sxFvHXY(this.njNibPNp), true, false);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class SFMiYa implements Ml.JQAVH {
        public SFMiYa() {
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            AJRAuthActivity.this.t6vEnjR = ((CJRInstantOperator) iJRPaytmDataModel).getPostPaid();
            CPitRVD.aXYSYCVY(AJRAuthActivity.this.getApplicationContext()).wtGiK9b("is_postpaid", String.valueOf(AJRAuthActivity.this.t6vEnjR), true);
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        }
    }
}
