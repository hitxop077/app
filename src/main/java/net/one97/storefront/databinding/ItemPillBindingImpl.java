package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import java.util.List;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ItemPillBindingImpl extends ItemPillBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback34;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.thumbnail, 3);
    }

    public ItemPillBindingImpl(XbU7b xbU7b, View view) {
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

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (clickableRVChildViewHolder != null) {
            clickableRVChildViewHolder.handleDeepLink(item, num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039 A[PHI: r2
  0x0039: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x0021, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea A[PHI: r2
  0x00ea: PHI (r2v3 long) = (r2v2 long), (r2v8 long) binds: [B:45:0x00d1, B:52:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        long j11;
        String str;
        String labelColor;
        int i11;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String str2 = this.mLeftText;
        Item item = this.mItem;
        Integer num = this.mPosition;
        String str3 = this.mRightText;
        Boolean bool = this.mIsRightTextBold;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        Boolean bool2 = this.mIsLeftTextBold;
        long j12 = j10 & 2052;
        if (j12 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            if (j12 != 0) {
                j10 |= !zIsEmpty ? 8192L : 4096L;
            }
            if (zIsEmpty) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        String str4 = null;
        if ((j10 & 3659) != 0) {
            if ((j10 & 2625) == 0) {
                labelColor = null;
            } else {
                Item.LayoutData layout = item != null ? item.getLayout() : null;
                if (layout != null) {
                    labelColor = layout.getLabelColor();
                } else {
                    labelColor = null;
                }
            }
            if ((j10 & 2059) == 0 || item == null) {
                j11 = 0;
                str = null;
            } else {
                str = item.getmName();
                j11 = 0;
            }
        } else {
            j11 = 0;
            str = null;
            labelColor = null;
        }
        if ((j10 & 2059) != j11) {
            int iSafeUnbox = VI3TfJlk.safeUnbox(num);
            List<Item> items = view != null ? view.getItems() : null;
            int i12 = iSafeUnbox + 1;
            str4 = (("Position" + i12) + " of") + (items != null ? items.size() : 0);
        }
        String str5 = str4;
        long j13 = j10 & 2080;
        if (j13 != j11) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str3);
            if (j13 != j11) {
                j10 |= !zIsEmpty2 ? 32768L : 16384L;
            }
            if (zIsEmpty2) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        long j14 = j10 & 2625;
        boolean zSafeUnbox = j14 != j11 ? VI3TfJlk.safeUnbox(bool) : false;
        long j15 = 3585 & j10;
        boolean zSafeUnbox2 = j15 != j11 ? VI3TfJlk.safeUnbox(bool2) : false;
        if ((j10 & 2048) != j11) {
            this.accItemPill.setOnClickListener(this.mCallback34);
        }
        if ((j10 & 2059) != j11) {
            CommonAccessibilityBindings.setAccessibilityItemContentDescriptionWithDefaultPos(this.accItemPill, item, str, str5);
        }
        if ((j10 & 2080) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.label, str3);
            this.label.setVisibility(i11);
        }
        if (j14 != j11) {
            CommonTextBindings.setTitleTextThemeWithBETextColor(this.label, customAction, labelColor, false, false, zSafeUnbox);
        }
        if ((j10 & 2052) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.name, str2);
            this.name.setVisibility(i10);
        }
        if (j15 != j11) {
            CommonTextBindings.setTitleTextThemeWithBETextColor1(this.name, customAction, null, false, false, zSafeUnbox2, item);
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
            this.mDirtyFlags = 2048L;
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

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setImageUrl(String str) {
        this.mImageUrl = str;
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setIsLeftTextBold(Boolean bool) {
        this.mIsLeftTextBold = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        notifyPropertyChanged(BR.isLeftTextBold);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setIsRightTextBold(Boolean bool) {
        this.mIsRightTextBold = bool;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.isRightTextBold);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setIsSubView(Boolean bool) {
        this.mIsSubView = bool;
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setLeftText(String str) {
        this.mLeftText = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.leftText);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setRightText(String str) {
        this.mRightText = str;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.rightText);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.leftText == i10) {
            setLeftText((String) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.imageUrl == i10) {
            setImageUrl((String) obj);
            return true;
        }
        if (BR.rightText == i10) {
            setRightText((String) obj);
            return true;
        }
        if (BR.isRightTextBold == i10) {
            setIsRightTextBold((Boolean) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.isSubView == i10) {
            setIsSubView((Boolean) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.isLeftTextBold != i10) {
            return false;
        }
        setIsLeftTextBold((Boolean) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemPillBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemPillBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (LinearLayout) objArr[0], (SFRobotoTextView) objArr[2], (SFRobotoTextView) objArr[1], (SFBaseImageView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.accItemPill.setTag(null);
        this.label.setTag(null);
        this.name.setTag(null);
        setRootTag(view);
        this.mCallback34 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
