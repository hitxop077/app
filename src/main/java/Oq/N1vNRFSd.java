package Oq;

import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.client.internal.SFContainerImpl;
import p090cr.Kuh1mAB7;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static final LNd998w[] aXYSYCVY;
    public static final Map eLbhX59K;
    public static final N1vNRFSd eszJ2B0a;

    static {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        eszJ2B0a = n1vNRFSd;
        LNd998w lNd998w = new LNd998w(LNd998w.zPJpxWz, "");
        p090cr.GU39Hcg gU39Hcg = LNd998w.dUI84;
        LNd998w lNd998w2 = new LNd998w(gU39Hcg, "GET");
        LNd998w lNd998w3 = new LNd998w(gU39Hcg, "POST");
        p090cr.GU39Hcg gU39Hcg2 = LNd998w.oZ7qYn;
        LNd998w lNd998w4 = new LNd998w(gU39Hcg2, "/");
        LNd998w lNd998w5 = new LNd998w(gU39Hcg2, "/index.html");
        p090cr.GU39Hcg gU39Hcg3 = LNd998w.rjljd6i;
        LNd998w lNd998w6 = new LNd998w(gU39Hcg3, "http");
        LNd998w lNd998w7 = new LNd998w(gU39Hcg3, "https");
        p090cr.GU39Hcg gU39Hcg4 = LNd998w.osx7Pl0E;
        aXYSYCVY = new LNd998w[]{lNd998w, lNd998w2, lNd998w3, lNd998w4, lNd998w5, lNd998w6, lNd998w7, new LNd998w(gU39Hcg4, "200"), new LNd998w(gU39Hcg4, "204"), new LNd998w(gU39Hcg4, "206"), new LNd998w(gU39Hcg4, "304"), new LNd998w(gU39Hcg4, "400"), new LNd998w(gU39Hcg4, "404"), new LNd998w(gU39Hcg4, p497q7.SFMiYa.SERVER_ERROR_500), new LNd998w("accept-charset", ""), new LNd998w("accept-encoding", "gzip, deflate"), new LNd998w("accept-language", ""), new LNd998w("accept-ranges", ""), new LNd998w("accept", ""), new LNd998w("access-control-allow-origin", ""), new LNd998w("age", ""), new LNd998w("allow", ""), new LNd998w("authorization", ""), new LNd998w(AddMoneyConstants.CACHE_CONTROL, ""), new LNd998w("content-disposition", ""), new LNd998w("content-encoding", ""), new LNd998w("content-language", ""), new LNd998w("content-length", ""), new LNd998w("content-location", ""), new LNd998w("content-range", ""), new LNd998w(SDKConstants.content_type, ""), new LNd998w("cookie", ""), new LNd998w("date", ""), new LNd998w("etag", ""), new LNd998w("expect", ""), new LNd998w("expires", ""), new LNd998w("from", ""), new LNd998w("host", ""), new LNd998w("if-match", ""), new LNd998w("if-modified-since", ""), new LNd998w("if-none-match", ""), new LNd998w("if-range", ""), new LNd998w("if-unmodified-since", ""), new LNd998w("last-modified", ""), new LNd998w("link", ""), new LNd998w("location", ""), new LNd998w("max-forwards", ""), new LNd998w("proxy-authenticate", ""), new LNd998w(p497q7.SFMiYa.SHEROES_AUTHORIZATION_KEY, ""), new LNd998w("range", ""), new LNd998w(SDKConstants.REFERER, ""), new LNd998w(SFContainerImpl.REFRESH_TAG, ""), new LNd998w("retry-after", ""), new LNd998w("server", ""), new LNd998w("set-cookie", ""), new LNd998w("strict-transport-security", ""), new LNd998w("transfer-encoding", ""), new LNd998w(ContactsConstant.USER_AGENT, ""), new LNd998w("vary", ""), new LNd998w("via", ""), new LNd998w("www-authenticate", "")};
        eLbhX59K = n1vNRFSd.zDWsfFRp();
    }

    public final Map aXYSYCVY() {
        return eLbhX59K;
    }

    public final LNd998w[] eLbhX59K() {
        return aXYSYCVY;
    }

    public final p090cr.GU39Hcg eszJ2B0a(p090cr.GU39Hcg name) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        int size = name.size();
        for (int i10 = 0; i10 < size; i10++) {
            byte b10 = name.getByte(i10);
            if (65 <= b10 && b10 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.utf8());
            }
        }
        return name;
    }

    public final Map zDWsfFRp() {
        LNd998w[] lNd998wArr = aXYSYCVY;
        LinkedHashMap linkedHashMap = new LinkedHashMap(lNd998wArr.length, 1.0f);
        int length = lNd998wArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            LNd998w[] lNd998wArr2 = aXYSYCVY;
            if (!linkedHashMap.containsKey(lNd998wArr2[i10].eszJ2B0a)) {
                linkedHashMap.put(lNd998wArr2[i10].eszJ2B0a, Integer.valueOf(i10));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public int aXYSYCVY;
        public int dUI84;
        public final List eLbhX59K;
        public final int eszJ2B0a;
        public LNd998w[] ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public final p090cr.W7Cnq5 zDWsfFRp;

        public MY3jR(Kuh1mAB7 source, int i10, int i11) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = new ArrayList();
            this.zDWsfFRp = ZKBAd.eLbhX59K(source);
            LNd998w[] lNd998wArr = new LNd998w[8];
            this.ivfTYNl = lNd998wArr;
            this.osx7Pl0E = lNd998wArr.length - 1;
        }

        public final void aXYSYCVY() {
            ArraysKt.fill$default(this.ivfTYNl, (Object) null, 0, 0, 6, (Object) null);
            this.osx7Pl0E = this.ivfTYNl.length - 1;
            this.dUI84 = 0;
            this.oZ7qYn = 0;
        }

        public final void dUI84(int i10, LNd998w lNd998w) {
            this.eLbhX59K.add(lNd998w);
            int i11 = lNd998w.eLbhX59K;
            if (i10 != -1) {
                LNd998w lNd998w2 = this.ivfTYNl[eLbhX59K(i10)];
                Intrinsics.checkNotNull(lNd998w2);
                i11 -= lNd998w2.eLbhX59K;
            }
            int i12 = this.aXYSYCVY;
            if (i11 > i12) {
                aXYSYCVY();
                return;
            }
            int iZDWsfFRp = zDWsfFRp((this.oZ7qYn + i11) - i12);
            if (i10 == -1) {
                int i13 = this.dUI84 + 1;
                LNd998w[] lNd998wArr = this.ivfTYNl;
                if (i13 > lNd998wArr.length) {
                    LNd998w[] lNd998wArr2 = new LNd998w[lNd998wArr.length * 2];
                    System.arraycopy(lNd998wArr, 0, lNd998wArr2, lNd998wArr.length, lNd998wArr.length);
                    this.osx7Pl0E = this.ivfTYNl.length - 1;
                    this.ivfTYNl = lNd998wArr2;
                }
                int i14 = this.osx7Pl0E;
                this.osx7Pl0E = i14 - 1;
                this.ivfTYNl[i14] = lNd998w;
                this.dUI84++;
            } else {
                this.ivfTYNl[i10 + eLbhX59K(i10) + iZDWsfFRp] = lNd998w;
            }
            this.oZ7qYn += i11;
        }

        public final int eLbhX59K(int i10) {
            return this.osx7Pl0E + 1 + i10;
        }

        public final void eszJ2B0a() {
            int i10 = this.aXYSYCVY;
            int i11 = this.oZ7qYn;
            if (i10 < i11) {
                if (i10 == 0) {
                    aXYSYCVY();
                } else {
                    zDWsfFRp(i11 - i10);
                }
            }
        }

        public final List ivfTYNl() {
            List list = CollectionsKt.toList(this.eLbhX59K);
            this.eLbhX59K.clear();
            return list;
        }

        public final void mTWLV(int i10) throws IOException {
            this.eLbhX59K.add(new LNd998w(osx7Pl0E(i10), zPJpxWz()));
        }

        public final boolean oZ7qYn(int i10) {
            return i10 >= 0 && i10 <= N1vNRFSd.eszJ2B0a.eLbhX59K().length - 1;
        }

        public final p090cr.GU39Hcg osx7Pl0E(int i10) throws IOException {
            if (oZ7qYn(i10)) {
                return N1vNRFSd.eszJ2B0a.eLbhX59K()[i10].eszJ2B0a;
            }
            int iELbhX59K = eLbhX59K(i10 - N1vNRFSd.eszJ2B0a.eLbhX59K().length);
            if (iELbhX59K >= 0) {
                LNd998w[] lNd998wArr = this.ivfTYNl;
                if (iELbhX59K < lNd998wArr.length) {
                    LNd998w lNd998w = lNd998wArr[iELbhX59K];
                    Intrinsics.checkNotNull(lNd998w);
                    return lNd998w.eszJ2B0a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        public final void q1ORKN(int i10) throws IOException {
            if (oZ7qYn(i10)) {
                this.eLbhX59K.add(N1vNRFSd.eszJ2B0a.eLbhX59K()[i10]);
                return;
            }
            int iELbhX59K = eLbhX59K(i10 - N1vNRFSd.eszJ2B0a.eLbhX59K().length);
            if (iELbhX59K >= 0) {
                LNd998w[] lNd998wArr = this.ivfTYNl;
                if (iELbhX59K < lNd998wArr.length) {
                    List list = this.eLbhX59K;
                    LNd998w lNd998w = lNd998wArr[iELbhX59K];
                    Intrinsics.checkNotNull(lNd998w);
                    list.add(lNd998w);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        public final void qLLw0g() throws IOException {
            while (!this.zDWsfFRp.d3penA()) {
                int iAXYSYCVY = Hq.GU39Hcg.aXYSYCVY(this.zDWsfFRp.readByte(), 255);
                if (iAXYSYCVY == 128) {
                    throw new IOException("index == 0");
                }
                if ((iAXYSYCVY & 128) == 128) {
                    q1ORKN(uTIfLNK0(iAXYSYCVY, 127) - 1);
                } else if (iAXYSYCVY == 64) {
                    yxejkub();
                } else if ((iAXYSYCVY & 64) == 64) {
                    uYRSwDm(uTIfLNK0(iAXYSYCVY, 63) - 1);
                } else if ((iAXYSYCVY & 32) == 32) {
                    int iUTIfLNK0 = uTIfLNK0(iAXYSYCVY, 31);
                    this.aXYSYCVY = iUTIfLNK0;
                    if (iUTIfLNK0 < 0 || iUTIfLNK0 > this.eszJ2B0a) {
                        throw new IOException("Invalid dynamic table size update " + this.aXYSYCVY);
                    }
                    eszJ2B0a();
                } else if (iAXYSYCVY == 16 || iAXYSYCVY == 0) {
                    rJCQt16();
                } else {
                    mTWLV(uTIfLNK0(iAXYSYCVY, 15) - 1);
                }
            }
        }

        public final void rJCQt16() throws IOException {
            this.eLbhX59K.add(new LNd998w(N1vNRFSd.eszJ2B0a.eszJ2B0a(zPJpxWz()), zPJpxWz()));
        }

        public final int rjljd6i() {
            return Hq.GU39Hcg.aXYSYCVY(this.zDWsfFRp.readByte(), 255);
        }

        public final int uTIfLNK0(int i10, int i11) {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int iRjljd6i = rjljd6i();
                if ((iRjljd6i & 128) == 0) {
                    return i11 + (iRjljd6i << i13);
                }
                i11 += (iRjljd6i & 127) << i13;
                i13 += 7;
            }
        }

        public final void uYRSwDm(int i10) {
            dUI84(-1, new LNd998w(osx7Pl0E(i10), zPJpxWz()));
        }

        public final void yxejkub() {
            dUI84(-1, new LNd998w(N1vNRFSd.eszJ2B0a.eszJ2B0a(zPJpxWz()), zPJpxWz()));
        }

        public final int zDWsfFRp(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.ivfTYNl.length;
                while (true) {
                    length--;
                    i11 = this.osx7Pl0E;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    LNd998w lNd998w = this.ivfTYNl[length];
                    Intrinsics.checkNotNull(lNd998w);
                    int i13 = lNd998w.eLbhX59K;
                    i10 -= i13;
                    this.oZ7qYn -= i13;
                    this.dUI84--;
                    i12++;
                }
                LNd998w[] lNd998wArr = this.ivfTYNl;
                System.arraycopy(lNd998wArr, i11 + 1, lNd998wArr, i11 + 1 + i12, this.dUI84);
                this.osx7Pl0E += i12;
            }
            return i12;
        }

        public final p090cr.GU39Hcg zPJpxWz() {
            int iRjljd6i = rjljd6i();
            boolean z10 = (iRjljd6i & 128) == 128;
            long jUTIfLNK0 = uTIfLNK0(iRjljd6i, 127);
            if (!z10) {
                return this.zDWsfFRp.rE2D9ww(jUTIfLNK0);
            }
            p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
            H8UuVVi.eszJ2B0a.aXYSYCVY(this.zDWsfFRp, jUTIfLNK0, n1vNRFSd);
            return n1vNRFSd.yeAakhkZ();
        }

        public /* synthetic */ MY3jR(Kuh1mAB7 kuh1mAB7, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(kuh1mAB7, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final boolean aXYSYCVY;
        public LNd998w[] dUI84;
        public final p090cr.N1vNRFSd eLbhX59K;
        public int eszJ2B0a;
        public boolean ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public int rjljd6i;
        public int zDWsfFRp;
        public int zPJpxWz;

        public AAnYcst(int i10, boolean z10, p090cr.N1vNRFSd out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = out;
            this.zDWsfFRp = IntCompanionObject.MAX_VALUE;
            this.osx7Pl0E = i10;
            LNd998w[] lNd998wArr = new LNd998w[8];
            this.dUI84 = lNd998wArr;
            this.oZ7qYn = lNd998wArr.length - 1;
        }

        public final void aXYSYCVY() {
            ArraysKt.fill$default(this.dUI84, (Object) null, 0, 0, 6, (Object) null);
            this.oZ7qYn = this.dUI84.length - 1;
            this.rjljd6i = 0;
            this.zPJpxWz = 0;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        public final void dUI84(List headerBlock) {
            int length;
            int length2;
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            if (this.ivfTYNl) {
                int i10 = this.zDWsfFRp;
                if (i10 < this.osx7Pl0E) {
                    oZ7qYn(i10, 31, 32);
                }
                this.ivfTYNl = false;
                this.zDWsfFRp = IntCompanionObject.MAX_VALUE;
                oZ7qYn(this.osx7Pl0E, 31, 32);
            }
            int size = headerBlock.size();
            for (int i11 = 0; i11 < size; i11++) {
                LNd998w lNd998w = (LNd998w) headerBlock.get(i11);
                p090cr.GU39Hcg asciiLowercase = lNd998w.eszJ2B0a.toAsciiLowercase();
                p090cr.GU39Hcg gU39Hcg = lNd998w.aXYSYCVY;
                N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
                Integer num = (Integer) n1vNRFSd.aXYSYCVY().get(asciiLowercase);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (Intrinsics.areEqual(n1vNRFSd.eLbhX59K()[iIntValue].aXYSYCVY, gU39Hcg)) {
                        length = length2;
                    } else if (Intrinsics.areEqual(n1vNRFSd.eLbhX59K()[length2].aXYSYCVY, gU39Hcg)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.dUI84.length;
                    for (int i12 = this.oZ7qYn + 1; i12 < length3; i12++) {
                        LNd998w lNd998w2 = this.dUI84[i12];
                        Intrinsics.checkNotNull(lNd998w2);
                        if (Intrinsics.areEqual(lNd998w2.eszJ2B0a, asciiLowercase)) {
                            LNd998w lNd998w3 = this.dUI84[i12];
                            Intrinsics.checkNotNull(lNd998w3);
                            if (Intrinsics.areEqual(lNd998w3.aXYSYCVY, gU39Hcg)) {
                                length2 = N1vNRFSd.eszJ2B0a.eLbhX59K().length + (i12 - this.oZ7qYn);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.oZ7qYn) + N1vNRFSd.eszJ2B0a.eLbhX59K().length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    oZ7qYn(length2, 127, 128);
                } else if (length == -1) {
                    this.eLbhX59K.bJd1xA(64);
                    osx7Pl0E(asciiLowercase);
                    osx7Pl0E(gU39Hcg);
                    zDWsfFRp(lNd998w);
                } else if (!asciiLowercase.startsWith(LNd998w.ivfTYNl) || Intrinsics.areEqual(LNd998w.zPJpxWz, asciiLowercase)) {
                    oZ7qYn(length, 63, 64);
                    osx7Pl0E(gU39Hcg);
                    zDWsfFRp(lNd998w);
                } else {
                    oZ7qYn(length, 15, 0);
                    osx7Pl0E(gU39Hcg);
                }
            }
        }

        public final int eLbhX59K(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.dUI84.length;
                while (true) {
                    length--;
                    i11 = this.oZ7qYn;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    LNd998w lNd998w = this.dUI84[length];
                    Intrinsics.checkNotNull(lNd998w);
                    i10 -= lNd998w.eLbhX59K;
                    int i13 = this.zPJpxWz;
                    LNd998w lNd998w2 = this.dUI84[length];
                    Intrinsics.checkNotNull(lNd998w2);
                    this.zPJpxWz = i13 - lNd998w2.eLbhX59K;
                    this.rjljd6i--;
                    i12++;
                }
                LNd998w[] lNd998wArr = this.dUI84;
                System.arraycopy(lNd998wArr, i11 + 1, lNd998wArr, i11 + 1 + i12, this.rjljd6i);
                LNd998w[] lNd998wArr2 = this.dUI84;
                int i14 = this.oZ7qYn;
                Arrays.fill(lNd998wArr2, i14 + 1, i14 + 1 + i12, (Object) null);
                this.oZ7qYn += i12;
            }
            return i12;
        }

        public final void eszJ2B0a() {
            int i10 = this.osx7Pl0E;
            int i11 = this.zPJpxWz;
            if (i10 < i11) {
                if (i10 == 0) {
                    aXYSYCVY();
                } else {
                    eLbhX59K(i11 - i10);
                }
            }
        }

        public final void ivfTYNl(int i10) {
            this.eszJ2B0a = i10;
            int iMin = Math.min(i10, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
            int i11 = this.osx7Pl0E;
            if (i11 == iMin) {
                return;
            }
            if (iMin < i11) {
                this.zDWsfFRp = Math.min(this.zDWsfFRp, iMin);
            }
            this.ivfTYNl = true;
            this.osx7Pl0E = iMin;
            eszJ2B0a();
        }

        public final void oZ7qYn(int i10, int i11, int i12) {
            if (i10 < i11) {
                this.eLbhX59K.bJd1xA(i10 | i12);
                return;
            }
            this.eLbhX59K.bJd1xA(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                this.eLbhX59K.bJd1xA(128 | (i13 & 127));
                i13 >>>= 7;
            }
            this.eLbhX59K.bJd1xA(i13);
        }

        public final void osx7Pl0E(p090cr.GU39Hcg data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.aXYSYCVY) {
                H8UuVVi h8UuVVi = H8UuVVi.eszJ2B0a;
                if (h8UuVVi.zDWsfFRp(data) < data.size()) {
                    p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
                    h8UuVVi.eLbhX59K(data, n1vNRFSd);
                    p090cr.GU39Hcg gU39HcgYeAakhkZ = n1vNRFSd.yeAakhkZ();
                    oZ7qYn(gU39HcgYeAakhkZ.size(), 127, 128);
                    this.eLbhX59K.kuaYnerb(gU39HcgYeAakhkZ);
                    return;
                }
            }
            oZ7qYn(data.size(), 127, 0);
            this.eLbhX59K.kuaYnerb(data);
        }

        public final void zDWsfFRp(LNd998w lNd998w) {
            int i10 = lNd998w.eLbhX59K;
            int i11 = this.osx7Pl0E;
            if (i10 > i11) {
                aXYSYCVY();
                return;
            }
            eLbhX59K((this.zPJpxWz + i10) - i11);
            int i12 = this.rjljd6i + 1;
            LNd998w[] lNd998wArr = this.dUI84;
            if (i12 > lNd998wArr.length) {
                LNd998w[] lNd998wArr2 = new LNd998w[lNd998wArr.length * 2];
                System.arraycopy(lNd998wArr, 0, lNd998wArr2, lNd998wArr.length, lNd998wArr.length);
                this.oZ7qYn = this.dUI84.length - 1;
                this.dUI84 = lNd998wArr2;
            }
            int i13 = this.oZ7qYn;
            this.oZ7qYn = i13 - 1;
            this.dUI84[i13] = lNd998w;
            this.rjljd6i++;
            this.zPJpxWz += i10;
        }

        public /* synthetic */ AAnYcst(int i10, boolean z10, p090cr.N1vNRFSd n1vNRFSd, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 4096 : i10, (i11 & 2) != 0 ? true : z10, n1vNRFSd);
        }
    }
}
