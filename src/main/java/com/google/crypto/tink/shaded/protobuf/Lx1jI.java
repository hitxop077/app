package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements TPlO3 {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final JQAVH eszJ2B0a;
    public int zDWsfFRp = 0;

    public Lx1jI(JQAVH jqavh) {
        JQAVH jqavh2 = (JQAVH) IMpOqqn.aXYSYCVY(jqavh, "input");
        this.eszJ2B0a = jqavh2;
        jqavh2.zDWsfFRp = this;
    }

    public static Lx1jI aNB31q(JQAVH jqavh) {
        Lx1jI lx1jI = jqavh.zDWsfFRp;
        return lx1jI != null ? lx1jI : new Lx1jI(jqavh);
    }

    private Object fIz14cTt(CuakH3s9 cuakH3s9, Gyx10a gyx10a) {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = ZIAa4n.eLbhX59K(ZIAa4n.eszJ2B0a(this.aXYSYCVY), 4);
        try {
            Object objDUI84 = cuakH3s9.dUI84();
            cuakH3s9.rjljd6i(objDUI84, this, gyx10a);
            cuakH3s9.ivfTYNl(objDUI84);
            if (this.aXYSYCVY != this.eLbhX59K) {
                throw PGzD6265.parseFailure();
            }
            this.eLbhX59K = i10;
            return objDUI84;
        } catch (Throwable th2) {
            this.eLbhX59K = i10;
            throw th2;
        }
    }

    private void gOqrBax(int i10) throws PGzD6265 {
        if ((i10 & 7) != 0) {
            throw PGzD6265.parseFailure();
        }
    }

    private void hOK23P5(int i10) throws PGzD6265.MY3jR {
        if (ZIAa4n.aXYSYCVY(this.aXYSYCVY) != i10) {
            throw PGzD6265.invalidWireType();
        }
    }

    private void rrOpSI(int i10) throws PGzD6265 {
        if (this.eszJ2B0a.zDWsfFRp() != i10) {
            throw PGzD6265.truncatedMessage();
        }
    }

    private Object sVizei(CuakH3s9 cuakH3s9, Gyx10a gyx10a) throws PGzD6265 {
        int iJdF33N = this.eszJ2B0a.jdF33N();
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh.eszJ2B0a >= jqavh.aXYSYCVY) {
            throw PGzD6265.recursionLimitExceeded();
        }
        int iUTIfLNK0 = jqavh.uTIfLNK0(iJdF33N);
        Object objDUI84 = cuakH3s9.dUI84();
        this.eszJ2B0a.eszJ2B0a++;
        cuakH3s9.rjljd6i(objDUI84, this, gyx10a);
        cuakH3s9.ivfTYNl(objDUI84);
        this.eszJ2B0a.eszJ2B0a(0);
        JQAVH jqavh2 = this.eszJ2B0a;
        jqavh2.eszJ2B0a--;
        jqavh2.q1ORKN(iUTIfLNK0);
        return objDUI84;
    }

    private void yiLiUsMh(int i10) throws PGzD6265 {
        if ((i10 & 3) != 0) {
            throw PGzD6265.parseFailure();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void aXYSYCVY(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof EY5bX)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Long.valueOf(this.eszJ2B0a.mK94T()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
            do {
                list.add(Long.valueOf(this.eszJ2B0a.mK94T()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            rrOpSI(iZDWsfFRp);
            return;
        }
        EY5bX eY5bX = (EY5bX) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                eY5bX.eLbhX59K(this.eszJ2B0a.mK94T());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
        do {
            eY5bX.eLbhX59K(this.eszJ2B0a.mK94T());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        rrOpSI(iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void bsO5Vo(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof RkdvoZ)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 2) {
                int iJdF33N = this.eszJ2B0a.jdF33N();
                yiLiUsMh(iJdF33N);
                int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iJdF33N;
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.sMxPLer()));
                } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
                return;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.sMxPLer()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b;
            return;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iJdF33N2 = this.eszJ2B0a.jdF33N();
            yiLiUsMh(iJdF33N2);
            int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + iJdF33N2;
            do {
                rkdvoZ.lJEvO(this.eszJ2B0a.sMxPLer());
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw PGzD6265.invalidWireType();
        }
        do {
            rkdvoZ.lJEvO(this.eszJ2B0a.sMxPLer());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
            }
        } while (iWtGiK9b2 == this.aXYSYCVY);
        this.zDWsfFRp = iWtGiK9b2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void c1pvtY(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof EY5bX)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Long.valueOf(this.eszJ2B0a.gA0EO()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
            do {
                list.add(Long.valueOf(this.eszJ2B0a.gA0EO()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            rrOpSI(iZDWsfFRp);
            return;
        }
        EY5bX eY5bX = (EY5bX) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                eY5bX.eLbhX59K(this.eszJ2B0a.gA0EO());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
        do {
            eY5bX.eLbhX59K(this.eszJ2B0a.gA0EO());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        rrOpSI(iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public String ceTXybVl() throws PGzD6265.MY3jR {
        hOK23P5(2);
        return this.eszJ2B0a.nyeBEo();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public Object d3penA(CuakH3s9 cuakH3s9, Gyx10a gyx10a) throws PGzD6265.MY3jR {
        hOK23P5(3);
        return fIz14cTt(cuakH3s9, gyx10a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void dUI84(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof XbU7b)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Boolean.valueOf(this.eszJ2B0a.uYRSwDm()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
            do {
                list.add(Boolean.valueOf(this.eszJ2B0a.uYRSwDm()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            rrOpSI(iZDWsfFRp);
            return;
        }
        XbU7b xbU7b = (XbU7b) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                xbU7b.eLbhX59K(this.eszJ2B0a.uYRSwDm());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
        do {
            xbU7b.eLbhX59K(this.eszJ2B0a.uYRSwDm());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        rrOpSI(iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void eImdmIyv(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof EY5bX)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Long.valueOf(this.eszJ2B0a.bsO5Vo()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
            do {
                list.add(Long.valueOf(this.eszJ2B0a.bsO5Vo()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            rrOpSI(iZDWsfFRp);
            return;
        }
        EY5bX eY5bX = (EY5bX) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                eY5bX.eLbhX59K(this.eszJ2B0a.bsO5Vo());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
        do {
            eY5bX.eLbhX59K(this.eszJ2B0a.bsO5Vo());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        rrOpSI(iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public long eLbhX59K() throws PGzD6265.MY3jR {
        hOK23P5(1);
        return this.eszJ2B0a.c1pvtY();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void eTQUrp(List list) throws PGzD6265.MY3jR {
        m7KrVcu(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public int egsKh() throws PGzD6265.MY3jR {
        hOK23P5(5);
        return this.eszJ2B0a.sMxPLer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void f4bPf(Map map, AfGFIA.MY3jR mY3jR, Gyx10a gyx10a) throws PGzD6265.MY3jR {
        hOK23P5(2);
        this.eszJ2B0a.uTIfLNK0(this.eszJ2B0a.jdF33N());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public long fk0tr() throws PGzD6265.MY3jR {
        hOK23P5(0);
        return this.eszJ2B0a.mK94T();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public int gA0EO() throws PGzD6265.MY3jR {
        hOK23P5(5);
        return this.eszJ2B0a.jAM6dcNA();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public int ivfTYNl() throws PGzD6265.MY3jR {
        hOK23P5(0);
        return this.eszJ2B0a.rJCQt16();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void jAM6dcNA(List list) throws PGzD6265.MY3jR {
        int iWtGiK9b;
        if (ZIAa4n.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw PGzD6265.invalidWireType();
        }
        do {
            list.add(oZ7qYn());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iWtGiK9b = this.eszJ2B0a.wtGiK9b();
            }
        } while (iWtGiK9b == this.aXYSYCVY);
        this.zDWsfFRp = iWtGiK9b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void jdF33N(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof RkdvoZ)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.jdF33N()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.jdF33N()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            rrOpSI(iZDWsfFRp);
            return;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                rkdvoZ.lJEvO(this.eszJ2B0a.jdF33N());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
        do {
            rkdvoZ.lJEvO(this.eszJ2B0a.jdF33N());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        rrOpSI(iZDWsfFRp2);
    }

    public void m7KrVcu(List list, boolean z10) throws PGzD6265.MY3jR {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (ZIAa4n.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw PGzD6265.invalidWireType();
        }
        if (!(list instanceof GMtmhHQ) || z10) {
            do {
                list.add(z10 ? ceTXybVl() : z3luKc());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b;
            return;
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) list;
        do {
            gMtmhHQ.fDw2PHn(oZ7qYn());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
            }
        } while (iWtGiK9b2 == this.aXYSYCVY);
        this.zDWsfFRp = iWtGiK9b2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void mK94T(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof RkdvoZ)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.rJCQt16()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.rJCQt16()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            rrOpSI(iZDWsfFRp);
            return;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                rkdvoZ.lJEvO(this.eszJ2B0a.rJCQt16());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
        do {
            rkdvoZ.lJEvO(this.eszJ2B0a.rJCQt16());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        rrOpSI(iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void mTWLV(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof XR9Xco)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 2) {
                int iJdF33N = this.eszJ2B0a.jdF33N();
                yiLiUsMh(iJdF33N);
                int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iJdF33N;
                do {
                    list.add(Float.valueOf(this.eszJ2B0a.oyaOvpOs()));
                } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
                return;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            do {
                list.add(Float.valueOf(this.eszJ2B0a.oyaOvpOs()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b;
            return;
        }
        XR9Xco xR9Xco = (XR9Xco) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iJdF33N2 = this.eszJ2B0a.jdF33N();
            yiLiUsMh(iJdF33N2);
            int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + iJdF33N2;
            do {
                xR9Xco.eLbhX59K(this.eszJ2B0a.oyaOvpOs());
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw PGzD6265.invalidWireType();
        }
        do {
            xR9Xco.eLbhX59K(this.eszJ2B0a.oyaOvpOs());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
            }
        } while (iWtGiK9b2 == this.aXYSYCVY);
        this.zDWsfFRp = iWtGiK9b2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void myMyVU(List list, CuakH3s9 cuakH3s9, Gyx10a gyx10a) throws PGzD6265.MY3jR {
        int iWtGiK9b;
        if (ZIAa4n.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw PGzD6265.invalidWireType();
        }
        int i10 = this.aXYSYCVY;
        do {
            list.add(sVizei(cuakH3s9, gyx10a));
            if (this.eszJ2B0a.ivfTYNl() || this.zDWsfFRp != 0) {
                return;
            } else {
                iWtGiK9b = this.eszJ2B0a.wtGiK9b();
            }
        } while (iWtGiK9b == i10);
        this.zDWsfFRp = iWtGiK9b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public long n84TFkA9() throws PGzD6265.MY3jR {
        hOK23P5(1);
        return this.eszJ2B0a.rtsRj();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public int nyeBEo() throws PGzD6265.MY3jR {
        hOK23P5(0);
        return this.eszJ2B0a.n84TFkA9();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public HicDZW oZ7qYn() throws PGzD6265.MY3jR {
        hOK23P5(2);
        return this.eszJ2B0a.yxejkub();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public int osx7Pl0E() throws PGzD6265.MY3jR {
        hOK23P5(0);
        return this.eszJ2B0a.eImdmIyv();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public long oyaOvpOs() throws PGzD6265.MY3jR {
        hOK23P5(0);
        return this.eszJ2B0a.bsO5Vo();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void q1ORKN(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof RkdvoZ)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.n84TFkA9()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.n84TFkA9()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            rrOpSI(iZDWsfFRp);
            return;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                rkdvoZ.lJEvO(this.eszJ2B0a.n84TFkA9());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
        do {
            rkdvoZ.lJEvO(this.eszJ2B0a.n84TFkA9());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        rrOpSI(iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void qLLw0g(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof EY5bX)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                do {
                    list.add(Long.valueOf(this.eszJ2B0a.c1pvtY()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iJdF33N = this.eszJ2B0a.jdF33N();
            gOqrBax(iJdF33N);
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iJdF33N;
            do {
                list.add(Long.valueOf(this.eszJ2B0a.c1pvtY()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            return;
        }
        EY5bX eY5bX = (EY5bX) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                eY5bX.eLbhX59K(this.eszJ2B0a.c1pvtY());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iJdF33N2 = this.eszJ2B0a.jdF33N();
        gOqrBax(iJdF33N2);
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + iJdF33N2;
        do {
            eY5bX.eLbhX59K(this.eszJ2B0a.c1pvtY());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public boolean rJCQt16() {
        int i10;
        if (this.eszJ2B0a.ivfTYNl() || (i10 = this.aXYSYCVY) == this.eLbhX59K) {
            return false;
        }
        return this.eszJ2B0a.fk0tr(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public double readDouble() throws PGzD6265.MY3jR {
        hOK23P5(1);
        return this.eszJ2B0a.mTWLV();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public float readFloat() throws PGzD6265.MY3jR {
        hOK23P5(5);
        return this.eszJ2B0a.oyaOvpOs();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void rjljd6i(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof RkdvoZ)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.eImdmIyv()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.eImdmIyv()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            rrOpSI(iZDWsfFRp);
            return;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                rkdvoZ.lJEvO(this.eszJ2B0a.eImdmIyv());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.jdF33N();
        do {
            rkdvoZ.lJEvO(this.eszJ2B0a.eImdmIyv());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        rrOpSI(iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void rtsRj(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof SFMiYa)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                do {
                    list.add(Double.valueOf(this.eszJ2B0a.mTWLV()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iJdF33N = this.eszJ2B0a.jdF33N();
            gOqrBax(iJdF33N);
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iJdF33N;
            do {
                list.add(Double.valueOf(this.eszJ2B0a.mTWLV()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            return;
        }
        SFMiYa sFMiYa = (SFMiYa) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                sFMiYa.eLbhX59K(this.eszJ2B0a.mTWLV());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iJdF33N2 = this.eszJ2B0a.jdF33N();
        gOqrBax(iJdF33N2);
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + iJdF33N2;
        do {
            sFMiYa.eLbhX59K(this.eszJ2B0a.mTWLV());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public boolean sMxPLer() throws PGzD6265.MY3jR {
        hOK23P5(0);
        return this.eszJ2B0a.uYRSwDm();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public Object sgXstV(CuakH3s9 cuakH3s9, Gyx10a gyx10a) throws PGzD6265.MY3jR {
        hOK23P5(2);
        return sVizei(cuakH3s9, gyx10a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void uTIfLNK0(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof RkdvoZ)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 2) {
                int iJdF33N = this.eszJ2B0a.jdF33N();
                yiLiUsMh(iJdF33N);
                int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iJdF33N;
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.jAM6dcNA()));
                } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
                return;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.jAM6dcNA()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b;
            return;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iJdF33N2 = this.eszJ2B0a.jdF33N();
            yiLiUsMh(iJdF33N2);
            int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + iJdF33N2;
            do {
                rkdvoZ.lJEvO(this.eszJ2B0a.jAM6dcNA());
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw PGzD6265.invalidWireType();
        }
        do {
            rkdvoZ.lJEvO(this.eszJ2B0a.jAM6dcNA());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
            }
        } while (iWtGiK9b2 == this.aXYSYCVY);
        this.zDWsfFRp = iWtGiK9b2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public int uYRSwDm() {
        int i10 = this.zDWsfFRp;
        if (i10 != 0) {
            this.aXYSYCVY = i10;
            this.zDWsfFRp = 0;
        } else {
            this.aXYSYCVY = this.eszJ2B0a.wtGiK9b();
        }
        int i11 = this.aXYSYCVY;
        return (i11 == 0 || i11 == this.eLbhX59K) ? IntCompanionObject.MAX_VALUE : ZIAa4n.eszJ2B0a(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void wtGiK9b(List list) throws PGzD6265 {
        int iWtGiK9b;
        int iWtGiK9b2;
        if (!(list instanceof EY5bX)) {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                do {
                    list.add(Long.valueOf(this.eszJ2B0a.rtsRj()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iWtGiK9b = this.eszJ2B0a.wtGiK9b();
                    }
                } while (iWtGiK9b == this.aXYSYCVY);
                this.zDWsfFRp = iWtGiK9b;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iJdF33N = this.eszJ2B0a.jdF33N();
            gOqrBax(iJdF33N);
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iJdF33N;
            do {
                list.add(Long.valueOf(this.eszJ2B0a.rtsRj()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            return;
        }
        EY5bX eY5bX = (EY5bX) list;
        int iAXYSYCVY2 = ZIAa4n.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                eY5bX.eLbhX59K(this.eszJ2B0a.rtsRj());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iWtGiK9b2 = this.eszJ2B0a.wtGiK9b();
                }
            } while (iWtGiK9b2 == this.aXYSYCVY);
            this.zDWsfFRp = iWtGiK9b2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iJdF33N2 = this.eszJ2B0a.jdF33N();
        gOqrBax(iJdF33N2);
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + iJdF33N2;
        do {
            eY5bX.eLbhX59K(this.eszJ2B0a.rtsRj());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void ydGaB1bU(List list, CuakH3s9 cuakH3s9, Gyx10a gyx10a) throws PGzD6265.MY3jR {
        int iWtGiK9b;
        if (ZIAa4n.aXYSYCVY(this.aXYSYCVY) != 3) {
            throw PGzD6265.invalidWireType();
        }
        int i10 = this.aXYSYCVY;
        do {
            list.add(fIz14cTt(cuakH3s9, gyx10a));
            if (this.eszJ2B0a.ivfTYNl() || this.zDWsfFRp != 0) {
                return;
            } else {
                iWtGiK9b = this.eszJ2B0a.wtGiK9b();
            }
        } while (iWtGiK9b == i10);
        this.zDWsfFRp = iWtGiK9b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public void yxejkub(List list) throws PGzD6265.MY3jR {
        m7KrVcu(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public String z3luKc() throws PGzD6265.MY3jR {
        hOK23P5(2);
        return this.eszJ2B0a.eTQUrp();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public int zDWsfFRp() throws PGzD6265.MY3jR {
        hOK23P5(0);
        return this.eszJ2B0a.jdF33N();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TPlO3
    public long zPJpxWz() throws PGzD6265.MY3jR {
        hOK23P5(0);
        return this.eszJ2B0a.gA0EO();
    }
}
