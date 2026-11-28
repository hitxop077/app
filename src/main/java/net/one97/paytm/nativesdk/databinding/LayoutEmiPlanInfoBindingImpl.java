package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutEmiPlanInfoBindingImpl extends LayoutEmiPlanInfoBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.imgEmiCross, 1);
        sparseIntArray.put(R.id.tvLabelTotalLoanAmount, 2);
        sparseIntArray.put(R.id.tvTotalLoanAmount, 3);
        sparseIntArray.put(R.id.tvTitleTotalAmount, 4);
        sparseIntArray.put(R.id.tvTotalEmiPayableAmount, 5);
        sparseIntArray.put(R.id.tvEmiInterestRate, 6);
        sparseIntArray.put(R.id.tvChangePlan2, 7);
        sparseIntArray.put(R.id.tvTitleEmiGratification, 8);
        sparseIntArray.put(R.id.tvEmiGratification, 9);
        sparseIntArray.put(R.id.tvTitleAdditionalCashback, 10);
        sparseIntArray.put(R.id.tvAdditionalCashback, 11);
        sparseIntArray.put(R.id.tvLabelEffectivePrice, 12);
        sparseIntArray.put(R.id.tvEffectivePrice, 13);
    }

    public LayoutEmiPlanInfoBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 14, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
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
            this.mDirtyFlags = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private LayoutEmiPlanInfoBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[1], (TextView) objArr[11], (TextView) objArr[7], (TextView) objArr[13], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[12], (TextView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[10], (TextView) objArr[8], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.tvSelectedEmiPlanDetailsContainer.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
