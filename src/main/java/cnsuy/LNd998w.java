package cnsuy;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l1vhbl.W7Cnq5;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends N1vNRFSd {
    public long aXYSYCVY;
    public long[] eLbhX59K;
    public long[] zDWsfFRp;

    public LNd998w() {
        super(new W7Cnq5());
        this.aXYSYCVY = -9223372036854775807L;
        this.eLbhX59K = new long[0];
        this.zDWsfFRp = new long[0];
    }

    public static Boolean dUI84(ZKBAd zKBAd) {
        return Boolean.valueOf(zKBAd.jdF33N() == 1);
    }

    public static Object oZ7qYn(ZKBAd zKBAd, int i10) {
        if (i10 == 0) {
            return zPJpxWz(zKBAd);
        }
        if (i10 == 1) {
            return dUI84(zKBAd);
        }
        if (i10 == 2) {
            return uYRSwDm(zKBAd);
        }
        if (i10 == 3) {
            return q1ORKN(zKBAd);
        }
        if (i10 == 8) {
            return qLLw0g(zKBAd);
        }
        if (i10 == 10) {
            return uTIfLNK0(zKBAd);
        }
        if (i10 != 11) {
            return null;
        }
        return rjljd6i(zKBAd);
    }

    public static HashMap q1ORKN(ZKBAd zKBAd) {
        HashMap map = new HashMap();
        while (true) {
            String strUYRSwDm = uYRSwDm(zKBAd);
            int iYxejkub = yxejkub(zKBAd);
            if (iYxejkub == 9) {
                return map;
            }
            Object objOZ7qYn = oZ7qYn(zKBAd, iYxejkub);
            if (objOZ7qYn != null) {
                map.put(strUYRSwDm, objOZ7qYn);
            }
        }
    }

    public static HashMap qLLw0g(ZKBAd zKBAd) {
        int iEgsKh = zKBAd.egsKh();
        HashMap map = new HashMap(iEgsKh);
        for (int i10 = 0; i10 < iEgsKh; i10++) {
            String strUYRSwDm = uYRSwDm(zKBAd);
            Object objOZ7qYn = oZ7qYn(zKBAd, yxejkub(zKBAd));
            if (objOZ7qYn != null) {
                map.put(strUYRSwDm, objOZ7qYn);
            }
        }
        return map;
    }

    public static Date rjljd6i(ZKBAd zKBAd) {
        Date date = new Date((long) zPJpxWz(zKBAd).doubleValue());
        zKBAd.sVizei(2);
        return date;
    }

    public static ArrayList uTIfLNK0(ZKBAd zKBAd) {
        int iEgsKh = zKBAd.egsKh();
        ArrayList arrayList = new ArrayList(iEgsKh);
        for (int i10 = 0; i10 < iEgsKh; i10++) {
            Object objOZ7qYn = oZ7qYn(zKBAd, yxejkub(zKBAd));
            if (objOZ7qYn != null) {
                arrayList.add(objOZ7qYn);
            }
        }
        return arrayList;
    }

    public static String uYRSwDm(ZKBAd zKBAd) {
        int iD3penA = zKBAd.d3penA();
        int iIvfTYNl = zKBAd.ivfTYNl();
        zKBAd.sVizei(iD3penA);
        return new String(zKBAd.zDWsfFRp(), iIvfTYNl, iD3penA);
    }

    public static int yxejkub(ZKBAd zKBAd) {
        return zKBAd.jdF33N();
    }

    public static Double zPJpxWz(ZKBAd zKBAd) {
        return Double.valueOf(Double.longBitsToDouble(zKBAd.sMxPLer()));
    }

    @Override // cnsuy.N1vNRFSd
    public boolean aXYSYCVY(ZKBAd zKBAd) {
        return true;
    }

    @Override // cnsuy.N1vNRFSd
    public boolean eLbhX59K(ZKBAd zKBAd, long j10) {
        if (yxejkub(zKBAd) != 2 || !"onMetaData".equals(uYRSwDm(zKBAd)) || zKBAd.eszJ2B0a() == 0 || yxejkub(zKBAd) != 8) {
            return false;
        }
        HashMap mapQLLw0g = qLLw0g(zKBAd);
        Object obj = mapQLLw0g.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.aXYSYCVY = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapQLLw0g.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.eLbhX59K = new long[size];
                this.zDWsfFRp = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.eLbhX59K = new long[0];
                        this.zDWsfFRp = new long[0];
                        break;
                    }
                    this.eLbhX59K[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.zDWsfFRp[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long[] ivfTYNl() {
        return this.zDWsfFRp;
    }

    public long[] osx7Pl0E() {
        return this.eLbhX59K;
    }

    public long zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
