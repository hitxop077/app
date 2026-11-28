package net.one97.paytm.upi.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemViewMandateStatusDetailBindingImpl extends ItemViewMandateStatusDetailBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback11;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ItemViewMandateStatusDetailBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        Yo.AAnYcst aAnYcst = this.mCallback;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String title;
        int colorFromResource;
        int i10;
        int i11;
        Drawable icon;
        boolean showPaymentRequestCTA;
        boolean zIsActive;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Zo.AAnYcst aAnYcst = this.mUiData;
        long j11 = j10 & 5;
        Drawable drawable = null;
        String description = null;
        int i12 = 0;
        if (j11 != 0) {
            if (aAnYcst != null) {
                description = aAnYcst.getDescription();
                icon = aAnYcst.getIcon();
                zIsActive = aAnYcst.isActive();
                title = aAnYcst.getTitle();
                showPaymentRequestCTA = aAnYcst.getShowPaymentRequestCTA();
            } else {
                icon = null;
                title = null;
                showPaymentRequestCTA = false;
                zIsActive = false;
            }
            if (j11 != 0) {
                j10 |= zIsActive ? 16L : 8L;
            }
            if ((j10 & 5) != 0) {
                j10 |= showPaymentRequestCTA ? 256L : 128L;
            }
            i11 = zIsActive ? 0 : 8;
            boolean z10 = zIsActive;
            i12 = showPaymentRequestCTA ? 0 : 8;
            if ((j10 & 5) != 0) {
                j10 |= z10 ? 1088L : 544L;
            }
            int colorFromResource2 = androidx.databinding.VI3TfJlk.getColorFromResource(this.tvTitle, z10 ? net.one97.paytm.upi.HicDZW.black : net.one97.paytm.upi.HicDZW.gray);
            colorFromResource = androidx.databinding.VI3TfJlk.getColorFromResource(this.tvDescription, z10 ? net.one97.paytm.upi.HicDZW.black : net.one97.paytm.upi.HicDZW.gray);
            Drawable drawable2 = icon;
            i10 = colorFromResource2;
            str = description;
            drawable = drawable2;
        } else {
            str = null;
            title = null;
            colorFromResource = 0;
            i10 = 0;
            i11 = 0;
        }
        if ((4 & j10) != 0) {
            this.btViewPaymentRequest.setOnClickListener(this.mCallback11);
        }
        if ((j10 & 5) != 0) {
            this.btViewPaymentRequest.setVisibility(i12);
            this.divider3.setVisibility(i11);
            cozkde5.RFQ3AA8.eszJ2B0a(this.ivLogo, drawable);
            cozkde5.XbU7b.osx7Pl0E(this.tvDescription, str);
            this.tvDescription.setTextColor(colorFromResource);
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, title);
            this.tvTitle.setTextColor(i10);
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

    @Override // net.one97.paytm.upi.databinding.ItemViewMandateStatusDetailBinding
    public void setCallback(Yo.AAnYcst aAnYcst) {
        this.mCallback = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zDWsfFRp);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.ItemViewMandateStatusDetailBinding
    public void setUiData(Zo.AAnYcst aAnYcst) {
        this.mUiData = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((Zo.AAnYcst) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zDWsfFRp != i10) {
            return false;
        }
        setCallback((Yo.AAnYcst) obj);
        return true;
    }

    private ItemViewMandateStatusDetailBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[5], (View) objArr[4], (ImageView) objArr[2], (TextView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.btViewPaymentRequest.setTag(null);
        this.divider3.setTag(null);
        this.ivLogo.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvDescription.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback11 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
