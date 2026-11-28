package com.google.android.gms.internal.time;

import java.util.logging.Level;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HTDmd implements F2eIDhA8, JnxaAci {
    public static final String oZ7qYn = new String();
    public final long aXYSYCVY;
    public final Level eszJ2B0a;
    public HUx1xD eLbhX59K = null;
    public EfnyevO zDWsfFRp = null;
    public OTtpwH ivfTYNl = null;
    public Jgaqro osx7Pl0E = null;
    public Object[] dUI84 = null;

    public HTDmd(Level level, boolean z10, long j10) {
        C5n1dZn.eszJ2B0a(level, "level");
        this.eszJ2B0a = level;
        this.aXYSYCVY = j10;
    }

    @Override // com.google.android.gms.internal.time.F2eIDhA8
    public final void aXYSYCVY(String str, Object obj, Object obj2) {
        if (rJCQt16()) {
            qLLw0g(str, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.time.JnxaAci
    public final Level dUI84() {
        return this.eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.time.JnxaAci
    public final long eLbhX59K() {
        return this.aXYSYCVY;
    }

    @Override // com.google.android.gms.internal.time.F2eIDhA8
    public final void eszJ2B0a(String str) {
        if (rJCQt16()) {
            qLLw0g(oZ7qYn, str);
        }
    }

    @Override // com.google.android.gms.internal.time.JnxaAci
    public final XVd5q ivfTYNl() {
        HUx1xD hUx1xD = this.eLbhX59K;
        return hUx1xD != null ? hUx1xD : XVd5q.ivfTYNl();
    }

    public final void mTWLV(MkXy0K3 mkXy0K3, Object obj) {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new HUx1xD();
        }
        this.eLbhX59K.osx7Pl0E(mkXy0K3, obj);
    }

    @Override // com.google.android.gms.internal.time.JnxaAci
    public final Object oZ7qYn() {
        C5n1dZn.zDWsfFRp(this.osx7Pl0E == null, "cannot get literal argument if a template context exists");
        Object[] objArr = this.dUI84;
        if (objArr != null) {
            return objArr[0];
        }
        throw new IllegalStateException("cannot get literal argument before calling log()");
    }

    @Override // com.google.android.gms.internal.time.F2eIDhA8
    public final void osx7Pl0E(String str, Object obj) {
        if (rJCQt16()) {
            qLLw0g(str, obj);
        }
    }

    public abstract MF0hzK q1ORKN();

    public final void qLLw0g(String str, Object... objArr) {
        this.dUI84 = objArr;
        for (Object obj : objArr) {
        }
        if (str != oZ7qYn) {
            this.osx7Pl0E = new Jgaqro(q1ORKN(), str);
        }
        Kzoay5 kzoay5QLLw0g = Mxizm49z.qLLw0g();
        if (!kzoay5QLLw0g.ivfTYNl()) {
            XVd5q xVd5qIvfTYNl = ivfTYNl();
            MkXy0K3 mkXy0K3 = FtzTzIH2.oZ7qYn;
            Kzoay5 kzoay5 = (Kzoay5) xVd5qIvfTYNl.eLbhX59K(mkXy0K3);
            if (kzoay5 != null) {
                kzoay5QLLw0g = kzoay5QLLw0g.aXYSYCVY(kzoay5);
            }
            mTWLV(mkXy0K3, kzoay5QLLw0g);
        }
        zPJpxWz().zDWsfFRp(this);
    }

    public final boolean rJCQt16() {
        HUx1xD hUx1xD;
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = Mxizm49z.dUI84().eszJ2B0a(HTDmd.class, 1);
        }
        FOuNY fOuNYEszJ2B0a = this.zDWsfFRp;
        if (fOuNYEszJ2B0a != EfnyevO.eszJ2B0a) {
            HUx1xD hUx1xD2 = this.eLbhX59K;
            if (hUx1xD2 != null && hUx1xD2.eszJ2B0a() > 0) {
                C5n1dZn.eszJ2B0a(fOuNYEszJ2B0a, "logSiteKey");
                int iEszJ2B0a = hUx1xD2.eszJ2B0a();
                for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
                    if (FtzTzIH2.osx7Pl0E.equals(hUx1xD2.aXYSYCVY(i10))) {
                        fOuNYEszJ2B0a = DuA2vx.eszJ2B0a(fOuNYEszJ2B0a, hUx1xD2.zDWsfFRp(i10));
                    }
                }
            }
        } else {
            fOuNYEszJ2B0a = null;
        }
        boolean zYxejkub = yxejkub(fOuNYEszJ2B0a);
        OTtpwH oTtpwH = this.ivfTYNl;
        if (oTtpwH == null) {
            return zYxejkub;
        }
        int iEszJ2B0a2 = Sk4GIh.eszJ2B0a(oTtpwH, fOuNYEszJ2B0a, this.eLbhX59K);
        if (zYxejkub && iEszJ2B0a2 > 0 && (hUx1xD = this.eLbhX59K) != null) {
            hUx1xD.osx7Pl0E(FtzTzIH2.ivfTYNl, Integer.valueOf(iEszJ2B0a2));
        }
        return zYxejkub & (iEszJ2B0a2 >= 0);
    }

    @Override // com.google.android.gms.internal.time.F2eIDhA8
    public final void rjljd6i(String str, Object obj, Object obj2, Object obj3) {
        if (rJCQt16()) {
            qLLw0g("[ListenersManager(%s)] Notifying %s registered listeners of new value=%s", obj, obj2, obj3);
        }
    }

    @Override // com.google.android.gms.internal.time.JnxaAci
    public final boolean uTIfLNK0() {
        HUx1xD hUx1xD = this.eLbhX59K;
        return hUx1xD != null && Boolean.TRUE.equals(hUx1xD.eLbhX59K(FtzTzIH2.dUI84));
    }

    @Override // com.google.android.gms.internal.time.JnxaAci
    public final Object[] uYRSwDm() {
        C5n1dZn.zDWsfFRp(this.osx7Pl0E != null, "cannot get arguments unless a template context exists");
        Object[] objArr = this.dUI84;
        if (objArr != null) {
            return objArr;
        }
        throw new IllegalStateException("cannot get arguments before calling log()");
    }

    public boolean yxejkub(FOuNY fOuNY) {
        HUx1xD hUx1xD = this.eLbhX59K;
        if (hUx1xD != null) {
            if (fOuNY != null) {
                OTtpwH oTtpwHAXYSYCVY = OTtpwH.aXYSYCVY(OTtpwH.aXYSYCVY(ANa7XE.eLbhX59K(hUx1xD, fOuNY, this.aXYSYCVY), MCUSO.eLbhX59K(this.eLbhX59K, fOuNY)), Xad7syi.eLbhX59K(this.eLbhX59K, fOuNY));
                this.ivfTYNl = oTtpwHAXYSYCVY;
                if (oTtpwHAXYSYCVY == OTtpwH.eszJ2B0a) {
                    return false;
                }
            }
            HUx1xD hUx1xD2 = this.eLbhX59K;
            MkXy0K3 mkXy0K3 = FtzTzIH2.rjljd6i;
            ArqY6z arqY6z = (ArqY6z) hUx1xD2.eLbhX59K(mkXy0K3);
            if (arqY6z != null) {
                HUx1xD hUx1xD3 = this.eLbhX59K;
                if (hUx1xD3 != null) {
                    hUx1xD3.dUI84(mkXy0K3);
                }
                XVd5q xVd5qIvfTYNl = ivfTYNl();
                MkXy0K3 mkXy0K4 = FtzTzIH2.eszJ2B0a;
                mTWLV(mkXy0K4, new MNBnd((Throwable) xVd5qIvfTYNl.eLbhX59K(mkXy0K4), arqY6z, Qx6rZux1.eszJ2B0a(HTDmd.class, arqY6z.zza(), 1)));
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.time.JnxaAci
    public final EfnyevO zDWsfFRp() {
        EfnyevO efnyevO = this.zDWsfFRp;
        if (efnyevO != null) {
            return efnyevO;
        }
        throw new IllegalStateException("cannot request log site information prior to postProcess()");
    }

    public abstract Ctz0A zPJpxWz();

    @Override // com.google.android.gms.internal.time.JnxaAci
    public final Jgaqro zzh() {
        return this.osx7Pl0E;
    }
}
