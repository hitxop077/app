package com.paytmbank.walletnew.walletaddmoney.towallet.view;

import android.os.Bundle;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.J9DzB;
import com.paytmbank.walletnew.MKuqDcu;
import com.paytmbank.walletnew.UEMbFFg;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.XyHtCm;
import com.paytmbank.walletnew.utilitycommon.common.view.AddMoneySourceFragment;
import com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AddMoneyToWalletActivity extends AddMoneyBaseToolbarActivity implements J9DzB {
    int NO_TOOLBAR = 0;
    private AddMoneySourceFragment fragment;

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getLayoutId() {
        return UpCEL.uam_activity_add_to_ppb;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getToolbarLayoutId() {
        return this.NO_TOOLBAR;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AddMoneySourceFragment addMoneySourceFragment = this.fragment;
        if (addMoneySourceFragment != null && addMoneySourceFragment.isResumed()) {
            this.fragment.onBackPressed();
        } else if (getActivityCount() == 1 || getActivityCount() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity, com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AddMoneySourceFragment addMoneySourceFragment = AddMoneySourceFragment.getInstance(UEMbFFg.TO_WALLET.b());
        this.fragment = addMoneySourceFragment;
        Bundle arguments = addMoneySourceFragment.getArguments();
        arguments.putBoolean("destroy_self", getIntent().getBooleanExtra("destroy_self", false));
        double doubleExtra = getIntent().getDoubleExtra("Amount", 0.0d);
        if (doubleExtra > 0.0d) {
            arguments.putString("Amount", doubleExtra + "");
        }
        this.fragment.setArguments(arguments);
        getSupportFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.containerLayout, this.fragment).qLLw0g();
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z10) {
        super.onPointerCaptureChanged(z10);
    }

    public /* bridge */ /* synthetic */ void setPresenter(Object obj) {
        XyHtCm.eszJ2B0a(obj);
        setPresenter((MKuqDcu) null);
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError pBNetworkCustomError) {
    }

    public void setPresenter(MKuqDcu mKuqDcu) {
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean z10) {
    }
}
