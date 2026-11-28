package p217h2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lh2/CWlPQz9u;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "ctaText", "localisedKey", "", "customTypes", "deeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Ljava/lang/String;", "getCtaText", "()Ljava/lang/String;", "getLocalisedKey", "Ljava/util/List;", "getCustomTypes", "()Ljava/util/List;", "getDeeplink", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CWlPQz9u implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("cta_text")
    private final String ctaText;

    @SerializedName("cta_customTypes")
    private final List<String> customTypes;

    @SerializedName("cta_deeplink")
    private final String deeplink;

    @SerializedName("cta_localised_key")
    private final String localisedKey;

    public CWlPQz9u(String str, String str2, List<String> list, String str3) {
        this.ctaText = str;
        this.localisedKey = str2;
        this.customTypes = list;
        this.deeplink = str3;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final List<String> getCustomTypes() {
        return this.customTypes;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getLocalisedKey() {
        return this.localisedKey;
    }
}
