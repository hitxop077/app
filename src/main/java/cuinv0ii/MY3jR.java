package cuinv0ii;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final long aXYSYCVY;
    public final Long eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final cfjx7a8d.AAnYcst zDWsfFRp;

    public MY3jR(AAnYcst aAnYcst, long j10, Long l10, cfjx7a8d.AAnYcst aAnYcst2) {
        Objects.requireNonNull(aAnYcst);
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = j10;
        this.eLbhX59K = l10;
        Objects.requireNonNull(aAnYcst2);
        this.zDWsfFRp = aAnYcst2;
    }

    public long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public cfjx7a8d.AAnYcst eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.aXYSYCVY == mY3jR.aXYSYCVY && Objects.equals(this.eLbhX59K, mY3jR.eLbhX59K) && this.eszJ2B0a.equals(mY3jR.eszJ2B0a) && this.zDWsfFRp.equals(mY3jR.zDWsfFRp);
    }

    public Long eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return Objects.hash(this.eszJ2B0a, Long.valueOf(this.aXYSYCVY), this.eLbhX59K, this.zDWsfFRp);
    }

    public String toString() {
        cfjx7a8d.AAnYcst aAnYcst = this.zDWsfFRp;
        return "ComputedInstant{originalTimeSignal=" + String.valueOf(this.eszJ2B0a) + ", instantUnixMillis=" + this.aXYSYCVY + ", estimatedErrorUnixMillis=" + this.eLbhX59K + ", ticks=" + String.valueOf(aAnYcst) + "}";
    }
}
