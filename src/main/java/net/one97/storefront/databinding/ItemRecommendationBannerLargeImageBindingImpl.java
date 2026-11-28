package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFRecoItemVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRecommendationBannerLargeImageBindingImpl extends ItemRecommendationBannerLargeImageBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback72;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ItemRecommendationBannerLargeImageBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.itemSubtitle) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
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
        SFRecoItemVH sFRecoItemVH = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (sFRecoItemVH != null) {
            sFRecoItemVH.handleDeepLink(item, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        int i11;
        String itemSubtitle;
        String str;
        String str2;
        String str3;
        String str4;
        Context context;
        CustomAction customAction;
        String label;
        String subTitleColor;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        SFRecoItemVH sFRecoItemVH = this.mHandler;
        if ((61 & j10) != 0) {
            String str5 = ((j10 & 37) == 0 || item == null) ? null : item.getmImageUrl();
            if ((j10 & 33) != 0) {
                if (item != null) {
                    cta = item.getCta();
                    subTitleColor = item.getSubTitleColor();
                } else {
                    cta = null;
                    subTitleColor = null;
                }
                label = cta != null ? cta.getLabel() : null;
            } else {
                label = null;
                subTitleColor = null;
            }
            String str6 = ((j10 & 49) == 0 || item == null) ? null : item.getmTitle();
            long j11 = j10 & 41;
            if (j11 != 0) {
                itemSubtitle = item != null ? item.getItemSubtitle() : null;
                boolean zIsEmpty = TextUtils.isEmpty(itemSubtitle);
                if (j11 != 0) {
                    j10 |= zIsEmpty ? 640L : 320L;
                }
                str = label;
                str2 = subTitleColor;
                str3 = str6;
                i10 = zIsEmpty ? 2 : 1;
                str4 = str5;
                i11 = zIsEmpty ? 8 : 0;
            } else {
                i10 = 0;
                itemSubtitle = null;
                str = label;
                str2 = subTitleColor;
                str3 = str6;
                str4 = str5;
                i11 = 0;
            }
        } else {
            i10 = 0;
            i11 = 0;
            itemSubtitle = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        long j12 = 37 & j10;
        if (j12 == r4 || sFRecoItemVH == null) {
            context = null;
            customAction = null;
        } else {
            CustomAction customAction2 = sFRecoItemVH.getmCustomAction();
            context = sFRecoItemVH.getContext();
            customAction = customAction2;
        }
        if ((32 & j10) != r4) {
            ClickableRVChildViewHolder.setImageUrl(this.bgImage, null, 17, false, false, 0, null, false, null, false);
            this.mboundView0.setOnClickListener(this.mCallback72);
        }
        if ((33 & j10) != r4) {
            cozkde5.XbU7b.osx7Pl0E(this.cta, str);
            CommonTextBindings.setTextColor(this.subTitle, str2);
        }
        if (j12 != r4) {
            ClickableRVChildViewHolder.setImageUrl(this.image, str4, 3, false, false, 0, context, false, customAction, false);
        }
        if ((j10 & 41) != r4) {
            this.subTitle.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.subTitle, itemSubtitle);
            this.title.setLines(i10);
        }
        if ((j10 & 49) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.title, str3);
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

    @Override // net.one97.storefront.databinding.ItemRecommendationBannerLargeImageBinding
    public void setHandler(SFRecoItemVH sFRecoItemVH) {
        this.mHandler = sFRecoItemVH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecommendationBannerLargeImageBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecommendationBannerLargeImageBinding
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
        setHandler((SFRecoItemVH) obj);
        return true;
    }

    private ItemRecommendationBannerLargeImageBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFBaseImageView) objArr[1], (SFRobotoTextView) objArr[5], (SFBaseImageView) objArr[3], (SFRobotoTextView) objArr[4], (SFRobotoTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.bgImage.setTag(null);
        this.cta.setTag(null);
        this.image.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.subTitle.setTag(null);
        this.title.setTag(null);
        setRootTag(view);
        this.mCallback72 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
