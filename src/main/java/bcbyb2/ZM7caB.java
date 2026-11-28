package bcbyb2;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.Rr0KE3Nx;
import com.google.android.gms.internal.measurement.TcuEr;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZM7caB extends GJMKnq {
    public Long dUI84;
    public Set ivfTYNl;
    public Long oZ7qYn;
    public Map osx7Pl0E;
    public String zDWsfFRp;

    public ZM7caB(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
    }

    private final void mK94T(List list) {
        if (list.isEmpty()) {
            return;
        }
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.google.android.gms.internal.measurement.C5n1dZn c5n1dZn = (com.google.android.gms.internal.measurement.C5n1dZn) it2.next();
            String strHOK23P5 = c5n1dZn.hOK23P5();
            Map mapPwNLHN6 = (Map) mY3jR.get(strHOK23P5);
            if (mapPwNLHN6 == null) {
                mapPwNLHN6 = yxejkub().pwNLHN6(this.zDWsfFRp, strHOK23P5);
                mY3jR.put(strHOK23P5, mapPwNLHN6);
            }
            for (Integer num : mapPwNLHN6.keySet()) {
                int iIntValue = num.intValue();
                if (this.ivfTYNl.contains(num)) {
                    dUI84().ceTXybVl().aXYSYCVY("Skipping failed audience ID", num);
                    break;
                }
                boolean zQLLw0g = true;
                for (com.google.android.gms.internal.measurement.EmRtIy emRtIy : (List) mapPwNLHN6.get(num)) {
                    if (dUI84().eTQUrp(2)) {
                        dUI84().ceTXybVl().zDWsfFRp("Evaluating filter. audience, filter, property", num, emRtIy.sgXstV() ? Integer.valueOf(emRtIy.zPJpxWz()) : null, ivfTYNl().dUI84(emRtIy.ceTXybVl()));
                        dUI84().ceTXybVl().aXYSYCVY("Filter definition", uTIfLNK0().d3penA(emRtIy));
                    }
                    if (!emRtIy.sgXstV() || emRtIy.zPJpxWz() > 256) {
                        dUI84().d3penA().eLbhX59K("Invalid property filter ID. appId, id", O4dWSEah.oyaOvpOs(this.zDWsfFRp), String.valueOf(emRtIy.sgXstV() ? Integer.valueOf(emRtIy.zPJpxWz()) : null));
                        zQLLw0g = false;
                        break;
                    }
                    N1vNRFSd n1vNRFSd = new N1vNRFSd(this, this.zDWsfFRp, iIntValue, emRtIy);
                    zQLLw0g = n1vNRFSd.qLLw0g(this.dUI84, this.oZ7qYn, c5n1dZn, nyeBEo(iIntValue, emRtIy.zPJpxWz()));
                    if (!zQLLw0g) {
                        this.ivfTYNl.add(num);
                        break;
                    }
                    sMxPLer(num).eLbhX59K(n1vNRFSd);
                }
                if (!zQLLw0g) {
                    this.ivfTYNl.add(num);
                }
            }
        }
    }

    private final List wtGiK9b() {
        ArrayList arrayList = new ArrayList();
        Set<Integer> setKeySet = this.osx7Pl0E.keySet();
        setKeySet.removeAll(this.ivfTYNl);
        for (Integer num : setKeySet) {
            int iIntValue = num.intValue();
            O9jrG2 o9jrG2 = (O9jrG2) this.osx7Pl0E.get(num);
            f5zilcb.VVpVRy.uTIfLNK0(o9jrG2);
            com.google.android.gms.internal.measurement.JWMyM jWMyMEszJ2B0a = o9jrG2.eszJ2B0a(iIntValue);
            arrayList.add(jWMyMEszJ2B0a);
            Bv3FS bv3FSYxejkub = yxejkub();
            String str = this.zDWsfFRp;
            com.google.android.gms.internal.measurement.TL9Sj tL9SjF4bPf = jWMyMEszJ2B0a.f4bPf();
            bv3FSYxejkub.rtsRj();
            bv3FSYxejkub.q1ORKN();
            f5zilcb.VVpVRy.dUI84(str);
            f5zilcb.VVpVRy.uTIfLNK0(tL9SjF4bPf);
            byte[] bArrRjljd6i = tL9SjF4bPf.rjljd6i();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", num);
            contentValues.put("current_results", bArrRjljd6i);
            try {
                if (bv3FSYxejkub.mK94T().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    bv3FSYxejkub.dUI84().gA0EO().aXYSYCVY("Failed to insert filter results (got -1). appId", O4dWSEah.oyaOvpOs(str));
                }
            } catch (SQLiteException e10) {
                bv3FSYxejkub.dUI84().gA0EO().eLbhX59K("Error storing filter results. appId", O4dWSEah.oyaOvpOs(str), e10);
            }
        }
        return arrayList;
    }

    @Override // bcbyb2.GJMKnq
    public final boolean bsO5Vo() {
        return false;
    }

    public final List c1pvtY(String str, List list, List list2, Long l10, Long l11) {
        return eImdmIyv(str, list, list2, l10, l11, false);
    }

    public final List eImdmIyv(String str, List list, List list2, Long l10, Long l11, boolean z10) {
        boolean z11;
        boolean z12;
        HashSet hashSet;
        Map map;
        List<com.google.android.gms.internal.measurement.XHtY1tQ> list3;
        boolean z13;
        HashSet hashSet2;
        Map map2;
        Iterator it2;
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.uTIfLNK0(list);
        f5zilcb.VVpVRy.uTIfLNK0(list2);
        this.zDWsfFRp = str;
        this.ivfTYNl = new HashSet();
        this.osx7Pl0E = new androidx.collection.MY3jR();
        this.dUI84 = l10;
        this.oZ7qYn = l11;
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z11 = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.Y1YjOjK6) it3.next()).hOK23P5())) {
                z11 = true;
                break;
            }
        }
        boolean z14 = Rr0KE3Nx.eszJ2B0a() && eLbhX59K().egsKh(this.zDWsfFRp, Qq2TyU2J.iQPti);
        boolean z15 = Rr0KE3Nx.eszJ2B0a() && eLbhX59K().egsKh(this.zDWsfFRp, Qq2TyU2J.yRhi0ouT);
        if (z11) {
            Bv3FS bv3FSYxejkub = yxejkub();
            String str2 = this.zDWsfFRp;
            bv3FSYxejkub.rtsRj();
            bv3FSYxejkub.q1ORKN();
            f5zilcb.VVpVRy.dUI84(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                bv3FSYxejkub.mK94T().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e10) {
                bv3FSYxejkub.dUI84().gA0EO().eLbhX59K("Error resetting session-scoped event counts. appId", O4dWSEah.oyaOvpOs(str2), e10);
            }
        }
        Map mapK85yoboL = Collections.EMPTY_MAP;
        if (z15 && z14) {
            mapK85yoboL = yxejkub().k85yoboL(this.zDWsfFRp);
        }
        Map mapJQ1un5PA = yxejkub().jQ1un5PA(this.zDWsfFRp);
        if (mapJQ1un5PA.isEmpty()) {
            z12 = true;
        } else {
            HashSet hashSet3 = new HashSet(mapJQ1un5PA.keySet());
            if (z11) {
                String str3 = this.zDWsfFRp;
                Map mapPjLCAo = yxejkub().pjLCAo(this.zDWsfFRp);
                f5zilcb.VVpVRy.dUI84(str3);
                f5zilcb.VVpVRy.uTIfLNK0(mapJQ1un5PA);
                androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
                if (!mapJQ1un5PA.isEmpty()) {
                    Iterator it4 = mapJQ1un5PA.keySet().iterator();
                    while (it4.hasNext()) {
                        Integer num = (Integer) it4.next();
                        num.intValue();
                        com.google.android.gms.internal.measurement.TL9Sj tL9Sj = (com.google.android.gms.internal.measurement.TL9Sj) mapJQ1un5PA.get(num);
                        List list4 = (List) mapPjLCAo.get(num);
                        if (list4 == null || list4.isEmpty()) {
                            hashSet2 = hashSet3;
                            map2 = mapPjLCAo;
                            it2 = it4;
                            mY3jR.put(num, tL9Sj);
                        } else {
                            hashSet2 = hashSet3;
                            List listYdGaB1bU = uTIfLNK0().ydGaB1bU(tL9Sj.yiLiUsMh(), list4);
                            if (listYdGaB1bU.isEmpty()) {
                                hashSet3 = hashSet2;
                            } else {
                                com.google.android.gms.internal.measurement.TL9Sj.MY3jR mY3jRBsO5Vo = ((com.google.android.gms.internal.measurement.TL9Sj.MY3jR) tL9Sj.bsO5Vo()).n84TFkA9().bsO5Vo(listYdGaB1bU);
                                mY3jRBsO5Vo.eImdmIyv().mK94T(uTIfLNK0().ydGaB1bU(tL9Sj.bzHsCEa(), list4));
                                ArrayList arrayList = new ArrayList();
                                for (com.google.android.gms.internal.measurement.GOAYge gOAYge : tL9Sj.hOK23P5()) {
                                    Map map3 = mapPjLCAo;
                                    Iterator it5 = it4;
                                    if (!list4.contains(Integer.valueOf(gOAYge.zPJpxWz()))) {
                                        arrayList.add(gOAYge);
                                    }
                                    mapPjLCAo = map3;
                                    it4 = it5;
                                }
                                map2 = mapPjLCAo;
                                it2 = it4;
                                mY3jRBsO5Vo.rtsRj().oyaOvpOs(arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.Qx6rZux1 qx6rZux1 : tL9Sj.gOqrBax()) {
                                    if (!list4.contains(Integer.valueOf(qx6rZux1.z3luKc()))) {
                                        arrayList2.add(qx6rZux1);
                                    }
                                }
                                mY3jRBsO5Vo.sMxPLer().c1pvtY(arrayList2);
                                mY3jR.put(num, (com.google.android.gms.internal.measurement.TL9Sj) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jRBsO5Vo.uYRSwDm()));
                            }
                        }
                        hashSet3 = hashSet2;
                        mapPjLCAo = map2;
                        it4 = it2;
                    }
                }
                hashSet = hashSet3;
                z12 = true;
                map = mY3jR;
            } else {
                hashSet = hashSet3;
                z12 = true;
                map = mapJQ1un5PA;
            }
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                Integer num2 = (Integer) it6.next();
                num2.intValue();
                com.google.android.gms.internal.measurement.TL9Sj tL9Sj2 = (com.google.android.gms.internal.measurement.TL9Sj) map.get(num2);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                com.google.android.gms.internal.measurement.TL9Sj tL9Sj3 = tL9Sj2;
                androidx.collection.MY3jR mY3jR2 = new androidx.collection.MY3jR();
                if (tL9Sj3 != null && tL9Sj3.zPJpxWz() != 0) {
                    Iterator it7 = tL9Sj3.hOK23P5().iterator();
                    while (it7.hasNext()) {
                        com.google.android.gms.internal.measurement.GOAYge gOAYge2 = (com.google.android.gms.internal.measurement.GOAYge) it7.next();
                        if (gOAYge2.f4bPf()) {
                            mY3jR2.put(Integer.valueOf(gOAYge2.zPJpxWz()), gOAYge2.d3penA() ? Long.valueOf(gOAYge2.fk0tr()) : null);
                        } else {
                            it7 = it7;
                        }
                        it7 = it7;
                        tL9Sj3 = tL9Sj3;
                    }
                }
                com.google.android.gms.internal.measurement.TL9Sj tL9Sj4 = tL9Sj3;
                androidx.collection.MY3jR mY3jR3 = new androidx.collection.MY3jR();
                if (tL9Sj4 != null && tL9Sj4.d3penA() != 0) {
                    Iterator it8 = tL9Sj4.gOqrBax().iterator();
                    while (it8.hasNext()) {
                        Iterator it9 = it8;
                        com.google.android.gms.internal.measurement.Qx6rZux1 qx6rZux2 = (com.google.android.gms.internal.measurement.Qx6rZux1) it8.next();
                        if (qx6rZux2.myMyVU() && qx6rZux2.zPJpxWz() > 0) {
                            mY3jR3.put(Integer.valueOf(qx6rZux2.z3luKc()), Long.valueOf(qx6rZux2.jdF33N(qx6rZux2.zPJpxWz() - 1)));
                        }
                        it8 = it9;
                        map = map;
                        it6 = it6;
                    }
                }
                Map map4 = map;
                Iterator it10 = it6;
                if (tL9Sj4 != null) {
                    int i10 = 0;
                    while (i10 < (tL9Sj4.sgXstV() << 6)) {
                        if (A7mylo.dhljW(tL9Sj4.bzHsCEa(), i10)) {
                            z13 = z14;
                            dUI84().ceTXybVl().eLbhX59K("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i10));
                            bitSet2.set(i10);
                            if (A7mylo.dhljW(tL9Sj4.yiLiUsMh(), i10)) {
                                bitSet.set(i10);
                            }
                            i10++;
                            z14 = z13;
                        } else {
                            z13 = z14;
                        }
                        mY3jR2.remove(Integer.valueOf(i10));
                        i10++;
                        z14 = z13;
                    }
                }
                boolean z16 = z14;
                com.google.android.gms.internal.measurement.TL9Sj tL9Sj5 = (com.google.android.gms.internal.measurement.TL9Sj) mapJQ1un5PA.get(num2);
                if (z15 && z16 && (list3 = (List) mapK85yoboL.get(num2)) != null && this.oZ7qYn != null && this.dUI84 != null) {
                    for (com.google.android.gms.internal.measurement.XHtY1tQ xHtY1tQ : list3) {
                        int iZ3luKc = xHtY1tQ.z3luKc();
                        Map map5 = mapK85yoboL;
                        long jLongValue = this.oZ7qYn.longValue() / 1000;
                        if (xHtY1tQ.aNB31q()) {
                            jLongValue = this.dUI84.longValue() / 1000;
                        }
                        if (mY3jR2.containsKey(Integer.valueOf(iZ3luKc))) {
                            mY3jR2.put(Integer.valueOf(iZ3luKc), Long.valueOf(jLongValue));
                        }
                        if (mY3jR3.containsKey(Integer.valueOf(iZ3luKc))) {
                            mY3jR3.put(Integer.valueOf(iZ3luKc), Long.valueOf(jLongValue));
                        }
                        mapK85yoboL = map5;
                    }
                }
                this.osx7Pl0E.put(num2, new O9jrG2(this, this.zDWsfFRp, tL9Sj5, bitSet, bitSet2, mY3jR2, mY3jR3));
                mapJQ1un5PA = mapJQ1un5PA;
                z14 = z16;
                mapK85yoboL = mapK85yoboL;
                map = map4;
                it6 = it10;
            }
        }
        if (!TcuEr.eszJ2B0a() || !eLbhX59K().egsKh(null, Qq2TyU2J.g6RGH0)) {
            eTQUrp(list, z12);
            mK94T(list2);
            return wtGiK9b();
        }
        eTQUrp(list, z10);
        if (z10) {
            return new ArrayList();
        }
        mK94T(list2);
        return wtGiK9b();
    }

    public final void eTQUrp(List list, boolean z10) {
        AliKj1I aliKj1I;
        XmPz73u xmPz73u;
        if (list.isEmpty()) {
            return;
        }
        XmPz73u xmPz73u2 = null;
        RxOSikXE rxOSikXE = new RxOSikXE(this);
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6 = (com.google.android.gms.internal.measurement.Y1YjOjK6) it2.next();
            com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6EszJ2B0a = rxOSikXE.eszJ2B0a(this.zDWsfFRp, y1YjOjK6);
            if (y1YjOjK6EszJ2B0a != null) {
                Bv3FS bv3FSYxejkub = yxejkub();
                String str = this.zDWsfFRp;
                String strHOK23P5 = y1YjOjK6EszJ2B0a.hOK23P5();
                AliKj1I aliKj1IPfHToxF = bv3FSYxejkub.pfHToxF(str, y1YjOjK6.hOK23P5());
                if (aliKj1IPfHToxF == null) {
                    bv3FSYxejkub.dUI84().d3penA().eLbhX59K("Event aggregate wasn't created during raw event logging. appId, event", O4dWSEah.oyaOvpOs(str), bv3FSYxejkub.ivfTYNl().eLbhX59K(strHOK23P5));
                    aliKj1I = new AliKj1I(str, y1YjOjK6.hOK23P5(), 1L, 1L, 1L, y1YjOjK6.sVizei(), 0L, null, null, null, null);
                } else {
                    aliKj1I = new AliKj1I(aliKj1IPfHToxF.eszJ2B0a, aliKj1IPfHToxF.aXYSYCVY, aliKj1IPfHToxF.eLbhX59K + 1, aliKj1IPfHToxF.zDWsfFRp + 1, aliKj1IPfHToxF.ivfTYNl + 1, aliKj1IPfHToxF.osx7Pl0E, aliKj1IPfHToxF.dUI84, aliKj1IPfHToxF.oZ7qYn, aliKj1IPfHToxF.rjljd6i, aliKj1IPfHToxF.zPJpxWz, aliKj1IPfHToxF.qLLw0g);
                }
                yxejkub().rrOpSI(aliKj1I);
                if (TcuEr.eszJ2B0a()) {
                    xmPz73u = null;
                    if (eLbhX59K().egsKh(null, Qq2TyU2J.g6RGH0) && z10) {
                        xmPz73u2 = null;
                        mY3jR = mY3jR;
                    }
                    rxOSikXE = rxOSikXE;
                } else {
                    xmPz73u = null;
                }
                long j10 = aliKj1I.eLbhX59K;
                String strHOK23P6 = y1YjOjK6EszJ2B0a.hOK23P5();
                androidx.collection.MY3jR mY3jR2 = mY3jR;
                Map mapOZuW0 = (Map) mY3jR2.get(strHOK23P6);
                if (mapOZuW0 == null) {
                    mapOZuW0 = yxejkub().oZuW0(this.zDWsfFRp, strHOK23P6);
                    mY3jR2.put(strHOK23P6, mapOZuW0);
                }
                for (Integer num : mapOZuW0.keySet()) {
                    int iIntValue = num.intValue();
                    if (this.ivfTYNl.contains(num)) {
                        dUI84().ceTXybVl().aXYSYCVY("Skipping failed audience ID", num);
                    } else {
                        boolean z11 = true;
                        for (com.google.android.gms.internal.measurement.XHtY1tQ xHtY1tQ : (List) mapOZuW0.get(num)) {
                            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, this.zDWsfFRp, iIntValue, xHtY1tQ);
                            boolean zQLLw0g = rfq3aa8.qLLw0g(this.dUI84, this.oZ7qYn, y1YjOjK6EszJ2B0a, j10, aliKj1I, nyeBEo(iIntValue, xHtY1tQ.z3luKc()));
                            if (!zQLLw0g) {
                                this.ivfTYNl.add(num);
                                z11 = zQLLw0g;
                                break;
                            } else {
                                sMxPLer(num).eLbhX59K(rfq3aa8);
                                z11 = zQLLw0g;
                            }
                        }
                        if (!z11) {
                            this.ivfTYNl.add(num);
                        }
                    }
                }
                XmPz73u xmPz73u3 = xmPz73u;
                mY3jR = mY3jR2;
                xmPz73u2 = xmPz73u3;
                rxOSikXE = rxOSikXE;
            } else {
                mY3jR = mY3jR;
                xmPz73u2 = xmPz73u2;
            }
        }
    }

    public final boolean nyeBEo(int i10, int i11) {
        O9jrG2 o9jrG2 = (O9jrG2) this.osx7Pl0E.get(Integer.valueOf(i10));
        if (o9jrG2 == null) {
            return false;
        }
        return o9jrG2.zDWsfFRp.get(i11);
    }

    public final O9jrG2 sMxPLer(Integer num) {
        if (this.osx7Pl0E.containsKey(num)) {
            return (O9jrG2) this.osx7Pl0E.get(num);
        }
        O9jrG2 o9jrG2 = new O9jrG2(this, this.zDWsfFRp);
        this.osx7Pl0E.put(num, o9jrG2);
        return o9jrG2;
    }
}
