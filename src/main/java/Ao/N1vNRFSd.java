package Ao;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd {
    public boolean aXYSYCVY;
    public boolean eszJ2B0a;

    public N1vNRFSd(boolean z10, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11 && z10;
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a = true;
        this.aXYSYCVY = false;
    }

    public final boolean eLbhX59K() {
        if (!this.eszJ2B0a || !this.aXYSYCVY) {
            return false;
        }
        this.eszJ2B0a = false;
        this.aXYSYCVY = false;
        return true;
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final boolean ivfTYNl(boolean z10) {
        if (this.eszJ2B0a) {
            return this.aXYSYCVY || !z10;
        }
        return false;
    }

    public final void zDWsfFRp() {
        if (this.eszJ2B0a) {
            this.aXYSYCVY = true;
        }
    }

    public /* synthetic */ N1vNRFSd(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }
}
