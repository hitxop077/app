package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiOrderDetailRowBindingImpl extends EmiOrderDetailRowBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tvItemValue, 1);
        sparseIntArray.put(R.id.tvTotalInterest, 2);
        sparseIntArray.put(R.id.tvChargeByBank, 3);
        sparseIntArray.put(R.id.pgEmiCashbackRoot, 4);
        sparseIntArray.put(R.id.pgEmiCashbackType, 5);
        sparseIntArray.put(R.id.pgTotalCashbackTxt, 6);
        sparseIntArray.put(R.id.pgCashbackString, 7);
        sparseIntArray.put(R.id.tvEffectivePrice, 8);
        sparseIntArray.put(R.id.pgProductPriceValue, 9);
        sparseIntArray.put(R.id.pgTotalInterestxt, 10);
        sparseIntArray.put(R.id.pgEffectivePricetxt, 11);
        sparseIntArray.put(R.id.grpTotalInterest, 12);
        sparseIntArray.put(R.id.grpItemValue, 13);
        sparseIntArray.put(R.id.grpEffectivePrice, 14);
    }

    public EmiOrderDetailRowBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 15, sIncludes, sViewsWithIds));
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

    private EmiOrderDetailRowBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Group) objArr[14], (Group) objArr[13], (Group) objArr[12], (TextView) objArr[7], (TextView) objArr[11], (LinearLayout) objArr[4], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[10], (TextView) objArr[3], (TextView) objArr[8], (TextView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
