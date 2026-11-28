package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemFloatingNavBottomBindingImpl extends ItemFloatingNavBottomBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback104;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iconContainer, 3);
        sparseIntArray.put(R.id.activeIndicator, 4);
        sparseIntArray.put(R.id.animationView, 5);
    }

    public ItemFloatingNavBottomBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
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
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        FabBaseVH fabBaseVH = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (fabBaseVH != null) {
            fabBaseVH.handleDeepLink(view, item, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        String str;
        String str2;
        Context context;
        CustomAction customAction;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        FabBaseVH fabBaseVH = this.mHandler;
        if ((31 & j10) != 0) {
            String str3 = ((j10 & 21) == 0 || item == null) ? null : item.getmImageUrl();
            long j11 = j10 & 25;
            if (j11 != 0) {
                String str4 = item != null ? item.getmTitle() : null;
                boolean zIsEmpty = TextUtils.isEmpty(str4);
                if (j11 != 0) {
                    j10 |= !zIsEmpty ? 64L : 32L;
                }
                i10 = !zIsEmpty ? 0 : 4;
                String str5 = str4;
                str2 = str3;
                str = str5;
            } else {
                str2 = str3;
                i10 = 0;
                str = null;
            }
        } else {
            i10 = 0;
            str = null;
            str2 = null;
        }
        long j12 = j10 & 19;
        int iSafeUnbox = j12 != 0 ? VI3TfJlk.safeUnbox(num) : 0;
        long j13 = 21 & j10;
        if (j13 == 0 || fabBaseVH == null) {
            context = null;
            customAction = null;
        } else {
            CustomAction customAction2 = fabBaseVH.getmCustomAction();
            context = fabBaseVH.getContext();
            customAction = customAction2;
        }
        if ((25 & j10) != 0) {
            this.categoryTitle.setVisibility(i10);
            this.categoryTitle.setText(str);
        }
        if (j13 != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.groupImageView, str2, 0, false, false, 0, context, false, customAction, true);
        }
        if ((j10 & 16) != 0) {
            this.itemParent.setOnClickListener(this.mCallback104);
        }
        if (j12 != 0) {
            CommonAccessibilityBindings.setItemContentDescription(this.itemParent, item, iSafeUnbox, true);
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

    @Override // net.one97.storefront.databinding.ItemFloatingNavBottomBinding
    public void setHandler(FabBaseVH fabBaseVH) {
        this.mHandler = fabBaseVH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFloatingNavBottomBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFloatingNavBottomBinding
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
        if (BR.handler != i10) {
            return false;
        }
        setHandler((FabBaseVH) obj);
        return true;
    }

    private ItemFloatingNavBottomBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[4], (SFBaseImageView) objArr[5], (SFRobotoTextView) objArr[2], (SFBaseImageView) objArr[1], (FrameLayout) objArr[3], (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.categoryTitle.setTag(null);
        this.groupImageView.setTag(null);
        this.itemParent.setTag(null);
        setRootTag(view);
        this.mCallback104 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
