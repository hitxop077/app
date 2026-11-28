package p199gf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public Long aXYSYCVY;
    public Long eszJ2B0a;

    public final void aXYSYCVY() {
        this.eszJ2B0a = Long.valueOf(System.currentTimeMillis());
    }

    public final void eLbhX59K() {
        this.aXYSYCVY = Long.valueOf(System.currentTimeMillis());
    }

    public final Long eszJ2B0a() {
        Long l10 = this.aXYSYCVY;
        if (l10 != null) {
            long jLongValue = l10.longValue();
            Long l11 = this.eszJ2B0a;
            if (l11 != null) {
                return Long.valueOf(jLongValue - l11.longValue());
            }
        }
        return null;
    }

    public String toString() {
        return "EASPerf(start=" + this.eszJ2B0a + ", end=" + this.aXYSYCVY + ", duration=" + eszJ2B0a() + "ms)";
    }
}
