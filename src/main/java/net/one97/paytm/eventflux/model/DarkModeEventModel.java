package net.one97.paytm.eventflux.model;

import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/eventflux/model/DarkModeEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", SFMiYa.IS_DARK_ENABLED, "<init>", "(Z)V", "Z", "()Z", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DarkModeEventModel extends GU39Hcg {
    private final boolean isDark;

    public DarkModeEventModel(boolean z10) {
        this.isDark = z10;
    }

    /* JADX INFO: renamed from: isDark, reason: from getter */
    public final boolean getIsDark() {
        return this.isDark;
    }
}
