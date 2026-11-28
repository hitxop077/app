package net.one97.paytm.nativesdk.paymethods.viewmodel;

import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/viewmodel/SingleInstrumentListHandler;", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/InstrumentListHandler;", "list", "", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "<init>", "(Ljava/util/List;)V", "initialInstruments", "otherInstruments", "", "getInitialInstruments", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "", "showOtherPaymentOptions", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SingleInstrumentListHandler extends InstrumentListHandler {
    public static final int $stable = 8;
    private List<? extends PaymentInstrumentView> initialInstruments;
    private List<PaymentInstrumentView> otherInstruments;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInstrumentListHandler(List<? extends PaymentInstrumentView> list) {
        super(list);
        Intrinsics.checkNotNullParameter(list, "list");
        this.initialInstruments = new ArrayList();
        this.otherInstruments = new ArrayList();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentListHandler
    public List<PaymentInstrumentView> getInitialInstruments() {
        List<PaymentInstrumentView> list = this.otherInstruments;
        int i10 = 0;
        if ((list == null || list.isEmpty()) && !getLinearListItems().isEmpty()) {
            Iterator<PaymentInstrumentView> it2 = getLinearListItems().iterator();
            int i11 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i11 = -1;
                    break;
                }
                PaymentInstrumentView next = it2.next();
                if (!next.getIsDisabled() && !(next instanceof PaymentInstrumentView.UpiOnboardingView)) {
                    break;
                }
                i11++;
            }
            if (i11 != -1) {
                this.initialInstruments = CollectionsKt.listOf(getLinearListItems().get(i11));
                this.otherInstruments.addAll(CollectionsKt.plus((Collection) getInstrumentList().subList(0, i11), (Iterable) getInstrumentList().subList(i11 + 1, getInstrumentList().size())));
            }
        } else if (ExtensionsKt.isNotNullNotEmpty(this.otherInstruments) && ExtensionsKt.isNotNullNotEmpty(getLinearListItems())) {
            Iterator<PaymentInstrumentView> it3 = this.otherInstruments.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    i10 = -1;
                    break;
                }
                PaymentInstrumentView next2 = it3.next();
                if (!next2.getIsDisabled() && !next2.isGridItem()) {
                    break;
                }
                i10++;
            }
            if (i10 != -1) {
                this.initialInstruments = CollectionsKt.listOf(this.otherInstruments.remove(i10));
            }
        }
        return this.initialInstruments;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentListHandler
    public void reset() {
        super.reset();
        this.otherInstruments.clear();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentListHandler
    public boolean showOtherPaymentOptions() {
        return false;
    }
}
