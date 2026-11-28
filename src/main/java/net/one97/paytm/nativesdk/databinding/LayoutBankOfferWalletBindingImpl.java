package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.MY3jR;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.BindingAdaptersKt;
import net.one97.paytm.nativesdk.orflow.transaction.wallet.BankOfferPaytmWalletViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutBankOfferWalletBindingImpl extends LayoutBankOfferWalletBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final TextView mboundView5;
    private final TextView mboundView6;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ll_instrument_info, 7);
    }

    public LayoutBankOfferWalletBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeWalletViewModel(BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        return true;
    }

    private boolean onChangeWalletViewModelAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeWalletViewModelAvailableVisibilityBalance(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeWalletViewModelEnableDisableView(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeWalletViewModelInsufficuentAmountError(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeWalletViewModelInsufficuentAmountErrorVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeWalletViewModelMPrimaryInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeWalletViewModelMSecondaryInformation(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeWalletViewModelPrimaryInfoBold(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        return true;
    }

    private boolean onChangeWalletViewModelRadioCheckStatus(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeWalletViewModelWalletErrorMsg(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeWalletViewModelWalletErrorVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0133  */
    /* JADX WARN: Code duplicated, block: B:101:0x013a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0143  */
    /* JADX WARN: Code duplicated, block: B:106:0x0148  */
    /* JADX WARN: Code duplicated, block: B:109:0x014e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0155  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x015e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0165  */
    /* JADX WARN: Code duplicated, block: B:119:0x016e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173  */
    /* JADX WARN: Code duplicated, block: B:124:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x017e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0183  */
    /* JADX WARN: Code duplicated, block: B:129:0x018b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0197  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00de  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:84:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0108  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x012c  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        boolean z10;
        boolean z11;
        int i10;
        String str;
        int i11;
        String str2;
        String str3;
        String str4;
        int i12;
        boolean z12;
        String str5;
        int i13;
        String str6;
        String str7;
        long j16;
        String str8;
        boolean z13;
        ObservableBoolean primaryInfoBold;
        ObservableInt walletErrorVisibility;
        JQAVH insufficuentAmountError;
        JQAVH mPrimaryInformation;
        ObservableBoolean radioCheckStatus;
        ObservableInt availableVisibilityBalance;
        ObservableBoolean enableDisableView;
        JQAVH amount;
        int length;
        boolean z14;
        long j17;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel = this.mWalletViewModel;
        if ((12287 & j10) != 0) {
            if ((j10 & 10241) == 0) {
                str6 = null;
            } else {
                JQAVH mSecondaryInformation = bankOfferPaytmWalletViewModel != null ? bankOfferPaytmWalletViewModel.getMSecondaryInformation() : null;
                updateRegistration(0, mSecondaryInformation);
                if (mSecondaryInformation != null) {
                    str6 = (String) mSecondaryInformation.get();
                } else {
                    str6 = null;
                }
            }
            if ((j10 & 10242) == 0) {
                i10 = 0;
            } else {
                ObservableInt insufficuentAmountErrorVisibility = bankOfferPaytmWalletViewModel != null ? bankOfferPaytmWalletViewModel.getInsufficuentAmountErrorVisibility() : null;
                updateRegistration(1, insufficuentAmountErrorVisibility);
                if (insufficuentAmountErrorVisibility != null) {
                    i10 = insufficuentAmountErrorVisibility.get();
                } else {
                    i10 = 0;
                }
            }
            if ((j10 & 10244) != 0) {
                JQAVH walletErrorMsg = bankOfferPaytmWalletViewModel != null ? bankOfferPaytmWalletViewModel.getWalletErrorMsg() : null;
                j12 = 11264;
                updateRegistration(2, walletErrorMsg);
                str7 = walletErrorMsg != null ? (String) walletErrorMsg.get() : null;
                j16 = j10 & 10248;
                if (j16 != 0) {
                    if (bankOfferPaytmWalletViewModel != null) {
                        amount = bankOfferPaytmWalletViewModel.getAmount();
                    } else {
                        amount = null;
                    }
                    j13 = 10752;
                    updateRegistration(3, amount);
                    if (amount != null) {
                        str8 = (String) amount.get();
                    } else {
                        str8 = null;
                    }
                    if (str8 != null) {
                        length = str8.length();
                    } else {
                        length = 0;
                    }
                    if (length > 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (j16 != 0) {
                        if (z14) {
                            j17 = 32768;
                        } else {
                            j17 = 16384;
                        }
                        j10 |= j17;
                    }
                    if (z14) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                } else {
                    j13 = 10752;
                    i11 = 0;
                    str8 = null;
                }
                if ((j10 & 10256) != 0) {
                    if (bankOfferPaytmWalletViewModel != null) {
                        enableDisableView = bankOfferPaytmWalletViewModel.getEnableDisableView();
                    } else {
                        enableDisableView = null;
                    }
                    j14 = 10496;
                    updateRegistration(4, enableDisableView);
                    z13 = enableDisableView != null ? enableDisableView.get() : false;
                    if ((j10 & 10272) == 0) {
                        i12 = 0;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            availableVisibilityBalance = bankOfferPaytmWalletViewModel.getAvailableVisibilityBalance();
                        } else {
                            availableVisibilityBalance = null;
                        }
                        updateRegistration(5, availableVisibilityBalance);
                        if (availableVisibilityBalance != null) {
                            i12 = availableVisibilityBalance.get();
                        } else {
                            i12 = 0;
                        }
                    }
                    if ((j10 & 10304) != 0) {
                        if (bankOfferPaytmWalletViewModel != null) {
                            radioCheckStatus = bankOfferPaytmWalletViewModel.getRadioCheckStatus();
                        } else {
                            radioCheckStatus = null;
                        }
                        j15 = 10368;
                        updateRegistration(6, radioCheckStatus);
                        z12 = radioCheckStatus != null ? radioCheckStatus.get() : false;
                        if ((j10 & j15) == 0) {
                            str5 = null;
                        } else {
                            if (bankOfferPaytmWalletViewModel != null) {
                                mPrimaryInformation = bankOfferPaytmWalletViewModel.getMPrimaryInformation();
                            } else {
                                mPrimaryInformation = null;
                            }
                            updateRegistration(7, mPrimaryInformation);
                            if (mPrimaryInformation != null) {
                                str5 = (String) mPrimaryInformation.get();
                            } else {
                                str5 = null;
                            }
                        }
                        if ((j10 & j14) == 0) {
                            str2 = null;
                        } else {
                            if (bankOfferPaytmWalletViewModel != null) {
                                insufficuentAmountError = bankOfferPaytmWalletViewModel.getInsufficuentAmountError();
                            } else {
                                insufficuentAmountError = null;
                            }
                            updateRegistration(8, insufficuentAmountError);
                            if (insufficuentAmountError != null) {
                                str2 = (String) insufficuentAmountError.get();
                            } else {
                                str2 = null;
                            }
                        }
                        if ((j10 & j13) != 0) {
                            if (bankOfferPaytmWalletViewModel != null) {
                                walletErrorVisibility = bankOfferPaytmWalletViewModel.getWalletErrorVisibility();
                            } else {
                                walletErrorVisibility = null;
                            }
                            j11 = 10304;
                            updateRegistration(9, walletErrorVisibility);
                            i13 = walletErrorVisibility != null ? walletErrorVisibility.get() : 0;
                            if ((j10 & j12) == 0) {
                                String str9 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str9;
                                z10 = false;
                            } else {
                                if (bankOfferPaytmWalletViewModel != null) {
                                    primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                                } else {
                                    primaryInfoBold = null;
                                }
                                updateRegistration(10, primaryInfoBold);
                                if (primaryInfoBold != null) {
                                    z10 = primaryInfoBold.get();
                                    String str10 = str6;
                                    str = str7;
                                    z11 = z13;
                                    str4 = str8;
                                    str3 = str10;
                                } else {
                                    String str11 = str6;
                                    str = str7;
                                    z11 = z13;
                                    str4 = str8;
                                    str3 = str11;
                                    z10 = false;
                                }
                            }
                        } else {
                            j11 = 10304;
                        }
                        if ((j10 & j12) == 0) {
                            String str12 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str12;
                            z10 = false;
                        } else {
                            if (bankOfferPaytmWalletViewModel != null) {
                                primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                            } else {
                                primaryInfoBold = null;
                            }
                            updateRegistration(10, primaryInfoBold);
                            if (primaryInfoBold != null) {
                                z10 = primaryInfoBold.get();
                                String str13 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str13;
                            } else {
                                String str14 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str14;
                                z10 = false;
                            }
                        }
                    } else {
                        j15 = 10368;
                    }
                    if ((j10 & j15) == 0) {
                        str5 = null;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            mPrimaryInformation = bankOfferPaytmWalletViewModel.getMPrimaryInformation();
                        } else {
                            mPrimaryInformation = null;
                        }
                        updateRegistration(7, mPrimaryInformation);
                        if (mPrimaryInformation != null) {
                            str5 = (String) mPrimaryInformation.get();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j10 & j14) == 0) {
                        str2 = null;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            insufficuentAmountError = bankOfferPaytmWalletViewModel.getInsufficuentAmountError();
                        } else {
                            insufficuentAmountError = null;
                        }
                        updateRegistration(8, insufficuentAmountError);
                        if (insufficuentAmountError != null) {
                            str2 = (String) insufficuentAmountError.get();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j10 & j13) != 0) {
                        if (bankOfferPaytmWalletViewModel != null) {
                            walletErrorVisibility = bankOfferPaytmWalletViewModel.getWalletErrorVisibility();
                        } else {
                            walletErrorVisibility = null;
                        }
                        j11 = 10304;
                        updateRegistration(9, walletErrorVisibility);
                        if (walletErrorVisibility != null) {
                        }
                        if ((j10 & j12) == 0) {
                            String str15 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str15;
                            z10 = false;
                        } else {
                            if (bankOfferPaytmWalletViewModel != null) {
                                primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                            } else {
                                primaryInfoBold = null;
                            }
                            updateRegistration(10, primaryInfoBold);
                            if (primaryInfoBold != null) {
                                z10 = primaryInfoBold.get();
                                String str16 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str16;
                            } else {
                                String str17 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str17;
                                z10 = false;
                            }
                        }
                    } else {
                        j11 = 10304;
                    }
                    if ((j10 & j12) == 0) {
                        String str18 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str18;
                        z10 = false;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                        } else {
                            primaryInfoBold = null;
                        }
                        updateRegistration(10, primaryInfoBold);
                        if (primaryInfoBold != null) {
                            z10 = primaryInfoBold.get();
                            String str19 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str19;
                        } else {
                            String str110 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str110;
                            z10 = false;
                        }
                    }
                } else {
                    j14 = 10496;
                }
                if ((j10 & 10272) == 0) {
                    i12 = 0;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        availableVisibilityBalance = bankOfferPaytmWalletViewModel.getAvailableVisibilityBalance();
                    } else {
                        availableVisibilityBalance = null;
                    }
                    updateRegistration(5, availableVisibilityBalance);
                    if (availableVisibilityBalance != null) {
                        i12 = availableVisibilityBalance.get();
                    } else {
                        i12 = 0;
                    }
                }
                if ((j10 & 10304) != 0) {
                    if (bankOfferPaytmWalletViewModel != null) {
                        radioCheckStatus = bankOfferPaytmWalletViewModel.getRadioCheckStatus();
                    } else {
                        radioCheckStatus = null;
                    }
                    j15 = 10368;
                    updateRegistration(6, radioCheckStatus);
                    if (radioCheckStatus != null) {
                    }
                    if ((j10 & j15) == 0) {
                        str5 = null;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            mPrimaryInformation = bankOfferPaytmWalletViewModel.getMPrimaryInformation();
                        } else {
                            mPrimaryInformation = null;
                        }
                        updateRegistration(7, mPrimaryInformation);
                        if (mPrimaryInformation != null) {
                            str5 = (String) mPrimaryInformation.get();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j10 & j14) == 0) {
                        str2 = null;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            insufficuentAmountError = bankOfferPaytmWalletViewModel.getInsufficuentAmountError();
                        } else {
                            insufficuentAmountError = null;
                        }
                        updateRegistration(8, insufficuentAmountError);
                        if (insufficuentAmountError != null) {
                            str2 = (String) insufficuentAmountError.get();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j10 & j13) != 0) {
                        if (bankOfferPaytmWalletViewModel != null) {
                            walletErrorVisibility = bankOfferPaytmWalletViewModel.getWalletErrorVisibility();
                        } else {
                            walletErrorVisibility = null;
                        }
                        j11 = 10304;
                        updateRegistration(9, walletErrorVisibility);
                        if (walletErrorVisibility != null) {
                        }
                        if ((j10 & j12) == 0) {
                            String str111 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str111;
                            z10 = false;
                        } else {
                            if (bankOfferPaytmWalletViewModel != null) {
                                primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                            } else {
                                primaryInfoBold = null;
                            }
                            updateRegistration(10, primaryInfoBold);
                            if (primaryInfoBold != null) {
                                z10 = primaryInfoBold.get();
                                String str112 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str112;
                            } else {
                                String str113 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str113;
                                z10 = false;
                            }
                        }
                    } else {
                        j11 = 10304;
                    }
                    if ((j10 & j12) == 0) {
                        String str114 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str114;
                        z10 = false;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                        } else {
                            primaryInfoBold = null;
                        }
                        updateRegistration(10, primaryInfoBold);
                        if (primaryInfoBold != null) {
                            z10 = primaryInfoBold.get();
                            String str115 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str115;
                        } else {
                            String str116 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str116;
                            z10 = false;
                        }
                    }
                } else {
                    j15 = 10368;
                }
                if ((j10 & j15) == 0) {
                    str5 = null;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        mPrimaryInformation = bankOfferPaytmWalletViewModel.getMPrimaryInformation();
                    } else {
                        mPrimaryInformation = null;
                    }
                    updateRegistration(7, mPrimaryInformation);
                    if (mPrimaryInformation != null) {
                        str5 = (String) mPrimaryInformation.get();
                    } else {
                        str5 = null;
                    }
                }
                if ((j10 & j14) == 0) {
                    str2 = null;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        insufficuentAmountError = bankOfferPaytmWalletViewModel.getInsufficuentAmountError();
                    } else {
                        insufficuentAmountError = null;
                    }
                    updateRegistration(8, insufficuentAmountError);
                    if (insufficuentAmountError != null) {
                        str2 = (String) insufficuentAmountError.get();
                    } else {
                        str2 = null;
                    }
                }
                if ((j10 & j13) != 0) {
                    if (bankOfferPaytmWalletViewModel != null) {
                        walletErrorVisibility = bankOfferPaytmWalletViewModel.getWalletErrorVisibility();
                    } else {
                        walletErrorVisibility = null;
                    }
                    j11 = 10304;
                    updateRegistration(9, walletErrorVisibility);
                    if (walletErrorVisibility != null) {
                    }
                    if ((j10 & j12) == 0) {
                        String str117 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str117;
                        z10 = false;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                        } else {
                            primaryInfoBold = null;
                        }
                        updateRegistration(10, primaryInfoBold);
                        if (primaryInfoBold != null) {
                            z10 = primaryInfoBold.get();
                            String str118 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str118;
                        } else {
                            String str119 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str119;
                            z10 = false;
                        }
                    }
                } else {
                    j11 = 10304;
                }
                if ((j10 & j12) == 0) {
                    String str1110 = str6;
                    str = str7;
                    z11 = z13;
                    str4 = str8;
                    str3 = str1110;
                    z10 = false;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                    } else {
                        primaryInfoBold = null;
                    }
                    updateRegistration(10, primaryInfoBold);
                    if (primaryInfoBold != null) {
                        z10 = primaryInfoBold.get();
                        String str1111 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str1111;
                    } else {
                        String str1112 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str1112;
                        z10 = false;
                    }
                }
            } else {
                j12 = 11264;
            }
            j16 = j10 & 10248;
            if (j16 != 0) {
                if (bankOfferPaytmWalletViewModel != null) {
                    amount = bankOfferPaytmWalletViewModel.getAmount();
                } else {
                    amount = null;
                }
                j13 = 10752;
                updateRegistration(3, amount);
                if (amount != null) {
                    str8 = (String) amount.get();
                } else {
                    str8 = null;
                }
                if (str8 != null) {
                    length = str8.length();
                } else {
                    length = 0;
                }
                if (length > 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (j16 != 0) {
                    if (z14) {
                        j17 = 32768;
                    } else {
                        j17 = 16384;
                    }
                    j10 |= j17;
                }
                if (z14) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
            } else {
                j13 = 10752;
                i11 = 0;
                str8 = null;
            }
            if ((j10 & 10256) != 0) {
                if (bankOfferPaytmWalletViewModel != null) {
                    enableDisableView = bankOfferPaytmWalletViewModel.getEnableDisableView();
                } else {
                    enableDisableView = null;
                }
                j14 = 10496;
                updateRegistration(4, enableDisableView);
                if (enableDisableView != null) {
                }
                if ((j10 & 10272) == 0) {
                    i12 = 0;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        availableVisibilityBalance = bankOfferPaytmWalletViewModel.getAvailableVisibilityBalance();
                    } else {
                        availableVisibilityBalance = null;
                    }
                    updateRegistration(5, availableVisibilityBalance);
                    if (availableVisibilityBalance != null) {
                        i12 = availableVisibilityBalance.get();
                    } else {
                        i12 = 0;
                    }
                }
                if ((j10 & 10304) != 0) {
                    if (bankOfferPaytmWalletViewModel != null) {
                        radioCheckStatus = bankOfferPaytmWalletViewModel.getRadioCheckStatus();
                    } else {
                        radioCheckStatus = null;
                    }
                    j15 = 10368;
                    updateRegistration(6, radioCheckStatus);
                    if (radioCheckStatus != null) {
                    }
                    if ((j10 & j15) == 0) {
                        str5 = null;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            mPrimaryInformation = bankOfferPaytmWalletViewModel.getMPrimaryInformation();
                        } else {
                            mPrimaryInformation = null;
                        }
                        updateRegistration(7, mPrimaryInformation);
                        if (mPrimaryInformation != null) {
                            str5 = (String) mPrimaryInformation.get();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j10 & j14) == 0) {
                        str2 = null;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            insufficuentAmountError = bankOfferPaytmWalletViewModel.getInsufficuentAmountError();
                        } else {
                            insufficuentAmountError = null;
                        }
                        updateRegistration(8, insufficuentAmountError);
                        if (insufficuentAmountError != null) {
                            str2 = (String) insufficuentAmountError.get();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j10 & j13) != 0) {
                        if (bankOfferPaytmWalletViewModel != null) {
                            walletErrorVisibility = bankOfferPaytmWalletViewModel.getWalletErrorVisibility();
                        } else {
                            walletErrorVisibility = null;
                        }
                        j11 = 10304;
                        updateRegistration(9, walletErrorVisibility);
                        if (walletErrorVisibility != null) {
                        }
                        if ((j10 & j12) == 0) {
                            String str1113 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str1113;
                            z10 = false;
                        } else {
                            if (bankOfferPaytmWalletViewModel != null) {
                                primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                            } else {
                                primaryInfoBold = null;
                            }
                            updateRegistration(10, primaryInfoBold);
                            if (primaryInfoBold != null) {
                                z10 = primaryInfoBold.get();
                                String str1114 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str1114;
                            } else {
                                String str1115 = str6;
                                str = str7;
                                z11 = z13;
                                str4 = str8;
                                str3 = str1115;
                                z10 = false;
                            }
                        }
                    } else {
                        j11 = 10304;
                    }
                    if ((j10 & j12) == 0) {
                        String str1116 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str1116;
                        z10 = false;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                        } else {
                            primaryInfoBold = null;
                        }
                        updateRegistration(10, primaryInfoBold);
                        if (primaryInfoBold != null) {
                            z10 = primaryInfoBold.get();
                            String str1117 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str1117;
                        } else {
                            String str1118 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str1118;
                            z10 = false;
                        }
                    }
                } else {
                    j15 = 10368;
                }
                if ((j10 & j15) == 0) {
                    str5 = null;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        mPrimaryInformation = bankOfferPaytmWalletViewModel.getMPrimaryInformation();
                    } else {
                        mPrimaryInformation = null;
                    }
                    updateRegistration(7, mPrimaryInformation);
                    if (mPrimaryInformation != null) {
                        str5 = (String) mPrimaryInformation.get();
                    } else {
                        str5 = null;
                    }
                }
                if ((j10 & j14) == 0) {
                    str2 = null;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        insufficuentAmountError = bankOfferPaytmWalletViewModel.getInsufficuentAmountError();
                    } else {
                        insufficuentAmountError = null;
                    }
                    updateRegistration(8, insufficuentAmountError);
                    if (insufficuentAmountError != null) {
                        str2 = (String) insufficuentAmountError.get();
                    } else {
                        str2 = null;
                    }
                }
                if ((j10 & j13) != 0) {
                    if (bankOfferPaytmWalletViewModel != null) {
                        walletErrorVisibility = bankOfferPaytmWalletViewModel.getWalletErrorVisibility();
                    } else {
                        walletErrorVisibility = null;
                    }
                    j11 = 10304;
                    updateRegistration(9, walletErrorVisibility);
                    if (walletErrorVisibility != null) {
                    }
                    if ((j10 & j12) == 0) {
                        String str1119 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str1119;
                        z10 = false;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                        } else {
                            primaryInfoBold = null;
                        }
                        updateRegistration(10, primaryInfoBold);
                        if (primaryInfoBold != null) {
                            z10 = primaryInfoBold.get();
                            String str11110 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str11110;
                        } else {
                            String str11111 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str11111;
                            z10 = false;
                        }
                    }
                } else {
                    j11 = 10304;
                }
                if ((j10 & j12) == 0) {
                    String str11112 = str6;
                    str = str7;
                    z11 = z13;
                    str4 = str8;
                    str3 = str11112;
                    z10 = false;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                    } else {
                        primaryInfoBold = null;
                    }
                    updateRegistration(10, primaryInfoBold);
                    if (primaryInfoBold != null) {
                        z10 = primaryInfoBold.get();
                        String str11113 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str11113;
                    } else {
                        String str11114 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str11114;
                        z10 = false;
                    }
                }
            } else {
                j14 = 10496;
            }
            if ((j10 & 10272) == 0) {
                i12 = 0;
            } else {
                if (bankOfferPaytmWalletViewModel != null) {
                    availableVisibilityBalance = bankOfferPaytmWalletViewModel.getAvailableVisibilityBalance();
                } else {
                    availableVisibilityBalance = null;
                }
                updateRegistration(5, availableVisibilityBalance);
                if (availableVisibilityBalance != null) {
                    i12 = availableVisibilityBalance.get();
                } else {
                    i12 = 0;
                }
            }
            if ((j10 & 10304) != 0) {
                if (bankOfferPaytmWalletViewModel != null) {
                    radioCheckStatus = bankOfferPaytmWalletViewModel.getRadioCheckStatus();
                } else {
                    radioCheckStatus = null;
                }
                j15 = 10368;
                updateRegistration(6, radioCheckStatus);
                if (radioCheckStatus != null) {
                }
                if ((j10 & j15) == 0) {
                    str5 = null;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        mPrimaryInformation = bankOfferPaytmWalletViewModel.getMPrimaryInformation();
                    } else {
                        mPrimaryInformation = null;
                    }
                    updateRegistration(7, mPrimaryInformation);
                    if (mPrimaryInformation != null) {
                        str5 = (String) mPrimaryInformation.get();
                    } else {
                        str5 = null;
                    }
                }
                if ((j10 & j14) == 0) {
                    str2 = null;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        insufficuentAmountError = bankOfferPaytmWalletViewModel.getInsufficuentAmountError();
                    } else {
                        insufficuentAmountError = null;
                    }
                    updateRegistration(8, insufficuentAmountError);
                    if (insufficuentAmountError != null) {
                        str2 = (String) insufficuentAmountError.get();
                    } else {
                        str2 = null;
                    }
                }
                if ((j10 & j13) != 0) {
                    if (bankOfferPaytmWalletViewModel != null) {
                        walletErrorVisibility = bankOfferPaytmWalletViewModel.getWalletErrorVisibility();
                    } else {
                        walletErrorVisibility = null;
                    }
                    j11 = 10304;
                    updateRegistration(9, walletErrorVisibility);
                    if (walletErrorVisibility != null) {
                    }
                    if ((j10 & j12) == 0) {
                        String str11115 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str11115;
                        z10 = false;
                    } else {
                        if (bankOfferPaytmWalletViewModel != null) {
                            primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                        } else {
                            primaryInfoBold = null;
                        }
                        updateRegistration(10, primaryInfoBold);
                        if (primaryInfoBold != null) {
                            z10 = primaryInfoBold.get();
                            String str11116 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str11116;
                        } else {
                            String str11117 = str6;
                            str = str7;
                            z11 = z13;
                            str4 = str8;
                            str3 = str11117;
                            z10 = false;
                        }
                    }
                } else {
                    j11 = 10304;
                }
                if ((j10 & j12) == 0) {
                    String str11118 = str6;
                    str = str7;
                    z11 = z13;
                    str4 = str8;
                    str3 = str11118;
                    z10 = false;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                    } else {
                        primaryInfoBold = null;
                    }
                    updateRegistration(10, primaryInfoBold);
                    if (primaryInfoBold != null) {
                        z10 = primaryInfoBold.get();
                        String str11119 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str11119;
                    } else {
                        String str111110 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str111110;
                        z10 = false;
                    }
                }
            } else {
                j15 = 10368;
            }
            if ((j10 & j15) == 0) {
                str5 = null;
            } else {
                if (bankOfferPaytmWalletViewModel != null) {
                    mPrimaryInformation = bankOfferPaytmWalletViewModel.getMPrimaryInformation();
                } else {
                    mPrimaryInformation = null;
                }
                updateRegistration(7, mPrimaryInformation);
                if (mPrimaryInformation != null) {
                    str5 = (String) mPrimaryInformation.get();
                } else {
                    str5 = null;
                }
            }
            if ((j10 & j14) == 0) {
                str2 = null;
            } else {
                if (bankOfferPaytmWalletViewModel != null) {
                    insufficuentAmountError = bankOfferPaytmWalletViewModel.getInsufficuentAmountError();
                } else {
                    insufficuentAmountError = null;
                }
                updateRegistration(8, insufficuentAmountError);
                if (insufficuentAmountError != null) {
                    str2 = (String) insufficuentAmountError.get();
                } else {
                    str2 = null;
                }
            }
            if ((j10 & j13) != 0) {
                if (bankOfferPaytmWalletViewModel != null) {
                    walletErrorVisibility = bankOfferPaytmWalletViewModel.getWalletErrorVisibility();
                } else {
                    walletErrorVisibility = null;
                }
                j11 = 10304;
                updateRegistration(9, walletErrorVisibility);
                if (walletErrorVisibility != null) {
                }
                if ((j10 & j12) == 0) {
                    String str111111 = str6;
                    str = str7;
                    z11 = z13;
                    str4 = str8;
                    str3 = str111111;
                    z10 = false;
                } else {
                    if (bankOfferPaytmWalletViewModel != null) {
                        primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                    } else {
                        primaryInfoBold = null;
                    }
                    updateRegistration(10, primaryInfoBold);
                    if (primaryInfoBold != null) {
                        z10 = primaryInfoBold.get();
                        String str111112 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str111112;
                    } else {
                        String str111113 = str6;
                        str = str7;
                        z11 = z13;
                        str4 = str8;
                        str3 = str111113;
                        z10 = false;
                    }
                }
            } else {
                j11 = 10304;
            }
            if ((j10 & j12) == 0) {
                String str111114 = str6;
                str = str7;
                z11 = z13;
                str4 = str8;
                str3 = str111114;
                z10 = false;
            } else {
                if (bankOfferPaytmWalletViewModel != null) {
                    primaryInfoBold = bankOfferPaytmWalletViewModel.getPrimaryInfoBold();
                } else {
                    primaryInfoBold = null;
                }
                updateRegistration(10, primaryInfoBold);
                if (primaryInfoBold != null) {
                    z10 = primaryInfoBold.get();
                    String str111115 = str6;
                    str = str7;
                    z11 = z13;
                    str4 = str8;
                    str3 = str111115;
                } else {
                    String str111116 = str6;
                    str = str7;
                    z11 = z13;
                    str4 = str8;
                    str3 = str111116;
                    z10 = false;
                }
            }
        } else {
            j11 = 10304;
            j12 = 11264;
            j13 = 10752;
            j14 = 10496;
            j15 = 10368;
            z10 = false;
            z11 = false;
            i10 = 0;
            str = null;
            i11 = 0;
            str2 = null;
            str3 = null;
            str4 = null;
            i12 = 0;
            z12 = false;
            str5 = null;
            i13 = 0;
        }
        if ((j10 & 10256) != 0) {
            this.mboundView0.setClickable(z11);
            this.mboundView0.setFocusable(z11);
        }
        if ((j10 & j14) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.mboundView5, str2);
        }
        if ((j10 & 10242) != 0) {
            this.mboundView5.setVisibility(i10);
        }
        if ((j10 & 10244) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.mboundView6, str);
        }
        if ((j10 & j13) != 0) {
            this.mboundView6.setVisibility(i13);
        }
        if ((j10 & j11) != 0) {
            MY3jR.eszJ2B0a(this.rbCardNumber, z12);
        }
        if ((j10 & 10241) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvSecondaryInfo, str3);
        }
        if ((j10 & 10272) != 0) {
            this.tvSecondaryInfo.setVisibility(i12);
        }
        if ((j10 & j15) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtPrimaryInfo, str5);
        }
        if ((j10 & j12) != 0) {
            BindingAdaptersKt.setTextStyle(this.txtPrimaryInfo, z10);
        }
        if ((j10 & 10248) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txtamount, str4);
            this.txtamount.setVisibility(i11);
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
                return onChangeWalletViewModelMSecondaryInformation((JQAVH) obj, i11);
            case 1:
                return onChangeWalletViewModelInsufficuentAmountErrorVisibility((ObservableInt) obj, i11);
            case 2:
                return onChangeWalletViewModelWalletErrorMsg((JQAVH) obj, i11);
            case 3:
                return onChangeWalletViewModelAmount((JQAVH) obj, i11);
            case 4:
                return onChangeWalletViewModelEnableDisableView((ObservableBoolean) obj, i11);
            case 5:
                return onChangeWalletViewModelAvailableVisibilityBalance((ObservableInt) obj, i11);
            case 6:
                return onChangeWalletViewModelRadioCheckStatus((ObservableBoolean) obj, i11);
            case 7:
                return onChangeWalletViewModelMPrimaryInformation((JQAVH) obj, i11);
            case 8:
                return onChangeWalletViewModelInsufficuentAmountError((JQAVH) obj, i11);
            case 9:
                return onChangeWalletViewModelWalletErrorVisibility((ObservableInt) obj, i11);
            case 10:
                return onChangeWalletViewModelPrimaryInfoBold((ObservableBoolean) obj, i11);
            case 11:
                return onChangeWalletViewModel((BankOfferPaytmWalletViewModel) obj, i11);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((View) obj);
            return true;
        }
        if (BR.walletViewModel != i10) {
            return false;
        }
        setWalletViewModel((BankOfferPaytmWalletViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.LayoutBankOfferWalletBinding
    public void setView(View view) {
        this.mView = view;
    }

    @Override // net.one97.paytm.nativesdk.databinding.LayoutBankOfferWalletBinding
    public void setWalletViewModel(BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel) {
        updateRegistration(11, bankOfferPaytmWalletViewModel);
        this.mWalletViewModel = bankOfferPaytmWalletViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        notifyPropertyChanged(BR.walletViewModel);
        super.requestRebind();
    }

    private LayoutBankOfferWalletBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 12, (RelativeLayout) objArr[7], (RadioButton) objArr[1], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.mboundView5 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[6];
        this.mboundView6 = textView2;
        textView2.setTag(null);
        this.rbCardNumber.setTag(null);
        this.tvSecondaryInfo.setTag(null);
        this.txtPrimaryInfo.setTag(null);
        this.txtamount.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
