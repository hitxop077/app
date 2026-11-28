package net.one97.paytm.upi.onboarding.profile.view;

import Hj.AXWzg4r;
import Mj.UpiCredsAllowed;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.AliKj1I;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.onboarding.profile.presenter.UpiProfileAccountDetailPresenter;
import p497q7.SFMiYa;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiProfileAccountDetailActivity extends PaytmActivity implements Zn.AAnYcst, rk.W7Cnq5.XbU7b, View.OnClickListener {
    public static final String vzUOf = "UpiProfileAccountDetailActivity";
    public AliKj1I aunfN;
    public TextView bBHqyf;
    public View c7YX1WU9;
    public ProgressDialog cOkM2;
    public TextView ca3iT;
    public TextView dNE3s;
    public UpiSinglePspBankAccount egwiL;
    public RelativeLayout fdmP9GD;
    public RelativeLayout gmzPK;
    public TextView gzG2nSGx;
    public String hPPIn;
    public TextView i2VlO;
    public View jac3rpKK;
    public ImageView kEFka3;
    public TextView lw3QOa;
    public View lxTJQA;
    public TextView nhkrxQ;
    public Zn.MY3jR njNibPNp;
    public TextView pz7TsV;
    public ImageView qLTwSRg;
    public TextView sRtu3PUY;
    public ItX6BnZf tEbMphw;
    public View unpHX;
    public RelativeLayout vo5p9AUA;
    public TextView vskcqLTQ;
    public RelativeLayout xINpNt2d;
    public TextView xnFvJEz;
    public TextView ytgMq;
    public RelativeLayout zYD7SXW6;
    public TextView zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements DialogInterface.OnClickListener {
        public LNd998w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpiProfileAccountDetailActivity.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            UpiProfileAccountDetailActivity.this.njNibPNp.mTWLV();
            dialogInterface.dismiss();
        }
    }

    private void hideLoading() {
        ProgressDialog progressDialog = this.cOkM2;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.cOkM2.dismiss();
    }

    private void i2VlO(boolean z10) {
        net.one97.paytm.upi.common.util.Bv3FS.nZA6mbkU(new AAnYcst(), getSupportFragmentManager(), z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ldrPnFf5(int i10) {
        Zj.LNd998w lNd998w = Zj.LNd998w.eszJ2B0a;
        Zj.LNd998w.eszJ2B0a(this, new N1vNRFSd(i10), false, false, "", "", "", "", this.tEbMphw.getSelectedBankAccount().getPspLinkedAccount().getPspName());
    }

    public static void sRtu3PUY(Activity activity, UpiSinglePspBankAccount upiSinglePspBankAccount, String str, int i10, String str2, String str3) {
        Intent intent = new Intent(activity, (Class<?>) UpiProfileAccountDetailActivity.class);
        intent.putExtra("extra_screenName", str2);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str3);
        intent.putExtra("vpa", str);
        intent.putExtra("selected_bank", upiSinglePspBankAccount);
        activity.startActivityForResult(intent, i10);
    }

    private void xINpNt2d() {
        Toolbar toolbar = (Toolbar) findViewById(net.one97.paytm.upi.Bv3FS.toolbar);
        setSupportActionBar(toolbar);
        TextView textView = (TextView) toolbar.findViewById(net.one97.paytm.upi.Bv3FS.tv_toolbar_title);
        this.sRtu3PUY = textView;
        textView.setText("");
        toolbar.setNavigationIcon(net.one97.paytm.upi.Lx1jI.back_arrow);
        toolbar.setNavigationOnClickListener(new MY3jR());
    }

    public static void ytgMq(Fragment fragment, UpiSinglePspBankAccount upiSinglePspBankAccount, String str, int i10, String str2, String str3) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) UpiProfileAccountDetailActivity.class);
        intent.putExtra("extra_screenName", str2);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str3);
        intent.putExtra("vpa", str);
        intent.putExtra("selected_bank", upiSinglePspBankAccount);
        fragment.startActivityForResult(intent, i10);
    }

    @Override // Zn.AAnYcst
    public void aaT6EaG(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        hideLoading();
        if (TextUtils.isEmpty(str)) {
            if (n1vNRFSd == null) {
                Toast.makeText(this, Gyx10a.upi_some_went_wrong, 1).show();
                return;
            }
            String str2 = n1vNRFSd.getmErrorCode();
            if (TextUtils.isEmpty(str2) || !SFMiYa.NETWORK_ERROR_CODE.equals(str2)) {
                Toast.makeText(this, Gyx10a.upi_some_went_wrong, 1).show();
                return;
            } else {
                IMpOqqn.rjljd6i(this, getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
                return;
            }
        }
        if ("ZM".equals(str)) {
            i2VlO(false);
            return;
        }
        if ("1006".equals(str)) {
            ZTkvew3.rrOpSI();
            ldrPnFf5(11);
        } else if ("Z6".equals(str)) {
            i2VlO(true);
        } else if (net.one97.paytm.pluginupi.common.utils.Gyx10a.ydGaB1bU(str)) {
            QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(this, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), UpiProfileAccountDetailActivity.class.getName(), null, "");
        } else {
            Toast.makeText(this, Gyx10a.upi_check_balance_error, 1).show();
        }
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

    @Override // Zn.AAnYcst
    public void bBHqyf(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        if (n1vNRFSd != null) {
            if (SFMiYa.NETWORK_ERROR_CODE.equalsIgnoreCase(n1vNRFSd.getmErrorCode())) {
                IMpOqqn.rjljd6i(this, getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
            }
        } else if (TextUtils.isEmpty(str)) {
            Toast.makeText(this, getString(Gyx10a.upi_default_bank_account_change_failed), 1).show();
        } else {
            Toast.makeText(this, str, 1).show();
        }
    }

    @Override // Zn.AAnYcst
    public void dQccS3() {
        xnFvJEz(getString(Gyx10a.please_wait));
    }

    @Override // Zn.AAnYcst
    public void dhljW() {
        hideLoading();
        Toast.makeText(this, Gyx10a.upi_reset_mpin_success, 1).show();
    }

    public final void fdmP9GD() {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.aXYSYCVY(true);
        mY3jR.uTIfLNK0(Gyx10a.upi_delete_bank);
        mY3jR.ivfTYNl(Gyx10a.upi_delete_bank_confirmation);
        mY3jR.setPositiveButton(Gyx10a.f4064ok, new RFQ3AA8());
        mY3jR.setNegativeButton(Gyx10a.cancel, new LNd998w());
        mY3jR.uYRSwDm();
    }

    @Override // Zn.AAnYcst
    public void gCEutX(ItX6BnZf itX6BnZf, Boolean bool) {
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this)) {
            IMpOqqn.rjljd6i(this, getString(Gyx10a.no_connection), getString(Gyx10a.no_internet_new_message));
            return;
        }
        if (itX6BnZf.getBankAccountList() != null) {
            QChIE25g.zDWsfFRp().ivfTYNl().dropBreadCrumb("UpiProfileAccountDetailActivity", itX6BnZf.getBankAccountList().size() + "_" + itX6BnZf.selectedBankIdx);
        } else {
            QChIE25g.zDWsfFRp().ivfTYNl().dropBreadCrumb("UpiProfileAccountDetailActivity", "null_" + itX6BnZf.selectedBankIdx);
        }
        if (itX6BnZf.getSelectedBankAccount().getDerivedAccRefId() != null) {
            UpiSetMPINActivity.tsE7SX(this, itX6BnZf.getSelectedBankAccount().getDerivedAccRefId(), 10, true, bool.booleanValue(), "", "");
        }
    }

    @Override // Zn.AAnYcst
    public void hOufK() {
        xnFvJEz(getString(Gyx10a.please_wait));
    }

    @Override // Zn.AAnYcst
    public void ioVdxLDA() {
        Toast.makeText(this, Gyx10a.upi_bank_delete_success, 1).show();
        hideLoading();
        setResult(-1);
        finish();
    }

    @Override // Zn.AAnYcst
    public void jNLC3lHE() {
        QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(this, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "", null, "");
    }

    @Override // Zn.AAnYcst
    public void jcL6PiUV(ItX6BnZf itX6BnZf) {
        this.vo5p9AUA.setVisibility(8);
        this.lxTJQA.setVisibility(8);
        UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
        setResult(-1);
        if (selectedBankAccount != null) {
            Toast.makeText(this, getString(Gyx10a.upi_default_account_success, selectedBankAccount.getBank()), 1).show();
        } else {
            Toast.makeText(this, getString(Gyx10a.upi_default_bank_changed), 1).show();
        }
    }

    @Override // Zn.AAnYcst
    public void jdF33N(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        hideLoading();
        if ("88".equals(str) || "80".equals(str)) {
            Toast.makeText(this, Gyx10a.upi_delete_default_bank, 1).show();
            return;
        }
        if ("102".equals(str)) {
            Toast.makeText(this, Gyx10a.upi_delete_default_bank_vpa, 1).show();
            return;
        }
        if ("INT-1199".equals(str)) {
            Toast.makeText(this, Gyx10a.upi_delete_default_bank_vpa, 1).show();
            return;
        }
        String str2 = (n1vNRFSd == null || n1vNRFSd.getmErrorCode() == null) ? "" : n1vNRFSd.getmErrorCode();
        if (TextUtils.isEmpty(str2) || !SFMiYa.NETWORK_ERROR_CODE.equals(str2)) {
            Toast.makeText(this, Gyx10a.upi_some_went_wrong, 1).show();
        } else {
            IMpOqqn.rjljd6i(this, getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
        }
    }

    @Override // Zn.AAnYcst
    public void mK94T(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        hideLoading();
        if (TextUtils.isEmpty(str)) {
            String str2 = n1vNRFSd.getmErrorCode();
            if (TextUtils.isEmpty(str2) || !SFMiYa.NETWORK_ERROR_CODE.equals(str2)) {
                Toast.makeText(this, Gyx10a.upi_some_went_wrong, 1).show();
                return;
            } else {
                IMpOqqn.rjljd6i(this, getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
                return;
            }
        }
        if ("ZM".equals(str) || "RM".equals(str)) {
            Toast.makeText(this, Gyx10a.upi_incorrect_mpin, 1).show();
        } else if (!"1006".equals(str)) {
            Toast.makeText(this, Gyx10a.upi_reset_mpin_error, 1).show();
        } else {
            ZTkvew3.rrOpSI();
            ldrPnFf5(12);
        }
    }

    @Override // Zn.AAnYcst
    public void myMyVU() {
        xnFvJEz(getString(Gyx10a.please_wait));
    }

    public final void njNibPNp() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.egwiL);
        this.tEbMphw = new ItX6BnZf.MY3jR(null, this.hPPIn).dUI84(arrayList).oZ7qYn(0).eszJ2B0a();
        UpiProfileAccountDetailPresenter upiProfileAccountDetailPresenter = new UpiProfileAccountDetailPresenter(Vj.MY3jR.oZ7qYn(this), Vj.MY3jR.rjljd6i(this, Vj.MY3jR.aXYSYCVY(this, null)), net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.eszJ2B0a(this), Vj.MY3jR.aXYSYCVY(this, this), this, this.tEbMphw);
        this.njNibPNp = upiProfileAccountDetailPresenter;
        upiProfileAccountDetailPresenter.start();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 10) {
            if (i11 == -1) {
                Intent intent2 = new Intent();
                intent2.putExtra("launch_account_detail", true);
                intent2.putExtra("selected_bank", this.egwiL);
                setResult(-1, intent2);
                finish();
                return;
            }
            return;
        }
        if (i10 == 11) {
            if (i11 == -1) {
                this.njNibPNp.wZvYQ();
            }
        } else if (i10 == 13) {
            if (i11 == -1) {
                this.njNibPNp.q1ORKN(Boolean.FALSE);
            }
        } else if (i10 == 14 && i11 == -1) {
            this.njNibPNp.mTWLV();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == net.one97.paytm.upi.Bv3FS.tv_check_balance) {
            if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this)) {
                IMpOqqn.rjljd6i(this, getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
                return;
            } else if (vo5p9AUA()) {
                this.njNibPNp.wZvYQ();
                return;
            } else {
                ldrPnFf5(11);
                return;
            }
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.rl_change_mpin) {
            Qq2TyU2J.aXYSYCVY(this, "paytm_bhim_upi", "change_upi_pin", "", "", "", "/bhim-upi/bank-details", "paytm");
            if (vo5p9AUA()) {
                this.njNibPNp.q1ORKN(Boolean.TRUE);
                return;
            } else {
                ldrPnFf5(12);
                return;
            }
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.tv_set_mpin || id2 == net.one97.paytm.upi.Bv3FS.rl_reset_mpin) {
            Qq2TyU2J.aXYSYCVY(this, "paytm_bhim_upi", "set_upi_pin", "", "", "", "/bhim-upi/bank-details", "paytm");
            Qq2TyU2J.aXYSYCVY(this, "upi_onb_v1", "set_mpin_clicked", this.egwiL.getBank(), "", "", "/upi_profile_bank_page", "paytm");
            if (vo5p9AUA()) {
                this.njNibPNp.q1ORKN(Boolean.FALSE);
                return;
            } else {
                ldrPnFf5(13);
                return;
            }
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.rl_delete_bank) {
            Qq2TyU2J.aXYSYCVY(this, "paytm_bhim_upi", "delete_bank", "", "", "", "/bhim-upi/bank-details", "paytm");
            fdmP9GD();
        } else if (id2 == net.one97.paytm.upi.Bv3FS.rl_make_default) {
            this.njNibPNp.egsKh();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(net.one97.paytm.upi.SFMiYa.activity_upi_account_detail);
        this.vo5p9AUA = (RelativeLayout) findViewById(net.one97.paytm.upi.Bv3FS.rl_make_default);
        this.lxTJQA = findViewById(net.one97.paytm.upi.Bv3FS.default_divider);
        this.gmzPK = (RelativeLayout) findViewById(net.one97.paytm.upi.Bv3FS.rl_check_balance);
        this.zYD7SXW6 = (RelativeLayout) findViewById(net.one97.paytm.upi.Bv3FS.rl_change_mpin);
        this.xINpNt2d = (RelativeLayout) findViewById(net.one97.paytm.upi.Bv3FS.rl_reset_mpin);
        this.xnFvJEz = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_balance_value);
        this.kEFka3 = (ImageView) findViewById(net.one97.paytm.upi.Bv3FS.info_icon);
        this.fdmP9GD = (RelativeLayout) findViewById(net.one97.paytm.upi.Bv3FS.rl_delete_bank);
        this.ca3iT = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_branch_address);
        this.qLTwSRg = (ImageView) findViewById(net.one97.paytm.upi.Bv3FS.iv_bank_icon);
        this.bBHqyf = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_check_balance);
        this.nhkrxQ = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_uod_warning);
        this.gzG2nSGx = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_acc_label);
        this.c7YX1WU9 = findViewById(net.one97.paytm.upi.Bv3FS.change_mpin_divider);
        this.unpHX = findViewById(net.one97.paytm.upi.Bv3FS.check_balance_divider);
        this.jac3rpKK = findViewById(net.one97.paytm.upi.Bv3FS.reset_mpin_divider);
        this.lw3QOa = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_set_mpin);
        this.vskcqLTQ = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_customer_name);
        this.pz7TsV = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_bank_name);
        this.dNE3s = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_acc_no);
        this.i2VlO = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_acc_type);
        this.zigsCJW = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_ifsc_code);
        this.ytgMq = (TextView) findViewById(net.one97.paytm.upi.Bv3FS.tv_upi_pin_msg);
        findViewById(net.one97.paytm.upi.Bv3FS.rb_bank_select).setVisibility(8);
        this.vo5p9AUA.setOnClickListener(this);
        this.bBHqyf.setOnClickListener(this);
        this.zYD7SXW6.setOnClickListener(this);
        this.xINpNt2d.setOnClickListener(this);
        this.fdmP9GD.setOnClickListener(this);
        this.lw3QOa.setOnClickListener(this);
        this.gmzPK.setVisibility(8);
        this.unpHX.setVisibility(8);
        xINpNt2d();
        if (bundle == null) {
            this.hPPIn = getIntent().getStringExtra("vpa");
            this.egwiL = (UpiSinglePspBankAccount) getIntent().getSerializableExtra("selected_bank");
        } else {
            this.hPPIn = bundle.getString("vpa");
            this.egwiL = (UpiSinglePspBankAccount) bundle.getSerializable("selected_bank");
        }
        njNibPNp();
        Qq2TyU2J.aXYSYCVY(this, "upi_onb_v1", "screen_open", this.egwiL.getBank(), "", "", "/upi_profile_bank_page", "paytm");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.njNibPNp.destroy();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("vpa", this.hPPIn);
        bundle.putSerializable("selected_bank", this.egwiL);
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceConnected() {
        O0DWnU.eszJ2B0a(vzUOf, "onServiceConnected");
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceDisconnected() {
        O0DWnU.eszJ2B0a(vzUOf, "onServiceDisconnected");
    }

    public void qLTwSRg(ItX6BnZf itX6BnZf) {
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this)) {
            IMpOqqn.rjljd6i(this, getString(Gyx10a.no_connection), getString(Gyx10a.no_internet_new_message));
            return;
        }
        if (itX6BnZf.getBankAccountList() != null) {
            QChIE25g.zDWsfFRp().ivfTYNl().dropBreadCrumb("UpiProfileAccountDetailActivity", itX6BnZf.getBankAccountList().size() + "_" + itX6BnZf.selectedBankIdx);
        } else {
            QChIE25g.zDWsfFRp().ivfTYNl().dropBreadCrumb("UpiProfileAccountDetailActivity", "null_" + itX6BnZf.selectedBankIdx);
        }
        if (itX6BnZf.getSelectedBankAccount().getDerivedAccRefId() != null) {
            UpiSetMPINActivity.tsE7SX(this, itX6BnZf.getSelectedBankAccount().getDerivedAccRefId(), 10, true, true, "", "");
        }
    }

    @Override // Zn.AAnYcst
    public void rrOpSI(String str) {
        hideLoading();
        Toast.makeText(this, Gyx10a.upi_some_went_wrong, 1).show();
    }

    @Override // Zn.AAnYcst
    public void sVizei() {
        Toast.makeText(this, Gyx10a.upi_some_went_wrong, 1).show();
    }

    @Override // Zn.AAnYcst
    public void showLoader(boolean z10) {
        try {
            if (this.aunfN == null) {
                this.aunfN = new AliKj1I(this);
            }
            if (!z10) {
                this.aunfN.eszJ2B0a();
            } else {
                this.aunfN.aXYSYCVY(getString(Gyx10a.upi_changing_default_account_text));
                this.aunfN.eLbhX59K();
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    @Override // Zn.AAnYcst
    public void v89owQ(boolean z10) {
        if (z10) {
            this.vo5p9AUA.setVisibility(0);
            this.lxTJQA.setVisibility(0);
        } else {
            this.vo5p9AUA.setVisibility(8);
            this.lxTJQA.setVisibility(8);
        }
    }

    public boolean vo5p9AUA() {
        return ZTkvew3.gOqrBax(this);
    }

    public final void xnFvJEz(String str) {
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.cOkM2 = progressDialog;
        progressDialog.setMessage(str);
        this.cOkM2.setCancelable(false);
        this.cOkM2.show();
    }

    @Override // Zn.AAnYcst
    public void zPJpxWz() {
        hideLoading();
    }

    @Override // Zn.AAnYcst
    public void lAA5v0F(ItX6BnZf itX6BnZf) {
        String credsAllowedDLength;
        UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
        if (selectedBankAccount != null && selectedBankAccount.getPspLinkedAccount().getUpiCredsAllowed() != null) {
            this.vskcqLTQ.setText(selectedBankAccount.getName());
            this.ca3iT.setText(selectedBankAccount.getBranchAddress());
            this.pz7TsV.setText(selectedBankAccount.getBank());
            AXWzg4r.MY3jR mY3jREszJ2B0a = AXWzg4r.eszJ2B0a(this.egwiL.getAccountType());
            this.dNE3s.setText(getString(mY3jREszJ2B0a.getAccDisplayStringId(), ZTkvew3.wZvYQ(selectedBankAccount.getMaskedAccountNumber())));
            if (mY3jREszJ2B0a == AXWzg4r.MY3jR.UOD) {
                this.nhkrxQ.setText(Html.fromHtml(getString(Gyx10a.upi_uod_bank_link_message)));
                this.nhkrxQ.setVisibility(0);
            }
            this.zigsCJW.setText(selectedBankAccount.getIfsc());
            if (!TextUtils.isEmpty(selectedBankAccount.getAccountType())) {
                this.i2VlO.setText(selectedBankAccount.getAccountType());
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this).bJd1xA("TPAP_UPI", gVZkz.xumZyCQTOrBd).pIeOLUO0(selectedBankAccount.getLogoUrl());
            int i10 = net.one97.paytm.upi.Lx1jI.ic_mt_default_bank;
            c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(this.qLTwSRg);
            Iterator<UpiCredsAllowed> it2 = selectedBankAccount.getPspLinkedAccount().getUpiCredsAllowed().iterator();
            while (true) {
                if (it2.hasNext()) {
                    UpiCredsAllowed next = it2.next();
                    if (CJRPGTransactionRequestUtils.PAYER_UPI_MPIN.equals(next.getCredsAllowedSubtype())) {
                        credsAllowedDLength = next.getCredsAllowedDLength();
                        break;
                    }
                } else {
                    credsAllowedDLength = "0";
                    break;
                }
            }
            if (selectedBankAccount.getPspLinkedAccount().isMpinSet()) {
                this.ytgMq.setVisibility(8);
                this.ytgMq.setText(String.format(getString(Gyx10a.upi_pin_exists), credsAllowedDLength));
                this.ytgMq.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, net.one97.paytm.upi.HicDZW.upi_pin_green));
                return;
            }
            this.ytgMq.setText(String.format(getString(Gyx10a.upi_pin_set), credsAllowedDLength));
            this.ytgMq.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, net.one97.paytm.upi.HicDZW.upi_pin_red));
            this.lw3QOa.setVisibility(0);
            this.zYD7SXW6.setVisibility(8);
            this.c7YX1WU9.setVisibility(8);
            this.bBHqyf.setVisibility(8);
            this.xINpNt2d.setVisibility(8);
            this.jac3rpKK.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements net.one97.paytm.upi.common.util.Bv3FS.AAnYcst {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void aXYSYCVY() {
            UpiProfileAccountDetailActivity upiProfileAccountDetailActivity = UpiProfileAccountDetailActivity.this;
            upiProfileAccountDetailActivity.qLTwSRg(upiProfileAccountDetailActivity.tEbMphw);
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eLbhX59K() {
            if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(UpiProfileAccountDetailActivity.this)) {
                UpiProfileAccountDetailActivity upiProfileAccountDetailActivity = UpiProfileAccountDetailActivity.this;
                IMpOqqn.rjljd6i(upiProfileAccountDetailActivity, upiProfileAccountDetailActivity.getResources().getString(Gyx10a.no_connection), UpiProfileAccountDetailActivity.this.getResources().getString(Gyx10a.no_internet));
            } else if (UpiProfileAccountDetailActivity.this.vo5p9AUA()) {
                UpiProfileAccountDetailActivity.this.njNibPNp.wZvYQ();
            } else {
                UpiProfileAccountDetailActivity.this.ldrPnFf5(11);
            }
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eszJ2B0a() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Zj.RFQ3AA8 {
        public final /* synthetic */ int eszJ2B0a;

        public N1vNRFSd(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (z10) {
                int i10 = this.eszJ2B0a;
                if (i10 == 11) {
                    UpiProfileAccountDetailActivity.this.njNibPNp.wZvYQ();
                } else if (i10 == 13) {
                    UpiProfileAccountDetailActivity.this.njNibPNp.q1ORKN(Boolean.FALSE);
                }
            }
        }

        @Override // Zj.RFQ3AA8
        public void onError(String str) {
        }
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: gmzPK, reason: merged with bridge method [inline-methods] */
    public void setPresenter(Zn.MY3jR mY3jR) {
    }
}
