package p217h2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lh2/I1KGSb0S;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "", "customTypes", "amount", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/util/List;", "getCustomTypes", "()Ljava/util/List;", "Ljava/lang/String;", "getAmount", "()Ljava/lang/String;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I1KGSb0S implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("custom_types")
    private final List<String> customTypes;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    public I1KGSb0S(Boolean bool, List<String> list, String str) {
        this.enabled = bool;
        this.customTypes = list;
        this.amount = str;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final List<String> getCustomTypes() {
        return this.customTypes;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public /* synthetic */ I1KGSb0S(Boolean bool, List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, list, (i10 & 4) != 0 ? "1" : str);
    }
}
