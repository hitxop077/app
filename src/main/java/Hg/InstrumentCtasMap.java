package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.Lx1jI, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJL\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b$\u0010\u000b\"\u0004\b%\u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b&\u0010\u000b\"\u0004\b'\u0010!¨\u0006("}, d2 = {"LHg/Lx1jI;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LHg/LNd998w;", SDKConstants.CTA_ID_CHECK_BALANCE, "viewUpiLite", "reactivateLite", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "viewDetailsCTA", "<init>", "(LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;)V", "component1", "()LHg/LNd998w;", "component2", "component3", "component4", "component5", "copy", "(LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;LHg/LNd998w;)LHg/Lx1jI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LHg/LNd998w;", "getCheckBalance", "getViewUpiLite", "setViewUpiLite", "(LHg/LNd998w;)V", "getReactivateLite", "setReactivateLite", "getDescription", "setDescription", "getViewDetailsCTA", "setViewDetailsCTA", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentCtasMap extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("ACCOUNT_CHECK_BALANCE")
    private final CtaMap checkBalance;

    @SerializedName(CJRQRScanResultModel.DESCRIPTION)
    private CtaMap description;

    @SerializedName("REACTIVATE_LITE")
    private CtaMap reactivateLite;

    @SerializedName("VIEW_DETAILS_CTA")
    private CtaMap viewDetailsCTA;

    @SerializedName("VIEW_UPI_LITE")
    private CtaMap viewUpiLite;

    public InstrumentCtasMap() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ InstrumentCtasMap copy$default(InstrumentCtasMap instrumentCtasMap, CtaMap ctaMap, CtaMap ctaMap2, CtaMap ctaMap3, CtaMap ctaMap4, CtaMap ctaMap5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ctaMap = instrumentCtasMap.checkBalance;
        }
        if ((i10 & 2) != 0) {
            ctaMap2 = instrumentCtasMap.viewUpiLite;
        }
        if ((i10 & 4) != 0) {
            ctaMap3 = instrumentCtasMap.reactivateLite;
        }
        if ((i10 & 8) != 0) {
            ctaMap4 = instrumentCtasMap.description;
        }
        if ((i10 & 16) != 0) {
            ctaMap5 = instrumentCtasMap.viewDetailsCTA;
        }
        CtaMap ctaMap6 = ctaMap5;
        CtaMap ctaMap7 = ctaMap3;
        return instrumentCtasMap.copy(ctaMap, ctaMap2, ctaMap7, ctaMap4, ctaMap6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CtaMap getCheckBalance() {
        return this.checkBalance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CtaMap getViewUpiLite() {
        return this.viewUpiLite;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CtaMap getReactivateLite() {
        return this.reactivateLite;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CtaMap getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CtaMap getViewDetailsCTA() {
        return this.viewDetailsCTA;
    }

    public final InstrumentCtasMap copy(CtaMap checkBalance, CtaMap viewUpiLite, CtaMap reactivateLite, CtaMap description, CtaMap viewDetailsCTA) {
        return new InstrumentCtasMap(checkBalance, viewUpiLite, reactivateLite, description, viewDetailsCTA);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentCtasMap)) {
            return false;
        }
        InstrumentCtasMap instrumentCtasMap = (InstrumentCtasMap) other;
        return Intrinsics.areEqual(this.checkBalance, instrumentCtasMap.checkBalance) && Intrinsics.areEqual(this.viewUpiLite, instrumentCtasMap.viewUpiLite) && Intrinsics.areEqual(this.reactivateLite, instrumentCtasMap.reactivateLite) && Intrinsics.areEqual(this.description, instrumentCtasMap.description) && Intrinsics.areEqual(this.viewDetailsCTA, instrumentCtasMap.viewDetailsCTA);
    }

    public final CtaMap getCheckBalance() {
        return this.checkBalance;
    }

    public final CtaMap getDescription() {
        return this.description;
    }

    public final CtaMap getReactivateLite() {
        return this.reactivateLite;
    }

    public final CtaMap getViewDetailsCTA() {
        return this.viewDetailsCTA;
    }

    public final CtaMap getViewUpiLite() {
        return this.viewUpiLite;
    }

    public int hashCode() {
        CtaMap ctaMap = this.checkBalance;
        int iHashCode = (ctaMap == null ? 0 : ctaMap.hashCode()) * 31;
        CtaMap ctaMap2 = this.viewUpiLite;
        int iHashCode2 = (iHashCode + (ctaMap2 == null ? 0 : ctaMap2.hashCode())) * 31;
        CtaMap ctaMap3 = this.reactivateLite;
        int iHashCode3 = (iHashCode2 + (ctaMap3 == null ? 0 : ctaMap3.hashCode())) * 31;
        CtaMap ctaMap4 = this.description;
        int iHashCode4 = (iHashCode3 + (ctaMap4 == null ? 0 : ctaMap4.hashCode())) * 31;
        CtaMap ctaMap5 = this.viewDetailsCTA;
        return iHashCode4 + (ctaMap5 != null ? ctaMap5.hashCode() : 0);
    }

    public final void setDescription(CtaMap ctaMap) {
        this.description = ctaMap;
    }

    public final void setReactivateLite(CtaMap ctaMap) {
        this.reactivateLite = ctaMap;
    }

    public final void setViewDetailsCTA(CtaMap ctaMap) {
        this.viewDetailsCTA = ctaMap;
    }

    public final void setViewUpiLite(CtaMap ctaMap) {
        this.viewUpiLite = ctaMap;
    }

    public String toString() {
        return "InstrumentCtasMap(checkBalance=" + this.checkBalance + ", viewUpiLite=" + this.viewUpiLite + ", reactivateLite=" + this.reactivateLite + ", description=" + this.description + ", viewDetailsCTA=" + this.viewDetailsCTA + ")";
    }

    public /* synthetic */ InstrumentCtasMap(CtaMap ctaMap, CtaMap ctaMap2, CtaMap ctaMap3, CtaMap ctaMap4, CtaMap ctaMap5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : ctaMap, (i10 & 2) != 0 ? null : ctaMap2, (i10 & 4) != 0 ? null : ctaMap3, (i10 & 8) != 0 ? null : ctaMap4, (i10 & 16) != 0 ? null : ctaMap5);
    }

    public InstrumentCtasMap(CtaMap ctaMap, CtaMap ctaMap2, CtaMap ctaMap3, CtaMap ctaMap4, CtaMap ctaMap5) {
        this.checkBalance = ctaMap;
        this.viewUpiLite = ctaMap2;
        this.reactivateLite = ctaMap3;
        this.description = ctaMap4;
        this.viewDetailsCTA = ctaMap5;
    }
}
