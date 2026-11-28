package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutViewMendateDetailFragmentBinding extends androidx.databinding.VI3TfJlk {
    public final Button btViewInvoice;
    public final MaterialCardView cardView;
    public final Guideline guideline2;
    public final Guideline guideline3;
    public final TextView initialsTv;
    public final ImageView ivClose;
    public final UpiCircularImageView ivSelectedBankIcon;
    protected Fo.MY3jR mCallback;
    protected Hj.LNd998w mMandateSource;
    protected Bo.AAnYcst mUiData;
    public final RecyclerView rvMandateDetail;
    public final TextView tvImportantTag;
    public final TextView tvSubscriptionName;
    public final TextView tvVPA;

    public LayoutViewMendateDetailFragmentBinding(Object obj, View view, int i10, Button button, MaterialCardView materialCardView, Guideline guideline, Guideline guideline2, TextView textView, ImageView imageView, UpiCircularImageView upiCircularImageView, RecyclerView recyclerView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.btViewInvoice = button;
        this.cardView = materialCardView;
        this.guideline2 = guideline;
        this.guideline3 = guideline2;
        this.initialsTv = textView;
        this.ivClose = imageView;
        this.ivSelectedBankIcon = upiCircularImageView;
        this.rvMandateDetail = recyclerView;
        this.tvImportantTag = textView2;
        this.tvSubscriptionName = textView3;
        this.tvVPA = textView4;
    }

    public static LayoutViewMendateDetailFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutViewMendateDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Fo.MY3jR getCallback() {
        return this.mCallback;
    }

    public Hj.LNd998w getMandateSource() {
        return this.mMandateSource;
    }

    public Bo.AAnYcst getUiData() {
        return this.mUiData;
    }

    public abstract void setCallback(Fo.MY3jR mY3jR);

    public abstract void setMandateSource(Hj.LNd998w lNd998w);

    public abstract void setUiData(Bo.AAnYcst aAnYcst);

    @Deprecated
    public static LayoutViewMendateDetailFragmentBinding bind(View view, Object obj) {
        return (LayoutViewMendateDetailFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.layout_view_mendate_detail_fragment);
    }

    @Deprecated
    public static LayoutViewMendateDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutViewMendateDetailFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.layout_view_mendate_detail_fragment, viewGroup, z10, obj);
    }

    public static LayoutViewMendateDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutViewMendateDetailFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutViewMendateDetailFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.layout_view_mendate_detail_fragment, null, false, obj);
    }
}
