package I3;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LI3/GU39Hcg;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "isEnable", "", "audioURL", "", "updatedAt", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getAudioURL", "()Ljava/lang/String;", "Ljava/lang/Long;", "getUpdatedAt", "()Ljava/lang/Long;", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GU39Hcg implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("audioURL")
    private final String audioURL;

    @SerializedName("isEnable")
    private final Boolean isEnable;

    @SerializedName("updatedAt")
    private final Long updatedAt;

    public GU39Hcg(Boolean bool, String str, Long l10) {
        this.isEnable = bool;
        this.audioURL = str;
        this.updatedAt = l10;
    }

    public final String getAudioURL() {
        return this.audioURL;
    }

    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: isEnable, reason: from getter */
    public final Boolean getIsEnable() {
        return this.isEnable;
    }
}
