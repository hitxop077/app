package com.google.android.gms.internal.time;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH extends XR9Xco {
    public final int aXYSYCVY;
    public final Long eszJ2B0a;

    public JQAVH(Long l10, int i10) {
        this.eszJ2B0a = l10;
        this.aXYSYCVY = i10;
    }

    @Override // cfjx7a8d.MY3jR
    public final cfjx7a8d.AAnYcst aXYSYCVY() {
        return cfjx7a8d.AAnYcst.osx7Pl0E(this, SystemClock.elapsedRealtime());
    }

    @Override // com.google.android.gms.internal.time.XR9Xco
    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JQAVH) {
            return Objects.equals(this.eszJ2B0a, ((JQAVH) obj).eszJ2B0a);
        }
        return false;
    }

    @Override // cfjx7a8d.MY3jR
    public final long eszJ2B0a(cfjx7a8d.AAnYcst aAnYcst, cfjx7a8d.AAnYcst aAnYcst2) {
        osx7Pl0E(aAnYcst);
        osx7Pl0E(aAnYcst2);
        return ZnYtB8l.eLbhX59K(aAnYcst2.ivfTYNl(), aAnYcst.ivfTYNl());
    }

    public final int hashCode() {
        return Objects.hash(this.eszJ2B0a);
    }

    public final String toString() {
        return "BasicPhysicalTicker";
    }

    @Override // com.google.android.gms.internal.time.XR9Xco
    public final Long zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
