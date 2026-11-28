package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.Lx1jI, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u007f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011J\u0088\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010)R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010)R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010&\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010)R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010&\u001a\u0004\b0\u0010\u0011\"\u0004\b1\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b2\u0010\u0011\"\u0004\b3\u0010)R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010&\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u0010)R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b6\u0010\u0011\"\u0004\b7\u0010)R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010&\u001a\u0004\b8\u0010\u0011\"\u0004\b9\u0010)R$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b:\u0010\u0011\"\u0004\b;\u0010)¨\u0006<"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", ViewHolderFactory.TYPE_TEXT_HEADER, "message", "type", "cta", "ctaText", "bgColor", "msgId", "dismissBtnCtaText", "dismissBtnCta", "logoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "setHeading", "(Ljava/lang/String;)V", "getMessage", "setMessage", "getType", "setType", "getCta", "setCta", "getCtaText", "setCtaText", "getBgColor", "setBgColor", "getMsgId", "setMsgId", "getDismissBtnCtaText", "setDismissBtnCtaText", "getDismissBtnCta", "setDismissBtnCta", "getLogoUrl", "setLogoUrl", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentInfoDTO extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("bgColourCode")
    private String bgColor;

    @SerializedName(alternate = {"btnCta"}, value = "cta")
    private String cta;

    @SerializedName(alternate = {"btnCtaText"}, value = "ctaText")
    private String ctaText;

    @SerializedName("dismissBtnCta")
    private String dismissBtnCta;

    @SerializedName("dismissBtnCtaText")
    private String dismissBtnCtaText;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("message")
    private String message;

    @SerializedName("msgId")
    private String msgId;

    @SerializedName("type")
    private String type;

    public InstrumentInfoDTO() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ InstrumentInfoDTO copy$default(InstrumentInfoDTO instrumentInfoDTO, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = instrumentInfoDTO.heading;
        }
        if ((i10 & 2) != 0) {
            str2 = instrumentInfoDTO.message;
        }
        if ((i10 & 4) != 0) {
            str3 = instrumentInfoDTO.type;
        }
        if ((i10 & 8) != 0) {
            str4 = instrumentInfoDTO.cta;
        }
        if ((i10 & 16) != 0) {
            str5 = instrumentInfoDTO.ctaText;
        }
        if ((i10 & 32) != 0) {
            str6 = instrumentInfoDTO.bgColor;
        }
        if ((i10 & 64) != 0) {
            str7 = instrumentInfoDTO.msgId;
        }
        if ((i10 & 128) != 0) {
            str8 = instrumentInfoDTO.dismissBtnCtaText;
        }
        if ((i10 & 256) != 0) {
            str9 = instrumentInfoDTO.dismissBtnCta;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = instrumentInfoDTO.logoUrl;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return instrumentInfoDTO.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMsgId() {
        return this.msgId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDismissBtnCtaText() {
        return this.dismissBtnCtaText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDismissBtnCta() {
        return this.dismissBtnCta;
    }

    public final InstrumentInfoDTO copy(String heading, String message, String type, String cta, String ctaText, String bgColor, String msgId, String dismissBtnCtaText, String dismissBtnCta, String logoUrl) {
        return new InstrumentInfoDTO(heading, message, type, cta, ctaText, bgColor, msgId, dismissBtnCtaText, dismissBtnCta, logoUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentInfoDTO)) {
            return false;
        }
        InstrumentInfoDTO instrumentInfoDTO = (InstrumentInfoDTO) other;
        return Intrinsics.areEqual(this.heading, instrumentInfoDTO.heading) && Intrinsics.areEqual(this.message, instrumentInfoDTO.message) && Intrinsics.areEqual(this.type, instrumentInfoDTO.type) && Intrinsics.areEqual(this.cta, instrumentInfoDTO.cta) && Intrinsics.areEqual(this.ctaText, instrumentInfoDTO.ctaText) && Intrinsics.areEqual(this.bgColor, instrumentInfoDTO.bgColor) && Intrinsics.areEqual(this.msgId, instrumentInfoDTO.msgId) && Intrinsics.areEqual(this.dismissBtnCtaText, instrumentInfoDTO.dismissBtnCtaText) && Intrinsics.areEqual(this.dismissBtnCta, instrumentInfoDTO.dismissBtnCta) && Intrinsics.areEqual(this.logoUrl, instrumentInfoDTO.logoUrl);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getCta() {
        return this.cta;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getDismissBtnCta() {
        return this.dismissBtnCta;
    }

    public final String getDismissBtnCtaText() {
        return this.dismissBtnCtaText;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cta;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ctaText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bgColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.msgId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.dismissBtnCtaText;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.dismissBtnCta;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.logoUrl;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setCta(String str) {
        this.cta = str;
    }

    public final void setCtaText(String str) {
        this.ctaText = str;
    }

    public final void setDismissBtnCta(String str) {
        this.dismissBtnCta = str;
    }

    public final void setDismissBtnCtaText(String str) {
        this.dismissBtnCtaText = str;
    }

    public final void setHeading(String str) {
        this.heading = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setMsgId(String str) {
        this.msgId = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "InstrumentInfoDTO(heading=" + this.heading + ", message=" + this.message + ", type=" + this.type + ", cta=" + this.cta + ", ctaText=" + this.ctaText + ", bgColor=" + this.bgColor + ", msgId=" + this.msgId + ", dismissBtnCtaText=" + this.dismissBtnCtaText + ", dismissBtnCta=" + this.dismissBtnCta + ", logoUrl=" + this.logoUrl + ")";
    }

    public /* synthetic */ InstrumentInfoDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10);
    }

    public InstrumentInfoDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.heading = str;
        this.message = str2;
        this.type = str3;
        this.cta = str4;
        this.ctaText = str5;
        this.bgColor = str6;
        this.msgId = str7;
        this.dismissBtnCtaText = str8;
        this.dismissBtnCta = str9;
        this.logoUrl = str10;
    }
}
