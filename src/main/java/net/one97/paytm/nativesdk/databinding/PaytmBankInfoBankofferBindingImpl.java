package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.transaction.ppb.BankOfferPaytmBankViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaytmBankInfoBankofferBindingImpl extends PaytmBankInfoBankofferBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final TextView mboundView5;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rb_cardNumber, 8);
        sparseIntArray.put(R.id.iv_paytm_instrument_icon, 9);
    }

    public PaytmBankInfoBankofferBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
    }

    private boolean onChangeBankViewModel(BankOfferPaytmBankViewModel bankOfferPaytmBankViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeBankViewModelBalanceTxtVisiblity(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        return true;
    }

    private boolean onChangeBankViewModelDisplayTextPostPaid(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeBankViewModelFdVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeBankViewModelFetchBalanceMsgVisiblity(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeBankViewModelInsufficuentAmountError(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeBankViewModelMFDInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeBankViewModelMPrimaryInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    private boolean onChangeBankViewModelMSecondaryInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeBankViewModelMictLinesVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeBankViewModelPaybackVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0127  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0132  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:111:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0142  */
    /* JADX WARN: Code duplicated, block: B:113:0x0145  */
    /* JADX WARN: Code duplicated, block: B:116:0x014d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0159  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:98:0x0119  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i16;
        long j15;
        int i17;
        ObservableInt observableInt;
        JQAVH jqavh;
        ObservableInt observableInt2;
        JQAVH jqavh2;
        JQAVH jqavh3;
        JQAVH jqavh4;
        int length;
        boolean z10;
        long j16;
        ObservableInt observableInt3;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        BankOfferPaytmBankViewModel bankOfferPaytmBankViewModel = this.mBankViewModel;
        if ((6143 & j10) != 0) {
            if ((j10 & 4161) == 0) {
                i13 = 0;
            } else {
                ObservableInt observableInt4 = bankOfferPaytmBankViewModel != null ? bankOfferPaytmBankViewModel.paybackVisibility : null;
                updateRegistration(0, observableInt4);
                if (observableInt4 != null) {
                    i13 = observableInt4.get();
                } else {
                    i13 = 0;
                }
            }
            if ((j10 & 4162) == 0) {
                str6 = null;
            } else {
                JQAVH jqavh5 = bankOfferPaytmBankViewModel != null ? bankOfferPaytmBankViewModel.mSecondaryInformation : null;
                updateRegistration(1, jqavh5);
                if (jqavh5 != null) {
                    str6 = (String) jqavh5.get();
                } else {
                    str6 = null;
                }
            }
            if ((j10 & 4164) != 0) {
                ObservableInt observableInt5 = bankOfferPaytmBankViewModel != null ? bankOfferPaytmBankViewModel.fetchBalanceMsgVisiblity : null;
                j12 = 5184;
                updateRegistration(2, observableInt5);
                i16 = observableInt5 != null ? observableInt5.get() : 0;
                if ((j10 & 4168) == 0) {
                    i14 = 0;
                } else {
                    if (bankOfferPaytmBankViewModel != null) {
                        observableInt3 = bankOfferPaytmBankViewModel.fdVisibility;
                    } else {
                        observableInt3 = null;
                    }
                    updateRegistration(3, observableInt3);
                    if (observableInt3 != null) {
                        i14 = observableInt3.get();
                    } else {
                        i14 = 0;
                    }
                }
                j15 = j10 & 4176;
                j13 = 4672;
                if (j15 != 0) {
                    if (bankOfferPaytmBankViewModel != null) {
                        jqavh4 = bankOfferPaytmBankViewModel.insufficuentAmountError;
                    } else {
                        jqavh4 = null;
                    }
                    j14 = 4416;
                    updateRegistration(4, jqavh4);
                    if (jqavh4 != null) {
                        str2 = (String) jqavh4.get();
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        length = str2.length();
                    } else {
                        length = 0;
                    }
                    if (length > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (j15 != 0) {
                        if (z10) {
                            j16 = 16384;
                        } else {
                            j16 = 8192;
                        }
                        j10 |= j16;
                    }
                    if (z10) {
                        i15 = 0;
                    } else {
                        i15 = 8;
                    }
                } else {
                    j14 = 4416;
                    i15 = 0;
                    str2 = null;
                }
                if ((j10 & 4192) == 0) {
                    str3 = null;
                } else {
                    if (bankOfferPaytmBankViewModel != null) {
                        jqavh3 = bankOfferPaytmBankViewModel.displayTextPostPaid;
                    } else {
                        jqavh3 = null;
                    }
                    updateRegistration(5, jqavh3);
                    if (jqavh3 != null) {
                        str3 = (String) jqavh3.get();
                    } else {
                        str3 = null;
                    }
                }
                if ((j10 & 4288) != 0) {
                    if (bankOfferPaytmBankViewModel != null) {
                        jqavh2 = bankOfferPaytmBankViewModel.mFDInformation;
                    } else {
                        jqavh2 = null;
                    }
                    j11 = 4288;
                    updateRegistration(7, jqavh2);
                    str4 = jqavh2 != null ? (String) jqavh2.get() : null;
                    if ((j10 & j14) == 0) {
                        i17 = 0;
                    } else {
                        if (bankOfferPaytmBankViewModel != null) {
                            observableInt2 = bankOfferPaytmBankViewModel.mictLinesVisibility;
                        } else {
                            observableInt2 = null;
                        }
                        updateRegistration(8, observableInt2);
                        if (observableInt2 != null) {
                            i17 = observableInt2.get();
                        } else {
                            i17 = 0;
                        }
                    }
                    if ((j10 & 4672) == 0) {
                        str5 = null;
                    } else {
                        if (bankOfferPaytmBankViewModel != null) {
                            jqavh = bankOfferPaytmBankViewModel.mPrimaryInformation;
                        } else {
                            jqavh = null;
                        }
                        updateRegistration(9, jqavh);
                        if (jqavh != null) {
                            str5 = (String) jqavh.get();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        i11 = i17;
                        str = str6;
                        i12 = 0;
                    } else {
                        if (bankOfferPaytmBankViewModel != null) {
                            observableInt = bankOfferPaytmBankViewModel.balanceTxtVisiblity;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(10, observableInt);
                        if (observableInt != null) {
                            String str7 = str6;
                            i12 = observableInt.get();
                            i10 = i16;
                            i11 = i17;
                            str = str7;
                        } else {
                            i10 = i16;
                            i11 = i17;
                            str = str6;
                            i12 = 0;
                        }
                    }
                } else {
                    j11 = 4288;
                }
                if ((j10 & j14) == 0) {
                    i17 = 0;
                } else {
                    if (bankOfferPaytmBankViewModel != null) {
                        observableInt2 = bankOfferPaytmBankViewModel.mictLinesVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    updateRegistration(8, observableInt2);
                    if (observableInt2 != null) {
                        i17 = observableInt2.get();
                    } else {
                        i17 = 0;
                    }
                }
                if ((j10 & 4672) == 0) {
                    str5 = null;
                } else {
                    if (bankOfferPaytmBankViewModel != null) {
                        jqavh = bankOfferPaytmBankViewModel.mPrimaryInformation;
                    } else {
                        jqavh = null;
                    }
                    updateRegistration(9, jqavh);
                    if (jqavh != null) {
                        str5 = (String) jqavh.get();
                    } else {
                        str5 = null;
                    }
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    i11 = i17;
                    str = str6;
                    i12 = 0;
                } else {
                    if (bankOfferPaytmBankViewModel != null) {
                        observableInt = bankOfferPaytmBankViewModel.balanceTxtVisiblity;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(10, observableInt);
                    if (observableInt != null) {
                        String str8 = str6;
                        i12 = observableInt.get();
                        i10 = i16;
                        i11 = i17;
                        str = str8;
                    } else {
                        i10 = i16;
                        i11 = i17;
                        str = str6;
                        i12 = 0;
                    }
                }
            } else {
                j12 = 5184;
            }
            if ((j10 & 4168) == 0) {
                i14 = 0;
            } else {
                if (bankOfferPaytmBankViewModel != null) {
                    observableInt3 = bankOfferPaytmBankViewModel.fdVisibility;
                } else {
                    observableInt3 = null;
                }
                updateRegistration(3, observableInt3);
                if (observableInt3 != null) {
                    i14 = observableInt3.get();
                } else {
                    i14 = 0;
                }
            }
            j15 = j10 & 4176;
            j13 = 4672;
            if (j15 != 0) {
                if (bankOfferPaytmBankViewModel != null) {
                    jqavh4 = bankOfferPaytmBankViewModel.insufficuentAmountError;
                } else {
                    jqavh4 = null;
                }
                j14 = 4416;
                updateRegistration(4, jqavh4);
                if (jqavh4 != null) {
                    str2 = (String) jqavh4.get();
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    length = str2.length();
                } else {
                    length = 0;
                }
                if (length > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (j15 != 0) {
                    if (z10) {
                        j16 = 16384;
                    } else {
                        j16 = 8192;
                    }
                    j10 |= j16;
                }
                if (z10) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
            } else {
                j14 = 4416;
                i15 = 0;
                str2 = null;
            }
            if ((j10 & 4192) == 0) {
                str3 = null;
            } else {
                if (bankOfferPaytmBankViewModel != null) {
                    jqavh3 = bankOfferPaytmBankViewModel.displayTextPostPaid;
                } else {
                    jqavh3 = null;
                }
                updateRegistration(5, jqavh3);
                if (jqavh3 != null) {
                    str3 = (String) jqavh3.get();
                } else {
                    str3 = null;
                }
            }
            if ((j10 & 4288) != 0) {
                if (bankOfferPaytmBankViewModel != null) {
                    jqavh2 = bankOfferPaytmBankViewModel.mFDInformation;
                } else {
                    jqavh2 = null;
                }
                j11 = 4288;
                updateRegistration(7, jqavh2);
                if (jqavh2 != null) {
                }
                if ((j10 & j14) == 0) {
                    i17 = 0;
                } else {
                    if (bankOfferPaytmBankViewModel != null) {
                        observableInt2 = bankOfferPaytmBankViewModel.mictLinesVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    updateRegistration(8, observableInt2);
                    if (observableInt2 != null) {
                        i17 = observableInt2.get();
                    } else {
                        i17 = 0;
                    }
                }
                if ((j10 & 4672) == 0) {
                    str5 = null;
                } else {
                    if (bankOfferPaytmBankViewModel != null) {
                        jqavh = bankOfferPaytmBankViewModel.mPrimaryInformation;
                    } else {
                        jqavh = null;
                    }
                    updateRegistration(9, jqavh);
                    if (jqavh != null) {
                        str5 = (String) jqavh.get();
                    } else {
                        str5 = null;
                    }
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    i11 = i17;
                    str = str6;
                    i12 = 0;
                } else {
                    if (bankOfferPaytmBankViewModel != null) {
                        observableInt = bankOfferPaytmBankViewModel.balanceTxtVisiblity;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(10, observableInt);
                    if (observableInt != null) {
                        String str9 = str6;
                        i12 = observableInt.get();
                        i10 = i16;
                        i11 = i17;
                        str = str9;
                    } else {
                        i10 = i16;
                        i11 = i17;
                        str = str6;
                        i12 = 0;
                    }
                }
            } else {
                j11 = 4288;
            }
            if ((j10 & j14) == 0) {
                i17 = 0;
            } else {
                if (bankOfferPaytmBankViewModel != null) {
                    observableInt2 = bankOfferPaytmBankViewModel.mictLinesVisibility;
                } else {
                    observableInt2 = null;
                }
                updateRegistration(8, observableInt2);
                if (observableInt2 != null) {
                    i17 = observableInt2.get();
                } else {
                    i17 = 0;
                }
            }
            if ((j10 & 4672) == 0) {
                str5 = null;
            } else {
                if (bankOfferPaytmBankViewModel != null) {
                    jqavh = bankOfferPaytmBankViewModel.mPrimaryInformation;
                } else {
                    jqavh = null;
                }
                updateRegistration(9, jqavh);
                if (jqavh != null) {
                    str5 = (String) jqavh.get();
                } else {
                    str5 = null;
                }
            }
            if ((j10 & j12) == 0) {
                i10 = i16;
                i11 = i17;
                str = str6;
                i12 = 0;
            } else {
                if (bankOfferPaytmBankViewModel != null) {
                    observableInt = bankOfferPaytmBankViewModel.balanceTxtVisiblity;
                } else {
                    observableInt = null;
                }
                updateRegistration(10, observableInt);
                if (observableInt != null) {
                    String str10 = str6;
                    i12 = observableInt.get();
                    i10 = i16;
                    i11 = i17;
                    str = str10;
                } else {
                    i10 = i16;
                    i11 = i17;
                    str = str6;
                    i12 = 0;
                }
            }
        } else {
            j11 = 4288;
            j12 = 5184;
            j13 = 4672;
            j14 = 4416;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        }
        if ((j10 & j14) != 0) {
            this.llMictLines.setVisibility(i11);
        }
        if ((j10 & 4164) != 0) {
            this.lytFetchPaymentBankBalance.setVisibility(i10);
        }
        if ((j10 & 4176) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.mboundView5, str2);
            this.mboundView5.setVisibility(i15);
        }
        if ((j10 & 4192) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvPayback, str3);
        }
        if ((j10 & 4161) != 0) {
            this.tvPayback.setVisibility(i13);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtFdInfo, str4);
        }
        if ((j10 & 4168) != 0) {
            this.txtFdInfo.setVisibility(i14);
        }
        if ((j10 & j13) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtPrimaryInfo, str5);
        }
        if ((j10 & 4162) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtSecondaryInfo, str);
        }
        if ((j10 & j12) != 0) {
            this.txtSecondaryInfo.setVisibility(i12);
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
            this.mDirtyFlags = 4096L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeBankViewModelPaybackVisibility((ObservableInt) obj, i11);
            case 1:
                return onChangeBankViewModelMSecondaryInformation((JQAVH) obj, i11);
            case 2:
                return onChangeBankViewModelFetchBalanceMsgVisiblity((ObservableInt) obj, i11);
            case 3:
                return onChangeBankViewModelFdVisibility((ObservableInt) obj, i11);
            case 4:
                return onChangeBankViewModelInsufficuentAmountError((JQAVH) obj, i11);
            case 5:
                return onChangeBankViewModelDisplayTextPostPaid((JQAVH) obj, i11);
            case 6:
                return onChangeBankViewModel((BankOfferPaytmBankViewModel) obj, i11);
            case 7:
                return onChangeBankViewModelMFDInformation((JQAVH) obj, i11);
            case 8:
                return onChangeBankViewModelMictLinesVisibility((ObservableInt) obj, i11);
            case 9:
                return onChangeBankViewModelMPrimaryInformation((JQAVH) obj, i11);
            case 10:
                return onChangeBankViewModelBalanceTxtVisiblity((ObservableInt) obj, i11);
            default:
                return false;
        }
    }

    @Override // net.one97.paytm.nativesdk.databinding.PaytmBankInfoBankofferBinding
    public void setBankViewModel(BankOfferPaytmBankViewModel bankOfferPaytmBankViewModel) {
        updateRegistration(6, bankOfferPaytmBankViewModel);
        this.mBankViewModel = bankOfferPaytmBankViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.bankViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.bankViewModel == i10) {
            setBankViewModel((BankOfferPaytmBankViewModel) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((View) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.PaytmBankInfoBankofferBinding
    public void setView(View view) {
        this.mView = view;
    }

    private PaytmBankInfoBankofferBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 11, (ImageView) objArr[9], (LinearLayout) objArr[7], (RoboTextView) objArr[4], (RadioButton) objArr[8], (TextView) objArr[6], (RoboTextView) objArr[3], (TextView) objArr[1], (RoboTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.llMictLines.setTag(null);
        this.lytFetchPaymentBankBalance.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.mboundView5 = textView;
        textView.setTag(null);
        this.tvPayback.setTag(null);
        this.txtFdInfo.setTag(null);
        this.txtPrimaryInfo.setTag(null);
        this.txtSecondaryInfo.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
