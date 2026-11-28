package com.paytm.sprint.sdk.template;

import Db.JQAVH;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u0004\u0018\u00010\u0003*\u00020\u0005H\u0002J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J+\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundlePropSpec;", "", "type", "", "default", "Lkotlinx/serialization/json/JsonElement;", "required", "", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Z)V", "getType", "()Ljava/lang/String;", "getDefault", "()Lkotlinx/serialization/json/JsonElement;", "getRequired", "()Z", "typeMismatch", "value", "typeMismatch$sprint_sdk_release", "jsonPrimitiveContent", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BundlePropSpec {
    public static final int $stable = 8;
    private final JsonElement default;
    private final boolean required;
    private final String type;

    public BundlePropSpec() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ BundlePropSpec copy$default(BundlePropSpec bundlePropSpec, String str, JsonElement jsonElement, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bundlePropSpec.type;
        }
        if ((i10 & 2) != 0) {
            jsonElement = bundlePropSpec.default;
        }
        if ((i10 & 4) != 0) {
            z10 = bundlePropSpec.required;
        }
        return bundlePropSpec.copy(str, jsonElement, z10);
    }

    private final String jsonPrimitiveContent(JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JQAVH.dUI84(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    public final BundlePropSpec copy(String type, JsonElement jsonElement, boolean required) {
        return new BundlePropSpec(type, jsonElement, required);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundlePropSpec)) {
            return false;
        }
        BundlePropSpec bundlePropSpec = (BundlePropSpec) other;
        return Intrinsics.areEqual(this.type, bundlePropSpec.type) && Intrinsics.areEqual(this.default, bundlePropSpec.default) && this.required == bundlePropSpec.required;
    }

    public final JsonElement getDefault() {
        return this.default;
    }

    public final boolean getRequired() {
        return this.required;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonElement jsonElement = this.default;
        return ((iHashCode + (jsonElement != null ? jsonElement.hashCode() : 0)) * 31) + Boolean.hashCode(this.required);
    }

    public String toString() {
        return "BundlePropSpec(type=" + this.type + ", default=" + this.default + ", required=" + this.required + ")";
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0 A[RETURN] */
    public final String typeMismatch$sprint_sdk_release(JsonElement value) {
        String str;
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof JsonObject) {
            str = SFMiYa.PARAM_TYPE_OBJECT;
        } else if (value instanceof JsonArray) {
            str = "array";
        } else {
            if (!(value instanceof JsonPrimitive)) {
                throw new NoWhenBranchMatchedException();
            }
            if (value instanceof JsonNull) {
                str = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            } else {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) value;
                if (jsonPrimitive.qLLw0g()) {
                    str = "string";
                } else if (JQAVH.osx7Pl0E(jsonPrimitive) != null) {
                    str = "boolean";
                } else if (StringsKt.toDoubleOrNull(jsonPrimitive.dUI84()) != null) {
                    str = "number";
                } else {
                    str = "string";
                }
            }
        }
        String str2 = this.type;
        if (str2 != null && !Intrinsics.areEqual(str2, str)) {
            if (Intrinsics.areEqual(str2, "number")) {
                if (Intrinsics.areEqual(str, "string")) {
                    String strJsonPrimitiveContent = jsonPrimitiveContent(value);
                    if ((strJsonPrimitiveContent != null ? StringsKt.toDoubleOrNull(strJsonPrimitiveContent) : null) == null) {
                        if (!Intrinsics.areEqual(str, SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                            return str;
                        }
                    }
                } else if (!Intrinsics.areEqual(str, SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    return str;
                }
            } else if (Intrinsics.areEqual(str2, "boolean")) {
                if (Intrinsics.areEqual(str, "string")) {
                    String strJsonPrimitiveContent2 = jsonPrimitiveContent(value);
                    if ((strJsonPrimitiveContent2 != null ? StringsKt.toBooleanStrictOrNull(strJsonPrimitiveContent2) : null) == null) {
                        if (!Intrinsics.areEqual(str, SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                            return str;
                        }
                    }
                } else if (!Intrinsics.areEqual(str, SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    return str;
                }
            } else if (Intrinsics.areEqual(str2, "string") || Intrinsics.areEqual(str2, SFMiYa.PARAM_TYPE_OBJECT) || Intrinsics.areEqual(str2, "array")) {
                if (!Intrinsics.areEqual(str, SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    return str;
                }
            }
        }
        return null;
    }

    public BundlePropSpec(String str, JsonElement jsonElement, boolean z10) {
        this.type = str;
        this.default = jsonElement;
        this.required = z10;
    }

    public /* synthetic */ BundlePropSpec(String str, JsonElement jsonElement, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : jsonElement, (i10 & 4) != 0 ? false : z10);
    }
}
