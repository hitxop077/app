package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ErrorBankScreenPopupBinding extends VI3TfJlk {
    public final ImageView alertImage;
    public final LinearLayout bankerrorpopup;
    public final Button errorButton;
    public final TextView otherEmiTxt;
    public final TextView txtEmiAvailbale;

    public ErrorBankScreenPopupBinding(Object obj, View view, int i10, ImageView imageView, LinearLayout linearLayout, Button button, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.alertImage = imageView;
        this.bankerrorpopup = linearLayout;
        this.errorButton = button;
        this.otherEmiTxt = textView;
        this.txtEmiAvailbale = textView2;
    }

    public static ErrorBankScreenPopupBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ErrorBankScreenPopupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ErrorBankScreenPopupBinding bind(View view, Object obj) {
        return (ErrorBankScreenPopupBinding) VI3TfJlk.bind(obj, view, R.layout.error_bank_screen_popup);
    }

    @Deprecated
    public static ErrorBankScreenPopupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ErrorBankScreenPopupBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.error_bank_screen_popup, viewGroup, z10, obj);
    }

    public static ErrorBankScreenPopupBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ErrorBankScreenPopupBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ErrorBankScreenPopupBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.error_bank_screen_popup, null, false, obj);
    }
}
