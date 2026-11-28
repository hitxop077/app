package com.paytmbank.walletnew.paymentslimit.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.Ic4QO;
import com.paytmbank.walletnew.JH85XRg6;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import com.paytmbank.walletnew.paymentslimit.utility.PaymentLimitsCompoundView;
import com.paytmbank.walletnew.utilitycommon.XbU7b;
import fc6oya3h.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRPaymentLimitHomePageNew extends BaseActivity {
    public PaymentLimitsCompoundView gmzPK;
    public PaymentLimitsCompoundView njNibPNp;
    public PaymentLimitsCompoundView vo5p9AUA;
    public ImageView xINpNt2d;
    public JH85XRg6 zYD7SXW6;
    public boolean fdmP9GD = false;
    public boolean vskcqLTQ = false;
    public boolean pz7TsV = false;

    public final /* synthetic */ void a(View view) {
        this.njNibPNp.gmzPK.setVisibility(8);
        this.njNibPNp.vo5p9AUA.setVisibility(0);
        this.zYD7SXW6.qLLw0g(this.njNibPNp, "Merchants");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final /* synthetic */ void b(View view) {
        this.vo5p9AUA.gmzPK.setVisibility(8);
        this.vo5p9AUA.vo5p9AUA.setVisibility(0);
        this.zYD7SXW6.qLLw0g(this.vo5p9AUA, "Paytm Users");
    }

    public final /* synthetic */ void c(View view) {
        this.gmzPK.gmzPK.setVisibility(8);
        this.gmzPK.vo5p9AUA.setVisibility(0);
        this.zYD7SXW6.qLLw0g(this.gmzPK, "Send Money to Bank");
    }

    public final /* synthetic */ void d(View view) {
        if (getActivityCount() == 1 || getActivityCount() == 0) {
            showLogoutDialog();
        } else {
            finish();
        }
    }

    public final /* synthetic */ void e(View view) {
        this.fdmP9GD = true;
        this.vskcqLTQ = false;
        this.pz7TsV = false;
        this.zYD7SXW6.uTIfLNK0(this.njNibPNp.getData(), "Merchants");
    }

    public final /* synthetic */ void f(View view) {
        this.fdmP9GD = false;
        this.vskcqLTQ = true;
        this.pz7TsV = false;
        this.zYD7SXW6.uTIfLNK0(this.vo5p9AUA.getData(), "Paytm Users");
    }

    public final /* synthetic */ void g(View view) {
        this.fdmP9GD = false;
        this.vskcqLTQ = false;
        this.pz7TsV = true;
        this.zYD7SXW6.uTIfLNK0(this.gmzPK.getData(), "Send Money to Bank");
    }

    public final void h() {
        this.njNibPNp.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: m9.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.a(view);
            }
        });
        this.vo5p9AUA.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: m9.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.b(view);
            }
        });
        this.gmzPK.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: m9.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.c(view);
            }
        });
    }

    public final void kbvYIwF() {
        if (PaymentsLimitHelper.getProvider().addMoneyRefundVisibility()) {
            getSupportFragmentManager().rtsRj().n84TFkA9(IN53Wicu.add_money_container_fl, new Ic4QO(), Ic4QO.class.getSimpleName()).qLLw0g();
        }
    }

    public final void ldrPnFf5() {
        this.njNibPNp.lw3QOa.setOnClickListener(new View.OnClickListener() { // from class: m9.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.e(view);
            }
        });
        this.vo5p9AUA.lw3QOa.setOnClickListener(new View.OnClickListener() { // from class: m9.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.f(view);
            }
        });
        this.gmzPK.lw3QOa.setOnClickListener(new View.OnClickListener() { // from class: m9.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.g(view);
            }
        });
    }

    public final void nimiGA() {
        this.njNibPNp.vskcqLTQ.setText("Merchants");
        this.vo5p9AUA.vskcqLTQ.setText("Paytm Users");
        this.gmzPK.vskcqLTQ.setText("Send Money to Bank");
        this.njNibPNp.pz7TsV.setText("Merchants");
        this.vo5p9AUA.pz7TsV.setText("Paytm Users");
        this.gmzPK.pz7TsV.setText("Send Money to Bank");
        this.njNibPNp.dNE3s.setText("Merchants");
        this.vo5p9AUA.dNE3s.setText("Paytm Users");
        this.gmzPK.dNE3s.setText("Send Money to Bank");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.zYD7SXW6.zDWsfFRp();
        if (i11 == -1) {
            if (this.fdmP9GD) {
                this.njNibPNp.vo5p9AUA.setVisibility(8);
                this.njNibPNp.gmzPK.setVisibility(0);
            } else if (this.vskcqLTQ) {
                this.vo5p9AUA.vo5p9AUA.setVisibility(8);
                this.vo5p9AUA.gmzPK.setVisibility(0);
            } else if (this.pz7TsV) {
                this.gmzPK.vo5p9AUA.setVisibility(8);
                this.gmzPK.gmzPK.setVisibility(0);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getActivityCount() == 1 || getActivityCount() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(UpCEL.wallet_activity_payment_limit_home_new);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
        z4RQA();
        nimiGA();
        kbvYIwF();
        this.zYD7SXW6 = new JH85XRg6(this, this);
        if (XbU7b.eszJ2B0a.rjljd6i(PaymentsLimitHelper.getProvider().getBankSSOToken()) == null) {
            return;
        }
        this.zYD7SXW6.zDWsfFRp();
        ldrPnFf5();
        h();
    }

    public final void z4RQA() {
        this.njNibPNp = (PaymentLimitsCompoundView) findViewById(IN53Wicu.compound_view_merchants);
        this.vo5p9AUA = (PaymentLimitsCompoundView) findViewById(IN53Wicu.compound_view_paytm_users);
        this.gmzPK = (PaymentLimitsCompoundView) findViewById(IN53Wicu.compound_view_send_money_to_bank);
        ImageView imageView = (ImageView) findViewById(IN53Wicu.iv_back_arrow);
        this.xINpNt2d = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: m9.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.d(view);
            }
        });
    }
}
