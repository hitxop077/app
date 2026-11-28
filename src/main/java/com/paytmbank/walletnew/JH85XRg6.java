package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.paymentslimit.activity.AJRPaymentLimitHomePageNew;
import com.paytmbank.walletnew.paymentslimit.activity.AJRPaymentLimitOTP;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import com.paytmbank.walletnew.paymentslimit.utility.PaymentLimitsCompoundView;
import easypay.manager.Constants;
import java.io.PrintStream;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JH85XRg6 implements Htm2j0A, MVzvE {
    public static final MY3jR pz7TsV = new MY3jR(null);
    public String fdmP9GD;
    public Map gmzPK;
    public Context njNibPNp;
    public final AppCompatActivity vo5p9AUA;
    public LNzHhbfh vskcqLTQ;
    public int xINpNt2d;
    public ProgressDialog zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String str, Object obj) {
            String str2 = new DecimalFormat(str).format(obj);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        public final String eszJ2B0a(float f10) {
            Math.round(f10);
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            if (f10 < 1000.0f) {
                return aXYSYCVY("###", Float.valueOf(f10));
            }
            float f11 = 1000;
            float f12 = f10 % f11;
            return aXYSYCVY(",##", Integer.valueOf((int) (f10 / f11))) + "," + aXYSYCVY("000", Float.valueOf(f12));
        }

        public MY3jR() {
        }
    }

    public JH85XRg6(Context context, AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
        this.vo5p9AUA = appCompatActivity;
    }

    public static final void osx7Pl0E(DialogInterface.OnClickListener onClickListener, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i10);
        }
    }

    public static final void rjljd6i(JH85XRg6 jH85XRg6, AXWzg4r aXWzg4r, DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.cancel();
        if (!p497q7.Lx1jI.eGN7m5(jH85XRg6.njNibPNp)) {
            jH85XRg6.oZ7qYn(aXWzg4r);
            return;
        }
        Context context = jH85XRg6.njNibPNp;
        jH85XRg6.ivfTYNl(context, context.getString(KOcix7AQ.please_wait));
        PBCommonNetworkCall pBCommonNetworkCallEszJ2B0a = aXWzg4r.eszJ2B0a();
        Intrinsics.checkNotNull(pBCommonNetworkCallEszJ2B0a);
        pBCommonNetworkCallEszJ2B0a.performNetworkRequest();
    }

    public final SpannableStringBuilder aXYSYCVY(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        spannableStringBuilder.setSpan(new StyleSpan(1), StringsKt.lastIndexOf$default((CharSequence) text, " ", 0, false, 6, (Object) null), text.length(), 18);
        return spannableStringBuilder;
    }

    @Override // com.paytmbank.walletnew.Htm2j0A
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public void onResponse(PBNetworkDataModel pBNetworkDataModel) {
        oyaOvpOs();
        if (pBNetworkDataModel instanceof Vq9PQRN) {
            Vq9PQRN vq9PQRN = (Vq9PQRN) pBNetworkDataModel;
            if (StringsKt.equals("OTP_1015", vq9PQRN.f3236b, true)) {
                Intent intent = new Intent(this.njNibPNp, (Class<?>) AJRPaymentLimitOTP.class);
                intent.putExtra(p497q7.SFMiYa.KEY_OTP_STATE, vq9PQRN.f3238d);
                AppCompatActivity appCompatActivity = this.vo5p9AUA;
                Intrinsics.checkNotNull(appCompatActivity);
                appCompatActivity.startActivityForResult(intent, 0);
            } else {
                Context context = this.njNibPNp;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                p497q7.Lx1jI.vX83xAS8((Activity) context, null, vq9PQRN.f3237c);
            }
        }
        if (!(pBNetworkDataModel instanceof LNzHhbfh)) {
            if (pBNetworkDataModel instanceof NTSBUX) {
                NTSBUX ntsbux = (NTSBUX) pBNetworkDataModel;
                if (ntsbux.a() == null || ntsbux.a().d() == null) {
                    return;
                }
                String strD = ntsbux.a().d();
                Intrinsics.checkNotNullExpressionValue(strD, "getWalletGrade(...)");
                BDbwc.vZVj6pRS(this.njNibPNp, strD);
                LNzHhbfh lNzHhbfh = this.vskcqLTQ;
                Intrinsics.checkNotNull(lNzHhbfh);
                LNzHhbfh.AAnYcst userLimitConfig = lNzHhbfh.f2634b;
                Intrinsics.checkNotNullExpressionValue(userLimitConfig, "userLimitConfig");
                LNzHhbfh lNzHhbfh2 = this.vskcqLTQ;
                Intrinsics.checkNotNull(lNzHhbfh2);
                LNzHhbfh.RFQ3AA8 limitDetails = lNzHhbfh2.f2635c;
                Intrinsics.checkNotNullExpressionValue(limitDetails, "limitDetails");
                zPJpxWz(userLimitConfig, limitDetails);
                return;
            }
            return;
        }
        LNzHhbfh lNzHhbfh3 = (LNzHhbfh) pBNetworkDataModel;
        this.vskcqLTQ = lNzHhbfh3;
        Intrinsics.checkNotNull(lNzHhbfh3);
        if (lNzHhbfh3.f2634b != null) {
            PrintStream printStream = System.out;
            rJCQt16();
            printStream.getClass();
            if (p497q7.IJQvNt.aXYSYCVY(rJCQt16())) {
                yxejkub();
                return;
            }
            LNzHhbfh lNzHhbfh4 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh4);
            LNzHhbfh.AAnYcst userLimitConfig2 = lNzHhbfh4.f2634b;
            Intrinsics.checkNotNullExpressionValue(userLimitConfig2, "userLimitConfig");
            LNzHhbfh lNzHhbfh5 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh5);
            LNzHhbfh.RFQ3AA8 limitDetails2 = lNzHhbfh5.f2635c;
            Intrinsics.checkNotNullExpressionValue(limitDetails2, "limitDetails");
            zPJpxWz(userLimitConfig2, limitDetails2);
        }
    }

    public final BfwhFBL eLbhX59K(JSONObject jSONObject) {
        String strRjljd6i;
        String paymentLimitUpdateURL = PaymentsLimitHelper.getProvider().getPaymentLimitUpdateURL();
        HashMap map = new HashMap();
        String bankSSOToken = PaymentsLimitHelper.getProvider().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            strRjljd6i = "";
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        new HashMap().put("screen_name", JH85XRg6.class.getSimpleName());
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new BfwhFBL(paymentLimitUpdateURL, this, this, new Vq9PQRN(), null, map, string, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, "RemoteDataRepository");
    }

    public final Drawable eszJ2B0a(ProgressBar progressBar) {
        Drawable progressDrawable = progressBar.getProgressDrawable();
        Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
        Drawable drawable = layerDrawable.getDrawable(0);
        Drawable drawable2 = layerDrawable.getDrawable(1);
        int iRgb = Color.rgb(232, 237, 241);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(iRgb, mode);
        int progress = progressBar.getProgress();
        if (progress >= 0 && progress <= 50) {
            drawable2.setColorFilter(Color.rgb(33, 193, 122), mode);
            return layerDrawable;
        }
        if (progress < 51 || progress > 75) {
            drawable2.setColorFilter(Color.rgb(255, 75, 85), mode);
            return layerDrawable;
        }
        drawable2.setColorFilter(Color.rgb(245, Constants.ACTION_NB_WV_LOGIN_CLICKED, 9), mode);
        return layerDrawable;
    }

    public final void ivfTYNl(Context context, String str) {
        AppCompatActivity appCompatActivity;
        if (context != null || (appCompatActivity = this.vo5p9AUA) == null || appCompatActivity.isFinishing()) {
            ProgressDialog progressDialog = this.zYD7SXW6;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (progressDialog.isShowing()) {
                    return;
                }
            }
            ProgressDialog progressDialog2 = new ProgressDialog(this.vo5p9AUA);
            this.zYD7SXW6 = progressDialog2;
            try {
                Intrinsics.checkNotNull(progressDialog2);
                progressDialog2.setProgressStyle(0);
                ProgressDialog progressDialog3 = this.zYD7SXW6;
                Intrinsics.checkNotNull(progressDialog3);
                progressDialog3.setMessage(str);
                ProgressDialog progressDialog4 = this.zYD7SXW6;
                Intrinsics.checkNotNull(progressDialog4);
                progressDialog4.setCancelable(false);
                ProgressDialog progressDialog5 = this.zYD7SXW6;
                Intrinsics.checkNotNull(progressDialog5);
                progressDialog5.setCanceledOnTouchOutside(false);
                ProgressDialog progressDialog6 = this.zYD7SXW6;
                Intrinsics.checkNotNull(progressDialog6);
                progressDialog6.show();
            } catch (IllegalArgumentException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
            } catch (Exception unused) {
            }
        }
    }

    public final String jAM6dcNA() {
        if (StringsKt.equals(this.fdmP9GD, "Merchants", true)) {
            this.xINpNt2d = 1;
        } else if (StringsKt.equals(this.fdmP9GD, "Paytm Users", true)) {
            this.xINpNt2d = 0;
        } else if (StringsKt.equals(this.fdmP9GD, "Send Money to Bank", true)) {
            this.xINpNt2d = 2;
        }
        int i10 = this.xINpNt2d;
        if (i10 == 1) {
            return "PURCHASE_LIMIT";
        }
        return i10 == 2 ? "WALLET_TO_BANK_TRANSFER_LIMIT" : "WALLET_TO_WALLET_TRANSFER_LIMIT";
    }

    public final void mTWLV(JSONObject jSONObject) {
        String bankSSOToken = PaymentsLimitHelper.getProvider().getBankSSOToken();
        if ((bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
            return;
        }
        BfwhFBL bfwhFBLELbhX59K = eLbhX59K(jSONObject);
        if (!p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            oZ7qYn(bfwhFBLELbhX59K);
            return;
        }
        Context context = this.njNibPNp;
        ivfTYNl(context, context.getString(KOcix7AQ.please_wait));
        bfwhFBLELbhX59K.ivfTYNl();
    }

    public final boolean n84TFkA9() {
        try {
            Map map = this.gmzPK;
            Intrinsics.checkNotNull(map);
            Object obj = map.get("etDailyLimitAmountToBeSpent");
            Intrinsics.checkNotNull(obj);
            if (((EditText) obj).getText().length() != 0) {
                Map map2 = this.gmzPK;
                Intrinsics.checkNotNull(map2);
                Object obj2 = map2.get("etMonthlyLimitAmountToBeSpent");
                Intrinsics.checkNotNull(obj2);
                if (((EditText) obj2).getText().length() != 0) {
                    Map map3 = this.gmzPK;
                    Intrinsics.checkNotNull(map3);
                    Object obj3 = map3.get("etDailyLimitAmountToBeSpent");
                    Intrinsics.checkNotNull(obj3);
                    int i10 = Integer.parseInt(((EditText) obj3).getText().toString());
                    Map map4 = this.gmzPK;
                    Intrinsics.checkNotNull(map4);
                    Object obj4 = map4.get("etMonthlyLimitAmountToBeSpent");
                    Intrinsics.checkNotNull(obj4);
                    if (i10 > Integer.parseInt(((EditText) obj4).getText().toString())) {
                        String string = this.njNibPNp.getString(KOcix7AQ.wallet_msg_error_monthly_amount_limit);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        q1ORKN(null, string, null);
                        Map map5 = this.gmzPK;
                        Intrinsics.checkNotNull(map5);
                        Object obj5 = map5.get("etMonthlyLimitAmountToBeSpent");
                        Intrinsics.checkNotNull(obj5);
                        ((EditText) obj5).requestFocus();
                        return false;
                    }
                }
            }
            Map map6 = this.gmzPK;
            Intrinsics.checkNotNull(map6);
            Object obj6 = map6.get("etDailyLimitNumberOfPayments");
            Intrinsics.checkNotNull(obj6);
            if (((EditText) obj6).getText().length() == 0) {
                return true;
            }
            Map map7 = this.gmzPK;
            Intrinsics.checkNotNull(map7);
            Object obj7 = map7.get("etMonthlyLimitNumberOfPayments");
            Intrinsics.checkNotNull(obj7);
            if (((EditText) obj7).getText().length() == 0) {
                return true;
            }
            Map map8 = this.gmzPK;
            Intrinsics.checkNotNull(map8);
            Object obj8 = map8.get("etDailyLimitNumberOfPayments");
            Intrinsics.checkNotNull(obj8);
            int i11 = Integer.parseInt(((EditText) obj8).getText().toString());
            Map map9 = this.gmzPK;
            Intrinsics.checkNotNull(map9);
            Object obj9 = map9.get("etMonthlyLimitNumberOfPayments");
            Intrinsics.checkNotNull(obj9);
            if (i11 <= Integer.parseInt(((EditText) obj9).getText().toString())) {
                return true;
            }
            String string2 = this.njNibPNp.getString(KOcix7AQ.wallet_msg_error_monthly_transctions_limit);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            q1ORKN(null, string2, null);
            Map map10 = this.gmzPK;
            Intrinsics.checkNotNull(map10);
            Object obj10 = map10.get("etMonthlyLimitNumberOfPayments");
            Intrinsics.checkNotNull(obj10);
            ((EditText) obj10).requestFocus();
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void oZ7qYn(final AXWzg4r request) {
        Intrinsics.checkNotNullParameter(request, "request");
        AlertDialog.Builder builder = new AlertDialog.Builder(this.njNibPNp);
        builder.setTitle(this.njNibPNp.getResources().getString(KOcix7AQ.no_connection));
        builder.setMessage(this.njNibPNp.getResources().getString(KOcix7AQ.no_internet));
        builder.setPositiveButton(this.njNibPNp.getResources().getString(KOcix7AQ.network_retry_yes), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.HX5kI
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                JH85XRg6.rjljd6i(this.njNibPNp, request, dialogInterface, i10);
            }
        });
        builder.show();
    }

    @Override // com.paytmbank.walletnew.MVzvE
    public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        oyaOvpOs();
        if (((pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != -1) && pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 410) || ((pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 401) || (pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 403))) {
            PaymentsLimitHelper.getProvider().handleSessionTimeOut(this.vo5p9AUA);
            return;
        }
        AppCompatActivity appCompatActivity = this.vo5p9AUA;
        Intrinsics.checkNotNull(appCompatActivity);
        QcDUa5.zDWsfFRp(appCompatActivity, pBNetworkCustomError, JH85XRg6.class.getSimpleName());
    }

    public final void oyaOvpOs() {
        AppCompatActivity appCompatActivity;
        try {
            ProgressDialog progressDialog = this.zYD7SXW6;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (!progressDialog.isShowing() || (appCompatActivity = this.vo5p9AUA) == null || appCompatActivity.isFinishing()) {
                    return;
                }
                ProgressDialog progressDialog2 = this.zYD7SXW6;
                Intrinsics.checkNotNull(progressDialog2);
                progressDialog2.dismiss();
                this.zYD7SXW6 = null;
            }
        } catch (Exception unused) {
        }
    }

    public final void q1ORKN(String str, String str2, final DialogInterface.OnClickListener onClickListener) {
        try {
            AppCompatActivity appCompatActivity = this.vo5p9AUA;
            if (appCompatActivity != null && appCompatActivity.isFinishing()) {
                return;
            }
        } catch (ClassCastException unused) {
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.vo5p9AUA);
        builder.setTitle(str);
        builder.setMessage(str2);
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.XLs0bX
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                JH85XRg6.osx7Pl0E(onClickListener, dialogInterface, i10);
            }
        });
        builder.create().show();
    }

    public final void qLLw0g(PaymentLimitsCompoundView paymentLimitsCompoundView, String paymentLimitType) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(paymentLimitsCompoundView, "paymentLimitsCompoundView");
        Intrinsics.checkNotNullParameter(paymentLimitType, "paymentLimitType");
        if (StringsKt.equals(paymentLimitType, "Merchants", true)) {
            LNzHhbfh lNzHhbfh = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh);
            str = lNzHhbfh.f2634b.f2637c.f2645c.f2639b.f2652c;
            LNzHhbfh lNzHhbfh2 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh2);
            str2 = lNzHhbfh2.f2634b.f2637c.f2645c.f2639b.f2651b;
            LNzHhbfh lNzHhbfh3 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh3);
            str3 = lNzHhbfh3.f2634b.f2637c.f2645c.f2640c.f2652c;
            LNzHhbfh lNzHhbfh4 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh4);
            str4 = lNzHhbfh4.f2634b.f2637c.f2645c.f2640c.f2651b;
        } else if (StringsKt.equals(paymentLimitType, "Paytm Users", true)) {
            LNzHhbfh lNzHhbfh5 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh5);
            str = lNzHhbfh5.f2634b.f2638d.f2645c.f2639b.f2652c;
            LNzHhbfh lNzHhbfh6 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh6);
            str2 = lNzHhbfh6.f2634b.f2638d.f2645c.f2639b.f2651b;
            LNzHhbfh lNzHhbfh7 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh7);
            str3 = lNzHhbfh7.f2634b.f2638d.f2645c.f2640c.f2652c;
            LNzHhbfh lNzHhbfh8 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh8);
            str4 = lNzHhbfh8.f2634b.f2638d.f2645c.f2640c.f2651b;
        } else {
            LNzHhbfh lNzHhbfh9 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh9);
            str = lNzHhbfh9.f2634b.f2636b.f2645c.f2639b.f2652c;
            LNzHhbfh lNzHhbfh10 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh10);
            str2 = lNzHhbfh10.f2634b.f2636b.f2645c.f2639b.f2651b;
            LNzHhbfh lNzHhbfh11 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh11);
            str3 = lNzHhbfh11.f2634b.f2636b.f2645c.f2640c.f2652c;
            LNzHhbfh lNzHhbfh12 = this.vskcqLTQ;
            Intrinsics.checkNotNull(lNzHhbfh12);
            str4 = lNzHhbfh12.f2634b.f2636b.f2645c.f2640c.f2651b;
        }
        paymentLimitsCompoundView.qLTwSRg.setText(str);
        paymentLimitsCompoundView.kEFka3.setText(str2);
        paymentLimitsCompoundView.nhkrxQ.setText(str3);
        paymentLimitsCompoundView.gzG2nSGx.setText(str4);
    }

    public final String rJCQt16() {
        return BDbwc.yTRok27e(this.njNibPNp);
    }

    public final JSONObject rtsRj() {
        Intrinsics.checkNotNullExpressionValue(this.njNibPNp.getString(KOcix7AQ.wallet_no_limit), "getString(...)");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            Map map = this.gmzPK;
            Intrinsics.checkNotNull(map);
            Object obj = map.get("etDailyLimitAmountToBeSpent");
            Intrinsics.checkNotNull(obj);
            if (((EditText) obj).getText().length() != 0) {
                Map map2 = this.gmzPK;
                Intrinsics.checkNotNull(map2);
                Object obj2 = map2.get("etDailyLimitAmountToBeSpent");
                Intrinsics.checkNotNull(obj2);
                jSONObject5.put("amount", ((EditText) obj2).getText().toString());
            }
            Map map3 = this.gmzPK;
            Intrinsics.checkNotNull(map3);
            Object obj3 = map3.get("etDailyLimitNumberOfPayments");
            Intrinsics.checkNotNull(obj3);
            if (((EditText) obj3).getText().length() != 0) {
                Map map4 = this.gmzPK;
                Intrinsics.checkNotNull(map4);
                Object obj4 = map4.get("etDailyLimitNumberOfPayments");
                Intrinsics.checkNotNull(obj4);
                jSONObject5.put("count", ((EditText) obj4).getText().toString());
            }
            jSONObject4.put("dayPeriodLimit", jSONObject5);
            JSONObject jSONObject6 = new JSONObject();
            Map map5 = this.gmzPK;
            Intrinsics.checkNotNull(map5);
            Object obj5 = map5.get("etMonthlyLimitAmountToBeSpent");
            Intrinsics.checkNotNull(obj5);
            if (((EditText) obj5).getText().length() != 0) {
                Map map6 = this.gmzPK;
                Intrinsics.checkNotNull(map6);
                Object obj6 = map6.get("etMonthlyLimitAmountToBeSpent");
                Intrinsics.checkNotNull(obj6);
                jSONObject6.put("amount", ((EditText) obj6).getText().toString());
            }
            Map map7 = this.gmzPK;
            Intrinsics.checkNotNull(map7);
            Object obj7 = map7.get("etMonthlyLimitNumberOfPayments");
            Intrinsics.checkNotNull(obj7);
            if (((EditText) obj7).getText().length() != 0) {
                Map map8 = this.gmzPK;
                Intrinsics.checkNotNull(map8);
                Object obj8 = map8.get("etMonthlyLimitNumberOfPayments");
                Intrinsics.checkNotNull(obj8);
                jSONObject6.put("count", ((EditText) obj8).getText().toString());
            }
            jSONObject4.put("monthPeriodLimit", jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("status", 1);
            jSONObject7.put("periodLimits", jSONObject4);
            jSONObject3.put(jAM6dcNA(), jSONObject7);
            jSONObject2.put(Constants.EASY_PAY_CONFIG_BANK_LIST_KEY, jSONObject3);
            jSONObject.put("request", jSONObject2);
            return jSONObject;
        } catch (JSONException e10) {
            e10.toString();
            return jSONObject;
        }
    }

    public final void uTIfLNK0(Map map, String str) {
        this.gmzPK = map;
        this.fdmP9GD = str;
        if (n84TFkA9()) {
            mTWLV(rtsRj());
        }
    }

    public final boolean uYRSwDm(LNzHhbfh.RFQ3AA8 rfq3aa8, String str) {
        try {
            if (Intrinsics.areEqual(str, "PURCHASE_LIMIT")) {
                LNzHhbfh.XbU7b xbU7b = rfq3aa8.f2649c.f2647c;
                LNzHhbfh.LNd998w lNd998w = xbU7b.f2653b;
                if (lNd998w.f2643c == null && lNd998w.f2642b == null) {
                    LNzHhbfh.LNd998w lNd998w2 = xbU7b.f2654c;
                    if (lNd998w2.f2643c != null || lNd998w2.f2642b != null) {
                    }
                }
                return true;
            }
            if (Intrinsics.areEqual(str, "WALLET_TO_BANK_TRANSFER_LIMIT")) {
                LNzHhbfh.XbU7b xbU7b2 = rfq3aa8.f2648b.f2647c;
                LNzHhbfh.LNd998w lNd998w3 = xbU7b2.f2653b;
                if (lNd998w3.f2643c == null && lNd998w3.f2642b == null) {
                    LNzHhbfh.LNd998w lNd998w4 = xbU7b2.f2654c;
                    if (lNd998w4.f2643c != null || lNd998w4.f2642b != null) {
                    }
                }
                return true;
            }
            LNzHhbfh.XbU7b xbU7b3 = rfq3aa8.f2650d.f2647c;
            LNzHhbfh.LNd998w lNd998w5 = xbU7b3.f2653b;
            if (lNd998w5.f2643c == null && lNd998w5.f2642b == null) {
                LNzHhbfh.LNd998w lNd998w6 = xbU7b3.f2654c;
                if (lNd998w6.f2643c != null || lNd998w6.f2642b != null) {
                }
            }
            return true;
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void yxejkub() {
        AppCompatActivity appCompatActivity = this.vo5p9AUA;
        Intrinsics.checkNotNull(appCompatActivity);
        if (appCompatActivity.isFinishing()) {
            return;
        }
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this.njNibPNp, PaymentsLimitHelper.getProvider().getCheckUserBalanceServiceUrl());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request", new JSONObject().put("isDetailInfo", "YES"));
        } catch (JSONException e10) {
            e10.toString();
        }
        HashMap map = new HashMap();
        map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(this.njNibPNp));
        map.put("Accept-Encoding", "gzip");
        new HashMap().put("screen_name", JH85XRg6.class.getSimpleName());
        new BfwhFBL(strAXYSYCVY, this, this, new NTSBUX(), null, map, jSONObject.toString(), PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, "RemoteDataRepository").ivfTYNl();
    }

    public final void zDWsfFRp() {
        String strRjljd6i;
        String strELbhX59K = p497q7.Lx1jI.eLbhX59K(this.njNibPNp, PaymentsLimitHelper.getProvider().getPaymentLimitDetailURL());
        HashMap map = new HashMap();
        String bankSSOToken = PaymentsLimitHelper.getProvider().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        new HashMap().put("screen_name", AJRPaymentLimitHomePageNew.class.getName());
        Acgsei acgsei = new Acgsei(strELbhX59K, this, this, new LNzHhbfh(), map, Qq2TyU2J.PAYMENTS_LIMIT, PBCommonNetworkCall.UserFacing.USER_FACING, JH85XRg6.class.getSimpleName());
        if (!p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            oZ7qYn(acgsei);
            return;
        }
        Context context = this.njNibPNp;
        ivfTYNl(context, context.getString(KOcix7AQ.please_wait));
        acgsei.ivfTYNl();
    }

    public final void zPJpxWz(LNzHhbfh.AAnYcst aAnYcst, LNzHhbfh.RFQ3AA8 rfq3aa8) {
        int i10;
        CharSequence charSequence;
        PaymentLimitsCompoundView paymentLimitsCompoundView;
        PaymentLimitsCompoundView paymentLimitsCompoundView2;
        int i11;
        String str;
        int i12;
        CharSequence charSequence2;
        LNzHhbfh.AAnYcst aAnYcst2 = aAnYcst;
        AppCompatActivity appCompatActivity = this.vo5p9AUA;
        Intrinsics.checkNotNull(appCompatActivity);
        if (appCompatActivity.isFinishing()) {
            return;
        }
        LNzHhbfh.MY3jR PURCHASE_LIMIT = aAnYcst2.f2637c;
        Intrinsics.checkNotNullExpressionValue(PURCHASE_LIMIT, "PURCHASE_LIMIT");
        if (PaymentsLimitHelper.getProvider().isTransactionLimitP2MEnabled()) {
            this.vo5p9AUA.findViewById(IN53Wicu.compound_view_merchants).setVisibility(0);
            i10 = 3;
        } else {
            this.vo5p9AUA.findViewById(IN53Wicu.compound_view_merchants).setVisibility(8);
            i10 = 2;
        }
        if (PaymentsLimitHelper.getProvider().isTransactionLimitP2BEnabled()) {
            this.vo5p9AUA.findViewById(IN53Wicu.compound_view_send_money_to_bank).setVisibility(0);
        } else {
            this.vo5p9AUA.findViewById(IN53Wicu.compound_view_send_money_to_bank).setVisibility(8);
            i10--;
        }
        if (PaymentsLimitHelper.getProvider().isTransactionLimitP2PEnabled()) {
            this.vo5p9AUA.findViewById(IN53Wicu.compound_view_paytm_users).setVisibility(0);
        } else {
            this.vo5p9AUA.findViewById(IN53Wicu.compound_view_paytm_users).setVisibility(8);
            i10--;
        }
        if (i10 == 0) {
            TextView textView = (TextView) this.vo5p9AUA.findViewById(IN53Wicu.error_msg);
            textView.setText(this.njNibPNp.getString(KOcix7AQ.wallet_no_payment_type_supported));
            textView.setVisibility(0);
        }
        PaymentLimitsCompoundView paymentLimitsCompoundView3 = (PaymentLimitsCompoundView) this.vo5p9AUA.findViewById(IN53Wicu.compound_view_merchants);
        PaymentLimitsCompoundView paymentLimitsCompoundView4 = (PaymentLimitsCompoundView) this.vo5p9AUA.findViewById(IN53Wicu.compound_view_send_money_to_bank);
        PaymentLimitsCompoundView paymentLimitsCompoundView5 = (PaymentLimitsCompoundView) this.vo5p9AUA.findViewById(IN53Wicu.compound_view_paytm_users);
        if (uYRSwDm(rfq3aa8, "PURCHASE_LIMIT")) {
            try {
                paymentLimitsCompoundView2 = paymentLimitsCompoundView5;
                try {
                    paymentLimitsCompoundView3.njNibPNp.setVisibility(8);
                    paymentLimitsCompoundView3.vo5p9AUA.setVisibility(8);
                    paymentLimitsCompoundView3.gmzPK.setVisibility(0);
                    String str2 = rfq3aa8.f2649c.f2647c.f2653b.f2643c;
                    if (str2 == null) {
                        str2 = "0";
                    }
                    Intrinsics.checkNotNull(str2);
                    float f10 = Float.parseFloat(str2);
                    String str3 = rfq3aa8.f2649c.f2647c.f2653b.f2642b;
                    if (str3 == null) {
                        str3 = "0";
                    }
                    Intrinsics.checkNotNull(str3);
                    float f11 = Float.parseFloat(str3);
                    String str4 = rfq3aa8.f2649c.f2647c.f2654c.f2643c;
                    if (str4 == null) {
                        str4 = "0";
                    }
                    Intrinsics.checkNotNull(str4);
                    float f12 = Float.parseFloat(str4);
                    paymentLimitsCompoundView = paymentLimitsCompoundView4;
                    try {
                        String str5 = rfq3aa8.f2649c.f2647c.f2654c.f2642b;
                        if (str5 == null) {
                            str5 = "0";
                        }
                        Intrinsics.checkNotNull(str5);
                        float f13 = Float.parseFloat(str5);
                        String str6 = aAnYcst2.f2637c.f2645c.f2639b.f2652c;
                        if (str6 == null) {
                            str6 = "0";
                        }
                        Intrinsics.checkNotNull(str6);
                        float f14 = Float.parseFloat(str6);
                        String str7 = aAnYcst2.f2637c.f2645c.f2639b.f2651b;
                        if (str7 == null) {
                            str7 = "0";
                        }
                        Intrinsics.checkNotNull(str7);
                        float f15 = Float.parseFloat(str7);
                        String str8 = aAnYcst2.f2637c.f2645c.f2640c.f2652c;
                        if (str8 == null) {
                            str8 = "0";
                        }
                        Intrinsics.checkNotNull(str8);
                        float f16 = Float.parseFloat(str8);
                        String str9 = aAnYcst2.f2637c.f2645c.f2640c.f2651b;
                        if (str9 == null) {
                            str9 = "0";
                        }
                        Intrinsics.checkNotNull(str9);
                        float f17 = Float.parseFloat(str9);
                        float f18 = 100;
                        try {
                            paymentLimitsCompoundView3.aunfN.setProgress(Math.round((f10 / f14) * f18));
                            paymentLimitsCompoundView3.lxTJQA.setProgress(Math.round((f11 / f15) * f18));
                            paymentLimitsCompoundView3.c7YX1WU9.setProgress(Math.round((f12 / f16) * f18));
                            paymentLimitsCompoundView3.unpHX.setProgress(Math.round((f13 / f17) * f18));
                            TextView textView2 = paymentLimitsCompoundView3.i2VlO;
                            MY3jR mY3jR = pz7TsV;
                            textView2.setText(aXYSYCVY("Payment Completed: " + mY3jR.eszJ2B0a(f10)));
                            paymentLimitsCompoundView3.zigsCJW.setText(aXYSYCVY("Remaining: " + mY3jR.eszJ2B0a(f14 - f10)));
                            paymentLimitsCompoundView3.ca3iT.setText(aXYSYCVY("Spent: ₹" + mY3jR.eszJ2B0a((float) Math.round(f11))));
                            paymentLimitsCompoundView3.bBHqyf.setText(aXYSYCVY("Available: ₹" + mY3jR.eszJ2B0a(f15 - f11)));
                            paymentLimitsCompoundView3.xnFvJEz.setText(aXYSYCVY("Payment Completed: " + mY3jR.eszJ2B0a(f12)));
                            paymentLimitsCompoundView3.cOkM2.setText(aXYSYCVY("Remaining: " + mY3jR.eszJ2B0a(f16 - f12)));
                            paymentLimitsCompoundView3.sRtu3PUY.setText(aXYSYCVY("Spent: ₹" + mY3jR.eszJ2B0a(f13)));
                            paymentLimitsCompoundView3.ytgMq.setText(aXYSYCVY("Available: ₹" + mY3jR.eszJ2B0a(f17 - f13)));
                            ProgressBar pbDailyLimitPaymentComplete = paymentLimitsCompoundView3.aunfN;
                            Intrinsics.checkNotNullExpressionValue(pbDailyLimitPaymentComplete, "pbDailyLimitPaymentComplete");
                            pbDailyLimitPaymentComplete.setProgressDrawable(eszJ2B0a(pbDailyLimitPaymentComplete));
                            ProgressBar pbDailyLimitSpent = paymentLimitsCompoundView3.lxTJQA;
                            Intrinsics.checkNotNullExpressionValue(pbDailyLimitSpent, "pbDailyLimitSpent");
                            pbDailyLimitSpent.setProgressDrawable(eszJ2B0a(pbDailyLimitSpent));
                            ProgressBar pbMonthlyLimitPaymentComplete = paymentLimitsCompoundView3.c7YX1WU9;
                            Intrinsics.checkNotNullExpressionValue(pbMonthlyLimitPaymentComplete, "pbMonthlyLimitPaymentComplete");
                            pbMonthlyLimitPaymentComplete.setProgressDrawable(eszJ2B0a(pbMonthlyLimitPaymentComplete));
                            ProgressBar pbMonthlyLimitSpent = paymentLimitsCompoundView3.unpHX;
                            Intrinsics.checkNotNullExpressionValue(pbMonthlyLimitSpent, "pbMonthlyLimitSpent");
                            pbMonthlyLimitSpent.setProgressDrawable(eszJ2B0a(pbMonthlyLimitSpent));
                            aAnYcst2 = aAnYcst;
                            try {
                                if (aAnYcst2.f2637c.f2645c.f2639b.f2652c == null) {
                                    charSequence = "Limit Not Set";
                                    try {
                                        paymentLimitsCompoundView3.zigsCJW.setText(charSequence);
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    charSequence = "Limit Not Set";
                                }
                                if (aAnYcst2.f2637c.f2645c.f2639b.f2651b == null) {
                                    paymentLimitsCompoundView3.bBHqyf.setText(charSequence);
                                }
                                if (aAnYcst2.f2637c.f2645c.f2640c.f2652c == null) {
                                    paymentLimitsCompoundView3.cOkM2.setText(charSequence);
                                }
                                if (aAnYcst2.f2637c.f2645c.f2640c.f2651b == null) {
                                    paymentLimitsCompoundView3.ytgMq.setText(charSequence);
                                }
                            } catch (Exception unused2) {
                                charSequence = "Limit Not Set";
                            }
                        } catch (Exception unused3) {
                            aAnYcst2 = aAnYcst;
                        }
                    } catch (Exception unused4) {
                        charSequence = "Limit Not Set";
                    }
                } catch (Exception unused5) {
                    charSequence = "Limit Not Set";
                    paymentLimitsCompoundView = paymentLimitsCompoundView4;
                }
            } catch (Exception unused6) {
                charSequence = "Limit Not Set";
                paymentLimitsCompoundView = paymentLimitsCompoundView4;
                paymentLimitsCompoundView2 = paymentLimitsCompoundView5;
            }
            i11 = 8;
        } else {
            charSequence = "Limit Not Set";
            paymentLimitsCompoundView = paymentLimitsCompoundView4;
            paymentLimitsCompoundView2 = paymentLimitsCompoundView5;
            paymentLimitsCompoundView3.njNibPNp.setVisibility(0);
            i11 = 8;
            paymentLimitsCompoundView3.vo5p9AUA.setVisibility(8);
            paymentLimitsCompoundView3.gmzPK.setVisibility(8);
        }
        if (uYRSwDm(rfq3aa8, "WALLET_TO_BANK_TRANSFER_LIMIT")) {
            PaymentLimitsCompoundView paymentLimitsCompoundView6 = paymentLimitsCompoundView;
            try {
                paymentLimitsCompoundView6.njNibPNp.setVisibility(i11);
                paymentLimitsCompoundView6.vo5p9AUA.setVisibility(i11);
                paymentLimitsCompoundView6.gmzPK.setVisibility(0);
                String str10 = rfq3aa8.f2648b.f2647c.f2653b.f2643c;
                if (str10 == null) {
                    str10 = "0";
                }
                Intrinsics.checkNotNull(str10);
                float f19 = Float.parseFloat(str10);
                String str11 = rfq3aa8.f2648b.f2647c.f2653b.f2642b;
                if (str11 == null) {
                    str11 = "0";
                }
                Intrinsics.checkNotNull(str11);
                float f20 = Float.parseFloat(str11);
                String str12 = rfq3aa8.f2648b.f2647c.f2654c.f2643c;
                if (str12 == null) {
                    str12 = "0";
                }
                Intrinsics.checkNotNull(str12);
                float f21 = Float.parseFloat(str12);
                CharSequence charSequence3 = charSequence;
                try {
                    String str13 = rfq3aa8.f2648b.f2647c.f2654c.f2642b;
                    if (str13 == null) {
                        str13 = "0";
                    }
                    Intrinsics.checkNotNull(str13);
                    float f22 = Float.parseFloat(str13);
                    String str14 = aAnYcst2.f2636b.f2645c.f2639b.f2652c;
                    if (str14 == null) {
                        str14 = "0";
                    }
                    Intrinsics.checkNotNull(str14);
                    float f23 = Float.parseFloat(str14);
                    String str15 = aAnYcst2.f2636b.f2645c.f2639b.f2651b;
                    if (str15 == null) {
                        str15 = "0";
                    }
                    Intrinsics.checkNotNull(str15);
                    float f24 = Float.parseFloat(str15);
                    String str16 = aAnYcst2.f2636b.f2645c.f2640c.f2652c;
                    if (str16 == null) {
                        str16 = "0";
                    }
                    Intrinsics.checkNotNull(str16);
                    float f25 = Float.parseFloat(str16);
                    String str17 = aAnYcst2.f2636b.f2645c.f2640c.f2651b;
                    if (str17 == null) {
                        str17 = "0";
                    }
                    Intrinsics.checkNotNull(str17);
                    float f26 = Float.parseFloat(str17);
                    float f27 = 100;
                    try {
                        paymentLimitsCompoundView6.aunfN.setProgress(Math.round((f19 / f23) * f27));
                        paymentLimitsCompoundView6.lxTJQA.setProgress(Math.round((f20 / f24) * f27));
                        paymentLimitsCompoundView6.c7YX1WU9.setProgress(Math.round((f21 / f25) * f27));
                        paymentLimitsCompoundView6.unpHX.setProgress(Math.round((f22 / f26) * f27));
                        TextView textView3 = paymentLimitsCompoundView6.i2VlO;
                        MY3jR mY3jR2 = pz7TsV;
                        textView3.setText(aXYSYCVY("Payment Completed: " + mY3jR2.eszJ2B0a(f19)));
                        paymentLimitsCompoundView6.zigsCJW.setText(aXYSYCVY("Remaining: " + mY3jR2.eszJ2B0a(f23 - f19)));
                        paymentLimitsCompoundView6.ca3iT.setText(aXYSYCVY("Spent: ₹" + mY3jR2.eszJ2B0a(f20)));
                        paymentLimitsCompoundView6.bBHqyf.setText(aXYSYCVY("Available: ₹" + mY3jR2.eszJ2B0a(f24 - f20)));
                        paymentLimitsCompoundView6.xnFvJEz.setText(aXYSYCVY("Payment Completed: " + mY3jR2.eszJ2B0a(f21)));
                        paymentLimitsCompoundView6.cOkM2.setText(aXYSYCVY("Remaining: " + mY3jR2.eszJ2B0a(f25 - f21)));
                        paymentLimitsCompoundView6.sRtu3PUY.setText(aXYSYCVY("Spent: ₹" + mY3jR2.eszJ2B0a(f22)));
                        paymentLimitsCompoundView6.ytgMq.setText(aXYSYCVY("Available: ₹" + mY3jR2.eszJ2B0a(f26 - f22)));
                        ProgressBar pbDailyLimitPaymentComplete2 = paymentLimitsCompoundView6.aunfN;
                        Intrinsics.checkNotNullExpressionValue(pbDailyLimitPaymentComplete2, "pbDailyLimitPaymentComplete");
                        pbDailyLimitPaymentComplete2.setProgressDrawable(eszJ2B0a(pbDailyLimitPaymentComplete2));
                        ProgressBar pbDailyLimitSpent2 = paymentLimitsCompoundView6.lxTJQA;
                        Intrinsics.checkNotNullExpressionValue(pbDailyLimitSpent2, "pbDailyLimitSpent");
                        pbDailyLimitSpent2.setProgressDrawable(eszJ2B0a(pbDailyLimitSpent2));
                        ProgressBar pbMonthlyLimitPaymentComplete2 = paymentLimitsCompoundView6.c7YX1WU9;
                        Intrinsics.checkNotNullExpressionValue(pbMonthlyLimitPaymentComplete2, "pbMonthlyLimitPaymentComplete");
                        pbMonthlyLimitPaymentComplete2.setProgressDrawable(eszJ2B0a(pbMonthlyLimitPaymentComplete2));
                        ProgressBar progressBar = paymentLimitsCompoundView6.unpHX;
                        str = "pbMonthlyLimitSpent";
                        try {
                            Intrinsics.checkNotNullExpressionValue(progressBar, str);
                            progressBar.setProgressDrawable(eszJ2B0a(progressBar));
                            aAnYcst2 = aAnYcst;
                            try {
                                if (aAnYcst2.f2636b.f2645c.f2639b.f2652c == null) {
                                    charSequence = charSequence3;
                                    try {
                                        paymentLimitsCompoundView6.zigsCJW.setText(charSequence);
                                    } catch (Exception unused7) {
                                    }
                                } else {
                                    charSequence = charSequence3;
                                }
                                if (aAnYcst2.f2636b.f2645c.f2639b.f2651b == null) {
                                    paymentLimitsCompoundView6.bBHqyf.setText(charSequence);
                                }
                                if (aAnYcst2.f2636b.f2645c.f2640c.f2652c == null) {
                                    paymentLimitsCompoundView6.cOkM2.setText(charSequence);
                                }
                                if (aAnYcst2.f2636b.f2645c.f2640c.f2651b == null) {
                                    paymentLimitsCompoundView6.ytgMq.setText(charSequence);
                                }
                            } catch (Exception unused8) {
                                charSequence = charSequence3;
                            }
                        } catch (Exception unused9) {
                            aAnYcst2 = aAnYcst;
                        }
                    } catch (Exception unused10) {
                        aAnYcst2 = aAnYcst;
                        str = "pbMonthlyLimitSpent";
                    }
                } catch (Exception unused11) {
                    str = "pbMonthlyLimitSpent";
                }
            } catch (Exception unused12) {
                str = "pbMonthlyLimitSpent";
            }
            i12 = 8;
        } else {
            str = "pbMonthlyLimitSpent";
            PaymentLimitsCompoundView paymentLimitsCompoundView7 = paymentLimitsCompoundView;
            paymentLimitsCompoundView7.njNibPNp.setVisibility(0);
            i12 = 8;
            paymentLimitsCompoundView7.vo5p9AUA.setVisibility(8);
            paymentLimitsCompoundView7.gmzPK.setVisibility(8);
        }
        if (!uYRSwDm(rfq3aa8, "WALLET_TO_WALLET_TRANSFER_LIMIT")) {
            PaymentLimitsCompoundView paymentLimitsCompoundView8 = paymentLimitsCompoundView2;
            paymentLimitsCompoundView8.njNibPNp.setVisibility(0);
            paymentLimitsCompoundView8.vo5p9AUA.setVisibility(8);
            paymentLimitsCompoundView8.gmzPK.setVisibility(8);
            return;
        }
        PaymentLimitsCompoundView paymentLimitsCompoundView9 = paymentLimitsCompoundView2;
        try {
            paymentLimitsCompoundView9.njNibPNp.setVisibility(i12);
            paymentLimitsCompoundView9.vo5p9AUA.setVisibility(i12);
            paymentLimitsCompoundView9.gmzPK.setVisibility(0);
            String str18 = rfq3aa8.f2650d.f2647c.f2653b.f2643c;
            if (str18 == null) {
                str18 = "0";
            }
            Intrinsics.checkNotNull(str18);
            float f28 = Float.parseFloat(str18);
            String str19 = rfq3aa8.f2650d.f2647c.f2653b.f2642b;
            if (str19 == null) {
                str19 = "0";
            }
            Intrinsics.checkNotNull(str19);
            float f29 = Float.parseFloat(str19);
            String str20 = rfq3aa8.f2650d.f2647c.f2654c.f2643c;
            if (str20 == null) {
                str20 = "0";
            }
            Intrinsics.checkNotNull(str20);
            float f30 = Float.parseFloat(str20);
            String str21 = rfq3aa8.f2650d.f2647c.f2654c.f2642b;
            if (str21 == null) {
                str21 = "0";
            }
            Intrinsics.checkNotNull(str21);
            float f31 = Float.parseFloat(str21);
            CharSequence charSequence4 = charSequence;
            String str22 = aAnYcst2.f2638d.f2645c.f2639b.f2652c;
            if (str22 == null) {
                str22 = "0";
            }
            Intrinsics.checkNotNull(str22);
            float f32 = Float.parseFloat(str22);
            String str23 = aAnYcst2.f2638d.f2645c.f2639b.f2651b;
            if (str23 == null) {
                str23 = "0";
            }
            Intrinsics.checkNotNull(str23);
            float f33 = Float.parseFloat(str23);
            String str24 = aAnYcst2.f2638d.f2645c.f2640c.f2652c;
            if (str24 == null) {
                str24 = "0";
            }
            Intrinsics.checkNotNull(str24);
            float f34 = Float.parseFloat(str24);
            String str25 = aAnYcst2.f2638d.f2645c.f2640c.f2651b;
            String str26 = str25 != null ? str25 : "0";
            Intrinsics.checkNotNull(str26);
            float f35 = Float.parseFloat(str26);
            float f36 = 100;
            paymentLimitsCompoundView9.aunfN.setProgress(Math.round((f28 / f32) * f36));
            paymentLimitsCompoundView9.lxTJQA.setProgress(Math.round((f29 / f33) * f36));
            paymentLimitsCompoundView9.c7YX1WU9.setProgress(Math.round((f30 / f34) * f36));
            paymentLimitsCompoundView9.unpHX.setProgress(Math.round((f31 / f35) * f36));
            TextView textView4 = paymentLimitsCompoundView9.i2VlO;
            MY3jR mY3jR3 = pz7TsV;
            String str27 = str;
            textView4.setText(aXYSYCVY("Payment Completed: " + mY3jR3.eszJ2B0a(f28)));
            paymentLimitsCompoundView9.zigsCJW.setText(aXYSYCVY("Remaining: " + mY3jR3.eszJ2B0a(f32 - f28)));
            paymentLimitsCompoundView9.ca3iT.setText(aXYSYCVY("Spent: ₹" + mY3jR3.eszJ2B0a(f29)));
            paymentLimitsCompoundView9.bBHqyf.setText(aXYSYCVY("Available: ₹" + mY3jR3.eszJ2B0a(f33 - f29)));
            paymentLimitsCompoundView9.xnFvJEz.setText(aXYSYCVY("Payment Completed: " + mY3jR3.eszJ2B0a(f30)));
            paymentLimitsCompoundView9.cOkM2.setText(aXYSYCVY("Remaining: " + mY3jR3.eszJ2B0a(f34 - f30)));
            paymentLimitsCompoundView9.sRtu3PUY.setText(aXYSYCVY("Spent: ₹" + mY3jR3.eszJ2B0a(f31)));
            paymentLimitsCompoundView9.ytgMq.setText(aXYSYCVY("Available: ₹" + mY3jR3.eszJ2B0a(f35 - f31)));
            ProgressBar pbDailyLimitPaymentComplete3 = paymentLimitsCompoundView9.aunfN;
            Intrinsics.checkNotNullExpressionValue(pbDailyLimitPaymentComplete3, "pbDailyLimitPaymentComplete");
            pbDailyLimitPaymentComplete3.setProgressDrawable(eszJ2B0a(pbDailyLimitPaymentComplete3));
            ProgressBar pbDailyLimitSpent3 = paymentLimitsCompoundView9.lxTJQA;
            Intrinsics.checkNotNullExpressionValue(pbDailyLimitSpent3, "pbDailyLimitSpent");
            pbDailyLimitSpent3.setProgressDrawable(eszJ2B0a(pbDailyLimitSpent3));
            ProgressBar pbMonthlyLimitPaymentComplete3 = paymentLimitsCompoundView9.c7YX1WU9;
            Intrinsics.checkNotNullExpressionValue(pbMonthlyLimitPaymentComplete3, "pbMonthlyLimitPaymentComplete");
            pbMonthlyLimitPaymentComplete3.setProgressDrawable(eszJ2B0a(pbMonthlyLimitPaymentComplete3));
            ProgressBar progressBar2 = paymentLimitsCompoundView9.unpHX;
            Intrinsics.checkNotNullExpressionValue(progressBar2, str27);
            progressBar2.setProgressDrawable(eszJ2B0a(progressBar2));
            if (aAnYcst.f2638d.f2645c.f2639b.f2652c == null) {
                charSequence2 = charSequence4;
                paymentLimitsCompoundView9.zigsCJW.setText(charSequence2);
            } else {
                charSequence2 = charSequence4;
            }
            if (aAnYcst.f2638d.f2645c.f2639b.f2651b == null) {
                paymentLimitsCompoundView9.bBHqyf.setText(charSequence2);
            }
            if (aAnYcst.f2638d.f2645c.f2640c.f2652c == null) {
                paymentLimitsCompoundView9.cOkM2.setText(charSequence2);
            }
            if (aAnYcst.f2638d.f2645c.f2640c.f2651b == null) {
                paymentLimitsCompoundView9.ytgMq.setText(charSequence2);
            }
        } catch (Exception unused13) {
        }
    }
}
