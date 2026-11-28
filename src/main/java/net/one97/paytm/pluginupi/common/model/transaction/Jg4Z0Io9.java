package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/Jg4Z0Io9;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "<init>", "()V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "Lkotlin/collections/ArrayList;", "pendingRequests", "Ljava/util/ArrayList;", "getPendingRequests", "()Ljava/util/ArrayList;", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Jg4Z0Io9 extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("pending")
    private final ArrayList<QChIE25g> pendingRequests;

    public final ArrayList<QChIE25g> getPendingRequests() {
        return this.pendingRequests;
    }
}
