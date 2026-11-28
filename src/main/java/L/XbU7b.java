package L;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements I.XbU7b {
    public final Map aXYSYCVY;
    public final Map eLbhX59K;
    public OutputStream eszJ2B0a;
    public final HicDZW ivfTYNl = new HicDZW(this);
    public final I.N1vNRFSd zDWsfFRp;
    public static final Charset osx7Pl0E = Charset.forName("UTF-8");
    public static final I.LNd998w dUI84 = I.LNd998w.eszJ2B0a("key").aXYSYCVY(L.MY3jR.aXYSYCVY().eLbhX59K(1).eszJ2B0a()).eszJ2B0a();
    public static final I.LNd998w oZ7qYn = I.LNd998w.eszJ2B0a("value").aXYSYCVY(L.MY3jR.aXYSYCVY().eLbhX59K(2).eszJ2B0a()).eszJ2B0a();
    public static final I.N1vNRFSd rjljd6i = new I.N1vNRFSd() { // from class: L.N1vNRFSd
        @Override // I.AAnYcst
        public final void eszJ2B0a(Object obj, Object obj2) {
            XbU7b.osx7Pl0E((Map.Entry) obj, (I.XbU7b) obj2);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[LNd998w.MY3jR.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[LNd998w.MY3jR.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[LNd998w.MY3jR.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public XbU7b(OutputStream outputStream, Map map, Map map2, I.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = outputStream;
        this.aXYSYCVY = map;
        this.eLbhX59K = map2;
        this.zDWsfFRp = n1vNRFSd;
    }

    public static int bsO5Vo(I.LNd998w lNd998w) {
        LNd998w lNd998w2 = (LNd998w) lNd998w.eLbhX59K(LNd998w.class);
        if (lNd998w2 != null) {
            return lNd998w2.tag();
        }
        throw new I.RFQ3AA8("Field has no @Protobuf config");
    }

    public static ByteBuffer mTWLV(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static LNd998w n84TFkA9(I.LNd998w lNd998w) {
        LNd998w lNd998w2 = (LNd998w) lNd998w.eLbhX59K(LNd998w.class);
        if (lNd998w2 != null) {
            return lNd998w2;
        }
        throw new I.RFQ3AA8("Field has no @Protobuf config");
    }

    public static /* synthetic */ void osx7Pl0E(Map.Entry entry, I.XbU7b xbU7b) {
        xbU7b.eszJ2B0a(dUI84, entry.getKey());
        xbU7b.eszJ2B0a(oZ7qYn, entry.getValue());
    }

    public final void c1pvtY(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.eszJ2B0a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.eszJ2B0a.write(((int) j10) & 127);
    }

    public I.XbU7b dUI84(I.LNd998w lNd998w, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        sMxPLer((bsO5Vo(lNd998w) << 3) | 1);
        this.eszJ2B0a.write(mTWLV(8).putDouble(d10).array());
        return this;
    }

    @Override // I.XbU7b
    public I.XbU7b eszJ2B0a(I.LNd998w lNd998w, Object obj) {
        return rjljd6i(lNd998w, obj, true);
    }

    @Override // I.XbU7b
    public I.XbU7b ivfTYNl(I.LNd998w lNd998w, double d10) {
        return dUI84(lNd998w, d10, true);
    }

    public final XbU7b jAM6dcNA(I.N1vNRFSd n1vNRFSd, I.LNd998w lNd998w, Object obj, boolean z10) throws IOException {
        long jRJCQt16 = rJCQt16(n1vNRFSd, obj);
        if (z10 && jRJCQt16 == 0) {
            return this;
        }
        sMxPLer((bsO5Vo(lNd998w) << 3) | 2);
        c1pvtY(jRJCQt16);
        n1vNRFSd.eszJ2B0a(obj, this);
        return this;
    }

    public I.XbU7b oZ7qYn(I.LNd998w lNd998w, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        sMxPLer((bsO5Vo(lNd998w) << 3) | 5);
        this.eszJ2B0a.write(mTWLV(4).putFloat(f10).array());
        return this;
    }

    public XbU7b oyaOvpOs(Object obj) {
        if (obj == null) {
            return this;
        }
        I.N1vNRFSd n1vNRFSd = (I.N1vNRFSd) this.aXYSYCVY.get(obj.getClass());
        if (n1vNRFSd != null) {
            n1vNRFSd.eszJ2B0a(obj, this);
            return this;
        }
        throw new I.RFQ3AA8("No encoder for " + obj.getClass());
    }

    @Override // I.XbU7b
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public XbU7b eLbhX59K(I.LNd998w lNd998w, long j10) {
        return uTIfLNK0(lNd998w, j10, true);
    }

    public XbU7b qLLw0g(I.LNd998w lNd998w, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            LNd998w lNd998wN84TFkA9 = n84TFkA9(lNd998w);
            int i11 = MY3jR.eszJ2B0a[lNd998wN84TFkA9.intEncoding().ordinal()];
            if (i11 == 1) {
                sMxPLer(lNd998wN84TFkA9.tag() << 3);
                sMxPLer(i10);
                return this;
            }
            if (i11 == 2) {
                sMxPLer(lNd998wN84TFkA9.tag() << 3);
                sMxPLer((i10 << 1) ^ (i10 >> 31));
                return this;
            }
            if (i11 == 3) {
                sMxPLer((lNd998wN84TFkA9.tag() << 3) | 5);
                this.eszJ2B0a.write(mTWLV(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    public final long rJCQt16(I.N1vNRFSd n1vNRFSd, Object obj) throws IOException {
        AAnYcst aAnYcst = new AAnYcst();
        try {
            OutputStream outputStream = this.eszJ2B0a;
            this.eszJ2B0a = aAnYcst;
            try {
                n1vNRFSd.eszJ2B0a(obj, this);
                this.eszJ2B0a = outputStream;
                long jEszJ2B0a = aAnYcst.eszJ2B0a();
                aAnYcst.close();
                return jEszJ2B0a;
            } catch (Throwable th2) {
                this.eszJ2B0a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                aAnYcst.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public I.XbU7b rjljd6i(I.LNd998w lNd998w, Object obj, boolean z10) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    sMxPLer((bsO5Vo(lNd998w) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(osx7Pl0E);
                    sMxPLer(bytes.length);
                    this.eszJ2B0a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it2 = ((Collection) obj).iterator();
                while (it2.hasNext()) {
                    rjljd6i(lNd998w, it2.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it3 = ((Map) obj).entrySet().iterator();
                while (it3.hasNext()) {
                    jAM6dcNA(rjljd6i, lNd998w, (Map.Entry) it3.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return dUI84(lNd998w, ((Double) obj).doubleValue(), z10);
                }
                if (obj instanceof Float) {
                    return oZ7qYn(lNd998w, ((Float) obj).floatValue(), z10);
                }
                if (obj instanceof Number) {
                    return uTIfLNK0(lNd998w, ((Number) obj).longValue(), z10);
                }
                if (obj instanceof Boolean) {
                    return yxejkub(lNd998w, ((Boolean) obj).booleanValue(), z10);
                }
                if (!(obj instanceof byte[])) {
                    I.N1vNRFSd n1vNRFSd = (I.N1vNRFSd) this.aXYSYCVY.get(obj.getClass());
                    if (n1vNRFSd != null) {
                        return jAM6dcNA(n1vNRFSd, lNd998w, obj, z10);
                    }
                    I.W7Cnq5 w7Cnq5 = (I.W7Cnq5) this.eLbhX59K.get(obj.getClass());
                    if (w7Cnq5 != null) {
                        return rtsRj(w7Cnq5, lNd998w, obj, z10);
                    }
                    if (obj instanceof RFQ3AA8) {
                        return zDWsfFRp(lNd998w, ((RFQ3AA8) obj).getNumber());
                    }
                    return obj instanceof Enum ? zDWsfFRp(lNd998w, ((Enum) obj).ordinal()) : jAM6dcNA(this.zDWsfFRp, lNd998w, obj, z10);
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    sMxPLer((bsO5Vo(lNd998w) << 3) | 2);
                    sMxPLer(bArr.length);
                    this.eszJ2B0a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final XbU7b rtsRj(I.W7Cnq5 w7Cnq5, I.LNd998w lNd998w, Object obj, boolean z10) {
        this.ivfTYNl.aXYSYCVY(lNd998w, z10);
        w7Cnq5.eszJ2B0a(obj, this.ivfTYNl);
        return this;
    }

    public final void sMxPLer(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.eszJ2B0a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.eszJ2B0a.write(i10 & 127);
    }

    public XbU7b uTIfLNK0(I.LNd998w lNd998w, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            LNd998w lNd998wN84TFkA9 = n84TFkA9(lNd998w);
            int i10 = MY3jR.eszJ2B0a[lNd998wN84TFkA9.intEncoding().ordinal()];
            if (i10 == 1) {
                sMxPLer(lNd998wN84TFkA9.tag() << 3);
                c1pvtY(j10);
                return this;
            }
            if (i10 == 2) {
                sMxPLer(lNd998wN84TFkA9.tag() << 3);
                c1pvtY((j10 >> 63) ^ (j10 << 1));
                return this;
            }
            if (i10 == 3) {
                sMxPLer((lNd998wN84TFkA9.tag() << 3) | 1);
                this.eszJ2B0a.write(mTWLV(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    @Override // I.XbU7b
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public XbU7b aXYSYCVY(I.LNd998w lNd998w, boolean z10) {
        return yxejkub(lNd998w, z10, true);
    }

    public XbU7b yxejkub(I.LNd998w lNd998w, boolean z10, boolean z11) {
        return qLLw0g(lNd998w, z10 ? 1 : 0, z11);
    }

    @Override // I.XbU7b
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public XbU7b zDWsfFRp(I.LNd998w lNd998w, int i10) {
        return qLLw0g(lNd998w, i10, true);
    }
}
