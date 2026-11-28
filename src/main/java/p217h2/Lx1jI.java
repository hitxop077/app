package p217h2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lh2/Lx1jI;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "", "customTypes", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;)V", "channelType", "shouldSupportTwoLineTitle", "(Ljava/lang/String;)Z", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/util/List;", "getCustomTypes", "()Ljava/util/List;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Lx1jI implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("customTypes")
    private final List<String> customTypes;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    public Lx1jI(Boolean bool, List<String> list) {
        this.enabled = bool;
        this.customTypes = list;
    }

    public final List<String> getCustomTypes() {
        return this.customTypes;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final boolean shouldSupportTwoLineTitle(String channelType) {
        List<String> list;
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        return Intrinsics.areEqual(this.enabled, Boolean.TRUE) && (list = this.customTypes) != null && list.contains(channelType);
    }
}
