package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FragmentSecondaryBnvBinding extends VI3TfJlk {
    public final Gyx10a fragmentViewStuBNV;

    public FragmentSecondaryBnvBinding(Object obj, View view, int i10, Gyx10a gyx10a) {
        super(obj, view, i10);
        this.fragmentViewStuBNV = gyx10a;
    }

    public static FragmentSecondaryBnvBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentSecondaryBnvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentSecondaryBnvBinding bind(View view, Object obj) {
        return (FragmentSecondaryBnvBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_secondary_bnv);
    }

    @Deprecated
    public static FragmentSecondaryBnvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentSecondaryBnvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_secondary_bnv, viewGroup, z10, obj);
    }

    public static FragmentSecondaryBnvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentSecondaryBnvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSecondaryBnvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_secondary_bnv, null, false, obj);
    }
}
