package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet;
import net.one97.paytm.nativesdk.instruments.savedCard.view.CvvLessKnowMoreView;
import net.one97.paytm.nativesdk.widget.CustomRadioButton;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ItemSavedCardInEmiBinding extends VI3TfJlk {
    public final FrameLayout bankLogoContainer;
    public final ConstraintLayout ccCardDetails;
    public final FrameLayout cvvExpiryNotRequiredNote;
    public final CvvLessKnowMoreView cvvLessKnowMore;
    public final EmiDetailsBottomSheet emiPlanDetailsView;
    public final ImageView ivArrowIcon;
    public final ImageView ivBankIcon;
    public final ImageView ivSavedCardLogo;
    public final View lineEndLine;
    public final CustomRadioButton rbSavedCardNumber;
    public final TextView tvConvFeeApplyLabel;
    public final RoboTextView tvCvvExpiryNote;
    public final RoboTextView tvCvvLessTextEmi;
    public final RoboTextView tvNote;
    public final RoboTextView tvSavedBankName;
    public final RoboTextView tvSavedCardNumber;
    public final View unselectedCardClickReceiver;

    public ItemSavedCardInEmiBinding(Object obj, View view, int i10, FrameLayout frameLayout, ConstraintLayout constraintLayout, FrameLayout frameLayout2, CvvLessKnowMoreView cvvLessKnowMoreView, EmiDetailsBottomSheet emiDetailsBottomSheet, ImageView imageView, ImageView imageView2, ImageView imageView3, View view2, CustomRadioButton customRadioButton, TextView textView, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, RoboTextView roboTextView4, RoboTextView roboTextView5, View view3) {
        super(obj, view, i10);
        this.bankLogoContainer = frameLayout;
        this.ccCardDetails = constraintLayout;
        this.cvvExpiryNotRequiredNote = frameLayout2;
        this.cvvLessKnowMore = cvvLessKnowMoreView;
        this.emiPlanDetailsView = emiDetailsBottomSheet;
        this.ivArrowIcon = imageView;
        this.ivBankIcon = imageView2;
        this.ivSavedCardLogo = imageView3;
        this.lineEndLine = view2;
        this.rbSavedCardNumber = customRadioButton;
        this.tvConvFeeApplyLabel = textView;
        this.tvCvvExpiryNote = roboTextView;
        this.tvCvvLessTextEmi = roboTextView2;
        this.tvNote = roboTextView3;
        this.tvSavedBankName = roboTextView4;
        this.tvSavedCardNumber = roboTextView5;
        this.unselectedCardClickReceiver = view3;
    }

    public static ItemSavedCardInEmiBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSavedCardInEmiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemSavedCardInEmiBinding bind(View view, Object obj) {
        return (ItemSavedCardInEmiBinding) VI3TfJlk.bind(obj, view, R.layout.item_saved_card_in_emi);
    }

    @Deprecated
    public static ItemSavedCardInEmiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSavedCardInEmiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_saved_card_in_emi, viewGroup, z10, obj);
    }

    public static ItemSavedCardInEmiBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSavedCardInEmiBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSavedCardInEmiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_saved_card_in_emi, null, false, obj);
    }
}
