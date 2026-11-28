package com.paytmbank.networkmodule;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Q5YIo {
    public final long aXYSYCVY;
    public final Db8eU7XV eszJ2B0a;

    public Q5YIo(Db8eU7XV state, long j10) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a = state;
        this.aXYSYCVY = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q5YIo)) {
            return false;
        }
        Q5YIo q5YIo = (Q5YIo) obj;
        return this.eszJ2B0a == q5YIo.eszJ2B0a && this.aXYSYCVY == q5YIo.aXYSYCVY;
    }

    public final int hashCode() {
        return Long.hashCode(this.aXYSYCVY) + (this.eszJ2B0a.hashCode() * 31);
    }

    public final String toString() {
        return "PBNetworkStateSample(state=" + this.eszJ2B0a + ", timeStamp=" + this.aXYSYCVY + ")";
    }
}
