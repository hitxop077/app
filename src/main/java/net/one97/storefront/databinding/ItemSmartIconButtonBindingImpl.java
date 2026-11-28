package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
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
public class ItemSmartIconButtonBindingImpl extends ItemSmartIconButtonBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback80;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.acc_smart_rl, 5);
    }

    public ItemSmartIconButtonBindingImpl(XbU7b xbU7b, View view) {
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

    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() throws Throwable {
        long j10;
        long j11;
        String str;
        String str2;
        int i10;
        int i11;
        int i12;
        long j12;
        Context context;
        long j13;
        String str3;
        String str4;
        String str5;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        long j14 = 49;
        if ((53 & j10) != 0) {
            str2 = ((j10 & 49) == 0 || item == null) ? null : item.getmTitle();
            long j15 = j10 & 33;
            if (j15 != 0) {
                if (item != null) {
                    str3 = item.getmName();
                    str4 = item.getmName();
                    str5 = item.getmTitle();
                } else {
                    str3 = null;
                    str4 = null;
                    str5 = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(str4);
                boolean zIsEmpty2 = TextUtils.isEmpty(str5);
                if (j15 != 0) {
                    j10 |= !zIsEmpty ? 512L : 256L;
                }
                if ((j10 & 33) != 0) {
                    j10 |= !zIsEmpty2 ? 2176L : 1088L;
                }
                int i13 = !zIsEmpty ? 0 : 8;
                int i14 = !zIsEmpty2 ? 1 : 2;
                i12 = zIsEmpty2 ? 8 : 0;
                i11 = i14;
                j14 = 49;
                str = str3;
                i10 = i13;
                j11 = 0;
            } else {
                str = null;
            }
            j12 = j10 & 37;
            if (j12 != j11 || sFItemRVViewHolder == null) {
                context = null;
            } else {
                context = sFItemRVViewHolder.getContext();
            }
            j13 = j10 & 40;
            if ((j10 & 32) != j11) {
                this.accCashbackView.setOnClickListener(this.mCallback80);
            }
            if ((j10 & 33) != j11) {
                CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.accCashbackView, item, null, null);
                CommonTextBindings.setLabelData(this.tvLabel, item);
                this.tvName.setMaxLines(i11);
                this.tvName.setVisibility(i10);
                this.tvName.setText(str);
                this.tvTitle.setVisibility(i12);
            }
            if (j12 != j11) {
                ClickableRVChildViewHolder.setImagePostMeasure(this.buttonIcon, item, 0, false, context);
            }
            if (j13 != j11) {
                CommonTextBindings.setTitleTextThemeRevamp(this.tvName, customAction);
                CommonTextBindings.setSubtitleTextTheme(this.tvTitle, customAction);
            }
            if ((j10 & j14) != j11) {
                this.tvTitle.setText(str2);
            }
        }
        str = null;
        str2 = null;
        i10 = 0;
        i11 = 0;
        i12 = 0;
        j12 = j10 & 37;
        if (j12 != j11) {
            context = null;
        } else {
            context = null;
        }
        j13 = j10 & 40;
        if ((j10 & 32) != j11) {
            this.accCashbackView.setOnClickListener(this.mCallback80);
        }
        if ((j10 & 33) != j11) {
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.accCashbackView, item, null, null);
            CommonTextBindings.setLabelData(this.tvLabel, item);
            this.tvName.setMaxLines(i11);
            this.tvName.setVisibility(i10);
            this.tvName.setText(str);
            this.tvTitle.setVisibility(i12);
        }
        if (j12 != j11) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.buttonIcon, item, 0, false, context);
        }
        if (j13 != j11) {
            CommonTextBindings.setTitleTextThemeRevamp(this.tvName, customAction);
            CommonTextBindings.setSubtitleTextTheme(this.tvTitle, customAction);
        }
        if ((j10 & j14) != j11) {
            this.tvTitle.setText(str2);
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

    @Override // net.one97.storefront.databinding.ItemSmartIconButtonBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButtonBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButtonBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconButtonBinding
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

    private ItemSmartIconButtonBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (LinearLayout) objArr[5], (SFBaseImageView) objArr[2], (TextView) objArr[1], (SFRobotoTextView) objArr[3], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.accCashbackView.setTag(null);
        this.buttonIcon.setTag(null);
        this.tvLabel.setTag(null);
        this.tvName.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback80 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
