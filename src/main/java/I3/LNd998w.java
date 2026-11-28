package I3;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LI3/LNd998w;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "sortFetchCount", "", "", Constants.EASY_PAY_CONFIG_BANK_LIST_KEY, "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Integer;", "getSortFetchCount", "()Ljava/lang/Integer;", "Ljava/util/List;", "getConfigList", "()Ljava/util/List;", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("orderConfig")
    private final List<Object> configList;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    @SerializedName("sortFetchCount")
    private final Integer sortFetchCount;

    public LNd998w(Boolean bool, Integer num, List<Object> list) {
        this.enabled = bool;
        this.sortFetchCount = num;
        this.configList = list;
    }

    public final List<Object> getConfigList() {
        return this.configList;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final Integer getSortFetchCount() {
        return this.sortFetchCount;
    }
}
