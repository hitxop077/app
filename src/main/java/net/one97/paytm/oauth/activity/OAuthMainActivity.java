package net.one97.paytm.oauth.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.MY3jR;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OAuthMainActivity;
import net.one97.paytm.oauth.asynctask.EncryptedTokenWorker;
import net.one97.paytm.oauth.fragment.ProgressView;
import net.one97.paytm.oauth.models.OAuthResponse;
import net.one97.paytm.oauth.utils.HicDZW;
import net.one97.paytm.oauth.utils.I1KGSb0S;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.Qq2TyU2J;
import net.one97.paytm.oauth.utils.UjGBKKw;
import net.one97.paytm.oauth.utils.helper.JQAVH;
import net.one97.paytm.oauth.viewmodel.OAuthViewModel;
import p261ig.Gyx10a;
import p261ig.JmXmcSi;
import p261ig.LNd998w;
import p261ig.Lx1jI;
import p261ig.NUIvmoc;
import p261ig.O5Z56VT6;
import p261ig.VI3TfJlk;
import p475pg.LksRT6;
import p475pg.N1vNRFSd;
import p475pg.OauthSuccessModel;
import p475pg.U080F;
import p475pg.XbU7b;
import p475pg.ZKBAd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class OAuthMainActivity extends OAuthBaseActivity implements View.OnClickListener {
    public Qq2TyU2J aunfN;
    public Animation bBHqyf;
    public OAuthResponse c7YX1WU9;
    public String dNE3s;
    public ViewGroup fdmP9GD;
    public IDClkQ0 gWHlGdCk;
    public ImageView gmzPK;
    public String gzG2nSGx;
    public boolean kEFka3;
    public String lxTJQA;
    public ConstraintLayout qLTwSRg;
    public boolean rNBr2J6;
    public boolean sRtu3PUY;
    public String tsE7SX;
    public OAuthViewModel vskcqLTQ;
    public ProgressView xINpNt2d;
    public Animation xnFvJEz;
    public boolean ytgMq;
    public Guideline zYD7SXW6;
    public boolean pz7TsV = false;
    public String i2VlO = "91";
    public String zigsCJW = "IN";
    public boolean ca3iT = false;
    public Handler cOkM2 = new Handler();
    public String lw3QOa = "";
    public I1KGSb0S nhkrxQ = new I1KGSb0S();
    public String unpHX = "FRAGMENT_LOGIN_MOBILE";
    public String jac3rpKK = "FRAGMENT_LOGIN_MOBILE";
    public String egwiL = "";
    public int hPPIn = 0;
    public String tEbMphw = null;
    public String vzUOf = null;
    public Runnable mmRtg = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OAuthMainActivity.this.qLTwSRg.isShown()) {
                OAuthMainActivity.this.qLTwSRg.startAnimation(OAuthMainActivity.this.xnFvJEz);
                OAuthMainActivity.this.qLTwSRg.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Function1 {
        public MY3jR() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Boolean bool) {
            return null;
        }
    }

    private void jac3rpKK(U080F u080f, String str) {
        if (str.equalsIgnoreCase("oauthV2authorizeSv1") && this.hPPIn < 2 && u080f != null && u080f.getCustomError().mErrorType == NetworkCustomError.ErrorType.TimeOutError) {
            nhkrxQ(this.vzUOf, this.tEbMphw, true);
            return;
        }
        if (str.equalsIgnoreCase("oauthauthorizeinitSv1") && this.hPPIn < 2 && u080f != null && u080f.getCustomError().mErrorType == NetworkCustomError.ErrorType.TimeOutError) {
            qLTwSRg(this.dNE3s, this.tEbMphw, true);
            return;
        }
        tEbMphw();
        if (u080f == null || !OAuthUtils.jdF33N(this, null, u080f.getCustomError())) {
            p416ng.AAnYcst.rjljd6i(this, getString(NUIvmoc.some_went_wrong), null);
        }
    }

    private void tsE7SX() {
        this.zYD7SXW6 = (Guideline) findViewById(VI3TfJlk.guideline);
        this.gmzPK = (ImageView) findViewById(VI3TfJlk.top_backIcon);
        if (OauthModule.q1ORKN().qLLw0g()) {
            this.gmzPK.setVisibility(8);
        }
        nimiGA();
        this.qLTwSRg = (ConstraintLayout) findViewById(VI3TfJlk.layoutPwdSuccess);
        findViewById(VI3TfJlk.btnOk).setOnClickListener(this);
        this.gmzPK.setOnClickListener(this);
    }

    public final void c7YX1WU9(String str) {
        if (!OAuthUtils.wtGiK9b(this)) {
            t6vEnjR(getString(NUIvmoc.txt_verifying_details));
        }
        this.vskcqLTQ.n40GqHTQ(str).observe(this, new RNKsLmd() { // from class: jg.VI3TfJlk
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.jjhZYMmG((JmXmcSi) obj);
            }
        });
    }

    public final void dUMDR3() {
        this.vskcqLTQ.vY04b().observe(this, new RNKsLmd() { // from class: jg.Bv3FS
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.xDFeab8G((OauthSuccessModel) obj);
            }
        });
    }

    public void fuOP47Cb(String str, boolean z10) {
        this.pz7TsV = z10;
        if (this.xINpNt2d == null) {
            ProgressView progressView = (ProgressView) LayoutInflater.from(this).inflate(Gyx10a.progress_view, this.fdmP9GD, false);
            this.xINpNt2d = progressView;
            this.fdmP9GD.addView(progressView, new RelativeLayout.LayoutParams(-1, -1));
            this.xINpNt2d.setAlpha(1.0f);
        }
        this.xINpNt2d.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void gWHlGdCk(JmXmcSi jmXmcSi) {
        int i10 = jmXmcSi.eszJ2B0a;
        if (i10 != 101) {
            if (i10 == 102) {
                jac3rpKK((U080F) jmXmcSi.aXYSYCVY, "oauthV2authorizeSv1");
            }
        } else {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) jmXmcSi.aXYSYCVY;
            if ("BE1400001".equals(n1vNRFSd.getResponseCode())) {
                pLwVUFgf(n1vNRFSd.getData().getCode(), this.ca3iT, this.dNE3s, this.aunfN, this.lxTJQA);
            } else {
                p416ng.AAnYcst.rjljd6i(this, n1vNRFSd.getMessage(), null);
            }
        }
    }

    public final /* synthetic */ void iKLSkMU1(OauthSuccessModel oauthSuccessModel) {
        pLwVUFgf(oauthSuccessModel.getAuthCodeOrStateToken(), oauthSuccessModel.isSignUp(), oauthSuccessModel.getMobileNumber(), oauthSuccessModel.getFlowType(), oauthSuccessModel.getPreviousScreen());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void jjhZYMmG(JmXmcSi jmXmcSi) {
        int i10 = jmXmcSi.eszJ2B0a;
        if (i10 == 101) {
            unpHX((IJRPaytmDataModel) jmXmcSi.aXYSYCVY);
        } else if (i10 == 102) {
            jac3rpKK((U080F) jmXmcSi.aXYSYCVY, "oauthTokenV3");
        }
    }

    public final void lMYBjm1Z() {
        try {
            getSupportFragmentManager().iQJlO("login_singup", 1);
        } catch (IllegalStateException e10) {
            e10.getLocalizedMessage();
        }
    }

    public final void nhkrxQ(String str, String str2, boolean z10) {
        this.hPPIn = !z10 ? 0 : this.hPPIn + 1;
        this.vskcqLTQ.pRC4y(str, str2).observe(this, new RNKsLmd() { // from class: jg.Gyx10a
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.gWHlGdCk((JmXmcSi) obj);
            }
        });
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1093) {
            if (intent != null) {
                getIntent().putExtra(SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, intent.getStringExtra(SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME));
            }
            lMYBjm1Z();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ProgressView progressView = this.xINpNt2d;
        if (progressView != null && progressView.isShown()) {
            if (this.pz7TsV) {
                tEbMphw();
            }
        } else {
            OAuthUtils.zPJpxWz(this, "login_back_clicked", "/login_full_home");
            if (net.one97.paytm.oauth.utils.helper.N1vNRFSd.zDWsfFRp() != null) {
                net.one97.paytm.oauth.utils.helper.N1vNRFSd.rJCQt16();
            }
            setResult(0, new Intent().putExtra("is_back_pressed", true));
            super.onBackPressed();
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == VI3TfJlk.top_backIcon) {
            OAuthUtils.zPJpxWz(this, "login_back_clicked", "/login_full_home");
            onBackPressed();
        } else if (view.getId() == VI3TfJlk.btnOk) {
            this.qLTwSRg.setVisibility(8);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.vskcqLTQ = (OAuthViewModel) new KpPYc30(this, new Bg.MY3jR(getApplication(), new String[0])).eszJ2B0a(OAuthViewModel.class);
        setContentView(Gyx10a.activity_oauth_main);
        this.fdmP9GD = (ViewGroup) findViewById(VI3TfJlk.root);
        this.bBHqyf = AnimationUtils.loadAnimation(getApplicationContext(), Lx1jI.slide_in_top);
        this.xnFvJEz = AnimationUtils.loadAnimation(getApplicationContext(), Lx1jI.slide_out_top);
        this.gWHlGdCk = p354lg.N1vNRFSd.njNibPNp.zDWsfFRp(this, new MY3jR());
        if (!OauthModule.uTIfLNK0().isPreviewCompleted()) {
            this.sRtu3PUY = true;
            OauthModule.uTIfLNK0().markPreviewCompleted();
            getIntent().putExtra(SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "/");
        }
        tsE7SX();
        ytgMq();
    }

    @Override // net.one97.paytm.oauth.activity.OAuthBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.gWHlGdCk.dUI84(new CancellationException());
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getBooleanExtra("login", false)) {
            lMYBjm1Z();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        boolean booleanExtra = getIntent().getBooleanExtra(SFMiYa.OAUTH_EXTRA_FORGOT_PWD, false);
        this.kEFka3 = booleanExtra;
        if (booleanExtra) {
            rpQQ1bZ();
        } else {
            vzUOf(false);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (OAuthUtils.fk0tr()) {
            Intent intent = new Intent();
            intent.putExtra("auth_login_error", "user_already_logged_in");
            setResult(0, intent);
            finish();
        }
    }

    @Override // net.one97.paytm.oauth.activity.OAuthBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        OAuthUtils.bsO5Vo(this);
        vzUOf(true);
    }

    public final void pJRO5() {
        getWindow().getAttributes().windowAnimations = O5Z56VT6.Fade;
        Intent intent = new Intent();
        intent.putExtra("token", this.lw3QOa);
        intent.putExtra("auth_flow", this.aunfN);
        intent.putExtra("previous_screen", this.lxTJQA);
        intent.putExtra("ups_consent", this.ytgMq);
        intent.putExtra("ups_consent_box_visible", this.rNBr2J6);
        intent.putExtra("is_device_binding_2fa", this.tsE7SX);
        if (!TextUtils.isEmpty(this.dNE3s)) {
            intent.putExtra("login_mobile", this.dNE3s);
        }
        intent.putExtra("is_new_signup", this.ca3iT);
        intent.putExtra("oauth_response", this.c7YX1WU9);
        if (this.sRtu3PUY) {
            intent.putExtra("isUpiFlow", true);
        }
        setResult(-1, intent);
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.rJCQt16();
        finish();
    }

    public void pLwVUFgf(String str, boolean z10, String str2, Qq2TyU2J qq2TyU2J, String str3) {
        this.dNE3s = str2;
        this.ca3iT = z10;
        this.aunfN = qq2TyU2J;
        this.lxTJQA = str3;
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper.oqgjooY(z10);
        oAuthPreferenceHelper.zgyCN88q(-1L);
        if (z10) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN(net.one97.paytm.oauth.utils.helper.N1vNRFSd.MY3jR.aXYSYCVY, "true");
        } else {
            HicDZW.eszJ2B0a.yxejkub();
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN(net.one97.paytm.oauth.utils.helper.N1vNRFSd.MY3jR.aXYSYCVY, SDKConstants.FALSE);
        }
        if (!LNd998w.bsO5Vo().cSo0B() || !LNd998w.bsO5Vo().eTQUrp() || TextUtils.isEmpty(oAuthPreferenceHelper.nyeBEo())) {
            oAuthPreferenceHelper.cNOKsX(JQAVH.eszJ2B0a.oZ7qYn(this));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c7YX1WU9(str);
    }

    public final void qLTwSRg(String str, String str2, boolean z10) {
        this.hPPIn = !z10 ? 0 : this.hPPIn + 1;
        this.vskcqLTQ.mdZSo(str, str2, this.i2VlO).observe(this, new RNKsLmd() { // from class: jg.U080F
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.rNBr2J6((JmXmcSi) obj);
            }
        });
    }

    public final /* synthetic */ void qfNLGfG(LksRT6 lksRT6) {
        throw null;
    }

    public final void rIHX3() {
        this.vskcqLTQ.vZ7b2().observe(this, new RNKsLmd() { // from class: jg.VVpVRy
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.iKLSkMU1((OauthSuccessModel) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void rNBr2J6(JmXmcSi jmXmcSi) {
        int i10 = jmXmcSi.eszJ2B0a;
        if (i10 != 101) {
            if (i10 == 102) {
                jac3rpKK((U080F) jmXmcSi.aXYSYCVY, "oauthauthorizeinitSv1");
            }
        } else {
            p475pg.LNd998w lNd998w = (p475pg.LNd998w) jmXmcSi.aXYSYCVY;
            if ("BE1400001".equals(lNd998w.getResponseCode())) {
                nhkrxQ(lNd998w.getData().getAuthenticationValueType(), lNd998w.getData().getStateToken(), false);
            } else {
                p416ng.AAnYcst.rjljd6i(this, lNd998w.getMessage(), null);
            }
        }
    }

    public void rVVCuD(String str, String str2, boolean z10, Qq2TyU2J qq2TyU2J, String str3, String str4, String str5, String str6) {
        this.dNE3s = str;
        this.i2VlO = str5;
        this.zigsCJW = str6;
        this.ca3iT = z10;
        this.aunfN = qq2TyU2J;
        this.lxTJQA = str3;
        this.tsE7SX = str4;
        qLTwSRg(str, str2, false);
    }

    public void rpQQ1bZ() {
        this.qLTwSRg.setVisibility(0);
        Animation animation = this.bBHqyf;
        if (animation != null) {
            this.qLTwSRg.startAnimation(animation);
        }
        this.cOkM2.postDelayed(this.mmRtg, SFMiYa.ANIM_VIEWPAGER_DELAY);
    }

    public void t6vEnjR(String str) {
        fuOP47Cb(str, false);
    }

    public void tEbMphw() {
        ProgressView progressView = this.xINpNt2d;
        if (progressView != null) {
            progressView.setVisibility(8);
        }
    }

    public final void unpHX(IJRPaytmDataModel iJRPaytmDataModel) {
        OAuthMainActivity oAuthMainActivity;
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.rJCQt16();
        if (iJRPaytmDataModel instanceof XbU7b) {
            String accessToken = ((XbU7b) iJRPaytmDataModel).getAccessToken();
            this.lw3QOa = accessToken;
            OAuthPreferenceHelper.eszJ2B0a.e13FQ6(accessToken);
        } else if (iJRPaytmDataModel instanceof ZKBAd) {
            this.lw3QOa = UjGBKKw.q1ORKN((ZKBAd) iJRPaytmDataModel);
        }
        if (this.kEFka3) {
            oAuthMainActivity = this;
            OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(oAuthMainActivity, "forgot_password", "forgot_password_login_success", new ArrayList(), null, "/signup", "oauth", null);
        } else {
            oAuthMainActivity = this;
        }
        if (TextUtils.isEmpty(oAuthMainActivity.lw3QOa)) {
            tEbMphw();
            p497q7.Lx1jI.iu8f9oI(this, getString(NUIvmoc.oauth_error), getString(NUIvmoc.some_went_wrong));
            return;
        }
        p497q7.Lx1jI.bxY7oY(this, oAuthMainActivity.dNE3s);
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper.aB0u11(oAuthMainActivity.i2VlO);
        oAuthPreferenceHelper.sgCXktTD(oAuthMainActivity.zigsCJW);
        String.valueOf(p497q7.Lx1jI.rJZoEBN(this));
        OauthModule.uTIfLNK0().saveSSOToken(oAuthMainActivity.lw3QOa);
        if (!TextUtils.isEmpty(oAuthMainActivity.gzG2nSGx)) {
            oAuthPreferenceHelper.qCP0O(oAuthMainActivity.gzG2nSGx);
        }
        EncryptedTokenWorker.INSTANCE.eszJ2B0a();
        oAuthMainActivity.c7YX1WU9 = new OAuthResponse.Builder(oAuthMainActivity.lw3QOa, oAuthMainActivity.dNE3s).zDWsfFRp(oAuthMainActivity.ca3iT).eLbhX59K(oAuthPreferenceHelper.f4bPf()).aXYSYCVY(oAuthPreferenceHelper.myMyVU()).eszJ2B0a();
        pJRO5();
    }

    public final void utI2b6() {
        this.vskcqLTQ.i8UtiT().observe(this, new RNKsLmd() { // from class: jg.SFMiYa
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                OAuthMainActivity oAuthMainActivity = this.njNibPNp;
                MY3jR.eszJ2B0a(obj);
                oAuthMainActivity.qfNLGfG(null);
            }
        });
    }

    public final void vzUOf(boolean z10) {
        if (z10) {
            this.cOkM2.removeCallbacksAndMessages(null);
        }
        this.qLTwSRg.setVisibility(8);
    }

    public final /* synthetic */ void xDFeab8G(OauthSuccessModel oauthSuccessModel) {
        rVVCuD(oauthSuccessModel.getMobileNumber(), oauthSuccessModel.getAuthCodeOrStateToken(), oauthSuccessModel.isSignUp(), oauthSuccessModel.getFlowType(), oauthSuccessModel.getPreviousScreen(), "claim", oauthSuccessModel.getCountryCode(), oauthSuccessModel.getIsoCode());
    }

    public final void ytgMq() {
        dUMDR3();
        rIHX3();
        utI2b6();
    }
}
