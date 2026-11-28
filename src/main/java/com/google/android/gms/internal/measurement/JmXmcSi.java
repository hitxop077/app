package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi implements O5Z56VT6, Iterable {
    public final String njNibPNp;

    public JmXmcSi(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.njNibPNp = str;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Boolean aXYSYCVY() {
        return Boolean.valueOf(!this.njNibPNp.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Double eLbhX59K() {
        if (this.njNibPNp.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.njNibPNp);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JmXmcSi) {
            return this.njNibPNp.equals(((JmXmcSi) obj).njNibPNp);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 eszJ2B0a() {
        return new JmXmcSi(this.njNibPNp);
    }

    public final int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new XR9Xco(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        String str2;
        String str3;
        String str4;
        double d10;
        byte b10;
        int i10;
        JmXmcSi jmXmcSi;
        int i11;
        int i12;
        ZSCv5 zSCv6;
        String strZDWsfFRp;
        String str5 = "hasOwnProperty";
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                throw new IllegalArgumentException(String.format("%s is not a String function", str));
            }
        }
        str.getClass();
        String str6 = "toString";
        switch (str.hashCode()) {
            case -1789698943:
                str5 = str5;
                str3 = "charAt";
                str6 = str6;
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                b10 = str.equals(str5) ? (byte) 0 : (byte) -1;
                break;
            case -1776922004:
                str3 = "charAt";
                str6 = str6;
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                if (str.equals(str6)) {
                    str5 = str5;
                    b10 = 1;
                } else {
                    b10 = -1;
                    str5 = str5;
                }
                break;
            case -1464939364:
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                if (str.equals(str4)) {
                    str5 = str5;
                    b10 = 2;
                } else {
                    b10 = -1;
                    str5 = str5;
                }
                d10 = 0.0d;
                break;
            case -1361633751:
                str3 = "charAt";
                if (str.equals(str3)) {
                    str5 = str5;
                    str4 = "toLocaleLowerCase";
                    b10 = 3;
                } else {
                    b10 = -1;
                    str4 = "toLocaleLowerCase";
                }
                d10 = 0.0d;
                break;
            case -1354795244:
                b10 = !str.equals("concat") ? (byte) -1 : (byte) 4;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case -1137582698:
                b10 = !str.equals("toLowerCase") ? (byte) -1 : (byte) 5;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case -906336856:
                b10 = !str.equals("search") ? (byte) -1 : (byte) 6;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case -726908483:
                b10 = !str.equals("toLocaleUpperCase") ? (byte) -1 : (byte) 7;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case -467511597:
                b10 = !str.equals("lastIndexOf") ? (byte) -1 : (byte) 8;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case -399551817:
                b10 = !str.equals("toUpperCase") ? (byte) -1 : (byte) 9;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case 3568674:
                b10 = !str.equals(str2) ? (byte) -1 : (byte) 10;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case 103668165:
                b10 = !str.equals("match") ? (byte) -1 : (byte) 11;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case 109526418:
                b10 = !str.equals("slice") ? (byte) -1 : (byte) 12;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case 109648666:
                b10 = !str.equals("split") ? (byte) -1 : (byte) 13;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case 530542161:
                b10 = !str.equals("substring") ? (byte) -1 : (byte) 14;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case 1094496948:
                b10 = !str.equals("replace") ? (byte) -1 : (byte) 15;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            case 1943291465:
                b10 = !str.equals("indexOf") ? (byte) -1 : (byte) 16;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
            default:
                b10 = -1;
                str3 = "charAt";
                str4 = "toLocaleLowerCase";
                d10 = 0.0d;
                break;
        }
        switch (b10) {
            case 0:
                NkLCk.dUI84(str5, 1, list);
                String str7 = this.njNibPNp;
                O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if ("length".equals(o5z56vt6AXYSYCVY.zDWsfFRp())) {
                    return O5Z56VT6.n84TFkA9;
                }
                double dDoubleValue = o5z56vt6AXYSYCVY.eLbhX59K().doubleValue();
                return (dDoubleValue != Math.floor(dDoubleValue) || (i10 = (int) dDoubleValue) < 0 || i10 >= str7.length()) ? O5Z56VT6.bsO5Vo : O5Z56VT6.n84TFkA9;
            case 1:
                NkLCk.dUI84(str6, 0, list);
                return this;
            case 2:
                NkLCk.dUI84(str4, 0, list);
                return new JmXmcSi(this.njNibPNp.toLowerCase());
            case 3:
                NkLCk.uYRSwDm(str3, 1, list);
                int iEszJ2B0a = !list.isEmpty() ? (int) NkLCk.eszJ2B0a(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()) : 0;
                String str8 = this.njNibPNp;
                return (iEszJ2B0a < 0 || iEszJ2B0a >= str8.length()) ? O5Z56VT6.sMxPLer : new JmXmcSi(String.valueOf(str8.charAt(iEszJ2B0a)));
            case 4:
                jmXmcSi = this;
                if (!list.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder(jmXmcSi.njNibPNp);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        sb2.append(zSCv5.aXYSYCVY((O5Z56VT6) list.get(i13)).zDWsfFRp());
                    }
                    return new JmXmcSi(sb2.toString());
                }
                return jmXmcSi;
            case 5:
                NkLCk.dUI84("toLowerCase", 0, list);
                return new JmXmcSi(this.njNibPNp.toLowerCase(Locale.ENGLISH));
            case 6:
                NkLCk.uYRSwDm("search", 1, list);
                Matcher matcher = Pattern.compile(!list.isEmpty() ? zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp() : O5Z56VT6.mTWLV.zDWsfFRp()).matcher(this.njNibPNp);
                return matcher.find() ? new Lx1jI(Double.valueOf(matcher.start())) : new Lx1jI(Double.valueOf(-1.0d));
            case 7:
                NkLCk.dUI84("toLocaleUpperCase", 0, list);
                return new JmXmcSi(this.njNibPNp.toUpperCase());
            case 8:
                NkLCk.uYRSwDm("lastIndexOf", 2, list);
                String str9 = this.njNibPNp;
                String strZDWsfFRp2 = list.size() <= 0 ? O5Z56VT6.mTWLV.zDWsfFRp() : zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp();
                double dDoubleValue2 = list.size() < 2 ? Double.NaN : zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue();
                return new Lx1jI(Double.valueOf(str9.lastIndexOf(strZDWsfFRp2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : NkLCk.eszJ2B0a(dDoubleValue2)))));
            case 9:
                NkLCk.dUI84("toUpperCase", 0, list);
                return new JmXmcSi(this.njNibPNp.toUpperCase(Locale.ENGLISH));
            case 10:
                NkLCk.dUI84("toUpperCase", 0, list);
                return new JmXmcSi(this.njNibPNp.trim());
            case 11:
                NkLCk.uYRSwDm("match", 1, list);
                Matcher matcher2 = Pattern.compile(list.size() <= 0 ? "" : zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp()).matcher(this.njNibPNp);
                return matcher2.find() ? new W7Cnq5(new JmXmcSi(matcher2.group())) : O5Z56VT6.rJCQt16;
            case 12:
                NkLCk.uYRSwDm("slice", 2, list);
                String str10 = this.njNibPNp;
                double dEszJ2B0a = NkLCk.eszJ2B0a(!list.isEmpty() ? zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue() : d10);
                int iMax = (int) (dEszJ2B0a < d10 ? Math.max(((double) str10.length()) + dEszJ2B0a, d10) : Math.min(dEszJ2B0a, str10.length()));
                double dEszJ2B0a2 = NkLCk.eszJ2B0a(list.size() > 1 ? zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue() : str10.length());
                return new JmXmcSi(str10.substring(iMax, Math.max(0, ((int) (dEszJ2B0a2 < 0.0d ? Math.max(((double) str10.length()) + dEszJ2B0a2, 0.0d) : Math.min(dEszJ2B0a2, str10.length()))) - iMax) + iMax));
            case 13:
                NkLCk.uYRSwDm("split", 2, list);
                String str11 = this.njNibPNp;
                if (str11.length() == 0) {
                    return new W7Cnq5(this);
                }
                ArrayList arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    String strZDWsfFRp3 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp();
                    long jUTIfLNK0 = list.size() > 1 ? NkLCk.uTIfLNK0(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()) : 2147483647L;
                    if (jUTIfLNK0 == 0) {
                        return new W7Cnq5();
                    }
                    String[] strArrSplit = str11.split(Pattern.quote(strZDWsfFRp3), ((int) jUTIfLNK0) + 1);
                    int length = strArrSplit.length;
                    if (!strZDWsfFRp3.isEmpty() || strArrSplit.length <= 0) {
                        i11 = 0;
                    } else {
                        boolean zIsEmpty = strArrSplit[0].isEmpty();
                        i11 = zIsEmpty;
                        if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                            length = strArrSplit.length - 1;
                            i11 = zIsEmpty;
                        }
                    }
                    if (strArrSplit.length > jUTIfLNK0) {
                        length--;
                    }
                    while (i11 < length) {
                        arrayList.add(new JmXmcSi(strArrSplit[i11]));
                        i11++;
                    }
                }
                return new W7Cnq5(arrayList);
            case 14:
                NkLCk.uYRSwDm("substring", 2, list);
                String str12 = this.njNibPNp;
                int iEszJ2B0a2 = !list.isEmpty() ? (int) NkLCk.eszJ2B0a(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()) : 0;
                int iEszJ2B0a3 = list.size() > 1 ? (int) NkLCk.eszJ2B0a(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()) : str12.length();
                int iMin = Math.min(Math.max(iEszJ2B0a2, 0), str12.length());
                int iMin2 = Math.min(Math.max(iEszJ2B0a3, 0), str12.length());
                return new JmXmcSi(str12.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
            case 15:
                jmXmcSi = this;
                NkLCk.uYRSwDm("replace", 2, list);
                O5Z56VT6 o5z56vt6Osx7Pl0E = O5Z56VT6.mTWLV;
                String strZDWsfFRp4 = o5z56vt6Osx7Pl0E.zDWsfFRp();
                if (!list.isEmpty()) {
                    strZDWsfFRp4 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp();
                    if (list.size() > 1) {
                        o5z56vt6Osx7Pl0E = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                    }
                }
                String str13 = jmXmcSi.njNibPNp;
                int iIndexOf = str13.indexOf(strZDWsfFRp4);
                if (iIndexOf >= 0) {
                    if (o5z56vt6Osx7Pl0E instanceof SFMiYa) {
                        i12 = 0;
                        o5z56vt6Osx7Pl0E = ((SFMiYa) o5z56vt6Osx7Pl0E).osx7Pl0E(zSCv5, Arrays.asList(new JmXmcSi(strZDWsfFRp4), new Lx1jI(Double.valueOf(iIndexOf)), jmXmcSi));
                    } else {
                        i12 = 0;
                    }
                    return new JmXmcSi(str13.substring(i12, iIndexOf) + o5z56vt6Osx7Pl0E.zDWsfFRp() + str13.substring(iIndexOf + strZDWsfFRp4.length()));
                }
                return jmXmcSi;
            case 16:
                NkLCk.uYRSwDm("indexOf", 2, list);
                String str14 = this.njNibPNp;
                if (list.size() <= 0) {
                    strZDWsfFRp = O5Z56VT6.mTWLV.zDWsfFRp();
                    zSCv6 = zSCv5;
                } else {
                    zSCv6 = zSCv5;
                    strZDWsfFRp = zSCv6.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp();
                }
                return new Lx1jI(Double.valueOf(str14.indexOf(strZDWsfFRp, (int) NkLCk.eszJ2B0a(list.size() < 2 ? d10 : zSCv6.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()))));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final String toString() {
        return "\"" + this.njNibPNp + "\"";
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final String zDWsfFRp() {
        return this.njNibPNp;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Iterator zzh() {
        return new H8UuVVi(this);
    }
}
