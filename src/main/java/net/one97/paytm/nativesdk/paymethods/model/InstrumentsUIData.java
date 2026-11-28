package net.one97.paytm.nativesdk.paymethods.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00124\b\u0002\u0010\b\u001a.\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\tj\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u0001`\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J5\u0010\u001d\u001a.\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\tj\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u0001`\u000bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000524\b\u0002\u0010\b\u001a.\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\tj\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u0001`\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R=\u0010\b\u001a.\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\tj\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u0001`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0012¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/InstrumentsUIData;", "", "otherPaymentsVisibility", "", "linearList", "", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "gridList", "instrumentCategory", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "showGridHeader", "showGridView", "isFromAppInvokeOtherOption", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;ZZZ)V", "getOtherPaymentsVisibility", "()Z", "getLinearList", "()Ljava/util/List;", "getGridList", "getInstrumentCategory", "()Ljava/util/LinkedHashMap;", "getShowGridHeader", "getShowGridView", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentsUIData {
    public static final int $stable = 8;
    private final List<PaymentInstrumentView> gridList;
    private final LinkedHashMap<String, List<PaymentInstrumentView>> instrumentCategory;
    private final boolean isFromAppInvokeOtherOption;
    private final List<PaymentInstrumentView> linearList;
    private final boolean otherPaymentsVisibility;
    private final boolean showGridHeader;
    private final boolean showGridView;

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentsUIData(boolean z10, List<? extends PaymentInstrumentView> list, List<? extends PaymentInstrumentView> list2, LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap, boolean z11, boolean z12, boolean z13) {
        this.otherPaymentsVisibility = z10;
        this.linearList = list;
        this.gridList = list2;
        this.instrumentCategory = linkedHashMap;
        this.showGridHeader = z11;
        this.showGridView = z12;
        this.isFromAppInvokeOtherOption = z13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstrumentsUIData copy$default(InstrumentsUIData instrumentsUIData, boolean z10, List list, List list2, LinkedHashMap linkedHashMap, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = instrumentsUIData.otherPaymentsVisibility;
        }
        if ((i10 & 2) != 0) {
            list = instrumentsUIData.linearList;
        }
        if ((i10 & 4) != 0) {
            list2 = instrumentsUIData.gridList;
        }
        if ((i10 & 8) != 0) {
            linkedHashMap = instrumentsUIData.instrumentCategory;
        }
        if ((i10 & 16) != 0) {
            z11 = instrumentsUIData.showGridHeader;
        }
        if ((i10 & 32) != 0) {
            z12 = instrumentsUIData.showGridView;
        }
        if ((i10 & 64) != 0) {
            z13 = instrumentsUIData.isFromAppInvokeOtherOption;
        }
        boolean z14 = z12;
        boolean z15 = z13;
        boolean z16 = z11;
        List list3 = list2;
        return instrumentsUIData.copy(z10, list, list3, linkedHashMap, z16, z14, z15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOtherPaymentsVisibility() {
        return this.otherPaymentsVisibility;
    }

    public final List<PaymentInstrumentView> component2() {
        return this.linearList;
    }

    public final List<PaymentInstrumentView> component3() {
        return this.gridList;
    }

    public final LinkedHashMap<String, List<PaymentInstrumentView>> component4() {
        return this.instrumentCategory;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowGridHeader() {
        return this.showGridHeader;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowGridView() {
        return this.showGridView;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsFromAppInvokeOtherOption() {
        return this.isFromAppInvokeOtherOption;
    }

    public final InstrumentsUIData copy(boolean otherPaymentsVisibility, List<? extends PaymentInstrumentView> linearList, List<? extends PaymentInstrumentView> gridList, LinkedHashMap<String, List<PaymentInstrumentView>> instrumentCategory, boolean showGridHeader, boolean showGridView, boolean isFromAppInvokeOtherOption) {
        return new InstrumentsUIData(otherPaymentsVisibility, linearList, gridList, instrumentCategory, showGridHeader, showGridView, isFromAppInvokeOtherOption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentsUIData)) {
            return false;
        }
        InstrumentsUIData instrumentsUIData = (InstrumentsUIData) other;
        return this.otherPaymentsVisibility == instrumentsUIData.otherPaymentsVisibility && Intrinsics.areEqual(this.linearList, instrumentsUIData.linearList) && Intrinsics.areEqual(this.gridList, instrumentsUIData.gridList) && Intrinsics.areEqual(this.instrumentCategory, instrumentsUIData.instrumentCategory) && this.showGridHeader == instrumentsUIData.showGridHeader && this.showGridView == instrumentsUIData.showGridView && this.isFromAppInvokeOtherOption == instrumentsUIData.isFromAppInvokeOtherOption;
    }

    public final List<PaymentInstrumentView> getGridList() {
        return this.gridList;
    }

    public final LinkedHashMap<String, List<PaymentInstrumentView>> getInstrumentCategory() {
        return this.instrumentCategory;
    }

    public final List<PaymentInstrumentView> getLinearList() {
        return this.linearList;
    }

    public final boolean getOtherPaymentsVisibility() {
        return this.otherPaymentsVisibility;
    }

    public final boolean getShowGridHeader() {
        return this.showGridHeader;
    }

    public final boolean getShowGridView() {
        return this.showGridView;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.otherPaymentsVisibility) * 31;
        List<PaymentInstrumentView> list = this.linearList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PaymentInstrumentView> list2 = this.gridList;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap = this.instrumentCategory;
        return ((((((iHashCode3 + (linkedHashMap != null ? linkedHashMap.hashCode() : 0)) * 31) + Boolean.hashCode(this.showGridHeader)) * 31) + Boolean.hashCode(this.showGridView)) * 31) + Boolean.hashCode(this.isFromAppInvokeOtherOption);
    }

    public final boolean isFromAppInvokeOtherOption() {
        return this.isFromAppInvokeOtherOption;
    }

    public String toString() {
        return "InstrumentsUIData(otherPaymentsVisibility=" + this.otherPaymentsVisibility + ", linearList=" + this.linearList + ", gridList=" + this.gridList + ", instrumentCategory=" + this.instrumentCategory + ", showGridHeader=" + this.showGridHeader + ", showGridView=" + this.showGridView + ", isFromAppInvokeOtherOption=" + this.isFromAppInvokeOtherOption + ")";
    }

    public /* synthetic */ InstrumentsUIData(boolean z10, List list, List list2, LinkedHashMap linkedHashMap, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, list, list2, (i10 & 8) != 0 ? null : linkedHashMap, z11, z12, (i10 & 64) != 0 ? false : z13);
    }
}
