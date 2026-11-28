package Ig;

import Mg.JmXmcSi;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: Ig.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bI\b\u0087\b\u0018\u00002\u00020\u0001Bà\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u001b\b\u0002\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b(\u0010&J\u0012\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b)\u0010&J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b,\u0010-J#\u0010.\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b4\u00103J\u0010\u00105\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b5\u00103J\u0012\u00106\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b8\u0010\"Jé\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u001b\b\u0002\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b;\u0010 J\u0010\u0010<\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b<\u0010\"J\u001a\u0010>\u001a\u00020\u00152\b\u0010=\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b>\u0010?R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010B\u001a\u0004\bC\u0010\"\"\u0004\bD\u0010ER\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010@\u001a\u0004\bF\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010@\u001a\u0004\bG\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010H\u001a\u0004\bI\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010@\u001a\u0004\bJ\u0010 \"\u0004\bK\u0010LR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010H\u001a\u0004\bM\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010H\u001a\u0004\bN\u0010&R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010O\u001a\u0004\bP\u0010+R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010Q\u001a\u0004\bR\u0010-R-\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010S\u001a\u0004\bT\u0010/R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010U\u001a\u0004\b\u0016\u00101\"\u0004\bV\u0010WR\"\u0010\u0017\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010X\u001a\u0004\b\u0017\u00103\"\u0004\bY\u0010ZR\"\u0010\u0018\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010X\u001a\u0004\b\u0018\u00103\"\u0004\b[\u0010ZR\"\u0010\u0019\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010X\u001a\u0004\b\u0019\u00103\"\u0004\b\\\u0010ZR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010]\u001a\u0004\b^\u00107\"\u0004\b_\u0010`R\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010B\u001a\u0004\ba\u0010\"\"\u0004\bb\u0010E¨\u0006c"}, d2 = {"LIg/AAnYcst;", "LMg/JmXmcSi;", "", "instrumentType", "", "order", "logoUrl", "viewPulseEvent", "LIg/MY3jR;", "cardDetails", "section", "instrumentDetails", "expandedInstrumentDetails", "", "subInstrumentList", "LIg/RFQ3AA8;", "meta", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "filterIdentifier", "", "isLoading", "isBorderVisible", "isExpanded", "isSubInstrumentExpanded", "LLg/MY3jR;", "checkBalanceStatus", "position", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;LIg/MY3jR;Ljava/lang/String;LIg/MY3jR;LIg/MY3jR;Ljava/util/List;LIg/RFQ3AA8;Ljava/util/Map;Ljava/lang/Boolean;ZZZLLg/MY3jR;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()LIg/MY3jR;", "component6", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "()LIg/RFQ3AA8;", "component11", "()Ljava/util/Map;", "component12", "()Ljava/lang/Boolean;", "component13", "()Z", "component14", "component15", "component16", "()LLg/MY3jR;", "component17", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;LIg/MY3jR;Ljava/lang/String;LIg/MY3jR;LIg/MY3jR;Ljava/util/List;LIg/RFQ3AA8;Ljava/util/Map;Ljava/lang/Boolean;ZZZLLg/MY3jR;I)LIg/AAnYcst;", "toString", "hashCode", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getInstrumentType", "I", "getOrder", "setOrder", "(I)V", "getLogoUrl", "getViewPulseEvent", "LIg/MY3jR;", "getCardDetails", "getSection", "setSection", "(Ljava/lang/String;)V", "getInstrumentDetails", "getExpandedInstrumentDetails", "Ljava/util/List;", "getSubInstrumentList", "LIg/RFQ3AA8;", "getMeta", "Ljava/util/Map;", "getFilterIdentifier", "Ljava/lang/Boolean;", "setLoading", "(Ljava/lang/Boolean;)V", "Z", "setBorderVisible", "(Z)V", "setExpanded", "setSubInstrumentExpanded", "LLg/MY3jR;", "getCheckBalanceStatus", "setCheckBalanceStatus", "(LLg/MY3jR;)V", "getPosition", "setPosition", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Instrument extends JmXmcSi {
    public static final int $stable = 8;

    @SerializedName("cardDetails")
    private final Details cardDetails;
    private Lg.MY3jR checkBalanceStatus;

    @SerializedName("expandedInstrumentDetails")
    private final Details expandedInstrumentDetails;

    @SerializedName("filterIdentifier")
    private final Map<String, Object> filterIdentifier;

    @SerializedName("instrumentDetails")
    private final Details instrumentDetails;

    @SerializedName("instrumentType")
    private final String instrumentType;
    private boolean isBorderVisible;
    private boolean isExpanded;
    private Boolean isLoading;
    private boolean isSubInstrumentExpanded;

    @SerializedName("logoUrl")
    private final String logoUrl;

    @SerializedName("meta")
    private final Meta meta;

    @SerializedName("order")
    private int order;
    private int position;

    @SerializedName("section")
    private String section;

    @SerializedName("subInstrumentList")
    private final List<Instrument> subInstrumentList;

    @SerializedName("viewPulseEvent")
    private final String viewPulseEvent;

    public Instrument() {
        this(null, 0, null, null, null, null, null, null, null, null, null, null, false, false, false, null, 0, 131071, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Instrument copy$default(Instrument instrument, String str, int i10, String str2, String str3, Details details, String str4, Details details2, Details details3, List list, Meta meta, Map map, Boolean bool, boolean z10, boolean z11, boolean z12, Lg.MY3jR mY3jR, int i11, int i12, Object obj) {
        int i13;
        Lg.MY3jR mY3jR2;
        String str5 = (i12 & 1) != 0 ? instrument.instrumentType : str;
        int i14 = (i12 & 2) != 0 ? instrument.order : i10;
        String str6 = (i12 & 4) != 0 ? instrument.logoUrl : str2;
        String str7 = (i12 & 8) != 0 ? instrument.viewPulseEvent : str3;
        Details details4 = (i12 & 16) != 0 ? instrument.cardDetails : details;
        String str8 = (i12 & 32) != 0 ? instrument.section : str4;
        Details details5 = (i12 & 64) != 0 ? instrument.instrumentDetails : details2;
        Details details6 = (i12 & 128) != 0 ? instrument.expandedInstrumentDetails : details3;
        List list2 = (i12 & 256) != 0 ? instrument.subInstrumentList : list;
        Meta meta2 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? instrument.meta : meta;
        Map map2 = (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? instrument.filterIdentifier : map;
        Boolean bool2 = (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? instrument.isLoading : bool;
        boolean z13 = (i12 & 4096) != 0 ? instrument.isBorderVisible : z10;
        boolean z14 = (i12 & 8192) != 0 ? instrument.isExpanded : z11;
        String str9 = str5;
        boolean z15 = (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? instrument.isSubInstrumentExpanded : z12;
        Lg.MY3jR mY3jR3 = (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? instrument.checkBalanceStatus : mY3jR;
        if ((i12 & 65536) != 0) {
            mY3jR2 = mY3jR3;
            i13 = instrument.position;
        } else {
            i13 = i11;
            mY3jR2 = mY3jR3;
        }
        return instrument.copy(str9, i14, str6, str7, details4, str8, details5, details6, list2, meta2, map2, bool2, z13, z14, z15, mY3jR2, i13);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstrumentType() {
        return this.instrumentType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    public final Map<String, Object> component11() {
        return this.filterIdentifier;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsBorderVisible() {
        return this.isBorderVisible;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsSubInstrumentExpanded() {
        return this.isSubInstrumentExpanded;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Lg.MY3jR getCheckBalanceStatus() {
        return this.checkBalanceStatus;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getViewPulseEvent() {
        return this.viewPulseEvent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Details getCardDetails() {
        return this.cardDetails;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Details getInstrumentDetails() {
        return this.instrumentDetails;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Details getExpandedInstrumentDetails() {
        return this.expandedInstrumentDetails;
    }

    public final List<Instrument> component9() {
        return this.subInstrumentList;
    }

    public final Instrument copy(String instrumentType, int order, String logoUrl, String viewPulseEvent, Details cardDetails, String section, Details instrumentDetails, Details expandedInstrumentDetails, List<Instrument> subInstrumentList, Meta meta, Map<String, Object> filterIdentifier, Boolean isLoading, boolean isBorderVisible, boolean isExpanded, boolean isSubInstrumentExpanded, Lg.MY3jR checkBalanceStatus, int position) {
        return new Instrument(instrumentType, order, logoUrl, viewPulseEvent, cardDetails, section, instrumentDetails, expandedInstrumentDetails, subInstrumentList, meta, filterIdentifier, isLoading, isBorderVisible, isExpanded, isSubInstrumentExpanded, checkBalanceStatus, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Instrument)) {
            return false;
        }
        Instrument instrument = (Instrument) other;
        return Intrinsics.areEqual(this.instrumentType, instrument.instrumentType) && this.order == instrument.order && Intrinsics.areEqual(this.logoUrl, instrument.logoUrl) && Intrinsics.areEqual(this.viewPulseEvent, instrument.viewPulseEvent) && Intrinsics.areEqual(this.cardDetails, instrument.cardDetails) && Intrinsics.areEqual(this.section, instrument.section) && Intrinsics.areEqual(this.instrumentDetails, instrument.instrumentDetails) && Intrinsics.areEqual(this.expandedInstrumentDetails, instrument.expandedInstrumentDetails) && Intrinsics.areEqual(this.subInstrumentList, instrument.subInstrumentList) && Intrinsics.areEqual(this.meta, instrument.meta) && Intrinsics.areEqual(this.filterIdentifier, instrument.filterIdentifier) && Intrinsics.areEqual(this.isLoading, instrument.isLoading) && this.isBorderVisible == instrument.isBorderVisible && this.isExpanded == instrument.isExpanded && this.isSubInstrumentExpanded == instrument.isSubInstrumentExpanded && Intrinsics.areEqual(this.checkBalanceStatus, instrument.checkBalanceStatus) && this.position == instrument.position;
    }

    public final Details getCardDetails() {
        return this.cardDetails;
    }

    public final Lg.MY3jR getCheckBalanceStatus() {
        return this.checkBalanceStatus;
    }

    public final Details getExpandedInstrumentDetails() {
        return this.expandedInstrumentDetails;
    }

    public final Map<String, Object> getFilterIdentifier() {
        return this.filterIdentifier;
    }

    public final Details getInstrumentDetails() {
        return this.instrumentDetails;
    }

    public final String getInstrumentType() {
        return this.instrumentType;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final int getOrder() {
        return this.order;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getSection() {
        return this.section;
    }

    public final List<Instrument> getSubInstrumentList() {
        return this.subInstrumentList;
    }

    public final String getViewPulseEvent() {
        return this.viewPulseEvent;
    }

    public int hashCode() {
        String str = this.instrumentType;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.order)) * 31;
        String str2 = this.logoUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.viewPulseEvent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Details details = this.cardDetails;
        int iHashCode4 = (iHashCode3 + (details == null ? 0 : details.hashCode())) * 31;
        String str4 = this.section;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Details details2 = this.instrumentDetails;
        int iHashCode6 = (iHashCode5 + (details2 == null ? 0 : details2.hashCode())) * 31;
        Details details3 = this.expandedInstrumentDetails;
        int iHashCode7 = (iHashCode6 + (details3 == null ? 0 : details3.hashCode())) * 31;
        List<Instrument> list = this.subInstrumentList;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Meta meta = this.meta;
        int iHashCode9 = (iHashCode8 + (meta == null ? 0 : meta.hashCode())) * 31;
        Map<String, Object> map = this.filterIdentifier;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.isLoading;
        int iHashCode11 = (((((((iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.isBorderVisible)) * 31) + Boolean.hashCode(this.isExpanded)) * 31) + Boolean.hashCode(this.isSubInstrumentExpanded)) * 31;
        Lg.MY3jR mY3jR = this.checkBalanceStatus;
        return ((iHashCode11 + (mY3jR != null ? mY3jR.hashCode() : 0)) * 31) + Integer.hashCode(this.position);
    }

    public final boolean isBorderVisible() {
        return this.isBorderVisible;
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public final Boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isSubInstrumentExpanded() {
        return this.isSubInstrumentExpanded;
    }

    public final void setBorderVisible(boolean z10) {
        this.isBorderVisible = z10;
    }

    public final void setCheckBalanceStatus(Lg.MY3jR mY3jR) {
        this.checkBalanceStatus = mY3jR;
    }

    public final void setExpanded(boolean z10) {
        this.isExpanded = z10;
    }

    public final void setLoading(Boolean bool) {
        this.isLoading = bool;
    }

    public final void setOrder(int i10) {
        this.order = i10;
    }

    public final void setPosition(int i10) {
        this.position = i10;
    }

    public final void setSection(String str) {
        this.section = str;
    }

    public final void setSubInstrumentExpanded(boolean z10) {
        this.isSubInstrumentExpanded = z10;
    }

    public String toString() {
        return "Instrument(instrumentType=" + this.instrumentType + ", order=" + this.order + ", logoUrl=" + this.logoUrl + ", viewPulseEvent=" + this.viewPulseEvent + ", cardDetails=" + this.cardDetails + ", section=" + this.section + ", instrumentDetails=" + this.instrumentDetails + ", expandedInstrumentDetails=" + this.expandedInstrumentDetails + ", subInstrumentList=" + this.subInstrumentList + ", meta=" + this.meta + ", filterIdentifier=" + this.filterIdentifier + ", isLoading=" + this.isLoading + ", isBorderVisible=" + this.isBorderVisible + ", isExpanded=" + this.isExpanded + ", isSubInstrumentExpanded=" + this.isSubInstrumentExpanded + ", checkBalanceStatus=" + this.checkBalanceStatus + ", position=" + this.position + ")";
    }

    public /* synthetic */ Instrument(String str, int i10, String str2, String str3, Details details, String str4, Details details2, Details details3, List list, Meta meta, Map map, Boolean bool, boolean z10, boolean z11, boolean z12, Lg.MY3jR mY3jR, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? -1 : i10, (i12 & 4) != 0 ? null : str2, (i12 & 8) != 0 ? null : str3, (i12 & 16) != 0 ? null : details, (i12 & 32) != 0 ? null : str4, (i12 & 64) != 0 ? null : details2, (i12 & 128) != 0 ? null : details3, (i12 & 256) != 0 ? null : list, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : meta, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : map, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : bool, (i12 & 4096) != 0 ? true : z10, (i12 & 8192) != 0 ? false : z11, (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0 ? z12 : false, (32768 & i12) != 0 ? null : mY3jR, (i12 & 65536) != 0 ? -1 : i11);
    }

    public Instrument(String str, int i10, String str2, String str3, Details details, String str4, Details details2, Details details3, List<Instrument> list, Meta meta, Map<String, Object> map, Boolean bool, boolean z10, boolean z11, boolean z12, Lg.MY3jR mY3jR, int i11) {
        this.instrumentType = str;
        this.order = i10;
        this.logoUrl = str2;
        this.viewPulseEvent = str3;
        this.cardDetails = details;
        this.section = str4;
        this.instrumentDetails = details2;
        this.expandedInstrumentDetails = details3;
        this.subInstrumentList = list;
        this.meta = meta;
        this.filterIdentifier = map;
        this.isLoading = bool;
        this.isBorderVisible = z10;
        this.isExpanded = z11;
        this.isSubInstrumentExpanded = z12;
        this.checkBalanceStatus = mY3jR;
        this.position = i11;
    }
}
