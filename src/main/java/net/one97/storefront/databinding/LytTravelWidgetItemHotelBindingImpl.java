package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytTravelWidgetItemHotelBindingImpl extends LytTravelWidgetItemHotelBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gl_start, 4);
    }

    public LytTravelWidgetItemHotelBindingImpl(XbU7b xbU7b, View view) {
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

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        String str;
        String str2;
        String str3;
        String itemSubtitle;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        long j11 = j10 & 5;
        int i11 = 0;
        String iconImageUrl = null;
        if (j11 != 0) {
            if (item != null) {
                str = item.getmName();
                str2 = item.getmTitle();
                cta = item.getCta();
                itemSubtitle = item.getItemSubtitle();
            } else {
                itemSubtitle = null;
                str = null;
                str2 = null;
                cta = null;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean zIsEmpty2 = TextUtils.isEmpty(itemSubtitle);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 16L : 8L;
            }
            if ((j10 & 5) != 0) {
                j10 |= zIsEmpty2 ? 64L : 32L;
            }
            iconImageUrl = cta != null ? cta.getIconImageUrl() : null;
            i10 = zIsEmpty ? 8 : 0;
            i11 = zIsEmpty2 ? 8 : 0;
            str3 = iconImageUrl;
            iconImageUrl = itemSubtitle;
        } else {
            i10 = 0;
            str = null;
            str2 = null;
            str3 = null;
        }
        if ((j10 & 5) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.ivSearchHotel, str3, 0, false, false, 0, null, false, null, false);
            cozkde5.XbU7b.osx7Pl0E(this.tvInfo, iconImageUrl);
            this.tvInfo.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.tvSd, str2);
            this.tvSd.setVisibility(i10);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.mboundView0.setContentDescription(str);
            }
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
            this.mDirtyFlags = 4L;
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

    @Override // net.one97.storefront.databinding.LytTravelWidgetItemHotelBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
    }

    @Override // net.one97.storefront.databinding.LytTravelWidgetItemHotelBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.item != i10) {
            return false;
        }
        setItem((Item) obj);
        return true;
    }

    private LytTravelWidgetItemHotelBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (Guideline) objArr[4], (SFBaseImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.ivSearchHotel.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvInfo.setTag(null);
        this.tvSd.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
