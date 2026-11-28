package net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.KpPYc30;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.SingleLiveEvent;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.FragmentMobileNumberInputBinding;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.models.DcEmiMobileNumberEligibilityResponse;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.viewmodel.DcEmiMobileEligibilityCheckViewModelFactory;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.viewmodel.DcEmiMobileNumberEligibilityCheckViewModel;
import net.one97.storefront.utils.SFConstants;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006+"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/ui/DcEmiMobileNumberEligibilityCheckFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "", "showDcEmiDetailsBottomSheet", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/nativesdk/databinding/FragmentMobileNumberInputBinding;", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/FragmentMobileNumberInputBinding;", "getViewBinding", "()Lnet/one97/paytm/nativesdk/databinding/FragmentMobileNumberInputBinding;", "setViewBinding", "(Lnet/one97/paytm/nativesdk/databinding/FragmentMobileNumberInputBinding;)V", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/viewmodel/DcEmiMobileNumberEligibilityCheckViewModel;", "viewModel", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/viewmodel/DcEmiMobileNumberEligibilityCheckViewModel;", "getViewModel", "()Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/viewmodel/DcEmiMobileNumberEligibilityCheckViewModel;", "setViewModel", "(Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/viewmodel/DcEmiMobileNumberEligibilityCheckViewModel;)V", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/listeners/DcEmiMobileEligibilityCheckCallback;", "numberEligibilityCheckCallback", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/listeners/DcEmiMobileEligibilityCheckCallback;", "", "bankCode", "Ljava/lang/String;", "txnAmount", "bankName", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DcEmiMobileNumberEligibilityCheckFragment extends W7Cnq5 {
    private static final String K_BANK_CODE = "bankCode";
    private static final String K_BANK_NAME = "bankName";
    private static final String K_TXN_AMOUNT = "txnAmount";
    private DcEmiMobileEligibilityCheckCallback numberEligibilityCheckCallback;
    public FragmentMobileNumberInputBinding viewBinding;
    private DcEmiMobileNumberEligibilityCheckViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private String bankCode = "";
    private String txnAmount = "";
    private String bankName = "";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/ui/DcEmiMobileNumberEligibilityCheckFragment$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/ui/DcEmiMobileNumberEligibilityCheckFragment;", "bankCode", "", "bankName", "txnAmount", "mobileEligibilityCheckCallback", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/listeners/DcEmiMobileEligibilityCheckCallback;", "checkUserEligibilityFromCachedData", "", "K_BANK_CODE", "K_TXN_AMOUNT", "K_BANK_NAME", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean checkUserEligibilityFromCachedData(String bankCode) {
            DcEmiMobileNumberEligibilityResponse.Body body;
            List<DcEmiMobileNumberEligibilityResponse.Body.EmiEligibility> emiEligibility;
            Intrinsics.checkNotNullParameter(bankCode, "bankCode");
            DcEmiMobileNumberEligibilityResponse dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility = ApiSession.getInstance().checkDcEmiCachedEligibility(bankCode);
            if (dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility == null || (body = dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility.getBody()) == null || (emiEligibility = body.getEmiEligibility()) == null) {
                return false;
            }
            while (true) {
                boolean zBooleanValue = false;
                for (DcEmiMobileNumberEligibilityResponse.Body.EmiEligibility emiEligibility2 : emiEligibility) {
                    if (StringsKt.equals(bankCode, emiEligibility2.getChannelCode(), true)) {
                        Boolean eligible = emiEligibility2.getEligible();
                        if (eligible != null) {
                            zBooleanValue = eligible.booleanValue();
                        }
                    }
                }
                return zBooleanValue;
            }
        }

        public final DcEmiMobileNumberEligibilityCheckFragment newInstance(String bankCode, String bankName, String txnAmount, DcEmiMobileEligibilityCheckCallback mobileEligibilityCheckCallback) {
            Intrinsics.checkNotNullParameter(bankCode, "bankCode");
            Intrinsics.checkNotNullParameter(bankName, "bankName");
            Intrinsics.checkNotNullParameter(txnAmount, "txnAmount");
            Intrinsics.checkNotNullParameter(mobileEligibilityCheckCallback, "mobileEligibilityCheckCallback");
            DcEmiMobileNumberEligibilityCheckFragment dcEmiMobileNumberEligibilityCheckFragment = new DcEmiMobileNumberEligibilityCheckFragment();
            Bundle bundle = new Bundle();
            bundle.putString("bankCode", bankCode);
            bundle.putString("txnAmount", txnAmount);
            bundle.putString("bankName", bankName);
            dcEmiMobileNumberEligibilityCheckFragment.setArguments(bundle);
            dcEmiMobileNumberEligibilityCheckFragment.numberEligibilityCheckCallback = mobileEligibilityCheckCallback;
            return dcEmiMobileNumberEligibilityCheckFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(DcEmiMobileNumberEligibilityCheckFragment dcEmiMobileNumberEligibilityCheckFragment, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DcEmiMobileEligibilityCheckCallback dcEmiMobileEligibilityCheckCallback = dcEmiMobileNumberEligibilityCheckFragment.numberEligibilityCheckCallback;
        if (dcEmiMobileEligibilityCheckCallback != null) {
            dcEmiMobileEligibilityCheckCallback.onNumberIsEligible(it2, dcEmiMobileNumberEligibilityCheckFragment);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(DcEmiMobileNumberEligibilityCheckFragment dcEmiMobileNumberEligibilityCheckFragment, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DcEmiMobileEligibilityCheckCallback dcEmiMobileEligibilityCheckCallback = dcEmiMobileNumberEligibilityCheckFragment.numberEligibilityCheckCallback;
        if (dcEmiMobileEligibilityCheckCallback != null) {
            dcEmiMobileEligibilityCheckCallback.onNumberIsNotEligible(it2, dcEmiMobileNumberEligibilityCheckFragment);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(DcEmiMobileNumberEligibilityCheckFragment dcEmiMobileNumberEligibilityCheckFragment, Unit it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        dcEmiMobileNumberEligibilityCheckFragment.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(DcEmiMobileNumberEligibilityCheckFragment dcEmiMobileNumberEligibilityCheckFragment, Unit it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ViewKeyboardUtils.hideKeyboard(dcEmiMobileNumberEligibilityCheckFragment.getViewBinding().etMobileNumber, dcEmiMobileNumberEligibilityCheckFragment.getViewBinding().etMobileNumber.getContext());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDcEmiDetailsBottomSheet() {
        DCEmiDetailsFragment dCEmiDetailsFragmentNewInstance = DCEmiDetailsFragment.INSTANCE.newInstance();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        dCEmiDetailsFragmentNewInstance.show(((AppCompatActivity) context).getSupportFragmentManager(), DCEmiDetailsFragment.class.getSimpleName());
    }

    public final FragmentMobileNumberInputBinding getViewBinding() {
        FragmentMobileNumberInputBinding fragmentMobileNumberInputBinding = this.viewBinding;
        if (fragmentMobileNumberInputBinding != null) {
            return fragmentMobileNumberInputBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        return null;
    }

    public final DcEmiMobileNumberEligibilityCheckViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.BottomSheetDialogThemeMaterial);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.bankCode = arguments.getString("bankCode", "");
            this.txnAmount = arguments.getString("txnAmount", "");
            this.bankName = arguments.getString("bankName", "");
        }
        if (getContext() != null) {
            Context applicationContext = requireContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            this.viewModel = (DcEmiMobileNumberEligibilityCheckViewModel) new KpPYc30(this, new DcEmiMobileEligibilityCheckViewModelFactory((Application) applicationContext, this.bankCode, this.txnAmount)).eszJ2B0a(DcEmiMobileNumberEligibilityCheckViewModel.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setViewBinding(FragmentMobileNumberInputBinding.inflate(inflater, container, false));
        setCancelable(false);
        if (this.viewModel != null) {
            getViewBinding().setViewModel(this.viewModel);
        }
        return getViewBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        SingleLiveEvent<Unit> hideKeyboardEvent;
        SingleLiveEvent<Unit> closeLiveData;
        SingleLiveEvent<String> mobileNumberIneligibleLiveData;
        SingleLiveEvent<String> mobileNumberEligibleLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ViewKeyboardUtils.showKeyboard(getViewBinding().etMobileNumber);
        DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel = this.viewModel;
        if (dcEmiMobileNumberEligibilityCheckViewModel != null && (mobileNumberEligibleLiveData = dcEmiMobileNumberEligibilityCheckViewModel.getMobileNumberEligibleLiveData()) != null) {
            mobileNumberEligibleLiveData.observe(this, new DcEmiMobileNumberEligibilityCheckFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DcEmiMobileNumberEligibilityCheckFragment.onViewCreated$lambda$1(this.njNibPNp, (String) obj);
                }
            }));
        }
        DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel2 = this.viewModel;
        if (dcEmiMobileNumberEligibilityCheckViewModel2 != null && (mobileNumberIneligibleLiveData = dcEmiMobileNumberEligibilityCheckViewModel2.getMobileNumberIneligibleLiveData()) != null) {
            mobileNumberIneligibleLiveData.observe(this, new DcEmiMobileNumberEligibilityCheckFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DcEmiMobileNumberEligibilityCheckFragment.onViewCreated$lambda$2(this.njNibPNp, (String) obj);
                }
            }));
        }
        DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel3 = this.viewModel;
        if (dcEmiMobileNumberEligibilityCheckViewModel3 != null && (closeLiveData = dcEmiMobileNumberEligibilityCheckViewModel3.getCloseLiveData()) != null) {
            closeLiveData.observe(this, new DcEmiMobileNumberEligibilityCheckFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DcEmiMobileNumberEligibilityCheckFragment.onViewCreated$lambda$3(this.njNibPNp, (Unit) obj);
                }
            }));
        }
        DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel4 = this.viewModel;
        if (dcEmiMobileNumberEligibilityCheckViewModel4 != null && (hideKeyboardEvent = dcEmiMobileNumberEligibilityCheckViewModel4.getHideKeyboardEvent()) != null) {
            hideKeyboardEvent.observe(this, new DcEmiMobileNumberEligibilityCheckFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.XbU7b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DcEmiMobileNumberEligibilityCheckFragment.onViewCreated$lambda$4(this.njNibPNp, (Unit) obj);
                }
            }));
        }
        String string = getString(R.string.pg_dc_emi_disclaimer_text, this.bankName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.pg_know_more);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.DcEmiMobileNumberEligibilityCheckFragment$onViewCreated$clickableKnowMore$1$1
            private final long delay = 600;
            private long startTime;

            public final long getDelay() {
                return this.delay;
            }

            public final long getStartTime() {
                return this.startTime;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.startTime < this.delay) {
                    return;
                }
                this.startTime = jCurrentTimeMillis;
                this.this$0.showDcEmiDetailsBottomSheet();
            }

            public final void setStartTime(long j10) {
                this.startTime = j10;
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                Intrinsics.checkNotNullParameter(ds2, "ds");
                super.updateDrawState(ds2);
                ds2.setUnderlineText(false);
                Context context = this.this$0.getContext();
                if (context != null) {
                    ds2.setColor(SafeColors.color(context, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
                }
            }
        }, 0, string2.length(), 33);
        getViewBinding().tvMobileNumberDisclaimer.setText(TextUtils.concat(string, " ", spannableString));
        getViewBinding().tvMobileNumberDisclaimer.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void setViewBinding(FragmentMobileNumberInputBinding fragmentMobileNumberInputBinding) {
        Intrinsics.checkNotNullParameter(fragmentMobileNumberInputBinding, "<set-?>");
        this.viewBinding = fragmentMobileNumberInputBinding;
    }

    public final void setViewModel(DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel) {
        this.viewModel = dcEmiMobileNumberEligibilityCheckViewModel;
    }
}
