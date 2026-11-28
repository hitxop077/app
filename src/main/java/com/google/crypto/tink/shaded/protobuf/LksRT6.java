package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LksRT6 extends com.google.crypto.tink.shaded.protobuf.MY3jR {
    private static Map<Object, LksRT6> defaultInstanceMap = new ConcurrentHashMap();
    protected ROakya unknownFields = ROakya.ivfTYNl();
    protected int memoizedSerializedSize = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends com.google.crypto.tink.shaded.protobuf.AAnYcst {
        public final LksRT6 aXYSYCVY;

        public AAnYcst(LksRT6 lksRT6) {
            this.aXYSYCVY = lksRT6;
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
    public static abstract class MY3jR extends com.google.crypto.tink.shaded.protobuf.MY3jR.AbstractC0883MY3jR {
        public boolean gmzPK = false;
        public final LksRT6 njNibPNp;
        public LksRT6 vo5p9AUA;

        public MY3jR(LksRT6 lksRT6) {
            this.njNibPNp = lksRT6;
            this.vo5p9AUA = (LksRT6) lksRT6.rJCQt16(LNd998w.NEW_MUTABLE_INSTANCE);
        }

        public MY3jR bsO5Vo(LksRT6 lksRT6) {
            jAM6dcNA();
            sMxPLer(this.vo5p9AUA, lksRT6);
            return this;
        }

        public final void jAM6dcNA() {
            if (this.gmzPK) {
                rtsRj();
                this.gmzPK = false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.QLaNltKD.MY3jR
        /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
        public LksRT6 yxejkub() {
            if (this.gmzPK) {
                return this.vo5p9AUA;
            }
            this.vo5p9AUA.mK94T();
            this.gmzPK = true;
            return this.vo5p9AUA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MY3jR.AbstractC0883MY3jR
        /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
        public MY3jR rjljd6i(LksRT6 lksRT6) {
            return bsO5Vo(lksRT6);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.YcaGN
        /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
        public LksRT6 eszJ2B0a() {
            return this.njNibPNp;
        }

        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public MY3jR clone() {
            MY3jR mY3jRELbhX59K = eszJ2B0a().eLbhX59K();
            mY3jRELbhX59K.bsO5Vo(yxejkub());
            return mY3jRELbhX59K;
        }

        public void rtsRj() {
            LksRT6 lksRT6 = (LksRT6) this.vo5p9AUA.rJCQt16(LNd998w.NEW_MUTABLE_INSTANCE);
            sMxPLer(lksRT6, this.vo5p9AUA);
            this.vo5p9AUA = lksRT6;
        }

        public final void sMxPLer(LksRT6 lksRT6, LksRT6 lksRT7) {
            DrXCNOo9.eszJ2B0a().zDWsfFRp(lksRT6).eszJ2B0a(lksRT6, lksRT7);
        }

        public final LksRT6 uYRSwDm() {
            LksRT6 lksRT6Yxejkub = yxejkub();
            if (lksRT6Yxejkub.c1pvtY()) {
                return lksRT6Yxejkub;
            }
            throw com.google.crypto.tink.shaded.protobuf.MY3jR.AbstractC0883MY3jR.uTIfLNK0(lksRT6Yxejkub);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends U080F {
    }

    public static void ceTXybVl(Class cls, LksRT6 lksRT6) {
        defaultInstanceMap.put(cls, lksRT6);
    }

    public static final boolean eImdmIyv(LksRT6 lksRT6, boolean z10) {
        byte bByteValue = ((Byte) lksRT6.rJCQt16(LNd998w.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZDWsfFRp = DrXCNOo9.eszJ2B0a().zDWsfFRp(lksRT6).zDWsfFRp(lksRT6);
        if (z10) {
            lksRT6.jAM6dcNA(LNd998w.SET_MEMOIZED_IS_INITIALIZED, zZDWsfFRp ? lksRT6 : null);
        }
        return zZDWsfFRp;
    }

    public static IMpOqqn.LNd998w eTQUrp(IMpOqqn.LNd998w lNd998w) {
        int size = lNd998w.size();
        return lNd998w.zPJpxWz(size == 0 ? 10 : size * 2);
    }

    public static LksRT6 egsKh(LksRT6 lksRT6, byte[] bArr, int i10, int i11, Gyx10a gyx10a) throws PGzD6265 {
        LksRT6 lksRT7 = (LksRT6) lksRT6.rJCQt16(LNd998w.NEW_MUTABLE_INSTANCE);
        try {
            CuakH3s9 cuakH3s9ZDWsfFRp = DrXCNOo9.eszJ2B0a().zDWsfFRp(lksRT7);
            cuakH3s9ZDWsfFRp.oZ7qYn(lksRT7, bArr, i10, i10 + i11, new N1vNRFSd.MY3jR(gyx10a));
            cuakH3s9ZDWsfFRp.ivfTYNl(lksRT7);
            if (lksRT7.memoizedHashCode == 0) {
                return lksRT7;
            }
            throw new RuntimeException();
        } catch (IOException e10) {
            if (e10.getCause() instanceof PGzD6265) {
                throw ((PGzD6265) e10.getCause());
            }
            throw new PGzD6265(e10.getMessage()).setUnfinishedMessage(lksRT7);
        } catch (IndexOutOfBoundsException unused) {
            throw PGzD6265.truncatedMessage().setUnfinishedMessage(lksRT7);
        }
    }

    public static LksRT6 fk0tr(LksRT6 lksRT6, HicDZW hicDZW, Gyx10a gyx10a) throws PGzD6265 {
        JQAVH jqavhNewCodedInput = hicDZW.newCodedInput();
        LksRT6 lksRT6Z3luKc = z3luKc(lksRT6, jqavhNewCodedInput, gyx10a);
        try {
            jqavhNewCodedInput.eszJ2B0a(0);
            return lksRT6Z3luKc;
        } catch (PGzD6265 e10) {
            throw e10.setUnfinishedMessage(lksRT6Z3luKc);
        }
    }

    public static LksRT6 gA0EO(LksRT6 lksRT6, byte[] bArr, Gyx10a gyx10a) {
        return uYRSwDm(egsKh(lksRT6, bArr, 0, bArr.length, gyx10a));
    }

    public static LksRT6 jdF33N(LksRT6 lksRT6, HicDZW hicDZW, Gyx10a gyx10a) {
        return uYRSwDm(fk0tr(lksRT6, hicDZW, gyx10a));
    }

    public static LksRT6 n84TFkA9(Class cls) {
        LksRT6 lksRT6 = defaultInstanceMap.get(cls);
        if (lksRT6 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                lksRT6 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (lksRT6 != null) {
            return lksRT6;
        }
        LksRT6 lksRT6EszJ2B0a = ((LksRT6) AjKBk.zPJpxWz(cls)).eszJ2B0a();
        if (lksRT6EszJ2B0a == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, lksRT6EszJ2B0a);
        return lksRT6EszJ2B0a;
    }

    public static IMpOqqn.LNd998w oyaOvpOs() {
        return B7egvu.zDWsfFRp();
    }

    public static Object sMxPLer(Method method, Object obj, Object... objArr) {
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

    public static LksRT6 uYRSwDm(LksRT6 lksRT6) throws PGzD6265 {
        if (lksRT6 == null || lksRT6.c1pvtY()) {
            return lksRT6;
        }
        throw lksRT6.qLLw0g().asInvalidProtocolBufferException().setUnfinishedMessage(lksRT6);
    }

    public static Object wtGiK9b(QLaNltKD qLaNltKD, String str, Object[] objArr) {
        return new Db8eU7XV(qLaNltKD, str, objArr);
    }

    public static LksRT6 z3luKc(LksRT6 lksRT6, JQAVH jqavh, Gyx10a gyx10a) throws PGzD6265 {
        LksRT6 lksRT7 = (LksRT6) lksRT6.rJCQt16(LNd998w.NEW_MUTABLE_INSTANCE);
        try {
            CuakH3s9 cuakH3s9ZDWsfFRp = DrXCNOo9.eszJ2B0a().zDWsfFRp(lksRT7);
            cuakH3s9ZDWsfFRp.rjljd6i(lksRT7, Lx1jI.aNB31q(jqavh), gyx10a);
            cuakH3s9ZDWsfFRp.ivfTYNl(lksRT7);
            return lksRT7;
        } catch (IOException e10) {
            if (e10.getCause() instanceof PGzD6265) {
                throw ((PGzD6265) e10.getCause());
            }
            throw new PGzD6265(e10.getMessage()).setUnfinishedMessage(lksRT7);
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof PGzD6265) {
                throw ((PGzD6265) e11.getCause());
            }
            throw e11;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.QLaNltKD
    public int aXYSYCVY() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = DrXCNOo9.eszJ2B0a().zDWsfFRp(this).osx7Pl0E(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.YcaGN
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public final LksRT6 eszJ2B0a() {
        return (LksRT6) rJCQt16(LNd998w.GET_DEFAULT_INSTANCE);
    }

    public final boolean c1pvtY() {
        return eImdmIyv(this, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.QLaNltKD
    /* JADX INFO: renamed from: d3penA, reason: merged with bridge method [inline-methods] */
    public final MY3jR zDWsfFRp() {
        MY3jR mY3jR = (MY3jR) rJCQt16(LNd998w.NEW_BUILDER);
        mY3jR.bsO5Vo(this);
        return mY3jR;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MY3jR
    public int dUI84() {
        return this.memoizedSerializedSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (eszJ2B0a().getClass().isInstance(obj)) {
            return DrXCNOo9.eszJ2B0a().zDWsfFRp(this).aXYSYCVY(this, (LksRT6) obj);
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iELbhX59K = DrXCNOo9.eszJ2B0a().zDWsfFRp(this).eLbhX59K(this);
        this.memoizedHashCode = iELbhX59K;
        return iELbhX59K;
    }

    public Object jAM6dcNA(LNd998w lNd998w, Object obj) {
        return rtsRj(lNd998w, obj, null);
    }

    public void mK94T() {
        DrXCNOo9.eszJ2B0a().zDWsfFRp(this).ivfTYNl(this);
    }

    public final MY3jR mTWLV() {
        return (MY3jR) rJCQt16(LNd998w.NEW_BUILDER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.QLaNltKD
    /* JADX INFO: renamed from: nyeBEo, reason: merged with bridge method [inline-methods] */
    public final MY3jR eLbhX59K() {
        return (MY3jR) rJCQt16(LNd998w.NEW_BUILDER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.QLaNltKD
    public void oZ7qYn(Bv3FS bv3FS) {
        DrXCNOo9.eszJ2B0a().zDWsfFRp(this).zPJpxWz(this, VVpVRy.fIz14cTt(bv3FS));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MY3jR
    public void q1ORKN(int i10) {
        this.memoizedSerializedSize = i10;
    }

    public Object rJCQt16(LNd998w lNd998w) {
        return rtsRj(lNd998w, null, null);
    }

    public abstract Object rtsRj(LNd998w lNd998w, Object obj, Object obj2);

    public String toString() {
        return CWlPQz9u.ivfTYNl(this, super.toString());
    }

    public Object uTIfLNK0() {
        return rJCQt16(LNd998w.BUILD_MESSAGE_INFO);
    }
}
