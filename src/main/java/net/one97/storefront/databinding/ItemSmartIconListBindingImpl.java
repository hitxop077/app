package net.one97.storefront.databinding;

import android.content.Context;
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
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSmartIconListBindingImpl extends ItemSmartIconListBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback5;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_label, 4);
    }

    public ItemSmartIconListBindingImpl(XbU7b xbU7b, View view) {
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

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (sFItemRVViewHolder != null) {
            sFItemRVViewHolder.handleDeepLink(item, num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a5 A[PHI: r2
  0x00a5: PHI (r2v2 long) = (r2v1 long), (r2v7 long) binds: [B:40:0x0090, B:49:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String nameIntial;
        String str;
        Context context;
        int i10;
        boolean zIsEmpty;
        int i11;
        String str2;
        String str3;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        if ((j10 & 21) != 0) {
            long j11 = j10 & 17;
            if (j11 != 0) {
                if (item != null) {
                    str3 = item.getmImageUrl();
                    str2 = item.getmName();
                } else {
                    str3 = null;
                    str2 = null;
                }
                zIsEmpty = TextUtils.isEmpty(str3);
                if (j11 != 0) {
                    j10 = zIsEmpty ? j10 | 256 : j10 | 128;
                }
                if ((j10 & 17) != 0) {
                    j10 |= !zIsEmpty ? 64L : 32L;
                }
                i10 = !zIsEmpty ? 0 : 4;
            } else {
                str2 = null;
                i10 = 0;
                zIsEmpty = false;
            }
            nameIntial = item != null ? item.getNameIntial() : null;
            context = sFItemRVViewHolder != null ? sFItemRVViewHolder.getContext() : null;
            str = str2;
        } else {
            nameIntial = null;
            str = null;
            context = null;
            i10 = 0;
            zIsEmpty = false;
        }
        boolean z10 = (256 & j10) != 0 ? !TextUtils.isEmpty(nameIntial) : false;
        long j12 = j10 & 17;
        if (j12 != 0) {
            if (!zIsEmpty) {
                z10 = false;
            }
            if (j12 != 0) {
                j10 |= z10 ? 1024L : 512L;
            }
            i11 = z10 ? 0 : 4;
        }
        if ((16 & j10) != 0) {
            this.accSmartIconLl.setOnClickListener(this.mCallback5);
        }
        if ((24 & j10) != 0) {
            CommonColorBindings.updateDarkForeground(this.imgSmartIcon, customAction);
        }
        if ((j10 & 17) != 0) {
            this.imgSmartIcon.setVisibility(i10);
            this.textView.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.tvName, str);
        }
        if ((20 & j10) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.imgSmartIcon, null, 0, false, false, 0, context, false, null, false);
        }
        Context context2 = context;
        if ((j10 & 21) != 0) {
            RecoWidgetViewBindings.setUserInitalBG(this.textView, nameIntial, context2);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconListBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconListBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconListBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconListBinding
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

    private ItemSmartIconListBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RelativeLayout) objArr[0], (SFBaseImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.accSmartIconLl.setTag(null);
        this.imgSmartIcon.setTag(null);
        this.textView.setTag(null);
        this.tvName.setTag(null);
        setRootTag(view);
        this.mCallback5 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
