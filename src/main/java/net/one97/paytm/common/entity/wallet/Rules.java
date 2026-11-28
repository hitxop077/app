package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/Rules;", "", "field", "", "operator", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getField", "()Ljava/lang/String;", "setField", "(Ljava/lang/String;)V", "getOperator", "setOperator", "getValue", "()Ljava/lang/Double;", "setValue", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lnet/one97/paytm/common/entity/wallet/Rules;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Rules {

    @SerializedName("field")
    private String field;

    @SerializedName("operator")
    private String operator;

    @SerializedName("value")
    private Double value;

    public Rules() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Rules copy$default(Rules rules, String str, String str2, Double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rules.field;
        }
        if ((i10 & 2) != 0) {
            str2 = rules.operator;
        }
        if ((i10 & 4) != 0) {
            d10 = rules.value;
        }
        return rules.copy(str, str2, d10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getField() {
        return this.field;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOperator() {
        return this.operator;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    public final Rules copy(String field, String operator, Double value) {
        return new Rules(field, operator, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rules)) {
            return false;
        }
        Rules rules = (Rules) other;
        return Intrinsics.areEqual(this.field, rules.field) && Intrinsics.areEqual(this.operator, rules.operator) && Intrinsics.areEqual((Object) this.value, (Object) rules.value);
    }

    public final String getField() {
        return this.field;
    }

    public final String getOperator() {
        return this.operator;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.field;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.operator;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d10 = this.value;
        return iHashCode2 + (d10 != null ? d10.hashCode() : 0);
    }

    public final void setField(String str) {
        this.field = str;
    }

    public final void setOperator(String str) {
        this.operator = str;
    }

    public final void setValue(Double d10) {
        this.value = d10;
    }

    public String toString() {
        return "Rules(field=" + this.field + ", operator=" + this.operator + ", value=" + this.value + ")";
    }

    public Rules(String str, String str2, Double d10) {
        this.field = str;
        this.operator = str2;
        this.value = d10;
    }

    public /* synthetic */ Rules(String str, String str2, Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : d10);
    }
}
