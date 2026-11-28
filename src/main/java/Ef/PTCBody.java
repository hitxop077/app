package Ef;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Ef.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"LEf/HicDZW;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "LEf/VVpVRy;", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/pluginupi/common/model/AAnYcst;", "baseUpiResponsePlugin", "<init>", "(LEf/VVpVRy;Lnet/one97/paytm/pluginupi/common/model/AAnYcst;)V", "component1", "()LEf/VVpVRy;", "component2", "()Lnet/one97/paytm/pluginupi/common/model/AAnYcst;", "copy", "(LEf/VVpVRy;Lnet/one97/paytm/pluginupi/common/model/AAnYcst;)LEf/HicDZW;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LEf/VVpVRy;", "getResultInfo", "Lnet/one97/paytm/pluginupi/common/model/AAnYcst;", "getBaseUpiResponsePlugin", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PTCBody implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("txnInfo")
    private final net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponsePlugin;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private final ResultInfo resultInfo;

    public PTCBody(ResultInfo resultInfo, net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponsePlugin) {
        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
        Intrinsics.checkNotNullParameter(baseUpiResponsePlugin, "baseUpiResponsePlugin");
        this.resultInfo = resultInfo;
        this.baseUpiResponsePlugin = baseUpiResponsePlugin;
    }

    public static /* synthetic */ PTCBody copy$default(PTCBody pTCBody, ResultInfo resultInfo, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            resultInfo = pTCBody.resultInfo;
        }
        if ((i10 & 2) != 0) {
            aAnYcst = pTCBody.baseUpiResponsePlugin;
        }
        return pTCBody.copy(resultInfo, aAnYcst);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final net.one97.paytm.pluginupi.common.model.AAnYcst getBaseUpiResponsePlugin() {
        return this.baseUpiResponsePlugin;
    }

    public final PTCBody copy(ResultInfo resultInfo, net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponsePlugin) {
        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
        Intrinsics.checkNotNullParameter(baseUpiResponsePlugin, "baseUpiResponsePlugin");
        return new PTCBody(resultInfo, baseUpiResponsePlugin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PTCBody)) {
            return false;
        }
        PTCBody pTCBody = (PTCBody) other;
        return Intrinsics.areEqual(this.resultInfo, pTCBody.resultInfo) && Intrinsics.areEqual(this.baseUpiResponsePlugin, pTCBody.baseUpiResponsePlugin);
    }

    public final net.one97.paytm.pluginupi.common.model.AAnYcst getBaseUpiResponsePlugin() {
        return this.baseUpiResponsePlugin;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public int hashCode() {
        return (this.resultInfo.hashCode() * 31) + this.baseUpiResponsePlugin.hashCode();
    }

    public String toString() {
        return "PTCBody(resultInfo=" + this.resultInfo + ", baseUpiResponsePlugin=" + this.baseUpiResponsePlugin + ")";
    }
}
