package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class OneClickBottomSheetBinding extends VI3TfJlk {
    public final View bottomSeparator1;
    public final TextView info;
    public final ProgressBar progressBar;
    public final AppCompatImageView rightImage;
    public final TextView timer;

    public OneClickBottomSheetBinding(Object obj, View view, int i10, View view2, TextView textView, ProgressBar progressBar, AppCompatImageView appCompatImageView, TextView textView2) {
        super(obj, view, i10);
        this.bottomSeparator1 = view2;
        this.info = textView;
        this.progressBar = progressBar;
        this.rightImage = appCompatImageView;
        this.timer = textView2;
    }

    public static OneClickBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static OneClickBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static OneClickBottomSheetBinding bind(View view, Object obj) {
        return (OneClickBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.one_click_bottom_sheet);
    }

    @Deprecated
    public static OneClickBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (OneClickBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.one_click_bottom_sheet, viewGroup, z10, obj);
    }

    public static OneClickBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static OneClickBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (OneClickBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.one_click_bottom_sheet, null, false, obj);
    }
}
