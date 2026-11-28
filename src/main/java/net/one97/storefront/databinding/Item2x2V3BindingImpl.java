package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Item2x2V3BindingImpl extends Item2x2V3Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback110;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.barrier_below_label_row, 5);
        sparseIntArray.put(R.id.layout_2x2_centered_stack, 6);
    }

    public Item2x2V3BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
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

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        Item.LayoutData layoutData;
        String labelImageUrl;
        Item.LayoutData layout;
        String str;
        String strTrim;
        String str2;
        boolean object;
        boolean z10;
        String str3;
        String str4;
        boolean zIsEmpty;
        boolean z11;
        boolean z12;
        int i10;
        boolean z13;
        String labelBgColor;
        SFJsonObject viewPropertiesMap;
        String str5;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        String formattedCashbackTitle = null;
        int i11 = 0;
        if ((29 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (item != null) {
                    layout = item.getLayout();
                    layoutData = item.mLayout;
                } else {
                    layoutData = null;
                    layout = null;
                }
                labelImageUrl = layout != null ? layout.getLabelImageUrl() : null;
                labelBgColor = layoutData != null ? layoutData.getLabelBgColor() : null;
                if ((j10 & 17) == j11 || layoutData == null) {
                    j12 = 4096;
                    str = null;
                } else {
                    j12 = 4096;
                    str = layoutData.mLabel;
                }
            } else {
                j11 = 0;
                j12 = 4096;
                layoutData = null;
                labelImageUrl = null;
                layout = null;
                str = null;
                labelBgColor = null;
            }
            if ((j10 & 17) != j11) {
                if (item != null) {
                    viewPropertiesMap = item.getViewPropertiesMap();
                    str5 = item.getmName();
                } else {
                    viewPropertiesMap = null;
                    str5 = null;
                }
                j13 = 65536;
                Object obj = viewPropertiesMap != null ? viewPropertiesMap.get("show_img_label") : null;
                strTrim = str5 != null ? str5.trim() : null;
                object = SFUtils.INSTANCE.parseObject(obj);
                if ((j10 & 131072) != j11) {
                    j10 |= object ? 1024L : 512L;
                }
                if ((j10 & 17) != j11) {
                    j10 = object ? j10 | 65536 : j10 | 32768;
                }
                z10 = !object;
                if ((j10 & 17) != j11) {
                    j10 = !object ? j10 | j12 : j10 | 2048;
                }
            } else {
                j13 = 65536;
                strTrim = null;
                object = false;
                z10 = false;
            }
            str2 = labelBgColor;
        } else {
            j11 = 0;
            j12 = 4096;
            j13 = 65536;
            layoutData = null;
            labelImageUrl = null;
            layout = null;
            str = null;
            strTrim = null;
            str2 = null;
            object = false;
            z10 = false;
        }
        if ((j10 & 21) != j11 && sFItemRVViewHolder != null) {
            formattedCashbackTitle = sFItemRVViewHolder.getFormattedCashbackTitle(item);
        }
        if ((j10 & 70656) != j11) {
            if ((j10 & 66560) != j11) {
                if (item != null) {
                    layout = item.getLayout();
                }
                if (layout != null) {
                    labelImageUrl = layout.getLabelImageUrl();
                }
                zIsEmpty = TextUtils.isEmpty(labelImageUrl);
                z11 = (j10 & j13) != j11 ? !zIsEmpty : false;
            } else {
                zIsEmpty = false;
                z11 = false;
            }
            if ((j10 & j12) != j11) {
                if (item != null) {
                    layoutData = item.mLayout;
                }
                if (layoutData != null) {
                    str = layoutData.mLabel;
                }
                z12 = !TextUtils.isEmpty(str);
                String str6 = str;
                str3 = labelImageUrl;
                str4 = str6;
            } else {
                String str7 = str;
                str3 = labelImageUrl;
                str4 = str7;
                z12 = false;
            }
        } else {
            String str8 = str;
            str3 = labelImageUrl;
            str4 = str8;
            zIsEmpty = false;
            z11 = false;
            z12 = false;
        }
        long j14 = j10 & 17;
        if (j14 != j11) {
            z13 = z10 ? z12 : false;
            if (!object) {
                z11 = false;
            }
            if (j14 != j11) {
                j10 = z13 ? j10 | 262144 : j10 | 131072;
            }
            if ((j10 & 17) != j11) {
                j10 |= z11 ? 16384L : 8192L;
            }
            i10 = z11 ? 0 : 4;
        } else {
            i10 = 0;
            z13 = false;
        }
        long j15 = j10 & 131072;
        if (j15 != j11) {
            if (!object) {
                zIsEmpty = false;
            }
            if (j15 != j11) {
                j10 = zIsEmpty ? j10 | 64 : j10 | 32;
            }
        } else {
            zIsEmpty = false;
        }
        if ((j10 & 64) != j11) {
            if (item != null) {
                layoutData = item.mLayout;
            }
            if (layoutData != null) {
                str4 = layoutData.mLabel;
            }
            z12 = !TextUtils.isEmpty(str4);
        }
        if ((j10 & 131072) == j11 || !zIsEmpty) {
            z12 = false;
        }
        long j16 = j10 & 17;
        if (j16 != j11) {
            boolean z14 = z13 ? true : z12;
            if (j16 != j11) {
                j10 |= z14 ? 256L : 128L;
            }
            if (!z14) {
                i11 = 4;
            }
        }
        int i12 = i11;
        if ((j10 & 21) != j11) {
            this.button2XNText.setText(formattedCashbackTitle);
        }
        if ((j10 & 17) != j11) {
            this.ivImage.setVisibility(i10);
            this.textView4.setText(strTrim);
            this.tvLabel.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str4);
        }
        if ((j10 & 25) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.ivImage, str3, 0, false, true, 0, null, false, customAction, false);
            TextView textView = this.tvLabel;
            CommonColorBindings.setTextBackground(textView, str2, customAction, VI3TfJlk.getColorFromResource(textView, R.color.color_FED533), VI3TfJlk.getColorFromResource(this.tvLabel, R.color.divider_color_dark));
        }
        if ((j10 & 16) != j11) {
            this.layout2X2.setOnClickListener(this.mCallback110);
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

    @Override // net.one97.storefront.databinding.Item2x2V3Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Item2x2V3Binding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Item2x2V3Binding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Item2x2V3Binding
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

    private Item2x2V3BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (Barrier) objArr[5], (TextView) objArr[3], (SFImageView) objArr[2], (ConstraintLayout) objArr[0], (LinearLayout) objArr[6], (TextView) objArr[4], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.button2XNText.setTag(null);
        this.ivImage.setTag(null);
        this.layout2X2.setTag(null);
        this.textView4.setTag(null);
        this.tvLabel.setTag(null);
        setRootTag(view);
        this.mCallback110 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
