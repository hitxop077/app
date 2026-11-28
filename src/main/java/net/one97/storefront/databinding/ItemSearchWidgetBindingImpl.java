package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import java.util.List;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemVHWithoutRV;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSearchWidgetBindingImpl extends ItemSearchWidgetBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback50;
    private final View.OnClickListener mCallback51;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ItemSearchWidgetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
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

    private boolean onChangeViewItemsGetInt0(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.mTitle) {
            synchronized (this) {
                this.mDirtyFlags |= 32;
            }
            return true;
        }
        if (i10 != BR.itemSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        List<Item> items;
        List<Item> items2;
        if (i10 == 1) {
            SFItemVHWithoutRV sFItemVHWithoutRV = this.mHandler;
            net.one97.storefront.modal.sfcommon.View view2 = this.mView;
            if (sFItemVHWithoutRV == null || view2 == null || (items = view2.getItems()) == null) {
                return;
            }
            sFItemVHWithoutRV.handleDeepLink(items.get(0), 0);
            return;
        }
        if (i10 != 2) {
            return;
        }
        SFItemVHWithoutRV sFItemVHWithoutRV2 = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view3 = this.mView;
        if (sFItemVHWithoutRV2 == null || view3 == null || (items2 = view3.getItems()) == null) {
            return;
        }
        sFItemVHWithoutRV2.handleDeepLink(items2.get(0), 0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        Item item;
        String itemSubtitle;
        int i10;
        int i11;
        long j12;
        String str2;
        boolean zIsEmpty;
        long j13;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        if ((227 & j10) != 0) {
            List<Item> items = view != null ? view.getItems() : null;
            item = items != null ? items.get(0) : null;
            updateRegistration(0, item);
            long j14 = j10 & 195;
            if (j14 != 0) {
                itemSubtitle = item != null ? item.getItemSubtitle() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(itemSubtitle);
                if (j14 != 0) {
                    j10 |= zIsEmpty2 ? 2048L : 1024L;
                }
                if (zIsEmpty2) {
                    i10 = 8;
                }
                j12 = j10 & 163;
                if (j12 != 0) {
                    if (item != null) {
                        str2 = item.getmTitle();
                    } else {
                        str2 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str2);
                    if (j12 != 0) {
                        if (zIsEmpty) {
                            j13 = 512;
                        } else {
                            j13 = 256;
                        }
                        j10 |= j13;
                    }
                    i11 = zIsEmpty ? 8 : 0;
                    str = str2;
                    j11 = 0;
                } else {
                    j11 = 0;
                    str = null;
                    i11 = 0;
                }
            } else {
                itemSubtitle = null;
            }
            i10 = 0;
            j12 = j10 & 163;
            if (j12 != 0) {
                if (item != null) {
                    str2 = item.getmTitle();
                } else {
                    str2 = null;
                }
                zIsEmpty = TextUtils.isEmpty(str2);
                if (j12 != 0) {
                    if (zIsEmpty) {
                        j13 = 512;
                    } else {
                        j13 = 256;
                    }
                    j10 |= j13;
                }
                if (zIsEmpty) {
                }
                str = str2;
                j11 = 0;
            } else {
                j11 = 0;
                str = null;
                i11 = 0;
            }
        } else {
            j11 = 0;
            str = null;
            item = null;
            itemSubtitle = null;
            i10 = 0;
            i11 = 0;
        }
        if ((j10 & 128) != j11) {
            this.image.setOnClickListener(this.mCallback50);
            this.subtitle.setOnClickListener(this.mCallback51);
        }
        if ((131 & j10) != j11) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.image, item, 0, false, null);
        }
        if ((144 & j10) != j11) {
            CommonColorBindings.setTransparentBGForDark(this.mboundView0, customAction);
            CommonTextBindings.setTitleTextTheme(this.title, customAction);
        }
        if ((j10 & 195) != j11) {
            this.subtitle.setVisibility(i10);
            this.subtitle.setText(itemSubtitle);
        }
        if ((j10 & 163) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.title, str);
            this.title.setVisibility(i11);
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
            this.mDirtyFlags = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeViewItemsGetInt0((Item) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemSearchWidgetBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSearchWidgetBinding
    public void setHandler(SFItemVHWithoutRV sFItemVHWithoutRV) {
        this.mHandler = sFItemVHWithoutRV;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSearchWidgetBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SFItemVHWithoutRV) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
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

    @Override // net.one97.storefront.databinding.ItemSearchWidgetBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemSearchWidgetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SFBaseImageView) objArr[2], (TextView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.image.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.subtitle.setTag(null);
        this.title.setTag(null);
        setRootTag(view);
        this.mCallback50 = new OnClickListener(this, 1);
        this.mCallback51 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
