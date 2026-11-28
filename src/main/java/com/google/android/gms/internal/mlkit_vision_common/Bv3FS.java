package com.google.android.gms.internal.mlkit_vision_common;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS implements I.XbU7b {
    public static final I.LNd998w dUI84;
    public static final I.LNd998w oZ7qYn;
    public static final Charset osx7Pl0E = Charset.forName("UTF-8");
    public static final I.N1vNRFSd rjljd6i;
    public final Map aXYSYCVY;
    public final Map eLbhX59K;
    public OutputStream eszJ2B0a;
    public final VI3TfJlk ivfTYNl = new VI3TfJlk(this);
    public final I.N1vNRFSd zDWsfFRp;

    static {
        I.LNd998w.AAnYcst aAnYcstEszJ2B0a = I.LNd998w.eszJ2B0a("key");
        XbU7b xbU7b = new XbU7b();
        xbU7b.eszJ2B0a(1);
        dUI84 = aAnYcstEszJ2B0a.aXYSYCVY(xbU7b.aXYSYCVY()).eszJ2B0a();
        I.LNd998w.AAnYcst aAnYcstEszJ2B0a2 = I.LNd998w.eszJ2B0a("value");
        XbU7b xbU7b2 = new XbU7b();
        xbU7b2.eszJ2B0a(2);
        oZ7qYn = aAnYcstEszJ2B0a2.aXYSYCVY(xbU7b2.aXYSYCVY()).eszJ2B0a();
        rjljd6i = new I.N1vNRFSd() { // from class: com.google.android.gms.internal.mlkit_vision_common.Lx1jI
            @Override // I.AAnYcst
            public final void eszJ2B0a(Object obj, Object obj2) {
                Bv3FS.q1ORKN((Map.Entry) obj, (I.XbU7b) obj2);
            }
        };
    }

    public Bv3FS(OutputStream outputStream, Map map, Map map2, I.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = outputStream;
        this.aXYSYCVY = map;
        this.eLbhX59K = map2;
        this.zDWsfFRp = n1vNRFSd;
    }

    private static ByteBuffer jAM6dcNA(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void oyaOvpOs(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.eszJ2B0a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.eszJ2B0a.write(((int) j10) & 127);
    }

    public static /* synthetic */ void q1ORKN(Map.Entry entry, I.XbU7b xbU7b) {
        xbU7b.eszJ2B0a(dUI84, entry.getKey());
        xbU7b.eszJ2B0a(oZ7qYn, entry.getValue());
    }

    private final void rtsRj(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.eszJ2B0a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.eszJ2B0a.write(i10 & 127);
    }

    private static int uTIfLNK0(I.LNd998w lNd998w) {
        JQAVH jqavh = (JQAVH) lNd998w.eLbhX59K(JQAVH.class);
        if (jqavh != null) {
            return jqavh.zza();
        }
        throw new I.RFQ3AA8("Field has no @Protobuf config");
    }

    private final long uYRSwDm(I.N1vNRFSd n1vNRFSd, Object obj) throws IOException {
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        try {
            OutputStream outputStream = this.eszJ2B0a;
            this.eszJ2B0a = w7Cnq5;
            try {
                n1vNRFSd.eszJ2B0a(obj, this);
                this.eszJ2B0a = outputStream;
                long jEszJ2B0a = w7Cnq5.eszJ2B0a();
                w7Cnq5.close();
                return jEszJ2B0a;
            } catch (Throwable th2) {
                this.eszJ2B0a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                w7Cnq5.close();
            } catch (Throwable th4) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                } catch (Exception unused) {
                }
            }
            throw th3;
        }
    }

    public static JQAVH yxejkub(I.LNd998w lNd998w) {
        JQAVH jqavh = (JQAVH) lNd998w.eLbhX59K(JQAVH.class);
        if (jqavh != null) {
            return jqavh;
        }
        throw new I.RFQ3AA8("Field has no @Protobuf config");
    }

    @Override // I.XbU7b
    public final /* synthetic */ I.XbU7b aXYSYCVY(I.LNd998w lNd998w, boolean z10) throws IOException {
        rjljd6i(lNd998w, z10 ? 1 : 0, true);
        return this;
    }

    public final I.XbU7b dUI84(I.LNd998w lNd998w, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        rtsRj((uTIfLNK0(lNd998w) << 3) | 5);
        this.eszJ2B0a.write(jAM6dcNA(4).putFloat(f10).array());
        return this;
    }

    @Override // I.XbU7b
    public final /* synthetic */ I.XbU7b eLbhX59K(I.LNd998w lNd998w, long j10) throws IOException {
        zPJpxWz(lNd998w, j10, true);
        return this;
    }

    @Override // I.XbU7b
    public final I.XbU7b eszJ2B0a(I.LNd998w lNd998w, Object obj) throws IOException {
        oZ7qYn(lNd998w, obj, true);
        return this;
    }

    @Override // I.XbU7b
    public final I.XbU7b ivfTYNl(I.LNd998w lNd998w, double d10) throws IOException {
        osx7Pl0E(lNd998w, d10, true);
        return this;
    }

    public final Bv3FS mTWLV(I.N1vNRFSd n1vNRFSd, I.LNd998w lNd998w, Object obj, boolean z10) throws IOException {
        long jUYRSwDm = uYRSwDm(n1vNRFSd, obj);
        if (z10 && jUYRSwDm == 0) {
            return this;
        }
        rtsRj((uTIfLNK0(lNd998w) << 3) | 2);
        oyaOvpOs(jUYRSwDm);
        n1vNRFSd.eszJ2B0a(obj, this);
        return this;
    }

    public final I.XbU7b oZ7qYn(I.LNd998w lNd998w, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    rtsRj((uTIfLNK0(lNd998w) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(osx7Pl0E);
                    rtsRj(bytes.length);
                    this.eszJ2B0a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it2 = ((Collection) obj).iterator();
                while (it2.hasNext()) {
                    oZ7qYn(lNd998w, it2.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it3 = ((Map) obj).entrySet().iterator();
                while (it3.hasNext()) {
                    mTWLV(rjljd6i, lNd998w, (Map.Entry) it3.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    osx7Pl0E(lNd998w, ((Double) obj).doubleValue(), z10);
                    return this;
                }
                if (obj instanceof Float) {
                    dUI84(lNd998w, ((Float) obj).floatValue(), z10);
                    return this;
                }
                if (obj instanceof Number) {
                    zPJpxWz(lNd998w, ((Number) obj).longValue(), z10);
                    return this;
                }
                if (obj instanceof Boolean) {
                    rjljd6i(lNd998w, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    I.N1vNRFSd n1vNRFSd = (I.N1vNRFSd) this.aXYSYCVY.get(obj.getClass());
                    if (n1vNRFSd != null) {
                        mTWLV(n1vNRFSd, lNd998w, obj, z10);
                        return this;
                    }
                    I.W7Cnq5 w7Cnq5 = (I.W7Cnq5) this.eLbhX59K.get(obj.getClass());
                    if (w7Cnq5 != null) {
                        rJCQt16(w7Cnq5, lNd998w, obj, z10);
                        return this;
                    }
                    if (obj instanceof GU39Hcg) {
                        rjljd6i(lNd998w, ((GU39Hcg) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        rjljd6i(lNd998w, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    mTWLV(this.zDWsfFRp, lNd998w, obj, z10);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    rtsRj((uTIfLNK0(lNd998w) << 3) | 2);
                    rtsRj(bArr.length);
                    this.eszJ2B0a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final I.XbU7b osx7Pl0E(I.LNd998w lNd998w, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        rtsRj((uTIfLNK0(lNd998w) << 3) | 1);
        this.eszJ2B0a.write(jAM6dcNA(8).putDouble(d10).array());
        return this;
    }

    public final Bv3FS qLLw0g(Object obj) {
        if (obj == null) {
            return this;
        }
        I.N1vNRFSd n1vNRFSd = (I.N1vNRFSd) this.aXYSYCVY.get(obj.getClass());
        if (n1vNRFSd == null) {
            throw new I.RFQ3AA8("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        n1vNRFSd.eszJ2B0a(obj, this);
        return this;
    }

    public final Bv3FS rJCQt16(I.W7Cnq5 w7Cnq5, I.LNd998w lNd998w, Object obj, boolean z10) {
        this.ivfTYNl.eszJ2B0a(lNd998w, z10);
        w7Cnq5.eszJ2B0a(obj, this.ivfTYNl);
        return this;
    }

    public final Bv3FS rjljd6i(I.LNd998w lNd998w, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            JQAVH jqavhYxejkub = yxejkub(lNd998w);
            HicDZW hicDZW = HicDZW.DEFAULT;
            int iOrdinal = jqavhYxejkub.zzb().ordinal();
            if (iOrdinal == 0) {
                rtsRj(jqavhYxejkub.zza() << 3);
                rtsRj(i10);
                return this;
            }
            if (iOrdinal == 1) {
                rtsRj(jqavhYxejkub.zza() << 3);
                rtsRj((i10 + i10) ^ (i10 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                rtsRj((jqavhYxejkub.zza() << 3) | 5);
                this.eszJ2B0a.write(jAM6dcNA(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    @Override // I.XbU7b
    public final /* synthetic */ I.XbU7b zDWsfFRp(I.LNd998w lNd998w, int i10) throws IOException {
        rjljd6i(lNd998w, i10, true);
        return this;
    }

    public final Bv3FS zPJpxWz(I.LNd998w lNd998w, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            JQAVH jqavhYxejkub = yxejkub(lNd998w);
            HicDZW hicDZW = HicDZW.DEFAULT;
            int iOrdinal = jqavhYxejkub.zzb().ordinal();
            if (iOrdinal == 0) {
                rtsRj(jqavhYxejkub.zza() << 3);
                oyaOvpOs(j10);
                return this;
            }
            if (iOrdinal == 1) {
                rtsRj(jqavhYxejkub.zza() << 3);
                oyaOvpOs((j10 >> 63) ^ (j10 + j10));
                return this;
            }
            if (iOrdinal == 2) {
                rtsRj((jqavhYxejkub.zza() << 3) | 1);
                this.eszJ2B0a.write(jAM6dcNA(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }
}
