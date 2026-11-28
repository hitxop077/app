package p519r;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk extends androidx.concurrent.futures.MY3jR implements ScheduledFuture {
    public final ScheduledFuture pz7TsV;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(Throwable th2);

        void set(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AAnYcst {
        public MY3jR() {
        }

        @Override // r.VI3TfJlk.AAnYcst
        public void eszJ2B0a(Throwable th2) {
            VI3TfJlk.this.myMyVU(th2);
        }

        @Override // r.VI3TfJlk.AAnYcst
        public void set(Object obj) {
            VI3TfJlk.this.f4bPf(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        ScheduledFuture eszJ2B0a(AAnYcst aAnYcst);
    }

    public VI3TfJlk(RFQ3AA8 rfq3aa8) {
        this.pz7TsV = rfq3aa8.eszJ2B0a(new MY3jR());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.pz7TsV.getDelay(timeUnit);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: m7KrVcu, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.pz7TsV.compareTo(delayed);
    }

    @Override // androidx.concurrent.futures.MY3jR
    public void n84TFkA9() {
        this.pz7TsV.cancel(ydGaB1bU());
    }
}
