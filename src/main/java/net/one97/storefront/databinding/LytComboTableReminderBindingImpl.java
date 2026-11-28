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
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.ComboTableVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytComboTableReminderBindingImpl extends LytComboTableReminderBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback31;
    private long mDirtyFlags;

    public LytComboTableReminderBindingImpl(XbU7b xbU7b, View view) {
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
        ComboTableVH comboTableVH = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (comboTableVH != null) {
            comboTableVH.handleDeepLink(item, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        boolean zIsEmpty;
        int i10;
        int i11;
        String str;
        String str2;
        String str3;
        String subTitleColor;
        String str4;
        Context context;
        int i12;
        CustomAction customAction;
        String recoTitle;
        int i13;
        int i14;
        String reminderSubTitle;
        String str5;
        String str6;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        ComboTableVH comboTableVH = this.mHandler;
        CustomAction customAction2 = this.mCustomAction;
        CustomAction customAction3 = null;
        if ((61 & j10) != 0) {
            str3 = ((j10 & 45) == 0 || item == null) ? null : item.getmAltImageUrl();
            long j13 = j10 & 49;
            if (j13 != 0) {
                if (item != null) {
                    str = item.getmTitle();
                    str6 = item.getmName();
                    j11 = 0;
                } else {
                    j11 = 0;
                    str = null;
                    str6 = null;
                }
                recoTitle = SFUtils.getRecoTitle(str6, str);
                zIsEmpty = TextUtils.isEmpty(str6);
                if (j13 != 0) {
                    j10 = zIsEmpty ? j10 | 2048 : j10 | 1024;
                }
            } else {
                j11 = 0;
                zIsEmpty = false;
                str = null;
                recoTitle = null;
            }
            long j14 = j10 & 33;
            if (j14 != j11) {
                if (item != null) {
                    reminderSubTitle = item.getReminderSubTitle();
                    str5 = item.getmAltImageUrl();
                } else {
                    reminderSubTitle = null;
                    str5 = null;
                }
                boolean zIsEmpty2 = TextUtils.isEmpty(reminderSubTitle);
                boolean zIsEmpty3 = TextUtils.isEmpty(str5);
                if (j14 != j11) {
                    j10 |= !zIsEmpty2 ? 8192L : 4096L;
                }
                if ((j10 & 33) != j11) {
                    j10 |= !zIsEmpty3 ? 128L : 64L;
                }
                i13 = !zIsEmpty2 ? 0 : 8;
                i14 = !zIsEmpty3 ? 0 : 4;
            } else {
                i13 = 0;
                i14 = 0;
                reminderSubTitle = null;
            }
            if ((j10 & 41) == j11 || item == null) {
                i10 = i13;
                subTitleColor = null;
            } else {
                subTitleColor = item.getSubTitleColor();
                i10 = i13;
            }
            str4 = recoTitle;
            str2 = reminderSubTitle;
            i11 = i14;
            j12 = 2048;
        } else {
            j11 = 0;
            j12 = 2048;
            zIsEmpty = false;
            i10 = 0;
            i11 = 0;
            str = null;
            str2 = null;
            str3 = null;
            subTitleColor = null;
            str4 = null;
        }
        if ((j10 & 45) != j11) {
            CustomAction customAction4 = ((j10 & 37) == j11 || comboTableVH == null) ? null : comboTableVH.getmCustomAction();
            context = comboTableVH != null ? comboTableVH.getContext() : null;
            customAction3 = customAction4;
        } else {
            context = null;
        }
        boolean zIsEmpty4 = (j10 & j12) != j11 ? TextUtils.isEmpty(str) : false;
        long j15 = j10 & 49;
        if (j15 != j11) {
            if (!zIsEmpty) {
                zIsEmpty4 = false;
            }
            if (j15 != j11) {
                j10 |= zIsEmpty4 ? 512L : 256L;
            }
            i12 = zIsEmpty4 ? 8 : 0;
        } else {
            i12 = 0;
        }
        if ((32 & j10) != j11) {
            this.comboTableReminderParent.setOnClickListener(this.mCallback31);
        }
        if ((j10 & 33) != j11) {
            CommonAccessibilityBindings.comboTableAccessibility(this.comboTableReminderParent, item);
            this.reminderSubtitle.setVisibility(i10);
            this.reminderSubtitle.setText(str2);
            this.reminderTick.setVisibility(i11);
        }
        if ((j10 & 37) != j11) {
            customAction = customAction2;
            ClickableRVChildViewHolder.loadItemImageUrl(this.imageView, item, 0, false, false, 0, context, false, false, customAction3);
        } else {
            customAction = customAction2;
        }
        Context context2 = context;
        if ((40 & j10) != j11) {
            CommonTextBindings.setTitleTextTheme(this.reminderSubtitle, customAction);
            CommonTextBindings.setTitleTextTheme(this.reminderTitle, customAction);
        }
        if ((j10 & 41) != j11) {
            TextView textView = this.reminderSubtitle;
            RecoWidgetViewBindings.setSubtitleColor(textView, subTitleColor, VI3TfJlk.getColorFromResource(textView, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.reminderSubtitle, R.color.title_color_dark), false, customAction, false);
        }
        if ((j10 & 45) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.reminderTick, str3, 0, false, false, 0, context2, false, customAction, false);
        }
        if ((j10 & 49) != j11) {
            this.reminderTitle.setVisibility(i12);
            this.reminderTitle.setText(str4);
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

    @Override // net.one97.storefront.databinding.LytComboTableReminderBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTableReminderBinding
    public void setHandler(ComboTableVH comboTableVH) {
        this.mHandler = comboTableVH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTableReminderBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTableReminderBinding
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
            setHandler((ComboTableVH) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private LytComboTableReminderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RelativeLayout) objArr[0], (SFBaseImageView) objArr[1], (TextView) objArr[3], (SFBaseImageView) objArr[4], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.comboTableReminderParent.setTag(null);
        this.imageView.setTag(null);
        this.reminderSubtitle.setTag(null);
        this.reminderTick.setTag(null);
        this.reminderTitle.setTag(null);
        setRootTag(view);
        this.mCallback31 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
