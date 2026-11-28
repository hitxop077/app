package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfsItemCarouselToiBindingImpl extends SfsItemCarouselToiBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback86;
    private long mDirtyFlags;

    public SfsItemCarouselToiBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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
                this.mDirtyFlags |= 16;
            }
            return true;
        }
        if (i10 != BR.mTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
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
        String str3;
        String str4;
        long j11;
        String str5;
        String str6;
        String iconUrl;
        String description;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        CustomAction customAction = this.mCustomAction;
        int i10 = 0;
        String itemSubtitle = null;
        if ((121 & j10) != 0) {
            String str7 = ((j10 & 73) == 0 || item == null) ? null : item.getmImageUrl();
            long j12 = j10 & 65;
            if (j12 != 0) {
                if (item != null) {
                    iconUrl = item.getIconUrl();
                    description = item.getDescription();
                } else {
                    iconUrl = null;
                    description = null;
                }
                boolean z10 = iconUrl != null;
                if (j12 != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
                if (!z10) {
                    i10 = 4;
                }
            } else {
                iconUrl = null;
                description = null;
            }
            str3 = ((j10 & 97) == 0 || item == null) ? null : item.getmTitle();
            if ((j10 & 81) != 0 && item != null) {
                itemSubtitle = item.getItemSubtitle();
            }
            String str8 = itemSubtitle;
            itemSubtitle = str7;
            str2 = str8;
            str = description;
            str4 = iconUrl;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        long j13 = 73 & j10;
        if ((65 & j10) != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.bgImage.setContentDescription(str);
            }
            this.iconImage.setVisibility(i10);
            RecoWidgetViewBindings.setCircularImage(this.iconImage, str4, null, null, 0, null);
        }
        if (j13 != 0) {
            str5 = str2;
            str6 = str3;
            j11 = 0;
            ClickableRVChildViewHolder.setImageUrl(this.bgImage, itemSubtitle, 22, false, false, 0, null, false, customAction, true);
        } else {
            j11 = 0;
            str5 = str2;
            str6 = str3;
        }
        if ((72 & j10) != j11) {
            CommonColorBindings.setDarkForeground(this.one, customAction);
            CommonTextBindings.setTitleTextTheme(this.title, customAction);
            CommonTextBindings.setSubtitleTextTheme(this.titletxt, customAction);
        }
        if ((64 & j10) != j11) {
            this.one.setOnClickListener(this.mCallback86);
        }
        if ((j10 & 97) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.title, str6);
        }
        if ((j10 & 81) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.titletxt, str5);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.SfsItemCarouselToiBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfsItemCarouselToiBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfsItemCarouselToiBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfsItemCarouselToiBinding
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

    private SfsItemCarouselToiBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFBaseImageView) objArr[1], (SFBaseImageView) objArr[2], (ConstraintLayout) objArr[0], (SFRobotoTextView) objArr[4], (SFRobotoTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.bgImage.setTag(null);
        this.iconImage.setTag(null);
        this.one.setTag(null);
        this.title.setTag(null);
        this.titletxt.setTag(null);
        setRootTag(view);
        this.mCallback86 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
