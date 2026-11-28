package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class EasComposeFragmentBinding extends androidx.databinding.VI3TfJlk {
    public final FrameLayout bannerFragmentContainer;
    public final ComposeView composeView;
    public final FrameLayout parentRoot;

    public EasComposeFragmentBinding(Object obj, View view, int i10, FrameLayout frameLayout, ComposeView composeView, FrameLayout frameLayout2) {
        super(obj, view, i10);
        this.bannerFragmentContainer = frameLayout;
        this.composeView = composeView;
        this.parentRoot = frameLayout2;
    }

    public static EasComposeFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EasComposeFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static EasComposeFragmentBinding bind(View view, Object obj) {
        return (EasComposeFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.eas_compose_fragment);
    }

    @Deprecated
    public static EasComposeFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EasComposeFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.eas_compose_fragment, viewGroup, z10, obj);
    }

    public static EasComposeFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EasComposeFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EasComposeFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.eas_compose_fragment, null, false, obj);
    }
}
