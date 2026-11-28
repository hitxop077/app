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
import net.one97.storefront.R;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.customviews.StrikeThroughTextView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.Tabbed1ListItemViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Tabbed1ListItemNewBindingImpl extends Tabbed1ListItemNewBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback100;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.actual_strike_price, 10);
        sparseIntArray.put(R.id.textView3, 11);
    }

    public Tabbed1ListItemNewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        CJRGridProduct cJRGridProduct = this.mProduct;
        Tabbed1ListItemViewHolder tabbed1ListItemViewHolder = this.mHolder;
        if (tabbed1ListItemViewHolder != null) {
            tabbed1ListItemViewHolder.handleGridDeepLink(cJRGridProduct, tabbed1ListItemViewHolder.getAdapterPosition());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String offerV1Text;
        String name;
        String brand;
        String offerV1Subtext;
        int i10;
        int i11;
        long j11;
        long j12;
        int i12;
        String str;
        String str2;
        String str3;
        int i13;
        int i14;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRGridProduct cJRGridProduct = this.mProduct;
        Tabbed1ListItemViewHolder tabbed1ListItemViewHolder = this.mHolder;
        CustomAction customAction = this.mCustomAction;
        long j13 = j10 & 9;
        Context context = null;
        int i15 = 0;
        if (j13 != 0) {
            if (cJRGridProduct != null) {
                name = cJRGridProduct.getName();
                brand = cJRGridProduct.getBrand();
            } else {
                name = null;
                brand = null;
            }
            offerV1Subtext = StringUtils.getOfferV1Subtext(cJRGridProduct);
            offerV1Text = StringUtils.getOfferV1Text(cJRGridProduct);
            boolean zIsEmpty = TextUtils.isEmpty(name);
            boolean zIsEmpty2 = TextUtils.isEmpty(brand);
            boolean zIsEmpty3 = TextUtils.isEmpty(offerV1Text);
            if (j13 != 0) {
                j10 |= !zIsEmpty ? 128L : 64L;
            }
            if ((j10 & 9) != 0) {
                j10 |= !zIsEmpty2 ? 512L : 256L;
            }
            if ((j10 & 9) != 0) {
                j10 |= !zIsEmpty3 ? 32L : 16L;
            }
            i10 = !zIsEmpty ? 0 : 8;
            i11 = !zIsEmpty2 ? 0 : 8;
            if (zIsEmpty3) {
                i15 = 8;
            }
        } else {
            offerV1Text = null;
            name = null;
            brand = null;
            offerV1Subtext = null;
            i10 = 0;
            i11 = 0;
        }
        long j14 = j10 & 14;
        if (j14 != 0 && tabbed1ListItemViewHolder != null) {
            context = tabbed1ListItemViewHolder.getContext();
        }
        if ((j10 & 12) != 0) {
            CommonTextBindings.setSubtitleTextThemeWithoutFontChange(this.actualPrice, customAction);
            CommonColorBindings.tabbedDivider(this.divider, customAction);
            CommonTextBindings.setSubtitleTextTheme(this.offerV1Subtext, customAction);
            CommonTextBindings.tabbedDiscountedView(this.offerV1Text, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.offerV1Text, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.pointsPrice, customAction);
            CommonTextBindings.setTitleTextTheme(this.textView, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.textView1, customAction);
            CommonTextBindings.setSubtitleTextTheme(this.textView2, customAction);
            CommonColorBindings.setDarkForeground(this.topLayout, customAction);
        }
        if (j14 != 0) {
            i13 = i10;
            long j15 = j10;
            i14 = i11;
            str = name;
            str3 = offerV1Subtext;
            i12 = i15;
            j12 = 0;
            str2 = brand;
            j11 = j15;
            ClickableRVChildViewHolder.setImageUrl(this.imageView, null, 0, false, false, 0, context, false, customAction, true);
        } else {
            j11 = j10;
            j12 = 0;
            i12 = i15;
            str = name;
            str2 = brand;
            str3 = offerV1Subtext;
            i13 = i10;
            i14 = i11;
        }
        if ((j11 & 9) != j12) {
            cozkde5.XbU7b.osx7Pl0E(this.offerV1Subtext, str3);
            cozkde5.XbU7b.osx7Pl0E(this.offerV1Text, offerV1Text);
            this.offerV1Text.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.textView, str2);
            this.textView.setVisibility(i14);
            cozkde5.XbU7b.osx7Pl0E(this.textView2, str);
            this.textView2.setVisibility(i13);
        }
        if ((j11 & 8) != j12) {
            this.topLayout.setOnClickListener(this.mCallback100);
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
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.Tabbed1ListItemNewBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ListItemNewBinding
    public void setHolder(Tabbed1ListItemViewHolder tabbed1ListItemViewHolder) {
        this.mHolder = tabbed1ListItemViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.holder);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ListItemNewBinding
    public void setProduct(CJRGridProduct cJRGridProduct) {
        this.mProduct = cJRGridProduct;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.product);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.product == i10) {
            setProduct((CJRGridProduct) obj);
            return true;
        }
        if (BR.holder == i10) {
            setHolder((Tabbed1ListItemViewHolder) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private Tabbed1ListItemNewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (StrikeThroughTextView) objArr[5], (LinearLayout) objArr[10], (View) objArr[9], (SFBaseImageView) objArr[1], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[11], (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.actualPrice.setTag(null);
        this.divider.setTag(null);
        this.imageView.setTag(null);
        this.offerV1Subtext.setTag(null);
        this.offerV1Text.setTag(null);
        this.pointsPrice.setTag(null);
        this.textView.setTag(null);
        this.textView1.setTag(null);
        this.textView2.setTag(null);
        this.topLayout.setTag(null);
        setRootTag(view);
        this.mCallback100 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
