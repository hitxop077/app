package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRExtensionInputFieldAttributes;", "Lnet/one97/paytm/common/entity/IJRDataModel;", SFMiYa.WEEX_HANSEL_CONFIG_KEY, "", "display", "value", "colorCode", "bottomSheet", "Lnet/one97/paytm/recharge/model/v4/CJRBottomSheetAttribute;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRBottomSheetAttribute;)V", "getConfigKey", "()Ljava/lang/String;", "getDisplay", "getValue", "setValue", "(Ljava/lang/String;)V", "getColorCode", "setColorCode", "getBottomSheet", "()Lnet/one97/paytm/recharge/model/v4/CJRBottomSheetAttribute;", "setBottomSheet", "(Lnet/one97/paytm/recharge/model/v4/CJRBottomSheetAttribute;)V", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRExtensionInputFieldAttributes implements IJRDataModel {

    @SerializedName(SFConstants.ITEM_TYPE_INTERSTITIAL_BS)
    private CJRBottomSheetAttribute bottomSheet;

    @SerializedName("colorCode")
    private String colorCode;

    @SerializedName(SFMiYa.WEEX_HANSEL_CONFIG_KEY)
    private final String configKey;

    @SerializedName("display")
    private final String display;

    @SerializedName("value")
    private String value;

    public CJRExtensionInputFieldAttributes() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CJRExtensionInputFieldAttributes copy$default(CJRExtensionInputFieldAttributes cJRExtensionInputFieldAttributes, String str, String str2, String str3, String str4, CJRBottomSheetAttribute cJRBottomSheetAttribute, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRExtensionInputFieldAttributes.configKey;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRExtensionInputFieldAttributes.display;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRExtensionInputFieldAttributes.value;
        }
        if ((i10 & 8) != 0) {
            str4 = cJRExtensionInputFieldAttributes.colorCode;
        }
        if ((i10 & 16) != 0) {
            cJRBottomSheetAttribute = cJRExtensionInputFieldAttributes.bottomSheet;
        }
        CJRBottomSheetAttribute cJRBottomSheetAttribute2 = cJRBottomSheetAttribute;
        String str5 = str3;
        return cJRExtensionInputFieldAttributes.copy(str, str2, str5, str4, cJRBottomSheetAttribute2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigKey() {
        return this.configKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getColorCode() {
        return this.colorCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CJRBottomSheetAttribute getBottomSheet() {
        return this.bottomSheet;
    }

    public final CJRExtensionInputFieldAttributes copy(String configKey, String display, String value, String colorCode, CJRBottomSheetAttribute bottomSheet) {
        return new CJRExtensionInputFieldAttributes(configKey, display, value, colorCode, bottomSheet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRExtensionInputFieldAttributes)) {
            return false;
        }
        CJRExtensionInputFieldAttributes cJRExtensionInputFieldAttributes = (CJRExtensionInputFieldAttributes) other;
        return Intrinsics.areEqual(this.configKey, cJRExtensionInputFieldAttributes.configKey) && Intrinsics.areEqual(this.display, cJRExtensionInputFieldAttributes.display) && Intrinsics.areEqual(this.value, cJRExtensionInputFieldAttributes.value) && Intrinsics.areEqual(this.colorCode, cJRExtensionInputFieldAttributes.colorCode) && Intrinsics.areEqual(this.bottomSheet, cJRExtensionInputFieldAttributes.bottomSheet);
    }

    public final CJRBottomSheetAttribute getBottomSheet() {
        return this.bottomSheet;
    }

    public final String getColorCode() {
        return this.colorCode;
    }

    public final String getConfigKey() {
        return this.configKey;
    }

    public final String getDisplay() {
        return this.display;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.configKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.display;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.colorCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CJRBottomSheetAttribute cJRBottomSheetAttribute = this.bottomSheet;
        return iHashCode4 + (cJRBottomSheetAttribute != null ? cJRBottomSheetAttribute.hashCode() : 0);
    }

    public final void setBottomSheet(CJRBottomSheetAttribute cJRBottomSheetAttribute) {
        this.bottomSheet = cJRBottomSheetAttribute;
    }

    public final void setColorCode(String str) {
        this.colorCode = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "CJRExtensionInputFieldAttributes(configKey=" + this.configKey + ", display=" + this.display + ", value=" + this.value + ", colorCode=" + this.colorCode + ", bottomSheet=" + this.bottomSheet + ")";
    }

    public CJRExtensionInputFieldAttributes(String str, String str2, String str3, String str4, CJRBottomSheetAttribute cJRBottomSheetAttribute) {
        this.configKey = str;
        this.display = str2;
        this.value = str3;
        this.colorCode = str4;
        this.bottomSheet = cJRBottomSheetAttribute;
    }

    public /* synthetic */ CJRExtensionInputFieldAttributes(String str, String str2, String str3, String str4, CJRBottomSheetAttribute cJRBottomSheetAttribute, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : cJRBottomSheetAttribute);
    }
}
