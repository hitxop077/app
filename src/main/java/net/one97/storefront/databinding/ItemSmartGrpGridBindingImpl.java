package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.SmartTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ItemSmartGrpGridBindingImpl extends ItemSmartGrpGridBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback65;
    private long mDirtyFlags;

    public ItemSmartGrpGridBindingImpl(XbU7b xbU7b, View view) {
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
        View.OnClickListener clickListener;
        String str;
        String str2;
        SFBgColor sFBgColorCreateSfBgColorXML;
        SFBgColor sFBgColorCreateSfBgColorXML2;
        SFTextColor sFTextColorCreateSfTextColorXML;
        Item.LayoutData layoutData;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        long j11 = 23 & j10;
        if (j11 != 0) {
            if ((j10 & 17) != 0) {
                if (item != null) {
                    str = item.getmName();
                    layoutData = item.mLayout;
                } else {
                    str = null;
                    layoutData = null;
                }
                str2 = layoutData != null ? layoutData.mLabel : null;
            } else {
                str = null;
                str2 = null;
            }
            clickListener = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getClickListener(item, VI3TfJlk.safeUnbox(num)) : null;
        } else {
            clickListener = null;
            str = null;
            str2 = null;
        }
        long j12 = 24 & j10;
        if (j12 != 0) {
            SFPalette.BG bg2 = SFPalette.BG.ITEM_RIPPLE_COLOR;
            SmartTextView smartTextView = this.textView;
            int i10 = R.color.gray_background_color;
            sFBgColorCreateSfBgColorXML = SFPaletteUtility.createSfBgColorXML(bg2, VI3TfJlk.getColorFromResource(smartTextView, i10), null, customAction);
            sFBgColorCreateSfBgColorXML2 = SFPaletteUtility.createSfBgColorXML(bg2, VI3TfJlk.getColorFromResource(this.groupImageView, i10), null, customAction);
            sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.LABEL_TEXT_COLOR, VI3TfJlk.getColorFromResource(this.tvLabel, R.color.color_text_101010), null, customAction);
        } else {
            sFBgColorCreateSfBgColorXML = null;
            sFBgColorCreateSfBgColorXML2 = null;
            sFTextColorCreateSfTextColorXML = null;
        }
        if ((16 & j10) != r4) {
            this.accClParent.setOnClickListener(this.mCallback65);
        }
        if ((j10 & 17) != 0) {
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.accClParent, item, str, null);
            this.categoryTitle.setText(str);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str2);
        }
        if (j12 != 0) {
            SFPaletteUtility.setSfBgColorOnDataBinding(this.groupImageView, sFBgColorCreateSfBgColorXML2);
            SFPaletteUtility.setSfBgColorOnDataBinding(this.textView, sFBgColorCreateSfBgColorXML);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvLabel, sFTextColorCreateSfTextColorXML);
        }
        if (j11 != 0) {
            this.groupImageView.setOnClickListener(clickListener);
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

    @Override // net.one97.storefront.databinding.ItemSmartGrpGridBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartGrpGridBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartGrpGridBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartGrpGridBinding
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
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private ItemSmartGrpGridBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (LinearLayout) objArr[0], (SFRobotoTextView) objArr[4], (SFImageView) objArr[2], (SmartTextView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.categoryTitle.setTag(null);
        this.groupImageView.setTag(null);
        this.textView.setTag(null);
        this.tvLabel.setTag(null);
        setRootTag(view);
        this.mCallback65 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
