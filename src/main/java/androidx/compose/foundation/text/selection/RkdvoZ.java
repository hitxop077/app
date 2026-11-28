package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RkdvoZ {
    public static final fu36n3.HicDZW eszJ2B0a = new fu36n3.HicDZW(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final fu36n3.HicDZW aXYSYCVY(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        fu36n3.HicDZW hicDZWELbhX59K = androidx.compose.ui.layout.XR9Xco.eLbhX59K(jg4Z0Io9);
        return fu36n3.JQAVH.eszJ2B0a(jg4Z0Io9.akPTh9t(hicDZWELbhX59K.uTIfLNK0()), jg4Z0Io9.akPTh9t(hicDZWELbhX59K.osx7Pl0E()));
    }

    public static final boolean eszJ2B0a(fu36n3.HicDZW hicDZW, long j10) {
        float fRjljd6i = hicDZW.rjljd6i();
        float fZPJpxWz = hicDZW.zPJpxWz();
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10);
        if (fRjljd6i > fUTIfLNK0 || fUTIfLNK0 > fZPJpxWz) {
            return false;
        }
        float fQ1ORKN = hicDZW.q1ORKN();
        float fIvfTYNl = hicDZW.ivfTYNl();
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
        return fQ1ORKN <= fUYRSwDm && fUYRSwDm <= fIvfTYNl;
    }
}
