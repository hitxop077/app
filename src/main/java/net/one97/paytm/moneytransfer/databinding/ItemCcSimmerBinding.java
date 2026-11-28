package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.common.views.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ItemCcSimmerBinding extends androidx.databinding.VI3TfJlk {
    public final View appIv;
    public final View appIv2;
    public final View appNameTv;
    public final View appNameTv2;
    public final ConstraintLayout creditCardShimmer;
    public final ShimmerFrameLayout shimmerFrameLayout;

    public ItemCcSimmerBinding(Object obj, View view, int i10, View view2, View view3, View view4, View view5, ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout) {
        super(obj, view, i10);
        this.appIv = view2;
        this.appIv2 = view3;
        this.appNameTv = view4;
        this.appNameTv2 = view5;
        this.creditCardShimmer = constraintLayout;
        this.shimmerFrameLayout = shimmerFrameLayout;
    }

    public static ItemCcSimmerBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemCcSimmerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemCcSimmerBinding bind(View view, Object obj) {
        return (ItemCcSimmerBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.item_cc_simmer);
    }

    @Deprecated
    public static ItemCcSimmerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemCcSimmerBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.item_cc_simmer, viewGroup, z10, obj);
    }

    public static ItemCcSimmerBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemCcSimmerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCcSimmerBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.item_cc_simmer, null, false, obj);
    }
}
