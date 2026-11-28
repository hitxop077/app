package p269io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements Future {
    public final Ra.RFQ3AA8 njNibPNp;

    public RFQ3AA8(Ra.RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        this.njNibPNp.dispose();
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return null;
    }
}
