package net.one97.paytm.nativesdk.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.GU39Hcg;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.VI3TfJlk;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import cozkde5.W7Cnq5;
import cozkde5.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.BindingAdaptersKt;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.viewmodel.DcEmiMobileNumberEligibilityCheckViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FragmentMobileNumberInputBindingImpl extends FragmentMobileNumberInputBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private GU39Hcg etMobileNumberandroidTextAttrChanged;
    private long mDirtyFlags;
    private OnClickListenerImpl mViewModelCheckEligibilityAndroidViewViewOnClickListener;
    private OnClickListenerImpl1 mViewModelCloseAndroidViewViewOnClickListener;
    private OnTextChangedImpl mViewModelOnTextChangedAndroidxDatabindingAdaptersTextViewBindingAdapterOnTextChanged;
    private final ScrollView mboundView0;

    /* JADX INFO: compiled from: Obfuscated */
    public static class OnClickListenerImpl implements View.OnClickListener {
        private DcEmiMobileNumberEligibilityCheckViewModel value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.checkEligibility(view);
        }

        public OnClickListenerImpl setValue(DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel) {
            this.value = dcEmiMobileNumberEligibilityCheckViewModel;
            if (dcEmiMobileNumberEligibilityCheckViewModel == null) {
                return null;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class OnClickListenerImpl1 implements View.OnClickListener {
        private DcEmiMobileNumberEligibilityCheckViewModel value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.close(view);
        }

        public OnClickListenerImpl1 setValue(DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel) {
            this.value = dcEmiMobileNumberEligibilityCheckViewModel;
            if (dcEmiMobileNumberEligibilityCheckViewModel == null) {
                return null;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class OnTextChangedImpl implements XbU7b.LNd998w {
        private DcEmiMobileNumberEligibilityCheckViewModel value;

        @Override // cozkde5.XbU7b.LNd998w
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            this.value.onTextChanged(charSequence, i10, i11, i12);
        }

        public OnTextChangedImpl setValue(DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel) {
            this.value = dcEmiMobileNumberEligibilityCheckViewModel;
            if (dcEmiMobileNumberEligibilityCheckViewModel == null) {
                return null;
            }
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tvHeading, 6);
        sparseIntArray.put(R.id.tvMobileNumberDisclaimer, 7);
    }

    public FragmentMobileNumberInputBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelError(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelLoadingState(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelMobileNumberOF(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        String str;
        OnClickListenerImpl onClickListenerImpl;
        OnClickListenerImpl1 value;
        OnTextChangedImpl value2;
        String str2;
        boolean z10;
        boolean z11;
        boolean z12;
        OnClickListenerImpl value3;
        ObservableBoolean loadingState;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel = this.mViewModel;
        boolean z13 = false;
        float f10 = 0.0f;
        if ((31 & j10) != 0) {
            long j14 = j10 & 25;
            if (j14 != 0) {
                if (dcEmiMobileNumberEligibilityCheckViewModel != null) {
                    OnClickListenerImpl onClickListenerImpl2 = this.mViewModelCheckEligibilityAndroidViewViewOnClickListener;
                    if (onClickListenerImpl2 == null) {
                        onClickListenerImpl2 = new OnClickListenerImpl();
                        this.mViewModelCheckEligibilityAndroidViewViewOnClickListener = onClickListenerImpl2;
                    }
                    value3 = onClickListenerImpl2.setValue(dcEmiMobileNumberEligibilityCheckViewModel);
                    loadingState = dcEmiMobileNumberEligibilityCheckViewModel.getLoadingState();
                } else {
                    value3 = null;
                    loadingState = null;
                }
                j12 = 28;
                updateRegistration(0, loadingState);
                z10 = loadingState != null ? loadingState.get() : false;
                if (j14 != 0) {
                    j10 |= z10 ? 1280L : 640L;
                }
                z12 = !z10;
                onClickListenerImpl = value3;
                f10 = z10 ? 0.5f : 1.0f;
            } else {
                j12 = 28;
                onClickListenerImpl = null;
                z10 = false;
                z12 = false;
            }
            if ((j10 & 24) == 0 || dcEmiMobileNumberEligibilityCheckViewModel == null) {
                j13 = 26;
                value = null;
                value2 = null;
            } else {
                j13 = 26;
                OnClickListenerImpl1 onClickListenerImpl1 = this.mViewModelCloseAndroidViewViewOnClickListener;
                if (onClickListenerImpl1 == null) {
                    onClickListenerImpl1 = new OnClickListenerImpl1();
                    this.mViewModelCloseAndroidViewViewOnClickListener = onClickListenerImpl1;
                }
                value = onClickListenerImpl1.setValue(dcEmiMobileNumberEligibilityCheckViewModel);
                OnTextChangedImpl onTextChangedImpl = this.mViewModelOnTextChangedAndroidxDatabindingAdaptersTextViewBindingAdapterOnTextChanged;
                if (onTextChangedImpl == null) {
                    onTextChangedImpl = new OnTextChangedImpl();
                    this.mViewModelOnTextChangedAndroidxDatabindingAdaptersTextViewBindingAdapterOnTextChanged = onTextChangedImpl;
                }
                value2 = onTextChangedImpl.setValue(dcEmiMobileNumberEligibilityCheckViewModel);
            }
            j11 = 24;
            if ((j10 & j13) == 0) {
                str2 = null;
            } else {
                JQAVH mobileNumberOF = dcEmiMobileNumberEligibilityCheckViewModel != null ? dcEmiMobileNumberEligibilityCheckViewModel.getMobileNumberOF() : null;
                updateRegistration(1, mobileNumberOF);
                if (mobileNumberOF != null) {
                    str2 = (String) mobileNumberOF.get();
                } else {
                    str2 = null;
                }
            }
            long j15 = j10 & j12;
            if (j15 != 0) {
                JQAVH error = dcEmiMobileNumberEligibilityCheckViewModel != null ? dcEmiMobileNumberEligibilityCheckViewModel.getError() : null;
                updateRegistration(2, error);
                str = error != null ? (String) error.get() : null;
                boolean zIsEmpty = TextUtils.isEmpty(str);
                if (j15 != 0) {
                    j10 |= zIsEmpty ? 64L : 32L;
                }
                boolean z14 = !zIsEmpty;
                z13 = z12;
                z11 = z14;
            } else {
                z13 = z12;
                z11 = false;
                str = null;
            }
        } else {
            j11 = 24;
            j12 = 28;
            j13 = 26;
            str = null;
            onClickListenerImpl = null;
            value = null;
            value2 = null;
            str2 = null;
            z10 = false;
            z11 = false;
        }
        if ((25 & j10) != 0) {
            this.btnProceedWithSelectedPlan.setEnabled(z13);
            W7Cnq5.eLbhX59K(this.btnProceedWithSelectedPlan, onClickListenerImpl, z13);
            BindingAdaptersKt.setLotteieAnimationController(this.lottieLoader, z10);
            if (VI3TfJlk.getBuildSdkInt() >= 11) {
                this.btnProceedWithSelectedPlan.setAlpha(f10);
            }
        }
        if ((j10 & j13) != 0) {
            XbU7b.osx7Pl0E(this.etMobileNumber, str2);
        }
        if ((j10 & j11) != 0) {
            XbU7b.dUI84(this.etMobileNumber, null, value2, null, this.etMobileNumberandroidTextAttrChanged);
            this.imgCancel.setOnClickListener(value);
        }
        if ((j10 & j12) != 0) {
            this.tilMobile.setErrorEnabled(z11);
            BindingAdaptersKt.setErrorMessage(this.tilMobile, str);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeViewModelLoadingState((ObservableBoolean) obj, i11);
        }
        if (i10 == 1) {
            return onChangeViewModelMobileNumberOF((JQAVH) obj, i11);
        }
        if (i10 != 2) {
            return false;
        }
        return onChangeViewModelError((JQAVH) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((DcEmiMobileNumberEligibilityCheckViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.FragmentMobileNumberInputBinding
    public void setViewModel(DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel) {
        this.mViewModel = dcEmiMobileNumberEligibilityCheckViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private FragmentMobileNumberInputBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 3, (Button) objArr[5], (TextInputEditText) objArr[3], (ImageView) objArr[1], (LottieAnimationView) objArr[4], (TextInputLayout) objArr[2], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[7]);
        this.etMobileNumberandroidTextAttrChanged = new GU39Hcg() { // from class: net.one97.paytm.nativesdk.databinding.FragmentMobileNumberInputBindingImpl.1
            @Override // androidx.databinding.GU39Hcg
            public void onChange() {
                JQAVH mobileNumberOF;
                String strEszJ2B0a = XbU7b.eszJ2B0a(FragmentMobileNumberInputBindingImpl.this.etMobileNumber);
                DcEmiMobileNumberEligibilityCheckViewModel dcEmiMobileNumberEligibilityCheckViewModel = FragmentMobileNumberInputBindingImpl.this.mViewModel;
                if (dcEmiMobileNumberEligibilityCheckViewModel == null || (mobileNumberOF = dcEmiMobileNumberEligibilityCheckViewModel.getMobileNumberOF()) == null) {
                    return;
                }
                mobileNumberOF.set(strEszJ2B0a);
            }
        };
        this.mDirtyFlags = -1L;
        this.btnProceedWithSelectedPlan.setTag(null);
        this.etMobileNumber.setTag(null);
        this.imgCancel.setTag(null);
        this.lottieLoader.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.tilMobile.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
