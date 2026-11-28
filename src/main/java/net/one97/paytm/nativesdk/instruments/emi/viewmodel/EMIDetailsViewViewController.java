package net.one97.paytm.nativesdk.instruments.emi.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EMIDetailsViewViewController;", "", "<init>", "()V", "discountVisibility", "Landroidx/databinding/ObservableInt;", "getDiscountVisibility", "()Landroidx/databinding/ObservableInt;", "cashBackVisibility", "getCashBackVisibility", "effectivePriceVisibility", "getEffectivePriceVisibility", "emiGratificationVisibility", "getEmiGratificationVisibility", "emiDiscountVisibility", "getEmiDiscountVisibility", "valueBold", "Landroidx/databinding/ObservableBoolean;", "getValueBold", "()Landroidx/databinding/ObservableBoolean;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EMIDetailsViewViewController {
    public static final int $stable = 8;
    private final ObservableInt discountVisibility = new ObservableInt(8);
    private final ObservableInt cashBackVisibility = new ObservableInt(8);
    private final ObservableInt effectivePriceVisibility = new ObservableInt(8);
    private final ObservableInt emiGratificationVisibility = new ObservableInt(8);
    private final ObservableInt emiDiscountVisibility = new ObservableInt(8);
    private final ObservableBoolean valueBold = new ObservableBoolean(false);

    public final ObservableInt getCashBackVisibility() {
        return this.cashBackVisibility;
    }

    public final ObservableInt getDiscountVisibility() {
        return this.discountVisibility;
    }

    public final ObservableInt getEffectivePriceVisibility() {
        return this.effectivePriceVisibility;
    }

    public final ObservableInt getEmiDiscountVisibility() {
        return this.emiDiscountVisibility;
    }

    public final ObservableInt getEmiGratificationVisibility() {
        return this.emiGratificationVisibility;
    }

    public final ObservableBoolean getValueBold() {
        return this.valueBold;
    }
}
