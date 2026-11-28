package net.one97.paytm.nativesdk.databinding;

import android.text.Editable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.recyclerview.widget.RecyclerView;
import cozkde5.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.BindingAdaptersKt;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel;
import net.one97.paytm.nativesdk.widget.CardNumberEditText;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiLayoutBindingImpl extends EmiLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private AfterTextChangedImpl mEmiViewModelCardNumberBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged;
    private final ConstraintLayout mboundView7;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AfterTextChangedImpl implements XbU7b.AAnYcst {
        private EmiViewModel value;

        @Override // cozkde5.XbU7b.AAnYcst
        public void afterTextChanged(Editable editable) {
            this.value.cardNumberBeforeTextChange(editable);
        }

        public AfterTextChangedImpl setValue(EmiViewModel emiViewModel) {
            this.value = emiViewModel;
            if (emiViewModel == null) {
                return null;
            }
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.newCardInputContainer, 8);
        sparseIntArray.put(R.id.glNewCardInput, 9);
        sparseIntArray.put(R.id.tv_enter_card_number, 10);
        sparseIntArray.put(R.id.tvAddCardTitle, 11);
        sparseIntArray.put(R.id.ivNewCardInput, 12);
        sparseIntArray.put(R.id.imgCardCross, 13);
        sparseIntArray.put(R.id.tv_errorCardNumber, 14);
        sparseIntArray.put(R.id.tvConvFeeApplyLabelNewCard, 15);
        sparseIntArray.put(R.id.tvSavedCardTitle, 16);
        sparseIntArray.put(R.id.ivSavedCardInput, 17);
        sparseIntArray.put(R.id.savedCardList, 18);
        sparseIntArray.put(R.id.containerBankList, 19);
        sparseIntArray.put(R.id.ivBankList, 20);
        sparseIntArray.put(R.id.tvBankListHeading, 21);
        sparseIntArray.put(R.id.majorBankListFragmentContainer, 22);
        sparseIntArray.put(R.id.tv_bank_selected_title_zest, 23);
        sparseIntArray.put(R.id.tv_change_bank_zest, 24);
        sparseIntArray.put(R.id.v_border_bank_name_zest, 25);
        sparseIntArray.put(R.id.iv_bank_icon_zest, 26);
        sparseIntArray.put(R.id.tv_bank_selected_name_zest, 27);
    }

    public EmiLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 28, sIncludes, sViewsWithIds));
    }

    private boolean onChangeEmiViewModel(EmiViewModel emiViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeEmiViewModelCardImageUrl(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    private boolean onChangeEmiViewModelCardImageVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeEmiViewModelDefaultCardImage(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeEmiViewModelLowSuccessRateText(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeEmiViewModelLowSuccessRateVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeEmiViewModelNewCardNumberText(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeEmiViewModelVisibilityContainer(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        return true;
    }

    private boolean onChangeEmiViewModelVisibilityEmiView(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeEmiViewModelVisibilitySavedCardListContainer(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeEmiViewModelZestMoneyLayoutVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0138  */
    /* JADX WARN: Code duplicated, block: B:104:0x013b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0143  */
    /* JADX WARN: Code duplicated, block: B:108:0x0151  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:45:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111  */
    /* JADX WARN: Code duplicated, block: B:91:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    /* JADX WARN: Code duplicated, block: B:94:0x011f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0128  */
    /* JADX WARN: Code duplicated, block: B:98:0x012d  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        String str;
        String str2;
        String str3;
        AfterTextChangedImpl afterTextChangedImpl;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str4;
        String str5;
        int i17;
        String str6;
        AfterTextChangedImpl value;
        int i18;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        JQAVH jqavh;
        ObservableInt observableInt6;
        JQAVH jqavh2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        EmiViewModel emiViewModel = this.mEmiViewModel;
        if ((4095 & j10) != 0) {
            if ((j10 & 2113) == 0) {
                str4 = null;
            } else {
                JQAVH jqavh3 = emiViewModel != null ? emiViewModel.lowSuccessRateText : null;
                updateRegistration(0, jqavh3);
                if (jqavh3 != null) {
                    str4 = (String) jqavh3.get();
                } else {
                    str4 = null;
                }
            }
            if ((j10 & 2626) != 0) {
                if (emiViewModel != null) {
                    observableInt6 = emiViewModel.defaultCardImage;
                    j13 = 3136;
                    jqavh2 = emiViewModel.cardImageUrl;
                } else {
                    j13 = 3136;
                    observableInt6 = null;
                    jqavh2 = null;
                }
                updateRegistration(1, observableInt6);
                updateRegistration(9, jqavh2);
                i17 = observableInt6 != null ? observableInt6.get() : 0;
                str5 = jqavh2 != null ? (String) jqavh2.get() : null;
            } else {
                j13 = 3136;
                str5 = null;
                i17 = 0;
            }
            if ((j10 & 2116) != 0) {
                ObservableInt observableInt7 = emiViewModel != null ? emiViewModel.cardImageVisibility : null;
                j14 = 2368;
                updateRegistration(2, observableInt7);
                i13 = observableInt7 != null ? observableInt7.get() : 0;
                if ((j10 & 2120) == 0) {
                    str6 = null;
                } else {
                    if (emiViewModel != null) {
                        jqavh = emiViewModel.newCardNumberText;
                    } else {
                        jqavh = null;
                    }
                    updateRegistration(3, jqavh);
                    if (jqavh != null) {
                        str6 = (String) jqavh.get();
                    } else {
                        str6 = null;
                    }
                }
                if ((j10 & 2112) != 0 || emiViewModel == null) {
                    value = null;
                } else {
                    AfterTextChangedImpl afterTextChangedImpl2 = this.mEmiViewModelCardNumberBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged;
                    if (afterTextChangedImpl2 == null) {
                        afterTextChangedImpl2 = new AfterTextChangedImpl();
                        this.mEmiViewModelCardNumberBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged = afterTextChangedImpl2;
                    }
                    value = afterTextChangedImpl2.setValue(emiViewModel);
                }
                if ((j10 & 2128) != 0) {
                    j15 = 2240;
                    if (emiViewModel != null) {
                        observableInt5 = emiViewModel.visibilityEmiView;
                    } else {
                        observableInt5 = null;
                    }
                    updateRegistration(4, observableInt5);
                    i18 = observableInt5 != null ? observableInt5.get() : 0;
                    if ((j10 & 2144) != 0) {
                        if (emiViewModel != null) {
                            observableInt4 = emiViewModel.visibilitySavedCardListContainer;
                        } else {
                            observableInt4 = null;
                        }
                        j11 = 2144;
                        updateRegistration(5, observableInt4);
                        i14 = observableInt4 != null ? observableInt4.get() : 0;
                        if ((j10 & j15) == 0) {
                            i15 = 0;
                        } else {
                            if (emiViewModel != null) {
                                observableInt3 = emiViewModel.zestMoneyLayoutVisibility;
                            } else {
                                observableInt3 = null;
                            }
                            updateRegistration(7, observableInt3);
                            if (observableInt3 != null) {
                                i15 = observableInt3.get();
                            } else {
                                i15 = 0;
                            }
                        }
                        if ((j10 & j14) != 0) {
                            if (emiViewModel != null) {
                                observableInt2 = emiViewModel.lowSuccessRateVisibility;
                            } else {
                                observableInt2 = null;
                            }
                            j12 = 2128;
                            updateRegistration(8, observableInt2);
                            i16 = observableInt2 != null ? observableInt2.get() : 0;
                            if ((j10 & j13) == 0) {
                                String str7 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str7;
                                i10 = 0;
                            } else {
                                if (emiViewModel != null) {
                                    observableInt = emiViewModel.visibilityContainer;
                                } else {
                                    observableInt = null;
                                }
                                updateRegistration(10, observableInt);
                                if (observableInt != null) {
                                    i10 = observableInt.get();
                                    String str8 = str4;
                                    i12 = i17;
                                    i11 = i18;
                                    afterTextChangedImpl = value;
                                    str3 = str6;
                                    str2 = str5;
                                    str = str8;
                                } else {
                                    String str9 = str4;
                                    i12 = i17;
                                    i11 = i18;
                                    afterTextChangedImpl = value;
                                    str3 = str6;
                                    str2 = str5;
                                    str = str9;
                                    i10 = 0;
                                }
                            }
                        } else {
                            j12 = 2128;
                        }
                        if ((j10 & j13) == 0) {
                            String str10 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str10;
                            i10 = 0;
                        } else {
                            if (emiViewModel != null) {
                                observableInt = emiViewModel.visibilityContainer;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(10, observableInt);
                            if (observableInt != null) {
                                i10 = observableInt.get();
                                String str11 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str11;
                            } else {
                                String str12 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str12;
                                i10 = 0;
                            }
                        }
                    } else {
                        j11 = 2144;
                    }
                    if ((j10 & j15) == 0) {
                        i15 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt3 = emiViewModel.zestMoneyLayoutVisibility;
                        } else {
                            observableInt3 = null;
                        }
                        updateRegistration(7, observableInt3);
                        if (observableInt3 != null) {
                            i15 = observableInt3.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j14) != 0) {
                        if (emiViewModel != null) {
                            observableInt2 = emiViewModel.lowSuccessRateVisibility;
                        } else {
                            observableInt2 = null;
                        }
                        j12 = 2128;
                        updateRegistration(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j10 & j13) == 0) {
                            String str13 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str13;
                            i10 = 0;
                        } else {
                            if (emiViewModel != null) {
                                observableInt = emiViewModel.visibilityContainer;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(10, observableInt);
                            if (observableInt != null) {
                                i10 = observableInt.get();
                                String str14 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str14;
                            } else {
                                String str15 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str15;
                                i10 = 0;
                            }
                        }
                    } else {
                        j12 = 2128;
                    }
                    if ((j10 & j13) == 0) {
                        String str16 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str16;
                        i10 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt = emiViewModel.visibilityContainer;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(10, observableInt);
                        if (observableInt != null) {
                            i10 = observableInt.get();
                            String str17 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str17;
                        } else {
                            String str18 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str18;
                            i10 = 0;
                        }
                    }
                } else {
                    j15 = 2240;
                }
                if ((j10 & 2144) != 0) {
                    if (emiViewModel != null) {
                        observableInt4 = emiViewModel.visibilitySavedCardListContainer;
                    } else {
                        observableInt4 = null;
                    }
                    j11 = 2144;
                    updateRegistration(5, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j10 & j15) == 0) {
                        i15 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt3 = emiViewModel.zestMoneyLayoutVisibility;
                        } else {
                            observableInt3 = null;
                        }
                        updateRegistration(7, observableInt3);
                        if (observableInt3 != null) {
                            i15 = observableInt3.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j14) != 0) {
                        if (emiViewModel != null) {
                            observableInt2 = emiViewModel.lowSuccessRateVisibility;
                        } else {
                            observableInt2 = null;
                        }
                        j12 = 2128;
                        updateRegistration(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j10 & j13) == 0) {
                            String str19 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str19;
                            i10 = 0;
                        } else {
                            if (emiViewModel != null) {
                                observableInt = emiViewModel.visibilityContainer;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(10, observableInt);
                            if (observableInt != null) {
                                i10 = observableInt.get();
                                String str110 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str110;
                            } else {
                                String str111 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str111;
                                i10 = 0;
                            }
                        }
                    } else {
                        j12 = 2128;
                    }
                    if ((j10 & j13) == 0) {
                        String str112 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str112;
                        i10 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt = emiViewModel.visibilityContainer;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(10, observableInt);
                        if (observableInt != null) {
                            i10 = observableInt.get();
                            String str113 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str113;
                        } else {
                            String str114 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str114;
                            i10 = 0;
                        }
                    }
                } else {
                    j11 = 2144;
                }
                if ((j10 & j15) == 0) {
                    i15 = 0;
                } else {
                    if (emiViewModel != null) {
                        observableInt3 = emiViewModel.zestMoneyLayoutVisibility;
                    } else {
                        observableInt3 = null;
                    }
                    updateRegistration(7, observableInt3);
                    if (observableInt3 != null) {
                        i15 = observableInt3.get();
                    } else {
                        i15 = 0;
                    }
                }
                if ((j10 & j14) != 0) {
                    if (emiViewModel != null) {
                        observableInt2 = emiViewModel.lowSuccessRateVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    j12 = 2128;
                    updateRegistration(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j13) == 0) {
                        String str115 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str115;
                        i10 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt = emiViewModel.visibilityContainer;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(10, observableInt);
                        if (observableInt != null) {
                            i10 = observableInt.get();
                            String str116 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str116;
                        } else {
                            String str117 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str117;
                            i10 = 0;
                        }
                    }
                } else {
                    j12 = 2128;
                }
                if ((j10 & j13) == 0) {
                    String str118 = str4;
                    i12 = i17;
                    i11 = i18;
                    afterTextChangedImpl = value;
                    str3 = str6;
                    str2 = str5;
                    str = str118;
                    i10 = 0;
                } else {
                    if (emiViewModel != null) {
                        observableInt = emiViewModel.visibilityContainer;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(10, observableInt);
                    if (observableInt != null) {
                        i10 = observableInt.get();
                        String str119 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str119;
                    } else {
                        String str1110 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str1110;
                        i10 = 0;
                    }
                }
            } else {
                j14 = 2368;
            }
            if ((j10 & 2120) == 0) {
                str6 = null;
            } else {
                if (emiViewModel != null) {
                    jqavh = emiViewModel.newCardNumberText;
                } else {
                    jqavh = null;
                }
                updateRegistration(3, jqavh);
                if (jqavh != null) {
                    str6 = (String) jqavh.get();
                } else {
                    str6 = null;
                }
            }
            if ((j10 & 2112) != 0) {
                value = null;
            } else {
                value = null;
            }
            if ((j10 & 2128) != 0) {
                j15 = 2240;
                if (emiViewModel != null) {
                    observableInt5 = emiViewModel.visibilityEmiView;
                } else {
                    observableInt5 = null;
                }
                updateRegistration(4, observableInt5);
                if (observableInt5 != null) {
                }
                if ((j10 & 2144) != 0) {
                    if (emiViewModel != null) {
                        observableInt4 = emiViewModel.visibilitySavedCardListContainer;
                    } else {
                        observableInt4 = null;
                    }
                    j11 = 2144;
                    updateRegistration(5, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j10 & j15) == 0) {
                        i15 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt3 = emiViewModel.zestMoneyLayoutVisibility;
                        } else {
                            observableInt3 = null;
                        }
                        updateRegistration(7, observableInt3);
                        if (observableInt3 != null) {
                            i15 = observableInt3.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j14) != 0) {
                        if (emiViewModel != null) {
                            observableInt2 = emiViewModel.lowSuccessRateVisibility;
                        } else {
                            observableInt2 = null;
                        }
                        j12 = 2128;
                        updateRegistration(8, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j10 & j13) == 0) {
                            String str1111 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str1111;
                            i10 = 0;
                        } else {
                            if (emiViewModel != null) {
                                observableInt = emiViewModel.visibilityContainer;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(10, observableInt);
                            if (observableInt != null) {
                                i10 = observableInt.get();
                                String str1112 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str1112;
                            } else {
                                String str1113 = str4;
                                i12 = i17;
                                i11 = i18;
                                afterTextChangedImpl = value;
                                str3 = str6;
                                str2 = str5;
                                str = str1113;
                                i10 = 0;
                            }
                        }
                    } else {
                        j12 = 2128;
                    }
                    if ((j10 & j13) == 0) {
                        String str1114 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str1114;
                        i10 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt = emiViewModel.visibilityContainer;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(10, observableInt);
                        if (observableInt != null) {
                            i10 = observableInt.get();
                            String str1115 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str1115;
                        } else {
                            String str1116 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str1116;
                            i10 = 0;
                        }
                    }
                } else {
                    j11 = 2144;
                }
                if ((j10 & j15) == 0) {
                    i15 = 0;
                } else {
                    if (emiViewModel != null) {
                        observableInt3 = emiViewModel.zestMoneyLayoutVisibility;
                    } else {
                        observableInt3 = null;
                    }
                    updateRegistration(7, observableInt3);
                    if (observableInt3 != null) {
                        i15 = observableInt3.get();
                    } else {
                        i15 = 0;
                    }
                }
                if ((j10 & j14) != 0) {
                    if (emiViewModel != null) {
                        observableInt2 = emiViewModel.lowSuccessRateVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    j12 = 2128;
                    updateRegistration(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j13) == 0) {
                        String str1117 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str1117;
                        i10 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt = emiViewModel.visibilityContainer;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(10, observableInt);
                        if (observableInt != null) {
                            i10 = observableInt.get();
                            String str1118 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str1118;
                        } else {
                            String str1119 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str1119;
                            i10 = 0;
                        }
                    }
                } else {
                    j12 = 2128;
                }
                if ((j10 & j13) == 0) {
                    String str11110 = str4;
                    i12 = i17;
                    i11 = i18;
                    afterTextChangedImpl = value;
                    str3 = str6;
                    str2 = str5;
                    str = str11110;
                    i10 = 0;
                } else {
                    if (emiViewModel != null) {
                        observableInt = emiViewModel.visibilityContainer;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(10, observableInt);
                    if (observableInt != null) {
                        i10 = observableInt.get();
                        String str11111 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str11111;
                    } else {
                        String str11112 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str11112;
                        i10 = 0;
                    }
                }
            } else {
                j15 = 2240;
            }
            if ((j10 & 2144) != 0) {
                if (emiViewModel != null) {
                    observableInt4 = emiViewModel.visibilitySavedCardListContainer;
                } else {
                    observableInt4 = null;
                }
                j11 = 2144;
                updateRegistration(5, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j10 & j15) == 0) {
                    i15 = 0;
                } else {
                    if (emiViewModel != null) {
                        observableInt3 = emiViewModel.zestMoneyLayoutVisibility;
                    } else {
                        observableInt3 = null;
                    }
                    updateRegistration(7, observableInt3);
                    if (observableInt3 != null) {
                        i15 = observableInt3.get();
                    } else {
                        i15 = 0;
                    }
                }
                if ((j10 & j14) != 0) {
                    if (emiViewModel != null) {
                        observableInt2 = emiViewModel.lowSuccessRateVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    j12 = 2128;
                    updateRegistration(8, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j13) == 0) {
                        String str11113 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str11113;
                        i10 = 0;
                    } else {
                        if (emiViewModel != null) {
                            observableInt = emiViewModel.visibilityContainer;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(10, observableInt);
                        if (observableInt != null) {
                            i10 = observableInt.get();
                            String str11114 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str11114;
                        } else {
                            String str11115 = str4;
                            i12 = i17;
                            i11 = i18;
                            afterTextChangedImpl = value;
                            str3 = str6;
                            str2 = str5;
                            str = str11115;
                            i10 = 0;
                        }
                    }
                } else {
                    j12 = 2128;
                }
                if ((j10 & j13) == 0) {
                    String str11116 = str4;
                    i12 = i17;
                    i11 = i18;
                    afterTextChangedImpl = value;
                    str3 = str6;
                    str2 = str5;
                    str = str11116;
                    i10 = 0;
                } else {
                    if (emiViewModel != null) {
                        observableInt = emiViewModel.visibilityContainer;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(10, observableInt);
                    if (observableInt != null) {
                        i10 = observableInt.get();
                        String str11117 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str11117;
                    } else {
                        String str11118 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str11118;
                        i10 = 0;
                    }
                }
            } else {
                j11 = 2144;
            }
            if ((j10 & j15) == 0) {
                i15 = 0;
            } else {
                if (emiViewModel != null) {
                    observableInt3 = emiViewModel.zestMoneyLayoutVisibility;
                } else {
                    observableInt3 = null;
                }
                updateRegistration(7, observableInt3);
                if (observableInt3 != null) {
                    i15 = observableInt3.get();
                } else {
                    i15 = 0;
                }
            }
            if ((j10 & j14) != 0) {
                if (emiViewModel != null) {
                    observableInt2 = emiViewModel.lowSuccessRateVisibility;
                } else {
                    observableInt2 = null;
                }
                j12 = 2128;
                updateRegistration(8, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j10 & j13) == 0) {
                    String str11119 = str4;
                    i12 = i17;
                    i11 = i18;
                    afterTextChangedImpl = value;
                    str3 = str6;
                    str2 = str5;
                    str = str11119;
                    i10 = 0;
                } else {
                    if (emiViewModel != null) {
                        observableInt = emiViewModel.visibilityContainer;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(10, observableInt);
                    if (observableInt != null) {
                        i10 = observableInt.get();
                        String str111110 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str111110;
                    } else {
                        String str111111 = str4;
                        i12 = i17;
                        i11 = i18;
                        afterTextChangedImpl = value;
                        str3 = str6;
                        str2 = str5;
                        str = str111111;
                        i10 = 0;
                    }
                }
            } else {
                j12 = 2128;
            }
            if ((j10 & j13) == 0) {
                String str111112 = str4;
                i12 = i17;
                i11 = i18;
                afterTextChangedImpl = value;
                str3 = str6;
                str2 = str5;
                str = str111112;
                i10 = 0;
            } else {
                if (emiViewModel != null) {
                    observableInt = emiViewModel.visibilityContainer;
                } else {
                    observableInt = null;
                }
                updateRegistration(10, observableInt);
                if (observableInt != null) {
                    i10 = observableInt.get();
                    String str111113 = str4;
                    i12 = i17;
                    i11 = i18;
                    afterTextChangedImpl = value;
                    str3 = str6;
                    str2 = str5;
                    str = str111113;
                } else {
                    String str111114 = str4;
                    i12 = i17;
                    i11 = i18;
                    afterTextChangedImpl = value;
                    str3 = str6;
                    str2 = str5;
                    str = str111114;
                    i10 = 0;
                }
            }
        } else {
            j11 = 2144;
            j12 = 2128;
            j13 = 3136;
            j14 = 2368;
            j15 = 2240;
            str = null;
            str2 = null;
            str3 = null;
            afterTextChangedImpl = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if ((j10 & j12) != 0) {
            this.emiView.setVisibility(i11);
        }
        if ((j10 & 2120) != 0) {
            XbU7b.osx7Pl0E(this.etCardNumber, str3);
        }
        if ((j10 & 2112) != 0) {
            XbU7b.dUI84(this.etCardNumber, null, null, afterTextChangedImpl, null);
        }
        if ((j10 & j13) != 0) {
            this.flAllListNbContainerEmi.setVisibility(i10);
        }
        if ((j10 & 2116) != 0) {
            this.ivCardLogo.setVisibility(i13);
        }
        if ((j10 & 2626) != 0) {
            BindingAdaptersKt.setImageUrl(this.ivCardLogo, str2, i12);
        }
        if ((j10 & j15) != 0) {
            this.mboundView7.setVisibility(i15);
        }
        if ((j10 & j11) != 0) {
            this.savedCardListContainer.setVisibility(i14);
        }
        if ((j10 & 2113) != 0) {
            XbU7b.osx7Pl0E(this.tvLowSuccessRate, str);
        }
        if ((j10 & j14) != 0) {
            this.tvLowSuccessRate.setVisibility(i16);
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
            this.mDirtyFlags = 2048L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeEmiViewModelLowSuccessRateText((JQAVH) obj, i11);
            case 1:
                return onChangeEmiViewModelDefaultCardImage((ObservableInt) obj, i11);
            case 2:
                return onChangeEmiViewModelCardImageVisibility((ObservableInt) obj, i11);
            case 3:
                return onChangeEmiViewModelNewCardNumberText((JQAVH) obj, i11);
            case 4:
                return onChangeEmiViewModelVisibilityEmiView((ObservableInt) obj, i11);
            case 5:
                return onChangeEmiViewModelVisibilitySavedCardListContainer((ObservableInt) obj, i11);
            case 6:
                return onChangeEmiViewModel((EmiViewModel) obj, i11);
            case 7:
                return onChangeEmiViewModelZestMoneyLayoutVisibility((ObservableInt) obj, i11);
            case 8:
                return onChangeEmiViewModelLowSuccessRateVisibility((ObservableInt) obj, i11);
            case 9:
                return onChangeEmiViewModelCardImageUrl((JQAVH) obj, i11);
            case 10:
                return onChangeEmiViewModelVisibilityContainer((ObservableInt) obj, i11);
            default:
                return false;
        }
    }

    @Override // net.one97.paytm.nativesdk.databinding.EmiLayoutBinding
    public void setEmiViewModel(EmiViewModel emiViewModel) {
        updateRegistration(6, emiViewModel);
        this.mEmiViewModel = emiViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.emiViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.emiViewModel != i10) {
            return false;
        }
        setEmiViewModel((EmiViewModel) obj);
        return true;
    }

    private EmiLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 11, (ConstraintLayout) objArr[19], (LinearLayout) objArr[0], (LinearLayout) objArr[2], (CardNumberEditText) objArr[3], (FrameLayout) objArr[1], (Guideline) objArr[9], (ImageView) objArr[13], (ImageView) objArr[26], (ImageView) objArr[20], (ImageView) objArr[4], (ImageView) objArr[12], (ImageView) objArr[17], (FrameLayout) objArr[22], (ConstraintLayout) objArr[8], (RecyclerView) objArr[18], (ConstraintLayout) objArr[6], (TextView) objArr[11], (TextView) objArr[21], (TextView) objArr[27], (TextView) objArr[23], (TextView) objArr[24], (TextView) objArr[15], (RadioButton) objArr[10], (RoboTextView) objArr[14], (RoboTextView) objArr[5], (TextView) objArr[16], (View) objArr[25]);
        this.mDirtyFlags = -1L;
        this.emiRoot.setTag(null);
        this.emiView.setTag(null);
        this.etCardNumber.setTag(null);
        this.flAllListNbContainerEmi.setTag(null);
        this.ivCardLogo.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[7];
        this.mboundView7 = constraintLayout;
        constraintLayout.setTag(null);
        this.savedCardListContainer.setTag(null);
        this.tvLowSuccessRate.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
