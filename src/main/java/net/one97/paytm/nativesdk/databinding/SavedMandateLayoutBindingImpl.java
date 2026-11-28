package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.bank_mandate.viewModel.SavedMandateViewModel;
import net.one97.paytm.nativesdk.widget.CustomMultipleLineTextView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedMandateLayoutBindingImpl extends SavedMandateLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(12);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"bank_e_mandate_auth_using_view", "button_pay_container"}, new int[]{1, 2}, new int[]{R.layout.bank_e_mandate_auth_using_view, R.layout.button_pay_container});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rb_bank_name, 3);
        sparseIntArray.put(R.id.txt_account, 4);
        sparseIntArray.put(R.id.llCheckBalanceContainer, 5);
        sparseIntArray.put(R.id.tvCheckBalance, 6);
        sparseIntArray.put(R.id.tvFetchingBalance, 7);
        sparseIntArray.put(R.id.ltv_loading_checkbalance, 8);
        sparseIntArray.put(R.id.tvInsufficientBalance, 9);
        sparseIntArray.put(R.id.iv_saved_mandate_bank, 10);
        sparseIntArray.put(R.id.rb_check, 11);
    }

    public SavedMandateLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
    }

    private boolean onChangeIncludeAuthUsingViewSaved(BankEMandateAuthUsingViewBinding bankEMandateAuthUsingViewBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeModel(SavedMandateViewModel savedMandateViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeSvdMandatePayButton(ButtonPayContainerBinding buttonPayContainerBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
        VI3TfJlk.executeBindingsOn(this.includeAuthUsingViewSaved);
        VI3TfJlk.executeBindingsOn(this.svdMandatePayButton);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.includeAuthUsingViewSaved.hasPendingBindings() || this.svdMandatePayButton.hasPendingBindings();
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
        this.includeAuthUsingViewSaved.invalidateAll();
        this.svdMandatePayButton.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeModel((SavedMandateViewModel) obj, i11);
        }
        if (i10 == 1) {
            return onChangeSvdMandatePayButton((ButtonPayContainerBinding) obj, i11);
        }
        if (i10 != 2) {
            return false;
        }
        return onChangeIncludeAuthUsingViewSaved((BankEMandateAuthUsingViewBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.includeAuthUsingViewSaved.setLifecycleOwner(rkdvoZ);
        this.svdMandatePayButton.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.paytm.nativesdk.databinding.SavedMandateLayoutBinding
    public void setModel(SavedMandateViewModel savedMandateViewModel) {
        this.mModel = savedMandateViewModel;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.model == i10) {
            setModel((SavedMandateViewModel) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((View) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.SavedMandateLayoutBinding
    public void setView(View view) {
        this.mView = view;
    }

    private SavedMandateLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 3, (ConstraintLayout) objArr[0], (BankEMandateAuthUsingViewBinding) objArr[1], (ImageView) objArr[10], (LinearLayout) objArr[5], (LottieAnimationView) objArr[8], (CustomMultipleLineTextView) objArr[3], (RadioButton) objArr[11], (ButtonPayContainerBinding) objArr[2], (RoboTextView) objArr[6], (TextView) objArr[7], (TextView) objArr[9], (RoboTextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.clMainSavedMandate.setTag(null);
        setContainedBinding(this.includeAuthUsingViewSaved);
        setContainedBinding(this.svdMandatePayButton);
        setRootTag(view);
        invalidateAll();
    }
}
