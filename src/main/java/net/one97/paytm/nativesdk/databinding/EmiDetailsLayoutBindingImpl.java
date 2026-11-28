package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiProceedButton;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiDetailsLayoutBindingImpl extends EmiDetailsLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(13);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"layout_result_not_found"}, new int[]{2}, new int[]{R.layout.layout_result_not_found});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_title_emi_plan, 3);
        sparseIntArray.put(R.id.ivBankLogo, 4);
        sparseIntArray.put(R.id.tv_choose_monthly, 5);
        sparseIntArray.put(R.id.tvErrorMessage, 6);
        sparseIntArray.put(R.id.tvRetry, 7);
        sparseIntArray.put(R.id.emiPlanFetchProgress, 8);
        sparseIntArray.put(R.id.rv_emi, 9);
        sparseIntArray.put(R.id.emiBottomSheetLoanBreakupView, 10);
        sparseIntArray.put(R.id.tvKfsText2, 11);
        sparseIntArray.put(R.id.emiProceedButton, 12);
    }

    public EmiDetailsLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
    }

    private boolean onChangeListEmptyLayoutContainer(LayoutResultNotFoundBinding layoutResultNotFoundBinding, int i10) {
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
        VI3TfJlk.executeBindingsOn(this.listEmptyLayoutContainer);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.listEmptyLayoutContainer.hasPendingBindings();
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
        this.listEmptyLayoutContainer.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeListEmptyLayoutContainer((LayoutResultNotFoundBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.listEmptyLayoutContainer.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private EmiDetailsLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (LoanBreakupView) objArr[10], (ProgressBar) objArr[8], (EmiProceedButton) objArr[12], (ImageView) objArr[4], (LayoutResultNotFoundBinding) objArr[2], (ConstraintLayout) objArr[1], (NestedScrollView) objArr[0], (RecyclerView) objArr[9], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[11], (TextView) objArr[7], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.listEmptyLayoutContainer);
        this.minHeightLayout.setTag(null);
        this.nstdScroolView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
