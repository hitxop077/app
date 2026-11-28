package p537ri;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: ri.Lx1jI, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012(\b\u0002\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0088\u0001\u0010\u001d\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022(\b\u0002\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b)\u0010\u0013R:\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b0\u0010\u0019R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b1\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b2\u0010\u0019¨\u00063"}, d2 = {"Lri/Lx1jI;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "Lri/N1vNRFSd;", SFMiYa.EXTRA_CATERGORY, "Ljava/util/HashMap;", "", "Lri/HicDZW;", "Lkotlin/collections/HashMap;", "bottomSheet", "Lri/GU39Hcg;", "topWidget", "requestId", "respCode", "respMessage", "status", "<init>", "(Ljava/util/List;Ljava/util/HashMap;Lri/GU39Hcg;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/util/HashMap;", "component3", "()Lri/GU39Hcg;", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "copy", "(Ljava/util/List;Ljava/util/HashMap;Lri/GU39Hcg;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lri/Lx1jI;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getCategories", "Ljava/util/HashMap;", "getBottomSheet", "Lri/GU39Hcg;", "getTopWidget", "Ljava/lang/String;", "getRequestId", "getRespCode", "getRespMessage", "getStatus", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PassbookAccountsV2 extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("bottomSheet")
    private final HashMap<String, InstrumentBottomSheet> bottomSheet;

    @SerializedName(SFMiYa.EXTRA_CATERGORY)
    private final List<Category> categories;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respCode")
    private final String respCode;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName("status")
    private final String status;

    @SerializedName("topWidget")
    private final Instrument topWidget;

    public PassbookAccountsV2() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PassbookAccountsV2 copy$default(PassbookAccountsV2 passbookAccountsV2, List list, HashMap map, Instrument instrument, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = passbookAccountsV2.categories;
        }
        if ((i10 & 2) != 0) {
            map = passbookAccountsV2.bottomSheet;
        }
        if ((i10 & 4) != 0) {
            instrument = passbookAccountsV2.topWidget;
        }
        if ((i10 & 8) != 0) {
            str = passbookAccountsV2.requestId;
        }
        if ((i10 & 16) != 0) {
            str2 = passbookAccountsV2.respCode;
        }
        if ((i10 & 32) != 0) {
            str3 = passbookAccountsV2.respMessage;
        }
        if ((i10 & 64) != 0) {
            str4 = passbookAccountsV2.status;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        Instrument instrument2 = instrument;
        return passbookAccountsV2.copy(list, map, instrument2, str, str7, str5, str6);
    }

    public final List<Category> component1() {
        return this.categories;
    }

    public final HashMap<String, InstrumentBottomSheet> component2() {
        return this.bottomSheet;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Instrument getTopWidget() {
        return this.topWidget;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final PassbookAccountsV2 copy(List<Category> categories, HashMap<String, InstrumentBottomSheet> bottomSheet, Instrument topWidget, String requestId, String respCode, String respMessage, String status) {
        return new PassbookAccountsV2(categories, bottomSheet, topWidget, requestId, respCode, respMessage, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassbookAccountsV2)) {
            return false;
        }
        PassbookAccountsV2 passbookAccountsV2 = (PassbookAccountsV2) other;
        return Intrinsics.areEqual(this.categories, passbookAccountsV2.categories) && Intrinsics.areEqual(this.bottomSheet, passbookAccountsV2.bottomSheet) && Intrinsics.areEqual(this.topWidget, passbookAccountsV2.topWidget) && Intrinsics.areEqual(this.requestId, passbookAccountsV2.requestId) && Intrinsics.areEqual(this.respCode, passbookAccountsV2.respCode) && Intrinsics.areEqual(this.respMessage, passbookAccountsV2.respMessage) && Intrinsics.areEqual(this.status, passbookAccountsV2.status);
    }

    public final HashMap<String, InstrumentBottomSheet> getBottomSheet() {
        return this.bottomSheet;
    }

    public final List<Category> getCategories() {
        return this.categories;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Instrument getTopWidget() {
        return this.topWidget;
    }

    public int hashCode() {
        List<Category> list = this.categories;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        HashMap<String, InstrumentBottomSheet> map = this.bottomSheet;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Instrument instrument = this.topWidget;
        int iHashCode3 = (iHashCode2 + (instrument == null ? 0 : instrument.hashCode())) * 31;
        String str = this.requestId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.respCode;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respMessage;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PassbookAccountsV2(categories=" + this.categories + ", bottomSheet=" + this.bottomSheet + ", topWidget=" + this.topWidget + ", requestId=" + this.requestId + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", status=" + this.status + ")";
    }

    public /* synthetic */ PassbookAccountsV2(List list, HashMap map, Instrument instrument, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : instrument, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4);
    }

    public PassbookAccountsV2(List<Category> list, HashMap<String, InstrumentBottomSheet> map, Instrument instrument, String str, String str2, String str3, String str4) {
        this.categories = list;
        this.bottomSheet = map;
        this.topWidget = instrument;
        this.requestId = str;
        this.respCode = str2;
        this.respMessage = str3;
        this.status = str4;
    }
}
