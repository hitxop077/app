package net.one97.paytm.nativesdk.bank_mandate.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.bank_mandate.listeners.BankMandateInstrumentSheetViewListener;
import net.one97.paytm.nativesdk.bank_mandate.listeners.OnConvertBankMandateClickListener;
import net.one97.paytm.nativesdk.databinding.BankMandateInstrumentSheetViewBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\b\u0010\u0019\u001a\u00020\u000eH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/bank_mandate/view/BankMandateInstrumentSheetView;", "Lnet/one97/paytm/nativesdk/instruments/PGBaseView;", "Lnet/one97/paytm/nativesdk/bank_mandate/listeners/BankMandateInstrumentSheetViewListener;", "context", "Landroid/content/Context;", "instruments", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;)V", "layoutBinding", "Lnet/one97/paytm/nativesdk/databinding/BankMandateInstrumentSheetViewBinding;", "onConvertBankMandateClickListener", "Lnet/one97/paytm/nativesdk/bank_mandate/listeners/OnConvertBankMandateClickListener;", "onProceedButtonClicked", "", "proceedButtonInfo", "Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;", "closeView", "openAutoInstrument", "isDefaultSelection", "", "deselectView", "getBankMandateInstrumentSheetView", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "setOnConvertBankMandateClickListener", "clickOnLayout", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMandateInstrumentSheetView extends PGBaseView implements BankMandateInstrumentSheetViewListener {
    public static final int $stable = 8;
    private BankMandateInstrumentSheetViewBinding layoutBinding;
    private OnConvertBankMandateClickListener onConvertBankMandateClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankMandateInstrumentSheetView(Context context, Instruments instruments) {
        super(instruments, context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickOnLayout() {
        OnConvertBankMandateClickListener onConvertBankMandateClickListener = this.onConvertBankMandateClickListener;
        if (onConvertBankMandateClickListener != null) {
            onConvertBankMandateClickListener.onClick();
        }
    }

    public final PaytmBaseView getBankMandateInstrumentSheetView() {
        Object systemService = this.context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        BankMandateInstrumentSheetViewBinding bankMandateInstrumentSheetViewBinding = null;
        BankMandateInstrumentSheetViewBinding bankMandateInstrumentSheetViewBinding2 = (BankMandateInstrumentSheetViewBinding) androidx.databinding.W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.bank_mandate_instrument_sheet_view, null, false);
        this.layoutBinding = bankMandateInstrumentSheetViewBinding2;
        if (bankMandateInstrumentSheetViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            bankMandateInstrumentSheetViewBinding2 = null;
        }
        bankMandateInstrumentSheetViewBinding2.bankMandateInstrumentSheet.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.clickOnLayout();
            }
        });
        String string = this.context.getString(R.string.pg_subs_bank_account_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R.string.pg_subs_e_nach_grid_label);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        BankMandateInstrumentSheetViewBinding bankMandateInstrumentSheetViewBinding3 = this.layoutBinding;
        if (bankMandateInstrumentSheetViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            bankMandateInstrumentSheetViewBinding3 = null;
        }
        bankMandateInstrumentSheetViewBinding3.tvOptionItemPrimaryInfo.setText(string + string2);
        BankMandateInstrumentSheetViewBinding bankMandateInstrumentSheetViewBinding4 = this.layoutBinding;
        if (bankMandateInstrumentSheetViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            bankMandateInstrumentSheetViewBinding = bankMandateInstrumentSheetViewBinding4;
        }
        this.view = bankMandateInstrumentSheetViewBinding.getRoot();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        Intrinsics.checkNotNullParameter(proceedButtonInfo, "proceedButtonInfo");
    }

    public final void setOnConvertBankMandateClickListener(OnConvertBankMandateClickListener onConvertBankMandateClickListener) {
        this.onConvertBankMandateClickListener = onConvertBankMandateClickListener;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.BankMandateInstrumentSheetViewListener
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
    }
}
