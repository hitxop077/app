package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class LayoutCurrencyConversionBindingImpl extends LayoutCurrencyConversionBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final CardView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_converted_amount_label, 1);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_converted_amount, 2);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_conversion_rate, 3);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_conversion_fee_label, 4);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_conversion_fee, 5);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_conversion_fee_desc, 6);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.guideline_1, 7);
    }

    public LayoutCurrencyConversionBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.moneytransfer.databinding.LayoutCurrencyConversionBinding
    public void setBgColor(int i10) {
        this.mBgColor = i10;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.moneytransfer.MY3jR.eLbhX59K != i10) {
            return false;
        }
        setBgColor(((Integer) obj).intValue());
        return true;
    }

    private LayoutCurrencyConversionBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Guideline) objArr[7], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
