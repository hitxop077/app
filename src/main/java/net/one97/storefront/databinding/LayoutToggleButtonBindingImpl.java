package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutToggleButtonBindingImpl extends LayoutToggleButtonBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.separator_top, 3);
        sparseIntArray.put(R.id.acc_ll_parent, 4);
        sparseIntArray.put(R.id.darkSwitch, 5);
        sparseIntArray.put(R.id.separator_bottom, 6);
    }

    public LayoutToggleButtonBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        int i10;
        long j11;
        String str2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        CustomAction customAction = this.mCustomAction;
        long j12 = j10 & 5;
        if (j12 != 0) {
            if (item != null) {
                str2 = item.getmImageUrl();
                str = item.getmName();
            } else {
                str2 = null;
                str = null;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            if (j12 != 0) {
                j10 |= !zIsEmpty ? 16L : 8L;
            }
            if (zIsEmpty) {
                i10 = 8;
            }
            j11 = 6 & j10;
            if ((j10 & 5) != 0) {
                this.iconIv.setVisibility(i10);
                ClickableRVChildViewHolder.setImagePostMeasure(this.iconIv, item, 0, false, null);
                cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str);
            }
            if (j11 != 0) {
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.tvTitle, customAction);
            }
        }
        str = null;
        i10 = 0;
        j11 = 6 & j10;
        if ((j10 & 5) != 0) {
            this.iconIv.setVisibility(i10);
            ClickableRVChildViewHolder.setImagePostMeasure(this.iconIv, item, 0, false, null);
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str);
        }
        if (j11 != 0) {
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.tvTitle, customAction);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LayoutToggleButtonBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutToggleButtonBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private LayoutToggleButtonBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RelativeLayout) objArr[4], (LinearLayout) objArr[0], (Switch) objArr[5], (SFBaseImageView) objArr[1], (View) objArr[6], (View) objArr[3], (SFRobotoTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accRoot.setTag(null);
        this.iconIv.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
