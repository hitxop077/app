package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.view.customviews.StrikeThroughTextView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.Tabbed1GridItemViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Tabbed1GridItemNewBindingImpl extends Tabbed1GridItemNewBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback136;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ll_rating_discount_lock, 6);
        sparseIntArray.put(R.id.iv_lock, 7);
        sparseIntArray.put(R.id.iv_rating_star, 8);
        sparseIntArray.put(R.id.tv_discount_rating, 9);
        sparseIntArray.put(R.id.title, 10);
        sparseIntArray.put(R.id.subtitle1, 11);
    }

    public Tabbed1GridItemNewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        Tabbed1GridItemViewHolder tabbed1GridItemViewHolder = this.mHandler;
        CJRGridProduct cJRGridProduct = this.mItem;
        Integer num = this.mPosition;
        if (tabbed1GridItemViewHolder != null) {
            tabbed1GridItemViewHolder.handleGridDeepLink(cJRGridProduct, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRGridProduct cJRGridProduct = this.mItem;
        CustomAction customAction = this.mCustomAction;
        long j11 = j10 & 65;
        int i10 = 0;
        String product_grid_title_strikethrough = null;
        if (j11 != 0) {
            CJRGridProduct.Attribute attribute = cJRGridProduct != null ? cJRGridProduct.getAttribute() : null;
            product_grid_title_strikethrough = attribute != null ? attribute.getProduct_grid_title_strikethrough() : null;
            boolean zIsEmpty = TextUtils.isEmpty(product_grid_title_strikethrough);
            if (j11 != 0) {
                j10 |= !zIsEmpty ? 256L : 128L;
            }
            if (zIsEmpty) {
                i10 = 8;
            }
        }
        int i11 = i10;
        if ((96 & j10) != 0) {
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.itemBrandName, customAction);
            str = product_grid_title_strikethrough;
            ClickableRVChildViewHolder.setImageUrl(this.itemImage1, null, 0, false, false, 0, null, false, customAction, true);
            ClickableRVChildViewHolder.setImageUrl(this.itemImage1Mask, null, 0, false, false, 0, null, false, customAction, false);
            CommonTextBindings.setSubtitleTextThemeWithoutFontChange(this.itemName1, customAction);
        } else {
            str = product_grid_title_strikethrough;
        }
        if ((64 & j10) != r4) {
            RoundedImageViewUtility.setRoundedImageCornerRadius(this.itemImage1, 12);
            RoundedImageViewUtility.setRoundedImageCornerRadius(this.itemImage1Mask, 12);
            this.toplayout.setOnClickListener(this.mCallback136);
        }
        if ((j10 & 65) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.strikeTitle, str);
            this.strikeTitle.setVisibility(i11);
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
            this.mDirtyFlags = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.Tabbed1GridItemNewBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1GridItemNewBinding
    public void setHandler(Tabbed1GridItemViewHolder tabbed1GridItemViewHolder) {
        this.mHandler = tabbed1GridItemViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1GridItemNewBinding
    public void setItem(CJRGridProduct cJRGridProduct) {
        this.mItem = cJRGridProduct;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1GridItemNewBinding
    public void setOfferTag(Boolean bool) {
        this.mOfferTag = bool;
    }

    @Override // net.one97.storefront.databinding.Tabbed1GridItemNewBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1GridItemNewBinding
    public void setShowRating(Boolean bool) {
        this.mShowRating = bool;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((CJRGridProduct) obj);
            return true;
        }
        if (BR.showRating == i10) {
            setShowRating((Boolean) obj);
            return true;
        }
        if (BR.offerTag == i10) {
            setOfferTag((Boolean) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((Tabbed1GridItemViewHolder) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private Tabbed1GridItemNewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (SFRobotoTextView) objArr[4], (RoundedImageViewUtility) objArr[1], (RoundedImageViewUtility) objArr[2], (SFRobotoTextView) objArr[5], (SFBaseImageView) objArr[7], (SFBaseImageView) objArr[8], (LinearLayout) objArr[6], (StrikeThroughTextView) objArr[3], (TextView) objArr[11], (TextView) objArr[10], (ConstraintLayout) objArr[0], (TextView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.itemBrandName.setTag(null);
        this.itemImage1.setTag(null);
        this.itemImage1Mask.setTag(null);
        this.itemName1.setTag(null);
        this.strikeTitle.setTag(null);
        this.toplayout.setTag(null);
        setRootTag(view);
        this.mCallback136 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
