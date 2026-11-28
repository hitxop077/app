package net.one97.storefront.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRowBindingImpl extends ItemRowBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback113;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guide_start, 11);
        sparseIntArray.put(R.id.guide_end, 12);
    }

    public ItemRowBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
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
        String str;
        String str2;
        String rupeesFormat;
        String str3;
        String str4;
        String str5;
        Context context;
        CustomAction customAction;
        String str6;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str7;
        String offerText;
        String rupeesFormat2;
        String str8;
        int i16;
        int i17;
        String offerText2;
        CustomAction customAction2;
        String offerSubText;
        String badgeText;
        Context context2;
        int promoTextColor;
        boolean zHasOfferText;
        boolean zHasSubOfferText;
        boolean zHasBadge;
        String actualPrice;
        String discount;
        String offerPrice;
        boolean zIsDiscounted;
        boolean sponsored;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        String badgeUrl = null;
        if ((j10 & 13) != 0) {
            long j11 = j10 & 9;
            if (j11 != 0) {
                if (item != null) {
                    actualPrice = item.getActualPrice();
                    zIsDiscounted = item.isDiscounted();
                    discount = item.getDiscount();
                    str8 = item.getmName();
                    offerPrice = item.getOfferPrice();
                    sponsored = item.getSponsored();
                } else {
                    actualPrice = null;
                    discount = null;
                    str8 = null;
                    offerPrice = null;
                    zIsDiscounted = false;
                    sponsored = false;
                }
                if (j11 != 0) {
                    j10 |= zIsDiscounted ? 2048L : 1024L;
                }
                if ((j10 & 9) != 0) {
                    j10 |= sponsored ? 128L : 64L;
                }
                rupeesFormat = StringUtils.getRupeesFormat(actualPrice);
                i16 = zIsDiscounted ? 0 : 8;
                offerText = StringUtils.getOfferText(discount);
                rupeesFormat2 = StringUtils.getRupeesFormat(offerPrice);
                i17 = sponsored ? 0 : 8;
            } else {
                rupeesFormat = null;
                offerText = null;
                rupeesFormat2 = null;
                str8 = null;
                i16 = 0;
                i17 = 0;
            }
            String str9 = item != null ? item.getmImageUrl() : null;
            if (sFItemRVViewHolder != null) {
                badgeUrl = sFItemRVViewHolder.getBadgeUrl(item);
                offerSubText = sFItemRVViewHolder.getOfferSubText(item);
                badgeText = sFItemRVViewHolder.getBadgeText(item);
                promoTextColor = sFItemRVViewHolder.getPromoTextColor(item);
                zHasOfferText = sFItemRVViewHolder.hasOfferText(item);
                zHasSubOfferText = sFItemRVViewHolder.hasSubOfferText(item);
                context2 = sFItemRVViewHolder.getContext();
                zHasBadge = sFItemRVViewHolder.hasBadge(item);
                offerText2 = sFItemRVViewHolder.getOfferText(item);
                customAction2 = sFItemRVViewHolder.getmCustomAction();
            } else {
                offerText2 = null;
                customAction2 = null;
                offerSubText = null;
                badgeText = null;
                context2 = null;
                promoTextColor = 0;
                zHasOfferText = false;
                zHasSubOfferText = false;
                zHasBadge = false;
            }
            if ((j10 & 13) != 0) {
                j10 |= zHasOfferText ? 32L : 16L;
            }
            if ((j10 & 13) != 0) {
                j10 |= zHasSubOfferText ? 8192L : 4096L;
            }
            if ((j10 & 13) != 0) {
                j10 |= zHasBadge ? 512L : 256L;
            }
            int i18 = zHasOfferText ? 0 : 8;
            int i19 = zHasSubOfferText ? 0 : 8;
            i10 = i16;
            i11 = i17;
            str3 = offerSubText;
            str4 = offerText2;
            str = offerText;
            int i20 = i18;
            customAction = customAction2;
            str2 = str8;
            i12 = zHasBadge ? 0 : 8;
            str7 = badgeText;
            i13 = i19;
            context = context2;
            str6 = badgeUrl;
            badgeUrl = rupeesFormat2;
            str5 = str9;
            i14 = promoTextColor;
            i15 = i20;
        } else {
            str = null;
            str2 = null;
            rupeesFormat = null;
            str3 = null;
            str4 = null;
            str5 = null;
            context = null;
            customAction = null;
            str6 = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            str7 = null;
        }
        long j12 = j10;
        if ((j10 & 9) != r4) {
            cozkde5.XbU7b.osx7Pl0E(this.SFRobotoTextView, badgeUrl);
            cozkde5.XbU7b.osx7Pl0E(this.SFRobotoTextView2, rupeesFormat);
            this.SFRobotoTextView2.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.SFRobotoTextView3, str);
            this.SFRobotoTextView3.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.caption, str2);
            this.itemAddTag.setVisibility(i11);
        }
        if ((j12 & 13) != r4) {
            cozkde5.XbU7b.osx7Pl0E(this.badgeTV, str7);
            this.badgeTV.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.cashbackText, str3);
            this.cashbackText.setVisibility(i13);
            cozkde5.XbU7b.osx7Pl0E(this.offerText, str4);
            this.offerText.setTextColor(i14);
            this.offerText.setVisibility(i15);
            ClickableRVChildViewHolder.setImageUrl(this.rowImage, str5, 0, false, false, 0, context, false, customAction, false);
            this.tickImage.setVisibility(i12);
            ClickableRVChildViewHolder.setImageUrl(this.tickImage, str6, 0, false, false, 0, null, false, null, false);
        }
        if ((j12 & 8) != 0) {
            this.rowImage.setOnClickListener(this.mCallback113);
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

    @Override // net.one97.storefront.databinding.ItemRowBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRowBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRowBinding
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
        if (BR.handler != i10) {
            return false;
        }
        setHandler((SFItemRVViewHolder) obj);
        return true;
    }

    private ItemRowBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFRobotoTextView) objArr[4], (SFRobotoTextView) objArr[5], (SFRobotoTextView) objArr[6], (TextView) objArr[10], (SFRobotoTextView) objArr[3], (TextView) objArr[8], (Guideline) objArr[12], (Guideline) objArr[11], (TextView) objArr[2], (TextView) objArr[7], (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[1], (SFBaseImageView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.SFRobotoTextView.setTag(null);
        this.SFRobotoTextView2.setTag(null);
        this.SFRobotoTextView3.setTag(null);
        this.badgeTV.setTag(null);
        this.caption.setTag(null);
        this.cashbackText.setTag(null);
        this.itemAddTag.setTag(null);
        this.offerText.setTag(null);
        this.parentLayout.setTag(null);
        this.rowImage.setTag(null);
        this.tickImage.setTag(null);
        setRootTag(view);
        this.mCallback113 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
