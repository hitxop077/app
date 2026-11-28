package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfLayoutInfoBar2xBindingImpl extends SfLayoutInfoBar2xBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.acc_ll_parent, 4);
        sparseIntArray.put(R.id.ll_child_one, 5);
        sparseIntArray.put(R.id.icon, 6);
        sparseIntArray.put(R.id.view_flipper_left, 7);
        sparseIntArray.put(R.id.icon_two_right, 8);
        sparseIntArray.put(R.id.divider, 9);
        sparseIntArray.put(R.id.flip_two, 10);
        sparseIntArray.put(R.id.ll_child_two, 11);
        sparseIntArray.put(R.id.icon_two, 12);
        sparseIntArray.put(R.id.flip_ll_child_two, 13);
        sparseIntArray.put(R.id.flip_icon_two, 14);
        sparseIntArray.put(R.id.flip_chevron_two, 15);
    }

    public SfLayoutInfoBar2xBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CustomAction customAction = this.mCustomAction;
        if ((j10 & 3) != 0) {
            CommonTextBindings.setTitleTextTheme(this.flipLabelTwo, customAction);
            CommonTextBindings.setTitleTextTheme(this.label, customAction);
            CommonTextBindings.setTitleTextTheme(this.labelTwo, customAction);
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.SfLayoutInfoBar2xBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private SfLayoutInfoBar2xBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (LinearLayout) objArr[4], (View) objArr[9], (SFBaseImageView) objArr[15], (SFBaseImageView) objArr[14], (TextView) objArr[3], (ConstraintLayout) objArr[13], (ViewSwitcher) objArr[10], (SFBaseImageView) objArr[6], (SFBaseImageView) objArr[12], (SFBaseImageView) objArr[8], (TextView) objArr[1], (TextView) objArr[2], (LinearLayout) objArr[5], (LinearLayout) objArr[11], (LinearLayout) objArr[0], (ViewFlipper) objArr[7]);
        this.mDirtyFlags = -1L;
        this.flipLabelTwo.setTag(null);
        this.label.setTag(null);
        this.labelTwo.setTag(null);
        this.llRoot.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
