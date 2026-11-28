package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ProfileContainerLayoutShareBindingImpl extends ProfileContainerLayoutShareBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.profileContainer, 1);
        sparseIntArray.put(W7Cnq5.iv_left_navi_card, 2);
        sparseIntArray.put(W7Cnq5.ic_user_name_img_card, 3);
        sparseIntArray.put(W7Cnq5.ln_name_tv, 4);
        sparseIntArray.put(W7Cnq5.qrCodeImageViewBg, 5);
        sparseIntArray.put(W7Cnq5.iv_paytm_logo, 6);
        sparseIntArray.put(W7Cnq5.qrCodeImageViewShare, 7);
        sparseIntArray.put(W7Cnq5.iv_upi_id, 8);
        sparseIntArray.put(W7Cnq5.upi_id_tv, 9);
        sparseIntArray.put(W7Cnq5.info_tv, 10);
        sparseIntArray.put(W7Cnq5.info_tv_iv, 11);
    }

    public ProfileContainerLayoutShareBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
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

    private ProfileContainerLayoutShareBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[3], (TextView) objArr[10], (ImageView) objArr[11], (ImageView) objArr[2], (AppCompatImageView) objArr[6], (ImageView) objArr[8], (AppCompatTextView) objArr[4], (ConstraintLayout) objArr[1], (LinearLayout) objArr[0], (View) objArr[5], (ImageView) objArr[7], (TextView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.profileContainerNew.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
