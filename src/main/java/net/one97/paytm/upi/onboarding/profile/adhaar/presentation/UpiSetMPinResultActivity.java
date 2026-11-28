package net.one97.paytm.upi.onboarding.profile.adhaar.presentation;

import Mj.UpiSinglePspBankAccount;
import android.animation.Animator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.onboarding.view.UpiPluginMblCongratsActivity;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010.\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010=\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/UpiSetMPinResultActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/ROakya;", "state", "tsE7SX", "(Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/ROakya;)V", "qLTwSRg", "tEbMphw", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "nhkrxQ", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "", SDKConstants.GA_KEY_RESULT_CODE, "xINpNt2d", "(I)V", "", "isAutoHitAPI", "gmzPK", "(Z)V", "", "njNibPNp", "Ljava/lang/String;", "errorCode", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/UpiSetMPinResultViewModel;", "vo5p9AUA", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/UpiSetMPinResultViewModel;", "i2VlO", "()Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/UpiSetMPinResultViewModel;", "ytgMq", "(Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/UpiSetMPinResultViewModel;)V", "setMPinResultViewModel", "Lnet/one97/paytm/upi/databinding/AAnYcst;", "Lnet/one97/paytm/upi/databinding/AAnYcst;", "fdmP9GD", "()Lnet/one97/paytm/upi/databinding/AAnYcst;", "sRtu3PUY", "(Lnet/one97/paytm/upi/databinding/AAnYcst;)V", "binding", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "zYD7SXW6", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "getUserUpiDetails", "()Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "setUserUpiDetails", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "userUpiDetails", "", "F", "getAnimationSpeed", "()F", "setAnimationSpeed", "(F)V", "animationSpeed", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiSetMPinResultActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public net.one97.paytm.upi.databinding.AAnYcst binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String errorCode;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public UpiSetMPinResultViewModel setMPinResultViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public float animationSpeed = 1.5f;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Animator.AnimatorListener {
        public AAnYcst() {
        }

        public static final void aXYSYCVY(UpiSetMPinResultActivity upiSetMPinResultActivity) {
            upiSetMPinResultActivity.xINpNt2d(-1);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            p746yj.AfGFIA.zDWsfFRp(p746yj.AfGFIA.eszJ2B0a, UpiSetMPinResultActivity.this, "upi_pin_set_successfully_animation_shown", null, null, "/upi_pin_set_successfully_animation_screen", 12, null);
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                final UpiSetMPinResultActivity upiSetMPinResultActivity = UpiSetMPinResultActivity.this;
                new Handler(looperMyLooper).postDelayed(new Runnable() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.PNhZ1c
                    @Override // java.lang.Runnable
                    public final void run() {
                        UpiSetMPinResultActivity.AAnYcst.aXYSYCVY(upiSetMPinResultActivity);
                    }
                }, 1000L);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final void c7YX1WU9(UpiSetMPinResultActivity upiSetMPinResultActivity, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, View view) {
        p746yj.AfGFIA.eszJ2B0a.ivfTYNl(upiSetMPinResultActivity, "error_screen_closed", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, "via_back_arrow", "/upi_pin_setting_failed_error_screen");
        ConstraintLayout loadingView = upiSetMPinResultActivity.fdmP9GD().zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
        if (loadingView.getVisibility() == 0) {
            return;
        }
        upiSetMPinResultActivity.xINpNt2d(0);
    }

    public static final void jac3rpKK(UpiSetMPinResultActivity upiSetMPinResultActivity, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, View view) {
        p746yj.AfGFIA.osx7Pl0E(p746yj.AfGFIA.eszJ2B0a, upiSetMPinResultActivity, "will_do_it_later_clicked", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, null, "/upi_pin_setting_failed_error_screen", 8, null);
        upiSetMPinResultActivity.xINpNt2d(0);
    }

    public static final void unpHX(UpiSetMPinResultActivity upiSetMPinResultActivity, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, View view) {
        p746yj.AfGFIA.osx7Pl0E(p746yj.AfGFIA.eszJ2B0a, upiSetMPinResultActivity, "retry_clicked", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, null, "/upi_pin_setting_failed_error_screen", 8, null);
        upiSetMPinResultActivity.gmzPK(false);
    }

    public static final void vzUOf(UpiSetMPinResultActivity upiSetMPinResultActivity) {
        TextView pinSetSuccessHeading = upiSetMPinResultActivity.fdmP9GD().zigsCJW;
        Intrinsics.checkNotNullExpressionValue(pinSetSuccessHeading, "pinSetSuccessHeading");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(pinSetSuccessHeading);
        TextView pinSetSuccessSubheading = upiSetMPinResultActivity.fdmP9GD().bBHqyf;
        Intrinsics.checkNotNullExpressionValue(pinSetSuccessSubheading, "pinSetSuccessSubheading");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(pinSetSuccessSubheading);
    }

    public static final Unit xnFvJEz(UpiSetMPinResultActivity upiSetMPinResultActivity, ROakya rOakya) {
        Intrinsics.checkNotNull(rOakya);
        upiSetMPinResultActivity.tsE7SX(rOakya);
        return Unit.INSTANCE;
    }

    public final net.one97.paytm.upi.databinding.AAnYcst fdmP9GD() {
        net.one97.paytm.upi.databinding.AAnYcst aAnYcst = this.binding;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void gmzPK(boolean isAutoHitAPI) {
        Intent intent = new Intent();
        intent.putExtra("AUTO_REFRESH", isAutoHitAPI);
        setResult(0, intent);
        finish();
    }

    public final UpiSetMPinResultViewModel i2VlO() {
        UpiSetMPinResultViewModel upiSetMPinResultViewModel = this.setMPinResultViewModel;
        if (upiSetMPinResultViewModel != null) {
            return upiSetMPinResultViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("setMPinResultViewModel");
        return null;
    }

    public final void nhkrxQ(final net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        String alertMessage;
        String alertMessage2;
        String string = null;
        String str = (error != null ? error.getmErrorCode() : null) != null ? error.getmErrorCode() : "";
        this.errorCode = str;
        p746yj.AfGFIA.zDWsfFRp(p746yj.AfGFIA.eszJ2B0a, this, "upi_pin_setting_failed_error_screen_opened", str, null, "/upi_pin_setting_failed_error_screen", 8, null);
        ConstraintLayout setPinFailedView = fdmP9GD().xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(setPinFailedView, "setPinFailedView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(setPinFailedView);
        if (!TextUtils.isEmpty((error == null || (alertMessage2 = error.getAlertMessage()) == null) ? null : alertMessage2.toString())) {
            TextView textView = fdmP9GD().i2VlO;
            if (error != null && (alertMessage = error.getAlertMessage()) != null) {
                string = alertMessage.toString();
            }
            textView.setText(string);
        }
        ConstraintLayout setPinSuccessView = fdmP9GD().cOkM2;
        Intrinsics.checkNotNullExpressionValue(setPinSuccessView, "setPinSuccessView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(setPinSuccessView);
        ConstraintLayout loadingView = fdmP9GD().zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(loadingView);
        fdmP9GD().xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.IJQvNt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiSetMPinResultActivity.c7YX1WU9(this.njNibPNp, error, view);
            }
        });
        fdmP9GD().pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.D4KLUvX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiSetMPinResultActivity.unpHX(this.njNibPNp, error, view);
            }
        });
        fdmP9GD().dNE3s.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.KpPYc30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiSetMPinResultActivity.jac3rpKK(this.njNibPNp, error, view);
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String str = this.errorCode;
        if (str != null) {
            p746yj.AfGFIA.eszJ2B0a.ivfTYNl(this, "error_screen_closed", str, "via_device_back", "/upi_pin_setting_failed_error_screen");
        }
        ConstraintLayout loadingView = fdmP9GD().zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
        if (loadingView.getVisibility() == 0) {
            return;
        }
        xINpNt2d(0);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(p497q7.LNd998w.akPTh9t().booleanValue() ? net.one97.paytm.upi.NUIvmoc.UpiSetMPinDarkModeTheme : net.one97.paytm.upi.NUIvmoc.UpiSetMPinLightModeTheme);
        super.onCreate(savedInstanceState);
        sRtu3PUY(net.one97.paytm.upi.databinding.AAnYcst.eLbhX59K(getLayoutInflater()));
        setContentView(fdmP9GD().getRoot());
        Xn.MY3jR.eszJ2B0a(this);
        net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(this);
        Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn, "provideUpiProfileRepository(...)");
        ytgMq((UpiSetMPinResultViewModel) new androidx.lifecycle.KpPYc30(this, new p269io.MY3jR(hicDZWOZ7qYn)).eszJ2B0a(UpiSetMPinResultViewModel.class));
        this.animationSpeed = UpiGTMLoader.pv6OM().m8rcW6();
        Bundle extras = getIntent().getExtras();
        Serializable serializable = extras != null ? extras.getSerializable("key_mpin_details") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.pluginupi.checkbalance.repositories.data.UpiPluginUserMpinDetails");
        Ej.N1vNRFSd n1vNRFSd = (Ej.N1vNRFSd) serializable;
        Bundle extras2 = getIntent().getExtras();
        Object obj = extras2 != null ? extras2.get("key_aotp_support_data") : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel");
        UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel = (UpiPluginAOTPSupportDataModel) obj;
        Bundle extras3 = getIntent().getExtras();
        Object obj2 = extras3 != null ? extras3.get(SDKConstants.NATIVESDK_USER_UPI_DETAILS) : null;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginUserDetailsDataModel");
        this.userUpiDetails = (net.one97.paytm.pluginupi.common.model.ItX6BnZf) obj2;
        Bundle extras4 = getIntent().getExtras();
        String string = extras4 != null ? extras4.getString("key_supported_bank_format", "") : null;
        if (this.setMPinResultViewModel != null) {
            if (string != null) {
                i2VlO().wsnPLH(upiPluginAOTPSupportDataModel, string, upiPluginAOTPSupportDataModel.getAadhaarTimeStamp(), n1vNRFSd, this.userUpiDetails);
            }
            i2VlO().getState().observe(this, new MY3jR(new Function1() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.CuakH3s9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return UpiSetMPinResultActivity.xnFvJEz(this.njNibPNp, (ROakya) obj3);
                }
            }));
        }
    }

    public final void qLTwSRg() {
        ConstraintLayout setPinSuccessView = fdmP9GD().cOkM2;
        Intrinsics.checkNotNullExpressionValue(setPinSuccessView, "setPinSuccessView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(setPinSuccessView);
        ConstraintLayout setPinFailedView = fdmP9GD().xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(setPinFailedView, "setPinFailedView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(setPinFailedView);
        ConstraintLayout loadingView = fdmP9GD().zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(loadingView);
    }

    public final void sRtu3PUY(net.one97.paytm.upi.databinding.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.binding = aAnYcst;
    }

    public final void tEbMphw() {
        ConstraintLayout setPinSuccessView = fdmP9GD().cOkM2;
        Intrinsics.checkNotNullExpressionValue(setPinSuccessView, "setPinSuccessView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(setPinSuccessView);
        ConstraintLayout setPinFailedView = fdmP9GD().xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(setPinFailedView, "setPinFailedView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(setPinFailedView);
        ConstraintLayout loadingView = fdmP9GD().zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(loadingView);
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            new Handler(looperMyLooper).postDelayed(new Runnable() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.FtRxP0tp
                @Override // java.lang.Runnable
                public final void run() {
                    UpiSetMPinResultActivity.vzUOf(this.njNibPNp);
                }
            }, (long) (1800 / this.animationSpeed));
        }
        fdmP9GD().ca3iT.addAnimatorListener(new AAnYcst());
        fdmP9GD().ca3iT.setSpeed(this.animationSpeed);
    }

    public final void tsE7SX(ROakya state) {
        if (Intrinsics.areEqual(state, ROakya.MY3jR.eszJ2B0a)) {
            p746yj.AfGFIA.zDWsfFRp(p746yj.AfGFIA.eszJ2B0a, this, "setting_your_upi_pin_loader_screen_opened", null, null, "/setting_your_upi_pin_loader_screen", 12, null);
            qLTwSRg();
            return;
        }
        if (!(state instanceof ROakya.AAnYcst)) {
            if (!Intrinsics.areEqual(state, ROakya.RFQ3AA8.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            p746yj.AfGFIA.osx7Pl0E(afGFIA, this, afGFIA.aXYSYCVY() ? "mpin_reset_via_aotp_status" : "mpin_set_via_aotp_status", afGFIA.aXYSYCVY() ? "mpin_reset_success" : "mpin_set_success", null, "/aadhaar_dc_selection_screen", 8, null);
            tEbMphw();
            return;
        }
        p746yj.AfGFIA afGFIA2 = p746yj.AfGFIA.eszJ2B0a;
        String str = afGFIA2.aXYSYCVY() ? "mpin_reset_via_aotp_status" : "mpin_set_via_aotp_status";
        String str2 = afGFIA2.aXYSYCVY() ? "mpin_reset_failed" : "mpin_set_failed";
        ROakya.AAnYcst aAnYcst = (ROakya.AAnYcst) state;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdEszJ2B0a = aAnYcst.eszJ2B0a();
        afGFIA2.ivfTYNl(this, str, str2, n1vNRFSdEszJ2B0a != null ? n1vNRFSdEszJ2B0a.getmErrorCode() : null, "/aadhaar_dc_selection_screen");
        nhkrxQ(aAnYcst.eszJ2B0a());
    }

    public final void xINpNt2d(int resultCode) {
        Intent intent = new Intent();
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.userUpiDetails;
        if (itX6BnZf != null) {
            Intrinsics.checkNotNull(itX6BnZf);
            if (itX6BnZf.getSelectedBankAccount() != null) {
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf2 = this.userUpiDetails;
                Intrinsics.checkNotNull(itX6BnZf2);
                UpiSinglePspBankAccount selectedBankAccount = itX6BnZf2.getSelectedBankAccount();
                intent.putExtra("selected_bank", selectedBankAccount != null ? selectedBankAccount.getBank() : null);
            }
        }
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf3 = this.userUpiDetails;
        if (itX6BnZf3 != null) {
            Intrinsics.checkNotNull(itX6BnZf3);
            if (itX6BnZf3.getSelectedBankAccount() != null) {
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf4 = this.userUpiDetails;
                Intrinsics.checkNotNull(itX6BnZf4);
                intent.putExtra("selected_bank_object", itX6BnZf4.getSelectedBankAccount());
            }
        }
        if (getIntent().getIntExtra("source", -1) == Hj.AXWzg4r.RFQ3AA8.AUTH_UPI_ONBOARDING.getVal()) {
            intent.setClass(this, UpiPluginMblCongratsActivity.class);
            intent.setFlags(603979776);
            intent.putExtra("REDIRECT", CJRQRScanResultModel.KEY_ORIGIN);
            startActivity(intent);
            return;
        }
        if (resultCode == 0) {
            intent.putExtra("REDIRECT", CJRQRScanResultModel.KEY_ORIGIN);
        }
        setResult(resultCode, intent);
        finish();
    }

    public final void ytgMq(UpiSetMPinResultViewModel upiSetMPinResultViewModel) {
        Intrinsics.checkNotNullParameter(upiSetMPinResultViewModel, "<set-?>");
        this.setMPinResultViewModel = upiSetMPinResultViewModel;
    }
}
