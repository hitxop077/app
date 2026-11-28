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
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.emiSubvention.views.EmiOrderDetailsView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SingleEmiDetailsBindingImpl extends SingleEmiDetailsBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rb_emi, 1);
        sparseIntArray.put(R.id.emi_info_ll, 2);
        sparseIntArray.put(R.id.txt_months, 3);
        sparseIntArray.put(R.id.txt_emi, 4);
        sparseIntArray.put(R.id.txt_percentage, 5);
        sparseIntArray.put(R.id.txt_total, 6);
        sparseIntArray.put(R.id.openOrderDetail, 7);
        sparseIntArray.put(R.id.totalCashback, 8);
        sparseIntArray.put(R.id.ivCashbackArrow, 9);
        sparseIntArray.put(R.id.emiOrderDetailView, 10);
    }

    public SingleEmiDetailsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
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

    private SingleEmiDetailsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (LinearLayout) objArr[2], (EmiOrderDetailsView) objArr[10], (ImageView) objArr[9], (LinearLayout) objArr[7], (RadioButton) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[8], (RoboTextView) objArr[4], (RoboTextView) objArr[3], (RoboTextView) objArr[5], (RoboTextView) objArr[6]);
        this.mDirtyFlags = -1L;
        this.toplayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
