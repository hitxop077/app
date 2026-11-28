package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.CvvLessKnowMoreView;
import net.one97.paytm.nativesdk.instruments.savedCard.viewmodel.SavedCardViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SaveCardLayout2BindingImpl extends SaveCardLayout2Binding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView6;
    private final ConstraintLayout mboundView8;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(48);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"emi_detail_container"}, new int[]{9}, new int[]{R.layout.emi_detail_container});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rb_check, 10);
        sparseIntArray.put(R.id.rb_cardType, 11);
        sparseIntArray.put(R.id.tv_promotion, 12);
        sparseIntArray.put(R.id.bank_logo_container_saved_card, 13);
        sparseIntArray.put(R.id.iv_bank_icon_saved_card, 14);
        sparseIntArray.put(R.id.iv_saved_card, 15);
        sparseIntArray.put(R.id.tvLastUsedTag, 16);
        sparseIntArray.put(R.id.tvEmiAvailableInfo, 17);
        sparseIntArray.put(R.id.bioAuthFlow, 18);
        sparseIntArray.put(R.id.tvBioAuthMessage, 19);
        sparseIntArray.put(R.id.bioAuthKnowMore, 20);
        sparseIntArray.put(R.id.tv_cvv_less_text, 21);
        sparseIntArray.put(R.id.lytEmiConvertStrip, 22);
        sparseIntArray.put(R.id.ivEmiStripIcon, 23);
        sparseIntArray.put(R.id.tvEmiConvertText, 24);
        sparseIntArray.put(R.id.tvEmiStripAction, 25);
        sparseIntArray.put(R.id.ivEmiStripCaret, 26);
        sparseIntArray.put(R.id.txv_coft_note, 27);
        sparseIntArray.put(R.id.tv_note_text_savedcard, 28);
        sparseIntArray.put(R.id.lt_cvv_demo, 29);
        sparseIntArray.put(R.id.tvGeneralPayModeInfo, 30);
        sparseIntArray.put(R.id.cvv_layout, 31);
        sparseIntArray.put(R.id.etCvv, 32);
        sparseIntArray.put(R.id.txtErrMsg, 33);
        sparseIntArray.put(R.id.tv_promo_message, 34);
        sparseIntArray.put(R.id.cbCoFTConsent, 35);
        sparseIntArray.put(R.id.tvCoFTCheckbox, 36);
        sparseIntArray.put(R.id.coFTKnowMore, 37);
        sparseIntArray.put(R.id.llUpiCheckbox, 38);
        sparseIntArray.put(R.id.cbUpiCheckbox, 39);
        sparseIntArray.put(R.id.tvUpiCheckbox, 40);
        sparseIntArray.put(R.id.text_view_error, 41);
        sparseIntArray.put(R.id.llChangesAndOfferDetail, 42);
        sparseIntArray.put(R.id.tv_cobranded_card_offer, 43);
        sparseIntArray.put(R.id.tvLimitExhaust, 44);
        sparseIntArray.put(R.id.tvDowntimeMessage, 45);
        sparseIntArray.put(R.id.tvDowntimeSelected, 46);
        sparseIntArray.put(R.id.tv_proceed_deduct_info, 47);
    }

    public SaveCardLayout2BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 48, sIncludes, sViewsWithIds));
    }

    private boolean onChangeLytEmiDetail(EmiDetailContainerBinding emiDetailContainerBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeSaveCardModel(SavedCardViewModel savedCardViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeSaveCardModelBankName(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeSaveCardModelBioAuthVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeSaveCardModelBioIconVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeSaveCardModelCardNumber(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeSaveCardModelCoFTDetailVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeSaveCardModelCoFTNoteVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeSaveCardModelOfferAnimationVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str;
        String str2;
        String str3;
        int i15;
        int i16;
        int i17;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        JQAVH jqavh;
        JQAVH jqavh2;
        ObservableInt observableInt3;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SavedCardViewModel savedCardViewModel = this.mSaveCardModel;
        if ((1527 & j10) != 0) {
            String str4 = ((j10 & 1028) == 0 || savedCardViewModel == null) ? null : savedCardViewModel.cardNumberAnnouncement;
            if ((j10 & 1029) == 0) {
                i15 = 0;
            } else {
                ObservableInt observableInt4 = savedCardViewModel != null ? savedCardViewModel.offerAnimationVisibility : null;
                updateRegistration(0, observableInt4);
                if (observableInt4 != null) {
                    i15 = observableInt4.get();
                } else {
                    i15 = 0;
                }
            }
            if ((j10 & 1030) != 0) {
                ObservableInt observableInt5 = savedCardViewModel != null ? savedCardViewModel.bioIconVisibility : null;
                j12 = 1284;
                updateRegistration(1, observableInt5);
                i16 = observableInt5 != null ? observableInt5.get() : 0;
                if ((j10 & 1044) == 0) {
                    i14 = 0;
                } else {
                    if (savedCardViewModel != null) {
                        observableInt3 = savedCardViewModel.coFTDetailVisibility;
                    } else {
                        observableInt3 = null;
                    }
                    updateRegistration(4, observableInt3);
                    if (observableInt3 != null) {
                        i14 = observableInt3.get();
                    } else {
                        i14 = 0;
                    }
                }
                if ((j10 & 1060) != 0) {
                    if (savedCardViewModel != null) {
                        jqavh2 = savedCardViewModel.bankName;
                    } else {
                        jqavh2 = null;
                    }
                    j13 = 1156;
                    updateRegistration(5, jqavh2);
                    str = jqavh2 != null ? (String) jqavh2.get() : null;
                    if ((j10 & 1092) == 0) {
                        str2 = null;
                    } else {
                        if (savedCardViewModel != null) {
                            jqavh = savedCardViewModel.cardNumber;
                        } else {
                            jqavh = null;
                        }
                        updateRegistration(6, jqavh);
                        if (jqavh != null) {
                            str2 = (String) jqavh.get();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j10 & j13) != 0) {
                        if (savedCardViewModel != null) {
                            observableInt2 = savedCardViewModel.coFTNoteVisibility;
                        } else {
                            observableInt2 = null;
                        }
                        j11 = 1092;
                        updateRegistration(7, observableInt2);
                        i17 = observableInt2 != null ? observableInt2.get() : 0;
                        if ((j10 & j12) == 0) {
                            i10 = i16;
                            i11 = i17;
                            str3 = str4;
                            i13 = i15;
                            i12 = 0;
                        } else {
                            if (savedCardViewModel != null) {
                                observableInt = savedCardViewModel.bioAuthVisibility;
                            } else {
                                observableInt = null;
                            }
                            updateRegistration(8, observableInt);
                            if (observableInt != null) {
                                int i18 = i15;
                                i12 = observableInt.get();
                                i10 = i16;
                                i11 = i17;
                                str3 = str4;
                                i13 = i18;
                            } else {
                                i10 = i16;
                                i11 = i17;
                                str3 = str4;
                                i13 = i15;
                                i12 = 0;
                            }
                        }
                    } else {
                        j11 = 1092;
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i15;
                        i12 = 0;
                    } else {
                        if (savedCardViewModel != null) {
                            observableInt = savedCardViewModel.bioAuthVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(8, observableInt);
                        if (observableInt != null) {
                            int i19 = i15;
                            i12 = observableInt.get();
                            i10 = i16;
                            i11 = i17;
                            str3 = str4;
                            i13 = i19;
                        } else {
                            i10 = i16;
                            i11 = i17;
                            str3 = str4;
                            i13 = i15;
                            i12 = 0;
                        }
                    }
                } else {
                    j13 = 1156;
                }
                if ((j10 & 1092) == 0) {
                    str2 = null;
                } else {
                    if (savedCardViewModel != null) {
                        jqavh = savedCardViewModel.cardNumber;
                    } else {
                        jqavh = null;
                    }
                    updateRegistration(6, jqavh);
                    if (jqavh != null) {
                        str2 = (String) jqavh.get();
                    } else {
                        str2 = null;
                    }
                }
                if ((j10 & j13) != 0) {
                    if (savedCardViewModel != null) {
                        observableInt2 = savedCardViewModel.coFTNoteVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    j11 = 1092;
                    updateRegistration(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i15;
                        i12 = 0;
                    } else {
                        if (savedCardViewModel != null) {
                            observableInt = savedCardViewModel.bioAuthVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(8, observableInt);
                        if (observableInt != null) {
                            int i110 = i15;
                            i12 = observableInt.get();
                            i10 = i16;
                            i11 = i17;
                            str3 = str4;
                            i13 = i110;
                        } else {
                            i10 = i16;
                            i11 = i17;
                            str3 = str4;
                            i13 = i15;
                            i12 = 0;
                        }
                    }
                } else {
                    j11 = 1092;
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    i11 = i17;
                    str3 = str4;
                    i13 = i15;
                    i12 = 0;
                } else {
                    if (savedCardViewModel != null) {
                        observableInt = savedCardViewModel.bioAuthVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(8, observableInt);
                    if (observableInt != null) {
                        int i111 = i15;
                        i12 = observableInt.get();
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i111;
                    } else {
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i15;
                        i12 = 0;
                    }
                }
            } else {
                j12 = 1284;
            }
            if ((j10 & 1044) == 0) {
                i14 = 0;
            } else {
                if (savedCardViewModel != null) {
                    observableInt3 = savedCardViewModel.coFTDetailVisibility;
                } else {
                    observableInt3 = null;
                }
                updateRegistration(4, observableInt3);
                if (observableInt3 != null) {
                    i14 = observableInt3.get();
                } else {
                    i14 = 0;
                }
            }
            if ((j10 & 1060) != 0) {
                if (savedCardViewModel != null) {
                    jqavh2 = savedCardViewModel.bankName;
                } else {
                    jqavh2 = null;
                }
                j13 = 1156;
                updateRegistration(5, jqavh2);
                if (jqavh2 != null) {
                }
                if ((j10 & 1092) == 0) {
                    str2 = null;
                } else {
                    if (savedCardViewModel != null) {
                        jqavh = savedCardViewModel.cardNumber;
                    } else {
                        jqavh = null;
                    }
                    updateRegistration(6, jqavh);
                    if (jqavh != null) {
                        str2 = (String) jqavh.get();
                    } else {
                        str2 = null;
                    }
                }
                if ((j10 & j13) != 0) {
                    if (savedCardViewModel != null) {
                        observableInt2 = savedCardViewModel.coFTNoteVisibility;
                    } else {
                        observableInt2 = null;
                    }
                    j11 = 1092;
                    updateRegistration(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j12) == 0) {
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i15;
                        i12 = 0;
                    } else {
                        if (savedCardViewModel != null) {
                            observableInt = savedCardViewModel.bioAuthVisibility;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(8, observableInt);
                        if (observableInt != null) {
                            int i112 = i15;
                            i12 = observableInt.get();
                            i10 = i16;
                            i11 = i17;
                            str3 = str4;
                            i13 = i112;
                        } else {
                            i10 = i16;
                            i11 = i17;
                            str3 = str4;
                            i13 = i15;
                            i12 = 0;
                        }
                    }
                } else {
                    j11 = 1092;
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    i11 = i17;
                    str3 = str4;
                    i13 = i15;
                    i12 = 0;
                } else {
                    if (savedCardViewModel != null) {
                        observableInt = savedCardViewModel.bioAuthVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(8, observableInt);
                    if (observableInt != null) {
                        int i113 = i15;
                        i12 = observableInt.get();
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i113;
                    } else {
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i15;
                        i12 = 0;
                    }
                }
            } else {
                j13 = 1156;
            }
            if ((j10 & 1092) == 0) {
                str2 = null;
            } else {
                if (savedCardViewModel != null) {
                    jqavh = savedCardViewModel.cardNumber;
                } else {
                    jqavh = null;
                }
                updateRegistration(6, jqavh);
                if (jqavh != null) {
                    str2 = (String) jqavh.get();
                } else {
                    str2 = null;
                }
            }
            if ((j10 & j13) != 0) {
                if (savedCardViewModel != null) {
                    observableInt2 = savedCardViewModel.coFTNoteVisibility;
                } else {
                    observableInt2 = null;
                }
                j11 = 1092;
                updateRegistration(7, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j10 & j12) == 0) {
                    i10 = i16;
                    i11 = i17;
                    str3 = str4;
                    i13 = i15;
                    i12 = 0;
                } else {
                    if (savedCardViewModel != null) {
                        observableInt = savedCardViewModel.bioAuthVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(8, observableInt);
                    if (observableInt != null) {
                        int i114 = i15;
                        i12 = observableInt.get();
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i114;
                    } else {
                        i10 = i16;
                        i11 = i17;
                        str3 = str4;
                        i13 = i15;
                        i12 = 0;
                    }
                }
            } else {
                j11 = 1092;
            }
            if ((j10 & j12) == 0) {
                i10 = i16;
                i11 = i17;
                str3 = str4;
                i13 = i15;
                i12 = 0;
            } else {
                if (savedCardViewModel != null) {
                    observableInt = savedCardViewModel.bioAuthVisibility;
                } else {
                    observableInt = null;
                }
                updateRegistration(8, observableInt);
                if (observableInt != null) {
                    int i115 = i15;
                    i12 = observableInt.get();
                    i10 = i16;
                    i11 = i17;
                    str3 = str4;
                    i13 = i115;
                } else {
                    i10 = i16;
                    i11 = i17;
                    str3 = str4;
                    i13 = i15;
                    i12 = 0;
                }
            }
        } else {
            j11 = 1092;
            j12 = 1284;
            j13 = 1156;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            str = null;
            str2 = null;
            str3 = null;
        }
        if ((j10 & j13) != 0) {
            this.coFTNote.setVisibility(i11);
        }
        if ((j10 & 1030) != 0) {
            this.ivBioAuth.setVisibility(i10);
        }
        if ((j10 & j12) != 0) {
            this.mboundView6.setVisibility(i12);
        }
        if ((j10 & 1044) != 0) {
            this.mboundView8.setVisibility(i14);
        }
        if ((j10 & 1029) != 0) {
            this.offerLottieAnimation.setVisibility(i13);
        }
        if ((j10 & 1060) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvBankName, str);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvCardNumber, str2);
        }
        if ((j10 & 1028) != 0 && VI3TfJlk.getBuildSdkInt() >= 4) {
            this.tvCardNumber.setContentDescription(str3);
        }
        VI3TfJlk.executeBindingsOn(this.lytEmiDetail);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.lytEmiDetail.hasPendingBindings();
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
        this.lytEmiDetail.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeSaveCardModelOfferAnimationVisibility((ObservableInt) obj, i11);
            case 1:
                return onChangeSaveCardModelBioIconVisibility((ObservableInt) obj, i11);
            case 2:
                return onChangeSaveCardModel((SavedCardViewModel) obj, i11);
            case 3:
                return onChangeLytEmiDetail((EmiDetailContainerBinding) obj, i11);
            case 4:
                return onChangeSaveCardModelCoFTDetailVisibility((ObservableInt) obj, i11);
            case 5:
                return onChangeSaveCardModelBankName((JQAVH) obj, i11);
            case 6:
                return onChangeSaveCardModelCardNumber((JQAVH) obj, i11);
            case 7:
                return onChangeSaveCardModelCoFTNoteVisibility((ObservableInt) obj, i11);
            case 8:
                return onChangeSaveCardModelBioAuthVisibility((ObservableInt) obj, i11);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.lytEmiDetail.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.paytm.nativesdk.databinding.SaveCardLayout2Binding
    public void setSaveCardModel(SavedCardViewModel savedCardViewModel) {
        updateRegistration(2, savedCardViewModel);
        this.mSaveCardModel = savedCardViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.saveCardModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.saveCardModel == i10) {
            setSaveCardModel((SavedCardViewModel) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((View) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.SaveCardLayout2Binding
    public void setView(View view) {
        this.mView = view;
    }

    private SaveCardLayout2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 9, (FrameLayout) objArr[13], (Flow) objArr[18], (TextView) objArr[20], (CheckBox) objArr[35], (CheckBox) objArr[39], (TextView) objArr[37], (FrameLayout) objArr[7], (LinearLayout) objArr[31], (EditText) objArr[32], (ImageView) objArr[14], (ImageView) objArr[4], (ImageView) objArr[26], (ImageView) objArr[23], (ImageView) objArr[15], (ChargesAndOfferDetailView) objArr[42], (LinearLayout) objArr[38], (CvvLessKnowMoreView) objArr[29], (LinearLayout) objArr[22], (EmiDetailContainerBinding) objArr[9], (ImageView) objArr[5], (RoboTextView) objArr[11], (RadioButton) objArr[10], (LinearLayout) objArr[0], (LinearLayout) objArr[1], (TextView) objArr[41], (RoboTextView) objArr[2], (TextView) objArr[19], (RoboTextView) objArr[3], (TextView) objArr[36], (TextView) objArr[43], (RoboTextView) objArr[21], (TextView) objArr[45], (TextView) objArr[46], (RoboTextView) objArr[17], (RoboTextView) objArr[24], (RoboTextView) objArr[25], (RoboTextView) objArr[30], (TextView) objArr[16], (TextView) objArr[44], (RoboTextView) objArr[28], (TextView) objArr[47], (RoboTextView) objArr[34], (TextView) objArr[12], (TextView) objArr[40], (RoboTextView) objArr[33], (RoboTextView) objArr[27]);
        this.mDirtyFlags = -1L;
        this.coFTNote.setTag(null);
        this.ivBioAuth.setTag(null);
        setContainedBinding(this.lytEmiDetail);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[6];
        this.mboundView6 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[8];
        this.mboundView8 = constraintLayout2;
        constraintLayout2.setTag(null);
        this.offerLottieAnimation.setTag(null);
        this.savedCardLayoutId.setTag(null);
        this.savedTopLayout.setTag(null);
        this.tvBankName.setTag(null);
        this.tvCardNumber.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
