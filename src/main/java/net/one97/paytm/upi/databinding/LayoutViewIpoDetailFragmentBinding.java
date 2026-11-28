package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutViewIpoDetailFragmentBinding extends androidx.databinding.VI3TfJlk {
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
    public final TextView tvEndDate;
    public final TextView tvEndDateValue;
    public final TextView tvFrequency;
    public final TextView tvFrequencyValue;
    public final TextView tvImpInfo;
    public final TextView tvImportantTag;
    public final TextView tvMessageDesc;
    public final TextView tvMessageHeader;
    public final TextView tvStartDateHeader;
    public final TextView tvStartDateValue;
    public final TextView tvSubscriptionName;
    public final TextView tvVPA;

    public LayoutViewIpoDetailFragmentBinding(Object obj, View view, int i10, Button button, MaterialCardView materialCardView, Guideline guideline, Guideline guideline2, TextView textView, ImageView imageView, UpiCircularImageView upiCircularImageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13) {
        super(obj, view, i10);
        this.btViewInvoice = button;
        this.cardView = materialCardView;
        this.guideline2 = guideline;
        this.guideline3 = guideline2;
        this.initialsTv = textView;
        this.ivClose = imageView;
        this.ivSelectedBankIcon = upiCircularImageView;
        this.tvEndDate = textView2;
        this.tvEndDateValue = textView3;
        this.tvFrequency = textView4;
        this.tvFrequencyValue = textView5;
        this.tvImpInfo = textView6;
        this.tvImportantTag = textView7;
        this.tvMessageDesc = textView8;
        this.tvMessageHeader = textView9;
        this.tvStartDateHeader = textView10;
        this.tvStartDateValue = textView11;
        this.tvSubscriptionName = textView12;
        this.tvVPA = textView13;
    }

    public static LayoutViewIpoDetailFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutViewIpoDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LayoutViewIpoDetailFragmentBinding bind(View view, Object obj) {
        return (LayoutViewIpoDetailFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.layout_view_ipo_detail_fragment);
    }

    @Deprecated
    public static LayoutViewIpoDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutViewIpoDetailFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.layout_view_ipo_detail_fragment, viewGroup, z10, obj);
    }

    public static LayoutViewIpoDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutViewIpoDetailFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutViewIpoDetailFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.layout_view_ipo_detail_fragment, null, false, obj);
    }
}
