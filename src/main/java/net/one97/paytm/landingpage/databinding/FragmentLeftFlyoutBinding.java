package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class FragmentLeftFlyoutBinding extends VI3TfJlk {
    public final FrameLayout accFlyoutContainer;
    public final RelativeLayout accParentLayoutFlyout;

    public FragmentLeftFlyoutBinding(Object obj, View view, int i10, FrameLayout frameLayout, RelativeLayout relativeLayout) {
        super(obj, view, i10);
        this.accFlyoutContainer = frameLayout;
        this.accParentLayoutFlyout = relativeLayout;
    }

    public static FragmentLeftFlyoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentLeftFlyoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentLeftFlyoutBinding bind(View view, Object obj) {
        return (FragmentLeftFlyoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.fragment_left_flyout);
    }

    @Deprecated
    public static FragmentLeftFlyoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentLeftFlyoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_left_flyout, viewGroup, z10, obj);
    }

    public static FragmentLeftFlyoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentLeftFlyoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentLeftFlyoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_left_flyout, null, false, obj);
    }
}
