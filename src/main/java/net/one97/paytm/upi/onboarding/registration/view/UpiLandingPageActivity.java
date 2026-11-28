package net.one97.paytm.upi.onboarding.registration.view;

import Hj.AXWzg4r;
import Mj.UpiSinglePspBankAccount;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.tabs.TabLayout;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.U080F;
import net.one97.paytm.upi.common.util.UpiCirclePageIndicator;
import net.one97.paytm.upi.onboarding.profile.view.UpiProfileAccountDetailActivity;
import net.one97.paytm.upi.onboarding.profile.view.UpiProfileActivity;
import net.one97.paytm.upi.onboarding.profile.view.UpiProfileCreateVpaActivity;
import net.one97.paytm.upi.transaction.mandate.ipo.activities.IPOLandingActivity;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiLandingPageActivity extends PaytmActivity implements View.OnClickListener, p177fo.AAnYcst {
    public boolean aunfN;
    public RelativeLayout bBHqyf;
    public boolean c7YX1WU9;
    public p177fo.MY3jR cOkM2;
    public LinearLayout ca3iT;
    public FrameLayout dNE3s;
    public boolean egwiL;
    public ViewPager fdmP9GD;
    public TextView gmzPK;
    public boolean gzG2nSGx;
    public boolean hPPIn;
    public LottieAnimationView i2VlO;
    public boolean jac3rpKK;
    public boolean kEFka3;
    public ProgressDialog lw3QOa;
    public UpiSinglePspBankAccount lxTJQA;
    public String nhkrxQ;
    public FrameLayout pz7TsV;
    public View qLTwSRg;
    public UpiCirclePageIndicator sRtu3PUY;
    public RelativeLayout tEbMphw;
    public String tsE7SX;
    public boolean unpHX;
    public int vo5p9AUA;
    public TabLayout vskcqLTQ;
    public String vzUOf;
    public TextView xINpNt2d;
    public TextView xnFvJEz;
    public ConstraintLayout ytgMq;
    public TextView zYD7SXW6;
    public LinearLayout zigsCJW;
    public BroadcastReceiver njNibPNp = new LNd998w();
    public BroadcastReceiver rNBr2J6 = new N1vNRFSd();
    public String gWHlGdCk = "";
    public Boolean mmRtg = Boolean.FALSE;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements DialogInterface.OnClickListener {
        public Bv3FS() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            UpiLandingPageActivity.this.cOkM2.aXYSYCVY(false);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements View.OnClickListener {
        public GU39Hcg() {
        }

        public final /* synthetic */ void aXYSYCVY() {
            UpiLandingPageActivity.this.i2VlO();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR = new net.one97.paytm.upi.onboarding.registration.view.MY3jR();
            Bundle bundle = new Bundle();
            bundle.putBoolean("from_upi_landing", true);
            mY3jR.setArguments(bundle);
            mY3jR.zECWbFJ(new net.one97.paytm.upi.onboarding.registration.view.MY3jR.InterfaceC2062MY3jR() { // from class: ho.RFQ3AA8
                @Override // net.one97.paytm.upi.onboarding.registration.view.MY3jR.InterfaceC2062MY3jR
                public final void onDismiss() {
                    this.eszJ2B0a.aXYSYCVY();
                }
            });
            mY3jR.show(UpiLandingPageActivity.this.getSupportFragmentManager(), "");
            Qq2TyU2J.eszJ2B0a(UpiLandingPageActivity.this, "bhim_upi", "upi_profile_security_know_more_clicked", "", "", "", "TPAP_UPI");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements View.OnClickListener {
        public HicDZW() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UpiLandingPageActivity.this.cOkM2 != null) {
                UpiLandingPageActivity.this.cOkM2.start();
                boolean unused = UpiLandingPageActivity.this.aunfN;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements View.OnClickListener {
        public final /* synthetic */ ItX6BnZf njNibPNp;

        public JQAVH(ItX6BnZf itX6BnZf) {
            this.njNibPNp = itX6BnZf;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends BroadcastReceiver {
        public LNd998w() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("action_reload_upi".equalsIgnoreCase(intent.getAction())) {
                UpiLandingPageActivity.this.unpHX = intent.getBooleanExtra("reload_upi_transactions", false);
                UpiLandingPageActivity.this.jac3rpKK = intent.getBooleanExtra("reload_upi_pending_requests", false);
                UpiLandingPageActivity.this.qfNLGfG();
                UpiLandingPageActivity.this.xDFeab8G();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements View.OnClickListener {
        public Lx1jI() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpiLandingPageActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends BroadcastReceiver {
        public N1vNRFSd() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !intent.getAction().equals("refresh_upi_landing_receiver")) {
                return;
            }
            UpiLandingPageActivity.this.c7YX1WU9 = intent.getBooleanExtra("refresh_upi_landing", false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            UpiLandingPageActivity.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnClickListener {
        public XbU7b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QChIE25g.zDWsfFRp().ivfTYNl().egsKh(UpiLandingPageActivity.this, "paytmmp://csttree?featuretype=cst_issue&verticalid=1000520");
        }
    }

    private void dUMDR3() {
        UpiPluginBankLAPActivity.sRtu3PUY(this, 31);
    }

    private void fdmP9GD(int i10) {
        Intent intent = new Intent(this, (Class<?>) UPISettingsActivity.class);
        intent.putExtra("redirect", i10);
        startActivityForResult(intent, i10);
    }

    private void lMYBjm1Z() {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.aXYSYCVY(false);
        mY3jR.ivfTYNl(Gyx10a.upi_post_deregister_msg);
        mY3jR.setPositiveButton(Gyx10a.f4064ok, new RFQ3AA8());
        mY3jR.uYRSwDm();
    }

    private void nhkrxQ() {
        if (getIntent() != null && getIntent().hasExtra("extra_screenName")) {
            String stringExtra = getIntent().getStringExtra("extra_screenName");
            this.vzUOf = stringExtra;
            if (stringExtra == null) {
                this.vzUOf = "";
            }
        }
        if (getIntent() != null && getIntent().hasExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY)) {
            String stringExtra2 = getIntent().getStringExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY);
            this.tsE7SX = stringExtra2;
            if (stringExtra2 == null) {
                this.tsE7SX = "";
            }
        }
        O0DWnU.eszJ2B0a("UPI_Deb", "UpiLandingPageActivity#[screenName= " + this.vzUOf + ", flowName=" + this.tsE7SX + "]");
    }

    private void pJRO5(String str) {
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.lw3QOa = progressDialog;
        progressDialog.setMessage(str);
        this.lw3QOa.setCancelable(false);
        this.lw3QOa.show();
    }

    private void pLwVUFgf() {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.aXYSYCVY(true);
        mY3jR.ivfTYNl(Gyx10a.upi_deregister_msg);
        mY3jR.uTIfLNK0(Gyx10a.upi_deregister_profile);
        mY3jR.setPositiveButton(Gyx10a.f4064ok, new Bv3FS());
        mY3jR.setNegativeButton(Gyx10a.cancel, new MY3jR());
        mY3jR.uYRSwDm();
    }

    private void rVVCuD() {
        Toolbar toolbar = (Toolbar) findViewById(net.one97.paytm.upi.Bv3FS.toolbar);
        toolbar.findViewById(net.one97.paytm.upi.Bv3FS.iv_back_arrow).setOnClickListener(new Lx1jI());
        setSupportActionBar(toolbar);
    }

    public static void t6vEnjR(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) UPISettingsActivity.class);
        intent.putExtra("invokedFromPaytmHome", true);
        intent.putExtra("extra_screenName", str);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str2);
        context.startActivity(intent);
    }

    private void zPJpxWz() {
        ProgressDialog progressDialog = this.lw3QOa;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.lw3QOa.dismiss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (QChIE25g.zDWsfFRp().ivfTYNl() == null) {
            super.attachBaseContext(context);
        }
        ContextWrapper contextWrapperIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl().ivfTYNl(context);
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // p177fo.AAnYcst
    public void dUI84(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str) {
        SingleBankLinkingActivity.fdmP9GD(this, c1889MY3jR, str, 34, Boolean.FALSE, this.vzUOf, this.tsE7SX);
    }

    @Override // p177fo.AAnYcst
    public void eImdmIyv() {
        UpiProfileCreateVpaActivity.z4RQA(this, 33, this.vzUOf, this.tsE7SX);
    }

    @Override // p177fo.AAnYcst
    public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        SFMiYa.eLbhX59K(this.i2VlO);
        this.zigsCJW.setVisibility(0);
        this.fdmP9GD.setVisibility(8);
        this.sRtu3PUY.setVisibility(8);
        if (n1vNRFSd != null) {
            if ("401".equalsIgnoreCase(n1vNRFSd.getMessage()) || "401".equalsIgnoreCase(n1vNRFSd.getmErrorCode()) || "410".equalsIgnoreCase(n1vNRFSd.getmErrorCode())) {
                QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(this, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), UpiLandingPageActivity.class.getName(), null, "");
            }
        }
    }

    public final void fUgw8K() {
        Qq2TyU2J.aXYSYCVY(this, "paytm_bhim_upi", "recent_payments_clicked", "", "", "", "/bhim-upi/landing-screen", "paytm");
    }

    public final void fuOP47Cb() {
        IPOLandingActivity.INSTANCE.eszJ2B0a(this, so.RFQ3AA8.AAnYcst.INSTANCE);
    }

    public void gWHlGdCk() {
        aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(new Intent("action_refresh_linked_accounts"));
    }

    public final void i2VlO() {
        this.qLTwSRg.setVisibility(8);
    }

    public final void iKLSkMU1(p239ho.XbU7b xbU7b) {
        this.hPPIn = false;
        if (xbU7b != null) {
            xbU7b.ivfTYNl(false);
        }
    }

    public void j22Ow9vN() {
        if (QChIE25g.zDWsfFRp().rjljd6i()) {
            return;
        }
        QChIE25g.zDWsfFRp().ivfTYNl().fk0tr(this, null);
    }

    public final boolean jac3rpKK() {
        return Zj.GU39Hcg.mTWLV().rtsRj().nyeBEo(getApplicationContext());
    }

    public void jjhZYMmG() {
        p177fo.MY3jR mY3jR = this.cOkM2;
        if (mY3jR != null) {
            mY3jR.start();
        }
    }

    @Override // p177fo.AAnYcst
    public void o2Yc6s8(List list, List list2) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) it2.next();
            if (upiSinglePspBankAccount.isPrimary().booleanValue()) {
                this.gWHlGdCk = upiSinglePspBankAccount.getPspLinkedAccount().getVpa();
                invalidateOptionsMenu();
            }
        }
        SFMiYa.eLbhX59K(this.i2VlO);
        this.zigsCJW.setVisibility(8);
        if (list.size() < 1) {
            eszJ2B0a(null);
            return;
        }
        try {
            this.pz7TsV.setVisibility(0);
            p239ho.XbU7b xbU7b = new p239ho.XbU7b(getSupportFragmentManager(), list, this.hPPIn);
            this.fdmP9GD.setAdapter(xbU7b);
            this.sRtu3PUY.setViewPager(this.fdmP9GD);
            this.fdmP9GD.setVisibility(0);
            if (list.size() < 2) {
                this.sRtu3PUY.setVisibility(8);
            } else {
                this.sRtu3PUY.setVisibility(0);
            }
            iKLSkMU1(xbU7b);
            tsE7SX(list, list2);
        } catch (Exception unused) {
            eszJ2B0a(null);
        }
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        this.tEbMphw.setVisibility(8);
        unpHX(list2, (UpiSinglePspBankAccount) list.get(0));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 30) {
            if (i11 == -1) {
                finish();
                return;
            }
            return;
        }
        if (i10 == 5001) {
            if (i11 == -1) {
                this.cOkM2.aXYSYCVY(false);
                return;
            }
            return;
        }
        if (i10 == 31) {
            if (i11 == -1) {
                this.cOkM2.eLbhX59K((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) intent.getSerializableExtra("account_provider"));
                return;
            }
            return;
        }
        if (i10 == 33) {
            if (i11 == -1) {
                this.gzG2nSGx = true;
                jjhZYMmG();
                return;
            }
            return;
        }
        if (i10 == 34) {
            if (i11 == -1) {
                this.kEFka3 = true;
                jjhZYMmG();
                return;
            }
            return;
        }
        if (i10 == 35) {
            if (i11 == -1) {
                if (intent != null) {
                    this.kEFka3 = intent.getBooleanExtra("launch_account_detail", false);
                    this.lxTJQA = (UpiSinglePspBankAccount) intent.getSerializableExtra("selected_bank");
                }
                jjhZYMmG();
                return;
            }
            return;
        }
        if (i10 != 36) {
            if (i10 == 37 && i11 == -1) {
                jjhZYMmG();
                this.mmRtg = Boolean.TRUE;
                sRtu3PUY(Boolean.FALSE);
                return;
            }
            return;
        }
        if (i11 == -1) {
            getSupportFragmentManager().kuaYnerb("upi_reactivate", 1);
            this.aunfN = false;
            invalidateOptionsMenu();
            this.cOkM2.uYRSwDm(this.aunfN);
            this.cOkM2.start();
            this.bBHqyf.setVisibility(8);
            this.dNE3s.setVisibility(8);
            this.zYD7SXW6.setVisibility(0);
            this.gmzPK.setVisibility(0);
            if (!TextUtils.isEmpty(this.nhkrxQ)) {
                QChIE25g.zDWsfFRp().ivfTYNl().egsKh(this, this.nhkrxQ);
                finish();
            } else if (this.vo5p9AUA != -1) {
                Intent intent2 = new Intent(p497q7.SFMiYa.EXTRA_ACTION_MT_REFRESH_PROFILE);
                intent2.putExtra(p497q7.SFMiYa.EXTRA_MT_REFRESH_DO_SHOW_UPI_FORM, true);
                aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(intent2);
                aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(new Intent(p497q7.SFMiYa.EXTRA_ACTION_MT_REFRESH_UPI_ACCOUNTS));
                setResult(-1, getIntent());
                finish();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (ytgMq() == AXWzg4r.RFQ3AA8.MONEY_TRANSFER.getVal()) {
            Intent intent = new Intent(p497q7.SFMiYa.EXTRA_ACTION_MT_REFRESH_PROFILE);
            intent.putExtra(p497q7.SFMiYa.EXTRA_MT_REFRESH_DO_SHOW_UPI_FORM, true);
            aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(intent);
        }
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == net.one97.paytm.upi.Bv3FS.tv_money_transfer) {
            Qq2TyU2J.eszJ2B0a(this, "paytm_bhim_upi", "send_money_clicked", "", "", "/bhim-upi/profile", "paytm");
            rpQQ1bZ();
            return;
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.tv_request_money) {
            Qq2TyU2J.eszJ2B0a(this, "paytm_bhim_upi", "request_money_clicked", "", "", "/bhim-upi/profile", "paytm");
            j22Ow9vN();
            return;
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.fl_bank_container_surface) {
            return;
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.ll_upi_item) {
            fUgw8K();
            return;
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.ll_umt_item) {
            Qq2TyU2J.eszJ2B0a(this, "paytm_bhim_upi", "send_money_clicked", "", "", "/bhim-upi/profile", "paytm");
            rpQQ1bZ();
            return;
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.ll_request_money_item) {
            Qq2TyU2J.eszJ2B0a(this, "paytm_bhim_upi", "request_money_clicked", "", "", "/bhim-upi/profile", "paytm");
            j22Ow9vN();
        } else if (id2 == net.one97.paytm.upi.Bv3FS.ll_payment_request_item) {
            e6J7pX();
        } else if (id2 == net.one97.paytm.upi.Bv3FS.ll_schedule_payment_item) {
            fuOP47Cb();
        } else if (id2 == net.one97.paytm.upi.Bv3FS.ll_help_item) {
            qLTwSRg();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(net.one97.paytm.upi.SFMiYa.activity_upi_landing);
        Qq2TyU2J.aXYSYCVY(this, "upi_onb_v1", "screen_open", "", "", "", "/upi_profile", "paytm");
        rVVCuD();
        nhkrxQ();
        this.unpHX = false;
        this.jac3rpKK = false;
        this.vo5p9AUA = getIntent().getIntExtra("redirect", -1);
        this.nhkrxQ = getIntent().getStringExtra("redirect_url");
        this.aunfN = getIntent().getBooleanExtra(p497q7.SFMiYa.INACTIVE_USER, false);
        this.egwiL = getIntent().getBooleanExtra("is_from_on_boarding", false);
        this.vskcqLTQ = (TabLayout) findViewById(net.one97.paytm.upi.Bv3FS.tl_upi_tabs);
        this.gmzPK = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_money_transfer);
        this.zYD7SXW6 = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_request_money);
        this.xINpNt2d = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_re_activate_account);
        this.pz7TsV = (FrameLayout) findViewById(net.one97.paytm.upi.Bv3FS.fl_qr_container);
        this.dNE3s = (FrameLayout) findViewById(net.one97.paytm.upi.Bv3FS.fl_bank_container_surface);
        this.fdmP9GD = (ViewPager) findViewById(net.one97.paytm.upi.Bv3FS.vp_qr_fragment);
        this.i2VlO = (LottieAnimationView) findViewById(net.one97.paytm.upi.Bv3FS.upi_paytm_loader);
        LinearLayout linearLayout = (LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_error_container);
        this.zigsCJW = linearLayout;
        linearLayout.findViewById(net.one97.paytm.upi.Bv3FS.iv_error_image).setVisibility(8);
        this.xnFvJEz = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_retry);
        this.sRtu3PUY = (UpiCirclePageIndicator) findViewById(net.one97.paytm.upi.Bv3FS.cpi_qr_pager);
        this.bBHqyf = (RelativeLayout) findViewById(net.one97.paytm.upi.Bv3FS.re_activate_container);
        this.ca3iT = (LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_action_content);
        this.ytgMq = (ConstraintLayout) findViewById(net.one97.paytm.upi.Bv3FS.cl_need_help);
        this.qLTwSRg = findViewById(net.one97.paytm.upi.Bv3FS.layout_security_pin);
        this.tEbMphw = (RelativeLayout) findViewById(net.one97.paytm.upi.Bv3FS.rl_savedbank_header);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_upi_item);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_umt_item);
        LinearLayout linearLayout4 = (LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_request_money_item);
        LinearLayout linearLayout5 = (LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_payment_request_item);
        LinearLayout linearLayout6 = (LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_schedule_payment_item);
        LinearLayout linearLayout7 = (LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_help_item);
        linearLayout2.setOnClickListener(this);
        linearLayout3.setOnClickListener(this);
        linearLayout4.setOnClickListener(this);
        linearLayout5.setOnClickListener(this);
        linearLayout6.setOnClickListener(this);
        linearLayout7.setOnClickListener(this);
        this.ytgMq.setOnClickListener(new XbU7b());
        this.bBHqyf.setOnClickListener(new W7Cnq5());
        i2VlO();
        this.qLTwSRg.setOnClickListener(new GU39Hcg());
        xnFvJEz();
        if (this.egwiL) {
            findViewById(net.one97.paytm.upi.Bv3FS.fl_recent_payment_container).setVisibility(8);
            net.one97.paytm.upi.onboarding.upibankaddonboarding.AAnYcst.oTNo2(getSupportFragmentManager());
        }
        this.gmzPK.setOnClickListener(this);
        this.zYD7SXW6.setOnClickListener(this);
        this.xINpNt2d.setOnClickListener(this);
        this.dNE3s.setOnClickListener(this);
        this.xnFvJEz.setOnClickListener(new HicDZW());
        IntentFilter intentFilter = new IntentFilter("refresh_upi_landing_receiver");
        intentFilter.addAction("action_upi_landing_show_pending_request");
        aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.rNBr2J6, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("action_reload_upi");
        aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.njNibPNp, intentFilter2);
        new p208go.MY3jR(Vj.MY3jR.oZ7qYn(this), Vj.MY3jR.rjljd6i(this, Vj.MY3jR.aXYSYCVY(this, null)), Vj.MY3jR.zDWsfFRp(this, null), this, this.aunfN);
        if (!vzUOf() && !jac3rpKK()) {
            startActivity(new Intent(this, (Class<?>) UPISettingsActivity.class));
            finish();
        }
        if (getIntent().getIntExtra("From", 0) == 100) {
            Qq2TyU2J.dUI84("/bank/bhim-upi/profile", "paytm", this);
        } else {
            Qq2TyU2J.dUI84("/bhim-upi/profile", "paytm", this);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(U080F.upi_landing_menu, menu);
        return true;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.rNBr2J6 != null) {
            aedbszp.MY3jR.aXYSYCVY(this).osx7Pl0E(this.rNBr2J6);
            this.rNBr2J6 = null;
        }
        if (this.njNibPNp != null) {
            aedbszp.MY3jR.aXYSYCVY(this).osx7Pl0E(this.njNibPNp);
            this.njNibPNp = null;
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == net.one97.paytm.upi.Bv3FS.menu_link_account) {
            if (tEbMphw()) {
                dUMDR3();
            } else {
                fdmP9GD(32);
            }
        } else if (itemId == net.one97.paytm.upi.Bv3FS.menu_add_vpa) {
            this.cOkM2.zDWsfFRp(UpiGTMLoader.pv6OM().wzitIAJ8());
        } else if (itemId != net.one97.paytm.upi.Bv3FS.menu_dynamic_qr && itemId != net.one97.paytm.upi.Bv3FS.menu_spam_folder) {
            if (itemId == net.one97.paytm.upi.Bv3FS.menu_deregister_upi) {
                if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this)) {
                    pLwVUFgf();
                } else {
                    IMpOqqn.rjljd6i(this, getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet_new_message));
                }
            } else if (itemId == net.one97.paytm.upi.Bv3FS.menu_edit_upi_id) {
                rNBr2J6();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        if (this.c7YX1WU9) {
            this.c7YX1WU9 = false;
            p177fo.MY3jR mY3jR = this.cOkM2;
            if (mY3jR != null) {
                mY3jR.start();
            }
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        if (this.aunfN) {
            return false;
        }
        menu.findItem(net.one97.paytm.upi.Bv3FS.menu_edit_upi_id).setVisible(!this.gWHlGdCk.isEmpty());
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        c7YX1WU9();
        qfNLGfG();
        xDFeab8G();
    }

    @Override // p177fo.AAnYcst
    public void q1ORKN() {
        pJRO5(getString(Gyx10a.upi_deleting_profile));
    }

    public final void qLTwSRg() {
        QChIE25g.zDWsfFRp().ivfTYNl().egsKh(this, "paytmmp://csttree?featuretype=cst_issue&verticalid=1000520");
    }

    public final void qfNLGfG() {
        if (this.unpHX) {
            this.unpHX = false;
            Intent intent = new Intent();
            intent.setAction("action_upi_passbook_tab_changed");
            intent.putExtra("reload_upi_transactions", true);
            aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(intent);
        }
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: rIHX3, reason: merged with bridge method [inline-methods] */
    public void setPresenter(p177fo.MY3jR mY3jR) {
        this.cOkM2 = mY3jR;
        mY3jR.start();
    }

    @Override // p177fo.AAnYcst
    public void rmtav5sj(String str, String str2) {
        zPJpxWz();
        if ("401".equalsIgnoreCase(str2) || "410".equalsIgnoreCase(str2)) {
            QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(this, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), UpiLandingPageActivity.class.getName(), null, "");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(this, Gyx10a.upi_some_went_wrong, 1).show();
        } else if (TextUtils.isEmpty(str2) || !"1006".equals(str2)) {
            Toast.makeText(this, str, 1).show();
        } else {
            ZTkvew3.rrOpSI();
            fdmP9GD(5001);
        }
    }

    public final void rpQQ1bZ() {
        if (ytgMq() == AXWzg4r.RFQ3AA8.MONEY_TRANSFER.getVal()) {
            Intent intent = new Intent(p497q7.SFMiYa.EXTRA_ACTION_MT_REFRESH_PROFILE);
            intent.putExtra(p497q7.SFMiYa.EXTRA_MT_REFRESH_DO_SHOW_UPI_FORM, true);
            aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(intent);
            finish();
            return;
        }
        if (!QChIE25g.zDWsfFRp().rjljd6i()) {
            QChIE25g.zDWsfFRp().ivfTYNl().fk0tr(this, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("money_transfer_header", getResources().getString(Gyx10a.send_money));
        QChIE25g.zDWsfFRp().ivfTYNl().m7KrVcu(this, bundle, UpiUtilsKT.eszJ2B0a.ceTXybVl(null, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, Collections.EMPTY_MAP));
    }

    public final void sRtu3PUY(Boolean bool) {
        ItX6BnZf itX6BnZfZDWsfFRp = ItX6BnZf.aXYSYCVY(this).oZ7qYn(net.one97.paytm.upi.SFMiYa.layout_upi_plugin_snack_bar).eLbhX59K(net.one97.paytm.upi.HicDZW.upi_pin_green).zPJpxWz(true).zDWsfFRp(findViewById(net.one97.paytm.upi.Bv3FS.main_content));
        if (bool.booleanValue()) {
            itX6BnZfZDWsfFRp.osx7Pl0E(ItX6BnZf.RFQ3AA8.INDEFINITE);
        } else {
            itX6BnZfZDWsfFRp.osx7Pl0E(ItX6BnZf.RFQ3AA8.SHORT);
        }
        itX6BnZfZDWsfFRp.rjljd6i();
        boolean booleanExtra = getIntent().getBooleanExtra("mpin_set", false);
        String stringExtra = getIntent().getStringExtra("account_type_linked");
        TextView textView = (TextView) itX6BnZfZDWsfFRp.dUI84().findViewById(net.one97.paytm.upi.Bv3FS.tv_snack_bar_title);
        TextView textView2 = (TextView) itX6BnZfZDWsfFRp.dUI84().findViewById(net.one97.paytm.upi.Bv3FS.tv_snack_bar_message);
        Button button = (Button) itX6BnZfZDWsfFRp.dUI84().findViewById(net.one97.paytm.upi.Bv3FS.btn_action);
        if (!TextUtils.isEmpty(stringExtra) && AXWzg4r.eszJ2B0a(stringExtra) == AXWzg4r.MY3jR.UOD) {
            textView.setText(getString(Gyx10a.upi_uod_bank_link_title));
            textView2.setText(Html.fromHtml(getString(Gyx10a.upi_uod_bank_link_message)));
            button.setText(getString(Gyx10a.upi_ok));
        } else if (booleanExtra) {
            textView.setText(getString(Gyx10a.upi_congratulations_text));
            textView2.setText(getString(Gyx10a.upi_success_add_bank_mpin));
            button.setText(getString(Gyx10a.upi_ok));
        } else if (this.mmRtg.booleanValue()) {
            textView.setText(getString(Gyx10a.upi_congratulations_text));
            textView2.setText(getString(Gyx10a.upi_vpa_updated_success));
            button.setText(getString(Gyx10a.upi_ok));
            this.mmRtg = Boolean.FALSE;
        } else {
            itX6BnZfZDWsfFRp.dUI84().setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getApplicationContext(), net.one97.paytm.upi.HicDZW.anchor_tag_bg));
            Context applicationContext = getApplicationContext();
            int i10 = net.one97.paytm.upi.HicDZW.color_222222;
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(applicationContext, i10));
            textView.setText(getString(Gyx10a.upi_pin_not_set_title));
            textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getApplicationContext(), i10));
            textView2.setText(getString(Gyx10a.upi_pin_not_set_message));
            button.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getApplicationContext(), net.one97.paytm.upi.Lx1jI.border_upi_black_pale_yellow));
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getApplicationContext(), i10));
            button.setText(getString(Gyx10a.upi_ok));
        }
        button.setOnClickListener(new JQAVH(itX6BnZfZDWsfFRp));
    }

    @Override // p177fo.AAnYcst
    public void showLoading() {
        SFMiYa.aXYSYCVY(this.i2VlO);
        this.zigsCJW.setVisibility(8);
    }

    public boolean tEbMphw() {
        return ZTkvew3.gOqrBax(this);
    }

    public final void tsE7SX(List list, List list2) {
        if (!this.kEFka3 || list2 == null || list2.size() <= 0) {
            if (this.gzG2nSGx) {
                this.gzG2nSGx = false;
                startActivityForResult(new Intent(this, (Class<?>) UpiProfileActivity.class), 30);
                return;
            }
            return;
        }
        this.kEFka3 = false;
        if (this.lxTJQA == null) {
            UpiProfileAccountDetailActivity.sRtu3PUY(this, (UpiSinglePspBankAccount) list2.get(list2.size() - 1), ((UpiSinglePspBankAccount) list.get(0)).getPspLinkedAccount().getVpa(), 35, this.vzUOf, this.tsE7SX);
            return;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) it2.next();
            if (upiSinglePspBankAccount.getDerivedAccRefId().equals(this.lxTJQA.getDerivedAccRefId())) {
                UpiProfileAccountDetailActivity.sRtu3PUY(this, upiSinglePspBankAccount, ((UpiSinglePspBankAccount) list.get(0)).getPspLinkedAccount().getVpa(), 35, this.vzUOf, this.tsE7SX);
                return;
            }
        }
    }

    @Override // p177fo.AAnYcst
    public void uTIfLNK0() {
        aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(new Intent(p497q7.SFMiYa.EXTRA_ACTION_MT_REFRESH_UPI_ACCOUNTS));
        Intent intent = new Intent(p497q7.SFMiYa.EXTRA_ACTION_MT_REFRESH_PROFILE);
        intent.putExtra(p497q7.SFMiYa.EXTRA_MT_REFRESH_DO_SHOW_UPI_FORM, false);
        aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(intent);
        zPJpxWz();
        lMYBjm1Z();
    }

    public final void unpHX(List list, UpiSinglePspBankAccount upiSinglePspBankAccount) {
        if (getSupportFragmentManager().iQPti("bankCard") == null) {
            getSupportFragmentManager().rtsRj().n84TFkA9(net.one97.paytm.upi.Bv3FS.fl_bank_container, p239ho.N1vNRFSd.lF33E("UpiLanding", false), "bankCard").qLLw0g();
        }
    }

    public void utI2b6(boolean z10) {
        this.hPPIn = z10;
    }

    public boolean vzUOf() {
        return Zj.GU39Hcg.mTWLV().rtsRj().eImdmIyv(getApplicationContext());
    }

    public final void xDFeab8G() {
        if (this.jac3rpKK) {
            this.jac3rpKK = false;
            Intent intent = new Intent();
            intent.setAction("action_upi_passbook_tab_changed");
            intent.putExtra("reload_upi_pending_requests", true);
            aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(intent);
        }
    }

    public final void xnFvJEz() {
        if (getSupportFragmentManager().iQPti("referral_strip") == null) {
            getSupportFragmentManager().rtsRj().n84TFkA9(net.one97.paytm.upi.Bv3FS.fl_referral_strip, QChIE25g.zDWsfFRp().ivfTYNl().pXVfQS(), "referral_strip").qLLw0g();
        }
    }

    @Override // p177fo.AAnYcst
    public void yiLiUsMh(int i10) {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.osx7Pl0E(getString(Gyx10a.upi_vpa_limit_error, Integer.valueOf(i10)));
        mY3jR.setPositiveButton(Gyx10a.f4064ok, new AAnYcst());
        mY3jR.uYRSwDm();
    }

    public int ytgMq() {
        return getIntent().getIntExtra(lOwuPvixBgDWa.SmlitHmEWSxS, 0);
    }

    public final void c7YX1WU9() {
    }

    public final void e6J7pX() {
    }

    public final void rNBr2J6() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements View.OnClickListener {
        public W7Cnq5() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
