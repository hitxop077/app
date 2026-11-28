package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet;
import net.one97.paytm.nativesdk.instruments.savedCard.view.CvvLessKnowMoreView;
import net.one97.paytm.nativesdk.widget.CustomRadioButton;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ItemSavedCardInEmiBindingImpl extends ItemSavedCardInEmiBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ccCardDetails, 1);
        sparseIntArray.put(R.id.bank_logo_container, 2);
        sparseIntArray.put(R.id.ivBankIcon, 3);
        sparseIntArray.put(R.id.tvSavedCardNumber, 4);
        sparseIntArray.put(R.id.ivSavedCardLogo, 5);
        sparseIntArray.put(R.id.tvSavedBankName, 6);
        sparseIntArray.put(R.id.tv_cvv_less_text_emi, 7);
        sparseIntArray.put(R.id.cvvExpiryNotRequiredNote, 8);
        sparseIntArray.put(R.id.tvCvvExpiryNote, 9);
        sparseIntArray.put(R.id.tvNote, 10);
        sparseIntArray.put(R.id.rbSavedCardNumber, 11);
        sparseIntArray.put(R.id.ivArrowIcon, 12);
        sparseIntArray.put(R.id.tvConvFeeApplyLabel, 13);
        sparseIntArray.put(R.id.cvvLessKnowMore, 14);
        sparseIntArray.put(R.id.emiPlanDetailsView, 15);
        sparseIntArray.put(R.id.unselectedCardClickReceiver, 16);
        sparseIntArray.put(R.id.lineEndLine, 17);
    }

    public ItemSavedCardInEmiBindingImpl(XbU7b xbU7b, View view) {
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

    private ItemSavedCardInEmiBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (FrameLayout) objArr[2], (ConstraintLayout) objArr[1], (FrameLayout) objArr[8], (CvvLessKnowMoreView) objArr[14], (EmiDetailsBottomSheet) objArr[15], (ImageView) objArr[12], (ImageView) objArr[3], (ImageView) objArr[5], (View) objArr[17], (CustomRadioButton) objArr[11], (TextView) objArr[13], (RoboTextView) objArr[9], (RoboTextView) objArr[7], (RoboTextView) objArr[10], (RoboTextView) objArr[6], (RoboTextView) objArr[4], (View) objArr[16]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
