package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentNewCardPaymentBinding extends VI3TfJlk {
    public final FrameLayout cardContainer;
    public final LoanBreakupView newCardLoanBreakupView;
    public final NestedScrollView nstdScroolView;
    public final TextView tvBankName;
    public final TextView tvKfsText2;

    public FragmentNewCardPaymentBinding(Object obj, View view, int i10, FrameLayout frameLayout, LoanBreakupView loanBreakupView, NestedScrollView nestedScrollView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.cardContainer = frameLayout;
        this.newCardLoanBreakupView = loanBreakupView;
        this.nstdScroolView = nestedScrollView;
        this.tvBankName = textView;
        this.tvKfsText2 = textView2;
    }

    public static FragmentNewCardPaymentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentNewCardPaymentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentNewCardPaymentBinding bind(View view, Object obj) {
        return (FragmentNewCardPaymentBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_new_card_payment);
    }

    @Deprecated
    public static FragmentNewCardPaymentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentNewCardPaymentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_new_card_payment, viewGroup, z10, obj);
    }

    public static FragmentNewCardPaymentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentNewCardPaymentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentNewCardPaymentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_new_card_payment, null, false, obj);
    }
}
