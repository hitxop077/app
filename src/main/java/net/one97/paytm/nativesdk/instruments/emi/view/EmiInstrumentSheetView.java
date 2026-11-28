package net.one97.paytm.nativesdk.instruments.emi.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.EmiInstrumentSheetViewBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EmiInstrumentSheetViewListener;
import net.one97.paytm.nativesdk.instruments.savedCard.listeners.OnConvertEmiClickListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\b\u0010\u0019\u001a\u00020\u000eH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/view/EmiInstrumentSheetView;", "Lnet/one97/paytm/nativesdk/instruments/PGBaseView;", "Lnet/one97/paytm/nativesdk/instruments/emi/listeners/EmiInstrumentSheetViewListener;", "context", "Landroid/content/Context;", "instruments", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;)V", "layoutBinding", "Lnet/one97/paytm/nativesdk/databinding/EmiInstrumentSheetViewBinding;", "onConvertEmiClickListener", "Lnet/one97/paytm/nativesdk/instruments/savedCard/listeners/OnConvertEmiClickListener;", "onProceedButtonClicked", "", "proceedButtonInfo", "Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;", "closeView", "openAutoInstrument", "isDefaultSelection", "", "deselectView", "getEmiInstrumentSheetView", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "setOnConvertEmiClickListener", "clickOnLayout", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiInstrumentSheetView extends PGBaseView implements EmiInstrumentSheetViewListener {
    public static final int $stable = 8;
    private EmiInstrumentSheetViewBinding layoutBinding;
    private OnConvertEmiClickListener onConvertEmiClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmiInstrumentSheetView(Context context, Instruments instruments) {
        super(instruments, context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickOnLayout() {
        OnConvertEmiClickListener onConvertEmiClickListener = this.onConvertEmiClickListener;
        if (onConvertEmiClickListener != null) {
            onConvertEmiClickListener.onClick();
        }
    }

    public final PaytmBaseView getEmiInstrumentSheetView() {
        Object systemService = this.context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding = null;
        EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding2 = (EmiInstrumentSheetViewBinding) androidx.databinding.W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.emi_instrument_sheet_view, null, false);
        this.layoutBinding = emiInstrumentSheetViewBinding2;
        if (emiInstrumentSheetViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            emiInstrumentSheetViewBinding2 = null;
        }
        emiInstrumentSheetViewBinding2.emiInstrumentSheet.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.clickOnLayout();
            }
        });
        EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding3 = this.layoutBinding;
        if (emiInstrumentSheetViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            emiInstrumentSheetViewBinding3 = null;
        }
        this.view = emiInstrumentSheetViewBinding3.getRoot();
        EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding4 = this.layoutBinding;
        if (emiInstrumentSheetViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            emiInstrumentSheetViewBinding4 = null;
        }
        TextView textView = emiInstrumentSheetViewBinding4.tvSubtext;
        Resources resources = this.context.getResources();
        int i10 = R.string.pg_emi_subtext;
        textView.setText(resources.getString(i10));
        String str = "EMI" + this.context.getResources().getString(i10);
        EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding5 = this.layoutBinding;
        if (emiInstrumentSheetViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            emiInstrumentSheetViewBinding5 = null;
        }
        emiInstrumentSheetViewBinding5.tvOptionItemPrimaryInfo.setContentDescription(SDKUtility.wordInAString(str, "EMI"));
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getEmiSubventionBanks() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubventionDetails() != null) {
            EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding6 = this.layoutBinding;
            if (emiInstrumentSheetViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                emiInstrumentSheetViewBinding6 = null;
            }
            emiInstrumentSheetViewBinding6.tvGeneralPayModeInfo.setText(this.context.getString(R.string.pg_emi_subvention_available));
            EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding7 = this.layoutBinding;
            if (emiInstrumentSheetViewBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                emiInstrumentSheetViewBinding7 = null;
            }
            emiInstrumentSheetViewBinding7.tvGeneralPayModeInfo.setVisibility(0);
            EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding8 = this.layoutBinding;
            if (emiInstrumentSheetViewBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                emiInstrumentSheetViewBinding8 = null;
            }
            Drawable background = emiInstrumentSheetViewBinding8.tvGeneralPayModeInfo.getBackground();
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            background.setTint(SafeColors.color(context, Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak));
            EmiInstrumentSheetViewBinding emiInstrumentSheetViewBinding9 = this.layoutBinding;
            if (emiInstrumentSheetViewBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            } else {
                emiInstrumentSheetViewBinding = emiInstrumentSheetViewBinding9;
            }
            TextView textView2 = emiInstrumentSheetViewBinding.tvGeneralPayModeInfo;
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            textView2.setTextColor(SafeColors.color(context2, Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong));
        }
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        Intrinsics.checkNotNullParameter(proceedButtonInfo, "proceedButtonInfo");
    }

    public final void setOnConvertEmiClickListener(OnConvertEmiClickListener onConvertEmiClickListener) {
        this.onConvertEmiClickListener = onConvertEmiClickListener;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiInstrumentSheetViewListener
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
    }
}
