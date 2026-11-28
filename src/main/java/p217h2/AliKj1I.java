package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lh2/AliKj1I;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "noteContent", "noteLocalisedKey", "showCta", "ctaLocalisedKey", "ctaLbl", "whatsappMessage", "whatsappImageUrl", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getNoteContent", "()Ljava/lang/String;", "getNoteLocalisedKey", "getShowCta", "getCtaLocalisedKey", "getCtaLbl", "getWhatsappMessage", "getWhatsappImageUrl", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AliKj1I implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("text_cta_copy")
    private final String ctaLbl;

    @SerializedName("text_cta_copy_localized")
    private final String ctaLocalisedKey;

    @SerializedName("enable")
    private final Boolean enabled;

    @SerializedName("desc_copy")
    private final String noteContent;

    @SerializedName("desc_copy_localized")
    private final String noteLocalisedKey;

    @SerializedName("show_text_cta")
    private final Boolean showCta;

    @SerializedName("whatsapp_image_url")
    private final String whatsappImageUrl;

    @SerializedName("whatsapp_message")
    private final String whatsappMessage;

    public AliKj1I(Boolean bool, String str, String str2, Boolean bool2, String str3, String str4, String str5, String str6) {
        this.enabled = bool;
        this.noteContent = str;
        this.noteLocalisedKey = str2;
        this.showCta = bool2;
        this.ctaLocalisedKey = str3;
        this.ctaLbl = str4;
        this.whatsappMessage = str5;
        this.whatsappImageUrl = str6;
    }

    public final String getCtaLbl() {
        return this.ctaLbl;
    }

    public final String getCtaLocalisedKey() {
        return this.ctaLocalisedKey;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final String getNoteContent() {
        return this.noteContent;
    }

    public final String getNoteLocalisedKey() {
        return this.noteLocalisedKey;
    }

    public final Boolean getShowCta() {
        return this.showCta;
    }

    public final String getWhatsappImageUrl() {
        return this.whatsappImageUrl;
    }

    public final String getWhatsappMessage() {
        return this.whatsappMessage;
    }
}
