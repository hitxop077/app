package net.one97.paytm.upi.transaction.common.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B{\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010,\u001a\u00020-J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020-R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u0015¨\u00063"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "cta", "", "ctaText", "deeplinkType", "displayMessage", ViewHolderFactory.TYPE_TEXT_HEADER, "type", "topHeader", "bgColor", "msgId", "dismissBtnCtaText", "dismissBtnCta", "logoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCta", "()Ljava/lang/String;", "setCta", "(Ljava/lang/String;)V", "getCtaText", "setCtaText", "getDeeplinkType", "setDeeplinkType", "getDisplayMessage", "setDisplayMessage", "getHeading", "setHeading", "getType", "setType", "getTopHeader", "setTopHeader", "getBgColor", "setBgColor", "getMsgId", "setMsgId", "getDismissBtnCtaText", "setDismissBtnCtaText", "getDismissBtnCta", "setDismissBtnCta", "getLogoUrl", "setLogoUrl", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MTSenderDisplayInfo implements Parcelable, IJRDataModel {
    public static final Parcelable.Creator<MTSenderDisplayInfo> CREATOR = new MY3jR();
    private String bgColor;
    private String cta;
    private String ctaText;
    private String deeplinkType;
    private String dismissBtnCta;
    private String dismissBtnCtaText;
    private String displayMessage;
    private String heading;
    private String logoUrl;
    private String msgId;
    private String topHeader;
    private String type;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final MTSenderDisplayInfo[] newArray(int i10) {
            return new MTSenderDisplayInfo[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final MTSenderDisplayInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MTSenderDisplayInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public MTSenderDisplayInfo(String cta, String ctaText, String deeplinkType, String displayMessage, String heading, String type, String topHeader, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(deeplinkType, "deeplinkType");
        Intrinsics.checkNotNullParameter(displayMessage, "displayMessage");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(topHeader, "topHeader");
        this.cta = cta;
        this.ctaText = ctaText;
        this.deeplinkType = deeplinkType;
        this.displayMessage = displayMessage;
        this.heading = heading;
        this.type = type;
        this.topHeader = topHeader;
        this.bgColor = str;
        this.msgId = str2;
        this.dismissBtnCtaText = str3;
        this.dismissBtnCta = str4;
        this.logoUrl = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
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

    public final String getDeeplinkType() {
        return this.deeplinkType;
    }

    public final String getDismissBtnCta() {
        return this.dismissBtnCta;
    }

    public final String getDismissBtnCtaText() {
        return this.dismissBtnCtaText;
    }

    public final String getDisplayMessage() {
        return this.displayMessage;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public final String getTopHeader() {
        return this.topHeader;
    }

    public final String getType() {
        return this.type;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setCta(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cta = str;
    }

    public final void setCtaText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ctaText = str;
    }

    public final void setDeeplinkType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deeplinkType = str;
    }

    public final void setDismissBtnCta(String str) {
        this.dismissBtnCta = str;
    }

    public final void setDismissBtnCtaText(String str) {
        this.dismissBtnCtaText = str;
    }

    public final void setDisplayMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayMessage = str;
    }

    public final void setHeading(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.heading = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setMsgId(String str) {
        this.msgId = str;
    }

    public final void setTopHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.topHeader = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cta);
        dest.writeString(this.ctaText);
        dest.writeString(this.deeplinkType);
        dest.writeString(this.displayMessage);
        dest.writeString(this.heading);
        dest.writeString(this.type);
        dest.writeString(this.topHeader);
        dest.writeString(this.bgColor);
        dest.writeString(this.msgId);
        dest.writeString(this.dismissBtnCtaText);
        dest.writeString(this.dismissBtnCta);
        dest.writeString(this.logoUrl);
    }

    public /* synthetic */ MTSenderDisplayInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12);
    }
}
