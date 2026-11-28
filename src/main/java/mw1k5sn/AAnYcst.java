package mw1k5sn;

import androidx.compose.ui.text.platform.AXWzg4r;
import androidx.compose.ui.text.platform.O5Z56VT6;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst {
    public final HashMap aXYSYCVY;
    public int dUI84;
    public final LinkedHashSet eLbhX59K;
    public final AXWzg4r eszJ2B0a = O5Z56VT6.eszJ2B0a();
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int rjljd6i;
    public int zDWsfFRp;
    public int zPJpxWz;

    public AAnYcst(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.ivfTYNl = i10;
        this.aXYSYCVY = new HashMap(0, 0.75f);
        this.eLbhX59K = new LinkedHashSet();
    }

    public Object aXYSYCVY(Object obj) {
        return null;
    }

    public final int dUI84(Object obj, Object obj2) {
        int iRjljd6i = rjljd6i(obj, obj2);
        if (iRjljd6i >= 0) {
            return iRjljd6i;
        }
        throw new IllegalStateException(("Negative size: " + obj + '=' + obj2).toString());
    }

    public final Object ivfTYNl(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (this.eszJ2B0a) {
            try {
                this.osx7Pl0E++;
                this.zDWsfFRp = oZ7qYn() + dUI84(obj, obj2);
                objPut = this.aXYSYCVY.put(obj, obj2);
                if (objPut != null) {
                    this.zDWsfFRp = oZ7qYn() - dUI84(obj, objPut);
                }
                if (this.eLbhX59K.contains(obj)) {
                    this.eLbhX59K.remove(obj);
                }
                this.eLbhX59K.add(obj);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objPut != null) {
            eLbhX59K(false, obj, objPut, obj2);
        }
        zPJpxWz(this.ivfTYNl);
        return objPut;
    }

    public final int oZ7qYn() {
        int i10;
        synchronized (this.eszJ2B0a) {
            i10 = this.zDWsfFRp;
        }
        return i10;
    }

    public final Object osx7Pl0E(Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (this.eszJ2B0a) {
            try {
                objRemove = this.aXYSYCVY.remove(obj);
                this.eLbhX59K.remove(obj);
                if (objRemove != null) {
                    this.zDWsfFRp = oZ7qYn() - dUI84(obj, objRemove);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objRemove != null) {
            eLbhX59K(false, obj, objRemove, null);
        }
        return objRemove;
    }

    public int rjljd6i(Object obj, Object obj2) {
        return 1;
    }

    public String toString() {
        String str;
        synchronized (this.eszJ2B0a) {
            try {
                int i10 = this.rjljd6i;
                int i11 = this.zPJpxWz + i10;
                str = "LruCache[maxSize=" + this.ivfTYNl + ",hits=" + this.rjljd6i + ",misses=" + this.zPJpxWz + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public final Object zDWsfFRp(Object obj) {
        synchronized (this.eszJ2B0a) {
            Object obj2 = this.aXYSYCVY.get(obj);
            if (obj2 != null) {
                this.eLbhX59K.remove(obj);
                this.eLbhX59K.add(obj);
                this.rjljd6i++;
                return obj2;
            }
            this.zPJpxWz++;
            Object objAXYSYCVY = aXYSYCVY(obj);
            if (objAXYSYCVY == null) {
                return null;
            }
            synchronized (this.eszJ2B0a) {
                try {
                    this.dUI84++;
                    Object objPut = this.aXYSYCVY.put(obj, objAXYSYCVY);
                    this.eLbhX59K.remove(obj);
                    this.eLbhX59K.add(obj);
                    if (objPut != null) {
                        this.aXYSYCVY.put(obj, objPut);
                        obj2 = objPut;
                    } else {
                        this.zDWsfFRp = oZ7qYn() + dUI84(obj, objAXYSYCVY);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (obj2 != null) {
                eLbhX59K(false, obj, objAXYSYCVY, obj2);
                return obj2;
            }
            zPJpxWz(this.ivfTYNl);
            return objAXYSYCVY;
        }
    }

    public void zPJpxWz(int i10) {
        Object objFirst;
        Object obj;
        while (true) {
            synchronized (this.eszJ2B0a) {
                try {
                    if (oZ7qYn() >= 0 && (!this.aXYSYCVY.isEmpty() || oZ7qYn() == 0)) {
                        if (this.aXYSYCVY.isEmpty() != this.eLbhX59K.isEmpty()) {
                            break;
                        }
                        if (oZ7qYn() <= i10 || this.aXYSYCVY.isEmpty()) {
                            objFirst = null;
                            obj = null;
                        } else {
                            objFirst = CollectionsKt.first(this.eLbhX59K);
                            obj = this.aXYSYCVY.get(objFirst);
                            if (obj == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            TypeIntrinsics.asMutableMap(this.aXYSYCVY).remove(objFirst);
                            TypeIntrinsics.asMutableCollection(this.eLbhX59K).remove(objFirst);
                            int iOZ7qYn = oZ7qYn();
                            Intrinsics.checkNotNull(objFirst);
                            Intrinsics.checkNotNull(obj);
                            this.zDWsfFRp = iOZ7qYn - dUI84(objFirst, obj);
                            this.oZ7qYn++;
                        }
                        Unit unit = Unit.INSTANCE;
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objFirst == null && obj == null) {
                return;
            }
            Intrinsics.checkNotNull(objFirst);
            Intrinsics.checkNotNull(obj);
            eLbhX59K(true, objFirst, obj, null);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public void eLbhX59K(boolean z10, Object obj, Object obj2, Object obj3) {
    }
}
