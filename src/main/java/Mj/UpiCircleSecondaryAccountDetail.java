package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0014J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\u0094\u0001\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010/R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010,\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u0010/R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010,\u001a\u0004\b2\u0010\u0014\"\u0004\b3\u0010/R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010,\u001a\u0004\b4\u0010\u0014\"\u0004\b5\u0010/R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010,\u001a\u0004\b6\u0010\u0014\"\u0004\b7\u0010/R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010,\u001a\u0004\b8\u0010\u0014\"\u0004\b9\u0010/R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010,\u001a\u0004\b:\u0010\u0014\"\u0004\b;\u0010/R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010,\u001a\u0004\b<\u0010\u0014\"\u0004\b=\u0010/R$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010,\u001a\u0004\b>\u0010\u0014\"\u0004\b?\u0010/R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010,\u001a\u0004\b@\u0010\u0014\"\u0004\bA\u0010/¨\u0006B"}, d2 = {"LMj/XbU7b;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "circleId", "", "primaryVpa", "primaryPsp", "primaryName", "primaryIfsc", "secondaryVpa", "secondaryPsp", "delegationType", "umn", "coolOffExpiryTime", "purposeCode", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LMj/XbU7b;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getCircleId", "setCircleId", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "getPrimaryVpa", "setPrimaryVpa", "(Ljava/lang/String;)V", "getPrimaryPsp", "setPrimaryPsp", "getPrimaryName", "setPrimaryName", "getPrimaryIfsc", "setPrimaryIfsc", "getSecondaryVpa", "setSecondaryVpa", "getSecondaryPsp", "setSecondaryPsp", "getDelegationType", "setDelegationType", "getUmn", "setUmn", "getCoolOffExpiryTime", "setCoolOffExpiryTime", "getPurposeCode", "setPurposeCode", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiCircleSecondaryAccountDetail extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("circleId")
    private Integer circleId;

    @SerializedName("coolOffExpiryTime")
    private String coolOffExpiryTime;

    @SerializedName("delegationType")
    private String delegationType;

    @SerializedName("primaryIfsc")
    private String primaryIfsc;

    @SerializedName("primaryName")
    private String primaryName;

    @SerializedName("primaryPsp")
    private String primaryPsp;

    @SerializedName("primaryVpa")
    private String primaryVpa;

    @SerializedName("purposeCode")
    private String purposeCode;

    @SerializedName("secondaryPsp")
    private String secondaryPsp;

    @SerializedName("secondaryVpa")
    private String secondaryVpa;

    @SerializedName("umn")
    private String umn;

    public UpiCircleSecondaryAccountDetail() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ UpiCircleSecondaryAccountDetail copy$default(UpiCircleSecondaryAccountDetail upiCircleSecondaryAccountDetail, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = upiCircleSecondaryAccountDetail.circleId;
        }
        if ((i10 & 2) != 0) {
            str = upiCircleSecondaryAccountDetail.primaryVpa;
        }
        if ((i10 & 4) != 0) {
            str2 = upiCircleSecondaryAccountDetail.primaryPsp;
        }
        if ((i10 & 8) != 0) {
            str3 = upiCircleSecondaryAccountDetail.primaryName;
        }
        if ((i10 & 16) != 0) {
            str4 = upiCircleSecondaryAccountDetail.primaryIfsc;
        }
        if ((i10 & 32) != 0) {
            str5 = upiCircleSecondaryAccountDetail.secondaryVpa;
        }
        if ((i10 & 64) != 0) {
            str6 = upiCircleSecondaryAccountDetail.secondaryPsp;
        }
        if ((i10 & 128) != 0) {
            str7 = upiCircleSecondaryAccountDetail.delegationType;
        }
        if ((i10 & 256) != 0) {
            str8 = upiCircleSecondaryAccountDetail.umn;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = upiCircleSecondaryAccountDetail.coolOffExpiryTime;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str10 = upiCircleSecondaryAccountDetail.purposeCode;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        String str17 = str4;
        String str18 = str2;
        return upiCircleSecondaryAccountDetail.copy(num, str, str18, str3, str17, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getCircleId() {
        return this.circleId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCoolOffExpiryTime() {
        return this.coolOffExpiryTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPurposeCode() {
        return this.purposeCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryVpa() {
        return this.primaryVpa;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryPsp() {
        return this.primaryPsp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryName() {
        return this.primaryName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrimaryIfsc() {
        return this.primaryIfsc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSecondaryVpa() {
        return this.secondaryVpa;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSecondaryPsp() {
        return this.secondaryPsp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDelegationType() {
        return this.delegationType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    public final UpiCircleSecondaryAccountDetail copy(Integer circleId, String primaryVpa, String primaryPsp, String primaryName, String primaryIfsc, String secondaryVpa, String secondaryPsp, String delegationType, String umn, String coolOffExpiryTime, String purposeCode) {
        return new UpiCircleSecondaryAccountDetail(circleId, primaryVpa, primaryPsp, primaryName, primaryIfsc, secondaryVpa, secondaryPsp, delegationType, umn, coolOffExpiryTime, purposeCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiCircleSecondaryAccountDetail)) {
            return false;
        }
        UpiCircleSecondaryAccountDetail upiCircleSecondaryAccountDetail = (UpiCircleSecondaryAccountDetail) other;
        return Intrinsics.areEqual(this.circleId, upiCircleSecondaryAccountDetail.circleId) && Intrinsics.areEqual(this.primaryVpa, upiCircleSecondaryAccountDetail.primaryVpa) && Intrinsics.areEqual(this.primaryPsp, upiCircleSecondaryAccountDetail.primaryPsp) && Intrinsics.areEqual(this.primaryName, upiCircleSecondaryAccountDetail.primaryName) && Intrinsics.areEqual(this.primaryIfsc, upiCircleSecondaryAccountDetail.primaryIfsc) && Intrinsics.areEqual(this.secondaryVpa, upiCircleSecondaryAccountDetail.secondaryVpa) && Intrinsics.areEqual(this.secondaryPsp, upiCircleSecondaryAccountDetail.secondaryPsp) && Intrinsics.areEqual(this.delegationType, upiCircleSecondaryAccountDetail.delegationType) && Intrinsics.areEqual(this.umn, upiCircleSecondaryAccountDetail.umn) && Intrinsics.areEqual(this.coolOffExpiryTime, upiCircleSecondaryAccountDetail.coolOffExpiryTime) && Intrinsics.areEqual(this.purposeCode, upiCircleSecondaryAccountDetail.purposeCode);
    }

    public final Integer getCircleId() {
        return this.circleId;
    }

    public final String getCoolOffExpiryTime() {
        return this.coolOffExpiryTime;
    }

    public final String getDelegationType() {
        return this.delegationType;
    }

    public final String getPrimaryIfsc() {
        return this.primaryIfsc;
    }

    public final String getPrimaryName() {
        return this.primaryName;
    }

    public final String getPrimaryPsp() {
        return this.primaryPsp;
    }

    public final String getPrimaryVpa() {
        return this.primaryVpa;
    }

    public final String getPurposeCode() {
        return this.purposeCode;
    }

    public final String getSecondaryPsp() {
        return this.secondaryPsp;
    }

    public final String getSecondaryVpa() {
        return this.secondaryVpa;
    }

    public final String getUmn() {
        return this.umn;
    }

    public int hashCode() {
        Integer num = this.circleId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.primaryVpa;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.primaryPsp;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primaryIfsc;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryVpa;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.secondaryPsp;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.delegationType;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.umn;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.coolOffExpiryTime;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.purposeCode;
        return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void setCircleId(Integer num) {
        this.circleId = num;
    }

    public final void setCoolOffExpiryTime(String str) {
        this.coolOffExpiryTime = str;
    }

    public final void setDelegationType(String str) {
        this.delegationType = str;
    }

    public final void setPrimaryIfsc(String str) {
        this.primaryIfsc = str;
    }

    public final void setPrimaryName(String str) {
        this.primaryName = str;
    }

    public final void setPrimaryPsp(String str) {
        this.primaryPsp = str;
    }

    public final void setPrimaryVpa(String str) {
        this.primaryVpa = str;
    }

    public final void setPurposeCode(String str) {
        this.purposeCode = str;
    }

    public final void setSecondaryPsp(String str) {
        this.secondaryPsp = str;
    }

    public final void setSecondaryVpa(String str) {
        this.secondaryVpa = str;
    }

    public final void setUmn(String str) {
        this.umn = str;
    }

    public String toString() {
        return "UpiCircleSecondaryAccountDetail(circleId=" + this.circleId + ", primaryVpa=" + this.primaryVpa + ", primaryPsp=" + this.primaryPsp + ", primaryName=" + this.primaryName + ", primaryIfsc=" + this.primaryIfsc + ", secondaryVpa=" + this.secondaryVpa + ", secondaryPsp=" + this.secondaryPsp + ", delegationType=" + this.delegationType + ", umn=" + this.umn + ", coolOffExpiryTime=" + this.coolOffExpiryTime + ", purposeCode=" + this.purposeCode + ")";
    }

    public /* synthetic */ UpiCircleSecondaryAccountDetail(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10);
    }

    public UpiCircleSecondaryAccountDetail(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.circleId = num;
        this.primaryVpa = str;
        this.primaryPsp = str2;
        this.primaryName = str3;
        this.primaryIfsc = str4;
        this.secondaryVpa = str5;
        this.secondaryPsp = str6;
        this.delegationType = str7;
        this.umn = str8;
        this.coolOffExpiryTime = str9;
        this.purposeCode = str10;
    }
}
