package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ProfileContainerLayoutBindingImpl extends ProfileContainerLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.acc_profileContainer, 1);
        sparseIntArray.put(W7Cnq5.group_profile_detail, 2);
        sparseIntArray.put(W7Cnq5.iv_left_navi, 3);
        sparseIntArray.put(W7Cnq5.ic_user_name_img, 4);
        sparseIntArray.put(W7Cnq5.camera_icon, 5);
        sparseIntArray.put(W7Cnq5.shareProgressBar, 6);
        sparseIntArray.put(W7Cnq5.ln_name_tv, 7);
        sparseIntArray.put(W7Cnq5.qrCodeImageViewBg, 8);
        sparseIntArray.put(W7Cnq5.iv_paytm_logo, 9);
        sparseIntArray.put(W7Cnq5.qrCodeImageView, 10);
        sparseIntArray.put(W7Cnq5.upi_id_tv, 11);
        sparseIntArray.put(W7Cnq5.copy_upi_iv, 12);
        sparseIntArray.put(W7Cnq5.upi_id_view, 13);
        sparseIntArray.put(W7Cnq5.linked_bank_view, 14);
        sparseIntArray.put(W7Cnq5.linked_bank_iv, 15);
        sparseIntArray.put(W7Cnq5.linked_bank_tv, 16);
        sparseIntArray.put(W7Cnq5.linked_bank_cta_tv, 17);
        sparseIntArray.put(W7Cnq5.dynamic_layout_share_download, 18);
        sparseIntArray.put(W7Cnq5.first_row_stub, 19);
        sparseIntArray.put(W7Cnq5.second_row_stub, 20);
        sparseIntArray.put(W7Cnq5.errorViewGroup, 21);
        sparseIntArray.put(W7Cnq5.errorViewBg, 22);
        sparseIntArray.put(W7Cnq5.qrFailedTV, 23);
        sparseIntArray.put(W7Cnq5.action_button, 24);
        sparseIntArray.put(W7Cnq5.bottom_padding_view, 25);
        sparseIntArray.put(W7Cnq5.acc_profileShimmerContainer, 26);
        sparseIntArray.put(W7Cnq5.acc_shimmer_cl_parent, 27);
        sparseIntArray.put(W7Cnq5.iv_left_navi_shimmer, 28);
        sparseIntArray.put(W7Cnq5.textShimmer1, 29);
        sparseIntArray.put(W7Cnq5.qrCodeShimmerBgView, 30);
        sparseIntArray.put(W7Cnq5.textShimmer5, 31);
        sparseIntArray.put(W7Cnq5.textShimmer3, 32);
        sparseIntArray.put(W7Cnq5.textShimmer4, 33);
    }

    public ProfileContainerLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 34, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
        if (this.firstRowStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.firstRowStub.dUI84());
        }
        if (this.secondRowStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.secondRowStub.dUI84());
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

    private ProfileContainerLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[1], (LinearLayout) objArr[0], (ShimmerFrameLayout) objArr[26], (ConstraintLayout) objArr[27], (TextView) objArr[24], (View) objArr[25], (ImageView) objArr[5], (AppCompatTextView) objArr[12], (LinearLayout) objArr[18], (View) objArr[22], (Group) objArr[21], new Gyx10a((ViewStub) objArr[19]), (View) objArr[2], (TextView) objArr[4], (ImageView) objArr[3], (View) objArr[28], (AppCompatImageView) objArr[9], (TextView) objArr[17], (ImageView) objArr[15], (TextView) objArr[16], (View) objArr[14], (AppCompatTextView) objArr[7], (ImageView) objArr[10], (View) objArr[8], (View) objArr[30], (AppCompatTextView) objArr[23], new Gyx10a((ViewStub) objArr[20]), (ProgressBar) objArr[6], (View) objArr[29], (View) objArr[32], (View) objArr[33], (View) objArr[31], (TextView) objArr[11], (View) objArr[13]);
        this.mDirtyFlags = -1L;
        this.accProfileContainerLayout.setTag(null);
        this.firstRowStub.qLLw0g(this);
        this.secondRowStub.qLLw0g(this);
        setRootTag(view);
        invalidateAll();
    }
}
