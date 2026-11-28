package net.one97.paytm.recharge.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.recharge.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentUtilityAutomaticListBinding extends VI3TfJlk {
    public final RecyclerView automaticList;

    public FragmentUtilityAutomaticListBinding(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.automaticList = recyclerView;
    }

    public static FragmentUtilityAutomaticListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentUtilityAutomaticListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentUtilityAutomaticListBinding bind(View view, Object obj) {
        return (FragmentUtilityAutomaticListBinding) VI3TfJlk.bind(obj, view, SFMiYa.fragment_utility_automatic_list);
    }

    @Deprecated
    public static FragmentUtilityAutomaticListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentUtilityAutomaticListBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.fragment_utility_automatic_list, viewGroup, z10, obj);
    }

    public static FragmentUtilityAutomaticListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentUtilityAutomaticListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentUtilityAutomaticListBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.fragment_utility_automatic_list, null, false, obj);
    }
}
