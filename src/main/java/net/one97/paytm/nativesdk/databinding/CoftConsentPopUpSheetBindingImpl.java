package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CoftConsentPopUpSheetBindingImpl extends CoftConsentPopUpSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final NestedScrollView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_lady_icon, 1);
        sparseIntArray.put(R.id.iv_cross_logo, 2);
        sparseIntArray.put(R.id.tv_save_card_title, 3);
        sparseIntArray.put(R.id.iv_faster_checkout_icon, 4);
        sparseIntArray.put(R.id.tv_faster_checkout_subtitle, 5);
        sparseIntArray.put(R.id.tv_faster_checkout_demo, 6);
        sparseIntArray.put(R.id.iv_thumbs_up_icon, 7);
        sparseIntArray.put(R.id.tv_thumbs_up_subtitle, 8);
        sparseIntArray.put(R.id.tv_avoid_hassle_demo, 9);
        sparseIntArray.put(R.id.iv_safe_and_secure_icon, 10);
        sparseIntArray.put(R.id.tv_safe_and_secure_subtitle, 11);
        sparseIntArray.put(R.id.tv_safe_and_secure_demo, 12);
        sparseIntArray.put(R.id.bt_agree_proceed_to_pay, 13);
        sparseIntArray.put(R.id.bt_i_do_it_later, 14);
    }

    public CoftConsentPopUpSheetBindingImpl(XbU7b xbU7b, View view) {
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

    private CoftConsentPopUpSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Button) objArr[13], (Button) objArr[14], (ImageView) objArr[2], (ImageView) objArr[4], (ImageView) objArr[1], (ImageView) objArr[10], (ImageView) objArr[7], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[12], (TextView) objArr[11], (TextView) objArr[3], (TextView) objArr[8]);
        this.mDirtyFlags = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.mboundView0 = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
