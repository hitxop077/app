package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b \n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B¡\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014BO\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0015Bc\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0016J\b\u0010+\u001a\u0004\u0018\u00010\u0003J\b\u0010,\u001a\u0004\u0018\u00010\u0003J\b\u0010-\u001a\u00020.H\u0016R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001fR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018¨\u0006/"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/ItemCTA;", "Ljava/io/Serializable;", "label", "", "url", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "borderColor", "bgColor", "textColor", "iconImageUrl", "iconImageLabel", "altLabel", "borderUi", "", "labelTextColor", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "title", "altTitle", "aligned", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getUrl", "getUrlType", "getBorderColor", "getBgColor", "getTextColor", "setTextColor", "(Ljava/lang/String;)V", "getIconImageUrl", "setIconImageUrl", "getIconImageLabel", "getAltLabel", "getBorderUi", "()Ljava/lang/Object;", "getLabelTextColor", "getImageUrl", "getTitle", "getAltTitle", "getAligned", "getTextColorNew", "getIconImageUrlNew", "hashCode", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ItemCTA implements Serializable {
    public static final int $stable = 8;

    @SerializedName("aligned")
    private final String aligned;

    @SerializedName("alt_label")
    private final String altLabel;

    @SerializedName("alt_title")
    private final String altTitle;

    @SerializedName(Item.KEY_CTA_BG_COLOR)
    private final String bgColor;

    @SerializedName(Item.KEY_CTA_BORDER_COLOR)
    private final String borderColor;

    @SerializedName("border_ui")
    private final Object borderUi;

    @SerializedName("icon_image_label")
    private final String iconImageLabel;

    @SerializedName("icon_image_url")
    private String iconImageUrl;

    @SerializedName("image_url")
    private final String imageUrl;

    @SerializedName("label")
    private final String label;

    @SerializedName("label_text_color")
    private final String labelTextColor;

    @SerializedName(Item.KEY_CTA_TEXT_COLOR)
    private String textColor;

    @SerializedName("title")
    private final String title;

    @SerializedName("url")
    private final String url;

    @SerializedName("url_type")
    private final String urlType;

    public ItemCTA(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Object obj, String str10, String str11, String str12, String str13, String str14) {
        this.label = str;
        this.url = str2;
        this.urlType = str3;
        this.borderColor = str4;
        this.bgColor = str5;
        this.textColor = str6;
        this.iconImageUrl = str7;
        this.iconImageLabel = str8;
        this.altLabel = str9;
        this.borderUi = obj;
        this.labelTextColor = str10;
        this.imageUrl = str11;
        this.title = str12;
        this.altTitle = str13;
        this.aligned = str14;
    }

    public final String getAligned() {
        return this.aligned;
    }

    public final String getAltLabel() {
        return this.altLabel;
    }

    public final String getAltTitle() {
        return this.altTitle;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final Object getBorderUi() {
        return this.borderUi;
    }

    public final String getIconImageLabel() {
        return this.iconImageLabel;
    }

    public final String getIconImageUrl() {
        return this.iconImageUrl;
    }

    public final String getIconImageUrlNew() {
        String str = this.iconImageUrl;
        return (str == null || str.length() == 0) ? this.imageUrl : this.iconImageUrl;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLabelTextColor() {
        return this.labelTextColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getTextColorNew() {
        String str = this.textColor;
        return (str == null || str.length() == 0) ? this.labelTextColor : this.textColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public int hashCode() {
        return Objects.hash(this.label, this.url, this.urlType, this.borderColor, this.bgColor, this.textColor, this.iconImageUrl, this.iconImageLabel, this.altLabel, this.borderUi, this.labelTextColor, this.imageUrl, this.title, this.altTitle);
    }

    public final void setIconImageUrl(String str) {
        this.iconImageUrl = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public /* synthetic */ ItemCTA(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Object obj, String str10, String str11, String str12, String str13, String str14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? Boolean.TRUE : obj, str10, str11, str12, str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str14);
    }

    public ItemCTA(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, str4, str5, str6, str7, null, null, Boolean.TRUE, null, null, null, null, null);
    }

    public ItemCTA(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this(str, str2, str3, str4, str5, str6, str7, null, null, Boolean.TRUE, str8, str9, null, null, null);
    }
}
