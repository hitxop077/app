package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class H8UuVVi extends androidx.datastore.preferences.protobuf.MY3jR {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, H8UuVVi> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected AjKBk unknownFields = AjKBk.eLbhX59K();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst extends androidx.datastore.preferences.protobuf.AAnYcst {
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
    public static abstract class MY3jR extends androidx.datastore.preferences.protobuf.MY3jR.AbstractC0595MY3jR {
        public final H8UuVVi njNibPNp;
        public H8UuVVi vo5p9AUA;

        public MY3jR(H8UuVVi h8UuVVi) {
            this.njNibPNp = h8UuVVi;
            if (h8UuVVi.wtGiK9b()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.vo5p9AUA = rtsRj();
        }

        public static void jAM6dcNA(Object obj, Object obj2) {
            Db8eU7XV.eszJ2B0a().zDWsfFRp(obj).eszJ2B0a(obj, obj2);
        }

        private H8UuVVi rtsRj() {
            return this.njNibPNp.ceTXybVl();
        }

        public void mTWLV() {
            H8UuVVi h8UuVViRtsRj = rtsRj();
            jAM6dcNA(h8UuVViRtsRj, this.vo5p9AUA);
            this.vo5p9AUA = h8UuVViRtsRj;
        }

        @Override // androidx.datastore.preferences.protobuf.FsJiNjAN
        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public H8UuVVi eszJ2B0a() {
            return this.njNibPNp;
        }

        public final H8UuVVi rjljd6i() {
            H8UuVVi h8UuVViYxejkub = yxejkub();
            if (h8UuVViYxejkub.eTQUrp()) {
                return h8UuVViYxejkub;
            }
            throw androidx.datastore.preferences.protobuf.MY3jR.AbstractC0595MY3jR.oZ7qYn(h8UuVViYxejkub);
        }

        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public MY3jR clone() {
            MY3jR mY3jRELbhX59K = eszJ2B0a().eLbhX59K();
            mY3jRELbhX59K.vo5p9AUA = yxejkub();
            return mY3jRELbhX59K;
        }

        public final void uYRSwDm() {
            if (this.vo5p9AUA.wtGiK9b()) {
                return;
            }
            mTWLV();
        }

        @Override // androidx.datastore.preferences.protobuf.BgOcqi.MY3jR
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public H8UuVVi yxejkub() {
            if (!this.vo5p9AUA.wtGiK9b()) {
                return this.vo5p9AUA;
            }
            this.vo5p9AUA.jdF33N();
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 extends SFMiYa {
    }

    public static H8UuVVi d3penA(H8UuVVi h8UuVVi, InputStream inputStream) {
        return zPJpxWz(f4bPf(h8UuVVi, HicDZW.dUI84(inputStream), VI3TfJlk.aXYSYCVY()));
    }

    public static Object egsKh(BgOcqi bgOcqi, String str, Object[] objArr) {
        return new Q5YIo(bgOcqi, str, objArr);
    }

    public static H8UuVVi f4bPf(H8UuVVi h8UuVVi, HicDZW hicDZW, VI3TfJlk vI3TfJlk) throws IMpOqqn {
        H8UuVVi h8UuVViCeTXybVl = h8UuVVi.ceTXybVl();
        try {
            D4KLUvX d4KLUvXZDWsfFRp = Db8eU7XV.eszJ2B0a().zDWsfFRp(h8UuVViCeTXybVl);
            d4KLUvXZDWsfFRp.rjljd6i(h8UuVViCeTXybVl, JQAVH.aNB31q(hicDZW), vI3TfJlk);
            d4KLUvXZDWsfFRp.ivfTYNl(h8UuVViCeTXybVl);
            return h8UuVViCeTXybVl;
        } catch (CPitRVD e10) {
            throw e10.asInvalidProtocolBufferException().setUnfinishedMessage(h8UuVViCeTXybVl);
        } catch (IMpOqqn e11) {
            e = e11;
            if (e.getThrownFromInputStream()) {
                e = new IMpOqqn((IOException) e);
            }
            throw e.setUnfinishedMessage(h8UuVViCeTXybVl);
        } catch (IOException e12) {
            if (e12.getCause() instanceof IMpOqqn) {
                throw ((IMpOqqn) e12.getCause());
            }
            throw new IMpOqqn(e12).setUnfinishedMessage(h8UuVViCeTXybVl);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof IMpOqqn) {
                throw ((IMpOqqn) e13.getCause());
            }
            throw e13;
        }
    }

    public static RkdvoZ.AAnYcst fk0tr(RkdvoZ.AAnYcst aAnYcst) {
        int size = aAnYcst.size();
        return aAnYcst.zPJpxWz(size == 0 ? 10 : size * 2);
    }

    public static Object mK94T(Method method, Object obj, Object... objArr) {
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

    public static void myMyVU(Class cls, H8UuVVi h8UuVVi) {
        h8UuVVi.gA0EO();
        defaultInstanceMap.put(cls, h8UuVVi);
    }

    public static H8UuVVi n84TFkA9(Class cls) {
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
        H8UuVVi h8UuVViEszJ2B0a = ((H8UuVVi) ZIAa4n.q1ORKN(cls)).eszJ2B0a();
        if (h8UuVViEszJ2B0a == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, h8UuVViEszJ2B0a);
        return h8UuVViEszJ2B0a;
    }

    public static final boolean nyeBEo(H8UuVVi h8UuVVi, boolean z10) {
        byte bByteValue = ((Byte) h8UuVVi.rJCQt16(LNd998w.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZDWsfFRp = Db8eU7XV.eszJ2B0a().zDWsfFRp(h8UuVVi).zDWsfFRp(h8UuVVi);
        if (z10) {
            h8UuVVi.jAM6dcNA(LNd998w.SET_MEMOIZED_IS_INITIALIZED, zZDWsfFRp ? h8UuVVi : null);
        }
        return zZDWsfFRp;
    }

    public static RkdvoZ.AAnYcst oyaOvpOs() {
        return TPlO3.zDWsfFRp();
    }

    public static H8UuVVi zPJpxWz(H8UuVVi h8UuVVi) throws IMpOqqn {
        if (h8UuVVi == null || h8UuVVi.eTQUrp()) {
            return h8UuVVi;
        }
        throw h8UuVVi.dUI84().asInvalidProtocolBufferException().setUnfinishedMessage(h8UuVVi);
    }

    @Override // androidx.datastore.preferences.protobuf.BgOcqi
    public int aXYSYCVY() {
        return osx7Pl0E(null);
    }

    @Override // androidx.datastore.preferences.protobuf.FsJiNjAN
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public final H8UuVVi eszJ2B0a() {
        return (H8UuVVi) rJCQt16(LNd998w.GET_DEFAULT_INSTANCE);
    }

    public int c1pvtY() {
        return this.memoizedSerializedSize & IntCompanionObject.MAX_VALUE;
    }

    public H8UuVVi ceTXybVl() {
        return (H8UuVVi) rJCQt16(LNd998w.NEW_MUTABLE_INSTANCE);
    }

    public boolean eImdmIyv() {
        return sMxPLer() == 0;
    }

    public final boolean eTQUrp() {
        return nyeBEo(this, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Db8eU7XV.eszJ2B0a().zDWsfFRp(this).aXYSYCVY(this, (H8UuVVi) obj);
        }
        return false;
    }

    public void gA0EO() {
        this.memoizedSerializedSize &= IntCompanionObject.MAX_VALUE;
    }

    public int hashCode() {
        if (wtGiK9b()) {
            return uTIfLNK0();
        }
        if (eImdmIyv()) {
            sgXstV(uTIfLNK0());
        }
        return sMxPLer();
    }

    public Object jAM6dcNA(LNd998w lNd998w, Object obj) {
        return rtsRj(lNd998w, obj, null);
    }

    public void jdF33N() {
        Db8eU7XV.eszJ2B0a().zDWsfFRp(this).ivfTYNl(this);
        gA0EO();
    }

    public final MY3jR mTWLV() {
        return (MY3jR) rJCQt16(LNd998w.NEW_BUILDER);
    }

    @Override // androidx.datastore.preferences.protobuf.MY3jR
    public int osx7Pl0E(D4KLUvX d4KLUvX) {
        if (!wtGiK9b()) {
            if (c1pvtY() != Integer.MAX_VALUE) {
                return c1pvtY();
            }
            int iUYRSwDm = uYRSwDm(d4KLUvX);
            ydGaB1bU(iUYRSwDm);
            return iUYRSwDm;
        }
        int iUYRSwDm2 = uYRSwDm(d4KLUvX);
        if (iUYRSwDm2 >= 0) {
            return iUYRSwDm2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iUYRSwDm2);
    }

    public void q1ORKN() {
        ydGaB1bU(IntCompanionObject.MAX_VALUE);
    }

    public void qLLw0g() {
        this.memoizedHashCode = 0;
    }

    public Object rJCQt16(LNd998w lNd998w) {
        return rtsRj(lNd998w, null, null);
    }

    public Object rjljd6i() {
        return rJCQt16(LNd998w.BUILD_MESSAGE_INFO);
    }

    public abstract Object rtsRj(LNd998w lNd998w, Object obj, Object obj2);

    public int sMxPLer() {
        return this.memoizedHashCode;
    }

    public void sgXstV(int i10) {
        this.memoizedHashCode = i10;
    }

    public String toString() {
        return Kuh1mAB7.osx7Pl0E(this, super.toString());
    }

    public int uTIfLNK0() {
        return Db8eU7XV.eszJ2B0a().zDWsfFRp(this).eLbhX59K(this);
    }

    public final int uYRSwDm(D4KLUvX d4KLUvX) {
        return d4KLUvX == null ? Db8eU7XV.eszJ2B0a().zDWsfFRp(this).osx7Pl0E(this) : d4KLUvX.osx7Pl0E(this);
    }

    public boolean wtGiK9b() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public void ydGaB1bU(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & IntCompanionObject.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.BgOcqi
    /* JADX INFO: renamed from: z3luKc, reason: merged with bridge method [inline-methods] */
    public final MY3jR eLbhX59K() {
        return (MY3jR) rJCQt16(LNd998w.NEW_BUILDER);
    }

    @Override // androidx.datastore.preferences.protobuf.BgOcqi
    public void zDWsfFRp(Lx1jI lx1jI) {
        Db8eU7XV.eszJ2B0a().zDWsfFRp(this).oZ7qYn(this, Bv3FS.fIz14cTt(lx1jI));
    }
}
