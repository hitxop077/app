package com.google.android.gms.internal.time;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ItX6BnZf {
    public final Executor aXYSYCVY;
    public final TPlO3 eLbhX59K;
    public final Set eszJ2B0a;
    public Object zDWsfFRp;

    public ItX6BnZf(Executor executor, Db8eU7XV db8eU7XV) {
        Objects.requireNonNull(executor);
        this.aXYSYCVY = executor;
        this.eszJ2B0a = new HashSet();
        Objects.requireNonNull(db8eU7XV);
        this.eLbhX59K = Q5YIo.eszJ2B0a(db8eU7XV);
    }

    public final int aXYSYCVY() {
        int size;
        synchronized (this) {
            size = this.eszJ2B0a.size();
        }
        return size;
    }

    public final void dUI84(Object obj) {
        synchronized (this) {
            this.eszJ2B0a.remove(obj);
        }
    }

    public final Object eLbhX59K() {
        Object obj;
        synchronized (this) {
            obj = this.zDWsfFRp;
        }
        return obj;
    }

    public abstract void eszJ2B0a(Object obj, Object obj2);

    public final void ivfTYNl() {
        synchronized (this) {
            this.zDWsfFRp = null;
            this.eszJ2B0a.clear();
        }
    }

    public final void osx7Pl0E(final Object obj) {
        synchronized (this) {
            try {
                MHwrO mHwrO = Lx1jI.eszJ2B0a;
                ((ANdw3bYe) mHwrO.osx7Pl0E()).rjljd6i("[ListenersManager(%s)] Notifying %s registered listeners of new value=%s", this.eLbhX59K, Integer.valueOf(this.eszJ2B0a.size()), obj);
                if (Objects.equals(this.zDWsfFRp, obj)) {
                    ((ANdw3bYe) mHwrO.osx7Pl0E()).aXYSYCVY("[ListenersManager(%s)] Skipping notification for newValue=%s, it is the same as previously notified.", this.eLbhX59K, obj);
                    return;
                }
                this.zDWsfFRp = obj;
                ArrayList arrayList = new ArrayList(this.eszJ2B0a);
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    final Object obj2 = arrayList.get(i10);
                    this.aXYSYCVY.execute(new Runnable() { // from class: com.google.android.gms.internal.time.IMpOqqn
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.eszJ2B0a(obj2, obj);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this) {
            str = "ListenersManager{@" + System.identityHashCode(this) + " logId=" + ((CuakH3s9) this.eLbhX59K).aXYSYCVY() + ", listeners=" + this.eszJ2B0a.toString() + "}";
        }
        return str;
    }

    public final void zDWsfFRp(final Object obj) {
        synchronized (this) {
            try {
                this.eszJ2B0a.add(obj);
                final Object obj2 = this.zDWsfFRp;
                if (obj2 != null) {
                    this.aXYSYCVY.execute(new Runnable() { // from class: com.google.android.gms.internal.time.AliKj1I
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.eszJ2B0a(obj, obj2);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
