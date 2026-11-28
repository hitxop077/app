package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lh2/ItX6BnZf;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "showCta", "", "ctaDeeplink", "", "maxHistoryDays", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "getShowCta", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getCtaDeeplink", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getMaxHistoryDays", "()Ljava/lang/Integer;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ItX6BnZf implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("ctaDeeplink")
    private final String ctaDeeplink;

    @SerializedName("maxHistoryDays")
    private final Integer maxHistoryDays;

    @SerializedName("showCta")
    private final Boolean showCta;

    public ItX6BnZf(Boolean bool, String str, Integer num) {
        this.showCta = bool;
        this.ctaDeeplink = str;
        this.maxHistoryDays = num;
    }

    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    public final Integer getMaxHistoryDays() {
        return this.maxHistoryDays;
    }

    public final Boolean getShowCta() {
        return this.showCta;
    }
}
