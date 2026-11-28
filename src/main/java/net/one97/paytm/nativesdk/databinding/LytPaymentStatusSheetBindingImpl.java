package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.JQAVH;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.transcation.viewmodel.TranscationStatusViewmodel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LytPaymentStatusSheetBindingImpl extends LytPaymentStatusSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.icon_transcation_status, 4);
        sparseIntArray.put(R.id.dot_progress_bar, 5);
        sparseIntArray.put(R.id.lyt_bottom_lines, 6);
    }

    public LytPaymentStatusSheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeTranscationViewModel(TranscationStatusViewmodel transcationStatusViewmodel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeTranscationViewModelDecimalAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeTranscationViewModelRsAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeTranscationViewModelTranscationStatus(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        TranscationStatusViewmodel transcationStatusViewmodel = this.mTranscationViewModel;
        String str3 = null;
        if ((31 & j10) != 0) {
            if ((j10 & 19) == 0) {
                str = null;
            } else {
                JQAVH jqavh = transcationStatusViewmodel != null ? transcationStatusViewmodel.decimalAmount : null;
                updateRegistration(0, jqavh);
                if (jqavh != null) {
                    str = (String) jqavh.get();
                } else {
                    str = null;
                }
            }
            if ((j10 & 22) == 0) {
                str2 = null;
            } else {
                JQAVH jqavh2 = transcationStatusViewmodel != null ? transcationStatusViewmodel.transcationStatus : null;
                updateRegistration(2, jqavh2);
                if (jqavh2 != null) {
                    str2 = (String) jqavh2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j10 & 26) != 0) {
                JQAVH jqavh3 = transcationStatusViewmodel != null ? transcationStatusViewmodel.rsAmount : null;
                updateRegistration(3, jqavh3);
                if (jqavh3 != null) {
                    str3 = (String) jqavh3.get();
                }
            }
        } else {
            str = null;
            str2 = null;
        }
        if ((26 & j10) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtAmount, str3);
        }
        if ((j10 & 19) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtDecimalAmt, str);
        }
        if ((j10 & 22) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtTranscationStatus, str2);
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
        if (i10 == 0) {
            return onChangeTranscationViewModelDecimalAmount((JQAVH) obj, i11);
        }
        if (i10 == 1) {
            return onChangeTranscationViewModel((TranscationStatusViewmodel) obj, i11);
        }
        if (i10 == 2) {
            return onChangeTranscationViewModelTranscationStatus((JQAVH) obj, i11);
        }
        if (i10 != 3) {
            return false;
        }
        return onChangeTranscationViewModelRsAmount((JQAVH) obj, i11);
    }

    @Override // net.one97.paytm.nativesdk.databinding.LytPaymentStatusSheetBinding
    public void setTranscationViewModel(TranscationStatusViewmodel transcationStatusViewmodel) {
        updateRegistration(1, transcationStatusViewmodel);
        this.mTranscationViewModel = transcationStatusViewmodel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.transcationViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.transcationViewModel != i10) {
            return false;
        }
        setTranscationViewModel((TranscationStatusViewmodel) obj);
        return true;
    }

    private LytPaymentStatusSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 4, (LottieAnimationView) objArr[5], (ImageView) objArr[4], (LinearLayout) objArr[6], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.txtAmount.setTag(null);
        this.txtDecimalAmt.setTag(null);
        this.txtTranscationStatus.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
