package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.design.element.PaytmBrandBandView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.InfiniteGridCustomRecyclerview;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfLytTabbed1FragmentBindingImpl extends SfLytTabbed1FragmentBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final TextView mboundView2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.viewName, 3);
        sparseIntArray.put(R.id.filter_container, 4);
        sparseIntArray.put(R.id.grid_tabs_container_frame, 5);
        sparseIntArray.put(R.id.grid_tabs_container, 6);
        sparseIntArray.put(R.id.mainProgressBar, 7);
        sparseIntArray.put(R.id.progressLoader, 8);
        sparseIntArray.put(R.id.tv, 9);
        sparseIntArray.put(R.id.tab1_cta, 10);
        sparseIntArray.put(R.id.tab1_cta_tv, 11);
        sparseIntArray.put(R.id.noNetworkLL, 12);
        sparseIntArray.put(R.id.iv_no_internet, 13);
        sparseIntArray.put(R.id.retryButton, 14);
        sparseIntArray.put(R.id.retryIcon, 15);
        sparseIntArray.put(R.id.retryText, 16);
        sparseIntArray.put(R.id.noResultAvailableLL, 17);
        sparseIntArray.put(R.id.iv_no_data, 18);
        sparseIntArray.put(R.id.accBlueStrip, 19);
    }

    public SfLytTabbed1FragmentBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 20, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CustomAction customAction = this.mCustomAction;
        if ((j10 & 3) != 0) {
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.mboundView2, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.noNwText, customAction);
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

    @Override // net.one97.storefront.databinding.SfLytTabbed1FragmentBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private SfLytTabbed1FragmentBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (PaytmBrandBandView) objArr[19], (RecyclerView) objArr[4], (InfiniteGridCustomRecyclerview) objArr[6], (FrameLayout) objArr[5], (SFBaseImageView) objArr[18], (SFBaseImageView) objArr[13], (ProgressBar) objArr[7], (LinearLayout) objArr[12], (TextView) objArr[1], (LinearLayout) objArr[17], (LottieAnimationView) objArr[8], (LinearLayout) objArr[14], (SFBaseImageView) objArr[15], (TextView) objArr[16], (LinearLayout) objArr[10], (TextView) objArr[11], (TextView) objArr[9], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.mboundView2 = textView;
        textView.setTag(null);
        this.noNwText.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
