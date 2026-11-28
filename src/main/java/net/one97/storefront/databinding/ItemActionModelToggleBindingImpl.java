package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.design.v3.components.PaytmSwitchV3;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemActionModelToggleBindingImpl extends ItemActionModelToggleBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.toggle_button, 3);
        sparseIntArray.put(R.id.vDivider, 4);
    }

    public ItemActionModelToggleBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFActionModel sFActionModel = this.mActionModel;
        CustomAction customAction = this.mCustomAction;
        long j11 = 7 & j10;
        String imageUrl = null;
        if (j11 != 0) {
            String text = ((j10 & 5) == 0 || sFActionModel == null) ? null : sFActionModel.getText();
            imageUrl = sFActionModel != null ? sFActionModel.getImageUrl() : null;
            str = text;
        } else {
            str = null;
        }
        if (j11 != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.imageView2, imageUrl, 0, false, false, 0, null, false, customAction, true);
        }
        if ((j10 & 5) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvRecoDismiss, str);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.ItemActionModelToggleBinding
    public void setActionModel(SFActionModel sFActionModel) {
        this.mActionModel = sFActionModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.actionModel);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemActionModelToggleBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.actionModel == i10) {
            setActionModel((SFActionModel) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private ItemActionModelToggleBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[1], (PaytmSwitchV3) objArr[3], (TextView) objArr[2], (View) objArr[4]);
        this.mDirtyFlags = -1L;
        this.actionModelContainer.setTag(null);
        this.imageView2.setTag(null);
        this.tvRecoDismiss.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
