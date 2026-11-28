package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemTipSmartRemainderBindingImpl extends ItemTipSmartRemainderBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    public ItemTipSmartRemainderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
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

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0051 A[PHI: r2
  0x0051: PHI (r2v3 long) = (r2v0 long), (r2v10 long) binds: [B:18:0x003a, B:25:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        int i11;
        Context context;
        String str;
        String str2;
        String verticalName;
        String str3;
        int i12;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        int i13 = 0;
        if ((j10 & 23) != 0) {
            str = item != null ? item.getmImageUrl() : null;
            context = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getContext() : null;
            verticalName = view != null ? view.getVerticalName() : null;
            long j11 = j10 & 17;
            if (j11 != 0) {
                boolean zIsEmpty = TextUtils.isEmpty(str);
                if (j11 != 0) {
                    j10 |= zIsEmpty ? 64L : 32L;
                }
                if (zIsEmpty) {
                    i12 = 4;
                } else {
                    i12 = 0;
                }
            } else {
                i12 = 0;
            }
            long j12 = j10 & 17;
            if (j12 != 0) {
                str2 = item != null ? item.getmName() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(str2);
                if (j12 != 0) {
                    j10 |= zIsEmpty2 ? 1024L : 512L;
                }
                int i14 = !zIsEmpty2 ? 1 : 0;
                i13 = zIsEmpty2 ? 8 : 0;
                if ((j10 & 17) != 0) {
                    j10 |= !zIsEmpty2 ? 256L : 128L;
                }
                i11 = i13;
                i13 = i14;
            } else {
                i11 = 0;
                str2 = null;
            }
            i10 = i12;
        } else {
            i10 = 0;
            i11 = 0;
            context = null;
            str = null;
            str2 = null;
            verticalName = null;
        }
        long j13 = j10 & 24;
        long j14 = 17 & j10;
        if (j14 != 0) {
            if (i13 == 0) {
                str2 = "";
            }
            str3 = str2;
        } else {
            str3 = null;
        }
        if ((j10 & 21) != 0) {
            RecoWidgetViewBindings.setItemBG(this.clRecco, item, context, null);
        }
        if (j14 != 0) {
            this.ivRecco.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.tvReccoName, str3);
            this.tvReccoName.setVisibility(i11);
        }
        if ((j10 & 23) != 0) {
            RecoWidgetViewBindings.setCircularImage(this.ivRecco, str, context, verticalName, 0, null);
        }
        if (j13 != 0) {
            CommonTextBindings.setTitleTextTheme(this.tvReccoName, customAction);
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
        if (i10 == 0) {
            return onChangeItem((Item) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemTipSmartRemainderBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemTipSmartRemainderBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemTipSmartRemainderBinding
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
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemTipSmartRemainderBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemTipSmartRemainderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ConstraintLayout) objArr[1], (SFBaseImageView) objArr[2], (AppCompatTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.clRecco.setTag(null);
        this.ivRecco.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        this.tvReccoName.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
