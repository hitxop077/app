package androidx.paging;

import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RNKsLmd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RNKsLmd {
        public static final MY3jR dUI84;
        public static final AAnYcst oZ7qYn;
        public final List aXYSYCVY;
        public final int eLbhX59K;
        public final RkdvoZ eszJ2B0a;
        public final LksRT6 ivfTYNl;
        public final LksRT6 osx7Pl0E;
        public final int zDWsfFRp;

        /* JADX INFO: renamed from: androidx.paging.RNKsLmd$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0659AAnYcst extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$10;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
            int label;
            /* synthetic */ Object result;

            public C0659AAnYcst(Continuation<? super C0659AAnYcst> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AAnYcst.this.eszJ2B0a(null, this);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ AAnYcst zDWsfFRp(MY3jR mY3jR, List list, int i10, int i11, LksRT6 lksRT6, LksRT6 lksRT7, int i12, Object obj) {
                if ((i12 & 16) != 0) {
                    lksRT7 = null;
                }
                return mY3jR.eLbhX59K(list, i10, i11, lksRT6, lksRT7);
            }

            public final AAnYcst aXYSYCVY(List pages, int i10, LksRT6 sourceLoadStates, LksRT6 lksRT6) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new AAnYcst(RkdvoZ.PREPEND, pages, i10, -1, sourceLoadStates, lksRT6, null);
            }

            public final AAnYcst eLbhX59K(List pages, int i10, int i11, LksRT6 sourceLoadStates, LksRT6 lksRT6) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new AAnYcst(RkdvoZ.REFRESH, pages, i10, i11, sourceLoadStates, lksRT6, null);
            }

            public final AAnYcst eszJ2B0a(List pages, int i10, LksRT6 sourceLoadStates, LksRT6 lksRT6) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new AAnYcst(RkdvoZ.APPEND, pages, -1, i10, sourceLoadStates, lksRT6, null);
            }

            public final AAnYcst ivfTYNl() {
                return AAnYcst.oZ7qYn;
            }

            public MY3jR() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$10;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
            int label;
            /* synthetic */ Object result;

            public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AAnYcst.this.eLbhX59K(null, this);
            }
        }

        static {
            MY3jR mY3jR = new MY3jR(null);
            dUI84 = mY3jR;
            List listListOf = CollectionsKt.listOf(FtRxP0tp.ivfTYNl.eszJ2B0a());
            H8UuVVi.RFQ3AA8.MY3jR mY3jR2 = H8UuVVi.RFQ3AA8.aXYSYCVY;
            oZ7qYn = MY3jR.zDWsfFRp(mY3jR, listListOf, 0, 0, new LksRT6(mY3jR2.aXYSYCVY(), mY3jR2.eszJ2B0a(), mY3jR2.eszJ2B0a()), null, 16, null);
        }

        public /* synthetic */ AAnYcst(RkdvoZ rkdvoZ, List list, int i10, int i11, LksRT6 lksRT6, LksRT6 lksRT7, DefaultConstructorMarker defaultConstructorMarker) {
            this(rkdvoZ, list, i10, i11, lksRT6, lksRT7);
        }

        public static /* synthetic */ AAnYcst dUI84(AAnYcst aAnYcst, RkdvoZ rkdvoZ, List list, int i10, int i11, LksRT6 lksRT6, LksRT6 lksRT7, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                rkdvoZ = aAnYcst.eszJ2B0a;
            }
            if ((i12 & 2) != 0) {
                list = aAnYcst.aXYSYCVY;
            }
            if ((i12 & 4) != 0) {
                i10 = aAnYcst.eLbhX59K;
            }
            if ((i12 & 8) != 0) {
                i11 = aAnYcst.zDWsfFRp;
            }
            if ((i12 & 16) != 0) {
                lksRT6 = aAnYcst.ivfTYNl;
            }
            if ((i12 & 32) != 0) {
                lksRT7 = aAnYcst.osx7Pl0E;
            }
            LksRT6 lksRT8 = lksRT6;
            LksRT6 lksRT9 = lksRT7;
            return aAnYcst.osx7Pl0E(rkdvoZ, list, i10, i11, lksRT8, lksRT9);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0091  */
        /* JADX WARN: Code duplicated, block: B:20:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:22:0x00dd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00de  */
        /* JADX WARN: Code duplicated, block: B:25:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0091 -> B:18:0x00b4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00de -> B:24:0x00e6). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // androidx.paging.RNKsLmd
        public java.lang.Object eLbhX59K(kotlin.jvm.functions.Function2 r18, kotlin.coroutines.Continuation r19) {
            /*
                Method dump skipped, instruction units count: 290
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RNKsLmd.AAnYcst.eLbhX59K(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K && this.zDWsfFRp == aAnYcst.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x009e  */
        /* JADX WARN: Code duplicated, block: B:20:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:22:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:25:0x00f3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:34:0x0133  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x009e -> B:18:0x00bf). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f4 -> B:27:0x0105). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // androidx.paging.RNKsLmd
        public java.lang.Object eszJ2B0a(kotlin.jvm.functions.Function2 r19, kotlin.coroutines.Continuation r20) {
            /*
                Method dump skipped, instruction units count: 354
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RNKsLmd.AAnYcst.eszJ2B0a(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public int hashCode() {
            int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31;
            LksRT6 lksRT6 = this.osx7Pl0E;
            return iHashCode + (lksRT6 == null ? 0 : lksRT6.hashCode());
        }

        public final RkdvoZ oZ7qYn() {
            return this.eszJ2B0a;
        }

        public final AAnYcst osx7Pl0E(RkdvoZ loadType, List pages, int i10, int i11, LksRT6 sourceLoadStates, LksRT6 lksRT6) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(pages, "pages");
            Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
            return new AAnYcst(loadType, pages, i10, i11, sourceLoadStates, lksRT6);
        }

        public final int q1ORKN() {
            return this.eLbhX59K;
        }

        public final int qLLw0g() {
            return this.zDWsfFRp;
        }

        public final LksRT6 rjljd6i() {
            return this.osx7Pl0E;
        }

        public String toString() {
            List listAXYSYCVY;
            List listAXYSYCVY2;
            Iterator it2 = this.aXYSYCVY.iterator();
            int size = 0;
            while (it2.hasNext()) {
                size += ((FtRxP0tp) it2.next()).aXYSYCVY().size();
            }
            int i10 = this.eLbhX59K;
            String strValueOf = i10 != -1 ? String.valueOf(i10) : "none";
            int i11 = this.zDWsfFRp;
            String strValueOf2 = i11 != -1 ? String.valueOf(i11) : "none";
            LksRT6 lksRT6 = this.osx7Pl0E;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("PageEvent.Insert for ");
            sb2.append(this.eszJ2B0a);
            sb2.append(", with ");
            sb2.append(size);
            sb2.append(" items (\n                    |   first item: ");
            FtRxP0tp ftRxP0tp = (FtRxP0tp) CollectionsKt.firstOrNull(this.aXYSYCVY);
            sb2.append((ftRxP0tp == null || (listAXYSYCVY2 = ftRxP0tp.aXYSYCVY()) == null) ? null : CollectionsKt.firstOrNull(listAXYSYCVY2));
            sb2.append("\n                    |   last item: ");
            FtRxP0tp ftRxP0tp2 = (FtRxP0tp) CollectionsKt.lastOrNull(this.aXYSYCVY);
            sb2.append((ftRxP0tp2 == null || (listAXYSYCVY = ftRxP0tp2.aXYSYCVY()) == null) ? null : CollectionsKt.lastOrNull(listAXYSYCVY));
            sb2.append("\n                    |   placeholdersBefore: ");
            sb2.append(strValueOf);
            sb2.append("\n                    |   placeholdersAfter: ");
            sb2.append(strValueOf2);
            sb2.append("\n                    |   sourceLoadStates: ");
            sb2.append(this.ivfTYNl);
            sb2.append("\n                    ");
            String string = sb2.toString();
            if (lksRT6 != null) {
                string = string + "|   mediatorLoadStates: " + lksRT6 + '\n';
            }
            return StringsKt.trimMargin$default(string + "|)", null, 1, null);
        }

        public final LksRT6 uTIfLNK0() {
            return this.ivfTYNl;
        }

        public final List zPJpxWz() {
            return this.aXYSYCVY;
        }

        public AAnYcst(RkdvoZ rkdvoZ, List list, int i10, int i11, LksRT6 lksRT6, LksRT6 lksRT7) {
            super(null);
            this.eszJ2B0a = rkdvoZ;
            this.aXYSYCVY = list;
            this.eLbhX59K = i10;
            this.zDWsfFRp = i11;
            this.ivfTYNl = lksRT6;
            this.osx7Pl0E = lksRT7;
            if (rkdvoZ != RkdvoZ.APPEND && i10 < 0) {
                throw new IllegalArgumentException(("Prepend insert defining placeholdersBefore must be > 0, but was " + i10).toString());
            }
            if (rkdvoZ == RkdvoZ.PREPEND || i11 >= 0) {
                if (rkdvoZ == RkdvoZ.REFRESH && list.isEmpty()) {
                    throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
                }
            } else {
                throw new IllegalArgumentException((fhlIYZ.gYTkkvASfY + i11).toString());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends RNKsLmd {
        public final LksRT6 aXYSYCVY;
        public final LksRT6 eLbhX59K;
        public final List eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return LNd998w.this.eLbhX59K(null, this);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return LNd998w.this.eszJ2B0a(null, this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(List data, LksRT6 lksRT6, LksRT6 lksRT7) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
            this.aXYSYCVY = lksRT6;
            this.eLbhX59K = lksRT7;
        }

        public final LksRT6 dUI84() {
            return this.aXYSYCVY;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0066  */
        /* JADX WARN: Code duplicated, block: B:19:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x007d  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007d -> B:21:0x0080). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // androidx.paging.RNKsLmd
        public java.lang.Object eLbhX59K(kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof androidx.paging.RNKsLmd.LNd998w.AAnYcst
                if (r0 == 0) goto L13
                r0 = r9
                androidx.paging.RNKsLmd$LNd998w$AAnYcst r0 = (androidx.paging.RNKsLmd.LNd998w.AAnYcst) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.paging.RNKsLmd$LNd998w$AAnYcst r0 = new androidx.paging.RNKsLmd$LNd998w$AAnYcst
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L45
                if (r2 != r3) goto L3d
                java.lang.Object r8 = r0.L$4
                java.util.Collection r8 = (java.util.Collection) r8
                java.lang.Object r2 = r0.L$3
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r4 = r0.L$2
                java.util.Collection r4 = (java.util.Collection) r4
                java.lang.Object r5 = r0.L$1
                kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
                java.lang.Object r6 = r0.L$0
                androidx.paging.RNKsLmd$LNd998w r6 = (androidx.paging.RNKsLmd.LNd998w) r6
                kotlin.ResultKt.throwOnFailure(r9)
                goto L80
            L3d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L45:
                kotlin.ResultKt.throwOnFailure(r9)
                java.util.List r9 = r7.eszJ2B0a
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r2 = new java.util.ArrayList
                r4 = 10
                int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r4)
                r2.<init>(r4)
                java.util.Iterator r9 = r9.iterator()
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                r6 = r7
            L60:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L86
                java.lang.Object r4 = r2.next()
                r0.L$0 = r6
                r0.L$1 = r9
                r0.L$2 = r8
                r0.L$3 = r2
                r0.L$4 = r8
                r0.label = r3
                java.lang.Object r4 = r9.invoke(r4, r0)
                if (r4 != r1) goto L7d
                return r1
            L7d:
                r5 = r9
                r9 = r4
                r4 = r8
            L80:
                r8.add(r9)
                r8 = r4
                r9 = r5
                goto L60
            L86:
                java.util.List r8 = (java.util.List) r8
                androidx.paging.LksRT6 r9 = r6.aXYSYCVY
                androidx.paging.LksRT6 r0 = r6.eLbhX59K
                androidx.paging.RNKsLmd$LNd998w r1 = new androidx.paging.RNKsLmd$LNd998w
                r1.<init>(r8, r9, r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RNKsLmd.LNd998w.eLbhX59K(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x005c  */
        /* JADX WARN: Code duplicated, block: B:19:0x0072 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0073  */
        /* JADX WARN: Code duplicated, block: B:23:0x007f  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0073 -> B:21:0x0077). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // androidx.paging.RNKsLmd
        public java.lang.Object eszJ2B0a(kotlin.jvm.functions.Function2 r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof androidx.paging.RNKsLmd.LNd998w.MY3jR
                if (r0 == 0) goto L13
                r0 = r10
                androidx.paging.RNKsLmd$LNd998w$MY3jR r0 = (androidx.paging.RNKsLmd.LNd998w.MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.paging.RNKsLmd$LNd998w$MY3jR r0 = new androidx.paging.RNKsLmd$LNd998w$MY3jR
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L43
                if (r2 != r3) goto L3b
                java.lang.Object r9 = r0.L$4
                java.lang.Object r2 = r0.L$3
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r4 = r0.L$2
                java.util.Collection r4 = (java.util.Collection) r4
                java.lang.Object r5 = r0.L$1
                kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
                java.lang.Object r6 = r0.L$0
                androidx.paging.RNKsLmd$LNd998w r6 = (androidx.paging.RNKsLmd.LNd998w) r6
                kotlin.ResultKt.throwOnFailure(r10)
                goto L77
            L3b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L43:
                kotlin.ResultKt.throwOnFailure(r10)
                java.util.List r10 = r8.eszJ2B0a
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r10 = r10.iterator()
                r6 = r8
                r4 = r2
                r2 = r10
            L56:
                boolean r10 = r2.hasNext()
                if (r10 == 0) goto L84
                java.lang.Object r10 = r2.next()
                r0.L$0 = r6
                r0.L$1 = r9
                r0.L$2 = r4
                r0.L$3 = r2
                r0.L$4 = r10
                r0.label = r3
                java.lang.Object r5 = r9.invoke(r10, r0)
                if (r5 != r1) goto L73
                return r1
            L73:
                r7 = r5
                r5 = r9
                r9 = r10
                r10 = r7
            L77:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L82
                r4.add(r9)
            L82:
                r9 = r5
                goto L56
            L84:
                java.util.List r4 = (java.util.List) r4
                androidx.paging.LksRT6 r9 = r6.aXYSYCVY
                androidx.paging.LksRT6 r10 = r6.eLbhX59K
                androidx.paging.RNKsLmd$LNd998w r0 = new androidx.paging.RNKsLmd$LNd998w
                r0.<init>(r4, r9, r10)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RNKsLmd.LNd998w.eszJ2B0a(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            LksRT6 lksRT6 = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (lksRT6 == null ? 0 : lksRT6.hashCode())) * 31;
            LksRT6 lksRT7 = this.eLbhX59K;
            return iHashCode2 + (lksRT7 != null ? lksRT7.hashCode() : 0);
        }

        public final List ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final LksRT6 osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String toString() {
            LksRT6 lksRT6 = this.eLbhX59K;
            String str = "PageEvent.StaticList with " + this.eszJ2B0a.size() + " items (\n                    |   first item: " + CollectionsKt.firstOrNull(this.eszJ2B0a) + "\n                    |   last item: " + CollectionsKt.lastOrNull(this.eszJ2B0a) + "\n                    |   sourceLoadStates: " + this.aXYSYCVY + "\n                    ";
            if (lksRT6 != null) {
                str = str + "|   mediatorLoadStates: " + lksRT6 + '\n';
            }
            return StringsKt.trimMargin$default(str + "|)", null, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RNKsLmd {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final RkdvoZ eszJ2B0a;
        public final int zDWsfFRp;

        /* JADX INFO: renamed from: androidx.paging.RNKsLmd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0660MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[RkdvoZ.values().length];
                try {
                    iArr[RkdvoZ.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RkdvoZ.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RkdvoZ loadType, int i10, int i11, int i12) {
            super(null);
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            this.eszJ2B0a = loadType;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            if (loadType == RkdvoZ.REFRESH) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
            }
            if (oZ7qYn() <= 0) {
                throw new IllegalArgumentException(("Drop count must be > 0, but was " + oZ7qYn()).toString());
            }
            if (i12 >= 0) {
                return;
            }
            throw new IllegalArgumentException(("Invalid placeholdersRemaining " + i12).toString());
        }

        public final int dUI84() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp);
        }

        public final RkdvoZ ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final int oZ7qYn() {
            return (this.eLbhX59K - this.aXYSYCVY) + 1;
        }

        public final int osx7Pl0E() {
            return this.eLbhX59K;
        }

        public final int rjljd6i() {
            return this.zDWsfFRp;
        }

        public String toString() {
            String str;
            int i10 = C0660MY3jR.eszJ2B0a[this.eszJ2B0a.ordinal()];
            if (i10 == 1) {
                str = "end";
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
                }
                str = "front";
            }
            return StringsKt.trimMargin$default("PageEvent.Drop from the " + str + " (\n                    |   minPageOffset: " + this.aXYSYCVY + "\n                    |   maxPageOffset: " + this.eLbhX59K + "\n                    |   placeholdersRemaining: " + this.zDWsfFRp + "\n                    |)", null, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RNKsLmd {
        public final LksRT6 aXYSYCVY;
        public final LksRT6 eszJ2B0a;

        public /* synthetic */ RFQ3AA8(LksRT6 lksRT6, LksRT6 lksRT7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(lksRT6, (i10 & 2) != 0 ? null : lksRT7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            LksRT6 lksRT6 = this.aXYSYCVY;
            return iHashCode + (lksRT6 == null ? 0 : lksRT6.hashCode());
        }

        public final LksRT6 ivfTYNl() {
            return this.aXYSYCVY;
        }

        public final LksRT6 osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public String toString() {
            LksRT6 lksRT6 = this.aXYSYCVY;
            String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.eszJ2B0a + "\n                    ";
            if (lksRT6 != null) {
                str = str + "|   mediatorLoadStates: " + lksRT6 + '\n';
            }
            return StringsKt.trimMargin$default(str + "|)", null, 1, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(LksRT6 source, LksRT6 lksRT6) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = source;
            this.aXYSYCVY = lksRT6;
        }
    }

    public /* synthetic */ RNKsLmd(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ Object zDWsfFRp(RNKsLmd rNKsLmd, Function2 function2, Continuation continuation) {
        Intrinsics.checkNotNull(rNKsLmd, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.PageEvent.map>");
        return rNKsLmd;
    }

    public Object eLbhX59K(Function2 function2, Continuation continuation) {
        return zDWsfFRp(this, function2, continuation);
    }

    public Object eszJ2B0a(Function2 function2, Continuation continuation) {
        return aXYSYCVY(this, function2, continuation);
    }

    public RNKsLmd() {
    }

    public static /* synthetic */ Object aXYSYCVY(RNKsLmd rNKsLmd, Function2 function2, Continuation continuation) {
        return rNKsLmd;
    }
}
