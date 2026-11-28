package net.one97.storefront.databinding;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.W7Cnq5;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemPortraitCarouselBindingImpl extends ItemPortraitCarouselBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback69;
    private final View.OnClickListener mCallback70;
    private long mDirtyFlags;

    public ItemPortraitCarouselBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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
        if (i10 == 1) {
            SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
            Item item = this.mItem;
            Integer num = this.mPosition;
            if (sFItemRVViewHolder != null) {
                sFItemRVViewHolder.handleDeepLink(item, num.intValue());
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        SFItemRVViewHolder sFItemRVViewHolder2 = this.mHandler;
        Item item2 = this.mItem;
        Integer num2 = this.mPosition;
        if (sFItemRVViewHolder2 != null) {
            sFItemRVViewHolder2.handleDeepLink(item2, num2.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        boolean z10;
        String str;
        String str2;
        String str3;
        GradientDrawable gradientDrawable;
        String nameTextColor;
        String titleTextColor;
        String label;
        String titleTextColor2;
        String str4;
        GradientDrawable itemBorderColor;
        String str5;
        ItemCTA cta;
        Item.LayoutData layout;
        Item.LayoutData layout2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        int i11 = 0;
        View.OnClickListener clickListener = null;
        if ((63 & j10) != 0) {
            if ((j10 & 41) != 0) {
                if (item != null) {
                    layout = item.getLayout();
                    layout2 = item.getLayout();
                } else {
                    layout = null;
                    layout2 = null;
                }
                if (layout != null) {
                    titleTextColor = layout.getTitleTextColor();
                    nameTextColor = layout.getNameTextColor();
                } else {
                    nameTextColor = null;
                    titleTextColor = null;
                }
                titleTextColor2 = layout2 != null ? layout2.getTitleTextColor() : null;
            } else {
                nameTextColor = null;
                titleTextColor2 = null;
                titleTextColor = null;
            }
            long j13 = j10 & 33;
            if (j13 != 0) {
                if (item != null) {
                    str5 = item.getmImageUrl();
                    cta = item.getCta();
                    str4 = item.getmName();
                } else {
                    str5 = null;
                    cta = null;
                    str4 = null;
                }
                itemBorderColor = WidgetUtil.getItemBorderColor(item);
                boolean zIsEmpty = TextUtils.isEmpty(str5);
                z10 = cta == null;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 128 : j10 | 64;
                }
                label = cta != null ? cta.getLabel() : null;
                if ((j10 & 33) != 0) {
                    j10 |= !zIsEmpty ? 512L : 256L;
                }
                i10 = !zIsEmpty ? 0 : 4;
            } else {
                i10 = 0;
                z10 = false;
                label = null;
                str4 = null;
                itemBorderColor = null;
            }
            if ((j10 & 49) == 0 || item == null) {
                j11 = 0;
                str2 = titleTextColor2;
                str = null;
            } else {
                str2 = titleTextColor2;
                str = item.getmTitle();
                j11 = 0;
            }
            str3 = str4;
            gradientDrawable = itemBorderColor;
            j12 = 64;
        } else {
            j11 = 0;
            j12 = 64;
            i10 = 0;
            z10 = false;
            str = null;
            str2 = null;
            str3 = null;
            gradientDrawable = null;
            nameTextColor = null;
            titleTextColor = null;
            label = null;
        }
        int i12 = (j10 & 32) != j11 ? R.drawable.sfs_grid_default_placeholder : 0;
        if ((j10 & 39) != j11) {
            int iSafeUnbox = VI3TfJlk.safeUnbox(num);
            if (sFItemRVViewHolder != null) {
                clickListener = sFItemRVViewHolder.getClickListener(item, iSafeUnbox);
            }
        }
        View.OnClickListener onClickListener = clickListener;
        boolean zIsEmpty2 = (j10 & j12) != j11 ? TextUtils.isEmpty(label) : false;
        long j14 = j10 & 33;
        if (j14 != j11) {
            boolean z11 = z10 ? true : zIsEmpty2;
            if (j14 != j11) {
                j10 |= z11 ? 2048L : 1024L;
            }
            if (z11) {
                i11 = 8;
            }
        }
        if ((j10 & 32) != j11) {
            this.accPcItemLayout.setOnClickListener(this.mCallback69);
            this.btnCtaPc.setOnClickListener(this.mCallback70);
            ClickableRVChildViewHolder.setImageUrl(this.imgItem, null, 0, false, false, i12, null, false, null, true);
        }
        if ((40 & j10) != j11) {
            CommonColorBindings.setDarkForeground(this.accPcItemLayout, customAction);
            CommonColorBindings.setDarkForeground(this.imgItem, customAction);
        }
        if ((j10 & 33) != j11) {
            W7Cnq5.aXYSYCVY(this.accPcItemLayout, gradientDrawable);
            cozkde5.XbU7b.osx7Pl0E(this.btnCtaPc, label);
            this.btnCtaPc.setVisibility(i11);
            this.imgItem.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str3);
        }
        if ((j10 & 41) != j11) {
            AppCompatTextView appCompatTextView = this.btnCtaPc;
            CommonTextBindings.setTextColorWithItem(appCompatTextView, str2, customAction, VI3TfJlk.getColorFromResource(appCompatTextView, R.color.cta_color_regular), VI3TfJlk.getColorFromResource(this.btnCtaPc, R.color.cta_color_dark));
            CommonTextBindings.setTitleTextThemeWithBETextColor(this.tvSubTitle, customAction, titleTextColor, true, false, false);
            CommonTextBindings.setTitleTextThemeWithBETextColor(this.tvTitle, customAction, nameTextColor, false, false, false);
        }
        if ((j10 & 39) != j11) {
            this.imgItem.setOnClickListener(onClickListener);
        }
        if ((j10 & 49) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.tvSubTitle, str);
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

    @Override // net.one97.storefront.databinding.ItemPortraitCarouselBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPortraitCarouselBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPortraitCarouselBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPortraitCarouselBinding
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

    private ItemPortraitCarouselBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[4], (SFBaseImageView) objArr[1], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accPcItemLayout.setTag(null);
        this.btnCtaPc.setTag(null);
        this.imgItem.setTag(null);
        this.tvSubTitle.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback70 = new OnClickListener(this, 2);
        this.mCallback69 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
