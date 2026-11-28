package com.paytm.sprint.sdk.sdui.jql;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPath;", "", "tokens", "", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "pathString", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getTokens", "()Ljava/util/List;", "getPathString", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JsonPath {
    public static final int $stable = 8;
    private final String pathString;
    private final List<JsonPathToken> tokens;

    /* JADX WARN: Multi-variable type inference failed */
    public JsonPath(List<? extends JsonPathToken> tokens, String str) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        this.tokens = tokens;
        this.pathString = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JsonPath copy$default(JsonPath jsonPath, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = jsonPath.tokens;
        }
        if ((i10 & 2) != 0) {
            str = jsonPath.pathString;
        }
        return jsonPath.copy(list, str);
    }

    public final List<JsonPathToken> component1() {
        return this.tokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPathString() {
        return this.pathString;
    }

    public final JsonPath copy(List<? extends JsonPathToken> tokens, String pathString) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        return new JsonPath(tokens, pathString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsonPath)) {
            return false;
        }
        JsonPath jsonPath = (JsonPath) other;
        return Intrinsics.areEqual(this.tokens, jsonPath.tokens) && Intrinsics.areEqual(this.pathString, jsonPath.pathString);
    }

    public final String getPathString() {
        return this.pathString;
    }

    public final List<JsonPathToken> getTokens() {
        return this.tokens;
    }

    public int hashCode() {
        int iHashCode = this.tokens.hashCode() * 31;
        String str = this.pathString;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "JsonPath(tokens=" + this.tokens + ", pathString=" + this.pathString + ")";
    }

    public /* synthetic */ JsonPath(List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : str);
    }
}
