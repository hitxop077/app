package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class UpiDeeplinkResolverBinding extends androidx.databinding.VI3TfJlk {
    public final LottieAnimationView animationView;

    public UpiDeeplinkResolverBinding(Object obj, View view, int i10, LottieAnimationView lottieAnimationView) {
        super(obj, view, i10);
        this.animationView = lottieAnimationView;
    }

    public static UpiDeeplinkResolverBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiDeeplinkResolverBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static UpiDeeplinkResolverBinding bind(View view, Object obj) {
        return (UpiDeeplinkResolverBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.upi_deeplink_resolver);
    }

    @Deprecated
    public static UpiDeeplinkResolverBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiDeeplinkResolverBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.upi_deeplink_resolver, viewGroup, z10, obj);
    }

    public static UpiDeeplinkResolverBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiDeeplinkResolverBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiDeeplinkResolverBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.upi_deeplink_resolver, null, false, obj);
    }
}
