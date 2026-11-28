package p269io.netty.util;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements JQAVH {
    public static final AtomicLong zYD7SXW6 = new AtomicLong();
    public final long gmzPK = zYD7SXW6.getAndIncrement();
    public final int njNibPNp;
    public final String vo5p9AUA;

    public MY3jR(int i10, String str) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
    }

    public final String dUI84() {
        return this.vo5p9AUA;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(MY3jR mY3jR) {
        if (this == mY3jR) {
            return 0;
        }
        int iHashCode = hashCode() - mY3jR.hashCode();
        if (iHashCode != 0) {
            return iHashCode;
        }
        long j10 = this.gmzPK;
        long j11 = mY3jR.gmzPK;
        if (j10 < j11) {
            return -1;
        }
        if (j10 > j11) {
            return 1;
        }
        throw new Error("failed to compare two different constants");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final int osx7Pl0E() {
        return this.njNibPNp;
    }

    public final String toString() {
        return dUI84();
    }
}
