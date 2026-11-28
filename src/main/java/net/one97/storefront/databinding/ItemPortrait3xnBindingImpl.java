package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonLayoutBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemPortrait3xnBindingImpl extends ItemPortrait3xnBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback122;
    private long mDirtyFlags;

    public ItemPortrait3xnBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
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

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (sFItemRVViewHolder != null) {
            sFItemRVViewHolder.handleDeepLink(item, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        boolean zEqualsIgnoreCase;
        boolean z10;
        String str;
        String str2;
        View.OnClickListener clickListener;
        String str3;
        Item.LayoutData layoutData;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        int i10 = 0;
        String str4 = null;
        if ((j10 & 23) != 0) {
            long j13 = j10 & 17;
            if (j13 != 0) {
                if (item != null) {
                    str3 = item.getmName();
                    String parentType = item.getParentType();
                    layoutData = item.mLayout;
                    str2 = parentType;
                } else {
                    layoutData = null;
                    str2 = null;
                    str3 = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(str3);
                j12 = 23;
                zEqualsIgnoreCase = ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN.equalsIgnoreCase(str2);
                if (j13 != 0) {
                    j10 |= zEqualsIgnoreCase ? 64L : 32L;
                }
                str = layoutData != null ? layoutData.mLabel : null;
                z10 = !zIsEmpty;
                if ((j10 & 17) != j11) {
                    j10 |= !zIsEmpty ? 256L : 128L;
                }
            } else {
                j11 = 0;
                j12 = 23;
                zEqualsIgnoreCase = false;
                z10 = false;
                str = null;
                str2 = null;
                str3 = null;
            }
            clickListener = sFItemRVViewHolder != null ? sFItemRVViewHolder.getClickListener(item, VI3TfJlk.safeUnbox(num)) : null;
        } else {
            j11 = 0;
            j12 = 23;
            zEqualsIgnoreCase = false;
            z10 = false;
            str = null;
            str2 = null;
            clickListener = null;
            str3 = null;
        }
        long j14 = j10 & 17;
        if (j14 != j11) {
            boolean z11 = zEqualsIgnoreCase ? z10 : false;
            str4 = z10 ? str3 : "";
            if (j14 != j11) {
                j10 |= z11 ? 1024L : 512L;
            }
            if (!z11) {
                i10 = 8;
            }
        }
        if ((j10 & 17) != j11) {
            CommonLayoutBindings.setBannerDimensionRatio(this.accPortrait3xnContainer, str2);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str);
            CommonTextBindings.setTagDataListBig(this.tvLabel, item);
            cozkde5.XbU7b.osx7Pl0E(this.tvName, str4);
            this.tvName.setVisibility(i10);
        }
        if ((16 & j10) != j11) {
            this.accPortrait3xnContainer.setOnClickListener(this.mCallback122);
        }
        if ((j10 & j12) != j11) {
            this.one.setOnClickListener(clickListener);
        }
        if ((19 & j10) != j11) {
            CommonAccessibilityBindings.setBannerContentDescription(this.one, num, item);
        }
        if ((j10 & 24) != j11) {
            CommonTextBindings.setTitleTextTheme(this.tvName, customAction);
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
            this.mDirtyFlags = 16L;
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

    @Override // net.one97.storefront.databinding.ItemPortrait3xnBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPortrait3xnBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPortrait3xnBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPortrait3xnBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 2;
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
            setHandler((SFItemRVViewHolder) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private ItemPortrait3xnBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFImageView) objArr[1], (TextView) objArr[2], (AppCompatTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.accPortrait3xnContainer.setTag(null);
        this.one.setTag(null);
        this.tvLabel.setTag(null);
        this.tvName.setTag(null);
        setRootTag(view);
        this.mCallback122 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
