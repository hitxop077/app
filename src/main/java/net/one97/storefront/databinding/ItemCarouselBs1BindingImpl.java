package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemCarouselBs1BindingImpl extends ItemCarouselBs1Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback97;
    private long mDirtyFlags;

    public ItemCarouselBs1BindingImpl(XbU7b xbU7b, View view) {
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
            sFItemRVViewHolder.fireGA(ViewHolderFactory.TYPE_CAROUSEL_BS1, item, num.intValue(), this.imgBs1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
    /* JADX WARN: Code duplicated, block: B:60:0x0107  */
    /* JADX WARN: Code duplicated, block: B:62:0x010e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    /* JADX WARN: Code duplicated, block: B:66:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00a8, please report this as an issue */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        Context context;
        String str2;
        int i10;
        int carouselBs1ItemImageCornerRadiusDp;
        long j12;
        long j13;
        View.OnClickListener clickListener;
        String str3;
        int iSafeUnbox;
        long j14;
        CustomAction customAction;
        long j15;
        String str4;
        int i11;
        String str5;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction2 = this.mCustomAction;
        long j16 = 29;
        if ((31 & j10) != 0) {
            if ((j10 & 29) != 0) {
                str = item != null ? item.getmImageUrl() : null;
                context = sFItemRVViewHolder != null ? sFItemRVViewHolder.getContext() : null;
            } else {
                str = null;
                context = null;
            }
            long j17 = j10 & 17;
            if (j17 != 0) {
                if (item != null) {
                    str5 = item.getmName();
                    str4 = item.getmName();
                } else {
                    str5 = null;
                    str4 = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(str5);
                if (j17 != 0) {
                    j10 |= !zIsEmpty ? 64L : 32L;
                }
                if (zIsEmpty) {
                    i11 = 8;
                }
                if ((j10 & 20) != 0 || sFItemRVViewHolder == null) {
                    str2 = str4;
                    i10 = i11;
                } else {
                    str2 = str4;
                    i10 = i11;
                    carouselBs1ItemImageCornerRadiusDp = sFItemRVViewHolder.getCarouselBs1ItemImageCornerRadiusDp();
                    j11 = 0;
                }
                j12 = j10 & 23;
                if (j12 != j11) {
                    j15 = j10 & 19;
                    j13 = 20;
                    iSafeUnbox = VI3TfJlk.safeUnbox(num);
                    if (j15 != j11) {
                        str3 = SFConstants.IMAGE + (iSafeUnbox + 1);
                    } else {
                        str3 = null;
                    }
                    if (sFItemRVViewHolder != null) {
                        clickListener = sFItemRVViewHolder.getClickListener(item, iSafeUnbox);
                    } else {
                        clickListener = null;
                    }
                } else {
                    j13 = 20;
                    j16 = 29;
                    clickListener = null;
                    str3 = null;
                    iSafeUnbox = 0;
                }
                j14 = j10 & j16;
                if ((j10 & 16) != j11) {
                    this.accBs1LlParent.setOnClickListener(this.mCallback97);
                }
                if ((j10 & 19) != j11) {
                    CommonAccessibilityBindings.setCarouselBs1Description(this.accBs1LlParent, num, item);
                    CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.imgBs1, item, str3, null);
                    CommonAccessibilityBindings.setItemContentDescription(this.tvName, item, iSafeUnbox, false);
                }
                if ((j10 & j13) != j11) {
                    RoundedImageViewUtility.setRoundedImageCornerRadius(this.imgBs1, carouselBs1ItemImageCornerRadiusDp);
                }
                if (j12 != j11) {
                    this.imgBs1.setOnClickListener(clickListener);
                }
                if (j14 != j11) {
                    ClickableRVChildViewHolder.setImageUrl(this.imgBs1, str, 0, false, false, 0, context, false, customAction2, true);
                    customAction = customAction2;
                } else {
                    customAction = customAction2;
                }
                if ((j10 & 17) != j11) {
                    this.tvName.setVisibility(i10);
                    cozkde5.XbU7b.osx7Pl0E(this.tvName, str2);
                }
                if ((j10 & 24) != j11) {
                    CommonTextBindings.setTitleTextTheme(this.tvName, customAction);
                }
            }
            str4 = null;
            i11 = 0;
            if ((j10 & 20) != 0) {
            }
            str2 = str4;
            i10 = i11;
        } else {
            str = null;
            context = null;
            str2 = null;
            i10 = 0;
        }
        carouselBs1ItemImageCornerRadiusDp = 0;
        j12 = j10 & 23;
        if (j12 != j11) {
            j15 = j10 & 19;
            j13 = 20;
            iSafeUnbox = VI3TfJlk.safeUnbox(num);
            if (j15 != j11) {
                str3 = SFConstants.IMAGE + (iSafeUnbox + 1);
            } else {
                str3 = null;
            }
            if (sFItemRVViewHolder != null) {
                clickListener = sFItemRVViewHolder.getClickListener(item, iSafeUnbox);
            } else {
                clickListener = null;
            }
        } else {
            j13 = 20;
            j16 = 29;
            clickListener = null;
            str3 = null;
            iSafeUnbox = 0;
        }
        j14 = j10 & j16;
        if ((j10 & 16) != j11) {
            this.accBs1LlParent.setOnClickListener(this.mCallback97);
        }
        if ((j10 & 19) != j11) {
            CommonAccessibilityBindings.setCarouselBs1Description(this.accBs1LlParent, num, item);
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.imgBs1, item, str3, null);
            CommonAccessibilityBindings.setItemContentDescription(this.tvName, item, iSafeUnbox, false);
        }
        if ((j10 & j13) != j11) {
            RoundedImageViewUtility.setRoundedImageCornerRadius(this.imgBs1, carouselBs1ItemImageCornerRadiusDp);
        }
        if (j12 != j11) {
            this.imgBs1.setOnClickListener(clickListener);
        }
        if (j14 != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.imgBs1, str, 0, false, false, 0, context, false, customAction2, true);
            customAction = customAction2;
        } else {
            customAction = customAction2;
        }
        if ((j10 & 17) != j11) {
            this.tvName.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.tvName, str2);
        }
        if ((j10 & 24) != j11) {
            CommonTextBindings.setTitleTextTheme(this.tvName, customAction);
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

    @Override // net.one97.storefront.databinding.ItemCarouselBs1Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselBs1Binding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselBs1Binding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCarouselBs1Binding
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

    private ItemCarouselBs1BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (LinearLayout) objArr[0], (RoundedImageViewUtility) objArr[1], (SFRobotoTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accBs1LlParent.setTag(null);
        this.imgBs1.setTag(null);
        this.tvName.setTag(null);
        setRootTag(view);
        this.mCallback97 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
