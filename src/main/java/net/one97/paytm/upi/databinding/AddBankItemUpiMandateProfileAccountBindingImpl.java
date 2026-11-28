package net.one97.paytm.upi.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class AddBankItemUpiMandateProfileAccountBindingImpl extends AddBankItemUpiMandateProfileAccountBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback22;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.divider5, 5);
    }

    public AddBankItemUpiMandateProfileAccountBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        CheckBox checkBox;
        Go.MY3jR mY3jR = this.mUiData;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.mViewModel;
        if (mandateConfirmationViewModel == null || (checkBox = this.cbBankIcon) == null) {
            return;
        }
        checkBox.isChecked();
        mandateConfirmationViewModel.ywA25jds(mY3jR, this.cbBankIcon.isChecked());
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListenerRFPiQv6;
        String str;
        Drawable drawableIvfTYNl;
        String strELbhX59K;
        boolean zEszJ2B0a;
        String strZDWsfFRp;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Go.MY3jR mY3jR = this.mUiData;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.mViewModel;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if ((j10 & 5) == 0 || mY3jR == null) {
                drawableIvfTYNl = null;
                strELbhX59K = null;
                zEszJ2B0a = false;
                strZDWsfFRp = null;
            } else {
                strZDWsfFRp = mY3jR.zDWsfFRp();
                zEszJ2B0a = mY3jR.eszJ2B0a();
                drawableIvfTYNl = mY3jR.ivfTYNl();
                strELbhX59K = mY3jR.eLbhX59K();
            }
            onCheckedChangeListenerRFPiQv6 = mandateConfirmationViewModel != null ? mandateConfirmationViewModel.rFPiQv6(mY3jR) : null;
            str = strZDWsfFRp;
            z10 = zEszJ2B0a;
        } else {
            onCheckedChangeListenerRFPiQv6 = null;
            str = null;
            drawableIvfTYNl = null;
            strELbhX59K = null;
        }
        if ((5 & j10) != 0) {
            cozkde5.MY3jR.eszJ2B0a(this.cbBankIcon, z10);
            cozkde5.RFQ3AA8.eszJ2B0a(this.ivBank, drawableIvfTYNl);
            cozkde5.XbU7b.osx7Pl0E(this.tvBankName, str);
            cozkde5.XbU7b.osx7Pl0E(this.tvCheckBalance, strELbhX59K);
        }
        if (j11 != 0) {
            cozkde5.MY3jR.aXYSYCVY(this.cbBankIcon, onCheckedChangeListenerRFPiQv6, null);
        }
        if ((j10 & 4) != 0) {
            this.relativeLayout.setOnClickListener(this.mCallback22);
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

    @Override // net.one97.paytm.upi.databinding.AddBankItemUpiMandateProfileAccountBinding
    public void setUiData(Go.MY3jR mY3jR) {
        this.mUiData = mY3jR;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((Go.MY3jR) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zPJpxWz != i10) {
            return false;
        }
        setViewModel((MandateConfirmationViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.upi.databinding.AddBankItemUpiMandateProfileAccountBinding
    public void setViewModel(MandateConfirmationViewModel mandateConfirmationViewModel) {
        this.mViewModel = mandateConfirmationViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zPJpxWz);
        super.requestRebind();
    }

    private AddBankItemUpiMandateProfileAccountBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (CheckBox) objArr[1], (View) objArr[5], (ShapeableImageView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.cbBankIcon.setTag(null);
        this.ivBank.setTag(null);
        this.relativeLayout.setTag(null);
        this.tvBankName.setTag(null);
        this.tvCheckBalance.setTag(null);
        setRootTag(view);
        this.mCallback22 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
