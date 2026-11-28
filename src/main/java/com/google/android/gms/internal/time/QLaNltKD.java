package com.google.android.gms.internal.time;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QLaNltKD implements cuinv0ii.AAnYcst {
    public final H8UuVVi eszJ2B0a;

    public QLaNltKD(H8UuVVi h8UuVVi) {
        Objects.requireNonNull(h8UuVVi);
        this.eszJ2B0a = h8UuVVi;
    }

    public static long[] eLbhX59K(List list, long j10) {
        char c10;
        long jELbhX59K = 0;
        long[] jArr = new long[2];
        if (list.isEmpty()) {
            // fill-array-data instruction
            jArr[0] = 0;
            jArr[1] = 0;
            return jArr;
        }
        jArr[0] = 0;
        char c11 = 1;
        jArr[1] = 0;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzm zzmVar = (zzm) it2.next();
            if (Math.abs(jELbhX59K) >= Math.abs(j10)) {
                break;
            }
            long jQLLw0g = zzmVar.qLLw0g().qLLw0g();
            if (Math.abs(jELbhX59K) < Math.abs(jQLLw0g)) {
                if (Math.abs(jQLLw0g) >= Math.abs(j10)) {
                    break;
                }
                jELbhX59K = jQLLw0g;
            }
            long jQLLw0g2 = zzmVar.q1ORKN().qLLw0g();
            long jQLLw0g3 = zzmVar.yxejkub().qLLw0g();
            long jQLLw0g4 = zzmVar.egsKh().qLLw0g();
            long jEszJ2B0a = ZnYtB8l.eszJ2B0a(jELbhX59K, jQLLw0g4);
            if (Math.abs(jEszJ2B0a) > Math.abs(j10)) {
                c10 = c11;
                jELbhX59K = ZnYtB8l.eLbhX59K(j10, jELbhX59K);
                double d10 = jELbhX59K / jQLLw0g4;
                jArr[0] = jArr[0] + ((long) ((int) (jQLLw0g2 * d10)));
                jArr[c10] = jArr[c10] + ((long) ((int) (jQLLw0g3 * d10)));
            } else {
                c10 = c11;
                jArr[0] = jArr[0] + jQLLw0g2;
                jArr[c10] = jArr[c10] + jQLLw0g3;
                jELbhX59K = jEszJ2B0a;
            }
            it2 = it2;
            c11 = c10;
        }
        return jArr;
    }

    @Override // cuinv0ii.AAnYcst
    public final cuinv0ii.MY3jR aXYSYCVY() {
        return zDWsfFRp(this.eszJ2B0a.eszJ2B0a().aXYSYCVY().aXYSYCVY());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || QLaNltKD.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.eszJ2B0a, ((QLaNltKD) obj).eszJ2B0a);
    }

    @Override // cuinv0ii.AAnYcst
    public final cfjx7a8d.AAnYcst eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public final int hashCode() {
        return Objects.hash(this.eszJ2B0a);
    }

    public final String toString() {
        return "TimeSignalAdapter{internalTimeSignal=" + String.valueOf(this.eszJ2B0a) + "}";
    }

    public final cuinv0ii.MY3jR zDWsfFRp(cfjx7a8d.AAnYcst aAnYcst) {
        long[] jArrELbhX59K;
        cfjx7a8d.AAnYcst aAnYcstEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        long jZDWsfFRp = aAnYcstEszJ2B0a.zDWsfFRp(aAnYcst);
        long jEszJ2B0a = ZnYtB8l.eszJ2B0a(this.eszJ2B0a.eLbhX59K().qLLw0g(), jZDWsfFRp);
        if (jZDWsfFRp > 0) {
            jArrELbhX59K = eLbhX59K(this.eszJ2B0a.zDWsfFRp(), jZDWsfFRp);
        } else {
            jArrELbhX59K = jZDWsfFRp < 0 ? eLbhX59K(this.eszJ2B0a.ivfTYNl(), jZDWsfFRp) : new long[]{0, 0};
        }
        long j10 = jArrELbhX59K[0];
        long j11 = jArrELbhX59K[1];
        long jEszJ2B0a2 = ZnYtB8l.eszJ2B0a(jEszJ2B0a, j10);
        Long lEszJ2B0a = aAnYcstEszJ2B0a.eszJ2B0a(aAnYcst);
        return new cuinv0ii.MY3jR(this, jEszJ2B0a2, lEszJ2B0a != null ? Long.valueOf(ZnYtB8l.eszJ2B0a(ZnYtB8l.eszJ2B0a(lEszJ2B0a.longValue(), this.eszJ2B0a.aXYSYCVY().qLLw0g()), j11)) : null, aAnYcst);
    }
}
