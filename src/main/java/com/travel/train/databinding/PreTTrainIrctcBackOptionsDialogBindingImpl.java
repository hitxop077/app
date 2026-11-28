package com.travel.train.databinding;

import F9.N1vNRFSd;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PreTTrainIrctcBackOptionsDialogBindingImpl extends PreTTrainIrctcBackOptionsDialogBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(N1vNRFSd.tv_title, 1);
        sparseIntArray.put(N1vNRFSd.iv_close, 2);
        sparseIntArray.put(N1vNRFSd.tv_description, 3);
        sparseIntArray.put(N1vNRFSd.rv_options, 4);
        sparseIntArray.put(N1vNRFSd.ll_lottie_progress_bar, 5);
        sparseIntArray.put(N1vNRFSd.lav_progress_bar, 6);
        sparseIntArray.put(N1vNRFSd.btn_reload, 7);
        sparseIntArray.put(N1vNRFSd.tv_go_to_order_summary, 8);
    }

    public PreTTrainIrctcBackOptionsDialogBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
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

    private PreTTrainIrctcBackOptionsDialogBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Button) objArr[7], (ImageView) objArr[2], (LottieAnimationView) objArr[6], (LinearLayout) objArr[5], (RecyclerView) objArr[4], (TextView) objArr[3], (TextView) objArr[8], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
