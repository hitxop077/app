package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.EMIDetailView;
import net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOfferSavedCardViewModel;
import net.one97.paytm.nativesdk.widget.CustomRadioButton;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SavedCardBankOfferBinding extends VI3TfJlk {
    public final ConstraintLayout cardLayout;
    public final CheckBox cbCoFTConsent;
    public final RoboTextView coFTBox;
    public final TextView coFTKnowMore;
    public final FrameLayout coFTNote;
    public final RoboTextView cvvErrMsg;
    public final LinearLayout cvvLayout;
    public final TextView cvvLessKnowMore;
    public final RelativeLayout emiAvailableLayout;
    public final EMIDetailView emiPlanInfoView;
    public final EditText etCvv;
    public final ImageView ivBankIconSavedCard;
    public final ImageView ivSavedCard;
    public final ImageView ivSecureIconCvv;
    public final ConstraintLayout ltCoftDemoBankOffer;
    protected BankOfferSavedCardViewModel mSaveCardModel;
    public final CustomRadioButton rbCardType;
    public final TextView textViewLowSuccess;
    public final RoboTextView tvBankName;
    public final TextView tvCFNoteOrFlow;
    public final RoboTextView tvCardNumber;
    public final TextView tvCoFTCheckbox;
    public final RoboTextView tvCoFTNote;
    public final TextView tvCvvLessPaymentTitle;
    public final TextView tvDoNotRequireCvv;
    public final RoboTextView tvEmiAvailbale;
    public final RoboTextView tvNoteTextOr;
    public final RoboTextView tvPromoMessage;
    public final TextView tvPromotion;

    public SavedCardBankOfferBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, CheckBox checkBox, RoboTextView roboTextView, TextView textView, FrameLayout frameLayout, RoboTextView roboTextView2, LinearLayout linearLayout, TextView textView2, RelativeLayout relativeLayout, EMIDetailView eMIDetailView, EditText editText, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout2, CustomRadioButton customRadioButton, TextView textView3, RoboTextView roboTextView3, TextView textView4, RoboTextView roboTextView4, TextView textView5, RoboTextView roboTextView5, TextView textView6, TextView textView7, RoboTextView roboTextView6, RoboTextView roboTextView7, RoboTextView roboTextView8, TextView textView8) {
        super(obj, view, i10);
        this.cardLayout = constraintLayout;
        this.cbCoFTConsent = checkBox;
        this.coFTBox = roboTextView;
        this.coFTKnowMore = textView;
        this.coFTNote = frameLayout;
        this.cvvErrMsg = roboTextView2;
        this.cvvLayout = linearLayout;
        this.cvvLessKnowMore = textView2;
        this.emiAvailableLayout = relativeLayout;
        this.emiPlanInfoView = eMIDetailView;
        this.etCvv = editText;
        this.ivBankIconSavedCard = imageView;
        this.ivSavedCard = imageView2;
        this.ivSecureIconCvv = imageView3;
        this.ltCoftDemoBankOffer = constraintLayout2;
        this.rbCardType = customRadioButton;
        this.textViewLowSuccess = textView3;
        this.tvBankName = roboTextView3;
        this.tvCFNoteOrFlow = textView4;
        this.tvCardNumber = roboTextView4;
        this.tvCoFTCheckbox = textView5;
        this.tvCoFTNote = roboTextView5;
        this.tvCvvLessPaymentTitle = textView6;
        this.tvDoNotRequireCvv = textView7;
        this.tvEmiAvailbale = roboTextView6;
        this.tvNoteTextOr = roboTextView7;
        this.tvPromoMessage = roboTextView8;
        this.tvPromotion = textView8;
    }

    public static SavedCardBankOfferBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SavedCardBankOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public BankOfferSavedCardViewModel getSaveCardModel() {
        return this.mSaveCardModel;
    }

    public abstract void setSaveCardModel(BankOfferSavedCardViewModel bankOfferSavedCardViewModel);

    @Deprecated
    public static SavedCardBankOfferBinding bind(View view, Object obj) {
        return (SavedCardBankOfferBinding) VI3TfJlk.bind(obj, view, R.layout.saved_card_bank_offer);
    }

    @Deprecated
    public static SavedCardBankOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SavedCardBankOfferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.saved_card_bank_offer, viewGroup, z10, obj);
    }

    public static SavedCardBankOfferBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SavedCardBankOfferBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SavedCardBankOfferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.saved_card_bank_offer, null, false, obj);
    }
}
