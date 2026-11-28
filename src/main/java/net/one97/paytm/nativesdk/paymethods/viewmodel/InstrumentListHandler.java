package net.one97.paytm.nativesdk.paymethods.viewmodel;

import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0014\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\u0006R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\u0006¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/viewmodel/InstrumentListHandler;", "", "list", "", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "setList", "instrumentList", "getInstrumentList", "setInstrumentList", "linearListItems", "getLinearListItems", "setLinearListItems", "initializeData", "", "setListUpdated", "updatedList", "getInitialInstruments", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "getListInstruments", "showOtherPaymentOptions", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class InstrumentListHandler {
    public static final int $stable = 8;
    private List<? extends PaymentInstrumentView> instrumentList;
    private List<? extends PaymentInstrumentView> linearListItems;
    private List<? extends PaymentInstrumentView> list;

    public InstrumentListHandler(List<? extends PaymentInstrumentView> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.instrumentList = new ArrayList();
        this.linearListItems = new ArrayList();
        initializeData();
    }

    private final void initializeData() {
        List<? extends PaymentInstrumentView> list = this.list;
        this.instrumentList = list;
        this.linearListItems = list;
    }

    public List<PaymentInstrumentView> getInitialInstruments() {
        return this.linearListItems;
    }

    public final List<PaymentInstrumentView> getInstrumentList() {
        return this.instrumentList;
    }

    public final List<PaymentInstrumentView> getLinearListItems() {
        return this.linearListItems;
    }

    public final List<PaymentInstrumentView> getList() {
        return this.list;
    }

    public final List<PaymentInstrumentView> getListInstruments() {
        return this.linearListItems;
    }

    public void reset() {
        this.instrumentList = CollectionsKt.emptyList();
        this.linearListItems = CollectionsKt.emptyList();
    }

    public final void setInstrumentList(List<? extends PaymentInstrumentView> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.instrumentList = list;
    }

    public final void setLinearListItems(List<? extends PaymentInstrumentView> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.linearListItems = list;
    }

    public final void setList(List<? extends PaymentInstrumentView> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }

    public final void setListUpdated(List<? extends PaymentInstrumentView> updatedList) {
        Intrinsics.checkNotNullParameter(updatedList, "updatedList");
        this.list = updatedList;
        initializeData();
    }

    public boolean showOtherPaymentOptions() {
        return false;
    }
}
