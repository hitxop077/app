package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentInstrumentsBottomsheetBinding extends VI3TfJlk {
    public final InstrumentProceedButton ProceedPayButton;
    public final FrameLayout bottomSheet;
    public final LinearLayout bottomll;
    public final ComposeView clBankOffers;
    public final CoordinatorLayout clParentContainer;
    public final FrameLayout flGridBottomsheet;
    public final View layoutInstrumentsShimmer;

    public FragmentInstrumentsBottomsheetBinding(Object obj, View view, int i10, InstrumentProceedButton instrumentProceedButton, FrameLayout frameLayout, LinearLayout linearLayout, ComposeView composeView, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout2, View view2) {
        super(obj, view, i10);
        this.ProceedPayButton = instrumentProceedButton;
        this.bottomSheet = frameLayout;
        this.bottomll = linearLayout;
        this.clBankOffers = composeView;
        this.clParentContainer = coordinatorLayout;
        this.flGridBottomsheet = frameLayout2;
        this.layoutInstrumentsShimmer = view2;
    }

    public static FragmentInstrumentsBottomsheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentInstrumentsBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentInstrumentsBottomsheetBinding bind(View view, Object obj) {
        return (FragmentInstrumentsBottomsheetBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_instruments_bottomsheet);
    }

    @Deprecated
    public static FragmentInstrumentsBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentInstrumentsBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_instruments_bottomsheet, viewGroup, z10, obj);
    }

    public static FragmentInstrumentsBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentInstrumentsBottomsheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentInstrumentsBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_instruments_bottomsheet, null, false, obj);
    }
}
