package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceView;
import net.one97.paytm.nativesdk.widget.BreakLineTextView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class VhPromoSavedCardItemBindingImpl extends VhPromoSavedCardItemBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.savedCardContainer, 1);
        sparseIntArray.put(R.id.rb_saved_card_label, 2);
        sparseIntArray.put(R.id.logo_bottom_base_view, 3);
        sparseIntArray.put(R.id.tvSavedCardTitle, 4);
        sparseIntArray.put(R.id.llCardIconHolder, 5);
        sparseIntArray.put(R.id.ivBhimUpi, 6);
        sparseIntArray.put(R.id.ivSavedCard, 7);
        sparseIntArray.put(R.id.icUpiCCLogo, 8);
        sparseIntArray.put(R.id.tv_ppbl_fetch, 9);
        sparseIntArray.put(R.id.tv_saved_card_number, 10);
        sparseIntArray.put(R.id.ivBankLogo, 11);
        sparseIntArray.put(R.id.tvAvailableWalletBalance, 12);
        sparseIntArray.put(R.id.upiBalanceView, 13);
        sparseIntArray.put(R.id.coFTNote, 14);
        sparseIntArray.put(R.id.tvCoFTNote, 15);
        sparseIntArray.put(R.id.ivEmiIcon, 16);
        sparseIntArray.put(R.id.tvEmiText, 17);
        sparseIntArray.put(R.id.promoErrorAnchor, 18);
        sparseIntArray.put(R.id.tvPromoError, 19);
        sparseIntArray.put(R.id.tv_wallet_error_message, 20);
        sparseIntArray.put(R.id.rl_wallet_error, 21);
        sparseIntArray.put(R.id.tv_wallet_error, 22);
        sparseIntArray.put(R.id.interactionBlocker, 23);
    }

    public VhPromoSavedCardItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 24, sIncludes, sViewsWithIds));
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

    private VhPromoSavedCardItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (FrameLayout) objArr[14], (ImageView) objArr[8], (View) objArr[23], (ImageView) objArr[11], (ImageView) objArr[6], (ImageView) objArr[16], (ImageView) objArr[7], (LinearLayout) objArr[5], (View) objArr[3], (Barrier) objArr[18], (RadioButton) objArr[2], (RelativeLayout) objArr[21], (ConstraintLayout) objArr[1], (TextView) objArr[12], (RoboTextView) objArr[15], (TextView) objArr[17], (TextView) objArr[9], (TextView) objArr[19], (TextView) objArr[10], (BreakLineTextView) objArr[4], (TextView) objArr[22], (TextView) objArr[20], (UpiBalanceView) objArr[13]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
