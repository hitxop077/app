package com.google.android.gms.internal.time;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Rdh1Vb implements QKCGraM {
    public final Level aXYSYCVY;
    public final Set eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final Pjwub zDWsfFRp;

    public Rdh1Vb(String str, boolean z10, int i10, Level level, boolean z11, Set set, Pjwub pjwub) {
        this.eszJ2B0a = "";
        this.ivfTYNl = 2;
        this.aXYSYCVY = level;
        this.eLbhX59K = set;
        this.zDWsfFRp = pjwub;
    }

    @Override // com.google.android.gms.internal.time.QKCGraM
    public final O4Wup9pT dUI84(String str) {
        return new T7aDR(this.eszJ2B0a, str, true, 2, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, null);
    }

    public final Rdh1Vb eszJ2B0a(boolean z10) {
        Set set = this.eLbhX59K;
        Pjwub pjwub = this.zDWsfFRp;
        return new Rdh1Vb(this.eszJ2B0a, true, 2, Level.OFF, false, set, pjwub);
    }
}
