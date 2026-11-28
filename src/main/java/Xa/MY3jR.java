package Xa;

import java.util.concurrent.atomic.AtomicReference;
import p269io.reactivex.rxjava3.operators.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements LNd998w {
    public final AtomicReference njNibPNp = new AtomicReference();
    public final AtomicReference vo5p9AUA = new AtomicReference();

    /* JADX INFO: renamed from: Xa.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0232MY3jR extends AtomicReference {
        private static final long serialVersionUID = 2404266111789071508L;
        private Object value;

        public C0232MY3jR() {
        }

        public Object getAndNullValue() {
            Object objLpValue = lpValue();
            spValue(null);
            return objLpValue;
        }

        public Object lpValue() {
            return this.value;
        }

        public C0232MY3jR lvNext() {
            return (C0232MY3jR) get();
        }

        public void soNext(C0232MY3jR c0232MY3jR) {
            lazySet(c0232MY3jR);
        }

        public void spValue(Object obj) {
            this.value = obj;
        }

        public C0232MY3jR(Object obj) {
            spValue(obj);
        }
    }

    public MY3jR() {
        C0232MY3jR c0232MY3jR = new C0232MY3jR();
        zDWsfFRp(c0232MY3jR);
        ivfTYNl(c0232MY3jR);
    }

    public C0232MY3jR aXYSYCVY() {
        return (C0232MY3jR) this.vo5p9AUA.get();
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    public C0232MY3jR eLbhX59K() {
        return (C0232MY3jR) this.njNibPNp.get();
    }

    public C0232MY3jR eszJ2B0a() {
        return (C0232MY3jR) this.vo5p9AUA.get();
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean isEmpty() {
        return aXYSYCVY() == eLbhX59K();
    }

    public C0232MY3jR ivfTYNl(C0232MY3jR c0232MY3jR) {
        return (C0232MY3jR) this.njNibPNp.getAndSet(c0232MY3jR);
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        C0232MY3jR c0232MY3jR = new C0232MY3jR(obj);
        ivfTYNl(c0232MY3jR).soNext(c0232MY3jR);
        return true;
    }

    @Override // p269io.reactivex.rxjava3.operators.LNd998w, p269io.reactivex.rxjava3.operators.N1vNRFSd
    public Object poll() {
        C0232MY3jR c0232MY3jRLvNext;
        C0232MY3jR c0232MY3jREszJ2B0a = eszJ2B0a();
        C0232MY3jR c0232MY3jRLvNext2 = c0232MY3jREszJ2B0a.lvNext();
        if (c0232MY3jRLvNext2 != null) {
            Object andNullValue = c0232MY3jRLvNext2.getAndNullValue();
            zDWsfFRp(c0232MY3jRLvNext2);
            return andNullValue;
        }
        if (c0232MY3jREszJ2B0a == eLbhX59K()) {
            return null;
        }
        do {
            c0232MY3jRLvNext = c0232MY3jREszJ2B0a.lvNext();
        } while (c0232MY3jRLvNext == null);
        Object andNullValue2 = c0232MY3jRLvNext.getAndNullValue();
        zDWsfFRp(c0232MY3jRLvNext);
        return andNullValue2;
    }

    public void zDWsfFRp(C0232MY3jR c0232MY3jR) {
        this.vo5p9AUA.lazySet(c0232MY3jR);
    }
}
