package net.one97.paytm.pluginupi.setmpin.view;

import Hj.AXWzg4r;
import Mj.UpiCredsAllowed;
import Mj.UpiSinglePspBankAccount;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.UnderlineSpan;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.VI3TfJlk;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QChIE25g;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.onboarding.view.UpiPluginMblCongratsActivity;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import net.one97.paytm.pluginupi.setmpin.presenter.UpiPluginSetMPINPresenter;
import p746yj.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UpiPluginSetMPINDebitCardActivity extends PaytmActivity implements Nk.RFQ3AA8, View.OnClickListener {
    public boolean aunfN;
    public LinearLayout bBHqyf;
    public TextView c7YX1WU9;
    public ItX6BnZf cOkM2;
    public TextView ca3iT;
    public TextView dNE3s;
    public String dUMDR3;
    public EditText egwiL;
    public TextView fdmP9GD;
    public VVpVRy gWHlGdCk;
    public EditText gmzPK;
    public boolean gzG2nSGx;
    public EditText hPPIn;
    public TextView i2VlO;
    public TextView iAc5tE;
    public boolean iKLSkMU1;
    public TextView jac3rpKK;
    public LinearLayout jjhZYMmG;
    public ImageView kEFka3;
    public ConstraintLayout kTQyJgB;
    public TextView lw3QOa;
    public TextView lxTJQA;
    public SFMiYa mmRtg;
    public Dialog nhkrxQ;
    public EditText njNibPNp;
    public String pl7gz;
    public TextView pz7TsV;
    public TextView qLTwSRg;
    public boolean qfNLGfG;
    public Bv3FS rNBr2J6;
    public Nk.AAnYcst sRtu3PUY;
    public EditText tEbMphw;
    public Lx1jI tsE7SX;
    public TextView unpHX;
    public QChIE25g utI2b6;
    public EditText vo5p9AUA;
    public TextView vskcqLTQ;
    public EditText vzUOf;
    public ImageView xDFeab8G;
    public TextView xINpNt2d;
    public ScrollView xnFvJEz;
    public ProgressDialog ytgMq;
    public TextView zYD7SXW6;
    public TextView zigsCJW;
    public UpiPluginLogoDisplayInfo qIFPdAS = null;
    public final View.OnKeyListener rIHX3 = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnKeyListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            if (i10 != 67) {
                return false;
            }
            if (view == UpiPluginSetMPINDebitCardActivity.this.egwiL) {
                UpiPluginSetMPINDebitCardActivity upiPluginSetMPINDebitCardActivity = UpiPluginSetMPINDebitCardActivity.this;
                return upiPluginSetMPINDebitCardActivity.gWHlGdCk(upiPluginSetMPINDebitCardActivity.egwiL, null);
            }
            if (view == UpiPluginSetMPINDebitCardActivity.this.hPPIn) {
                UpiPluginSetMPINDebitCardActivity upiPluginSetMPINDebitCardActivity2 = UpiPluginSetMPINDebitCardActivity.this;
                return upiPluginSetMPINDebitCardActivity2.gWHlGdCk(upiPluginSetMPINDebitCardActivity2.hPPIn, UpiPluginSetMPINDebitCardActivity.this.egwiL);
            }
            if (view == UpiPluginSetMPINDebitCardActivity.this.tEbMphw) {
                UpiPluginSetMPINDebitCardActivity upiPluginSetMPINDebitCardActivity3 = UpiPluginSetMPINDebitCardActivity.this;
                return upiPluginSetMPINDebitCardActivity3.gWHlGdCk(upiPluginSetMPINDebitCardActivity3.tEbMphw, UpiPluginSetMPINDebitCardActivity.this.hPPIn);
            }
            if (view != UpiPluginSetMPINDebitCardActivity.this.vzUOf) {
                return true;
            }
            UpiPluginSetMPINDebitCardActivity upiPluginSetMPINDebitCardActivity4 = UpiPluginSetMPINDebitCardActivity.this;
            return upiPluginSetMPINDebitCardActivity4.gWHlGdCk(upiPluginSetMPINDebitCardActivity4.vzUOf, UpiPluginSetMPINDebitCardActivity.this.tEbMphw);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            UpiPluginSetMPINDebitCardActivity.this.tEbMphw.requestFocus();
        }

        public Bv3FS() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements View.OnClickListener {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.utils.ItX6BnZf njNibPNp;

        public GU39Hcg(net.one97.paytm.pluginupi.common.utils.ItX6BnZf itX6BnZf) {
            this.njNibPNp = itX6BnZf;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements View.OnClickListener {
        public HicDZW() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpiPluginSetMPINDebitCardActivity.this.rVVCuD();
            UpiPluginSetMPINDebitCardActivity.this.setResult(0);
            UpiPluginSetMPINDebitCardActivity.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpiPluginSetMPINDebitCardActivity.this.vzUOf();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            UpiPluginSetMPINDebitCardActivity.this.hPPIn.requestFocus();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            UpiPluginSetMPINDebitCardActivity.this.kZTVc(false);
        }

        public Lx1jI() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Nk.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Nk.MY3jR.INVALID_CARDNUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Nk.MY3jR.INVALID_MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Nk.MY3jR.INVALID_YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Nk.MY3jR.INVALID_DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Gyx10a.sVizei(UpiPluginSetMPINDebitCardActivity.this)) {
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().dUI84(UpiPluginSetMPINDebitCardActivity.this, 1002);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            UpiPluginSetMPINDebitCardActivity.this.uvpAZ();
        }

        public SFMiYa() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            UpiPluginSetMPINDebitCardActivity.this.vzUOf.requestFocus();
        }

        public VVpVRy() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void jjhZYMmG() {
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        this.pl7gz = upiUtilsKT.htsFy(getIntent(), "extra_screenName", "set_mpin_screen");
        this.dUMDR3 = upiUtilsKT.htsFy(getIntent(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "reset_pin");
        O0DWnU.eszJ2B0a("UPI_Deb", "SetMPINDebitCardActivity#[screenName= " + this.pl7gz + ", flowName=" + this.dUMDR3 + "]");
    }

    @Override // Nk.RFQ3AA8
    public void ahGz5t(List list, String str) {
        this.sRtu3PUY.qLLw0g(list, str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(context);
        }
        ContextWrapper contextWrapperIvfTYNl = mY3jR.osx7Pl0E().ivfTYNl(context);
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // Nk.RFQ3AA8
    public void aunfN() {
        fUgw8K();
    }

    public final void b1ifR025() {
        ((ImageView) findViewById(p363lp.N1vNRFSd.tv_toolbar_title)).setOnClickListener(new HicDZW());
        this.xINpNt2d = (TextView) findViewById(p363lp.N1vNRFSd.tv_skip);
        if (xDFeab8G().booleanValue() || rNBr2J6() == AXWzg4r.RFQ3AA8.PAYTM_SIGNUP.getVal()) {
            this.xINpNt2d.setVisibility(0);
        } else {
            this.xINpNt2d.setVisibility(8);
        }
        this.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: Ok.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.rIHX3(view);
            }
        });
    }

    @Override // Nk.RFQ3AA8
    public void c8t6q() {
        zPJpxWz();
        i1TWm();
        Toast.makeText(this, p363lp.GU39Hcg.upi_some_went_wrong, 1).show();
    }

    @Override // Nk.RFQ3AA8
    public void cNOKsX(Nk.MY3jR mY3jR) {
        int i10 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            this.pz7TsV.setVisibility(0);
            this.pz7TsV.setText(getString(p363lp.GU39Hcg.invalid_card_no));
            this.njNibPNp.requestFocus();
        } else if (i10 == 2) {
            this.vo5p9AUA.setError(getString(p363lp.GU39Hcg.err_valid_expiry));
            this.vo5p9AUA.requestFocus();
        } else if (i10 == 3) {
            this.gmzPK.setError(getString(p363lp.GU39Hcg.err_valid_expiry));
            this.gmzPK.requestFocus();
        } else if (i10 == 4) {
            this.vskcqLTQ.setVisibility(0);
            this.vskcqLTQ.setText(getString(p363lp.GU39Hcg.err_valid_expiry));
        }
        rpQQ1bZ();
    }

    @Override // Nk.RFQ3AA8
    public void cb8NZGY(String str) {
        if (Gyx10a.ydGaB1bU(str)) {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            if (mY3jR.osx7Pl0E() != null) {
                mY3jR.osx7Pl0E().mK94T(this, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), UpiPluginSetMPINDebitCardActivity.class.getName(), null, "");
                return;
            }
            return;
        }
        if (str == null || str.isEmpty()) {
            str = getString(p363lp.GU39Hcg.upi_some_went_wrong);
        }
        Toast.makeText(this, str, 1).show();
    }

    public final void d2pAT() {
        if (getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.RESUMED)) {
            pLwVUFgf();
            final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this, p363lp.HicDZW.RoundBottomSheetDialogTheme);
            bottomSheetDialog.setContentView(p363lp.XbU7b.botttomsheet_upi_plugin_pin_know_more);
            ((ImageView) bottomSheetDialog.findViewById(p363lp.N1vNRFSd.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: Ok.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    bottomSheetDialog.dismiss();
                }
            });
            bottomSheetDialog.show();
        }
    }

    public final boolean dUMDR3() {
        ItX6BnZf itX6BnZf = this.cOkM2;
        return (itX6BnZf == null || itX6BnZf.getSelectedBankAccount() == null || !this.cOkM2.getSelectedBankAccount().getPspLinkedAccount().isMpinSet()) ? false : true;
    }

    @Override // Nk.RFQ3AA8
    public void dhljW() {
        zPJpxWz();
        t6vEnjR(true, "");
        Toast.makeText(this, p363lp.GU39Hcg.upi_reset_mpin_success, 1).show();
        qOG2riO(this.cOkM2);
    }

    public final void e6J7pX() {
        AfGFIA.eszJ2B0a.ivfTYNl(this, "skip_clicked", "", "", dUMDR3() ? "/dc_entry_screen_for_reset_upi_mpin" : "/dc_entry_screen_for_set_upi_mpin");
    }

    public final void fUgw8K() {
        this.egwiL.removeTextChangedListener(this.tsE7SX);
        this.hPPIn.removeTextChangedListener(this.rNBr2J6);
        this.tEbMphw.removeTextChangedListener(this.gWHlGdCk);
        this.vzUOf.removeTextChangedListener(this.mmRtg);
        this.egwiL.setText("");
        this.hPPIn.setText("");
        this.tEbMphw.setText("");
        this.vzUOf.setText("");
        this.egwiL.requestFocus();
        this.egwiL.addTextChangedListener(this.tsE7SX);
        this.hPPIn.addTextChangedListener(this.rNBr2J6);
        this.tEbMphw.addTextChangedListener(this.gWHlGdCk);
        this.vzUOf.addTextChangedListener(this.mmRtg);
    }

    @Override // Nk.RFQ3AA8
    public void fhDfH(ItX6BnZf itX6BnZf) {
        if (this.nhkrxQ == null) {
            if (xDFeab8G().booleanValue()) {
                jLPNJQ(itX6BnZf);
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(this, p363lp.HicDZW.MtSupportedDarkModePlugin));
            View viewInflate = getLayoutInflater().inflate(p363lp.XbU7b.fragment_upi_plugin_get_otp_waiting, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(p363lp.N1vNRFSd.tv_otp_waiting);
            ImageView imageView = (ImageView) viewInflate.findViewById(p363lp.N1vNRFSd.iv_bank_icon);
            ((ProgressBar) viewInflate.findViewById(p363lp.N1vNRFSd.progress)).getIndeterminateDrawable().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(this, p363lp.AAnYcst.upi_pin_green), PorterDuff.Mode.SRC_IN);
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
            if (selectedBankAccount != null) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this).bJd1xA("TPAP_UPI", "/upi_onb_set_mpin").pIeOLUO0(selectedBankAccount.getLogoUrl());
                int i10 = p363lp.LNd998w.ic_mt_default_bank;
                c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(imageView);
                textView.setText(getString(p363lp.GU39Hcg.upi_waiting_for_otp, selectedBankAccount.getBank()));
            }
            builder.setView(viewInflate);
            builder.setCancelable(false);
            this.nhkrxQ = builder.create();
            if (isFinishing()) {
                return;
            }
            this.nhkrxQ.show();
        }
    }

    public final void fuOP47Cb() {
        AfGFIA.eszJ2B0a.ivfTYNl(this, "proceed_clicked", "after_dc_details_entered_correctly", "", dUMDR3() ? "/dc_entry_screen_for_reset_upi_mpin" : "/dc_entry_screen_for_set_upi_mpin");
    }

    public final boolean gWHlGdCk(EditText editText, EditText editText2) {
        if (TextUtils.isEmpty(editText.getText().toString())) {
            if (editText2 != null) {
                editText2.setText("");
                editText2.setEnabled(true);
                editText2.requestFocus();
            }
            return true;
        }
        if (editText.getSelectionStart() != 0 || editText.getSelectionEnd() != 0) {
            return false;
        }
        editText.setText("");
        if (editText2 != null) {
            editText2.requestFocus();
        }
        return true;
    }

    @Override // Nk.RFQ3AA8
    public void i1TWm() {
        Dialog dialog = this.nhkrxQ;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.nhkrxQ.dismiss();
        this.nhkrxQ = null;
    }

    public final void iKLSkMU1(View view) {
        this.utI2b6 = new QChIE25g(view, new QChIE25g.MY3jR() { // from class: Ok.RFQ3AA8
            @Override // net.one97.paytm.pluginupi.common.utils.QChIE25g.MY3jR
            public final void eszJ2B0a(boolean z10) {
                this.eszJ2B0a.utI2b6(z10);
            }
        });
    }

    public final void j22Ow9vN() {
        AfGFIA.eszJ2B0a.ivfTYNl(this, "remember_old_pin_cta_clicked", "", "", "/dc_entry_screen_for_reset_upi_mpin");
    }

    public final void jLPNJQ(ItX6BnZf itX6BnZf) {
        if (this.nhkrxQ == null) {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this, p363lp.HicDZW.RoundBottomSheetDialogTheme);
            View viewInflate = getLayoutInflater().inflate(p363lp.XbU7b.bottomsheet_upi_plugin_otp_progress, (ViewGroup) null);
            ImageView imageView = (ImageView) viewInflate.findViewById(p363lp.N1vNRFSd.iv_bank_icon);
            ((ProgressBar) viewInflate.findViewById(p363lp.N1vNRFSd.progress)).getIndeterminateDrawable().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(this, p363lp.AAnYcst.upi_pin_green), PorterDuff.Mode.SRC_IN);
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
            if (selectedBankAccount != null) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this).bJd1xA("TPAP_UPI", "/upi_onb_set_mpin").pIeOLUO0(selectedBankAccount.getLogoUrl());
                int i10 = p363lp.LNd998w.ic_mt_default_bank;
                c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(imageView);
            }
            bottomSheetDialog.setContentView(viewInflate);
            bottomSheetDialog.setCancelable(false);
            this.nhkrxQ = bottomSheetDialog;
            if (isFinishing()) {
                return;
            }
            this.nhkrxQ.show();
        }
    }

    public final void jMJwZ() {
        String string = this.njNibPNp.getText().toString();
        String string2 = this.vo5p9AUA.getText().toString();
        String string3 = this.gmzPK.getText().toString();
        x1WJE9FH(false);
        this.sRtu3PUY.eTQUrp(string, string2, string3);
    }

    @Override // Nk.RFQ3AA8
    public void jNLC3lHE() {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() != null) {
            mY3jR.osx7Pl0E().mK94T(this, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "", null, "");
        }
    }

    @Override // Nk.RFQ3AA8
    public void k1RnCK1W() {
        this.sRtu3PUY.rjljd6i();
        fuOP47Cb();
    }

    public final void kZTVc(boolean z10) {
        if (!z10) {
            vuQglJb(false);
            this.jac3rpKK.setVisibility(8);
        } else {
            fUgw8K();
            vuQglJb(true);
            this.jac3rpKK.setVisibility(0);
        }
    }

    public final void lMYBjm1Z() {
        AfGFIA.eszJ2B0a.eLbhX59K(this, "dc_entry_screen_opened", "", "", dUMDR3() ? "/dc_entry_screen_for_reset_upi_mpin" : "/dc_entry_screen_for_set_upi_mpin");
    }

    public final /* synthetic */ void lambda$onCreate$0(View view) {
        jMJwZ();
    }

    @Override // Nk.RFQ3AA8
    public void mC2esWGU() {
        showProgress();
        kZTVc(false);
        x1WJE9FH(false);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1002 && i11 == -1) {
            if (intent == null || !intent.hasExtra(PaymentBankConstants.FORGOT_PASSCODE_ACCESS_TOKEN)) {
                return;
            }
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().aXYSYCVY(this, intent);
            return;
        }
        if (i10 == 12) {
            if (i11 == -1) {
                this.sRtu3PUY.uTIfLNK0();
            }
        } else if (i10 == 200 && i11 == -1) {
            this.sRtu3PUY.rJCQt16(false);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        rVVCuD();
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != p363lp.N1vNRFSd.remOldPin) {
            if (view.getId() == p363lp.N1vNRFSd.tv_know_more) {
                d2pAT();
            }
        } else if (!Zj.LNd998w.eszJ2B0a.ivfTYNl(this.cOkM2.getSelectedBankAccount().getPspLinkedAccount().getPspName(), this.dUMDR3, this.pl7gz).booleanValue()) {
            tEbMphw(12, false);
        } else {
            j22Ow9vN();
            this.sRtu3PUY.uTIfLNK0();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(p497q7.LNd998w.akPTh9t().booleanValue() ? p363lp.HicDZW.MtSupportedDarkModePlugin : p363lp.HicDZW.MtSupportedLightModePlugin);
        super.onCreate(bundle);
        setContentView(p363lp.XbU7b.activity_upi_plugin_set_mpin_card);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setImportantForAutofill(8);
        }
        p497q7.Lx1jI.pYrsb(this, q7.Lx1jI.AAnYcst.Restricted);
        this.gzG2nSGx = getIntent().getBooleanExtra("is_from_on_boarding", false);
        this.aunfN = getIntent().getBooleanExtra("is_passcode_needed_for_h5", false);
        b1ifR025();
        tsE7SX();
        jjhZYMmG();
        this.zigsCJW = (TextView) findViewById(p363lp.N1vNRFSd.tv_set_mpin_card_msg);
        this.njNibPNp = (EditText) findViewById(p363lp.N1vNRFSd.edt_card_no);
        this.vo5p9AUA = (EditText) findViewById(p363lp.N1vNRFSd.edt_expiry_month);
        this.gmzPK = (EditText) findViewById(p363lp.N1vNRFSd.edt_expiry_year);
        this.zYD7SXW6 = (TextView) findViewById(p363lp.N1vNRFSd.tv_proceed);
        this.vskcqLTQ = (TextView) findViewById(p363lp.N1vNRFSd.tv_date_error);
        this.pz7TsV = (TextView) findViewById(p363lp.N1vNRFSd.tv_card_error);
        this.fdmP9GD = (TextView) findViewById(p363lp.N1vNRFSd.tv_bank_acc_no);
        this.lw3QOa = (TextView) findViewById(p363lp.N1vNRFSd.tv_bank_name);
        this.qLTwSRg = (TextView) findViewById(p363lp.N1vNRFSd.tv_cardno_label);
        this.kEFka3 = (ImageView) findViewById(p363lp.N1vNRFSd.iv_bank_icon);
        this.dNE3s = (TextView) findViewById(p363lp.N1vNRFSd.security_text);
        this.bBHqyf = (LinearLayout) findViewById(p363lp.N1vNRFSd.ll_passcode_container);
        this.xnFvJEz = (ScrollView) findViewById(p363lp.N1vNRFSd.sv_mpin_card_container);
        this.lxTJQA = (TextView) findViewById(p363lp.N1vNRFSd.tv_set_mpin_option);
        this.i2VlO = (TextView) findViewById(p363lp.N1vNRFSd.tv_maestro_expiry_msg);
        this.c7YX1WU9 = (TextView) findViewById(p363lp.N1vNRFSd.tv_passcode_title);
        this.unpHX = (TextView) findViewById(p363lp.N1vNRFSd.tv_forgot_passcode);
        this.jac3rpKK = (TextView) findViewById(p363lp.N1vNRFSd.tv_passcode_error);
        this.ca3iT = (TextView) findViewById(p363lp.N1vNRFSd.remOldPin);
        int i10 = p363lp.N1vNRFSd.tv_know_more;
        this.iAc5tE = (TextView) findViewById(i10);
        this.ca3iT.setOnClickListener(this);
        findViewById(i10).setOnClickListener(this);
        this.jjhZYMmG = (LinearLayout) findViewById(p363lp.N1vNRFSd.paytm_shield_bottom_layout);
        this.xDFeab8G = (ImageView) findViewById(p363lp.N1vNRFSd.logoUpiPowered);
        this.kTQyJgB = (ConstraintLayout) findViewById(p363lp.N1vNRFSd.layoutUpiLogo);
        qfNLGfG();
        iKLSkMU1(getWindow().getDecorView().getRootView());
        this.unpHX.setOnClickListener(new RFQ3AA8());
        this.lxTJQA.setOnClickListener(new LNd998w());
        this.egwiL = (EditText) findViewById(p363lp.N1vNRFSd.et_passcode_char1);
        this.hPPIn = (EditText) findViewById(p363lp.N1vNRFSd.et_passcode_char2);
        this.tEbMphw = (EditText) findViewById(p363lp.N1vNRFSd.et_passcode_char3);
        this.vzUOf = (EditText) findViewById(p363lp.N1vNRFSd.et_passcode_char4);
        this.tsE7SX = new Lx1jI();
        this.rNBr2J6 = new Bv3FS();
        this.gWHlGdCk = new VVpVRy();
        this.mmRtg = new SFMiYa();
        this.egwiL.addTextChangedListener(this.tsE7SX);
        this.hPPIn.addTextChangedListener(this.rNBr2J6);
        this.tEbMphw.addTextChangedListener(this.gWHlGdCk);
        this.vzUOf.addTextChangedListener(this.mmRtg);
        this.egwiL.setOnKeyListener(this.rIHX3);
        this.hPPIn.setOnKeyListener(this.rIHX3);
        this.tEbMphw.setOnKeyListener(this.rIHX3);
        this.vzUOf.setOnKeyListener(this.rIHX3);
        if (bundle != null) {
            this.cOkM2 = (ItX6BnZf) bundle.getSerializable(SDKConstants.NATIVESDK_USER_UPI_DETAILS);
        } else {
            if (getIntent() != null) {
                this.cOkM2 = (ItX6BnZf) getIntent().getSerializableExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS);
                this.iKLSkMU1 = getIntent().getBooleanExtra("refresh_bank_account", true);
                if (this.gzG2nSGx) {
                    this.iKLSkMU1 = true;
                }
            }
            lMYBjm1Z();
        }
        this.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Ok.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onCreate$0(view);
            }
        });
        this.njNibPNp.addTextChangedListener(new N1vNRFSd());
        this.vo5p9AUA.addTextChangedListener(new XbU7b());
        this.gmzPK.addTextChangedListener(new W7Cnq5());
        new UpiPluginSetMPINPresenter(Vj.MY3jR.oZ7qYn(this), Vj.MY3jR.rjljd6i(this, Vj.MY3jR.aXYSYCVY(this, null)), Vj.MY3jR.aXYSYCVY(this, null), this, this.cOkM2, true, this.pl7gz);
        if (getIntent().getBooleanExtra("came_from_incorrect_mpin_dialog", false)) {
            this.ca3iT.setVisibility(8);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.utI2b6.eszJ2B0a();
        this.sRtu3PUY.destroy();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(SDKConstants.NATIVESDK_USER_UPI_DETAILS, this.cOkM2);
    }

    @Override // Nk.RFQ3AA8
    public void p6iT88D(ItX6BnZf itX6BnZf) {
        zPJpxWz();
        pJRO5(true, "");
        if (!this.gzG2nSGx) {
            Toast.makeText(this, p363lp.GU39Hcg.upi_reset_mpin_success, 1).show();
            qOG2riO(itX6BnZf);
            return;
        }
        Intent intentZDWsfFRp = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().zDWsfFRp(this);
        if (intentZDWsfFRp != null) {
            intentZDWsfFRp.putExtra("mpin_set", true);
            startActivity(intentZDWsfFRp);
        }
        finish();
    }

    public final void pJRO5(boolean z10, String str) {
        String str2;
        AfGFIA afGFIA = AfGFIA.eszJ2B0a;
        String str3 = dUMDR3() ? "mpin_reset_via_dc_status" : "mpin_set_via_dc_status";
        if (dUMDR3()) {
            str2 = z10 ? "mpin_reset_success" : "mpin_reset_failed";
        } else {
            str2 = z10 ? "mpin_set_success" : "mpin_set_failed";
        }
        afGFIA.ivfTYNl(this, str3, str2, str, dUMDR3() ? "/dc_entry_screen_for_reset_upi_mpin" : "/dc_entry_screen_for_set_upi_mpin");
    }

    public final void pLwVUFgf() {
        AfGFIA.eszJ2B0a.ivfTYNl(this, Ac.RFQ3AA8.GTM_EVENT_ACTION_IOCL_KNOW_MORE_CLICKED, "", "", dUMDR3() ? "/dc_entry_screen_for_reset_upi_mpin" : "/dc_entry_screen_for_set_upi_mpin");
    }

    public void qOG2riO(ItX6BnZf itX6BnZf) {
        Intent intent = new Intent();
        if (itX6BnZf != null && itX6BnZf.getSelectedBankAccount() != null) {
            intent.putExtra("selected_bank", itX6BnZf.getSelectedBankAccount().getBank());
        }
        if (itX6BnZf != null && itX6BnZf.getSelectedBankAccount() != null) {
            intent.putExtra("selected_bank_object", itX6BnZf.getSelectedBankAccount());
        }
        if (getIntent().getIntExtra("source", -1) != AXWzg4r.RFQ3AA8.AUTH_UPI_ONBOARDING.getVal()) {
            setResult(-1, intent);
            finish();
        } else {
            intent.setClass(this, UpiPluginMblCongratsActivity.class);
            intent.setFlags(603979776);
            intent.putExtra("REDIRECT", CJRQRScanResultModel.KEY_ORIGIN);
            startActivity(intent);
        }
    }

    public final void qfNLGfG() {
        try {
            List listMHsPVeZ1 = UpiGTMLoader.pv6OM().mHsPVeZ1() != null ? UpiGTMLoader.pv6OM().mHsPVeZ1() : null;
            String displayName = Rj.RFQ3AA8.DEBIT_CARD_DETAILS.getDisplayName();
            if (listMHsPVeZ1 != null) {
                for (int i10 = 0; i10 < listMHsPVeZ1.size(); i10++) {
                    if (((UpiPluginLogoDisplayInfo) listMHsPVeZ1.get(i10)).getScreen().equalsIgnoreCase(displayName)) {
                        this.qIFPdAS = (UpiPluginLogoDisplayInfo) listMHsPVeZ1.get(i10);
                        break;
                    }
                }
            }
            UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo = this.qIFPdAS;
            if (upiPluginLogoDisplayInfo == null) {
                this.kTQyJgB.setVisibility(0);
            } else if (!upiPluginLogoDisplayInfo.getEnabled()) {
                this.kTQyJgB.setVisibility(8);
            } else {
                this.kTQyJgB.setVisibility(0);
                com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.xDFeab8G.getContext()).cSo0B("TPAP_UPI").pIeOLUO0(this.qIFPdAS.getImageLogoUrl()).zPJpxWz(Integer.valueOf(p363lp.LNd998w.plugin_logo_powered_by_upi)).oFBLnx7(this.xDFeab8G);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // Nk.RFQ3AA8
    public void quq9gmL(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str, String str2) {
        i1TWm();
        if ("1006".equals(str)) {
            ZTkvew3.rrOpSI();
            tEbMphw(200, true);
            return;
        }
        if (Gyx10a.ydGaB1bU(str)) {
            jNLC3lHE();
            return;
        }
        String str3 = n1vNRFSd.getmErrorCode();
        if (!TextUtils.isEmpty(str3) && p497q7.SFMiYa.NETWORK_ERROR_CODE.equals(str3)) {
            IMpOqqn.rjljd6i(this, getResources().getString(p363lp.GU39Hcg.no_connection), getResources().getString(p363lp.GU39Hcg.no_internet));
        } else if (n1vNRFSd.getAlertMessage() == null || n1vNRFSd.getAlertMessage().isEmpty()) {
            Toast.makeText(this, p363lp.GU39Hcg.upi_mpin_otp_default_error_msg, 1).show();
        } else {
            Toast.makeText(this, n1vNRFSd.getAlertMessage(), 1).show();
        }
    }

    @Override // Nk.RFQ3AA8
    public void rE2D9ww(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        zPJpxWz();
        if (TextUtils.isEmpty(str)) {
            String str2 = n1vNRFSd.getmErrorCode();
            pJRO5(false, str2);
            if (!TextUtils.isEmpty(str2) && p497q7.SFMiYa.NETWORK_ERROR_CODE.equals(str2)) {
                IMpOqqn.rjljd6i(this, getResources().getString(p363lp.GU39Hcg.no_connection), getResources().getString(p363lp.GU39Hcg.no_internet));
                return;
            }
            if (this.gzG2nSGx) {
                Intent intentZDWsfFRp = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().zDWsfFRp(this);
                if (intentZDWsfFRp != null) {
                    intentZDWsfFRp.putExtra("mpin_set", false);
                    startActivity(intentZDWsfFRp);
                }
                finish();
                return;
            }
            if (n1vNRFSd.getAlertMessage() == null || n1vNRFSd.getAlertMessage().isEmpty()) {
                Toast.makeText(this, p363lp.GU39Hcg.upi_mpin_failed_default_error_msg, 0).show();
                return;
            } else {
                Toast.makeText(this, n1vNRFSd.getAlertMessage(), 0).show();
                return;
            }
        }
        pJRO5(false, str);
        if ("1006".equals(str)) {
            ZTkvew3.rrOpSI();
            tEbMphw(201, true);
            return;
        }
        if (this.gzG2nSGx) {
            Intent intentZDWsfFRp2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().zDWsfFRp(this);
            if (intentZDWsfFRp2 != null) {
                intentZDWsfFRp2.putExtra("mpin_set", false);
                startActivity(intentZDWsfFRp2);
            }
            finish();
            return;
        }
        if (n1vNRFSd == null || n1vNRFSd.getAlertMessage() == null || n1vNRFSd.getAlertMessage().isEmpty()) {
            Toast.makeText(this, p363lp.GU39Hcg.upi_mpin_failed_default_error_msg, 0).show();
        } else {
            Toast.makeText(this, n1vNRFSd.getAlertMessage(), 0).show();
        }
    }

    public final /* synthetic */ void rIHX3(View view) {
        e6J7pX();
        if (!xDFeab8G().booleanValue()) {
            setResult(0);
            finish();
        } else {
            Intent intent = new Intent(this, (Class<?>) UpiPluginMblCongratsActivity.class);
            intent.setFlags(603979776);
            intent.putExtra("REDIRECT", CJRQRScanResultModel.KEY_ORIGIN);
            startActivity(intent);
        }
    }

    public int rNBr2J6() {
        return getIntent().getIntExtra("on_boarding_flow", 0);
    }

    public final void rpQQ1bZ() {
        AfGFIA.eszJ2B0a.ivfTYNl(this, "proceed_clicked", "after_dc_details_entered_incorrectly", "", dUMDR3() ? "/dc_entry_screen_for_reset_upi_mpin" : "/dc_entry_screen_for_set_upi_mpin");
    }

    @Override // Nk.RFQ3AA8
    public void rrOpSI(String str) {
        i1TWm();
        Toast.makeText(this, p363lp.GU39Hcg.upi_some_went_wrong, 1).show();
    }

    @Override // Nk.RFQ3AA8
    public void sVizei() {
        Toast.makeText(this, p363lp.GU39Hcg.upi_some_went_wrong, 1).show();
    }

    @Override // Nk.RFQ3AA8
    public void showProgress() {
        if (this.ytgMq == null) {
            ProgressDialog progressDialog = new ProgressDialog(new ContextThemeWrapper(this, p363lp.HicDZW.MtSupportedDarkModePlugin));
            this.ytgMq = progressDialog;
            progressDialog.setMessage(getString(p363lp.GU39Hcg.please_wait));
            this.ytgMq.setCancelable(false);
            this.ytgMq.show();
        }
    }

    public final void t6vEnjR(boolean z10, String str) {
        AfGFIA.eszJ2B0a.ivfTYNl(this, "mpin_reset_via_old_pin_status", z10 ? "mpin_reset_success" : "mpin_reset_failed", str, "/dc_entry_screen_for_reset_upi_mpin");
    }

    public final void tEbMphw(int i10, boolean z10) {
        String pspName = (this.cOkM2.getSelectedBankAccount().getPspLinkedAccount() == null || this.cOkM2.getSelectedBankAccount().getPspLinkedAccount().getPspName() == null) ? "" : this.cOkM2.getSelectedBankAccount().getPspLinkedAccount().getPspName();
        Zj.LNd998w lNd998w = Zj.LNd998w.eszJ2B0a;
        Zj.LNd998w.aXYSYCVY(this, new JQAVH(i10), false, z10, this.dUMDR3, this.pl7gz, "", "", pspName, this.cOkM2.getSelectedBankAccount().getDerivedAccRefId());
    }

    public final void tsE7SX() {
        if (this.gzG2nSGx) {
            net.one97.paytm.pluginupi.common.utils.ItX6BnZf itX6BnZfZDWsfFRp = net.one97.paytm.pluginupi.common.utils.ItX6BnZf.aXYSYCVY(this).oZ7qYn(p363lp.XbU7b.layout_upi_plugin_snack_bar).eLbhX59K(p363lp.AAnYcst.upi_pin_green).osx7Pl0E(net.one97.paytm.pluginupi.common.utils.ItX6BnZf.RFQ3AA8.INDEFINITE).zPJpxWz(true).zDWsfFRp(findViewById(p363lp.N1vNRFSd.ll_container));
            itX6BnZfZDWsfFRp.rjljd6i();
            ((TextView) itX6BnZfZDWsfFRp.dUI84().findViewById(p363lp.N1vNRFSd.tv_snack_bar_title)).setText(getString(p363lp.GU39Hcg.upi_congratulations_text));
            ((TextView) itX6BnZfZDWsfFRp.dUI84().findViewById(p363lp.N1vNRFSd.tv_snack_bar_message)).setText(getString(p363lp.GU39Hcg.upi_success_add_bank));
            Button button = (Button) itX6BnZfZDWsfFRp.dUI84().findViewById(p363lp.N1vNRFSd.btn_action);
            button.setText(getString(p363lp.GU39Hcg.upi_ok));
            button.setOnClickListener(new GU39Hcg(itX6BnZfZDWsfFRp));
        }
    }

    public final /* synthetic */ void utI2b6(boolean z10) {
        if (z10) {
            this.kTQyJgB.setVisibility(8);
            return;
        }
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo = this.qIFPdAS;
        if (upiPluginLogoDisplayInfo == null || !upiPluginLogoDisplayInfo.getEnabled()) {
            this.kTQyJgB.setVisibility(8);
        } else {
            this.kTQyJgB.setVisibility(0);
        }
    }

    public final void uvpAZ() {
        String str = this.egwiL.getText().toString() + this.hPPIn.getText().toString() + this.tEbMphw.getText().toString() + this.vzUOf.getText().toString();
        if (!this.aunfN) {
            this.sRtu3PUY.jAM6dcNA(str);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("passcode", str);
        setResult(-1, intent);
        finish();
    }

    public final void v5dmPkk(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        if (upiSinglePspBankAccount.getPspLinkedAccount().isMpinSet()) {
            this.ca3iT.setVisibility(0);
        } else {
            this.ca3iT.setVisibility(8);
        }
    }

    public final void vuQglJb(boolean z10) {
        Drawable drawable = getResources().getDrawable(z10 ? p363lp.LNd998w.passcode_edt_error_bg : p363lp.LNd998w.passcode_edt_bg, getTheme());
        this.egwiL.setBackground(drawable);
        this.hPPIn.setBackground(drawable);
        this.tEbMphw.setBackground(drawable);
        this.vzUOf.setBackground(drawable);
    }

    public final void vzUOf() {
        boolean z10 = this.qfNLGfG;
        this.qfNLGfG = !z10;
        if (z10) {
            this.xnFvJEz.setVisibility(0);
            this.bBHqyf.setVisibility(8);
            this.lxTJQA.setText(p363lp.GU39Hcg.upi_set_mpin_using_passcode);
        } else {
            this.xnFvJEz.setVisibility(8);
            this.bBHqyf.setVisibility(0);
            this.lxTJQA.setText(p363lp.GU39Hcg.upi_set_mpin_using_card);
        }
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: wF4dOnYr, reason: merged with bridge method [inline-methods] */
    public void setPresenter(Nk.AAnYcst aAnYcst) {
        this.sRtu3PUY = aAnYcst;
        aAnYcst.start();
    }

    public final void x1WJE9FH(boolean z10) {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (z10) {
                inputMethodManager.showSoftInputFromInputMethod(currentFocus.getWindowToken(), 0);
            } else {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    public final Boolean xDFeab8G() {
        return Boolean.valueOf(getIntent().getIntExtra("source", -1) == AXWzg4r.RFQ3AA8.AUTH_UPI_ONBOARDING.getVal());
    }

    @Override // Nk.RFQ3AA8
    public void yRR2N(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        String credsAllowedDLength;
        if (upiSinglePspBankAccount == null || TextUtils.isEmpty(upiSinglePspBankAccount.getIfsc()) || upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed() == null) {
            Toast.makeText(this, p363lp.GU39Hcg.upi_some_went_wrong, 1).show();
            finish();
            return;
        }
        Iterator<UpiCredsAllowed> it2 = upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed().iterator();
        while (true) {
            if (!it2.hasNext()) {
                credsAllowedDLength = "0";
                break;
            }
            UpiCredsAllowed next = it2.next();
            if (CJRPGTransactionRequestUtils.PAYER_UPI_MPIN.equals(next.getCredsAllowedSubtype())) {
                credsAllowedDLength = next.getCredsAllowedDLength();
                break;
            }
        }
        this.lw3QOa.setText(getString(p363lp.GU39Hcg.upi_bank_debit_card, upiSinglePspBankAccount.getBank()));
        this.fdmP9GD.setText(String.format(getString(p363lp.GU39Hcg.upi_bank_account_no), ZTkvew3.wZvYQ(upiSinglePspBankAccount.getDerivedAccRefId())));
        if (TextUtils.isEmpty(upiSinglePspBankAccount.getLogoUrl())) {
            ZTkvew3.pXVfQS(this.kEFka3, upiSinglePspBankAccount, getApplicationContext(), "TPAP_UPI", "/upi_onb_set_mpin");
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this).bJd1xA("TPAP_UPI", "/upi_onb_set_mpin").pIeOLUO0(upiSinglePspBankAccount.getLogoUrl());
            int i10 = p363lp.LNd998w.ic_mt_default_bank;
            c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(this.kEFka3);
        }
        this.xnFvJEz.setVisibility(0);
        this.bBHqyf.setVisibility(8);
        this.lxTJQA.setVisibility(8);
        String bank = !TextUtils.isEmpty(upiSinglePspBankAccount.getBank()) ? upiSinglePspBankAccount.getBank() : "";
        SpannableString spannableString = new SpannableString(getString(p363lp.GU39Hcg.know_more));
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        this.iAc5tE.setText(spannableString);
        if (xDFeab8G().booleanValue()) {
            this.zigsCJW.setText(getString(p363lp.GU39Hcg.you_are_one_set_away));
            this.dNE3s.setText(getString(p363lp.GU39Hcg.set_your_pin_first));
            this.iAc5tE.setVisibility(0);
            this.zYD7SXW6.setText(getString(p363lp.GU39Hcg.proceed_to_set_upi_pin));
            this.jjhZYMmG.setVisibility(8);
        } else {
            if (upiSinglePspBankAccount.getAccountType().equalsIgnoreCase(AXWzg4r.MY3jR.CREDIT.getType())) {
                this.zigsCJW.setText(getString(p363lp.GU39Hcg.upi_set_mpin_card_msg_credit, credsAllowedDLength));
                this.dNE3s.setText(getString(p363lp.GU39Hcg.upi_set_pin_security_message_credit, bank));
                this.lw3QOa.setText(upiSinglePspBankAccount.getBank());
                this.qLTwSRg.setText(getString(p363lp.GU39Hcg.upi_card_lat_6_digits_credit));
            } else {
                this.zigsCJW.setText(getString(p363lp.GU39Hcg.upi_set_mpin_card_msg_new, credsAllowedDLength));
                if (rNBr2J6() == AXWzg4r.RFQ3AA8.PAYTM_SIGNUP.getVal() || xDFeab8G().booleanValue()) {
                    this.zigsCJW.setText(getString(p363lp.GU39Hcg.upi_set_mpin_card_msg_new_1, credsAllowedDLength, upiSinglePspBankAccount.getBank()));
                }
                this.dNE3s.setText(getString(p363lp.GU39Hcg.upi_set_pin_security_message, bank, bank));
            }
            this.iAc5tE.setVisibility(8);
            this.zYD7SXW6.setText(getString(p363lp.GU39Hcg.proceed));
            this.jjhZYMmG.setVisibility(8);
        }
        this.i2VlO.setVisibility(0);
        v5dmPkk(upiSinglePspBankAccount);
    }

    @Override // Nk.RFQ3AA8
    public void zPJpxWz() {
        ProgressDialog progressDialog = this.ytgMq;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.ytgMq.dismiss();
        this.ytgMq = null;
    }

    public final void rVVCuD() {
        AfGFIA.eszJ2B0a.ivfTYNl(this, aOrlEQzSQza.NkK, "", "", dUMDR3() ? "/dc_entry_screen_for_reset_upi_mpin" : "/dc_entry_screen_for_set_upi_mpin");
    }

    @Override // Nk.RFQ3AA8
    public void mK94T(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        zPJpxWz();
        if (!TextUtils.isEmpty(str)) {
            t6vEnjR(false, str);
            if ("1006".equals(str)) {
                ZTkvew3.rrOpSI();
                tEbMphw(12, true);
                return;
            } else if (n1vNRFSd != null && n1vNRFSd.getAlertMessage() != null && !n1vNRFSd.getAlertMessage().isEmpty()) {
                Toast.makeText(this, n1vNRFSd.getAlertMessage(), 1).show();
                return;
            } else {
                Toast.makeText(this, p363lp.GU39Hcg.upi_mpin_failed_default_error_msg, 1).show();
                return;
            }
        }
        String str2 = n1vNRFSd.getmErrorCode();
        t6vEnjR(false, str2);
        if (!TextUtils.isEmpty(str2) && cGjUweLtXwkulA.orVbPs.equals(str2)) {
            IMpOqqn.rjljd6i(this, getResources().getString(p363lp.GU39Hcg.no_connection), getResources().getString(p363lp.GU39Hcg.no_internet));
        } else if (n1vNRFSd.getAlertMessage() != null && !n1vNRFSd.getAlertMessage().isEmpty()) {
            Toast.makeText(this, n1vNRFSd.getAlertMessage(), 1).show();
        } else {
            Toast.makeText(this, p363lp.GU39Hcg.upi_mpin_failed_default_error_msg, 1).show();
        }
    }

    @Override // Nk.RFQ3AA8
    public Context getContext() {
        return this;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements Zj.RFQ3AA8 {
        public final /* synthetic */ int eszJ2B0a;

        public JQAVH(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (z10) {
                int i10 = this.eszJ2B0a;
                if (i10 == 12) {
                    UpiPluginSetMPINDebitCardActivity.this.sRtu3PUY.uTIfLNK0();
                } else if (i10 == 200) {
                    UpiPluginSetMPINDebitCardActivity.this.sRtu3PUY.rJCQt16(false);
                }
            }
        }

        @Override // Zj.RFQ3AA8
        public void onError(String str) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements TextWatcher {
        public W7Cnq5() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            UpiPluginSetMPINDebitCardActivity.this.vskcqLTQ.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            if (TextUtils.isEmpty(string) || string.length() != 6) {
                return;
            }
            UpiPluginSetMPINDebitCardActivity.this.vo5p9AUA.requestFocus();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            UpiPluginSetMPINDebitCardActivity.this.pz7TsV.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            if (TextUtils.isEmpty(string) || string.length() != 2) {
                return;
            }
            UpiPluginSetMPINDebitCardActivity.this.gmzPK.requestFocus();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            UpiPluginSetMPINDebitCardActivity.this.vskcqLTQ.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
