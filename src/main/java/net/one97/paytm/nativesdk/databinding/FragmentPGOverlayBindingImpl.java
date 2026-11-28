package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.paymethods.views.fragments.DigitCounter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FragmentPGOverlayBindingImpl extends FragmentPGOverlayBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ltv_loading, 1);
        sparseIntArray.put(R.id.iv_back_button, 2);
        sparseIntArray.put(R.id.iv_merchant_logo, 3);
        sparseIntArray.put(R.id.tv_merchant_name, 4);
        sparseIntArray.put(R.id.ll_final_amount, 5);
        sparseIntArray.put(R.id.tv_rupee_symbol, 6);
        sparseIntArray.put(R.id.tv_final_amount, 7);
        sparseIntArray.put(R.id.tv_initial_amount, 8);
        sparseIntArray.put(R.id.iv_strike_line, 9);
        sparseIntArray.put(R.id.tv_edit_amount, 10);
        sparseIntArray.put(R.id.cl_parent_container, 11);
        sparseIntArray.put(R.id.bottom_sheet, 12);
        sparseIntArray.put(R.id.rl_offer_strip, 13);
        sparseIntArray.put(R.id.tv_storecash_redeem_text, 14);
        sparseIntArray.put(R.id.fragment_container_cashier, 15);
        sparseIntArray.put(R.id.lavLoader, 16);
        sparseIntArray.put(R.id.bottomll, 17);
        sparseIntArray.put(R.id.cl_bank_offers, 18);
        sparseIntArray.put(R.id.ProceedPayButton, 19);
        sparseIntArray.put(R.id.fl_grid_bottomsheet_overlay, 20);
        sparseIntArray.put(R.id.btnProceedOfferList, 21);
    }

    public FragmentPGOverlayBindingImpl(XbU7b xbU7b, View view) {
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

    private FragmentPGOverlayBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (InstrumentProceedButton) objArr[19], (ConstraintLayout) objArr[12], (LinearLayout) objArr[17], (Button) objArr[21], (ComposeView) objArr[18], (CoordinatorLayout) objArr[11], (FrameLayout) objArr[20], (FrameLayout) objArr[15], (ImageView) objArr[2], (ImageView) objArr[3], (View) objArr[9], (LottieAnimationView) objArr[16], (LinearLayout) objArr[5], (LottieAnimationView) objArr[1], (RelativeLayout) objArr[13], (TextView) objArr[10], (DigitCounter) objArr[7], (TextView) objArr[8], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[14]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
