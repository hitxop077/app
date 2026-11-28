package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LV4CzgpJ implements Sk4GIh {
    public final AtomicReference aXYSYCVY;
    public final Object eszJ2B0a = new Object();
    public int eLbhX59K = 0;
    public boolean zDWsfFRp = false;
    public final Map ivfTYNl = new HashMap();
    public final CopyOnWriteArraySet osx7Pl0E = new CopyOnWriteArraySet();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Runnable {
        public static final Object pz7TsV = new Object();
        public final Executor njNibPNp;
        public final Sk4GIh.MY3jR vo5p9AUA;
        public final AtomicReference zYD7SXW6;
        public final AtomicBoolean gmzPK = new AtomicBoolean(true);
        public Object xINpNt2d = pz7TsV;
        public int fdmP9GD = -1;
        public boolean vskcqLTQ = false;

        public AAnYcst(AtomicReference atomicReference, Executor executor, Sk4GIh.MY3jR mY3jR) {
            this.zYD7SXW6 = atomicReference;
            this.njNibPNp = executor;
            this.vo5p9AUA = mY3jR;
        }

        public void aXYSYCVY(int i10) {
            synchronized (this) {
                try {
                    if (this.gmzPK.get()) {
                        if (i10 <= this.fdmP9GD) {
                            return;
                        }
                        this.fdmP9GD = i10;
                        if (this.vskcqLTQ) {
                            return;
                        }
                        this.vskcqLTQ = true;
                        try {
                            this.njNibPNp.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.vskcqLTQ = false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void eszJ2B0a() {
            this.gmzPK.set(false);
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.gmzPK.get()) {
                        this.vskcqLTQ = false;
                        return;
                    }
                    Object obj = this.zYD7SXW6.get();
                    int i10 = this.fdmP9GD;
                    while (true) {
                        if (!Objects.equals(this.xINpNt2d, obj)) {
                            this.xINpNt2d = obj;
                            if (obj instanceof MY3jR) {
                                this.vo5p9AUA.onError(((MY3jR) obj).eszJ2B0a());
                            } else {
                                this.vo5p9AUA.eszJ2B0a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.fdmP9GD || !this.gmzPK.get()) {
                                    break;
                                    break;
                                } else {
                                    obj = this.zYD7SXW6.get();
                                    i10 = this.fdmP9GD;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    this.vskcqLTQ = false;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class MY3jR {
        public static MY3jR aXYSYCVY(Throwable th2) {
            return new U080F(th2);
        }

        public abstract Throwable eszJ2B0a();
    }

    public LV4CzgpJ(Object obj, boolean z10) {
        if (!z10) {
            this.aXYSYCVY = new AtomicReference(obj);
        } else {
            wodoxfe.HicDZW.aXYSYCVY(obj instanceof Throwable, "Initial errors must be Throwable");
            this.aXYSYCVY = new AtomicReference(MY3jR.aXYSYCVY((Throwable) obj));
        }
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public kh5243.N1vNRFSd aXYSYCVY() {
        Object obj = this.aXYSYCVY.get();
        return obj instanceof MY3jR ? z4yzqcs.SFMiYa.uYRSwDm(((MY3jR) obj).eszJ2B0a()) : z4yzqcs.SFMiYa.mTWLV(obj);
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public void eLbhX59K(Executor executor, Sk4GIh.MY3jR mY3jR) {
        AAnYcst aAnYcst;
        synchronized (this.eszJ2B0a) {
            eszJ2B0a(mY3jR);
            aAnYcst = new AAnYcst(this.aXYSYCVY, executor, mY3jR);
            this.ivfTYNl.put(mY3jR, aAnYcst);
            this.osx7Pl0E.add(aAnYcst);
        }
        aAnYcst.aXYSYCVY(0);
    }

    public final void eszJ2B0a(Sk4GIh.MY3jR mY3jR) {
        AAnYcst aAnYcst = (AAnYcst) this.ivfTYNl.remove(mY3jR);
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
            this.osx7Pl0E.remove(aAnYcst);
        }
    }

    public void ivfTYNl(Object obj) {
        osx7Pl0E(obj);
    }

    public final void osx7Pl0E(Object obj) {
        Iterator it2;
        int i10;
        synchronized (this.eszJ2B0a) {
            try {
                if (Objects.equals(this.aXYSYCVY.getAndSet(obj), obj)) {
                    return;
                }
                int i11 = this.eLbhX59K + 1;
                this.eLbhX59K = i11;
                if (this.zDWsfFRp) {
                    return;
                }
                this.zDWsfFRp = true;
                Iterator it3 = this.osx7Pl0E.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        ((AAnYcst) it3.next()).aXYSYCVY(i11);
                    } else {
                        synchronized (this.eszJ2B0a) {
                            try {
                                if (this.eLbhX59K == i11) {
                                    this.zDWsfFRp = false;
                                    return;
                                } else {
                                    it2 = this.osx7Pl0E.iterator();
                                    i10 = this.eLbhX59K;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        it3 = it2;
                        i11 = i10;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // androidx.camera.core.impl.Sk4GIh
    public void zDWsfFRp(Sk4GIh.MY3jR mY3jR) {
        synchronized (this.eszJ2B0a) {
            eszJ2B0a(mY3jR);
        }
    }
}
