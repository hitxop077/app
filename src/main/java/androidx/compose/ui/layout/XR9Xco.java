package androidx.compose.ui.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco {
    public static final fu36n3.HicDZW aXYSYCVY(Jg4Z0Io9 jg4Z0Io9) {
        return Jg4Z0Io9.fk0tr(zDWsfFRp(jg4Z0Io9), jg4Z0Io9, false, 2, null);
    }

    public static final long dUI84(Jg4Z0Io9 jg4Z0Io9) {
        return jg4Z0Io9.eImdmIyv(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
    }

    public static final fu36n3.HicDZW eLbhX59K(Jg4Z0Io9 jg4Z0Io9) {
        Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = zDWsfFRp(jg4Z0Io9);
        float fDUI84 = fxz8mb.NUIvmoc.dUI84(jg4Z0Io9ZDWsfFRp.aXYSYCVY());
        float fOsx7Pl0E = fxz8mb.NUIvmoc.osx7Pl0E(jg4Z0Io9ZDWsfFRp.aXYSYCVY());
        fu36n3.HicDZW hicDZWAXYSYCVY = aXYSYCVY(jg4Z0Io9);
        float fRjljd6i = hicDZWAXYSYCVY.rjljd6i();
        if (fRjljd6i < 0.0f) {
            fRjljd6i = 0.0f;
        }
        if (fRjljd6i > fDUI84) {
            fRjljd6i = fDUI84;
        }
        float fQ1ORKN = hicDZWAXYSYCVY.q1ORKN();
        if (fQ1ORKN < 0.0f) {
            fQ1ORKN = 0.0f;
        }
        if (fQ1ORKN > fOsx7Pl0E) {
            fQ1ORKN = fOsx7Pl0E;
        }
        float fZPJpxWz = hicDZWAXYSYCVY.zPJpxWz();
        if (fZPJpxWz < 0.0f) {
            fZPJpxWz = 0.0f;
        }
        if (fZPJpxWz <= fDUI84) {
            fDUI84 = fZPJpxWz;
        }
        float fIvfTYNl = hicDZWAXYSYCVY.ivfTYNl();
        float f10 = fIvfTYNl >= 0.0f ? fIvfTYNl : 0.0f;
        if (f10 <= fOsx7Pl0E) {
            fOsx7Pl0E = f10;
        }
        if (fRjljd6i == fDUI84 || fQ1ORKN == fOsx7Pl0E) {
            return fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
        }
        long jEgsKh = jg4Z0Io9ZDWsfFRp.egsKh(fu36n3.GU39Hcg.eszJ2B0a(fRjljd6i, fQ1ORKN));
        long jEgsKh2 = jg4Z0Io9ZDWsfFRp.egsKh(fu36n3.GU39Hcg.eszJ2B0a(fDUI84, fQ1ORKN));
        long jEgsKh3 = jg4Z0Io9ZDWsfFRp.egsKh(fu36n3.GU39Hcg.eszJ2B0a(fDUI84, fOsx7Pl0E));
        long jEgsKh4 = jg4Z0Io9ZDWsfFRp.egsKh(fu36n3.GU39Hcg.eszJ2B0a(fRjljd6i, fOsx7Pl0E));
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(jEgsKh);
        float fUTIfLNK1 = fu36n3.W7Cnq5.uTIfLNK0(jEgsKh2);
        float fUTIfLNK2 = fu36n3.W7Cnq5.uTIfLNK0(jEgsKh4);
        float fUTIfLNK3 = fu36n3.W7Cnq5.uTIfLNK0(jEgsKh3);
        float fMin = Math.min(fUTIfLNK0, Math.min(fUTIfLNK1, Math.min(fUTIfLNK2, fUTIfLNK3)));
        float fMax = Math.max(fUTIfLNK0, Math.max(fUTIfLNK1, Math.max(fUTIfLNK2, fUTIfLNK3)));
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(jEgsKh);
        float fUYRSwDm2 = fu36n3.W7Cnq5.uYRSwDm(jEgsKh2);
        float fUYRSwDm3 = fu36n3.W7Cnq5.uYRSwDm(jEgsKh4);
        float fUYRSwDm4 = fu36n3.W7Cnq5.uYRSwDm(jEgsKh3);
        return new fu36n3.HicDZW(fMin, Math.min(fUYRSwDm, Math.min(fUYRSwDm2, Math.min(fUYRSwDm3, fUYRSwDm4))), fMax, Math.max(fUYRSwDm, Math.max(fUYRSwDm2, Math.max(fUYRSwDm3, fUYRSwDm4))));
    }

    public static final fu36n3.HicDZW eszJ2B0a(Jg4Z0Io9 jg4Z0Io9) {
        fu36n3.HicDZW hicDZWFk0tr;
        Jg4Z0Io9 jg4Z0Io9YdGaB1bU = jg4Z0Io9.ydGaB1bU();
        return (jg4Z0Io9YdGaB1bU == null || (hicDZWFk0tr = Jg4Z0Io9.fk0tr(jg4Z0Io9YdGaB1bU, jg4Z0Io9, false, 2, null)) == null) ? new fu36n3.HicDZW(0.0f, 0.0f, fxz8mb.NUIvmoc.dUI84(jg4Z0Io9.aXYSYCVY()), fxz8mb.NUIvmoc.osx7Pl0E(jg4Z0Io9.aXYSYCVY())) : hicDZWFk0tr;
    }

    public static final long ivfTYNl(Jg4Z0Io9 jg4Z0Io9) {
        return jg4Z0Io9.sVizei(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
    }

    public static final long osx7Pl0E(Jg4Z0Io9 jg4Z0Io9) {
        return jg4Z0Io9.egsKh(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
    }

    public static final Jg4Z0Io9 zDWsfFRp(Jg4Z0Io9 jg4Z0Io9) {
        Jg4Z0Io9 jg4Z0Io10;
        Jg4Z0Io9 jg4Z0Io9YdGaB1bU = jg4Z0Io9.ydGaB1bU();
        while (true) {
            Jg4Z0Io9 jg4Z0Io11 = jg4Z0Io9YdGaB1bU;
            jg4Z0Io10 = jg4Z0Io9;
            jg4Z0Io9 = jg4Z0Io11;
            if (jg4Z0Io9 == null) {
                break;
            }
            jg4Z0Io9YdGaB1bU = jg4Z0Io9.ydGaB1bU();
        }
        androidx.compose.ui.node.DrXCNOo9 drXCNOo9 = jg4Z0Io10 instanceof androidx.compose.ui.node.DrXCNOo9 ? (androidx.compose.ui.node.DrXCNOo9) jg4Z0Io10 : null;
        if (drXCNOo9 == null) {
            return jg4Z0Io10;
        }
        androidx.compose.ui.node.DrXCNOo9 drXCNOo9E6rmnLZn = drXCNOo9.e6rmnLZn();
        while (true) {
            androidx.compose.ui.node.DrXCNOo9 drXCNOo10 = drXCNOo9E6rmnLZn;
            androidx.compose.ui.node.DrXCNOo9 drXCNOo11 = drXCNOo9;
            drXCNOo9 = drXCNOo10;
            if (drXCNOo9 == null) {
                return drXCNOo11;
            }
            drXCNOo9E6rmnLZn = drXCNOo9.e6rmnLZn();
        }
    }
}
