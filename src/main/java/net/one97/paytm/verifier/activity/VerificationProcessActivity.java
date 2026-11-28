package net.one97.paytm.verifier.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.verifier.CJRVerifierDoVerify;
import net.one97.paytm.common.entity.verifier.CJRVerifierDoView;
import net.one97.paytm.common.entity.verifier.CJRVerifierRenderData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.B7egvu;
import net.one97.paytm.utils.PI2oT3rO;
import p497q7.Lx1jI;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class VerificationProcessActivity extends PaytmActivity implements View.OnClickListener, PaytmCommonApiListener {
    public static String rNBr2J6 = "Verifier";
    public TextView bBHqyf;
    public B7egvu c7YX1WU9;
    public String cOkM2;
    public TextView ca3iT;
    public TextView dNE3s;
    public TextView fdmP9GD;
    public LinearLayout gmzPK;
    public String hPPIn;
    public TextView i2VlO;
    public EditText jac3rpKK;
    public ProgressBar kEFka3;
    public ScrollView lxTJQA;
    public TextView pz7TsV;
    public p426nq.MY3jR unpHX;
    public ImageView vo5p9AUA;
    public TextView vskcqLTQ;
    public AppCompatEditText xINpNt2d;
    public String xnFvJEz;
    public CJRVerifierDoView ytgMq;
    public TextInputLayout zYD7SXW6;
    public TextView zigsCJW;
    public final String njNibPNp = "VerificationProcessActivity";
    public boolean sRtu3PUY = true;
    public int lw3QOa = 6;
    public CJRVerifierRenderData qLTwSRg = null;
    public String nhkrxQ = "";
    public String gzG2nSGx = "";
    public String aunfN = "";
    public boolean egwiL = false;
    public View.OnKeyListener tEbMphw = new MY3jR();
    public TextWatcher vzUOf = new AAnYcst();
    public CountDownTimer tsE7SX = new RFQ3AA8(60000, 1000);

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnKeyListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            if (i10 != 67) {
                return false;
            }
            VerificationProcessActivity verificationProcessActivity = VerificationProcessActivity.this;
            verificationProcessActivity.egwiL = !verificationProcessActivity.egwiL;
            if (VerificationProcessActivity.this.sRtu3PUY) {
                for (int i11 = 0; i11 < VerificationProcessActivity.this.lw3QOa; i11++) {
                    if (view == VerificationProcessActivity.this.gmzPK.getChildAt(i11)) {
                        if (i11 == 0) {
                            VerificationProcessActivity verificationProcessActivity2 = VerificationProcessActivity.this;
                            return verificationProcessActivity2.tEbMphw((EditText) verificationProcessActivity2.gmzPK.getChildAt(i11), null, VerificationProcessActivity.this.egwiL);
                        }
                        VerificationProcessActivity verificationProcessActivity3 = VerificationProcessActivity.this;
                        return verificationProcessActivity3.tEbMphw((EditText) verificationProcessActivity3.gmzPK.getChildAt(i11), (EditText) VerificationProcessActivity.this.gmzPK.getChildAt(i11 - 1), VerificationProcessActivity.this.egwiL);
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends CountDownTimer {
        public RFQ3AA8(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            try {
                VerificationProcessActivity.this.zigsCJW.setText(VerificationProcessActivity.this.aunfN);
                VerificationProcessActivity.this.zigsCJW.setTextColor(Color.parseColor("#00b9f5"));
                VerificationProcessActivity.this.zigsCJW.setClickable(true);
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            try {
                VerificationProcessActivity.this.zigsCJW.setText(VerificationProcessActivity.this.aunfN + " (00:" + String.format("%02d", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j10))) + ")");
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    private void gWHlGdCk() {
        this.vo5p9AUA = (ImageView) findViewById(R.id.iv_back_button);
        this.zYD7SXW6 = (TextInputLayout) findViewById(R.id.layout_password_edittext);
        this.xINpNt2d = (AppCompatEditText) findViewById(R.id.password_edittext);
        this.gmzPK = (LinearLayout) findViewById(R.id.linear_lyt_passcode_edt);
        this.kEFka3 = (ProgressBar) findViewById(R.id.pb_progress);
        this.fdmP9GD = (TextView) findViewById(R.id.form_title);
        this.vskcqLTQ = (TextView) findViewById(R.id.form_sub_title);
        this.dNE3s = (TextView) findViewById(R.id.passcode_error_lyt);
        this.pz7TsV = (TextView) findViewById(R.id.form_sub_title_dynamic);
        this.zigsCJW = (TextView) findViewById(R.id.resend_otp);
        this.i2VlO = (TextView) findViewById(R.id.form_tip_up);
        this.ca3iT = (TextView) findViewById(R.id.confirm_button);
        this.bBHqyf = (TextView) findViewById(R.id.form_bottom_text);
        this.lxTJQA = (ScrollView) findViewById(R.id.verification_scrollbar);
        this.xINpNt2d.addTextChangedListener(this.vzUOf);
        B7egvu b7egvu = new B7egvu(this);
        this.c7YX1WU9 = b7egvu;
        b7egvu.setCancelable(false);
        this.c7YX1WU9.setCanceledOnTouchOutside(false);
        this.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Kp.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onClick(view);
            }
        });
        this.zigsCJW.setOnClickListener(new View.OnClickListener() { // from class: Kp.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onClick(view);
            }
        });
        this.ca3iT.setOnClickListener(new View.OnClickListener() { // from class: Kp.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onClick(view);
            }
        });
        this.bBHqyf.setOnClickListener(new View.OnClickListener() { // from class: Kp.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onClick(view);
            }
        });
    }

    private void rNBr2J6() {
        B7egvu b7egvu = this.c7YX1WU9;
        if (b7egvu == null || !b7egvu.isShowing()) {
            return;
        }
        this.c7YX1WU9.dismiss();
    }

    private void unpHX() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("verifier_verifyID")) {
            this.xnFvJEz = intent.getStringExtra("verifier_verifyID");
            this.cOkM2 = intent.getStringExtra("verifier_method");
            qfNLGfG("", "");
            rVVCuD(true);
            Lp.AAnYcst.eLbhX59K(this, this, this.xnFvJEz, this.cOkM2);
            return;
        }
        if (intent == null || !intent.hasExtra("view_response")) {
            return;
        }
        CJRVerifierDoView cJRVerifierDoView = (CJRVerifierDoView) intent.getSerializableExtra("view_response");
        this.ytgMq = cJRVerifierDoView;
        if (cJRVerifierDoView != null) {
            this.xnFvJEz = cJRVerifierDoView.getResponse().getBody().getVerifyId();
            if (!TextUtils.isEmpty(this.ytgMq.getResponse().getBody().getMethod())) {
                this.cOkM2 = this.ytgMq.getResponse().getBody().getMethod();
            }
            if (this.ytgMq.getResponse().getBody().getRenderData() != null) {
                CJRVerifierRenderData renderData = this.ytgMq.getResponse().getBody().getRenderData();
                this.qLTwSRg = renderData;
                if (renderData.getEncryption().equalsIgnoreCase("true")) {
                    qfNLGfG(this.ytgMq.getResponse().getBody().getRenderData().getAccountEncryptPubkey(), this.ytgMq.getResponse().getBody().getRenderData().getAccountEncryptSalt());
                }
            }
            dUMDR3(this.cOkM2);
            iKLSkMU1(this.qLTwSRg, "");
        }
    }

    private void utI2b6() {
        B7egvu b7egvu = this.c7YX1WU9;
        if (b7egvu == null || b7egvu.isShowing()) {
            return;
        }
        this.c7YX1WU9.show();
    }

    public final String c7YX1WU9() {
        String string;
        if (this.sRtu3PUY) {
            string = jac3rpKK();
        } else {
            string = TextUtils.isEmpty(this.xINpNt2d.getText().toString()) ? "" : this.xINpNt2d.getText().toString();
        }
        return ytgMq() ? Lp.RFQ3AA8.aXYSYCVY(string, this.gzG2nSGx, this.nhkrxQ) : string;
    }

    public final void dUMDR3(String str) {
        LinearLayout linearLayout = this.gmzPK;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        if (str.equalsIgnoreCase("MENU")) {
            Intent intent = new Intent(this, (Class<?>) VerificationSelectionActivity.class);
            intent.putExtra("menu_response", this.ytgMq);
            intent.putExtra("verifier_last_method", this.hPPIn);
            startActivityForResult(intent, 2021);
            return;
        }
        CJRVerifierRenderData cJRVerifierRenderData = this.qLTwSRg;
        if (cJRVerifierRenderData == null || !"numeric".equalsIgnoreCase(cJRVerifierRenderData.getInputType())) {
            this.sRtu3PUY = false;
            this.gmzPK.setVisibility(8);
            this.zYD7SXW6.setVisibility(0);
            xDFeab8G(this.xINpNt2d);
            return;
        }
        this.sRtu3PUY = true;
        this.gmzPK.setVisibility(0);
        this.zYD7SXW6.setVisibility(8);
        sRtu3PUY();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        rVVCuD(false);
    }

    public final void iKLSkMU1(CJRVerifierRenderData cJRVerifierRenderData, String str) {
        if (cJRVerifierRenderData != null) {
            nhkrxQ();
            String head_title = cJRVerifierRenderData.getHead_title();
            String form_title = cJRVerifierRenderData.getForm_title();
            String mobile_no = cJRVerifierRenderData.getMobile_no();
            this.aunfN = cJRVerifierRenderData.getForm_input_tip_low();
            String form_button = cJRVerifierRenderData.getForm_button();
            String foot_tip = cJRVerifierRenderData.getFoot_tip();
            String form_input_tip_up = cJRVerifierRenderData.getForm_input_tip_up();
            if (!TextUtils.isEmpty(head_title)) {
                this.fdmP9GD.setText(head_title);
            }
            if (!TextUtils.isEmpty(form_title)) {
                this.vskcqLTQ.setText(form_title);
            }
            if (!TextUtils.isEmpty(mobile_no)) {
                this.pz7TsV.setText(mobile_no);
            }
            if (!TextUtils.isEmpty(form_button)) {
                this.ca3iT.setText(form_button);
            }
            if (cJRVerifierRenderData.getHAS_OTHERS() == null || !cJRVerifierRenderData.getHAS_OTHERS().equalsIgnoreCase("true") || TextUtils.isEmpty(foot_tip)) {
                this.bBHqyf.setVisibility(8);
            } else {
                this.bBHqyf.setText(foot_tip);
                this.bBHqyf.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.aunfN)) {
                this.zigsCJW.setVisibility(8);
            } else {
                this.zigsCJW.setText(this.aunfN);
                this.zigsCJW.setVisibility(0);
                pLwVUFgf();
            }
            if (TextUtils.isEmpty(form_input_tip_up)) {
                this.i2VlO.setText("");
                this.i2VlO.setVisibility(8);
            } else {
                this.i2VlO.setText(form_input_tip_up);
                this.i2VlO.setVisibility(0);
            }
            if (TextUtils.isEmpty(str)) {
                this.dNE3s.setVisibility(8);
            } else {
                this.dNE3s.setText(str);
                this.dNE3s.setVisibility(0);
            }
            rIHX3();
        }
    }

    public final String jac3rpKK() {
        String str = "";
        for (int i10 = 0; i10 < this.lw3QOa; i10++) {
            str = str + ((EditText) this.gmzPK.findViewById(i10)).getText().toString();
        }
        return str;
    }

    public final void jjhZYMmG() {
        try {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.iqeJCB(-7);
            n1vNRFSd.tV9jQB5(rNBr2J6);
            n1vNRFSd.ksKCnVS(rNBr2J6);
            n1vNRFSd.qTUhfZ(VerificationProcessActivity.class.getName());
            PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, this);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void lMYBjm1Z(CJRVerifierDoVerify.CJRVerifierDoVerifyResponse cJRVerifierDoVerifyResponse) {
        qfNLGfG("", "");
        if (cJRVerifierDoVerifyResponse.getBody().getRenderData() != null) {
            CJRVerifierRenderData renderData = cJRVerifierDoVerifyResponse.getBody().getRenderData();
            this.qLTwSRg = renderData;
            if (renderData.getEncryption() == null || !this.qLTwSRg.getEncryption().equalsIgnoreCase("true")) {
                return;
            }
            qfNLGfG(cJRVerifierDoVerifyResponse.getBody().getRenderData().getAccountEncryptPubkey(), cJRVerifierDoVerifyResponse.getBody().getRenderData().getAccountEncryptSalt());
        }
    }

    public final void nhkrxQ() {
        if (!this.sRtu3PUY) {
            this.xINpNt2d.getText().clear();
            return;
        }
        for (int i10 = 0; i10 < this.lw3QOa; i10++) {
            ((EditText) this.gmzPK.findViewById(i10)).getText().clear();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 2021 && i11 == -1) {
            if (intent != null && intent.hasExtra("verifier_callback_url")) {
                qLTwSRg(intent.getStringExtra("verifier_callback_url"));
                return;
            }
            if (intent == null || !intent.hasExtra("verifier_verifyID")) {
                return;
            }
            this.xnFvJEz = intent.getStringExtra("verifier_verifyID");
            this.cOkM2 = intent.getStringExtra("verifier_method");
            qfNLGfG("", "");
            utI2b6();
            Lp.AAnYcst.eLbhX59K(this, this, this.xnFvJEz, this.cOkM2);
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        rVVCuD(false);
        if (iJRPaytmDataModel != null) {
            if (iJRPaytmDataModel instanceof CJRVerifierDoView) {
                tsE7SX((CJRVerifierDoView) iJRPaytmDataModel);
            } else if (iJRPaytmDataModel instanceof CJRVerifierDoVerify) {
                vzUOf((CJRVerifierDoVerify) iJRPaytmDataModel);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.confirm_button /* 2131363610 */:
                String strC7YX1WU9 = c7YX1WU9();
                if (!TextUtils.isEmpty(strC7YX1WU9)) {
                    utI2b6();
                    Lp.AAnYcst.aXYSYCVY(this, this, this.xnFvJEz, this.cOkM2, strC7YX1WU9);
                }
                break;
            case R.id.form_bottom_text /* 2131364883 */:
                qfNLGfG("", "");
                utI2b6();
                this.hPPIn = this.cOkM2;
                Lp.AAnYcst.eLbhX59K(this, this, this.xnFvJEz, "MENU");
                break;
            case R.id.iv_back_button /* 2131366121 */:
                onBackPressed();
                break;
            case R.id.resend_otp /* 2131369181 */:
                pLwVUFgf();
                qfNLGfG("", "");
                utI2b6();
                Lp.AAnYcst.eLbhX59K(this, this, this.xnFvJEz, this.cOkM2);
                break;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_verification_process);
        getWindow().setFlags(8192, 8192);
        gWHlGdCk();
        unpHX();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        Ee.AAnYcst.eszJ2B0a.zPJpxWz(true);
    }

    public final void pJRO5(CJRVerifierDoView.CJRVerifierDoViewResponse cJRVerifierDoViewResponse) {
        if (cJRVerifierDoViewResponse.getBody().getRenderData() != null) {
            CJRVerifierRenderData renderData = cJRVerifierDoViewResponse.getBody().getRenderData();
            this.qLTwSRg = renderData;
            if (renderData.getEncryption() == null || !this.qLTwSRg.getEncryption().equalsIgnoreCase("true")) {
                return;
            }
            qfNLGfG(cJRVerifierDoViewResponse.getBody().getRenderData().getAccountEncryptPubkey(), cJRVerifierDoViewResponse.getBody().getRenderData().getAccountEncryptSalt());
        }
    }

    public final void pLwVUFgf() {
        try {
            this.zigsCJW.setClickable(false);
            this.zigsCJW.setTextColor(Color.parseColor("#999999"));
            CountDownTimer countDownTimer = this.tsE7SX;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.tsE7SX.start();
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void qLTwSRg(String str) {
        Intent intent = new Intent();
        intent.putExtra("verifier_callback_url", str);
        setResult(-1, intent);
        finish();
    }

    public final void qfNLGfG(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.nhkrxQ = "";
        } else {
            this.nhkrxQ = str;
        }
        if (TextUtils.isEmpty(str2)) {
            this.gzG2nSGx = "";
        } else {
            this.gzG2nSGx = str2;
        }
    }

    public void rIHX3() {
        EditText editText;
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (!this.sRtu3PUY || (editText = this.jac3rpKK) == null) {
                this.xINpNt2d.requestFocus();
                inputMethodManager.showSoftInput(this.xINpNt2d, 2);
            } else {
                editText.requestFocus();
                inputMethodManager.showSoftInput(this.jac3rpKK, 2);
            }
        } catch (Exception unused) {
        }
    }

    public void rVVCuD(boolean z10) {
        try {
            if (this.unpHX == null) {
                this.unpHX = new p426nq.MY3jR(this);
            }
            if (z10) {
                this.lxTJQA.setVisibility(8);
                this.unpHX.aXYSYCVY();
            } else {
                this.lxTJQA.setVisibility(0);
                this.unpHX.eszJ2B0a();
                rNBr2J6();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void sRtu3PUY() {
        int iEszJ2B0a = Lp.RFQ3AA8.eszJ2B0a(40, this);
        int iEszJ2B0a2 = Lp.RFQ3AA8.eszJ2B0a(5, this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iEszJ2B0a, iEszJ2B0a, 1.0f);
        layoutParams.setMargins(iEszJ2B0a2, iEszJ2B0a2, iEszJ2B0a2, iEszJ2B0a2);
        for (int i10 = 0; i10 < this.lw3QOa; i10++) {
            EditText editText = new EditText(this);
            editText.setGravity(17);
            editText.setLayoutParams(layoutParams);
            editText.setId(i10);
            xDFeab8G(editText);
            editText.setTextSize(16.0f);
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
            editText.setBackground(GU39Hcg.ivfTYNl(getResources(), R.drawable.square_passcode_selector, null));
            this.gmzPK.addView(editText);
            editText.addTextChangedListener(this.vzUOf);
            editText.setOnKeyListener(this.tEbMphw);
            if (i10 == 0) {
                this.jac3rpKK = editText;
            }
        }
    }

    public final boolean tEbMphw(EditText editText, EditText editText2, boolean z10) {
        if (z10) {
            if (!editText.getText().toString().equals("")) {
                if (editText.getSelectionStart() != 0 || editText.getSelectionEnd() != 0) {
                    return false;
                }
                editText.setText("");
                return true;
            }
            if (editText2 != null) {
                editText2.setText("");
                editText2.setEnabled(true);
                editText2.requestFocus();
            }
        }
        return true;
    }

    public final void tsE7SX(CJRVerifierDoView cJRVerifierDoView) {
        CJRVerifierDoView.CJRVerifierDoViewResponse response = cJRVerifierDoView.getResponse();
        this.xnFvJEz = response.getBody().getVerifyId();
        if (response.getBody().getMethod() != null) {
            this.cOkM2 = response.getBody().getMethod();
        }
        String isFinish = response.getBody().getIsFinish() != null ? response.getBody().getIsFinish() : "";
        String resultCode = response.getBody().getResultInfo().getResultCode();
        if (!TextUtils.isEmpty(resultCode) && resultCode.equalsIgnoreCase("SYSTEM_ERROR")) {
            qLTwSRg("");
        }
        if ((!TextUtils.isEmpty(isFinish) && isFinish.equalsIgnoreCase("true")) || (!TextUtils.isEmpty(this.cOkM2) && this.cOkM2.equalsIgnoreCase("EXIT"))) {
            qLTwSRg(response.getBody().getRenderData().getCallbackUrl());
            return;
        }
        pJRO5(response);
        String str = this.cOkM2;
        str.getClass();
        if (str.equals("VERIFIER_CASE_CANCEL")) {
            Intent intent = new Intent(this, (Class<?>) VerificationSelectionActivity.class);
            intent.putExtra("menu_response", cJRVerifierDoView);
            intent.putExtra("verifier_last_method", this.hPPIn);
            startActivityForResult(intent, 2021);
            return;
        }
        if (str.equals("MENU")) {
            Intent intent2 = new Intent(this, (Class<?>) VerificationSelectionActivity.class);
            intent2.putExtra("menu_response", cJRVerifierDoView);
            intent2.putExtra("verifier_last_method", this.hPPIn);
            startActivityForResult(intent2, 2021);
            return;
        }
        CJRVerifierRenderData cJRVerifierRenderData = this.qLTwSRg;
        if (cJRVerifierRenderData != null && cJRVerifierRenderData.getInputCharCount() != null) {
            this.lw3QOa = Integer.parseInt(this.qLTwSRg.getInputCharCount());
        }
        dUMDR3(this.cOkM2);
        iKLSkMU1(this.qLTwSRg, "");
    }

    public final void vzUOf(CJRVerifierDoVerify cJRVerifierDoVerify) {
        CJRVerifierDoVerify.CJRVerifierDoVerifyResponse response = cJRVerifierDoVerify.getResponse();
        this.xnFvJEz = response.getBody().getVerifyId();
        if (response.getBody().getResultInfo().getResultMsg().equalsIgnoreCase("SUCCESS")) {
            if (response.getBody().getNextMethod() != null) {
                this.cOkM2 = response.getBody().getNextMethod();
            }
            if (response.getBody().getIsFinish() != null && response.getBody().getIsFinish().equalsIgnoreCase("true") && response.getBody().getResultInfo().getResultCode().equalsIgnoreCase("SUCCESS")) {
                if (response.getBody().getRenderData() == null || response.getBody().getRenderData().getCallbackUrl() == null) {
                    qLTwSRg("");
                    jjhZYMmG();
                } else {
                    qLTwSRg(response.getBody().getRenderData().getCallbackUrl());
                }
            }
            lMYBjm1Z(response);
            iKLSkMU1(this.qLTwSRg, "");
            String str = this.cOkM2;
            if (str != null) {
                dUMDR3(str);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(response.getBody().getCanRetry()) && response.getBody().getCanRetry().equalsIgnoreCase("true")) {
            response.getBody().getResultInfo().getResultMsg();
            iKLSkMU1(this.qLTwSRg, response.getBody().getResultInfo().getResultMsg());
            return;
        }
        if (!TextUtils.isEmpty(response.getBody().getIsFinish()) && response.getBody().getIsFinish().equalsIgnoreCase(SDKConstants.FALSE)) {
            this.cOkM2 = response.getBody().getNextMethod();
            lMYBjm1Z(response);
            dUMDR3(this.cOkM2);
            iKLSkMU1(this.qLTwSRg, response.getBody().getResultInfo().getResultMsg());
            return;
        }
        if (response.getBody().getRenderData() != null && response.getBody().getRenderData().getCallbackUrl() != null) {
            qLTwSRg(response.getBody().getRenderData().getCallbackUrl());
        } else {
            qLTwSRg("");
            jjhZYMmG();
        }
    }

    public final void xDFeab8G(EditText editText) {
        if (ytgMq()) {
            if (this.sRtu3PUY) {
                editText.setInputType(18);
                return;
            } else {
                editText.setInputType(129);
                return;
            }
        }
        if (this.sRtu3PUY) {
            editText.setInputType(2);
        } else {
            editText.setInputType(144);
        }
    }

    public final boolean ytgMq() {
        return (TextUtils.isEmpty(this.nhkrxQ) || TextUtils.isEmpty(this.gzG2nSGx)) ? false : true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                VerificationProcessActivity.this.dNE3s.setVisibility(8);
                if (!VerificationProcessActivity.this.sRtu3PUY) {
                    if (TextUtils.isEmpty(VerificationProcessActivity.this.xINpNt2d.getText().toString())) {
                        VerificationProcessActivity.this.ca3iT.setEnabled(false);
                        VerificationProcessActivity.this.ca3iT.setClickable(false);
                        return;
                    } else {
                        VerificationProcessActivity.this.ca3iT.setEnabled(true);
                        VerificationProcessActivity.this.ca3iT.setClickable(true);
                        return;
                    }
                }
                int i10 = 0;
                while (i10 < VerificationProcessActivity.this.lw3QOa) {
                    EditText editText = (EditText) VerificationProcessActivity.this.gmzPK.getChildAt(i10);
                    if (editText != null && TextUtils.isEmpty(editText.getText())) {
                        editText.requestFocus();
                        break;
                    }
                    i10++;
                }
                if (i10 == VerificationProcessActivity.this.lw3QOa) {
                    VerificationProcessActivity.this.ca3iT.setEnabled(true);
                    VerificationProcessActivity.this.ca3iT.setClickable(true);
                } else {
                    VerificationProcessActivity.this.ca3iT.setEnabled(false);
                    VerificationProcessActivity.this.ca3iT.setClickable(false);
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
