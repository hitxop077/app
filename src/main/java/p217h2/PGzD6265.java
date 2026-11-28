package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b \u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\"\u0010\u0018R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b#\u0010\u0018¨\u0006$"}, d2 = {"Lh2/PGzD6265;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "showDesc", "", "descCopy", "descCopyLocalized", "showFilledCta", "showFilledCtaIcon", "filledCtaCopy", "filledCtaCopyLocalized", "showTextCta", "textCtaCopy", "textCtaCopyLocalized", "textCtaDeeplink", "whatsappMessage", "whatsappImageUrl", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Boolean;", "getShowDesc", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getDescCopy", "()Ljava/lang/String;", "getDescCopyLocalized", "getShowFilledCta", "getShowFilledCtaIcon", "getFilledCtaCopy", "getFilledCtaCopyLocalized", "getShowTextCta", "getTextCtaCopy", "getTextCtaCopyLocalized", "getTextCtaDeeplink", "getWhatsappMessage", "getWhatsappImageUrl", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGzD6265 implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("desc_copy")
    private final String descCopy;

    @SerializedName("desc_copy_localized")
    private final String descCopyLocalized;

    @SerializedName("filled_cta_copy")
    private final String filledCtaCopy;

    @SerializedName("filled_cta_copy_localized")
    private final String filledCtaCopyLocalized;

    @SerializedName("show_desc")
    private final Boolean showDesc;

    @SerializedName("show_filled_cta")
    private final Boolean showFilledCta;

    @SerializedName("filled_cta_icon_visible")
    private final Boolean showFilledCtaIcon;

    @SerializedName("show_text_cta")
    private final Boolean showTextCta;

    @SerializedName("text_cta_copy")
    private final String textCtaCopy;

    @SerializedName("text_cta_copy_localized")
    private final String textCtaCopyLocalized;

    @SerializedName("text_cta_deeplink")
    private final String textCtaDeeplink;

    @SerializedName("whatsapp_image_url")
    private final String whatsappImageUrl;

    @SerializedName("whatsapp_message")
    private final String whatsappMessage;

    public PGzD6265(Boolean bool, String str, String str2, Boolean bool2, Boolean bool3, String str3, String str4, Boolean bool4, String str5, String str6, String str7, String str8, String str9) {
        this.showDesc = bool;
        this.descCopy = str;
        this.descCopyLocalized = str2;
        this.showFilledCta = bool2;
        this.showFilledCtaIcon = bool3;
        this.filledCtaCopy = str3;
        this.filledCtaCopyLocalized = str4;
        this.showTextCta = bool4;
        this.textCtaCopy = str5;
        this.textCtaCopyLocalized = str6;
        this.textCtaDeeplink = str7;
        this.whatsappMessage = str8;
        this.whatsappImageUrl = str9;
    }

    public final String getDescCopy() {
        return this.descCopy;
    }

    public final String getDescCopyLocalized() {
        return this.descCopyLocalized;
    }

    public final String getFilledCtaCopy() {
        return this.filledCtaCopy;
    }

    public final String getFilledCtaCopyLocalized() {
        return this.filledCtaCopyLocalized;
    }

    public final Boolean getShowDesc() {
        return this.showDesc;
    }

    public final Boolean getShowFilledCta() {
        return this.showFilledCta;
    }

    public final Boolean getShowFilledCtaIcon() {
        return this.showFilledCtaIcon;
    }

    public final Boolean getShowTextCta() {
        return this.showTextCta;
    }

    public final String getTextCtaCopy() {
        return this.textCtaCopy;
    }

    public final String getTextCtaCopyLocalized() {
        return this.textCtaCopyLocalized;
    }

    public final String getTextCtaDeeplink() {
        return this.textCtaDeeplink;
    }

    public final String getWhatsappImageUrl() {
        return this.whatsappImageUrl;
    }

    public final String getWhatsappMessage() {
        return this.whatsappMessage;
    }
}
