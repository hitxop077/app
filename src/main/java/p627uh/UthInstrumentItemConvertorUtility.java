package p627uh;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: uh.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Luh/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "instrumentType", "subInstrumentType", "", "errorCode", "identifier", CJRConstants.PASS_ACCT_TYPE, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Luh/MY3jR;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getInstrumentType", "getSubInstrumentType", "Ljava/lang/String;", "getErrorCode", "getIdentifier", "getAccountType", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UthInstrumentItemConvertorUtility implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private final String accountType;

    @SerializedName("errorCode")
    private final String errorCode;

    @SerializedName("identifier")
    private final String identifier;

    @SerializedName("instrumentType")
    private final Integer instrumentType;

    @SerializedName("subInstrumentType")
    private final Integer subInstrumentType;

    public UthInstrumentItemConvertorUtility() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UthInstrumentItemConvertorUtility copy$default(UthInstrumentItemConvertorUtility uthInstrumentItemConvertorUtility, Integer num, Integer num2, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = uthInstrumentItemConvertorUtility.instrumentType;
        }
        if ((i10 & 2) != 0) {
            num2 = uthInstrumentItemConvertorUtility.subInstrumentType;
        }
        if ((i10 & 4) != 0) {
            str = uthInstrumentItemConvertorUtility.errorCode;
        }
        if ((i10 & 8) != 0) {
            str2 = uthInstrumentItemConvertorUtility.identifier;
        }
        if ((i10 & 16) != 0) {
            str3 = uthInstrumentItemConvertorUtility.accountType;
        }
        String str4 = str3;
        String str5 = str;
        return uthInstrumentItemConvertorUtility.copy(num, num2, str5, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getInstrumentType() {
        return this.instrumentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSubInstrumentType() {
        return this.subInstrumentType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    public final UthInstrumentItemConvertorUtility copy(Integer instrumentType, Integer subInstrumentType, String errorCode, String identifier, String accountType) {
        return new UthInstrumentItemConvertorUtility(instrumentType, subInstrumentType, errorCode, identifier, accountType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UthInstrumentItemConvertorUtility)) {
            return false;
        }
        UthInstrumentItemConvertorUtility uthInstrumentItemConvertorUtility = (UthInstrumentItemConvertorUtility) other;
        return Intrinsics.areEqual(this.instrumentType, uthInstrumentItemConvertorUtility.instrumentType) && Intrinsics.areEqual(this.subInstrumentType, uthInstrumentItemConvertorUtility.subInstrumentType) && Intrinsics.areEqual(this.errorCode, uthInstrumentItemConvertorUtility.errorCode) && Intrinsics.areEqual(this.identifier, uthInstrumentItemConvertorUtility.identifier) && Intrinsics.areEqual(this.accountType, uthInstrumentItemConvertorUtility.accountType);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final Integer getInstrumentType() {
        return this.instrumentType;
    }

    public final Integer getSubInstrumentType() {
        return this.subInstrumentType;
    }

    public int hashCode() {
        Integer num = this.instrumentType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.subInstrumentType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.errorCode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.identifier;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accountType;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "UthInstrumentItemConvertorUtility(instrumentType=" + this.instrumentType + ", subInstrumentType=" + this.subInstrumentType + ", errorCode=" + this.errorCode + ", identifier=" + this.identifier + ", accountType=" + this.accountType + ")";
    }

    public UthInstrumentItemConvertorUtility(Integer num, Integer num2, String str, String str2, String str3) {
        this.instrumentType = num;
        this.subInstrumentType = num2;
        this.errorCode = str;
        this.identifier = str2;
        this.accountType = str3;
    }

    public /* synthetic */ UthInstrumentItemConvertorUtility(Integer num, Integer num2, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3);
    }
}
