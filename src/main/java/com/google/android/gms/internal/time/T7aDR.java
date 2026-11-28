package com.google.android.gms.internal.time;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class T7aDR extends FjpcyPCD {
    public static final Set dUI84;
    public static final Pjwub oZ7qYn;
    public static final Rdh1Vb rjljd6i;
    public final String aXYSYCVY;
    public final Level eLbhX59K;
    public final Pjwub ivfTYNl;
    public final int osx7Pl0E;
    public final Set zDWsfFRp;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(FtzTzIH2.eszJ2B0a, LV4CzgpJ.eszJ2B0a, GAJbYy.eszJ2B0a)));
        dUI84 = setUnmodifiableSet;
        oZ7qYn = WEiZIW.eszJ2B0a(setUnmodifiableSet).zDWsfFRp();
        rjljd6i = new Rdh1Vb();
    }

    public /* synthetic */ T7aDR(String str, String str2, boolean z10, int i10, Level level, Set set, Pjwub pjwub, NkLCk nkLCk) {
        super(str2);
        this.aXYSYCVY = NrgHOGN.eszJ2B0a("", str2, true);
        this.osx7Pl0E = 2;
        this.eLbhX59K = level;
        this.zDWsfFRp = set;
        this.ivfTYNl = pjwub;
    }

    public static Rdh1Vb osx7Pl0E() {
        return rjljd6i;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    public static void rjljd6i(JnxaAci jnxaAci, String str, int i10, Level level, Set set, Pjwub pjwub) {
        StringBuilder sb2;
        Boolean bool = (Boolean) jnxaAci.ivfTYNl().eLbhX59K(GAJbYy.eszJ2B0a);
        if (bool == null || !bool.booleanValue()) {
            EcP69 ecP69ZDWsfFRp = EcP69.zDWsfFRp(Mxizm49z.osx7Pl0E(), jnxaAci.ivfTYNl());
            boolean z10 = jnxaAci.dUI84().intValue() < level.intValue();
            if (z10) {
                sb2 = new StringBuilder();
                if (DfHk7.eszJ2B0a(2, jnxaAci.zDWsfFRp(), sb2)) {
                    sb2.append(" ");
                }
                if (z10) {
                    PxxW8Q1.q1ORKN(jnxaAci, sb2);
                    Set set2 = PEHS84h.eszJ2B0a;
                    SvaBAkIt svaBAkIt = new SvaBAkIt("[CONTEXT ", " ]", sb2);
                    ecP69ZDWsfFRp.eLbhX59K(pjwub, svaBAkIt);
                    svaBAkIt.aXYSYCVY();
                } else {
                    PxxW8Q1.q1ORKN(jnxaAci, sb2);
                    Set set3 = PEHS84h.eszJ2B0a;
                    SvaBAkIt svaBAkIt2 = new SvaBAkIt("[CONTEXT ", " ]", sb2);
                    ecP69ZDWsfFRp.eLbhX59K(pjwub, svaBAkIt2);
                    svaBAkIt2.aXYSYCVY();
                }
            } else {
                Set set4 = PEHS84h.eszJ2B0a;
                if (jnxaAci.zzh() == null && ecP69ZDWsfFRp.eszJ2B0a() <= set.size() && set.containsAll(ecP69ZDWsfFRp.aXYSYCVY())) {
                    A1EmNsWL.eszJ2B0a(jnxaAci.oZ7qYn());
                } else {
                    sb2 = new StringBuilder();
                    if (DfHk7.eszJ2B0a(2, jnxaAci.zDWsfFRp(), sb2)) {
                        sb2.append(" ");
                    }
                    if (z10 || jnxaAci.zzh() == null) {
                        PxxW8Q1.q1ORKN(jnxaAci, sb2);
                        Set set5 = PEHS84h.eszJ2B0a;
                        SvaBAkIt svaBAkIt3 = new SvaBAkIt("[CONTEXT ", " ]", sb2);
                        ecP69ZDWsfFRp.eLbhX59K(pjwub, svaBAkIt3);
                        svaBAkIt3.aXYSYCVY();
                    } else {
                        sb2.append("(REDACTED) ");
                        sb2.append(jnxaAci.zzh().aXYSYCVY());
                    }
                }
            }
            NrgHOGN.aXYSYCVY(jnxaAci.dUI84());
        }
    }

    @Override // com.google.android.gms.internal.time.O4Wup9pT
    public final void aXYSYCVY(JnxaAci jnxaAci) {
        rjljd6i(jnxaAci, this.aXYSYCVY, 2, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }

    @Override // com.google.android.gms.internal.time.O4Wup9pT
    public final boolean eLbhX59K(Level level) {
        String str = this.aXYSYCVY;
        int iAXYSYCVY = NrgHOGN.aXYSYCVY(level);
        return Log.isLoggable(str, iAXYSYCVY) || Log.isLoggable("all", iAXYSYCVY);
    }
}
