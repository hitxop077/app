package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytIframeBannerBindingImpl extends LytIframeBannerBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback46;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.webview_stub, 2);
    }

    public LytIframeBannerBindingImpl(XbU7b xbU7b, View view) {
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

    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        int bannerCornerRadius;
        String str;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        if ((j10 & 13) != 0) {
            long j11 = j10 & 9;
            if (j11 != 0) {
                if (item != null) {
                    bannerCornerRadius = item.getBannerCornerRadius();
                    str = item.getmImageUrl();
                } else {
                    str = null;
                    bannerCornerRadius = 0;
                }
                boolean zIsEmpty = TextUtils.isEmpty(str);
                if (j11 != 0) {
                    j10 |= !zIsEmpty ? 32L : 16L;
                }
                i10 = !zIsEmpty ? 0 : 8;
            } else {
                i10 = 0;
                bannerCornerRadius = 0;
            }
        } else {
            i10 = 0;
            bannerCornerRadius = 0;
        }
        if ((9 & j10) != 0) {
            this.avatar.setVisibility(i10);
            ClickableRVChildViewHolder.setImagePostMeasure(this.avatar, item, bannerCornerRadius, false, null);
            if (this.webviewStub.zPJpxWz()) {
                this.webviewStub.dUI84().setVariable(BR.itemData, item);
            }
        }
        if ((8 & j10) != 0) {
            this.avatar.setOnClickListener(this.mCallback46);
        }
        if ((j10 & 13) != 0) {
            CommonAccessibilityBindings.setBannerContentDescription(this.avatar, num, item);
        }
        if (this.webviewStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.webviewStub.dUI84());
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

    @Override // net.one97.storefront.databinding.LytIframeBannerBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytIframeBannerBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytIframeBannerBinding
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

    private LytIframeBannerBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFImageView) objArr[1], new Gyx10a((ViewStub) objArr[2]));
        this.mDirtyFlags = -1L;
        this.accViewPagerLayout.setTag(null);
        this.avatar.setTag(null);
        this.webviewStub.qLLw0g(this);
        setRootTag(view);
        this.mCallback46 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
