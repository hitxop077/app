package net.one97.paytm.phoenix.plugin;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GMtmhHQ {
    public final Boolean eszJ2B0a;

    public GMtmhHQ(Boolean bool) {
        this.eszJ2B0a = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GMtmhHQ) && Intrinsics.areEqual(this.eszJ2B0a, ((GMtmhHQ) obj).eszJ2B0a);
    }

    public final Boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Boolean bool = this.eszJ2B0a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return "PaytmPaymentResponse(isSuccess=" + this.eszJ2B0a + ")";
    }
}
