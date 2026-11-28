package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.EMIDetailView;
import net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NewCardBankOffersBinding extends VI3TfJlk {
    public final CheckBox cbSaveCard;
    public final TextView coFTKnowMore;
    public final RoboTextView etCardNumber;
    public final EditText etCvv;
    public final EditText etExpiryValidity;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final ImageView ivCardLogo;
    public final ImageView ivCvvHelp;
    public final LinearLayout linearLayout;
    protected BankOffersNewCardViewModel mDebitCardModel;
    protected View mView;
    public final EMIDetailView newCardEmiPlanInfoView;
    public final ConstraintLayout toplayout;
    public final TextView tvCFNoteOrFlow;
    public final TextView tvCardNumber;
    public final RoboTextView tvCvv;
    public final RoboTextView tvEmiAvailable;
    public final RoboTextView tvEnterCardNumber;
    public final RoboTextView tvErrorCardNumber;
    public final RoboTextView tvErrorCvvMessage;
    public final RoboTextView tvErrorExpiryMessage;
    public final RoboTextView tvExpiry;
    public final RoboTextView tvLowSuccessRate;
    public final View vCvvDivider;
    public final View vDividerCardNumber;
    public final View vDummy;
    public final View vExpiryDivider;
    public final View vNewCardBorder;

    public NewCardBankOffersBinding(Object obj, View view, int i10, CheckBox checkBox, TextView textView, RoboTextView roboTextView, EditText editText, EditText editText2, Guideline guideline, Guideline guideline2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, EMIDetailView eMIDetailView, ConstraintLayout constraintLayout, TextView textView2, TextView textView3, RoboTextView roboTextView2, RoboTextView roboTextView3, RoboTextView roboTextView4, RoboTextView roboTextView5, RoboTextView roboTextView6, RoboTextView roboTextView7, RoboTextView roboTextView8, RoboTextView roboTextView9, View view2, View view3, View view4, View view5, View view6) {
        super(obj, view, i10);
        this.cbSaveCard = checkBox;
        this.coFTKnowMore = textView;
        this.etCardNumber = roboTextView;
        this.etCvv = editText;
        this.etExpiryValidity = editText2;
        this.glEnd = guideline;
        this.glStart = guideline2;
        this.ivCardLogo = imageView;
        this.ivCvvHelp = imageView2;
        this.linearLayout = linearLayout;
        this.newCardEmiPlanInfoView = eMIDetailView;
        this.toplayout = constraintLayout;
        this.tvCFNoteOrFlow = textView2;
        this.tvCardNumber = textView3;
        this.tvCvv = roboTextView2;
        this.tvEmiAvailable = roboTextView3;
        this.tvEnterCardNumber = roboTextView4;
        this.tvErrorCardNumber = roboTextView5;
        this.tvErrorCvvMessage = roboTextView6;
        this.tvErrorExpiryMessage = roboTextView7;
        this.tvExpiry = roboTextView8;
        this.tvLowSuccessRate = roboTextView9;
        this.vCvvDivider = view2;
        this.vDividerCardNumber = view3;
        this.vDummy = view4;
        this.vExpiryDivider = view5;
        this.vNewCardBorder = view6;
    }

    public static NewCardBankOffersBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NewCardBankOffersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public BankOffersNewCardViewModel getDebitCardModel() {
        return this.mDebitCardModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setDebitCardModel(BankOffersNewCardViewModel bankOffersNewCardViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static NewCardBankOffersBinding bind(View view, Object obj) {
        return (NewCardBankOffersBinding) VI3TfJlk.bind(obj, view, R.layout.new_card_bank_offers);
    }

    @Deprecated
    public static NewCardBankOffersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NewCardBankOffersBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.new_card_bank_offers, viewGroup, z10, obj);
    }

    public static NewCardBankOffersBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NewCardBankOffersBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NewCardBankOffersBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.new_card_bank_offers, null, false, obj);
    }
}
