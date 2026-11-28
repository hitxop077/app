package net.one97.storefront.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSmartIconButton2xnBindingImpl extends ItemSmartIconButton2xnBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback105;
    private long mDirtyFlags;

    public ItemSmartIconButton2xnBindingImpl(XbU7b xbU7b, View view) {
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
            sFItemRVViewHolder.handleDeepLink(item, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        Context context;
        String strTrim;
        String labelBgColor;
        CustomAction customAction;
        CustomAction customAction2;
        String str;
        Item.LayoutData layout;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        long j11 = 11 & j10;
        String labelColor = null;
        if (j11 != 0) {
            if (sFItemRVViewHolder != null) {
                customAction2 = sFItemRVViewHolder.getmCustomAction();
                context = sFItemRVViewHolder.getContext();
            } else {
                context = null;
                customAction2 = null;
            }
            if ((j10 & 9) != 0) {
                if (item != null) {
                    str = item.getmName();
                    layout = item.getLayout();
                } else {
                    str = null;
                    layout = null;
                }
                strTrim = str != null ? str.trim() : null;
                if (layout != null) {
                    labelColor = layout.getLabelColor();
                    labelBgColor = layout.getLabelBgColor();
                } else {
                    labelBgColor = null;
                }
            } else {
                strTrim = null;
                labelBgColor = null;
            }
            customAction = customAction2;
        } else {
            context = null;
            strTrim = null;
            labelBgColor = null;
            customAction = null;
        }
        if ((9 & j10) != 0) {
            CommonTextBindings.settextColor(this.button2XNText, labelColor);
            this.button2XNText.setText(strTrim);
            CommonColorBindings.setColorbg(this.cashbackView2XN, labelBgColor);
        }
        if (j11 != 0) {
            ClickableRVChildViewHolder.loadItemImageUrl(this.buttonIcon, item, 0, false, false, 0, context, false, false, customAction);
        }
        if ((j10 & 8) != 0) {
            this.cashbackView2XN.setOnClickListener(this.mCallback105);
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

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButton2xnBinding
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

    private ItemSmartIconButton2xnBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (TextView) objArr[1], (SFBaseImageView) objArr[2], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.button2XNText.setTag(null);
        this.buttonIcon.setTag(null);
        this.cashbackView2XN.setTag(null);
        setRootTag(view);
        this.mCallback105 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
