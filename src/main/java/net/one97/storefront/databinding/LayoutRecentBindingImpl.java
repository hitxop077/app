package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutRecentBindingImpl extends LayoutRecentBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback58;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_trending, 2);
    }

    public LayoutRecentBindingImpl(XbU7b xbU7b, View view) {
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

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        CustomAction customAction = this.mCustomAction;
        long j11 = j10 & 33;
        String str2 = null;
        if (j11 != 0) {
            str = item != null ? item.getmName() : null;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            z10 = !zIsEmpty;
            if (j11 != 0) {
                j10 |= !zIsEmpty ? 128L : 64L;
            }
        } else {
            z10 = false;
            str = null;
        }
        long j12 = 48 & j10;
        long j13 = 33 & j10;
        if (j13 != 0) {
            if (!z10) {
                str = "";
            }
            str2 = str;
        }
        if (j13 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.popularSearchItemText, str2);
        }
        if (j12 != 0) {
            CommonTextBindings.setTitleTextTheme(this.popularSearchItemText, customAction);
        }
        if ((j10 & 32) != 0) {
            this.searchItemTextContainer.setOnClickListener(this.mCallback58);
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

    @Override // net.one97.storefront.databinding.LayoutRecentBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutRecentBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutRecentBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutRecentBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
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

    @Override // net.one97.storefront.databinding.LayoutRecentBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.mView = view;
    }

    private LayoutRecentBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SFBaseImageView) objArr[2], (TextView) objArr[1], (RelativeLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.popularSearchItemText.setTag(null);
        this.searchItemTextContainer.setTag(null);
        setRootTag(view);
        this.mCallback58 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
