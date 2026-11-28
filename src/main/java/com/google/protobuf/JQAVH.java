package com.google.protobuf;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH implements IJQvNt {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final HicDZW eszJ2B0a;
    public int zDWsfFRp = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MCUSO.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[MCUSO.AAnYcst.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public JQAVH(HicDZW hicDZW) {
        HicDZW hicDZW2 = (HicDZW) RkdvoZ.aXYSYCVY(hicDZW, "input");
        this.eszJ2B0a = hicDZW2;
        hicDZW2.zDWsfFRp = this;
    }

    public static JQAVH aNB31q(HicDZW hicDZW) {
        JQAVH jqavh = hicDZW.zDWsfFRp;
        return jqavh != null ? jqavh : new JQAVH(hicDZW);
    }

    @Override // com.google.protobuf.IJQvNt
    public void aXYSYCVY(List list) throws PGzD6265 {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.nyeBEo();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.nyeBEo();
            throw null;
        }
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.nyeBEo()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Long.valueOf(this.eszJ2B0a.nyeBEo()));
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
        bzHsCEa(iZDWsfFRp);
    }

    @Override // com.google.protobuf.IJQvNt
    public void bsO5Vo(List list) throws PGzD6265 {
        int iGA0EO;
        int iGA0EO2;
        if (!(list instanceof LksRT6)) {
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 2) {
                int iFk0tr = this.eszJ2B0a.fk0tr();
                kOOHmYh(iFk0tr);
                int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iFk0tr;
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.eImdmIyv()));
                } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
                return;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.eImdmIyv()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iFk0tr2 = this.eszJ2B0a.fk0tr();
            kOOHmYh(iFk0tr2);
            int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + iFk0tr2;
            do {
                lksRT6.lJEvO(this.eszJ2B0a.eImdmIyv());
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw PGzD6265.invalidWireType();
        }
        do {
            lksRT6.lJEvO(this.eszJ2B0a.eImdmIyv());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iGA0EO2 = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO2 == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO2;
    }

    public final void bzHsCEa(int i10) throws PGzD6265 {
        if (this.eszJ2B0a.zDWsfFRp() != i10) {
            throw PGzD6265.truncatedMessage();
        }
    }

    @Override // com.google.protobuf.IJQvNt
    public void c1pvtY(List list) throws PGzD6265 {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.z3luKc();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.z3luKc();
            throw null;
        }
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.z3luKc()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Long.valueOf(this.eszJ2B0a.z3luKc()));
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
        bzHsCEa(iZDWsfFRp);
    }

    @Override // com.google.protobuf.IJQvNt
    public String ceTXybVl() throws PGzD6265.MY3jR {
        jNLC3lHE(2);
        return this.eszJ2B0a.jdF33N();
    }

    @Override // com.google.protobuf.IJQvNt
    public void d3penA(Map map, UjGBKKw.MY3jR mY3jR, VI3TfJlk vI3TfJlk) throws PGzD6265.MY3jR {
        jNLC3lHE(2);
        int iUYRSwDm = this.eszJ2B0a.uYRSwDm(this.eszJ2B0a.fk0tr());
        Object objM7KrVcu = mY3jR.aXYSYCVY;
        Object objM7KrVcu2 = mY3jR.zDWsfFRp;
        while (true) {
            try {
                int iUYRSwDm2 = uYRSwDm();
                if (iUYRSwDm2 == Integer.MAX_VALUE || this.eszJ2B0a.ivfTYNl()) {
                    break;
                }
                if (iUYRSwDm2 == 1) {
                    objM7KrVcu = m7KrVcu(mY3jR.eszJ2B0a, null, null);
                } else if (iUYRSwDm2 != 2) {
                    try {
                        if (!rJCQt16()) {
                            throw new PGzD6265("Unable to parse map entry.");
                        }
                    } catch (PGzD6265.MY3jR unused) {
                        if (!rJCQt16()) {
                            throw new PGzD6265("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM7KrVcu2 = m7KrVcu(mY3jR.eLbhX59K, mY3jR.zDWsfFRp.getClass(), vI3TfJlk);
                }
            } catch (Throwable th2) {
                this.eszJ2B0a.uTIfLNK0(iUYRSwDm);
                throw th2;
            }
        }
        map.put(objM7KrVcu, objM7KrVcu2);
        this.eszJ2B0a.uTIfLNK0(iUYRSwDm);
    }

    @Override // com.google.protobuf.IJQvNt
    public void dUI84(List list) throws PGzD6265 {
        int iGA0EO;
        if (list instanceof N1vNRFSd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.yxejkub();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.yxejkub();
            throw null;
        }
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Boolean.valueOf(this.eszJ2B0a.yxejkub()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Boolean.valueOf(this.eszJ2B0a.yxejkub()));
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
        bzHsCEa(iZDWsfFRp);
    }

    @Override // com.google.protobuf.IJQvNt
    public void eImdmIyv(List list) throws PGzD6265 {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.sMxPLer();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.sMxPLer();
            throw null;
        }
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.sMxPLer()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Long.valueOf(this.eszJ2B0a.sMxPLer()));
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
        bzHsCEa(iZDWsfFRp);
    }

    @Override // com.google.protobuf.IJQvNt
    public long eLbhX59K() throws PGzD6265.MY3jR {
        jNLC3lHE(1);
        return this.eszJ2B0a.mK94T();
    }

    @Override // com.google.protobuf.IJQvNt
    public void eTQUrp(List list) throws PGzD6265.MY3jR {
        gOqrBax(list, true);
    }

    @Override // com.google.protobuf.IJQvNt
    public int egsKh() throws PGzD6265.MY3jR {
        jNLC3lHE(5);
        return this.eszJ2B0a.eImdmIyv();
    }

    @Override // com.google.protobuf.IJQvNt
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // com.google.protobuf.IJQvNt
    public void f4bPf(Object obj, KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) throws PGzD6265.MY3jR {
        jNLC3lHE(3);
        fIz14cTt(obj, kpPYc30, vI3TfJlk);
    }

    public final void fIz14cTt(Object obj, KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = MCUSO.eLbhX59K(MCUSO.eszJ2B0a(this.aXYSYCVY), 4);
        try {
            kpPYc30.rjljd6i(obj, this, vI3TfJlk);
            if (this.aXYSYCVY != this.eLbhX59K) {
                throw PGzD6265.parseFailure();
            }
            this.eLbhX59K = i10;
        } catch (Throwable th2) {
            this.eLbhX59K = i10;
            throw th2;
        }
    }

    @Override // com.google.protobuf.IJQvNt
    public long fk0tr() throws PGzD6265.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.nyeBEo();
    }

    @Override // com.google.protobuf.IJQvNt
    public int gA0EO() throws PGzD6265.MY3jR {
        jNLC3lHE(5);
        return this.eszJ2B0a.rtsRj();
    }

    public void gOqrBax(List list, boolean z10) throws PGzD6265.MY3jR {
        int iGA0EO;
        int iGA0EO2;
        if (MCUSO.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw PGzD6265.invalidWireType();
        }
        if (!(list instanceof Qq2TyU2J) || z10) {
            do {
                list.add(z10 ? ceTXybVl() : z3luKc());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) list;
        do {
            qq2TyU2J.gOqrBax(oZ7qYn());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iGA0EO2 = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO2 == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO2;
    }

    public final Object hOK23P5(KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) throws PGzD6265 {
        Object objDUI84 = kpPYc30.dUI84();
        sVizei(objDUI84, kpPYc30, vI3TfJlk);
        kpPYc30.ivfTYNl(objDUI84);
        return objDUI84;
    }

    @Override // com.google.protobuf.IJQvNt
    public int ivfTYNl() throws PGzD6265.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.jAM6dcNA();
    }

    @Override // com.google.protobuf.IJQvNt
    public void jAM6dcNA(List list) throws PGzD6265.MY3jR {
        int iGA0EO;
        if (MCUSO.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw PGzD6265.invalidWireType();
        }
        do {
            list.add(oZ7qYn());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO;
    }

    public final void jNLC3lHE(int i10) throws PGzD6265.MY3jR {
        if (MCUSO.aXYSYCVY(this.aXYSYCVY) != i10) {
            throw PGzD6265.invalidWireType();
        }
    }

    @Override // com.google.protobuf.IJQvNt
    public void jdF33N(List list) throws PGzD6265 {
        int iGA0EO;
        int iGA0EO2;
        if (!(list instanceof LksRT6)) {
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.fk0tr()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iGA0EO = this.eszJ2B0a.gA0EO();
                    }
                } while (iGA0EO == this.aXYSYCVY);
                this.zDWsfFRp = iGA0EO;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.fk0tr()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            bzHsCEa(iZDWsfFRp);
            return;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                lksRT6.lJEvO(this.eszJ2B0a.fk0tr());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO2 = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO2 == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
        do {
            lksRT6.lJEvO(this.eszJ2B0a.fk0tr());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        bzHsCEa(iZDWsfFRp2);
    }

    public final void kOOHmYh(int i10) throws PGzD6265 {
        if ((i10 & 3) != 0) {
            throw PGzD6265.parseFailure();
        }
    }

    public final Object m7KrVcu(MCUSO.AAnYcst aAnYcst, Class cls, VI3TfJlk vI3TfJlk) {
        switch (MY3jR.eszJ2B0a[aAnYcst.ordinal()]) {
            case 1:
                return Boolean.valueOf(sMxPLer());
            case 2:
                return oZ7qYn();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(ivfTYNl());
            case 5:
                return Integer.valueOf(gA0EO());
            case 6:
                return Long.valueOf(n84TFkA9());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(nyeBEo());
            case 9:
                return Long.valueOf(oyaOvpOs());
            case 10:
                return yiLiUsMh(cls, vI3TfJlk);
            case 11:
                return Integer.valueOf(egsKh());
            case 12:
                return Long.valueOf(eLbhX59K());
            case 13:
                return Integer.valueOf(osx7Pl0E());
            case 14:
                return Long.valueOf(fk0tr());
            case 15:
                return ceTXybVl();
            case 16:
                return Integer.valueOf(zDWsfFRp());
            case 17:
                return Long.valueOf(zPJpxWz());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    @Override // com.google.protobuf.IJQvNt
    public void mK94T(List list) throws PGzD6265 {
        int iGA0EO;
        int iGA0EO2;
        if (!(list instanceof LksRT6)) {
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.jAM6dcNA()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iGA0EO = this.eszJ2B0a.gA0EO();
                    }
                } while (iGA0EO == this.aXYSYCVY);
                this.zDWsfFRp = iGA0EO;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.jAM6dcNA()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            bzHsCEa(iZDWsfFRp);
            return;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                lksRT6.lJEvO(this.eszJ2B0a.jAM6dcNA());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO2 = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO2 == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
        do {
            lksRT6.lJEvO(this.eszJ2B0a.jAM6dcNA());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        bzHsCEa(iZDWsfFRp2);
    }

    @Override // com.google.protobuf.IJQvNt
    public void mTWLV(List list) throws PGzD6265 {
        int iGA0EO;
        if (list instanceof Jg4Z0Io9) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY != 2) {
                if (iAXYSYCVY != 5) {
                    throw PGzD6265.invalidWireType();
                }
                this.eszJ2B0a.n84TFkA9();
                throw null;
            }
            kOOHmYh(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.n84TFkA9();
            throw null;
        }
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iFk0tr = this.eszJ2B0a.fk0tr();
            kOOHmYh(iFk0tr);
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iFk0tr;
            do {
                list.add(Float.valueOf(this.eszJ2B0a.n84TFkA9()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw PGzD6265.invalidWireType();
        }
        do {
            list.add(Float.valueOf(this.eszJ2B0a.n84TFkA9()));
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO;
    }

    @Override // com.google.protobuf.IJQvNt
    public void myMyVU(Object obj, KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) throws PGzD6265 {
        jNLC3lHE(2);
        sVizei(obj, kpPYc30, vI3TfJlk);
    }

    @Override // com.google.protobuf.IJQvNt
    public long n84TFkA9() throws PGzD6265.MY3jR {
        jNLC3lHE(1);
        return this.eszJ2B0a.oyaOvpOs();
    }

    @Override // com.google.protobuf.IJQvNt
    public int nyeBEo() throws PGzD6265.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.bsO5Vo();
    }

    @Override // com.google.protobuf.IJQvNt
    public GU39Hcg oZ7qYn() throws PGzD6265.MY3jR {
        jNLC3lHE(2);
        return this.eszJ2B0a.mTWLV();
    }

    @Override // com.google.protobuf.IJQvNt
    public int osx7Pl0E() throws PGzD6265.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.eTQUrp();
    }

    @Override // com.google.protobuf.IJQvNt
    public long oyaOvpOs() throws PGzD6265.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.sMxPLer();
    }

    @Override // com.google.protobuf.IJQvNt
    public void q1ORKN(List list) throws PGzD6265 {
        int iGA0EO;
        int iGA0EO2;
        if (!(list instanceof LksRT6)) {
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.bsO5Vo()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iGA0EO = this.eszJ2B0a.gA0EO();
                    }
                } while (iGA0EO == this.aXYSYCVY);
                this.zDWsfFRp = iGA0EO;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.bsO5Vo()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            bzHsCEa(iZDWsfFRp);
            return;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                lksRT6.lJEvO(this.eszJ2B0a.bsO5Vo());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO2 = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO2 == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
        do {
            lksRT6.lJEvO(this.eszJ2B0a.bsO5Vo());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        bzHsCEa(iZDWsfFRp2);
    }

    @Override // com.google.protobuf.IJQvNt
    public void qLLw0g(List list) throws PGzD6265 {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                this.eszJ2B0a.mK94T();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            wZvYQ(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.mK94T();
            throw null;
        }
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.mK94T()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iFk0tr = this.eszJ2B0a.fk0tr();
        wZvYQ(iFk0tr);
        int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iFk0tr;
        do {
            list.add(Long.valueOf(this.eszJ2B0a.mK94T()));
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
    }

    @Override // com.google.protobuf.IJQvNt
    public boolean rJCQt16() {
        int i10;
        if (this.eszJ2B0a.ivfTYNl() || (i10 = this.aXYSYCVY) == this.eLbhX59K) {
            return false;
        }
        return this.eszJ2B0a.egsKh(i10);
    }

    @Override // com.google.protobuf.IJQvNt
    public double readDouble() throws PGzD6265.MY3jR {
        jNLC3lHE(1);
        return this.eszJ2B0a.rJCQt16();
    }

    @Override // com.google.protobuf.IJQvNt
    public float readFloat() throws PGzD6265.MY3jR {
        jNLC3lHE(5);
        return this.eszJ2B0a.n84TFkA9();
    }

    @Override // com.google.protobuf.IJQvNt
    public void rjljd6i(List list) throws PGzD6265 {
        int iGA0EO;
        int iGA0EO2;
        if (!(list instanceof LksRT6)) {
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.eTQUrp()));
                    if (this.eszJ2B0a.ivfTYNl()) {
                        return;
                    } else {
                        iGA0EO = this.eszJ2B0a.gA0EO();
                    }
                } while (iGA0EO == this.aXYSYCVY);
                this.zDWsfFRp = iGA0EO;
                return;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.eTQUrp()));
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
            bzHsCEa(iZDWsfFRp);
            return;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                lksRT6.lJEvO(this.eszJ2B0a.eTQUrp());
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO2 = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO2 == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO2;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + this.eszJ2B0a.fk0tr();
        do {
            lksRT6.lJEvO(this.eszJ2B0a.eTQUrp());
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
        bzHsCEa(iZDWsfFRp2);
    }

    public final Object rrOpSI(KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) {
        Object objDUI84 = kpPYc30.dUI84();
        fIz14cTt(objDUI84, kpPYc30, vI3TfJlk);
        kpPYc30.ivfTYNl(objDUI84);
        return objDUI84;
    }

    @Override // com.google.protobuf.IJQvNt
    public void rtsRj(List list) throws PGzD6265 {
        int iGA0EO;
        if (list instanceof VVpVRy) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                this.eszJ2B0a.rJCQt16();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            wZvYQ(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.rJCQt16();
            throw null;
        }
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                list.add(Double.valueOf(this.eszJ2B0a.rJCQt16()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iFk0tr = this.eszJ2B0a.fk0tr();
        wZvYQ(iFk0tr);
        int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iFk0tr;
        do {
            list.add(Double.valueOf(this.eszJ2B0a.rJCQt16()));
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
    }

    @Override // com.google.protobuf.IJQvNt
    public boolean sMxPLer() throws PGzD6265.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.yxejkub();
    }

    public final void sVizei(Object obj, KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) throws PGzD6265 {
        int iFk0tr = this.eszJ2B0a.fk0tr();
        HicDZW hicDZW = this.eszJ2B0a;
        if (hicDZW.eszJ2B0a >= hicDZW.aXYSYCVY) {
            throw PGzD6265.recursionLimitExceeded();
        }
        int iUYRSwDm = hicDZW.uYRSwDm(iFk0tr);
        this.eszJ2B0a.eszJ2B0a++;
        kpPYc30.rjljd6i(obj, this, vI3TfJlk);
        this.eszJ2B0a.eszJ2B0a(0);
        HicDZW hicDZW2 = this.eszJ2B0a;
        hicDZW2.eszJ2B0a--;
        hicDZW2.uTIfLNK0(iUYRSwDm);
    }

    @Override // com.google.protobuf.IJQvNt
    public void sgXstV(List list, KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) throws PGzD6265.MY3jR {
        int iGA0EO;
        if (MCUSO.aXYSYCVY(this.aXYSYCVY) != 3) {
            throw PGzD6265.invalidWireType();
        }
        int i10 = this.aXYSYCVY;
        do {
            list.add(rrOpSI(kpPYc30, vI3TfJlk));
            if (this.eszJ2B0a.ivfTYNl() || this.zDWsfFRp != 0) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == i10);
        this.zDWsfFRp = iGA0EO;
    }

    @Override // com.google.protobuf.IJQvNt
    public void uTIfLNK0(List list) throws PGzD6265 {
        int iGA0EO;
        int iGA0EO2;
        if (!(list instanceof LksRT6)) {
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 2) {
                int iFk0tr = this.eszJ2B0a.fk0tr();
                kOOHmYh(iFk0tr);
                int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iFk0tr;
                do {
                    list.add(Integer.valueOf(this.eszJ2B0a.rtsRj()));
                } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
                return;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.rtsRj()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        LksRT6 lksRT6 = (LksRT6) list;
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iFk0tr2 = this.eszJ2B0a.fk0tr();
            kOOHmYh(iFk0tr2);
            int iZDWsfFRp2 = this.eszJ2B0a.zDWsfFRp() + iFk0tr2;
            do {
                lksRT6.lJEvO(this.eszJ2B0a.rtsRj());
            } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp2);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw PGzD6265.invalidWireType();
        }
        do {
            lksRT6.lJEvO(this.eszJ2B0a.rtsRj());
            if (this.eszJ2B0a.ivfTYNl()) {
                return;
            } else {
                iGA0EO2 = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO2 == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO2;
    }

    @Override // com.google.protobuf.IJQvNt
    public int uYRSwDm() {
        int i10 = this.zDWsfFRp;
        if (i10 != 0) {
            this.aXYSYCVY = i10;
            this.zDWsfFRp = 0;
        } else {
            this.aXYSYCVY = this.eszJ2B0a.gA0EO();
        }
        int i11 = this.aXYSYCVY;
        return (i11 == 0 || i11 == this.eLbhX59K) ? IntCompanionObject.MAX_VALUE : MCUSO.eszJ2B0a(i11);
    }

    public final void wZvYQ(int i10) throws PGzD6265 {
        if ((i10 & 7) != 0) {
            throw PGzD6265.parseFailure();
        }
    }

    @Override // com.google.protobuf.IJQvNt
    public void wtGiK9b(List list) throws PGzD6265 {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = MCUSO.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                this.eszJ2B0a.oyaOvpOs();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw PGzD6265.invalidWireType();
            }
            wZvYQ(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.oyaOvpOs();
            throw null;
        }
        int iAXYSYCVY2 = MCUSO.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.oyaOvpOs()));
                if (this.eszJ2B0a.ivfTYNl()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw PGzD6265.invalidWireType();
        }
        int iFk0tr = this.eszJ2B0a.fk0tr();
        wZvYQ(iFk0tr);
        int iZDWsfFRp = this.eszJ2B0a.zDWsfFRp() + iFk0tr;
        do {
            list.add(Long.valueOf(this.eszJ2B0a.oyaOvpOs()));
        } while (this.eszJ2B0a.zDWsfFRp() < iZDWsfFRp);
    }

    @Override // com.google.protobuf.IJQvNt
    public void ydGaB1bU(List list, KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) throws PGzD6265.MY3jR {
        int iGA0EO;
        if (MCUSO.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw PGzD6265.invalidWireType();
        }
        int i10 = this.aXYSYCVY;
        do {
            list.add(hOK23P5(kpPYc30, vI3TfJlk));
            if (this.eszJ2B0a.ivfTYNl() || this.zDWsfFRp != 0) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == i10);
        this.zDWsfFRp = iGA0EO;
    }

    public Object yiLiUsMh(Class cls, VI3TfJlk vI3TfJlk) throws PGzD6265.MY3jR {
        jNLC3lHE(2);
        return hOK23P5(TPlO3.eszJ2B0a().eLbhX59K(cls), vI3TfJlk);
    }

    @Override // com.google.protobuf.IJQvNt
    public void yxejkub(List list) throws PGzD6265.MY3jR {
        gOqrBax(list, false);
    }

    @Override // com.google.protobuf.IJQvNt
    public String z3luKc() throws PGzD6265.MY3jR {
        jNLC3lHE(2);
        return this.eszJ2B0a.wtGiK9b();
    }

    @Override // com.google.protobuf.IJQvNt
    public int zDWsfFRp() throws PGzD6265.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.fk0tr();
    }

    @Override // com.google.protobuf.IJQvNt
    public long zPJpxWz() throws PGzD6265.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.z3luKc();
    }
}
