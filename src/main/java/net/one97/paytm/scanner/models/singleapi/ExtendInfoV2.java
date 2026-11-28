package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012&\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010#\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bHÆ\u0003Jo\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R>\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/ExtendInfoV2;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "lenderId", "", "lenderDescription", "otpRequired", "passcodeRequired", "key", "additionalProperties", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "getLenderId", "()Ljava/lang/String;", "setLenderId", "(Ljava/lang/String;)V", "getLenderDescription", "setLenderDescription", "getOtpRequired", "setOtpRequired", "getPasscodeRequired", "setPasscodeRequired", "getKey", "setKey", "getAdditionalProperties", "()Ljava/util/HashMap;", "setAdditionalProperties", "(Ljava/util/HashMap;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExtendInfoV2 implements IJRDataModel {

    @SerializedName("additionalProperties")
    private HashMap<String, Object> additionalProperties;

    @SerializedName("key")
    private String key;

    @SerializedName("lenderDescription")
    private String lenderDescription;

    @SerializedName("lenderId")
    private String lenderId;

    @SerializedName("otpRequired")
    private String otpRequired;

    @SerializedName("passcodeRequired")
    private String passcodeRequired;

    public ExtendInfoV2(String str, String str2, String str3, String str4, String str5, HashMap<String, Object> map) {
        this.lenderId = str;
        this.lenderDescription = str2;
        this.otpRequired = str3;
        this.passcodeRequired = str4;
        this.key = str5;
        this.additionalProperties = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtendInfoV2 copy$default(ExtendInfoV2 extendInfoV2, String str, String str2, String str3, String str4, String str5, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = extendInfoV2.lenderId;
        }
        if ((i10 & 2) != 0) {
            str2 = extendInfoV2.lenderDescription;
        }
        if ((i10 & 4) != 0) {
            str3 = extendInfoV2.otpRequired;
        }
        if ((i10 & 8) != 0) {
            str4 = extendInfoV2.passcodeRequired;
        }
        if ((i10 & 16) != 0) {
            str5 = extendInfoV2.key;
        }
        if ((i10 & 32) != 0) {
            map = extendInfoV2.additionalProperties;
        }
        String str6 = str5;
        HashMap map2 = map;
        return extendInfoV2.copy(str, str2, str3, str4, str6, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLenderId() {
        return this.lenderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLenderDescription() {
        return this.lenderDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOtpRequired() {
        return this.otpRequired;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPasscodeRequired() {
        return this.passcodeRequired;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final HashMap<String, Object> component6() {
        return this.additionalProperties;
    }

    public final ExtendInfoV2 copy(String lenderId, String lenderDescription, String otpRequired, String passcodeRequired, String key, HashMap<String, Object> additionalProperties) {
        return new ExtendInfoV2(lenderId, lenderDescription, otpRequired, passcodeRequired, key, additionalProperties);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtendInfoV2)) {
            return false;
        }
        ExtendInfoV2 extendInfoV2 = (ExtendInfoV2) other;
        return Intrinsics.areEqual(this.lenderId, extendInfoV2.lenderId) && Intrinsics.areEqual(this.lenderDescription, extendInfoV2.lenderDescription) && Intrinsics.areEqual(this.otpRequired, extendInfoV2.otpRequired) && Intrinsics.areEqual(this.passcodeRequired, extendInfoV2.passcodeRequired) && Intrinsics.areEqual(this.key, extendInfoV2.key) && Intrinsics.areEqual(this.additionalProperties, extendInfoV2.additionalProperties);
    }

    public final HashMap<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLenderDescription() {
        return this.lenderDescription;
    }

    public final String getLenderId() {
        return this.lenderId;
    }

    public final String getOtpRequired() {
        return this.otpRequired;
    }

    public final String getPasscodeRequired() {
        return this.passcodeRequired;
    }

    public int hashCode() {
        String str = this.lenderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lenderDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otpRequired;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.passcodeRequired;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.key;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        HashMap<String, Object> map = this.additionalProperties;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final void setAdditionalProperties(HashMap<String, Object> map) {
        this.additionalProperties = map;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setLenderDescription(String str) {
        this.lenderDescription = str;
    }

    public final void setLenderId(String str) {
        this.lenderId = str;
    }

    public final void setOtpRequired(String str) {
        this.otpRequired = str;
    }

    public final void setPasscodeRequired(String str) {
        this.passcodeRequired = str;
    }

    public String toString() {
        return "ExtendInfoV2(lenderId=" + this.lenderId + ", lenderDescription=" + this.lenderDescription + ", otpRequired=" + this.otpRequired + ", passcodeRequired=" + this.passcodeRequired + ", key=" + this.key + ", additionalProperties=" + this.additionalProperties + ")";
    }

    public /* synthetic */ ExtendInfoV2(String str, String str2, String str3, String str4, String str5, HashMap map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, map);
    }
}
