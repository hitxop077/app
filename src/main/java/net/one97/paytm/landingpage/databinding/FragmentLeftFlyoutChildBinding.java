package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class FragmentLeftFlyoutChildBinding extends VI3TfJlk {
    public final FrameLayout accFlParent;
    public final RecyclerView accLeftChildRecyclerView;

    public FragmentLeftFlyoutChildBinding(Object obj, View view, int i10, FrameLayout frameLayout, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.accFlParent = frameLayout;
        this.accLeftChildRecyclerView = recyclerView;
    }

    public static FragmentLeftFlyoutChildBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentLeftFlyoutChildBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentLeftFlyoutChildBinding bind(View view, Object obj) {
        return (FragmentLeftFlyoutChildBinding) VI3TfJlk.bind(obj, view, GU39Hcg.fragment_left_flyout_child);
    }

    @Deprecated
    public static FragmentLeftFlyoutChildBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentLeftFlyoutChildBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_left_flyout_child, viewGroup, z10, obj);
    }

    public static FragmentLeftFlyoutChildBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentLeftFlyoutChildBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentLeftFlyoutChildBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_left_flyout_child, null, false, obj);
    }
}
