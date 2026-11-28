package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.EMIDetailView;
import net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOfferSavedCardViewModel;
import net.one97.paytm.nativesdk.widget.CustomRadioButton;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedCardBankOfferBindingImpl extends SavedCardBankOfferBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final ConstraintLayout mboundView7;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cardLayout, 8);
        sparseIntArray.put(R.id.tvPromotion, 9);
        sparseIntArray.put(R.id.ivSavedCard, 10);
        sparseIntArray.put(R.id.ivBankIconSavedCard, 11);
        sparseIntArray.put(R.id.tvCoFTNote, 12);
        sparseIntArray.put(R.id.tv_note_text_or, 13);
        sparseIntArray.put(R.id.lt_coft_demo_bank_offer, 14);
        sparseIntArray.put(R.id.tv_cvv_less_payment_title, 15);
        sparseIntArray.put(R.id.iv_secure_icon_cvv, 16);
        sparseIntArray.put(R.id.tv_do_not_require_cvv, 17);
        sparseIntArray.put(R.id.cvvLessKnowMore, 18);
        sparseIntArray.put(R.id.emiAvailableLayout, 19);
        sparseIntArray.put(R.id.tv_emi_availbale, 20);
        sparseIntArray.put(R.id.emiPlanInfoView, 21);
        sparseIntArray.put(R.id.cvv_layout, 22);
        sparseIntArray.put(R.id.etCvv, 23);
        sparseIntArray.put(R.id.cvvErrMsg, 24);
        sparseIntArray.put(R.id.tv_promo_message, 25);
        sparseIntArray.put(R.id.tvCFNoteOrFlow, 26);
        sparseIntArray.put(R.id.cbCoFTConsent, 27);
        sparseIntArray.put(R.id.tvCoFTCheckbox, 28);
        sparseIntArray.put(R.id.coFTKnowMore, 29);
    }

    public SavedCardBankOfferBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 30, sIncludes, sViewsWithIds));
    }

    private boolean onChangeSaveCardModel(BankOfferSavedCardViewModel bankOfferSavedCardViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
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
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeSaveCardModelCoFTVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeSaveCardModelLowSuccess(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        int i11;
        int i12;
        String str;
        String str2;
        String str3;
        int i13;
        String str4;
        String str5;
        int i14;
        int i15;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        BankOfferSavedCardViewModel bankOfferSavedCardViewModel = this.mSaveCardModel;
        if ((63 & j10) != 0) {
            if ((j10 & 36) == 0 || bankOfferSavedCardViewModel == null) {
                j11 = 52;
                str4 = null;
                str = null;
                str5 = null;
            } else {
                str = bankOfferSavedCardViewModel.cardTypeName;
                str4 = bankOfferSavedCardViewModel.bankName;
                j11 = 52;
                str5 = bankOfferSavedCardViewModel.cardNumber;
            }
            if ((j10 & 37) == 0) {
                i14 = 0;
            } else {
                ObservableInt observableInt3 = bankOfferSavedCardViewModel != null ? bankOfferSavedCardViewModel.coFTVisibility : null;
                updateRegistration(0, observableInt3);
                if (observableInt3 != null) {
                    i14 = observableInt3.get();
                } else {
                    i14 = 0;
                }
            }
            if ((j10 & 38) != 0) {
                ObservableInt observableInt4 = bankOfferSavedCardViewModel != null ? bankOfferSavedCardViewModel.coFTNoteVisibility : null;
                j12 = 44;
                updateRegistration(1, observableInt4);
                i15 = observableInt4 != null ? observableInt4.get() : 0;
                if ((j10 & j12) == 0) {
                    i13 = 0;
                } else {
                    if (bankOfferSavedCardViewModel != null) {
                        observableInt2 = bankOfferSavedCardViewModel.lowSuccess;
                    } else {
                        observableInt2 = null;
                    }
                    updateRegistration(3, observableInt2);
                    if (observableInt2 != null) {
                        i13 = observableInt2.get();
                    } else {
                        i13 = 0;
                    }
                }
                if ((j10 & j11) == 0) {
                    i10 = i15;
                    i11 = i14;
                    str3 = str5;
                    str2 = str4;
                    i12 = 0;
                } else {
                    if (bankOfferSavedCardViewModel != null) {
                        observableInt = bankOfferSavedCardViewModel.coFTDetailVisibility;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(4, observableInt);
                    if (observableInt != null) {
                        String str6 = str4;
                        i12 = observableInt.get();
                        i10 = i15;
                        i11 = i14;
                        str3 = str5;
                        str2 = str6;
                    } else {
                        i10 = i15;
                        i11 = i14;
                        str3 = str5;
                        str2 = str4;
                        i12 = 0;
                    }
                }
            } else {
                j12 = 44;
            }
            if ((j10 & j12) == 0) {
                i13 = 0;
            } else {
                if (bankOfferSavedCardViewModel != null) {
                    observableInt2 = bankOfferSavedCardViewModel.lowSuccess;
                } else {
                    observableInt2 = null;
                }
                updateRegistration(3, observableInt2);
                if (observableInt2 != null) {
                    i13 = observableInt2.get();
                } else {
                    i13 = 0;
                }
            }
            if ((j10 & j11) == 0) {
                i10 = i15;
                i11 = i14;
                str3 = str5;
                str2 = str4;
                i12 = 0;
            } else {
                if (bankOfferSavedCardViewModel != null) {
                    observableInt = bankOfferSavedCardViewModel.coFTDetailVisibility;
                } else {
                    observableInt = null;
                }
                updateRegistration(4, observableInt);
                if (observableInt != null) {
                    String str7 = str4;
                    i12 = observableInt.get();
                    i10 = i15;
                    i11 = i14;
                    str3 = str5;
                    str2 = str7;
                } else {
                    i10 = i15;
                    i11 = i14;
                    str3 = str5;
                    str2 = str4;
                    i12 = 0;
                }
            }
        } else {
            j11 = 52;
            j12 = 44;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            str = null;
            str2 = null;
            str3 = null;
            i13 = 0;
        }
        if ((37 & j10) != 0) {
            this.coFTBox.setVisibility(i11);
        }
        if ((j10 & 38) != 0) {
            this.coFTNote.setVisibility(i10);
        }
        if ((j10 & j11) != 0) {
            this.mboundView7.setVisibility(i12);
        }
        if ((j10 & 36) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.rbCardType, str);
            cozkde5.XbU7b.osx7Pl0E(this.tvBankName, str2);
            cozkde5.XbU7b.osx7Pl0E(this.tvCardNumber, str3);
        }
        if ((j10 & j12) != 0) {
            this.textViewLowSuccess.setVisibility(i13);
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
            this.mDirtyFlags = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeSaveCardModelCoFTVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 1) {
            return onChangeSaveCardModelCoFTNoteVisibility((ObservableInt) obj, i11);
        }
        if (i10 == 2) {
            return onChangeSaveCardModel((BankOfferSavedCardViewModel) obj, i11);
        }
        if (i10 == 3) {
            return onChangeSaveCardModelLowSuccess((ObservableInt) obj, i11);
        }
        if (i10 != 4) {
            return false;
        }
        return onChangeSaveCardModelCoFTDetailVisibility((ObservableInt) obj, i11);
    }

    @Override // net.one97.paytm.nativesdk.databinding.SavedCardBankOfferBinding
    public void setSaveCardModel(BankOfferSavedCardViewModel bankOfferSavedCardViewModel) {
        updateRegistration(2, bankOfferSavedCardViewModel);
        this.mSaveCardModel = bankOfferSavedCardViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.saveCardModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.saveCardModel != i10) {
            return false;
        }
        setSaveCardModel((BankOfferSavedCardViewModel) obj);
        return true;
    }

    private SavedCardBankOfferBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 5, (ConstraintLayout) objArr[8], (CheckBox) objArr[27], (RoboTextView) objArr[4], (TextView) objArr[29], (FrameLayout) objArr[5], (RoboTextView) objArr[24], (LinearLayout) objArr[22], (TextView) objArr[18], (RelativeLayout) objArr[19], (EMIDetailView) objArr[21], (EditText) objArr[23], (ImageView) objArr[11], (ImageView) objArr[10], (ImageView) objArr[16], (ConstraintLayout) objArr[14], (CustomRadioButton) objArr[1], (TextView) objArr[6], (RoboTextView) objArr[2], (TextView) objArr[26], (RoboTextView) objArr[3], (TextView) objArr[28], (RoboTextView) objArr[12], (TextView) objArr[15], (TextView) objArr[17], (RoboTextView) objArr[20], (RoboTextView) objArr[13], (RoboTextView) objArr[25], (TextView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.coFTBox.setTag(null);
        this.coFTNote.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[7];
        this.mboundView7 = constraintLayout;
        constraintLayout.setTag(null);
        this.rbCardType.setTag(null);
        this.textViewLowSuccess.setTag(null);
        this.tvBankName.setTag(null);
        this.tvCardNumber.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
