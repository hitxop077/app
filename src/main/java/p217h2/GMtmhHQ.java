package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lh2/GMtmhHQ;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "Lh2/EY5bX;", "mlpExit", "Lh2/EY5bX;", "getMlpExit", "()Lh2/EY5bX;", "Lh2/AAnYcst;", "autoChannelLevelCleanup", "Lh2/AAnYcst;", "getAutoChannelLevelCleanup", "()Lh2/AAnYcst;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GMtmhHQ implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("autoChannelLevelCleanup")
    private final AAnYcst autoChannelLevelCleanup;

    @SerializedName("mlpExit")
    private final EY5bX mlpExit;

    public final AAnYcst getAutoChannelLevelCleanup() {
        return this.autoChannelLevelCleanup;
    }

    public final EY5bX getMlpExit() {
        return this.mlpExit;
    }
}
