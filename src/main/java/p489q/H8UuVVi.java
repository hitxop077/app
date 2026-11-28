package p489q;

import Q.AAnYcst;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class H8UuVVi implements AAnYcst {
    public volatile Set aXYSYCVY = null;
    public volatile Set eszJ2B0a = Collections.newSetFromMap(new ConcurrentHashMap());

    public H8UuVVi(Collection collection) {
        this.eszJ2B0a.addAll(collection);
    }

    public static H8UuVVi aXYSYCVY(Collection collection) {
        return new H8UuVVi((Set) collection);
    }

    @Override // Q.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.aXYSYCVY == null) {
            synchronized (this) {
                try {
                    if (this.aXYSYCVY == null) {
                        this.aXYSYCVY = Collections.newSetFromMap(new ConcurrentHashMap());
                        zDWsfFRp();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableSet(this.aXYSYCVY);
    }

    public synchronized void eszJ2B0a(AAnYcst aAnYcst) {
        try {
            if (this.aXYSYCVY == null) {
                this.eszJ2B0a.add(aAnYcst);
            } else {
                this.aXYSYCVY.add(aAnYcst.get());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void zDWsfFRp() {
        try {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                this.aXYSYCVY.add(((AAnYcst) it2.next()).get());
            }
            this.eszJ2B0a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
