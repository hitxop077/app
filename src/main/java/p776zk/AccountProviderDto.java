package p776zk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.selectbank.data.models.MY3jR;

/* JADX INFO: renamed from: zk.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0018\u00010\u0002R\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ>\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\b\u0018\u00010\u0002R\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b!\u0010\u000e¨\u0006\""}, d2 = {"Lzk/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR;", "respDetails", "", "status", "responseCode", "responseMessage", "<init>", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lzk/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;", "getRespDetails", "Ljava/lang/String;", "getStatus", "getResponseCode", "getResponseMessage", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AccountProviderDto extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("respDetails")
    private final MY3jR.AAnYcst respDetails;

    @SerializedName("respCode")
    private final String responseCode;

    @SerializedName("respMessage")
    private final String responseMessage;

    @SerializedName("status")
    private final String status;

    public AccountProviderDto(MY3jR.AAnYcst aAnYcst, String status, String responseCode, String responseMessage) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
        this.respDetails = aAnYcst;
        this.status = status;
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
    }

    public static /* synthetic */ AccountProviderDto copy$default(AccountProviderDto accountProviderDto, MY3jR.AAnYcst aAnYcst, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aAnYcst = accountProviderDto.respDetails;
        }
        if ((i10 & 2) != 0) {
            str = accountProviderDto.status;
        }
        if ((i10 & 4) != 0) {
            str2 = accountProviderDto.responseCode;
        }
        if ((i10 & 8) != 0) {
            str3 = accountProviderDto.responseMessage;
        }
        return accountProviderDto.copy(aAnYcst, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MY3jR.AAnYcst getRespDetails() {
        return this.respDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResponseMessage() {
        return this.responseMessage;
    }

    public final AccountProviderDto copy(MY3jR.AAnYcst respDetails, String status, String responseCode, String responseMessage) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
        return new AccountProviderDto(respDetails, status, responseCode, responseMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountProviderDto)) {
            return false;
        }
        AccountProviderDto accountProviderDto = (AccountProviderDto) other;
        return Intrinsics.areEqual(this.respDetails, accountProviderDto.respDetails) && Intrinsics.areEqual(this.status, accountProviderDto.status) && Intrinsics.areEqual(this.responseCode, accountProviderDto.responseCode) && Intrinsics.areEqual(this.responseMessage, accountProviderDto.responseMessage);
    }

    public final MY3jR.AAnYcst getRespDetails() {
        return this.respDetails;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getResponseMessage() {
        return this.responseMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        MY3jR.AAnYcst aAnYcst = this.respDetails;
        return ((((((aAnYcst == null ? 0 : aAnYcst.hashCode()) * 31) + this.status.hashCode()) * 31) + this.responseCode.hashCode()) * 31) + this.responseMessage.hashCode();
    }

    public String toString() {
        return "AccountProviderDto(respDetails=" + this.respDetails + ", status=" + this.status + ", responseCode=" + this.responseCode + ", responseMessage=" + this.responseMessage + ")";
    }
}
