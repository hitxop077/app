package p090cr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.UByte;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RNKsLmd extends AbstractList implements RandomAccess {
    public static final MY3jR gmzPK = new MY3jR(null);
    public final GU39Hcg[] njNibPNp;
    public final int[] vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, long j10, N1vNRFSd n1vNRFSd, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            mY3jR.eszJ2B0a(j10, n1vNRFSd, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        public final long eLbhX59K(N1vNRFSd n1vNRFSd) {
            return n1vNRFSd.size() / ((long) 4);
        }

        public final void eszJ2B0a(long j10, N1vNRFSd n1vNRFSd, int i10, List list, int i11, int i12, List list2) {
            int i13;
            int i14;
            int i15;
            long j11;
            int i16 = i10;
            if (i11 >= i12) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i17 = i11; i17 < i12; i17++) {
                if (((GU39Hcg) list.get(i17)).size() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            GU39Hcg gU39Hcg = (GU39Hcg) list.get(i11);
            GU39Hcg gU39Hcg2 = (GU39Hcg) list.get(i12 - 1);
            if (i16 == gU39Hcg.size()) {
                int iIntValue = ((Number) list2.get(i11)).intValue();
                int i18 = i11 + 1;
                GU39Hcg gU39Hcg3 = (GU39Hcg) list.get(i18);
                i13 = i18;
                i14 = iIntValue;
                gU39Hcg = gU39Hcg3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (gU39Hcg.getByte(i16) == gU39Hcg2.getByte(i16)) {
                int iMin = Math.min(gU39Hcg.size(), gU39Hcg2.size());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && gU39Hcg.getByte(i20) == gU39Hcg2.getByte(i20); i20++) {
                    i19++;
                }
                long jELbhX59K = j10 + eLbhX59K(n1vNRFSd) + ((long) 2) + ((long) i19) + 1;
                n1vNRFSd.yiLiUsMh(-i19);
                n1vNRFSd.yiLiUsMh(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    n1vNRFSd.yiLiUsMh(gU39Hcg.getByte(i16) & UByte.MAX_VALUE);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 != ((GU39Hcg) list.get(i13)).size()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    n1vNRFSd.yiLiUsMh(((Number) list2.get(i13)).intValue());
                    return;
                } else {
                    N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
                    n1vNRFSd.yiLiUsMh(((int) (eLbhX59K(n1vNRFSd2) + jELbhX59K)) * (-1));
                    eszJ2B0a(jELbhX59K, n1vNRFSd2, i21, list, i13, i12, list2);
                    n1vNRFSd.ywA25jds(n1vNRFSd2);
                    return;
                }
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (((GU39Hcg) list.get(i23 - 1)).getByte(i16) != ((GU39Hcg) list.get(i23)).getByte(i16)) {
                    i22++;
                }
            }
            long jELbhX59K2 = j10 + eLbhX59K(n1vNRFSd) + ((long) 2) + ((long) (i22 * 2));
            n1vNRFSd.yiLiUsMh(i22);
            n1vNRFSd.yiLiUsMh(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                byte b10 = ((GU39Hcg) list.get(i24)).getByte(i16);
                if (i24 == i13 || b10 != ((GU39Hcg) list.get(i24 - 1)).getByte(i16)) {
                    n1vNRFSd.yiLiUsMh(b10 & UByte.MAX_VALUE);
                }
            }
            N1vNRFSd n1vNRFSd3 = new N1vNRFSd();
            while (i13 < i12) {
                byte b11 = ((GU39Hcg) list.get(i13)).getByte(i16);
                int i25 = i13 + 1;
                int i26 = i25;
                while (true) {
                    if (i26 >= i12) {
                        i15 = i12;
                        break;
                    } else {
                        if (b11 != ((GU39Hcg) list.get(i26)).getByte(i16)) {
                            i15 = i26;
                            break;
                        }
                        i26++;
                    }
                }
                if (i25 == i15 && i16 + 1 == ((GU39Hcg) list.get(i13)).size()) {
                    n1vNRFSd.yiLiUsMh(((Number) list2.get(i13)).intValue());
                    j11 = jELbhX59K2;
                } else {
                    n1vNRFSd.yiLiUsMh(((int) (eLbhX59K(n1vNRFSd3) + jELbhX59K2)) * (-1));
                    j11 = jELbhX59K2;
                    eszJ2B0a(j11, n1vNRFSd3, i16 + 1, list, i13, i15, list2);
                }
                jELbhX59K2 = j11;
                i13 = i15;
            }
            n1vNRFSd.ywA25jds(n1vNRFSd3);
        }

        public final RNKsLmd zDWsfFRp(GU39Hcg... byteStrings) {
            Intrinsics.checkNotNullParameter(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (byteStrings.length == 0) {
                return new RNKsLmd(new GU39Hcg[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List mutableList = ArraysKt.toMutableList(byteStrings);
            CollectionsKt.sort(mutableList);
            int size = mutableList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(-1);
            }
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                arrayList.set(CollectionsKt.binarySearch$default(mutableList, byteStrings[i11], 0, 0, 6, (Object) null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((GU39Hcg) mutableList.get(0)).size() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < mutableList.size()) {
                GU39Hcg gU39Hcg = (GU39Hcg) mutableList.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < mutableList.size()) {
                    GU39Hcg gU39Hcg2 = (GU39Hcg) mutableList.get(i15);
                    if (!gU39Hcg2.startsWith(gU39Hcg)) {
                        break;
                    }
                    if (gU39Hcg2.size() == gU39Hcg.size()) {
                        throw new IllegalArgumentException(("duplicate option: " + gU39Hcg2).toString());
                    }
                    if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                        mutableList.remove(i15);
                        ((Number) arrayList.remove(i15)).intValue();
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            aXYSYCVY(this, 0L, n1vNRFSd, 0, mutableList, 0, 0, arrayList, 53, null);
            int iELbhX59K = (int) eLbhX59K(n1vNRFSd);
            int[] iArr = new int[iELbhX59K];
            for (int i16 = 0; i16 < iELbhX59K; i16++) {
                iArr[i16] = n1vNRFSd.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            return new RNKsLmd((GU39Hcg[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RNKsLmd(GU39Hcg[] gU39HcgArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(gU39HcgArr, iArr);
    }

    public static final RNKsLmd sMxPLer(GU39Hcg... gU39HcgArr) {
        return gmzPK.zDWsfFRp(gU39HcgArr);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof GU39Hcg) {
            return ivfTYNl((GU39Hcg) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public GU39Hcg get(int i10) {
        return this.njNibPNp[i10];
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public int get_size() {
        return this.njNibPNp.length;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof GU39Hcg) {
            return yxejkub((GU39Hcg) obj);
        }
        return -1;
    }

    public /* bridge */ boolean ivfTYNl(GU39Hcg gU39Hcg) {
        return super.contains(gU39Hcg);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof GU39Hcg) {
            return mTWLV((GU39Hcg) obj);
        }
        return -1;
    }

    public /* bridge */ int mTWLV(GU39Hcg gU39Hcg) {
        return super.lastIndexOf(gU39Hcg);
    }

    public final int[] q1ORKN() {
        return this.vo5p9AUA;
    }

    public final GU39Hcg[] qLLw0g() {
        return this.njNibPNp;
    }

    public /* bridge */ int yxejkub(GU39Hcg gU39Hcg) {
        return super.indexOf(gU39Hcg);
    }

    public RNKsLmd(GU39Hcg[] gU39HcgArr, int[] iArr) {
        this.njNibPNp = gU39HcgArr;
        this.vo5p9AUA = iArr;
    }
}
