package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.TextHeaderVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class TextHeaderBindingImpl extends TextHeaderBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback18;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.end_barrier, 4);
    }

    public TextHeaderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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
        ViewTab viewTab;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (view2 == null || (viewTab = view2.getViewTab()) == null || TextUtils.isEmpty(viewTab.getUrl()) || clickableRVChildViewHolder == null) {
            return;
        }
        clickableRVChildViewHolder.handleViewAllClick(view2);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        boolean z10;
        String storefrontUiType;
        String str;
        String str2;
        String textColor;
        Item.LayoutData layout;
        String textFont;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        Item item = this.mItem;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        String str3 = null;
        String viewAllLabel = ((j10 & 14) == 0 || clickableRVChildViewHolder == null) ? null : clickableRVChildViewHolder.getViewAllLabel(view);
        long j11 = j10 & 9;
        if (j11 != 0) {
            if (item != null) {
                str2 = item.getmName();
                layout = item.getLayout();
                storefrontUiType = item.getStorefrontUiType();
            } else {
                storefrontUiType = null;
                str2 = null;
                layout = null;
            }
            if (layout != null) {
                textFont = layout.getTextFont();
                textColor = layout.getTextColor();
            } else {
                textColor = null;
                textFont = null;
            }
            boolean zIsEmpty = TextUtils.isEmpty(textColor);
            z10 = !zIsEmpty;
            if (j11 != 0) {
                j10 |= !zIsEmpty ? 32L : 16L;
            }
            str = textFont;
        } else {
            z10 = false;
            storefrontUiType = null;
            str = null;
            str2 = null;
            textColor = null;
        }
        long j12 = 9 & j10;
        if (j12 != 0) {
            str3 = z10 ? textColor : SFConstants.SF_DARK_COLOR_CONSTANT;
        }
        if ((10 & j10) != 0) {
            TextHeaderVH.setHeaderBackground(this.background, view);
            TextHeaderVH.setViewBg(this.headerCContainer, view);
        }
        if (j12 != 0) {
            CommonAccessibilityBindings.setTitleViewContentDescription(this.background, str2);
            CommonTextBindings.settextColor(this.header, str3);
            TextHeaderVH.setTextSize(this.header, str, storefrontUiType);
        }
        if ((8 & j10) != 0) {
            this.viewAll.setOnClickListener(this.mCallback18);
        }
        if ((j10 & 14) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.viewAll, viewAllLabel);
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
        if (i10 == 0) {
            return onChangeItem((Item) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.TextHeaderBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.TextHeaderBinding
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
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.TextHeaderBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private TextHeaderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (View) objArr[1], (Barrier) objArr[4], (TextView) objArr[2], (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.background.setTag(null);
        this.header.setTag(null);
        this.headerCContainer.setTag(null);
        this.viewAll.setTag(null);
        setRootTag(view);
        this.mCallback18 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
