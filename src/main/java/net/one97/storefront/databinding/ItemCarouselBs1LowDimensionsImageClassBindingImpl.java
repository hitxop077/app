package net.one97.storefront.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemCarouselBs1LowDimensionsImageClassBindingImpl extends ItemCarouselBs1LowDimensionsImageClassBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback68;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final SFRobotoTextView mboundView2;

    public ItemCarouselBs1LowDimensionsImageClassBindingImpl(XbU7b xbU7b, View view) {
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

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (sFItemRVViewHolder != null) {
            sFItemRVViewHolder.fireGA(ViewHolderFactory.TYPE_CAROUSEL_BS1, item, num.intValue(), this.imgBs1);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        Context context;
        CustomAction customAction;
        CustomAction customAction2;
        Context context2;
        String str3;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        long j11 = 15 & j10;
        View.OnClickListener clickListener = null;
        if (j11 != 0) {
            if ((j10 & 11) != 0) {
                if (sFItemRVViewHolder != null) {
                    customAction2 = sFItemRVViewHolder.getmCustomAction();
                    context2 = sFItemRVViewHolder.getContext();
                } else {
                    customAction2 = null;
                    context2 = null;
                }
                str3 = item != null ? item.getmImageUrl() : null;
            } else {
                customAction2 = null;
                context2 = null;
                str3 = null;
            }
            String str4 = ((j10 & 9) == 0 || item == null) ? null : item.getmName();
            clickListener = sFItemRVViewHolder != null ? sFItemRVViewHolder.getClickListener(item, VI3TfJlk.safeUnbox(num)) : null;
            customAction = customAction2;
            context = context2;
            str2 = str3;
            str = str4;
        } else {
            str = null;
            str2 = null;
            context = null;
            customAction = null;
        }
        if (j11 != 0) {
            this.imgBs1.setOnClickListener(clickListener);
        }
        if ((j10 & 11) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.imgBs1, str2, 17, false, false, 0, context, false, customAction, false);
        }
        if ((8 & j10) != 0) {
            this.mboundView0.setOnClickListener(this.mCallback68);
        }
        if ((j10 & 9) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.mboundView2, str);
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
            this.mDirtyFlags = 8L;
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

    @Override // net.one97.storefront.databinding.ItemCarouselBs1LowDimensionsImageClassBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselBs1LowDimensionsImageClassBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselBs1LowDimensionsImageClassBinding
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
        if (BR.handler == i10) {
            setHandler((SFItemRVViewHolder) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position != i10) {
            return false;
        }
        setPosition((Integer) obj);
        return true;
    }

    private ItemCarouselBs1LowDimensionsImageClassBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFBaseImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.imgBs1.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        SFRobotoTextView sFRobotoTextView = (SFRobotoTextView) objArr[2];
        this.mboundView2 = sFRobotoTextView;
        sFRobotoTextView.setTag(null);
        setRootTag(view);
        this.mCallback68 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
