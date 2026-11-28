package com.paytmbank.walletnew.walletaddmoney.toppb.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.Ak77mr0Z;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.J9DzB;
import com.paytmbank.walletnew.KLcJG;
import com.paytmbank.walletnew.KUMoJVd;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.UEMbFFg;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.XyHtCm;
import com.paytmbank.walletnew.utilitycommon.AAnYcst;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.common.view.AddMoneySourceFragment;
import com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AddMoneyToPPBActivity extends AddMoneyBaseToolbarActivity implements J9DzB {
    int NO_TOOLBAR = 0;
    private String deepLinkAmount;
    private AddMoneySourceFragment fragment;

    @Override // android.app.Activity
    public void finish() {
        Ak77mr0Z.qLLw0g.eszJ2B0a().oZ7qYn();
        AAnYcst.rtsRj.eszJ2B0a().mK94T();
        super.finish();
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getLayoutId() {
        return UpCEL.uam_activity_add_to_ppb;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getToolbarLayoutId() {
        return this.NO_TOOLBAR;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1234) {
            if (i11 != -1 || TextUtils.isEmpty(intent.getStringExtra("passcode"))) {
                return;
            }
            AddMoneyListenerProvider.getAddMoneyListener().handlePasscodeSuccessForP2B(intent.getStringExtra("passcode"));
            return;
        }
        if (intent != null) {
            Intent intent2 = new Intent();
            intent2.putExtra("fd_clicked", intent.getBooleanExtra("fd_clicked", false));
            setResult(-1, intent2);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AddMoneySourceFragment addMoneySourceFragment = this.fragment;
        if (addMoneySourceFragment == null || !addMoneySourceFragment.isResumed()) {
            super.onBackPressed();
        } else {
            this.fragment.onBackPressed();
        }
        if (getActivityCount() == 1 || getActivityCount() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity, com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AddMoneySourceFragment addMoneySourceFragment = AddMoneySourceFragment.getInstance(UEMbFFg.TO_PAYTM_BANK.b());
        this.fragment = addMoneySourceFragment;
        Bundle arguments = addMoneySourceFragment.getArguments();
        arguments.putBoolean("destroy_self", getIntent().getBooleanExtra("destroy_self", false));
        double doubleExtra = getIntent().getDoubleExtra("Amount", 0.0d);
        if (getIntent().hasExtra("amount")) {
            String stringExtra = getIntent().getStringExtra("amount");
            this.deepLinkAmount = stringExtra;
            if (!TextUtils.isEmpty(stringExtra)) {
                try {
                    doubleExtra = Double.parseDouble(this.deepLinkAmount);
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                }
            }
        }
        if (getIntent().hasExtra("hide_isa_fd")) {
            String stringExtra2 = getIntent().getStringExtra("hide_isa_fd");
            if (stringExtra2 != null) {
                try {
                    AAnYcst.rtsRj.eszJ2B0a().jAM6dcNA(Boolean.valueOf(stringExtra2).booleanValue());
                } catch (Exception e11) {
                    e11.printStackTrace();
                    AAnYcst.rtsRj.eszJ2B0a().jAM6dcNA(false);
                }
            }
        } else {
            AAnYcst.rtsRj.eszJ2B0a().jAM6dcNA(false);
        }
        if (doubleExtra > 0.0d) {
            arguments.putString("Amount", c.eszJ2B0a.ivfTYNl(String.valueOf(doubleExtra)));
        }
        this.fragment.setArguments(arguments);
        Intent intent = getIntent();
        if (intent.getSerializableExtra("cust_product_list") != null) {
            Ak77mr0Z.qLLw0g.eszJ2B0a().zDWsfFRp((KUMoJVd) intent.getSerializableExtra("cust_product_list"));
        }
        if (intent.getSerializableExtra("extra_saving_balance") != null) {
            Ak77mr0Z.qLLw0g.eszJ2B0a().qLLw0g(intent.getStringExtra("extra_saving_balance"));
        }
        if (intent.getStringExtra(AddMoneyConstants.EXTRA_SLFD_STATUS) != null) {
            Ak77mr0Z.qLLw0g.eszJ2B0a().osx7Pl0E(intent.getStringExtra(AddMoneyConstants.EXTRA_SLFD_STATUS));
        }
        if (intent.hasExtra(AddMoneyConstants.EXTRA_SLFD_BALANCE)) {
            Ak77mr0Z.qLLw0g.eszJ2B0a().aXYSYCVY(intent.getDoubleExtra(AddMoneyConstants.EXTRA_SLFD_BALANCE, -1.0d));
        }
        getSupportFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.containerLayout, this.fragment).qLLw0g();
        MkXy0K3.eszJ2B0a(this, "/add-money/ppb");
    }

    public /* bridge */ /* synthetic */ void setPresenter(Object obj) {
        XyHtCm.eszJ2B0a(obj);
        setPresenter((KLcJG) null);
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError pBNetworkCustomError) {
    }

    public void setPresenter(KLcJG kLcJG) {
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean z10) {
    }
}
