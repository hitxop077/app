package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PgCustomPopUpMenuBinding extends VI3TfJlk {
    public final View arrowDown;
    public final View arrowUp;
    public final ScrollView scroller;
    public final LinearLayout tracks;

    public PgCustomPopUpMenuBinding(Object obj, View view, int i10, View view2, View view3, ScrollView scrollView, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.arrowDown = view2;
        this.arrowUp = view3;
        this.scroller = scrollView;
        this.tracks = linearLayout;
    }

    public static PgCustomPopUpMenuBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PgCustomPopUpMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PgCustomPopUpMenuBinding bind(View view, Object obj) {
        return (PgCustomPopUpMenuBinding) VI3TfJlk.bind(obj, view, R.layout.pg_custom_pop_up_menu);
    }

    @Deprecated
    public static PgCustomPopUpMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PgCustomPopUpMenuBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.pg_custom_pop_up_menu, viewGroup, z10, obj);
    }

    public static PgCustomPopUpMenuBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PgCustomPopUpMenuBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PgCustomPopUpMenuBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.pg_custom_pop_up_menu, null, false, obj);
    }
}
