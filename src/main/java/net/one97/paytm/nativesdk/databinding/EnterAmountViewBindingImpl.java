package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentsToolbar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EnterAmountViewBindingImpl extends EnterAmountViewBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(14);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"dialog_payment_web_progress_native"}, new int[]{2}, new int[]{R.layout.dialog_payment_web_progress_native});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.main_layout, 3);
        sparseIntArray.put(R.id.main_toolbar, 4);
        sparseIntArray.put(R.id.enter_amt_txt, 5);
        sparseIntArray.put(R.id.amt_view, 6);
        sparseIntArray.put(R.id.rupee_symbol, 7);
        sparseIntArray.put(R.id.amt_value, 8);
        sparseIntArray.put(R.id.amt_error, 9);
        sparseIntArray.put(R.id.button_container, 10);
        sparseIntArray.put(R.id.proceedText, 11);
        sparseIntArray.put(R.id.ltv_loading1, 12);
        sparseIntArray.put(R.id.progress_loading, 13);
    }

    public EnterAmountViewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 14, sIncludes, sViewsWithIds));
    }

    private boolean onChangeDialogWebProgressEnterAmount(DialogPaymentWebProgressNativeBinding dialogPaymentWebProgressNativeBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
        VI3TfJlk.executeBindingsOn(this.dialogWebProgressEnterAmount);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.dialogWebProgressEnterAmount.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        this.dialogWebProgressEnterAmount.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeDialogWebProgressEnterAmount((DialogPaymentWebProgressNativeBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.dialogWebProgressEnterAmount.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private EnterAmountViewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (TextView) objArr[9], (EditText) objArr[8], (View) objArr[6], (View) objArr[10], (DialogPaymentWebProgressNativeBinding) objArr[2], (TextView) objArr[5], (RelativeLayout) objArr[1], (LottieAnimationView) objArr[12], (ConstraintLayout) objArr[3], (CustomInstrumentsToolbar) objArr[4], (TextView) objArr[11], (LottieAnimationView) objArr[13], (TextView) objArr[7]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.dialogWebProgressEnterAmount);
        this.loaderContainer.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
