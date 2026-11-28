package fe6rs;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends N1vNRFSd {
    public final int aXYSYCVY;
    public final List dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final long ivfTYNl;
    public final PendingIntent oZ7qYn;
    public final List osx7Pl0E;
    public final List rjljd6i;
    public final long zDWsfFRp;

    public W7Cnq5(int i10, int i11, int i12, long j10, long j11, List list, List list2, PendingIntent pendingIntent, List list3) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        this.osx7Pl0E = list;
        this.dUI84 = list2;
        this.oZ7qYn = pendingIntent;
        this.rjljd6i = list3;
    }

    @Override // fe6rs.N1vNRFSd
    public final PendingIntent dUI84() {
        return this.oZ7qYn;
    }

    @Override // fe6rs.N1vNRFSd
    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        PendingIntent pendingIntent;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            if (this.eszJ2B0a == n1vNRFSd.oZ7qYn() && this.aXYSYCVY == n1vNRFSd.rjljd6i() && this.eLbhX59K == n1vNRFSd.eLbhX59K() && this.zDWsfFRp == n1vNRFSd.eszJ2B0a() && this.ivfTYNl == n1vNRFSd.zPJpxWz() && ((list = this.osx7Pl0E) != null ? list.equals(n1vNRFSd.q1ORKN()) : n1vNRFSd.q1ORKN() == null) && ((list2 = this.dUI84) != null ? list2.equals(n1vNRFSd.qLLw0g()) : n1vNRFSd.qLLw0g() == null) && ((pendingIntent = this.oZ7qYn) != null ? pendingIntent.equals(n1vNRFSd.dUI84()) : n1vNRFSd.dUI84() == null) && ((list3 = this.rjljd6i) != null ? list3.equals(n1vNRFSd.uTIfLNK0()) : n1vNRFSd.uTIfLNK0() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // fe6rs.N1vNRFSd
    public final long eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public final int hashCode() {
        int i10 = ((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K;
        long j10 = this.zDWsfFRp;
        long j11 = j10 ^ (j10 >>> 32);
        long j12 = this.ivfTYNl;
        long j13 = (j12 >>> 32) ^ j12;
        List list = this.osx7Pl0E;
        int iHashCode = ((((((i10 * 1000003) ^ ((int) j11)) * 1000003) ^ ((int) j13)) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.dUI84;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.oZ7qYn;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List list3 = this.rjljd6i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // fe6rs.N1vNRFSd
    public final int oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // fe6rs.N1vNRFSd
    public final List q1ORKN() {
        return this.osx7Pl0E;
    }

    @Override // fe6rs.N1vNRFSd
    public final List qLLw0g() {
        return this.dUI84;
    }

    @Override // fe6rs.N1vNRFSd
    public final int rjljd6i() {
        return this.aXYSYCVY;
    }

    public final String toString() {
        return "SplitInstallSessionState{sessionId=" + this.eszJ2B0a + ", status=" + this.aXYSYCVY + ", errorCode=" + this.eLbhX59K + ", bytesDownloaded=" + this.zDWsfFRp + ", totalBytesToDownload=" + this.ivfTYNl + ", moduleNamesNullable=" + String.valueOf(this.osx7Pl0E) + ", languagesNullable=" + String.valueOf(this.dUI84) + ", resolutionIntent=" + String.valueOf(this.oZ7qYn) + ", splitFileIntents=" + String.valueOf(this.rjljd6i) + "}";
    }

    @Override // fe6rs.N1vNRFSd
    public final List uTIfLNK0() {
        return this.rjljd6i;
    }

    @Override // fe6rs.N1vNRFSd
    public final long zPJpxWz() {
        return this.ivfTYNl;
    }
}
