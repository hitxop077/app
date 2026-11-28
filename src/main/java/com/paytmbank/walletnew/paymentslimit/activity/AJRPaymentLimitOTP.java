package com.paytmbank.walletnew.paymentslimit.activity;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.BfwhFBL;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.Htm2j0A;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LzHtV;
import com.paytmbank.walletnew.MVzvE;
import com.paytmbank.walletnew.OnA77TW;
import com.paytmbank.walletnew.QcDUa5;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.Tubaa1;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.paymentslimit.activity.AJRPaymentLimitOTP;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import com.paytmbank.walletnew.paymentslimit.utility.OTPEntryView;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u00032\u0010\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u00042\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\tJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010$\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010 \u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u000e\u0010#\u001a\n\u0018\u00010!j\u0004\u0018\u0001`\"H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\f2\u000e\u0010&\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\tJ\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\tJ\u000f\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\tR\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00106\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0018\u00108\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00101R\u0018\u0010:\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00101R\u0018\u0010<\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00101R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u0014\u0010Y\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010TR\u0014\u0010[\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010TR\u0014\u0010]\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010TR\u0014\u0010_\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010T¨\u0006`"}, d2 = {"Lcom/paytmbank/walletnew/paymentslimit/activity/AJRPaymentLimitOTP;", "Lcom/paytmbank/walletnew/walletwrapper/WalletBaseActivity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankActivity;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/Htm2j0A;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/MVzvE;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "", "message", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/content/Context;Ljava/lang/String;)V", "f", "Lcom/paytmbank/walletnew/BfwhFBL;", "request", "kbvYIwF", "(Lcom/paytmbank/walletnew/BfwhFBL;)V", "", "statusCode", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "networkError", "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "response", "onResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "c", "", "validate", "()Z", "b", "h", "Landroid/widget/EditText;", "njNibPNp", "Landroid/widget/EditText;", "mEdt1", "vo5p9AUA", "mEdt2", "gmzPK", "mEdt3", "zYD7SXW6", "mEdt4", "xINpNt2d", "mEdt5", "fdmP9GD", "mEdt6", "Landroid/widget/TextView;", "vskcqLTQ", "Landroid/widget/TextView;", "mResendTv", "pz7TsV", "mConfirmTv", "Landroid/app/ProgressDialog;", "dNE3s", "Landroid/app/ProgressDialog;", "mProgressDialog", "i2VlO", "Ljava/lang/String;", "mOtpState", "Lcom/paytmbank/walletnew/paymentslimit/utility/OTPEntryView;", "zigsCJW", "Lcom/paytmbank/walletnew/paymentslimit/utility/OTPEntryView;", "otpEntryView", "Landroid/view/View$OnKeyListener;", "ca3iT", "Landroid/view/View$OnKeyListener;", "onBackPressed", "Landroid/text/TextWatcher;", "bBHqyf", "Landroid/text/TextWatcher;", "edt1TextWatcher", "xnFvJEz", "edt2TextWatcher", "cOkM2", "edt3TextWatcher", "sRtu3PUY", "edt4TextWatcher", "ytgMq", "edt5TextWatcher", "lw3QOa", "edt6TextWatcher", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRPaymentLimitOTP extends WalletBaseActivity implements View.OnClickListener, Htm2j0A, MVzvE {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ProgressDialog mProgressDialog;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public EditText mEdt6;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public EditText mEdt3;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mOtpState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public EditText mEdt1;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mConfirmTv;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public EditText mEdt2;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mResendTv;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public EditText mEdt5;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public EditText mEdt4;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public OTPEntryView otpEntryView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final View.OnKeyListener onBackPressed = new View.OnKeyListener() { // from class: m9.HicDZW
        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            return AJRPaymentLimitOTP.njNibPNp(this.njNibPNp, view, i10, keyEvent);
        }
    };

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final TextWatcher edt1TextWatcher = new MY3jR();

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final TextWatcher edt2TextWatcher = new AAnYcst();

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final TextWatcher edt3TextWatcher = new RFQ3AA8();

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final TextWatcher edt4TextWatcher = new LNd998w();

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final TextWatcher edt5TextWatcher = new N1vNRFSd();

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final TextWatcher edt6TextWatcher = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            EditText editText = AJRPaymentLimitOTP.this.mEdt2;
            Intrinsics.checkNotNull(editText);
            if (editText.getText().length() > 0) {
                EditText editText2 = AJRPaymentLimitOTP.this.mEdt3;
                Intrinsics.checkNotNull(editText2);
                editText2.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            EditText editText = AJRPaymentLimitOTP.this.mEdt4;
            Intrinsics.checkNotNull(editText);
            if (editText.getText().length() > 0) {
                EditText editText2 = AJRPaymentLimitOTP.this.mEdt5;
                Intrinsics.checkNotNull(editText2);
                editText2.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            EditText editText = AJRPaymentLimitOTP.this.mEdt1;
            Intrinsics.checkNotNull(editText);
            if (editText.getText().length() > 0) {
                EditText editText2 = AJRPaymentLimitOTP.this.mEdt2;
                Intrinsics.checkNotNull(editText2);
                editText2.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            EditText editText = AJRPaymentLimitOTP.this.mEdt5;
            Intrinsics.checkNotNull(editText);
            if (editText.getText().length() > 0) {
                EditText editText2 = AJRPaymentLimitOTP.this.mEdt6;
                Intrinsics.checkNotNull(editText2);
                editText2.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            EditText editText = AJRPaymentLimitOTP.this.mEdt3;
            Intrinsics.checkNotNull(editText);
            if (editText.getText().length() > 0) {
                EditText editText2 = AJRPaymentLimitOTP.this.mEdt4;
                Intrinsics.checkNotNull(editText2);
                editText2.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements LzHtV.MY3jR {
        public W7Cnq5() {
        }

        @Override // com.paytmbank.walletnew.LzHtV.MY3jR
        public void a() {
            AJRPaymentLimitOTP.this.f();
            AJRPaymentLimitOTP aJRPaymentLimitOTP = AJRPaymentLimitOTP.this;
            Toast.makeText(aJRPaymentLimitOTP, aJRPaymentLimitOTP.getString(KOcix7AQ.wallet_failed_to_send_otp_please_try_again), 0).show();
        }

        @Override // com.paytmbank.walletnew.LzHtV.MY3jR
        public void b() {
            AJRPaymentLimitOTP.this.f();
        }

        @Override // com.paytmbank.walletnew.LzHtV.MY3jR
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            AJRPaymentLimitOTP.this.f();
            if (pBNetworkDataModel instanceof OnA77TW) {
                Toast.makeText(AJRPaymentLimitOTP.this, ((OnA77TW) pBNetworkDataModel).f2782g, 0).show();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            EditText editText = AJRPaymentLimitOTP.this.mEdt1;
            Intrinsics.checkNotNull(editText);
            if (editText.getText().length() > 0) {
                EditText editText2 = AJRPaymentLimitOTP.this.mEdt2;
                Intrinsics.checkNotNull(editText2);
                if (editText2.getText().length() > 0) {
                    EditText editText3 = AJRPaymentLimitOTP.this.mEdt3;
                    Intrinsics.checkNotNull(editText3);
                    if (editText3.getText().length() > 0) {
                        EditText editText4 = AJRPaymentLimitOTP.this.mEdt4;
                        Intrinsics.checkNotNull(editText4);
                        if (editText4.getText().length() > 0) {
                            EditText editText5 = AJRPaymentLimitOTP.this.mEdt5;
                            Intrinsics.checkNotNull(editText5);
                            if (editText5.getText().length() > 0) {
                                EditText editText6 = AJRPaymentLimitOTP.this.mEdt6;
                                Intrinsics.checkNotNull(editText6);
                                if (editText6.getText().length() > 0) {
                                    AJRPaymentLimitOTP.this.c();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            EditText editText7 = AJRPaymentLimitOTP.this.mEdt1;
            Intrinsics.checkNotNull(editText7);
            if (editText7.getText().length() < 1) {
                EditText editText8 = AJRPaymentLimitOTP.this.mEdt1;
                Intrinsics.checkNotNull(editText8);
                editText8.requestFocus();
                return;
            }
            EditText editText9 = AJRPaymentLimitOTP.this.mEdt2;
            Intrinsics.checkNotNull(editText9);
            if (editText9.getText().length() < 1) {
                EditText editText10 = AJRPaymentLimitOTP.this.mEdt2;
                Intrinsics.checkNotNull(editText10);
                editText10.requestFocus();
                return;
            }
            EditText editText11 = AJRPaymentLimitOTP.this.mEdt3;
            Intrinsics.checkNotNull(editText11);
            if (editText11.getText().length() < 1) {
                EditText editText12 = AJRPaymentLimitOTP.this.mEdt3;
                Intrinsics.checkNotNull(editText12);
                editText12.requestFocus();
                return;
            }
            EditText editText13 = AJRPaymentLimitOTP.this.mEdt4;
            Intrinsics.checkNotNull(editText13);
            if (editText13.getText().length() < 1) {
                EditText editText14 = AJRPaymentLimitOTP.this.mEdt4;
                Intrinsics.checkNotNull(editText14);
                editText14.requestFocus();
                return;
            }
            EditText editText15 = AJRPaymentLimitOTP.this.mEdt5;
            Intrinsics.checkNotNull(editText15);
            if (editText15.getText().length() < 1) {
                EditText editText16 = AJRPaymentLimitOTP.this.mEdt5;
                Intrinsics.checkNotNull(editText16);
                editText16.requestFocus();
                return;
            }
            EditText editText17 = AJRPaymentLimitOTP.this.mEdt6;
            Intrinsics.checkNotNull(editText17);
            if (editText17.getText().length() < 1) {
                EditText editText18 = AJRPaymentLimitOTP.this.mEdt6;
                Intrinsics.checkNotNull(editText18);
                editText18.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    public static final void ldrPnFf5(AJRPaymentLimitOTP aJRPaymentLimitOTP, BfwhFBL bfwhFBL, DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.cancel();
        if (!Lx1jI.eGN7m5(aJRPaymentLimitOTP)) {
            aJRPaymentLimitOTP.kbvYIwF(bfwhFBL);
        } else {
            aJRPaymentLimitOTP.kbvYIwF(bfwhFBL);
            bfwhFBL.ivfTYNl();
        }
    }

    public static final void nimiGA(AJRPaymentLimitOTP aJRPaymentLimitOTP, View view) {
        aJRPaymentLimitOTP.onBackPressed();
    }

    public static final boolean njNibPNp(AJRPaymentLimitOTP aJRPaymentLimitOTP, View view, int i10, KeyEvent keyEvent) {
        if (i10 != 67) {
            return false;
        }
        EditText editText = aJRPaymentLimitOTP.mEdt6;
        if (view == editText) {
            Intrinsics.checkNotNull(editText);
            if (editText.getText().length() == 0) {
                EditText editText2 = aJRPaymentLimitOTP.mEdt5;
                Intrinsics.checkNotNull(editText2);
                editText2.requestFocus();
                return false;
            }
        }
        EditText editText3 = aJRPaymentLimitOTP.mEdt5;
        if (view == editText3) {
            Intrinsics.checkNotNull(editText3);
            if (editText3.getText().length() == 0) {
                EditText editText4 = aJRPaymentLimitOTP.mEdt4;
                Intrinsics.checkNotNull(editText4);
                editText4.requestFocus();
                return false;
            }
        }
        EditText editText5 = aJRPaymentLimitOTP.mEdt4;
        if (view == editText5) {
            Intrinsics.checkNotNull(editText5);
            if (editText5.getText().length() == 0) {
                EditText editText6 = aJRPaymentLimitOTP.mEdt3;
                Intrinsics.checkNotNull(editText6);
                editText6.requestFocus();
                return false;
            }
        }
        EditText editText7 = aJRPaymentLimitOTP.mEdt3;
        if (view == editText7) {
            Intrinsics.checkNotNull(editText7);
            if (editText7.getText().length() == 0) {
                EditText editText8 = aJRPaymentLimitOTP.mEdt2;
                Intrinsics.checkNotNull(editText8);
                editText8.requestFocus();
                return false;
            }
        }
        EditText editText9 = aJRPaymentLimitOTP.mEdt2;
        if (view != editText9) {
            return false;
        }
        Intrinsics.checkNotNull(editText9);
        if (editText9.getText().length() != 0) {
            return false;
        }
        EditText editText10 = aJRPaymentLimitOTP.mEdt1;
        Intrinsics.checkNotNull(editText10);
        editText10.requestFocus();
        return false;
    }

    public final void a(Context context, String message) {
        if (context != null || isFinishing()) {
            ProgressDialog progressDialog = this.mProgressDialog;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (progressDialog.isShowing()) {
                    return;
                }
            }
            ProgressDialog progressDialog2 = new ProgressDialog(context);
            this.mProgressDialog = progressDialog2;
            try {
                Intrinsics.checkNotNull(progressDialog2);
                progressDialog2.setProgressStyle(0);
                ProgressDialog progressDialog3 = this.mProgressDialog;
                Intrinsics.checkNotNull(progressDialog3);
                progressDialog3.setMessage(message);
                ProgressDialog progressDialog4 = this.mProgressDialog;
                Intrinsics.checkNotNull(progressDialog4);
                progressDialog4.setCancelable(false);
                ProgressDialog progressDialog5 = this.mProgressDialog;
                Intrinsics.checkNotNull(progressDialog5);
                progressDialog5.setCanceledOnTouchOutside(false);
                ProgressDialog progressDialog6 = this.mProgressDialog;
                Intrinsics.checkNotNull(progressDialog6);
                progressDialog6.show();
            } catch (IllegalArgumentException e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void b() {
        String strRjljd6i;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("state", this.mOtpState);
            OTPEntryView oTPEntryView = this.otpEntryView;
            Intrinsics.checkNotNull(oTPEntryView);
            jSONObject2.put("otp", oTPEntryView.getText().toString());
            jSONObject.put("request", jSONObject2);
        } catch (JSONException unused) {
        }
        HashMap map = new HashMap();
        String bankSSOToken = PaymentsLimitHelper.getProvider().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        BfwhFBL bfwhFBL = new BfwhFBL(PaymentsLimitHelper.getProvider().getValidateTransactionLimitURL(), this, this, new Tubaa1(), null, map, jSONObject.toString(), PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, AJRPaymentLimitOTP.class.getSimpleName());
        if (!Lx1jI.eGN7m5(this)) {
            kbvYIwF(bfwhFBL);
        } else {
            a(this, getString(KOcix7AQ.please_wait));
            bfwhFBL.ivfTYNl();
        }
    }

    public final void f() {
        try {
            ProgressDialog progressDialog = this.mProgressDialog;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (!progressDialog.isShowing() || isFinishing()) {
                    return;
                }
                ProgressDialog progressDialog2 = this.mProgressDialog;
                Intrinsics.checkNotNull(progressDialog2);
                progressDialog2.dismiss();
                this.mProgressDialog = null;
            }
        } catch (Exception unused) {
        }
    }

    public final void h() {
        String strJQ1un5PA = Lx1jI.jQ1un5PA(this);
        Intrinsics.checkNotNullExpressionValue(strJQ1un5PA, "getMobile(...)");
        LzHtV lzHtV = new LzHtV(this, SFMiYa.PAYMENT_LIMIT_OTP_MSG, strJQ1un5PA);
        String str = this.mOtpState;
        if (str == null) {
            str = "";
        }
        lzHtV.osx7Pl0E(str, new W7Cnq5());
        a(this, getString(KOcix7AQ.wallet_please_wait_sending_otp));
    }

    public final void kbvYIwF(final BfwhFBL request) {
        Intrinsics.checkNotNullParameter(request, "request");
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(KOcix7AQ.no_connection));
        builder.setMessage(getResources().getString(KOcix7AQ.no_internet));
        builder.setPositiveButton(getResources().getString(KOcix7AQ.network_retry_yes), new DialogInterface.OnClickListener() { // from class: m9.GU39Hcg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                AJRPaymentLimitOTP.ldrPnFf5(this.njNibPNp, request, dialogInterface, i10);
            }
        });
        builder.show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10 == this.mResendTv) {
            h();
        } else if (v10 == this.mConfirmTv) {
            if (validate()) {
                b();
            } else {
                Toast.makeText(this, getString(KOcix7AQ.wallet_msg_please_enter_otp), 0).show();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.payment_limit_otp_v2);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        if (getSupportActionBar() != null) {
            ActionBar supportActionBar = getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar);
            supportActionBar.uTIfLNK0();
        }
        this.otpEntryView = (OTPEntryView) findViewById(IN53Wicu.otp_entry_view);
        View viewFindViewById = findViewById(IN53Wicu.otp_edt1);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.EditText");
        this.mEdt1 = (EditText) viewFindViewById;
        View viewFindViewById2 = findViewById(IN53Wicu.otp_edt2);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.EditText");
        this.mEdt2 = (EditText) viewFindViewById2;
        View viewFindViewById3 = findViewById(IN53Wicu.otp_edt3);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.EditText");
        this.mEdt3 = (EditText) viewFindViewById3;
        View viewFindViewById4 = findViewById(IN53Wicu.otp_edt4);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.EditText");
        this.mEdt4 = (EditText) viewFindViewById4;
        View viewFindViewById5 = findViewById(IN53Wicu.otp_edt5);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.EditText");
        this.mEdt5 = (EditText) viewFindViewById5;
        View viewFindViewById6 = findViewById(IN53Wicu.otp_edt6);
        Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.EditText");
        this.mEdt6 = (EditText) viewFindViewById6;
        View viewFindViewById7 = findViewById(IN53Wicu.resend_tv);
        Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type android.widget.TextView");
        this.mResendTv = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(IN53Wicu.confirm_tv);
        Intrinsics.checkNotNull(viewFindViewById8, "null cannot be cast to non-null type android.widget.TextView");
        this.mConfirmTv = (TextView) viewFindViewById8;
        this.mOtpState = getIntent().getStringExtra(SFMiYa.KEY_OTP_STATE);
        TextView textView = this.mResendTv;
        Intrinsics.checkNotNull(textView);
        textView.setOnClickListener(this);
        TextView textView2 = this.mConfirmTv;
        Intrinsics.checkNotNull(textView2);
        textView2.setOnClickListener(this);
        EditText editText = this.mEdt1;
        Intrinsics.checkNotNull(editText);
        editText.addTextChangedListener(this.edt1TextWatcher);
        EditText editText2 = this.mEdt2;
        Intrinsics.checkNotNull(editText2);
        editText2.addTextChangedListener(this.edt2TextWatcher);
        EditText editText3 = this.mEdt3;
        Intrinsics.checkNotNull(editText3);
        editText3.addTextChangedListener(this.edt3TextWatcher);
        EditText editText4 = this.mEdt4;
        Intrinsics.checkNotNull(editText4);
        editText4.addTextChangedListener(this.edt4TextWatcher);
        EditText editText5 = this.mEdt5;
        Intrinsics.checkNotNull(editText5);
        editText5.addTextChangedListener(this.edt5TextWatcher);
        EditText editText6 = this.mEdt6;
        Intrinsics.checkNotNull(editText6);
        editText6.addTextChangedListener(this.edt6TextWatcher);
        EditText editText7 = this.mEdt1;
        Intrinsics.checkNotNull(editText7);
        editText7.setOnKeyListener(this.onBackPressed);
        EditText editText8 = this.mEdt2;
        Intrinsics.checkNotNull(editText8);
        editText8.setOnKeyListener(this.onBackPressed);
        EditText editText9 = this.mEdt3;
        Intrinsics.checkNotNull(editText9);
        editText9.setOnKeyListener(this.onBackPressed);
        EditText editText10 = this.mEdt4;
        Intrinsics.checkNotNull(editText10);
        editText10.setOnKeyListener(this.onBackPressed);
        EditText editText11 = this.mEdt5;
        Intrinsics.checkNotNull(editText11);
        editText11.setOnKeyListener(this.onBackPressed);
        EditText editText12 = this.mEdt6;
        Intrinsics.checkNotNull(editText12);
        editText12.setOnKeyListener(this.onBackPressed);
        findViewById(IN53Wicu.back_arrow).setOnClickListener(new View.OnClickListener() { // from class: m9.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AJRPaymentLimitOTP.nimiGA(this.njNibPNp, view);
            }
        });
    }

    @Override // com.paytmbank.walletnew.MVzvE
    public void onErrorResponse(int statusCode, PBNetworkDataModel model, PBNetworkCustomError networkError) {
        f();
        if ((networkError == null || networkError.getStatusCode() != -1) && ((networkError != null && networkError.getStatusCode() == 410) || ((networkError != null && networkError.getStatusCode() == 401) || (networkError != null && networkError.getStatusCode() == 403)))) {
            PaymentsLimitHelper.getProvider().handleSessionTimeOut(this);
        } else {
            QcDUa5.zDWsfFRp(this, networkError, AJRPaymentLimitOTP.class.getSimpleName());
        }
    }

    public final boolean validate() {
        OTPEntryView oTPEntryView = this.otpEntryView;
        Intrinsics.checkNotNull(oTPEntryView);
        return oTPEntryView.getText().toString().length() == 6;
    }

    @Override // com.paytmbank.walletnew.Htm2j0A
    public void onResponse(PBNetworkDataModel response) {
        f();
        if (response instanceof Tubaa1) {
            Tubaa1 tubaa1 = (Tubaa1) response;
            Toast.makeText(this, tubaa1.f3130g, 0).show();
            if (StringsKt.equals("UDLS_0000", tubaa1.f3129f, true)) {
                setResult(-1);
                finish();
            }
        }
    }

    public final void c() {
    }
}
