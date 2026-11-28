package p537ri;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: ri.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B¨\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u001b\b\u0002\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u0011\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J\u0012\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u0011\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0018J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0018J±\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u001b\b\u0002\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u0011\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b0\u00101R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b6\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b7\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b9\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b:\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b;\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b<\u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\b>\u0010#R-\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u0011\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010%R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\bA\u0010\u0018R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00102\u001a\u0004\bB\u0010\u0018¨\u0006C"}, d2 = {"Lri/GU39Hcg;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "cardType", "deeplink", "Lri/XbU7b;", "desc", "designId", "Lri/W7Cnq5;", SFMiYa.KEY_SEATS_INFO, "instrumentType", "label", "logoUrl", "Lri/JQAVH;", "meta", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "filterIdentifier", "subtitle", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lri/XbU7b;Ljava/lang/String;Lri/W7Cnq5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lri/JQAVH;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lri/XbU7b;", "component4", "component5", "()Lri/W7Cnq5;", "component6", "component7", "component8", "component9", "()Lri/JQAVH;", "component10", "()Ljava/util/Map;", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Lri/XbU7b;Ljava/lang/String;Lri/W7Cnq5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lri/JQAVH;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lri/GU39Hcg;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCardType", "getDeeplink", "Lri/XbU7b;", "getDesc", "getDesignId", "Lri/W7Cnq5;", "getInfo", "getInstrumentType", "getLabel", "getLogoUrl", "Lri/JQAVH;", "getMeta", "Ljava/util/Map;", "getFilterIdentifier", "getSubtitle", "getTitle", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Instrument extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("cardType")
    private final String cardType;

    @SerializedName("deeplink")
    private final String deeplink;

    @SerializedName("desc")
    private final Desc desc;

    @SerializedName("designId")
    private final String designId;

    @SerializedName("filterIdentifier")
    private final Map<String, Object> filterIdentifier;

    @SerializedName(SFMiYa.KEY_SEATS_INFO)
    private final Info info;

    @SerializedName("instrumentType")
    private final String instrumentType;

    @SerializedName("label")
    private final String label;

    @SerializedName("logoUrl")
    private final String logoUrl;

    @SerializedName("meta")
    private final Meta meta;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("title")
    private final String title;

    public Instrument() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Instrument copy$default(Instrument instrument, String str, String str2, Desc xbU7b, String str3, Info w7Cnq5, String str4, String str5, String str6, Meta jqavh, Map map, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = instrument.cardType;
        }
        if ((i10 & 2) != 0) {
            str2 = instrument.deeplink;
        }
        if ((i10 & 4) != 0) {
            xbU7b = instrument.desc;
        }
        if ((i10 & 8) != 0) {
            str3 = instrument.designId;
        }
        if ((i10 & 16) != 0) {
            w7Cnq5 = instrument.info;
        }
        if ((i10 & 32) != 0) {
            str4 = instrument.instrumentType;
        }
        if ((i10 & 64) != 0) {
            str5 = instrument.label;
        }
        if ((i10 & 128) != 0) {
            str6 = instrument.logoUrl;
        }
        if ((i10 & 256) != 0) {
            jqavh = instrument.meta;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            map = instrument.filterIdentifier;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str7 = instrument.subtitle;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            str8 = instrument.title;
        }
        String str9 = str7;
        String str10 = str8;
        Meta jqavh2 = jqavh;
        Map map2 = map;
        String str11 = str5;
        String str12 = str6;
        Info w7Cnq6 = w7Cnq5;
        String str13 = str4;
        return instrument.copy(str, str2, xbU7b, str3, w7Cnq6, str13, str11, str12, jqavh2, map2, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    public final Map<String, Object> component10() {
        return this.filterIdentifier;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Desc getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDesignId() {
        return this.designId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Info getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInstrumentType() {
        return this.instrumentType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    public final Instrument copy(String cardType, String deeplink, Desc desc, String designId, Info info, String instrumentType, String label, String logoUrl, Meta meta, Map<String, Object> filterIdentifier, String subtitle, String title) {
        return new Instrument(cardType, deeplink, desc, designId, info, instrumentType, label, logoUrl, meta, filterIdentifier, subtitle, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Instrument)) {
            return false;
        }
        Instrument instrument = (Instrument) other;
        return Intrinsics.areEqual(this.cardType, instrument.cardType) && Intrinsics.areEqual(this.deeplink, instrument.deeplink) && Intrinsics.areEqual(this.desc, instrument.desc) && Intrinsics.areEqual(this.designId, instrument.designId) && Intrinsics.areEqual(this.info, instrument.info) && Intrinsics.areEqual(this.instrumentType, instrument.instrumentType) && Intrinsics.areEqual(this.label, instrument.label) && Intrinsics.areEqual(this.logoUrl, instrument.logoUrl) && Intrinsics.areEqual(this.meta, instrument.meta) && Intrinsics.areEqual(this.filterIdentifier, instrument.filterIdentifier) && Intrinsics.areEqual(this.subtitle, instrument.subtitle) && Intrinsics.areEqual(this.title, instrument.title);
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final Desc getDesc() {
        return this.desc;
    }

    public final String getDesignId() {
        return this.designId;
    }

    public final Map<String, Object> getFilterIdentifier() {
        return this.filterIdentifier;
    }

    public final Info getInfo() {
        return this.info;
    }

    public final String getInstrumentType() {
        return this.instrumentType;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.cardType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deeplink;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Desc xbU7b = this.desc;
        int iHashCode3 = (iHashCode2 + (xbU7b == null ? 0 : xbU7b.hashCode())) * 31;
        String str3 = this.designId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Info w7Cnq5 = this.info;
        int iHashCode5 = (iHashCode4 + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 31;
        String str4 = this.instrumentType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.label;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.logoUrl;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Meta jqavh = this.meta;
        int iHashCode9 = (iHashCode8 + (jqavh == null ? 0 : jqavh.hashCode())) * 31;
        Map<String, Object> map = this.filterIdentifier;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        String str7 = this.subtitle;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.title;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "Instrument(cardType=" + this.cardType + ", deeplink=" + this.deeplink + ", desc=" + this.desc + ", designId=" + this.designId + ", info=" + this.info + ", instrumentType=" + this.instrumentType + ", label=" + this.label + ", logoUrl=" + this.logoUrl + ", meta=" + this.meta + ", filterIdentifier=" + this.filterIdentifier + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
    }

    public /* synthetic */ Instrument(String str, String str2, Desc xbU7b, String str3, Info w7Cnq5, String str4, String str5, String str6, Meta jqavh, Map map, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : xbU7b, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : w7Cnq5, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : jqavh, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : map, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str7, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str8);
    }

    public Instrument(String str, String str2, Desc xbU7b, String str3, Info w7Cnq5, String str4, String str5, String str6, Meta jqavh, Map<String, Object> map, String str7, String str8) {
        this.cardType = str;
        this.deeplink = str2;
        this.desc = xbU7b;
        this.designId = str3;
        this.info = w7Cnq5;
        this.instrumentType = str4;
        this.label = str5;
        this.logoUrl = str6;
        this.meta = jqavh;
        this.filterIdentifier = map;
        this.subtitle = str7;
        this.title = str8;
    }
}
