package net.one97.paytm;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.regex.Pattern;
import net.one97.paytm.common.entity.CJRForgetPassword;
import net.one97.paytm.common.entity.CJRResetPassword;
import net.one97.paytm.common.entity.CJRVarifyOtp;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CJRSmsReceiver;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRForgotPassword extends CJRActionBarBaseActivity implements ANdw3bYe, net.one97.paytm.utils.BcXKTU {
    public Button lMYBjm1Z;
    public boolean pLwVUFgf;
    public CJRSmsReceiver w8CBmK;
    public EditText x7Pg0Y;
    public ZQB7k xKNXp;
    public TextInputLayout yTL1Gt;
    public Boolean fhDfH = Boolean.FALSE;
    public final String cYUiV = "AJRForgotPassword";
    public View.OnFocusChangeListener v89owQ = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnFocusChangeListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            View viewFindViewById = AJRForgotPassword.this.findViewById(R.id.sep_1);
            if (viewFindViewById != null) {
                if (z10) {
                    viewFindViewById.setBackgroundResource(R.drawable.edit_view_divider_selected);
                } else {
                    viewFindViewById.setBackgroundResource(R.drawable.edit_view_divider);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJRForgotPassword.this.fhDfH = Boolean.FALSE;
            AJRForgotPassword.this.gYrer6();
        }
    }

    private void jbJcSKo() {
        try {
            CJRSmsReceiver cJRSmsReceiver = this.w8CBmK;
            if (cJRSmsReceiver != null) {
                unregisterReceiver(cJRSmsReceiver);
                this.w8CBmK.eszJ2B0a(null);
                this.w8CBmK = null;
                p497q7.LNd998w.rCZ0V("SmsReceiver", getClass().getSimpleName() + " : unregister");
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    private void pnM8H() {
        try {
            if (!isFinishing() && ((!p497q7.VX4rr.dUI84() || p497q7.VX4rr.zDWsfFRp(this)) && this.w8CBmK == null)) {
                CJRSmsReceiver cJRSmsReceiver = new CJRSmsReceiver();
                this.w8CBmK = cJRSmsReceiver;
                cJRSmsReceiver.eszJ2B0a(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
                intentFilter.setPriority(1000);
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        fc6oya3h.RFQ3AA8.yxejkub(this, this.w8CBmK, intentFilter, "android.permission.RECEIVE_SMS", null, 2);
                    } else {
                        registerReceiver(this.w8CBmK, intentFilter, "android.permission.RECEIVE_SMS", null);
                    }
                    p497q7.LNd998w.rCZ0V("SmsReceiver", getClass().getSimpleName() + " : register");
                } catch (Exception e10) {
                    e = e10;
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e.getMessage();
                    }
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @Override // net.one97.paytm.ANdw3bYe
    public void gA0EO(String str, String str2) {
        lCjgB6Qn(str2, str);
    }

    public void gYrer6() {
        try {
            HashMap map = new HashMap();
            String string = ((EditText) findViewById(R.id.edit_username)).getText().toString();
            if (TextUtils.isEmpty(string)) {
                this.yTL1Gt.setError(getResources().getString(R.string.username_error));
                return;
            }
            boolean zIsDigitsOnly = TextUtils.isDigitsOnly(string);
            this.pLwVUFgf = zIsDigitsOnly;
            try {
                if (zIsDigitsOnly ? nQhc4EwB() : sKXAQ1t()) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("username", string);
                        jSONObject.put(p497q7.SFMiYa.KEY_OTP, p497q7.SFMiYa.KYC_BOTH);
                    } catch (JSONException e10) {
                        e10.getMessage();
                    }
                    map.put("Content-Type", "application/json");
                    map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
                    CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, p497q7.Lx1jI.aXYSYCVY(this, GTMLoader.pGHyP().dhljW()), this, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRForgetPassword(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
                    if (p497q7.LNd998w.dhljW(this)) {
                        showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
                        cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
                    } else {
                        jMJwZ(cJRCommonNetworkCallAXYSYCVY);
                    }
                } else if (this.pLwVUFgf) {
                    this.yTL1Gt.setError(getResources().getString(R.string.valid_mobile_number_msg));
                } else {
                    this.yTL1Gt.setError(getResources().getString(R.string.valid_email_id_msg));
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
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

    public final void lCjgB6Qn(String str, String str2) {
        HashMap map = new HashMap();
        showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("code", str);
        jsonObject.addProperty("otp", str2);
        map.put("Content-Type", "application/json");
        map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
        String strHtsFy = GTMLoader.pGHyP().htsFy();
        if (strHtsFy == null) {
            p497q7.Lx1jI.iu8f9oI(this, "", getResources().getString(R.string.bad_url));
            return;
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strHtsFy, this, map, null, CJRCommonNetworkCall.MethodType.POST, jsonObject.toString(), new CJRVarifyOtp(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final boolean nQhc4EwB() {
        return Pattern.compile("^[5789][0-9]{9}$").matcher(this.x7Pg0Y.getText().toString()).find();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        ZQB7k zQB7k;
        if (iJRPaytmDataModel instanceof CJRForgetPassword) {
            removeProgressDialog();
            CJRForgetPassword cJRForgetPassword = (CJRForgetPassword) iJRPaytmDataModel;
            String status = cJRForgetPassword.getStatus();
            if (TextUtils.isEmpty(status) || !status.equalsIgnoreCase("SUCCESS")) {
                if (TextUtils.isEmpty(cJRForgetPassword.getError())) {
                    return;
                }
                p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.error), cJRForgetPassword.getError());
                return;
            } else {
                if (cJRForgetPassword.getType().equalsIgnoreCase("email")) {
                    if (TextUtils.isEmpty(cJRForgetPassword.getMessage())) {
                        p497q7.Lx1jI.iu8f9oI(this, "", getResources().getString(R.string.forgot_password_email_msg));
                        return;
                    } else {
                        p497q7.Lx1jI.iu8f9oI(this, "", cJRForgetPassword.getMessage());
                        return;
                    }
                }
                if (this.fhDfH.booleanValue()) {
                    pnM8H();
                    return;
                } else {
                    pnM8H();
                    pShAnnp(cJRForgetPassword);
                    return;
                }
            }
        }
        if (!(iJRPaytmDataModel instanceof CJRVarifyOtp)) {
            if (iJRPaytmDataModel instanceof CJRResetPassword) {
                removeProgressDialog();
                CJRResetPassword cJRResetPassword = (CJRResetPassword) iJRPaytmDataModel;
                String status2 = cJRResetPassword.getStatus();
                if (!TextUtils.isEmpty(status2) && status2.equalsIgnoreCase("SUCCESS")) {
                    p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.contact_us_success), cJRResetPassword.getMessage());
                    return;
                } else {
                    if (TextUtils.isEmpty(cJRResetPassword.getMessage())) {
                        return;
                    }
                    p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.error), cJRResetPassword.getMessage());
                    return;
                }
            }
            return;
        }
        removeProgressDialog();
        CJRVarifyOtp cJRVarifyOtp = (CJRVarifyOtp) iJRPaytmDataModel;
        String status3 = cJRVarifyOtp.getStatus();
        if (TextUtils.isEmpty(status3) || !status3.equalsIgnoreCase("SUCCESS")) {
            if (TextUtils.isEmpty(cJRVarifyOtp.getMessage()) || (zQB7k = this.xKNXp) == null || !zQB7k.isShowing()) {
                return;
            }
            this.xKNXp.uTIfLNK0(cJRVarifyOtp.getMessage());
            this.xKNXp.dUI84(true);
            return;
        }
        ZQB7k zQB7k2 = this.xKNXp;
        if (zQB7k2 != null && zQB7k2.isShowing()) {
            this.xKNXp.dismiss();
        }
        Intent intent = new Intent(this, (Class<?>) AJRChangePasswordUsingMobile.class);
        intent.putExtra(p497q7.SFMiYa.CHANGE_PASSWORD_CODE, cJRVarifyOtp.getCode());
        if (!TextUtils.isEmpty(this.x7Pg0Y.getText().toString())) {
            intent.putExtra("extra_home_data", this.x7Pg0Y.getText().toString());
        }
        startActivity(intent);
        finish();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content_frame);
        this.dNE3s = frameLayout;
        frameLayout.addView(getLayoutInflater().inflate(R.layout.forgot_password, (ViewGroup) null));
        qfNLGfG(true);
        utI2b6(false);
        setTitle(getResources().getString(R.string.change_paytm_password));
        sRtu3PUY();
        EditText editText = (EditText) findViewById(R.id.edit_username);
        this.x7Pg0Y = editText;
        editText.setOnFocusChangeListener(this.v89owQ);
        this.yTL1Gt = (TextInputLayout) findViewById(R.id.text_input_username);
        Button button = (Button) findViewById(R.id.get_password_btn);
        this.lMYBjm1Z = button;
        button.setOnClickListener(new MY3jR());
        if (getIntent().hasExtra("userName")) {
            EditText editText2 = (EditText) findViewById(R.id.edit_username);
            String stringExtra = getIntent().getStringExtra("userName");
            if (p497q7.Lx1jI.rFPiQv6(stringExtra, this, false) || p497q7.Lx1jI.nuVNgEgU(stringExtra)) {
                editText2.setText(stringExtra);
                gYrer6();
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setSearchButtonVisibility(false);
        setNotificationViewVisibility(false);
        setEditViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // net.one97.paytm.utils.BcXKTU
    public void onSmsReceived(String str, String str2) {
        ZQB7k zQB7k;
        String strG6RGH0;
        if (isFinishing() || (zQB7k = this.xKNXp) == null || !zQB7k.isShowing() || (strG6RGH0 = p497q7.Lx1jI.g6RGH0(str, str2)) == null) {
            return;
        }
        this.xKNXp.q1ORKN(strG6RGH0);
        jbJcSKo();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        jbJcSKo();
    }

    public void pShAnnp(CJRForgetPassword cJRForgetPassword) {
        if (isFinishing()) {
            return;
        }
        String code = cJRForgetPassword.getCode();
        String detail = cJRForgetPassword.getDetail();
        String userName = cJRForgetPassword.getUserName();
        String string = getString(R.string.change_password_enter_otp, this.x7Pg0Y.getText().toString());
        String str = string + getResources().getString(R.string.enter_new_password);
        if (detail != null) {
            if (TextUtils.isDigitsOnly(this.x7Pg0Y.getText().toString())) {
                str = string + getString(R.string.enter_otp_sent_mail, detail);
            } else {
                str = getString(R.string.instruction_sent_mail, this.x7Pg0Y.getText().toString()) + getString(R.string.reset_enter_otp, userName) + " " + getResources().getString(R.string.fp_create_new_password);
            }
        }
        ZQB7k zQB7k = this.xKNXp;
        if (zQB7k != null && zQB7k.isShowing()) {
            this.xKNXp.dismiss();
        }
        ZQB7k zQB7k2 = new ZQB7k(this, str, code, this);
        this.xKNXp = zQB7k2;
        zQB7k2.setCanceledOnTouchOutside(false);
        this.xKNXp.show();
    }

    public final boolean sKXAQ1t() {
        return Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*(\\+[_A-Za-z0-9-]+){0,1}@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$").matcher(this.x7Pg0Y.getText().toString()).find();
    }

    @Override // net.one97.paytm.ANdw3bYe
    public void zlPyDfl() {
        this.fhDfH = Boolean.TRUE;
        gYrer6();
    }

    @Override // net.one97.paytm.ANdw3bYe
    public void jAM6dcNA() {
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }
}
