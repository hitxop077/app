package net.one97.paytm;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import net.one97.paytm.common.entity.CJRVarifyOtp;
import net.one97.paytm.common.entity.ResetLoginPassword;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRChangePasswordUsingMobile extends CJRActionBarBaseActivity implements View.OnClickListener {
    public TextView cYUiV;
    public RelativeLayout fhDfH;
    public ImageView fuOP47Cb;
    public ImageView gCEutX;
    public AppCompatEditText lMYBjm1Z;
    public Button pLwVUFgf;
    public RelativeLayout v89owQ;
    public String w8CBmK;
    public AppCompatEditText x7Pg0Y;
    public Resources xKNXp;
    public boolean yTL1Gt;
    public boolean pJRO5 = true;
    public boolean t6vEnjR = true;

    private void initUI() {
        qfNLGfG(true);
        utI2b6(false);
        setTitle(getResources().getString(R.string.change_paytm_password));
        this.pLwVUFgf = (Button) findViewById(R.id.btn_save);
        this.fhDfH = (RelativeLayout) findViewById(R.id.lyt_progress_bar);
        AppCompatEditText appCompatEditText = (AppCompatEditText) findViewById(R.id.current_password);
        this.x7Pg0Y = (AppCompatEditText) findViewById(R.id.new_password);
        this.lMYBjm1Z = (AppCompatEditText) findViewById(R.id.new_password_check);
        this.cYUiV = (TextView) findViewById(R.id.forgot_password_txt);
        this.v89owQ = (RelativeLayout) findViewById(R.id.lyt_current_password);
        this.gCEutX = (ImageView) findViewById(R.id.cross_button_new_pwd);
        this.fuOP47Cb = (ImageView) findViewById(R.id.cross_button_new_pwd_check);
        this.v89owQ.setVisibility(8);
        this.cYUiV.setVisibility(8);
        ((TextView) findViewById(R.id.password_change_txt)).setText(R.string.password_change_info);
        this.pLwVUFgf.setText(R.string.save);
        this.cYUiV.setText(getResources().getString(R.string.forgot_password));
        appCompatEditText.setText(R.string.current_password);
        this.x7Pg0Y.setText(R.string.new_paytm_password);
        this.lMYBjm1Z.setText(R.string.retype_new_password);
        int iF4bPf = p497q7.LNd998w.f4bPf(this) / 2;
        findViewById(R.id.lyt_change_password).setPadding(iF4bPf, iF4bPf, iF4bPf, iF4bPf);
        this.pLwVUFgf.setOnClickListener(this);
        if (TextUtils.isEmpty(getIntent().getStringExtra("extra_home_data"))) {
            findViewById(R.id.txt_description).setVisibility(8);
        } else {
            TextView textView = (TextView) findViewById(R.id.txt_description);
            textView.setVisibility(0);
            textView.setText(getString(R.string.please_select_new_password_msg, getIntent().getStringExtra("extra_home_data")));
        }
        jm5yZfKh();
        qg4zObi();
        this.x7Pg0Y.requestFocus();
        this.gCEutX.setVisibility(0);
        this.gCEutX.setImageResource(2131235317);
        this.x7Pg0Y.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.XbU7b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.njNibPNp.cVesuPTl(view, z10);
            }
        });
        this.gCEutX.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.idA9qq(view);
            }
        });
        this.lMYBjm1Z.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.GU39Hcg
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.njNibPNp.aYNvW(view, z10);
            }
        });
        this.fuOP47Cb.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.pWVfDNv(view);
            }
        });
    }

    public final /* synthetic */ void aYNvW(View view, boolean z10) {
        this.fuOP47Cb.setVisibility(0);
        if (!z10) {
            this.fuOP47Cb.setImageResource(2131232244);
        } else if (this.t6vEnjR) {
            this.fuOP47Cb.setImageResource(2131235317);
        } else {
            this.fuOP47Cb.setImageResource(2131232545);
        }
    }

    public final /* synthetic */ void cVesuPTl(View view, boolean z10) {
        this.gCEutX.setVisibility(0);
        if (!z10) {
            this.gCEutX.setImageResource(2131232244);
        } else if (this.pJRO5) {
            this.gCEutX.setImageResource(2131235317);
        } else {
            this.gCEutX.setImageResource(2131232545);
        }
    }

    public final boolean fl0uGCpi() {
        String string = this.x7Pg0Y.getText().toString();
        String string2 = this.lMYBjm1Z.getText().toString();
        if (string != null && string2 != null && string.trim().length() > 0 && string2.trim().length() > 0) {
            return true;
        }
        p497q7.Lx1jI.iu8f9oI(this, "", getResources().getString(R.string.fill_all_fields));
        return false;
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        removeProgressDialog();
        if (networkCustomError == null || networkCustomError.getMessage() == null || net.one97.paytm.utils.UvR31Td.ivfTYNl(this, networkCustomError)) {
            return;
        }
        if (networkCustomError.getMessage() != null && networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
            p497q7.Lx1jI.dalcauvV(this, networkCustomError.getUrl(), String.valueOf(networkCustomError.getStatusCode()));
            return;
        }
        p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.network_error_heading), getResources().getString(R.string.network_error_message) + " " + networkCustomError.getUrl());
    }

    public final /* synthetic */ void idA9qq(View view) {
        if (!this.x7Pg0Y.hasFocus()) {
            this.x7Pg0Y.setText("");
            return;
        }
        if (this.pJRO5) {
            this.x7Pg0Y.setTransformationMethod(null);
            this.pJRO5 = false;
            this.gCEutX.setImageResource(2131232545);
        } else {
            this.x7Pg0Y.setTransformationMethod(new PasswordTransformationMethod());
            this.pJRO5 = true;
            this.gCEutX.setImageResource(2131235317);
        }
    }

    public final void jbJcSKo() {
        net.one97.paytm.utils.O0DWnU.jAM6dcNA(this, "0");
        net.one97.paytm.utils.O0DWnU.yxejkub(this, 0);
        net.one97.paytm.utils.O0DWnU.jAM6dcNA(this, "0");
        net.one97.paytm.utils.O0DWnU.mTWLV(this, null);
    }

    public final void jm5yZfKh() {
        p497q7.Lx1jI.ahGz5t(this, this.pLwVUFgf, 0);
    }

    public final void jpIDt(String str, String str2) {
        String strJAMNa31d = GTMLoader.pGHyP().jAMNa31d();
        if (strJAMNa31d == null) {
            p497q7.Lx1jI.iu8f9oI(this, "", getResources().getString(R.string.bad_url));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", this.w8CBmK);
            jSONObject.put("password", str2);
            jSONObject.put("confirmpassword", str);
        } catch (Exception e10) {
            e10.getMessage();
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strJAMNa31d, this, null, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new ResetLoginPassword(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.SILENT);
        if (!p497q7.LNd998w.dhljW(this)) {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        } else {
            showProgressDialog(this, getString(R.string.changing_password));
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public final void lCjgB6Qn() {
        C6.AAnYcst aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext());
        aAnYcstAXYSYCVY.wtGiK9b("sso_token=", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("first name", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("last name", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("email", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("mobile", null, true);
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_DOB, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_GENDER, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_PROFILE_IMAGE, null, true);
    }

    public final void mOqPmzTu() {
        try {
            rezJjFJo();
            lCjgB6Qn();
            jbJcSKo();
            z8FYmQ();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void oXeC8(String str, String str2) {
        String strIH2Sq1o7 = GTMLoader.pGHyP().iH2Sq1o7();
        if (strIH2Sq1o7 == null) {
            p497q7.Lx1jI.iu8f9oI(this, "", getResources().getString(R.string.bad_url));
            return;
        }
        p497q7.LNd998w.rCZ0V(Item.KEY_TAG, "url:" + GTMLoader.pGHyP().iH2Sq1o7());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", this.w8CBmK);
            jSONObject.put("password", str2);
            jSONObject.put(p497q7.SFMiYa.KEY_CONFIRM_PASSWORD, str);
        } catch (Exception e10) {
            e10.getMessage();
        }
        p497q7.LNd998w.rCZ0V(Item.KEY_TAG, "params:" + jSONObject.toString());
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strIH2Sq1o7, this, null, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRVarifyOtp(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.SILENT);
        if (!p497q7.LNd998w.dhljW(this)) {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        } else {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
            this.fhDfH.setVisibility(0);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        this.fhDfH.setVisibility(8);
        if (iJRPaytmDataModel instanceof CJRVarifyOtp) {
            CJRVarifyOtp cJRVarifyOtp = (CJRVarifyOtp) iJRPaytmDataModel;
            if (TextUtils.isEmpty(cJRVarifyOtp.getStatus()) || !cJRVarifyOtp.getStatus().equalsIgnoreCase("SUCCESS")) {
                p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.error), cJRVarifyOtp.getMessage());
                pnM8H();
                return;
            } else {
                Toast.makeText(this, this.xKNXp.getString(R.string.msg_password_changed), 0).show();
                finish();
                mOqPmzTu();
                return;
            }
        }
        if (iJRPaytmDataModel instanceof ResetLoginPassword) {
            removeProgressDialog();
            ResetLoginPassword resetLoginPassword = (ResetLoginPassword) iJRPaytmDataModel;
            if (!TextUtils.isEmpty(resetLoginPassword.getStatus()) && resetLoginPassword.getStatus().equalsIgnoreCase("failure")) {
                p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.error), resetLoginPassword.getMessage());
                pnM8H();
                return;
            }
            if (!TextUtils.isEmpty(resetLoginPassword.getCode())) {
                Intent intent = new Intent();
                intent.putExtra("code", resetLoginPassword.getCode());
                intent.putExtra(p497q7.SFMiYa.KEY_NEW_PASSWORD, this.x7Pg0Y.getText().toString());
                setResult(-1, intent);
                finish();
                return;
            }
            if (TextUtils.isEmpty(resetLoginPassword.getStatusCode()) || !resetLoginPassword.getStatusCode().equals(WebLogin.RESPONSE_CODE_SUCCESS) || TextUtils.isEmpty(resetLoginPassword.getState()) || TextUtils.isEmpty(resetLoginPassword.getDisplayMessage())) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("state", resetLoginPassword.getState());
            intent2.putExtra("displayMessage", resetLoginPassword.getDisplayMessage());
            intent2.putExtra(p497q7.SFMiYa.KEY_NEW_PASSWORD, this.x7Pg0Y.getText().toString());
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_save) {
            return;
        }
        pShAnnp();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content_frame);
        this.dNE3s = frameLayout;
        frameLayout.addView(getLayoutInflater().inflate(R.layout.activity_change_password, (ViewGroup) null));
        if (getIntent().getStringExtra(p497q7.SFMiYa.CHANGE_PASSWORD_CODE) != null) {
            this.w8CBmK = getIntent().getStringExtra(p497q7.SFMiYa.CHANGE_PASSWORD_CODE);
        }
        this.yTL1Gt = getIntent().getBooleanExtra(p497q7.SFMiYa.CHANGE_PASSWORD_NEW_API, false);
        setTitle(getResources().getString(R.string.new_password_create));
        this.xKNXp = getResources();
        sRtu3PUY();
        initUI();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setSearchButtonVisibility(false);
        setEditViewVisibility(false);
        setNotificationViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final void pShAnnp() {
        if (fl0uGCpi()) {
            if (this.yTL1Gt) {
                jpIDt(this.x7Pg0Y.getText().toString(), this.lMYBjm1Z.getText().toString());
            } else {
                oXeC8(this.x7Pg0Y.getText().toString(), this.lMYBjm1Z.getText().toString());
            }
        }
    }

    public final /* synthetic */ void pWVfDNv(View view) {
        if (!this.lMYBjm1Z.hasFocus()) {
            this.lMYBjm1Z.setText("");
            return;
        }
        if (this.t6vEnjR) {
            this.lMYBjm1Z.setTransformationMethod(null);
            this.t6vEnjR = false;
            this.fuOP47Cb.setImageResource(2131232545);
        } else {
            this.lMYBjm1Z.setTransformationMethod(new PasswordTransformationMethod());
            this.t6vEnjR = true;
            this.fuOP47Cb.setImageResource(2131235317);
        }
    }

    public final void pnM8H() {
        this.x7Pg0Y.setText("");
        this.lMYBjm1Z.setText("");
    }

    public final void qg4zObi() {
        int iF4bPf = p497q7.LNd998w.f4bPf(this) / 2;
        this.x7Pg0Y.setPadding(0, iF4bPf, 0, iF4bPf);
        this.lMYBjm1Z.setPadding(0, iF4bPf, 0, iF4bPf);
        ((RelativeLayout.LayoutParams) this.pLwVUFgf.getLayoutParams()).setMargins(0, iF4bPf, 0, 0);
    }

    public final void rezJjFJo() {
        try {
            Ac.AAnYcst.eLbhX59K(this, "favorite_number_list");
            if (p497q7.LNd998w.dhljW(this)) {
                String strHk3cm = GTMLoader.pGHyP().hk3cm();
                HashMap map = new HashMap();
                map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
                map.put(p497q7.SFMiYa.ACCESS_TOKEN_EXTRA, net.one97.paytm.utils.O0DWnU.oZ7qYn(this));
                if (strHk3cm != null) {
                    p497q7.LNd998w.rCZ0V("CJRSlideMenuHelper", "Calling sign out api : " + strHk3cm);
                    p601tl.LNd998w.aXYSYCVY(this, strHk3cm, new MY3jR(), map, null, CJRCommonNetworkCall.MethodType.DELETE, null, null, CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                }
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void z8FYmQ() {
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(this);
        intentELbhX59K.putExtra(p497q7.SFMiYa.INTENT_EXTRA_START_LOGIN, true);
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.setFlags(536870912);
        intentELbhX59K.putExtra("resultant fragment type", p497q7.SFMiYa.URL_TYPE_FEATURED);
        intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_INTENT_RESULTANT_FRAGMENT_POSITION, 0);
        startActivity(intentELbhX59K);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public MY3jR() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }
}
