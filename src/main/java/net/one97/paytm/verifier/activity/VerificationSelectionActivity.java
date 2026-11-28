package net.one97.paytm.verifier.activity;

import Lp.RFQ3AA8;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.verifier.CJRVerifierDoView;
import net.one97.paytm.common.entity.verifier.CJRVerifierRenderData;
import net.one97.paytm.utils.B7egvu;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class VerificationSelectionActivity extends PaytmActivity implements View.OnClickListener, Response.Listener<IJRDataModel>, Response.ErrorListener {
    public CJRVerifierDoView dNE3s;
    public String fdmP9GD;
    public TextView gmzPK;
    public ImageView njNibPNp;
    public ArrayList pz7TsV;
    public TextView vo5p9AUA;
    public String xINpNt2d;
    public RadioGroup zYD7SXW6;
    public B7egvu zigsCJW;
    public int vskcqLTQ = 5;
    public String i2VlO = "";

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RadioGroup.OnCheckedChangeListener {
        public MY3jR() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            for (int i11 = 0; i11 < VerificationSelectionActivity.this.vskcqLTQ; i11++) {
                RadioButton radioButton = (RadioButton) VerificationSelectionActivity.this.zYD7SXW6.getChildAt(i11);
                if (radioButton != null) {
                    if (radioGroup.getCheckedRadioButtonId() == radioButton.getId()) {
                        radioButton.setTypeface(Typeface.DEFAULT_BOLD);
                    } else {
                        radioButton.setTypeface(Typeface.DEFAULT);
                    }
                }
            }
        }
    }

    private void gmzPK() {
        B7egvu b7egvu = this.zigsCJW;
        if (b7egvu == null || !b7egvu.isShowing()) {
            return;
        }
        this.zigsCJW.dismiss();
    }

    private void ldrPnFf5(String str) {
        Intent intent = new Intent();
        intent.putExtra("verifier_callback_url", str);
        setResult(-1, intent);
        finish();
    }

    private void vo5p9AUA(CJRVerifierDoView cJRVerifierDoView) {
        CJRVerifierDoView.CJRVerifierDoViewResponse response = cJRVerifierDoView.getResponse();
        this.xINpNt2d = response.getBody().getVerifyId();
        this.fdmP9GD = response.getBody().getMethod();
        response.getBody().getRenderData();
        String isFinish = response.getBody().getIsFinish() != null ? response.getBody().getIsFinish() : "";
        String resultCode = response.getBody().getResultInfo().getResultCode();
        if (!TextUtils.isEmpty(resultCode) && resultCode.equalsIgnoreCase("SYSTEM_ERROR")) {
            ldrPnFf5("");
        }
        if ((TextUtils.isEmpty(isFinish) || !isFinish.equalsIgnoreCase("true")) && (TextUtils.isEmpty(this.fdmP9GD) || !this.fdmP9GD.equalsIgnoreCase("EXIT"))) {
            return;
        }
        ldrPnFf5(response.getBody().getRenderData().getCallbackUrl());
    }

    private void xINpNt2d() {
        this.njNibPNp = (ImageView) findViewById(R.id.iv_back_button);
        this.zYD7SXW6 = (RadioGroup) findViewById(R.id.radio_group_verifier);
        this.vo5p9AUA = (TextView) findViewById(R.id.selection_title);
        this.gmzPK = (TextView) findViewById(R.id.proceed);
        this.njNibPNp.setOnClickListener(new View.OnClickListener() { // from class: Kp.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onClick(view);
            }
        });
        this.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Kp.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onClick(view);
            }
        });
        njNibPNp();
    }

    public final void nimiGA() {
        ArrayList arrayList = this.pz7TsV;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        int iEszJ2B0a = RFQ3AA8.eszJ2B0a(5, this);
        int iEszJ2B0a2 = RFQ3AA8.eszJ2B0a(5, this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        layoutParams.setMargins(iEszJ2B0a2, iEszJ2B0a, iEszJ2B0a2, iEszJ2B0a);
        for (int i10 = 0; i10 < this.vskcqLTQ; i10++) {
            RadioButton radioButton = new RadioButton(this);
            radioButton.setText(((CJRVerifierRenderData.CJRVerifierMethods) this.pz7TsV.get(i10)).getName());
            radioButton.setTag(((CJRVerifierRenderData.CJRVerifierMethods) this.pz7TsV.get(i10)).getCode());
            radioButton.setId(i10);
            radioButton.setTextSize(15.0f);
            radioButton.setPadding(iEszJ2B0a, iEszJ2B0a, iEszJ2B0a, iEszJ2B0a);
            radioButton.setButtonDrawable(GU39Hcg.ivfTYNl(getResources(), R.drawable.btn_radio_holo_light, null));
            if (i10 == 0) {
                radioButton.setChecked(true);
                radioButton.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                radioButton.setTypeface(Typeface.DEFAULT);
                radioButton.setChecked(false);
            }
            this.zYD7SXW6.addView(radioButton, layoutParams);
        }
        this.zYD7SXW6.setOnCheckedChangeListener(new MY3jR());
    }

    public void njNibPNp() {
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra("verifier_last_method")) {
                this.i2VlO = intent.getStringExtra("verifier_last_method");
            }
            if (intent.hasExtra("menu_response")) {
                CJRVerifierDoView cJRVerifierDoView = (CJRVerifierDoView) intent.getSerializableExtra("menu_response");
                this.dNE3s = cJRVerifierDoView;
                if (cJRVerifierDoView != null) {
                    this.xINpNt2d = cJRVerifierDoView.getResponse().getBody().getVerifyId();
                    this.fdmP9GD = this.dNE3s.getResponse().getBody().getMethod();
                    CJRVerifierRenderData renderData = this.dNE3s.getResponse().getBody().getRenderData();
                    if (renderData.getHeadTip() != null) {
                        this.vo5p9AUA.setText(renderData.getHeadTip());
                    }
                    if (renderData.getForm_button() != null) {
                        this.gmzPK.setText(renderData.getForm_button());
                    }
                    ArrayList<CJRVerifierRenderData.CJRVerifierMethods> methods = renderData.getMethods();
                    this.pz7TsV = methods;
                    this.vskcqLTQ = methods.size();
                    nimiGA();
                }
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("verifier_method", this.i2VlO);
        intent.putExtra("verifier_verifyID", this.xINpNt2d);
        setResult(-1, intent);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.iv_back_button) {
            onBackPressed();
            return;
        }
        if (id2 != R.id.proceed) {
            return;
        }
        RadioGroup radioGroup = this.zYD7SXW6;
        RadioButton radioButton = (RadioButton) radioGroup.findViewById(radioGroup.getCheckedRadioButtonId());
        Intent intent = new Intent();
        intent.putExtra("verifier_method", radioButton.getTag().toString());
        intent.putExtra("verifier_verifyID", this.xINpNt2d);
        setResult(-1, intent);
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_verification_basic);
        getWindow().setFlags(8192, 8192);
        xINpNt2d();
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        gmzPK();
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(IJRDataModel iJRDataModel) {
        gmzPK();
        if (iJRDataModel == null || !(iJRDataModel instanceof CJRVerifierDoView)) {
            return;
        }
        vo5p9AUA((CJRVerifierDoView) iJRDataModel);
    }
}
