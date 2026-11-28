package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/PostpaidRules;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "field", "", "operator", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getField", "()Ljava/lang/String;", "getOperator", "getValue", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostpaidRules extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("field")
    private final String field;

    @SerializedName("operator")
    private final String operator;

    @SerializedName("value")
    private final Object value;

    public PostpaidRules(String str, String str2, Object obj) {
        this.field = str;
        this.operator = str2;
        this.value = obj;
    }

    public static /* synthetic */ PostpaidRules copy$default(PostpaidRules postpaidRules, String str, String str2, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = postpaidRules.field;
        }
        if ((i10 & 2) != 0) {
            str2 = postpaidRules.operator;
        }
        if ((i10 & 4) != 0) {
            obj = postpaidRules.value;
        }
        return postpaidRules.copy(str, str2, obj);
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
    public final Object getValue() {
        return this.value;
    }

    public final PostpaidRules copy(String field, String operator, Object value) {
        return new PostpaidRules(field, operator, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostpaidRules)) {
            return false;
        }
        PostpaidRules postpaidRules = (PostpaidRules) other;
        return Intrinsics.areEqual(this.field, postpaidRules.field) && Intrinsics.areEqual(this.operator, postpaidRules.operator) && Intrinsics.areEqual(this.value, postpaidRules.value);
    }

    public final String getField() {
        return this.field;
    }

    public final String getOperator() {
        return this.operator;
    }

    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.field;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.operator;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.value;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "PostpaidRules(field=" + this.field + ", operator=" + this.operator + ", value=" + this.value + ")";
    }
}
