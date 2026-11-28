package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentMandatePosttxnBinding extends androidx.databinding.VI3TfJlk {
    public final TextView amountInWords;
    public final Group anotherPaymentGroup;
    public final FrameLayout bottomBarLayout;
    public final View divider1;
    public final FrameLayout flProgress;
    public final Group groupRRN;
    public final Group groupUMN;
    public final ImageView imageView;
    public final ImageView imageView3;
    public final ImageView ivBackArrow;
    public final ImageView ivMakePaymentArrow;
    public final ImageView ivMerchantLogo;
    public final ImageView ivStatusIcon;
    public final LinearLayout llNeedHelp;
    public final LinearLayout llViewPassbook;
    public final View makePaymentDivider;
    public final ImageView motifIv;
    public final View needhelpDivider;
    public final ProgressBar pbProgress;
    public final TextView reEnterUpiPin;
    public final View separator;
    public final TextView setMpin;
    public final TextView tvAmount;
    public final TextView tvImportantLabel;
    public final TextView tvMakePayment;
    public final TextView tvNote;
    public final TextView tvPayeeName;
    public final TextView tvPayeeVpa;
    public final TextView tvRRN;
    public final TextView tvRRNCopy;
    public final TextView tvScheduleStatusTitle;
    public final TextView tvStatusDescription;
    public final TextView tvTxnDate;
    public final TextView tvUMN;
    public final TextView tvUMNCopy;
    public final TextView tvUPIRef;
    public final TextView tvViewQr;
    public final TextView upiPinIncorrectHeading;
    public final TextView uptoPlaceHolder;
    public final Group viewDetailsGroup;
    public final ImageView viewDetailsImage;
    public final TextView viewDetailsTextView;
    public final Group wrongMpinGroup;

    public FragmentMandatePosttxnBinding(Object obj, View view, int i10, TextView textView, Group group, FrameLayout frameLayout, View view2, FrameLayout frameLayout2, Group group2, Group group3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, LinearLayout linearLayout, LinearLayout linearLayout2, View view3, ImageView imageView7, View view4, ProgressBar progressBar, TextView textView2, View view5, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, Group group4, ImageView imageView8, TextView textView21, Group group5) {
        super(obj, view, i10);
        this.amountInWords = textView;
        this.anotherPaymentGroup = group;
        this.bottomBarLayout = frameLayout;
        this.divider1 = view2;
        this.flProgress = frameLayout2;
        this.groupRRN = group2;
        this.groupUMN = group3;
        this.imageView = imageView;
        this.imageView3 = imageView2;
        this.ivBackArrow = imageView3;
        this.ivMakePaymentArrow = imageView4;
        this.ivMerchantLogo = imageView5;
        this.ivStatusIcon = imageView6;
        this.llNeedHelp = linearLayout;
        this.llViewPassbook = linearLayout2;
        this.makePaymentDivider = view3;
        this.motifIv = imageView7;
        this.needhelpDivider = view4;
        this.pbProgress = progressBar;
        this.reEnterUpiPin = textView2;
        this.separator = view5;
        this.setMpin = textView3;
        this.tvAmount = textView4;
        this.tvImportantLabel = textView5;
        this.tvMakePayment = textView6;
        this.tvNote = textView7;
        this.tvPayeeName = textView8;
        this.tvPayeeVpa = textView9;
        this.tvRRN = textView10;
        this.tvRRNCopy = textView11;
        this.tvScheduleStatusTitle = textView12;
        this.tvStatusDescription = textView13;
        this.tvTxnDate = textView14;
        this.tvUMN = textView15;
        this.tvUMNCopy = textView16;
        this.tvUPIRef = textView17;
        this.tvViewQr = textView18;
        this.upiPinIncorrectHeading = textView19;
        this.uptoPlaceHolder = textView20;
        this.viewDetailsGroup = group4;
        this.viewDetailsImage = imageView8;
        this.viewDetailsTextView = textView21;
        this.wrongMpinGroup = group5;
    }

    public static FragmentMandatePosttxnBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentMandatePosttxnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentMandatePosttxnBinding bind(View view, Object obj) {
        return (FragmentMandatePosttxnBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.fragment_mandate_posttxn);
    }

    @Deprecated
    public static FragmentMandatePosttxnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentMandatePosttxnBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.fragment_mandate_posttxn, viewGroup, z10, obj);
    }

    public static FragmentMandatePosttxnBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentMandatePosttxnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMandatePosttxnBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.fragment_mandate_posttxn, null, false, obj);
    }
}
