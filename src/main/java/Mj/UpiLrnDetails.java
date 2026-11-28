package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: Mj.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J \u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u0017J¢\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0015J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010/R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u00103R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010,\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010/R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010,\u001a\u0004\b6\u0010\u0015\"\u0004\b7\u0010/R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010,\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010/R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010,\u001a\u0004\b:\u0010\u0015\"\u0004\b;\u0010/R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010,\u001a\u0004\b<\u0010\u0015\"\u0004\b=\u0010/R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010,\u001a\u0004\b>\u0010\u0015\"\u0004\b?\u0010/R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010,\u001a\u0004\b@\u0010\u0015\"\u0004\bA\u0010/R2\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010B\u001a\u0004\bC\u0010 \"\u0004\bD\u0010ER$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u00100\u001a\u0004\b\u0011\u0010\u0017\"\u0004\bF\u00103¨\u0006G"}, d2 = {"LMj/Bv3FS;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", PayUtility.LRN, "", "offlineEnabled", p524r4.HicDZW.KEY_ACC_REF_ID, "vpa", "status", SDKConstants.KEY_PER_TXN_LIMIT, "title", "subTitle", "logoUrl", "Ljava/util/ArrayList;", "LMj/JQAVH;", "Lkotlin/collections/ArrayList;", "upiCredsAllowed", "isLiteAutopayEligible", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Ljava/util/ArrayList;", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Boolean;)LMj/Bv3FS;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLrn", "setLrn", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "getOfflineEnabled", "setOfflineEnabled", "(Ljava/lang/Boolean;)V", "getAccRefId", "setAccRefId", "getVpa", "setVpa", "getStatus", "setStatus", "getPerTxnLimit", "setPerTxnLimit", "getTitle", "setTitle", "getSubTitle", "setSubTitle", "getLogoUrl", "setLogoUrl", "Ljava/util/ArrayList;", "getUpiCredsAllowed", "setUpiCredsAllowed", "(Ljava/util/ArrayList;)V", "setLiteAutopayEligible", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiLrnDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName(alternate = {"liteAutopayEligible"}, value = "isLiteAutopayEligible")
    private Boolean isLiteAutopayEligible;

    @SerializedName("logo-url")
    private String logoUrl;

    @SerializedName(PayUtility.LRN)
    private String lrn;

    @SerializedName("offlineEnabled")
    private Boolean offlineEnabled;

    @SerializedName(SDKConstants.KEY_PER_TXN_LIMIT)
    private String perTxnLimit;

    @SerializedName("status")
    private String status;

    @SerializedName("subTitle")
    private String subTitle;

    @SerializedName("title")
    private String title;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private ArrayList<UpiCredsAllowed> upiCredsAllowed;

    @SerializedName("vpa")
    private String vpa;

    public UpiLrnDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiLrnDetails copy$default(UpiLrnDetails upiLrnDetails, String str, Boolean bool, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ArrayList arrayList, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiLrnDetails.lrn;
        }
        if ((i10 & 2) != 0) {
            bool = upiLrnDetails.offlineEnabled;
        }
        if ((i10 & 4) != 0) {
            str2 = upiLrnDetails.accRefId;
        }
        if ((i10 & 8) != 0) {
            str3 = upiLrnDetails.vpa;
        }
        if ((i10 & 16) != 0) {
            str4 = upiLrnDetails.status;
        }
        if ((i10 & 32) != 0) {
            str5 = upiLrnDetails.perTxnLimit;
        }
        if ((i10 & 64) != 0) {
            str6 = upiLrnDetails.title;
        }
        if ((i10 & 128) != 0) {
            str7 = upiLrnDetails.subTitle;
        }
        if ((i10 & 256) != 0) {
            str8 = upiLrnDetails.logoUrl;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            arrayList = upiLrnDetails.upiCredsAllowed;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bool2 = upiLrnDetails.isLiteAutopayEligible;
        }
        ArrayList arrayList2 = arrayList;
        Boolean bool3 = bool2;
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        String str14 = str2;
        return upiLrnDetails.copy(str, bool, str14, str3, str13, str11, str12, str9, str10, arrayList2, bool3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    public final ArrayList<UpiCredsAllowed> component10() {
        return this.upiCredsAllowed;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsLiteAutopayEligible() {
        return this.isLiteAutopayEligible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getOfflineEnabled() {
        return this.offlineEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final UpiLrnDetails copy(String lrn, Boolean offlineEnabled, String accRefId, String vpa, String status, String perTxnLimit, String title, String subTitle, String logoUrl, ArrayList<UpiCredsAllowed> upiCredsAllowed, Boolean isLiteAutopayEligible) {
        Intrinsics.checkNotNullParameter(upiCredsAllowed, "upiCredsAllowed");
        return new UpiLrnDetails(lrn, offlineEnabled, accRefId, vpa, status, perTxnLimit, title, subTitle, logoUrl, upiCredsAllowed, isLiteAutopayEligible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiLrnDetails)) {
            return false;
        }
        UpiLrnDetails upiLrnDetails = (UpiLrnDetails) other;
        return Intrinsics.areEqual(this.lrn, upiLrnDetails.lrn) && Intrinsics.areEqual(this.offlineEnabled, upiLrnDetails.offlineEnabled) && Intrinsics.areEqual(this.accRefId, upiLrnDetails.accRefId) && Intrinsics.areEqual(this.vpa, upiLrnDetails.vpa) && Intrinsics.areEqual(this.status, upiLrnDetails.status) && Intrinsics.areEqual(this.perTxnLimit, upiLrnDetails.perTxnLimit) && Intrinsics.areEqual(this.title, upiLrnDetails.title) && Intrinsics.areEqual(this.subTitle, upiLrnDetails.subTitle) && Intrinsics.areEqual(this.logoUrl, upiLrnDetails.logoUrl) && Intrinsics.areEqual(this.upiCredsAllowed, upiLrnDetails.upiCredsAllowed) && Intrinsics.areEqual(this.isLiteAutopayEligible, upiLrnDetails.isLiteAutopayEligible);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final Boolean getOfflineEnabled() {
        return this.offlineEnabled;
    }

    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ArrayList<UpiCredsAllowed> getUpiCredsAllowed() {
        return this.upiCredsAllowed;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.lrn;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.offlineEnabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.accRefId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vpa;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.perTxnLimit;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.title;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subTitle;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.logoUrl;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.upiCredsAllowed.hashCode()) * 31;
        Boolean bool2 = this.isLiteAutopayEligible;
        return iHashCode9 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isLiteAutopayEligible() {
        return this.isLiteAutopayEligible;
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setLiteAutopayEligible(Boolean bool) {
        this.isLiteAutopayEligible = bool;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setLrn(String str) {
        this.lrn = str;
    }

    public final void setOfflineEnabled(Boolean bool) {
        this.offlineEnabled = bool;
    }

    public final void setPerTxnLimit(String str) {
        this.perTxnLimit = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUpiCredsAllowed(ArrayList<UpiCredsAllowed> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.upiCredsAllowed = arrayList;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "UpiLrnDetails(lrn=" + this.lrn + ", offlineEnabled=" + this.offlineEnabled + ", accRefId=" + this.accRefId + ", vpa=" + this.vpa + ", status=" + this.status + ", perTxnLimit=" + this.perTxnLimit + ", title=" + this.title + ", subTitle=" + this.subTitle + ", logoUrl=" + this.logoUrl + ", upiCredsAllowed=" + this.upiCredsAllowed + ", isLiteAutopayEligible=" + this.isLiteAutopayEligible + ")";
    }

    public /* synthetic */ UpiLrnDetails(String str, Boolean bool, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ArrayList arrayList, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new ArrayList() : arrayList, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? Boolean.FALSE : bool2);
    }

    public UpiLrnDetails(String str, Boolean bool, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ArrayList<UpiCredsAllowed> upiCredsAllowed, Boolean bool2) {
        Intrinsics.checkNotNullParameter(upiCredsAllowed, "upiCredsAllowed");
        this.lrn = str;
        this.offlineEnabled = bool;
        this.accRefId = str2;
        this.vpa = str3;
        this.status = str4;
        this.perTxnLimit = str5;
        this.title = str6;
        this.subTitle = str7;
        this.logoUrl = str8;
        this.upiCredsAllowed = upiCredsAllowed;
        this.isLiteAutopayEligible = bool2;
    }
}
