package net.one97.paytm.nativesdk.instruments;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.instruments.wallet.view.WalletView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u0014\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0006\u0010\u001b\u001a\u00020\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/InstrumentSelector;", "", "instruments", "", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "directBl", "Lnet/one97/paytm/nativesdk/DirectPaymentBL;", "<init>", "(Ljava/util/List;Lnet/one97/paytm/nativesdk/DirectPaymentBL;)V", "getInstruments", "()Ljava/util/List;", "setInstruments", "(Ljava/util/List;)V", "getDirectBl", "()Lnet/one97/paytm/nativesdk/DirectPaymentBL;", "walletAutoSelected", "", "selectNextInstrument", "instrumentName", "", "selectCurrentInstrument", "instrumentIndex", "", "selectInstrument", "index", "resetInstruments", "", "getNumberOfInstrumentsSelected", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstrumentSelector {
    public static final int $stable = 8;
    private final DirectPaymentBL directBl;
    private List<? extends PaytmBaseView> instruments;
    private boolean walletAutoSelected;

    public InstrumentSelector(List<? extends PaytmBaseView> instruments, DirectPaymentBL directBl) {
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Intrinsics.checkNotNullParameter(directBl, "directBl");
        this.instruments = instruments;
        this.directBl = directBl;
    }

    private final PaytmBaseView selectInstrument(int index) {
        if (ExtensionsKt.hasIndex(this.instruments, index)) {
            while (ExtensionsKt.hasIndex(this.instruments, index) && this.instruments.get(index).isDisabled()) {
                if (this.instruments.get(index) instanceof UpiPushView) {
                    PaytmBaseView paytmBaseView = this.instruments.get(index);
                    Intrinsics.checkNotNull(paytmBaseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView");
                    if (Intrinsics.areEqual(((UpiPushView) paytmBaseView).getTransactionErrorCode(), SDKConstants.UPI_LIMIT_EXCEED_ERROR)) {
                        break;
                    }
                }
                index++;
            }
            if (ExtensionsKt.hasIndex(this.instruments, index)) {
                boolean z10 = this.instruments.get(index) instanceof WalletView;
                if (z10 && this.walletAutoSelected && "ADDANDPAY".equals(this.directBl.getPaymentFlowAvailable()) && "HYBRID".equals(this.directBl.getSelectedPaymentMode())) {
                    index++;
                    if (!ExtensionsKt.hasIndex(this.instruments, index)) {
                        return null;
                    }
                } else if (z10) {
                    this.walletAutoSelected = true;
                }
                return this.instruments.get(index);
            }
        }
        return null;
    }

    public final DirectPaymentBL getDirectBl() {
        return this.directBl;
    }

    public final List<PaytmBaseView> getInstruments() {
        return this.instruments;
    }

    public final int getNumberOfInstrumentsSelected() {
        List<? extends PaytmBaseView> list = this.instruments;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PaytmBaseView paytmBaseView = (PaytmBaseView) obj;
            if (paytmBaseView.isSelected() && !paytmBaseView.isDisabled()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public final void resetInstruments(List<? extends PaytmBaseView> instruments) {
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        this.instruments = instruments;
    }

    public final PaytmBaseView selectCurrentInstrument(int instrumentIndex) {
        if (this.instruments.isEmpty()) {
            return null;
        }
        return selectInstrument(instrumentIndex);
    }

    public final PaytmBaseView selectNextInstrument() {
        int iNextIndex;
        if (this.instruments.isEmpty()) {
            return null;
        }
        List<? extends PaytmBaseView> list = this.instruments;
        ListIterator<? extends PaytmBaseView> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (listIterator.previous().isSelected()) {
                iNextIndex = listIterator.nextIndex();
                return selectInstrument(iNextIndex + 1);
            }
        }
        iNextIndex = -1;
        return selectInstrument(iNextIndex + 1);
    }

    public final void setInstruments(List<? extends PaytmBaseView> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.instruments = list;
    }

    public final PaytmBaseView selectNextInstrument(String instrumentName) {
        Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
        if (this.instruments.isEmpty()) {
            return null;
        }
        Iterator<? extends PaytmBaseView> it2 = this.instruments.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (StringsKt.equals(instrumentName, it2.next().getInstrumentName(), true)) {
                return selectInstrument(i10 + 1);
            }
            i10++;
        }
        i10 = -1;
        return selectInstrument(i10 + 1);
    }
}
