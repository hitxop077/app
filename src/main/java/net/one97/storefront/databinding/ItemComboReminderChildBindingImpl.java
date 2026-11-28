package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemComboReminderChildBindingImpl extends ItemComboReminderChildBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback12;
    private long mDirtyFlags;

    public ItemComboReminderChildBindingImpl(XbU7b xbU7b, View view) {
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
            this.mDirtyFlags |= 32;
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

    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[PHI: r2
  0x0044: PHI (r2v18 long) = (r2v0 long), (r2v26 long) binds: [B:9:0x0026, B:19:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fe A[PHI: r2 r10
  0x00fe: PHI (r2v2 long) = (r2v1 long), (r2v1 long), (r2v16 long) binds: [B:60:0x00de, B:64:0x00ea, B:71:0x00fc] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String), (r10v5 java.lang.String) binds: [B:60:0x00de, B:64:0x00ea, B:71:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        String str2;
        String str3;
        String subTitleColor;
        int i10;
        int i11;
        int i12;
        int i13;
        Context context;
        String str4;
        long j12;
        int i14;
        int i15;
        String str5;
        String reminderSubTitle;
        int i16;
        String str6;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        String imageUrl = null;
        if ((121 & j10) != 0) {
            long j13 = j10 & 97;
            if (j13 == 0) {
                i11 = 0;
            } else {
                boolean zIsEmpty = TextUtils.isEmpty(item != null ? item.getmTitle() : null);
                if (j13 != 0) {
                    j10 |= !zIsEmpty ? 4096L : 2048L;
                }
                if (zIsEmpty) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
            }
            long j14 = j10 & 65;
            if (j14 != 0) {
                if (item != null) {
                    str2 = item.getmName();
                    str3 = item.getmTitle();
                    reminderSubTitle = item.getReminderSubTitle();
                    str6 = item.getmImageUrl();
                } else {
                    str2 = null;
                    str3 = null;
                    reminderSubTitle = null;
                    str6 = null;
                }
                boolean zIsEmpty2 = TextUtils.isEmpty(reminderSubTitle);
                boolean zIsEmpty3 = TextUtils.isEmpty(str6);
                if (j14 != 0) {
                    j10 |= !zIsEmpty2 ? 16384L : 8192L;
                }
                if ((j10 & 65) != 0) {
                    j10 |= !zIsEmpty3 ? 256L : 128L;
                }
                i12 = !zIsEmpty2 ? 0 : 8;
                if (zIsEmpty3) {
                    i16 = 8;
                }
                if ((j10 & 81) != 0 || item == null) {
                    i10 = i16;
                    j11 = 0;
                    subTitleColor = null;
                    str = reminderSubTitle;
                } else {
                    subTitleColor = item.getSubTitleColor();
                    str = reminderSubTitle;
                    i10 = i16;
                    j11 = 0;
                }
            } else {
                str2 = null;
                str3 = null;
                reminderSubTitle = null;
                i12 = 0;
            }
            i16 = 0;
            if ((j10 & 81) != 0) {
                i10 = i16;
                j11 = 0;
                subTitleColor = null;
                str = reminderSubTitle;
            } else {
                i10 = i16;
                j11 = 0;
                subTitleColor = null;
                str = reminderSubTitle;
            }
        } else {
            j11 = 0;
            str = null;
            str2 = null;
            str3 = null;
            subTitleColor = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        Context context2 = ((j10 & 91) == j11 || clickableRVChildViewHolder == null) ? null : clickableRVChildViewHolder.getContext();
        if ((j10 & 90) != j11) {
            imageUrl = view != null ? view.getImageUrl() : null;
            long j15 = j10 & 66;
            if (j15 != j11) {
                boolean zIsEmpty4 = TextUtils.isEmpty(imageUrl);
                if (j15 != j11) {
                    j10 |= !zIsEmpty4 ? 1024L : 512L;
                }
                i13 = zIsEmpty4 ? 8 : 0;
            }
        }
        if ((j10 & 64) != j11) {
            this.clFirst.setOnClickListener(this.mCallback12);
        }
        if ((j10 & 66) != j11) {
            this.imageViewEnd.setVisibility(i13);
        }
        if ((j10 & 90) != j11) {
            String str7 = str2;
            context = context2;
            str4 = str7;
            i14 = i11;
            long j16 = j10;
            str5 = str3;
            j12 = j16;
            i15 = i12;
            ClickableRVChildViewHolder.setImageUrl(this.imageViewEnd, imageUrl, 0, false, false, 0, context, false, customAction, true);
        } else {
            String str8 = str2;
            context = context2;
            str4 = str8;
            j12 = j10;
            i14 = i11;
            i15 = i12;
            str5 = str3;
        }
        if ((j12 & 65) != j11) {
            this.imageViewTop.setVisibility(i10);
            this.textViewSingleLine.setText(str4);
            this.textViewSubTitle.setVisibility(i15);
            this.textViewSubTitle.setText(str);
            this.textViewTwoLines.setText(str5);
        }
        if ((j12 & 73) != j11) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.imageViewTop, item, 0, false, context);
        }
        if ((j12 & 80) != j11) {
            CommonTextBindings.setTitleTextTheme(this.textViewSingleLine, customAction);
            CommonTextBindings.setTitleTextTheme(this.textViewTwoLines, customAction);
        }
        if ((j12 & 81) != j11) {
            TextView textView = this.textViewSubTitle;
            RecoWidgetViewBindings.setSubtitleColor(textView, subTitleColor, VI3TfJlk.getColorFromResource(textView, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.textViewSubTitle, R.color.title_color_dark), false, customAction, false);
        }
        if ((j12 & 97) != j11) {
            this.textViewTwoLines.setVisibility(i14);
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
            this.mDirtyFlags = 64L;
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

    @Override // net.one97.storefront.databinding.ItemComboReminderChildBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderChildBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderChildBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderChildBinding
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
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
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

    @Override // net.one97.storefront.databinding.ItemComboReminderChildBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemComboReminderChildBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[3], (SFBaseImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.clFirst.setTag(null);
        this.imageViewEnd.setTag(null);
        this.imageViewTop.setTag(null);
        this.textViewSingleLine.setTag(null);
        this.textViewSubTitle.setTag(null);
        this.textViewTwoLines.setTag(null);
        setRootTag(view);
        this.mCallback12 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
