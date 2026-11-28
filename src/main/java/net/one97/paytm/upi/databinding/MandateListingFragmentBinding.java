package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MandateListingFragmentBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView bottomPowerLayout;
    public final Guideline guideLeft;
    public final Guideline guideRight;
    public final Guideline guideVertical;
    public final ConstraintLayout iPOListing;
    public final ImageView ivBack;
    public final ImageView ivRefresh;
    public final TextView ivTitle;
    public final RecyclerView rvIPOOptions;

    public MandateListingFragmentBinding(Object obj, View view, int i10, ImageView imageView, Guideline guideline, Guideline guideline2, Guideline guideline3, ConstraintLayout constraintLayout, ImageView imageView2, ImageView imageView3, TextView textView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.bottomPowerLayout = imageView;
        this.guideLeft = guideline;
        this.guideRight = guideline2;
        this.guideVertical = guideline3;
        this.iPOListing = constraintLayout;
        this.ivBack = imageView2;
        this.ivRefresh = imageView3;
        this.ivTitle = textView;
        this.rvIPOOptions = recyclerView;
    }

    public static MandateListingFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MandateListingFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static MandateListingFragmentBinding bind(View view, Object obj) {
        return (MandateListingFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.mandate_listing_fragment);
    }

    @Deprecated
    public static MandateListingFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MandateListingFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.mandate_listing_fragment, viewGroup, z10, obj);
    }

    public static MandateListingFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MandateListingFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MandateListingFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.mandate_listing_fragment, null, false, obj);
    }
}
