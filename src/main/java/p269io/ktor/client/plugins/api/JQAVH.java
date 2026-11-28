package p269io.ktor.client.plugins.api;

import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH {
    public final Object aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public JQAVH(MY3jR hook, Object obj) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        this.eszJ2B0a = hook;
        this.aXYSYCVY = obj;
    }

    public final void eszJ2B0a(RFQ3AA8 client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.eszJ2B0a.eszJ2B0a(client, this.aXYSYCVY);
    }
}
