package com.paytm.android.chat.managers.connectivity;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public final AliKj1I aXYSYCVY;
    public final String eszJ2B0a;

    public GU39Hcg(String source, AliKj1I responsePublisher) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(responsePublisher, "responsePublisher");
        this.eszJ2B0a = source;
        this.aXYSYCVY = responsePublisher;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY);
    }

    public final AliKj1I eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ConnectionRequest(source=" + this.eszJ2B0a + ", responsePublisher=" + this.aXYSYCVY + ")";
    }
}
