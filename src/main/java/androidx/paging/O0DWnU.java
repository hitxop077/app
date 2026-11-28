package androidx.paging;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU implements EY5bX {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final O0DWnU osx7Pl0E = new O0DWnU(RNKsLmd.AAnYcst.dUI84.ivfTYNl());
    public int aXYSYCVY;
    public int eLbhX59K;
    public final List eszJ2B0a;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(int i10, int i11);

        void eLbhX59K(int i10, int i11);

        void eszJ2B0a(int i10, int i11);

        void ivfTYNl(LksRT6 lksRT6, LksRT6 lksRT7);

        void zDWsfFRp(RkdvoZ rkdvoZ, boolean z10, H8UuVVi h8UuVVi);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O0DWnU eszJ2B0a(RNKsLmd.AAnYcst aAnYcst) {
            if (aAnYcst != null) {
                return new O0DWnU(aAnYcst);
            }
            O0DWnU o0DWnU = O0DWnU.osx7Pl0E;
            Intrinsics.checkNotNull(o0DWnU, "null cannot be cast to non-null type androidx.paging.PagePresenter<T of androidx.paging.PagePresenter.Companion.initial>");
            return o0DWnU;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RkdvoZ.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RkdvoZ.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public O0DWnU(List pages, int i10, int i11) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        this.eszJ2B0a = CollectionsKt.toMutableList((Collection) pages);
        this.aXYSYCVY = qLLw0g(pages);
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
    }

    @Override // androidx.paging.EY5bX
    public int aXYSYCVY() {
        return eLbhX59K() + eszJ2B0a() + zDWsfFRp();
    }

    public final ROakya.MY3jR dUI84(int i10) {
        int i11 = 0;
        int iELbhX59K = i10 - eLbhX59K();
        while (iELbhX59K >= ((FtRxP0tp) this.eszJ2B0a.get(i11)).aXYSYCVY().size() && i11 < CollectionsKt.getLastIndex(this.eszJ2B0a)) {
            iELbhX59K -= ((FtRxP0tp) this.eszJ2B0a.get(i11)).aXYSYCVY().size();
            i11++;
        }
        return ((FtRxP0tp) this.eszJ2B0a.get(i11)).osx7Pl0E(iELbhX59K, i10 - eLbhX59K(), ((aXYSYCVY() - i10) - zDWsfFRp()) - 1, uTIfLNK0(), uYRSwDm());
    }

    @Override // androidx.paging.EY5bX
    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    @Override // androidx.paging.EY5bX
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // androidx.paging.EY5bX
    public Object ivfTYNl(int i10) {
        int size = this.eszJ2B0a.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = ((FtRxP0tp) this.eszJ2B0a.get(i11)).aXYSYCVY().size();
            if (size2 > i10) {
                break;
            }
            i10 -= size2;
            i11++;
        }
        return ((FtRxP0tp) this.eszJ2B0a.get(i11)).aXYSYCVY().get(i10);
    }

    public final XR9Xco jAM6dcNA() {
        int iELbhX59K = eLbhX59K();
        int iZDWsfFRp = zDWsfFRp();
        List list = this.eszJ2B0a;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((FtRxP0tp) it2.next()).aXYSYCVY());
        }
        return new XR9Xco(iELbhX59K, iZDWsfFRp, arrayList);
    }

    public final void mTWLV(RNKsLmd.AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        int iQLLw0g = qLLw0g(aAnYcst.zPJpxWz());
        int iAXYSYCVY = aXYSYCVY();
        int i10 = RFQ3AA8.eszJ2B0a[aAnYcst.oZ7qYn().ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
        if (i10 == 2) {
            int iMin = Math.min(eLbhX59K(), iQLLw0g);
            int iELbhX59K = eLbhX59K() - iMin;
            int i11 = iQLLw0g - iMin;
            this.eszJ2B0a.addAll(0, aAnYcst.zPJpxWz());
            this.aXYSYCVY = eszJ2B0a() + iQLLw0g;
            this.eLbhX59K = aAnYcst.q1ORKN();
            aAnYcst2.eLbhX59K(iELbhX59K, iMin);
            aAnYcst2.eszJ2B0a(0, i11);
            int iAXYSYCVY2 = (aXYSYCVY() - iAXYSYCVY) - i11;
            if (iAXYSYCVY2 > 0) {
                aAnYcst2.eszJ2B0a(0, iAXYSYCVY2);
            } else if (iAXYSYCVY2 < 0) {
                aAnYcst2.aXYSYCVY(0, -iAXYSYCVY2);
            }
        } else if (i10 == 3) {
            int iMin2 = Math.min(zDWsfFRp(), iQLLw0g);
            int iELbhX59K2 = eLbhX59K() + eszJ2B0a();
            int i12 = iQLLw0g - iMin2;
            List list = this.eszJ2B0a;
            list.addAll(list.size(), aAnYcst.zPJpxWz());
            this.aXYSYCVY = eszJ2B0a() + iQLLw0g;
            this.zDWsfFRp = aAnYcst.qLLw0g();
            aAnYcst2.eLbhX59K(iELbhX59K2, iMin2);
            aAnYcst2.eszJ2B0a(iELbhX59K2 + iMin2, i12);
            int iAXYSYCVY3 = (aXYSYCVY() - iAXYSYCVY) - i12;
            if (iAXYSYCVY3 > 0) {
                aAnYcst2.eszJ2B0a(aXYSYCVY() - iAXYSYCVY3, iAXYSYCVY3);
            } else if (iAXYSYCVY3 < 0) {
                aAnYcst2.aXYSYCVY(aXYSYCVY(), -iAXYSYCVY3);
            }
        }
        aAnYcst2.ivfTYNl(aAnYcst.uTIfLNK0(), aAnYcst.rjljd6i());
    }

    public final void oZ7qYn(int i10) {
        if (i10 < 0 || i10 >= aXYSYCVY()) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + aXYSYCVY());
        }
    }

    public final Object q1ORKN(int i10) {
        oZ7qYn(i10);
        int iELbhX59K = i10 - eLbhX59K();
        if (iELbhX59K < 0 || iELbhX59K >= eszJ2B0a()) {
            return null;
        }
        return ivfTYNl(iELbhX59K);
    }

    public final int qLLw0g(List list) {
        Iterator it2 = list.iterator();
        int size = 0;
        while (it2.hasNext()) {
            size += ((FtRxP0tp) it2.next()).aXYSYCVY().size();
        }
        return size;
    }

    public final void rJCQt16(RNKsLmd pageEvent, AAnYcst callback) {
        Intrinsics.checkNotNullParameter(pageEvent, "pageEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (pageEvent instanceof RNKsLmd.AAnYcst) {
            mTWLV((RNKsLmd.AAnYcst) pageEvent, callback);
            return;
        }
        if (pageEvent instanceof RNKsLmd.MY3jR) {
            rjljd6i((RNKsLmd.MY3jR) pageEvent, callback);
        } else if (pageEvent instanceof RNKsLmd.RFQ3AA8) {
            RNKsLmd.RFQ3AA8 rfq3aa8 = (RNKsLmd.RFQ3AA8) pageEvent;
            callback.ivfTYNl(rfq3aa8.osx7Pl0E(), rfq3aa8.ivfTYNl());
        } else if (pageEvent instanceof RNKsLmd.LNd998w) {
            throw new IllegalStateException("Paging received an event to display a static list, while still actively loading\nfrom an existing generation of PagingData. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
    }

    public final void rjljd6i(RNKsLmd.MY3jR mY3jR, AAnYcst aAnYcst) {
        int iAXYSYCVY = aXYSYCVY();
        RkdvoZ rkdvoZIvfTYNl = mY3jR.ivfTYNl();
        RkdvoZ rkdvoZ = RkdvoZ.PREPEND;
        if (rkdvoZIvfTYNl != rkdvoZ) {
            int iZDWsfFRp = zDWsfFRp();
            this.aXYSYCVY = eszJ2B0a() - zPJpxWz(new IntRange(mY3jR.dUI84(), mY3jR.osx7Pl0E()));
            this.zDWsfFRp = mY3jR.rjljd6i();
            int iAXYSYCVY2 = aXYSYCVY() - iAXYSYCVY;
            if (iAXYSYCVY2 > 0) {
                aAnYcst.eszJ2B0a(iAXYSYCVY, iAXYSYCVY2);
            } else if (iAXYSYCVY2 < 0) {
                aAnYcst.aXYSYCVY(iAXYSYCVY + iAXYSYCVY2, -iAXYSYCVY2);
            }
            int iRjljd6i = mY3jR.rjljd6i() - (iZDWsfFRp - (iAXYSYCVY2 < 0 ? Math.min(iZDWsfFRp, -iAXYSYCVY2) : 0));
            if (iRjljd6i > 0) {
                aAnYcst.eLbhX59K(aXYSYCVY() - mY3jR.rjljd6i(), iRjljd6i);
            }
            aAnYcst.zDWsfFRp(RkdvoZ.APPEND, false, H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY());
            return;
        }
        int iELbhX59K = eLbhX59K();
        this.aXYSYCVY = eszJ2B0a() - zPJpxWz(new IntRange(mY3jR.dUI84(), mY3jR.osx7Pl0E()));
        this.eLbhX59K = mY3jR.rjljd6i();
        int iAXYSYCVY3 = aXYSYCVY() - iAXYSYCVY;
        if (iAXYSYCVY3 > 0) {
            aAnYcst.eszJ2B0a(0, iAXYSYCVY3);
        } else if (iAXYSYCVY3 < 0) {
            aAnYcst.aXYSYCVY(0, -iAXYSYCVY3);
        }
        int iMax = Math.max(0, iELbhX59K + iAXYSYCVY3);
        int iRjljd6i2 = mY3jR.rjljd6i() - iMax;
        if (iRjljd6i2 > 0) {
            aAnYcst.eLbhX59K(iMax, iRjljd6i2);
        }
        aAnYcst.zDWsfFRp(rkdvoZ, false, H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY());
    }

    public String toString() {
        int iEszJ2B0a = eszJ2B0a();
        ArrayList arrayList = new ArrayList(iEszJ2B0a);
        for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
            arrayList.add(ivfTYNl(i10));
        }
        return "[(" + eLbhX59K() + " placeholders), " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + ", (" + zDWsfFRp() + " placeholders)]";
    }

    public final int uTIfLNK0() {
        Integer numMinOrNull = ArraysKt.minOrNull(((FtRxP0tp) CollectionsKt.first(this.eszJ2B0a)).ivfTYNl());
        Intrinsics.checkNotNull(numMinOrNull);
        return numMinOrNull.intValue();
    }

    public final int uYRSwDm() {
        Integer numMaxOrNull = ArraysKt.maxOrNull(((FtRxP0tp) CollectionsKt.last(this.eszJ2B0a)).ivfTYNl());
        Intrinsics.checkNotNull(numMaxOrNull);
        return numMaxOrNull.intValue();
    }

    public final ROakya.AAnYcst yxejkub() {
        int iEszJ2B0a = eszJ2B0a() / 2;
        return new ROakya.AAnYcst(iEszJ2B0a, iEszJ2B0a, uTIfLNK0(), uYRSwDm());
    }

    @Override // androidx.paging.EY5bX
    public int zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final int zPJpxWz(IntRange intRange) {
        Iterator it2 = this.eszJ2B0a.iterator();
        int size = 0;
        while (it2.hasNext()) {
            FtRxP0tp ftRxP0tp = (FtRxP0tp) it2.next();
            for (int i10 : ftRxP0tp.ivfTYNl()) {
                if (intRange.contains(i10)) {
                    size += ftRxP0tp.aXYSYCVY().size();
                    it2.remove();
                    break;
                }
            }
        }
        return size;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public O0DWnU(RNKsLmd.AAnYcst insertEvent) {
        this(insertEvent.zPJpxWz(), insertEvent.q1ORKN(), insertEvent.qLLw0g());
        Intrinsics.checkNotNullParameter(insertEvent, "insertEvent");
    }
}
