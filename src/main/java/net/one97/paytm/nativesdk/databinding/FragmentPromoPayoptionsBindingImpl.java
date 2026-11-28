package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FragmentPromoPayoptionsBindingImpl extends FragmentPromoPayoptionsBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_bs_title, 1);
        sparseIntArray.put(R.id.img_cancel, 2);
        sparseIntArray.put(R.id.tvOfferText, 3);
        sparseIntArray.put(R.id.promo_scroll_view, 4);
        sparseIntArray.put(R.id.rv_promo_pay_options, 5);
        sparseIntArray.put(R.id.ltv_loading_config, 6);
        sparseIntArray.put(R.id.no_paymode_available, 7);
        sparseIntArray.put(R.id.llApplyOfferContainer, 8);
        sparseIntArray.put(R.id.llApplyOffer, 9);
        sparseIntArray.put(R.id.tvApplyOffer, 10);
        sparseIntArray.put(R.id.ltv_loading, 11);
        sparseIntArray.put(R.id.bottomSeparator1, 12);
        sparseIntArray.put(R.id.bottomSeparator2, 13);
        sparseIntArray.put(R.id.disableClickView, 14);
    }

    public FragmentPromoPayoptionsBindingImpl(XbU7b xbU7b, View view) {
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

    private FragmentPromoPayoptionsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[12], (View) objArr[13], (FrameLayout) objArr[14], (ImageView) objArr[2], (LinearLayout) objArr[9], (LinearLayout) objArr[8], (LottieAnimationView) objArr[11], (LottieAnimationView) objArr[6], (TextView) objArr[7], (NestedScrollView) objArr[4], (RelativeLayout) objArr[0], (RecyclerView) objArr[5], (TextView) objArr[10], (TextView) objArr[1], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.rootContainer.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
