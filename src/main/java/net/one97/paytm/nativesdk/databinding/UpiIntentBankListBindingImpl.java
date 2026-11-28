package net.one97.paytm.nativesdk.databinding;

import Z1.RXa.UMYqOM;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView;
import net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew;
import net.one97.paytm.nativesdk.upiaddnpay.AddnPayConsentView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiIntentBankListBindingImpl extends UpiIntentBankListBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    public UpiIntentBankListBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
    }

    private boolean onChangePayButtonForPayUsingApp(ButtonPayContainerBinding buttonPayContainerBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeUpiCollectModel(UpiCollectViewModelNew upiCollectViewModelNew, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeUpiCollectModelDisableMessage(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeUpiCollectModelDisableMessageIntentVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeUpiCollectModelErrorMessageIntentVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeUpiCollectModelIntentUserErrorMessage(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        String str;
        String str2;
        String str3;
        int i11;
        JQAVH jqavh;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        UpiCollectViewModelNew upiCollectViewModelNew = this.mUpiCollectModel;
        int i12 = 0;
        String str4 = null;
        if ((175 & j10) != 0) {
            if ((j10 & 131) != 0) {
                JQAVH jqavh2 = upiCollectViewModelNew != null ? upiCollectViewModelNew.intentUserErrorMessage : null;
                j11 = 0;
                updateRegistration(1, jqavh2);
                if (jqavh2 != null) {
                    str3 = (String) jqavh2.get();
                }
                if ((j10 & 133) == j11) {
                    i11 = 0;
                } else {
                    if (upiCollectViewModelNew != null) {
                        observableInt2 = upiCollectViewModelNew.disableMessageIntentVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    updateRegistration(2, observableInt2);
                    if (observableInt2 != null) {
                        i11 = observableInt2.get();
                    } else {
                        i11 = 0;
                    }
                }
                if ((j10 & 137) != j11) {
                    if (upiCollectViewModelNew != null) {
                        observableInt = upiCollectViewModelNew.errorMessageIntentVisibility;
                    } else {
                        observableInt = null;
                    }
                    j12 = 161;
                    updateRegistration(3, observableInt);
                    if (observableInt != null) {
                        i12 = observableInt.get();
                    }
                } else {
                    j12 = 161;
                }
                if ((j10 & j12) != j11) {
                    if (upiCollectViewModelNew != null) {
                        jqavh = upiCollectViewModelNew.disableMessage;
                    } else {
                        jqavh = null;
                    }
                    updateRegistration(5, jqavh);
                    if (jqavh != null) {
                        str4 = (String) jqavh.get();
                    }
                }
                i10 = i12;
                i12 = i11;
                str2 = str3;
                str = str4;
            } else {
                j11 = 0;
            }
            str3 = null;
            if ((j10 & 133) == j11) {
                i11 = 0;
            } else {
                if (upiCollectViewModelNew != null) {
                    observableInt2 = upiCollectViewModelNew.disableMessageIntentVisibility;
                } else {
                    observableInt2 = null;
                }
                updateRegistration(2, observableInt2);
                if (observableInt2 != null) {
                    i11 = observableInt2.get();
                } else {
                    i11 = 0;
                }
            }
            if ((j10 & 137) != j11) {
                if (upiCollectViewModelNew != null) {
                    observableInt = upiCollectViewModelNew.errorMessageIntentVisibility;
                } else {
                    observableInt = null;
                }
                j12 = 161;
                updateRegistration(3, observableInt);
                if (observableInt != null) {
                    i12 = observableInt.get();
                }
            } else {
                j12 = 161;
            }
            if ((j10 & j12) != j11) {
                if (upiCollectViewModelNew != null) {
                    jqavh = upiCollectViewModelNew.disableMessage;
                } else {
                    jqavh = null;
                }
                updateRegistration(5, jqavh);
                if (jqavh != null) {
                    str4 = (String) jqavh.get();
                }
            }
            i10 = i12;
            i12 = i11;
            str2 = str3;
            str = str4;
        } else {
            j11 = 0;
            j12 = 161;
            i10 = 0;
            str = null;
            str2 = null;
        }
        if ((j10 & j12) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.tvDisableErrorMessageIntent, str);
        }
        if ((j10 & 133) != j11) {
            this.tvDisableErrorMessageIntent.setVisibility(i12);
        }
        if ((j10 & 131) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.tvUserErrorMessageIntent, str2);
        }
        if ((j10 & 137) != j11) {
            this.tvUserErrorMessageIntent.setVisibility(i10);
        }
        VI3TfJlk.executeBindingsOn(this.payButtonForPayUsingApp);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.payButtonForPayUsingApp.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 128L;
        }
        this.payButtonForPayUsingApp.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeUpiCollectModel((UpiCollectViewModelNew) obj, i11);
        }
        if (i10 == 1) {
            return onChangeUpiCollectModelIntentUserErrorMessage((JQAVH) obj, i11);
        }
        if (i10 == 2) {
            return onChangeUpiCollectModelDisableMessageIntentVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 3) {
            return onChangeUpiCollectModelErrorMessageIntentVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 4) {
            return onChangePayButtonForPayUsingApp((ButtonPayContainerBinding) obj, i11);
        }
        if (i10 != 5) {
            return false;
        }
        return onChangeUpiCollectModelDisableMessage((JQAVH) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.payButtonForPayUsingApp.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.paytm.nativesdk.databinding.UpiIntentBankListBinding
    public void setUpiCollectModel(UpiCollectViewModelNew upiCollectViewModelNew) {
        updateRegistration(0, upiCollectViewModelNew);
        this.mUpiCollectModel = upiCollectViewModelNew;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.upiCollectModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.upiCollectModel == i10) {
            setUpiCollectModel((UpiCollectViewModelNew) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((View) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.UpiIntentBankListBinding
    public void setView(View view) {
        this.mView = view;
    }

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(11);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{UMYqOM.wmMbKZyIbmRf}, new int[]{3}, new int[]{R.layout.button_pay_container});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_select_upi_app, 4);
        sparseIntArray.put(R.id.iv_cross, 5);
        sparseIntArray.put(R.id.upiAppsHiddenElementsLayout, 6);
        sparseIntArray.put(R.id.rv_upiApps, 7);
        sparseIntArray.put(R.id.upiAddNPayConsentBoxUpiCollect, 8);
        sparseIntArray.put(R.id.llChangesAndOfferDetailUpiApp, 9);
        sparseIntArray.put(R.id.cfAndOfferDetailUpiApp, 10);
    }

    private UpiIntentBankListBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 6, (FeesAndDiscountBottomView) objArr[10], (ImageView) objArr[5], (ChargesAndOfferDetailView) objArr[9], (ButtonPayContainerBinding) objArr[3], (RecyclerView) objArr[7], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[1], (AddnPayConsentView) objArr[8], (LinearLayout) objArr[6]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.payButtonForPayUsingApp);
        this.tvDisableErrorMessageIntent.setTag(null);
        this.tvUserErrorMessageIntent.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
