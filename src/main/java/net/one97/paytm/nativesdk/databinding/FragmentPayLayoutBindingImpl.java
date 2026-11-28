package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FragmentPayLayoutBindingImpl extends FragmentPayLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(4);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"dialog_payment_web_progress_native"}, new int[]{1}, new int[]{R.layout.dialog_payment_web_progress_native});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.wv_payment, 2);
        sparseIntArray.put(R.id.payment_load_indicator, 3);
    }

    public FragmentPayLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    private boolean onChangeDialogWebProgressFragmentPay(DialogPaymentWebProgressNativeBinding dialogPaymentWebProgressNativeBinding, int i10) {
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
        VI3TfJlk.executeBindingsOn(this.dialogWebProgressFragmentPay);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.dialogWebProgressFragmentPay.hasPendingBindings();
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
        this.dialogWebProgressFragmentPay.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeDialogWebProgressFragmentPay((DialogPaymentWebProgressNativeBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.dialogWebProgressFragmentPay.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private FragmentPayLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (DialogPaymentWebProgressNativeBinding) objArr[1], (RelativeLayout) objArr[0], (ProgressBar) objArr[3], (WebView) objArr[2]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.dialogWebProgressFragmentPay);
        this.parentLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
