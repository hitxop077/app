package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I {
    public ZSCv5 aXYSYCVY;
    public LNd998w eLbhX59K;
    public final FgkUs1 eszJ2B0a;
    public final AAnYcst zDWsfFRp;

    public AliKj1I() {
        this(new FgkUs1());
    }

    public final void aXYSYCVY(BlcPEwBI blcPEwBI) throws Db8eU7XV {
        SFMiYa sFMiYa;
        try {
            this.aXYSYCVY = this.eszJ2B0a.aXYSYCVY.zDWsfFRp();
            if (this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, (QxefRTf2[]) blcPEwBI.fk0tr().toArray(new QxefRTf2[0])) instanceof Bv3FS) {
                throw new IllegalStateException("Program loading failed");
            }
            for (UUkLID uUkLID : blcPEwBI.jdF33N().fk0tr()) {
                List listFk0tr = uUkLID.fk0tr();
                String strGA0EO = uUkLID.gA0EO();
                Iterator it2 = listFk0tr.iterator();
                while (it2.hasNext()) {
                    O5Z56VT6 o5z56vt6EszJ2B0a = this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, (QxefRTf2) it2.next());
                    if (!(o5z56vt6EszJ2B0a instanceof NUIvmoc)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    ZSCv5 zSCv5 = this.aXYSYCVY;
                    if (zSCv5.dUI84(strGA0EO)) {
                        O5Z56VT6 o5z56vt6ELbhX59K = zSCv5.eLbhX59K(strGA0EO);
                        if (!(o5z56vt6ELbhX59K instanceof SFMiYa)) {
                            throw new IllegalStateException("Invalid function name: " + strGA0EO);
                        }
                        sFMiYa = (SFMiYa) o5z56vt6ELbhX59K;
                    } else {
                        sFMiYa = null;
                    }
                    if (sFMiYa == null) {
                        throw new IllegalStateException("Rule function is undefined: " + strGA0EO);
                    }
                    sFMiYa.osx7Pl0E(this.aXYSYCVY, Collections.singletonList(o5z56vt6EszJ2B0a));
                }
            }
        } catch (Throwable th2) {
            throw new Db8eU7XV(th2);
        }
    }

    public final boolean dUI84() {
        return !this.eLbhX59K.zDWsfFRp().equals(this.eLbhX59K.eszJ2B0a());
    }

    public final void eLbhX59K(String str, Callable callable) {
        this.eszJ2B0a.aXYSYCVY(str, callable);
    }

    public final LNd998w eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final /* synthetic */ SFMiYa ivfTYNl() {
        return new UnFfHj(this.zDWsfFRp);
    }

    public final boolean osx7Pl0E() {
        return !this.eLbhX59K.osx7Pl0E().isEmpty();
    }

    public final boolean zDWsfFRp(N1vNRFSd n1vNRFSd) {
        try {
            this.eLbhX59K.aXYSYCVY(n1vNRFSd);
            this.eszJ2B0a.eLbhX59K.oZ7qYn("runtime.counter", new Lx1jI(Double.valueOf(0.0d)));
            this.zDWsfFRp.aXYSYCVY(this.aXYSYCVY.zDWsfFRp(), this.eLbhX59K);
            return dUI84() || osx7Pl0E();
        } catch (Throwable th2) {
            throw new Db8eU7XV(th2);
        }
    }

    public AliKj1I(FgkUs1 fgkUs1) {
        this.eszJ2B0a = fgkUs1;
        this.aXYSYCVY = fgkUs1.aXYSYCVY.zDWsfFRp();
        this.eLbhX59K = new LNd998w();
        this.zDWsfFRp = new AAnYcst();
        fgkUs1.aXYSYCVY("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.MY3jR
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.njNibPNp.ivfTYNl();
            }
        });
        fgkUs1.aXYSYCVY("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.IGmZk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new JdrFMi(this.njNibPNp.eLbhX59K);
            }
        });
    }
}
