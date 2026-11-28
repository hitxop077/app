package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.CvvLessKnowMoreView;
import net.one97.paytm.nativesdk.instruments.savedCard.viewmodel.SavedCardViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SaveCardLayout2Binding extends VI3TfJlk {
    public final FrameLayout bankLogoContainerSavedCard;
    public final Flow bioAuthFlow;
    public final TextView bioAuthKnowMore;
    public final CheckBox cbCoFTConsent;
    public final CheckBox cbUpiCheckbox;
    public final TextView coFTKnowMore;
    public final FrameLayout coFTNote;
    public final LinearLayout cvvLayout;
    public final EditText etCvv;
    public final ImageView ivBankIconSavedCard;
    public final ImageView ivBioAuth;
    public final ImageView ivEmiStripCaret;
    public final ImageView ivEmiStripIcon;
    public final ImageView ivSavedCard;
    public final ChargesAndOfferDetailView llChangesAndOfferDetail;
    public final LinearLayout llUpiCheckbox;
    public final CvvLessKnowMoreView ltCvvDemo;
    public final LinearLayout lytEmiConvertStrip;
    public final EmiDetailContainerBinding lytEmiDetail;
    protected SavedCardViewModel mSaveCardModel;
    protected View mView;
    public final ImageView offerLottieAnimation;
    public final RoboTextView rbCardType;
    public final RadioButton rbCheck;
    public final LinearLayout savedCardLayoutId;
    public final LinearLayout savedTopLayout;
    public final TextView textViewError;
    public final RoboTextView tvBankName;
    public final TextView tvBioAuthMessage;
    public final RoboTextView tvCardNumber;
    public final TextView tvCoFTCheckbox;
    public final TextView tvCobrandedCardOffer;
    public final RoboTextView tvCvvLessText;
    public final TextView tvDowntimeMessage;
    public final TextView tvDowntimeSelected;
    public final RoboTextView tvEmiAvailableInfo;
    public final RoboTextView tvEmiConvertText;
    public final RoboTextView tvEmiStripAction;
    public final RoboTextView tvGeneralPayModeInfo;
    public final TextView tvLastUsedTag;
    public final TextView tvLimitExhaust;
    public final RoboTextView tvNoteTextSavedcard;
    public final TextView tvProceedDeductInfo;
    public final RoboTextView tvPromoMessage;
    public final TextView tvPromotion;
    public final TextView tvUpiCheckbox;
    public final RoboTextView txtErrMsg;
    public final RoboTextView txvCoftNote;

    public SaveCardLayout2Binding(Object obj, View view, int i10, FrameLayout frameLayout, Flow flow, TextView textView, CheckBox checkBox, CheckBox checkBox2, TextView textView2, FrameLayout frameLayout2, LinearLayout linearLayout, EditText editText, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ChargesAndOfferDetailView chargesAndOfferDetailView, LinearLayout linearLayout2, CvvLessKnowMoreView cvvLessKnowMoreView, LinearLayout linearLayout3, EmiDetailContainerBinding emiDetailContainerBinding, ImageView imageView6, RoboTextView roboTextView, RadioButton radioButton, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView3, RoboTextView roboTextView2, TextView textView4, RoboTextView roboTextView3, TextView textView5, TextView textView6, RoboTextView roboTextView4, TextView textView7, TextView textView8, RoboTextView roboTextView5, RoboTextView roboTextView6, RoboTextView roboTextView7, RoboTextView roboTextView8, TextView textView9, TextView textView10, RoboTextView roboTextView9, TextView textView11, RoboTextView roboTextView10, TextView textView12, TextView textView13, RoboTextView roboTextView11, RoboTextView roboTextView12) {
        super(obj, view, i10);
        this.bankLogoContainerSavedCard = frameLayout;
        this.bioAuthFlow = flow;
        this.bioAuthKnowMore = textView;
        this.cbCoFTConsent = checkBox;
        this.cbUpiCheckbox = checkBox2;
        this.coFTKnowMore = textView2;
        this.coFTNote = frameLayout2;
        this.cvvLayout = linearLayout;
        this.etCvv = editText;
        this.ivBankIconSavedCard = imageView;
        this.ivBioAuth = imageView2;
        this.ivEmiStripCaret = imageView3;
        this.ivEmiStripIcon = imageView4;
        this.ivSavedCard = imageView5;
        this.llChangesAndOfferDetail = chargesAndOfferDetailView;
        this.llUpiCheckbox = linearLayout2;
        this.ltCvvDemo = cvvLessKnowMoreView;
        this.lytEmiConvertStrip = linearLayout3;
        this.lytEmiDetail = emiDetailContainerBinding;
        this.offerLottieAnimation = imageView6;
        this.rbCardType = roboTextView;
        this.rbCheck = radioButton;
        this.savedCardLayoutId = linearLayout4;
        this.savedTopLayout = linearLayout5;
        this.textViewError = textView3;
        this.tvBankName = roboTextView2;
        this.tvBioAuthMessage = textView4;
        this.tvCardNumber = roboTextView3;
        this.tvCoFTCheckbox = textView5;
        this.tvCobrandedCardOffer = textView6;
        this.tvCvvLessText = roboTextView4;
        this.tvDowntimeMessage = textView7;
        this.tvDowntimeSelected = textView8;
        this.tvEmiAvailableInfo = roboTextView5;
        this.tvEmiConvertText = roboTextView6;
        this.tvEmiStripAction = roboTextView7;
        this.tvGeneralPayModeInfo = roboTextView8;
        this.tvLastUsedTag = textView9;
        this.tvLimitExhaust = textView10;
        this.tvNoteTextSavedcard = roboTextView9;
        this.tvProceedDeductInfo = textView11;
        this.tvPromoMessage = roboTextView10;
        this.tvPromotion = textView12;
        this.tvUpiCheckbox = textView13;
        this.txtErrMsg = roboTextView11;
        this.txvCoftNote = roboTextView12;
    }

    public static SaveCardLayout2Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SaveCardLayout2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SavedCardViewModel getSaveCardModel() {
        return this.mSaveCardModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setSaveCardModel(SavedCardViewModel savedCardViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static SaveCardLayout2Binding bind(View view, Object obj) {
        return (SaveCardLayout2Binding) VI3TfJlk.bind(obj, view, R.layout.save_card_layout_2);
    }

    @Deprecated
    public static SaveCardLayout2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SaveCardLayout2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.save_card_layout_2, viewGroup, z10, obj);
    }

    public static SaveCardLayout2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SaveCardLayout2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SaveCardLayout2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.save_card_layout_2, null, false, obj);
    }
}
