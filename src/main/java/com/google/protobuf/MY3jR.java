package com.google.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements BgOcqi {
    protected int memoizedHashCode = 0;

    public static void dUI84(Iterable iterable, List list) {
        AbstractC0904MY3jR.uYRSwDm(iterable, list);
    }

    public byte[] mTWLV() {
        try {
            byte[] bArr = new byte[aXYSYCVY()];
            Lx1jI lx1jIKOOHmYh = Lx1jI.kOOHmYh(bArr);
            ivfTYNl(lx1jIKOOHmYh);
            lx1jIKOOHmYh.zDWsfFRp();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(q1ORKN("byte array"), e10);
        }
    }

    public final String q1ORKN(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract int qLLw0g(KpPYc30 kpPYc30);

    public BcXKTU uYRSwDm() {
        return new BcXKTU(this);
    }

    /* JADX INFO: renamed from: com.google.protobuf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC0904MY3jR implements BgOcqi.MY3jR {
        public static void mTWLV(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        public static BcXKTU rJCQt16(BgOcqi bgOcqi) {
            return new BcXKTU(bgOcqi);
        }

        public static void uYRSwDm(Iterable iterable, List list) {
            RkdvoZ.eszJ2B0a(iterable);
            if (!(iterable instanceof Qq2TyU2J)) {
                if (iterable instanceof B7egvu) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    mTWLV(iterable, list);
                    return;
                }
            }
            List listUYRSwDm = ((Qq2TyU2J) iterable).uYRSwDm();
            Qq2TyU2J qq2TyU2J = (Qq2TyU2J) list;
            int size = list.size();
            for (Object obj : listUYRSwDm) {
                if (obj == null) {
                    String str = "Element at index " + (qq2TyU2J.size() - size) + " is null.";
                    for (int size2 = qq2TyU2J.size() - 1; size2 >= size; size2--) {
                        qq2TyU2J.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof GU39Hcg) {
                    qq2TyU2J.gOqrBax((GU39Hcg) obj);
                } else {
                    qq2TyU2J.add((String) obj);
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0905MY3jR extends FilterInputStream {
            public int njNibPNp;

            public C0905MY3jR(InputStream inputStream, int i10) {
                super(inputStream);
                this.njNibPNp = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.njNibPNp);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.njNibPNp <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.njNibPNp--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) {
                int iSkip = (int) super.skip(Math.min(j10, this.njNibPNp));
                if (iSkip >= 0) {
                    this.njNibPNp -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.njNibPNp;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.njNibPNp -= i13;
                }
                return i13;
            }
        }
    }
}
