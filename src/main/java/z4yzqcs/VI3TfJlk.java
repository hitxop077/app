package z4yzqcs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VI3TfJlk implements kh5243.N1vNRFSd {
    public androidx.concurrent.futures.RFQ3AA8.MY3jR fdmP9GD;
    public final boolean gmzPK;
    public List njNibPNp;
    public List vo5p9AUA;
    public final kh5243.N1vNRFSd xINpNt2d = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new MY3jR());
    public final AtomicInteger zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VI3TfJlk vI3TfJlk = VI3TfJlk.this;
            vI3TfJlk.vo5p9AUA = null;
            vI3TfJlk.njNibPNp = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8 {
        public MY3jR() {
        }

        @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
        public Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            wodoxfe.HicDZW.zPJpxWz(VI3TfJlk.this.fdmP9GD == null, "The result can only set once!");
            VI3TfJlk.this.fdmP9GD = mY3jR;
            return "ListFuture[" + this + "]";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ kh5243.N1vNRFSd vo5p9AUA;

        public RFQ3AA8(int i10, kh5243.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = i10;
            this.vo5p9AUA = n1vNRFSd;
        }

        @Override // java.lang.Runnable
        public void run() {
            VI3TfJlk.this.mTWLV(this.njNibPNp, this.vo5p9AUA);
        }
    }

    public VI3TfJlk(List list, boolean z10, Executor executor) {
        this.njNibPNp = (List) wodoxfe.HicDZW.dUI84(list);
        this.vo5p9AUA = new ArrayList(list.size());
        this.gmzPK = z10;
        this.zYD7SXW6 = new AtomicInteger(list.size());
        ivfTYNl(executor);
    }

    public final void aXYSYCVY() throws InterruptedException {
        List<kh5243.N1vNRFSd> list = this.njNibPNp;
        if (list == null || isDone()) {
            return;
        }
        for (kh5243.N1vNRFSd n1vNRFSd : list) {
            while (!n1vNRFSd.isDone()) {
                try {
                    n1vNRFSd.get();
                } catch (Error e10) {
                    throw e10;
                } catch (InterruptedException e11) {
                    throw e11;
                } catch (Throwable unused) {
                    if (this.gmzPK) {
                        return;
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        List list = this.njNibPNp;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((kh5243.N1vNRFSd) it2.next()).cancel(z10);
            }
        }
        return this.xINpNt2d.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public List get() throws InterruptedException {
        aXYSYCVY();
        return (List) this.xINpNt2d.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.xINpNt2d.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.xINpNt2d.isDone();
    }

    public final void ivfTYNl(Executor executor) {
        yxejkub(new AAnYcst(), dqrdahh.MY3jR.eszJ2B0a());
        if (this.njNibPNp.isEmpty()) {
            this.fdmP9GD.eLbhX59K(new ArrayList(this.vo5p9AUA));
            return;
        }
        for (int i10 = 0; i10 < this.njNibPNp.size(); i10++) {
            this.vo5p9AUA.add(null);
        }
        List list = this.njNibPNp;
        for (int i11 = 0; i11 < list.size(); i11++) {
            kh5243.N1vNRFSd n1vNRFSd = (kh5243.N1vNRFSd) list.get(i11);
            n1vNRFSd.yxejkub(new RFQ3AA8(i11, n1vNRFSd), executor);
        }
    }

    public void mTWLV(int i10, Future future) {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR;
        ArrayList arrayList;
        List list = this.vo5p9AUA;
        if (isDone() || list == null) {
            wodoxfe.HicDZW.zPJpxWz(this.gmzPK, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            wodoxfe.HicDZW.zPJpxWz(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i10, SFMiYa.uTIfLNK0(future));
                            int iDecrementAndGet = this.zYD7SXW6.decrementAndGet();
                            wodoxfe.HicDZW.zPJpxWz(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List list2 = this.vo5p9AUA;
                                if (list2 != null) {
                                    this.fdmP9GD.eLbhX59K(new ArrayList(list2));
                                } else {
                                    wodoxfe.HicDZW.rjljd6i(isDone());
                                }
                            }
                        } catch (RuntimeException e10) {
                            if (this.gmzPK) {
                                this.fdmP9GD.osx7Pl0E(e10);
                            }
                            int iDecrementAndGet2 = this.zYD7SXW6.decrementAndGet();
                            wodoxfe.HicDZW.zPJpxWz(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List list3 = this.vo5p9AUA;
                                if (list3 != null) {
                                    mY3jR = this.fdmP9GD;
                                    arrayList = new ArrayList(list3);
                                    mY3jR.eLbhX59K(arrayList);
                                    return;
                                }
                                wodoxfe.HicDZW.rjljd6i(isDone());
                            }
                        }
                    } catch (Error e11) {
                        this.fdmP9GD.osx7Pl0E(e11);
                        int iDecrementAndGet3 = this.zYD7SXW6.decrementAndGet();
                        wodoxfe.HicDZW.zPJpxWz(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List list4 = this.vo5p9AUA;
                            if (list4 != null) {
                                mY3jR = this.fdmP9GD;
                                arrayList = new ArrayList(list4);
                                mY3jR.eLbhX59K(arrayList);
                                return;
                            }
                            wodoxfe.HicDZW.rjljd6i(isDone());
                        }
                    }
                } catch (CancellationException unused) {
                    if (this.gmzPK) {
                        cancel(false);
                    }
                    int iDecrementAndGet4 = this.zYD7SXW6.decrementAndGet();
                    wodoxfe.HicDZW.zPJpxWz(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List list5 = this.vo5p9AUA;
                        if (list5 != null) {
                            mY3jR = this.fdmP9GD;
                            arrayList = new ArrayList(list5);
                            mY3jR.eLbhX59K(arrayList);
                            return;
                        }
                        wodoxfe.HicDZW.rjljd6i(isDone());
                    }
                }
            } catch (ExecutionException e12) {
                if (this.gmzPK) {
                    this.fdmP9GD.osx7Pl0E(e12.getCause());
                }
                int iDecrementAndGet5 = this.zYD7SXW6.decrementAndGet();
                wodoxfe.HicDZW.zPJpxWz(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List list6 = this.vo5p9AUA;
                    if (list6 != null) {
                        mY3jR = this.fdmP9GD;
                        arrayList = new ArrayList(list6);
                        mY3jR.eLbhX59K(arrayList);
                        return;
                    }
                    wodoxfe.HicDZW.rjljd6i(isDone());
                }
            }
        } catch (Throwable th2) {
            int iDecrementAndGet6 = this.zYD7SXW6.decrementAndGet();
            wodoxfe.HicDZW.zPJpxWz(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List list7 = this.vo5p9AUA;
                if (list7 != null) {
                    this.fdmP9GD.eLbhX59K(new ArrayList(list7));
                } else {
                    wodoxfe.HicDZW.rjljd6i(isDone());
                }
            }
            throw th2;
        }
    }

    @Override // kh5243.N1vNRFSd
    public void yxejkub(Runnable runnable, Executor executor) {
        this.xINpNt2d.yxejkub(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public List get(long j10, TimeUnit timeUnit) {
        return (List) this.xINpNt2d.get(j10, timeUnit);
    }
}
