package net.one97.paytm.eventflux.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\u0003\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lnet/one97/paytm/eventflux/model/H5MapperUpiEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "isSeeded", "exitSeedingFlow", "<init>", "(ZZ)V", "Z", "()Z", "getExitSeedingFlow", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class H5MapperUpiEventModel extends GU39Hcg {

    @SerializedName("exitSeedingFlow")
    private final boolean exitSeedingFlow;

    @SerializedName("isSeeded")
    private final boolean isSeeded;

    public H5MapperUpiEventModel(boolean z10, boolean z11) {
        this.isSeeded = z10;
        this.exitSeedingFlow = z11;
    }

    public final boolean getExitSeedingFlow() {
        return this.exitSeedingFlow;
    }

    /* JADX INFO: renamed from: isSeeded, reason: from getter */
    public final boolean getIsSeeded() {
        return this.isSeeded;
    }
}
