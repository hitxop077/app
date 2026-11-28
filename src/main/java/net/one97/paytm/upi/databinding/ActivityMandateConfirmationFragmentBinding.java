package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import net.one97.paytm.pluginupi.common.widget.UpiPluginShimmerFrameLayout;
import net.one97.paytm.upi.common.util.UpiCircularImageView;
import net.one97.paytm.upi.transaction.common.CustomAmountTextInputEditText;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMandateConfirmationFragmentBinding extends androidx.databinding.VI3TfJlk {
    public final ConstraintLayout ExpandedView;
    public final CustomAmountTextInputEditText amountEditTextView;
    public final TextView amountErrorTextView;
    public final TextView amountInWordsTextView;
    public final ImageView backArrow;
    public final TextView btProceed;
    public final ConstraintLayout collapseView;
    public final LottieAnimationView confirmBtnLoader;
    public final TextView confirmPaymentText;
    public final View divider;
    public final View divider2;
    public final View divider4;
    public final UpiPluginShimmerFrameLayout dummyPayeeLogoShimmer;
    public final UpiPluginShimmerFrameLayout dummyPayeeNameShimmer;
    public final ConstraintLayout expandedViewLayout;
    public final Guideline guideline4;
    public final ImageView icArrowCollapse;
    public final ImageView icArrowExpand;
    public final TextView initialsTv;
    public final ShapeableImageView ivSelectedBankIcon;
    public final ConstraintLayout lyAmountContainer;
    public final ConstraintLayout lyTopBar;
    protected Go.AAnYcst mBottomBankUIModel;
    protected Go.LNd998w mUiData;
    protected MandateConfirmationViewModel mViewModel;
    public final ZKBAd noBankSupportedLayout;
    public final MaterialCardView payButtonCardView;
    public final UpiCircularImageView payeeLogo;
    public final TextView payeeName;
    public final TextView payeeUpiId;
    public final ConstraintLayout proceedButton;
    public final ConstraintLayout proceedButtonLayout;
    public final RecyclerView rvBankAccountList;
    public final TextView tvCheckBalance;
    public final TextView tvError;
    public final TextView tvFrom;
    public final TextView tvHeadingExpandView;
    public final TextView tvRupee;
    public final TextView tvSelectedAccount;
    public final TextView tvViewDetail;
    public final LottieAnimationView upiProgressBar;

    public ActivityMandateConfirmationFragmentBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, CustomAmountTextInputEditText customAmountTextInputEditText, TextView textView, TextView textView2, ImageView imageView, TextView textView3, ConstraintLayout constraintLayout2, LottieAnimationView lottieAnimationView, TextView textView4, View view2, View view3, View view4, UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout, UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout2, ConstraintLayout constraintLayout3, Guideline guideline, ImageView imageView2, ImageView imageView3, TextView textView5, ShapeableImageView shapeableImageView, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ZKBAd zKBAd, MaterialCardView materialCardView, UpiCircularImageView upiCircularImageView, TextView textView6, TextView textView7, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, RecyclerView recyclerView, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LottieAnimationView lottieAnimationView2) {
        super(obj, view, i10);
        this.ExpandedView = constraintLayout;
        this.amountEditTextView = customAmountTextInputEditText;
        this.amountErrorTextView = textView;
        this.amountInWordsTextView = textView2;
        this.backArrow = imageView;
        this.btProceed = textView3;
        this.collapseView = constraintLayout2;
        this.confirmBtnLoader = lottieAnimationView;
        this.confirmPaymentText = textView4;
        this.divider = view2;
        this.divider2 = view3;
        this.divider4 = view4;
        this.dummyPayeeLogoShimmer = upiPluginShimmerFrameLayout;
        this.dummyPayeeNameShimmer = upiPluginShimmerFrameLayout2;
        this.expandedViewLayout = constraintLayout3;
        this.guideline4 = guideline;
        this.icArrowCollapse = imageView2;
        this.icArrowExpand = imageView3;
        this.initialsTv = textView5;
        this.ivSelectedBankIcon = shapeableImageView;
        this.lyAmountContainer = constraintLayout4;
        this.lyTopBar = constraintLayout5;
        this.noBankSupportedLayout = zKBAd;
        this.payButtonCardView = materialCardView;
        this.payeeLogo = upiCircularImageView;
        this.payeeName = textView6;
        this.payeeUpiId = textView7;
        this.proceedButton = constraintLayout6;
        this.proceedButtonLayout = constraintLayout7;
        this.rvBankAccountList = recyclerView;
        this.tvCheckBalance = textView8;
        this.tvError = textView9;
        this.tvFrom = textView10;
        this.tvHeadingExpandView = textView11;
        this.tvRupee = textView12;
        this.tvSelectedAccount = textView13;
        this.tvViewDetail = textView14;
        this.upiProgressBar = lottieAnimationView2;
    }

    public static ActivityMandateConfirmationFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityMandateConfirmationFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Go.AAnYcst getBottomBankUIModel() {
        return this.mBottomBankUIModel;
    }

    public Go.LNd998w getUiData() {
        return this.mUiData;
    }

    public MandateConfirmationViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setBottomBankUIModel(Go.AAnYcst aAnYcst);

    public abstract void setUiData(Go.LNd998w lNd998w);

    public abstract void setViewModel(MandateConfirmationViewModel mandateConfirmationViewModel);

    @Deprecated
    public static ActivityMandateConfirmationFragmentBinding bind(View view, Object obj) {
        return (ActivityMandateConfirmationFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.activity_mandate_confirmation_fragment);
    }

    @Deprecated
    public static ActivityMandateConfirmationFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityMandateConfirmationFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.activity_mandate_confirmation_fragment, viewGroup, z10, obj);
    }

    public static ActivityMandateConfirmationFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityMandateConfirmationFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityMandateConfirmationFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.activity_mandate_confirmation_fragment, null, false, obj);
    }
}
