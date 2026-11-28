package com.travel.train.utils;

import Z1.RXa.UMYqOM;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.utility.RoboTextView;
import com.travel.train.helper.CJRSmsReceiver;
import com.travel.train.model.CJRIRCTCUserStatus;
import com.travel.train.model.CJRIRCTCuserId;
import com.travel.train.model.CJRNewErrorFormat;
import com.travel.train.model.CJRTrainForgotPassword;
import com.travel.train.model.CJRTrainForgotUserId;
import com.travel.train.model.CJRTrainResendOTP;
import com.travel.train.model.CJRTrainVerifyOTP;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.IJQvNt;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class N1vNRFSd implements View.OnClickListener, L9.AAnYcst, PaytmCommonApiListener, K9.MY3jR.InterfaceC0105MY3jR {
    public ScrollView aunfN;
    public TextView bBHqyf;
    public ProgressDialog c7YX1WU9;
    public ImageView cOkM2;
    public LinearLayout cYUiV;
    public TextView ca3iT;
    public RelativeLayout dNE3s;
    public TextView dUMDR3;
    public RelativeLayout e6J7pX;
    public View egwiL;
    public EditText fdmP9GD;
    public final FragmentManager fhDfH;
    public View fuOP47Cb;
    public Bv3FS gCEutX;
    public RelativeLayout gWHlGdCk;
    public RelativeLayout gmzPK;
    public LottieAnimationView gzG2nSGx;
    public TextView hPPIn;
    public TextView i2VlO;
    public TextView iAc5tE;
    public LinearLayout iKLSkMU1;
    public final boolean j22Ow9vN;
    public TextView jG3Kcwxd;
    public Dialog jac3rpKK;
    public TextView jjhZYMmG;
    public TextView kEFka3;
    public RoboTextView kTQyJgB;
    public String lMYBjm1Z;
    public ImageView lw3QOa;
    public LinearLayout lxTJQA;
    public String mMP995;
    public TextView mmRtg;
    public ConstraintLayout n9X1Hwmn;
    public TextView nhkrxQ;
    public final Activity njNibPNp;
    public RelativeLayout pLwVUFgf;
    public View pl7gz;
    public RelativeLayout pz7TsV;
    public TextView qIFPdAS;
    public TextInputLayout qLTwSRg;
    public String qOG2riO;
    public LinearLayout qfNLGfG;
    public TextView rIHX3;
    public RelativeLayout rNBr2J6;
    public EditText rVVCuD;
    public HorizontalScrollView rpQQ1bZ;
    public ImageView sRtu3PUY;
    public ImageView t6vEnjR;
    public View tEbMphw;
    public final Lx1jI tsE7SX;
    public LinearLayout unpHX;
    public TextView utI2b6;
    public String v5dmPkk;
    public final boolean v89owQ;
    public String vo5p9AUA;
    public EditText vskcqLTQ;
    public CJRSmsReceiver vzUOf;
    public RoboTextView w8CBmK;
    public LinearLayout x7Pg0Y;
    public TextView xDFeab8G;
    public RoboTextView xINpNt2d;
    public LinearLayout xKNXp;
    public TextView xnFvJEz;
    public RoboTextView yTL1Gt;
    public ImageView ytgMq;
    public EditText zYD7SXW6;
    public TextView zigsCJW;
    public final int pJRO5 = 0;
    public boolean fUgw8K = false;
    public boolean vuQglJb = false;
    public boolean iSYsk6K = false;
    public int p6iT88D = 0;
    public int wF4dOnYr = 0;
    public ArrayList b1ifR025 = new ArrayList();
    public TextWatcher jLPNJQ = new LNd998w();
    public TextWatcher x1WJE9FH = new C1303N1vNRFSd();
    public TextWatcher vdTItb1 = new XbU7b();
    public TextWatcher cVvgdo = new W7Cnq5();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ RelativeLayout njNibPNp;
        public final /* synthetic */ CJRIRCTCuserId vo5p9AUA;

        public AAnYcst(RelativeLayout relativeLayout, CJRIRCTCuserId cJRIRCTCuserId, int i10) {
            this.njNibPNp = relativeLayout;
            this.vo5p9AUA = cJRIRCTCuserId;
            this.gmzPK = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.setBackgroundResource(F9.LNd998w.pre_t_train_train_alternate_class_bg_selected);
            if (N1vNRFSd.this.zYD7SXW6 != null) {
                N1vNRFSd.this.zYD7SXW6.setText(this.vo5p9AUA.getmUserId());
            }
            for (int i10 = 0; i10 < N1vNRFSd.this.b1ifR025.size(); i10++) {
                RelativeLayout relativeLayout = (RelativeLayout) ((View) N1vNRFSd.this.b1ifR025.get(i10)).findViewById(F9.N1vNRFSd.parent_lyt);
                if (i10 != this.gmzPK) {
                    relativeLayout.setBackgroundResource(F9.LNd998w.pre_t_train_train_search_class_border_drawable);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Bv3FS {
        BOTH_PENDING,
        EMAIL_PENDING,
        MOBILE_PENDING
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements View.OnClickListener {
        public GU39Hcg() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (N1vNRFSd.this.jac3rpKK == null || !N1vNRFSd.this.jac3rpKK.isShowing()) {
                return;
            }
            CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), N1vNRFSd.this.zYD7SXW6.getText().toString(), com.travel.train.utils.W7Cnq5.eLbhX59K(), N1vNRFSd.this.v5dmPkk, N1vNRFSd.this.mMP995, com.travel.train.utils.W7Cnq5.osx7Pl0E(), CJRTrainUtils.sMxPLer(), null, null, "create_irctc_account_irctc_account_successfully_created_popup_continue_clicked", "/trains/traveller-details", N1vNRFSd.this.njNibPNp, CJRTrainUtils.oyaOvpOs(N1vNRFSd.this.njNibPNp));
            N1vNRFSd.this.jac3rpKK.dismiss();
            N1vNRFSd.this.fIz14cTt();
            if (N1vNRFSd.this.tsE7SX != null) {
                N1vNRFSd.this.tsE7SX.elpzZmY();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class HicDZW {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bv3FS.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Bv3FS.BOTH_PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Bv3FS.EMAIL_PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Bv3FS.MOBILE_PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH extends ClickableSpan {
        public String njNibPNp;

        public JQAVH(String str) {
            this.njNibPNp = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.njNibPNp.equalsIgnoreCase(N1vNRFSd.this.njNibPNp.getString(F9.W7Cnq5.click_here_text));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(N1vNRFSd.this.njNibPNp.getResources().getColor(F9.AAnYcst.paytm_blue));
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface Lx1jI {
        void elpzZmY();

        void onCancelClick();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            N1vNRFSd.this.rpQQ1bZ.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            N1vNRFSd.this.rpQQ1bZ.fullScroll(2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ EditText vo5p9AUA;

        public RFQ3AA8(Context context, EditText editText) {
            this.njNibPNp = context;
            this.vo5p9AUA = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.njNibPNp.getSystemService("input_method")).showSoftInput(this.vo5p9AUA, 0);
        }
    }

    public N1vNRFSd(Activity activity, Lx1jI lx1jI, String str, FragmentManager fragmentManager, boolean z10, boolean z11, String str2) {
        this.njNibPNp = activity;
        this.tsE7SX = lx1jI;
        this.vo5p9AUA = str;
        this.fhDfH = fragmentManager;
        this.v89owQ = z10;
        this.j22Ow9vN = z11;
        this.qOG2riO = str2;
    }

    public static void gbFHS2(Context context, EditText editText) {
        try {
            editText.requestFocus();
            editText.post(new RFQ3AA8(context, editText));
        } catch (NullPointerException e10) {
            e10.getMessage();
        } catch (Exception e11) {
            e11.getMessage();
        }
    }

    private void kOOHmYh() {
        try {
            if (com.paytm.utility.permission.VVpVRy.eLbhX59K(this.njNibPNp, "android.permission.READ_SMS") && this.vzUOf == null) {
                CJRSmsReceiver cJRSmsReceiver = new CJRSmsReceiver();
                this.vzUOf = cJRSmsReceiver;
                cJRSmsReceiver.eszJ2B0a(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
                intentFilter.setPriority(1000);
                if (Build.VERSION.SDK_INT >= 26) {
                    this.njNibPNp.registerReceiver(this.vzUOf, intentFilter, "android.permission.RECEIVE_SMS", null, 2);
                } else {
                    this.njNibPNp.registerReceiver(this.vzUOf, intentFilter, "android.permission.RECEIVE_SMS", null);
                }
                p497q7.Lx1jI.cSLNcU("SmsReceiver", getClass().getSimpleName() + " : register");
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    private void m7KrVcu() {
        Activity activity = this.njNibPNp;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.c7YX1WU9.dismiss();
    }

    private void zgyCN88q() {
        try {
            CJRSmsReceiver cJRSmsReceiver = this.vzUOf;
            if (cJRSmsReceiver != null) {
                this.njNibPNp.unregisterReceiver(cJRSmsReceiver);
                this.vzUOf.eszJ2B0a(null);
                this.vzUOf = null;
                p497q7.Lx1jI.cSLNcU("SmsReceiver", getClass().getSimpleName() + " : unregister");
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void aNB31q(CJRIRCTCUserStatus cJRIRCTCUserStatus) {
        Dialog dialog = this.jac3rpKK;
        if (dialog != null) {
            dialog.dismiss();
        }
        fIz14cTt();
        CJRTrainUtils.eLbhX59K(this.njNibPNp, this.vo5p9AUA);
        Lx1jI lx1jI = this.tsE7SX;
        if (lx1jI != null) {
            lx1jI.elpzZmY();
        }
        mK94T(cJRIRCTCUserStatus.getUserBody().getmNewUser());
    }

    public final void ajI4U() {
        this.qfNLGfG.setVisibility(0);
        this.pz7TsV.setVisibility(0);
        this.dNE3s.setVisibility(8);
        this.utI2b6.setVisibility(8);
        this.rpQQ1bZ.setVisibility(8);
        this.bBHqyf.setText(this.njNibPNp.getString(F9.W7Cnq5.resend_otp));
        this.xnFvJEz.setText(this.njNibPNp.getString(F9.W7Cnq5.verified));
        this.fuOP47Cb.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, F9.AAnYcst.available_text_color));
        this.pl7gz.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, F9.AAnYcst.train_not_confirmed_otp));
    }

    public final void akPTh9t(String str) {
        try {
            HashMap map = new HashMap();
            map.put("user_id", p497q7.Lx1jI.mdZSo(this.njNibPNp) != null ? p497q7.Lx1jI.mdZSo(this.njNibPNp) : "");
            map.put("screenName", "/trains/search-results");
            SFMiYa.eszJ2B0a().sendCustomEventWithMap(str, map, this.njNibPNp);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final boolean baBvqf(String str) {
        if (this.vskcqLTQ.getText().toString().length() != 0) {
            return false;
        }
        this.zigsCJW.setVisibility(0);
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        this.zigsCJW.setText(str);
        return true;
    }

    public final void bzHsCEa() {
        if (com.travel.train.utils.W7Cnq5.zDWsfFRp() != null && com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody() != null && com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody().getmUserIdList() != null && com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody().getmUserIdList().size() != 0) {
            this.rIHX3.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.jjhZYMmG.getLayoutParams();
            layoutParams.addRule(9);
            this.jjhZYMmG.setLayoutParams(layoutParams);
            pXVfQS();
            return;
        }
        this.rIHX3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.jjhZYMmG.getLayoutParams();
        layoutParams2.addRule(11);
        layoutParams2.removeRule(9);
        this.jjhZYMmG.setLayoutParams(layoutParams2);
        this.xINpNt2d.setText("Create new User ID");
        this.xINpNt2d.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(this.xINpNt2d.getText());
        try {
            spannableString.setSpan(new JQAVH(""), 0, 18, 33);
        } catch (Exception unused) {
        }
        this.xINpNt2d.setText(spannableString);
        this.zYD7SXW6.setFocusable(false);
        this.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.utils.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.rrOpSI(view);
            }
        });
    }

    public final boolean cn2fu(String str) {
        if (e13FQ6(str)) {
            return true;
        }
        return baBvqf(str);
    }

    public final void d3penA(CJRTrainForgotPassword cJRTrainForgotPassword) {
        int iIndexOf;
        if (cJRTrainForgotPassword == null || cJRTrainForgotPassword.getForgotPasswordStatus() == null || cJRTrainForgotPassword.getForgotPasswordStatus().getResult() == null || !cJRTrainForgotPassword.getForgotPasswordStatus().getResult().equalsIgnoreCase("success") || cJRTrainForgotPassword.getPasswordBody() == null) {
            return;
        }
        VI3TfJlk.aXYSYCVY(this.njNibPNp.getApplicationContext()).wtGiK9b("forgot_password_irctc_user_id", this.vo5p9AUA, false);
        if (cJRTrainForgotPassword.getPasswordBody().getForgotPasswordOnSuccess() != null) {
            dhljW(cJRTrainForgotPassword.getPasswordBody().getForgotPasswordOnSuccess());
            return;
        }
        this.fUgw8K = true;
        this.kEFka3.setText(this.njNibPNp.getString(F9.W7Cnq5.reset_password_txt));
        this.gWHlGdCk.setVisibility(8);
        this.dUMDR3.setVisibility(8);
        this.rNBr2J6.setVisibility(8);
        this.nhkrxQ.setVisibility(0);
        this.ytgMq.setVisibility(0);
        this.cYUiV.setVisibility(8);
        this.zYD7SXW6.setEnabled(true);
        if (cJRTrainForgotPassword.getPasswordBody() != null && cJRTrainForgotPassword.getPasswordBody().getStatus() != null) {
            String status = cJRTrainForgotPassword.getPasswordBody().getStatus();
            try {
                if (status.contains("**")) {
                    status = status.replaceAll("[^\\w ].*", ".: " + this.rVVCuD.getText().toString());
                } else if (status.contains("XXXX")) {
                    status = status.replaceAll("XX.*", ".: " + this.rVVCuD.getText().toString());
                }
                SpannableString spannableString = new SpannableString(status);
                if (status.contains(this.rVVCuD.getText().toString()) && (iIndexOf = status.indexOf(this.rVVCuD.getText().toString())) != -1) {
                    spannableString.setSpan(new StyleSpan(1), iIndexOf, status.length(), 33);
                }
                this.nhkrxQ.setText(spannableString);
            } catch (Exception e10) {
                Ac.HicDZW.eLbhX59K(e10.getMessage());
            }
        }
        this.nhkrxQ.setTextSize(13.0f);
        this.nhkrxQ.setTextColor(this.njNibPNp.getResources().getColor(F9.AAnYcst.color_666666));
        this.unpHX.setVisibility(8);
        this.jG3Kcwxd.setVisibility(0);
        this.tEbMphw.setVisibility(8);
    }

    public final void dhljW(CJRTrainForgotPassword.CJRForgotPasswordOnSuccess cJRForgotPasswordOnSuccess) {
        ConstraintLayout constraintLayout;
        Drawable drawableOsx7Pl0E;
        if (this.njNibPNp == null || (constraintLayout = this.n9X1Hwmn) == null || this.e6J7pX == null) {
            return;
        }
        ImageView imageView = (ImageView) constraintLayout.findViewById(F9.N1vNRFSd.iv_forgot_password_success);
        if (TextUtils.isEmpty(cJRForgotPasswordOnSuccess.getLogo())) {
            imageView.setVisibility(8);
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRAXYSYCVY = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.njNibPNp).aXYSYCVY();
            Activity activity = this.njNibPNp;
            int i10 = F9.LNd998w.pre_t_oval_shape_home;
            c1237MY3jRAXYSYCVY.aB0u11(fc6oya3h.RFQ3AA8.osx7Pl0E(activity, i10)).pIeOLUO0(cJRForgotPasswordOnSuccess.getLogo()).zPJpxWz(fc6oya3h.RFQ3AA8.osx7Pl0E(this.njNibPNp, i10)).oFBLnx7(imageView);
        }
        TextView textView = (TextView) this.n9X1Hwmn.findViewById(F9.N1vNRFSd.tv_message);
        if (TextUtils.isEmpty(cJRForgotPasswordOnSuccess.getTitle())) {
            textView.setVisibility(8);
        } else {
            textView.setText(cJRForgotPasswordOnSuccess.getTitle());
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) this.n9X1Hwmn.findViewById(F9.N1vNRFSd.cl_warning_box);
        if (cJRForgotPasswordOnSuccess.getWarningBox() != null) {
            ImageView imageView2 = (ImageView) constraintLayout2.findViewById(F9.N1vNRFSd.iv_irctc_logo);
            if (TextUtils.isEmpty(cJRForgotPasswordOnSuccess.getWarningBox().getLogo())) {
                imageView2.setVisibility(8);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRAXYSYCVY2 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.njNibPNp).aXYSYCVY();
                Activity activity2 = this.njNibPNp;
                int i11 = F9.LNd998w.pre_t_oval_shape_home;
                c1237MY3jRAXYSYCVY2.aB0u11(fc6oya3h.RFQ3AA8.osx7Pl0E(activity2, i11)).pIeOLUO0(cJRForgotPasswordOnSuccess.getWarningBox().getLogo()).zPJpxWz(fc6oya3h.RFQ3AA8.osx7Pl0E(this.njNibPNp, i11)).oFBLnx7(imageView2);
            }
            TextView textView2 = (TextView) constraintLayout2.findViewById(F9.N1vNRFSd.tv_title);
            if (TextUtils.isEmpty(cJRForgotPasswordOnSuccess.getWarningBox().getTitle())) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(cJRForgotPasswordOnSuccess.getWarningBox().getTitle());
            }
            TextView textView3 = (TextView) constraintLayout2.findViewById(F9.N1vNRFSd.tv_subtitle);
            if (TextUtils.isEmpty(cJRForgotPasswordOnSuccess.getWarningBox().getDescription())) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(cJRForgotPasswordOnSuccess.getWarningBox().getDescription());
            }
            if (!TextUtils.isEmpty(cJRForgotPasswordOnSuccess.getWarningBox().getBgColor()) && (drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this.njNibPNp, F9.LNd998w.pre_t_background_fff8e1_rounded_8dp)) != null) {
                try {
                    Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawableOsx7Pl0E);
                    kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, Color.parseColor(cJRForgotPasswordOnSuccess.getWarningBox().getBgColor()));
                    constraintLayout2.setBackground(drawableJAM6dcNA);
                } catch (Exception unused) {
                    constraintLayout2.setBackground(drawableOsx7Pl0E);
                }
            }
        } else {
            constraintLayout2.setVisibility(8);
        }
        Button button = (Button) this.n9X1Hwmn.findViewById(F9.N1vNRFSd.btn_continue);
        if (!TextUtils.isEmpty(cJRForgotPasswordOnSuccess.getButtonText())) {
            button.setText(cJRForgotPasswordOnSuccess.getButtonText());
        }
        CJRTrainUtils.eTQUrp(button, new Function0() { // from class: com.travel.train.utils.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.njNibPNp.hOK23P5();
            }
        });
        ((ImageView) this.n9X1Hwmn.findViewById(F9.N1vNRFSd.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.utils.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.yiLiUsMh(view);
            }
        });
        this.e6J7pX.setVisibility(8);
        this.n9X1Hwmn.setVisibility(0);
    }

    public final boolean e13FQ6(String str) {
        if (this.fdmP9GD.getText().toString().length() != 0) {
            return false;
        }
        this.i2VlO.setVisibility(0);
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        this.i2VlO.setText(str);
        return true;
    }

    public final void eTQUrp(String str) {
        String strEszJ2B0a;
        String appManagerStringValue = SFMiYa.eszJ2B0a().getAppManagerStringValue("forgotIRCTCpassword", "");
        if (URLUtil.isValidUrl(appManagerStringValue)) {
            appManagerStringValue = CJRTrainUtils.osx7Pl0E(this.njNibPNp, p497q7.Lx1jI.eLbhX59K(this.njNibPNp, appManagerStringValue));
        }
        if (str.equalsIgnoreCase("E")) {
            strEszJ2B0a = IJQvNt.eszJ2B0a(appManagerStringValue, "&email=" + this.rVVCuD.getText().toString() + "&userLoginId=" + this.zYD7SXW6.getText().toString() + "&otpType=E");
        } else {
            strEszJ2B0a = IJQvNt.eszJ2B0a(appManagerStringValue, "&mobile=" + CJRTrainUtils.fk0tr(this.rVVCuD.getText().toString().trim()) + "&userLoginId=" + this.zYD7SXW6.getText().toString() + "&otpType=M");
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this.njNibPNp).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_irctc_login_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strEszJ2B0a).setRequestHeaders(CJRTrainUtils.zPJpxWz(this.njNibPNp)).setModel(new CJRTrainForgotPassword()).setPaytmCommonApiListener(this).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        if (!p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            yRhi0ouT(cJRCommonNetworkCallBuild);
            return;
        }
        fIz14cTt();
        this.aunfN.setVisibility(4);
        supclA();
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    public final String egsKh() {
        return CJRTrainUtils.fk0tr(this.rVVCuD.getText().toString().trim()).matches("[0-9]+") ? "M" : "E";
    }

    @Override // K9.MY3jR.InterfaceC0105MY3jR
    public void eszJ2B0a(String str) {
        if (str != null) {
            TextView textView = this.qIFPdAS;
            if (textView != null) {
                textView.setText(str);
                this.egwiL.findViewById(F9.N1vNRFSd.date_of_birth_heading).setVisibility(0);
            }
            String strOZ7qYn = CJRTrainUtils.oZ7qYn(str, "dd/MM/yyyy", "yyyyMMdd", Locale.ENGLISH);
            this.lMYBjm1Z = strOZ7qYn;
            p497q7.Lx1jI.cSLNcU(RkpDetection.RKP_TAG, strOZ7qYn);
        }
    }

    public void fIz14cTt() {
        EditText editText;
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) this.njNibPNp.getSystemService("input_method");
            if (inputMethodManager == null || (editText = this.fdmP9GD) == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void fk0tr() {
        if (com.travel.train.utils.W7Cnq5.dUI84() == null || !com.travel.train.utils.W7Cnq5.dUI84().getCreateNewAccount()) {
            this.cYUiV.setVisibility(8);
        } else {
            this.cYUiV.setVisibility(0);
        }
    }

    public void gA0EO(String str) {
        Activity activity = this.njNibPNp;
        iQPti(activity, activity.getString(F9.W7Cnq5.irctc_userid_verifing));
        String strOsx7Pl0E = CJRTrainUtils.osx7Pl0E(this.njNibPNp, p497q7.Lx1jI.eLbhX59K(this.njNibPNp, CJRTrainUtils.ivfTYNl(this.njNibPNp, SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", "") + str)));
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            Activity activity2 = this.njNibPNp;
            CJRTrainUtils.ydGaB1bU(activity2, activity2.getString(F9.W7Cnq5.error), this.njNibPNp.getString(F9.W7Cnq5.msg_invalid_url_train));
            return;
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this.njNibPNp).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_irctc_login_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strOsx7Pl0E).setRequestHeaders(CJRTrainUtils.zPJpxWz(this.njNibPNp)).setModel(new CJRIRCTCUserStatus()).setPaytmCommonApiListener(this).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        if (p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            yRhi0ouT(cJRCommonNetworkCallBuild);
        }
    }

    public final /* synthetic */ void gOqrBax(JmXmcSi jmXmcSi, CJRCommonNetworkCall cJRCommonNetworkCall, View view) {
        jmXmcSi.cancel();
        if (p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            cJRCommonNetworkCall.performNetworkRequest();
        } else {
            yRhi0ouT(cJRCommonNetworkCall);
        }
    }

    public final /* synthetic */ Unit hOK23P5() {
        Dialog dialog = this.jac3rpKK;
        if (dialog != null && dialog.isShowing()) {
            String strIvfTYNl = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String string = this.zYD7SXW6.getText().toString();
            String string2 = this.rVVCuD.getText().toString();
            String strELbhX59K = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer = CJRTrainUtils.sMxPLer();
            Activity activity = this.njNibPNp;
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl, string, string2, strELbhX59K, strOsx7Pl0E, strSMxPLer, "irctc_forgot_password_popup_reset_continue", "/trains/traveller-details", activity, CJRTrainUtils.oyaOvpOs(activity));
            this.jac3rpKK.dismiss();
        }
        Lx1jI lx1jI = this.tsE7SX;
        if (lx1jI != null) {
            lx1jI.onCancelClick();
        }
        return Unit.INSTANCE;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        byte[] bArr;
        Activity activity = this.njNibPNp;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        ProgressDialog progressDialog = this.c7YX1WU9;
        if (progressDialog != null && progressDialog.isShowing()) {
            m7KrVcu();
        }
        LinearLayout linearLayout = this.lxTJQA;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            this.aunfN.setVisibility(0);
            sVizei();
        }
        try {
            CJRNewErrorFormat cJRNewErrorFormat = new CJRNewErrorFormat();
            NetworkResponse networkResponse = networkCustomError.networkResponse;
            if (networkResponse != null && (bArr = networkResponse.data) != null) {
                try {
                    cJRNewErrorFormat = (CJRNewErrorFormat) new Gson().fromJson(new String(bArr), CJRNewErrorFormat.class);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            if (i10 == 401 || i10 == 410) {
                SFMiYa.eszJ2B0a().handleCustomError(this.njNibPNp, networkCustomError);
                return;
            }
            if (i10 == 449 || i10 == 499 || i10 == 502 || i10 == 503 || i10 == 504) {
                CJRTrainUtils.ydGaB1bU(this.njNibPNp, networkCustomError.getMessage(), networkCustomError.getMessage());
                return;
            }
            if (cJRNewErrorFormat != null && cJRNewErrorFormat.getStatus() != null && cJRNewErrorFormat.getStatus().getMessage() != null && !TextUtils.isEmpty(cJRNewErrorFormat.getStatus().getMessage().getTitle()) && !TextUtils.isEmpty(cJRNewErrorFormat.getStatus().getMessage().getMessage())) {
                if (TextUtils.isEmpty(networkCustomError.getFullUrl())) {
                    CJRTrainUtils.ydGaB1bU(this.njNibPNp, cJRNewErrorFormat.getStatus().getMessage().getTitle(), cJRNewErrorFormat.getStatus().getMessage().getMessage());
                    return;
                }
                if (networkCustomError.getFullUrl().contains(SFMiYa.eszJ2B0a().getAppManagerStringValue("resendOtp", ""))) {
                    if (this.jac3rpKK == null) {
                        oFBLnx7();
                    }
                    cn2fu(cJRNewErrorFormat.getStatus().getMessage().getMessage());
                    return;
                } else if (networkCustomError.getFullUrl().contains(SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", ""))) {
                    if (this.jac3rpKK == null) {
                        oFBLnx7();
                    }
                    rCZ0V(cJRNewErrorFormat.getStatus().getMessage().getMessage());
                    return;
                } else if (!networkCustomError.getFullUrl().contains(SFMiYa.eszJ2B0a().getAppManagerStringValue("trainVerifyOtp", ""))) {
                    CJRTrainUtils.ydGaB1bU(this.njNibPNp, cJRNewErrorFormat.getStatus().getMessage().getTitle(), cJRNewErrorFormat.getStatus().getMessage().getMessage());
                    return;
                } else {
                    this.ca3iT.setText(cJRNewErrorFormat.getStatus().getMessage().getMessage());
                    this.ca3iT.setVisibility(0);
                    return;
                }
            }
            if (TextUtils.isEmpty(networkCustomError.getMessage()) || networkCustomError.getAlertTitle() == null || networkCustomError.getAlertMessage() == null) {
                if (TextUtils.isEmpty(networkCustomError.getMessage()) || SFMiYa.eszJ2B0a().reportError(this.njNibPNp, networkCustomError, p497q7.SFMiYa.TRAIN_ERROR_MAIL)) {
                    String string = this.njNibPNp.getResources().getString(F9.W7Cnq5.network_error_message_train);
                    Activity activity2 = this.njNibPNp;
                    CJRTrainUtils.ydGaB1bU(activity2, activity2.getResources().getString(F9.W7Cnq5.network_error_heading), string);
                    return;
                } else {
                    if (networkCustomError.getMessage() != null && networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
                        CJRTrainUtils.ydGaB1bU(this.njNibPNp, this.njNibPNp.getResources().getString(F9.W7Cnq5.error_data_display), this.njNibPNp.getResources().getString(F9.W7Cnq5.trains_message_error_data_display));
                        return;
                    }
                    String str = this.njNibPNp.getResources().getString(F9.W7Cnq5.network_error_message_train) + " " + networkCustomError.getUrl();
                    Activity activity3 = this.njNibPNp;
                    CJRTrainUtils.ydGaB1bU(activity3, activity3.getResources().getString(F9.W7Cnq5.network_error_heading), str);
                    return;
                }
            }
            String alertTitle = networkCustomError.getAlertTitle();
            String alertMessage = networkCustomError.getAlertMessage();
            if (TextUtils.isEmpty(networkCustomError.getFullUrl())) {
                CJRTrainUtils.ydGaB1bU(this.njNibPNp, alertTitle, alertMessage);
                return;
            }
            if (networkCustomError.getFullUrl().contains(SFMiYa.eszJ2B0a().getAppManagerStringValue("resendOtp", ""))) {
                if (this.jac3rpKK == null) {
                    oFBLnx7();
                }
                cn2fu(networkCustomError.getAlertMessage());
            } else if (networkCustomError.getFullUrl().contains(SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", ""))) {
                if (this.jac3rpKK == null) {
                    oFBLnx7();
                }
                rCZ0V(networkCustomError.getAlertMessage());
            } else if (!networkCustomError.getFullUrl().contains(SFMiYa.eszJ2B0a().getAppManagerStringValue("trainVerifyOtp", ""))) {
                CJRTrainUtils.ydGaB1bU(this.njNibPNp, alertTitle, alertMessage);
            } else {
                this.ca3iT.setText(networkCustomError.getAlertMessage());
                this.ca3iT.setVisibility(0);
            }
        } catch (Exception unused) {
        }
    }

    public void htsFy() {
        if (com.travel.train.utils.W7Cnq5.zDWsfFRp() == null || com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody() == null || com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody().getmUserIdList() == null || com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody().getmUserIdList().size() <= 0) {
            return;
        }
        this.rpQQ1bZ.setVisibility(0);
        this.utI2b6.setVisibility(0);
        ArrayList<CJRIRCTCuserId> arrayList = com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody().getmUserIdList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (i10 <= 2) {
                View viewInflate = this.njNibPNp.getLayoutInflater().inflate(F9.XbU7b.pre_t_lyt_user_id_item, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(F9.N1vNRFSd.user_id);
                TextView textView2 = (TextView) viewInflate.findViewById(F9.N1vNRFSd.display_time);
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(F9.N1vNRFSd.parent_lyt);
                CJRIRCTCuserId cJRIRCTCuserId = arrayList.get(i10);
                if (!TextUtils.isEmpty(cJRIRCTCuserId.getmUserId())) {
                    textView.setText(cJRIRCTCuserId.getmUserId());
                }
                if (!TextUtils.isEmpty(cJRIRCTCuserId.getmDisplayTime())) {
                    textView2.setVisibility(0);
                    textView2.setText(cJRIRCTCuserId.getmDisplayTime());
                }
                if (i10 == 0) {
                    relativeLayout.setBackgroundResource(F9.LNd998w.pre_t_train_train_alternate_class_bg_selected);
                    this.zYD7SXW6.setText(cJRIRCTCuserId.getmUserId());
                }
                viewInflate.setOnClickListener(new AAnYcst(relativeLayout, cJRIRCTCuserId, i10));
                this.b1ifR025.add(viewInflate);
            }
        }
        for (int size = this.b1ifR025.size() - 1; size >= 0; size--) {
            this.iKLSkMU1.addView((View) this.b1ifR025.get(size));
        }
    }

    public void iQPti(Context context, String str) {
        ProgressDialog progressDialog = this.c7YX1WU9;
        if (progressDialog == null || !progressDialog.isShowing()) {
            ProgressDialog progressDialog2 = new ProgressDialog(context);
            this.c7YX1WU9 = progressDialog2;
            try {
                progressDialog2.setProgressStyle(0);
                this.c7YX1WU9.setMessage(str);
                this.c7YX1WU9.setCancelable(false);
                this.c7YX1WU9.setCanceledOnTouchOutside(false);
                this.c7YX1WU9.show();
            } catch (IllegalArgumentException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void jNLC3lHE() {
        String str;
        EditText editText = this.zYD7SXW6;
        if (editText == null || editText.getVisibility() != 0 || (str = this.vo5p9AUA) == null) {
            return;
        }
        this.zYD7SXW6.setText(str);
        if (com.travel.train.utils.W7Cnq5.zDWsfFRp() == null || com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody() == null || com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody().getmUserIdList() == null || com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody().getmUserIdList().size() <= 0) {
            return;
        }
        ArrayList<CJRIRCTCuserId> arrayList = com.travel.train.utils.W7Cnq5.zDWsfFRp().getRecentBookingBody().getmUserIdList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (i10 <= 2) {
                CJRIRCTCuserId cJRIRCTCuserId = arrayList.get(i10);
                RelativeLayout relativeLayout = (RelativeLayout) ((View) this.b1ifR025.get(i10)).findViewById(F9.N1vNRFSd.parent_lyt);
                if (cJRIRCTCuserId.getmUserId().equalsIgnoreCase(this.vo5p9AUA)) {
                    relativeLayout.setBackgroundResource(F9.LNd998w.pre_t_train_train_alternate_class_bg_selected);
                } else {
                    relativeLayout.setBackgroundResource(F9.LNd998w.pre_t_train_train_search_class_border_drawable);
                }
            }
        }
    }

    public void jdF33N() {
        Dialog dialog = this.jac3rpKK;
        if (dialog != null && dialog.isShowing()) {
            this.jac3rpKK.dismiss();
        }
        fIz14cTt();
    }

    public void mK94T(String str) {
        if ((true ^ TextUtils.isEmpty(str)) && (str != null)) {
            VI3TfJlk.aXYSYCVY(this.njNibPNp.getApplicationContext()).wtGiK9b(p497q7.SFMiYa.NEW_USER_FLAG, str, false);
        } else {
            VI3TfJlk.aXYSYCVY(this.njNibPNp.getApplicationContext()).wtGiK9b(p497q7.SFMiYa.NEW_USER_FLAG, null, false);
        }
    }

    public final void myMyVU(CJRTrainResendOTP cJRTrainResendOTP) {
        if (cJRTrainResendOTP.getResendStatus() == null || !cJRTrainResendOTP.getResendStatus().getResult().equalsIgnoreCase("success")) {
            return;
        }
        this.nhkrxQ.setVisibility(0);
        if (cJRTrainResendOTP.getOTPDetails() == null || TextUtils.isEmpty(cJRTrainResendOTP.getOTPDetails().getStatus())) {
            this.nhkrxQ.setText(this.njNibPNp.getString(F9.W7Cnq5.otp_sent_msg, this.vo5p9AUA));
        } else {
            this.nhkrxQ.setText(cJRTrainResendOTP.getOTPDetails().getStatus());
        }
    }

    public final void nyeBEo(String str) {
        String strOsx7Pl0E;
        if (str.equalsIgnoreCase("E")) {
            strOsx7Pl0E = SFMiYa.eszJ2B0a().getAppManagerStringValue("forgotIRCTCpassword", "") + "email=" + this.rVVCuD.getText().toString() + "&type=U&dob=" + this.lMYBjm1Z;
        } else {
            strOsx7Pl0E = SFMiYa.eszJ2B0a().getAppManagerStringValue("forgotIRCTCpassword", "") + "mobile=" + CJRTrainUtils.fk0tr(this.rVVCuD.getText().toString().trim()) + "&type=U&dob=" + this.lMYBjm1Z;
        }
        if (URLUtil.isValidUrl(strOsx7Pl0E)) {
            strOsx7Pl0E = CJRTrainUtils.osx7Pl0E(this.njNibPNp, p497q7.Lx1jI.eLbhX59K(this.njNibPNp, strOsx7Pl0E));
        }
        Activity activity = this.njNibPNp;
        iQPti(activity, activity.getString(F9.W7Cnq5.please_wait_progress_msg));
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this.njNibPNp).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_irctc_login_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strOsx7Pl0E).setRequestHeaders(CJRTrainUtils.zPJpxWz(this.njNibPNp)).setModel(new CJRTrainForgotUserId()).setPaytmCommonApiListener(this).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        if (p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            yRhi0ouT(cJRCommonNetworkCallBuild);
        }
    }

    public void oFBLnx7() {
        Dialog dialog = new Dialog(this.njNibPNp);
        this.jac3rpKK = dialog;
        dialog.requestWindowFeature(1);
        View viewInflate = this.njNibPNp.getLayoutInflater().inflate(F9.XbU7b.pre_t_irctc_login_layout, (ViewGroup) null);
        this.egwiL = viewInflate;
        this.jac3rpKK.setContentView(viewInflate);
        this.e6J7pX = (RelativeLayout) this.egwiL.findViewById(F9.N1vNRFSd.rl_irctc_container);
        this.n9X1Hwmn = (ConstraintLayout) this.egwiL.findViewById(F9.N1vNRFSd.include_irctc_forgot_password_success_layout);
        this.qfNLGfG = (LinearLayout) this.egwiL.findViewById(F9.N1vNRFSd.id_verification_progress);
        this.fuOP47Cb = this.egwiL.findViewById(F9.N1vNRFSd.mobile_verification_progress);
        this.pl7gz = this.egwiL.findViewById(F9.N1vNRFSd.email_verification_progress);
        ((RelativeLayout) this.egwiL.findViewById(F9.N1vNRFSd.dialog_close)).setOnClickListener(this);
        this.xKNXp = (LinearLayout) this.egwiL.findViewById(F9.N1vNRFSd.verify_btn_lyt);
        this.iAc5tE = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.mobile_number_error);
        this.kEFka3 = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.irctc_heading);
        ((LinearLayout) this.egwiL.findViewById(F9.N1vNRFSd.transparent_lyt)).setOnClickListener(this);
        this.utI2b6 = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.user_id_heading);
        TextView textView = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.forgot_userid_text);
        this.jjhZYMmG = textView;
        textView.setOnClickListener(this);
        RoboTextView roboTextView = (RoboTextView) this.egwiL.findViewById(F9.N1vNRFSd.verify_btn);
        this.w8CBmK = roboTextView;
        roboTextView.setOnClickListener(this);
        RoboTextView roboTextView2 = (RoboTextView) this.egwiL.findViewById(F9.N1vNRFSd.cancel_btn);
        this.yTL1Gt = roboTextView2;
        roboTextView2.setOnClickListener(this);
        TextView textView2 = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.date_of_birth);
        this.qIFPdAS = textView2;
        textView2.setOnClickListener(this);
        RoboTextView roboTextView3 = (RoboTextView) this.egwiL.findViewById(F9.N1vNRFSd.submit_btn);
        this.kTQyJgB = roboTextView3;
        roboTextView3.setOnClickListener(this);
        this.xDFeab8G = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.dob_error);
        this.nhkrxQ = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.irctc_sub_heading);
        this.lxTJQA = (LinearLayout) this.egwiL.findViewById(F9.N1vNRFSd.lottieLL);
        this.gzG2nSGx = (LottieAnimationView) this.egwiL.findViewById(F9.N1vNRFSd.lottie_in_reset_password);
        this.aunfN = (ScrollView) this.egwiL.findViewById(F9.N1vNRFSd.scroll_view);
        this.gWHlGdCk = (RelativeLayout) this.egwiL.findViewById(F9.N1vNRFSd.user_id_lyt);
        this.gmzPK = (RelativeLayout) this.egwiL.findViewById(F9.N1vNRFSd.irctc_login);
        this.tEbMphw = this.egwiL.findViewById(F9.N1vNRFSd.user_id_below_view1);
        this.hPPIn = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.verification_instruction);
        this.gmzPK.setOnClickListener(this);
        this.pLwVUFgf = (RelativeLayout) this.egwiL.findViewById(F9.N1vNRFSd.forgot_id_password_lyt);
        this.x7Pg0Y = (LinearLayout) this.egwiL.findViewById(F9.N1vNRFSd.date_of_birth_lyt);
        TextView textView3 = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.continue_txt);
        this.jG3Kcwxd = textView3;
        textView3.setOnClickListener(this);
        this.unpHX = (LinearLayout) this.egwiL.findViewById(F9.N1vNRFSd.otp_verify_lyt);
        this.mmRtg = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.error_text);
        this.iKLSkMU1 = (LinearLayout) this.egwiL.findViewById(F9.N1vNRFSd.user_id_container);
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) this.egwiL.findViewById(F9.N1vNRFSd.user_id_scroll);
        this.rpQQ1bZ = horizontalScrollView;
        horizontalScrollView.getViewTreeObserver().addOnGlobalLayoutListener(new MY3jR());
        this.pz7TsV = (RelativeLayout) this.egwiL.findViewById(F9.N1vNRFSd.irctc_mobile_otp_container);
        this.fdmP9GD = (EditText) this.egwiL.findViewById(F9.N1vNRFSd.irctc_mobile_otp_edit);
        this.i2VlO = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.mobile_otp_error_text);
        this.bBHqyf = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.resend_mobile_otp_text);
        ImageView imageView = (ImageView) this.egwiL.findViewById(F9.N1vNRFSd.iv_mobile_otp_clear);
        this.cOkM2 = imageView;
        imageView.setOnClickListener(this);
        this.fdmP9GD.addTextChangedListener(this.vdTItb1);
        this.bBHqyf.setOnClickListener(this);
        this.dNE3s = (RelativeLayout) this.egwiL.findViewById(F9.N1vNRFSd.irctc_email_otp_container);
        this.vskcqLTQ = (EditText) this.egwiL.findViewById(F9.N1vNRFSd.irctc_email_otp_edit);
        this.xnFvJEz = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.resend_email_otp_text);
        this.zigsCJW = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.email_otp_error_text);
        this.ca3iT = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.common_error);
        this.lw3QOa = (ImageView) this.egwiL.findViewById(F9.N1vNRFSd.iv_email_otp_clear);
        this.vskcqLTQ.addTextChangedListener(this.cVvgdo);
        this.xnFvJEz.setOnClickListener(this);
        this.lw3QOa.setOnClickListener(this);
        this.rNBr2J6 = (RelativeLayout) this.egwiL.findViewById(F9.N1vNRFSd.email_mobile_lyt);
        ImageView imageView2 = (ImageView) this.egwiL.findViewById(F9.N1vNRFSd.mobile_clear_button);
        this.sRtu3PUY = imageView2;
        imageView2.setOnClickListener(this);
        this.rVVCuD = (EditText) this.egwiL.findViewById(F9.N1vNRFSd.mobile_email);
        this.qLTwSRg = (TextInputLayout) this.egwiL.findViewById(F9.N1vNRFSd.mobile_email_parent);
        LinearLayout linearLayout = (LinearLayout) this.egwiL.findViewById(F9.N1vNRFSd.button_lyt);
        this.cYUiV = linearLayout;
        linearLayout.setOnClickListener(this);
        this.zYD7SXW6 = (EditText) this.egwiL.findViewById(F9.N1vNRFSd.irctc_user_id);
        ImageView imageView3 = (ImageView) this.egwiL.findViewById(F9.N1vNRFSd.img_forgot_id);
        this.ytgMq = imageView3;
        VVpVRy.ivfTYNl(imageView3, "group_icon.png", false, false, com.travel.train.utils.W7Cnq5.MY3jR.V1);
        this.zYD7SXW6.addTextChangedListener(this.x1WJE9FH);
        ImageView imageView4 = (ImageView) this.egwiL.findViewById(F9.N1vNRFSd.remove_user_id_close_btn);
        this.t6vEnjR = imageView4;
        imageView4.setOnClickListener(this);
        if (com.travel.train.utils.W7Cnq5.dUI84() != null) {
            fk0tr();
            if (!TextUtils.isEmpty(com.travel.train.utils.W7Cnq5.dUI84().getNoAccount())) {
                View view = this.egwiL;
                int i10 = F9.N1vNRFSd.question_text;
                view.findViewById(i10).setVisibility(0);
                ((TextView) this.egwiL.findViewById(i10)).setText(com.travel.train.utils.W7Cnq5.dUI84().getNoAccount());
            }
            if (!TextUtils.isEmpty(com.travel.train.utils.W7Cnq5.dUI84().getUserDetails())) {
                this.kEFka3.setText(com.travel.train.utils.W7Cnq5.dUI84().getUserDetails());
            }
            if (!com.travel.train.utils.W7Cnq5.dUI84().getForgotUserID() || TextUtils.isEmpty(com.travel.train.utils.W7Cnq5.dUI84().getForgotUserId())) {
                this.jjhZYMmG.setVisibility(8);
            } else {
                this.jjhZYMmG.setVisibility(0);
                this.jjhZYMmG.setText(com.travel.train.utils.W7Cnq5.dUI84().getForgotUserId());
            }
        } else {
            this.cYUiV.setVisibility(0);
        }
        this.rVVCuD.addTextChangedListener(this.jLPNJQ);
        TextView textView4 = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.forgot_password_text);
        this.rIHX3 = textView4;
        textView4.setOnClickListener(this);
        if (com.travel.train.utils.W7Cnq5.dUI84() == null || !com.travel.train.utils.W7Cnq5.dUI84().getForgotIrctcPassword()) {
            this.rIHX3.setVisibility(8);
        } else {
            this.rIHX3.setVisibility(0);
        }
        TextView textView5 = (TextView) this.egwiL.findViewById(F9.N1vNRFSd.get_password);
        this.dUMDR3 = textView5;
        textView5.setOnClickListener(this);
        this.jac3rpKK.show();
        Window window = this.jac3rpKK.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        pXVfQS();
        htsFy();
        jNLC3lHE();
        if (this.v89owQ) {
            String strIvfTYNl = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String string = this.zYD7SXW6.getText().toString();
            String strELbhX59K = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer = CJRTrainUtils.sMxPLer();
            Activity activity = this.njNibPNp;
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl, string, strELbhX59K, strOsx7Pl0E, strSMxPLer, null, "irctc_forgot_password_loaded", "/trains/traveller-details", activity, CJRTrainUtils.oyaOvpOs(activity));
            this.rIHX3.performClick();
        }
        bzHsCEa();
        if (this.j22Ow9vN) {
            String strIvfTYNl2 = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String strELbhX59K2 = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E2 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer2 = CJRTrainUtils.sMxPLer();
            Activity activity2 = this.njNibPNp;
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl2, strELbhX59K2, strOsx7Pl0E2, strSMxPLer2, null, null, "forgot_userid_loaded", "/trains/traveller-details", activity2, CJRTrainUtils.oyaOvpOs(activity2));
            this.jjhZYMmG.performClick();
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        Activity activity = this.njNibPNp;
        if (activity == null || activity.isFinishing() || iJRPaytmDataModel == null) {
            return;
        }
        ProgressDialog progressDialog = this.c7YX1WU9;
        if (progressDialog != null && progressDialog.isShowing()) {
            m7KrVcu();
        }
        if (!(iJRPaytmDataModel instanceof CJRIRCTCUserStatus)) {
            if (iJRPaytmDataModel instanceof CJRTrainResendOTP) {
                myMyVU((CJRTrainResendOTP) iJRPaytmDataModel);
                return;
            }
            if (iJRPaytmDataModel instanceof CJRTrainVerifyOTP) {
                ydGaB1bU((CJRTrainVerifyOTP) iJRPaytmDataModel);
                return;
            }
            if (iJRPaytmDataModel instanceof CJRTrainForgotPassword) {
                sVizei();
                this.aunfN.setVisibility(0);
                d3penA((CJRTrainForgotPassword) iJRPaytmDataModel);
                return;
            } else {
                if (iJRPaytmDataModel instanceof CJRTrainForgotUserId) {
                    f4bPf((CJRTrainForgotUserId) iJRPaytmDataModel);
                    return;
                }
                return;
            }
        }
        CJRIRCTCUserStatus cJRIRCTCUserStatus = (CJRIRCTCUserStatus) iJRPaytmDataModel;
        if (cJRIRCTCUserStatus.getStatus() == null || !cJRIRCTCUserStatus.getStatus().getResult().equalsIgnoreCase("success")) {
            if (cJRIRCTCUserStatus.getStatus() == null || !cJRIRCTCUserStatus.getStatus().getResult().equalsIgnoreCase("failure") || cJRIRCTCUserStatus.getStatus().getUserMessage() == null) {
                return;
            }
            CJRTrainUtils.ydGaB1bU(this.njNibPNp, cJRIRCTCUserStatus.getStatus().getUserMessage().getTittle(), cJRIRCTCUserStatus.getStatus().getUserMessage().getMessage());
            return;
        }
        if (cJRIRCTCUserStatus.getUserBody() != null) {
            if (cJRIRCTCUserStatus.getUserBody().getVarified().equalsIgnoreCase("true") && cJRIRCTCUserStatus.getUserBody().getMobile().equalsIgnoreCase("true") && cJRIRCTCUserStatus.getUserBody().getmEmail().equalsIgnoreCase("true")) {
                aNB31q(cJRIRCTCUserStatus);
            } else if (cJRIRCTCUserStatus.getUserBody().getVarified().equalsIgnoreCase(SDKConstants.FALSE)) {
                sgXstV(cJRIRCTCUserStatus);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i10;
        EditText editText;
        String string;
        String string2;
        int id2 = view.getId();
        if (id2 == F9.N1vNRFSd.irctc_create_account_txt || id2 == (i10 = F9.N1vNRFSd.button_lyt)) {
            pGHyP();
            new HashMap().put(Ac.RFQ3AA8.GTM_KEY_ITEM_POSITION, 0);
            oqgjooY(Ac.RFQ3AA8.GTM_TRAIN_USER_CLICK_HERE_CLCIKED);
            jdF33N();
            return;
        }
        if (id2 == F9.N1vNRFSd.irctc_login) {
            fIz14cTt();
            EditText editText2 = this.zYD7SXW6;
            String strTrim = (editText2 == null || editText2.getText() == null) ? "" : this.zYD7SXW6.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                rCZ0V("");
                return;
            }
            if (strTrim.length() < 3 || strTrim.length() > 35 || !strTrim.matches("[a-zA-Z0-9_]*")) {
                rCZ0V(this.njNibPNp.getString(F9.W7Cnq5.username_validation_condition_text));
                return;
            }
            new HashMap().put(Ac.RFQ3AA8.GTM_KEY_ITEM_POSITION, 0);
            oqgjooY(Ac.RFQ3AA8.GTM_EVENT_TRAIN_USER_ID_ENTERED);
            oqgjooY(Ac.RFQ3AA8.GTM_TRAIN_PROCEED_CLICKED);
            String strTrim2 = strTrim.trim();
            this.vo5p9AUA = strTrim2;
            gA0EO(strTrim2);
            if (this.w8CBmK.getText().toString().equalsIgnoreCase(this.njNibPNp.getString(F9.W7Cnq5.submit))) {
                fIz14cTt();
                String appManagerStringValue = SFMiYa.eszJ2B0a().getAppManagerStringValue("trainVerifyOtp", "");
                int i11 = HicDZW.eszJ2B0a[this.gCEutX.ordinal()];
                if (i11 == 1) {
                    if (cn2fu("")) {
                        return;
                    }
                    appManagerStringValue = appManagerStringValue + "userId=" + this.vo5p9AUA + "&smsCode=" + this.fdmP9GD.getText().toString().trim() + "&emailCode=" + this.vskcqLTQ.getText().toString().trim() + "&type=B";
                } else if (i11 == 2) {
                    if (baBvqf("")) {
                        return;
                    }
                    appManagerStringValue = appManagerStringValue + "userId=" + this.vo5p9AUA + "&emailCode=" + this.vskcqLTQ.getText().toString().trim() + "&type=E";
                } else if (i11 == 3) {
                    if (e13FQ6("")) {
                        return;
                    }
                    appManagerStringValue = appManagerStringValue + "userId=" + this.vo5p9AUA + "&smsCode=" + this.fdmP9GD.getText().toString().trim() + "&type=M";
                }
                wtGiK9b(appManagerStringValue);
                return;
            }
            return;
        }
        if (id2 == F9.N1vNRFSd.verify_btn) {
            if (this.w8CBmK.getText().toString().equalsIgnoreCase(this.njNibPNp.getString(F9.W7Cnq5.submit))) {
                fIz14cTt();
                String strIvfTYNl = com.travel.train.utils.W7Cnq5.ivfTYNl();
                String string3 = this.zYD7SXW6.getText().toString();
                String strELbhX59K = com.travel.train.utils.W7Cnq5.eLbhX59K();
                String str = this.v5dmPkk;
                String str2 = this.mMP995;
                String strOsx7Pl0E = com.travel.train.utils.W7Cnq5.osx7Pl0E();
                String strSMxPLer = CJRTrainUtils.sMxPLer();
                Activity activity = this.njNibPNp;
                CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", strIvfTYNl, string3, strELbhX59K, str, str2, strOsx7Pl0E, strSMxPLer, null, null, "create_irctc_account_irctc_account_submit_button_clicked", "/trains/traveller-details", activity, CJRTrainUtils.oyaOvpOs(activity));
                String appManagerStringValue2 = SFMiYa.eszJ2B0a().getAppManagerStringValue("trainVerifyOtp", "");
                int i12 = HicDZW.eszJ2B0a[this.gCEutX.ordinal()];
                if (i12 == 1) {
                    if (cn2fu("")) {
                        return;
                    }
                    appManagerStringValue2 = appManagerStringValue2 + "userId=" + this.vo5p9AUA + "&smsCode=" + this.fdmP9GD.getText().toString().trim() + "&emailCode=" + this.vskcqLTQ.getText().toString().trim() + "&type=B";
                } else if (i12 == 2) {
                    if (baBvqf("")) {
                        return;
                    }
                    appManagerStringValue2 = appManagerStringValue2 + "userId=" + this.vo5p9AUA + "&emailCode=" + this.vskcqLTQ.getText().toString().trim() + "&type=E";
                } else if (i12 == 3) {
                    if (e13FQ6("")) {
                        return;
                    }
                    appManagerStringValue2 = appManagerStringValue2 + "userId=" + this.vo5p9AUA + "&smsCode=" + this.fdmP9GD.getText().toString().trim() + "&type=M";
                }
                wtGiK9b(appManagerStringValue2);
                return;
            }
            return;
        }
        if (id2 == F9.N1vNRFSd.resend_mobile_otp_text) {
            this.p6iT88D++;
            Map mapOyaOvpOs = CJRTrainUtils.oyaOvpOs(this.njNibPNp);
            mapOyaOvpOs.put("event_label10", CJRTrainUtils.sMxPLer());
            CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), this.zYD7SXW6.getText().toString(), com.travel.train.utils.W7Cnq5.eLbhX59K(), this.v5dmPkk, this.mMP995, "Mobile OTP", String.valueOf(this.p6iT88D), null, com.travel.train.utils.W7Cnq5.osx7Pl0E(), "create_irctc_account_irctc_account_resend_button_clicked", "/trains/traveller-details", this.njNibPNp, mapOyaOvpOs);
            wZvYQ("M");
            return;
        }
        if (id2 == F9.N1vNRFSd.resend_email_otp_text) {
            this.wF4dOnYr++;
            Map mapOyaOvpOs2 = CJRTrainUtils.oyaOvpOs(this.njNibPNp);
            mapOyaOvpOs2.put("event_label10", CJRTrainUtils.sMxPLer());
            CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), this.zYD7SXW6.getText().toString(), com.travel.train.utils.W7Cnq5.eLbhX59K(), this.v5dmPkk, this.mMP995, "Email OTP", null, String.valueOf(this.wF4dOnYr), com.travel.train.utils.W7Cnq5.osx7Pl0E(), "create_irctc_account_irctc_account_resend_button_clicked", "/trains/traveller-details", this.njNibPNp, mapOyaOvpOs2);
            wZvYQ("E");
            return;
        }
        int i13 = F9.N1vNRFSd.forgot_password_text;
        if (id2 == i13) {
            akPTh9t(Ac.RFQ3AA8.GTM_EVENT_ACTION_TRAIN_USER_DETAILS_RESET_PASSWORD_CLICK);
            if (!((com.travel.train.utils.W7Cnq5.dUI84() == null || com.travel.train.utils.W7Cnq5.dUI84().getResetIRCTCPasswordFlow() == null || TextUtils.isEmpty(com.travel.train.utils.W7Cnq5.dUI84().getResetIRCTCPasswordFlow())) ? p497q7.SFMiYa.NATIVE : com.travel.train.utils.W7Cnq5.dUI84().getResetIRCTCPasswordFlow()).equalsIgnoreCase(p497q7.SFMiYa.NATIVE)) {
                ceTXybVl("Reset IRCTC Password", (com.travel.train.utils.W7Cnq5.dUI84() == null || com.travel.train.utils.W7Cnq5.dUI84().getResetIRCTCPasswordUrl() == null || TextUtils.isEmpty(com.travel.train.utils.W7Cnq5.dUI84().getResetIRCTCPasswordUrl())) ? "https://www.irctc.co.in/eticketing/forgotPassword.jsf" : com.travel.train.utils.W7Cnq5.dUI84().getResetIRCTCPasswordUrl());
                return;
            }
            this.kEFka3.setText(this.njNibPNp.getString(F9.W7Cnq5.forgot_password_txt));
            this.egwiL.findViewById(i10).setVisibility(8);
            this.dUMDR3.setVisibility(0);
            this.pLwVUFgf.setVisibility(8);
            this.gmzPK.setVisibility(8);
            this.utI2b6.setVisibility(8);
            this.rpQQ1bZ.setVisibility(8);
            this.egwiL.findViewById(i13).setVisibility(8);
            if (this.zYD7SXW6.getText().toString().trim().length() != 0) {
                this.t6vEnjR.setVisibility(8);
                this.zYD7SXW6.setEnabled(false);
            }
            if (com.travel.train.utils.W7Cnq5.dUI84() == null || com.travel.train.utils.W7Cnq5.dUI84().getResetIRCTCPasswordLabel() == null) {
                this.qLTwSRg.setHint("Enter IRCTC registered mobile number");
            } else {
                this.qLTwSRg.setHint(com.travel.train.utils.W7Cnq5.dUI84().getResetIRCTCPasswordLabel());
            }
            this.rNBr2J6.setVisibility(0);
            this.rVVCuD.setText("");
            oqgjooY(Ac.RFQ3AA8.GTM_TRAIN_USER_RESET_CLCIKED);
            return;
        }
        if (id2 == F9.N1vNRFSd.get_password) {
            String strIvfTYNl2 = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String string4 = this.zYD7SXW6.getText().toString();
            String string5 = this.rVVCuD.getText().toString();
            String strELbhX59K2 = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E2 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer2 = CJRTrainUtils.sMxPLer();
            Activity activity2 = this.njNibPNp;
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl2, string4, string5, strELbhX59K2, strOsx7Pl0E2, strSMxPLer2, "irctc_forgot_password_popup_continue_clicked", "/trains/traveller-details", activity2, CJRTrainUtils.oyaOvpOs(activity2));
            oqgjooY(Ac.RFQ3AA8.GTM_TRAIN_RESET_GET_PASSWORD_CLCIKED);
            if (this.zYD7SXW6.getText().length() == 0) {
                rCZ0V(this.njNibPNp.getString(F9.W7Cnq5.irctc_user_id_error_1));
                return;
            }
            if (this.zYD7SXW6.getText().length() < 3 || this.zYD7SXW6.getText().length() > 35) {
                rCZ0V(this.njNibPNp.getString(F9.W7Cnq5.irctc_user_id_error_3));
                return;
            }
            if (!this.zYD7SXW6.getText().toString().matches("[a-zA-Z0-9_]*")) {
                rCZ0V(this.njNibPNp.getString(F9.W7Cnq5.irctc_user_id_error_2));
                return;
            }
            String strFk0tr = CJRTrainUtils.fk0tr(this.rVVCuD.getText().toString().trim());
            if (strFk0tr.length() == 10 && strFk0tr.matches("[0-9]+")) {
                eTQUrp("M");
                return;
            } else {
                this.iAc5tE.setVisibility(0);
                this.iAc5tE.setText(this.njNibPNp.getString(F9.W7Cnq5.irctc_user_mobile_number_error_1));
                return;
            }
        }
        if (id2 == F9.N1vNRFSd.submit_btn) {
            this.nhkrxQ.setText(this.njNibPNp.getString(F9.W7Cnq5.password_redirect_text));
            this.nhkrxQ.setTextSize(13.0f);
            this.nhkrxQ.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, R.color.black));
            this.unpHX.setVisibility(8);
            this.jG3Kcwxd.setVisibility(0);
            this.kTQyJgB.setVisibility(8);
            this.tEbMphw.setVisibility(8);
            return;
        }
        if (id2 == F9.N1vNRFSd.continue_txt) {
            oqgjooY(Ac.RFQ3AA8.GTM_TRAIN_USER_FORGOT_CONTINUE_CLCIKED);
            if (this.x7Pg0Y.getVisibility() != 0) {
                if (this.v89owQ) {
                    String strIvfTYNl3 = com.travel.train.utils.W7Cnq5.ivfTYNl();
                    String string6 = this.zYD7SXW6.getText().toString();
                    String string7 = this.rVVCuD.getText().toString();
                    String strELbhX59K3 = com.travel.train.utils.W7Cnq5.eLbhX59K();
                    String strOsx7Pl0E3 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
                    String strSMxPLer3 = CJRTrainUtils.sMxPLer();
                    Activity activity3 = this.njNibPNp;
                    CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl3, string6, string7, strELbhX59K3, strOsx7Pl0E3, strSMxPLer3, "irctc_forgot_password_popup_reset_continue", "/trains/traveller-details", activity3, CJRTrainUtils.oyaOvpOs(activity3));
                    Lx1jI lx1jI = this.tsE7SX;
                    if (lx1jI != null) {
                        lx1jI.onCancelClick();
                    }
                    Dialog dialog = this.jac3rpKK;
                    if (dialog == null || !dialog.isShowing()) {
                        return;
                    }
                    this.jac3rpKK.dismiss();
                    return;
                }
                if (this.j22Ow9vN) {
                    String strIvfTYNl4 = com.travel.train.utils.W7Cnq5.ivfTYNl();
                    String strELbhX59K4 = com.travel.train.utils.W7Cnq5.eLbhX59K();
                    String strOsx7Pl0E4 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
                    String strSMxPLer4 = CJRTrainUtils.sMxPLer();
                    Activity activity4 = this.njNibPNp;
                    CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl4, strELbhX59K4, strOsx7Pl0E4, strSMxPLer4, null, null, "forgot_userid_reset_success_continue", "/trains/traveller-details", activity4, CJRTrainUtils.oyaOvpOs(activity4));
                    Lx1jI lx1jI2 = this.tsE7SX;
                    if (lx1jI2 != null) {
                        lx1jI2.onCancelClick();
                    }
                    Dialog dialog2 = this.jac3rpKK;
                    if (dialog2 == null || !dialog2.isShowing()) {
                        return;
                    }
                    this.jac3rpKK.dismiss();
                    return;
                }
                return;
            }
            String strEgsKh = egsKh();
            if (strEgsKh.equalsIgnoreCase("E")) {
                string = this.rVVCuD.getText().toString();
                string2 = "";
            } else if (strEgsKh.equalsIgnoreCase("M")) {
                string2 = this.rVVCuD.getText().toString();
                string = "";
            } else {
                string = "";
                string2 = string;
            }
            String strIvfTYNl5 = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String string8 = this.qIFPdAS.getText().toString();
            String strELbhX59K5 = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E5 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer5 = CJRTrainUtils.sMxPLer();
            Activity activity5 = this.njNibPNp;
            CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", strIvfTYNl5, string, string2, string8, strELbhX59K5, strOsx7Pl0E5, strSMxPLer5, null, null, "forgot_userid_continue", "/trains/traveller-details", activity5, CJRTrainUtils.oyaOvpOs(activity5));
            if (this.rVVCuD.getText().length() == 0) {
                this.iAc5tE.setVisibility(0);
                this.iAc5tE.setText(this.njNibPNp.getString(F9.W7Cnq5.train_no_mobile_email_error));
                return;
            }
            if (strEgsKh.equalsIgnoreCase("E")) {
                if (!p497q7.Lx1jI.rFPiQv6(this.rVVCuD.getText().toString(), this.njNibPNp, false)) {
                    this.iAc5tE.setVisibility(0);
                    TextView textView = this.iAc5tE;
                    Activity activity6 = this.njNibPNp;
                    textView.setText(activity6.getString(F9.W7Cnq5.please_enter_valid_input_field, activity6.getString(F9.W7Cnq5.sign_up_email_id)));
                    return;
                }
            } else if (strEgsKh.equalsIgnoreCase("M") && CJRTrainUtils.fk0tr(this.rVVCuD.getText().toString().trim()).length() < 10) {
                this.iAc5tE.setVisibility(0);
                TextView textView2 = this.iAc5tE;
                Activity activity7 = this.njNibPNp;
                textView2.setText(activity7.getString(F9.W7Cnq5.traveller_empty_field_message, activity7.getString(F9.W7Cnq5.mobile_number)));
                return;
            }
            if (this.qIFPdAS.getText().length() != 0) {
                nyeBEo(strEgsKh);
                return;
            } else {
                this.xDFeab8G.setVisibility(0);
                this.xDFeab8G.setText(this.njNibPNp.getString(F9.W7Cnq5.train_err_dob));
                return;
            }
        }
        if (id2 == F9.N1vNRFSd.date_of_birth) {
            if (this.xDFeab8G.getVisibility() == 0) {
                this.xDFeab8G.setVisibility(8);
            }
            K9.MY3jR mY3jR = new K9.MY3jR(this.qIFPdAS.getText().toString(), this);
            FragmentManager fragmentManager = this.fhDfH;
            if (fragmentManager == null || fragmentManager.tV9jQB5()) {
                return;
            }
            mY3jR.show(this.fhDfH, "datePicker");
            return;
        }
        if (id2 == F9.N1vNRFSd.forgot_userid_text) {
            this.gWHlGdCk.setVisibility(8);
            this.rNBr2J6.setVisibility(0);
            this.utI2b6.setVisibility(8);
            this.rpQQ1bZ.setVisibility(8);
            this.tEbMphw.setVisibility(8);
            this.egwiL.findViewById(i10).setVisibility(8);
            this.jG3Kcwxd.setVisibility(0);
            this.x7Pg0Y.setVisibility(0);
            this.pLwVUFgf.setVisibility(8);
            this.kEFka3.setText(this.njNibPNp.getString(F9.W7Cnq5.irctc_forgot_userid));
            oqgjooY(Ac.RFQ3AA8.GTM_TRAIN_USER_FORGOT_CLCIKED);
            return;
        }
        if (id2 == F9.N1vNRFSd.cancel_btn) {
            jdF33N();
            return;
        }
        if (id2 != F9.N1vNRFSd.dialog_close) {
            if (id2 == F9.N1vNRFSd.transparent_lyt) {
                jdF33N();
                return;
            }
            if (id2 == F9.N1vNRFSd.remove_user_id_close_btn) {
                EditText editText3 = this.zYD7SXW6;
                if (editText3 != null) {
                    editText3.setText("");
                    this.xKNXp.setVisibility(8);
                    gbFHS2(this.njNibPNp, this.zYD7SXW6);
                    fk0tr();
                    for (int i14 = 0; i14 < this.b1ifR025.size(); i14++) {
                        ((RelativeLayout) ((View) this.b1ifR025.get(i14)).findViewById(F9.N1vNRFSd.parent_lyt)).setBackgroundResource(F9.LNd998w.pre_t_train_train_search_class_border_drawable);
                    }
                    return;
                }
                return;
            }
            if (id2 == F9.N1vNRFSd.iv_mobile_otp_clear) {
                EditText editText4 = this.fdmP9GD;
                if (editText4 != null) {
                    editText4.setText("");
                    return;
                }
                return;
            }
            if (id2 == F9.N1vNRFSd.iv_email_otp_clear) {
                EditText editText5 = this.vskcqLTQ;
                if (editText5 != null) {
                    editText5.setText("");
                    return;
                }
                return;
            }
            if (id2 != F9.N1vNRFSd.mobile_clear_button || (editText = this.rVVCuD) == null) {
                return;
            }
            editText.setText("");
            return;
        }
        if (this.v89owQ && !this.fUgw8K) {
            String strIvfTYNl6 = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String string9 = this.zYD7SXW6.getText().toString();
            String string10 = this.rVVCuD.getText().toString();
            String strELbhX59K6 = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E6 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer6 = CJRTrainUtils.sMxPLer();
            Activity activity8 = this.njNibPNp;
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl6, string9, string10, strELbhX59K6, strOsx7Pl0E6, strSMxPLer6, "irctc_forgot_password_popup_cross_button_clicked", "/trains/traveller-details", activity8, CJRTrainUtils.oyaOvpOs(activity8));
        } else if (this.fUgw8K) {
            String strIvfTYNl7 = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String string11 = this.zYD7SXW6.getText().toString();
            String string12 = this.rVVCuD.getText().toString();
            String strELbhX59K7 = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E7 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer7 = CJRTrainUtils.sMxPLer();
            Activity activity9 = this.njNibPNp;
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl7, string11, string12, strELbhX59K7, strOsx7Pl0E7, strSMxPLer7, "irctc_forgot_password_popup_reset_cross", "/trains/traveller-details", activity9, CJRTrainUtils.oyaOvpOs(activity9));
        } else if (this.j22Ow9vN && !this.vuQglJb) {
            String strIvfTYNl8 = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String strELbhX59K8 = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E8 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer8 = CJRTrainUtils.sMxPLer();
            Activity activity10 = this.njNibPNp;
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl8, strELbhX59K8, strOsx7Pl0E8, strSMxPLer8, null, null, "forgot_userid_closed", "/trains/traveller-details", activity10, CJRTrainUtils.oyaOvpOs(activity10));
        } else if (this.vuQglJb) {
            String strIvfTYNl9 = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String strELbhX59K9 = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String strOsx7Pl0E9 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer9 = CJRTrainUtils.sMxPLer();
            Activity activity11 = this.njNibPNp;
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl9, strELbhX59K9, strOsx7Pl0E9, strSMxPLer9, null, null, "forgot_userid_reset_success_cross", "/trains/traveller-details", activity11, CJRTrainUtils.oyaOvpOs(activity11));
        } else if (this.iSYsk6K) {
            String strIvfTYNl10 = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String string13 = this.zYD7SXW6.getText().toString();
            String strELbhX59K10 = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String str3 = this.v5dmPkk;
            String str4 = this.mMP995;
            String strOsx7Pl0E10 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer10 = CJRTrainUtils.sMxPLer();
            Activity activity12 = this.njNibPNp;
            CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", strIvfTYNl10, string13, strELbhX59K10, str3, str4, strOsx7Pl0E10, strSMxPLer10, null, null, "create_irctc_account_irctc_account_successfully_created_popup_cross_clicked", "/trains/traveller-details", activity12, CJRTrainUtils.oyaOvpOs(activity12));
        }
        jdF33N();
        fIz14cTt();
    }

    @Override // L9.AAnYcst
    public void onSmsReceived(String str, String str2) {
        String strBYzRfh = p497q7.Lx1jI.bYzRfh(str, str2);
        if (strBYzRfh != null) {
            if (this.fdmP9GD != null) {
                p497q7.Lx1jI.cSLNcU(p497q7.SFMiYa.KEY_VAL_OTP, "----Setting OTP-------" + strBYzRfh);
                this.fdmP9GD.setText(strBYzRfh);
            }
            zgyCN88q();
        }
    }

    public final void oqgjooY(String str) {
        try {
            String strMdZSo = p497q7.Lx1jI.mdZSo(this.njNibPNp);
            HashMap map = new HashMap();
            if (strMdZSo != null && !TextUtils.isEmpty(strMdZSo)) {
                map.put(Ac.RFQ3AA8.GTM_TRAIN_USER_ID, strMdZSo);
            }
            map.put("screenName", Ac.RFQ3AA8.GTM_TRAIN_SEARCH_SCREEN_NAME);
            map.put(Ac.RFQ3AA8.GTM_KEY_ITEM_POSITION, 0);
            SFMiYa.eszJ2B0a().sendCustomEventWithMap(str, map, this.njNibPNp);
        } catch (Exception unused) {
        }
    }

    public final void pGHyP() {
        if (!TextUtils.isEmpty(this.qOG2riO)) {
            SFMiYa.eszJ2B0a().handleDeeplink(this.njNibPNp, this.qOG2riO, new Bundle());
        } else {
            if (com.travel.train.utils.W7Cnq5.dUI84() == null || TextUtils.isEmpty(com.travel.train.utils.W7Cnq5.dUI84().getCreateIrctcAccountWebpageUrl())) {
                return;
            }
            CJRTrainUtils.wtGiK9b(this.njNibPNp, com.travel.train.utils.W7Cnq5.dUI84().getCreateIrctcAccountWebpageUrl(), "");
        }
    }

    public final void pXVfQS() {
        RoboTextView roboTextView = (RoboTextView) this.egwiL.findViewById(F9.N1vNRFSd.irctc_create_account_txt);
        this.xINpNt2d = roboTextView;
        roboTextView.setOnClickListener(this);
        String string = this.njNibPNp.getString(F9.W7Cnq5.irctc_create_account_text);
        this.xINpNt2d.setText(string);
        String string2 = this.njNibPNp.getString(F9.W7Cnq5.click_here_text);
        int iIndexOf = string.indexOf(string2);
        this.xINpNt2d.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(this.xINpNt2d.getText());
        if (iIndexOf != -1) {
            try {
                spannableString.setSpan(new JQAVH(""), iIndexOf, string2.length() + iIndexOf, 33);
            } catch (Exception unused) {
            }
        }
        this.xINpNt2d.setText(spannableString);
    }

    public final void qCP0O() {
        this.qfNLGfG.setVisibility(0);
        this.pz7TsV.setVisibility(0);
        this.dNE3s.setVisibility(0);
        this.nhkrxQ.setVisibility(0);
        this.utI2b6.setVisibility(8);
        this.rpQQ1bZ.setVisibility(8);
        this.nhkrxQ.setText(this.njNibPNp.getString(F9.W7Cnq5.otp_sent_msg, this.vo5p9AUA));
        TextView textView = this.bBHqyf;
        Activity activity = this.njNibPNp;
        int i10 = F9.W7Cnq5.resend_otp;
        textView.setText(activity.getString(i10));
        this.xnFvJEz.setText(this.njNibPNp.getString(i10));
        View view = this.fuOP47Cb;
        Activity activity2 = this.njNibPNp;
        int i11 = F9.AAnYcst.train_not_confirmed_otp;
        view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity2, i11));
        this.pl7gz.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, i11));
    }

    public final void rCZ0V(String str) {
        this.mmRtg.setVisibility(0);
        if (TextUtils.isEmpty(str)) {
            this.mmRtg.setText(this.njNibPNp.getString(F9.W7Cnq5.train_enter_user_id));
        } else {
            this.mmRtg.setText(str);
        }
    }

    public final /* synthetic */ void rrOpSI(View view) {
        this.zYD7SXW6.setFocusableInTouchMode(true);
        gbFHS2(this.njNibPNp, this.zYD7SXW6);
    }

    public final void sVizei() {
        LinearLayout linearLayout = this.lxTJQA;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(this.gzG2nSGx);
        }
    }

    public void sgXstV(CJRIRCTCUserStatus cJRIRCTCUserStatus) {
        if (this.jac3rpKK == null) {
            oFBLnx7();
        }
        this.xKNXp.setVisibility(0);
        this.yTL1Gt.setVisibility(8);
        this.gWHlGdCk.setVisibility(8);
        this.pLwVUFgf.setVisibility(8);
        this.egwiL.findViewById(F9.N1vNRFSd.button_lyt).setVisibility(8);
        this.tEbMphw.setVisibility(8);
        this.unpHX.setVisibility(0);
        this.hPPIn.setVisibility(8);
        this.kEFka3.setText(this.njNibPNp.getString(F9.W7Cnq5.verification_text));
        this.w8CBmK.setText(this.njNibPNp.getString(F9.W7Cnq5.submit));
        if (cJRIRCTCUserStatus.getUserBody().getMobile().equalsIgnoreCase(SDKConstants.FALSE) && cJRIRCTCUserStatus.getUserBody().getmEmail().equalsIgnoreCase(SDKConstants.FALSE)) {
            this.gCEutX = Bv3FS.BOTH_PENDING;
            qCP0O();
            wZvYQ("B");
        } else if (cJRIRCTCUserStatus.getUserBody().getmEmail().equalsIgnoreCase(SDKConstants.FALSE)) {
            this.gCEutX = Bv3FS.EMAIL_PENDING;
            zlPyDfl();
            wZvYQ("E");
        } else if (cJRIRCTCUserStatus.getUserBody().getMobile().equalsIgnoreCase(SDKConstants.FALSE)) {
            this.gCEutX = Bv3FS.MOBILE_PENDING;
            ajI4U();
            kOOHmYh();
            wZvYQ("M");
        }
    }

    public final void supclA() {
        LinearLayout linearLayout = this.lxTJQA;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.gzG2nSGx);
        }
    }

    public final void wZvYQ(String str) {
        String str2 = SFMiYa.eszJ2B0a().getAppManagerStringValue("resendOtp", "") + "?type=" + str + "&";
        String str3 = this.vo5p9AUA;
        if (str3 == null || TextUtils.isEmpty(str3)) {
            return;
        }
        String str4 = str2 + "userId=" + this.vo5p9AUA;
        Activity activity = this.njNibPNp;
        iQPti(activity, activity.getString(F9.W7Cnq5.please_wait_progress_msg));
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this.njNibPNp).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_irctc_login_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str4).setRequestHeaders(CJRTrainUtils.zPJpxWz(this.njNibPNp)).setModel(new CJRTrainResendOTP()).setPaytmCommonApiListener(this).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        if (p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            yRhi0ouT(cJRCommonNetworkCallBuild);
        }
    }

    public final void wtGiK9b(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        Activity activity = this.njNibPNp;
        iQPti(activity, activity.getString(F9.W7Cnq5.verifying_otp));
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this.njNibPNp).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_irctc_login_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str).setRequestHeaders(CJRTrainUtils.zPJpxWz(this.njNibPNp)).setModel(new CJRTrainVerifyOTP()).setPaytmCommonApiListener(this).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        if (p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            yRhi0ouT(cJRCommonNetworkCallBuild);
        }
    }

    public void yRhi0ouT(final CJRCommonNetworkCall cJRCommonNetworkCall) {
        if (this.njNibPNp == null) {
            return;
        }
        final JmXmcSi jmXmcSi = new JmXmcSi(this.njNibPNp);
        jmXmcSi.setTitle(this.njNibPNp.getResources().getString(F9.W7Cnq5.no_connection));
        jmXmcSi.zDWsfFRp(this.njNibPNp.getResources().getString(F9.W7Cnq5.no_internet_train));
        jmXmcSi.eLbhX59K(-3, this.njNibPNp.getString(F9.W7Cnq5.network_retry_yes), new View.OnClickListener() { // from class: com.travel.train.utils.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.gOqrBax(jmXmcSi, cJRCommonNetworkCall, view);
            }
        });
        jmXmcSi.show();
    }

    public final void ydGaB1bU(CJRTrainVerifyOTP cJRTrainVerifyOTP) {
        if (cJRTrainVerifyOTP.getVerifyOTPStatus() == null || !cJRTrainVerifyOTP.getVerifyOTPStatus().getResult().equalsIgnoreCase("success")) {
            if (cJRTrainVerifyOTP.getVerifyOTPStatus() == null || !cJRTrainVerifyOTP.getVerifyOTPStatus().getResult().equalsIgnoreCase("failure")) {
                return;
            }
            String message = cJRTrainVerifyOTP.getVerifyOTPStatus().getResendOTPMessage() != null ? cJRTrainVerifyOTP.getVerifyOTPStatus().getResendOTPMessage().getMessage() : "";
            String strIvfTYNl = com.travel.train.utils.W7Cnq5.ivfTYNl();
            String string = this.zYD7SXW6.getText().toString();
            String strELbhX59K = com.travel.train.utils.W7Cnq5.eLbhX59K();
            String str = this.v5dmPkk;
            String str2 = this.mMP995;
            String strOsx7Pl0E = com.travel.train.utils.W7Cnq5.osx7Pl0E();
            String strSMxPLer = CJRTrainUtils.sMxPLer();
            Activity activity = this.njNibPNp;
            CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", strIvfTYNl, string, strELbhX59K, str, str2, "Failed", message, strOsx7Pl0E, strSMxPLer, "create_irctc_account_irctc_account_submit_successful_or_failed", "/trains/traveller-details", activity, CJRTrainUtils.oyaOvpOs(activity));
            cn2fu("");
            return;
        }
        this.iSYsk6K = true;
        String strIvfTYNl2 = com.travel.train.utils.W7Cnq5.ivfTYNl();
        String string2 = this.zYD7SXW6.getText().toString();
        String strELbhX59K2 = com.travel.train.utils.W7Cnq5.eLbhX59K();
        String str3 = this.v5dmPkk;
        String str4 = this.mMP995;
        String strOsx7Pl0E2 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
        String strSMxPLer2 = CJRTrainUtils.sMxPLer();
        Activity activity2 = this.njNibPNp;
        CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", strIvfTYNl2, string2, strELbhX59K2, str3, str4, "Successful", null, strOsx7Pl0E2, strSMxPLer2, "create_irctc_account_irctc_account_submit_successful_or_failed", "/trains/traveller-details", activity2, CJRTrainUtils.oyaOvpOs(activity2));
        String strIvfTYNl3 = com.travel.train.utils.W7Cnq5.ivfTYNl();
        String string3 = this.zYD7SXW6.getText().toString();
        String strELbhX59K3 = com.travel.train.utils.W7Cnq5.eLbhX59K();
        String str5 = this.v5dmPkk;
        String str6 = this.mMP995;
        String strOsx7Pl0E3 = com.travel.train.utils.W7Cnq5.osx7Pl0E();
        String strSMxPLer3 = CJRTrainUtils.sMxPLer();
        Activity activity3 = this.njNibPNp;
        CJRTrainUtils.d3penA("train_traveller_details_and_irctc_page", strIvfTYNl3, string3, strELbhX59K3, str5, str6, strOsx7Pl0E3, strSMxPLer3, null, null, "create_irctc_account_irctc_account_successfully_created_popup_loaded", "/trains/traveller-details", activity3, CJRTrainUtils.oyaOvpOs(activity3));
        CJRTrainUtils.eLbhX59K(this.njNibPNp, this.vo5p9AUA);
        this.egwiL.findViewById(F9.N1vNRFSd.irctc_login_lyt).setVisibility(8);
        this.egwiL.findViewById(F9.N1vNRFSd.irctc_success_lyt).setVisibility(0);
        View view = this.fuOP47Cb;
        Activity activity4 = this.njNibPNp;
        int i10 = F9.AAnYcst.available_text_color;
        view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity4, i10));
        this.pl7gz.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, i10));
        fIz14cTt();
        ((TextView) this.egwiL.findViewById(F9.N1vNRFSd.irctc_continue_text)).setOnClickListener(new GU39Hcg());
    }

    public final /* synthetic */ void yiLiUsMh(View view) {
        Dialog dialog = this.jac3rpKK;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        String strIvfTYNl = com.travel.train.utils.W7Cnq5.ivfTYNl();
        String string = this.zYD7SXW6.getText().toString();
        String string2 = this.rVVCuD.getText().toString();
        String strELbhX59K = com.travel.train.utils.W7Cnq5.eLbhX59K();
        String strOsx7Pl0E = com.travel.train.utils.W7Cnq5.osx7Pl0E();
        String strSMxPLer = CJRTrainUtils.sMxPLer();
        Activity activity = this.njNibPNp;
        CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", strIvfTYNl, string, string2, strELbhX59K, strOsx7Pl0E, strSMxPLer, "irctc_forgot_password_popup_reset_cross", "/trains/traveller-details", activity, CJRTrainUtils.oyaOvpOs(activity));
        this.jac3rpKK.dismiss();
    }

    public boolean z3luKc() {
        return this.v89owQ;
    }

    public final void zlPyDfl() {
        this.qfNLGfG.setVisibility(0);
        this.pz7TsV.setVisibility(8);
        this.dNE3s.setVisibility(0);
        this.utI2b6.setVisibility(8);
        this.rpQQ1bZ.setVisibility(8);
        this.bBHqyf.setText(this.njNibPNp.getString(F9.W7Cnq5.verified));
        this.xnFvJEz.setText(this.njNibPNp.getString(F9.W7Cnq5.resend_otp));
        this.fuOP47Cb.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, F9.AAnYcst.available_text_color));
        this.pl7gz.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, F9.AAnYcst.train_not_confirmed_otp));
    }

    public final void f4bPf(CJRTrainForgotUserId cJRTrainForgotUserId) {
        if (cJRTrainForgotUserId.getForgotUserIsStatus() != null && cJRTrainForgotUserId.getForgotUserIsStatus().getResult() != null && cJRTrainForgotUserId.getForgotUserIsStatus().getResult().equalsIgnoreCase(UMYqOM.laDctTLsHqI)) {
            this.vuQglJb = true;
            this.x7Pg0Y.setVisibility(8);
            this.rNBr2J6.setVisibility(8);
            this.nhkrxQ.setVisibility(0);
            this.ytgMq.setVisibility(0);
            this.cYUiV.setVisibility(8);
            if (cJRTrainForgotUserId.getForgotUserIdBody() != null && cJRTrainForgotUserId.getForgotUserIdBody().getStatus() != null) {
                this.nhkrxQ.setText(cJRTrainForgotUserId.getForgotUserIdBody().getStatus());
                this.nhkrxQ.setTextColor(this.njNibPNp.getResources().getColor(F9.AAnYcst.color_666666));
            }
        }
        fIz14cTt();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (N1vNRFSd.this.iAc5tE.getVisibility() == 0) {
                N1vNRFSd.this.iAc5tE.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (charSequence.length() > 0) {
                N1vNRFSd.this.sRtu3PUY.setVisibility(0);
            } else {
                N1vNRFSd.this.sRtu3PUY.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }

    /* JADX INFO: renamed from: com.travel.train.utils.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1303N1vNRFSd implements TextWatcher {
        public C1303N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (N1vNRFSd.this.mmRtg.getVisibility() == 0) {
                N1vNRFSd.this.mmRtg.setVisibility(8);
            }
            if (N1vNRFSd.this.hPPIn.getVisibility() == 0) {
                N1vNRFSd.this.hPPIn.setVisibility(8);
                N1vNRFSd.this.tEbMphw.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(N1vNRFSd.this.njNibPNp, F9.AAnYcst.bg_grid_grey));
            }
            N1vNRFSd.this.zYD7SXW6.setSelection(N1vNRFSd.this.zYD7SXW6.getText().length());
            if (N1vNRFSd.this.zYD7SXW6.getText().length() <= 0 || N1vNRFSd.this.kEFka3.getText().equals(N1vNRFSd.this.njNibPNp.getString(F9.W7Cnq5.forgot_password_txt))) {
                N1vNRFSd.this.gmzPK.setVisibility(8);
                N1vNRFSd.this.t6vEnjR.setVisibility(8);
            } else {
                N1vNRFSd.this.gmzPK.setVisibility(0);
                N1vNRFSd.this.t6vEnjR.setVisibility(0);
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
    public class W7Cnq5 implements TextWatcher {
        public W7Cnq5() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (N1vNRFSd.this.zigsCJW.getVisibility() == 0) {
                N1vNRFSd.this.zigsCJW.setVisibility(8);
            }
            if (N1vNRFSd.this.ca3iT.getVisibility() == 0) {
                N1vNRFSd.this.ca3iT.setVisibility(8);
            }
            if (charSequence.length() > 0) {
                N1vNRFSd.this.lw3QOa.setVisibility(0);
            } else {
                N1vNRFSd.this.lw3QOa.setVisibility(8);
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
    public class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (N1vNRFSd.this.i2VlO.getVisibility() == 0) {
                N1vNRFSd.this.i2VlO.setVisibility(8);
            }
            if (N1vNRFSd.this.ca3iT.getVisibility() == 0) {
                N1vNRFSd.this.ca3iT.setVisibility(8);
            }
            if (charSequence.length() > 0) {
                N1vNRFSd.this.cOkM2.setVisibility(0);
            } else {
                N1vNRFSd.this.cOkM2.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public final void ceTXybVl(String str, String str2) {
    }
}
