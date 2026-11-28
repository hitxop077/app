package Mg;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010JX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b#\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b%\u0010\u0010¨\u0006&"}, d2 = {"LMg/LksRT6;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "instrumentType", "subInstrumentType", "", "identifier", CJRConstants.PASS_ACCT_TYPE, "logoUrl", "instrumentName", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LMg/LksRT6;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getInstrumentType", "getSubInstrumentType", "Ljava/lang/String;", "getIdentifier", "getAccountType", "getLogoUrl", "getInstrumentName", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LksRT6 implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private final String accountType;

    @SerializedName("identifier")
    private final String identifier;

    @SerializedName("instrumentName")
    private final String instrumentName;

    @SerializedName("instrumentType")
    private final Integer instrumentType;

    @SerializedName("logoUrl")
    private final String logoUrl;

    @SerializedName("subInstrumentType")
    private final Integer subInstrumentType;

    public LksRT6() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ LksRT6 copy$default(LksRT6 lksRT6, Integer num, Integer num2, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = lksRT6.instrumentType;
        }
        if ((i10 & 2) != 0) {
            num2 = lksRT6.subInstrumentType;
        }
        if ((i10 & 4) != 0) {
            str = lksRT6.identifier;
        }
        if ((i10 & 8) != 0) {
            str2 = lksRT6.accountType;
        }
        if ((i10 & 16) != 0) {
            str3 = lksRT6.logoUrl;
        }
        if ((i10 & 32) != 0) {
            str4 = lksRT6.instrumentName;
        }
        String str5 = str3;
        String str6 = str4;
        return lksRT6.copy(num, num2, str, str2, str5, str6);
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
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInstrumentName() {
        return this.instrumentName;
    }

    public final LksRT6 copy(Integer instrumentType, Integer subInstrumentType, String identifier, String accountType, String logoUrl, String instrumentName) {
        return new LksRT6(instrumentType, subInstrumentType, identifier, accountType, logoUrl, instrumentName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) other;
        return Intrinsics.areEqual(this.instrumentType, lksRT6.instrumentType) && Intrinsics.areEqual(this.subInstrumentType, lksRT6.subInstrumentType) && Intrinsics.areEqual(this.identifier, lksRT6.identifier) && Intrinsics.areEqual(this.accountType, lksRT6.accountType) && Intrinsics.areEqual(this.logoUrl, lksRT6.logoUrl) && Intrinsics.areEqual(this.instrumentName, lksRT6.instrumentName);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getInstrumentName() {
        return this.instrumentName;
    }

    public final Integer getInstrumentType() {
        return this.instrumentType;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final Integer getSubInstrumentType() {
        return this.subInstrumentType;
    }

    public int hashCode() {
        Integer num = this.instrumentType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.subInstrumentType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.identifier;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accountType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logoUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.instrumentName;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public LksRT6(Integer num, Integer num2, String str, String str2, String str3, String str4) {
        this.instrumentType = num;
        this.subInstrumentType = num2;
        this.identifier = str;
        this.accountType = str2;
        this.logoUrl = str3;
        this.instrumentName = str4;
    }

    public String toString() {
        return "UthInstrumentItem(instrumentType=" + this.instrumentType + ", subInstrumentType=" + this.subInstrumentType + fsCaRAQgJwKsm.TLNUyXkDWem + this.identifier + ", accountType=" + this.accountType + ", logoUrl=" + this.logoUrl + ", instrumentName=" + this.instrumentName + ")";
    }

    public /* synthetic */ LksRT6(Integer num, Integer num2, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4);
    }
}
