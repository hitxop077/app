package net.one97.storefront.client;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \n2\u00020\u0001:\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/client/SFCacheDataType;", "", "<init>", "()V", "toDataString", "", "BooleanTypeSF", "StringTypeSF", "IntTypeSF", "FloatTypeSF", "Companion", "Lnet/one97/storefront/client/SFCacheDataType$BooleanTypeSF;", "Lnet/one97/storefront/client/SFCacheDataType$FloatTypeSF;", "Lnet/one97/storefront/client/SFCacheDataType$IntTypeSF;", "Lnet/one97/storefront/client/SFCacheDataType$StringTypeSF;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SFCacheDataType {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/client/SFCacheDataType$BooleanTypeSF;", "Lnet/one97/storefront/client/SFCacheDataType;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BooleanTypeSF extends SFCacheDataType {
        public static final int $stable = 0;
        private final boolean value;

        public BooleanTypeSF(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ BooleanTypeSF copy$default(BooleanTypeSF booleanTypeSF, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = booleanTypeSF.value;
            }
            return booleanTypeSF.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final BooleanTypeSF copy(boolean value) {
            return new BooleanTypeSF(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BooleanTypeSF) && this.value == ((BooleanTypeSF) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "BooleanTypeSF(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/one97/storefront/client/SFCacheDataType$Companion;", "", "<init>", "()V", "fromDataString", "Lnet/one97/storefront/client/SFCacheDataType;", "dataString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final SFCacheDataType fromDataString(String dataString) throws JSONException {
            Intrinsics.checkNotNullParameter(dataString, "dataString");
            JSONObject jSONObject = new JSONObject(dataString);
            String string = jSONObject.getString("type");
            if (string != null) {
                switch (string.hashCode()) {
                    case -1637384907:
                        if (string.equals("BooleanTypeSF")) {
                            return new BooleanTypeSF(jSONObject.optBoolean("value", false));
                        }
                        break;
                    case -99994519:
                        if (string.equals("FloatTypeSF")) {
                            return new FloatTypeSF((float) jSONObject.optDouble("value", 0.0d));
                        }
                        break;
                    case 278348446:
                        if (string.equals("StringTypeSF")) {
                            String strOptString = jSONObject.optString("value", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            return new StringTypeSF(strOptString);
                        }
                        break;
                    case 2026661820:
                        if (string.equals("IntTypeSF")) {
                            return new IntTypeSF(jSONObject.optInt("value", 0));
                        }
                        break;
                }
            }
            throw new IllegalArgumentException("Invalid SFCacheDataType");
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/client/SFCacheDataType$FloatTypeSF;", "Lnet/one97/storefront/client/SFCacheDataType;", "value", "", "<init>", "(F)V", "getValue", "()F", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FloatTypeSF extends SFCacheDataType {
        public static final int $stable = 0;
        private final float value;

        public FloatTypeSF(float f10) {
            super(null);
            this.value = f10;
        }

        public static /* synthetic */ FloatTypeSF copy$default(FloatTypeSF floatTypeSF, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = floatTypeSF.value;
            }
            return floatTypeSF.copy(f10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        public final FloatTypeSF copy(float value) {
            return new FloatTypeSF(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FloatTypeSF) && Float.compare(this.value, ((FloatTypeSF) other).value) == 0;
        }

        public final float getValue() {
            return this.value;
        }

        public int hashCode() {
            return Float.hashCode(this.value);
        }

        public String toString() {
            return "FloatTypeSF(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/client/SFCacheDataType$IntTypeSF;", "Lnet/one97/storefront/client/SFCacheDataType;", "value", "", "<init>", "(I)V", "getValue", "()I", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IntTypeSF extends SFCacheDataType {
        public static final int $stable = 0;
        private final int value;

        public IntTypeSF(int i10) {
            super(null);
            this.value = i10;
        }

        public static /* synthetic */ IntTypeSF copy$default(IntTypeSF intTypeSF, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = intTypeSF.value;
            }
            return intTypeSF.copy(i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        public final IntTypeSF copy(int value) {
            return new IntTypeSF(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IntTypeSF) && this.value == ((IntTypeSF) other).value;
        }

        public final int getValue() {
            return this.value;
        }

        public int hashCode() {
            return Integer.hashCode(this.value);
        }

        public String toString() {
            return "IntTypeSF(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/client/SFCacheDataType$StringTypeSF;", "Lnet/one97/storefront/client/SFCacheDataType;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StringTypeSF extends SFCacheDataType {
        public static final int $stable = 0;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringTypeSF(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ StringTypeSF copy$default(StringTypeSF stringTypeSF, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = stringTypeSF.value;
            }
            return stringTypeSF.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final StringTypeSF copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new StringTypeSF(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StringTypeSF) && Intrinsics.areEqual(this.value, ((StringTypeSF) other).value);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "StringTypeSF(value=" + this.value + ")";
        }
    }

    public /* synthetic */ SFCacheDataType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String toDataString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this instanceof BooleanTypeSF) {
            jSONObject.put("type", "BooleanTypeSF").put("value", ((BooleanTypeSF) this).getValue());
        } else if (this instanceof StringTypeSF) {
            jSONObject.put("type", "StringTypeSF").put("value", ((StringTypeSF) this).getValue());
        } else if (this instanceof IntTypeSF) {
            jSONObject.put("type", "IntTypeSF").put("value", ((IntTypeSF) this).getValue());
        } else {
            if (!(this instanceof FloatTypeSF)) {
                throw new NoWhenBranchMatchedException();
            }
            jSONObject.put("type", "FloatTypeSF").put("value", Float.valueOf(((FloatTypeSF) this).getValue()));
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private SFCacheDataType() {
    }
}
