package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw extends ECK8f {
    public int ivfTYNl;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends ECK8f.MY3jR implements Set, KMutableSet {

        /* JADX INFO: renamed from: androidx.collection.UjGBKKw$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0300MY3jR implements Iterator, KMutableIterator {
            public final /* synthetic */ UjGBKKw gmzPK;
            public int njNibPNp = -1;
            public final Iterator vo5p9AUA;

            /* JADX INFO: renamed from: androidx.collection.UjGBKKw$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0301MY3jR extends RestrictedSuspendLambda implements Function2 {
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                long J$0;
                private /* synthetic */ Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                final /* synthetic */ UjGBKKw this$0;
                final /* synthetic */ C0300MY3jR this$1;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0301MY3jR(UjGBKKw ujGBKKw, C0300MY3jR c0300MY3jR, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = ujGBKKw;
                    this.this$1 = c0300MY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0301MY3jR c0301MY3jR = new C0301MY3jR(this.this$0, this.this$1, continuation);
                    c0301MY3jR.L$0 = obj;
                    return c0301MY3jR;
                }

                /* JADX WARN: Code duplicated, block: B:13:0x0059  */
                /* JADX WARN: Code duplicated, block: B:21:0x00a0 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:22:0x00a2  */
                /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0057 -> B:23:0x00a9). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006d). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0076 -> B:20:0x009d). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x009a -> B:20:0x009d). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                    /*
                        r21 = this;
                        r0 = r21
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r4 = 8
                        r5 = 1
                        if (r2 == 0) goto L36
                        if (r2 != r5) goto L2e
                        int r2 = r0.I$3
                        int r6 = r0.I$2
                        long r7 = r0.J$0
                        int r9 = r0.I$1
                        int r10 = r0.I$0
                        java.lang.Object r11 = r0.L$3
                        long[] r11 = (long[]) r11
                        java.lang.Object r12 = r0.L$2
                        androidx.collection.UjGBKKw r12 = (androidx.collection.UjGBKKw) r12
                        java.lang.Object r13 = r0.L$1
                        androidx.collection.UjGBKKw$MY3jR$MY3jR r13 = (androidx.collection.UjGBKKw.MY3jR.C0300MY3jR) r13
                        java.lang.Object r14 = r0.L$0
                        kotlin.sequences.SequenceScope r14 = (kotlin.sequences.SequenceScope) r14
                        kotlin.ResultKt.throwOnFailure(r22)
                        goto L9d
                    L2e:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r2)
                        throw r1
                    L36:
                        kotlin.ResultKt.throwOnFailure(r22)
                        java.lang.Object r2 = r0.L$0
                        kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
                        androidx.collection.UjGBKKw r6 = r0.this$0
                        androidx.collection.UjGBKKw$MY3jR$MY3jR r7 = r0.this$1
                        long[] r8 = r6.eszJ2B0a
                        int r9 = r8.length
                        int r9 = r9 + (-2)
                        if (r9 < 0) goto Lae
                        r10 = 0
                    L49:
                        r11 = r8[r10]
                        long r13 = ~r11
                        r15 = 7
                        long r13 = r13 << r15
                        long r13 = r13 & r11
                        r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                        long r13 = r13 & r15
                        int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                        if (r13 == 0) goto La9
                        int r13 = r10 - r9
                        int r13 = ~r13
                        int r13 = r13 >>> 31
                        int r13 = 8 - r13
                        r14 = r10
                        r10 = r9
                        r9 = r14
                        r14 = r2
                        r2 = 0
                        r19 = r11
                        r12 = r6
                        r11 = r8
                        r6 = r13
                        r13 = r7
                        r7 = r19
                    L6d:
                        if (r2 >= r6) goto La0
                        r15 = 255(0xff, double:1.26E-321)
                        long r15 = r15 & r7
                        r17 = 128(0x80, double:6.3E-322)
                        int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                        if (r15 >= 0) goto L9d
                        int r15 = r9 << 3
                        int r15 = r15 + r2
                        r13.eszJ2B0a(r15)
                        java.lang.Object[] r3 = r12.aXYSYCVY
                        r3 = r3[r15]
                        r0.L$0 = r14
                        r0.L$1 = r13
                        r0.L$2 = r12
                        r0.L$3 = r11
                        r0.I$0 = r10
                        r0.I$1 = r9
                        r0.J$0 = r7
                        r0.I$2 = r6
                        r0.I$3 = r2
                        r0.label = r5
                        java.lang.Object r3 = r14.yield(r3, r0)
                        if (r3 != r1) goto L9d
                        return r1
                    L9d:
                        long r7 = r7 >> r4
                        int r2 = r2 + r5
                        goto L6d
                    La0:
                        if (r6 != r4) goto Lae
                        r2 = r10
                        r10 = r9
                        r9 = r2
                        r8 = r11
                        r6 = r12
                        r7 = r13
                        r2 = r14
                    La9:
                        if (r10 == r9) goto Lae
                        int r10 = r10 + 1
                        goto L49
                    Lae:
                        kotlin.Unit r1 = kotlin.Unit.INSTANCE
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.collection.UjGBKKw.MY3jR.C0300MY3jR.C0301MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(SequenceScope<Object> sequenceScope, Continuation<? super Unit> continuation) {
                    return ((C0301MY3jR) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public C0300MY3jR(UjGBKKw ujGBKKw) {
                this.gmzPK = ujGBKKw;
                this.vo5p9AUA = SequencesKt.iterator(new C0301MY3jR(ujGBKKw, this, null));
            }

            public final void eszJ2B0a(int i10) {
                this.njNibPNp = i10;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.vo5p9AUA.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return this.vo5p9AUA.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                int i10 = this.njNibPNp;
                if (i10 != -1) {
                    this.gmzPK.eImdmIyv(i10);
                    this.njNibPNp = -1;
                }
            }
        }

        public MY3jR() {
            super();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            return UjGBKKw.this.oZ7qYn(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            return UjGBKKw.this.zPJpxWz(elements);
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            UjGBKKw.this.uTIfLNK0();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0300MY3jR(UjGBKKw.this);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            return UjGBKKw.this.c1pvtY(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            int iELbhX59K = UjGBKKw.this.eLbhX59K();
            Iterator it2 = elements.iterator();
            while (it2.hasNext()) {
                UjGBKKw.this.oyaOvpOs(it2.next());
            }
            return iELbhX59K != UjGBKKw.this.eLbhX59K();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            UjGBKKw ujGBKKw = UjGBKKw.this;
            long[] jArr = ujGBKKw.eszJ2B0a;
            int length = jArr.length - 2;
            if (length < 0) {
                return false;
            }
            int i10 = 0;
            boolean z10 = false;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            if (!elements.contains(ujGBKKw.aXYSYCVY[i13])) {
                                ujGBKKw.eImdmIyv(i13);
                                z10 = true;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return z10;
                    }
                }
                if (i10 == length) {
                    return z10;
                }
                i10++;
            }
        }
    }

    public UjGBKKw(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            z4fg5.LNd998w.eszJ2B0a("Capacity must be a positive value.");
        }
        rtsRj(Kuh1mAB7.dUI84(i10));
    }

    public final void bsO5Vo(Iterable elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it2 = elements.iterator();
        while (it2.hasNext()) {
            sMxPLer(it2.next());
        }
    }

    public final boolean c1pvtY(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.eLbhX59K;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.eszJ2B0a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (Intrinsics.areEqual(this.aXYSYCVY[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0;
        if (z10) {
            eImdmIyv(iNumberOfTrailingZeros);
        }
        return z10;
    }

    public final void eImdmIyv(int i10) {
        this.zDWsfFRp--;
        long[] jArr = this.eszJ2B0a;
        int i11 = this.eLbhX59K;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.aXYSYCVY[i10] = null;
    }

    public final void jAM6dcNA(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = Kuh1mAB7.eszJ2B0a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.eszJ2B0a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        rJCQt16();
    }

    public final void mK94T(int i10) {
        long[] jArr = this.eszJ2B0a;
        Object[] objArr = this.aXYSYCVY;
        int i11 = this.eLbhX59K;
        rtsRj(i10);
        long[] jArr2 = this.eszJ2B0a;
        Object[] objArr2 = this.aXYSYCVY;
        int i12 = this.eLbhX59K;
        for (int i13 = 0; i13 < i11; i13++) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i13];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int iMTWLV = mTWLV(i14 >>> 7);
                long j10 = i14 & 127;
                int i15 = iMTWLV >> 3;
                int i16 = (iMTWLV & 7) << 3;
                long j11 = (jArr2[i15] & (~(255 << i16))) | (j10 << i16);
                jArr2[i15] = j11;
                jArr2[(((iMTWLV - 7) & i12) + (i12 & 7)) >> 3] = j11;
                objArr2[iMTWLV] = obj;
            }
        }
    }

    public final int mTWLV(int i10) {
        int i11 = this.eLbhX59K;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.eszJ2B0a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    public final void n84TFkA9(ECK8f elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] objArr = elements.aXYSYCVY;
        long[] jArr = elements.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        sMxPLer(objArr[(i10 << 3) + i12]);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final boolean oZ7qYn(Object obj) {
        int iELbhX59K = eLbhX59K();
        this.aXYSYCVY[yxejkub(obj)] = obj;
        return eLbhX59K() != iELbhX59K;
    }

    public final void oyaOvpOs(Object obj) {
        int iNumberOfTrailingZeros;
        int i10 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.eLbhX59K;
        int i14 = i11 >>> 7;
        loop0: while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.eszJ2B0a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (Intrinsics.areEqual(this.aXYSYCVY[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i10 += 8;
                i14 = i15 + i10;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            eImdmIyv(iNumberOfTrailingZeros);
        }
    }

    public final Set q1ORKN() {
        return new MY3jR();
    }

    public final void qLLw0g() {
        if (this.eLbhX59K <= 8 || Long.compare(ULong.m603constructorimpl(ULong.m603constructorimpl(this.zDWsfFRp) * 32) ^ Long.MIN_VALUE, ULong.m603constructorimpl(ULong.m603constructorimpl(this.eLbhX59K) * 25) ^ Long.MIN_VALUE) > 0) {
            mK94T(Kuh1mAB7.ivfTYNl(this.eLbhX59K));
        } else {
            uYRSwDm();
        }
    }

    public final void rJCQt16() {
        this.ivfTYNl = Kuh1mAB7.eLbhX59K(aXYSYCVY()) - this.zDWsfFRp;
    }

    public final boolean rjljd6i(ECK8f elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iELbhX59K = eLbhX59K();
        n84TFkA9(elements);
        return iELbhX59K != eLbhX59K();
    }

    public final void rtsRj(int i10) {
        int iMax = i10 > 0 ? Math.max(7, Kuh1mAB7.osx7Pl0E(i10)) : 0;
        this.eLbhX59K = iMax;
        jAM6dcNA(iMax);
        this.aXYSYCVY = new Object[iMax];
    }

    public final void sMxPLer(Object obj) {
        this.aXYSYCVY[yxejkub(obj)] = obj;
    }

    public final void uTIfLNK0() {
        this.zDWsfFRp = 0;
        long[] jArr = this.eszJ2B0a;
        if (jArr != Kuh1mAB7.eszJ2B0a) {
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
            long[] jArr2 = this.eszJ2B0a;
            int i10 = this.eLbhX59K;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        ArraysKt.fill(this.aXYSYCVY, (Object) null, 0, this.eLbhX59K);
        rJCQt16();
    }

    public final void uYRSwDm() {
        long[] jArr = this.eszJ2B0a;
        int i10 = this.eLbhX59K;
        Object[] objArr = this.aXYSYCVY;
        Kuh1mAB7.eszJ2B0a(jArr, i10);
        int iAXYSYCVY = -1;
        int i11 = 0;
        while (i11 != i10) {
            int i12 = i11 >> 3;
            int i13 = (i11 & 7) << 3;
            long j10 = (jArr[i12] >> i13) & 255;
            if (j10 == 128) {
                iAXYSYCVY = i11;
                i11++;
            } else {
                if (j10 == 254) {
                    Object obj = objArr[i11];
                    int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                    int i14 = iHashCode ^ (iHashCode << 16);
                    int i15 = i14 >>> 7;
                    int iMTWLV = mTWLV(i15);
                    int i16 = i15 & i10;
                    if (((iMTWLV - i16) & i10) / 8 == ((i11 - i16) & i10) / 8) {
                        jArr[i12] = (((long) (i14 & 127)) << i13) | ((~(255 << i13)) & jArr[i12]);
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i17 = iMTWLV >> 3;
                        long j11 = jArr[i17];
                        int i18 = (iMTWLV & 7) << 3;
                        if (((j11 >> i18) & 255) == 128) {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            jArr[i12] = (jArr[i12] & (~(255 << i13))) | (128 << i13);
                            objArr[iMTWLV] = objArr[i11];
                            objArr[i11] = null;
                            iAXYSYCVY = i11;
                        } else {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            if (iAXYSYCVY == -1) {
                                iAXYSYCVY = Kuh1mAB7.aXYSYCVY(jArr, i11 + 1, i10);
                            }
                            objArr[iAXYSYCVY] = objArr[iMTWLV];
                            objArr[iMTWLV] = objArr[i11];
                            objArr[i11] = objArr[iAXYSYCVY];
                            i11--;
                        }
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i11++;
            }
        }
        rJCQt16();
    }

    public final int yxejkub(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.eLbhX59K;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.eszJ2B0a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = i12;
            int i18 = i12;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j13) >> 3)) & i13;
                if (Intrinsics.areEqual(this.aXYSYCVY[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iMTWLV = mTWLV(i11);
                if (this.ivfTYNl == 0 && ((this.eszJ2B0a[iMTWLV >> 3] >> ((iMTWLV & 7) << 3)) & 255) != 254) {
                    qLLw0g();
                    iMTWLV = mTWLV(i11);
                }
                this.zDWsfFRp++;
                int i19 = this.ivfTYNl;
                long[] jArr2 = this.eszJ2B0a;
                int i20 = iMTWLV >> 3;
                long j14 = jArr2[i20];
                int i21 = (iMTWLV & 7) << 3;
                this.ivfTYNl = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.eLbhX59K;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iMTWLV - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return iMTWLV;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
        }
    }

    public final boolean zPJpxWz(Iterable elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iELbhX59K = eLbhX59K();
        bsO5Vo(elements);
        return iELbhX59K != eLbhX59K();
    }

    public /* synthetic */ UjGBKKw(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }
}
