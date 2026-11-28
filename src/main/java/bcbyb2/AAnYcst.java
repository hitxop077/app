package bcbyb2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public int aXYSYCVY;
    public Boolean eLbhX59K;
    public String eszJ2B0a;
    public Long ivfTYNl;
    public Long osx7Pl0E;
    public Boolean zDWsfFRp;

    public AAnYcst(String str, int i10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
    }

    public static Boolean aXYSYCVY(double d10, com.google.android.gms.internal.measurement.TYys0Y tYys0Y) {
        try {
            return oZ7qYn(new BigDecimal(d10), tYys0Y, Math.ulp(d10));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean dUI84(String str, com.google.android.gms.internal.measurement.LoLNhIF loLNhIF, O4dWSEah o4dWSEah) {
        List list;
        f5zilcb.VVpVRy.uTIfLNK0(loLNhIF);
        if (str == null || !loLNhIF.sgXstV() || loLNhIF.jdF33N() == com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst aAnYcstJdF33N = loLNhIF.jdF33N();
        com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst aAnYcst = com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst.IN_LIST;
        if (aAnYcstJdF33N == aAnYcst) {
            if (loLNhIF.zPJpxWz() == 0) {
                return null;
            }
        } else if (!loLNhIF.myMyVU()) {
            return null;
        }
        com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst aAnYcstJdF33N2 = loLNhIF.jdF33N();
        boolean zD3penA = loLNhIF.d3penA();
        String strZ3luKc = (zD3penA || aAnYcstJdF33N2 == com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst.REGEXP || aAnYcstJdF33N2 == aAnYcst) ? loLNhIF.z3luKc() : loLNhIF.z3luKc().toUpperCase(Locale.ENGLISH);
        if (loLNhIF.zPJpxWz() == 0) {
            list = null;
        } else {
            List listCeTXybVl = loLNhIF.ceTXybVl();
            if (!zD3penA) {
                ArrayList arrayList = new ArrayList(listCeTXybVl.size());
                Iterator it2 = listCeTXybVl.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((String) it2.next()).toUpperCase(Locale.ENGLISH));
                }
                listCeTXybVl = Collections.unmodifiableList(arrayList);
            }
            list = listCeTXybVl;
        }
        return osx7Pl0E(str, aAnYcstJdF33N2, zD3penA, strZ3luKc, list, aAnYcstJdF33N2 == com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst.REGEXP ? strZ3luKc : null, o4dWSEah);
    }

    public static Boolean eLbhX59K(long j10, com.google.android.gms.internal.measurement.TYys0Y tYys0Y) {
        try {
            return oZ7qYn(new BigDecimal(j10), tYys0Y, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean ivfTYNl(String str, com.google.android.gms.internal.measurement.TYys0Y tYys0Y) {
        if (!A7mylo.baBvqf(str)) {
            return null;
        }
        try {
            return oZ7qYn(new BigDecimal(str), tYys0Y, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean oZ7qYn(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.TYys0Y tYys0Y, double d10) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        f5zilcb.VVpVRy.uTIfLNK0(tYys0Y);
        if (tYys0Y.myMyVU() && tYys0Y.jdF33N() != com.google.android.gms.internal.measurement.TYys0Y.AAnYcst.UNKNOWN_COMPARISON_TYPE) {
            com.google.android.gms.internal.measurement.TYys0Y.AAnYcst aAnYcstJdF33N = tYys0Y.jdF33N();
            com.google.android.gms.internal.measurement.TYys0Y.AAnYcst aAnYcst = com.google.android.gms.internal.measurement.TYys0Y.AAnYcst.BETWEEN;
            if (aAnYcstJdF33N == aAnYcst) {
                if (!tYys0Y.sVizei() || !tYys0Y.aNB31q()) {
                    return null;
                }
            } else if (!tYys0Y.sgXstV()) {
                return null;
            }
            com.google.android.gms.internal.measurement.TYys0Y.AAnYcst aAnYcstJdF33N2 = tYys0Y.jdF33N();
            if (tYys0Y.jdF33N() == aAnYcst) {
                if (A7mylo.baBvqf(tYys0Y.d3penA()) && A7mylo.baBvqf(tYys0Y.ceTXybVl())) {
                    try {
                        BigDecimal bigDecimal5 = new BigDecimal(tYys0Y.d3penA());
                        bigDecimal4 = new BigDecimal(tYys0Y.ceTXybVl());
                        bigDecimal3 = bigDecimal5;
                        bigDecimal2 = null;
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!A7mylo.baBvqf(tYys0Y.z3luKc())) {
                return null;
            }
            try {
                bigDecimal2 = new BigDecimal(tYys0Y.z3luKc());
                bigDecimal3 = null;
                bigDecimal4 = null;
            } catch (NumberFormatException unused2) {
            }
            if (aAnYcstJdF33N2 == aAnYcst) {
                if (bigDecimal3 == null) {
                    return null;
                }
            } else if (bigDecimal2 != null) {
            }
            int i10 = F913YR.aXYSYCVY[aAnYcstJdF33N2.ordinal()];
            boolean z10 = false;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4 || bigDecimal3 == null) {
                            return null;
                        }
                        if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                            z10 = true;
                        }
                        return Boolean.valueOf(z10);
                    }
                    if (bigDecimal2 != null) {
                        if (d10 == 0.0d) {
                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                        }
                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d10).multiply(new BigDecimal(2)))) < 0) {
                            z10 = true;
                        }
                        return Boolean.valueOf(z10);
                    }
                } else if (bigDecimal2 != null) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
            } else if (bigDecimal2 != null) {
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
            }
        }
        return null;
    }

    public static Boolean osx7Pl0E(String str, com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst aAnYcst, boolean z10, String str2, List list, String str3, O4dWSEah o4dWSEah) {
        if (str == null) {
            return null;
        }
        if (aAnYcst == com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst.IN_LIST) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z10 && aAnYcst != com.google.android.gms.internal.measurement.LoLNhIF.AAnYcst.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (F913YR.eszJ2B0a[aAnYcst.ordinal()]) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, z10 ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (o4dWSEah != null) {
                        o4dWSEah.d3penA().aXYSYCVY("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    public static Boolean zDWsfFRp(Boolean bool, boolean z10) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z10);
    }

    public abstract int eszJ2B0a();

    public abstract boolean rjljd6i();

    public abstract boolean zPJpxWz();
}
