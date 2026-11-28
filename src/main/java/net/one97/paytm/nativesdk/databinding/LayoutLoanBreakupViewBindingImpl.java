package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.BindingAdaptersKt;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutLoanBreakupViewBindingImpl extends LayoutLoanBreakupViewBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.loanDetailsContainer, 27);
        sparseIntArray.put(R.id.tvLoanAmountLabelNew, 28);
        sparseIntArray.put(R.id.tvLoanAmountValueNew, 29);
        sparseIntArray.put(R.id.tvEmiPlanLabelNew, 30);
        sparseIntArray.put(R.id.tvEmiPlanNew, 31);
        sparseIntArray.put(R.id.gl1, 32);
        sparseIntArray.put(R.id.gl2, 33);
        sparseIntArray.put(R.id.loanBreakUpContainer, 34);
        sparseIntArray.put(R.id.loanBreakupCollapsibleView, 35);
        sparseIntArray.put(R.id.separator2, 36);
        sparseIntArray.put(R.id.voucherOffersContainer, 37);
        sparseIntArray.put(R.id.tvConvFeeNoteReviewScreen, 38);
        sparseIntArray.put(R.id.rlFeeNote, 39);
        sparseIntArray.put(R.id.tvFeeNote, 40);
        sparseIntArray.put(R.id.imvFeeInfo, 41);
        sparseIntArray.put(R.id.tvFeeAmount, 42);
        sparseIntArray.put(R.id.tvFeeNoteDescription, 43);
    }

    public LayoutLoanBreakupViewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 44, sIncludes, sViewsWithIds));
    }

    private boolean onChangeVisibilityControllerBankOfferCashbackController(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerBankOfferDiscountController(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerCollapsibleTextViewDrawable(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerConvenienceFeeVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerEffectivePriceVisibilityController(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerEmiCashbackVisibilityController(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerEmiDiscountVisibilityController(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerInterestChargedVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerOfferDisclaimerVisibilityController(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerPlatformFeeVisibilityController(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerPriceVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeVisibilityControllerTotalPayableAmountVisibilityController(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0134  */
    /* JADX WARN: Code duplicated, block: B:103:0x013c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0141  */
    /* JADX WARN: Code duplicated, block: B:107:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0151  */
    /* JADX WARN: Code duplicated, block: B:113:0x015a  */
    /* JADX WARN: Code duplicated, block: B:114:0x015f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x016a  */
    /* JADX WARN: Code duplicated, block: B:120:0x016f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0177  */
    /* JADX WARN: Code duplicated, block: B:124:0x0184  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:84:0x0106  */
    /* JADX WARN: Code duplicated, block: B:87:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x010f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0116  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0124  */
    /* JADX WARN: Code duplicated, block: B:98:0x012d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x012f  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        ObservableInt collapsibleTextViewDrawable;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        ObservableInt emiCashbackVisibilityController;
        ObservableInt platformFeeVisibilityController;
        ObservableInt totalPayableAmountVisibilityController;
        ObservableInt effectivePriceVisibilityController;
        ObservableInt emiDiscountVisibilityController;
        ObservableInt convenienceFeeVisibility;
        ObservableInt bankOfferCashbackController;
        ObservableInt interestChargedVisibility;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        LoanBreakupView.VisibilityController visibilityController = this.mVisibilityController;
        if ((16383 & j10) != 0) {
            if ((j10 & 12289) == 0) {
                i21 = 0;
            } else {
                ObservableInt offerDisclaimerVisibilityController = visibilityController != null ? visibilityController.getOfferDisclaimerVisibilityController() : null;
                updateRegistration(0, offerDisclaimerVisibilityController);
                if (offerDisclaimerVisibilityController != null) {
                    i21 = offerDisclaimerVisibilityController.get();
                } else {
                    i21 = 0;
                }
            }
            if ((j10 & 12290) == 0) {
                i22 = 0;
            } else {
                ObservableInt bankOfferDiscountController = visibilityController != null ? visibilityController.getBankOfferDiscountController() : null;
                updateRegistration(1, bankOfferDiscountController);
                if (bankOfferDiscountController != null) {
                    i22 = bankOfferDiscountController.get();
                } else {
                    i22 = 0;
                }
            }
            if ((j10 & 12292) != 0) {
                ObservableInt priceVisibility = visibilityController != null ? visibilityController.getPriceVisibility() : null;
                j13 = 14336;
                updateRegistration(2, priceVisibility);
                i23 = priceVisibility != null ? priceVisibility.get() : 0;
                if ((j10 & 12296) == 0) {
                    i14 = 0;
                } else {
                    if (visibilityController != null) {
                        interestChargedVisibility = visibilityController.getInterestChargedVisibility();
                    } else {
                        interestChargedVisibility = null;
                    }
                    updateRegistration(3, interestChargedVisibility);
                    if (interestChargedVisibility != null) {
                        i14 = interestChargedVisibility.get();
                    } else {
                        i14 = 0;
                    }
                }
                if ((j10 & 12304) != 0) {
                    if (visibilityController != null) {
                        bankOfferCashbackController = visibilityController.getBankOfferCashbackController();
                    } else {
                        bankOfferCashbackController = null;
                    }
                    j14 = 13312;
                    updateRegistration(4, bankOfferCashbackController);
                    i15 = bankOfferCashbackController != null ? bankOfferCashbackController.get() : 0;
                    if ((j10 & 12320) == 0) {
                        i24 = 0;
                    } else {
                        if (visibilityController != null) {
                            convenienceFeeVisibility = visibilityController.getConvenienceFeeVisibility();
                        } else {
                            convenienceFeeVisibility = null;
                        }
                        updateRegistration(5, convenienceFeeVisibility);
                        if (convenienceFeeVisibility != null) {
                            i24 = convenienceFeeVisibility.get();
                        } else {
                            i24 = 0;
                        }
                    }
                    if ((j10 & 12352) != 0) {
                        if (visibilityController != null) {
                            collapsibleTextViewDrawable = visibilityController.getCollapsibleTextViewDrawable();
                        } else {
                            collapsibleTextViewDrawable = null;
                        }
                        j15 = 12800;
                        updateRegistration(6, collapsibleTextViewDrawable);
                        if (collapsibleTextViewDrawable != null) {
                            collapsibleTextViewDrawable.get();
                        }
                    } else {
                        j15 = 12800;
                        collapsibleTextViewDrawable = null;
                    }
                    if ((j10 & 12416) == 0) {
                        i17 = 0;
                    } else {
                        if (visibilityController != null) {
                            emiDiscountVisibilityController = visibilityController.getEmiDiscountVisibilityController();
                        } else {
                            emiDiscountVisibilityController = null;
                        }
                        updateRegistration(7, emiDiscountVisibilityController);
                        if (emiDiscountVisibilityController != null) {
                            i17 = emiDiscountVisibilityController.get();
                        } else {
                            i17 = 0;
                        }
                    }
                    if ((j10 & 12544) != 0) {
                        if (visibilityController != null) {
                            effectivePriceVisibilityController = visibilityController.getEffectivePriceVisibilityController();
                        } else {
                            effectivePriceVisibilityController = null;
                        }
                        j11 = 12544;
                        updateRegistration(8, effectivePriceVisibilityController);
                        i18 = effectivePriceVisibilityController != null ? effectivePriceVisibilityController.get() : 0;
                        if ((j10 & j15) == 0) {
                            i19 = 0;
                        } else {
                            if (visibilityController != null) {
                                totalPayableAmountVisibilityController = visibilityController.getTotalPayableAmountVisibilityController();
                            } else {
                                totalPayableAmountVisibilityController = null;
                            }
                            updateRegistration(9, totalPayableAmountVisibilityController);
                            if (totalPayableAmountVisibilityController != null) {
                                i19 = totalPayableAmountVisibilityController.get();
                            } else {
                                i19 = 0;
                            }
                        }
                        if ((j10 & j14) != 0) {
                            if (visibilityController != null) {
                                platformFeeVisibilityController = visibilityController.getPlatformFeeVisibilityController();
                            } else {
                                platformFeeVisibilityController = null;
                            }
                            j12 = 12416;
                            updateRegistration(10, platformFeeVisibilityController);
                            i20 = platformFeeVisibilityController != null ? platformFeeVisibilityController.get() : 0;
                            if ((j10 & j13) == 0) {
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i23;
                                i12 = 0;
                            } else {
                                if (visibilityController != null) {
                                    emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                                } else {
                                    emiCashbackVisibilityController = null;
                                }
                                updateRegistration(11, emiCashbackVisibilityController);
                                if (emiCashbackVisibilityController != null) {
                                    int i25 = i23;
                                    i12 = emiCashbackVisibilityController.get();
                                    i10 = i22;
                                    i11 = i24;
                                    i16 = i21;
                                    i13 = i25;
                                } else {
                                    i10 = i22;
                                    i11 = i24;
                                    i16 = i21;
                                    i13 = i23;
                                    i12 = 0;
                                }
                            }
                        } else {
                            j12 = 12416;
                        }
                        if ((j10 & j13) == 0) {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        } else {
                            if (visibilityController != null) {
                                emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                            } else {
                                emiCashbackVisibilityController = null;
                            }
                            updateRegistration(11, emiCashbackVisibilityController);
                            if (emiCashbackVisibilityController != null) {
                                int i26 = i23;
                                i12 = emiCashbackVisibilityController.get();
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i26;
                            } else {
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i23;
                                i12 = 0;
                            }
                        }
                    } else {
                        j11 = 12544;
                    }
                    if ((j10 & j15) == 0) {
                        i19 = 0;
                    } else {
                        if (visibilityController != null) {
                            totalPayableAmountVisibilityController = visibilityController.getTotalPayableAmountVisibilityController();
                        } else {
                            totalPayableAmountVisibilityController = null;
                        }
                        updateRegistration(9, totalPayableAmountVisibilityController);
                        if (totalPayableAmountVisibilityController != null) {
                            i19 = totalPayableAmountVisibilityController.get();
                        } else {
                            i19 = 0;
                        }
                    }
                    if ((j10 & j14) != 0) {
                        if (visibilityController != null) {
                            platformFeeVisibilityController = visibilityController.getPlatformFeeVisibilityController();
                        } else {
                            platformFeeVisibilityController = null;
                        }
                        j12 = 12416;
                        updateRegistration(10, platformFeeVisibilityController);
                        if (platformFeeVisibilityController != null) {
                        }
                        if ((j10 & j13) == 0) {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        } else {
                            if (visibilityController != null) {
                                emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                            } else {
                                emiCashbackVisibilityController = null;
                            }
                            updateRegistration(11, emiCashbackVisibilityController);
                            if (emiCashbackVisibilityController != null) {
                                int i27 = i23;
                                i12 = emiCashbackVisibilityController.get();
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i27;
                            } else {
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i23;
                                i12 = 0;
                            }
                        }
                    } else {
                        j12 = 12416;
                    }
                    if ((j10 & j13) == 0) {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    } else {
                        if (visibilityController != null) {
                            emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                        } else {
                            emiCashbackVisibilityController = null;
                        }
                        updateRegistration(11, emiCashbackVisibilityController);
                        if (emiCashbackVisibilityController != null) {
                            int i28 = i23;
                            i12 = emiCashbackVisibilityController.get();
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i28;
                        } else {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        }
                    }
                } else {
                    j14 = 13312;
                }
                if ((j10 & 12320) == 0) {
                    i24 = 0;
                } else {
                    if (visibilityController != null) {
                        convenienceFeeVisibility = visibilityController.getConvenienceFeeVisibility();
                    } else {
                        convenienceFeeVisibility = null;
                    }
                    updateRegistration(5, convenienceFeeVisibility);
                    if (convenienceFeeVisibility != null) {
                        i24 = convenienceFeeVisibility.get();
                    } else {
                        i24 = 0;
                    }
                }
                if ((j10 & 12352) != 0) {
                    if (visibilityController != null) {
                        collapsibleTextViewDrawable = visibilityController.getCollapsibleTextViewDrawable();
                    } else {
                        collapsibleTextViewDrawable = null;
                    }
                    j15 = 12800;
                    updateRegistration(6, collapsibleTextViewDrawable);
                    if (collapsibleTextViewDrawable != null) {
                        collapsibleTextViewDrawable.get();
                    }
                } else {
                    j15 = 12800;
                    collapsibleTextViewDrawable = null;
                }
                if ((j10 & 12416) == 0) {
                    i17 = 0;
                } else {
                    if (visibilityController != null) {
                        emiDiscountVisibilityController = visibilityController.getEmiDiscountVisibilityController();
                    } else {
                        emiDiscountVisibilityController = null;
                    }
                    updateRegistration(7, emiDiscountVisibilityController);
                    if (emiDiscountVisibilityController != null) {
                        i17 = emiDiscountVisibilityController.get();
                    } else {
                        i17 = 0;
                    }
                }
                if ((j10 & 12544) != 0) {
                    if (visibilityController != null) {
                        effectivePriceVisibilityController = visibilityController.getEffectivePriceVisibilityController();
                    } else {
                        effectivePriceVisibilityController = null;
                    }
                    j11 = 12544;
                    updateRegistration(8, effectivePriceVisibilityController);
                    if (effectivePriceVisibilityController != null) {
                    }
                    if ((j10 & j15) == 0) {
                        i19 = 0;
                    } else {
                        if (visibilityController != null) {
                            totalPayableAmountVisibilityController = visibilityController.getTotalPayableAmountVisibilityController();
                        } else {
                            totalPayableAmountVisibilityController = null;
                        }
                        updateRegistration(9, totalPayableAmountVisibilityController);
                        if (totalPayableAmountVisibilityController != null) {
                            i19 = totalPayableAmountVisibilityController.get();
                        } else {
                            i19 = 0;
                        }
                    }
                    if ((j10 & j14) != 0) {
                        if (visibilityController != null) {
                            platformFeeVisibilityController = visibilityController.getPlatformFeeVisibilityController();
                        } else {
                            platformFeeVisibilityController = null;
                        }
                        j12 = 12416;
                        updateRegistration(10, platformFeeVisibilityController);
                        if (platformFeeVisibilityController != null) {
                        }
                        if ((j10 & j13) == 0) {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        } else {
                            if (visibilityController != null) {
                                emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                            } else {
                                emiCashbackVisibilityController = null;
                            }
                            updateRegistration(11, emiCashbackVisibilityController);
                            if (emiCashbackVisibilityController != null) {
                                int i29 = i23;
                                i12 = emiCashbackVisibilityController.get();
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i29;
                            } else {
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i23;
                                i12 = 0;
                            }
                        }
                    } else {
                        j12 = 12416;
                    }
                    if ((j10 & j13) == 0) {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    } else {
                        if (visibilityController != null) {
                            emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                        } else {
                            emiCashbackVisibilityController = null;
                        }
                        updateRegistration(11, emiCashbackVisibilityController);
                        if (emiCashbackVisibilityController != null) {
                            int i210 = i23;
                            i12 = emiCashbackVisibilityController.get();
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i210;
                        } else {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        }
                    }
                } else {
                    j11 = 12544;
                }
                if ((j10 & j15) == 0) {
                    i19 = 0;
                } else {
                    if (visibilityController != null) {
                        totalPayableAmountVisibilityController = visibilityController.getTotalPayableAmountVisibilityController();
                    } else {
                        totalPayableAmountVisibilityController = null;
                    }
                    updateRegistration(9, totalPayableAmountVisibilityController);
                    if (totalPayableAmountVisibilityController != null) {
                        i19 = totalPayableAmountVisibilityController.get();
                    } else {
                        i19 = 0;
                    }
                }
                if ((j10 & j14) != 0) {
                    if (visibilityController != null) {
                        platformFeeVisibilityController = visibilityController.getPlatformFeeVisibilityController();
                    } else {
                        platformFeeVisibilityController = null;
                    }
                    j12 = 12416;
                    updateRegistration(10, platformFeeVisibilityController);
                    if (platformFeeVisibilityController != null) {
                    }
                    if ((j10 & j13) == 0) {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    } else {
                        if (visibilityController != null) {
                            emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                        } else {
                            emiCashbackVisibilityController = null;
                        }
                        updateRegistration(11, emiCashbackVisibilityController);
                        if (emiCashbackVisibilityController != null) {
                            int i211 = i23;
                            i12 = emiCashbackVisibilityController.get();
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i211;
                        } else {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        }
                    }
                } else {
                    j12 = 12416;
                }
                if ((j10 & j13) == 0) {
                    i10 = i22;
                    i11 = i24;
                    i16 = i21;
                    i13 = i23;
                    i12 = 0;
                } else {
                    if (visibilityController != null) {
                        emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                    } else {
                        emiCashbackVisibilityController = null;
                    }
                    updateRegistration(11, emiCashbackVisibilityController);
                    if (emiCashbackVisibilityController != null) {
                        int i212 = i23;
                        i12 = emiCashbackVisibilityController.get();
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i212;
                    } else {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    }
                }
            } else {
                j13 = 14336;
            }
            if ((j10 & 12296) == 0) {
                i14 = 0;
            } else {
                if (visibilityController != null) {
                    interestChargedVisibility = visibilityController.getInterestChargedVisibility();
                } else {
                    interestChargedVisibility = null;
                }
                updateRegistration(3, interestChargedVisibility);
                if (interestChargedVisibility != null) {
                    i14 = interestChargedVisibility.get();
                } else {
                    i14 = 0;
                }
            }
            if ((j10 & 12304) != 0) {
                if (visibilityController != null) {
                    bankOfferCashbackController = visibilityController.getBankOfferCashbackController();
                } else {
                    bankOfferCashbackController = null;
                }
                j14 = 13312;
                updateRegistration(4, bankOfferCashbackController);
                if (bankOfferCashbackController != null) {
                }
                if ((j10 & 12320) == 0) {
                    i24 = 0;
                } else {
                    if (visibilityController != null) {
                        convenienceFeeVisibility = visibilityController.getConvenienceFeeVisibility();
                    } else {
                        convenienceFeeVisibility = null;
                    }
                    updateRegistration(5, convenienceFeeVisibility);
                    if (convenienceFeeVisibility != null) {
                        i24 = convenienceFeeVisibility.get();
                    } else {
                        i24 = 0;
                    }
                }
                if ((j10 & 12352) != 0) {
                    if (visibilityController != null) {
                        collapsibleTextViewDrawable = visibilityController.getCollapsibleTextViewDrawable();
                    } else {
                        collapsibleTextViewDrawable = null;
                    }
                    j15 = 12800;
                    updateRegistration(6, collapsibleTextViewDrawable);
                    if (collapsibleTextViewDrawable != null) {
                        collapsibleTextViewDrawable.get();
                    }
                } else {
                    j15 = 12800;
                    collapsibleTextViewDrawable = null;
                }
                if ((j10 & 12416) == 0) {
                    i17 = 0;
                } else {
                    if (visibilityController != null) {
                        emiDiscountVisibilityController = visibilityController.getEmiDiscountVisibilityController();
                    } else {
                        emiDiscountVisibilityController = null;
                    }
                    updateRegistration(7, emiDiscountVisibilityController);
                    if (emiDiscountVisibilityController != null) {
                        i17 = emiDiscountVisibilityController.get();
                    } else {
                        i17 = 0;
                    }
                }
                if ((j10 & 12544) != 0) {
                    if (visibilityController != null) {
                        effectivePriceVisibilityController = visibilityController.getEffectivePriceVisibilityController();
                    } else {
                        effectivePriceVisibilityController = null;
                    }
                    j11 = 12544;
                    updateRegistration(8, effectivePriceVisibilityController);
                    if (effectivePriceVisibilityController != null) {
                    }
                    if ((j10 & j15) == 0) {
                        i19 = 0;
                    } else {
                        if (visibilityController != null) {
                            totalPayableAmountVisibilityController = visibilityController.getTotalPayableAmountVisibilityController();
                        } else {
                            totalPayableAmountVisibilityController = null;
                        }
                        updateRegistration(9, totalPayableAmountVisibilityController);
                        if (totalPayableAmountVisibilityController != null) {
                            i19 = totalPayableAmountVisibilityController.get();
                        } else {
                            i19 = 0;
                        }
                    }
                    if ((j10 & j14) != 0) {
                        if (visibilityController != null) {
                            platformFeeVisibilityController = visibilityController.getPlatformFeeVisibilityController();
                        } else {
                            platformFeeVisibilityController = null;
                        }
                        j12 = 12416;
                        updateRegistration(10, platformFeeVisibilityController);
                        if (platformFeeVisibilityController != null) {
                        }
                        if ((j10 & j13) == 0) {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        } else {
                            if (visibilityController != null) {
                                emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                            } else {
                                emiCashbackVisibilityController = null;
                            }
                            updateRegistration(11, emiCashbackVisibilityController);
                            if (emiCashbackVisibilityController != null) {
                                int i213 = i23;
                                i12 = emiCashbackVisibilityController.get();
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i213;
                            } else {
                                i10 = i22;
                                i11 = i24;
                                i16 = i21;
                                i13 = i23;
                                i12 = 0;
                            }
                        }
                    } else {
                        j12 = 12416;
                    }
                    if ((j10 & j13) == 0) {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    } else {
                        if (visibilityController != null) {
                            emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                        } else {
                            emiCashbackVisibilityController = null;
                        }
                        updateRegistration(11, emiCashbackVisibilityController);
                        if (emiCashbackVisibilityController != null) {
                            int i214 = i23;
                            i12 = emiCashbackVisibilityController.get();
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i214;
                        } else {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        }
                    }
                } else {
                    j11 = 12544;
                }
                if ((j10 & j15) == 0) {
                    i19 = 0;
                } else {
                    if (visibilityController != null) {
                        totalPayableAmountVisibilityController = visibilityController.getTotalPayableAmountVisibilityController();
                    } else {
                        totalPayableAmountVisibilityController = null;
                    }
                    updateRegistration(9, totalPayableAmountVisibilityController);
                    if (totalPayableAmountVisibilityController != null) {
                        i19 = totalPayableAmountVisibilityController.get();
                    } else {
                        i19 = 0;
                    }
                }
                if ((j10 & j14) != 0) {
                    if (visibilityController != null) {
                        platformFeeVisibilityController = visibilityController.getPlatformFeeVisibilityController();
                    } else {
                        platformFeeVisibilityController = null;
                    }
                    j12 = 12416;
                    updateRegistration(10, platformFeeVisibilityController);
                    if (platformFeeVisibilityController != null) {
                    }
                    if ((j10 & j13) == 0) {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    } else {
                        if (visibilityController != null) {
                            emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                        } else {
                            emiCashbackVisibilityController = null;
                        }
                        updateRegistration(11, emiCashbackVisibilityController);
                        if (emiCashbackVisibilityController != null) {
                            int i215 = i23;
                            i12 = emiCashbackVisibilityController.get();
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i215;
                        } else {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        }
                    }
                } else {
                    j12 = 12416;
                }
                if ((j10 & j13) == 0) {
                    i10 = i22;
                    i11 = i24;
                    i16 = i21;
                    i13 = i23;
                    i12 = 0;
                } else {
                    if (visibilityController != null) {
                        emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                    } else {
                        emiCashbackVisibilityController = null;
                    }
                    updateRegistration(11, emiCashbackVisibilityController);
                    if (emiCashbackVisibilityController != null) {
                        int i216 = i23;
                        i12 = emiCashbackVisibilityController.get();
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i216;
                    } else {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    }
                }
            } else {
                j14 = 13312;
            }
            if ((j10 & 12320) == 0) {
                i24 = 0;
            } else {
                if (visibilityController != null) {
                    convenienceFeeVisibility = visibilityController.getConvenienceFeeVisibility();
                } else {
                    convenienceFeeVisibility = null;
                }
                updateRegistration(5, convenienceFeeVisibility);
                if (convenienceFeeVisibility != null) {
                    i24 = convenienceFeeVisibility.get();
                } else {
                    i24 = 0;
                }
            }
            if ((j10 & 12352) != 0) {
                if (visibilityController != null) {
                    collapsibleTextViewDrawable = visibilityController.getCollapsibleTextViewDrawable();
                } else {
                    collapsibleTextViewDrawable = null;
                }
                j15 = 12800;
                updateRegistration(6, collapsibleTextViewDrawable);
                if (collapsibleTextViewDrawable != null) {
                    collapsibleTextViewDrawable.get();
                }
            } else {
                j15 = 12800;
                collapsibleTextViewDrawable = null;
            }
            if ((j10 & 12416) == 0) {
                i17 = 0;
            } else {
                if (visibilityController != null) {
                    emiDiscountVisibilityController = visibilityController.getEmiDiscountVisibilityController();
                } else {
                    emiDiscountVisibilityController = null;
                }
                updateRegistration(7, emiDiscountVisibilityController);
                if (emiDiscountVisibilityController != null) {
                    i17 = emiDiscountVisibilityController.get();
                } else {
                    i17 = 0;
                }
            }
            if ((j10 & 12544) != 0) {
                if (visibilityController != null) {
                    effectivePriceVisibilityController = visibilityController.getEffectivePriceVisibilityController();
                } else {
                    effectivePriceVisibilityController = null;
                }
                j11 = 12544;
                updateRegistration(8, effectivePriceVisibilityController);
                if (effectivePriceVisibilityController != null) {
                }
                if ((j10 & j15) == 0) {
                    i19 = 0;
                } else {
                    if (visibilityController != null) {
                        totalPayableAmountVisibilityController = visibilityController.getTotalPayableAmountVisibilityController();
                    } else {
                        totalPayableAmountVisibilityController = null;
                    }
                    updateRegistration(9, totalPayableAmountVisibilityController);
                    if (totalPayableAmountVisibilityController != null) {
                        i19 = totalPayableAmountVisibilityController.get();
                    } else {
                        i19 = 0;
                    }
                }
                if ((j10 & j14) != 0) {
                    if (visibilityController != null) {
                        platformFeeVisibilityController = visibilityController.getPlatformFeeVisibilityController();
                    } else {
                        platformFeeVisibilityController = null;
                    }
                    j12 = 12416;
                    updateRegistration(10, platformFeeVisibilityController);
                    if (platformFeeVisibilityController != null) {
                    }
                    if ((j10 & j13) == 0) {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    } else {
                        if (visibilityController != null) {
                            emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                        } else {
                            emiCashbackVisibilityController = null;
                        }
                        updateRegistration(11, emiCashbackVisibilityController);
                        if (emiCashbackVisibilityController != null) {
                            int i217 = i23;
                            i12 = emiCashbackVisibilityController.get();
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i217;
                        } else {
                            i10 = i22;
                            i11 = i24;
                            i16 = i21;
                            i13 = i23;
                            i12 = 0;
                        }
                    }
                } else {
                    j12 = 12416;
                }
                if ((j10 & j13) == 0) {
                    i10 = i22;
                    i11 = i24;
                    i16 = i21;
                    i13 = i23;
                    i12 = 0;
                } else {
                    if (visibilityController != null) {
                        emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                    } else {
                        emiCashbackVisibilityController = null;
                    }
                    updateRegistration(11, emiCashbackVisibilityController);
                    if (emiCashbackVisibilityController != null) {
                        int i218 = i23;
                        i12 = emiCashbackVisibilityController.get();
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i218;
                    } else {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    }
                }
            } else {
                j11 = 12544;
            }
            if ((j10 & j15) == 0) {
                i19 = 0;
            } else {
                if (visibilityController != null) {
                    totalPayableAmountVisibilityController = visibilityController.getTotalPayableAmountVisibilityController();
                } else {
                    totalPayableAmountVisibilityController = null;
                }
                updateRegistration(9, totalPayableAmountVisibilityController);
                if (totalPayableAmountVisibilityController != null) {
                    i19 = totalPayableAmountVisibilityController.get();
                } else {
                    i19 = 0;
                }
            }
            if ((j10 & j14) != 0) {
                if (visibilityController != null) {
                    platformFeeVisibilityController = visibilityController.getPlatformFeeVisibilityController();
                } else {
                    platformFeeVisibilityController = null;
                }
                j12 = 12416;
                updateRegistration(10, platformFeeVisibilityController);
                if (platformFeeVisibilityController != null) {
                }
                if ((j10 & j13) == 0) {
                    i10 = i22;
                    i11 = i24;
                    i16 = i21;
                    i13 = i23;
                    i12 = 0;
                } else {
                    if (visibilityController != null) {
                        emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                    } else {
                        emiCashbackVisibilityController = null;
                    }
                    updateRegistration(11, emiCashbackVisibilityController);
                    if (emiCashbackVisibilityController != null) {
                        int i219 = i23;
                        i12 = emiCashbackVisibilityController.get();
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i219;
                    } else {
                        i10 = i22;
                        i11 = i24;
                        i16 = i21;
                        i13 = i23;
                        i12 = 0;
                    }
                }
            } else {
                j12 = 12416;
            }
            if ((j10 & j13) == 0) {
                i10 = i22;
                i11 = i24;
                i16 = i21;
                i13 = i23;
                i12 = 0;
            } else {
                if (visibilityController != null) {
                    emiCashbackVisibilityController = visibilityController.getEmiCashbackVisibilityController();
                } else {
                    emiCashbackVisibilityController = null;
                }
                updateRegistration(11, emiCashbackVisibilityController);
                if (emiCashbackVisibilityController != null) {
                    int i2110 = i23;
                    i12 = emiCashbackVisibilityController.get();
                    i10 = i22;
                    i11 = i24;
                    i16 = i21;
                    i13 = i2110;
                } else {
                    i10 = i22;
                    i11 = i24;
                    i16 = i21;
                    i13 = i23;
                    i12 = 0;
                }
            }
        } else {
            j11 = 12544;
            j12 = 12416;
            j13 = 14336;
            j14 = 13312;
            j15 = 12800;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            collapsibleTextViewDrawable = null;
            i17 = 0;
            i18 = 0;
            i19 = 0;
            i20 = 0;
        }
        if ((j10 & 12320) != 0) {
            this.imgConvFee.setVisibility(i11);
            this.tvConvenienceFee.setVisibility(i11);
            this.tvConvenienceFeeLabel.setVisibility(i11);
        }
        if ((j10 & j14) != 0) {
            this.imgPlatformFee.setVisibility(i20);
            this.tvPlatformFee.setVisibility(i20);
            this.tvPlatformFeeLabel.setVisibility(i20);
        }
        if ((j10 & 12304) != 0) {
            this.tvAdditionalCashback.setVisibility(i15);
            this.tvLabelAdditionalCashback.setVisibility(i15);
        }
        if ((j10 & 12290) != 0) {
            this.tvAdditionalDiscount.setVisibility(i10);
            this.tvLabelAdditionalDiscount.setVisibility(i10);
        }
        if ((j10 & j11) != 0) {
            this.tvEffectivePriceNew.setVisibility(i18);
            this.tvLabelEffectivePriceNew.setVisibility(i18);
        }
        if ((j10 & j13) != 0) {
            this.tvEmiCashback.setVisibility(i12);
            this.tvLabelEmiCashback.setVisibility(i12);
        }
        if ((j10 & j12) != 0) {
            this.tvEmiDiscount.setVisibility(i17);
            this.tvLabelEmiDiscount.setVisibility(i17);
        }
        if ((j10 & 12296) != 0) {
            this.tvInterestChargedDisclaimer.setVisibility(i14);
            this.tvLabelTotalInterest.setVisibility(i14);
            this.tvTotalInterest.setVisibility(i14);
        }
        if ((j10 & 12292) != 0) {
            this.tvLabelPrice.setVisibility(i13);
            this.tvPrice.setVisibility(i13);
        }
        if ((j10 & j15) != 0) {
            this.tvLabelTotalPayableAmount1.setVisibility(i19);
            this.tvTotalAmountAdditionalInfo.setVisibility(i19);
            this.tvTotalPayableAmount1.setVisibility(i19);
        }
        if ((j10 & 12352) != 0) {
            BindingAdaptersKt.drawableEndCompat(this.tvLoanBreakTitle, collapsibleTextViewDrawable);
        }
        if ((j10 & 12289) != 0) {
            this.tvOfferDisclaimer.setVisibility(i16);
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
            this.mDirtyFlags = 8192L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeVisibilityControllerOfferDisclaimerVisibilityController((ObservableInt) obj, i11);
            case 1:
                return onChangeVisibilityControllerBankOfferDiscountController((ObservableInt) obj, i11);
            case 2:
                return onChangeVisibilityControllerPriceVisibility((ObservableInt) obj, i11);
            case 3:
                return onChangeVisibilityControllerInterestChargedVisibility((ObservableInt) obj, i11);
            case 4:
                return onChangeVisibilityControllerBankOfferCashbackController((ObservableInt) obj, i11);
            case 5:
                return onChangeVisibilityControllerConvenienceFeeVisibility((ObservableInt) obj, i11);
            case 6:
                return onChangeVisibilityControllerCollapsibleTextViewDrawable((ObservableInt) obj, i11);
            case 7:
                return onChangeVisibilityControllerEmiDiscountVisibilityController((ObservableInt) obj, i11);
            case 8:
                return onChangeVisibilityControllerEffectivePriceVisibilityController((ObservableInt) obj, i11);
            case 9:
                return onChangeVisibilityControllerTotalPayableAmountVisibilityController((ObservableInt) obj, i11);
            case 10:
                return onChangeVisibilityControllerPlatformFeeVisibilityController((ObservableInt) obj, i11);
            case 11:
                return onChangeVisibilityControllerEmiCashbackVisibilityController((ObservableInt) obj, i11);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.visibilityController != i10) {
            return false;
        }
        setVisibilityController((LoanBreakupView.VisibilityController) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.LayoutLoanBreakupViewBinding
    public void setVisibilityController(LoanBreakupView.VisibilityController visibilityController) {
        this.mVisibilityController = visibilityController;
        synchronized (this) {
            this.mDirtyFlags |= 4096;
        }
        notifyPropertyChanged(BR.visibilityController);
        super.requestRebind();
    }

    private LayoutLoanBreakupViewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 12, (Guideline) objArr[32], (Guideline) objArr[33], (ImageView) objArr[5], (ImageView) objArr[8], (AppCompatImageView) objArr[41], (LinearLayout) objArr[34], (ConstraintLayout) objArr[35], (ConstraintLayout) objArr[27], (RelativeLayout) objArr[39], (View) objArr[36], (TextView) objArr[20], (TextView) objArr[14], (TextView) objArr[38], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[26], (TextView) objArr[18], (TextView) objArr[16], (TextView) objArr[30], (TextView) objArr[31], (TextView) objArr[42], (TextView) objArr[40], (TextView) objArr[43], (TextView) objArr[11], (TextView) objArr[19], (TextView) objArr[13], (TextView) objArr[25], (TextView) objArr[17], (TextView) objArr[15], (TextView) objArr[2], (TextView) objArr[10], (TextView) objArr[21], (TextView) objArr[28], (TextView) objArr[29], (TextView) objArr[1], (TextView) objArr[24], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[3], (TextView) objArr[22], (TextView) objArr[12], (TextView) objArr[23], (LinearLayout) objArr[37]);
        this.mDirtyFlags = -1L;
        this.imgConvFee.setTag(null);
        this.imgPlatformFee.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.tvAdditionalCashback.setTag(null);
        this.tvAdditionalDiscount.setTag(null);
        this.tvConvenienceFee.setTag(null);
        this.tvConvenienceFeeLabel.setTag(null);
        this.tvEffectivePriceNew.setTag(null);
        this.tvEmiCashback.setTag(null);
        this.tvEmiDiscount.setTag(null);
        this.tvInterestChargedDisclaimer.setTag(null);
        this.tvLabelAdditionalCashback.setTag(null);
        this.tvLabelAdditionalDiscount.setTag(null);
        this.tvLabelEffectivePriceNew.setTag(null);
        this.tvLabelEmiCashback.setTag(null);
        this.tvLabelEmiDiscount.setTag(null);
        this.tvLabelPrice.setTag(null);
        this.tvLabelTotalInterest.setTag(null);
        this.tvLabelTotalPayableAmount1.setTag(null);
        this.tvLoanBreakTitle.setTag(null);
        this.tvOfferDisclaimer.setTag(null);
        this.tvPlatformFee.setTag(null);
        this.tvPlatformFeeLabel.setTag(null);
        this.tvPrice.setTag(null);
        this.tvTotalAmountAdditionalInfo.setTag(null);
        this.tvTotalInterest.setTag(null);
        this.tvTotalPayableAmount1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
