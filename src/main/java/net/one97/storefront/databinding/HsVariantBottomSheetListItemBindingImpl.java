package net.one97.storefront.databinding;

import Ac.RFQ3AA8;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.HSVariantBottomSheetRVAdapterViewHolder;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class HsVariantBottomSheetListItemBindingImpl extends HsVariantBottomSheetListItemBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback60;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final SFBaseImageView mboundView1;
    private final TextView mboundView2;
    private final TextView mboundView3;
    private final TextView mboundView4;

    public HsVariantBottomSheetListItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        HSVariantBottomSheetRVAdapterViewHolder hSVariantBottomSheetRVAdapterViewHolder = this.mHolder;
        if (hSVariantBottomSheetRVAdapterViewHolder != null) {
            hSVariantBottomSheetRVAdapterViewHolder.onProductClick();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        String str;
        String rupeesFormat;
        String name;
        String rupeesFormat2;
        String variantValue;
        String str2;
        String variantLabel;
        String str3;
        String str4;
        String str5;
        String str6;
        int i11;
        String imageUrl;
        boolean zIsDiscounted;
        String discountPercent;
        String actualPrice;
        String discountedPrice;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRGridProduct cJRGridProduct = this.mItem;
        HSVariantBottomSheetRVAdapterViewHolder hSVariantBottomSheetRVAdapterViewHolder = this.mHolder;
        long j12 = 7;
        long j13 = 32;
        boolean z10 = false;
        String str7 = null;
        if ((j10 & 7) != 0) {
            long j14 = j10 & 5;
            if (j14 != 0) {
                if (cJRGridProduct != null) {
                    imageUrl = cJRGridProduct.getImageUrl();
                    actualPrice = cJRGridProduct.getActualPrice();
                    discountedPrice = cJRGridProduct.getDiscountedPrice();
                    zIsDiscounted = cJRGridProduct.isDiscounted();
                    variantValue = cJRGridProduct.getVariantValue();
                    discountPercent = cJRGridProduct.getDiscountPercent();
                    j11 = 0;
                } else {
                    j11 = 0;
                    zIsDiscounted = false;
                    discountPercent = null;
                    imageUrl = null;
                    actualPrice = null;
                    discountedPrice = null;
                    variantValue = null;
                }
                if (j14 != 0) {
                    j10 |= zIsDiscounted ? 16L : 8L;
                }
                rupeesFormat = StringUtils.getRupeesFormat(actualPrice);
                rupeesFormat2 = StringUtils.getRupeesFormat(discountedPrice);
                i11 = zIsDiscounted ? 0 : 8;
                str = discountPercent + RFQ3AA8.GTM_LABEL_PERCENTAGE;
            } else {
                j11 = 0;
                i11 = 0;
                str = null;
                rupeesFormat = null;
                rupeesFormat2 = null;
                imageUrl = null;
                variantValue = null;
            }
            name = cJRGridProduct != null ? cJRGridProduct.getName() : null;
            z10 = name != null;
            if ((j10 & j12) != j11) {
                j10 = z10 ? j10 | 64 : j10 | 32;
            }
            str2 = imageUrl;
            i10 = i11;
        } else {
            j11 = 0;
            j12 = 7;
            i10 = 0;
            str = null;
            rupeesFormat = null;
            name = null;
            rupeesFormat2 = null;
            variantValue = null;
            str2 = null;
        }
        long j15 = j10 & 6;
        if (j15 != j11) {
            variantLabel = hSVariantBottomSheetRVAdapterViewHolder != null ? hSVariantBottomSheetRVAdapterViewHolder.getVariantLabel() : null;
            str3 = variantLabel + SFMiYa.COLON;
        } else {
            j13 = 32;
            variantLabel = null;
            str3 = null;
        }
        if ((96 & j10) != j11) {
            if (cJRGridProduct != null) {
                variantValue = cJRGridProduct.getVariantValue();
            }
            str5 = variantValue;
            if (hSVariantBottomSheetRVAdapterViewHolder != null) {
                variantLabel = hSVariantBottomSheetRVAdapterViewHolder.getVariantLabel();
            }
            if ((j10 & j13) != j11) {
                str4 = (variantLabel + ": ") + str5;
            } else {
                str4 = null;
            }
        } else {
            str4 = null;
            str5 = variantValue;
        }
        if ((j10 & 64) != j11) {
            str6 = (((name + ", ") + variantLabel) + ": ") + str5;
        } else {
            str6 = null;
        }
        long j16 = j10 & j12;
        if (j16 != j11) {
            str7 = z10 ? str6 : str4;
        }
        String str8 = str7;
        if ((j10 & 5) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.actualPrice, rupeesFormat);
            this.actualPrice.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.discountPercent, str);
            this.discountPercent.setVisibility(i10);
            ClickableRVChildViewHolder.setImageUrl(this.mboundView1, str2, 0, false, false, 0, null, false, null, false);
            cozkde5.XbU7b.osx7Pl0E(this.mboundView3, str5);
            cozkde5.XbU7b.osx7Pl0E(this.mboundView4, rupeesFormat2);
        }
        if (j16 != j11 && VI3TfJlk.getBuildSdkInt() >= 4) {
            this.mboundView0.setContentDescription(str8);
        }
        if ((j10 & 4) != j11) {
            this.mboundView0.setOnClickListener(this.mCallback60);
        }
        if (j15 != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.mboundView2, str3);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.HsVariantBottomSheetListItemBinding
    public void setHolder(HSVariantBottomSheetRVAdapterViewHolder hSVariantBottomSheetRVAdapterViewHolder) {
        this.mHolder = hSVariantBottomSheetRVAdapterViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.holder);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.HsVariantBottomSheetListItemBinding
    public void setItem(CJRGridProduct cJRGridProduct) {
        this.mItem = cJRGridProduct;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((CJRGridProduct) obj);
            return true;
        }
        if (BR.holder != i10) {
            return false;
        }
        setHolder((HSVariantBottomSheetRVAdapterViewHolder) obj);
        return true;
    }

    private HsVariantBottomSheetListItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[5], (TextView) objArr[6]);
        this.mDirtyFlags = -1L;
        this.actualPrice.setTag(null);
        this.discountPercent.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        SFBaseImageView sFBaseImageView = (SFBaseImageView) objArr[1];
        this.mboundView1 = sFBaseImageView;
        sFBaseImageView.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.mboundView2 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[3];
        this.mboundView3 = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[4];
        this.mboundView4 = textView3;
        textView3.setTag(null);
        setRootTag(view);
        this.mCallback60 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
