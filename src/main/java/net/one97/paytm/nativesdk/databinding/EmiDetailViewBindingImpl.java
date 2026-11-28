package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.BindingAdaptersKt;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EMIDetailsViewViewController;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiDetailViewBindingImpl extends EmiDetailViewBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline1, 13);
        sparseIntArray.put(R.id.guideline2, 14);
        sparseIntArray.put(R.id.imgEmiCross, 15);
        sparseIntArray.put(R.id.tvLabelTotalLoanAmount, 16);
        sparseIntArray.put(R.id.tv_amount_title, 17);
        sparseIntArray.put(R.id.tv_amount, 18);
        sparseIntArray.put(R.id.tv_interest_rate, 19);
        sparseIntArray.put(R.id.tv_emi_amount_title, 20);
        sparseIntArray.put(R.id.tv_change_plan, 21);
    }

    public EmiDetailViewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 22, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewControllerCashBackVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewControllerDiscountVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeViewControllerEffectivePriceVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewControllerEmiDiscountVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeViewControllerEmiGratificationVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewControllerValueBold(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        ObservableBoolean valueBold;
        ObservableInt emiDiscountVisibility;
        ObservableInt discountVisibility;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        EMIDetailsViewViewController eMIDetailsViewViewController = this.mViewController;
        if ((255 & j10) != 0) {
            if ((j10 & 193) == 0) {
                i15 = 0;
            } else {
                ObservableInt emiGratificationVisibility = eMIDetailsViewViewController != null ? eMIDetailsViewViewController.getEmiGratificationVisibility() : null;
                updateRegistration(0, emiGratificationVisibility);
                if (emiGratificationVisibility != null) {
                    i15 = emiGratificationVisibility.get();
                } else {
                    i15 = 0;
                }
            }
            if ((j10 & 194) == 0) {
                i16 = 0;
            } else {
                ObservableInt effectivePriceVisibility = eMIDetailsViewViewController != null ? eMIDetailsViewViewController.getEffectivePriceVisibility() : null;
                updateRegistration(1, effectivePriceVisibility);
                if (effectivePriceVisibility != null) {
                    i16 = effectivePriceVisibility.get();
                } else {
                    i16 = 0;
                }
            }
            if ((j10 & 196) != 0) {
                ObservableInt cashBackVisibility = eMIDetailsViewViewController != null ? eMIDetailsViewViewController.getCashBackVisibility() : null;
                j12 = 224;
                updateRegistration(2, cashBackVisibility);
                i17 = cashBackVisibility != null ? cashBackVisibility.get() : 0;
                if ((j10 & 200) == 0) {
                    i18 = 0;
                } else {
                    if (eMIDetailsViewViewController != null) {
                        discountVisibility = eMIDetailsViewViewController.getDiscountVisibility();
                    } else {
                        discountVisibility = null;
                    }
                    updateRegistration(3, discountVisibility);
                    if (discountVisibility != null) {
                        i18 = discountVisibility.get();
                    } else {
                        i18 = 0;
                    }
                }
                if ((j10 & 208) != 0) {
                    if (eMIDetailsViewViewController != null) {
                        emiDiscountVisibility = eMIDetailsViewViewController.getEmiDiscountVisibility();
                    } else {
                        emiDiscountVisibility = null;
                    }
                    j11 = 208;
                    updateRegistration(4, emiDiscountVisibility);
                    i14 = emiDiscountVisibility != null ? emiDiscountVisibility.get() : 0;
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        i11 = i18;
                        i13 = i17;
                        i12 = i15;
                        z10 = false;
                    } else {
                        if (eMIDetailsViewViewController != null) {
                            valueBold = eMIDetailsViewViewController.getValueBold();
                        } else {
                            valueBold = null;
                        }
                        updateRegistration(5, valueBold);
                        if (valueBold != null) {
                            int i19 = i15;
                            z10 = valueBold.get();
                            i10 = i16;
                            i11 = i18;
                            i13 = i17;
                            i12 = i19;
                        } else {
                            i10 = i16;
                            i11 = i18;
                            i13 = i17;
                            i12 = i15;
                            z10 = false;
                        }
                    }
                } else {
                    j11 = 208;
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    i11 = i18;
                    i13 = i17;
                    i12 = i15;
                    z10 = false;
                } else {
                    if (eMIDetailsViewViewController != null) {
                        valueBold = eMIDetailsViewViewController.getValueBold();
                    } else {
                        valueBold = null;
                    }
                    updateRegistration(5, valueBold);
                    if (valueBold != null) {
                        int i110 = i15;
                        z10 = valueBold.get();
                        i10 = i16;
                        i11 = i18;
                        i13 = i17;
                        i12 = i110;
                    } else {
                        i10 = i16;
                        i11 = i18;
                        i13 = i17;
                        i12 = i15;
                        z10 = false;
                    }
                }
            } else {
                j12 = 224;
            }
            if ((j10 & 200) == 0) {
                i18 = 0;
            } else {
                if (eMIDetailsViewViewController != null) {
                    discountVisibility = eMIDetailsViewViewController.getDiscountVisibility();
                } else {
                    discountVisibility = null;
                }
                updateRegistration(3, discountVisibility);
                if (discountVisibility != null) {
                    i18 = discountVisibility.get();
                } else {
                    i18 = 0;
                }
            }
            if ((j10 & 208) != 0) {
                if (eMIDetailsViewViewController != null) {
                    emiDiscountVisibility = eMIDetailsViewViewController.getEmiDiscountVisibility();
                } else {
                    emiDiscountVisibility = null;
                }
                j11 = 208;
                updateRegistration(4, emiDiscountVisibility);
                if (emiDiscountVisibility != null) {
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    i11 = i18;
                    i13 = i17;
                    i12 = i15;
                    z10 = false;
                } else {
                    if (eMIDetailsViewViewController != null) {
                        valueBold = eMIDetailsViewViewController.getValueBold();
                    } else {
                        valueBold = null;
                    }
                    updateRegistration(5, valueBold);
                    if (valueBold != null) {
                        int i111 = i15;
                        z10 = valueBold.get();
                        i10 = i16;
                        i11 = i18;
                        i13 = i17;
                        i12 = i111;
                    } else {
                        i10 = i16;
                        i11 = i18;
                        i13 = i17;
                        i12 = i15;
                        z10 = false;
                    }
                }
            } else {
                j11 = 208;
            }
            if ((j10 & j12) == 0) {
                i10 = i16;
                i11 = i18;
                i13 = i17;
                i12 = i15;
                z10 = false;
            } else {
                if (eMIDetailsViewViewController != null) {
                    valueBold = eMIDetailsViewViewController.getValueBold();
                } else {
                    valueBold = null;
                }
                updateRegistration(5, valueBold);
                if (valueBold != null) {
                    int i112 = i15;
                    z10 = valueBold.get();
                    i10 = i16;
                    i11 = i18;
                    i13 = i17;
                    i12 = i112;
                } else {
                    i10 = i16;
                    i11 = i18;
                    i13 = i17;
                    i12 = i15;
                    z10 = false;
                }
            }
        } else {
            j11 = 208;
            j12 = 224;
            i10 = 0;
            i11 = 0;
            z10 = false;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if ((j10 & 200) != 0) {
            this.tvAdditionalCashback.setVisibility(i11);
            this.tvAdditionalCashbackTitle.setVisibility(i11);
        }
        if ((j10 & 194) != 0) {
            this.tvEffectivePrice.setVisibility(i10);
            this.tvLabelEffectivePrice.setVisibility(i10);
        }
        if ((j10 & j12) != 0) {
            BindingAdaptersKt.setTextStyle(this.tvEmiAmount, z10);
            BindingAdaptersKt.setTextStyle(this.tvTotalLoanAmount, z10);
        }
        if ((j10 & 193) != 0) {
            this.tvEmiCashback.setVisibility(i12);
            this.tvEmiCashbackTitle.setVisibility(i12);
        }
        if ((j10 & j11) != 0) {
            this.tvEmiDiscount.setVisibility(i14);
            this.tvEmiDiscountTitle.setVisibility(i14);
        }
        if ((j10 & 196) != 0) {
            this.tvStdCashback.setVisibility(i13);
            this.tvStdCashbackLabel.setVisibility(i13);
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
            this.mDirtyFlags = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeViewControllerEmiGratificationVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 1) {
            return onChangeViewControllerEffectivePriceVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 2) {
            return onChangeViewControllerCashBackVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 3) {
            return onChangeViewControllerDiscountVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 4) {
            return onChangeViewControllerEmiDiscountVisibility((ObservableInt) obj, i11);
        }
        if (i10 != 5) {
            return false;
        }
        return onChangeViewControllerValueBold((ObservableBoolean) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.viewController != i10) {
            return false;
        }
        setViewController((EMIDetailsViewViewController) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.EmiDetailViewBinding
    public void setViewController(EMIDetailsViewViewController eMIDetailsViewViewController) {
        this.mViewController = eMIDetailsViewViewController;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.viewController);
        super.requestRebind();
    }

    private EmiDetailViewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 6, (ConstraintLayout) objArr[0], (Guideline) objArr[13], (Guideline) objArr[14], (ImageView) objArr[15], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[18], (TextView) objArr[17], (TextView) objArr[21], (TextView) objArr[10], (TextView) objArr[2], (TextView) objArr[20], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[19], (TextView) objArr[9], (TextView) objArr[16], (TextView) objArr[12], (TextView) objArr[11], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.emiDetailContainer.setTag(null);
        this.tvAdditionalCashback.setTag(null);
        this.tvAdditionalCashbackTitle.setTag(null);
        this.tvEffectivePrice.setTag(null);
        this.tvEmiAmount.setTag(null);
        this.tvEmiCashback.setTag(null);
        this.tvEmiCashbackTitle.setTag(null);
        this.tvEmiDiscount.setTag(null);
        this.tvEmiDiscountTitle.setTag(null);
        this.tvLabelEffectivePrice.setTag(null);
        this.tvStdCashback.setTag(null);
        this.tvStdCashbackLabel.setTag(null);
        this.tvTotalLoanAmount.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
