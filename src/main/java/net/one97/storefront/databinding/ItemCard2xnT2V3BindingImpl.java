package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SmartCard2XNV3VH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ItemCard2xnT2V3BindingImpl extends ItemCard2xnT2V3Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback88;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ivDot, 6);
    }

    public ItemCard2xnT2V3BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.mTitle) {
            synchronized (this) {
                this.mDirtyFlags |= 16;
            }
            return true;
        }
        if (i10 != BR.itemSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SmartCard2XNV3VH smartCard2XNV3VH = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (smartCard2XNV3VH != null) {
            smartCard2XNV3VH.handleDeepLink(item, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        boolean z10;
        String str;
        String str2;
        int i11;
        String str3;
        View.OnClickListener clickListener;
        Context context;
        int i12;
        long j13;
        int i13;
        long j14;
        int finalPos;
        int i14;
        String itemSubtitle;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SmartCard2XNV3VH smartCard2XNV3VH = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        if ((119 & j10) != 0) {
            long j15 = j10 & 81;
            if (j15 != 0) {
                str2 = item != null ? item.getmTitle() : null;
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                if (j15 != 0) {
                    j10 |= zIsEmpty ? 4096L : 2048L;
                }
                i10 = zIsEmpty ? 8 : 0;
            } else {
                i10 = 0;
                str2 = null;
            }
            long j16 = j10 & 97;
            if (j16 != 0) {
                itemSubtitle = item != null ? item.getItemSubtitle() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(itemSubtitle);
                if (j16 != 0) {
                    j10 |= zIsEmpty2 ? 16384L : 8192L;
                }
                i14 = zIsEmpty2 ? 8 : 0;
            } else {
                i14 = 0;
                itemSubtitle = null;
            }
            long j17 = j10 & 65;
            j11 = 128;
            if (j17 != 0) {
                Item.LayoutData layoutData = item != null ? item.mLayout : null;
                str = layoutData != null ? layoutData.mLabel : null;
                z10 = layoutData == null;
                if (j17 != 0) {
                    j10 = z10 ? j10 | 256 : j10 | 128;
                }
            } else {
                z10 = false;
                str = null;
            }
            i11 = i14;
            str3 = itemSubtitle;
            j12 = 97;
        } else {
            j11 = 128;
            j12 = 97;
            i10 = 0;
            z10 = false;
            str = null;
            str2 = null;
            i11 = 0;
            str3 = null;
        }
        if ((j10 & 71) != 0) {
            int iSafeUnbox = VI3TfJlk.safeUnbox(num);
            if (smartCard2XNV3VH != null) {
                finalPos = smartCard2XNV3VH.getFinalPos(item, iSafeUnbox);
                clickListener = smartCard2XNV3VH.getClickListener(item, iSafeUnbox);
            } else {
                clickListener = null;
                finalPos = 0;
            }
            if ((j10 & 69) == 0 || smartCard2XNV3VH == null) {
                i12 = finalPos;
                context = null;
            } else {
                context = smartCard2XNV3VH.getContext();
                i12 = finalPos;
            }
        } else {
            clickListener = null;
            context = null;
            i12 = 0;
        }
        SFTextColor sFTextColorCreateSfTextColorXML = (j10 & 72) != 0 ? SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, VI3TfJlk.getColorFromResource(this.tvLabel, R.color.sf_white), null, customAction) : null;
        boolean zIsEmpty3 = (j10 & j11) != 0 ? TextUtils.isEmpty(str) : false;
        long j18 = j10 & 65;
        if (j18 != 0) {
            if (z10) {
                zIsEmpty3 = true;
            }
            if (j18 != 0) {
                j14 = j10 | (zIsEmpty3 ? 1024L : 512L);
            } else {
                j14 = j10;
            }
            i13 = zIsEmpty3 ? 8 : 0;
            j13 = j14;
        } else {
            j13 = j10;
            i13 = 0;
        }
        if ((j13 & 64) != 0) {
            this.accLlChild.setOnClickListener(this.mCallback88);
            ClickableRVChildViewHolder.setImageUrl(this.groupImageView, null, 8, false, false, 0, null, false, null, false);
        }
        if ((j13 & 71) != 0) {
            CommonAccessibilityBindings.setVerticalListContentDesc(this.accLlChild, item, i12);
            this.groupImageView.setOnClickListener(clickListener);
        }
        if ((j13 & 69) != 0) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.ivImg, item, 0, false, context);
        }
        if ((j13 & 65) != 0) {
            this.tvLabel.setVisibility(i13);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str);
        }
        if ((j13 & 72) != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvLabel, sFTextColorCreateSfTextColorXML);
        }
        if ((j13 & j12) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvSubTitle, str3);
            this.tvSubTitle.setVisibility(i11);
        }
        if ((j13 & 81) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str2);
            this.tvTitle.setVisibility(i10);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemCard2xnT2V3Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCard2xnT2V3Binding
    public void setHandler(SmartCard2XNV3VH smartCard2XNV3VH) {
        this.mHandler = smartCard2XNV3VH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCard2xnT2V3Binding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCard2xnT2V3Binding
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
            setHandler((SmartCard2XNV3VH) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private ItemCard2xnT2V3BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[6], (AppCompatImageView) objArr[3], (TextView) objArr[1], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.accLlChild.setTag(null);
        this.groupImageView.setTag(null);
        this.ivImg.setTag(null);
        this.tvLabel.setTag(null);
        this.tvSubTitle.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback88 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
