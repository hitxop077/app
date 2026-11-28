package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000f¨\u0006+"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRPromoGratification;", "Lcom/paytm/network/model/IJRPaytmDataModel;", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "", "title", "text", "saving", "", "redemptionType", "subRedemptionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getText", "setText", "getSaving", "()Ljava/lang/Integer;", "setSaving", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getRedemptionType", "setRedemptionType", "getSubRedemptionType", "setSubRedemptionType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/recharge/model/CJRPromoGratification;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRPromoGratification extends IJRPaytmDataModel {

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private String icon;

    @SerializedName("redemptionType")
    private String redemptionType;

    @SerializedName("saving")
    private Integer saving;

    @SerializedName("subRedemptionType")
    private String subRedemptionType;

    @SerializedName("text")
    private String text;

    @SerializedName("title")
    private String title;

    public CJRPromoGratification() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CJRPromoGratification copy$default(CJRPromoGratification cJRPromoGratification, String str, String str2, String str3, Integer num, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRPromoGratification.icon;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRPromoGratification.title;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRPromoGratification.text;
        }
        if ((i10 & 8) != 0) {
            num = cJRPromoGratification.saving;
        }
        if ((i10 & 16) != 0) {
            str4 = cJRPromoGratification.redemptionType;
        }
        if ((i10 & 32) != 0) {
            str5 = cJRPromoGratification.subRedemptionType;
        }
        String str6 = str4;
        String str7 = str5;
        return cJRPromoGratification.copy(str, str2, str3, num, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSaving() {
        return this.saving;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRedemptionType() {
        return this.redemptionType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubRedemptionType() {
        return this.subRedemptionType;
    }

    public final CJRPromoGratification copy(String icon, String title, String text, Integer saving, String redemptionType, String subRedemptionType) {
        return new CJRPromoGratification(icon, title, text, saving, redemptionType, subRedemptionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRPromoGratification)) {
            return false;
        }
        CJRPromoGratification cJRPromoGratification = (CJRPromoGratification) other;
        return Intrinsics.areEqual(this.icon, cJRPromoGratification.icon) && Intrinsics.areEqual(this.title, cJRPromoGratification.title) && Intrinsics.areEqual(this.text, cJRPromoGratification.text) && Intrinsics.areEqual(this.saving, cJRPromoGratification.saving) && Intrinsics.areEqual(this.redemptionType, cJRPromoGratification.redemptionType) && Intrinsics.areEqual(this.subRedemptionType, cJRPromoGratification.subRedemptionType);
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getRedemptionType() {
        return this.redemptionType;
    }

    public final Integer getSaving() {
        return this.saving;
    }

    public final String getSubRedemptionType() {
        return this.subRedemptionType;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.saving;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.redemptionType;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subRedemptionType;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setRedemptionType(String str) {
        this.redemptionType = str;
    }

    public final void setSaving(Integer num) {
        this.saving = num;
    }

    public final void setSubRedemptionType(String str) {
        this.subRedemptionType = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "CJRPromoGratification(icon=" + this.icon + ", title=" + this.title + ", text=" + this.text + ", saving=" + this.saving + ", redemptionType=" + this.redemptionType + ", subRedemptionType=" + this.subRedemptionType + ")";
    }

    public /* synthetic */ CJRPromoGratification(String str, String str2, String str3, Integer num, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5);
    }

    public CJRPromoGratification(String str, String str2, String str3, Integer num, String str4, String str5) {
        this.icon = str;
        this.title = str2;
        this.text = str3;
        this.saving = num;
        this.redemptionType = str4;
        this.subRedemptionType = str5;
    }
}
