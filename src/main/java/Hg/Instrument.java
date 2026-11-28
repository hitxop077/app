package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: Hg.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b5\b\u0087\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J$\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0018\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010!J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010!J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010!J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010!J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010!J\u0012\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010!J\u0080\u0002\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b;\u0010!J\u0010\u0010=\u001a\u00020<HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010B\u001a\u00020A2\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bB\u0010CR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010D\u001a\u0004\bE\u0010!\"\u0004\bF\u0010GR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010D\u001a\u0004\bH\u0010!\"\u0004\bI\u0010GR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010D\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010GR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010D\u001a\u0004\bL\u0010!\"\u0004\bM\u0010GR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010D\u001a\u0004\bN\u0010!\"\u0004\bO\u0010GR6\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010P\u001a\u0004\bQ\u0010'\"\u0004\bR\u0010SR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010D\u001a\u0004\bT\u0010!\"\u0004\bU\u0010GR*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010V\u001a\u0004\bW\u0010*\"\u0004\bX\u0010YR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010D\u001a\u0004\bZ\u0010!\"\u0004\b[\u0010GR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010D\u001a\u0004\b\\\u0010!\"\u0004\b]\u0010GR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010D\u001a\u0004\b^\u0010!\"\u0004\b_\u0010GR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010D\u001a\u0004\b`\u0010!\"\u0004\ba\u0010GR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010D\u001a\u0004\bb\u0010!\"\u0004\bc\u0010GR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010d\u001a\u0004\be\u00101\"\u0004\bf\u0010gR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010h\u001a\u0004\bi\u00103\"\u0004\bj\u0010kR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010l\u001a\u0004\bm\u00105\"\u0004\bn\u0010oR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010p\u001a\u0004\bq\u00107\"\u0004\br\u0010sR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010D\u001a\u0004\bt\u0010!\"\u0004\bu\u0010G¨\u0006v"}, d2 = {"LHg/JQAVH;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "narration", "name", "verifiedNameLabel", "nameVerifiedLogo", "logoUrl", "Ljava/util/ArrayList;", "LHg/VI3TfJlk;", "Lkotlin/collections/ArrayList;", "logoOrder", "instrumentDetail", "", "LHg/Bv3FS;", "instrumentDetailsMap", "additionalDetail", "shareScreenNarration", "amount", PayUtility.CURRENCY, "closingBalance", "LHg/W7Cnq5;", "entityDetails", "LHg/AliKj1I;", "sourceDetails", "LHg/Lx1jI;", "ctasMap", "LHg/VVpVRy;", "kycDetails", "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LHg/W7Cnq5;LHg/AliKj1I;LHg/Lx1jI;LHg/VVpVRy;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/ArrayList;", "component7", "component8", "()Ljava/util/List;", "component9", "component10", "component11", "component12", "component13", "component14", "()LHg/W7Cnq5;", "component15", "()LHg/AliKj1I;", "component16", "()LHg/Lx1jI;", "component17", "()LHg/VVpVRy;", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LHg/W7Cnq5;LHg/AliKj1I;LHg/Lx1jI;LHg/VVpVRy;Ljava/lang/String;)LHg/JQAVH;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNarration", "setNarration", "(Ljava/lang/String;)V", "getName", "setName", "getVerifiedNameLabel", "setVerifiedNameLabel", "getNameVerifiedLogo", "setNameVerifiedLogo", "getLogoUrl", "setLogoUrl", "Ljava/util/ArrayList;", "getLogoOrder", "setLogoOrder", "(Ljava/util/ArrayList;)V", "getInstrumentDetail", "setInstrumentDetail", "Ljava/util/List;", "getInstrumentDetailsMap", "setInstrumentDetailsMap", "(Ljava/util/List;)V", "getAdditionalDetail", "setAdditionalDetail", "getShareScreenNarration", "setShareScreenNarration", "getAmount", "setAmount", "getCurrency", "setCurrency", "getClosingBalance", "setClosingBalance", "LHg/W7Cnq5;", "getEntityDetails", "setEntityDetails", "(LHg/W7Cnq5;)V", "LHg/AliKj1I;", "getSourceDetails", "setSourceDetails", "(LHg/AliKj1I;)V", "LHg/Lx1jI;", "getCtasMap", "setCtasMap", "(LHg/Lx1jI;)V", "LHg/VVpVRy;", "getKycDetails", "setKycDetails", "(LHg/VVpVRy;)V", "getCountryCode", "setCountryCode", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Instrument extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("additionalDetail")
    private String additionalDetail;

    @SerializedName("amount")
    private String amount;

    @SerializedName("closingBalance")
    private String closingBalance;

    @SerializedName("countryCode")
    private String countryCode;

    @SerializedName("ctasMap")
    private InstrumentCtasMap ctasMap;

    @SerializedName(PayUtility.CURRENCY)
    private String currency;

    @SerializedName("entityDetails")
    private EntityDetails entityDetails;

    @SerializedName("instrumentDetail")
    private String instrumentDetail;

    @SerializedName("instrumentDetailsMap")
    private List<InstrumentDetailsMap> instrumentDetailsMap;

    @SerializedName("kycDetails")
    private KycDetails kycDetails;

    @SerializedName("logoOrder")
    private ArrayList<LogoOrder> logoOrder;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("name")
    private String name;

    @SerializedName("nameVerifiedLogo")
    private String nameVerifiedLogo;

    @SerializedName("narration")
    private String narration;

    @SerializedName("shareScreenNarration")
    private String shareScreenNarration;

    @SerializedName("sourceDetails")
    private SourceDetails sourceDetails;

    @SerializedName("verifiedNameLabel")
    private String verifiedNameLabel;

    public Instrument() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Instrument copy$default(Instrument instrument, String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, List list, String str7, String str8, String str9, String str10, String str11, EntityDetails entityDetails, SourceDetails sourceDetails, InstrumentCtasMap instrumentCtasMap, KycDetails kycDetails, String str12, int i10, Object obj) {
        String str13;
        KycDetails kycDetails2;
        String str14 = (i10 & 1) != 0 ? instrument.narration : str;
        String str15 = (i10 & 2) != 0 ? instrument.name : str2;
        String str16 = (i10 & 4) != 0 ? instrument.verifiedNameLabel : str3;
        String str17 = (i10 & 8) != 0 ? instrument.nameVerifiedLogo : str4;
        String str18 = (i10 & 16) != 0 ? instrument.logoUrl : str5;
        ArrayList arrayList2 = (i10 & 32) != 0 ? instrument.logoOrder : arrayList;
        String str19 = (i10 & 64) != 0 ? instrument.instrumentDetail : str6;
        List list2 = (i10 & 128) != 0 ? instrument.instrumentDetailsMap : list;
        String str20 = (i10 & 256) != 0 ? instrument.additionalDetail : str7;
        String str21 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? instrument.shareScreenNarration : str8;
        String str22 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? instrument.amount : str9;
        String str23 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? instrument.currency : str10;
        String str24 = (i10 & 4096) != 0 ? instrument.closingBalance : str11;
        EntityDetails entityDetails2 = (i10 & 8192) != 0 ? instrument.entityDetails : entityDetails;
        String str25 = str14;
        SourceDetails sourceDetails2 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? instrument.sourceDetails : sourceDetails;
        InstrumentCtasMap instrumentCtasMap2 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? instrument.ctasMap : instrumentCtasMap;
        KycDetails kycDetails3 = (i10 & 65536) != 0 ? instrument.kycDetails : kycDetails;
        if ((i10 & 131072) != 0) {
            kycDetails2 = kycDetails3;
            str13 = instrument.countryCode;
        } else {
            str13 = str12;
            kycDetails2 = kycDetails3;
        }
        return instrument.copy(str25, str15, str16, str17, str18, arrayList2, str19, list2, str20, str21, str22, str23, str24, entityDetails2, sourceDetails2, instrumentCtasMap2, kycDetails2, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNarration() {
        return this.narration;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getShareScreenNarration() {
        return this.shareScreenNarration;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getClosingBalance() {
        return this.closingBalance;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final EntityDetails getEntityDetails() {
        return this.entityDetails;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final SourceDetails getSourceDetails() {
        return this.sourceDetails;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final InstrumentCtasMap getCtasMap() {
        return this.ctasMap;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final KycDetails getKycDetails() {
        return this.kycDetails;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerifiedNameLabel() {
        return this.verifiedNameLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNameVerifiedLogo() {
        return this.nameVerifiedLogo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final ArrayList<LogoOrder> component6() {
        return this.logoOrder;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInstrumentDetail() {
        return this.instrumentDetail;
    }

    public final List<InstrumentDetailsMap> component8() {
        return this.instrumentDetailsMap;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAdditionalDetail() {
        return this.additionalDetail;
    }

    public final Instrument copy(String narration, String name, String verifiedNameLabel, String nameVerifiedLogo, String logoUrl, ArrayList<LogoOrder> logoOrder, String instrumentDetail, List<InstrumentDetailsMap> instrumentDetailsMap, String additionalDetail, String shareScreenNarration, String amount, String currency, String closingBalance, EntityDetails entityDetails, SourceDetails sourceDetails, InstrumentCtasMap ctasMap, KycDetails kycDetails, String countryCode) {
        return new Instrument(narration, name, verifiedNameLabel, nameVerifiedLogo, logoUrl, logoOrder, instrumentDetail, instrumentDetailsMap, additionalDetail, shareScreenNarration, amount, currency, closingBalance, entityDetails, sourceDetails, ctasMap, kycDetails, countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Instrument)) {
            return false;
        }
        Instrument instrument = (Instrument) other;
        return Intrinsics.areEqual(this.narration, instrument.narration) && Intrinsics.areEqual(this.name, instrument.name) && Intrinsics.areEqual(this.verifiedNameLabel, instrument.verifiedNameLabel) && Intrinsics.areEqual(this.nameVerifiedLogo, instrument.nameVerifiedLogo) && Intrinsics.areEqual(this.logoUrl, instrument.logoUrl) && Intrinsics.areEqual(this.logoOrder, instrument.logoOrder) && Intrinsics.areEqual(this.instrumentDetail, instrument.instrumentDetail) && Intrinsics.areEqual(this.instrumentDetailsMap, instrument.instrumentDetailsMap) && Intrinsics.areEqual(this.additionalDetail, instrument.additionalDetail) && Intrinsics.areEqual(this.shareScreenNarration, instrument.shareScreenNarration) && Intrinsics.areEqual(this.amount, instrument.amount) && Intrinsics.areEqual(this.currency, instrument.currency) && Intrinsics.areEqual(this.closingBalance, instrument.closingBalance) && Intrinsics.areEqual(this.entityDetails, instrument.entityDetails) && Intrinsics.areEqual(this.sourceDetails, instrument.sourceDetails) && Intrinsics.areEqual(this.ctasMap, instrument.ctasMap) && Intrinsics.areEqual(this.kycDetails, instrument.kycDetails) && Intrinsics.areEqual(this.countryCode, instrument.countryCode);
    }

    public final String getAdditionalDetail() {
        return this.additionalDetail;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getClosingBalance() {
        return this.closingBalance;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final InstrumentCtasMap getCtasMap() {
        return this.ctasMap;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final EntityDetails getEntityDetails() {
        return this.entityDetails;
    }

    public final String getInstrumentDetail() {
        return this.instrumentDetail;
    }

    public final List<InstrumentDetailsMap> getInstrumentDetailsMap() {
        return this.instrumentDetailsMap;
    }

    public final KycDetails getKycDetails() {
        return this.kycDetails;
    }

    public final ArrayList<LogoOrder> getLogoOrder() {
        return this.logoOrder;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameVerifiedLogo() {
        return this.nameVerifiedLogo;
    }

    public final String getNarration() {
        return this.narration;
    }

    public final String getShareScreenNarration() {
        return this.shareScreenNarration;
    }

    public final SourceDetails getSourceDetails() {
        return this.sourceDetails;
    }

    public final String getVerifiedNameLabel() {
        return this.verifiedNameLabel;
    }

    public int hashCode() {
        String str = this.narration;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.verifiedNameLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nameVerifiedLogo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.logoUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ArrayList<LogoOrder> arrayList = this.logoOrder;
        int iHashCode6 = (iHashCode5 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str6 = this.instrumentDetail;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<InstrumentDetailsMap> list = this.instrumentDetailsMap;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.additionalDetail;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.shareScreenNarration;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.amount;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.currency;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.closingBalance;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        EntityDetails entityDetails = this.entityDetails;
        int iHashCode14 = (iHashCode13 + (entityDetails == null ? 0 : entityDetails.hashCode())) * 31;
        SourceDetails sourceDetails = this.sourceDetails;
        int iHashCode15 = (iHashCode14 + (sourceDetails == null ? 0 : sourceDetails.hashCode())) * 31;
        InstrumentCtasMap instrumentCtasMap = this.ctasMap;
        int iHashCode16 = (iHashCode15 + (instrumentCtasMap == null ? 0 : instrumentCtasMap.hashCode())) * 31;
        KycDetails kycDetails = this.kycDetails;
        int iHashCode17 = (iHashCode16 + (kycDetails == null ? 0 : kycDetails.hashCode())) * 31;
        String str12 = this.countryCode;
        return iHashCode17 + (str12 != null ? str12.hashCode() : 0);
    }

    public final void setAdditionalDetail(String str) {
        this.additionalDetail = str;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setClosingBalance(String str) {
        this.closingBalance = str;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final void setCtasMap(InstrumentCtasMap instrumentCtasMap) {
        this.ctasMap = instrumentCtasMap;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setEntityDetails(EntityDetails entityDetails) {
        this.entityDetails = entityDetails;
    }

    public final void setInstrumentDetail(String str) {
        this.instrumentDetail = str;
    }

    public final void setInstrumentDetailsMap(List<InstrumentDetailsMap> list) {
        this.instrumentDetailsMap = list;
    }

    public final void setKycDetails(KycDetails kycDetails) {
        this.kycDetails = kycDetails;
    }

    public final void setLogoOrder(ArrayList<LogoOrder> arrayList) {
        this.logoOrder = arrayList;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNameVerifiedLogo(String str) {
        this.nameVerifiedLogo = str;
    }

    public final void setNarration(String str) {
        this.narration = str;
    }

    public final void setShareScreenNarration(String str) {
        this.shareScreenNarration = str;
    }

    public final void setSourceDetails(SourceDetails sourceDetails) {
        this.sourceDetails = sourceDetails;
    }

    public final void setVerifiedNameLabel(String str) {
        this.verifiedNameLabel = str;
    }

    public String toString() {
        return "Instrument(narration=" + this.narration + ", name=" + this.name + ", verifiedNameLabel=" + this.verifiedNameLabel + ", nameVerifiedLogo=" + this.nameVerifiedLogo + ", logoUrl=" + this.logoUrl + ", logoOrder=" + this.logoOrder + ", instrumentDetail=" + this.instrumentDetail + ", instrumentDetailsMap=" + this.instrumentDetailsMap + ", additionalDetail=" + this.additionalDetail + ", shareScreenNarration=" + this.shareScreenNarration + ", amount=" + this.amount + ", currency=" + this.currency + ", closingBalance=" + this.closingBalance + ", entityDetails=" + this.entityDetails + ", sourceDetails=" + this.sourceDetails + ", ctasMap=" + this.ctasMap + ", kycDetails=" + this.kycDetails + ", countryCode=" + this.countryCode + ")";
    }

    public /* synthetic */ Instrument(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, List list, String str7, String str8, String str9, String str10, String str11, EntityDetails entityDetails, SourceDetails sourceDetails, InstrumentCtasMap instrumentCtasMap, KycDetails kycDetails, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : arrayList, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : list, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : str11, (i10 & 8192) != 0 ? null : entityDetails, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : sourceDetails, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : instrumentCtasMap, (i10 & 65536) != 0 ? null : kycDetails, (i10 & 131072) != 0 ? null : str12);
    }

    public Instrument(String str, String str2, String str3, String str4, String str5, ArrayList<LogoOrder> arrayList, String str6, List<InstrumentDetailsMap> list, String str7, String str8, String str9, String str10, String str11, EntityDetails entityDetails, SourceDetails sourceDetails, InstrumentCtasMap instrumentCtasMap, KycDetails kycDetails, String str12) {
        this.narration = str;
        this.name = str2;
        this.verifiedNameLabel = str3;
        this.nameVerifiedLogo = str4;
        this.logoUrl = str5;
        this.logoOrder = arrayList;
        this.instrumentDetail = str6;
        this.instrumentDetailsMap = list;
        this.additionalDetail = str7;
        this.shareScreenNarration = str8;
        this.amount = str9;
        this.currency = str10;
        this.closingBalance = str11;
        this.entityDetails = entityDetails;
        this.sourceDetails = sourceDetails;
        this.ctasMap = instrumentCtasMap;
        this.kycDetails = kycDetails;
        this.countryCode = str12;
    }
}
