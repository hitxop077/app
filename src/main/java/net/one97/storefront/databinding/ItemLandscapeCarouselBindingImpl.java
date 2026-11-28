package net.one97.storefront.databinding;

import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.W7Cnq5;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemLandscapeCarouselBindingImpl extends ItemLandscapeCarouselBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback90;
    private long mDirtyFlags;

    public ItemLandscapeCarouselBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.mTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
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

    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String nameTextColor;
        String titleTextColor;
        GradientDrawable itemBorderColor;
        String str7;
        Item.LayoutData layout;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        CustomAction customAction = this.mCustomAction;
        GradientDrawable gradientDrawable = null;
        str = null;
        String str8 = null;
        if ((57 & j10) != 0) {
            if ((j10 & 41) != 0) {
                if (item != null) {
                    str2 = item.getmImageUrl();
                    layout = item.getLayout();
                } else {
                    str2 = null;
                    layout = null;
                }
                if (layout != null) {
                    titleTextColor = layout.getTitleTextColor();
                    nameTextColor = layout.getNameTextColor();
                } else {
                    nameTextColor = null;
                }
                if ((j10 & 33) != 0) {
                    itemBorderColor = WidgetUtil.getItemBorderColor(item);
                    if (item != null) {
                        str7 = item.getmName();
                    } else {
                        str7 = null;
                    }
                } else {
                    itemBorderColor = null;
                    str7 = null;
                }
                if ((j10 & 49) != 0 && item != null) {
                    str8 = item.getmTitle();
                }
                str5 = nameTextColor;
                str = str7;
                str3 = str8;
                str4 = titleTextColor;
                gradientDrawable = itemBorderColor;
            } else {
                str2 = null;
                nameTextColor = null;
            }
            titleTextColor = nameTextColor;
            if ((j10 & 33) != 0) {
                itemBorderColor = WidgetUtil.getItemBorderColor(item);
                if (item != null) {
                    str7 = item.getmName();
                } else {
                    str7 = null;
                }
            } else {
                itemBorderColor = null;
                str7 = null;
            }
            if ((j10 & 49) != 0) {
                str8 = item.getmTitle();
            }
            str5 = nameTextColor;
            str = str7;
            str3 = str8;
            str4 = titleTextColor;
            gradientDrawable = itemBorderColor;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        }
        long j11 = 41 & j10;
        if ((33 & j10) != 0) {
            W7Cnq5.aXYSYCVY(this.accLcItemLayout, gradientDrawable);
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str);
        }
        if ((40 & j10) != 0) {
            CommonColorBindings.setDarkForeground(this.accLcItemLayout, customAction);
            CommonColorBindings.setDarkForeground(this.imgItem, customAction);
        }
        if ((32 & j10) != 0) {
            this.accLcItemLayout.setOnClickListener(this.mCallback90);
        }
        if (j11 != 0) {
            str6 = str3;
            ClickableRVChildViewHolder.setImageUrl(this.imgItem, str2, 0, false, false, 0, null, false, customAction, true);
            CommonTextBindings.setTitleTextThemeWithBETextColor(this.tvSubTitle, customAction, str4, true, false, false);
            CommonTextBindings.setTitleTextThemeWithBETextColor(this.tvTitle, customAction, str5, false, false, false);
        } else {
            str6 = str3;
        }
        if ((j10 & 49) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvSubTitle, str6);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemLandscapeCarouselBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemLandscapeCarouselBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemLandscapeCarouselBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemLandscapeCarouselBinding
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

    private ItemLandscapeCarouselBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accLcItemLayout.setTag(null);
        this.imgItem.setTag(null);
        this.tvSubTitle.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback90 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
