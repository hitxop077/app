package net.one97.storefront.databinding;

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
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.ComboTableVH;
import net.one97.storefront.widgets.callback.CustomAction;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytComboTablePmlBindingImpl extends LytComboTablePmlBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback71;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.refresh, 7);
    }

    public LytComboTablePmlBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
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
        long j13;
        int i10;
        int i11;
        boolean zIsGainOrLoss;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ItemCTA cta;
        String itemSubtitle;
        int i12;
        int i13;
        String label;
        String textColorNew;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        CustomAction customAction = this.mCustomAction;
        int i14 = 0;
        String str8 = null;
        if ((j10 & 49) != 0) {
            if (item != null) {
                cta = item.getCta();
                itemSubtitle = item.getItemSubtitle();
            } else {
                cta = null;
                itemSubtitle = null;
            }
            long j14 = j10 & 33;
            if (j14 != 0) {
                if (cta != null) {
                    label = cta.getLabel();
                    textColorNew = cta.getTextColorNew();
                } else {
                    label = null;
                    textColorNew = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(label);
                boolean zIsEmpty2 = TextUtils.isEmpty(textColorNew);
                if (j14 != 0) {
                    j10 |= zIsEmpty ? 512L : 256L;
                }
                i12 = zIsEmpty ? 8 : 0;
                i13 = !zIsEmpty2 ? 1 : 0;
                if ((j10 & 33) != 0) {
                    j10 |= !zIsEmpty2 ? 2048L : 1024L;
                }
            } else {
                i12 = 0;
                i13 = 0;
                label = null;
                textColorNew = null;
            }
            String iconImageUrlNew = cta != null ? cta.getIconImageUrlNew() : null;
            zIsGainOrLoss = SFUtils.isGainOrLoss(itemSubtitle);
            if ((j10 & 49) != 0) {
                j10 = zIsGainOrLoss ? j10 | 128 : j10 | 64;
            }
            long j15 = j10 & 33;
            if (j15 != 0) {
                boolean zIsEmpty3 = TextUtils.isEmpty(iconImageUrlNew);
                if (j15 != 0) {
                    j10 |= zIsEmpty3 ? 8192L : 4096L;
                }
                if (zIsEmpty3) {
                    i14 = 8;
                }
            }
            if ((j10 & 33) == 0 || item == null) {
                i10 = i12;
                j11 = 0;
                j13 = 64;
                str4 = null;
                str = itemSubtitle;
                str5 = iconImageUrlNew;
                i11 = i14;
                i14 = i13;
                str6 = textColorNew;
                str2 = null;
                str3 = label;
                j12 = 49;
            } else {
                String str9 = item.getmName();
                str4 = item.getmTitle();
                j13 = 64;
                String str10 = itemSubtitle;
                str5 = iconImageUrlNew;
                i11 = i14;
                i14 = i13;
                str6 = textColorNew;
                str = str10;
                i10 = i12;
                str2 = str9;
                j11 = 0;
                str3 = label;
                j12 = 49;
            }
        } else {
            j11 = 0;
            j12 = 49;
            j13 = 64;
            i10 = 0;
            i11 = 0;
            zIsGainOrLoss = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        String str11 = ((j10 & j13) == j11 || item == null) ? null : item.getmAltImageUrl();
        long j16 = 33 & j10;
        if (j16 != j11) {
            if (i14 == 0) {
                str6 = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            str7 = str6;
        } else {
            str7 = null;
        }
        String str12 = ((128 & j10) == j11 || item == null) ? null : item.getmImageUrl();
        long j17 = j10 & j12;
        if (j17 != j11) {
            str8 = zIsGainOrLoss ? str12 : str11;
        }
        if ((32 & j10) != j11) {
            this.comboTablePmlParent.setOnClickListener(this.mCallback71);
        }
        if (j16 != j11) {
            CommonAccessibilityBindings.comboTableAccessibility(this.comboTablePmlParent, item);
            this.nameTextView.setText(str2);
            this.refreshIcon.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.refreshText, str3);
            this.refreshText.setVisibility(i10);
            CommonTextBindings.settextColor(this.refreshText, str7);
            this.subtitleTextView.setText(str);
            this.titleTextView.setText(str4);
        }
        if (j17 != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.iconView, str8, 0, false, false, 0, null, false, customAction, false);
            ClickableRVChildViewHolder.setImageUrl(this.refreshIcon, str5, 0, false, false, 0, null, true, customAction, false);
        }
        if ((j10 & 48) != j11) {
            CommonTextBindings.setTitleTextTheme(this.nameTextView, customAction);
            CommonTextBindings.setTitleTextTheme(this.refreshText, customAction);
            CommonTextBindings.setTitleTextTheme(this.subtitleTextView, customAction);
            CommonTextBindings.setTitleTextTheme(this.titleTextView, customAction);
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
        if (i10 == 0) {
            return onChangeItem((Item) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytComboTablePmlBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTablePmlBinding
    public void setHandler(ComboTableVH comboTableVH) {
        this.mHandler = comboTableVH;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTablePmlBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTablePmlBinding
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
            setHandler((ComboTableVH) obj);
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

    @Override // net.one97.storefront.databinding.LytComboTablePmlBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.mView = view;
    }

    private LytComboTablePmlBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[3], (TextView) objArr[1], (View) objArr[7], (SFBaseImageView) objArr[5], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.comboTablePmlParent.setTag(null);
        this.iconView.setTag(null);
        this.nameTextView.setTag(null);
        this.refreshIcon.setTag(null);
        this.refreshText.setTag(null);
        this.subtitleTextView.setTag(null);
        this.titleTextView.setTag(null);
        setRootTag(view);
        this.mCallback71 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
