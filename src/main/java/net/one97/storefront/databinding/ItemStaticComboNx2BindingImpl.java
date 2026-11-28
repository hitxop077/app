package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemStaticComboNx2BindingImpl extends ItemStaticComboNx2Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback84;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.img_bg, 4);
    }

    public ItemStaticComboNx2BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:25:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String str;
        String str2;
        int i10;
        int i11;
        String str3;
        long j13;
        String str4;
        boolean zIsEmpty;
        long j14;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        Context context = null;
        if ((55 & j10) != 0) {
            long j15 = j10 & 49;
            if (j15 != 0) {
                str3 = item != null ? item.getmTitle() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(str3);
                if (j15 != 0) {
                    j10 |= zIsEmpty2 ? 128L : 64L;
                }
                if (zIsEmpty2) {
                    i11 = 8;
                }
                j13 = j10 & 33;
                if (j13 != 0) {
                    if (item != null) {
                        str4 = item.getmName();
                    } else {
                        str4 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str4);
                    if (j13 != 0) {
                        if (zIsEmpty) {
                            j14 = 512;
                        } else {
                            j14 = 256;
                        }
                        j10 |= j14;
                    }
                    str2 = str4;
                    j12 = 33;
                    i10 = zIsEmpty ? 8 : 0;
                    str = str3;
                    j11 = 0;
                } else {
                    str = str3;
                    j11 = 0;
                    j12 = 33;
                    str2 = null;
                    i10 = 0;
                }
            } else {
                str3 = null;
            }
            i11 = 0;
            j13 = j10 & 33;
            if (j13 != 0) {
                if (item != null) {
                    str4 = item.getmName();
                } else {
                    str4 = null;
                }
                zIsEmpty = TextUtils.isEmpty(str4);
                if (j13 != 0) {
                    if (zIsEmpty) {
                        j14 = 512;
                    } else {
                        j14 = 256;
                    }
                    j10 |= j14;
                }
                str2 = str4;
                j12 = 33;
                i10 = zIsEmpty ? 8 : 0;
                str = str3;
                j11 = 0;
            } else {
                str = str3;
                j11 = 0;
                j12 = 33;
                str2 = null;
                i10 = 0;
            }
        } else {
            j11 = 0;
            j12 = 33;
            str = null;
            str2 = null;
            i10 = 0;
            i11 = 0;
        }
        long j16 = j10 & 35;
        int iSafeUnbox = j16 != j11 ? VI3TfJlk.safeUnbox(num) : 0;
        long j17 = j10 & 37;
        if (j17 != j11 && sFItemRVViewHolder != null) {
            context = sFItemRVViewHolder.getContext();
        }
        long j18 = j10 & 40;
        if ((j10 & 32) != j11) {
            this.accLlChild.setOnClickListener(this.mCallback84);
        }
        if (j16 != j11) {
            CommonAccessibilityBindings.setVerticalListContentDesc(this.accLlChild, item, iSafeUnbox);
        }
        if (j17 != j11) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.ivImg, item, 0, false, context);
        }
        if ((j10 & j12) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.tvName, str2);
            this.tvName.setVisibility(i10);
        }
        if (j18 != j11) {
            CommonTextBindings.setTitleTextTheme(this.tvName, customAction);
            CommonTextBindings.setSubtitleTextTheme(this.tvTitle, customAction);
        }
        if ((j10 & 49) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str);
            this.tvTitle.setVisibility(i11);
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

    @Override // net.one97.storefront.databinding.ItemStaticComboNx2Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemStaticComboNx2Binding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemStaticComboNx2Binding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemStaticComboNx2Binding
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

    private ItemStaticComboNx2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (View) objArr[4], (SFBaseImageView) objArr[1], (SFRobotoTextView) objArr[2], (SFRobotoTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.accLlChild.setTag(null);
        this.ivImg.setTag(null);
        this.tvName.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback84 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
