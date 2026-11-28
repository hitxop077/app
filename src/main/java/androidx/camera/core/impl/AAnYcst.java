package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst implements Sk4GIh {
    public List eLbhX59K;
    public final Object eszJ2B0a = new Object();
    public final List aXYSYCVY = new CopyOnWriteArrayList();
    public Throwable zDWsfFRp = null;
    public boolean ivfTYNl = false;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Sk4GIh.MY3jR aXYSYCVY;
        public final Executor eszJ2B0a;

        public MY3jR(Executor executor, Sk4GIh.MY3jR mY3jR) {
            this.eszJ2B0a = executor;
            this.aXYSYCVY = mY3jR;
        }
    }

    public AAnYcst(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(nuw20tz.O5Z56VT6.eszJ2B0a((String) it2.next()));
        }
        this.eLbhX59K = arrayList;
    }

    public static /* synthetic */ void eszJ2B0a(Throwable th2, MY3jR mY3jR, List list) {
        if (th2 != null) {
            mY3jR.aXYSYCVY.onError(th2);
        } else {
            mY3jR.aXYSYCVY.eszJ2B0a(list);
        }
    }

    public abstract void dUI84();

    @Override // androidx.camera.core.impl.Sk4GIh
    public void eLbhX59K(Executor executor, Sk4GIh.MY3jR mY3jR) {
        List listUnmodifiableList;
        Throwable th2;
        wodoxfe.HicDZW.dUI84(executor);
        wodoxfe.HicDZW.dUI84(mY3jR);
        this.aXYSYCVY.add(new MY3jR(executor, mY3jR));
        synchronized (this.eszJ2B0a) {
            try {
                if (!this.ivfTYNl && !this.aXYSYCVY.isEmpty()) {
                    this.ivfTYNl = true;
                    osx7Pl0E();
                }
                listUnmodifiableList = Collections.unmodifiableList(this.eLbhX59K);
                th2 = this.zDWsfFRp;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        ivfTYNl(new MY3jR(executor, mY3jR), listUnmodifiableList, th2);
    }

    public final void ivfTYNl(final MY3jR mY3jR, final List list, final Throwable th2) {
        mY3jR.eszJ2B0a.execute(new Runnable() { // from class: androidx.camera.core.impl.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AAnYcst.eszJ2B0a(th2, mY3jR, list);
            }
        });
    }

    public void oZ7qYn(List list) {
        zPJpxWz(list, null);
    }

    public abstract void osx7Pl0E();

    public void rjljd6i(Throwable th2) {
        zPJpxWz(null, th2);
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public void zDWsfFRp(Sk4GIh.MY3jR mY3jR) {
        MY3jR mY3jR2;
        wodoxfe.HicDZW.dUI84(mY3jR);
        Iterator it2 = this.aXYSYCVY.iterator();
        do {
            if (!it2.hasNext()) {
                mY3jR2 = null;
                break;
            }
            mY3jR2 = (MY3jR) it2.next();
        } while (!mY3jR2.aXYSYCVY.equals(mY3jR));
        if (mY3jR2 != null) {
            this.aXYSYCVY.remove(mY3jR2);
        }
        synchronized (this.eszJ2B0a) {
            try {
                if (this.ivfTYNl && this.aXYSYCVY.isEmpty()) {
                    this.ivfTYNl = false;
                    dUI84();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zPJpxWz(List list, Throwable th2) {
        boolean z10;
        List listUnmodifiableList;
        Throwable th3;
        synchronized (this.eszJ2B0a) {
            z10 = true;
            try {
                if (th2 != null) {
                    if (this.zDWsfFRp != null && this.eLbhX59K.isEmpty()) {
                        z10 = false;
                    }
                    this.zDWsfFRp = th2;
                    this.eLbhX59K = Collections.EMPTY_LIST;
                } else {
                    wodoxfe.HicDZW.dUI84(list);
                    if (this.zDWsfFRp == null && this.eLbhX59K.equals(list)) {
                        z10 = false;
                    }
                    this.zDWsfFRp = null;
                    this.eLbhX59K = list;
                }
                listUnmodifiableList = Collections.unmodifiableList(this.eLbhX59K);
                th3 = this.zDWsfFRp;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z10) {
            this.aXYSYCVY.size();
            Iterator it2 = this.aXYSYCVY.iterator();
            while (it2.hasNext()) {
                ivfTYNl((MY3jR) it2.next(), listUnmodifiableList, th3);
            }
        }
    }
}
