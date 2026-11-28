package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LayoutTimerViewBinding extends VI3TfJlk {
    public final ImageView ivTimer;
    public final RoboTextView tvTimer;

    public LayoutTimerViewBinding(Object obj, View view, int i10, ImageView imageView, RoboTextView roboTextView) {
        super(obj, view, i10);
        this.ivTimer = imageView;
        this.tvTimer = roboTextView;
    }

    public static LayoutTimerViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutTimerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutTimerViewBinding bind(View view, Object obj) {
        return (LayoutTimerViewBinding) VI3TfJlk.bind(obj, view, R.layout.layout_timer_view);
    }

    @Deprecated
    public static LayoutTimerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutTimerViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_timer_view, viewGroup, z10, obj);
    }

    public static LayoutTimerViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutTimerViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutTimerViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_timer_view, null, false, obj);
    }
}
