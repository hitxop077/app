package Ma;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW extends N1vNRFSd {
    public static final long zYD7SXW6 = Na.RFQ3AA8.eszJ2B0a(HicDZW.class, "producerIndex");
    public volatile long gmzPK;

    public HicDZW(int i10) {
        super(i10);
    }

    @Override // Ja.Lx1jI.MY3jR
    public final long eLbhX59K() {
        return this.gmzPK;
    }

    public final boolean q1ORKN(long j10, long j11) {
        return Na.RFQ3AA8.eLbhX59K.compareAndSwapLong(this, zYD7SXW6, j10, j11);
    }
}
