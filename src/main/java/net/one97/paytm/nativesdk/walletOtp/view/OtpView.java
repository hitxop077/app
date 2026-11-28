package net.one97.paytm.nativesdk.walletOtp.view;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VaiTyLF;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.databinding.WltOtpViewBinding;
import net.one97.paytm.nativesdk.transcation.OtpEditText;
import net.one97.paytm.nativesdk.walletOtp.view.OtpView;
import net.one97.paytm.nativesdk.walletOtp.viewmodel.WalletOtpViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u00020\u00132\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/view/OtpView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mOtpWatcher", "Lnet/one97/paytm/nativesdk/walletOtp/view/OtpView$OtpViewWatcher;", "walletOtpViewModel", "Lnet/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpViewModel;", "lottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "binding", "Lnet/one97/paytm/nativesdk/databinding/WltOtpViewBinding;", "hideOtpViewProgress", "", "showOtpViewProgress", "observeData", "setOtpCalllback", "subsCriber", "startOtpDetection", "otpError", "isError", "", "OtpViewWatcher", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OtpView extends LinearLayout {
    public static final int $stable = 8;
    private WltOtpViewBinding binding;
    private LottieAnimationView lottieAnimationView;
    private OtpViewWatcher mOtpWatcher;
    private WalletOtpViewModel walletOtpViewModel;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/view/OtpView$OtpViewWatcher;", "", "onOtpClickedValidated", "", "otp", "", "onResendOtpClicked", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OtpViewWatcher {
        void onOtpClickedValidated(String otp);

        void onResendOtpClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OtpView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(OtpView otpView, View view) {
        WltOtpViewBinding wltOtpViewBinding = otpView.binding;
        WltOtpViewBinding wltOtpViewBinding2 = null;
        if (wltOtpViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpViewBinding = null;
        }
        Editable text = wltOtpViewBinding.otpEditText.getText();
        Intrinsics.checkNotNull(text);
        if (text.length() != 6) {
            otpView.otpError(true);
            return;
        }
        OtpViewWatcher otpViewWatcher = otpView.mOtpWatcher;
        if (otpViewWatcher != null) {
            WltOtpViewBinding wltOtpViewBinding3 = otpView.binding;
            if (wltOtpViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                wltOtpViewBinding2 = wltOtpViewBinding3;
            }
            otpViewWatcher.onOtpClickedValidated(String.valueOf(wltOtpViewBinding2.otpEditText.getText()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(OtpView otpView, View view) {
        otpView.hideOtpViewProgress();
        OtpViewWatcher otpViewWatcher = otpView.mOtpWatcher;
        if (otpViewWatcher != null) {
            otpViewWatcher.onResendOtpClicked();
        }
    }

    private final void observeData() {
        if (getContext() instanceof RkdvoZ) {
            WalletOtpViewModel walletOtpViewModel = this.walletOtpViewModel;
            WalletOtpViewModel walletOtpViewModel2 = null;
            if (walletOtpViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletOtpViewModel");
                walletOtpViewModel = null;
            }
            AfGFIA otpText = walletOtpViewModel.getOtpText();
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            otpText.observe((RkdvoZ) context, new RNKsLmd() { // from class: eg.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    OtpView.observeData$lambda$2(this.njNibPNp, (String) obj);
                }
            });
            WalletOtpViewModel walletOtpViewModel3 = this.walletOtpViewModel;
            if (walletOtpViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletOtpViewModel");
            } else {
                walletOtpViewModel2 = walletOtpViewModel3;
            }
            AfGFIA mOtpTextChanged = walletOtpViewModel2.getMOtpTextChanged();
            Object context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mOtpTextChanged.observe((RkdvoZ) context2, new RNKsLmd() { // from class: eg.AAnYcst
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    OtpView.observeData$lambda$4(this.njNibPNp, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeData$lambda$2(OtpView otpView, String str) {
        WltOtpViewBinding wltOtpViewBinding = null;
        Integer numValueOf = str != null ? Integer.valueOf(str.length()) : null;
        if (numValueOf != null && numValueOf.intValue() == 6) {
            WltOtpViewBinding wltOtpViewBinding2 = otpView.binding;
            if (wltOtpViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(pdEt.bnXtzOjn);
            } else {
                wltOtpViewBinding = wltOtpViewBinding2;
            }
            wltOtpViewBinding.otpEditText.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeData$lambda$4(OtpView otpView, String str) {
        WltOtpViewBinding wltOtpViewBinding = otpView.binding;
        WltOtpViewBinding wltOtpViewBinding2 = null;
        if (wltOtpViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpViewBinding = null;
        }
        if (wltOtpViewBinding.tvInvalidOtpText.getVisibility() == 0) {
            WltOtpViewBinding wltOtpViewBinding3 = otpView.binding;
            if (wltOtpViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                wltOtpViewBinding3 = null;
            }
            wltOtpViewBinding3.tvInvalidOtpText.setVisibility(8);
        }
        WltOtpViewBinding wltOtpViewBinding4 = otpView.binding;
        if (wltOtpViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            wltOtpViewBinding2 = wltOtpViewBinding4;
        }
        Editable text = wltOtpViewBinding2.otpEditText.getText();
        if (text != null && text.length() == 6 && MerchantBL.getMerchantInstance().isTransparentAppInvoke()) {
            ViewKeyboardUtils.hideKeyboard(otpView, otpView.getContext());
        }
    }

    public final void hideOtpViewProgress() {
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        WltOtpViewBinding wltOtpViewBinding = this.binding;
        if (wltOtpViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpViewBinding = null;
        }
        wltOtpViewBinding.tvPaySecurely.setVisibility(0);
        LottieAnimationView lottieAnimationView2 = this.lottieAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation("Payments-Loader.json");
        }
        LottieAnimationView lottieAnimationView3 = this.lottieAnimationView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.loop(true);
        }
        LottieAnimationView lottieAnimationView4 = this.lottieAnimationView;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.pauseAnimation();
        }
    }

    public final void otpError(boolean isError) {
        WltOtpViewBinding wltOtpViewBinding = this.binding;
        WltOtpViewBinding wltOtpViewBinding2 = null;
        if (wltOtpViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpViewBinding = null;
        }
        wltOtpViewBinding.otpEditText.activateOtpError();
        WltOtpViewBinding wltOtpViewBinding3 = this.binding;
        if (wltOtpViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            wltOtpViewBinding2 = wltOtpViewBinding3;
        }
        wltOtpViewBinding2.tvInvalidOtpText.setVisibility(0);
    }

    public final void showOtpViewProgress() {
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        WltOtpViewBinding wltOtpViewBinding = this.binding;
        if (wltOtpViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpViewBinding = null;
        }
        wltOtpViewBinding.tvPaySecurely.setVisibility(8);
        LottieAnimationView lottieAnimationView2 = this.lottieAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation("Payments-Loader.json");
        }
        LottieAnimationView lottieAnimationView3 = this.lottieAnimationView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.loop(true);
        }
        LottieAnimationView lottieAnimationView4 = this.lottieAnimationView;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.playAnimation();
        }
    }

    public final void startOtpDetection(Context context) {
        WalletOtpViewModel walletOtpViewModel = this.walletOtpViewModel;
        if (walletOtpViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletOtpViewModel");
            walletOtpViewModel = null;
        }
        walletOtpViewModel.registerOtpBroadCast();
    }

    public /* synthetic */ OtpView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void setOtpCalllback(OtpViewWatcher subsCriber) {
        Intrinsics.checkNotNullParameter(subsCriber, lOwuPvixBgDWa.ymLhVRlKyuCJaV);
        this.mOtpWatcher = subsCriber;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtpView(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        WltOtpViewBinding wltOtpViewBindingInflate = WltOtpViewBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = wltOtpViewBindingInflate;
        WltOtpViewBinding wltOtpViewBinding = null;
        if (wltOtpViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpViewBindingInflate = null;
        }
        View root = wltOtpViewBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ComponentCallbacks2 componentCallbacks2RecursivelyPullActivity = ExtensionsKt.recursivelyPullActivity(context, context);
        if (componentCallbacks2RecursivelyPullActivity != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            this.walletOtpViewModel = (WalletOtpViewModel) new KpPYc30((VaiTyLF) componentCallbacks2RecursivelyPullActivity, new KpPYc30.MY3jR((Application) applicationContext)).eszJ2B0a(WalletOtpViewModel.class);
            this.lottieAnimationView = (LottieAnimationView) root.findViewById(R.id.ltv_loading);
            WltOtpViewBinding wltOtpViewBinding2 = this.binding;
            if (wltOtpViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                wltOtpViewBinding2 = null;
            }
            OtpEditText otpEditText = wltOtpViewBinding2.otpEditText;
            WalletOtpViewModel walletOtpViewModel = this.walletOtpViewModel;
            if (walletOtpViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletOtpViewModel");
                walletOtpViewModel = null;
            }
            otpEditText.addTextChangedListener(walletOtpViewModel);
            WltOtpViewBinding wltOtpViewBinding3 = this.binding;
            if (wltOtpViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                wltOtpViewBinding3 = null;
            }
            wltOtpViewBinding3.payButton.setOnClickListener(new View.OnClickListener() { // from class: eg.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OtpView._init_$lambda$0(this.njNibPNp, view);
                }
            });
            WltOtpViewBinding wltOtpViewBinding4 = this.binding;
            if (wltOtpViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                wltOtpViewBinding = wltOtpViewBinding4;
            }
            wltOtpViewBinding.tvResendOtp.setOnClickListener(new View.OnClickListener() { // from class: eg.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OtpView._init_$lambda$1(this.njNibPNp, view);
                }
            });
            observeData();
        }
    }
}
