package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.widget.oswidget.MY3jR;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class DialogAddWidgetBottomSheetBinding extends VI3TfJlk {
    public final ConstraintLayout addWidgetBottomSheet;
    public final ImageView backgroundImageView;
    public final LinearLayout buttonLayout;
    public final ImageView dismissButton;
    public final AppCompatButton doneButton;
    protected MY3jR mDialog;
    public final TextView messageTextView;
    public final AppCompatButton negativeButton;
    public final AppCompatButton positiveButton;
    public final ConstraintLayout rootView;
    public final ImageView successBackgroundImageView;
    public final LinearLayout successButtonLayout;
    public final TextView successMessageTextView;
    public final TextView successTitleTextView;
    public final ImageView successWidgetTypeImageView;
    public final TextView titleTextView;
    public final ConstraintLayout widgetAddedBottomSheet;
    public final ImageView widgetTypeImageView;

    public DialogAddWidgetBottomSheetBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, ImageView imageView2, AppCompatButton appCompatButton, TextView textView, AppCompatButton appCompatButton2, AppCompatButton appCompatButton3, ConstraintLayout constraintLayout2, ImageView imageView3, LinearLayout linearLayout2, TextView textView2, TextView textView3, ImageView imageView4, TextView textView4, ConstraintLayout constraintLayout3, ImageView imageView5) {
        super(obj, view, i10);
        this.addWidgetBottomSheet = constraintLayout;
        this.backgroundImageView = imageView;
        this.buttonLayout = linearLayout;
        this.dismissButton = imageView2;
        this.doneButton = appCompatButton;
        this.messageTextView = textView;
        this.negativeButton = appCompatButton2;
        this.positiveButton = appCompatButton3;
        this.rootView = constraintLayout2;
        this.successBackgroundImageView = imageView3;
        this.successButtonLayout = linearLayout2;
        this.successMessageTextView = textView2;
        this.successTitleTextView = textView3;
        this.successWidgetTypeImageView = imageView4;
        this.titleTextView = textView4;
        this.widgetAddedBottomSheet = constraintLayout3;
        this.widgetTypeImageView = imageView5;
    }

    public static DialogAddWidgetBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DialogAddWidgetBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public MY3jR getDialog() {
        return this.mDialog;
    }

    public abstract void setDialog(MY3jR mY3jR);

    @Deprecated
    public static DialogAddWidgetBottomSheetBinding bind(View view, Object obj) {
        return (DialogAddWidgetBottomSheetBinding) VI3TfJlk.bind(obj, view, GU39Hcg.dialog_add_widget_bottom_sheet);
    }

    @Deprecated
    public static DialogAddWidgetBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DialogAddWidgetBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.dialog_add_widget_bottom_sheet, viewGroup, z10, obj);
    }

    public static DialogAddWidgetBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DialogAddWidgetBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DialogAddWidgetBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.dialog_add_widget_bottom_sheet, null, false, obj);
    }
}
