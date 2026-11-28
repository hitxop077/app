package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import java.util.List;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemAnimatedPillBindingImpl extends ItemAnimatedPillBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback107;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.viewFlipper, 2);
    }

    public ItemAnimatedPillBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 3, sIncludes, sViewsWithIds));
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

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (clickableRVChildViewHolder != null) {
            clickableRVChildViewHolder.handleDeepLink(item, num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        String str2;
        int i10;
        boolean z10;
        int i11;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        String str3 = null;
        int i12 = 0;
        if ((55 & j10) != 0) {
            if ((j10 & 49) != 0) {
                str2 = item != null ? item.getmImageUrl() : null;
                long j12 = j10 & 33;
                if (j12 != 0) {
                    boolean zIsEmpty = TextUtils.isEmpty(str2);
                    if (j12 != 0) {
                        j10 |= !zIsEmpty ? 128L : 64L;
                    }
                    if (zIsEmpty) {
                        i11 = 8;
                    }
                }
                if ((j10 & 39) != 0 || item == null) {
                    i10 = i11;
                    j11 = 0;
                    str = null;
                } else {
                    i10 = i11;
                    str = item.getmName();
                    j11 = 0;
                }
            } else {
                str2 = null;
            }
            i11 = 0;
            if ((j10 & 39) != 0) {
                i10 = i11;
                j11 = 0;
                str = null;
            } else {
                i10 = i11;
                j11 = 0;
                str = null;
            }
        } else {
            j11 = 0;
            str = null;
            str2 = null;
            i10 = 0;
        }
        if ((j10 & 39) != j11) {
            int iSafeUnbox = VI3TfJlk.safeUnbox(num);
            List<Item> items = view != null ? view.getItems() : null;
            int i13 = iSafeUnbox + 1;
            str3 = (("Position" + i13) + " of") + (items != null ? items.size() : 0);
        }
        String str4 = str3;
        long j13 = j10 & 49;
        if (j13 != j11) {
            boolean zIsDarkUIType = SFUtils.isDarkUIType(customAction);
            z10 = !zIsDarkUIType;
            if (j13 != j11) {
                j10 = !zIsDarkUIType ? j10 | 512 : j10 | 256;
            }
        } else {
            z10 = false;
        }
        int i14 = (j10 & 512) != j11 ? R.drawable.sfs_grid_default_placeholder : 0;
        int i15 = (256 & j10) != j11 ? R.drawable.sf_smart_grid_placeholder_dark : 0;
        long j14 = 49 & j10;
        if (j14 != j11) {
            i12 = z10 ? i14 : i15;
        }
        if ((32 & j10) != j11) {
            this.accItemPill.setOnClickListener(this.mCallback107);
        }
        if ((39 & j10) != j11) {
            CommonAccessibilityBindings.setAccessibilityItemContentDescriptionWithDefaultPos(this.accItemPill, item, str, str4);
        }
        if ((j10 & 33) != j11) {
            this.thumbnail.setVisibility(i10);
        }
        if (j14 != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.thumbnail, str2, 0, false, false, i12, null, false, customAction, false);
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
            this.mDirtyFlags = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeItem((Item) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemAnimatedPillBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemAnimatedPillBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemAnimatedPillBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemAnimatedPillBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemAnimatedPillBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemAnimatedPillBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (LinearLayout) objArr[0], (SFBaseImageView) objArr[1], (ViewFlipper) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accItemPill.setTag(null);
        this.thumbnail.setTag(null);
        setRootTag(view);
        this.mCallback107 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
