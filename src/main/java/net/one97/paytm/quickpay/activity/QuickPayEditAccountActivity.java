package net.one97.paytm.quickpay.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.quick_pay.SupportingData;
import net.one97.paytm.common.entity.wallet.CJRBankDetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.wallet.activity.AJRConfirmIFSCActivity;
import p497q7.JmXmcSi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QuickPayEditAccountActivity extends QuickPaymentActivity implements View.OnClickListener {
    public boolean aunfN;
    public TextInputLayout bBHqyf;
    public ProgressBar c7YX1WU9;
    public TextInputLayout cOkM2;
    public TextInputLayout ca3iT;
    public RadioButton dNE3s;
    public ImageView fdmP9GD;
    public TextView gmzPK;
    public boolean gzG2nSGx;
    public RadioButton i2VlO;
    public boolean kEFka3;
    public AppCompatEditText lw3QOa;
    public AutoCompleteTextView lxTJQA;
    public boolean nhkrxQ;
    public RelativeLayout pz7TsV;
    public AppCompatEditText sRtu3PUY;
    public String unpHX;
    public SupportingData vo5p9AUA;
    public LinearLayout vskcqLTQ;
    public ImageView xINpNt2d;
    public TextInputLayout xnFvJEz;
    public AppCompatEditText ytgMq;
    public TextView zYD7SXW6;
    public RelativeLayout zigsCJW;
    public boolean qLTwSRg = true;
    public final int jac3rpKK = 201;
    public final String egwiL = QuickPayEditAccountActivity.class.getName();
    public String hPPIn = "You have entered an incorrect UPI ID";
    public TextView.OnEditorActionListener tEbMphw = new MY3jR();
    public RadioGroup.OnCheckedChangeListener vzUOf = new AAnYcst();
    public TextWatcher tsE7SX = new RFQ3AA8();
    public TextWatcher rNBr2J6 = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements RadioGroup.OnCheckedChangeListener {
        public AAnYcst() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            if (i10 == R.id.qp_paytm_rb) {
                QuickPayEditAccountActivity.this.v5dmPkk(true);
            } else {
                QuickPayEditAccountActivity.this.v5dmPkk(false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements p352le.MY3jR {
        public GU39Hcg() {
        }

        @Override // p352le.MY3jR
        public void mTWLV(NetworkCustomError networkCustomError) {
            QuickPayEditAccountActivity.this.qOG2riO(false);
            QuickPayEditAccountActivity.this.vuQglJb(false);
        }

        @Override // p352le.MY3jR
        public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
            QuickPayEditAccountActivity.this.qOG2riO(false);
            QuickPayEditAccountActivity.this.pJRO5((CJRBankDetails) iJRPaytmDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextView.OnEditorActionListener {
        public MY3jR() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            if (i10 != 6) {
                return true;
            }
            if (!QuickPayEditAccountActivity.this.kEFka3) {
                Lx1jI.mO2eijT(QuickPayEditAccountActivity.this);
                return true;
            }
            String string = QuickPayEditAccountActivity.this.lxTJQA.getText().toString();
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            QuickPayEditAccountActivity.this.d2pAT(string, false);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public N1vNRFSd(JmXmcSi jmXmcSi, String str, boolean z10) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = str;
            this.gmzPK = z10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.dismiss();
            QuickPayEditAccountActivity.this.lxTJQA.setText(this.vo5p9AUA);
            QuickPayEditAccountActivity.this.rpQQ1bZ(this.vo5p9AUA, SFMiYa.KEY_VALUE_SIGN_UP_STATE, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements p148ep.MY3jR.InterfaceC1351MY3jR {
        public final /* synthetic */ boolean eszJ2B0a;

        public W7Cnq5(boolean z10) {
            this.eszJ2B0a = z10;
        }

        @Override // p148ep.MY3jR.InterfaceC1351MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            QuickPayEditAccountActivity.this.removeProgressDialog();
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
                if (!aAnYcst.isSuccess() || !"0".equalsIgnoreCase(aAnYcst.getResponse())) {
                    QuickPayEditAccountActivity.this.ca3iT.setError(QuickPayEditAccountActivity.this.hPPIn);
                    return;
                }
                String str = (String) aAnYcst.getMobileAppData();
                if (str.toLowerCase().contains("success")) {
                    String strSubstring = str.substring(str.indexOf(SFMiYa.EQUAL_TO) + 1);
                    if (TextUtils.isEmpty(strSubstring)) {
                        QuickPayEditAccountActivity.this.ca3iT.setError(QuickPayEditAccountActivity.this.hPPIn);
                        return;
                    }
                    QuickPayEditAccountActivity.this.gzG2nSGx = true;
                    QuickPayEditAccountActivity.this.xINpNt2d.setVisibility(0);
                    QuickPayEditAccountActivity.this.gmzPK.setVisibility(8);
                    QuickPayEditAccountActivity.this.bBHqyf.setVisibility(0);
                    QuickPayEditAccountActivity.this.lw3QOa.setText(strSubstring);
                    if (this.eszJ2B0a) {
                        QuickPayEditAccountActivity.this.fUgw8K();
                    }
                }
            }
        }

        @Override // p148ep.MY3jR.InterfaceC1351MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            QuickPayEditAccountActivity.this.removeProgressDialog();
            QuickPayEditAccountActivity.this.ca3iT.setError(QuickPayEditAccountActivity.this.hPPIn);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;

        public XbU7b(JmXmcSi jmXmcSi, boolean z10) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = z10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.dismiss();
            QuickPayEditAccountActivity quickPayEditAccountActivity = QuickPayEditAccountActivity.this;
            quickPayEditAccountActivity.rpQQ1bZ(quickPayEditAccountActivity.lxTJQA.getText().toString(), SFMiYa.KEY_VALUE_SIGN_UP_STATE, this.vo5p9AUA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1ifR025(boolean z10) {
        if (z10) {
            this.zigsCJW.setVisibility(8);
            this.bBHqyf.setVisibility(8);
            this.gmzPK.setVisibility(0);
        } else {
            this.zigsCJW.setVisibility(0);
            this.bBHqyf.setVisibility(0);
            this.gmzPK.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d2pAT(String str, boolean z10) {
        if (!p497q7.LNd998w.dhljW(this)) {
            Lx1jI.iu8f9oI(this, getResources().getString(R.string.no_connection), getResources().getString(R.string.no_internet));
            return;
        }
        this.ca3iT.setError(null);
        Lx1jI.mO2eijT(this);
        if (jLPNJQ(str)) {
            if (!str.toLowerCase().contains(".com")) {
                rpQQ1bZ(str, SFMiYa.KEY_VALUE_SIGN_UP_STATE, z10);
                return;
            }
            String strEszJ2B0a = p395mq.MY3jR.eszJ2B0a(str);
            JmXmcSi jmXmcSi = new JmXmcSi(this);
            jmXmcSi.zDWsfFRp(String.format(getString(R.string.did_you_mean_to_enter_quick), strEszJ2B0a));
            jmXmcSi.eLbhX59K(-1, SDKConstants.GA_YES, new N1vNRFSd(jmXmcSi, strEszJ2B0a, z10));
            jmXmcSi.eLbhX59K(-2, SDKConstants.GA_NO, new XbU7b(jmXmcSi, z10));
            jmXmcSi.show();
        }
    }

    private void e6J7pX() {
        SupportingData supportingData = this.vo5p9AUA;
        if (supportingData != null) {
            String beneficiaryMobileNumber = supportingData.getBeneficiaryMobileNumber();
            if (!TextUtils.isEmpty(beneficiaryMobileNumber)) {
                v5dmPkk(true);
                this.i2VlO.setChecked(true);
                this.dNE3s.setChecked(false);
                if (Lx1jI.nuVNgEgU(beneficiaryMobileNumber)) {
                    this.ytgMq.setText(beneficiaryMobileNumber);
                }
            }
            String beneficiaryUpiAddress = this.vo5p9AUA.getBeneficiaryUpiAddress();
            if (!TextUtils.isEmpty(beneficiaryUpiAddress)) {
                v5dmPkk(false);
                this.gzG2nSGx = true;
                String beneficiaryName = this.vo5p9AUA.getBeneficiaryName();
                this.lxTJQA.setText(beneficiaryUpiAddress);
                if (!TextUtils.isEmpty(beneficiaryName)) {
                    this.lw3QOa.setText(beneficiaryName);
                }
                this.zigsCJW.setVisibility(8);
            }
            String beneficiaryAccountNumber = this.vo5p9AUA.getBeneficiaryAccountNumber();
            if (TextUtils.isEmpty(beneficiaryAccountNumber)) {
                return;
            }
            v5dmPkk(false);
            vuQglJb(true);
            this.aunfN = true;
            String beneficiaryIfscCode = this.vo5p9AUA.getBeneficiaryIfscCode();
            String beneficiaryName2 = this.vo5p9AUA.getBeneficiaryName();
            this.lxTJQA.setText(beneficiaryAccountNumber);
            if (!TextUtils.isEmpty(beneficiaryIfscCode)) {
                this.sRtu3PUY.setText(beneficiaryIfscCode);
            }
            if (TextUtils.isEmpty(beneficiaryName2)) {
                return;
            }
            this.lw3QOa.setText(beneficiaryName2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fUgw8K() {
        Intent intent = new Intent();
        if (this.nhkrxQ) {
            String string = this.ytgMq.getText().toString();
            if (!Lx1jI.xh7Miikf(string, this, false)) {
                this.cOkM2.setError(getString(R.string.enter_valid_mobile_number));
                this.ytgMq.requestFocus();
                return;
            }
            this.vo5p9AUA.setBeneficiaryMobileNumber(string);
            this.vo5p9AUA.setBeneficiaryAccountNumber(null);
            this.vo5p9AUA.setBeneficiaryIfscCode(null);
            this.vo5p9AUA.setBeneficiaryName(null);
            this.vo5p9AUA.setBeneficiaryUpiAddress(null);
            this.vo5p9AUA.setBeneficiaryBankName(null);
            intent.putExtra("support_entity", this.vo5p9AUA);
            setResult(-1, intent);
            finish();
            return;
        }
        if (this.kEFka3) {
            if (!this.gzG2nSGx) {
                String string2 = this.lxTJQA.getText().toString();
                if (!TextUtils.isEmpty(string2)) {
                    d2pAT(string2, true);
                    return;
                } else {
                    this.ca3iT.setError("Please verify UPI ID");
                    this.lxTJQA.requestFocus();
                    return;
                }
            }
            String string3 = this.lw3QOa.getText().toString();
            if (TextUtils.isEmpty(string3)) {
                this.bBHqyf.setError(getString(R.string.wallet_account_name_error));
                this.lw3QOa.requestFocus();
                return;
            }
            this.vo5p9AUA.setBeneficiaryUpiAddress(this.lxTJQA.getText().toString());
            this.vo5p9AUA.setBeneficiaryName(string3);
            this.vo5p9AUA.setBeneficiaryMobileNumber(null);
            this.vo5p9AUA.setBeneficiaryAccountNumber(null);
            this.vo5p9AUA.setBeneficiaryIfscCode(null);
            this.vo5p9AUA.setBeneficiaryBankName(null);
            intent.putExtra("support_entity", this.vo5p9AUA);
            setResult(-1, intent);
            finish();
            return;
        }
        String string4 = this.lxTJQA.getText().toString();
        String string5 = this.sRtu3PUY.getText().toString();
        String string6 = this.lw3QOa.getText().toString();
        if (!p601tl.LNd998w.ivfTYNl(string4)) {
            this.ca3iT.setError(getString(R.string.wallet_account_number_error));
            this.lxTJQA.requestFocus();
            return;
        }
        if (!this.aunfN) {
            this.xnFvJEz.setError(getString(R.string.wallet_ifsc_code_error));
            this.sRtu3PUY.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(string6)) {
            this.bBHqyf.setError(getString(R.string.wallet_account_name_error));
            this.lw3QOa.requestFocus();
            return;
        }
        this.vo5p9AUA.setBeneficiaryAccountNumber(string4);
        this.vo5p9AUA.setBeneficiaryIfscCode(string5);
        this.vo5p9AUA.setBeneficiaryName(string6);
        this.vo5p9AUA.setBeneficiaryBankName(this.unpHX);
        this.vo5p9AUA.setBeneficiaryMobileNumber(null);
        this.vo5p9AUA.setBeneficiaryUpiAddress(null);
        intent.putExtra("support_entity", this.vo5p9AUA);
        setResult(-1, intent);
        finish();
    }

    private void fuOP47Cb() {
        this.ca3iT = (TextInputLayout) findViewById(R.id.qp_account_vpa_til);
        this.bBHqyf = (TextInputLayout) findViewById(R.id.qp_account_name_til);
        this.lxTJQA = (AutoCompleteTextView) findViewById(R.id.qp_account_number_et);
        this.fdmP9GD = (ImageView) findViewById(R.id.qp_ifsc_verified_iv);
        this.vskcqLTQ = (LinearLayout) findViewById(R.id.qp_bank_ll);
        this.pz7TsV = (RelativeLayout) findViewById(R.id.qp_wallet_ll);
        this.dNE3s = (RadioButton) findViewById(R.id.qp_account_rb);
        this.i2VlO = (RadioButton) findViewById(R.id.qp_paytm_rb);
        this.zigsCJW = (RelativeLayout) findViewById(R.id.qp_ifsc_layout);
        this.gmzPK = (TextView) findViewById(R.id.qp_verify_vpa_tv);
        this.zYD7SXW6 = (TextView) findViewById(R.id.qp_ifsc_state_tv);
        AppCompatEditText appCompatEditText = (AppCompatEditText) findViewById(R.id.qp_ifsc_et);
        this.sRtu3PUY = appCompatEditText;
        appCompatEditText.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(11)});
        this.xnFvJEz = (TextInputLayout) findViewById(R.id.qp_ifsc_til);
        this.cOkM2 = (TextInputLayout) findViewById(R.id.qp_mobile_number_til);
        this.ytgMq = (AppCompatEditText) findViewById(R.id.qp_mobile_number_et);
        this.lw3QOa = (AppCompatEditText) findViewById(R.id.qp_account_name_et);
        this.xINpNt2d = (ImageView) findViewById(R.id.qp_vpa_verified_iv);
        this.c7YX1WU9 = (ProgressBar) findViewById(R.id.qp_ifsc_progress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j22Ow9vN() {
        this.cOkM2.setError(null);
        this.bBHqyf.setError(null);
        this.xnFvJEz.setError(null);
        this.ca3iT.setError(null);
    }

    private boolean jLPNJQ(String str) {
        if (TextUtils.isEmpty(str)) {
            this.ca3iT.setError(getString(R.string.upi_empty_vpa_error));
            return false;
        }
        if (str.length() > 255) {
            this.ca3iT.setError(getString(R.string.upi_vpa_length_breach));
            return false;
        }
        if (str.matches("[a-zA-Z0-9.-]+@[a-zA-Z0-9.-]+")) {
            return true;
        }
        this.ca3iT.setError(getString(R.string.upi_invalid_upi));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pJRO5(CJRBankDetails cJRBankDetails) {
        if (cJRBankDetails.getStatusCode() == null || !cJRBankDetails.getStatusCode().equalsIgnoreCase("SUCCESS") || cJRBankDetails.getResponse() == null) {
            vuQglJb(false);
        } else {
            vuQglJb(true);
            this.unpHX = cJRBankDetails.getResponse().getBankName();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qOG2riO(boolean z10) {
        if (!z10) {
            this.c7YX1WU9.setVisibility(8);
            this.zYD7SXW6.setVisibility(0);
        } else {
            this.c7YX1WU9.setVisibility(0);
            this.zYD7SXW6.setVisibility(8);
            this.fdmP9GD.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rpQQ1bZ(String str, String str2, boolean z10) {
        showProgressDialog(this, getResources().getString(R.string.verifying));
        p148ep.AAnYcst aAnYcstZDWsfFRp = Rn.MY3jR.zDWsfFRp(this);
        W7Cnq5 w7Cnq5 = new W7Cnq5(z10);
        String str3 = this.egwiL;
        aAnYcstZDWsfFRp.aXYSYCVY(w7Cnq5, str3, str, str2, str3);
    }

    private void t6vEnjR() {
        this.xnFvJEz.setError(null);
        Lx1jI.mO2eijT(this);
        if (this.zYD7SXW6.getText().toString().equalsIgnoreCase(getResources().getString(R.string.verify))) {
            if (p497q7.LNd998w.dhljW(this)) {
                x1WJE9FH(this.sRtu3PUY.getText().toString());
                return;
            } else {
                Lx1jI.iu8f9oI(this, getResources().getString(R.string.no_connection), getResources().getString(R.string.no_internet));
                return;
            }
        }
        if (this.zYD7SXW6.getText().toString().equalsIgnoreCase(getResources().getString(R.string.find_ifsc))) {
            Intent intent = new Intent(this, (Class<?>) AJRConfirmIFSCActivity.class);
            intent.putExtra(SFMiYa.SHOW_IFSC_NEW_DESIGN, true);
            startActivityForResult(intent, 201);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vuQglJb(boolean z10) {
        if (z10) {
            this.zYD7SXW6.setText(R.string.verified);
            this.fdmP9GD.setVisibility(0);
            this.aunfN = true;
        } else {
            this.zYD7SXW6.setText(R.string.find_ifsc);
            this.fdmP9GD.setVisibility(8);
            this.aunfN = false;
            this.xnFvJEz.setError(getString(R.string.enter_valid_ifsc));
        }
    }

    private void wF4dOnYr() {
        findViewById(R.id.qpea_back_iv).setOnClickListener(this);
        findViewById(R.id.qpe_save_tv).setOnClickListener(this);
        findViewById(R.id.qp_verify_vpa_tv).setOnClickListener(this);
        findViewById(R.id.qp_ifsc_state_tv).setOnClickListener(this);
        ((RadioGroup) findViewById(R.id.qp_select_rg)).setOnCheckedChangeListener(this.vzUOf);
        this.sRtu3PUY.addTextChangedListener(this.rNBr2J6);
        this.lxTJQA.addTextChangedListener(this.tsE7SX);
        this.lxTJQA.setOnEditorActionListener(this.tEbMphw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x1WJE9FH(String str) {
        if (TextUtils.isEmpty(str) || !p497q7.LNd998w.dhljW(this)) {
            return;
        }
        qOG2riO(true);
        p601tl.LNd998w.eLbhX59K(this, str, new GU39Hcg());
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 201) {
            if (intent == null || TextUtils.isEmpty(intent.getStringExtra("intent_extra_ifsc_code"))) {
                vuQglJb(false);
                return;
            }
            this.sRtu3PUY.setText(intent.getStringExtra("intent_extra_ifsc_code"));
            this.unpHX = intent.getStringExtra("intent_extra_bank_name");
            vuQglJb(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.qpea_back_iv) {
            onBackPressed();
            return;
        }
        if (id2 == R.id.qpe_save_tv) {
            fUgw8K();
            return;
        }
        if (id2 != R.id.qp_verify_vpa_tv) {
            if (id2 == R.id.qp_ifsc_state_tv) {
                t6vEnjR();
            }
        } else {
            String string = this.lxTJQA.getText().toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            d2pAT(string, false);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_quick_pay_edit_account);
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
        setStatusBarColor(getResources().getColor(R.color.white));
        Intent intent = getIntent();
        if (intent != null) {
            this.vo5p9AUA = (SupportingData) intent.getSerializableExtra("support_entity");
        }
        fuOP47Cb();
        e6J7pX();
        wF4dOnYr();
    }

    public final void v5dmPkk(boolean z10) {
        if (z10) {
            this.nhkrxQ = true;
            this.qLTwSRg = false;
            this.ytgMq.requestFocus();
            this.i2VlO.setTypeface(Typeface.DEFAULT_BOLD);
            this.dNE3s.setTypeface(Typeface.DEFAULT);
            this.vskcqLTQ.setVisibility(8);
            this.pz7TsV.setVisibility(0);
            return;
        }
        this.nhkrxQ = false;
        this.qLTwSRg = true;
        this.lxTJQA.requestFocus();
        this.i2VlO.setTypeface(Typeface.DEFAULT);
        this.dNE3s.setTypeface(Typeface.DEFAULT_BOLD);
        this.pz7TsV.setVisibility(8);
        this.vskcqLTQ.setVisibility(0);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QuickPayEditAccountActivity.this.j22Ow9vN();
            if (QuickPayEditAccountActivity.this.gzG2nSGx) {
                QuickPayEditAccountActivity.this.gzG2nSGx = false;
                QuickPayEditAccountActivity.this.xINpNt2d.setVisibility(8);
            }
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            if (Lx1jI.yxejkub(charSequence.toString())) {
                QuickPayEditAccountActivity.this.kEFka3 = true;
                QuickPayEditAccountActivity.this.b1ifR025(true);
            } else {
                QuickPayEditAccountActivity.this.kEFka3 = false;
                QuickPayEditAccountActivity.this.b1ifR025(false);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            QuickPayEditAccountActivity.this.fdmP9GD.setVisibility(8);
            if (QuickPayEditAccountActivity.this.aunfN) {
                QuickPayEditAccountActivity.this.aunfN = false;
            }
            if (TextUtils.isEmpty(string)) {
                QuickPayEditAccountActivity.this.zYD7SXW6.setText(R.string.find_ifsc);
            } else if (TextUtils.isEmpty(string) || string.length() != 11) {
                QuickPayEditAccountActivity.this.zYD7SXW6.setText(QuickPayEditAccountActivity.this.getString(R.string.verify));
            } else {
                QuickPayEditAccountActivity.this.x1WJE9FH(string);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QuickPayEditAccountActivity.this.j22Ow9vN();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
