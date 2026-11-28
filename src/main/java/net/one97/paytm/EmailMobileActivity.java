package net.one97.paytm;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.gms.auth.api.credentials.Credential;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.paytm.common.entity.CJREmailOtpStatus;
import net.one97.paytm.common.entity.CJREmailResendOtpStatus;
import net.one97.paytm.common.entity.CJRGetOTP;
import net.one97.paytm.common.entity.CJRGetValidateResendOTP;
import net.one97.paytm.common.entity.CJRMobileOtpStatus;
import net.one97.paytm.common.entity.CJRMobileResendOtpStatus;
import net.one97.paytm.common.entity.CJROTPStatus;
import net.one97.paytm.common.entity.CJRPhoneStatus;
import net.one97.paytm.common.entity.CJRStatus;
import net.one97.paytm.common.entity.CJRUserDefaultInfo;
import net.one97.paytm.common.entity.CJRUserInfo;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.CJRValidateEmailOtpStatus;
import net.one97.paytm.common.entity.CJRValidateMobileOtpStatus;
import net.one97.paytm.common.entity.auth.CheckUserWallet;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.common.widgets.CustomEditText;
import net.one97.paytm.common.widgets.EditTextWithLabel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.utils.CJRSmsReceiver;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class EmailMobileActivity extends CJRActionBarBaseActivity implements PxxW8Q1, net.one97.paytm.utils.BcXKTU, EzDLb, SiyNFU, I8loLBkM {
    public boolean b1ifR025;
    public ImageView cVvgdo;
    public CJRUserInfoV2 cYUiV;
    public AppCompatEditText cb8NZGY;
    public AL02fFI e6J7pX;
    public VX4rr fUgw8K;
    public String fhDfH;
    public LinearLayout fuOP47Cb;
    public LinearLayout gCEutX;
    public CJRSmsReceiver iSYsk6K;
    public TextView j22Ow9vN;
    public AppCompatEditText kZTVc;
    public String lMYBjm1Z;
    public boolean mMP995;
    public ZnYtB8l n9X1Hwmn;
    public boolean pJRO5;
    public Resources pLwVUFgf;
    public ImageView rpQQ1bZ;
    public boolean t6vEnjR;
    public String v5dmPkk;
    public CJRUserInfoV2 v89owQ;
    public ImageView vdTItb1;
    public Db8eU7XV vuQglJb;
    public RelativeLayout w8CBmK;
    public String wF4dOnYr;
    public String x1WJE9FH;
    public String x7Pg0Y;
    public String xKNXp;
    public RelativeLayout yTL1Gt;
    public boolean p6iT88D = false;
    public boolean qOG2riO = false;
    public boolean jLPNJQ = false;
    public boolean d2pAT = false;
    public final String jMJwZ = EmailMobileActivity.class.getName();
    public final String uvpAZ = EmailMobileActivity.class.getName();
    public String v8p4FNN = "mobile";
    public String xcLzV = "email";
    public String dJso1 = "SUCCESS";
    public String sKXAQ1t = "state";
    public String nQhc4EwB = "session_token";
    public String gYrer6 = p524r4.HicDZW.KEY_PHONE;
    public String i1TWm = "userId";
    public String pShAnnp = "current";

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EmailMobileActivity.this.cb8NZGY.setText("");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements PaytmCommonApiListener {
        public HicDZW() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            EmailMobileActivity.this.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!EmailMobileActivity.this.isFinishing() && (iJRPaytmDataModel instanceof CJRUserInfoV2)) {
                EmailMobileActivity.this.wPmIc((CJRUserInfoV2) iJRPaytmDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements PaytmCommonApiListener {
        public JQAVH() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            EmailMobileActivity.this.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!EmailMobileActivity.this.isFinishing() && (iJRPaytmDataModel instanceof CJRUserInfoV2)) {
                EmailMobileActivity.this.dxmdhl6((CJRUserInfoV2) iJRPaytmDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public final /* synthetic */ p416ng.AAnYcst njNibPNp;

        public LNd998w(p416ng.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public final /* synthetic */ p416ng.AAnYcst njNibPNp;

        public RFQ3AA8(p416ng.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements View.OnClickListener {
        public final /* synthetic */ p416ng.AAnYcst njNibPNp;
        public final /* synthetic */ CJRValidateMobileOtpStatus vo5p9AUA;

        public W7Cnq5(p416ng.AAnYcst aAnYcst, CJRValidateMobileOtpStatus cJRValidateMobileOtpStatus) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = cJRValidateMobileOtpStatus;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
            if (this.vo5p9AUA.getState() != null) {
                EmailMobileActivity.this.bHQIPFRl(this.vo5p9AUA.getState());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ CJRUserInfoV2 eszJ2B0a;

        public XbU7b(CJRUserInfoV2 cJRUserInfoV2) {
            this.eszJ2B0a = cJRUserInfoV2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            EmailMobileActivity.this.removeProgressDialog();
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
                if (aAnYcst.isSuccess() && "0".equals(aAnYcst.getResponse())) {
                    EmailMobileActivity.this.b2Rm3GCi(this.eszJ2B0a);
                } else if (TextUtils.isEmpty(aAnYcst.getMessage())) {
                    Toast.makeText(EmailMobileActivity.this, R.string.some_went_wrong, 1).show();
                } else {
                    Toast.makeText(EmailMobileActivity.this, aAnYcst.getMessage(), 1).show();
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            EmailMobileActivity.this.removeProgressDialog();
            Toast.makeText(EmailMobileActivity.this, R.string.some_went_wrong, 1).show();
        }
    }

    private void bPMWP() {
        try {
            if (isFinishing() || this.iSYsk6K != null) {
                return;
            }
            CJRSmsReceiver cJRSmsReceiver = new CJRSmsReceiver();
            this.iSYsk6K = cJRSmsReceiver;
            cJRSmsReceiver.eszJ2B0a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
            intentFilter.setPriority(1000);
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    fc6oya3h.RFQ3AA8.yxejkub(this, this.iSYsk6K, intentFilter, "android.permission.RECEIVE_SMS", null, 2);
                } else {
                    registerReceiver(this.iSYsk6K, intentFilter, "android.permission.RECEIVE_SMS", null);
                }
                p497q7.LNd998w.rCZ0V("SmsReceiver", getClass().getSimpleName() + " : register");
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        if (p497q7.Lx1jI.jAM6dcNA) {
            e.getMessage();
        }
    }

    public static String qH1ZRC(String str, String str2) {
        if (str2 == null || str == null || str.isEmpty() || str2.isEmpty()) {
            return "";
        }
        Matcher matcher = Pattern.compile(str).matcher(str2);
        return (matcher.find() ? matcher.group() : "").trim();
    }

    private void ujRx4Hw0() {
        try {
            CJRSmsReceiver cJRSmsReceiver = this.iSYsk6K;
            if (cJRSmsReceiver != null) {
                unregisterReceiver(cJRSmsReceiver);
                this.iSYsk6K.eszJ2B0a(null);
                this.iSYsk6K = null;
                p497q7.LNd998w.rCZ0V("SmsReceiver", getClass().getSimpleName() + " : unregister");
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void a3NdtE() {
        String strPXVfQS = GTMLoader.pGHyP().pXVfQS();
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(getApplicationContext());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.i1TWm, this.cYUiV.getUserId());
            jSONObject.put(this.gYrer6, this.cYUiV.getUserDefaultInfo().getPhone());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strPXVfQS, this, mapZDWsfFRp, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRGetOTP(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(getApplicationContext())) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final void aDAs2Wj(String str, String str2, final String str3) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_sucess_otp_dialog, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.dialog_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.sucess_msg);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.sucess_number);
        textView.setText(str);
        textView2.setText(str2);
        textView3.setText(str3);
        Button button = (Button) viewInflate.findViewById(R.id.btn_ok);
        builder.setInverseBackgroundForced(true);
        builder.setCancelable(false);
        builder.setView(viewInflate);
        final AlertDialog alertDialogShow = builder.show();
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.OTtpwH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.awwDYus(alertDialogShow, str3, view);
            }
        });
    }

    public final /* synthetic */ void awwDYus(AlertDialog alertDialog, String str, View view) {
        alertDialog.dismiss();
        Intent intent = new Intent();
        intent.putExtra("mobileNumber", str);
        setResult(-1, intent);
        tGEOvI2();
        finish();
    }

    public final void b2Rm3GCi(CJRUserInfoV2 cJRUserInfoV2) {
        this.v89owQ = cJRUserInfoV2;
        String phone = cJRUserInfoV2.getUserDefaultInfo().getPhone();
        if (!phone.equals(this.cYUiV.getUserDefaultInfo().getPhone())) {
            this.pJRO5 = true;
        }
        if (!this.pJRO5) {
            onBackPressed();
        } else {
            this.pJRO5 = false;
            egPsQi(phone);
        }
    }

    public void bHQIPFRl(String str) {
        try {
            HashMap map = new HashMap();
            map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
            map.put("Content-Type", "application/json");
            map.put(this.nQhc4EwB, net.one97.paytm.utils.O0DWnU.rjljd6i(this));
            String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this, GTMLoader.pGHyP().gUh8W());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", str);
            jSONObject.put(p497q7.SFMiYa.KEY_DO_NOT_REDIRECT, true);
            try {
                CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strAXYSYCVY, this, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CheckUserWallet(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
                if (!p497q7.LNd998w.dhljW(this)) {
                    jMJwZ(cJRCommonNetworkCallAXYSYCVY);
                } else {
                    showProgressDialog(this, getString(R.string.please_wait_progress_msg));
                    cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
                }
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                if (p497q7.Lx1jI.jAM6dcNA) {
                    exc.getMessage();
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027 A[Catch: Exception -> 0x001d, TRY_LEAVE, TryCatch #0 {Exception -> 0x001d, blocks: (B:7:0x0017, B:10:0x0020, B:12:0x0027), top: B:22:0x0017 }] */
    public final void bbm3Ae8Q(String str, String str2, String str3) {
        String strTLvuDX9 = GTMLoader.pGHyP().tLvuDX9();
        if (TextUtils.isEmpty(strTLvuDX9)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (str2 != null) {
            try {
                jSONObject.put(this.sKXAQ1t, str2);
                jSONObject.put("currentPhoneOtp", str);
                if (str3 != null) {
                    jSONObject.put("updatedPhoneOtp", str3);
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        } else {
            jSONObject.put("currentPhoneOtp", str);
            if (str3 != null) {
                jSONObject.put("updatedPhoneOtp", str3);
            }
        }
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        mapZDWsfFRp.put(this.nQhc4EwB, net.one97.paytm.utils.O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strTLvuDX9, this, mapZDWsfFRp, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRValidateEmailOtpStatus(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public void cHqesYC() {
        p497q7.LNd998w.rCZ0V("Profile OTP", "user info api call");
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, GTMLoader.pGHyP().rJZoEBN() + net.one97.paytm.utils.KeEzd6Yp.eszJ2B0a(), new JQAVH(), net.one97.paytm.utils.O0DWnU.ivfTYNl(this), hbAvDA5(), CJRCommonNetworkCall.MethodType.GET, null, new CJRUserInfoV2(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final void catQJwg(CJRGetOTP cJRGetOTP) {
        if (cJRGetOTP != null) {
            if (cJRGetOTP.getStatus() != null && cJRGetOTP.getStatus().equalsIgnoreCase("SUCCESS")) {
                zHXKq7();
            } else {
                if (cJRGetOTP.getErrorMsg() == null || cJRGetOTP.getErrorMsg().trim().length() <= 0) {
                    return;
                }
                k5jtefQd("", cJRGetOTP.getErrorMsg());
            }
        }
    }

    public final void dtqdTx(String str, String str2) {
        this.v5dmPkk = str;
        ZnYtB8l znYtB8l = this.n9X1Hwmn;
        if (znYtB8l != null && znYtB8l.isShowing()) {
            this.n9X1Hwmn.dismiss();
        }
        ZnYtB8l znYtB8l2 = new ZnYtB8l(this, String.format(getString(R.string.profile_otp_old_mobile_msg), this.cYUiV.getUserDefaultInfo().getPhone()), str, this);
        this.n9X1Hwmn = znYtB8l2;
        znYtB8l2.setCanceledOnTouchOutside(false);
        this.n9X1Hwmn.show();
        if (str2 == null || str2.trim().length() <= 0) {
            return;
        }
        this.n9X1Hwmn.uYRSwDm(str2);
    }

    public final void dxmdhl6(CJRUserInfoV2 cJRUserInfoV2) {
        if (!this.p6iT88D) {
            this.p6iT88D = true;
        }
        this.cYUiV = cJRUserInfoV2;
        if (cJRUserInfoV2 != null) {
            net.one97.paytm.utils.PGzD6265.fk0tr(cJRUserInfoV2, this);
        }
    }

    @Override // net.one97.paytm.SiyNFU
    public void e13FQ6(String str, String str2) {
        if (str2 == null || str2.trim().length() <= 0) {
            return;
        }
        ZnYtB8l znYtB8l = this.n9X1Hwmn;
        if (znYtB8l != null && znYtB8l.isShowing()) {
            this.n9X1Hwmn.dismiss();
        }
        l67YuttP(str, str2);
    }

    public final /* synthetic */ void eKMa02P(AlertDialog alertDialog, View view) {
        alertDialog.dismiss();
        if (this.d2pAT) {
            OAuthUtils.myMyVU(this, getString(R.string.lbl_select_app_to_verify_link));
            this.d2pAT = false;
            finish();
        }
    }

    public final void eLTtT(String str) {
        String strM8rcW6 = GTMLoader.pGHyP().m8rcW6();
        if (TextUtils.isEmpty(strM8rcW6)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, str);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        mapZDWsfFRp.put(this.nQhc4EwB, net.one97.paytm.utils.O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strM8rcW6, this, mapZDWsfFRp, hbAvDA5(), CJRCommonNetworkCall.MethodType.PUT, jSONObject.toString(), new CJREmailOtpStatus(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final /* synthetic */ void eYV4OT(EditTextWithLabel editTextWithLabel, TextView textView, AlertDialog alertDialog, View view) {
        String string = editTextWithLabel.getText().toString();
        if (string == null || string.trim().length() != 10) {
            textView.setVisibility(0);
            textView.setText(this.pLwVUFgf.getString(R.string.invalid_mobile_number));
            return;
        }
        alertDialog.dismiss();
        if (this.cYUiV.getUserDefaultInfo().getPhone() == null || !this.cYUiV.getUserDefaultInfo().getPhone().equalsIgnoreCase(string)) {
            egPsQi(string);
        } else {
            a3NdtE();
        }
    }

    public final void egPsQi(String str) {
        String strLJEvO = GTMLoader.pGHyP().lJEvO();
        if (TextUtils.isEmpty(strLJEvO)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.gYrer6, str);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        mapZDWsfFRp.put(this.nQhc4EwB, net.one97.paytm.utils.O0DWnU.oZ7qYn(getApplicationContext()));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strLJEvO, this, mapZDWsfFRp, null, CJRCommonNetworkCall.MethodType.PUT, jSONObject.toString(), new CJRMobileOtpStatus(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(getApplicationContext())) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final void ekiPo(CJREmailResendOtpStatus cJREmailResendOtpStatus) {
        AL02fFI aL02fFI;
        if (cJREmailResendOtpStatus != null) {
            String status = cJREmailResendOtpStatus.getStatus();
            String message = cJREmailResendOtpStatus.getMessage();
            if (status == null || !status.equalsIgnoreCase(this.dJso1)) {
                AL02fFI aL02fFI2 = this.e6J7pX;
                if (aL02fFI2 == null || !aL02fFI2.isShowing()) {
                    return;
                }
                this.e6J7pX.uTIfLNK0(message);
                this.e6J7pX.dUI84(true);
                this.e6J7pX.osx7Pl0E(true);
                return;
            }
            if (cJREmailResendOtpStatus.getmResponseCode() == null || !cJREmailResendOtpStatus.getmResponseCode().equals("06") || (aL02fFI = this.e6J7pX) == null) {
                return;
            }
            aL02fFI.ivfTYNl(cJREmailResendOtpStatus.getState());
            if (this.e6J7pX.isShowing()) {
                this.e6J7pX.osx7Pl0E(true);
            }
        }
    }

    public final void fNlKEW8(CJRGetValidateResendOTP cJRGetValidateResendOTP) {
        if (cJRGetValidateResendOTP != null) {
            String status = cJRGetValidateResendOTP.getStatus();
            String errorMsg = cJRGetValidateResendOTP.getErrorMsg();
            if (status != null && status.trim().length() > 0 && status.equalsIgnoreCase(this.dJso1)) {
                Db8eU7XV db8eU7XV = this.vuQglJb;
                if (db8eU7XV == null || !db8eU7XV.isShowing()) {
                    return;
                }
                this.vuQglJb.zDWsfFRp(true);
                return;
            }
            Db8eU7XV db8eU7XV2 = this.vuQglJb;
            if (db8eU7XV2 == null || !db8eU7XV2.isShowing()) {
                return;
            }
            this.vuQglJb.qLLw0g(errorMsg);
            this.vuQglJb.zDWsfFRp(true);
        }
    }

    @Override // net.one97.paytm.PxxW8Q1
    public void g6RGH0() {
        yfybksym();
    }

    @Override // net.one97.paytm.EzDLb
    public void gA0EO(String str, String str2) {
        bbm3Ae8Q(str, str2, null);
    }

    public final void h8vFiYqL() {
        this.fhDfH = getIntent().getStringExtra("email");
        this.yTL1Gt.setVisibility(8);
        this.w8CBmK.setVisibility(0);
        this.kZTVc.requestFocus();
        getWindow().setSoftInputMode(4);
        if (p497q7.Lx1jI.rFPiQv6(this.fhDfH, this, false)) {
            this.kZTVc.setText(this.fhDfH);
            try {
                this.kZTVc.setSelection(this.kZTVc.getText().length());
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        } else {
            OAuthUtils.sVizei(this, null, false);
        }
        this.cVvgdo.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.MkXy0K3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.yhZm6(view);
            }
        });
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, final NetworkCustomError networkCustomError) {
        if (isFinishing() || OAuthUtils.jdF33N(this, null, networkCustomError)) {
            return;
        }
        this.x1WJE9FH = this.pLwVUFgf.getString(R.string.network_error_message) + " " + networkCustomError.getUrl();
        if (!TextUtils.isEmpty(networkCustomError.getMessage()) && (networkCustomError.getMessage().equalsIgnoreCase("410") || networkCustomError.getMessage().equalsIgnoreCase("401"))) {
            net.one97.paytm.utils.UvR31Td.uTIfLNK0(this, networkCustomError, EmailMobileActivity.class.getName(), getIntent().getExtras(), false);
        } else {
            if (networkCustomError.getMessage() == null || net.one97.paytm.utils.UvR31Td.ivfTYNl(this, networkCustomError)) {
                return;
            }
            runOnUiThread(new Runnable() { // from class: net.one97.paytm.QeEV5ji
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.ncaY0ovd(networkCustomError);
                }
            });
        }
    }

    public final HashMap hbAvDA5() {
        HashMap map = new HashMap();
        map.put("screen_name", getLocalClassName());
        return map;
    }

    public final void iQdQxA(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_verify_mob, (ViewGroup) null);
        final EditTextWithLabel editTextWithLabel = (EditTextWithLabel) viewInflate.findViewById(R.id.mobile);
        Button button = (Button) viewInflate.findViewById(R.id.button_cancel);
        Button button2 = (Button) viewInflate.findViewById(R.id.button_send_otp);
        final TextView textView = (TextView) viewInflate.findViewById(R.id.txt_error_msg);
        if (p497q7.Lx1jI.nuVNgEgU(str)) {
            editTextWithLabel.setText(str);
        }
        builder.setInverseBackgroundForced(true);
        builder.setCancelable(false);
        builder.setView(viewInflate);
        final AlertDialog alertDialogShow = builder.show();
        button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Sk4GIh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.eYV4OT(editTextWithLabel, textView, alertDialogShow, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.UhFXwfhx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogShow.dismiss();
            }
        });
    }

    public final CharSequence ii763sXT(String str) {
        String strQH1ZRC = qH1ZRC("(\\w+)(\\.\\w+)*@(\\w+\\.)(\\w+)(\\.\\w+)*", str);
        return Html.fromHtml(str.replaceFirst(strQH1ZRC, "<p dir=\"ltr\"><font color =\"#00baf2\"><a href=\"" + strQH1ZRC + "\">" + strQH1ZRC + "</a></font></p>"));
    }

    @Override // net.one97.paytm.EzDLb
    public void jAM6dcNA() {
        if (this.qOG2riO) {
            this.qOG2riO = false;
            this.b1ifR025 = false;
        }
    }

    public final void jm5yZfKh(CJRPhoneStatus cJRPhoneStatus) {
        if (!cJRPhoneStatus.isAvailable()) {
            p497q7.Lx1jI.iu8f9oI(this, "", this.pLwVUFgf.getString(R.string.mobile_already_registered_message, this.v89owQ.getUserDefaultInfo().getPhone()));
            this.jLPNJQ = false;
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.v8p4FNN, cJRPhoneStatus.getPhoneNo());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        String strNTsRtF9 = GTMLoader.pGHyP().nTsRtF9();
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        this.jLPNJQ = true;
        p601tl.LNd998w.aXYSYCVY(this, strNTsRtF9, this, mapZDWsfFRp, hbAvDA5(), CJRCommonNetworkCall.MethodType.PUT, jSONObject.toString(), new CJRUserInfo(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING).performNetworkRequest();
    }

    public void jpIDt() {
        String phone = this.cYUiV.getUserDefaultInfo().getPhone();
        this.v89owQ.getUserDefaultInfo().setPhone(phone);
        iQdQxA(phone);
    }

    public final void k1LND7E1(CJRMobileOtpStatus cJRMobileOtpStatus) {
        if (cJRMobileOtpStatus != null) {
            String status = cJRMobileOtpStatus.getStatus();
            String str = cJRMobileOtpStatus.getmResponseCode();
            String state = cJRMobileOtpStatus.getState();
            String message = cJRMobileOtpStatus.getMessage();
            if (status == null || !status.equalsIgnoreCase(this.dJso1)) {
                if (message == null || message.trim().length() <= 0) {
                    return;
                }
                k5jtefQd("", message);
                return;
            }
            if (str == null || str.trim().length() <= 0) {
                return;
            }
            if (str.equalsIgnoreCase("03")) {
                l67YuttP(null, state);
            } else if (str.equalsIgnoreCase("04")) {
                dtqdTx(state, null);
            }
        }
    }

    public final void k5jtefQd(String str, CharSequence charSequence) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_sucess_otp_dialog, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.dialog_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.sucess_msg);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.sucess_number);
        View viewFindViewById = viewInflate.findViewById(R.id.seperator);
        if (str == null || str.trim().length() <= 0) {
            textView.setVisibility(8);
            viewFindViewById.setVisibility(8);
        } else {
            textView.setText(str);
        }
        textView3.setVisibility(8);
        textView2.setText(charSequence);
        Button button = (Button) viewInflate.findViewById(R.id.btn_ok);
        button.setText(R.string.f3883ok);
        builder.setInverseBackgroundForced(true);
        builder.setCancelable(false);
        builder.setView(viewInflate);
        final AlertDialog alertDialogShow = builder.show();
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.MHwrO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.kizXFy(alertDialogShow, view);
            }
        });
        if (this.d2pAT) {
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.btnNegative);
            textView4.setVisibility(0);
            textView4.setText(getString(R.string.lbl_open_email_app));
            textView4.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.B7jyquGm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.eKMa02P(alertDialogShow, view);
                }
            });
        }
    }

    public final /* synthetic */ void kizXFy(AlertDialog alertDialog, View view) {
        alertDialog.dismiss();
        if (this.d2pAT) {
            this.d2pAT = false;
            tGEOvI2();
            finish();
        }
    }

    public final void l67YuttP(String str, String str2) {
        VX4rr vX4rr = this.fUgw8K;
        if (vX4rr != null && vX4rr.isShowing()) {
            this.fUgw8K.dismiss();
        }
        VX4rr vX4rr2 = new VX4rr(this, String.format(getString(R.string.profile_otp_new_msg_mobile_msg), this.v89owQ.getUserDefaultInfo().getPhone()), str2, str, this);
        this.fUgw8K = vX4rr2;
        vX4rr2.setCanceledOnTouchOutside(false);
        this.fUgw8K.show();
    }

    public final void lF33E(CJRMobileResendOtpStatus cJRMobileResendOtpStatus) {
        String str;
        VX4rr vX4rr;
        VX4rr vX4rr2;
        if (cJRMobileResendOtpStatus != null) {
            String status = cJRMobileResendOtpStatus.getStatus();
            String message = cJRMobileResendOtpStatus.getMessage();
            if (status == null || !status.equalsIgnoreCase(this.dJso1)) {
                if (message == null || message.trim().length() <= 0 || (str = this.wF4dOnYr) == null || str.trim().length() <= 0) {
                    return;
                }
                if (this.wF4dOnYr.equalsIgnoreCase(this.pShAnnp)) {
                    ZnYtB8l znYtB8l = this.n9X1Hwmn;
                    if (znYtB8l == null || !znYtB8l.isShowing()) {
                        return;
                    }
                    this.n9X1Hwmn.dUI84(true);
                    this.n9X1Hwmn.uYRSwDm(message);
                    return;
                }
                if (this.wF4dOnYr.equalsIgnoreCase("new") && (vX4rr = this.fUgw8K) != null && vX4rr.isShowing()) {
                    this.fUgw8K.dUI84(true);
                    this.fUgw8K.uTIfLNK0(message);
                    return;
                }
                return;
            }
            String str2 = this.wF4dOnYr;
            if (str2 == null || str2.trim().length() <= 0) {
                return;
            }
            if (this.wF4dOnYr.equalsIgnoreCase(this.pShAnnp)) {
                ZnYtB8l znYtB8l2 = this.n9X1Hwmn;
                if (znYtB8l2 == null || !znYtB8l2.isShowing()) {
                    return;
                }
                this.n9X1Hwmn.dUI84(true);
                this.n9X1Hwmn.yxejkub(message);
                if (cJRMobileResendOtpStatus.getmResponseCode() == null || !cJRMobileResendOtpStatus.getmResponseCode().equals("06") || cJRMobileResendOtpStatus.getState() == null) {
                    return;
                }
                this.n9X1Hwmn.osx7Pl0E(cJRMobileResendOtpStatus.getState());
                return;
            }
            if (this.wF4dOnYr.equalsIgnoreCase("new") && (vX4rr2 = this.fUgw8K) != null && vX4rr2.isShowing()) {
                this.fUgw8K.dUI84(true);
                this.fUgw8K.uYRSwDm(message);
                if (cJRMobileResendOtpStatus.getmResponseCode() == null || !cJRMobileResendOtpStatus.getmResponseCode().equals("06") || cJRMobileResendOtpStatus.getState() == null) {
                    return;
                }
                this.fUgw8K.osx7Pl0E(cJRMobileResendOtpStatus.getState());
            }
        }
    }

    public final void loUCr(CheckUserWallet checkUserWallet) {
        if (checkUserWallet == null || checkUserWallet.getStatus() == null) {
            return;
        }
        if (!checkUserWallet.getStatus().equalsIgnoreCase("success")) {
            if (TextUtils.isEmpty(checkUserWallet.getMessage())) {
                return;
            }
            p497q7.Lx1jI.iu8f9oI(this, getString(R.string.error), checkUserWallet.getMessage());
        } else {
            if (checkUserWallet.getResponseCode() == null || !checkUserWallet.getResponseCode().equalsIgnoreCase(WebLogin.RESPONSE_CODE_SUCCESS) || checkUserWallet.getWalletType() == null || !checkUserWallet.getWalletType().equalsIgnoreCase("prime")) {
                return;
            }
            p416ng.AAnYcst aAnYcstZDWsfFRp = p416ng.AAnYcst.zDWsfFRp(this);
            aAnYcstZDWsfFRp.setTitle((CharSequence) null);
            aAnYcstZDWsfFRp.setCancelable(false);
            aAnYcstZDWsfFRp.dUI84(checkUserWallet.getMessage());
            aAnYcstZDWsfFRp.osx7Pl0E(-1, getString(R.string.dialog_continue), new RFQ3AA8(aAnYcstZDWsfFRp));
            aAnYcstZDWsfFRp.osx7Pl0E(-2, getString(R.string.cancel), new LNd998w(aAnYcstZDWsfFRp));
            aAnYcstZDWsfFRp.show();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[Catch: JSONException -> 0x001d, TRY_LEAVE, TryCatch #0 {JSONException -> 0x001d, blocks: (B:7:0x0017, B:11:0x0022), top: B:21:0x0017 }] */
    public final void mEx3H(String str, String str2) {
        String strPCNha = GTMLoader.pGHyP().pCNha();
        if (TextUtils.isEmpty(strPCNha)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put(this.sKXAQ1t, str);
                if (str2 != null) {
                    jSONObject.put("type", str2);
                }
            } catch (JSONException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        } else if (str2 != null) {
            jSONObject.put("type", str2);
        }
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        mapZDWsfFRp.put(this.nQhc4EwB, net.one97.paytm.utils.O0DWnU.oZ7qYn(this));
        this.mMP995 = true;
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strPCNha, this, mapZDWsfFRp, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRMobileResendOtpStatus(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    @Override // net.one97.paytm.PxxW8Q1
    public void mbqfW(String str) {
        String userId = this.cYUiV.getUserId();
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        zqnm7T(str, userId);
    }

    public final /* synthetic */ void nZA6mbkU(CJRUserInfoV2 cJRUserInfoV2, DialogInterface dialogInterface, int i10) {
        ymaVJO(cJRUserInfoV2);
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void ncaY0ovd(NetworkCustomError networkCustomError) {
        if (networkCustomError != null) {
            if (networkCustomError.getMessage() != null && networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
                p497q7.Lx1jI.dalcauvV(this, networkCustomError.getUrl(), String.valueOf(networkCustomError.getStatusCode()));
                return;
            }
            if (networkCustomError.getMessage() == null || networkCustomError.getAlertMessage() == null) {
                return;
            }
            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.network_error_heading), getResources().getString(R.string.network_error_message) + " " + networkCustomError.getUrl());
        }
    }

    public void ngYtJ1cC() {
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.eszJ2B0a(getApplicationContext()).uTIfLNK0(new N1vNRFSd(), this.jMJwZ, this.uvpAZ);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033 A[Catch: Exception -> 0x001d, TRY_LEAVE, TryCatch #0 {Exception -> 0x001d, blocks: (B:7:0x0017, B:11:0x0022, B:13:0x002c, B:15:0x0033), top: B:25:0x0017 }] */
    public final void nixfT0(String str, String str2, String str3) {
        String strTLvuDX9 = GTMLoader.pGHyP().tLvuDX9();
        if (TextUtils.isEmpty(strTLvuDX9)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (str2 != null) {
            try {
                jSONObject.put(this.sKXAQ1t, str2);
                if (str != null && str.trim().length() > 0) {
                    jSONObject.put("currentPhoneOtp", str);
                }
                if (str3 != null) {
                    jSONObject.put("updatedPhoneOtp", str3);
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        } else {
            if (str != null) {
                jSONObject.put("currentPhoneOtp", str);
            }
            if (str3 != null) {
                jSONObject.put("updatedPhoneOtp", str3);
            }
        }
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        mapZDWsfFRp.put(this.nQhc4EwB, net.one97.paytm.utils.O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strTLvuDX9, this, mapZDWsfFRp, hbAvDA5(), CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRValidateMobileOtpStatus(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final void oBgel(CJRValidateMobileOtpStatus cJRValidateMobileOtpStatus) {
        if (cJRValidateMobileOtpStatus != null) {
            String status = cJRValidateMobileOtpStatus.getStatus();
            String str = cJRValidateMobileOtpStatus.getmResponseCode();
            String message = cJRValidateMobileOtpStatus.getMessage();
            if (status != null && status.equalsIgnoreCase(this.dJso1)) {
                VX4rr vX4rr = this.fUgw8K;
                if (vX4rr != null && vX4rr.isShowing()) {
                    this.fUgw8K.dismiss();
                }
                if (str != null && str.equals("05")) {
                    if (TextUtils.isEmpty(message)) {
                        return;
                    }
                    aDAs2Wj(getResources().getString(R.string.there_you_go), p497q7.SFMiYa.MOBILE_OTP_SUCCESS_MSG, this.v89owQ.getUserDefaultInfo().getPhone());
                    xdu68();
                    return;
                }
                if (str == null || !str.equals("06")) {
                    return;
                }
                p416ng.AAnYcst aAnYcstZDWsfFRp = p416ng.AAnYcst.zDWsfFRp(this);
                aAnYcstZDWsfFRp.oZ7qYn(getString(R.string.merge_mobile_verified));
                aAnYcstZDWsfFRp.dUI84(getString(R.string.merge_account_verified));
                aAnYcstZDWsfFRp.osx7Pl0E(-1, getString(R.string.yes_i_did), new W7Cnq5(aAnYcstZDWsfFRp, cJRValidateMobileOtpStatus));
                aAnYcstZDWsfFRp.osx7Pl0E(-2, getString(R.string.no_i_didnt), new GU39Hcg());
                aAnYcstZDWsfFRp.show();
                return;
            }
            if (status == null || !status.equalsIgnoreCase("failure") || str == null || str.trim().length() <= 0) {
                return;
            }
            if (str.equalsIgnoreCase("772")) {
                VX4rr vX4rr2 = this.fUgw8K;
                if (vX4rr2 == null || !vX4rr2.isShowing()) {
                    return;
                }
                this.fUgw8K.oZ7qYn(true);
                this.fUgw8K.uTIfLNK0(message);
                return;
            }
            if (str.equalsIgnoreCase("771")) {
                VX4rr vX4rr3 = this.fUgw8K;
                if (vX4rr3 != null && vX4rr3.isShowing()) {
                    this.fUgw8K.dismiss();
                }
                dtqdTx(this.v5dmPkk, message);
                return;
            }
            VX4rr vX4rr4 = this.fUgw8K;
            if (vX4rr4 == null || !vX4rr4.isShowing()) {
                return;
            }
            this.fUgw8K.oZ7qYn(true);
            this.fUgw8K.uTIfLNK0(message);
        }
    }

    public final void oTNo2(final CJRUserInfoV2 cJRUserInfoV2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setMessage(R.string.upi_change_mobile_msg);
        builder.setPositiveButton(R.string.continue_text, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.IGWlX
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.njNibPNp.nZA6mbkU(cJRUserInfoV2, dialogInterface, i10);
            }
        });
        builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.Wl27nX2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        });
        builder.show();
    }

    public void oXeC8(String str) {
        this.v89owQ.getUserDefaultInfo().setEmail(str);
        wfoNLtWI(str);
    }

    public final void oXxpXY(CJRValidateEmailOtpStatus cJRValidateEmailOtpStatus) {
        AL02fFI aL02fFI;
        if (cJRValidateEmailOtpStatus != null) {
            String status = cJRValidateEmailOtpStatus.getStatus();
            String str = cJRValidateEmailOtpStatus.getmResponseCode();
            String message = cJRValidateEmailOtpStatus.getMessage();
            if (status == null || status.trim().length() <= 0) {
                return;
            }
            if (!status.equalsIgnoreCase(this.dJso1)) {
                if (message == null || message.trim().length() <= 0 || (aL02fFI = this.e6J7pX) == null || !aL02fFI.isShowing()) {
                    return;
                }
                this.e6J7pX.uTIfLNK0(message);
                this.e6J7pX.dUI84(true);
                return;
            }
            if (message == null || message.trim().length() <= 0) {
                return;
            }
            AL02fFI aL02fFI2 = this.e6J7pX;
            if (aL02fFI2 != null && aL02fFI2.isShowing()) {
                this.e6J7pX.dismiss();
            }
            if (str == null || !str.equalsIgnoreCase("05")) {
                String string = getResources().getString(R.string.profile_verify_email_msg);
                CharSequence charSequenceIi763sXT = ii763sXT(message);
                this.d2pAT = true;
                k5jtefQd(string, charSequenceIi763sXT);
                return;
            }
            String string2 = getResources().getString(R.string.profile_check_email_msg);
            if (TextUtils.isEmpty(message)) {
                return;
            }
            CharSequence charSequenceIi763sXT2 = ii763sXT(message);
            this.d2pAT = true;
            k5jtefQd(string2, charSequenceIi763sXT2);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1094 && i11 == -1 && intent != null) {
            this.kZTVc.setText(((Credential) intent.getParcelableExtra("com.google.android.gms.credentials.Credential")).egsKh());
            try {
                this.kZTVc.setSelection(this.kZTVc.getText().length());
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (isFinishing()) {
            return;
        }
        if (iJRPaytmDataModel instanceof CJRUserInfo) {
            CJRUserInfo cJRUserInfo = (CJRUserInfo) iJRPaytmDataModel;
            if (!rezJjFJo(cJRUserInfo)) {
                p497q7.Lx1jI.iu8f9oI(this, cJRUserInfo.getStatus(), cJRUserInfo.getMessage());
                return;
            }
            this.cYUiV = net.one97.paytm.utils.PGzD6265.oZ7qYn(cJRUserInfo);
            net.one97.paytm.utils.PGzD6265.gA0EO(cJRUserInfo, this);
            if (this.qOG2riO) {
                p497q7.Lx1jI.iu8f9oI(this, "", this.pLwVUFgf.getString(R.string.msg_verification_link_sent));
                this.qOG2riO = false;
            } else {
                k5jtefQd("", getResources().getString(R.string.profile_info_update_message));
                OauthModule.uTIfLNK0().resetSimChangedPromptAttributes(this);
            }
            net.one97.paytm.utils.PGzD6265.gA0EO(cJRUserInfo, this);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRPhoneStatus) {
            jm5yZfKh((CJRPhoneStatus) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRStatus) {
            CJRStatus cJRStatus = (CJRStatus) iJRPaytmDataModel;
            if (cJRStatus != null) {
                String status = cJRStatus.getStatus();
                String string = getResources().getString(R.string.profile_verification_link_send_message);
                cJRStatus.getmResponseCode();
                if (status != null && status.trim().length() > 0 && status.equalsIgnoreCase(this.dJso1)) {
                    k5jtefQd("", string);
                    return;
                } else if (cJRStatus.getError() == null || cJRStatus.getError().trim().length() <= 0) {
                    k5jtefQd("", getResources().getString(R.string.profile_something_went_wrong_message));
                    return;
                } else {
                    k5jtefQd("", cJRStatus.getError());
                    return;
                }
            }
            return;
        }
        if (iJRPaytmDataModel instanceof CJREmailOtpStatus) {
            bPMWP();
            ut8kMkOs((CJREmailOtpStatus) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRValidateEmailOtpStatus) {
            bPMWP();
            oXxpXY((CJRValidateEmailOtpStatus) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJREmailResendOtpStatus) {
            bPMWP();
            ekiPo((CJREmailResendOtpStatus) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRMobileOtpStatus) {
            bPMWP();
            k1LND7E1((CJRMobileOtpStatus) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRMobileResendOtpStatus) {
            lF33E((CJRMobileResendOtpStatus) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRValidateMobileOtpStatus) {
            oBgel((CJRValidateMobileOtpStatus) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJROTPStatus) {
            zECWbFJ((CJROTPStatus) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRGetOTP) {
            bPMWP();
            catQJwg((CJRGetOTP) iJRPaytmDataModel);
        } else if (iJRPaytmDataModel instanceof CJRGetValidateResendOTP) {
            bPMWP();
            fNlKEW8((CJRGetValidateResendOTP) iJRPaytmDataModel);
        } else if (iJRPaytmDataModel instanceof CheckUserWallet) {
            removeProgressDialog();
            loUCr((CheckUserWallet) iJRPaytmDataModel);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        tGEOvI2();
        finish();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.widget.EditView.AAnYcst
    public void onEditViewClick(View view) {
        super.onEditViewClick(view);
        CJRUserInfoV2 cJRUserInfoV2 = new CJRUserInfoV2();
        CJRUserDefaultInfo cJRUserDefaultInfo = new CJRUserDefaultInfo();
        cJRUserInfoV2.setUserDefaultInfo(cJRUserDefaultInfo);
        if (!this.x7Pg0Y.equalsIgnoreCase(this.v8p4FNN)) {
            if (!this.x7Pg0Y.equalsIgnoreCase(this.xcLzV)) {
                tGEOvI2();
                finish();
                return;
            } else if (!p497q7.Lx1jI.rFPiQv6(this.kZTVc.getText().toString(), this, false)) {
                k5jtefQd("", this.pLwVUFgf.getString(R.string.invalid_email_id_message));
                return;
            } else {
                cJRUserDefaultInfo.setEmail(this.kZTVc.getText().toString());
                xUx1Ru(cJRUserInfoV2);
                return;
            }
        }
        if (!p497q7.Lx1jI.xh7Miikf(this.cb8NZGY.getText().toString(), this, false)) {
            k5jtefQd("", this.pLwVUFgf.getString(R.string.invalid_mobile_message));
            return;
        }
        cJRUserDefaultInfo.setPhone(this.cb8NZGY.getText().toString());
        if (!zQo6G()) {
            b2Rm3GCi(cJRUserInfoV2);
        } else if (cJRUserInfoV2.getUserDefaultInfo().getPhone().equals(this.cYUiV.getUserDefaultInfo().getPhone())) {
            onBackPressed();
        } else {
            oTNo2(cJRUserInfoV2);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        qg4zObi(this);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setSearchButtonVisibility(false);
        setNotificationViewVisibility(false);
        iKLSkMU1(getResources().getString(R.string.save));
        dUMDR3(p497q7.LNd998w.f4bPf(this) * 2);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // net.one97.paytm.utils.BcXKTU
    public void onSmsReceived(String str, String str2) {
        String strG6RGH0;
        String strG6RGH1;
        String strG6RGH2;
        if (isFinishing()) {
            return;
        }
        ZnYtB8l znYtB8l = this.n9X1Hwmn;
        if (znYtB8l != null && znYtB8l.isShowing() && (strG6RGH2 = p497q7.Lx1jI.g6RGH0(str, str2)) != null) {
            this.n9X1Hwmn.uTIfLNK0(strG6RGH2);
            ujRx4Hw0();
        }
        AL02fFI aL02fFI = this.e6J7pX;
        if (aL02fFI != null && aL02fFI.isShowing() && (strG6RGH1 = p497q7.Lx1jI.g6RGH0(str, str2)) != null) {
            this.e6J7pX.q1ORKN(strG6RGH1);
            ujRx4Hw0();
        }
        Db8eU7XV db8eU7XV = this.vuQglJb;
        if (db8eU7XV == null || !db8eU7XV.isShowing() || (strG6RGH0 = p497q7.Lx1jI.g6RGH0(str, str2)) == null) {
            return;
        }
        this.vuQglJb.zPJpxWz(strG6RGH0);
        ujRx4Hw0();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        ujRx4Hw0();
        super.onStop();
    }

    @Override // net.one97.paytm.SiyNFU
    public void pwNLHN6(String str) {
        String str2 = this.pShAnnp;
        this.wF4dOnYr = str2;
        mEx3H(str, str2);
    }

    public final void qg4zObi(Activity activity) {
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(activity, "android.permission.RECEIVE_SMS") != 0) {
            com.paytm.utility.permission.VVpVRy.oZ7qYn(this, "android.permission.RECEIVE_SMS", true, com.paytm.utility.permission.VVpVRy.MY3jR.SMS, Ac.RFQ3AA8.GTM_VERTICLE_OATH, EmailMobileActivity.class.getSimpleName(), null, new MY3jR());
        }
    }

    @Override // net.one97.paytm.EzDLb
    public void rOicYIrx(String str) {
        rnrPz2FW(str);
    }

    public final void rVUZ0kT() {
        String strRrOpSI = GTMLoader.pGHyP().rrOpSI();
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.i1TWm, this.cYUiV.getUserId());
            jSONObject.put(this.xcLzV, this.cYUiV.getUserDefaultInfo().getEmail());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strRrOpSI, this, mapZDWsfFRp, hbAvDA5(), CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRStatus(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final boolean rezJjFJo(CJRUserInfo cJRUserInfo) {
        return (cJRUserInfo == null || cJRUserInfo.getStatus() == null || cJRUserInfo.getHttpCode() != 200) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 A[Catch: JSONException -> 0x001f, TRY_LEAVE, TryCatch #0 {JSONException -> 0x001f, blocks: (B:7:0x0019, B:11:0x0024), top: B:21:0x0019 }] */
    public final void rnrPz2FW(String str) {
        String strPCNha = GTMLoader.pGHyP().pCNha();
        if (TextUtils.isEmpty(strPCNha)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String str2 = this.pShAnnp;
        if (str != null) {
            try {
                jSONObject.put(this.sKXAQ1t, str);
                if (str2 != null) {
                    jSONObject.put("type", str2);
                }
            } catch (JSONException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        } else if (str2 != null) {
            jSONObject.put("type", str2);
        }
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        mapZDWsfFRp.put(this.nQhc4EwB, net.one97.paytm.utils.O0DWnU.oZ7qYn(this));
        this.mMP995 = true;
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strPCNha, this, mapZDWsfFRp, hbAvDA5(), CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJREmailResendOtpStatus(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final /* synthetic */ void sxFvHXY(CustomEditText customEditText, TextView textView, AlertDialog alertDialog, View view) {
        String text = customEditText.getText();
        if (text.trim().length() == 0) {
            textView.setVisibility(0);
            textView.setText(this.pLwVUFgf.getString(R.string.invalid_email_id_message));
            return;
        }
        alertDialog.dismiss();
        if (text.equals(this.cYUiV.getUserDefaultInfo().getEmail())) {
            rVUZ0kT();
        } else {
            eLTtT(text);
        }
    }

    public void tGEOvI2() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            inputMethodManager.hideSoftInputFromWindow(this.cb8NZGY.getWindowToken(), 0);
            inputMethodManager.hideSoftInputFromWindow(this.kZTVc.getWindowToken(), 0);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void ut8kMkOs(CJREmailOtpStatus cJREmailOtpStatus) {
        if (cJREmailOtpStatus != null) {
            String status = cJREmailOtpStatus.getStatus();
            String str = cJREmailOtpStatus.getmResponseCode();
            String state = cJREmailOtpStatus.getState();
            String message = cJREmailOtpStatus.getMessage();
            if (status == null || status.trim().length() <= 0) {
                return;
            }
            if (!status.equalsIgnoreCase(this.dJso1)) {
                if (message == null || message.trim().length() <= 0) {
                    return;
                }
                k5jtefQd("", message);
                return;
            }
            if (str == null || !str.equalsIgnoreCase(WebLogin.RESPONSE_CODE_SUCCESS)) {
                if (str == null || !str.equalsIgnoreCase("02") || state == null || state.trim().length() <= 0) {
                    return;
                }
                verQq(state);
                return;
            }
            if (message == null || message.trim().length() <= 0) {
                return;
            }
            AL02fFI aL02fFI = this.e6J7pX;
            if (aL02fFI != null && aL02fFI.isShowing()) {
                this.e6J7pX.dismiss();
            }
            k5jtefQd("", message);
        }
    }

    public final void verQq(String str) {
        AL02fFI aL02fFI = this.e6J7pX;
        if (aL02fFI != null && aL02fFI.isShowing()) {
            this.e6J7pX.dismiss();
        }
        AL02fFI aL02fFI2 = new AL02fFI(this, getResources().getString(R.string.update_email__mobile_otp) + " " + this.cYUiV.getUserDefaultInfo().getPhone(), str, this);
        this.e6J7pX = aL02fFI2;
        aL02fFI2.setCanceledOnTouchOutside(false);
        this.e6J7pX.show();
    }

    public final void wPmIc(CJRUserInfoV2 cJRUserInfoV2) {
        if (!this.p6iT88D) {
            this.p6iT88D = true;
        }
        this.cYUiV = cJRUserInfoV2;
        if (cJRUserInfoV2 != null) {
            net.one97.paytm.utils.PGzD6265.fk0tr(cJRUserInfoV2, this);
        }
    }

    public final void wfoNLtWI(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_verify_email, (ViewGroup) null);
        final CustomEditText customEditText = (CustomEditText) viewInflate.findViewById(R.id.email);
        Button button = (Button) viewInflate.findViewById(R.id.button_cancel);
        Button button2 = (Button) viewInflate.findViewById(R.id.button_send_link);
        final TextView textView = (TextView) viewInflate.findViewById(R.id.txt_error_msg);
        if (p497q7.Lx1jI.rFPiQv6(str, this, false)) {
            customEditText.setText(str);
        }
        builder.setInverseBackgroundForced(true);
        builder.setCancelable(false);
        builder.setView(viewInflate);
        final AlertDialog alertDialogShow = builder.show();
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.S104V
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogShow.dismiss();
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Xad7syi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.sxFvHXY(customEditText, textView, alertDialogShow, view);
            }
        });
    }

    @Override // net.one97.paytm.I8loLBkM
    public void wsnPLH(String str) {
        this.wF4dOnYr = "new";
        mEx3H(str, "new");
    }

    @Override // net.one97.paytm.I8loLBkM
    public void xAepMXB(String str, String str2, String str3) {
        nixfT0(str, str3, str2);
    }

    public final void xUx1Ru(CJRUserInfoV2 cJRUserInfoV2) {
        this.v89owQ = cJRUserInfoV2;
        String email = cJRUserInfoV2.getUserDefaultInfo().getEmail();
        if (!email.equals(this.cYUiV.getUserDefaultInfo().getEmail())) {
            this.t6vEnjR = true;
        }
        if (!this.t6vEnjR) {
            onBackPressed();
        } else {
            this.t6vEnjR = false;
            eLTtT(email);
        }
    }

    public final void xdu68() {
        p497q7.LNd998w.rCZ0V("Profile OTP", "user info api call");
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, GTMLoader.pGHyP().rJZoEBN() + net.one97.paytm.utils.KeEzd6Yp.eszJ2B0a(), new HicDZW(), net.one97.paytm.utils.O0DWnU.ivfTYNl(this), hbAvDA5(), CJRCommonNetworkCall.MethodType.GET, null, new CJRUserInfoV2(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final void y2LsG() {
        this.lMYBjm1Z = getIntent().getStringExtra("mobileNumber");
        this.yTL1Gt.setVisibility(0);
        this.w8CBmK.setVisibility(8);
        this.cb8NZGY.requestFocus();
        getWindow().setSoftInputMode(4);
        if (p497q7.Lx1jI.nuVNgEgU(this.lMYBjm1Z)) {
            this.cb8NZGY.setText(this.lMYBjm1Z);
        }
        try {
            this.cb8NZGY.setSelection(this.cb8NZGY.getText().length());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        this.vdTItb1.setOnClickListener(new AAnYcst());
    }

    public final void yfybksym() {
        String strPXVfQS = GTMLoader.pGHyP().pXVfQS();
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.i1TWm, this.cYUiV.getUserId());
            jSONObject.put(this.gYrer6, this.cYUiV.getUserDefaultInfo().getPhone());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strPXVfQS, this, mapZDWsfFRp, hbAvDA5(), CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRGetValidateResendOTP(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final /* synthetic */ void yhZm6(View view) {
        this.kZTVc.setText("");
    }

    public final void ymaVJO(CJRUserInfoV2 cJRUserInfoV2) {
        net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(this);
        showProgressDialog(this, getString(R.string.upi_deleting_profile));
        if (hicDZWOZ7qYn != null) {
            hicDZWOZ7qYn.uTIfLNK0(new XbU7b(cJRUserInfoV2), this.jMJwZ, this.uvpAZ, true);
        }
    }

    public final void zECWbFJ(CJROTPStatus cJROTPStatus) {
        if (cJROTPStatus != null) {
            if ("SUCCESS".equalsIgnoreCase(cJROTPStatus.getStatus())) {
                Db8eU7XV db8eU7XV = this.vuQglJb;
                if (db8eU7XV != null && db8eU7XV.isShowing()) {
                    this.vuQglJb.dismiss();
                }
                cHqesYC();
                k5jtefQd("", this.pLwVUFgf.getString(R.string.msg_mobile_verified));
                return;
            }
            Db8eU7XV db8eU7XV2 = this.vuQglJb;
            if (db8eU7XV2 == null || !db8eU7XV2.isShowing()) {
                return;
            }
            this.vuQglJb.qLLw0g(cJROTPStatus.getErrorMsg());
            this.vuQglJb.ivfTYNl(true);
        }
    }

    public final void zHXKq7() {
        Db8eU7XV db8eU7XV = this.vuQglJb;
        if (db8eU7XV != null && db8eU7XV.isShowing()) {
            this.vuQglJb.dismiss();
        }
        Db8eU7XV db8eU7XV2 = new Db8eU7XV(this, getResources().getString(R.string.profile_otp_msg), this);
        this.vuQglJb = db8eU7XV2;
        db8eU7XV2.setCanceledOnTouchOutside(true);
        this.vuQglJb.show();
    }

    public boolean zQo6G() {
        return Zj.GU39Hcg.mTWLV().rtsRj().eImdmIyv(getApplicationContext());
    }

    public final void zqnm7T(String str, String str2) {
        String strKwniG = GTMLoader.pGHyP().kwniG();
        Map mapZDWsfFRp = net.one97.paytm.utils.O0DWnU.zDWsfFRp(this);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.i1TWm, str2);
            jSONObject.put("otp", str);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strKwniG, this, mapZDWsfFRp, hbAvDA5(), CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJROTPStatus(), CJRCommonNetworkCall.VerticalId.AUTH, CJRCommonNetworkCall.UserFacing.USER_FACING);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(8192, 8192);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content_frame);
        this.dNE3s = frameLayout;
        frameLayout.addView(getLayoutInflater().inflate(R.layout.fragment_profile_email, (ViewGroup) null));
        CJRUserDefaultInfo cJRUserDefaultInfo = new CJRUserDefaultInfo();
        CJRUserInfoV2 cJRUserInfoV2 = new CJRUserInfoV2();
        this.v89owQ = cJRUserInfoV2;
        cJRUserInfoV2.setUserDefaultInfo(cJRUserDefaultInfo);
        this.pLwVUFgf = getResources();
        this.cYUiV = new CJRUserInfoV2();
        utI2b6(false);
        qfNLGfG(true);
        iKLSkMU1(getResources().getString(R.string.save));
        dUMDR3(p497q7.LNd998w.f4bPf(this) * 2);
        this.pLwVUFgf = getResources();
        this.x7Pg0Y = getIntent().getStringExtra(p497q7.SFMiYa.MOBILE_EMAIL_FLAG);
        this.cYUiV = (CJRUserInfoV2) getIntent().getExtras().getSerializable("extra_home_data");
        this.cb8NZGY = (AppCompatEditText) findViewById(R.id.new_mobile);
        this.kZTVc = (AppCompatEditText) findViewById(R.id.new_email);
        float fF4bPf = p497q7.LNd998w.f4bPf(this);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.table_row_1);
        this.w8CBmK = relativeLayout;
        int i10 = (int) (((double) fF4bPf) * 2.5d);
        relativeLayout.getLayoutParams().height = i10;
        int i11 = ((int) fF4bPf) / 2;
        this.w8CBmK.setPadding(i11, 0, i11, 0);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.table_row_2);
        this.yTL1Gt = relativeLayout2;
        relativeLayout2.getLayoutParams().height = i10;
        this.yTL1Gt.setPadding(i11, 0, i11, 0);
        this.gCEutX = (LinearLayout) findViewById(R.id.lyt_verify_mobile);
        this.fuOP47Cb = (LinearLayout) findViewById(R.id.lyt_verify_email);
        this.j22Ow9vN = (TextView) findViewById(R.id.text_verify_mobile);
        this.rpQQ1bZ = (ImageView) findViewById(R.id.img_verify_mobile);
        this.vdTItb1 = (ImageView) findViewById(R.id.cross_button_mobile);
        this.cVvgdo = (ImageView) findViewById(R.id.cross_button_email);
        ngYtJ1cC();
        if (this.x7Pg0Y.equalsIgnoreCase(this.v8p4FNN)) {
            setTitle(this.pLwVUFgf.getString(R.string.mobile_no));
            this.cVvgdo.setVisibility(8);
            this.vdTItb1.setVisibility(0);
            String stringExtra = getIntent().getStringExtra(p497q7.SFMiYa.VERIFY_MOBILE_EMAIL);
            this.xKNXp = stringExtra;
            if (stringExtra != null && stringExtra.equalsIgnoreCase(this.v8p4FNN)) {
                jpIDt();
                return;
            }
            String str = this.xKNXp;
            if (str != null && str.equalsIgnoreCase("mobileadd")) {
                iKLSkMU1(getResources().getString(R.string.save));
                y2LsG();
                return;
            } else {
                y2LsG();
                return;
            }
        }
        if (this.x7Pg0Y.equalsIgnoreCase(this.xcLzV)) {
            this.cVvgdo.setVisibility(0);
            this.vdTItb1.setVisibility(8);
            setTitle(this.pLwVUFgf.getString(R.string.email));
            this.fhDfH = getIntent().getStringExtra("email");
            String stringExtra2 = getIntent().getStringExtra(p497q7.SFMiYa.VERIFY_MOBILE_EMAIL);
            this.xKNXp = stringExtra2;
            if (stringExtra2 != null && stringExtra2.equalsIgnoreCase(this.xcLzV)) {
                oXeC8(this.fhDfH);
                return;
            }
            String str2 = this.xKNXp;
            if (str2 != null && str2.equalsIgnoreCase(lLImZ.PBpivTocurqk)) {
                iKLSkMU1(getResources().getString(R.string.save));
                h8vFiYqL();
            } else {
                h8vFiYqL();
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements View.OnClickListener {
        public GU39Hcg() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd == null || !"401".equalsIgnoreCase(n1vNRFSd.getMessage())) {
                return;
            }
            net.one97.paytm.utils.UvR31Td.uTIfLNK0(EmailMobileActivity.this, n1vNRFSd, EmailMobileActivity.class.getName(), EmailMobileActivity.this.getIntent().getExtras(), false);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends com.paytm.utility.permission.JQAVH {
        public MY3jR() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
        }
    }
}
