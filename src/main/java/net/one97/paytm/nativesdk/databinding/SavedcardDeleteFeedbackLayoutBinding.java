package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SavedcardDeleteFeedbackLayoutBinding extends VI3TfJlk {
    public final Button btSkipFeedback;
    public final Button btSubmitFeedback;
    public final NestedScrollView deleteSavedCardFeedback;
    public final ImageView ivDeleteCardCrossButton;
    public final ConstraintLayout layoutReasonDeleteCard;
    public final RecyclerView rvSavedCardDelete;
    public final TextView tvReasonForDelete;
    public final EditText tvTellUsReason;

    public SavedcardDeleteFeedbackLayoutBinding(Object obj, View view, int i10, Button button, Button button2, NestedScrollView nestedScrollView, ImageView imageView, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, EditText editText) {
        super(obj, view, i10);
        this.btSkipFeedback = button;
        this.btSubmitFeedback = button2;
        this.deleteSavedCardFeedback = nestedScrollView;
        this.ivDeleteCardCrossButton = imageView;
        this.layoutReasonDeleteCard = constraintLayout;
        this.rvSavedCardDelete = recyclerView;
        this.tvReasonForDelete = textView;
        this.tvTellUsReason = editText;
    }

    public static SavedcardDeleteFeedbackLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SavedcardDeleteFeedbackLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SavedcardDeleteFeedbackLayoutBinding bind(View view, Object obj) {
        return (SavedcardDeleteFeedbackLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.savedcard_delete_feedback_layout);
    }

    @Deprecated
    public static SavedcardDeleteFeedbackLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SavedcardDeleteFeedbackLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.savedcard_delete_feedback_layout, viewGroup, z10, obj);
    }

    public static SavedcardDeleteFeedbackLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SavedcardDeleteFeedbackLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SavedcardDeleteFeedbackLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.savedcard_delete_feedback_layout, null, false, obj);
    }
}
