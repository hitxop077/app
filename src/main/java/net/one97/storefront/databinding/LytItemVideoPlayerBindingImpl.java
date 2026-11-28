package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytItemVideoPlayerBindingImpl extends LytItemVideoPlayerBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.acc_rl_parent, 1);
        sparseIntArray.put(R.id.test, 2);
        sparseIntArray.put(R.id.left_guide, 3);
        sparseIntArray.put(R.id.right_guide, 4);
        sparseIntArray.put(R.id.video_thumbnail, 5);
        sparseIntArray.put(R.id.iv_mute, 6);
        sparseIntArray.put(R.id.grp_exo_play, 7);
        sparseIntArray.put(R.id.big_play_button, 8);
        sparseIntArray.put(R.id.video_loader, 9);
        sparseIntArray.put(R.id.grp_tv_cta_rl, 10);
        sparseIntArray.put(R.id.grp_tv_cta, 11);
        sparseIntArray.put(R.id.exo_control_group, 12);
    }

    public LytItemVideoPlayerBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
        if (this.test.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.test.dUI84());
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

    private LytItemVideoPlayerBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (CardView) objArr[0], (ConstraintLayout) objArr[1], (ImageButton) objArr[8], (Group) objArr[12], (ImageButton) objArr[7], (TextView) objArr[11], (RelativeLayout) objArr[10], (SFBaseImageView) objArr[6], (Guideline) objArr[3], (Guideline) objArr[4], new Gyx10a((ViewStub) objArr[2]), (ProgressBar) objArr[9], (SFBaseImageView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.accCvParent.setTag(null);
        this.test.qLLw0g(this);
        setRootTag(view);
        invalidateAll();
    }
}
