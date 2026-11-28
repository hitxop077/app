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
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Item2x2BindingImpl extends Item2x2Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback73;
    private long mDirtyFlags;

    public Item2x2BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:79:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0160  */
    /* JADX WARN: Code duplicated, block: B:84:0x0169  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        Item.LayoutData layout;
        String nameTextColor;
        Item.LayoutData layoutData;
        String bgColor;
        String str;
        boolean object;
        String strTrim;
        boolean z10;
        String str2;
        String labelImageUrl;
        String str3;
        String str4;
        boolean zIsEmpty;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int i11;
        String str5;
        String labelColor;
        String titleTextColor;
        String labelBgColor;
        SFJsonObject viewPropertiesMap;
        String str6;
        Item.LayoutData layout2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        if ((29 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (item != null) {
                    layout = item.getLayout();
                    layout2 = item.getLayout();
                    j11 = 4096;
                    layoutData = item.mLayout;
                } else {
                    j11 = 4096;
                    layout = null;
                    layout2 = null;
                    layoutData = null;
                }
                if (layout != null) {
                    bgColor = layout.getBgColor();
                    labelImageUrl = layout.getLabelImageUrl();
                } else {
                    bgColor = null;
                    labelImageUrl = null;
                }
                if (layout2 != null) {
                    labelColor = layout2.getLabelColor();
                    titleTextColor = layout2.getTitleTextColor();
                    nameTextColor = layout2.getNameTextColor();
                } else {
                    nameTextColor = null;
                    labelColor = null;
                    titleTextColor = null;
                }
                labelBgColor = layoutData != null ? layoutData.getLabelBgColor() : null;
                if ((j10 & 17) == 0 || layoutData == null) {
                    j12 = 65536;
                    str = null;
                } else {
                    j12 = 65536;
                    str = layoutData.mLabel;
                }
            } else {
                j11 = 4096;
                j12 = 65536;
                layout = null;
                nameTextColor = null;
                layoutData = null;
                bgColor = null;
                str = null;
                labelImageUrl = null;
                labelColor = null;
                titleTextColor = null;
                labelBgColor = null;
            }
            if ((j10 & 17) != 0) {
                if (item != null) {
                    viewPropertiesMap = item.getViewPropertiesMap();
                    str6 = item.getmName();
                } else {
                    viewPropertiesMap = null;
                    str6 = null;
                }
                Object obj = viewPropertiesMap != null ? viewPropertiesMap.get("show_img_label") : null;
                strTrim = str6 != null ? str6.trim() : null;
                object = SFUtils.INSTANCE.parseObject(obj);
                if ((j10 & 131072) != 0) {
                    j10 |= object ? 1024L : 512L;
                }
                if ((j10 & 17) != 0) {
                    j10 = object ? j10 | j12 : j10 | 32768;
                }
                z10 = !object;
                if ((j10 & 17) != 0) {
                    j10 = !object ? j10 | j11 : j10 | 2048;
                }
                str3 = labelColor;
                str2 = titleTextColor;
                str4 = labelBgColor;
            } else {
                str3 = labelColor;
                str2 = titleTextColor;
                str4 = labelBgColor;
                object = false;
                strTrim = null;
                z10 = false;
            }
        } else {
            j11 = 4096;
            j12 = 65536;
            layout = null;
            nameTextColor = null;
            layoutData = null;
            bgColor = null;
            str = null;
            object = false;
            strTrim = null;
            z10 = false;
            str2 = null;
            labelImageUrl = null;
            str3 = null;
            str4 = null;
        }
        String formattedCashbackTitle = ((j10 & 21) == 0 || sFItemRVViewHolder == null) ? null : sFItemRVViewHolder.getFormattedCashbackTitle(item);
        if ((j10 & 70656) != 0) {
            if ((j10 & 66560) != 0) {
                if (item != null) {
                    layout = item.getLayout();
                }
                if (layout != null) {
                    labelImageUrl = layout.getLabelImageUrl();
                }
                zIsEmpty = TextUtils.isEmpty(labelImageUrl);
                z12 = (j10 & j12) != 0 ? !zIsEmpty : false;
                if ((j10 & j11) != 0) {
                    if (item != null) {
                        layoutData = item.mLayout;
                    }
                    if (layoutData != null) {
                        str = layoutData.mLabel;
                    }
                    z11 = !TextUtils.isEmpty(str);
                } else {
                    z11 = false;
                }
            } else {
                zIsEmpty = false;
            }
            if ((j10 & j11) != 0) {
                if (item != null) {
                    layoutData = item.mLayout;
                }
                if (layoutData != null) {
                    str = layoutData.mLabel;
                }
                z11 = !TextUtils.isEmpty(str);
            } else {
                z11 = false;
            }
        } else {
            zIsEmpty = false;
            z11 = false;
            z12 = false;
        }
        long j13 = j10 & 17;
        if (j13 != 0) {
            z13 = z10 ? z11 : false;
            if (!object) {
                z12 = false;
            }
            if (j13 != 0) {
                j10 = z13 ? j10 | 262144 : j10 | 131072;
            }
            if ((j10 & 17) != 0) {
                j10 |= z12 ? 16384L : 8192L;
            }
            i10 = z12 ? 0 : 4;
        } else {
            z13 = false;
            i10 = 0;
        }
        long j14 = j10 & 131072;
        if (j14 != 0) {
            if (!object) {
                zIsEmpty = false;
            }
            if (j14 != 0) {
                j10 = zIsEmpty ? j10 | 64 : j10 | 32;
            }
        } else {
            zIsEmpty = false;
        }
        if ((j10 & 64) != 0) {
            if (item != null) {
                layoutData = item.mLayout;
            }
            if (layoutData != null) {
                str = layoutData.mLabel;
            }
            z11 = !TextUtils.isEmpty(str);
        }
        String str7 = str;
        if ((j10 & 131072) == 0 || !zIsEmpty) {
            z11 = false;
        }
        long j15 = j10 & 17;
        if (j15 != 0) {
            boolean z14 = z13 ? true : z11;
            if (j15 != 0) {
                j10 |= z14 ? 256L : 128L;
            }
            i11 = z14 ? 0 : 4;
        } else {
            i11 = 0;
        }
        if ((j10 & 21) != 0) {
            this.button2XNText.setText(formattedCashbackTitle);
        }
        if ((j10 & 25) != 0) {
            TextView textView = this.button2XNText;
            CommonTextBindings.setTextColorWithItem(textView, str2, customAction, VI3TfJlk.getColorFromResource(textView, R.color.cta_color_regular), VI3TfJlk.getColorFromResource(this.button2XNText, R.color.cta_color_dark));
            str5 = strTrim;
            ClickableRVChildViewHolder.setImageUrl(this.ivImage, labelImageUrl, 0, false, true, 0, null, false, customAction, false);
            CommonColorBindings.setColorBgWithDefault(this.layout2X2, bgColor, customAction);
            CommonTextBindings.setTextColorWithItem(this.textView4, nameTextColor, customAction, 0, 0);
            TextView textView2 = this.tvLabel;
            CommonColorBindings.setTextBackground(textView2, str4, customAction, VI3TfJlk.getColorFromResource(textView2, R.color.color_FED533), VI3TfJlk.getColorFromResource(this.tvLabel, R.color.divider_color_dark));
            CommonTextBindings.setTextColorWithItem(this.tvLabel, str3, customAction, 0, 0);
        } else {
            str5 = strTrim;
        }
        if ((j10 & 17) != 0) {
            this.ivImage.setVisibility(i10);
            this.textView4.setText(str5);
            this.tvLabel.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str7);
        }
        if ((j10 & 16) != 0) {
            this.layout2X2.setOnClickListener(this.mCallback73);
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

    @Override // net.one97.storefront.databinding.Item2x2Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Item2x2Binding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Item2x2Binding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Item2x2Binding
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

    private Item2x2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (TextView) objArr[3], (SFImageView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[4], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.button2XNText.setTag(null);
        this.ivImage.setTag(null);
        this.layout2X2.setTag(null);
        this.textView4.setTag(null);
        this.tvLabel.setTag(null);
        setRootTag(view);
        this.mCallback73 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
