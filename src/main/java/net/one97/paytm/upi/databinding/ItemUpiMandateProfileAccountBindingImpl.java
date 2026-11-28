package net.one97.paytm.upi.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.imageview.ShapeableImageView;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemUpiMandateProfileAccountBindingImpl extends ItemUpiMandateProfileAccountBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback16;
    private final View.OnClickListener mCallback17;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ivBank, 6);
    }

    public ItemUpiMandateProfileAccountBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        CheckBox checkBox;
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            Go.AAnYcst aAnYcst = this.mUiData;
            MandateConfirmationViewModel mandateConfirmationViewModel = this.mViewModel;
            if (mandateConfirmationViewModel != null) {
                mandateConfirmationViewModel.nuVNgEgU(aAnYcst, this.upiProgressBar, view);
                return;
            }
            return;
        }
        Go.AAnYcst aAnYcst2 = this.mUiData;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = this.mViewModel;
        if (mandateConfirmationViewModel2 == null || (checkBox = this.cbBankIcon) == null) {
            return;
        }
        checkBox.isChecked();
        mandateConfirmationViewModel2.ywA25jds(aAnYcst2, this.cbBankIcon.isChecked());
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListenerRFPiQv6;
        String str;
        String str2;
        String strELbhX59K;
        int colorFromResource;
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        String str3;
        int i14;
        int i15;
        String strOsx7Pl0E;
        String strDUI84;
        boolean zEszJ2B0a;
        int i16;
        boolean z13;
        TextView textView;
        int i17;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        Go.AAnYcst aAnYcst = this.mUiData;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.mViewModel;
        if ((j10 & 7) != 0) {
            long j14 = j10 & 5;
            if (j14 != 0) {
                if (aAnYcst != null) {
                    strOsx7Pl0E = aAnYcst.osx7Pl0E();
                    strELbhX59K = aAnYcst.eLbhX59K();
                    strDUI84 = aAnYcst.dUI84();
                    zEszJ2B0a = aAnYcst.eszJ2B0a();
                } else {
                    strOsx7Pl0E = null;
                    strELbhX59K = null;
                    strDUI84 = null;
                    zEszJ2B0a = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(strOsx7Pl0E);
                boolean zIsEmpty2 = TextUtils.isEmpty(strELbhX59K);
                if (j14 != 0) {
                    j10 |= zIsEmpty ? 5120L : 2560L;
                }
                i10 = zIsEmpty ? 0 : 4;
                i16 = zIsEmpty ? 8 : 0;
                z13 = !zIsEmpty;
                z12 = !zIsEmpty2;
                if ((j10 & 5) != 0) {
                    j10 = !zIsEmpty ? j10 | 65552 : j10 | 32776;
                }
                if ((j10 & 5) != 0) {
                    j10 |= !zIsEmpty2 ? 16448L : 8224L;
                }
                if (zIsEmpty2) {
                    textView = this.tvCheckBalance;
                    i17 = net.one97.paytm.upi.HicDZW.paytm_blue;
                } else {
                    textView = this.tvCheckBalance;
                    i17 = net.one97.paytm.upi.HicDZW.black;
                }
                colorFromResource = androidx.databinding.VI3TfJlk.getColorFromResource(textView, i17);
            } else {
                j11 = 0;
                strOsx7Pl0E = null;
                strELbhX59K = null;
                strDUI84 = null;
                colorFromResource = 0;
                i10 = 0;
                zEszJ2B0a = false;
                i16 = 0;
                z13 = false;
                z12 = false;
            }
            onCheckedChangeListenerRFPiQv6 = mandateConfirmationViewModel != null ? mandateConfirmationViewModel.rFPiQv6(aAnYcst) : null;
            str = strOsx7Pl0E;
            str2 = strDUI84;
            z10 = zEszJ2B0a;
            j12 = 7;
            i11 = i16;
            z11 = z13;
            j13 = 32776;
        } else {
            j11 = 0;
            j12 = 7;
            j13 = 32776;
            onCheckedChangeListenerRFPiQv6 = null;
            str = null;
            str2 = null;
            strELbhX59K = null;
            colorFromResource = 0;
            z10 = false;
            i10 = 0;
            i11 = 0;
            z11 = false;
            z12 = false;
        }
        String strZDWsfFRp = ((j10 & 8192) == j11 || aAnYcst == null) ? null : aAnYcst.zDWsfFRp();
        if ((j10 & j13) != j11) {
            boolean zOZ7qYn = aAnYcst != null ? aAnYcst.oZ7qYn() : false;
            if ((j10 & 8) != j11) {
                j10 |= zOZ7qYn ? 256L : 128L;
            }
            if ((j10 & 32768) != j11) {
                j10 |= zOZ7qYn ? 262144L : 131072L;
            }
            i13 = ((j10 & 8) == j11 || !zOZ7qYn) ? 0 : 8;
            i12 = ((j10 & 32768) == j11 || zOZ7qYn) ? 0 : 8;
        } else {
            i12 = 0;
            i13 = 0;
        }
        long j15 = 5 & j10;
        if (j15 != j11) {
            int i18 = z11 ? 8 : i13;
            if (!z12) {
                strELbhX59K = strZDWsfFRp;
            }
            i15 = z11 ? 8 : i12;
            i14 = i18;
            str3 = strELbhX59K;
        } else {
            str3 = null;
            i14 = 0;
            i15 = 0;
        }
        if (j15 != j11) {
            cozkde5.MY3jR.eszJ2B0a(this.cbBankIcon, z10);
            this.cbBankIcon.setVisibility(i10);
            net.one97.paytm.upi.common.util.N1vNRFSd.eszJ2B0a(this.relativeLayout, aAnYcst);
            cozkde5.XbU7b.osx7Pl0E(this.tvBankName, str2);
            cozkde5.XbU7b.osx7Pl0E(this.tvCheckBalance, str3);
            this.tvCheckBalance.setTextColor(colorFromResource);
            this.tvCheckBalance.setVisibility(i14);
            cozkde5.XbU7b.osx7Pl0E(this.tvError, str);
            this.tvError.setVisibility(i11);
            this.upiProgressBar.setVisibility(i15);
        }
        if ((j10 & j12) != j11) {
            cozkde5.MY3jR.aXYSYCVY(this.cbBankIcon, onCheckedChangeListenerRFPiQv6, null);
        }
        if ((j10 & 4) != j11) {
            this.relativeLayout.setOnClickListener(this.mCallback16);
            this.tvCheckBalance.setOnClickListener(this.mCallback17);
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

    @Override // net.one97.paytm.upi.databinding.ItemUpiMandateProfileAccountBinding
    public void setUiData(Go.AAnYcst aAnYcst) {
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
            setUiData((Go.AAnYcst) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zPJpxWz != i10) {
            return false;
        }
        setViewModel((MandateConfirmationViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.upi.databinding.ItemUpiMandateProfileAccountBinding
    public void setViewModel(MandateConfirmationViewModel mandateConfirmationViewModel) {
        this.mViewModel = mandateConfirmationViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zPJpxWz);
        super.requestRebind();
    }

    private ItemUpiMandateProfileAccountBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (CheckBox) objArr[1], (ShapeableImageView) objArr[6], (ConstraintLayout) objArr[0], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[5], (LottieAnimationView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.cbBankIcon.setTag(null);
        this.relativeLayout.setTag(null);
        this.tvBankName.setTag(null);
        this.tvCheckBalance.setTag(null);
        this.tvError.setTag(null);
        this.upiProgressBar.setTag(null);
        setRootTag(view);
        this.mCallback17 = new Un.MY3jR(this, 2);
        this.mCallback16 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
