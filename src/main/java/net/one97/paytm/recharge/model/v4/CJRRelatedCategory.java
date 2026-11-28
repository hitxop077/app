package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0005\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0016J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÂ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0006HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRRelatedCategory;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "label", "", "url", "isSelected", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "getUrl", "setUrl", "Ljava/lang/Integer;", "getType", "setType", "getValue", "setValue", "", "setSelected", "", "component1", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/recharge/model/v4/CJRRelatedCategory;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRRelatedCategory implements IJRDataModel {

    @SerializedName(SDKConstants.SELECTED)
    private Integer isSelected;

    @SerializedName("label")
    private String label;

    @SerializedName("type")
    private String type;

    @SerializedName("url")
    private String url;

    @SerializedName("value")
    private String value;

    public CJRRelatedCategory() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final Integer getIsSelected() {
        return this.isSelected;
    }

    public static /* synthetic */ CJRRelatedCategory copy$default(CJRRelatedCategory cJRRelatedCategory, String str, String str2, Integer num, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRRelatedCategory.label;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRRelatedCategory.url;
        }
        if ((i10 & 4) != 0) {
            num = cJRRelatedCategory.isSelected;
        }
        if ((i10 & 8) != 0) {
            str3 = cJRRelatedCategory.type;
        }
        if ((i10 & 16) != 0) {
            str4 = cJRRelatedCategory.value;
        }
        String str5 = str4;
        Integer num2 = num;
        return cJRRelatedCategory.copy(str, str2, num2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final CJRRelatedCategory copy(String label, String url, Integer isSelected, String type, String value) {
        return new CJRRelatedCategory(label, url, isSelected, type, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRRelatedCategory)) {
            return false;
        }
        CJRRelatedCategory cJRRelatedCategory = (CJRRelatedCategory) other;
        return Intrinsics.areEqual(this.label, cJRRelatedCategory.label) && Intrinsics.areEqual(this.url, cJRRelatedCategory.url) && Intrinsics.areEqual(this.isSelected, cJRRelatedCategory.isSelected) && Intrinsics.areEqual(this.type, cJRRelatedCategory.type) && Intrinsics.areEqual(this.value, cJRRelatedCategory.value);
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.isSelected;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isSelected() {
        Integer num = this.isSelected;
        return num != null && num.intValue() == 1;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setSelected(boolean isSelected) {
        if (isSelected) {
            this.isSelected = 1;
        } else {
            this.isSelected = 0;
        }
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "CJRRelatedCategory(label=" + this.label + ", url=" + this.url + ", isSelected=" + this.isSelected + ", type=" + this.type + ", value=" + this.value + ")";
    }

    public CJRRelatedCategory(String str, String str2, Integer num, String str3, String str4) {
        this.label = str;
        this.url = str2;
        this.isSelected = num;
        this.type = str3;
        this.value = str4;
    }

    public /* synthetic */ CJRRelatedCategory(String str, String str2, Integer num, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }
}
