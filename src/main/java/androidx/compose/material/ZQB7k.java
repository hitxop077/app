package androidx.compose.material;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZQB7k {
    public static final float aXYSYCVY(long j10, long j11) {
        float fZPJpxWz = androidx.compose.ui.graphics.IvVqPzQ.zPJpxWz(j10) + 0.05f;
        float fZPJpxWz2 = androidx.compose.ui.graphics.IvVqPzQ.zPJpxWz(j11) + 0.05f;
        return Math.max(fZPJpxWz, fZPJpxWz2) / Math.min(fZPJpxWz, fZPJpxWz2);
    }

    public static final float eLbhX59K(long j10, float f10, long j11, long j12) {
        long jOZ7qYn = androidx.compose.ui.graphics.IvVqPzQ.oZ7qYn(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j10, f10, 0.0f, 0.0f, 0.0f, 14, null), j12);
        return aXYSYCVY(androidx.compose.ui.graphics.IvVqPzQ.oZ7qYn(j11, jOZ7qYn), jOZ7qYn);
    }

    public static final float eszJ2B0a(long j10, long j11, long j12) {
        int i10 = 0;
        float f10 = 0.2f;
        float f11 = 0.4f;
        float f12 = 0.4f;
        while (i10 < 7) {
            long j13 = j10;
            long j14 = j11;
            long j15 = j12;
            float fELbhX59K = (eLbhX59K(j13, f11, j14, j15) / 4.5f) - 1.0f;
            if (0.0f <= fELbhX59K && fELbhX59K <= 0.01f) {
                return f11;
            }
            if (fELbhX59K < 0.0f) {
                f12 = f11;
            } else {
                f10 = f11;
            }
            f11 = (f12 + f10) / 2.0f;
            i10++;
            j10 = j13;
            j11 = j14;
            j12 = j15;
        }
        return f11;
    }

    public static final androidx.compose.foundation.text.selection.RNKsLmd ivfTYNl(JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-721696685, i10, -1, "androidx.compose.material.rememberTextSelectionColors (MaterialTextSelectionColors.kt:35)");
        }
        long jZPJpxWz = jqavh.zPJpxWz();
        long jELbhX59K = jqavh.eLbhX59K();
        sFMiYa.rJCQt16(1102762072);
        long jEszJ2B0a = Lx1jI.eszJ2B0a(jqavh, jELbhX59K);
        if (jEszJ2B0a == 16) {
            jEszJ2B0a = ((androidx.compose.ui.graphics.ANa7XE) sFMiYa.gA0EO(Gyx10a.eszJ2B0a())).sMxPLer();
        }
        long j10 = jEszJ2B0a;
        sFMiYa.uYRSwDm();
        long jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j10, U080F.eszJ2B0a.zDWsfFRp(sFMiYa, 6), 0.0f, 0.0f, 0.0f, 14, null);
        boolean zBsO5Vo = sFMiYa.bsO5Vo(jZPJpxWz) | sFMiYa.bsO5Vo(jELbhX59K) | sFMiYa.bsO5Vo(jUTIfLNK0);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zBsO5Vo || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd = new androidx.compose.foundation.text.selection.RNKsLmd(jqavh.zPJpxWz(), zDWsfFRp(jZPJpxWz, jUTIfLNK0, jELbhX59K), null);
            sFMiYa.z3luKc(rNKsLmd);
            objSgXstV = rNKsLmd;
        }
        androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd2 = (androidx.compose.foundation.text.selection.RNKsLmd) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rNKsLmd2;
    }

    public static final long zDWsfFRp(long j10, long j11, long j12) {
        float fEszJ2B0a;
        float fELbhX59K = eLbhX59K(j10, 0.4f, j11, j12);
        float fELbhX59K2 = eLbhX59K(j10, 0.2f, j11, j12);
        if (fELbhX59K >= 4.5f) {
            fEszJ2B0a = 0.4f;
        } else {
            fEszJ2B0a = fELbhX59K2 < 4.5f ? 0.2f : eszJ2B0a(j10, j11, j12);
        }
        return androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j10, fEszJ2B0a, 0.0f, 0.0f, 0.0f, 14, null);
    }
}
