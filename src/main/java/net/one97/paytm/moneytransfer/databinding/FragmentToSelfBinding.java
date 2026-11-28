package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import net.one97.paytm.upi.databinding.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentToSelfBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView backButton;
    public final PaytmButtonV3 btnAddBank;
    public final TextView cardLabel;
    public final ImageView emptyImageView;
    public final TextView emptyLayoutTitle;
    public final Guideline guideline;
    public final TextView helpButton;
    public final LinearLayout listHolder;
    public final O0DWnU logoContainer;
    public final ImageView menuButton;
    public final RecyclerView selfAccountList;
    public final N1vNRFSd selfShimmerLayout;
    public final FrameLayout sfFrame;
    public final TextView tvPageName;

    public FragmentToSelfBinding(Object obj, View view, int i10, ImageView imageView, PaytmButtonV3 paytmButtonV3, TextView textView, ImageView imageView2, TextView textView2, Guideline guideline, TextView textView3, LinearLayout linearLayout, O0DWnU o0DWnU, ImageView imageView3, RecyclerView recyclerView, N1vNRFSd n1vNRFSd, FrameLayout frameLayout, TextView textView4) {
        super(obj, view, i10);
        this.backButton = imageView;
        this.btnAddBank = paytmButtonV3;
        this.cardLabel = textView;
        this.emptyImageView = imageView2;
        this.emptyLayoutTitle = textView2;
        this.guideline = guideline;
        this.helpButton = textView3;
        this.listHolder = linearLayout;
        this.logoContainer = o0DWnU;
        this.menuButton = imageView3;
        this.selfAccountList = recyclerView;
        this.selfShimmerLayout = n1vNRFSd;
        this.sfFrame = frameLayout;
        this.tvPageName = textView4;
    }

    public static FragmentToSelfBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentToSelfBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentToSelfBinding bind(View view, Object obj) {
        return (FragmentToSelfBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.fragment_to_self);
    }

    @Deprecated
    public static FragmentToSelfBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentToSelfBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.fragment_to_self, viewGroup, z10, obj);
    }

    public static FragmentToSelfBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentToSelfBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentToSelfBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.fragment_to_self, null, false, obj);
    }
}
