package net.one97.storefront.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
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
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemCarouselFourBindingImpl extends ItemCarouselFourBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback117;
    private long mDirtyFlags;

    public ItemCarouselFourBindingImpl(XbU7b xbU7b, View view) {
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

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() throws Throwable {
        long j10;
        String textColor;
        String str;
        long j11;
        SFTextColor sFTextColorCreateSfTextColorXML;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        SFBgColor sFBgColorCreateSfBgColorXML = null;
        if ((31 & j10) != 0) {
            if ((j10 & 25) == 0) {
                textColor = null;
            } else {
                Item.LayoutData layout = item != null ? item.getLayout() : null;
                if (layout != null) {
                    textColor = layout.getTextColor();
                } else {
                    textColor = null;
                }
            }
            str = ((j10 & 17) == 0 || item == null) ? null : item.getmName();
        } else {
            textColor = null;
            str = null;
        }
        long j12 = j10 & 19;
        int iSafeUnbox = j12 != 0 ? VI3TfJlk.safeUnbox(num) : 0;
        long j13 = j10 & 21;
        Context context = (j13 == 0 || sFItemRVViewHolder == null) ? null : sFItemRVViewHolder.getContext();
        long j14 = 25 & j10;
        if (j14 != 0) {
            j11 = 17;
            sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.tvName, R.color.color_414244), textColor, customAction);
            if ((j10 & 24) != 0) {
                sFBgColorCreateSfBgColorXML = SFPaletteUtility.createSfBgColorXML(SFPalette.BG.ITEM_RIPPLE_COLOR, VI3TfJlk.getColorFromResource(this.image1, R.color.gray_background_color), null, customAction);
            }
        } else {
            j11 = 17;
            sFTextColorCreateSfTextColorXML = null;
        }
        if ((16 & j10) != 0) {
            this.accCarousel4Container.setOnClickListener(this.mCallback117);
        }
        if ((j10 & 24) != 0) {
            SFPaletteUtility.setSfBgColorOnDataBinding(this.image1, sFBgColorCreateSfBgColorXML);
            CommonTextBindings.setTitleTextThemeRevamp(this.tvName, customAction);
        }
        if (j13 != 0) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.image1, item, 17, false, context);
        }
        if (j14 != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvName, sFTextColorCreateSfTextColorXML);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvName, str);
        }
        if (j12 != 0) {
            CommonAccessibilityBindings.setItemContentDescription(this.tvName, item, iSafeUnbox, false);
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

    @Override // net.one97.storefront.databinding.ItemCarouselFourBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselFourBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselFourBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselFourBinding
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

    private ItemCarouselFourBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (LinearLayout) objArr[0], (SFImageView) objArr[1], (SFRobotoTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accCarousel4Container.setTag(null);
        this.image1.setTag(null);
        this.tvName.setTag(null);
        setRootTag(view);
        this.mCallback117 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
