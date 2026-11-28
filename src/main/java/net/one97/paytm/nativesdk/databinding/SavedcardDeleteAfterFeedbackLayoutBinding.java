package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SavedcardDeleteAfterFeedbackLayoutBinding extends VI3TfJlk {
    public final Button btDone;
    public final ImageView ivCrossLogo;
    public final ImageView ivThanksFeedbackIcon;
    public final TextView tvFeedbackMotivateText;
    public final TextView tvThanksValuableFeedback;

    public SavedcardDeleteAfterFeedbackLayoutBinding(Object obj, View view, int i10, Button button, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.btDone = button;
        this.ivCrossLogo = imageView;
        this.ivThanksFeedbackIcon = imageView2;
        this.tvFeedbackMotivateText = textView;
        this.tvThanksValuableFeedback = textView2;
    }

    public static SavedcardDeleteAfterFeedbackLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SavedcardDeleteAfterFeedbackLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SavedcardDeleteAfterFeedbackLayoutBinding bind(View view, Object obj) {
        return (SavedcardDeleteAfterFeedbackLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.savedcard_delete_after_feedback_layout);
    }

    @Deprecated
    public static SavedcardDeleteAfterFeedbackLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SavedcardDeleteAfterFeedbackLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.savedcard_delete_after_feedback_layout, viewGroup, z10, obj);
    }

    public static SavedcardDeleteAfterFeedbackLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SavedcardDeleteAfterFeedbackLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SavedcardDeleteAfterFeedbackLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.savedcard_delete_after_feedback_layout, null, false, obj);
    }
}
