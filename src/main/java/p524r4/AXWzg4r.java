package p524r4;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lr4/AXWzg4r;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "enable", "", "showCount", "intervalMinutes", "", "tooltipAutoDismissMillis", "showAfterMillis", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)V", "Ljava/lang/Boolean;", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Integer;", "getShowCount", "()Ljava/lang/Integer;", "getIntervalMinutes", "Ljava/lang/Long;", "getTooltipAutoDismissMillis", "()Ljava/lang/Long;", "getShowAfterMillis", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AXWzg4r implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("enable")
    private final Boolean enable;

    @SerializedName("intervalMinutes")
    private final Integer intervalMinutes;

    @SerializedName("showAfterMillis")
    private final Long showAfterMillis;

    @SerializedName("maxTooltipShowCount")
    private final Integer showCount;

    @SerializedName("tooltipAutoDismissMillis")
    private final Long tooltipAutoDismissMillis;

    public AXWzg4r(Boolean bool, Integer num, Integer num2, Long l10, Long l11) {
        this.enable = bool;
        this.showCount = num;
        this.intervalMinutes = num2;
        this.tooltipAutoDismissMillis = l10;
        this.showAfterMillis = l11;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Integer getIntervalMinutes() {
        return this.intervalMinutes;
    }

    public final Long getShowAfterMillis() {
        return this.showAfterMillis;
    }

    public final Integer getShowCount() {
        return this.showCount;
    }

    public final Long getTooltipAutoDismissMillis() {
        return this.tooltipAutoDismissMillis;
    }
}
