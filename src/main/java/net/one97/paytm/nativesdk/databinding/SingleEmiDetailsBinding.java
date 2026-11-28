package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.emiSubvention.views.EmiOrderDetailsView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SingleEmiDetailsBinding extends VI3TfJlk {
    public final LinearLayout emiInfoLl;
    public final EmiOrderDetailsView emiOrderDetailView;
    public final ImageView ivCashbackArrow;
    public final LinearLayout openOrderDetail;
    public final RadioButton rbEmi;
    public final ConstraintLayout toplayout;
    public final TextView totalCashback;
    public final RoboTextView txtEmi;
    public final RoboTextView txtMonths;
    public final RoboTextView txtPercentage;
    public final RoboTextView txtTotal;

    public SingleEmiDetailsBinding(Object obj, View view, int i10, LinearLayout linearLayout, EmiOrderDetailsView emiOrderDetailsView, ImageView imageView, LinearLayout linearLayout2, RadioButton radioButton, ConstraintLayout constraintLayout, TextView textView, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, RoboTextView roboTextView4) {
        super(obj, view, i10);
        this.emiInfoLl = linearLayout;
        this.emiOrderDetailView = emiOrderDetailsView;
        this.ivCashbackArrow = imageView;
        this.openOrderDetail = linearLayout2;
        this.rbEmi = radioButton;
        this.toplayout = constraintLayout;
        this.totalCashback = textView;
        this.txtEmi = roboTextView;
        this.txtMonths = roboTextView2;
        this.txtPercentage = roboTextView3;
        this.txtTotal = roboTextView4;
    }

    public static SingleEmiDetailsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SingleEmiDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SingleEmiDetailsBinding bind(View view, Object obj) {
        return (SingleEmiDetailsBinding) VI3TfJlk.bind(obj, view, R.layout.single_emi_details);
    }

    @Deprecated
    public static SingleEmiDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SingleEmiDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.single_emi_details, viewGroup, z10, obj);
    }

    public static SingleEmiDetailsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SingleEmiDetailsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SingleEmiDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.single_emi_details, null, false, obj);
    }
}
