package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfTabed1FragmentFilterRectBinding extends VI3TfJlk {
    public final LinearLayout lytSearch;
    protected CustomAction mCustomAction;
    public final TextView noFilter;
    public final RecyclerView rvFilterValues;
    public final SFBaseImageView searchIcon;
    public final EditText searchTxt;

    public SfTabed1FragmentFilterRectBinding(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView, RecyclerView recyclerView, SFBaseImageView sFBaseImageView, EditText editText) {
        super(obj, view, i10);
        this.lytSearch = linearLayout;
        this.noFilter = textView;
        this.rvFilterValues = recyclerView;
        this.searchIcon = sFBaseImageView;
        this.searchTxt = editText;
    }

    public static SfTabed1FragmentFilterRectBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfTabed1FragmentFilterRectBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public abstract void setCustomAction(CustomAction customAction);

    @Deprecated
    public static SfTabed1FragmentFilterRectBinding bind(View view, Object obj) {
        return (SfTabed1FragmentFilterRectBinding) VI3TfJlk.bind(obj, view, R.layout.sf_tabed1_fragment_filter_rect);
    }

    @Deprecated
    public static SfTabed1FragmentFilterRectBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfTabed1FragmentFilterRectBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_tabed1_fragment_filter_rect, viewGroup, z10, obj);
    }

    public static SfTabed1FragmentFilterRectBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfTabed1FragmentFilterRectBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfTabed1FragmentFilterRectBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_tabed1_fragment_filter_rect, null, false, obj);
    }
}
