package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.customviews.OrFeesAndOfferView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class DialogDebitcardTransactionBindingImpl extends DialogDebitcardTransactionBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final NestedScrollView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tvTitle, 1);
        sparseIntArray.put(R.id.ivClose, 2);
        sparseIntArray.put(R.id.tvPromoCode, 3);
        sparseIntArray.put(R.id.savedCardAndOtherContainer, 4);
        sparseIntArray.put(R.id.savedCardContainer, 5);
        sparseIntArray.put(R.id.platformFeeView, 6);
        sparseIntArray.put(R.id.llPaySecurely, 7);
        sparseIntArray.put(R.id.paySecurelyHolder, 8);
        sparseIntArray.put(R.id.paysecurely, 9);
        sparseIntArray.put(R.id.ltv_loading, 10);
        sparseIntArray.put(R.id.separator, 11);
        sparseIntArray.put(R.id.otherPayModes, 12);
        sparseIntArray.put(R.id.tvPayOtherModeText, 13);
        sparseIntArray.put(R.id.tvPayOtherModeSubText, 14);
        sparseIntArray.put(R.id.ivRightArrow, 15);
        sparseIntArray.put(R.id.ltv_loading1, 16);
        sparseIntArray.put(R.id.bottomSeparator1, 17);
        sparseIntArray.put(R.id.disableClickView, 18);
    }

    public DialogDebitcardTransactionBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 19, sIncludes, sViewsWithIds));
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

    private DialogDebitcardTransactionBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[17], (FrameLayout) objArr[18], (ImageView) objArr[2], (ImageView) objArr[15], (RelativeLayout) objArr[7], (LottieAnimationView) objArr[10], (LottieAnimationView) objArr[16], (ConstraintLayout) objArr[12], (LinearLayout) objArr[8], (TextView) objArr[9], (OrFeesAndOfferView) objArr[6], (LinearLayout) objArr[4], (LinearLayout) objArr[5], (View) objArr[11], (TextView) objArr[14], (TextView) objArr[13], (TextView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.mboundView0 = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
