package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ActivityChangeBaseUrlBinding extends VI3TfJlk {
    public final EditText baseUrl;
    public final Button setCustomBtn;
    public final TextView title;
    public final RecyclerView urlList;

    public ActivityChangeBaseUrlBinding(Object obj, View view, int i10, EditText editText, Button button, TextView textView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.baseUrl = editText;
        this.setCustomBtn = button;
        this.title = textView;
        this.urlList = recyclerView;
    }

    public static ActivityChangeBaseUrlBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityChangeBaseUrlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityChangeBaseUrlBinding bind(View view, Object obj) {
        return (ActivityChangeBaseUrlBinding) VI3TfJlk.bind(obj, view, R.layout.activity_change_base_url);
    }

    @Deprecated
    public static ActivityChangeBaseUrlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityChangeBaseUrlBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_change_base_url, viewGroup, z10, obj);
    }

    public static ActivityChangeBaseUrlBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityChangeBaseUrlBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityChangeBaseUrlBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_change_base_url, null, false, obj);
    }
}
