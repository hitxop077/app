package net.one97.paytm.moneytransfer.eas.view.activity;

import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.widget.GMtmhHQ;
import net.one97.paytm.moneytransfer.AXWzg4r;
import net.one97.paytm.moneytransfer.JmXmcSi;
import net.one97.paytm.moneytransfer.O5Z56VT6;
import net.one97.paytm.moneytransfer.VI3TfJlk;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.view.MTBaseActivityV3;
import net.one97.paytm.pluginupi.common.utils.AliKj1I;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import p239ho.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MTLinkAccountActivity extends MTBaseActivityV3 implements View.OnClickListener, Be.AAnYcst {
    public AliKj1I fdmP9GD;
    public ImageView gmzPK;
    public String njNibPNp;
    public N1vNRFSd pz7TsV;
    public ImageView vo5p9AUA;
    public boolean vskcqLTQ;
    public Be.MY3jR xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            MTLinkAccountActivity.this.xINpNt2d.aXYSYCVY(false);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements DialogInterface.OnClickListener {
        public LNd998w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            MTLinkAccountActivity.this.setResult(-1);
            MTLinkAccountActivity.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements GMtmhHQ.RFQ3AA8 {
        public final /* synthetic */ GMtmhHQ eszJ2B0a;

        public MY3jR(GMtmhHQ gMtmhHQ) {
            this.eszJ2B0a = gMtmhHQ;
        }

        @Override // androidx.appcompat.widget.GMtmhHQ.RFQ3AA8
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (menuItem.getItemId() == O5Z56VT6.deregister) {
                MTLinkAccountActivity.this.gmzPK();
            }
            this.eszJ2B0a.eszJ2B0a();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    public final void fdmP9GD() {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.aXYSYCVY(false);
        mY3jR.ivfTYNl(XR9Xco.upi_post_deregister_msg);
        mY3jR.setPositiveButton(XR9Xco.f3944ok, new LNd998w());
        mY3jR.uYRSwDm();
    }

    public final void gmzPK() {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.aXYSYCVY(true);
        mY3jR.ivfTYNl(XR9Xco.upi_deregister_msg);
        mY3jR.uTIfLNK0(XR9Xco.upi_deregister_profile);
        mY3jR.setPositiveButton(XR9Xco.f3944ok, new AAnYcst());
        mY3jR.setNegativeButton(XR9Xco.cancel, new RFQ3AA8());
        mY3jR.uYRSwDm();
    }

    public final void ldrPnFf5() {
        if (getIntent() == null || !getIntent().getBooleanExtra("EXTRA_DEEP_LINK_FLAG", false)) {
            return;
        }
        this.zYD7SXW6 = true;
        this.njNibPNp = Uri.parse(getIntent().getStringExtra("EXTRA_DEEP_LINK_DATA")).getQueryParameter("featuretype");
    }

    public final void nimiGA() {
        N1vNRFSd n1vNRFSd = (N1vNRFSd) getSupportFragmentManager().iQPti(N1vNRFSd.class.getSimpleName());
        this.pz7TsV = n1vNRFSd;
        if (n1vNRFSd == null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_deeplink", this.zYD7SXW6);
            bundle.putString("feature_type", this.njNibPNp);
            N1vNRFSd n1vNRFSdLF33E = N1vNRFSd.lF33E("MoneyTransfer", true);
            this.pz7TsV = n1vNRFSdLF33E;
            n1vNRFSdLF33E.setArguments(bundle);
            Gyx10a.zDWsfFRp(getSupportFragmentManager(), this.pz7TsV, O5Z56VT6.fl_container);
        }
    }

    public final void njNibPNp() {
        GMtmhHQ gMtmhHQ = new GMtmhHQ(this, this.gmzPK);
        gMtmhHQ.eLbhX59K().inflate(JmXmcSi.mt_linked_account_menu, gMtmhHQ.aXYSYCVY());
        gMtmhHQ.ivfTYNl();
        gMtmhHQ.zDWsfFRp(new MY3jR(gMtmhHQ));
    }

    @Override // Be.AAnYcst
    public void nyeBEo(String str) {
        xINpNt2d(false, "");
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(this, XR9Xco.some_went_wrong, 1).show();
        } else {
            Toast.makeText(this, str, 1).show();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.vskcqLTQ) {
            setResult(-1);
        }
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == O5Z56VT6.menu_iv) {
            njNibPNp();
        } else if (id2 == O5Z56VT6.iv_back_button) {
            if (this.vskcqLTQ) {
                setResult(-1);
            }
            finish();
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.view.MTBaseActivityV3, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarColor(getResources().getColor(VI3TfJlk.color_ffffff));
        setContentView(AXWzg4r.activity_money_transfer_link_account);
        this.xINpNt2d = new Ye.MY3jR(this, Vj.MY3jR.oZ7qYn(this));
        this.vo5p9AUA = (ImageView) findViewById(O5Z56VT6.iv_back_button);
        this.gmzPK = (ImageView) findViewById(O5Z56VT6.menu_iv);
        this.vo5p9AUA.setOnClickListener(this);
        this.gmzPK.setOnClickListener(this);
        boolean booleanExtra = getIntent().getBooleanExtra("select_account", false);
        this.zYD7SXW6 = booleanExtra;
        if (booleanExtra) {
            this.njNibPNp = "linkBank";
        }
        ldrPnFf5();
        nimiGA();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.xINpNt2d.destroy();
    }

    @Override // Be.AAnYcst
    public void q1ORKN() {
        xINpNt2d(true, getString(XR9Xco.upi_deleting_profile));
    }

    public void setStatusBarColor(int i10) {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            window.addFlags(Integer.MIN_VALUE);
            if (decorView != null) {
                decorView.setSystemUiVisibility(8192);
            }
            window.setStatusBarColor(i10);
        }
    }

    @Override // Be.AAnYcst
    public void uTIfLNK0() {
        xINpNt2d(false, "");
        fdmP9GD();
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: vo5p9AUA, reason: merged with bridge method [inline-methods] */
    public void setPresenter(Be.MY3jR mY3jR) {
        this.xINpNt2d = mY3jR;
    }

    public void xINpNt2d(boolean z10, String str) {
        try {
            if (this.fdmP9GD == null) {
                this.fdmP9GD = new AliKj1I(this);
            }
            if (!z10) {
                this.fdmP9GD.eszJ2B0a();
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                this.fdmP9GD.aXYSYCVY(str);
            }
            this.fdmP9GD.eLbhX59K();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }
}
