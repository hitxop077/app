package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MandateViewDetailFragmentBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView backArrow;
    public final TextView helpButton;
    public final RecyclerView recyclerViewMandate;
    public final TextView titleToolBar;
    public final Toolbar toolbarLayout;

    public MandateViewDetailFragmentBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, RecyclerView recyclerView, TextView textView2, Toolbar toolbar) {
        super(obj, view, i10);
        this.backArrow = imageView;
        this.helpButton = textView;
        this.recyclerViewMandate = recyclerView;
        this.titleToolBar = textView2;
        this.toolbarLayout = toolbar;
    }

    public static MandateViewDetailFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MandateViewDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static MandateViewDetailFragmentBinding bind(View view, Object obj) {
        return (MandateViewDetailFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.mandate_view_detail_fragment);
    }

    @Deprecated
    public static MandateViewDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MandateViewDetailFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.mandate_view_detail_fragment, viewGroup, z10, obj);
    }

    public static MandateViewDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MandateViewDetailFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MandateViewDetailFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.mandate_view_detail_fragment, null, false, obj);
    }
}
