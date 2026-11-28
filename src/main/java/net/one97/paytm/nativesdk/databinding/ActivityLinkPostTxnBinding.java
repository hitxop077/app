package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ActivityLinkPostTxnBinding extends VI3TfJlk {
    public final View cardBottom1;
    public final View cardBottom2;
    public final ConstraintLayout detailsCard;
    public final ConstraintLayout header;
    public final ConstraintLayout inviteCard;
    public final AppCompatImageView ivBack;
    public final ImageView ivBolt;
    public final ImageView ivCross;
    public final AppCompatImageView ivP2mOrderId;
    public final AppCompatImageView ivProfile;
    public final AppCompatImageView ivStatus;
    public final LottieAnimationView lavSuccess;
    public final LinearLayout llAmount;
    public final LinearLayout llItemDetails;
    public final LinearLayout llP2mOrderId;
    public final ConstraintLayout llPrimaryInfo;
    public final LinearLayout llSecondaryInfo;
    public final ConstraintLayout lytContainerMain;
    public final LinearLayout lytOrderIdFp;
    public final RelativeLayout merchantContainer;
    public final AppCompatImageView paytmLogo;
    public final CardView receiverCard;
    public final TextView redirectionTextView;
    public final LinearLayout redirectionWaitingLayout;
    public final LottieAnimationView redirectionWaitingProgressBar;
    public final CardView rlContactLogo;
    public final NestedScrollView scrollView;
    public final RelativeLayout statusCard;
    public final TextView tvComment;
    public final AppCompatTextView tvContactInitial;
    public final TextView tvCopyFp;
    public final TextView tvCopyTxnId;
    public final TextView tvDetailDate;
    public final TextView tvDetailTxnId;
    public final TextView tvFailedComment;
    public final TextView tvInviteContent;
    public final TextView tvInviteCta;
    public final TextView tvInviteTitle;
    public final TextView tvMerchantName;
    public final TextView tvOrderIdFp;
    public final AppCompatTextView tvP2mOrderId;
    public final TextView tvP2mPaymentConfirmation;
    public final TextView tvPcf;
    public final TextView tvRepeatPayment;
    public final TextView tvShare;
    public final TextView tvTitle;
    public final TextView tvTryAgain;
    public final TextView tvTxnAmount;
    public final TextView tvTxnAmountFraction;
    public final TextView tvTxnDate;
    public final TextView tvTxnStatus;
    public final TextView tvVerifiedName;
    public final View viewDivider;

    public ActivityLinkPostTxnBinding(Object obj, View view, int i10, View view2, View view3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AppCompatImageView appCompatImageView, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, LottieAnimationView lottieAnimationView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ConstraintLayout constraintLayout4, LinearLayout linearLayout4, ConstraintLayout constraintLayout5, LinearLayout linearLayout5, RelativeLayout relativeLayout, AppCompatImageView appCompatImageView5, CardView cardView, TextView textView, LinearLayout linearLayout6, LottieAnimationView lottieAnimationView2, CardView cardView2, NestedScrollView nestedScrollView, RelativeLayout relativeLayout2, TextView textView2, AppCompatTextView appCompatTextView, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, AppCompatTextView appCompatTextView2, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, View view4) {
        super(obj, view, i10);
        this.cardBottom1 = view2;
        this.cardBottom2 = view3;
        this.detailsCard = constraintLayout;
        this.header = constraintLayout2;
        this.inviteCard = constraintLayout3;
        this.ivBack = appCompatImageView;
        this.ivBolt = imageView;
        this.ivCross = imageView2;
        this.ivP2mOrderId = appCompatImageView2;
        this.ivProfile = appCompatImageView3;
        this.ivStatus = appCompatImageView4;
        this.lavSuccess = lottieAnimationView;
        this.llAmount = linearLayout;
        this.llItemDetails = linearLayout2;
        this.llP2mOrderId = linearLayout3;
        this.llPrimaryInfo = constraintLayout4;
        this.llSecondaryInfo = linearLayout4;
        this.lytContainerMain = constraintLayout5;
        this.lytOrderIdFp = linearLayout5;
        this.merchantContainer = relativeLayout;
        this.paytmLogo = appCompatImageView5;
        this.receiverCard = cardView;
        this.redirectionTextView = textView;
        this.redirectionWaitingLayout = linearLayout6;
        this.redirectionWaitingProgressBar = lottieAnimationView2;
        this.rlContactLogo = cardView2;
        this.scrollView = nestedScrollView;
        this.statusCard = relativeLayout2;
        this.tvComment = textView2;
        this.tvContactInitial = appCompatTextView;
        this.tvCopyFp = textView3;
        this.tvCopyTxnId = textView4;
        this.tvDetailDate = textView5;
        this.tvDetailTxnId = textView6;
        this.tvFailedComment = textView7;
        this.tvInviteContent = textView8;
        this.tvInviteCta = textView9;
        this.tvInviteTitle = textView10;
        this.tvMerchantName = textView11;
        this.tvOrderIdFp = textView12;
        this.tvP2mOrderId = appCompatTextView2;
        this.tvP2mPaymentConfirmation = textView13;
        this.tvPcf = textView14;
        this.tvRepeatPayment = textView15;
        this.tvShare = textView16;
        this.tvTitle = textView17;
        this.tvTryAgain = textView18;
        this.tvTxnAmount = textView19;
        this.tvTxnAmountFraction = textView20;
        this.tvTxnDate = textView21;
        this.tvTxnStatus = textView22;
        this.tvVerifiedName = textView23;
        this.viewDivider = view4;
    }

    public static ActivityLinkPostTxnBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityLinkPostTxnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityLinkPostTxnBinding bind(View view, Object obj) {
        return (ActivityLinkPostTxnBinding) VI3TfJlk.bind(obj, view, R.layout.activity_link_post_txn);
    }

    @Deprecated
    public static ActivityLinkPostTxnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityLinkPostTxnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_link_post_txn, viewGroup, z10, obj);
    }

    public static ActivityLinkPostTxnBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityLinkPostTxnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityLinkPostTxnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_link_post_txn, null, false, obj);
    }
}
