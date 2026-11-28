package com.travel.train.databinding;

import F9.MY3jR;
import F9.N1vNRFSd;
import F9.XbU7b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PreTIrctcGeneratePasswordBottomSheetBindingImpl extends PreTIrctcGeneratePasswordBottomSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(9);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"pre_t_irctc_user_id_edit_text_layout"}, new int[]{1}, new int[]{XbU7b.pre_t_irctc_user_id_edit_text_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(N1vNRFSd.tv_title, 2);
        sparseIntArray.put(N1vNRFSd.iv_close, 3);
        sparseIntArray.put(N1vNRFSd.tv_sub_title, 4);
        sparseIntArray.put(N1vNRFSd.tv_try_with_email_mobile, 5);
        sparseIntArray.put(N1vNRFSd.vw_horizontal, 6);
        sparseIntArray.put(N1vNRFSd.btn_get_password, 7);
        sparseIntArray.put(N1vNRFSd.lottie_loader, 8);
    }

    public PreTIrctcGeneratePasswordBottomSheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
    }

    private boolean onChangeIncludeMobileEmailEditTextLayout(PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
        VI3TfJlk.executeBindingsOn(this.includeMobileEmailEditTextLayout);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.includeMobileEmailEditTextLayout.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        this.includeMobileEmailEditTextLayout.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeIncludeMobileEmailEditTextLayout((PreTIrctcUserIdEditTextLayoutBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.includeMobileEmailEditTextLayout.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private PreTIrctcGeneratePasswordBottomSheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (Button) objArr[7], (PreTIrctcUserIdEditTextLayoutBinding) objArr[1], (ImageView) objArr[3], (LottieAnimationView) objArr[8], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[5], (View) objArr[6]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.includeMobileEmailEditTextLayout);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
