package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.ComboTableVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytComboTableButtonBindingImpl extends LytComboTableButtonBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback101;
    private long mDirtyFlags;

    public LytComboTableButtonBindingImpl(XbU7b xbU7b, View view) {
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
        ComboTableVH comboTableVH = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (comboTableVH != null) {
            comboTableVH.handleDeepLink(item, num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        Context context;
        int i10;
        long j11;
        String str;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ComboTableVH comboTableVH = this.mHandler;
        Item item = this.mItem;
        CustomAction customAction = this.mCustomAction;
        String str2 = null;
        if ((j10 & 19) != 0) {
            context = comboTableVH != null ? comboTableVH.getContext() : null;
            long j12 = j10 & 17;
            if (j12 != 0) {
                if (item != null) {
                    str = item.getmName();
                    str2 = item.getmImageUrl();
                } else {
                    str = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                if (j12 != 0) {
                    j10 |= !zIsEmpty ? 64L : 32L;
                }
                i10 = !zIsEmpty ? 0 : 8;
                str2 = str;
            }
            j11 = 24 & j10;
            if ((j10 & 16) != 0) {
                this.comboTableButtonParent.setOnClickListener(this.mCallback101);
            }
            if ((j10 & 17) != r4) {
                CommonAccessibilityBindings.comboTableAccessibility(this.comboTableButtonParent, item);
                this.imageView.setVisibility(i10);
                this.textView.setText(str2);
            }
            if ((j10 & 19) != 0) {
                ClickableRVChildViewHolder.setImagePostMeasure(this.imageView, item, 0, false, context);
            }
            if (j11 != 0) {
                CommonTextBindings.setTitleTextTheme(this.textView, customAction);
            }
        }
        context = null;
        i10 = 0;
        j11 = 24 & j10;
        if ((j10 & 16) != 0) {
            this.comboTableButtonParent.setOnClickListener(this.mCallback101);
        }
        if ((j10 & 17) != r4) {
            CommonAccessibilityBindings.comboTableAccessibility(this.comboTableButtonParent, item);
            this.imageView.setVisibility(i10);
            this.textView.setText(str2);
        }
        if ((j10 & 19) != 0) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.imageView, item, 0, false, context);
        }
        if (j11 != 0) {
            CommonTextBindings.setTitleTextTheme(this.textView, customAction);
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

    @Override // net.one97.storefront.databinding.LytComboTableButtonBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTableButtonBinding
    public void setHandler(ComboTableVH comboTableVH) {
        this.mHandler = comboTableVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTableButtonBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTableButtonBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((ComboTableVH) obj);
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
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private LytComboTableButtonBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (LinearLayout) objArr[0], (SFBaseImageView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.comboTableButtonParent.setTag(null);
        this.imageView.setTag(null);
        this.textView.setTag(null);
        setRootTag(view);
        this.mCallback101 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
