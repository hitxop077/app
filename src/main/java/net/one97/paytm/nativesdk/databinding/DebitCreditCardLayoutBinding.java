package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.DebitCreditCardViewModel;
import net.one97.paytm.nativesdk.widget.CardNumberEditText;
import net.one97.paytm.nativesdk.widget.RoboTextView;
import net.one97.paytm.nativesdk.widget.maskedittext.MaskedEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DebitCreditCardLayoutBinding extends VI3TfJlk {
    public final Barrier cardHeaderBottomBarrier;
    public final FrameLayout cardShortcutNote;
    public final ConstraintLayout cardViewInnerLayout;
    public final ConstraintLayout cardViewOuterLayout;
    public final CheckBox cbSaveCard;
    public final CheckBox cbUpiCheckbox;
    public final FeesAndDiscountBottomView cfAndOfferDetail;
    public final TextView coFTKnowMore;
    public final CardNumberEditText etCardNumber;
    public final EditText etCvv;
    public final EditText etExpiryValidity;
    public final RoboTextView etLastFour;
    public final MaskedEditText etMask;
    public final ImageView ivCardLogo;
    public final ImageView ivCross;
    public final ImageView ivCvvHelp;
    public final ImageView ivOptionItemLogo;
    public final ImageView ivRightArrow;
    public final LinearLayout llCardNumber;
    public final ChargesAndOfferDetailView llChangesAndOfferDetail;
    public final LinearLayout llCvv;
    public final TextView llSublogo;
    public final LinearLayout llUpiCheckbox;
    public final EmiDetailContainerBinding lytEmiDetail;
    protected DebitCreditCardViewModel mDebitCardModel;
    protected View mView;
    public final FrameLayout newCardCrossContainer;
    public final RoboTextView tvCardShortcutNote;
    public final RoboTextView tvCvv;
    public final TextView tvDowntimeMessage;
    public final RoboTextView tvEnterCardNumber;
    public final RoboTextView tvErrorCardMessage;
    public final RoboTextView tvErrorCardNumber;
    public final RoboTextView tvErrorCvvMessage;
    public final RoboTextView tvErrorExpiryMessage;
    public final RoboTextView tvExpiry;
    public final TextView tvGeneralPayModeInfo;
    public final TextView tvLimitExhaust;
    public final RoboTextView tvOfferTitle;
    public final TextView tvOptionItemPrimaryInfo;
    public final TextView tvProceedDeductInfo;
    public final RoboTextView tvPromoMessage;
    public final TextView tvUpiCheckbox;
    public final UpiEncouragementStripBinding upiPayOption;
    public final ConstraintLayout vNewCardBorder;

    public DebitCreditCardLayoutBinding(Object obj, View view, int i10, Barrier barrier, FrameLayout frameLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CheckBox checkBox, CheckBox checkBox2, FeesAndDiscountBottomView feesAndDiscountBottomView, TextView textView, CardNumberEditText cardNumberEditText, EditText editText, EditText editText2, RoboTextView roboTextView, MaskedEditText maskedEditText, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, ChargesAndOfferDetailView chargesAndOfferDetailView, LinearLayout linearLayout2, TextView textView2, LinearLayout linearLayout3, EmiDetailContainerBinding emiDetailContainerBinding, FrameLayout frameLayout2, RoboTextView roboTextView2, RoboTextView roboTextView3, TextView textView3, RoboTextView roboTextView4, RoboTextView roboTextView5, RoboTextView roboTextView6, RoboTextView roboTextView7, RoboTextView roboTextView8, RoboTextView roboTextView9, TextView textView4, TextView textView5, RoboTextView roboTextView10, TextView textView6, TextView textView7, RoboTextView roboTextView11, TextView textView8, UpiEncouragementStripBinding upiEncouragementStripBinding, ConstraintLayout constraintLayout3) {
        super(obj, view, i10);
        this.cardHeaderBottomBarrier = barrier;
        this.cardShortcutNote = frameLayout;
        this.cardViewInnerLayout = constraintLayout;
        this.cardViewOuterLayout = constraintLayout2;
        this.cbSaveCard = checkBox;
        this.cbUpiCheckbox = checkBox2;
        this.cfAndOfferDetail = feesAndDiscountBottomView;
        this.coFTKnowMore = textView;
        this.etCardNumber = cardNumberEditText;
        this.etCvv = editText;
        this.etExpiryValidity = editText2;
        this.etLastFour = roboTextView;
        this.etMask = maskedEditText;
        this.ivCardLogo = imageView;
        this.ivCross = imageView2;
        this.ivCvvHelp = imageView3;
        this.ivOptionItemLogo = imageView4;
        this.ivRightArrow = imageView5;
        this.llCardNumber = linearLayout;
        this.llChangesAndOfferDetail = chargesAndOfferDetailView;
        this.llCvv = linearLayout2;
        this.llSublogo = textView2;
        this.llUpiCheckbox = linearLayout3;
        this.lytEmiDetail = emiDetailContainerBinding;
        this.newCardCrossContainer = frameLayout2;
        this.tvCardShortcutNote = roboTextView2;
        this.tvCvv = roboTextView3;
        this.tvDowntimeMessage = textView3;
        this.tvEnterCardNumber = roboTextView4;
        this.tvErrorCardMessage = roboTextView5;
        this.tvErrorCardNumber = roboTextView6;
        this.tvErrorCvvMessage = roboTextView7;
        this.tvErrorExpiryMessage = roboTextView8;
        this.tvExpiry = roboTextView9;
        this.tvGeneralPayModeInfo = textView4;
        this.tvLimitExhaust = textView5;
        this.tvOfferTitle = roboTextView10;
        this.tvOptionItemPrimaryInfo = textView6;
        this.tvProceedDeductInfo = textView7;
        this.tvPromoMessage = roboTextView11;
        this.tvUpiCheckbox = textView8;
        this.upiPayOption = upiEncouragementStripBinding;
        this.vNewCardBorder = constraintLayout3;
    }

    public static DebitCreditCardLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DebitCreditCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public DebitCreditCardViewModel getDebitCardModel() {
        return this.mDebitCardModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setDebitCardModel(DebitCreditCardViewModel debitCreditCardViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static DebitCreditCardLayoutBinding bind(View view, Object obj) {
        return (DebitCreditCardLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.debit_credit_card_layout);
    }

    @Deprecated
    public static DebitCreditCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DebitCreditCardLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.debit_credit_card_layout, viewGroup, z10, obj);
    }

    public static DebitCreditCardLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DebitCreditCardLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DebitCreditCardLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.debit_credit_card_layout, null, false, obj);
    }
}
