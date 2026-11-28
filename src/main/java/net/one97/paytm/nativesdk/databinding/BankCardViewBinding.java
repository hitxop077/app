package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BankCardViewBinding extends VI3TfJlk {
    public final ImageView ivOptionItemLogo;
    public final RadioButton rbNewCard;
    public final RoboTextView tvAddCard;

    public BankCardViewBinding(Object obj, View view, int i10, ImageView imageView, RadioButton radioButton, RoboTextView roboTextView) {
        super(obj, view, i10);
        this.ivOptionItemLogo = imageView;
        this.rbNewCard = radioButton;
        this.tvAddCard = roboTextView;
    }

    public static BankCardViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BankCardViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static BankCardViewBinding bind(View view, Object obj) {
        return (BankCardViewBinding) VI3TfJlk.bind(obj, view, R.layout.bank_card_view);
    }

    @Deprecated
    public static BankCardViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BankCardViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_card_view, viewGroup, z10, obj);
    }

    public static BankCardViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BankCardViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BankCardViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_card_view, null, false, obj);
    }
}
