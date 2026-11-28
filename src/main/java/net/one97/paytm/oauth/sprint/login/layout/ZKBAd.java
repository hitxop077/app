package net.one97.paytm.oauth.sprint.login.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class ZKBAd {
    public final Bv3FS eszJ2B0a;

    public ZKBAd(Bv3FS gate) {
        Intrinsics.checkNotNullParameter(gate, "gate");
        this.eszJ2B0a = gate;
    }

    public final Gyx10a eszJ2B0a(String dataJson) {
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        return this.eszJ2B0a.eszJ2B0a(dataJson);
    }

    public /* synthetic */ ZKBAd(Bv3FS bv3FS, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Bv3FS("dataSchemaVersion", 1) : bv3FS);
    }
}
