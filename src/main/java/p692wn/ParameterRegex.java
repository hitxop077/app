package p692wn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: wn.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lwn/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "parameter", "regex", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lwn/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getParameter", "getRegex", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ParameterRegex extends IJRPaytmDataModel {

    @SerializedName("parameter")
    private final String parameter;

    @SerializedName("regex")
    private final String regex;

    public ParameterRegex(String parameter, String regex) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(regex, "regex");
        this.parameter = parameter;
        this.regex = regex;
    }

    public static /* synthetic */ ParameterRegex copy$default(ParameterRegex parameterRegex, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = parameterRegex.parameter;
        }
        if ((i10 & 2) != 0) {
            str2 = parameterRegex.regex;
        }
        return parameterRegex.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParameter() {
        return this.parameter;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }

    public final ParameterRegex copy(String parameter, String regex) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(regex, "regex");
        return new ParameterRegex(parameter, regex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParameterRegex)) {
            return false;
        }
        ParameterRegex parameterRegex = (ParameterRegex) other;
        return Intrinsics.areEqual(this.parameter, parameterRegex.parameter) && Intrinsics.areEqual(this.regex, parameterRegex.regex);
    }

    public final String getParameter() {
        return this.parameter;
    }

    public final String getRegex() {
        return this.regex;
    }

    public int hashCode() {
        return (this.parameter.hashCode() * 31) + this.regex.hashCode();
    }

    public String toString() {
        return "ParameterRegex(parameter=" + this.parameter + ", regex=" + this.regex + ")";
    }
}
