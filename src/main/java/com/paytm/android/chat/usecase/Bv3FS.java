package com.paytm.android.chat.usecase;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS {
    public final String eszJ2B0a;

    public Bv3FS(String str) {
        this.eszJ2B0a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Bv3FS) && Intrinsics.areEqual(this.eszJ2B0a, ((Bv3FS) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "MobileMapperSeedingStatus(status=" + this.eszJ2B0a + ")";
    }
}
