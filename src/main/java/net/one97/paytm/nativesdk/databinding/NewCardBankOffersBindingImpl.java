package net.one97.paytm.nativesdk.databinding;

import android.text.Editable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import cozkde5.MY3jR;
import cozkde5.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.BindingAdaptersKt;
import net.one97.paytm.nativesdk.generated.callback.OnCheckedChangeListener;
import net.one97.paytm.nativesdk.generated.callback.OnClickListener;
import net.one97.paytm.nativesdk.instruments.emi.view.EMIDetailView;
import net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NewCardBankOffersBindingImpl extends NewCardBankOffersBinding implements OnClickListener.Listener, OnCheckedChangeListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback2;
    private final CompoundButton.OnCheckedChangeListener mCallback3;
    private AfterTextChangedImpl1 mDebitCardModelCvvBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged;
    private AfterTextChangedImpl mDebitCardModelExpiryBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged;
    private long mDirtyFlags;
    private final NestedScrollView mboundView0;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AfterTextChangedImpl implements XbU7b.AAnYcst {
        private BankOffersNewCardViewModel value;

        @Override // cozkde5.XbU7b.AAnYcst
        public void afterTextChanged(Editable editable) {
            this.value.expiryBeforeTextChange(editable);
        }

        public AfterTextChangedImpl setValue(BankOffersNewCardViewModel bankOffersNewCardViewModel) {
            this.value = bankOffersNewCardViewModel;
            if (bankOffersNewCardViewModel == null) {
                return null;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AfterTextChangedImpl1 implements XbU7b.AAnYcst {
        private BankOffersNewCardViewModel value;

        @Override // cozkde5.XbU7b.AAnYcst
        public void afterTextChanged(Editable editable) {
            this.value.cvvBeforeTextChange(editable);
        }

        public AfterTextChangedImpl1 setValue(BankOffersNewCardViewModel bankOffersNewCardViewModel) {
            this.value = bankOffersNewCardViewModel;
            if (bankOffersNewCardViewModel == null) {
                return null;
            }
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.toplayout, 11);
        sparseIntArray.put(R.id.gl_start, 12);
        sparseIntArray.put(R.id.gl_end, 13);
        sparseIntArray.put(R.id.v_new_card_border, 14);
        sparseIntArray.put(R.id.v_dummy, 15);
        sparseIntArray.put(R.id.tv_enter_card_number, 16);
        sparseIntArray.put(R.id.et_card_number, 17);
        sparseIntArray.put(R.id.tvCardNumber, 18);
        sparseIntArray.put(R.id.iv_card_logo, 19);
        sparseIntArray.put(R.id.v_divider_card_number, 20);
        sparseIntArray.put(R.id.tv_errorCardNumber, 21);
        sparseIntArray.put(R.id.v_expiry_divider, 22);
        sparseIntArray.put(R.id.v_cvv_divider, 23);
        sparseIntArray.put(R.id.linearLayout, 24);
        sparseIntArray.put(R.id.tv_emi_available, 25);
        sparseIntArray.put(R.id.newCardEmiPlanInfoView, 26);
        sparseIntArray.put(R.id.tvCFNoteOrFlow, 27);
    }

    public NewCardBankOffersBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 28, sIncludes, sViewsWithIds));
    }

    private boolean onChangeDebitCardModel(BankOffersNewCardViewModel bankOffersNewCardViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeDebitCardModelCoFTKnowMoreVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeDebitCardModelCvvTitleVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeDebitCardModelErrorCvvMessageVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeDebitCardModelErrorExpiryMessageVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeDebitCardModelExpiryTitleVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeDebitCardModelLowSuccessRateText(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeDebitCardModelLowSuccessRateVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeDebitCardModelSavedCardCheckValue(ObservableBoolean observableBoolean, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    @Override // net.one97.paytm.nativesdk.generated.callback.OnCheckedChangeListener.Listener
    public final void _internalCallbackOnCheckedChanged(int i10, CompoundButton compoundButton, boolean z10) {
        BankOffersNewCardViewModel bankOffersNewCardViewModel = this.mDebitCardModel;
        if (bankOffersNewCardViewModel != null) {
            bankOffersNewCardViewModel.checkBoxChanged(z10);
        }
    }

    @Override // net.one97.paytm.nativesdk.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        BankOffersNewCardViewModel bankOffersNewCardViewModel = this.mDebitCardModel;
        if (bankOffersNewCardViewModel != null) {
            bankOffersNewCardViewModel.helpClicked();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0125  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        AfterTextChangedImpl value;
        AfterTextChangedImpl1 value2;
        String str;
        int i10;
        boolean z10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        JQAVH jqavh;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        BankOffersNewCardViewModel bankOffersNewCardViewModel = this.mDebitCardModel;
        if ((1535 & j10) != 0) {
            if ((j10 & 1033) == 0) {
                i11 = 0;
            } else {
                ObservableInt observableInt5 = bankOffersNewCardViewModel != null ? bankOffersNewCardViewModel.cvvTitleVisibility : null;
                updateRegistration(0, observableInt5);
                if (observableInt5 != null) {
                    i11 = observableInt5.get();
                } else {
                    i11 = 0;
                }
            }
            if ((j10 & 1034) != 0) {
                ObservableInt observableInt6 = bankOffersNewCardViewModel != null ? bankOffersNewCardViewModel.coFTKnowMoreVisibility : null;
                j12 = 1288;
                updateRegistration(1, observableInt6);
                i16 = observableInt6 != null ? observableInt6.get() : 0;
                if ((j10 & 1036) == 0) {
                    i12 = 0;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableInt4 = bankOffersNewCardViewModel.errorExpiryMessageVisibility;
                    } else {
                        observableInt4 = null;
                    }
                    updateRegistration(2, observableInt4);
                    if (observableInt4 != null) {
                        i12 = observableInt4.get();
                    } else {
                        i12 = 0;
                    }
                }
                if ((j10 & 1048) != 0) {
                    if (bankOffersNewCardViewModel != null) {
                        observableInt3 = bankOffersNewCardViewModel.errorCvvMessageVisibility;
                    } else {
                        observableInt3 = null;
                    }
                    j13 = 1160;
                    updateRegistration(4, observableInt3);
                    i13 = observableInt3 != null ? observableInt3.get() : 0;
                    if ((j10 & 1032) != 0 || bankOffersNewCardViewModel == null) {
                        value = null;
                        value2 = null;
                    } else {
                        AfterTextChangedImpl afterTextChangedImpl = this.mDebitCardModelExpiryBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged;
                        if (afterTextChangedImpl == null) {
                            afterTextChangedImpl = new AfterTextChangedImpl();
                            this.mDebitCardModelExpiryBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged = afterTextChangedImpl;
                        }
                        value = afterTextChangedImpl.setValue(bankOffersNewCardViewModel);
                        AfterTextChangedImpl1 afterTextChangedImpl1 = this.mDebitCardModelCvvBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged;
                        if (afterTextChangedImpl1 == null) {
                            afterTextChangedImpl1 = new AfterTextChangedImpl1();
                            this.mDebitCardModelCvvBeforeTextChangeAndroidxDatabindingAdaptersTextViewBindingAdapterAfterTextChanged = afterTextChangedImpl1;
                        }
                        value2 = afterTextChangedImpl1.setValue(bankOffersNewCardViewModel);
                    }
                    if ((j10 & 1064) != 0) {
                        j14 = 1096;
                        if (bankOffersNewCardViewModel != null) {
                            observableInt2 = bankOffersNewCardViewModel.lowSuccessRateVisibility;
                        } else {
                            observableInt2 = null;
                        }
                        updateRegistration(5, observableInt2);
                        i14 = observableInt2 != null ? observableInt2.get() : 0;
                        if ((j10 & j14) != 0) {
                            if (bankOffersNewCardViewModel != null) {
                                jqavh = bankOffersNewCardViewModel.lowSuccessRateText;
                            } else {
                                jqavh = null;
                            }
                            j11 = 1064;
                            updateRegistration(6, jqavh);
                            if (jqavh != null) {
                                str = (String) jqavh.get();
                            }
                            if ((j10 & j13) == 0) {
                                i15 = 0;
                            } else {
                                if (bankOffersNewCardViewModel != null) {
                                    observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                                } else {
                                    observableInt = null;
                                }
                                updateRegistration(7, observableInt);
                                if (observableInt != null) {
                                    i15 = observableInt.get();
                                } else {
                                    i15 = 0;
                                }
                            }
                            if ((j10 & j12) == 0) {
                                i10 = i16;
                                z10 = false;
                            } else {
                                if (bankOffersNewCardViewModel != null) {
                                    observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                                } else {
                                    observableBoolean = null;
                                }
                                updateRegistration(8, observableBoolean);
                                if (observableBoolean != null) {
                                    int i17 = i16;
                                    z10 = observableBoolean.get();
                                    i10 = i17;
                                } else {
                                    i10 = i16;
                                    z10 = false;
                                }
                            }
                        } else {
                            j11 = 1064;
                        }
                        str = null;
                        if ((j10 & j13) == 0) {
                            i15 = 0;
                        } else {
                            if (bankOffersNewCardViewModel != null) {
                                observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(7, observableInt);
                            if (observableInt != null) {
                                i15 = observableInt.get();
                            } else {
                                i15 = 0;
                            }
                        }
                        if ((j10 & j12) == 0) {
                            i10 = i16;
                            z10 = false;
                        } else {
                            if (bankOffersNewCardViewModel != null) {
                                observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                            } else {
                                observableBoolean = null;
                            }
                            updateRegistration(8, observableBoolean);
                            if (observableBoolean != null) {
                                int i18 = i16;
                                z10 = observableBoolean.get();
                                i10 = i18;
                            } else {
                                i10 = i16;
                                z10 = false;
                            }
                        }
                    } else {
                        j14 = 1096;
                    }
                    if ((j10 & j14) != 0) {
                        if (bankOffersNewCardViewModel != null) {
                            jqavh = bankOffersNewCardViewModel.lowSuccessRateText;
                        } else {
                            jqavh = null;
                        }
                        j11 = 1064;
                        updateRegistration(6, jqavh);
                        if (jqavh != null) {
                            str = (String) jqavh.get();
                        }
                        if ((j10 & j13) == 0) {
                            i15 = 0;
                        } else {
                            if (bankOffersNewCardViewModel != null) {
                                observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(7, observableInt);
                            if (observableInt != null) {
                                i15 = observableInt.get();
                            } else {
                                i15 = 0;
                            }
                        }
                        if ((j10 & j12) == 0) {
                            i10 = i16;
                            z10 = false;
                        } else {
                            if (bankOffersNewCardViewModel != null) {
                                observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                            } else {
                                observableBoolean = null;
                            }
                            updateRegistration(8, observableBoolean);
                            if (observableBoolean != null) {
                                int i19 = i16;
                                z10 = observableBoolean.get();
                                i10 = i19;
                            } else {
                                i10 = i16;
                                z10 = false;
                            }
                        }
                    } else {
                        j11 = 1064;
                    }
                    str = null;
                    if ((j10 & j13) == 0) {
                        i15 = 0;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(7, observableInt);
                        if (observableInt != null) {
                            i15 = observableInt.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        z10 = false;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                        } else {
                            observableBoolean = null;
                        }
                        updateRegistration(8, observableBoolean);
                        if (observableBoolean != null) {
                            int i110 = i16;
                            z10 = observableBoolean.get();
                            i10 = i110;
                        } else {
                            i10 = i16;
                            z10 = false;
                        }
                    }
                } else {
                    j13 = 1160;
                }
                if ((j10 & 1032) != 0) {
                    value = null;
                    value2 = null;
                } else {
                    value = null;
                    value2 = null;
                }
                if ((j10 & 1064) != 0) {
                    j14 = 1096;
                    if (bankOffersNewCardViewModel != null) {
                        observableInt2 = bankOffersNewCardViewModel.lowSuccessRateVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    updateRegistration(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j14) != 0) {
                        if (bankOffersNewCardViewModel != null) {
                            jqavh = bankOffersNewCardViewModel.lowSuccessRateText;
                        } else {
                            jqavh = null;
                        }
                        j11 = 1064;
                        updateRegistration(6, jqavh);
                        if (jqavh != null) {
                            str = (String) jqavh.get();
                        }
                        if ((j10 & j13) == 0) {
                            i15 = 0;
                        } else {
                            if (bankOffersNewCardViewModel != null) {
                                observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(7, observableInt);
                            if (observableInt != null) {
                                i15 = observableInt.get();
                            } else {
                                i15 = 0;
                            }
                        }
                        if ((j10 & j12) == 0) {
                            i10 = i16;
                            z10 = false;
                        } else {
                            if (bankOffersNewCardViewModel != null) {
                                observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                            } else {
                                observableBoolean = null;
                            }
                            updateRegistration(8, observableBoolean);
                            if (observableBoolean != null) {
                                int i111 = i16;
                                z10 = observableBoolean.get();
                                i10 = i111;
                            } else {
                                i10 = i16;
                                z10 = false;
                            }
                        }
                    } else {
                        j11 = 1064;
                    }
                    str = null;
                    if ((j10 & j13) == 0) {
                        i15 = 0;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(7, observableInt);
                        if (observableInt != null) {
                            i15 = observableInt.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        z10 = false;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                        } else {
                            observableBoolean = null;
                        }
                        updateRegistration(8, observableBoolean);
                        if (observableBoolean != null) {
                            int i112 = i16;
                            z10 = observableBoolean.get();
                            i10 = i112;
                        } else {
                            i10 = i16;
                            z10 = false;
                        }
                    }
                } else {
                    j14 = 1096;
                }
                if ((j10 & j14) != 0) {
                    if (bankOffersNewCardViewModel != null) {
                        jqavh = bankOffersNewCardViewModel.lowSuccessRateText;
                    } else {
                        jqavh = null;
                    }
                    j11 = 1064;
                    updateRegistration(6, jqavh);
                    if (jqavh != null) {
                        str = (String) jqavh.get();
                    }
                    if ((j10 & j13) == 0) {
                        i15 = 0;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(7, observableInt);
                        if (observableInt != null) {
                            i15 = observableInt.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        z10 = false;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                        } else {
                            observableBoolean = null;
                        }
                        updateRegistration(8, observableBoolean);
                        if (observableBoolean != null) {
                            int i113 = i16;
                            z10 = observableBoolean.get();
                            i10 = i113;
                        } else {
                            i10 = i16;
                            z10 = false;
                        }
                    }
                } else {
                    j11 = 1064;
                }
                str = null;
                if ((j10 & j13) == 0) {
                    i15 = 0;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(7, observableInt);
                    if (observableInt != null) {
                        i15 = observableInt.get();
                    } else {
                        i15 = 0;
                    }
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    z10 = false;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                    } else {
                        observableBoolean = null;
                    }
                    updateRegistration(8, observableBoolean);
                    if (observableBoolean != null) {
                        int i114 = i16;
                        z10 = observableBoolean.get();
                        i10 = i114;
                    } else {
                        i10 = i16;
                        z10 = false;
                    }
                }
            } else {
                j12 = 1288;
            }
            if ((j10 & 1036) == 0) {
                i12 = 0;
            } else {
                if (bankOffersNewCardViewModel != null) {
                    observableInt4 = bankOffersNewCardViewModel.errorExpiryMessageVisibility;
                } else {
                    observableInt4 = null;
                }
                updateRegistration(2, observableInt4);
                if (observableInt4 != null) {
                    i12 = observableInt4.get();
                } else {
                    i12 = 0;
                }
            }
            if ((j10 & 1048) != 0) {
                if (bankOffersNewCardViewModel != null) {
                    observableInt3 = bankOffersNewCardViewModel.errorCvvMessageVisibility;
                } else {
                    observableInt3 = null;
                }
                j13 = 1160;
                updateRegistration(4, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j10 & 1032) != 0) {
                    value = null;
                    value2 = null;
                } else {
                    value = null;
                    value2 = null;
                }
                if ((j10 & 1064) != 0) {
                    j14 = 1096;
                    if (bankOffersNewCardViewModel != null) {
                        observableInt2 = bankOffersNewCardViewModel.lowSuccessRateVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    updateRegistration(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j14) != 0) {
                        if (bankOffersNewCardViewModel != null) {
                            jqavh = bankOffersNewCardViewModel.lowSuccessRateText;
                        } else {
                            jqavh = null;
                        }
                        j11 = 1064;
                        updateRegistration(6, jqavh);
                        if (jqavh != null) {
                            str = (String) jqavh.get();
                        }
                        if ((j10 & j13) == 0) {
                            i15 = 0;
                        } else {
                            if (bankOffersNewCardViewModel != null) {
                                observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(7, observableInt);
                            if (observableInt != null) {
                                i15 = observableInt.get();
                            } else {
                                i15 = 0;
                            }
                        }
                        if ((j10 & j12) == 0) {
                            i10 = i16;
                            z10 = false;
                        } else {
                            if (bankOffersNewCardViewModel != null) {
                                observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                            } else {
                                observableBoolean = null;
                            }
                            updateRegistration(8, observableBoolean);
                            if (observableBoolean != null) {
                                int i115 = i16;
                                z10 = observableBoolean.get();
                                i10 = i115;
                            } else {
                                i10 = i16;
                                z10 = false;
                            }
                        }
                    } else {
                        j11 = 1064;
                    }
                    str = null;
                    if ((j10 & j13) == 0) {
                        i15 = 0;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(7, observableInt);
                        if (observableInt != null) {
                            i15 = observableInt.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        z10 = false;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                        } else {
                            observableBoolean = null;
                        }
                        updateRegistration(8, observableBoolean);
                        if (observableBoolean != null) {
                            int i116 = i16;
                            z10 = observableBoolean.get();
                            i10 = i116;
                        } else {
                            i10 = i16;
                            z10 = false;
                        }
                    }
                } else {
                    j14 = 1096;
                }
                if ((j10 & j14) != 0) {
                    if (bankOffersNewCardViewModel != null) {
                        jqavh = bankOffersNewCardViewModel.lowSuccessRateText;
                    } else {
                        jqavh = null;
                    }
                    j11 = 1064;
                    updateRegistration(6, jqavh);
                    if (jqavh != null) {
                        str = (String) jqavh.get();
                    }
                    if ((j10 & j13) == 0) {
                        i15 = 0;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(7, observableInt);
                        if (observableInt != null) {
                            i15 = observableInt.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        z10 = false;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                        } else {
                            observableBoolean = null;
                        }
                        updateRegistration(8, observableBoolean);
                        if (observableBoolean != null) {
                            int i117 = i16;
                            z10 = observableBoolean.get();
                            i10 = i117;
                        } else {
                            i10 = i16;
                            z10 = false;
                        }
                    }
                } else {
                    j11 = 1064;
                }
                str = null;
                if ((j10 & j13) == 0) {
                    i15 = 0;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(7, observableInt);
                    if (observableInt != null) {
                        i15 = observableInt.get();
                    } else {
                        i15 = 0;
                    }
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    z10 = false;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                    } else {
                        observableBoolean = null;
                    }
                    updateRegistration(8, observableBoolean);
                    if (observableBoolean != null) {
                        int i118 = i16;
                        z10 = observableBoolean.get();
                        i10 = i118;
                    } else {
                        i10 = i16;
                        z10 = false;
                    }
                }
            } else {
                j13 = 1160;
            }
            if ((j10 & 1032) != 0) {
                value = null;
                value2 = null;
            } else {
                value = null;
                value2 = null;
            }
            if ((j10 & 1064) != 0) {
                j14 = 1096;
                if (bankOffersNewCardViewModel != null) {
                    observableInt2 = bankOffersNewCardViewModel.lowSuccessRateVisibility;
                } else {
                    observableInt2 = null;
                }
                updateRegistration(5, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j10 & j14) != 0) {
                    if (bankOffersNewCardViewModel != null) {
                        jqavh = bankOffersNewCardViewModel.lowSuccessRateText;
                    } else {
                        jqavh = null;
                    }
                    j11 = 1064;
                    updateRegistration(6, jqavh);
                    if (jqavh != null) {
                        str = (String) jqavh.get();
                    }
                    if ((j10 & j13) == 0) {
                        i15 = 0;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(7, observableInt);
                        if (observableInt != null) {
                            i15 = observableInt.get();
                        } else {
                            i15 = 0;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        z10 = false;
                    } else {
                        if (bankOffersNewCardViewModel != null) {
                            observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                        } else {
                            observableBoolean = null;
                        }
                        updateRegistration(8, observableBoolean);
                        if (observableBoolean != null) {
                            int i119 = i16;
                            z10 = observableBoolean.get();
                            i10 = i119;
                        } else {
                            i10 = i16;
                            z10 = false;
                        }
                    }
                } else {
                    j11 = 1064;
                }
                str = null;
                if ((j10 & j13) == 0) {
                    i15 = 0;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(7, observableInt);
                    if (observableInt != null) {
                        i15 = observableInt.get();
                    } else {
                        i15 = 0;
                    }
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    z10 = false;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                    } else {
                        observableBoolean = null;
                    }
                    updateRegistration(8, observableBoolean);
                    if (observableBoolean != null) {
                        int i1110 = i16;
                        z10 = observableBoolean.get();
                        i10 = i1110;
                    } else {
                        i10 = i16;
                        z10 = false;
                    }
                }
            } else {
                j14 = 1096;
            }
            if ((j10 & j14) != 0) {
                if (bankOffersNewCardViewModel != null) {
                    jqavh = bankOffersNewCardViewModel.lowSuccessRateText;
                } else {
                    jqavh = null;
                }
                j11 = 1064;
                updateRegistration(6, jqavh);
                if (jqavh != null) {
                    str = (String) jqavh.get();
                }
                if ((j10 & j13) == 0) {
                    i15 = 0;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(7, observableInt);
                    if (observableInt != null) {
                        i15 = observableInt.get();
                    } else {
                        i15 = 0;
                    }
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    z10 = false;
                } else {
                    if (bankOffersNewCardViewModel != null) {
                        observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                    } else {
                        observableBoolean = null;
                    }
                    updateRegistration(8, observableBoolean);
                    if (observableBoolean != null) {
                        int i1111 = i16;
                        z10 = observableBoolean.get();
                        i10 = i1111;
                    } else {
                        i10 = i16;
                        z10 = false;
                    }
                }
            } else {
                j11 = 1064;
            }
            str = null;
            if ((j10 & j13) == 0) {
                i15 = 0;
            } else {
                if (bankOffersNewCardViewModel != null) {
                    observableInt = bankOffersNewCardViewModel.expiryTitleVisibility;
                } else {
                    observableInt = null;
                }
                updateRegistration(7, observableInt);
                if (observableInt != null) {
                    i15 = observableInt.get();
                } else {
                    i15 = 0;
                }
            }
            if ((j10 & j12) == 0) {
                i10 = i16;
                z10 = false;
            } else {
                if (bankOffersNewCardViewModel != null) {
                    observableBoolean = bankOffersNewCardViewModel.savedCardCheckValue;
                } else {
                    observableBoolean = null;
                }
                updateRegistration(8, observableBoolean);
                if (observableBoolean != null) {
                    int i1112 = i16;
                    z10 = observableBoolean.get();
                    i10 = i1112;
                } else {
                    i10 = i16;
                    z10 = false;
                }
            }
        } else {
            j11 = 1064;
            j12 = 1288;
            j13 = 1160;
            j14 = 1096;
            value = null;
            value2 = null;
            str = null;
            i10 = 0;
            z10 = false;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        if ((j10 & j12) != 0) {
            MY3jR.eszJ2B0a(this.cbSaveCard, z10);
        }
        if ((j10 & 1034) != 0) {
            this.cbSaveCard.setVisibility(i10);
            this.coFTKnowMore.setVisibility(i10);
        }
        if ((j10 & 1024) != 0) {
            MY3jR.aXYSYCVY(this.cbSaveCard, this.mCallback3, null);
            BindingAdaptersKt.onDelayClick(this.ivCvvHelp, this.mCallback2);
        }
        if ((j10 & 1032) != 0) {
            XbU7b.dUI84(this.etCvv, null, null, value2, null);
            XbU7b.dUI84(this.etExpiryValidity, null, null, value, null);
        }
        if ((j10 & 1033) != 0) {
            this.tvCvv.setVisibility(i11);
        }
        if ((j10 & 1048) != 0) {
            this.tvErrorCvvMessage.setVisibility(i13);
        }
        if ((j10 & 1036) != 0) {
            this.tvErrorExpiryMessage.setVisibility(i12);
        }
        if ((j10 & j13) != 0) {
            this.tvExpiry.setVisibility(i15);
        }
        if ((j10 & j14) != 0) {
            XbU7b.osx7Pl0E(this.tvLowSuccessRate, str);
        }
        if ((j10 & j11) != 0) {
            this.tvLowSuccessRate.setVisibility(i14);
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
            this.mDirtyFlags = 1024L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeDebitCardModelCvvTitleVisibility((ObservableInt) obj, i11);
            case 1:
                return onChangeDebitCardModelCoFTKnowMoreVisibility((ObservableInt) obj, i11);
            case 2:
                return onChangeDebitCardModelErrorExpiryMessageVisibility((ObservableInt) obj, i11);
            case 3:
                return onChangeDebitCardModel((BankOffersNewCardViewModel) obj, i11);
            case 4:
                return onChangeDebitCardModelErrorCvvMessageVisibility((ObservableInt) obj, i11);
            case 5:
                return onChangeDebitCardModelLowSuccessRateVisibility((ObservableInt) obj, i11);
            case 6:
                return onChangeDebitCardModelLowSuccessRateText((JQAVH) obj, i11);
            case 7:
                return onChangeDebitCardModelExpiryTitleVisibility((ObservableInt) obj, i11);
            case 8:
                return onChangeDebitCardModelSavedCardCheckValue((ObservableBoolean) obj, i11);
            default:
                return false;
        }
    }

    @Override // net.one97.paytm.nativesdk.databinding.NewCardBankOffersBinding
    public void setDebitCardModel(BankOffersNewCardViewModel bankOffersNewCardViewModel) {
        updateRegistration(3, bankOffersNewCardViewModel);
        this.mDebitCardModel = bankOffersNewCardViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.debitCardModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((View) obj);
            return true;
        }
        if (BR.debitCardModel != i10) {
            return false;
        }
        setDebitCardModel((BankOffersNewCardViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.NewCardBankOffersBinding
    public void setView(View view) {
        this.mView = view;
    }

    private NewCardBankOffersBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 9, (CheckBox) objArr[8], (TextView) objArr[9], (RoboTextView) objArr[17], (EditText) objArr[5], (EditText) objArr[2], (Guideline) objArr[13], (Guideline) objArr[12], (ImageView) objArr[19], (ImageView) objArr[7], (LinearLayout) objArr[24], (EMIDetailView) objArr[26], (ConstraintLayout) objArr[11], (TextView) objArr[27], (TextView) objArr[18], (RoboTextView) objArr[4], (RoboTextView) objArr[25], (RoboTextView) objArr[16], (RoboTextView) objArr[21], (RoboTextView) objArr[6], (RoboTextView) objArr[3], (RoboTextView) objArr[1], (RoboTextView) objArr[10], (View) objArr[23], (View) objArr[20], (View) objArr[15], (View) objArr[22], (View) objArr[14]);
        this.mDirtyFlags = -1L;
        this.cbSaveCard.setTag(null);
        this.coFTKnowMore.setTag(null);
        this.etCvv.setTag(null);
        this.etExpiryValidity.setTag(null);
        this.ivCvvHelp.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.mboundView0 = nestedScrollView;
        nestedScrollView.setTag(null);
        this.tvCvv.setTag(null);
        this.tvErrorCvvMessage.setTag(null);
        this.tvErrorExpiryMessage.setTag(null);
        this.tvExpiry.setTag(null);
        this.tvLowSuccessRate.setTag(null);
        setRootTag(view);
        this.mCallback2 = new OnClickListener(this, 1);
        this.mCallback3 = new OnCheckedChangeListener(this, 2);
        invalidateAll();
    }
}
