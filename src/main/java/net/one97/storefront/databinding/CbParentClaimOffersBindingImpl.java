package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.CBOfferCardCarouselVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CbParentClaimOffersBindingImpl extends CbParentClaimOffersBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback17;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rv_claim_offer, 6);
    }

    public CbParentClaimOffersBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        CBOfferCardCarouselVH cBOfferCardCarouselVH = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (cBOfferCardCarouselVH != null) {
            cBOfferCardCarouselVH.handleHeaderClick(view2);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        String title;
        String textColour;
        String subtitle;
        ViewTab viewTab;
        String label;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        int i11 = 0;
        String str = null;
        if ((j10 & 25) != 0) {
            long j12 = j10 & 17;
            if (j12 != 0) {
                if (view != null) {
                    viewTab = view.getViewTab();
                    subtitle = view.getSubtitle();
                } else {
                    viewTab = null;
                    subtitle = null;
                }
                if (viewTab != null) {
                    label = viewTab.getLabel();
                    textColour = viewTab.getTextColour();
                } else {
                    textColour = null;
                    label = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(label);
                boolean zIsEmpty2 = TextUtils.isEmpty(textColour);
                if (j12 != 0) {
                    j10 |= zIsEmpty ? 256L : 128L;
                }
                i11 = zIsEmpty ? 8 : 0;
                int i12 = !zIsEmpty2 ? 1 : 0;
                if ((j10 & 17) != 0) {
                    j10 |= !zIsEmpty2 ? 64L : 32L;
                }
                int i13 = i11;
                i11 = i12;
                i10 = i13;
            } else {
                i10 = 0;
                textColour = null;
                subtitle = null;
            }
            if (view != null) {
                title = view.getTitle();
                j11 = 0;
            } else {
                j11 = 0;
                title = null;
            }
        } else {
            j11 = 0;
            i10 = 0;
            title = null;
            textColour = null;
            subtitle = null;
        }
        long j13 = 17 & j10;
        if (j13 != j11) {
            str = i11 != 0 ? textColour : "#00B8F5";
        }
        if (j13 != j11) {
            CommonColorBindings.setBackGroundColor(this.mboundView0, view);
            cozkde5.XbU7b.osx7Pl0E(this.tvSavedOffers, subtitle);
            this.viewAllCta.setVisibility(i10);
            CommonTextBindings.settextColor(this.viewAllCta, str);
        }
        if ((16 & j10) != j11) {
            this.titleClickContainer.setOnClickListener(this.mCallback17);
        }
        if ((20 & j10) != j11) {
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.tvClaim, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.tvSavedOffers, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.tvVoucherValue, customAction);
        }
        if ((j10 & 25) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.tvClaim, title);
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
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.CbParentClaimOffersBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.CbParentClaimOffersBinding
    public void setHandler(CBOfferCardCarouselVH cBOfferCardCarouselVH) {
        this.mHandler = cBOfferCardCarouselVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((CBOfferCardCarouselVH) obj);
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

    @Override // net.one97.storefront.databinding.CbParentClaimOffersBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private CbParentClaimOffersBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RecyclerView) objArr[6], (View) objArr[1], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[5]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.titleClickContainer.setTag(null);
        this.tvClaim.setTag(null);
        this.tvSavedOffers.setTag(null);
        this.tvVoucherValue.setTag(null);
        this.viewAllCta.setTag(null);
        setRootTag(view);
        this.mCallback17 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
