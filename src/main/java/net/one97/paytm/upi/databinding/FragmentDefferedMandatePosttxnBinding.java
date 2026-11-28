package net.one97.paytm.upi.databinding;

import Zo.CreateMandateUiModelPlugin;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDefferedMandatePosttxnBinding extends androidx.databinding.VI3TfJlk {
    public final TextView amountInWords;
    public final FrameLayout bottomBarLayout;
    public final MaterialCardView cvRoot;
    public final Guideline glLeft;
    public final Guideline glRight;
    public final TextView initialsTv;
    public final ImageView ivBackArrow;
    public final UpiCircularImageView ivMerchantLogo;
    protected CreateMandateUiModelPlugin mUiData;
    public final TextView reEnterUpiPin;
    public final RecyclerView rvMandateStatus;
    public final TextView setMpin;
    public final TextView tvAmount;
    public final TextView tvPayeeName;
    public final TextView tvPayeeVpa;
    public final TextView tvPostTxnDefferedHeader;
    public final TextView upiPinIncorrectHeading;
    public final TextView uptoPlaceHolder;
    public final Group wrongMpinGroup;

    public FragmentDefferedMandatePosttxnBinding(Object obj, View view, int i10, TextView textView, FrameLayout frameLayout, MaterialCardView materialCardView, Guideline guideline, Guideline guideline2, TextView textView2, ImageView imageView, UpiCircularImageView upiCircularImageView, TextView textView3, RecyclerView recyclerView, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, Group group) {
        super(obj, view, i10);
        this.amountInWords = textView;
        this.bottomBarLayout = frameLayout;
        this.cvRoot = materialCardView;
        this.glLeft = guideline;
        this.glRight = guideline2;
        this.initialsTv = textView2;
        this.ivBackArrow = imageView;
        this.ivMerchantLogo = upiCircularImageView;
        this.reEnterUpiPin = textView3;
        this.rvMandateStatus = recyclerView;
        this.setMpin = textView4;
        this.tvAmount = textView5;
        this.tvPayeeName = textView6;
        this.tvPayeeVpa = textView7;
        this.tvPostTxnDefferedHeader = textView8;
        this.upiPinIncorrectHeading = textView9;
        this.uptoPlaceHolder = textView10;
        this.wrongMpinGroup = group;
    }

    public static FragmentDefferedMandatePosttxnBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentDefferedMandatePosttxnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CreateMandateUiModelPlugin getUiData() {
        return this.mUiData;
    }

    public abstract void setUiData(CreateMandateUiModelPlugin createMandateUiModelPlugin);

    @Deprecated
    public static FragmentDefferedMandatePosttxnBinding bind(View view, Object obj) {
        return (FragmentDefferedMandatePosttxnBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.fragment_deffered_mandate_posttxn);
    }

    @Deprecated
    public static FragmentDefferedMandatePosttxnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentDefferedMandatePosttxnBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.fragment_deffered_mandate_posttxn, viewGroup, z10, obj);
    }

    public static FragmentDefferedMandatePosttxnBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentDefferedMandatePosttxnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentDefferedMandatePosttxnBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.fragment_deffered_mandate_posttxn, null, false, obj);
    }
}
