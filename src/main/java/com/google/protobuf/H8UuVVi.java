package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class H8UuVVi extends com.google.protobuf.MY3jR {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, H8UuVVi> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected Wg91SLQ unknownFields = Wg91SLQ.eLbhX59K();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class AAnYcst extends com.google.protobuf.AAnYcst {
        public final H8UuVVi aXYSYCVY;

        public AAnYcst(H8UuVVi h8UuVVi) {
            this.aXYSYCVY = h8UuVVi;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends com.google.protobuf.MY3jR.AbstractC0904MY3jR {
        public final H8UuVVi njNibPNp;
        public H8UuVVi vo5p9AUA;

        public MY3jR(H8UuVVi h8UuVVi) {
            this.njNibPNp = h8UuVVi;
            if (h8UuVVi.f4bPf()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.vo5p9AUA = eImdmIyv();
        }

        public static void c1pvtY(Object obj, Object obj2) {
            TPlO3.eszJ2B0a().zDWsfFRp(obj).eszJ2B0a(obj, obj2);
        }

        private H8UuVVi eImdmIyv() {
            return this.njNibPNp.m7KrVcu();
        }

        public void bsO5Vo() {
            H8UuVVi h8UuVViEImdmIyv = eImdmIyv();
            c1pvtY(h8UuVViEImdmIyv, this.vo5p9AUA);
            this.vo5p9AUA = h8UuVViEImdmIyv;
        }

        public final H8UuVVi jAM6dcNA() {
            H8UuVVi h8UuVViYxejkub = yxejkub();
            if (h8UuVViYxejkub.ceTXybVl()) {
                return h8UuVViYxejkub;
            }
            throw com.google.protobuf.MY3jR.AbstractC0904MY3jR.rJCQt16(h8UuVViYxejkub);
        }

        public final void n84TFkA9() {
            if (this.vo5p9AUA.f4bPf()) {
                return;
            }
            bsO5Vo();
        }

        /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
        public MY3jR clone() {
            MY3jR mY3jRELbhX59K = eszJ2B0a().eLbhX59K();
            mY3jRELbhX59K.vo5p9AUA = yxejkub();
            return mY3jRELbhX59K;
        }

        @Override // com.google.protobuf.BgOcqi.MY3jR
        /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
        public H8UuVVi yxejkub() {
            if (!this.vo5p9AUA.f4bPf()) {
                return this.vo5p9AUA;
            }
            this.vo5p9AUA.myMyVU();
            return this.vo5p9AUA;
        }

        @Override // com.google.protobuf.FsJiNjAN
        /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
        public H8UuVVi eszJ2B0a() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class RFQ3AA8 extends SFMiYa {
    }

    public static RkdvoZ.N1vNRFSd aNB31q(RkdvoZ.N1vNRFSd n1vNRFSd) {
        int size = n1vNRFSd.size();
        return n1vNRFSd.zPJpxWz(size == 0 ? 10 : size * 2);
    }

    public static final boolean d3penA(H8UuVVi h8UuVVi, boolean z10) {
        byte bByteValue = ((Byte) h8UuVVi.c1pvtY(LNd998w.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZDWsfFRp = TPlO3.eszJ2B0a().zDWsfFRp(h8UuVVi).zDWsfFRp(h8UuVVi);
        if (z10) {
            h8UuVVi.eImdmIyv(LNd998w.SET_MEMOIZED_IS_INITIALIZED, zZDWsfFRp ? h8UuVVi : null);
        }
        return zZDWsfFRp;
    }

    public static RkdvoZ.LNd998w eTQUrp() {
        return LksRT6.dUI84();
    }

    public static Object egsKh(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void gOqrBax(Class cls, H8UuVVi h8UuVVi) {
        h8UuVVi.sgXstV();
        defaultInstanceMap.put(cls, h8UuVVi);
    }

    public static H8UuVVi hOK23P5(H8UuVVi h8UuVVi, InputStream inputStream, VI3TfJlk vI3TfJlk) throws PGzD6265 {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            HicDZW hicDZWOsx7Pl0E = HicDZW.osx7Pl0E(new com.google.protobuf.MY3jR.AbstractC0904MY3jR.C0905MY3jR(inputStream, HicDZW.c1pvtY(i10, inputStream)));
            H8UuVVi h8UuVViYiLiUsMh = yiLiUsMh(h8UuVVi, hicDZWOsx7Pl0E, vI3TfJlk);
            try {
                hicDZWOsx7Pl0E.eszJ2B0a(0);
                return h8UuVViYiLiUsMh;
            } catch (PGzD6265 e10) {
                throw e10.setUnfinishedMessage(h8UuVViYiLiUsMh);
            }
        } catch (PGzD6265 e11) {
            if (e11.getThrownFromInputStream()) {
                throw new PGzD6265((IOException) e11);
            }
            throw e11;
        } catch (IOException e12) {
            throw new PGzD6265(e12);
        }
    }

    public static H8UuVVi jAM6dcNA(H8UuVVi h8UuVVi) throws PGzD6265 {
        if (h8UuVVi == null || h8UuVVi.ceTXybVl()) {
            return h8UuVVi;
        }
        throw h8UuVVi.uYRSwDm().asInvalidProtocolBufferException().setUnfinishedMessage(h8UuVVi);
    }

    public static RkdvoZ.N1vNRFSd nyeBEo() {
        return Q5YIo.zDWsfFRp();
    }

    public static H8UuVVi rrOpSI(H8UuVVi h8UuVVi, InputStream inputStream) {
        return jAM6dcNA(hOK23P5(h8UuVVi, inputStream, VI3TfJlk.aXYSYCVY()));
    }

    public static Object sVizei(BgOcqi bgOcqi, String str, Object[] objArr) {
        return new CuakH3s9(bgOcqi, str, objArr);
    }

    public static H8UuVVi wtGiK9b(Class cls) {
        H8UuVVi h8UuVVi = defaultInstanceMap.get(cls);
        if (h8UuVVi == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                h8UuVVi = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (h8UuVVi != null) {
            return h8UuVVi;
        }
        H8UuVVi h8UuVViEszJ2B0a = ((H8UuVVi) Ctz0A.q1ORKN(cls)).eszJ2B0a();
        if (h8UuVViEszJ2B0a == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, h8UuVViEszJ2B0a);
        return h8UuVViEszJ2B0a;
    }

    public static RkdvoZ.LNd998w ydGaB1bU(RkdvoZ.LNd998w lNd998w) {
        int size = lNd998w.size();
        return lNd998w.zPJpxWz(size == 0 ? 10 : size * 2);
    }

    public static H8UuVVi yiLiUsMh(H8UuVVi h8UuVVi, HicDZW hicDZW, VI3TfJlk vI3TfJlk) throws PGzD6265 {
        H8UuVVi h8UuVViM7KrVcu = h8UuVVi.m7KrVcu();
        try {
            KpPYc30 kpPYc30ZDWsfFRp = TPlO3.eszJ2B0a().zDWsfFRp(h8UuVViM7KrVcu);
            kpPYc30ZDWsfFRp.rjljd6i(h8UuVViM7KrVcu, JQAVH.aNB31q(hicDZW), vI3TfJlk);
            kpPYc30ZDWsfFRp.ivfTYNl(h8UuVViM7KrVcu);
            return h8UuVViM7KrVcu;
        } catch (BcXKTU e10) {
            throw e10.asInvalidProtocolBufferException().setUnfinishedMessage(h8UuVViM7KrVcu);
        } catch (PGzD6265 e11) {
            e = e11;
            if (e.getThrownFromInputStream()) {
                e = new PGzD6265((IOException) e);
            }
            throw e.setUnfinishedMessage(h8UuVViM7KrVcu);
        } catch (IOException e12) {
            if (e12.getCause() instanceof PGzD6265) {
                throw ((PGzD6265) e12.getCause());
            }
            throw new PGzD6265(e12).setUnfinishedMessage(h8UuVViM7KrVcu);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof PGzD6265) {
                throw ((PGzD6265) e13.getCause());
            }
            throw e13;
        }
    }

    @Override // com.google.protobuf.BgOcqi
    public int aXYSYCVY() {
        return qLLw0g(null);
    }

    public final int bsO5Vo(KpPYc30 kpPYc30) {
        return kpPYc30 == null ? TPlO3.eszJ2B0a().zDWsfFRp(this).osx7Pl0E(this) : kpPYc30.osx7Pl0E(this);
    }

    public void bzHsCEa(int i10) {
        this.memoizedHashCode = i10;
    }

    public Object c1pvtY(LNd998w lNd998w) {
        return mK94T(lNd998w, null, null);
    }

    public final boolean ceTXybVl() {
        return d3penA(this, true);
    }

    public Object eImdmIyv(LNd998w lNd998w, Object obj) {
        return mK94T(lNd998w, obj, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return TPlO3.eszJ2B0a().zDWsfFRp(this).aXYSYCVY(this, (H8UuVVi) obj);
        }
        return false;
    }

    public boolean f4bPf() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.protobuf.BgOcqi
    /* JADX INFO: renamed from: fIz14cTt, reason: merged with bridge method [inline-methods] */
    public final MY3jR eLbhX59K() {
        return (MY3jR) c1pvtY(LNd998w.NEW_BUILDER);
    }

    public int fk0tr() {
        return this.memoizedSerializedSize & IntCompanionObject.MAX_VALUE;
    }

    public int gA0EO() {
        return this.memoizedHashCode;
    }

    public int hashCode() {
        if (f4bPf()) {
            return n84TFkA9();
        }
        if (z3luKc()) {
            bzHsCEa(n84TFkA9());
        }
        return gA0EO();
    }

    @Override // com.google.protobuf.BgOcqi
    public void ivfTYNl(Lx1jI lx1jI) {
        TPlO3.eszJ2B0a().zDWsfFRp(this).oZ7qYn(this, Bv3FS.fIz14cTt(lx1jI));
    }

    public void jNLC3lHE(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & IntCompanionObject.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    @Override // com.google.protobuf.FsJiNjAN
    /* JADX INFO: renamed from: jdF33N, reason: merged with bridge method [inline-methods] */
    public final H8UuVVi eszJ2B0a() {
        return (H8UuVVi) c1pvtY(LNd998w.GET_DEFAULT_INSTANCE);
    }

    public H8UuVVi m7KrVcu() {
        return (H8UuVVi) c1pvtY(LNd998w.NEW_MUTABLE_INSTANCE);
    }

    public abstract Object mK94T(LNd998w lNd998w, Object obj, Object obj2);

    public void myMyVU() {
        TPlO3.eszJ2B0a().zDWsfFRp(this).ivfTYNl(this);
        sgXstV();
    }

    public int n84TFkA9() {
        return TPlO3.eszJ2B0a().zDWsfFRp(this).eLbhX59K(this);
    }

    public void oyaOvpOs() {
        jNLC3lHE(IntCompanionObject.MAX_VALUE);
    }

    @Override // com.google.protobuf.MY3jR
    public int qLLw0g(KpPYc30 kpPYc30) {
        if (!f4bPf()) {
            if (fk0tr() != Integer.MAX_VALUE) {
                return fk0tr();
            }
            int iBsO5Vo = bsO5Vo(kpPYc30);
            jNLC3lHE(iBsO5Vo);
            return iBsO5Vo;
        }
        int iBsO5Vo2 = bsO5Vo(kpPYc30);
        if (iBsO5Vo2 >= 0) {
            return iBsO5Vo2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iBsO5Vo2);
    }

    public Object rJCQt16() {
        return c1pvtY(LNd998w.BUILD_MESSAGE_INFO);
    }

    public void rtsRj() {
        this.memoizedHashCode = 0;
    }

    public final MY3jR sMxPLer() {
        return (MY3jR) c1pvtY(LNd998w.NEW_BUILDER);
    }

    public void sgXstV() {
        this.memoizedSerializedSize &= IntCompanionObject.MAX_VALUE;
    }

    public String toString() {
        return Kuh1mAB7.osx7Pl0E(this, super.toString());
    }

    public boolean z3luKc() {
        return gA0EO() == 0;
    }
}
