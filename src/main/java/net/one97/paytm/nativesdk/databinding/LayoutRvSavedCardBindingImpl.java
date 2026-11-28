package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutRvSavedCardBindingImpl extends LayoutRvSavedCardBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.lyt_outer_container, 1);
        sparseIntArray.put(R.id.bank_logo_container, 2);
        sparseIntArray.put(R.id.bank_logo_card, 3);
        sparseIntArray.put(R.id.iv_bank_icon, 4);
        sparseIntArray.put(R.id.txt_card_name, 5);
        sparseIntArray.put(R.id.iv_saved_card_issuer, 6);
        sparseIntArray.put(R.id.txt_new_card, 7);
        sparseIntArray.put(R.id.tv_bank_name, 8);
        sparseIntArray.put(R.id.visa_enabled_msg, 9);
        sparseIntArray.put(R.id.txv_secure_now, 10);
        sparseIntArray.put(R.id.txv_coft_status, 11);
        sparseIntArray.put(R.id.txv_coft_status_saved, 12);
        sparseIntArray.put(R.id.txv_loader, 13);
        sparseIntArray.put(R.id.ltv_loadingg, 14);
        sparseIntArray.put(R.id.saved_card_remove_menu, 15);
    }

    public LayoutRvSavedCardBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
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

    private LayoutRvSavedCardBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (CardView) objArr[3], (FrameLayout) objArr[2], (ImageView) objArr[4], (ImageView) objArr[6], (LottieAnimationView) objArr[14], (RelativeLayout) objArr[1], (ImageView) objArr[15], (RoboTextView) objArr[8], (RoboTextView) objArr[5], (RoboTextView) objArr[7], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[13], (TextView) objArr[10], (RoboTextView) objArr[9]);
        this.mDirtyFlags = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
