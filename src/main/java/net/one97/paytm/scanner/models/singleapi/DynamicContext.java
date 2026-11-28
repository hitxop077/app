package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/DynamicContext;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "redemption_type", "", "percentage_value", "", "max_bonus", "dynamic_display_text", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getRedemption_type", "()Ljava/lang/String;", "getPercentage_value", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMax_bonus", "getDynamic_display_text", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lnet/one97/paytm/scanner/models/singleapi/DynamicContext;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DynamicContext implements IJRDataModel {

    @SerializedName("dynamic_display_text")
    private final String dynamic_display_text;

    @SerializedName("max_bonus")
    private final Double max_bonus;

    @SerializedName("percentage_value")
    private final Double percentage_value;

    @SerializedName("redemption_type")
    private final String redemption_type;

    public DynamicContext(String str, Double d10, Double d11, String str2) {
        this.redemption_type = str;
        this.percentage_value = d10;
        this.max_bonus = d11;
        this.dynamic_display_text = str2;
    }

    public static /* synthetic */ DynamicContext copy$default(DynamicContext dynamicContext, String str, Double d10, Double d11, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dynamicContext.redemption_type;
        }
        if ((i10 & 2) != 0) {
            d10 = dynamicContext.percentage_value;
        }
        if ((i10 & 4) != 0) {
            d11 = dynamicContext.max_bonus;
        }
        if ((i10 & 8) != 0) {
            str2 = dynamicContext.dynamic_display_text;
        }
        return dynamicContext.copy(str, d10, d11, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRedemption_type() {
        return this.redemption_type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getPercentage_value() {
        return this.percentage_value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getMax_bonus() {
        return this.max_bonus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDynamic_display_text() {
        return this.dynamic_display_text;
    }

    public final DynamicContext copy(String redemption_type, Double percentage_value, Double max_bonus, String dynamic_display_text) {
        return new DynamicContext(redemption_type, percentage_value, max_bonus, dynamic_display_text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicContext)) {
            return false;
        }
        DynamicContext dynamicContext = (DynamicContext) other;
        return Intrinsics.areEqual(this.redemption_type, dynamicContext.redemption_type) && Intrinsics.areEqual((Object) this.percentage_value, (Object) dynamicContext.percentage_value) && Intrinsics.areEqual((Object) this.max_bonus, (Object) dynamicContext.max_bonus) && Intrinsics.areEqual(this.dynamic_display_text, dynamicContext.dynamic_display_text);
    }

    public final String getDynamic_display_text() {
        return this.dynamic_display_text;
    }

    public final Double getMax_bonus() {
        return this.max_bonus;
    }

    public final Double getPercentage_value() {
        return this.percentage_value;
    }

    public final String getRedemption_type() {
        return this.redemption_type;
    }

    public int hashCode() {
        String str = this.redemption_type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.percentage_value;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.max_bonus;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str2 = this.dynamic_display_text;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DynamicContext(redemption_type=" + this.redemption_type + ", percentage_value=" + this.percentage_value + ", max_bonus=" + this.max_bonus + ", dynamic_display_text=" + this.dynamic_display_text + ")";
    }

    public /* synthetic */ DynamicContext(String str, Double d10, Double d11, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : d10, (i10 & 4) != 0 ? null : d11, str2);
    }
}
