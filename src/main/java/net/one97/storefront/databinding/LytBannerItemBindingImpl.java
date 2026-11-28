package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LytBannerItemBindingImpl extends LytBannerItemBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ticker_compose_view, 2);
    }

    public LytBannerItemBindingImpl(XbU7b xbU7b, View view) {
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

    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[PHI: r2
  0x0053: PHI (r2v4 long) = (r2v0 long), (r2v6 long) binds: [B:13:0x0030, B:23:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int bannerCornerRadius;
        int i10;
        View.OnClickListener clickListener;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if ((j10 & 15) != 0) {
            bannerCornerRadius = (j10 & 11) != 0 ? HomeRevampV3.getBannerCornerRadius(sFItemRVViewHolder, item) : 0;
            long j12 = j10 & 9;
            if (j12 == 0) {
                i10 = 0;
            } else {
                boolean zIsEmpty = TextUtils.isEmpty(item != null ? item.getmImageUrl() : null);
                if (j12 != 0) {
                    j10 |= !zIsEmpty ? 32L : 16L;
                }
                if (zIsEmpty) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            }
            j11 = 15;
            int iSafeUnbox = VI3TfJlk.safeUnbox(num);
            if (sFItemRVViewHolder != null) {
                clickListener = sFItemRVViewHolder.getClickListener(item, iSafeUnbox);
            }
            if ((j10 & j11) != 0) {
                this.accViewPagerLayout.setOnClickListener(clickListener);
            }
            if ((j10 & 11) != 0) {
                CommonColorBindings.setV3Foreground(this.accViewPagerLayout, sFItemRVViewHolder, item);
                ClickableRVChildViewHolder.setImagePostMeasure(this.avatar, item, bannerCornerRadius, false, null);
            }
            if ((j10 & 9) != 0) {
                this.avatar.setVisibility(i10);
            }
            if ((j10 & 13) != 0) {
                CommonAccessibilityBindings.setBannerContentDescription(this.avatar, num, item);
            }
        }
        j11 = 15;
        bannerCornerRadius = 0;
        i10 = 0;
        clickListener = null;
        if ((j10 & j11) != 0) {
            this.accViewPagerLayout.setOnClickListener(clickListener);
        }
        if ((j10 & 11) != 0) {
            CommonColorBindings.setV3Foreground(this.accViewPagerLayout, sFItemRVViewHolder, item);
            ClickableRVChildViewHolder.setImagePostMeasure(this.avatar, item, bannerCornerRadius, false, null);
        }
        if ((j10 & 9) != 0) {
            this.avatar.setVisibility(i10);
        }
        if ((j10 & 13) != 0) {
            CommonAccessibilityBindings.setBannerContentDescription(this.avatar, num, item);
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

    @Override // net.one97.storefront.databinding.LytBannerItemBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytBannerItemBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytBannerItemBinding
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

    private LytBannerItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFImageView) objArr[1], (ComposeView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accViewPagerLayout.setTag(null);
        this.avatar.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
