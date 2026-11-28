package net.one97.storefront.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ItemCarouselFourTickerBindingImpl extends ItemCarouselFourTickerBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback13;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.img_ripple, 5);
        sparseIntArray.put(R.id.lottie_tag_shine, 6);
    }

    public ItemCarouselFourTickerBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String str;
        String subTitleColor;
        String str2;
        String str3;
        int i10;
        SFTextColor sFTextColorCreateSfTextColorXML;
        SFTextColor sFTextColorCreateSfTextColorXML2;
        String subtitle2;
        String str4;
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
        long j13 = 17;
        SFBgColor sFBgColorCreateSfBgColorXML = null;
        if ((31 & j10) != 0) {
            long j14 = j10 & 17;
            if (j14 != 0) {
                if (item != null) {
                    subtitle2 = item.getSubtitle2();
                    str4 = item.getmName();
                    layoutData = item.mLayout;
                } else {
                    layoutData = null;
                    subtitle2 = null;
                    str4 = null;
                }
                boolean zIsEmpty = StringUtils.isEmpty(str4);
                str = layoutData != null ? layoutData.mLabel : null;
                if (j14 != 0) {
                    j10 |= !zIsEmpty ? 64L : 32L;
                }
                if (zIsEmpty) {
                    i10 = 8;
                }
                if ((j10 & 25) != j11 || item == null) {
                    subTitleColor = null;
                } else {
                    subTitleColor = item.getSubTitleColor();
                }
                str2 = subtitle2;
                str3 = str4;
                j12 = 25;
            } else {
                j11 = 0;
                str = null;
                subtitle2 = null;
                str4 = null;
            }
            i10 = 0;
            if ((j10 & 25) != j11) {
                subTitleColor = null;
            } else {
                subTitleColor = null;
            }
            str2 = subtitle2;
            str3 = str4;
            j12 = 25;
        } else {
            j11 = 0;
            j12 = 25;
            str = null;
            subTitleColor = null;
            str2 = null;
            str3 = null;
            i10 = 0;
        }
        long j15 = j10 & 19;
        int iSafeUnbox = j15 != j11 ? VI3TfJlk.safeUnbox(num) : 0;
        long j16 = j10 & 21;
        Context context = (j16 == j11 || sFItemRVViewHolder == null) ? null : sFItemRVViewHolder.getContext();
        long j17 = j10 & j12;
        if (j17 != j11) {
            if ((j10 & 24) != j11) {
                sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.LABEL_TEXT_COLOR, VI3TfJlk.getColorFromResource(this.tvLabel, R.color.color_text_101010), null, customAction);
                sFBgColorCreateSfBgColorXML = SFPaletteUtility.createSfBgColorXML(SFPalette.BG.ITEM_RIPPLE_COLOR, VI3TfJlk.getColorFromResource(this.image1, R.color.gray_background_color), null, customAction);
            } else {
                sFTextColorCreateSfTextColorXML2 = null;
            }
            sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.tvSubtitle, R.color.color_text_101010), subTitleColor, customAction);
        } else {
            j10 = j10;
            j13 = 17;
            sFTextColorCreateSfTextColorXML = null;
            sFTextColorCreateSfTextColorXML2 = null;
        }
        if ((j10 & 16) != j11) {
            this.accCarouselTickerContainer.setOnClickListener(this.mCallback13);
        }
        if ((j10 & 24) != j11) {
            SFPaletteUtility.setSfBgColorOnDataBinding(this.image1, sFBgColorCreateSfBgColorXML);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvLabel, sFTextColorCreateSfTextColorXML2);
            CommonTextBindings.setItemTextThemeRevampGrp(this.tvName, customAction);
        }
        if (j16 != j11) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.image1, item, 17, false, context);
        }
        if ((j10 & j13) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str);
            cozkde5.XbU7b.osx7Pl0E(this.tvName, str3);
            this.tvName.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.tvSubtitle, str2);
        }
        if (j15 != j11) {
            CommonAccessibilityBindings.setItemContentDescription(this.tvName, item, iSafeUnbox, false);
        }
        if (j17 != j11) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvSubtitle, sFTextColorCreateSfTextColorXML);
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

    @Override // net.one97.storefront.databinding.ItemCarouselFourTickerBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselFourTickerBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselFourTickerBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselFourTickerBinding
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

    private ItemCarouselFourTickerBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFImageView) objArr[1], (SFBaseImageView) objArr[5], (LottieAnimationView) objArr[6], (TextView) objArr[2], (SFRobotoTextView) objArr[3], (SFRobotoTextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.accCarouselTickerContainer.setTag(null);
        this.image1.setTag(null);
        this.tvLabel.setTag(null);
        this.tvName.setTag(null);
        this.tvSubtitle.setTag(null);
        setRootTag(view);
        this.mCallback13 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
