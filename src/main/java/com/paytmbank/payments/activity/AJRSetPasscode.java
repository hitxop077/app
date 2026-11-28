package com.paytmbank.payments.activity;

import G8.EzDLb;
import G8.FtzTzIH2;
import G8.Gyx10a;
import G8.H8UuVVi;
import G8.HUx1xD;
import G8.IGWlX;
import G8.IJQvNt;
import G8.O0DWnU;
import G8.PI2oT3rO;
import G8.QLaNltKD;
import G8.RkdvoZ;
import G8.UjGBKKw;
import G8.YcaGN;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.activity.AJRSetPasscode;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.K0;
import com.paytmbank.paymentsBank.Z;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0014¢\u0006\u0004\b&\u0010\u0004J7\u0010.\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\b2\u000e\u0010*\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)2\u000e\u0010-\u001a\n\u0018\u00010+j\u0004\u0018\u0001`,H\u0016¢\u0006\u0004\b.\u0010/J#\u00101\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b1\u00102J\u001b\u0010$\u001a\u00020\u00052\n\u00103\u001a\u00060(j\u0002`)H\u0016¢\u0006\u0004\b$\u00104R$\u00109\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\t\u00105\u001a\u0004\b6\u0010\r\"\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010@\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u0010=\u001a\u0004\b:\u0010\u0010\"\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0018\u0010C\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00105R$\u0010H\u001a\u0004\u0018\u00010\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\u001cR\u0016\u0010K\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00105R\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00105R\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010DR$\u0010\\\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010D\u001a\u0004\bZ\u0010F\"\u0004\b[\u0010\u001c¨\u0006]"}, d2 = {"Lcom/paytmbank/payments/activity/AJRSetPasscode;", "Lcom/paytmbank/paymentsBank/Z;", "LG8/PI2oT3rO$MY3jR;", "<init>", "()V", "", "xnFvJEz", "s", "", "njNibPNp", "()I", "Landroid/widget/TextView;", "i2VlO", "()Landroid/widget/TextView;", "LG8/PI2oT3rO;", "xINpNt2d", "()LG8/PI2oT3rO;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "ytgMq", "Landroidx/viewpager2/widget/ViewPager2;", "fdmP9GD", "()Landroidx/viewpager2/widget/ViewPager2;", "", "passcode", "sMxPLer", "(Ljava/lang/String;)V", "ldrPnFf5", "passcodeFragment", "k3b39g5", "(Ljava/lang/String;LG8/PI2oT3rO;)V", "e", "", "isError", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Z)V", "sRtu3PUY", "status", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/paymentsBank/pblibalias/BankNetworkCustomError;", "arg0", "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "confirmPasscode", "c1pvtY", "(Ljava/lang/String;Ljava/lang/String;)V", "response", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "Landroid/widget/TextView;", "gmzPK", "setMTitleTv", "(Landroid/widget/TextView;)V", "mTitleTv", "vo5p9AUA", "Landroidx/viewpager2/widget/ViewPager2;", "mPasscodePager", "LG8/PI2oT3rO;", "setMEnterPasscodeFragment", "(LG8/PI2oT3rO;)V", "mEnterPasscodeFragment", "zYD7SXW6", "mConfirmPasscodeFragment", "mTvErrorMsg", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "eTQUrp", "enteredPasscode", "vskcqLTQ", "Z", "isFromAuthActivity", "pz7TsV", "bottomInfoTv", "Landroid/widget/ImageView;", "dNE3s", "Landroid/widget/ImageView;", "bottomIv", "passcodeReasonTextView", "Landroid/view/View;", "zigsCJW", "Landroid/view/View;", "viewSpace", "ca3iT", "source", "bBHqyf", "getFeature", "setFeature", "feature", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AJRSetPasscode extends Z implements PI2oT3rO.MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String feature;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ImageView bottomIv;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String enteredPasscode;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PI2oT3rO mEnterPasscodeFragment;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView passcodeReasonTextView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public TextView mTitleTv;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView bottomInfoTv;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ViewPager2 mPasscodePager;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isFromAuthActivity;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mTvErrorMsg;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public PI2oT3rO mConfirmPasscodeFragment;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public View viewSpace;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements EzDLb {
        public AAnYcst() {
        }

        @Override // G8.EzDLb
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            AJRSetPasscode.this.h();
            PBUtils.INSTANCE.handleErrorV2(AJRSetPasscode.this, pBNetworkCustomError, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements G8.AAnYcst {
        public MY3jR() {
        }

        @Override // G8.AAnYcst
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResponse(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            AJRSetPasscode.this.h();
            if (response instanceof K0) {
                K0 k10 = (K0) response;
                AJRSetPasscode.this.g();
                if (k10.getStatus() != null && StringsKt.equals(k10.getStatus(), "SUCCESS", true)) {
                    BankSharedPrefs.setPasscodeSet(AJRSetPasscode.this, true);
                    Toast.makeText(AJRSetPasscode.this, YcaGN.passcode_set_success, 0).show();
                    AJRSetPasscode.this.sRtu3PUY();
                } else {
                    if (k10.getStatus() != null && StringsKt.equals(k10.getStatus(), "SUCCESS", true) && k10.getResponseCode() == 1900) {
                        BankSharedPrefs.setPasscodeSet(AJRSetPasscode.this, true);
                        if (!TextUtils.isEmpty(k10.getMessage())) {
                            Toast.makeText(AJRSetPasscode.this, k10.getMessage(), 0).show();
                        }
                        AJRSetPasscode.this.sRtu3PUY();
                        return;
                    }
                    if (TextUtils.isEmpty(k10.getMessage())) {
                        return;
                    }
                    AJRSetPasscode aJRSetPasscode = AJRSetPasscode.this;
                    Lx1jI.iu8f9oI(aJRSetPasscode, aJRSetPasscode.getString(YcaGN.error), k10.getMessage());
                }
            }
        }
    }

    public static final void nimiGA(AJRSetPasscode aJRSetPasscode, View view) {
        aJRSetPasscode.onBackPressed();
    }

    private final void s() {
        if (getIntent() == null || !getIntent().hasExtra(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS)) {
            return;
        }
        String stringExtra = getIntent().getStringExtra(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS);
        this.feature = stringExtra;
        if ((stringExtra == null || !Intrinsics.areEqual(stringExtra, "DEVICE_BINDING_WALLET")) && !Intrinsics.areEqual(this.feature, "DEVICE_BINDING_PASSBOOK")) {
            TextView textView = this.mTitleTv;
            if (textView != null) {
                textView.setText(getString(YcaGN.set_paytm_passcode));
                return;
            }
            return;
        }
        TextView textView2 = this.mTitleTv;
        if (textView2 != null) {
            textView2.setText(getString(YcaGN.pb_setpasscode_device_binding_title));
        }
        TextView textView3 = this.bottomInfoTv;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        ImageView imageView = this.bottomIv;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
        TextView textView4 = this.mTitleTv;
        if (textView4 != null) {
            textView4.setGravity(8388611);
        }
        TextView textView5 = this.passcodeReasonTextView;
        if (textView5 != null) {
            textView5.setText(YcaGN.pb_enter_passcode);
        }
        TextView textView6 = this.passcodeReasonTextView;
        if (textView6 != null) {
            textView6.setTextColor(RFQ3AA8.eLbhX59K(this, UjGBKKw.color_8ba6c1));
        }
        View view = this.viewSpace;
        Intrinsics.checkNotNull(view);
        view.setVisibility(8);
    }

    private final void xnFvJEz() {
        this.mPasscodePager = (ViewPager2) findViewById(O0DWnU.payment_bank_set_passcode_pager_passcode);
        this.mTvErrorMsg = (TextView) findViewById(O0DWnU.set_passcode_tv_error_msg);
        this.bottomInfoTv = (TextView) findViewById(O0DWnU.bottominfo_tv);
        this.bottomIv = (ImageView) findViewById(O0DWnU.iv_bottom);
        this.viewSpace = findViewById(O0DWnU.view_space);
        HUx1xD hUx1xD = new HUx1xD(this);
        ViewPager2 viewPager2 = this.mPasscodePager;
        if (viewPager2 != null) {
            viewPager2.setUserInputEnabled(false);
        }
        ViewPager2 viewPager3 = this.mPasscodePager;
        if (viewPager3 != null) {
            viewPager3.setAdapter(hUx1xD);
        }
        this.mTitleTv = (TextView) findViewById(O0DWnU.payment_bank_set_passcode_tv_title);
        TextView textView = (TextView) findViewById(O0DWnU.text_passcode_reason);
        this.passcodeReasonTextView = textView;
        if (this.isFromAuthActivity && textView != null) {
            textView.setText(getString(YcaGN.set_paytm_passcode_auth));
        }
        s();
        Fragment fragmentQLLw0g = hUx1xD.qLLw0g(0);
        Intrinsics.checkNotNull(fragmentQLLw0g, "null cannot be cast to non-null type com.paytmbank.bankCommon.fragment.PasscodeFragment");
        this.mEnterPasscodeFragment = (PI2oT3rO) fragmentQLLw0g;
        Fragment fragmentQLLw0g2 = hUx1xD.qLLw0g(1);
        Intrinsics.checkNotNull(fragmentQLLw0g2, "null cannot be cast to non-null type com.paytmbank.bankCommon.fragment.PasscodeFragment");
        this.mConfirmPasscodeFragment = (PI2oT3rO) fragmentQLLw0g2;
        PI2oT3rO pI2oT3rO = this.mEnterPasscodeFragment;
        Intrinsics.checkNotNull(pI2oT3rO);
        pI2oT3rO.ekiPo(this);
        PI2oT3rO pI2oT3rO2 = this.mConfirmPasscodeFragment;
        Intrinsics.checkNotNull(pI2oT3rO2);
        pI2oT3rO2.ekiPo(this);
        findViewById(O0DWnU.set_passcode_img_close).setOnClickListener(new View.OnClickListener() { // from class: F8.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AJRSetPasscode.nimiGA(this.njNibPNp, view);
            }
        });
    }

    @Override // G8.PI2oT3rO.MY3jR
    public void a(boolean isError) {
        if (isError) {
            TextView textView = this.mTvErrorMsg;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.mTvErrorMsg;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public final void c1pvtY(String passcode, String confirmPasscode) {
        try {
            com.paytmbank.bankCommon.utils.MY3jR mY3jR = com.paytmbank.bankCommon.utils.MY3jR.eszJ2B0a;
            PasscodeEncryption.Companion companion = PasscodeEncryption.INSTANCE;
            String encryptedString = companion.getEncryptedString(passcode);
            String encryptedString2 = companion.getEncryptedString(confirmPasscode);
            String strValueOf = String.valueOf(System.currentTimeMillis());
            MY3jR mY3jR2 = new MY3jR();
            AAnYcst aAnYcst = new AAnYcst();
            PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_CASA;
            PBCommonNetworkCall.UserFacing userFacing = PBCommonNetworkCall.UserFacing.USER_FACING;
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            try {
                IGWlX iGWlXAXYSYCVY = mY3jR.aXYSYCVY(this, encryptedString, encryptedString2, strValueOf, mY3jR2, aAnYcst, verticalId, userFacing, simpleName);
                if (!Lx1jI.eGN7m5(this)) {
                    IJQvNt.eszJ2B0a.eszJ2B0a(iGWlXAXYSYCVY, this);
                } else if (iGWlXAXYSYCVY != null) {
                    a(this, getString(YcaGN.please_wait));
                    RkdvoZ.eszJ2B0a(getApplicationContext()).aXYSYCVY(iGWlXAXYSYCVY);
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }

    @Override // G8.PI2oT3rO.MY3jR
    public void e() {
        String str = this.feature;
        if (str == null || !Intrinsics.areEqual(str, "DEVICE_BINDING_WALLET")) {
            TextView textView = this.mTitleTv;
            if (textView != null) {
                textView.setText(YcaGN.set_paytm_passcode);
            }
        } else {
            TextView textView2 = this.mTitleTv;
            if (textView2 != null) {
                textView2.setText(YcaGN.pb_setpasscode_device_binding_title);
            }
            TextView textView3 = this.passcodeReasonTextView;
            if (textView3 != null) {
                textView3.setText(YcaGN.pb_enter_passcode);
            }
        }
        TextView textView4 = this.mTvErrorMsg;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        ViewPager2 viewPager2 = this.mPasscodePager;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(0);
        }
        PI2oT3rO pI2oT3rO = this.mEnterPasscodeFragment;
        Intrinsics.checkNotNull(pI2oT3rO);
        pI2oT3rO.b();
        PI2oT3rO pI2oT3rO2 = this.mConfirmPasscodeFragment;
        Intrinsics.checkNotNull(pI2oT3rO2);
        pI2oT3rO2.b();
    }

    public final void eTQUrp(String str) {
        this.enteredPasscode = str;
    }

    /* JADX INFO: renamed from: fdmP9GD, reason: from getter */
    public final ViewPager2 getMPasscodePager() {
        return this.mPasscodePager;
    }

    /* JADX INFO: renamed from: gmzPK, reason: from getter */
    public final TextView getMTitleTv() {
        return this.mTitleTv;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getEnteredPasscode() {
        return this.enteredPasscode;
    }

    /* JADX INFO: renamed from: i2VlO, reason: from getter */
    public final TextView getMTvErrorMsg() {
        return this.mTvErrorMsg;
    }

    @Override // G8.PI2oT3rO.MY3jR
    public void k3b39g5(String passcode, PI2oT3rO passcodeFragment) {
        Intrinsics.checkNotNullParameter(passcode, "passcode");
        Intrinsics.checkNotNullParameter(passcodeFragment, "passcodeFragment");
        if (passcodeFragment == this.mEnterPasscodeFragment) {
            sMxPLer(passcode);
        } else if (passcodeFragment == this.mConfirmPasscodeFragment) {
            ldrPnFf5(passcode);
        }
    }

    public void ldrPnFf5(String passcode) {
        Intrinsics.checkNotNullParameter(passcode, "passcode");
        H8UuVVi.eszJ2B0a(this, "bank_saving_account", PaymentBankConstants.EXTRA_CONFIRM_PASSCODE, "", "", "/bank/saving-account/set-passcode", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        String str = this.source;
        Intrinsics.checkNotNull(str);
        FtzTzIH2.eszJ2B0a(this, "passcode_set_confirm", "passcode ppbl", "", "", str);
        if (Intrinsics.areEqual(this.enteredPasscode, passcode)) {
            PI2oT3rO pI2oT3rO = this.mConfirmPasscodeFragment;
            Intrinsics.checkNotNull(pI2oT3rO);
            pI2oT3rO.a(false);
            g();
            c1pvtY(this.enteredPasscode, passcode);
            return;
        }
        TextView textView = this.mTvErrorMsg;
        if (textView != null) {
            textView.setVisibility(0);
        }
        PI2oT3rO pI2oT3rO2 = this.mConfirmPasscodeFragment;
        Intrinsics.checkNotNull(pI2oT3rO2);
        pI2oT3rO2.a(true);
    }

    public int njNibPNp() {
        return QLaNltKD.activity_set_passcode_v2;
    }

    @Override // com.paytmbank.paymentsBank.Z, G8.EzDLb
    public void onErrorResponse(int status, PBNetworkDataModel model, PBNetworkCustomError arg0) {
        h();
        PBUtils.INSTANCE.handleErrorV2(this, arg0, status);
    }

    public void sMxPLer(String passcode) {
        H8UuVVi.eszJ2B0a(this, "bank_saving_account", PaymentBankConstants.ACTION_SET_PASSCODE, "", "", "/bank/saving-account/set-passcode", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        String str = this.source;
        Intrinsics.checkNotNull(str);
        FtzTzIH2.eszJ2B0a(this, "passcode_set_new", "passcode ppbl", "", "", str);
        PI2oT3rO pI2oT3rO = this.mEnterPasscodeFragment;
        Intrinsics.checkNotNull(pI2oT3rO);
        pI2oT3rO.b();
        String str2 = this.feature;
        if (str2 == null || !Intrinsics.areEqual(str2, "DEVICE_BINDING_WALLET")) {
            TextView textView = this.mTitleTv;
            if (textView != null) {
                textView.setText(YcaGN.confirm_your_paytm_passcode);
            }
        } else {
            TextView textView2 = this.passcodeReasonTextView;
            if (textView2 != null) {
                textView2.setText(YcaGN.pb_confirm_passcode);
            }
        }
        TextView textView3 = this.passcodeReasonTextView;
        if (textView3 != null) {
            textView3.setText(getString(YcaGN.pb_confirm_passcode));
        }
        ViewPager2 viewPager2 = this.mPasscodePager;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(1);
        }
        this.enteredPasscode = passcode;
    }

    public void sRtu3PUY() {
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: renamed from: vo5p9AUA, reason: from getter */
    public final PI2oT3rO getMEnterPasscodeFragment() {
        return this.mEnterPasscodeFragment;
    }

    /* JADX INFO: renamed from: xINpNt2d, reason: from getter */
    public final PI2oT3rO getMConfirmPasscodeFragment() {
        return this.mConfirmPasscodeFragment;
    }

    @Override // com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        PBUtils pBUtils = PBUtils.INSTANCE;
        pBUtils.checkAndDisableScreenRecording(this);
        super.onCreate(savedInstanceState);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        ytgMq();
        setContentView(njNibPNp());
        this.source = PDCSingletonHolder.getInstance().getSource();
        String simpleName = AJRSetPasscode.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        pBUtils.setEvents("screen_opened", simpleName);
        if (getIntent() != null) {
            this.isFromAuthActivity = getIntent().getBooleanExtra(jGfEYZZVjlBl.BYAoC, false);
        }
        if (getSupportActionBar() != null) {
            ActionBar supportActionBar = getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar);
            supportActionBar.uTIfLNK0();
        }
        b(true);
        xnFvJEz();
    }

    @Override // com.paytmbank.paymentsBank.Z, G8.AAnYcst
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResponse(PBNetworkDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        super.onResponse(response);
        if (response instanceof G8.RFQ3AA8) {
            h();
            G8.RFQ3AA8 rfq3aa8 = (G8.RFQ3AA8) response;
            if (TextUtils.isEmpty(rfq3aa8.status)) {
                return;
            }
            if (StringsKt.equals(rfq3aa8.status, "success", true) && StringsKt.equals(rfq3aa8.responseCode, WebLogin.RESPONSE_CODE_SUCCESS, true)) {
                BankSharedPrefs.setPasscodeSet(this, true);
                Toast.makeText(this, YcaGN.passcode_set_success, 0).show();
                Intent intent = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                setResult(-1, intent);
                finish();
                return;
            }
            if (StringsKt.equals(rfq3aa8.status, "FAILURE", true) && StringsKt.equals(rfq3aa8.responseCode, "1304", true)) {
                BankSharedPrefs.setPasscodeSet(this, true);
                if (!TextUtils.isEmpty(rfq3aa8.message)) {
                    Toast.makeText(this, rfq3aa8.message, 0).show();
                }
                Intent intent2 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                setResult(-1, intent2);
                finish();
                return;
            }
            if (TextUtils.isEmpty(rfq3aa8.message)) {
                return;
            }
            Lx1jI.iu8f9oI(this, getString(YcaGN.error), rfq3aa8.message);
        }
    }

    public void ytgMq() {
    }
}
