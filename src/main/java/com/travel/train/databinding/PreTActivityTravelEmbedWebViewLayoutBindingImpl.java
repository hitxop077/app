package com.travel.train.databinding;

import F9.MY3jR;
import F9.N1vNRFSd;
import F9.XbU7b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.lifecycle.RkdvoZ;
import com.travel.train.view.CustomBannerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PreTActivityTravelEmbedWebViewLayoutBindingImpl extends PreTActivityTravelEmbedWebViewLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(13);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"pre_t_toolbar_travel_layout"}, new int[]{1}, new int[]{XbU7b.pre_t_toolbar_travel_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(N1vNRFSd.custom_banner, 2);
        sparseIntArray.put(N1vNRFSd.vw_horizontal, 3);
        sparseIntArray.put(N1vNRFSd.fl_webview_content, 4);
        sparseIntArray.put(N1vNRFSd.cl_autofill_irctc_password, 5);
        sparseIntArray.put(N1vNRFSd.iv_autofill_irctc_password, 6);
        sparseIntArray.put(N1vNRFSd.tv_autofill_irctc_password, 7);
        sparseIntArray.put(N1vNRFSd.iv_right_arrow, 8);
        sparseIntArray.put(N1vNRFSd.cl_user_details, 9);
        sparseIntArray.put(N1vNRFSd.tv_forget_irctc_id, 10);
        sparseIntArray.put(N1vNRFSd.tv_generate_new_password, 11);
        sparseIntArray.put(N1vNRFSd.group_train_irctc_details, 12);
    }

    public PreTActivityTravelEmbedWebViewLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
    }

    private boolean onChangeIncludeTravelToolbar(PreTToolbarTravelLayoutBinding preTToolbarTravelLayoutBinding, int i10) {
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
        VI3TfJlk.executeBindingsOn(this.includeTravelToolbar);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.includeTravelToolbar.hasPendingBindings();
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
        this.includeTravelToolbar.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeIncludeTravelToolbar((PreTToolbarTravelLayoutBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.includeTravelToolbar.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private PreTActivityTravelEmbedWebViewLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[9], (CustomBannerView) objArr[2], (FrameLayout) objArr[4], (Group) objArr[12], (PreTToolbarTravelLayoutBinding) objArr[1], (ImageView) objArr[6], (ImageView) objArr[8], (TextView) objArr[7], (TextView) objArr[10], (TextView) objArr[11], (View) objArr[3]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.includeTravelToolbar);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
