package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceView;
import net.one97.paytm.nativesdk.widget.BreakLineTextView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class VhPromoSavedCardItemBinding extends VI3TfJlk {
    public final FrameLayout coFTNote;
    public final ImageView icUpiCCLogo;
    public final View interactionBlocker;
    public final ImageView ivBankLogo;
    public final ImageView ivBhimUpi;
    public final ImageView ivEmiIcon;
    public final ImageView ivSavedCard;
    public final LinearLayout llCardIconHolder;
    public final View logoBottomBaseView;
    public final Barrier promoErrorAnchor;
    public final RadioButton rbSavedCardLabel;
    public final RelativeLayout rlWalletError;
    public final ConstraintLayout savedCardContainer;
    public final TextView tvAvailableWalletBalance;
    public final RoboTextView tvCoFTNote;
    public final TextView tvEmiText;
    public final TextView tvPpblFetch;
    public final TextView tvPromoError;
    public final TextView tvSavedCardNumber;
    public final BreakLineTextView tvSavedCardTitle;
    public final TextView tvWalletError;
    public final TextView tvWalletErrorMessage;
    public final UpiBalanceView upiBalanceView;

    public VhPromoSavedCardItemBinding(Object obj, View view, int i10, FrameLayout frameLayout, ImageView imageView, View view2, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, View view3, Barrier barrier, RadioButton radioButton, RelativeLayout relativeLayout, ConstraintLayout constraintLayout, TextView textView, RoboTextView roboTextView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, BreakLineTextView breakLineTextView, TextView textView6, TextView textView7, UpiBalanceView upiBalanceView) {
        super(obj, view, i10);
        this.coFTNote = frameLayout;
        this.icUpiCCLogo = imageView;
        this.interactionBlocker = view2;
        this.ivBankLogo = imageView2;
        this.ivBhimUpi = imageView3;
        this.ivEmiIcon = imageView4;
        this.ivSavedCard = imageView5;
        this.llCardIconHolder = linearLayout;
        this.logoBottomBaseView = view3;
        this.promoErrorAnchor = barrier;
        this.rbSavedCardLabel = radioButton;
        this.rlWalletError = relativeLayout;
        this.savedCardContainer = constraintLayout;
        this.tvAvailableWalletBalance = textView;
        this.tvCoFTNote = roboTextView;
        this.tvEmiText = textView2;
        this.tvPpblFetch = textView3;
        this.tvPromoError = textView4;
        this.tvSavedCardNumber = textView5;
        this.tvSavedCardTitle = breakLineTextView;
        this.tvWalletError = textView6;
        this.tvWalletErrorMessage = textView7;
        this.upiBalanceView = upiBalanceView;
    }

    public static VhPromoSavedCardItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhPromoSavedCardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhPromoSavedCardItemBinding bind(View view, Object obj) {
        return (VhPromoSavedCardItemBinding) VI3TfJlk.bind(obj, view, R.layout.vh_promo_saved_card_item);
    }

    @Deprecated
    public static VhPromoSavedCardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhPromoSavedCardItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_saved_card_item, viewGroup, z10, obj);
    }

    public static VhPromoSavedCardItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhPromoSavedCardItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhPromoSavedCardItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_promo_saved_card_item, null, false, obj);
    }
}
