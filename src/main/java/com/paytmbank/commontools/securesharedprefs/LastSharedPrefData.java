package com.paytmbank.commontools.securesharedprefs;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0001HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006#"}, d2 = {"Lcom/paytmbank/commontools/securesharedprefs/LastSharedPrefData;", "", "key", "", "sharedPrefType", "Lcom/paytmbank/commontools/securesharedprefs/SharedPrefType;", "defaultValue", "fromCommon", "", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "prefKey", "<init>", "(Ljava/lang/String;Lcom/paytmbank/commontools/securesharedprefs/SharedPrefType;Ljava/lang/Object;ZLjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getSharedPrefType", "()Lcom/paytmbank/commontools/securesharedprefs/SharedPrefType;", "getDefaultValue", "()Ljava/lang/Object;", "getFromCommon", "()Z", "getVerticalId", "getPrefKey", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LastSharedPrefData {
    private final Object defaultValue;
    private final boolean fromCommon;
    private final String key;
    private final String prefKey;
    private final SharedPrefType sharedPrefType;
    private final String verticalId;

    public LastSharedPrefData(String key, SharedPrefType sharedPrefType, Object defaultValue, boolean z10, String verticalId, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sharedPrefType, "sharedPrefType");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.key = key;
        this.sharedPrefType = sharedPrefType;
        this.defaultValue = defaultValue;
        this.fromCommon = z10;
        this.verticalId = verticalId;
        this.prefKey = str;
    }

    public static /* synthetic */ LastSharedPrefData copy$default(LastSharedPrefData lastSharedPrefData, String str, SharedPrefType sharedPrefType, Object obj, boolean z10, String str2, String str3, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = lastSharedPrefData.key;
        }
        if ((i10 & 2) != 0) {
            sharedPrefType = lastSharedPrefData.sharedPrefType;
        }
        if ((i10 & 4) != 0) {
            obj = lastSharedPrefData.defaultValue;
        }
        if ((i10 & 8) != 0) {
            z10 = lastSharedPrefData.fromCommon;
        }
        if ((i10 & 16) != 0) {
            str2 = lastSharedPrefData.verticalId;
        }
        if ((i10 & 32) != 0) {
            str3 = lastSharedPrefData.prefKey;
        }
        String str4 = str2;
        String str5 = str3;
        return lastSharedPrefData.copy(str, sharedPrefType, obj, z10, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SharedPrefType getSharedPrefType() {
        return this.sharedPrefType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFromCommon() {
        return this.fromCommon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVerticalId() {
        return this.verticalId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrefKey() {
        return this.prefKey;
    }

    public final LastSharedPrefData copy(String key, SharedPrefType sharedPrefType, Object defaultValue, boolean fromCommon, String verticalId, String prefKey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sharedPrefType, "sharedPrefType");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return new LastSharedPrefData(key, sharedPrefType, defaultValue, fromCommon, verticalId, prefKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastSharedPrefData)) {
            return false;
        }
        LastSharedPrefData lastSharedPrefData = (LastSharedPrefData) other;
        return Intrinsics.areEqual(this.key, lastSharedPrefData.key) && this.sharedPrefType == lastSharedPrefData.sharedPrefType && Intrinsics.areEqual(this.defaultValue, lastSharedPrefData.defaultValue) && this.fromCommon == lastSharedPrefData.fromCommon && Intrinsics.areEqual(this.verticalId, lastSharedPrefData.verticalId) && Intrinsics.areEqual(this.prefKey, lastSharedPrefData.prefKey);
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final boolean getFromCommon() {
        return this.fromCommon;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPrefKey() {
        return this.prefKey;
    }

    public final SharedPrefType getSharedPrefType() {
        return this.sharedPrefType;
    }

    public final String getVerticalId() {
        return this.verticalId;
    }

    public int hashCode() {
        int iHashCode = (this.verticalId.hashCode() + ((Boolean.hashCode(this.fromCommon) + ((this.defaultValue.hashCode() + ((this.sharedPrefType.hashCode() + (this.key.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.prefKey;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LastSharedPrefData(key=" + this.key + ", sharedPrefType=" + this.sharedPrefType + ", defaultValue=" + this.defaultValue + ", fromCommon=" + this.fromCommon + ", verticalId=" + this.verticalId + ", prefKey=" + this.prefKey + ")";
    }

    public /* synthetic */ LastSharedPrefData(String str, SharedPrefType sharedPrefType, Object obj, boolean z10, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, sharedPrefType, obj, z10, str2, (i10 & 32) != 0 ? null : str3);
    }
}
