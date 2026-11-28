package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class WrongMpinBottomSheetBindingImpl extends WrongMpinBottomSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_alert, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.tv_upi_error_title, 3);
        sparseIntArray.put(R.id.tv_upi_error_subtext, 4);
        sparseIntArray.put(R.id.cl_bank_detail, 5);
        sparseIntArray.put(R.id.txv_bank_name, 6);
        sparseIntArray.put(R.id.imv_bank_logo, 7);
        sparseIntArray.put(R.id.tv_upi_error_action, 8);
        sparseIntArray.put(R.id.check_balance_error_tv, 9);
        sparseIntArray.put(R.id.txv_upi_pin_incorrect_note, 10);
        sparseIntArray.put(R.id.payButton, 11);
        sparseIntArray.put(R.id.tvPaySecurely, 12);
        sparseIntArray.put(R.id.ltv_loading, 13);
    }

    public WrongMpinBottomSheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 14, sIncludes, sViewsWithIds));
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

    private WrongMpinBottomSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[9], (ConstraintLayout) objArr[5], (ImageView) objArr[7], (ImageView) objArr[1], (AppCompatImageView) objArr[2], (LottieAnimationView) objArr[13], (RelativeLayout) objArr[11], (TextView) objArr[12], (TextView) objArr[8], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[6], (TextView) objArr[10]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
