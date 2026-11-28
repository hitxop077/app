package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PgCategoryInstrumentViewBinding extends VI3TfJlk {
    public final ImageView bhimUpiIcon;
    public final ConstraintLayout llChild;
    public final LinearLayout llSubChild;
    public final TextView subtext;
    public final TextView titleCategory;

    public PgCategoryInstrumentViewBinding(Object obj, View view, int i10, ImageView imageView, ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.bhimUpiIcon = imageView;
        this.llChild = constraintLayout;
        this.llSubChild = linearLayout;
        this.subtext = textView;
        this.titleCategory = textView2;
    }

    public static PgCategoryInstrumentViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PgCategoryInstrumentViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PgCategoryInstrumentViewBinding bind(View view, Object obj) {
        return (PgCategoryInstrumentViewBinding) VI3TfJlk.bind(obj, view, R.layout.pg_category_instrument_view);
    }

    @Deprecated
    public static PgCategoryInstrumentViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PgCategoryInstrumentViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.pg_category_instrument_view, viewGroup, z10, obj);
    }

    public static PgCategoryInstrumentViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PgCategoryInstrumentViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PgCategoryInstrumentViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.pg_category_instrument_view, null, false, obj);
    }
}
