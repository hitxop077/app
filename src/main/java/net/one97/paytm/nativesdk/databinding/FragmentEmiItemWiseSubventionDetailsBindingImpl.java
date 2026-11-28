package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FragmentEmiItemWiseSubventionDetailsBindingImpl extends FragmentEmiItemWiseSubventionDetailsBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.main_layout, 1);
        sparseIntArray.put(R.id.gl_left, 2);
        sparseIntArray.put(R.id.gl_right, 3);
        sparseIntArray.put(R.id.imgCancel, 4);
        sparseIntArray.put(R.id.tvHeading, 5);
        sparseIntArray.put(R.id.rvItemWiseList, 6);
        sparseIntArray.put(R.id.loanDetailsContainer, 7);
        sparseIntArray.put(R.id.tvLoanAmountLabel, 8);
        sparseIntArray.put(R.id.tvLoanAmount, 9);
        sparseIntArray.put(R.id.tvTotalPayableAmountLabel, 10);
        sparseIntArray.put(R.id.tvTotalPayableAmount, 11);
        sparseIntArray.put(R.id.tvInterestRateDetails, 12);
        sparseIntArray.put(R.id.line1, 13);
        sparseIntArray.put(R.id.tvFinalEffectivePriceEmiLable, 14);
        sparseIntArray.put(R.id.tvFinalEffectivePriceEmi, 15);
        sparseIntArray.put(R.id.otherOfferDetailsContainer, 16);
        sparseIntArray.put(R.id.tvTotalPayableAmountOfferLable, 17);
        sparseIntArray.put(R.id.tvTotalPayableAmountOffer, 18);
        sparseIntArray.put(R.id.tvTotalEffectivePriceOfferLabel, 19);
        sparseIntArray.put(R.id.tvTotalEffectivePriceOffer, 20);
        sparseIntArray.put(R.id.spacer1, 21);
    }

    public FragmentEmiItemWiseSubventionDetailsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 22, sIncludes, sViewsWithIds));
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

    private FragmentEmiItemWiseSubventionDetailsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Guideline) objArr[2], (Guideline) objArr[3], (ImageView) objArr[4], (View) objArr[13], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[16], (RecyclerView) objArr[6], (View) objArr[21], (AppCompatTextView) objArr[15], (AppCompatTextView) objArr[14], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[12], (AppCompatTextView) objArr[9], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[20], (AppCompatTextView) objArr[19], (AppCompatTextView) objArr[11], (AppCompatTextView) objArr[10], (AppCompatTextView) objArr[18], (AppCompatTextView) objArr[17]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
