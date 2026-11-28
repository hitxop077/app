package p318kb;

import kotlinx.coroutines.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW extends GU39Hcg {
    public final Runnable gmzPK;

    public HicDZW(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.gmzPK = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.gmzPK.run();
    }

    public String toString() {
        return "Task[" + FsJiNjAN.eszJ2B0a(this.gmzPK) + '@' + FsJiNjAN.aXYSYCVY(this.gmzPK) + ", " + this.njNibPNp + ", " + JQAVH.eLbhX59K(this.vo5p9AUA) + ']';
    }
}
