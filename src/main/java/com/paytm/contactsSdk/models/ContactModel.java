package com.paytm.contactsSdk.models;

import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B{\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010/J\u0016\u00109\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J®\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0003HÖ\u0001J\b\u0010H\u001a\u00020\u0005H\u0016R(\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010)R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001f¨\u0006I"}, d2 = {"Lcom/paytm/contactsSdk/models/ContactModel;", "", "id", "", "name", "", "starred", "hasWhatsapp", HicDZW.KEY_PHONE, "sanitisedNumber", "photoUri", "initials", "nameBgColor", "featureJson", "keyword", "custId", ContactsConstant.SCORE, "", "(ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;)V", "categoriesId", "", "(ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;[Ljava/lang/String;)V", "getCategoriesId", "()[Ljava/lang/String;", "setCategoriesId", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "getCustId", "()Ljava/lang/String;", "getFeatureJson", "getHasWhatsapp", "()I", "getId", "getInitials", "getKeyword", "()Ljava/lang/Integer;", "setKeyword", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getName", "setName", "(Ljava/lang/String;)V", "getNameBgColor", "getPhone", "getPhotoUri", "getSanitisedNumber", "getScore", "()Ljava/lang/Double;", "setScore", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getStarred", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;[Ljava/lang/String;)Lcom/paytm/contactsSdk/models/ContactModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactModel {
    private String[] categoriesId;
    private final String custId;
    private final String featureJson;
    private final int hasWhatsapp;
    private final int id;
    private final String initials;
    private Integer keyword;
    private String name;
    private final String nameBgColor;
    private final String phone;
    private final String photoUri;
    private final String sanitisedNumber;
    private Double score;
    private final int starred;

    public ContactModel(int i10, String name, int i11, int i12, String phone, String str, String str2, String initials, String nameBgColor, String str3, Integer num, String str4, Double d10, String[] strArr) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(nameBgColor, "nameBgColor");
        this.id = i10;
        this.name = name;
        this.starred = i11;
        this.hasWhatsapp = i12;
        this.phone = phone;
        this.sanitisedNumber = str;
        this.photoUri = str2;
        this.initials = initials;
        this.nameBgColor = nameBgColor;
        this.featureJson = str3;
        this.keyword = num;
        this.custId = str4;
        this.score = d10;
        this.categoriesId = strArr;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFeatureJson() {
        return this.featureJson;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getKeyword() {
        return this.keyword;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCustId() {
        return this.custId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String[] getCategoriesId() {
        return this.categoriesId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStarred() {
        return this.starred;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHasWhatsapp() {
        return this.hasWhatsapp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSanitisedNumber() {
        return this.sanitisedNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPhotoUri() {
        return this.photoUri;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getInitials() {
        return this.initials;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNameBgColor() {
        return this.nameBgColor;
    }

    public final ContactModel copy(int id2, String name, int starred, int hasWhatsapp, String phone, String sanitisedNumber, String photoUri, String initials, String nameBgColor, String featureJson, Integer keyword, String custId, Double score, String[] categoriesId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(nameBgColor, "nameBgColor");
        return new ContactModel(id2, name, starred, hasWhatsapp, phone, sanitisedNumber, photoUri, initials, nameBgColor, featureJson, keyword, custId, score, categoriesId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactModel)) {
            return false;
        }
        ContactModel contactModel = (ContactModel) other;
        return this.id == contactModel.id && Intrinsics.areEqual(this.name, contactModel.name) && this.starred == contactModel.starred && this.hasWhatsapp == contactModel.hasWhatsapp && Intrinsics.areEqual(this.phone, contactModel.phone) && Intrinsics.areEqual(this.sanitisedNumber, contactModel.sanitisedNumber) && Intrinsics.areEqual(this.photoUri, contactModel.photoUri) && Intrinsics.areEqual(this.initials, contactModel.initials) && Intrinsics.areEqual(this.nameBgColor, contactModel.nameBgColor) && Intrinsics.areEqual(this.featureJson, contactModel.featureJson) && Intrinsics.areEqual(this.keyword, contactModel.keyword) && Intrinsics.areEqual(this.custId, contactModel.custId) && Intrinsics.areEqual((Object) this.score, (Object) contactModel.score) && Intrinsics.areEqual(this.categoriesId, contactModel.categoriesId);
    }

    public final String[] getCategoriesId() {
        return this.categoriesId;
    }

    public final String getCustId() {
        return this.custId;
    }

    public final String getFeatureJson() {
        return this.featureJson;
    }

    public final int getHasWhatsapp() {
        return this.hasWhatsapp;
    }

    public final int getId() {
        return this.id;
    }

    public final String getInitials() {
        return this.initials;
    }

    public final Integer getKeyword() {
        return this.keyword;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameBgColor() {
        return this.nameBgColor;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPhotoUri() {
        return this.photoUri;
    }

    public final String getSanitisedNumber() {
        return this.sanitisedNumber;
    }

    public final Double getScore() {
        return this.score;
    }

    public final int getStarred() {
        return this.starred;
    }

    public int hashCode() {
        int iHashCode = (this.phone.hashCode() + ((Integer.hashCode(this.hasWhatsapp) + ((Integer.hashCode(this.starred) + ((this.name.hashCode() + (Integer.hashCode(this.id) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.sanitisedNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.photoUri;
        int iHashCode3 = (this.nameBgColor.hashCode() + ((this.initials.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        String str3 = this.featureJson;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.keyword;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.custId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d10 = this.score;
        int iHashCode7 = (iHashCode6 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String[] strArr = this.categoriesId;
        return iHashCode7 + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public final void setCategoriesId(String[] strArr) {
        this.categoriesId = strArr;
    }

    public final void setKeyword(Integer num) {
        this.keyword = num;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setScore(Double d10) {
        this.score = d10;
    }

    public String toString() {
        return "ContactModel(id=" + this.id + ", phone=" + this.phone + ", sanitisedNumber=" + this.sanitisedNumber + ", name='" + this.name + "', starred=" + this.starred + ", hasWhatsapp=" + this.hasWhatsapp + ", photoUri=" + this.photoUri + ", keyword=" + this.keyword + ", custId=" + this.custId + ", score=" + this.score + ")";
    }

    public /* synthetic */ ContactModel(int i10, String str, int i11, int i12, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, Double d10, String[] strArr, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, i11, i12, str2, str3, str4, str5, str6, str7, num, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str8, (i13 & 4096) != 0 ? null : d10, (i13 & 8192) != 0 ? null : strArr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContactModel(int i10, String name, int i11, int i12, String phone, String str, String str2, String initials, String nameBgColor, String str3, Integer num, String str4, Double d10) {
        this(i10, name, i11, i12, phone, str, str2, initials, nameBgColor, str3, num, ContactModelKt.getCustId(str3), Double.valueOf(ContactModelKt.getScore(str3)), ContactModelKt.getCategoriesId(str3));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(nameBgColor, "nameBgColor");
    }
}
