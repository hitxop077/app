package p765z8;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: z8.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B=\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJF\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR6\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b!\u0010\f¨\u0006\""}, d2 = {"Lz8/GU39Hcg;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/oauth/networkmodule/OauthDataModel;", "", "telcoSmsPrefix", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "vmns", "verificationCode", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/ArrayList;", "component3", "copy", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)Lz8/GU39Hcg;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTelcoSmsPrefix", "Ljava/util/ArrayList;", "getVmns", "setVmns", "(Ljava/util/ArrayList;)V", "getVerificationCode", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InitiateDebResponseAPIModel extends PBNetworkDataModel {

    @SerializedName("telcoSmsPrefix")
    private final String telcoSmsPrefix;

    @SerializedName("verificationCode")
    private final String verificationCode;

    @SerializedName("vmns")
    private ArrayList<String> vmns;

    public InitiateDebResponseAPIModel() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InitiateDebResponseAPIModel copy$default(InitiateDebResponseAPIModel initiateDebResponseAPIModel, String str, ArrayList arrayList, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = initiateDebResponseAPIModel.telcoSmsPrefix;
        }
        if ((i10 & 2) != 0) {
            arrayList = initiateDebResponseAPIModel.vmns;
        }
        if ((i10 & 4) != 0) {
            str2 = initiateDebResponseAPIModel.verificationCode;
        }
        return initiateDebResponseAPIModel.copy(str, arrayList, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTelcoSmsPrefix() {
        return this.telcoSmsPrefix;
    }

    public final ArrayList<String> component2() {
        return this.vmns;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerificationCode() {
        return this.verificationCode;
    }

    public final InitiateDebResponseAPIModel copy(String telcoSmsPrefix, ArrayList<String> vmns, String verificationCode) {
        return new InitiateDebResponseAPIModel(telcoSmsPrefix, vmns, verificationCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitiateDebResponseAPIModel)) {
            return false;
        }
        InitiateDebResponseAPIModel initiateDebResponseAPIModel = (InitiateDebResponseAPIModel) other;
        return Intrinsics.areEqual(this.telcoSmsPrefix, initiateDebResponseAPIModel.telcoSmsPrefix) && Intrinsics.areEqual(this.vmns, initiateDebResponseAPIModel.vmns) && Intrinsics.areEqual(this.verificationCode, initiateDebResponseAPIModel.verificationCode);
    }

    public final String getTelcoSmsPrefix() {
        return this.telcoSmsPrefix;
    }

    public final String getVerificationCode() {
        return this.verificationCode;
    }

    public final ArrayList<String> getVmns() {
        return this.vmns;
    }

    public int hashCode() {
        String str = this.telcoSmsPrefix;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<String> arrayList = this.vmns;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str2 = this.verificationCode;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setVmns(ArrayList<String> arrayList) {
        this.vmns = arrayList;
    }

    public String toString() {
        return "InitiateDebResponseAPIModel(telcoSmsPrefix=" + this.telcoSmsPrefix + ", vmns=" + this.vmns + ", verificationCode=" + this.verificationCode + ")";
    }

    public /* synthetic */ InitiateDebResponseAPIModel(String str, ArrayList arrayList, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : arrayList, (i10 & 4) != 0 ? null : str2);
    }

    public InitiateDebResponseAPIModel(String str, ArrayList<String> arrayList, String str2) {
        this.telcoSmsPrefix = str;
        this.vmns = arrayList;
        this.verificationCode = str2;
    }
}
