package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiProceedButton;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.CvvLessKnowMoreView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutEmiSavedCardList2BindingImpl extends LayoutEmiSavedCardList2Binding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.loaderContainer, 1);
        sparseIntArray.put(R.id.lesclProgress, 2);
        sparseIntArray.put(R.id.clSavedCardDetail, 3);
        sparseIntArray.put(R.id.bank_logo_container, 4);
        sparseIntArray.put(R.id.ivBankLogo, 5);
        sparseIntArray.put(R.id.cardNumber, 6);
        sparseIntArray.put(R.id.ivSavedCardLogo, 7);
        sparseIntArray.put(R.id.ivArrowIcon, 8);
        sparseIntArray.put(R.id.tvBankName, 9);
        sparseIntArray.put(R.id.tvCvvLessText, 10);
        sparseIntArray.put(R.id.tvConvFeeApplyLabel, 11);
        sparseIntArray.put(R.id.cvvLessKnowMore, 12);
        sparseIntArray.put(R.id.loanBreakupView, 13);
        sparseIntArray.put(R.id.tvKfsText2, 14);
        sparseIntArray.put(R.id.emiProceedButton, 15);
        sparseIntArray.put(R.id.tvTnc, 16);
        sparseIntArray.put(R.id.view, 17);
    }

    public LayoutEmiSavedCardList2BindingImpl(XbU7b xbU7b, View view) {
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

    private LayoutEmiSavedCardList2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (FrameLayout) objArr[4], (TextView) objArr[6], (ConstraintLayout) objArr[3], (CvvLessKnowMoreView) objArr[12], (EmiProceedButton) objArr[15], (ImageView) objArr[8], (ImageView) objArr[5], (ImageView) objArr[7], (LottieAnimationView) objArr[2], (FrameLayout) objArr[1], (LoanBreakupView) objArr[13], (TextView) objArr[9], (TextView) objArr[11], (RoboTextView) objArr[10], (TextView) objArr[14], (TextView) objArr[16], (View) objArr[17]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
