package p523r3;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lr3/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "lightImageUrl", "darkImageUrl", "", "viewCount", "showAfterDays", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/String;", "getLightImageUrl", "()Ljava/lang/String;", "getDarkImageUrl", "Ljava/lang/Integer;", "getViewCount", "()Ljava/lang/Integer;", "getShowAfterDays", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("darkImageUrl")
    private final String darkImageUrl;

    @SerializedName("lightImageUrl")
    private final String lightImageUrl;

    @SerializedName("showAfterDays")
    private final Integer showAfterDays;

    @SerializedName("viewCount")
    private final Integer viewCount;

    public MY3jR() {
        this(null, null, null, null, 15, null);
    }

    public final String getDarkImageUrl() {
        return this.darkImageUrl;
    }

    public final String getLightImageUrl() {
        return this.lightImageUrl;
    }

    public final Integer getShowAfterDays() {
        return this.showAfterDays;
    }

    public final Integer getViewCount() {
        return this.viewCount;
    }

    public MY3jR(String str, String str2, Integer num, Integer num2) {
        this.lightImageUrl = str;
        this.darkImageUrl = str2;
        this.viewCount = num;
        this.showAfterDays = num2;
    }

    public /* synthetic */ MY3jR(String str, String str2, Integer num, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : num2);
    }
}
