package androidx.paging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td {
    public final List aXYSYCVY;
    public int dUI84;
    public final List eLbhX59K;
    public final YcaGN eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public GMtmhHQ q1ORKN;
    public final Map qLLw0g;
    public final kotlinx.coroutines.channels.W7Cnq5 rjljd6i;
    public int zDWsfFRp;
    public final kotlinx.coroutines.channels.W7Cnq5 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UvR31Td.this.rjljd6i.eLbhX59K(Boxing.boxInt(UvR31Td.this.dUI84));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final p349lb.MY3jR aXYSYCVY;
        public final UvR31Td eLbhX59K;
        public final YcaGN eszJ2B0a;

        public MY3jR(YcaGN config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.eszJ2B0a = config;
            this.aXYSYCVY = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
            this.eLbhX59K = new UvR31Td(config, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UvR31Td.this.zPJpxWz.eLbhX59K(Boxing.boxInt(UvR31Td.this.oZ7qYn));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ UvR31Td(YcaGN ycaGN, DefaultConstructorMarker defaultConstructorMarker) {
        this(ycaGN);
    }

    public final ZTkvew3 dUI84(ROakya.MY3jR mY3jR) {
        Integer numValueOf;
        List list = CollectionsKt.toList(this.eLbhX59K);
        if (mY3jR != null) {
            int iYxejkub = yxejkub();
            int i10 = -this.zDWsfFRp;
            int lastIndex = CollectionsKt.getLastIndex(this.eLbhX59K) - this.zDWsfFRp;
            int iDUI84 = mY3jR.dUI84();
            int i11 = i10;
            while (i11 < iDUI84) {
                iYxejkub += i11 > lastIndex ? this.eszJ2B0a.eszJ2B0a : ((ECK8f.AAnYcst.RFQ3AA8) this.eLbhX59K.get(this.zDWsfFRp + i11)).eLbhX59K().size();
                i11++;
            }
            int iOsx7Pl0E = iYxejkub + mY3jR.osx7Pl0E();
            if (mY3jR.dUI84() < i10) {
                iOsx7Pl0E -= this.eszJ2B0a.eszJ2B0a;
            }
            numValueOf = Integer.valueOf(iOsx7Pl0E);
        } else {
            numValueOf = null;
        }
        return new ZTkvew3(list, numValueOf, this.eszJ2B0a, yxejkub());
    }

    public final kotlinx.coroutines.flow.HicDZW ivfTYNl() {
        return kotlinx.coroutines.flow.Lx1jI.hOK23P5(kotlinx.coroutines.flow.Lx1jI.uYRSwDm(this.zPJpxWz), new RFQ3AA8(null));
    }

    public final boolean jAM6dcNA(int i10, RkdvoZ loadType, ECK8f.AAnYcst.RFQ3AA8 page) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(page, "page");
        int i11 = AAnYcst.eszJ2B0a[loadType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    if (this.eLbhX59K.isEmpty()) {
                        throw new IllegalStateException("should've received an init before append");
                    }
                    if (i10 != this.oZ7qYn) {
                        return false;
                    }
                    this.aXYSYCVY.add(page);
                    rtsRj(page.ivfTYNl() == Integer.MIN_VALUE ? RangesKt.coerceAtLeast(uYRSwDm() - page.eLbhX59K().size(), 0) : page.ivfTYNl());
                    this.qLLw0g.remove(RkdvoZ.APPEND);
                }
            } else {
                if (this.eLbhX59K.isEmpty()) {
                    throw new IllegalStateException("should've received an init before prepend");
                }
                if (i10 != this.dUI84) {
                    return false;
                }
                this.aXYSYCVY.add(0, page);
                this.zDWsfFRp++;
                oyaOvpOs(page.dUI84() == Integer.MIN_VALUE ? RangesKt.coerceAtLeast(yxejkub() - page.eLbhX59K().size(), 0) : page.dUI84());
                this.qLLw0g.remove(RkdvoZ.PREPEND);
            }
        } else {
            if (!this.eLbhX59K.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (i10 != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            this.aXYSYCVY.add(page);
            this.zDWsfFRp = 0;
            rtsRj(page.ivfTYNl());
            oyaOvpOs(page.dUI84());
        }
        return true;
    }

    public final GMtmhHQ mTWLV() {
        return this.q1ORKN;
    }

    public final RNKsLmd n84TFkA9(ECK8f.AAnYcst.RFQ3AA8 rfq3aa8, RkdvoZ loadType) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int[] iArr = AAnYcst.eszJ2B0a;
        int i10 = iArr[loadType.ordinal()];
        int size = 0;
        if (i10 != 1) {
            if (i10 == 2) {
                size = 0 - this.zDWsfFRp;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                size = (this.eLbhX59K.size() - this.zDWsfFRp) - 1;
            }
        }
        List listListOf = CollectionsKt.listOf(new FtRxP0tp(size, rfq3aa8.eLbhX59K()));
        int i11 = iArr[loadType.ordinal()];
        if (i11 == 1) {
            return RNKsLmd.AAnYcst.dUI84.eLbhX59K(listListOf, yxejkub(), uYRSwDm(), this.q1ORKN.zDWsfFRp(), null);
        }
        if (i11 == 2) {
            return RNKsLmd.AAnYcst.dUI84.aXYSYCVY(listListOf, yxejkub(), this.q1ORKN.zDWsfFRp(), null);
        }
        if (i11 == 3) {
            return RNKsLmd.AAnYcst.dUI84.eszJ2B0a(listListOf, uYRSwDm(), this.q1ORKN.zDWsfFRp(), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void oZ7qYn(RNKsLmd.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.oZ7qYn() > this.eLbhX59K.size()) {
            throw new IllegalStateException(("invalid drop count. have " + this.eLbhX59K.size() + " but wanted to drop " + event.oZ7qYn()).toString());
        }
        this.qLLw0g.remove(event.ivfTYNl());
        this.q1ORKN.eLbhX59K(event.ivfTYNl(), H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY());
        int i10 = AAnYcst.eszJ2B0a[event.ivfTYNl().ordinal()];
        if (i10 == 2) {
            int iOZ7qYn = event.oZ7qYn();
            for (int i11 = 0; i11 < iOZ7qYn; i11++) {
                this.aXYSYCVY.remove(0);
            }
            this.zDWsfFRp -= event.oZ7qYn();
            oyaOvpOs(event.rjljd6i());
            int i12 = this.dUI84 + 1;
            this.dUI84 = i12;
            this.rjljd6i.eLbhX59K(Integer.valueOf(i12));
            return;
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("cannot drop " + event.ivfTYNl());
        }
        int iOZ7qYn2 = event.oZ7qYn();
        for (int i13 = 0; i13 < iOZ7qYn2; i13++) {
            this.aXYSYCVY.remove(this.eLbhX59K.size() - 1);
        }
        rtsRj(event.rjljd6i());
        int i14 = this.oZ7qYn + 1;
        this.oZ7qYn = i14;
        this.zPJpxWz.eLbhX59K(Integer.valueOf(i14));
    }

    public final kotlinx.coroutines.flow.HicDZW osx7Pl0E() {
        return kotlinx.coroutines.flow.Lx1jI.hOK23P5(kotlinx.coroutines.flow.Lx1jI.uYRSwDm(this.rjljd6i), new LNd998w(null));
    }

    public final void oyaOvpOs(int i10) {
        if (i10 == Integer.MIN_VALUE) {
            i10 = 0;
        }
        this.ivfTYNl = i10;
    }

    public final int q1ORKN() {
        return this.zDWsfFRp;
    }

    public final Map qLLw0g() {
        return this.qLLw0g;
    }

    public final int rJCQt16() {
        Iterator it2 = this.eLbhX59K.iterator();
        int size = 0;
        while (it2.hasNext()) {
            size += ((ECK8f.AAnYcst.RFQ3AA8) it2.next()).eLbhX59K().size();
        }
        return size;
    }

    public final RNKsLmd.MY3jR rjljd6i(RkdvoZ loadType, ROakya hint) {
        int size;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (this.eszJ2B0a.ivfTYNl == Integer.MAX_VALUE || this.eLbhX59K.size() <= 2 || rJCQt16() <= this.eszJ2B0a.ivfTYNl) {
            return null;
        }
        if (loadType == RkdvoZ.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int iYxejkub = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < this.eLbhX59K.size() && rJCQt16() - i11 > this.eszJ2B0a.ivfTYNl) {
            int[] iArr = AAnYcst.eszJ2B0a;
            if (iArr[loadType.ordinal()] == 2) {
                size = ((ECK8f.AAnYcst.RFQ3AA8) this.eLbhX59K.get(i10)).eLbhX59K().size();
            } else {
                List list = this.eLbhX59K;
                size = ((ECK8f.AAnYcst.RFQ3AA8) list.get(CollectionsKt.getLastIndex(list) - i10)).eLbhX59K().size();
            }
            if (((iArr[loadType.ordinal()] == 2 ? hint.zDWsfFRp() : hint.eLbhX59K()) - i11) - size < this.eszJ2B0a.aXYSYCVY) {
                break;
            }
            i11 += size;
            i10++;
        }
        if (i10 == 0) {
            return null;
        }
        int[] iArr2 = AAnYcst.eszJ2B0a;
        int lastIndex = iArr2[loadType.ordinal()] == 2 ? -this.zDWsfFRp : (CollectionsKt.getLastIndex(this.eLbhX59K) - this.zDWsfFRp) - (i10 - 1);
        int lastIndex2 = iArr2[loadType.ordinal()] == 2 ? (i10 - 1) - this.zDWsfFRp : CollectionsKt.getLastIndex(this.eLbhX59K) - this.zDWsfFRp;
        if (this.eszJ2B0a.eLbhX59K) {
            iYxejkub = (loadType == RkdvoZ.PREPEND ? yxejkub() : uYRSwDm()) + i11;
        }
        return new RNKsLmd.MY3jR(loadType, lastIndex, lastIndex2, iYxejkub);
    }

    public final void rtsRj(int i10) {
        if (i10 == Integer.MIN_VALUE) {
            i10 = 0;
        }
        this.osx7Pl0E = i10;
    }

    public final List uTIfLNK0() {
        return this.eLbhX59K;
    }

    public final int uYRSwDm() {
        if (this.eszJ2B0a.eLbhX59K) {
            return this.osx7Pl0E;
        }
        return 0;
    }

    public final int yxejkub() {
        if (this.eszJ2B0a.eLbhX59K) {
            return this.ivfTYNl;
        }
        return 0;
    }

    public final int zPJpxWz(RkdvoZ loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i10 = AAnYcst.eszJ2B0a[loadType.ordinal()];
        if (i10 == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i10 == 2) {
            return this.dUI84;
        }
        if (i10 == 3) {
            return this.oZ7qYn;
        }
        throw new NoWhenBranchMatchedException();
    }

    public UvR31Td(YcaGN ycaGN) {
        this.eszJ2B0a = ycaGN;
        ArrayList arrayList = new ArrayList();
        this.aXYSYCVY = arrayList;
        this.eLbhX59K = arrayList;
        this.rjljd6i = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(-1, null, null, 6, null);
        this.zPJpxWz = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(-1, null, null, 6, null);
        this.qLLw0g = new LinkedHashMap();
        GMtmhHQ gMtmhHQ = new GMtmhHQ();
        gMtmhHQ.eLbhX59K(RkdvoZ.REFRESH, H8UuVVi.AAnYcst.aXYSYCVY);
        this.q1ORKN = gMtmhHQ;
    }
}
