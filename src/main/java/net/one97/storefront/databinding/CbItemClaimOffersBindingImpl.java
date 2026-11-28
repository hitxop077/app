package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CbItemClaimOffersBindingImpl extends CbItemClaimOffersBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback95;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_rcc_view_all, 4);
    }

    public CbItemClaimOffersBindingImpl(XbU7b xbU7b, View view) {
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
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (sFItemRVViewHolder != null) {
            sFItemRVViewHolder.handleDeepLink(item, num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040 A[PHI: r2
  0x0040: PHI (r2v3 long) = (r2v0 long), (r2v7 long) binds: [B:9:0x0021, B:19:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        String titleTextColor;
        String str;
        String str2;
        boolean z10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        CustomAction customAction = this.mCustomAction;
        boolean z11 = false;
        String str3 = null;
        if ((57 & j10) != 0) {
            long j11 = j10 & 33;
            if (j11 == 0) {
                i10 = 0;
            } else {
                boolean zIsEmpty = TextUtils.isEmpty(item != null ? item.getmImageUrl() : null);
                if (j11 != 0) {
                    j10 |= !zIsEmpty ? 128L : 64L;
                }
                if (zIsEmpty) {
                    i10 = 4;
                } else {
                    i10 = 0;
                }
            }
            long j12 = j10 & 41;
            if (j12 != 0) {
                Item.LayoutData layout = item != null ? item.getLayout() : null;
                titleTextColor = layout != null ? layout.getTitleTextColor() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(titleTextColor);
                z10 = !zIsEmpty2;
                if (j12 != 0) {
                    j10 |= !zIsEmpty2 ? 512L : 256L;
                }
            } else {
                z10 = false;
                titleTextColor = null;
            }
            str = ((j10 & 49) == 0 || item == null) ? null : item.getmTitle();
            z11 = z10;
        } else {
            i10 = 0;
            titleTextColor = null;
            str = null;
        }
        long j13 = 41 & j10;
        if (j13 != 0 && z11) {
            str3 = titleTextColor;
        }
        String str4 = str3;
        if ((j10 & 33) != 0) {
            this.ivClaimOffer.setVisibility(i10);
        }
        if (j13 != 0) {
            str2 = str;
            ClickableRVChildViewHolder.loadItemImageUrl(this.ivClaimOffer, item, 0, false, false, 0, null, false, true, customAction);
            CommonTextBindings.setTitleTextThemeWithBETextColor(this.tvClaimOffer, customAction, str4, false, false, false);
        } else {
            str2 = str;
        }
        if ((32 & j10) != r4) {
            this.mboundView0.setOnClickListener(this.mCallback95);
        }
        if ((j10 & 49) != r4) {
            cozkde5.XbU7b.osx7Pl0E(this.tvClaimOffer, str2);
            cozkde5.XbU7b.osx7Pl0E(this.tvRccViewAll, str2);
        }
        if ((j10 & 40) != 0) {
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.tvClaimOffer, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.tvRccViewAll, customAction);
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

    @Override // net.one97.storefront.databinding.CbItemClaimOffersBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.CbItemClaimOffersBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.CbItemClaimOffersBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.CbItemClaimOffersBinding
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

    private CbItemClaimOffersBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (CircularImageView) objArr[1], (SFBaseImageView) objArr[4], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.ivClaimOffer.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.tvClaimOffer.setTag(null);
        this.tvRccViewAll.setTag(null);
        setRootTag(view);
        this.mCallback95 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
