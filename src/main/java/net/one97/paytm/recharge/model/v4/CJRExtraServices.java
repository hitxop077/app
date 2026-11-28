package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012,\b\u0002\u0010\n\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bj\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001`\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010(\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bj\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001`\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0085\u0001\u0010*\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062,\b\u0002\u0010\n\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bj\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001`\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0006HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017RB\u0010\n\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bj\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001`\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00061"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRExtraServices;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "moreServices", "", "Lnet/one97/paytm/recharge/model/v4/CJRMoreServicesModelUtilityV1;", "catSubHeader", "", "formHeading", "addNewCtaText", "addNewCtaHyperText", "landingV1GroupType", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "payAndSubscribe", "Lnet/one97/paytm/recharge/model/v4/CJRPayAndSubscribe;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lnet/one97/paytm/recharge/model/v4/CJRPayAndSubscribe;)V", "getMoreServices", "()Ljava/util/List;", "setMoreServices", "(Ljava/util/List;)V", "getCatSubHeader", "()Ljava/lang/String;", "getFormHeading", "getAddNewCtaText", "getAddNewCtaHyperText", "getLandingV1GroupType", "()Ljava/util/HashMap;", "setLandingV1GroupType", "(Ljava/util/HashMap;)V", "getPayAndSubscribe", "()Lnet/one97/paytm/recharge/model/v4/CJRPayAndSubscribe;", "setPayAndSubscribe", "(Lnet/one97/paytm/recharge/model/v4/CJRPayAndSubscribe;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRExtraServices implements IJRDataModel {

    @SerializedName("add_new_cta_hyper_text")
    private final String addNewCtaHyperText;

    @SerializedName("add_new_cta_text")
    private final String addNewCtaText;

    @SerializedName("catSubHeader")
    private final String catSubHeader;

    @SerializedName("formHeading")
    private final String formHeading;

    @SerializedName("landing_v1_type")
    private HashMap<String, Object> landingV1GroupType;

    @SerializedName("moreServices")
    private List<CJRMoreServicesModelUtilityV1> moreServices;

    @SerializedName("pay_and_subscribe")
    private CJRPayAndSubscribe payAndSubscribe;

    public CJRExtraServices() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRExtraServices copy$default(CJRExtraServices cJRExtraServices, List list, String str, String str2, String str3, String str4, HashMap map, CJRPayAndSubscribe cJRPayAndSubscribe, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cJRExtraServices.moreServices;
        }
        if ((i10 & 2) != 0) {
            str = cJRExtraServices.catSubHeader;
        }
        if ((i10 & 4) != 0) {
            str2 = cJRExtraServices.formHeading;
        }
        if ((i10 & 8) != 0) {
            str3 = cJRExtraServices.addNewCtaText;
        }
        if ((i10 & 16) != 0) {
            str4 = cJRExtraServices.addNewCtaHyperText;
        }
        if ((i10 & 32) != 0) {
            map = cJRExtraServices.landingV1GroupType;
        }
        if ((i10 & 64) != 0) {
            cJRPayAndSubscribe = cJRExtraServices.payAndSubscribe;
        }
        HashMap map2 = map;
        CJRPayAndSubscribe cJRPayAndSubscribe2 = cJRPayAndSubscribe;
        String str5 = str4;
        String str6 = str2;
        return cJRExtraServices.copy(list, str, str6, str3, str5, map2, cJRPayAndSubscribe2);
    }

    public final List<CJRMoreServicesModelUtilityV1> component1() {
        return this.moreServices;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCatSubHeader() {
        return this.catSubHeader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormHeading() {
        return this.formHeading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddNewCtaText() {
        return this.addNewCtaText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAddNewCtaHyperText() {
        return this.addNewCtaHyperText;
    }

    public final HashMap<String, Object> component6() {
        return this.landingV1GroupType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CJRPayAndSubscribe getPayAndSubscribe() {
        return this.payAndSubscribe;
    }

    public final CJRExtraServices copy(List<CJRMoreServicesModelUtilityV1> moreServices, String catSubHeader, String formHeading, String addNewCtaText, String addNewCtaHyperText, HashMap<String, Object> landingV1GroupType, CJRPayAndSubscribe payAndSubscribe) {
        return new CJRExtraServices(moreServices, catSubHeader, formHeading, addNewCtaText, addNewCtaHyperText, landingV1GroupType, payAndSubscribe);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRExtraServices)) {
            return false;
        }
        CJRExtraServices cJRExtraServices = (CJRExtraServices) other;
        return Intrinsics.areEqual(this.moreServices, cJRExtraServices.moreServices) && Intrinsics.areEqual(this.catSubHeader, cJRExtraServices.catSubHeader) && Intrinsics.areEqual(this.formHeading, cJRExtraServices.formHeading) && Intrinsics.areEqual(this.addNewCtaText, cJRExtraServices.addNewCtaText) && Intrinsics.areEqual(this.addNewCtaHyperText, cJRExtraServices.addNewCtaHyperText) && Intrinsics.areEqual(this.landingV1GroupType, cJRExtraServices.landingV1GroupType) && Intrinsics.areEqual(this.payAndSubscribe, cJRExtraServices.payAndSubscribe);
    }

    public final String getAddNewCtaHyperText() {
        return this.addNewCtaHyperText;
    }

    public final String getAddNewCtaText() {
        return this.addNewCtaText;
    }

    public final String getCatSubHeader() {
        return this.catSubHeader;
    }

    public final String getFormHeading() {
        return this.formHeading;
    }

    public final HashMap<String, Object> getLandingV1GroupType() {
        return this.landingV1GroupType;
    }

    public final List<CJRMoreServicesModelUtilityV1> getMoreServices() {
        return this.moreServices;
    }

    public final CJRPayAndSubscribe getPayAndSubscribe() {
        return this.payAndSubscribe;
    }

    public int hashCode() {
        List<CJRMoreServicesModelUtilityV1> list = this.moreServices;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.catSubHeader;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.formHeading;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addNewCtaText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addNewCtaHyperText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HashMap<String, Object> map = this.landingV1GroupType;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        CJRPayAndSubscribe cJRPayAndSubscribe = this.payAndSubscribe;
        return iHashCode6 + (cJRPayAndSubscribe != null ? cJRPayAndSubscribe.hashCode() : 0);
    }

    public final void setLandingV1GroupType(HashMap<String, Object> map) {
        this.landingV1GroupType = map;
    }

    public final void setMoreServices(List<CJRMoreServicesModelUtilityV1> list) {
        this.moreServices = list;
    }

    public final void setPayAndSubscribe(CJRPayAndSubscribe cJRPayAndSubscribe) {
        this.payAndSubscribe = cJRPayAndSubscribe;
    }

    public String toString() {
        return "CJRExtraServices(moreServices=" + this.moreServices + ", catSubHeader=" + this.catSubHeader + ", formHeading=" + this.formHeading + ", addNewCtaText=" + this.addNewCtaText + ", addNewCtaHyperText=" + this.addNewCtaHyperText + ", landingV1GroupType=" + this.landingV1GroupType + ", payAndSubscribe=" + this.payAndSubscribe + ")";
    }

    public CJRExtraServices(List<CJRMoreServicesModelUtilityV1> list, String str, String str2, String str3, String str4, HashMap<String, Object> map, CJRPayAndSubscribe cJRPayAndSubscribe) {
        this.moreServices = list;
        this.catSubHeader = str;
        this.formHeading = str2;
        this.addNewCtaText = str3;
        this.addNewCtaHyperText = str4;
        this.landingV1GroupType = map;
        this.payAndSubscribe = cJRPayAndSubscribe;
    }

    public /* synthetic */ CJRExtraServices(List list, String str, String str2, String str3, String str4, HashMap map, CJRPayAndSubscribe cJRPayAndSubscribe, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : map, (i10 & 64) != 0 ? null : cJRPayAndSubscribe);
    }
}
