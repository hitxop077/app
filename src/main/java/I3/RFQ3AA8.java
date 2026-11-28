package I3;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LI3/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "", "skipStagesList", "", "rollout", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/util/List;", "getSkipStagesList", "()Ljava/util/List;", "Ljava/lang/Integer;", "getRollout", "()Ljava/lang/Integer;", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    @SerializedName("rollout")
    private final Integer rollout;

    @SerializedName("skipStage")
    private final List<String> skipStagesList;

    public RFQ3AA8(Boolean bool, List<String> list, Integer num) {
        this.enabled = bool;
        this.skipStagesList = list;
        this.rollout = num;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final Integer getRollout() {
        return this.rollout;
    }

    public final List<String> getSkipStagesList() {
        return this.skipStagesList;
    }
}
