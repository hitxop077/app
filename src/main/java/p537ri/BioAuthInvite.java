package p537ri;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: ri.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J^\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000eR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010\u0014¨\u0006("}, d2 = {"Lri/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "vpa", "accRefID", SDKConstants.PG_BIO_AUTH_REF, "bankRefUrl", "bioAuthInviteCheckBalType", "", "Lri/AAnYcst;", CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lri/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVpa", "getAccRefID", "getBioAuthRef", "getBankRefUrl", "getBioAuthInviteCheckBalType", "Ljava/util/List;", "getCredsAllowed", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BioAuthInvite extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("accRefID")
    private final String accRefID;

    @SerializedName("bankRefUrl")
    private final String bankRefUrl;

    @SerializedName("bioAuthInviteCheckBalType")
    private final String bioAuthInviteCheckBalType;

    @SerializedName(SDKConstants.PG_BIO_AUTH_REF)
    private final String bioAuthRef;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private final List<BioAuthCredAllowed> credsAllowed;

    @SerializedName("vpa")
    private final String vpa;

    public BioAuthInvite() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BioAuthInvite copy$default(BioAuthInvite bioAuthInvite, String str, String str2, String str3, String str4, String str5, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bioAuthInvite.vpa;
        }
        if ((i10 & 2) != 0) {
            str2 = bioAuthInvite.accRefID;
        }
        if ((i10 & 4) != 0) {
            str3 = bioAuthInvite.bioAuthRef;
        }
        if ((i10 & 8) != 0) {
            str4 = bioAuthInvite.bankRefUrl;
        }
        if ((i10 & 16) != 0) {
            str5 = bioAuthInvite.bioAuthInviteCheckBalType;
        }
        if ((i10 & 32) != 0) {
            list = bioAuthInvite.credsAllowed;
        }
        String str6 = str5;
        List list2 = list;
        return bioAuthInvite.copy(str, str2, str3, str4, str6, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccRefID() {
        return this.accRefID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBankRefUrl() {
        return this.bankRefUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBioAuthInviteCheckBalType() {
        return this.bioAuthInviteCheckBalType;
    }

    public final List<BioAuthCredAllowed> component6() {
        return this.credsAllowed;
    }

    public final BioAuthInvite copy(String vpa, String accRefID, String bioAuthRef, String bankRefUrl, String bioAuthInviteCheckBalType, List<BioAuthCredAllowed> credsAllowed) {
        return new BioAuthInvite(vpa, accRefID, bioAuthRef, bankRefUrl, bioAuthInviteCheckBalType, credsAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BioAuthInvite)) {
            return false;
        }
        BioAuthInvite bioAuthInvite = (BioAuthInvite) other;
        return Intrinsics.areEqual(this.vpa, bioAuthInvite.vpa) && Intrinsics.areEqual(this.accRefID, bioAuthInvite.accRefID) && Intrinsics.areEqual(this.bioAuthRef, bioAuthInvite.bioAuthRef) && Intrinsics.areEqual(this.bankRefUrl, bioAuthInvite.bankRefUrl) && Intrinsics.areEqual(this.bioAuthInviteCheckBalType, bioAuthInvite.bioAuthInviteCheckBalType) && Intrinsics.areEqual(this.credsAllowed, bioAuthInvite.credsAllowed);
    }

    public final String getAccRefID() {
        return this.accRefID;
    }

    public final String getBankRefUrl() {
        return this.bankRefUrl;
    }

    public final String getBioAuthInviteCheckBalType() {
        return this.bioAuthInviteCheckBalType;
    }

    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    public final List<BioAuthCredAllowed> getCredsAllowed() {
        return this.credsAllowed;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.vpa;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accRefID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bioAuthRef;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bankRefUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bioAuthInviteCheckBalType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<BioAuthCredAllowed> list = this.credsAllowed;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "BioAuthInvite(vpa=" + this.vpa + ", accRefID=" + this.accRefID + ", bioAuthRef=" + this.bioAuthRef + ", bankRefUrl=" + this.bankRefUrl + ", bioAuthInviteCheckBalType=" + this.bioAuthInviteCheckBalType + ", credsAllowed=" + this.credsAllowed + ")";
    }

    public /* synthetic */ BioAuthInvite(String str, String str2, String str3, String str4, String str5, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : list);
    }

    public BioAuthInvite(String str, String str2, String str3, String str4, String str5, List<BioAuthCredAllowed> list) {
        this.vpa = str;
        this.accRefID = str2;
        this.bioAuthRef = str3;
        this.bankRefUrl = str4;
        this.bioAuthInviteCheckBalType = str5;
        this.credsAllowed = list;
    }
}
