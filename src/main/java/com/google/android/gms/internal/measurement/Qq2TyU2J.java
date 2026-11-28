package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Qq2TyU2J {
    public static W7Cnq5 aXYSYCVY(W7Cnq5 w7Cnq5, ZSCv5 zSCv5, SFMiYa sFMiYa, Boolean bool, Boolean bool2) {
        W7Cnq5 w7Cnq6 = new W7Cnq5();
        Iterator itCeTXybVl = w7Cnq5.ceTXybVl();
        while (itCeTXybVl.hasNext()) {
            int iIntValue = ((Integer) itCeTXybVl.next()).intValue();
            if (w7Cnq5.egsKh(iIntValue)) {
                O5Z56VT6 o5z56vt6Osx7Pl0E = sFMiYa.osx7Pl0E(zSCv5, Arrays.asList(w7Cnq5.mTWLV(iIntValue), new Lx1jI(Double.valueOf(iIntValue)), w7Cnq5));
                if (o5z56vt6Osx7Pl0E.aXYSYCVY().equals(bool)) {
                    break;
                }
                if (bool2 == null || o5z56vt6Osx7Pl0E.aXYSYCVY().equals(bool2)) {
                    w7Cnq6.fk0tr(iIntValue, o5z56vt6Osx7Pl0E);
                }
            }
        }
        return w7Cnq6;
    }

    public static O5Z56VT6 eLbhX59K(W7Cnq5 w7Cnq5, ZSCv5 zSCv5, List list, boolean z10) {
        O5Z56VT6 o5z56vt6Osx7Pl0E;
        NkLCk.qLLw0g("reduce", 1, list);
        NkLCk.uYRSwDm("reduce", 2, list);
        O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
        if (!(o5z56vt6AXYSYCVY instanceof SFMiYa)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            o5z56vt6Osx7Pl0E = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
            if (o5z56vt6Osx7Pl0E instanceof Bv3FS) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (w7Cnq5.eImdmIyv() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            o5z56vt6Osx7Pl0E = null;
        }
        SFMiYa sFMiYa = (SFMiYa) o5z56vt6AXYSYCVY;
        int iEImdmIyv = w7Cnq5.eImdmIyv();
        int i10 = z10 ? 0 : iEImdmIyv - 1;
        int i11 = z10 ? iEImdmIyv - 1 : 0;
        int i12 = z10 ? 1 : -1;
        if (o5z56vt6Osx7Pl0E == null) {
            o5z56vt6Osx7Pl0E = w7Cnq5.mTWLV(i10);
            i10 += i12;
        }
        while ((i11 - i10) * i12 >= 0) {
            if (w7Cnq5.egsKh(i10)) {
                o5z56vt6Osx7Pl0E = sFMiYa.osx7Pl0E(zSCv5, Arrays.asList(o5z56vt6Osx7Pl0E, w7Cnq5.mTWLV(i10), new Lx1jI(Double.valueOf(i10)), w7Cnq5));
                if (o5z56vt6Osx7Pl0E instanceof Bv3FS) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i10 += i12;
            } else {
                i10 += i12;
            }
        }
        return o5z56vt6Osx7Pl0E;
    }

    public static W7Cnq5 eszJ2B0a(W7Cnq5 w7Cnq5, ZSCv5 zSCv5, SFMiYa sFMiYa) {
        return aXYSYCVY(w7Cnq5, zSCv5, sFMiYa, null, null);
    }

    public static O5Z56VT6 zDWsfFRp(String str, W7Cnq5 w7Cnq5, ZSCv5 zSCv5, List list) {
        String str2;
        byte b10;
        double d10;
        String strZDWsfFRp;
        SFMiYa sFMiYa;
        ZSCv5 zSCv6;
        Double d11;
        double dEszJ2B0a;
        str.getClass();
        Double dValueOf = Double.valueOf(-1.0d);
        switch (str.hashCode()) {
            case -1776922004:
                str2 = "toString";
                b10 = str.equals(str2) ? (byte) 0 : (byte) -1;
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str2 = "toString";
                    b10 = 1;
                } else {
                    str2 = "toString";
                }
                break;
            case -1274492040:
                if (str.equals(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE)) {
                    b10 = 2;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    str2 = "toString";
                    b10 = 3;
                } else {
                    str2 = "toString";
                }
                break;
            case -895859076:
                if (str.equals("splice")) {
                    b10 = 4;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    b10 = 5;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b10 = 6;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    b10 = 7;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 107868:
                if (str.equals(Item.CTA_URL_TYPE_MAP)) {
                    b10 = 8;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 111185:
                if (str.equals("pop")) {
                    b10 = 9;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    b10 = 10;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    b10 = 11;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3536116:
                if (str.equals("some")) {
                    b10 = 12;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3536286:
                if (str.equals(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_SORT_VALUE)) {
                    b10 = 13;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 96891675:
                if (str.equals("every")) {
                    b10 = 14;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 109407362:
                if (str.equals("shift")) {
                    b10 = 15;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b10 = 16;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    b10 = 17;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    b10 = 18;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b10 = 19;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            default:
                str2 = "toString";
                break;
        }
        switch (b10) {
            case 0:
                NkLCk.dUI84(str2, 0, list);
                return new JmXmcSi(w7Cnq5.toString());
            case 1:
                W7Cnq5 w7Cnq6 = (W7Cnq5) w7Cnq5.eszJ2B0a();
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) it2.next());
                        if (o5z56vt6AXYSYCVY instanceof Bv3FS) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        int iEImdmIyv = w7Cnq6.eImdmIyv();
                        if (o5z56vt6AXYSYCVY instanceof W7Cnq5) {
                            W7Cnq5 w7Cnq7 = (W7Cnq5) o5z56vt6AXYSYCVY;
                            Iterator itCeTXybVl = w7Cnq7.ceTXybVl();
                            while (itCeTXybVl.hasNext()) {
                                Integer num = (Integer) itCeTXybVl.next();
                                w7Cnq6.fk0tr(num.intValue() + iEImdmIyv, w7Cnq7.mTWLV(num.intValue()));
                            }
                        } else {
                            w7Cnq6.fk0tr(iEImdmIyv, o5z56vt6AXYSYCVY);
                        }
                    }
                }
                return w7Cnq6;
            case 2:
                NkLCk.dUI84(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (!(o5z56vt6AXYSYCVY2 instanceof AXWzg4r)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (w7Cnq5.yxejkub() == 0) {
                    return new W7Cnq5();
                }
                W7Cnq5 w7Cnq8 = (W7Cnq5) w7Cnq5.eszJ2B0a();
                W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY(w7Cnq5, zSCv5, (AXWzg4r) o5z56vt6AXYSYCVY2, null, Boolean.TRUE);
                W7Cnq5 w7Cnq9 = new W7Cnq5();
                Iterator itCeTXybVl2 = w7Cnq5AXYSYCVY.ceTXybVl();
                while (itCeTXybVl2.hasNext()) {
                    w7Cnq9.c1pvtY(w7Cnq8.mTWLV(((Integer) itCeTXybVl2.next()).intValue()));
                }
                return w7Cnq9;
            case 3:
                return eLbhX59K(w7Cnq5, zSCv5, list, true);
            case 4:
                if (list.isEmpty()) {
                    return new W7Cnq5();
                }
                int iEszJ2B0a = (int) NkLCk.eszJ2B0a(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue());
                if (iEszJ2B0a < 0) {
                    iEszJ2B0a = Math.max(0, iEszJ2B0a + w7Cnq5.eImdmIyv());
                } else if (iEszJ2B0a > w7Cnq5.eImdmIyv()) {
                    iEszJ2B0a = w7Cnq5.eImdmIyv();
                }
                int iEImdmIyv2 = w7Cnq5.eImdmIyv();
                W7Cnq5 w7Cnq10 = new W7Cnq5();
                if (list.size() > 1) {
                    int iMax = Math.max(0, (int) NkLCk.eszJ2B0a(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()));
                    if (iMax > 0) {
                        for (int i10 = iEszJ2B0a; i10 < Math.min(iEImdmIyv2, iEszJ2B0a + iMax); i10++) {
                            w7Cnq10.c1pvtY(w7Cnq5.mTWLV(iEszJ2B0a));
                            w7Cnq5.wtGiK9b(iEszJ2B0a);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i11 = 2; i11 < list.size(); i11++) {
                            O5Z56VT6 o5z56vt6AXYSYCVY3 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(i11));
                            if (o5z56vt6AXYSYCVY3 instanceof Bv3FS) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            w7Cnq5.sMxPLer((iEszJ2B0a + i11) - 2, o5z56vt6AXYSYCVY3);
                        }
                    }
                } else {
                    while (iEszJ2B0a < iEImdmIyv2) {
                        w7Cnq10.c1pvtY(w7Cnq5.mTWLV(iEszJ2B0a));
                        w7Cnq5.fk0tr(iEszJ2B0a, null);
                        iEszJ2B0a++;
                    }
                }
                return w7Cnq10;
            case 5:
                NkLCk.dUI84("forEach", 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY4 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (!(o5z56vt6AXYSYCVY4 instanceof AXWzg4r)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (w7Cnq5.yxejkub() == 0) {
                    return O5Z56VT6.mTWLV;
                }
                eszJ2B0a(w7Cnq5, zSCv5, (AXWzg4r) o5z56vt6AXYSYCVY4);
                return O5Z56VT6.mTWLV;
            case 6:
                NkLCk.uYRSwDm("lastIndexOf", 2, list);
                O5Z56VT6 o5z56vt6AXYSYCVY5 = O5Z56VT6.mTWLV;
                if (!list.isEmpty()) {
                    o5z56vt6AXYSYCVY5 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                }
                double dEImdmIyv = w7Cnq5.eImdmIyv() - 1;
                if (list.size() > 1) {
                    O5Z56VT6 o5z56vt6AXYSYCVY6 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                    dEImdmIyv = Double.isNaN(o5z56vt6AXYSYCVY6.eLbhX59K().doubleValue()) ? w7Cnq5.eImdmIyv() - 1 : NkLCk.eszJ2B0a(o5z56vt6AXYSYCVY6.eLbhX59K().doubleValue());
                    d10 = 0.0d;
                    if (dEImdmIyv < 0.0d) {
                        dEImdmIyv += (double) w7Cnq5.eImdmIyv();
                    }
                } else {
                    d10 = 0.0d;
                }
                if (dEImdmIyv < d10) {
                    return new Lx1jI(dValueOf);
                }
                for (int iMin = (int) Math.min(w7Cnq5.eImdmIyv(), dEImdmIyv); iMin >= 0; iMin--) {
                    if (w7Cnq5.egsKh(iMin) && NkLCk.oZ7qYn(w7Cnq5.mTWLV(iMin), o5z56vt6AXYSYCVY5)) {
                        return new Lx1jI(Double.valueOf(iMin));
                    }
                }
                return new Lx1jI(dValueOf);
            case 7:
                if (!list.isEmpty()) {
                    W7Cnq5 w7Cnq11 = new W7Cnq5();
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        O5Z56VT6 o5z56vt6AXYSYCVY7 = zSCv5.aXYSYCVY((O5Z56VT6) it3.next());
                        if (o5z56vt6AXYSYCVY7 instanceof Bv3FS) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        w7Cnq11.c1pvtY(o5z56vt6AXYSYCVY7);
                    }
                    int iEImdmIyv3 = w7Cnq11.eImdmIyv();
                    Iterator itCeTXybVl3 = w7Cnq5.ceTXybVl();
                    while (itCeTXybVl3.hasNext()) {
                        Integer num2 = (Integer) itCeTXybVl3.next();
                        w7Cnq11.fk0tr(num2.intValue() + iEImdmIyv3, w7Cnq5.mTWLV(num2.intValue()));
                    }
                    w7Cnq5.myMyVU();
                    Iterator itCeTXybVl4 = w7Cnq11.ceTXybVl();
                    while (itCeTXybVl4.hasNext()) {
                        Integer num3 = (Integer) itCeTXybVl4.next();
                        w7Cnq5.fk0tr(num3.intValue(), w7Cnq11.mTWLV(num3.intValue()));
                    }
                }
                return new Lx1jI(Double.valueOf(w7Cnq5.eImdmIyv()));
            case 8:
                NkLCk.dUI84(Item.CTA_URL_TYPE_MAP, 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY8 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (o5z56vt6AXYSYCVY8 instanceof AXWzg4r) {
                    return w7Cnq5.eImdmIyv() == 0 ? new W7Cnq5() : eszJ2B0a(w7Cnq5, zSCv5, (AXWzg4r) o5z56vt6AXYSYCVY8);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 9:
                NkLCk.dUI84("pop", 0, list);
                int iEImdmIyv4 = w7Cnq5.eImdmIyv();
                if (iEImdmIyv4 == 0) {
                    return O5Z56VT6.mTWLV;
                }
                int i12 = iEImdmIyv4 - 1;
                O5Z56VT6 o5z56vt6MTWLV = w7Cnq5.mTWLV(i12);
                w7Cnq5.wtGiK9b(i12);
                return o5z56vt6MTWLV;
            case 10:
                NkLCk.uYRSwDm("join", 1, list);
                if (w7Cnq5.eImdmIyv() == 0) {
                    return O5Z56VT6.sMxPLer;
                }
                if (list.isEmpty()) {
                    strZDWsfFRp = ",";
                } else {
                    O5Z56VT6 o5z56vt6AXYSYCVY9 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                    strZDWsfFRp = ((o5z56vt6AXYSYCVY9 instanceof Gyx10a) || (o5z56vt6AXYSYCVY9 instanceof RkdvoZ)) ? "" : o5z56vt6AXYSYCVY9.zDWsfFRp();
                }
                return new JmXmcSi(w7Cnq5.nyeBEo(strZDWsfFRp));
            case 11:
                if (!list.isEmpty()) {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        w7Cnq5.c1pvtY(zSCv5.aXYSYCVY((O5Z56VT6) it4.next()));
                    }
                }
                return new Lx1jI(Double.valueOf(w7Cnq5.eImdmIyv()));
            case 12:
                NkLCk.dUI84("some", 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY10 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (!(o5z56vt6AXYSYCVY10 instanceof SFMiYa)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (w7Cnq5.eImdmIyv() != 0) {
                    SFMiYa sFMiYa2 = (SFMiYa) o5z56vt6AXYSYCVY10;
                    Iterator itCeTXybVl5 = w7Cnq5.ceTXybVl();
                    while (itCeTXybVl5.hasNext()) {
                        int iIntValue = ((Integer) itCeTXybVl5.next()).intValue();
                        if (w7Cnq5.egsKh(iIntValue) && sFMiYa2.osx7Pl0E(zSCv5, Arrays.asList(w7Cnq5.mTWLV(iIntValue), new Lx1jI(Double.valueOf(iIntValue)), w7Cnq5)).aXYSYCVY().booleanValue()) {
                            return O5Z56VT6.n84TFkA9;
                        }
                    }
                }
                return O5Z56VT6.bsO5Vo;
            case 13:
                NkLCk.uYRSwDm(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_SORT_VALUE, 1, list);
                if (w7Cnq5.eImdmIyv() >= 2) {
                    List listD3penA = w7Cnq5.d3penA();
                    if (list.isEmpty()) {
                        sFMiYa = null;
                    } else {
                        O5Z56VT6 o5z56vt6AXYSYCVY11 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                        if (!(o5z56vt6AXYSYCVY11 instanceof SFMiYa)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        sFMiYa = (SFMiYa) o5z56vt6AXYSYCVY11;
                    }
                    Collections.sort(listD3penA, new I1KGSb0S(sFMiYa, zSCv5));
                    w7Cnq5.myMyVU();
                    Iterator it5 = listD3penA.iterator();
                    int i13 = 0;
                    while (it5.hasNext()) {
                        w7Cnq5.fk0tr(i13, (O5Z56VT6) it5.next());
                        i13++;
                    }
                }
                return w7Cnq5;
            case 14:
                NkLCk.dUI84("every", 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY12 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (o5z56vt6AXYSYCVY12 instanceof AXWzg4r) {
                    return (w7Cnq5.eImdmIyv() == 0 || aXYSYCVY(w7Cnq5, zSCv5, (AXWzg4r) o5z56vt6AXYSYCVY12, Boolean.FALSE, Boolean.TRUE).eImdmIyv() == w7Cnq5.eImdmIyv()) ? O5Z56VT6.n84TFkA9 : O5Z56VT6.bsO5Vo;
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 15:
                NkLCk.dUI84("shift", 0, list);
                if (w7Cnq5.eImdmIyv() == 0) {
                    return O5Z56VT6.mTWLV;
                }
                O5Z56VT6 o5z56vt6MTWLV2 = w7Cnq5.mTWLV(0);
                w7Cnq5.wtGiK9b(0);
                return o5z56vt6MTWLV2;
            case 16:
                NkLCk.uYRSwDm("slice", 2, list);
                if (list.isEmpty()) {
                    return w7Cnq5.eszJ2B0a();
                }
                double dEImdmIyv2 = w7Cnq5.eImdmIyv();
                double dEszJ2B0a2 = NkLCk.eszJ2B0a(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue());
                double dMax = dEszJ2B0a2 < 0.0d ? Math.max(dEszJ2B0a2 + dEImdmIyv2, 0.0d) : Math.min(dEszJ2B0a2, dEImdmIyv2);
                if (list.size() == 2) {
                    double dEszJ2B0a3 = NkLCk.eszJ2B0a(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue());
                    dEImdmIyv2 = dEszJ2B0a3 < 0.0d ? Math.max(dEImdmIyv2 + dEszJ2B0a3, 0.0d) : Math.min(dEImdmIyv2, dEszJ2B0a3);
                }
                W7Cnq5 w7Cnq12 = new W7Cnq5();
                for (int i14 = (int) dMax; i14 < dEImdmIyv2; i14++) {
                    w7Cnq12.c1pvtY(w7Cnq5.mTWLV(i14));
                }
                return w7Cnq12;
            case 17:
                return eLbhX59K(w7Cnq5, zSCv5, list, false);
            case 18:
                NkLCk.dUI84("reverse", 0, list);
                int iEImdmIyv5 = w7Cnq5.eImdmIyv();
                if (iEImdmIyv5 != 0) {
                    for (int i15 = 0; i15 < iEImdmIyv5 / 2; i15++) {
                        if (w7Cnq5.egsKh(i15)) {
                            O5Z56VT6 o5z56vt6MTWLV3 = w7Cnq5.mTWLV(i15);
                            w7Cnq5.fk0tr(i15, null);
                            int i16 = (iEImdmIyv5 - 1) - i15;
                            if (w7Cnq5.egsKh(i16)) {
                                w7Cnq5.fk0tr(i15, w7Cnq5.mTWLV(i16));
                            }
                            w7Cnq5.fk0tr(i16, o5z56vt6MTWLV3);
                        }
                    }
                }
                return w7Cnq5;
            case 19:
                NkLCk.uYRSwDm("indexOf", 2, list);
                O5Z56VT6 o5z56vt6AXYSYCVY13 = O5Z56VT6.mTWLV;
                if (list.isEmpty()) {
                    zSCv6 = zSCv5;
                } else {
                    zSCv6 = zSCv5;
                    o5z56vt6AXYSYCVY13 = zSCv6.aXYSYCVY((O5Z56VT6) list.get(0));
                }
                if (list.size() > 1) {
                    dEszJ2B0a = NkLCk.eszJ2B0a(zSCv6.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue());
                    if (dEszJ2B0a >= w7Cnq5.eImdmIyv()) {
                        return new Lx1jI(dValueOf);
                    }
                    d11 = dValueOf;
                    if (dEszJ2B0a < 0.0d) {
                        dEszJ2B0a += (double) w7Cnq5.eImdmIyv();
                    }
                } else {
                    d11 = dValueOf;
                    dEszJ2B0a = 0.0d;
                }
                Iterator itCeTXybVl6 = w7Cnq5.ceTXybVl();
                while (itCeTXybVl6.hasNext()) {
                    int iIntValue2 = ((Integer) itCeTXybVl6.next()).intValue();
                    double d12 = iIntValue2;
                    if (d12 >= dEszJ2B0a && NkLCk.oZ7qYn(w7Cnq5.mTWLV(iIntValue2), o5z56vt6AXYSYCVY13)) {
                        return new Lx1jI(Double.valueOf(d12));
                    }
                }
                return new Lx1jI(d11);
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }
}
