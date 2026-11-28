package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/CashBackInstrument;", "Lnet/one97/paytm/common/entity/IJRDataModel;", SDKConstants.KEY_PAYMODE, "", SFMiYa.INTENT_OFFER_LIST, "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/CashBackOfferInfo;", "Lkotlin/collections/ArrayList;", "subOffers", "Lnet/one97/paytm/scanner/models/singleapi/SubOffers;", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Lnet/one97/paytm/scanner/models/singleapi/SubOffers;)V", "getPaymode", "()Ljava/lang/String;", "setPaymode", "(Ljava/lang/String;)V", "getOffers", "()Ljava/util/ArrayList;", "getSubOffers", "()Lnet/one97/paytm/scanner/models/singleapi/SubOffers;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CashBackInstrument implements IJRDataModel {

    @SerializedName(SFMiYa.INTENT_OFFER_LIST)
    private final ArrayList<CashBackOfferInfo> offers;

    @SerializedName(SDKConstants.KEY_PAYMODE)
    private String paymode;

    @SerializedName("subOffers")
    private final SubOffers subOffers;

    public CashBackInstrument(String str, ArrayList<CashBackOfferInfo> arrayList, SubOffers subOffers) {
        this.paymode = str;
        this.offers = arrayList;
        this.subOffers = subOffers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CashBackInstrument copy$default(CashBackInstrument cashBackInstrument, String str, ArrayList arrayList, SubOffers subOffers, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cashBackInstrument.paymode;
        }
        if ((i10 & 2) != 0) {
            arrayList = cashBackInstrument.offers;
        }
        if ((i10 & 4) != 0) {
            subOffers = cashBackInstrument.subOffers;
        }
        return cashBackInstrument.copy(str, arrayList, subOffers);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymode() {
        return this.paymode;
    }

    public final ArrayList<CashBackOfferInfo> component2() {
        return this.offers;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SubOffers getSubOffers() {
        return this.subOffers;
    }

    public final CashBackInstrument copy(String paymode, ArrayList<CashBackOfferInfo> offers, SubOffers subOffers) {
        return new CashBackInstrument(paymode, offers, subOffers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashBackInstrument)) {
            return false;
        }
        CashBackInstrument cashBackInstrument = (CashBackInstrument) other;
        return Intrinsics.areEqual(this.paymode, cashBackInstrument.paymode) && Intrinsics.areEqual(this.offers, cashBackInstrument.offers) && Intrinsics.areEqual(this.subOffers, cashBackInstrument.subOffers);
    }

    public final ArrayList<CashBackOfferInfo> getOffers() {
        return this.offers;
    }

    public final String getPaymode() {
        return this.paymode;
    }

    public final SubOffers getSubOffers() {
        return this.subOffers;
    }

    public int hashCode() {
        String str = this.paymode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<CashBackOfferInfo> arrayList = this.offers;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        SubOffers subOffers = this.subOffers;
        return iHashCode2 + (subOffers != null ? subOffers.hashCode() : 0);
    }

    public final void setPaymode(String str) {
        this.paymode = str;
    }

    public String toString() {
        return "CashBackInstrument(paymode=" + this.paymode + ", offers=" + this.offers + ", subOffers=" + this.subOffers + ")";
    }

    public /* synthetic */ CashBackInstrument(String str, ArrayList arrayList, SubOffers subOffers, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, arrayList, (i10 & 4) != 0 ? null : subOffers);
    }
}
