package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSmartStatusTiBindingImpl extends ItemSmartStatusTiBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback82;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.shimmer_layout, 5);
        sparseIntArray.put(R.id.shimmer_ll, 6);
    }

    public ItemSmartStatusTiBindingImpl(XbU7b xbU7b, View view) {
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
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        Item item = this.mItem;
        if (clickableRVChildViewHolder != null) {
            clickableRVChildViewHolder.handleCTAClick(item);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        String label;
        String str3;
        CustomAction customAction;
        SFTextColor sFTextColorCreateSfTextColorXML;
        String str4;
        String itemSubtitle;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction2 = this.mCustomAction;
        int i10 = 0;
        SFTextColor sFTextColorCreateSfTextColorXML2 = null;
        if ((j10 & 21) != 0) {
            long j11 = j10 & 17;
            if (j11 != 0) {
                if (item != null) {
                    cta = item.getCta();
                    str4 = item.getmTitle();
                    itemSubtitle = item.getItemSubtitle();
                } else {
                    cta = null;
                    str4 = null;
                    itemSubtitle = null;
                }
                label = cta != null ? cta.getLabel() : null;
                boolean zIsEmpty = TextUtils.isEmpty(label);
                if (j11 != 0) {
                    j10 |= !zIsEmpty ? 64L : 32L;
                }
                if (zIsEmpty) {
                    i10 = 8;
                }
            } else {
                label = null;
                str4 = null;
                itemSubtitle = null;
            }
            str3 = item != null ? item.getmImageUrl() : null;
            customAction = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getmCustomAction() : null;
            str = str4;
            str2 = itemSubtitle;
        } else {
            str = null;
            str2 = null;
            label = null;
            str3 = null;
            customAction = null;
        }
        long j12 = j10 & 24;
        if (j12 != 0) {
            sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.tvTitle, R.color.sf_black), null, customAction2);
            sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.tvSubtitle, R.color.color_8A101010), null, customAction2);
        } else {
            sFTextColorCreateSfTextColorXML = null;
        }
        if ((j10 & 21) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.ivImage, str3, 0, false, false, 0, null, false, customAction, true);
        }
        if ((j10 & 17) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvCta, label);
            this.tvCta.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.tvSubtitle, str2);
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str);
        }
        if ((j10 & 16) != 0) {
            this.tvCta.setOnClickListener(this.mCallback82);
        }
        if (j12 != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvSubtitle, sFTextColorCreateSfTextColorXML2);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvTitle, sFTextColorCreateSfTextColorXML);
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

    @Override // net.one97.storefront.databinding.ItemSmartStatusTiBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartStatusTiBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartStatusTiBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartStatusTiBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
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
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private ItemSmartStatusTiBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[1], (ShimmerFrameLayout) objArr[5], (View) objArr[6], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.ivImage.setTag(null);
        this.tvCta.setTag(null);
        this.tvSubtitle.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback82 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
