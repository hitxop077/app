package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH implements CuakH3s9 {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final HicDZW eszJ2B0a;
    public int zDWsfFRp = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ctz0A.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Ctz0A.AAnYcst.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.UINT64.ordinal()] = 17;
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

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void aXYSYCVY(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.nyeBEo();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.nyeBEo();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.nyeBEo()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Long.valueOf(this.eszJ2B0a.nyeBEo()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
        bzHsCEa(iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void bsO5Vo(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof LksRT6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY != 2) {
                if (iAXYSYCVY != 5) {
                    throw IMpOqqn.invalidWireType();
                }
                this.eszJ2B0a.eImdmIyv();
                throw null;
            }
            kOOHmYh(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.eImdmIyv();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iFk0tr = this.eszJ2B0a.fk0tr();
            kOOHmYh(iFk0tr);
            int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + iFk0tr;
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.eImdmIyv()));
            } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw IMpOqqn.invalidWireType();
        }
        do {
            list.add(Integer.valueOf(this.eszJ2B0a.eImdmIyv()));
            if (this.eszJ2B0a.osx7Pl0E()) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO;
    }

    public final void bzHsCEa(int i10) throws IMpOqqn {
        if (this.eszJ2B0a.ivfTYNl() != i10) {
            throw IMpOqqn.truncatedMessage();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void c1pvtY(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.z3luKc();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.z3luKc();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.z3luKc()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Long.valueOf(this.eszJ2B0a.z3luKc()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
        bzHsCEa(iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public String ceTXybVl() throws IMpOqqn.MY3jR {
        jNLC3lHE(2);
        return this.eszJ2B0a.jdF33N();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void d3penA(Object obj, D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) throws IMpOqqn {
        jNLC3lHE(2);
        sVizei(obj, d4KLUvX, vI3TfJlk);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void dUI84(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof N1vNRFSd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.mTWLV();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.mTWLV();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Boolean.valueOf(this.eszJ2B0a.mTWLV()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Boolean.valueOf(this.eszJ2B0a.mTWLV()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
        bzHsCEa(iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void eImdmIyv(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.c1pvtY();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.c1pvtY();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.c1pvtY()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Long.valueOf(this.eszJ2B0a.c1pvtY()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
        bzHsCEa(iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public long eLbhX59K() throws IMpOqqn.MY3jR {
        jNLC3lHE(1);
        return this.eszJ2B0a.mK94T();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void eTQUrp(List list) throws IMpOqqn.MY3jR {
        gOqrBax(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public int egsKh() throws IMpOqqn.MY3jR {
        jNLC3lHE(5);
        return this.eszJ2B0a.eImdmIyv();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void f4bPf(List list, D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) throws IMpOqqn.MY3jR {
        int iGA0EO;
        if (Ctz0A.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int i10 = this.aXYSYCVY;
        do {
            list.add(hOK23P5(d4KLUvX, vI3TfJlk));
            if (this.eszJ2B0a.osx7Pl0E() || this.zDWsfFRp != 0) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == i10);
        this.zDWsfFRp = iGA0EO;
    }

    public final void fIz14cTt(Object obj, D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = Ctz0A.eLbhX59K(Ctz0A.eszJ2B0a(this.aXYSYCVY), 4);
        try {
            d4KLUvX.rjljd6i(obj, this, vI3TfJlk);
            if (this.aXYSYCVY != this.eLbhX59K) {
                throw IMpOqqn.parseFailure();
            }
            this.eLbhX59K = i10;
        } catch (Throwable th2) {
            this.eLbhX59K = i10;
            throw th2;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public long fk0tr() throws IMpOqqn.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.nyeBEo();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public int gA0EO() throws IMpOqqn.MY3jR {
        jNLC3lHE(5);
        return this.eszJ2B0a.oyaOvpOs();
    }

    public void gOqrBax(List list, boolean z10) throws IMpOqqn.MY3jR {
        int iGA0EO;
        int iGA0EO2;
        if (Ctz0A.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw IMpOqqn.invalidWireType();
        }
        if (!(list instanceof ZKBAd) || z10) {
            do {
                list.add(z10 ? ceTXybVl() : z3luKc());
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        ZKBAd zKBAd = (ZKBAd) list;
        do {
            zKBAd.rD35B(oZ7qYn());
            if (this.eszJ2B0a.osx7Pl0E()) {
                return;
            } else {
                iGA0EO2 = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO2 == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO2;
    }

    public final Object hOK23P5(D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) throws IMpOqqn {
        Object objDUI84 = d4KLUvX.dUI84();
        sVizei(objDUI84, d4KLUvX, vI3TfJlk);
        d4KLUvX.ivfTYNl(objDUI84);
        return objDUI84;
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public int ivfTYNl() throws IMpOqqn.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.rtsRj();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void jAM6dcNA(List list) throws IMpOqqn.MY3jR {
        int iGA0EO;
        if (Ctz0A.aXYSYCVY(this.aXYSYCVY) != 2) {
            throw IMpOqqn.invalidWireType();
        }
        do {
            list.add(oZ7qYn());
            if (this.eszJ2B0a.osx7Pl0E()) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO;
    }

    public final void jNLC3lHE(int i10) throws IMpOqqn.MY3jR {
        if (Ctz0A.aXYSYCVY(this.aXYSYCVY) != i10) {
            throw IMpOqqn.invalidWireType();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void jdF33N(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof LksRT6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.fk0tr();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.fk0tr();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.fk0tr()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Integer.valueOf(this.eszJ2B0a.fk0tr()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
        bzHsCEa(iIvfTYNl);
    }

    public final void kOOHmYh(int i10) throws IMpOqqn {
        if ((i10 & 3) != 0) {
            throw IMpOqqn.parseFailure();
        }
    }

    public final Object m7KrVcu(Ctz0A.AAnYcst aAnYcst, Class cls, VI3TfJlk vI3TfJlk) {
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

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void mK94T(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof LksRT6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.rtsRj();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.rtsRj();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.rtsRj()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Integer.valueOf(this.eszJ2B0a.rtsRj()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
        bzHsCEa(iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void mTWLV(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof Jg4Z0Io9) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY != 2) {
                if (iAXYSYCVY != 5) {
                    throw IMpOqqn.invalidWireType();
                }
                this.eszJ2B0a.bsO5Vo();
                throw null;
            }
            kOOHmYh(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.bsO5Vo();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iFk0tr = this.eszJ2B0a.fk0tr();
            kOOHmYh(iFk0tr);
            int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + iFk0tr;
            do {
                list.add(Float.valueOf(this.eszJ2B0a.bsO5Vo()));
            } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw IMpOqqn.invalidWireType();
        }
        do {
            list.add(Float.valueOf(this.eszJ2B0a.bsO5Vo()));
            if (this.eszJ2B0a.osx7Pl0E()) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO;
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void myMyVU(Map map, UjGBKKw.MY3jR mY3jR, VI3TfJlk vI3TfJlk) throws IMpOqqn.MY3jR {
        jNLC3lHE(2);
        int iYxejkub = this.eszJ2B0a.yxejkub(this.eszJ2B0a.fk0tr());
        Object objM7KrVcu = mY3jR.aXYSYCVY;
        Object objM7KrVcu2 = mY3jR.zDWsfFRp;
        while (true) {
            try {
                int iUYRSwDm = uYRSwDm();
                if (iUYRSwDm == Integer.MAX_VALUE || this.eszJ2B0a.osx7Pl0E()) {
                    break;
                }
                if (iUYRSwDm == 1) {
                    objM7KrVcu = m7KrVcu(mY3jR.eszJ2B0a, null, null);
                } else if (iUYRSwDm != 2) {
                    try {
                        if (!rJCQt16()) {
                            throw new IMpOqqn("Unable to parse map entry.");
                        }
                    } catch (IMpOqqn.MY3jR unused) {
                        if (!rJCQt16()) {
                            throw new IMpOqqn("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM7KrVcu2 = m7KrVcu(mY3jR.eLbhX59K, mY3jR.zDWsfFRp.getClass(), vI3TfJlk);
                }
            } catch (Throwable th2) {
                this.eszJ2B0a.uYRSwDm(iYxejkub);
                throw th2;
            }
        }
        map.put(objM7KrVcu, objM7KrVcu2);
        this.eszJ2B0a.uYRSwDm(iYxejkub);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public long n84TFkA9() throws IMpOqqn.MY3jR {
        jNLC3lHE(1);
        return this.eszJ2B0a.n84TFkA9();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public int nyeBEo() throws IMpOqqn.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.sMxPLer();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public GU39Hcg oZ7qYn() throws IMpOqqn.MY3jR {
        jNLC3lHE(2);
        return this.eszJ2B0a.rJCQt16();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public int osx7Pl0E() throws IMpOqqn.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.eTQUrp();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public long oyaOvpOs() throws IMpOqqn.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.c1pvtY();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void q1ORKN(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof LksRT6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.sMxPLer();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.sMxPLer();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.sMxPLer()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Integer.valueOf(this.eszJ2B0a.sMxPLer()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
        bzHsCEa(iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void qLLw0g(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                this.eszJ2B0a.mK94T();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            wZvYQ(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.mK94T();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.mK94T()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iFk0tr = this.eszJ2B0a.fk0tr();
        wZvYQ(iFk0tr);
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + iFk0tr;
        do {
            list.add(Long.valueOf(this.eszJ2B0a.mK94T()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public boolean rJCQt16() {
        int i10;
        if (this.eszJ2B0a.osx7Pl0E() || (i10 = this.aXYSYCVY) == this.eLbhX59K) {
            return false;
        }
        return this.eszJ2B0a.egsKh(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public double readDouble() throws IMpOqqn.MY3jR {
        jNLC3lHE(1);
        return this.eszJ2B0a.jAM6dcNA();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public float readFloat() throws IMpOqqn.MY3jR {
        jNLC3lHE(5);
        return this.eszJ2B0a.bsO5Vo();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void rjljd6i(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof LksRT6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 0) {
                this.eszJ2B0a.eTQUrp();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            this.eszJ2B0a.fk0tr();
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.eTQUrp();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 0) {
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.eTQUrp()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + this.eszJ2B0a.fk0tr();
        do {
            list.add(Integer.valueOf(this.eszJ2B0a.eTQUrp()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
        bzHsCEa(iIvfTYNl);
    }

    public final Object rrOpSI(D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) {
        Object objDUI84 = d4KLUvX.dUI84();
        fIz14cTt(objDUI84, d4KLUvX, vI3TfJlk);
        d4KLUvX.ivfTYNl(objDUI84);
        return objDUI84;
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void rtsRj(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof VVpVRy) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                this.eszJ2B0a.jAM6dcNA();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            wZvYQ(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.jAM6dcNA();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                list.add(Double.valueOf(this.eszJ2B0a.jAM6dcNA()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iFk0tr = this.eszJ2B0a.fk0tr();
        wZvYQ(iFk0tr);
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + iFk0tr;
        do {
            list.add(Double.valueOf(this.eszJ2B0a.jAM6dcNA()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public boolean sMxPLer() throws IMpOqqn.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.mTWLV();
    }

    public final void sVizei(Object obj, D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) throws IMpOqqn {
        int iFk0tr = this.eszJ2B0a.fk0tr();
        HicDZW hicDZW = this.eszJ2B0a;
        if (hicDZW.eszJ2B0a >= hicDZW.aXYSYCVY) {
            throw IMpOqqn.recursionLimitExceeded();
        }
        int iYxejkub = hicDZW.yxejkub(iFk0tr);
        this.eszJ2B0a.eszJ2B0a++;
        d4KLUvX.rjljd6i(obj, this, vI3TfJlk);
        this.eszJ2B0a.eszJ2B0a(0);
        HicDZW hicDZW2 = this.eszJ2B0a;
        hicDZW2.eszJ2B0a--;
        hicDZW2.uYRSwDm(iYxejkub);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void sgXstV(Object obj, D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) throws IMpOqqn.MY3jR {
        jNLC3lHE(3);
        fIz14cTt(obj, d4KLUvX, vI3TfJlk);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void uTIfLNK0(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof LksRT6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY != 2) {
                if (iAXYSYCVY != 5) {
                    throw IMpOqqn.invalidWireType();
                }
                this.eszJ2B0a.oyaOvpOs();
                throw null;
            }
            kOOHmYh(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.oyaOvpOs();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 2) {
            int iFk0tr = this.eszJ2B0a.fk0tr();
            kOOHmYh(iFk0tr);
            int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + iFk0tr;
            do {
                list.add(Integer.valueOf(this.eszJ2B0a.oyaOvpOs()));
            } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
            return;
        }
        if (iAXYSYCVY2 != 5) {
            throw IMpOqqn.invalidWireType();
        }
        do {
            list.add(Integer.valueOf(this.eszJ2B0a.oyaOvpOs()));
            if (this.eszJ2B0a.osx7Pl0E()) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == this.aXYSYCVY);
        this.zDWsfFRp = iGA0EO;
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public int uYRSwDm() {
        int i10 = this.zDWsfFRp;
        if (i10 != 0) {
            this.aXYSYCVY = i10;
            this.zDWsfFRp = 0;
        } else {
            this.aXYSYCVY = this.eszJ2B0a.gA0EO();
        }
        int i11 = this.aXYSYCVY;
        return (i11 == 0 || i11 == this.eLbhX59K) ? IntCompanionObject.MAX_VALUE : Ctz0A.eszJ2B0a(i11);
    }

    public final void wZvYQ(int i10) throws IMpOqqn {
        if ((i10 & 7) != 0) {
            throw IMpOqqn.parseFailure();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void wtGiK9b(List list) throws IMpOqqn {
        int iGA0EO;
        if (list instanceof RNKsLmd) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            int iAXYSYCVY = Ctz0A.aXYSYCVY(this.aXYSYCVY);
            if (iAXYSYCVY == 1) {
                this.eszJ2B0a.n84TFkA9();
                throw null;
            }
            if (iAXYSYCVY != 2) {
                throw IMpOqqn.invalidWireType();
            }
            wZvYQ(this.eszJ2B0a.fk0tr());
            this.eszJ2B0a.ivfTYNl();
            this.eszJ2B0a.n84TFkA9();
            throw null;
        }
        int iAXYSYCVY2 = Ctz0A.aXYSYCVY(this.aXYSYCVY);
        if (iAXYSYCVY2 == 1) {
            do {
                list.add(Long.valueOf(this.eszJ2B0a.n84TFkA9()));
                if (this.eszJ2B0a.osx7Pl0E()) {
                    return;
                } else {
                    iGA0EO = this.eszJ2B0a.gA0EO();
                }
            } while (iGA0EO == this.aXYSYCVY);
            this.zDWsfFRp = iGA0EO;
            return;
        }
        if (iAXYSYCVY2 != 2) {
            throw IMpOqqn.invalidWireType();
        }
        int iFk0tr = this.eszJ2B0a.fk0tr();
        wZvYQ(iFk0tr);
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl() + iFk0tr;
        do {
            list.add(Long.valueOf(this.eszJ2B0a.n84TFkA9()));
        } while (this.eszJ2B0a.ivfTYNl() < iIvfTYNl);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void ydGaB1bU(List list, D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) throws IMpOqqn.MY3jR {
        int iGA0EO;
        if (Ctz0A.aXYSYCVY(this.aXYSYCVY) != 3) {
            throw IMpOqqn.invalidWireType();
        }
        int i10 = this.aXYSYCVY;
        do {
            list.add(rrOpSI(d4KLUvX, vI3TfJlk));
            if (this.eszJ2B0a.osx7Pl0E() || this.zDWsfFRp != 0) {
                return;
            } else {
                iGA0EO = this.eszJ2B0a.gA0EO();
            }
        } while (iGA0EO == i10);
        this.zDWsfFRp = iGA0EO;
    }

    public Object yiLiUsMh(Class cls, VI3TfJlk vI3TfJlk) throws IMpOqqn.MY3jR {
        jNLC3lHE(2);
        return hOK23P5(Db8eU7XV.eszJ2B0a().eLbhX59K(cls), vI3TfJlk);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public void yxejkub(List list) throws IMpOqqn.MY3jR {
        gOqrBax(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public String z3luKc() throws IMpOqqn.MY3jR {
        jNLC3lHE(2);
        return this.eszJ2B0a.wtGiK9b();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public int zDWsfFRp() throws IMpOqqn.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.fk0tr();
    }

    @Override // androidx.datastore.preferences.protobuf.CuakH3s9
    public long zPJpxWz() throws IMpOqqn.MY3jR {
        jNLC3lHE(0);
        return this.eszJ2B0a.z3luKc();
    }
}
