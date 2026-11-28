package I3;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LI3/JQAVH;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "", "", "allDigit", "alphabets", "alphabetLimit", "<init>", "(Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/util/Map;", "getAllDigit", "()Ljava/util/Map;", "getAlphabets", "Ljava/lang/Integer;", "getAlphabetLimit", "()Ljava/lang/Integer;", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JQAVH implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("allDigit")
    private final Map<String, Integer> allDigit;

    @SerializedName("alphabetLimit")
    private final Integer alphabetLimit;

    @SerializedName("alphabets")
    private final Map<String, Integer> alphabets;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    public JQAVH(Boolean bool, Map<String, Integer> map, Map<String, Integer> map2, Integer num) {
        this.enabled = bool;
        this.allDigit = map;
        this.alphabets = map2;
        this.alphabetLimit = num;
    }

    public final Map<String, Integer> getAllDigit() {
        return this.allDigit;
    }

    public final Integer getAlphabetLimit() {
        return this.alphabetLimit;
    }

    public final Map<String, Integer> getAlphabets() {
        return this.alphabets;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }
}
