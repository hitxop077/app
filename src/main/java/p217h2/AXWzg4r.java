package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0010\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\f\u0010\u0014¨\u0006\u0016"}, d2 = {"Lh2/AXWzg4r;", "", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "showCta", "", "noteLocalisedKey", "ctaLocalisedKey", "noteContent", "ctaLbl", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eszJ2B0a", "Ljava/lang/Boolean;", "eLbhX59K", "()Ljava/lang/Boolean;", "aXYSYCVY", "osx7Pl0E", "Ljava/lang/String;", "ivfTYNl", "()Ljava/lang/String;", "zDWsfFRp", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AXWzg4r {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName(JourneyWidgetV2.KEY_SHOW_CTA)
    private final Boolean showCta;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("content_localised_key")
    private final String noteLocalisedKey;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("content_text")
    private final String noteContent;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    @SerializedName("cta_text")
    private final String ctaLbl;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("cta_localised_key")
    private final String ctaLocalisedKey;

    public AXWzg4r(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4) {
        this.enabled = bool;
        this.showCta = bool2;
        this.noteLocalisedKey = str;
        this.ctaLocalisedKey = str2;
        this.noteContent = str3;
        this.ctaLbl = str4;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getCtaLocalisedKey() {
        return this.ctaLocalisedKey;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getCtaLbl() {
        return this.ctaLbl;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getNoteLocalisedKey() {
        return this.noteLocalisedKey;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Boolean getShowCta() {
        return this.showCta;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getNoteContent() {
        return this.noteContent;
    }
}
