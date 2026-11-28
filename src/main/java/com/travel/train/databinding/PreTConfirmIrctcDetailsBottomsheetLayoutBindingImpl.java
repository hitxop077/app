package com.travel.train.databinding;

import F9.MY3jR;
import F9.N1vNRFSd;
import F9.XbU7b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PreTConfirmIrctcDetailsBottomsheetLayoutBindingImpl extends PreTConfirmIrctcDetailsBottomsheetLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final ConstraintLayout mboundView1;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(17);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"pre_t_recently_used_irctc_id_item"}, new int[]{2}, new int[]{XbU7b.pre_t_recently_used_irctc_id_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(N1vNRFSd.tv_title, 3);
        sparseIntArray.put(N1vNRFSd.iv_close, 4);
        sparseIntArray.put(N1vNRFSd.tv_body, 5);
        sparseIntArray.put(N1vNRFSd.tv_forgot_irctc_user_id, 6);
        sparseIntArray.put(N1vNRFSd.tv_select_from_recently_used_irctc_ids, 7);
        sparseIntArray.put(N1vNRFSd.rv_recently_used_irctc_ids, 8);
        sparseIntArray.put(N1vNRFSd.tv_view_more_or_less, 9);
        sparseIntArray.put(N1vNRFSd.iv_view_more_or_less, 10);
        sparseIntArray.put(N1vNRFSd.vw_view_more_or_less, 11);
        sparseIntArray.put(N1vNRFSd.group_view_more_or_less, 12);
        sparseIntArray.put(N1vNRFSd.iv_create_new_irctc_account, 13);
        sparseIntArray.put(N1vNRFSd.tv_create_new_irctc_account, 14);
        sparseIntArray.put(N1vNRFSd.vw_create_new_irctc_account, 15);
        sparseIntArray.put(N1vNRFSd.btn_proceed, 16);
    }

    public PreTConfirmIrctcDetailsBottomsheetLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 17, sIncludes, sViewsWithIds));
    }

    private boolean onChangeClEnterExistingIrctcId(PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding, int i10) {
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
        VI3TfJlk.executeBindingsOn(this.clEnterExistingIrctcId);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.clEnterExistingIrctcId.hasPendingBindings();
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
        this.clEnterExistingIrctcId.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeClEnterExistingIrctcId((PreTRecentlyUsedIrctcIdItemBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.clEnterExistingIrctcId.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private PreTConfirmIrctcDetailsBottomsheetLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (Button) objArr[16], (PreTRecentlyUsedIrctcIdItemBinding) objArr[2], (Group) objArr[12], (ImageView) objArr[4], (ImageView) objArr[13], (ImageView) objArr[10], (RecyclerView) objArr[8], (TextView) objArr[5], (TextView) objArr[14], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[3], (TextView) objArr[9], (View) objArr[15], (View) objArr[11]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.clEnterExistingIrctcId);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
