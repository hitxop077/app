package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentInterstitialBottomSheetBindingImpl extends FragmentInterstitialBottomSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ivClose, 4);
        sparseIntArray.put(R.id.ivHeroImage, 5);
        sparseIntArray.put(R.id.barrierImg, 6);
        sparseIntArray.put(R.id.ivLeftArrow, 7);
        sparseIntArray.put(R.id.ivRightArrow, 8);
        sparseIntArray.put(R.id.tvExpiresIn, 9);
        sparseIntArray.put(R.id.timerComposeView, 10);
        sparseIntArray.put(R.id.ctaBackground, 11);
        sparseIntArray.put(R.id.ivCtaShimmer, 12);
    }

    public FragmentInterstitialBottomSheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.itemSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String itemSubtitle;
        String str;
        String label;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        long j11 = 7 & j10;
        String str2 = null;
        if (j11 != 0) {
            if ((j10 & 5) != 0) {
                if (item != null) {
                    str = item.getmName();
                    cta = item.getCta();
                } else {
                    str = null;
                    cta = null;
                }
                label = cta != null ? cta.getLabel() : null;
            } else {
                str = null;
                label = null;
            }
            itemSubtitle = item != null ? item.getItemSubtitle() : null;
            str2 = label;
        } else {
            itemSubtitle = null;
            str = null;
        }
        if ((j10 & 5) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvCtaLabel, str2);
            cozkde5.XbU7b.osx7Pl0E(this.tvName, str);
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvSubtitle, itemSubtitle);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.FragmentInterstitialBottomSheetBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item != i10) {
            return false;
        }
        setItem((Item) obj);
        return true;
    }

    private FragmentInterstitialBottomSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (Barrier) objArr[6], (ConstraintLayout) objArr[0], (View) objArr[11], (SFBaseImageView) objArr[4], (SFBaseImageView) objArr[12], (SFBaseImageView) objArr[5], (SFBaseImageView) objArr[7], (SFBaseImageView) objArr[8], (ComposeView) objArr[10], (TextView) objArr[3], (TextView) objArr[9], (TextView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.clInterstitialBs.setTag(null);
        this.tvCtaLabel.setTag(null);
        this.tvName.setTag(null);
        this.tvSubtitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
