package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ItemEmiItemWiseListBindingImpl extends ItemEmiItemWiseListBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final CardView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tvItemName, 1);
        sparseIntArray.put(R.id.tvSubventionEmiLabel, 2);
        sparseIntArray.put(R.id.tvStandardEmiLabel, 3);
        sparseIntArray.put(R.id.tvLabelPrice, 4);
        sparseIntArray.put(R.id.tvPrice, 5);
        sparseIntArray.put(R.id.tvLabelEmiDiscount, 6);
        sparseIntArray.put(R.id.tvEmiDiscount, 7);
        sparseIntArray.put(R.id.tvLabelEmiCashback, 8);
        sparseIntArray.put(R.id.tvEmiCashback, 9);
        sparseIntArray.put(R.id.tvLabelAdditionalDiscount, 10);
        sparseIntArray.put(R.id.tvAdditionalDiscount, 11);
        sparseIntArray.put(R.id.tvLabelAdditionalCashback, 12);
        sparseIntArray.put(R.id.tvAdditionalCashback, 13);
        sparseIntArray.put(R.id.separator2, 14);
        sparseIntArray.put(R.id.tvLabelEffectivePriceNew, 15);
        sparseIntArray.put(R.id.tvPayableAmountNew, 16);
        sparseIntArray.put(R.id.loanBreakupCollapsibleView, 17);
    }

    public ItemEmiItemWiseListBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 18, sIncludes, sViewsWithIds));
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

    private ItemEmiItemWiseListBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[17], (View) objArr[14], (TextView) objArr[13], (TextView) objArr[11], (TextView) objArr[9], (TextView) objArr[7], (AppCompatTextView) objArr[1], (TextView) objArr[12], (TextView) objArr[10], (TextView) objArr[15], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[16], (TextView) objArr[5], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
