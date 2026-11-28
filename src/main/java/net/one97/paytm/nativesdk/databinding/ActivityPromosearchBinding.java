package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ActivityPromosearchBinding extends VI3TfJlk {
    public final EditText etDummy;
    public final ImageView ivClose;
    public final ImageView ivEditCross;
    public final LinearLayout llApply;
    public final ScrollView llNoPromoLayout;
    public final LinearLayout llOtherOfferSeparator;
    public final RecyclerView promoListView;
    public final TextInputEditText tietEnterPromo;
    public final TextInputLayout tilEnterPromo;
    public final TextView tvApplyOfferButton;
    public final TextView tvOtherOfferText;
    public final TextView tvPromoError;
    public final TextView tvTitle;

    public ActivityPromosearchBinding(Object obj, View view, int i10, EditText editText, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, ScrollView scrollView, LinearLayout linearLayout2, RecyclerView recyclerView, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.etDummy = editText;
        this.ivClose = imageView;
        this.ivEditCross = imageView2;
        this.llApply = linearLayout;
        this.llNoPromoLayout = scrollView;
        this.llOtherOfferSeparator = linearLayout2;
        this.promoListView = recyclerView;
        this.tietEnterPromo = textInputEditText;
        this.tilEnterPromo = textInputLayout;
        this.tvApplyOfferButton = textView;
        this.tvOtherOfferText = textView2;
        this.tvPromoError = textView3;
        this.tvTitle = textView4;
    }

    public static ActivityPromosearchBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityPromosearchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityPromosearchBinding bind(View view, Object obj) {
        return (ActivityPromosearchBinding) VI3TfJlk.bind(obj, view, R.layout.activity_promosearch);
    }

    @Deprecated
    public static ActivityPromosearchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityPromosearchBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_promosearch, viewGroup, z10, obj);
    }

    public static ActivityPromosearchBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityPromosearchBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityPromosearchBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_promosearch, null, false, obj);
    }
}
