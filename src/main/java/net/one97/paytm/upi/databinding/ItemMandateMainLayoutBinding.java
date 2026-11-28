package net.one97.paytm.upi.databinding;

import Io.MandateItem;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.upi.onboarding.profile.UpiProfileImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemMandateMainLayoutBinding extends androidx.databinding.VI3TfJlk {
    public final TextView accountTextView;
    public final TextView amountInWordsTextView;
    public final TextView amountTextView;
    public final TextView amountTitleTextView;
    public final TextView automaticTextView;
    public final TextView availableBalanceTextView;
    public final ImageView bankImageView;
    public final LottieAnimationView checkBalanceLoader;
    public final TextView checkBalanceTextView;
    public final TextView copyUMNTextView;
    public final TextView frequencyTextView;
    public final TextView frequencyTitleTextView;
    public final TextView headingTextView;
    public final TextView importantMessageTextView;
    public final TextView importantTextView;
    public final View lineOne;
    public final View lineThree;
    public final View lineTwo;
    public final LottieAnimationView loader;
    protected Lo.MY3jR mListener;
    protected MandateItem mModel;
    public final UpiProfileImageView merchantImageView;
    public final TextView moneyPaidTextView;
    public final RecyclerView recyclerViewTimeline;
    public final TextView rrnCopyTextView;
    public final TextView rrnTextView;
    public final ImageView statusImageView;
    public final TextView subHeadingTextView;
    public final TextView umnpTextView;
    public final TextView viewHistoryTextView;

    public ItemMandateMainLayoutBinding(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, ImageView imageView, LottieAnimationView lottieAnimationView, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, View view2, View view3, View view4, LottieAnimationView lottieAnimationView2, UpiProfileImageView upiProfileImageView, TextView textView14, RecyclerView recyclerView, TextView textView15, TextView textView16, ImageView imageView2, TextView textView17, TextView textView18, TextView textView19) {
        super(obj, view, i10);
        this.accountTextView = textView;
        this.amountInWordsTextView = textView2;
        this.amountTextView = textView3;
        this.amountTitleTextView = textView4;
        this.automaticTextView = textView5;
        this.availableBalanceTextView = textView6;
        this.bankImageView = imageView;
        this.checkBalanceLoader = lottieAnimationView;
        this.checkBalanceTextView = textView7;
        this.copyUMNTextView = textView8;
        this.frequencyTextView = textView9;
        this.frequencyTitleTextView = textView10;
        this.headingTextView = textView11;
        this.importantMessageTextView = textView12;
        this.importantTextView = textView13;
        this.lineOne = view2;
        this.lineThree = view3;
        this.lineTwo = view4;
        this.loader = lottieAnimationView2;
        this.merchantImageView = upiProfileImageView;
        this.moneyPaidTextView = textView14;
        this.recyclerViewTimeline = recyclerView;
        this.rrnCopyTextView = textView15;
        this.rrnTextView = textView16;
        this.statusImageView = imageView2;
        this.subHeadingTextView = textView17;
        this.umnpTextView = textView18;
        this.viewHistoryTextView = textView19;
    }

    public static ItemMandateMainLayoutBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemMandateMainLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Lo.MY3jR getListener() {
        return this.mListener;
    }

    public MandateItem getModel() {
        return this.mModel;
    }

    public abstract void setListener(Lo.MY3jR mY3jR);

    public abstract void setModel(MandateItem mandateItem);

    @Deprecated
    public static ItemMandateMainLayoutBinding bind(View view, Object obj) {
        return (ItemMandateMainLayoutBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_mandate_main_layout);
    }

    @Deprecated
    public static ItemMandateMainLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemMandateMainLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_mandate_main_layout, viewGroup, z10, obj);
    }

    public static ItemMandateMainLayoutBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemMandateMainLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemMandateMainLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_mandate_main_layout, null, false, obj);
    }
}
