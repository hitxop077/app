package net.one97.paytm.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.R;
import net.one97.paytm.common.views.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ActivityThreepwebViewBindingImpl extends ActivityThreepwebViewBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final CoordinatorLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.overlayView, 1);
        sparseIntArray.put(R.id.chromeColumn, 2);
        sparseIntArray.put(R.id.headerBar, 3);
        sparseIntArray.put(R.id.backButton, 4);
        sparseIntArray.put(R.id.forwardButton, 5);
        sparseIntArray.put(R.id.closeButton, 6);
        sparseIntArray.put(R.id.refreshButton, 7);
        sparseIntArray.put(R.id.urlPlaceholder, 8);
        sparseIntArray.put(R.id.webView, 9);
        sparseIntArray.put(R.id.bottomSheetContent, 10);
        sparseIntArray.put(R.id.footerHeader, 11);
        sparseIntArray.put(R.id.brandLogo, 12);
        sparseIntArray.put(R.id.headerTextColumn, 13);
        sparseIntArray.put(R.id.productName, 14);
        sparseIntArray.put(R.id.couponCodell, 15);
        sparseIntArray.put(R.id.voucherCode, 16);
        sparseIntArray.put(R.id.copyButton, 17);
        sparseIntArray.put(R.id.arrowButton, 18);
        sparseIntArray.put(R.id.footerShimmer, 19);
        sparseIntArray.put(R.id.shimmer_ll, 20);
        sparseIntArray.put(R.id.sheetPanel, 21);
        sparseIntArray.put(R.id.sheetScrollView, 22);
        sparseIntArray.put(R.id.sheetBody, 23);
        sparseIntArray.put(R.id.howToRedeemTvll, 24);
        sparseIntArray.put(R.id.howToRedeemHeaderCl, 25);
        sparseIntArray.put(R.id.howToRedeemHeadingTv, 26);
        sparseIntArray.put(R.id.howToRedeemCloseIv, 27);
        sparseIntArray.put(R.id.howToRedeemStepsContainer, 28);
        sparseIntArray.put(R.id.howToRedeemTv, 29);
        sparseIntArray.put(R.id.termsAndConditionsLL, 30);
        sparseIntArray.put(R.id.termsAndConditionsCl, 31);
        sparseIntArray.put(R.id.termsAndConditionsHeadingTv, 32);
        sparseIntArray.put(R.id.termsAndConditionsCloseIv, 33);
        sparseIntArray.put(R.id.termsAndConditionsTv, 34);
        sparseIntArray.put(R.id.copyCodeCta, 35);
        sparseIntArray.put(R.id.copyCodeCtaIcon, 36);
        sparseIntArray.put(R.id.copyCodeCtaLabel, 37);
    }

    public ActivityThreepwebViewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 38, sIncludes, sViewsWithIds));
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

    private ActivityThreepwebViewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[18], (ImageView) objArr[4], (ConstraintLayout) objArr[10], (ImageView) objArr[12], (LinearLayout) objArr[2], (ImageView) objArr[6], (ImageView) objArr[17], (LinearLayout) objArr[35], (ImageView) objArr[36], (TextView) objArr[37], (LinearLayout) objArr[15], (ConstraintLayout) objArr[11], (ShimmerFrameLayout) objArr[19], (ImageView) objArr[5], (ConstraintLayout) objArr[3], (LinearLayout) objArr[13], (ImageView) objArr[27], (ConstraintLayout) objArr[25], (TextView) objArr[26], (LinearLayout) objArr[28], (TextView) objArr[29], (LinearLayout) objArr[24], (View) objArr[1], (TextView) objArr[14], (ImageView) objArr[7], (LinearLayout) objArr[23], (LinearLayout) objArr[21], (NestedScrollView) objArr[22], (LinearLayout) objArr[20], (ConstraintLayout) objArr[31], (ImageView) objArr[33], (TextView) objArr[32], (LinearLayout) objArr[30], (TextView) objArr[34], (TextView) objArr[8], (TextView) objArr[16], (WebView) objArr[9]);
        this.mDirtyFlags = -1L;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.mboundView0 = coordinatorLayout;
        coordinatorLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
