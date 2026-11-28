package p269io.netty.resolver.dns;

import Ia.Qq2TyU2J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {
    public static final AtomicReferenceFieldUpdater aXYSYCVY = AtomicReferenceFieldUpdater.newUpdater(AAnYcst.class, ScheduledFuture.class, "expirationFuture");
    public static final ScheduledFuture eLbhX59K = new MY3jR();
    public static final int zDWsfFRp = (int) TimeUnit.DAYS.toSeconds(730);
    public final ConcurrentMap eszJ2B0a = U080F.e13FQ6();

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends AtomicReference implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        volatile ScheduledFuture<?> expirationFuture;
        private final String hostname;

        public AAnYcst(String str) {
            super(Collections.EMPTY_LIST);
            this.hostname = str;
        }

        private void scheduleCacheExpirationIfNeeded(int i10, QLaNltKD qLaNltKD) {
            while (true) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) N1vNRFSd.aXYSYCVY.get(this);
                if (scheduledFuture != null && scheduledFuture.getDelay(TimeUnit.SECONDS) <= i10) {
                    return;
                }
                Qq2TyU2J qq2TyU2JSchedule = qLaNltKD.schedule((Runnable) this, i10, TimeUnit.SECONDS);
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(N1vNRFSd.aXYSYCVY, this, scheduledFuture, qq2TyU2JSchedule)) {
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        return;
                    }
                    return;
                }
                qq2TyU2JSchedule.cancel(true);
            }
        }

        public void add(Object obj, int i10, QLaNltKD qLaNltKD) {
            Object obj2;
            if (N1vNRFSd.this.oZ7qYn(obj)) {
                set(Collections.singletonList(obj));
                scheduleCacheExpirationIfNeeded(i10, qLaNltKD);
                return;
            }
            while (true) {
                List list = (List) get();
                if (!list.isEmpty()) {
                    int i11 = 0;
                    if (!N1vNRFSd.this.oZ7qYn(list.get(0))) {
                        ArrayList arrayList = new ArrayList(list.size() + 1);
                        while (true) {
                            obj2 = list.get(i11);
                            if (N1vNRFSd.this.osx7Pl0E(obj, obj2)) {
                                arrayList.add(obj);
                                while (true) {
                                    i11++;
                                    if (i11 >= list.size()) {
                                        break;
                                    } else {
                                        arrayList.add(list.get(i11));
                                    }
                                }
                            } else {
                                arrayList.add(obj2);
                                i11++;
                                if (i11 >= list.size()) {
                                    obj2 = null;
                                    break;
                                }
                            }
                        }
                        if (obj2 == null) {
                            arrayList.add(obj);
                        }
                        N1vNRFSd.this.zPJpxWz(this.hostname, arrayList);
                        if (compareAndSet(list, Collections.unmodifiableList(arrayList))) {
                            scheduleCacheExpirationIfNeeded(i10, qLaNltKD);
                            return;
                        }
                    } else if (compareAndSet(list, Collections.singletonList(obj))) {
                        scheduleCacheExpirationIfNeeded(i10, qLaNltKD);
                        return;
                    }
                } else if (compareAndSet(list, Collections.singletonList(obj))) {
                    scheduleCacheExpirationIfNeeded(i10, qLaNltKD);
                    return;
                }
            }
        }

        public boolean clearAndCancel() {
            if (((List) getAndSet(Collections.EMPTY_LIST)).isEmpty()) {
                return false;
            }
            ScheduledFuture scheduledFuture = (ScheduledFuture) N1vNRFSd.aXYSYCVY.getAndSet(this, N1vNRFSd.eLbhX59K);
            if (scheduledFuture == null) {
                return true;
            }
            scheduledFuture.cancel(false);
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            N1vNRFSd.this.eszJ2B0a.remove(this.hostname, this);
            clearAndCancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements ScheduledFuture {
        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return false;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return Long.MIN_VALUE;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return true;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) {
            throw new UnsupportedOperationException();
        }
    }

    public final List dUI84(String str) {
        AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.get(str);
        if (aAnYcst == null) {
            return null;
        }
        return (List) aAnYcst.get();
    }

    public final void ivfTYNl() {
        while (!this.eszJ2B0a.isEmpty()) {
            Iterator it2 = this.eszJ2B0a.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                it2.remove();
                ((AAnYcst) entry.getValue()).clearAndCancel();
            }
        }
    }

    public abstract boolean oZ7qYn(Object obj);

    public abstract boolean osx7Pl0E(Object obj, Object obj2);

    public final int rjljd6i() {
        return this.eszJ2B0a.size();
    }

    public final void zDWsfFRp(String str, Object obj, int i10, QLaNltKD qLaNltKD) {
        AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.get(str);
        if (aAnYcst == null) {
            aAnYcst = new AAnYcst(str);
            AAnYcst aAnYcst2 = (AAnYcst) this.eszJ2B0a.putIfAbsent(str, aAnYcst);
            if (aAnYcst2 != null) {
                aAnYcst = aAnYcst2;
            }
        }
        aAnYcst.add(obj, i10, qLaNltKD);
    }

    public void zPJpxWz(String str, List list) {
    }
}
