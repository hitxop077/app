package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutRvSavedCardBinding extends VI3TfJlk {
    public final CardView bankLogoCard;
    public final FrameLayout bankLogoContainer;
    public final ImageView ivBankIcon;
    public final ImageView ivSavedCardIssuer;
    public final LottieAnimationView ltvLoadingg;
    public final RelativeLayout lytOuterContainer;
    public final ImageView savedCardRemoveMenu;
    public final RoboTextView tvBankName;
    public final RoboTextView txtCardName;
    public final RoboTextView txtNewCard;
    public final TextView txvCoftStatus;
    public final TextView txvCoftStatusSaved;
    public final TextView txvLoader;
    public final TextView txvSecureNow;
    public final RoboTextView visaEnabledMsg;

    public LayoutRvSavedCardBinding(Object obj, View view, int i10, CardView cardView, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, RelativeLayout relativeLayout, ImageView imageView3, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, TextView textView, TextView textView2, TextView textView3, TextView textView4, RoboTextView roboTextView4) {
        super(obj, view, i10);
        this.bankLogoCard = cardView;
        this.bankLogoContainer = frameLayout;
        this.ivBankIcon = imageView;
        this.ivSavedCardIssuer = imageView2;
        this.ltvLoadingg = lottieAnimationView;
        this.lytOuterContainer = relativeLayout;
        this.savedCardRemoveMenu = imageView3;
        this.tvBankName = roboTextView;
        this.txtCardName = roboTextView2;
        this.txtNewCard = roboTextView3;
        this.txvCoftStatus = textView;
        this.txvCoftStatusSaved = textView2;
        this.txvLoader = textView3;
        this.txvSecureNow = textView4;
        this.visaEnabledMsg = roboTextView4;
    }

    public static LayoutRvSavedCardBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutRvSavedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutRvSavedCardBinding bind(View view, Object obj) {
        return (LayoutRvSavedCardBinding) VI3TfJlk.bind(obj, view, R.layout.layout_rv_saved_card);
    }

    @Deprecated
    public static LayoutRvSavedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutRvSavedCardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_rv_saved_card, viewGroup, z10, obj);
    }

    public static LayoutRvSavedCardBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutRvSavedCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutRvSavedCardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_rv_saved_card, null, false, obj);
    }
}
