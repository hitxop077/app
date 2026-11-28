package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentSecondaryBinding extends VI3TfJlk {
    public final Gyx10a fragmentViewStub;

    public FragmentSecondaryBinding(Object obj, View view, int i10, Gyx10a gyx10a) {
        super(obj, view, i10);
        this.fragmentViewStub = gyx10a;
    }

    public static FragmentSecondaryBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentSecondaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentSecondaryBinding bind(View view, Object obj) {
        return (FragmentSecondaryBinding) VI3TfJlk.bind(obj, view, GU39Hcg.fragment_secondary);
    }

    @Deprecated
    public static FragmentSecondaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentSecondaryBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_secondary, viewGroup, z10, obj);
    }

    public static FragmentSecondaryBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentSecondaryBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSecondaryBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_secondary, null, false, obj);
    }
}
