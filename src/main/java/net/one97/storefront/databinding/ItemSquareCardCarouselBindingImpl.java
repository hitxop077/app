package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSquareCardCarouselBindingImpl extends ItemSquareCardCarouselBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback67;
    private long mDirtyFlags;

    public ItemSquareCardCarouselBindingImpl(XbU7b xbU7b, View view) {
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

    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        String str3;
        View.OnClickListener clickListener;
        long j11;
        CustomAction customAction;
        String str4;
        String str5;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction2 = this.mCustomAction;
        int i10 = 0;
        if ((63 & j10) != 0) {
            str = ((j10 & 41) == 0 || item == null) ? null : item.getmImageUrl();
            long j12 = j10 & 49;
            if (j12 != 0) {
                str3 = item != null ? item.getmTitle() : null;
                boolean zIsEmpty = TextUtils.isEmpty(str3);
                if (j12 != 0) {
                    j10 |= zIsEmpty ? 128L : 64L;
                }
                if (zIsEmpty) {
                    i10 = 8;
                }
            } else {
                str3 = null;
            }
            str2 = ((j10 & 33) == 0 || item == null) ? null : item.getmName();
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        long j13 = j10 & 39;
        if (j13 != 0) {
            int iSafeUnbox = VI3TfJlk.safeUnbox(num);
            if (sFItemRVViewHolder != null) {
                clickListener = sFItemRVViewHolder.getClickListener(item, iSafeUnbox);
            } else {
                clickListener = null;
            }
        } else {
            clickListener = null;
        }
        long j14 = j10 & 41;
        if ((32 & j10) != 0) {
            this.accLlParent.setOnClickListener(this.mCallback67);
            RoundedImageViewUtility.setRoundedImageCornerRadius(this.iconIv, 12);
        }
        if (j13 != 0) {
            this.iconIv.setOnClickListener(clickListener);
        }
        if (j14 != 0) {
            str5 = str3;
            str4 = str2;
            j11 = 0;
            ClickableRVChildViewHolder.setImageUrl(this.iconIv, str, 0, false, false, 0, null, false, customAction2, false);
            customAction = customAction2;
        } else {
            j11 = 0;
            customAction = customAction2;
            str4 = str2;
            str5 = str3;
        }
        if ((j10 & 33) != j11) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.nameTv.setContentDescription(str4);
            }
            cozkde5.XbU7b.osx7Pl0E(this.nameTv, str4);
        }
        if ((40 & j10) != j11) {
            TextView textView = this.nameTv;
            CommonTextBindings.setTextColorWithItem(textView, 0, customAction, VI3TfJlk.getColorFromResource(textView, R.color.sf_white), VI3TfJlk.getColorFromResource(this.nameTv, R.color.widget_bg_color_regular));
        }
        if ((j10 & 49) != j11) {
            this.titleTv.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.titleTv, str5);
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

    @Override // net.one97.storefront.databinding.ItemSquareCardCarouselBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSquareCardCarouselBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSquareCardCarouselBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSquareCardCarouselBinding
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

    private ItemSquareCardCarouselBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RelativeLayout) objArr[0], (RoundedImageViewUtility) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.accLlParent.setTag(null);
        this.iconIv.setTag(null);
        this.nameTv.setTag(null);
        this.titleTv.setTag(null);
        setRootTag(view);
        this.mCallback67 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
