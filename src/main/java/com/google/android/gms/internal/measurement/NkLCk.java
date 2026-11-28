package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NkLCk {
    public static int aXYSYCVY(ZSCv5 zSCv5) {
        int iRjljd6i = rjljd6i(zSCv5.eLbhX59K("runtime.counter").eLbhX59K().doubleValue() + 1.0d);
        if (iRjljd6i > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        zSCv5.oZ7qYn("runtime.counter", new Lx1jI(Double.valueOf(iRjljd6i)));
        return iRjljd6i;
    }

    public static void dUI84(String str, int i10, List list) {
        if (list.size() != i10) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    public static AL02fFI eLbhX59K(String str) {
        AL02fFI aL02fFIZza = (str == null || str.isEmpty()) ? null : AL02fFI.zza(Integer.parseInt(str));
        if (aL02fFIZza != null) {
            return aL02fFIZza;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static double eszJ2B0a(double d10) {
        if (Double.isNaN(d10)) {
            return 0.0d;
        }
        if (Double.isInfinite(d10) || d10 == 0.0d || d10 == -0.0d) {
            return d10;
        }
        return ((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10));
    }

    public static Map ivfTYNl(NUIvmoc nUIvmoc) {
        HashMap map = new HashMap();
        for (String str : nUIvmoc.osx7Pl0E()) {
            Object objZDWsfFRp = zDWsfFRp(nUIvmoc.dUI84(str));
            if (objZDWsfFRp != null) {
                map.put(str, objZDWsfFRp);
            }
        }
        return map;
    }

    public static boolean oZ7qYn(O5Z56VT6 o5z56vt6, O5Z56VT6 o5z56vt7) {
        if (!o5z56vt6.getClass().equals(o5z56vt7.getClass())) {
            return false;
        }
        if ((o5z56vt6 instanceof RkdvoZ) || (o5z56vt6 instanceof Gyx10a)) {
            return true;
        }
        if (o5z56vt6 instanceof Lx1jI) {
            if (Double.isNaN(o5z56vt6.eLbhX59K().doubleValue()) || Double.isNaN(o5z56vt7.eLbhX59K().doubleValue())) {
                return false;
            }
            return o5z56vt6.eLbhX59K().equals(o5z56vt7.eLbhX59K());
        }
        if (o5z56vt6 instanceof JmXmcSi) {
            return o5z56vt6.zDWsfFRp().equals(o5z56vt7.zDWsfFRp());
        }
        if (o5z56vt6 instanceof GU39Hcg) {
            return o5z56vt6.aXYSYCVY().equals(o5z56vt7.aXYSYCVY());
        }
        return o5z56vt6 == o5z56vt7;
    }

    public static void osx7Pl0E(AL02fFI aL02fFI, int i10, List list) {
        dUI84(aL02fFI.name(), i10, list);
    }

    public static boolean q1ORKN(O5Z56VT6 o5z56vt6) {
        if (o5z56vt6 == null) {
            return false;
        }
        Double dELbhX59K = o5z56vt6.eLbhX59K();
        return !dELbhX59K.isNaN() && dELbhX59K.doubleValue() >= 0.0d && dELbhX59K.equals(Double.valueOf(Math.floor(dELbhX59K.doubleValue())));
    }

    public static void qLLw0g(String str, int i10, List list) {
        if (list.size() < i10) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    public static int rjljd6i(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10) || d10 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10))) % 4.294967296E9d);
    }

    public static long uTIfLNK0(double d10) {
        return ((long) rjljd6i(d10)) & 4294967295L;
    }

    public static void uYRSwDm(String str, int i10, List list) {
        if (list.size() > i10) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    public static Object zDWsfFRp(O5Z56VT6 o5z56vt6) {
        if (O5Z56VT6.rJCQt16.equals(o5z56vt6)) {
            return null;
        }
        if (O5Z56VT6.mTWLV.equals(o5z56vt6)) {
            return "";
        }
        if (o5z56vt6 instanceof NUIvmoc) {
            return ivfTYNl((NUIvmoc) o5z56vt6);
        }
        if (!(o5z56vt6 instanceof W7Cnq5)) {
            return !o5z56vt6.eLbhX59K().isNaN() ? o5z56vt6.eLbhX59K() : o5z56vt6.zDWsfFRp();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((W7Cnq5) o5z56vt6).iterator();
        while (it2.hasNext()) {
            Object objZDWsfFRp = zDWsfFRp((O5Z56VT6) it2.next());
            if (objZDWsfFRp != null) {
                arrayList.add(objZDWsfFRp);
            }
        }
        return arrayList;
    }

    public static void zPJpxWz(AL02fFI aL02fFI, int i10, List list) {
        qLLw0g(aL02fFI.name(), i10, list);
    }
}
