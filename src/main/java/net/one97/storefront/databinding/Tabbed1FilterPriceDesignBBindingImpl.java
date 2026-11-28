package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.view.customviews.Tabbed1CustomEditTextView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Tabbed1FilterPriceDesignBBindingImpl extends Tabbed1FilterPriceDesignBBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final TextView mboundView1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.fromTxtLayout, 5);
        sparseIntArray.put(R.id.toTxtLayout, 6);
    }

    public Tabbed1FilterPriceDesignBBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRFilterItem cJRFilterItem = this.mItem;
        CustomAction customAction = this.mCustomAction;
        String str = this.mInitialFrom;
        String str2 = this.mInitialTo;
        long j11 = 17 & j10;
        String str3 = null;
        if (j11 != 0) {
            str3 = ((cJRFilterItem != null ? cJRFilterItem.getTitle() : null) + " ") + this.mboundView1.getResources().getString(R.string.jr_home_tabbed_price_range);
        }
        long j12 = 18 & j10;
        long j13 = 20 & j10;
        long j14 = j10 & 24;
        if (j13 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.fromTxt, str);
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.mboundView1, str3);
        }
        if (j12 != 0) {
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.mboundView1, customAction);
            PriceRangeSeekBar.filterCustomAction(this.seekBar, customAction);
        }
        if (j14 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.toTxt, str2);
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
        return false;
    }

    @Override // net.one97.storefront.databinding.Tabbed1FilterPriceDesignBBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1FilterPriceDesignBBinding
    public void setInitialFrom(String str) {
        this.mInitialFrom = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.initialFrom);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1FilterPriceDesignBBinding
    public void setInitialTo(String str) {
        this.mInitialTo = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.initialTo);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1FilterPriceDesignBBinding
    public void setItem(CJRFilterItem cJRFilterItem) {
        this.mItem = cJRFilterItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((CJRFilterItem) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.initialFrom == i10) {
            setInitialFrom((String) obj);
            return true;
        }
        if (BR.initialTo != i10) {
            return false;
        }
        setInitialTo((String) obj);
        return true;
    }

    private Tabbed1FilterPriceDesignBBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Tabbed1CustomEditTextView) objArr[2], (TextInputLayout) objArr[5], (LinearLayout) objArr[0], (PriceRangeSeekBar) objArr[4], (Tabbed1CustomEditTextView) objArr[3], (TextInputLayout) objArr[6]);
        this.mDirtyFlags = -1L;
        this.fromTxt.setTag(null);
        this.llPriceRange.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.mboundView1 = textView;
        textView.setTag(null);
        this.seekBar.setTag(null);
        this.toTxt.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
