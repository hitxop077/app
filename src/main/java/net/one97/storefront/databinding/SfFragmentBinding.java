package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfFragmentBinding extends VI3TfJlk {
    public final RecyclerView SFFragmentRV;
    public final LinearLayout accFloatingNavContainer;
    public final FrameLayout flParent;
    public final LinearLayout scrollIndicatorContainer;
    public final LottieAnimationView sfLoading;
    public final View sfNoNetwork;

    public SfFragmentBinding(Object obj, View view, int i10, RecyclerView recyclerView, LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, View view2) {
        super(obj, view, i10);
        this.SFFragmentRV = recyclerView;
        this.accFloatingNavContainer = linearLayout;
        this.flParent = frameLayout;
        this.scrollIndicatorContainer = linearLayout2;
        this.sfLoading = lottieAnimationView;
        this.sfNoNetwork = view2;
    }

    public static SfFragmentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SfFragmentBinding bind(View view, Object obj) {
        return (SfFragmentBinding) VI3TfJlk.bind(obj, view, R.layout.sf_fragment);
    }

    @Deprecated
    public static SfFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_fragment, viewGroup, z10, obj);
    }

    public static SfFragmentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_fragment, null, false, obj);
    }
}
