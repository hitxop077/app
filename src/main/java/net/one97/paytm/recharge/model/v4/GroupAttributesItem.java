package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010\b\u001a\u00020\u0014J\u0013\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0014HÂ\u0003¢\u0006\u0002\u0010:J²\u0001\u0010;\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010\u0004HÖ\u0003J\t\u0010?\u001a\u00020\u0007HÖ\u0001J\t\u0010@\u001a\u00020\nHÖ\u0001R \u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010)R\u0011\u0010*\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006A"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "allowedValues", "", "", "minValue", "attrId", "", "showField", "displayName", "", "maxValue", "defaultValue", "name", SFMiYa.UTILITY_KEY_DESCRIPTION, "placeholder", "type", "Lnet/one97/paytm/recharge/model/v4/CJRDeviceType;", AddMoneyConstants.THIRD_PARTY_ERROR, "_showAfterInputfield", "", "<init>", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRDeviceType;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAllowedValues", "()Ljava/util/List;", "getMinValue", "()Ljava/lang/Object;", "getAttrId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShowField", "getDisplayName", "()Ljava/lang/String;", "getMaxValue", "getDefaultValue", "getName", "getDescription", "getPlaceholder", "getType", "()Lnet/one97/paytm/recharge/model/v4/CJRDeviceType;", "getError", "Ljava/lang/Boolean;", "showAfterInputfield", "getShowAfterInputfield", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/lang/Boolean;", "copy", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRDeviceType;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GroupAttributesItem extends IJRPaytmDataModel {

    @SerializedName("show_after_inputfield")
    private final Boolean _showAfterInputfield;

    @SerializedName("allowedValues")
    private final List<Object> allowedValues;

    @SerializedName("attrId")
    private final Integer attrId;

    @SerializedName("defaultValue")
    private final Object defaultValue;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private final Object description;

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private final String error;

    @SerializedName("maxValue")
    private final Object maxValue;

    @SerializedName("minValue")
    private final Object minValue;

    @SerializedName("name")
    private final String name;

    @SerializedName("placeholder")
    private final String placeholder;

    @SerializedName("showField")
    private final Integer showField;

    @SerializedName("type")
    private final CJRDeviceType type;

    public GroupAttributesItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    private final Boolean get_showAfterInputfield() {
        return this._showAfterInputfield;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupAttributesItem copy$default(GroupAttributesItem groupAttributesItem, List list, Object obj, Integer num, Integer num2, String str, Object obj2, Object obj3, String str2, Object obj4, String str3, CJRDeviceType cJRDeviceType, String str4, Boolean bool, int i10, Object obj5) {
        if ((i10 & 1) != 0) {
            list = groupAttributesItem.allowedValues;
        }
        return groupAttributesItem.copy(list, (i10 & 2) != 0 ? groupAttributesItem.minValue : obj, (i10 & 4) != 0 ? groupAttributesItem.attrId : num, (i10 & 8) != 0 ? groupAttributesItem.showField : num2, (i10 & 16) != 0 ? groupAttributesItem.displayName : str, (i10 & 32) != 0 ? groupAttributesItem.maxValue : obj2, (i10 & 64) != 0 ? groupAttributesItem.defaultValue : obj3, (i10 & 128) != 0 ? groupAttributesItem.name : str2, (i10 & 256) != 0 ? groupAttributesItem.description : obj4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? groupAttributesItem.placeholder : str3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? groupAttributesItem.type : cJRDeviceType, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? groupAttributesItem.error : str4, (i10 & 4096) != 0 ? groupAttributesItem._showAfterInputfield : bool);
    }

    public final List<Object> component1() {
        return this.allowedValues;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CJRDeviceType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getMinValue() {
        return this.minValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getAttrId() {
        return this.attrId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getShowField() {
        return this.showField;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Object getMaxValue() {
        return this.maxValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Object getDescription() {
        return this.description;
    }

    public final GroupAttributesItem copy(List<? extends Object> allowedValues, Object minValue, Integer attrId, Integer showField, String displayName, Object maxValue, Object defaultValue, String name, Object description, String placeholder, CJRDeviceType type, String error, Boolean _showAfterInputfield) {
        return new GroupAttributesItem(allowedValues, minValue, attrId, showField, displayName, maxValue, defaultValue, name, description, placeholder, type, error, _showAfterInputfield);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupAttributesItem)) {
            return false;
        }
        GroupAttributesItem groupAttributesItem = (GroupAttributesItem) other;
        return Intrinsics.areEqual(this.allowedValues, groupAttributesItem.allowedValues) && Intrinsics.areEqual(this.minValue, groupAttributesItem.minValue) && Intrinsics.areEqual(this.attrId, groupAttributesItem.attrId) && Intrinsics.areEqual(this.showField, groupAttributesItem.showField) && Intrinsics.areEqual(this.displayName, groupAttributesItem.displayName) && Intrinsics.areEqual(this.maxValue, groupAttributesItem.maxValue) && Intrinsics.areEqual(this.defaultValue, groupAttributesItem.defaultValue) && Intrinsics.areEqual(this.name, groupAttributesItem.name) && Intrinsics.areEqual(this.description, groupAttributesItem.description) && Intrinsics.areEqual(this.placeholder, groupAttributesItem.placeholder) && Intrinsics.areEqual(this.type, groupAttributesItem.type) && Intrinsics.areEqual(this.error, groupAttributesItem.error) && Intrinsics.areEqual(this._showAfterInputfield, groupAttributesItem._showAfterInputfield);
    }

    public final List<Object> getAllowedValues() {
        return this.allowedValues;
    }

    public final Integer getAttrId() {
        return this.attrId;
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final Object getDescription() {
        return this.description;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getError() {
        return this.error;
    }

    public final Object getMaxValue() {
        return this.maxValue;
    }

    public final Object getMinValue() {
        return this.minValue;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean getShowAfterInputfield() {
        Boolean bool = this._showAfterInputfield;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Integer getShowField() {
        return this.showField;
    }

    public final CJRDeviceType getType() {
        return this.type;
    }

    public int hashCode() {
        List<Object> list = this.allowedValues;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Object obj = this.minValue;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num = this.attrId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.showField;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.displayName;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Object obj2 = this.maxValue;
        int iHashCode6 = (iHashCode5 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.defaultValue;
        int iHashCode7 = (iHashCode6 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj4 = this.description;
        int iHashCode9 = (iHashCode8 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        String str3 = this.placeholder;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CJRDeviceType cJRDeviceType = this.type;
        int iHashCode11 = (iHashCode10 + (cJRDeviceType == null ? 0 : cJRDeviceType.hashCode())) * 31;
        String str4 = this.error;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this._showAfterInputfield;
        return iHashCode12 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean showField() {
        Integer num = this.showField;
        return num != null && num.intValue() == 1;
    }

    public String toString() {
        return "GroupAttributesItem(allowedValues=" + this.allowedValues + ", minValue=" + this.minValue + ", attrId=" + this.attrId + ", showField=" + this.showField + ", displayName=" + this.displayName + ", maxValue=" + this.maxValue + ", defaultValue=" + this.defaultValue + ", name=" + this.name + ", description=" + this.description + ", placeholder=" + this.placeholder + ", type=" + this.type + ", error=" + this.error + ", _showAfterInputfield=" + this._showAfterInputfield + ")";
    }

    public /* synthetic */ GroupAttributesItem(List list, Object obj, Integer num, Integer num2, String str, Object obj2, Object obj3, String str2, Object obj4, String str3, CJRDeviceType cJRDeviceType, String str4, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : num2, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? null : obj2, (i10 & 64) != 0 ? null : obj3, (i10 & 128) != 0 ? null : str2, (i10 & 256) != 0 ? null : obj4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : cJRDeviceType, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4, (i10 & 4096) != 0 ? null : bool);
    }

    public GroupAttributesItem(List<? extends Object> list, Object obj, Integer num, Integer num2, String str, Object obj2, Object obj3, String str2, Object obj4, String str3, CJRDeviceType cJRDeviceType, String str4, Boolean bool) {
        this.allowedValues = list;
        this.minValue = obj;
        this.attrId = num;
        this.showField = num2;
        this.displayName = str;
        this.maxValue = obj2;
        this.defaultValue = obj3;
        this.name = str2;
        this.description = obj4;
        this.placeholder = str3;
        this.type = cJRDeviceType;
        this.error = str4;
        this._showAfterInputfield = bool;
    }
}
