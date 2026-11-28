package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"LMj/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", SDKConstants.KEY_PER_TXN_LIMIT, "LMj/MY3jR;", "upiBankHealth", "<init>", "(Ljava/lang/String;LMj/MY3jR;)V", "component1", "()Ljava/lang/String;", "component2", "()LMj/MY3jR;", "copy", "(Ljava/lang/String;LMj/MY3jR;)LMj/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPerTxnLimit", "setPerTxnLimit", "(Ljava/lang/String;)V", "LMj/MY3jR;", "getUpiBankHealth", "setUpiBankHealth", "(LMj/MY3jR;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiBankMetaData extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.KEY_PER_TXN_LIMIT)
    private String perTxnLimit;

    @SerializedName("bankHealth")
    private UpiBankHealth upiBankHealth;

    public UpiBankMetaData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UpiBankMetaData copy$default(UpiBankMetaData upiBankMetaData, String str, UpiBankHealth mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiBankMetaData.perTxnLimit;
        }
        if ((i10 & 2) != 0) {
            mY3jR = upiBankMetaData.upiBankHealth;
        }
        return upiBankMetaData.copy(str, mY3jR);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpiBankHealth getUpiBankHealth() {
        return this.upiBankHealth;
    }

    public final UpiBankMetaData copy(String perTxnLimit, UpiBankHealth upiBankHealth) {
        return new UpiBankMetaData(perTxnLimit, upiBankHealth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiBankMetaData)) {
            return false;
        }
        UpiBankMetaData upiBankMetaData = (UpiBankMetaData) other;
        return Intrinsics.areEqual(this.perTxnLimit, upiBankMetaData.perTxnLimit) && Intrinsics.areEqual(this.upiBankHealth, upiBankMetaData.upiBankHealth);
    }

    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public final UpiBankHealth getUpiBankHealth() {
        return this.upiBankHealth;
    }

    public int hashCode() {
        String str = this.perTxnLimit;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UpiBankHealth mY3jR = this.upiBankHealth;
        return iHashCode + (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    public final void setPerTxnLimit(String str) {
        this.perTxnLimit = str;
    }

    public final void setUpiBankHealth(UpiBankHealth mY3jR) {
        this.upiBankHealth = mY3jR;
    }

    public String toString() {
        return "UpiBankMetaData(perTxnLimit=" + this.perTxnLimit + ", upiBankHealth=" + this.upiBankHealth + ")";
    }

    public /* synthetic */ UpiBankMetaData(String str, UpiBankHealth mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new UpiBankHealth(null, null, null, 7, null) : mY3jR);
    }

    public UpiBankMetaData(String str, UpiBankHealth mY3jR) {
        this.perTxnLimit = str;
        this.upiBankHealth = mY3jR;
    }
}
