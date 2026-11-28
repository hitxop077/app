package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.bankmt.VaiTyLF, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u001f2\u00060\u0001j\u0002`\u0002:\u0001 B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001a\u0010\u001e¨\u0006!"}, d2 = {"Lcom/paytmbank/bankmt/VaiTyLF;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "Lcom/paytmbank/bankmt/EcP69;", "status", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "data", "Lcom/paytmbank/bankmt/CadWAic;", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(Lcom/paytmbank/bankmt/EcP69;Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/bankmt/CadWAic;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Lcom/paytmbank/bankmt/EcP69;", "c", "()Lcom/paytmbank/bankmt/EcP69;", "b", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "()Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/bankmt/CadWAic;", "()Lcom/paytmbank/bankmt/CadWAic;", "d", "MY3jR", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NetworkResource implements IJRDataModel {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("status")
    private final EcP69 status;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("data")
    private final PBNetworkDataModel data;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private final CadWAic error;

    /* JADX INFO: renamed from: com.paytmbank.bankmt.VaiTyLF$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NetworkResource aXYSYCVY(PBNetworkDataModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new NetworkResource(EcP69.SUCCESS, data, null);
        }

        public final NetworkResource eszJ2B0a() {
            return new NetworkResource(EcP69.PROGRESS, null, null);
        }

        public Companion() {
        }
    }

    public NetworkResource(EcP69 status, PBNetworkDataModel pBNetworkDataModel, CadWAic cadWAic) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.data = pBNetworkDataModel;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PBNetworkDataModel getData() {
        return this.data;
    }

    public final CadWAic b() {
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EcP69 getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkResource)) {
            return false;
        }
        NetworkResource networkResource = (NetworkResource) other;
        return this.status == networkResource.status && Intrinsics.areEqual(this.data, networkResource.data) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        PBNetworkDataModel pBNetworkDataModel = this.data;
        return (iHashCode + (pBNetworkDataModel == null ? 0 : pBNetworkDataModel.hashCode())) * 31;
    }

    public String toString() {
        return "NetworkResource(status=" + this.status + ", data=" + this.data + ", error=" + ((Object) null) + ")";
    }
}
