package com.google.android.gms.internal.time;

import java.util.logging.Level;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MHwrO extends SiyNFU {
    public static final MkXy0K3 zDWsfFRp = QwG7ExJ.aXYSYCVY;
    public int eLbhX59K;

    public MHwrO(O4Wup9pT o4Wup9pT, int i10, String str) {
        super(o4Wup9pT);
        this.eLbhX59K = -1;
    }

    @Override // com.google.android.gms.internal.time.Ctz0A
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public final ANdw3bYe eszJ2B0a(Level level) {
        if (!ivfTYNl(level)) {
            return SiyNFU.aXYSYCVY;
        }
        int i10 = this.eLbhX59K != -1 ? 0 : 326;
        this.eLbhX59K = -1;
        return new IDClkQ0(this, level, false).jAM6dcNA(i10);
    }
}
