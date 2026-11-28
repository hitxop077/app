package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel;
import net.one97.paytm.nativesdk.widget.CardNumberEditText;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class EmiLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout containerBankList;
    public final LinearLayout emiRoot;
    public final LinearLayout emiView;
    public final CardNumberEditText etCardNumber;
    public final FrameLayout flAllListNbContainerEmi;
    public final Guideline glNewCardInput;
    public final ImageView imgCardCross;
    public final ImageView ivBankIconZest;
    public final ImageView ivBankList;
    public final ImageView ivCardLogo;
    public final ImageView ivNewCardInput;
    public final ImageView ivSavedCardInput;
    protected EmiViewModel mEmiViewModel;
    public final FrameLayout majorBankListFragmentContainer;
    public final ConstraintLayout newCardInputContainer;
    public final RecyclerView savedCardList;
    public final ConstraintLayout savedCardListContainer;
    public final TextView tvAddCardTitle;
    public final TextView tvBankListHeading;
    public final TextView tvBankSelectedNameZest;
    public final TextView tvBankSelectedTitleZest;
    public final TextView tvChangeBankZest;
    public final TextView tvConvFeeApplyLabelNewCard;
    public final RadioButton tvEnterCardNumber;
    public final RoboTextView tvErrorCardNumber;
    public final RoboTextView tvLowSuccessRate;
    public final TextView tvSavedCardTitle;
    public final View vBorderBankNameZest;

    public EmiLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, CardNumberEditText cardNumberEditText, FrameLayout frameLayout, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, FrameLayout frameLayout2, ConstraintLayout constraintLayout2, RecyclerView recyclerView, ConstraintLayout constraintLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, RadioButton radioButton, RoboTextView roboTextView, RoboTextView roboTextView2, TextView textView7, View view2) {
        super(obj, view, i10);
        this.containerBankList = constraintLayout;
        this.emiRoot = linearLayout;
        this.emiView = linearLayout2;
        this.etCardNumber = cardNumberEditText;
        this.flAllListNbContainerEmi = frameLayout;
        this.glNewCardInput = guideline;
        this.imgCardCross = imageView;
        this.ivBankIconZest = imageView2;
        this.ivBankList = imageView3;
        this.ivCardLogo = imageView4;
        this.ivNewCardInput = imageView5;
        this.ivSavedCardInput = imageView6;
        this.majorBankListFragmentContainer = frameLayout2;
        this.newCardInputContainer = constraintLayout2;
        this.savedCardList = recyclerView;
        this.savedCardListContainer = constraintLayout3;
        this.tvAddCardTitle = textView;
        this.tvBankListHeading = textView2;
        this.tvBankSelectedNameZest = textView3;
        this.tvBankSelectedTitleZest = textView4;
        this.tvChangeBankZest = textView5;
        this.tvConvFeeApplyLabelNewCard = textView6;
        this.tvEnterCardNumber = radioButton;
        this.tvErrorCardNumber = roboTextView;
        this.tvLowSuccessRate = roboTextView2;
        this.tvSavedCardTitle = textView7;
        this.vBorderBankNameZest = view2;
    }

    public static EmiLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EmiLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public EmiViewModel getEmiViewModel() {
        return this.mEmiViewModel;
    }

    public abstract void setEmiViewModel(EmiViewModel emiViewModel);

    @Deprecated
    public static EmiLayoutBinding bind(View view, Object obj) {
        return (EmiLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.emi_layout);
    }

    @Deprecated
    public static EmiLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EmiLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.emi_layout, viewGroup, z10, obj);
    }

    public static EmiLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EmiLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EmiLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.emi_layout, null, false, obj);
    }
}
