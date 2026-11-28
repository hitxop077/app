package net.one97.paytm.bank.appmanager;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.commontools.appmanager.model.RawKeyResponse;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.bank.appmanager.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/bank/appmanager/AAnYcst;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "", "status", "message", "Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;", "response", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;)Lnet/one97/paytm/bank/appmanager/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getMessage", "Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;", "getResponse", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TempRawKeyManagerModel extends PBNetworkDataModel {
    public static final int $stable = 8;

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final RawKeyResponse response;

    @SerializedName("status")
    private final String status;

    public TempRawKeyManagerModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ TempRawKeyManagerModel copy$default(TempRawKeyManagerModel tempRawKeyManagerModel, String str, String str2, RawKeyResponse rawKeyResponse, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tempRawKeyManagerModel.status;
        }
        if ((i10 & 2) != 0) {
            str2 = tempRawKeyManagerModel.message;
        }
        if ((i10 & 4) != 0) {
            rawKeyResponse = tempRawKeyManagerModel.response;
        }
        return tempRawKeyManagerModel.copy(str, str2, rawKeyResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RawKeyResponse getResponse() {
        return this.response;
    }

    public final TempRawKeyManagerModel copy(String status, String message, RawKeyResponse response) {
        return new TempRawKeyManagerModel(status, message, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TempRawKeyManagerModel)) {
            return false;
        }
        TempRawKeyManagerModel tempRawKeyManagerModel = (TempRawKeyManagerModel) other;
        return Intrinsics.areEqual(this.status, tempRawKeyManagerModel.status) && Intrinsics.areEqual(this.message, tempRawKeyManagerModel.message) && Intrinsics.areEqual(this.response, tempRawKeyManagerModel.response);
    }

    public final String getMessage() {
        return this.message;
    }

    public final RawKeyResponse getResponse() {
        return this.response;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RawKeyResponse rawKeyResponse = this.response;
        return iHashCode2 + (rawKeyResponse != null ? rawKeyResponse.hashCode() : 0);
    }

    public String toString() {
        return "TempRawKeyManagerModel(status=" + this.status + ", message=" + this.message + ", response=" + this.response + ")";
    }

    public /* synthetic */ TempRawKeyManagerModel(String str, String str2, RawKeyResponse rawKeyResponse, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : rawKeyResponse);
    }

    public TempRawKeyManagerModel(String str, String str2, RawKeyResponse rawKeyResponse) {
        this.status = str;
        this.message = str2;
        this.response = rawKeyResponse;
    }
}
