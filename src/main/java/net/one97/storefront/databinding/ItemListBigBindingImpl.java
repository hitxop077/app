package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.google.android.material.imageview.ShapeableImageView;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemListBigBindingImpl extends ItemListBigBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback99;
    private long mDirtyFlags;

    public ItemListBigBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String str;
        String itemSubtitle;
        String str2;
        String str3;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        int i14;
        ?? r10;
        String str4;
        Item.LayoutData layoutData;
        String str5;
        String str6;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        Context context = null;
        if ((23 & j10) != 0) {
            long j13 = j10 & 17;
            if (j13 != 0) {
                if (item != null) {
                    str4 = item.getmImageUrl();
                    str5 = item.getmName();
                    str6 = item.getmTitle();
                    j11 = 32;
                    layoutData = item.mLayout;
                    itemSubtitle = item.getItemSubtitle();
                } else {
                    j11 = 32;
                    str4 = null;
                    layoutData = null;
                    itemSubtitle = null;
                    str5 = null;
                    str6 = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(str4);
                boolean zIsEmpty2 = TextUtils.isEmpty(str5);
                boolean zIsEmpty3 = TextUtils.isEmpty(str6);
                z10 = layoutData == null;
                boolean zIsEmpty4 = TextUtils.isEmpty(itemSubtitle);
                if (j13 != 0) {
                    j10 |= zIsEmpty2 ? 1024L : 512L;
                }
                if ((j10 & 17) != 0) {
                    j10 |= zIsEmpty3 ? 65536L : 32768L;
                }
                if ((j10 & 17) != 0) {
                    j10 = z10 ? j10 | 64 : j10 | j11;
                }
                if ((j10 & 17) != 0) {
                    j10 |= zIsEmpty4 ? 16384L : 8192L;
                }
                str = layoutData != null ? layoutData.mLabel : null;
                i12 = zIsEmpty2 ? 8 : 0;
                int i15 = zIsEmpty3 ? 8 : 0;
                int i16 = zIsEmpty4 ? 8 : 0;
                if ((j10 & 17) != 0) {
                    j10 |= !zIsEmpty ? 256L : 128L;
                }
                i11 = !zIsEmpty ? 0 : 4;
                str2 = str5;
                i10 = i16;
                str3 = str6;
                i13 = i15;
                j12 = 17;
            } else {
                j11 = 32;
                j12 = 17;
                str = null;
                itemSubtitle = null;
                str2 = null;
                str3 = null;
                i10 = 0;
                i11 = 0;
                i12 = 0;
                i13 = 0;
                z10 = false;
            }
        } else {
            j11 = 32;
            j12 = 17;
            str = null;
            itemSubtitle = null;
            str2 = null;
            str3 = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            z10 = false;
        }
        int iSafeUnbox = (j10 & 19) != 0 ? VI3TfJlk.safeUnbox(num) : 0;
        if ((j10 & 21) != 0 && sFItemRVViewHolder != null) {
            context = sFItemRVViewHolder.getContext();
        }
        Context context2 = context;
        boolean zIsEmpty5 = (j10 & j11) != 0 ? TextUtils.isEmpty(str) : false;
        long j14 = j10 & j12;
        if (j14 != 0) {
            if (z10) {
                zIsEmpty5 = true;
            }
            if (j14 != 0) {
                j10 |= zIsEmpty5 ? 4096L : 2048L;
            }
            i14 = zIsEmpty5 ? 8 : 0;
        } else {
            i14 = 0;
        }
        long j15 = j10;
        if ((j10 & 16) != 0) {
            this.clParent.setOnClickListener(this.mCallback99);
        }
        if ((j15 & j12) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.itemAddTag, str);
            this.itemAddTag.setVisibility(i14);
            CommonTextBindings.setTagDataListBig(this.itemAddTag, item);
            this.listBigImage.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.name, str2);
            this.name.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.subTitle, itemSubtitle);
            this.subTitle.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.title, str3);
            this.title.setVisibility(i13);
        }
        if ((j15 & 19) != 0) {
            r10 = 0;
            CommonAccessibilityBindings.setListBigContent(this.itemAddTag, item, iSafeUnbox, true, false);
            CommonAccessibilityBindings.setListBigContent(this.subTitle, item, iSafeUnbox, false, true);
            CommonAccessibilityBindings.setListBigContent(this.title, item, iSafeUnbox, false, false);
        } else {
            r10 = 0;
        }
        if ((j15 & 21) != 0) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.listBigImage, item, r10, r10, context2);
        }
        if ((j15 & 24) != 0) {
            CommonTextBindings.setTitleTextTheme(this.name, customAction);
            CommonTextBindings.setTitleTextTheme(this.subTitle, customAction);
            CommonTextBindings.setSubtitleTextTheme(this.title, customAction);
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

    @Override // net.one97.storefront.databinding.ItemListBigBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemListBigBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemListBigBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemListBigBinding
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

    private ItemListBigBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (TextView) objArr[2], (ShapeableImageView) objArr[1], (SFRobotoTextView) objArr[3], (SFRobotoTextView) objArr[5], (SFRobotoTextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.clParent.setTag(null);
        this.itemAddTag.setTag(null);
        this.listBigImage.setTag(null);
        this.name.setTag(null);
        this.subTitle.setTag(null);
        this.title.setTag(null);
        setRootTag(view);
        this.mCallback99 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
