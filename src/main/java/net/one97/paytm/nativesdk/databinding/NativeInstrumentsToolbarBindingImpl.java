package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.legacy.widget.Space;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.util.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NativeInstrumentsToolbarBindingImpl extends NativeInstrumentsToolbarBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cl_header_native_ins_toolbar_onus, 7);
        sparseIntArray.put(R.id.back, 8);
        sparseIntArray.put(R.id.top_layout_barrier, 9);
        sparseIntArray.put(R.id.merchant_name, 10);
        sparseIntArray.put(R.id.link_description, 11);
        sparseIntArray.put(R.id.amount_info, 12);
        sparseIntArray.put(R.id.title_toolbar, 13);
        sparseIntArray.put(R.id.total_amount, 14);
        sparseIntArray.put(R.id.cl_header_native_ins_toolbar_offus, 15);
        sparseIntArray.put(R.id.back_offus, 16);
        sparseIntArray.put(R.id.merchant_logo_bg_offus, 17);
        sparseIntArray.put(R.id.merchant_logo_offus, 18);
        sparseIntArray.put(R.id.merchant_logo_center, 19);
        sparseIntArray.put(R.id.merchant_name_offus, 20);
        sparseIntArray.put(R.id.link_description_offus, 21);
        sparseIntArray.put(R.id.shimmer_view, 22);
        sparseIntArray.put(R.id.dummy_title, 23);
        sparseIntArray.put(R.id.dummy_selection, 24);
        sparseIntArray.put(R.id.shimmer_logo_view, 25);
        sparseIntArray.put(R.id.dummy_logo, 26);
        sparseIntArray.put(R.id.tv_to_be_paid, 27);
        sparseIntArray.put(R.id.tv_to_be_paid_amount, 28);
        sparseIntArray.put(R.id.tv_recurring_amount, 29);
        sparseIntArray.put(R.id.tv_recurring_amount_value, 30);
        sparseIntArray.put(R.id.tv_recurring_frequency, 31);
        sparseIntArray.put(R.id.tv_recurring_frequency_value, 32);
    }

    public NativeInstrumentsToolbarBindingImpl(XbU7b xbU7b, View[] viewArr) {
        this(xbU7b, viewArr, VI3TfJlk.mapBindings(xbU7b, viewArr, 33, sIncludes, sViewsWithIds));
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

    private NativeInstrumentsToolbarBindingImpl(XbU7b xbU7b, View[] viewArr, Object[] objArr) {
        super(xbU7b, viewArr[0], 0, (Flow) objArr[12], (ImageView) objArr[8], (ImageView) objArr[16], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[15], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[6], (View) objArr[26], (View) objArr[24], (View) objArr[23], (TextView) objArr[11], (TextView) objArr[21], (FrameLayout) objArr[17], (View) objArr[19], (ImageView) objArr[18], (TextView) objArr[10], (TextView) objArr[20], (Barrier) objArr[2], (ShimmerFrameLayout) objArr[25], (ShimmerFrameLayout) objArr[22], (TextView) objArr[13], (TextView) objArr[3], (Space) objArr[1], (Barrier) objArr[9], (TextView) objArr[14], (TextView) objArr[29], (TextView) objArr[30], (TextView) objArr[31], (TextView) objArr[32], (TextView) objArr[4], (TextView) objArr[27], (ImageView) objArr[28], (WebView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.clHeaderNativeInsToolbar.setTag(null);
        this.clHeaderSubsInfo.setTag(null);
        this.paymentTitleBottomBarrier.setTag(null);
        this.titleToolbarOffus.setTag(null);
        this.toolbarBottomSpace.setTag(null);
        this.tvSelectPayOptionSubs.setTag(null);
        this.webLayout.setTag(null);
        setRootTag(viewArr);
        invalidateAll();
    }
}
