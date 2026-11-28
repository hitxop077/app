package com.paytm.android.chat.data.db.room.dao;

import com.paytm.android.chat.data.db.room.ChatDB;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final C0941MY3jR aXYSYCVY = new C0941MY3jR(null);
    public static final int eLbhX59K = 8;
    public final ChatDB eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.zDWsfFRp(MY3jR.this, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.oZ7qYn(MY3jR.this, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.data.db.room.dao.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0941MY3jR {
        public /* synthetic */ C0941MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0941MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.zPJpxWz(MY3jR.this, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.osx7Pl0E(MY3jR.this, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.yxejkub(MY3jR.this, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.uTIfLNK0(MY3jR.this, null, false, false, this);
        }
    }

    public MY3jR(ChatDB db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        this.eszJ2B0a = db2;
    }

    public static /* synthetic */ Object aXYSYCVY(MY3jR mY3jR, Continuation continuation) {
        mY3jR.eszJ2B0a.clearAllTables();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[PHI: r4
  0x0080: PHI (r4v4 com.paytm.android.chat.data.db.room.dao.MY3jR) = (r4v1 com.paytm.android.chat.data.db.room.dao.MY3jR), (r4v6 com.paytm.android.chat.data.db.room.dao.MY3jR) binds: [B:22:0x007d, B:16:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[PHI: r4
  0x0092: PHI (r4v7 com.paytm.android.chat.data.db.room.dao.MY3jR) = (r4v4 com.paytm.android.chat.data.db.room.dao.MY3jR), (r4v9 com.paytm.android.chat.data.db.room.dao.MY3jR) binds: [B:25:0x008f, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4 A[PHI: r4
  0x00a4: PHI (r4v10 com.paytm.android.chat.data.db.room.dao.MY3jR) = (r4v7 com.paytm.android.chat.data.db.room.dao.MY3jR), (r4v12 com.paytm.android.chat.data.db.room.dao.MY3jR) binds: [B:28:0x00a1, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6 A[PHI: r4
  0x00b6: PHI (r4v13 com.paytm.android.chat.data.db.room.dao.MY3jR) = (r4v10 com.paytm.android.chat.data.db.room.dao.MY3jR), (r4v18 com.paytm.android.chat.data.db.room.dao.MY3jR) binds: [B:31:0x00b3, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c6, code lost:
    
        if (r4.eszJ2B0a(r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object oZ7qYn(com.paytm.android.chat.data.db.room.dao.MY3jR r4, kotlin.coroutines.Continuation r5) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.MY3jR.oZ7qYn(com.paytm.android.chat.data.db.room.dao.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7 A[PHI: r2 r9 r10
  0x00b7: PHI (r2v2 com.paytm.android.chat.data.db.room.dao.MY3jR) = (r2v3 com.paytm.android.chat.data.db.room.dao.MY3jR), (r2v11 com.paytm.android.chat.data.db.room.dao.MY3jR) binds: [B:28:0x00b4, B:18:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x00b7: PHI (r9v4 java.lang.String) = (r9v5 java.lang.String), (r9v12 java.lang.String) binds: [B:28:0x00b4, B:18:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x00b7: PHI (r10v4 java.util.Iterator) = (r10v5 java.util.Iterator), (r10v10 java.util.Iterator) binds: [B:28:0x00b4, B:18:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc A[PHI: r2 r9 r10
  0x00cc: PHI (r2v1 com.paytm.android.chat.data.db.room.dao.MY3jR) = (r2v2 com.paytm.android.chat.data.db.room.dao.MY3jR), (r2v13 com.paytm.android.chat.data.db.room.dao.MY3jR) binds: [B:31:0x00c9, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r9v1 java.lang.String) = (r9v4 java.lang.String), (r9v14 java.lang.String) binds: [B:31:0x00c9, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r10v3 java.util.Iterator) = (r10v4 java.util.Iterator), (r10v12 java.util.Iterator) binds: [B:31:0x00c9, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e2 -> B:21:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static /* synthetic */ java.lang.Object osx7Pl0E(com.paytm.android.chat.data.db.room.dao.MY3jR r9, java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.MY3jR.osx7Pl0E(com.paytm.android.chat.data.db.room.dao.MY3jR, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object q1ORKN(MY3jR mY3jR, List list, boolean z10, boolean z11, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upsertChannel");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return mY3jR.qLLw0g(list, z10, z11, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:19:0x0057->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        if (r6.uYRSwDm(r7, r8, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object uTIfLNK0(com.paytm.android.chat.data.db.room.dao.MY3jR r6, java.util.List r7, boolean r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof com.paytm.android.chat.data.db.room.dao.MY3jR.XbU7b
            if (r0 == 0) goto L13
            r0 = r10
            com.paytm.android.chat.data.db.room.dao.MY3jR$XbU7b r0 = (com.paytm.android.chat.data.db.room.dao.MY3jR.XbU7b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.db.room.dao.MY3jR$XbU7b r0 = new com.paytm.android.chat.data.db.room.dao.MY3jR$XbU7b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7e
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            boolean r6 = r0.Z$0
            java.lang.Object r7 = r0.L$1
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.L$0
            com.paytm.android.chat.data.db.room.dao.MY3jR r8 = (com.paytm.android.chat.data.db.room.dao.MY3jR) r8
            kotlin.ResultKt.throwOnFailure(r10)
            r5 = r8
            r8 = r6
            r6 = r5
            goto L57
        L45:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r9 == 0) goto L75
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r9 = 5
            java.util.List r7 = kotlin.collections.CollectionsKt.chunked(r7, r9)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L57:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L72
            java.lang.Object r9 = r7.next()
            java.util.List r9 = (java.util.List) r9
            r0.L$0 = r6
            r0.L$1 = r7
            r0.Z$0 = r8
            r0.label = r4
            java.lang.Object r9 = r6.uYRSwDm(r9, r8, r0)
            if (r9 != r1) goto L57
            goto L7d
        L72:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L75:
            r0.label = r3
            java.lang.Object r6 = r6.uYRSwDm(r7, r8, r0)
            if (r6 != r1) goto L7e
        L7d:
            return r1
        L7e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.MY3jR.uTIfLNK0(com.paytm.android.chat.data.db.room.dao.MY3jR, java.util.List, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0468  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:32:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:43:0x0224  */
    /* JADX WARN: Code duplicated, block: B:53:0x0253  */
    /* JADX WARN: Code duplicated, block: B:54:0x025b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0261  */
    /* JADX WARN: Code duplicated, block: B:59:0x0280  */
    /* JADX WARN: Code duplicated, block: B:63:0x028d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0292  */
    /* JADX WARN: Code duplicated, block: B:69:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x0309 A[PHI: r2 r3 r4 r5 r8 r9 r10 r11 r16
  0x0309: PHI (r2v21 boolean) = (r2v3 boolean), (r2v10 boolean), (r2v22 boolean), (r2v22 boolean) binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0309: PHI (r3v16 java.lang.Object) = (r3v0 java.lang.Object), (r3v5 java.lang.Object), (r3v17 java.lang.Object), (r3v17 java.lang.Object) binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0309: PHI (r4v37 ??) = (r4v55 ??), (r4v19 ??), (r4v56 ??), (r4v57 ??) binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0309: PHI (r5v30 w2.U080F) = (r5v8 w2.U080F), (r5v18 w2.U080F), (r5v31 w2.U080F), (r5v31 w2.U080F) binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0309: PHI (r8v24 java.util.Iterator) = (r8v5 java.util.Iterator), (r8v16 java.util.Iterator), (r8v25 java.util.Iterator), (r8v25 java.util.Iterator) binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0309: PHI (r9v25 java.util.List) = (r9v4 java.util.List), (r9v17 java.util.List), (r9v26 java.util.List), (r9v26 java.util.List) binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0309: PHI (r10v23 java.util.List) = (r10v4 java.util.List), (r10v16 java.util.List), (r10v24 java.util.List), (r10v24 java.util.List) binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0309: PHI (r11v21 com.paytm.android.chat.data.db.room.dao.MY3jR) = 
  (r11v2 com.paytm.android.chat.data.db.room.dao.MY3jR)
  (r11v15 com.paytm.android.chat.data.db.room.dao.MY3jR)
  (r11v22 com.paytm.android.chat.data.db.room.dao.MY3jR)
  (r11v22 com.paytm.android.chat.data.db.room.dao.MY3jR)
 binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]
  0x0309: PHI (r16v10 int) = (r16v0 int), (r16v6 int), (r16v11 int), (r16v11 int) binds: [B:20:0x013a, B:73:0x02e3, B:75:0x0305, B:57:0x027c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [w2.U080F] */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.Object, w2.U080F] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v8, types: [w2.U080F] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39, types: [java.lang.Object, w2.U080F] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x04a1 -> B:117:0x04a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static /* synthetic */ java.lang.Object yxejkub(com.paytm.android.chat.data.db.room.dao.MY3jR r24, java.util.List r25, boolean r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instruction units count: 1290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.MY3jR.yxejkub(com.paytm.android.chat.data.db.room.dao.MY3jR, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:19:0x0055->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (r6.ivfTYNl(r7, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object zDWsfFRp(com.paytm.android.chat.data.db.room.dao.MY3jR r6, java.util.List r7, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.paytm.android.chat.data.db.room.dao.MY3jR.AAnYcst
            if (r0 == 0) goto L13
            r0 = r9
            com.paytm.android.chat.data.db.room.dao.MY3jR$AAnYcst r0 = (com.paytm.android.chat.data.db.room.dao.MY3jR.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.db.room.dao.MY3jR$AAnYcst r0 = new com.paytm.android.chat.data.db.room.dao.MY3jR$AAnYcst
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$1
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$0
            com.paytm.android.chat.data.db.room.dao.MY3jR r7 = (com.paytm.android.chat.data.db.room.dao.MY3jR) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L55
        L40:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r8 == 0) goto L71
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r8 = 5
            java.util.List r7 = kotlin.collections.CollectionsKt.chunked(r7, r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r5 = r7
            r7 = r6
            r6 = r5
        L55:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L6e
            java.lang.Object r8 = r6.next()
            java.util.List r8 = (java.util.List) r8
            r0.L$0 = r7
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r8 = r7.ivfTYNl(r8, r0)
            if (r8 != r1) goto L55
            goto L79
        L6e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L71:
            r0.label = r3
            java.lang.Object r6 = r6.ivfTYNl(r7, r0)
            if (r6 != r1) goto L7a
        L79:
            return r1
        L7a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.MY3jR.zDWsfFRp(com.paytm.android.chat.data.db.room.dao.MY3jR, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00be  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[LOOP:0: B:28:0x00c4->B:38:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        if (r15 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b9, code lost:
    
        if (r6.aNB31q(r7, r9, r11) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00b9 -> B:26:0x00bc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object zPJpxWz(com.paytm.android.chat.data.db.room.dao.MY3jR r12, java.util.List r13, java.util.List r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.MY3jR.zPJpxWz(com.paytm.android.chat.data.db.room.dao.MY3jR, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object dUI84(Continuation continuation) {
        return oZ7qYn(this, continuation);
    }

    public Object eLbhX59K(List list, boolean z10, Continuation continuation) {
        return zDWsfFRp(this, list, z10, continuation);
    }

    public Object eszJ2B0a(Continuation continuation) {
        return aXYSYCVY(this, continuation);
    }

    public Object ivfTYNl(List list, Continuation continuation) {
        return osx7Pl0E(this, list, continuation);
    }

    public Object qLLw0g(List list, boolean z10, boolean z11, Continuation continuation) {
        return uTIfLNK0(this, list, z10, z11, continuation);
    }

    public Object rjljd6i(List list, List list2, Continuation continuation) {
        return zPJpxWz(this, list, list2, continuation);
    }

    public Object uYRSwDm(List list, boolean z10, Continuation continuation) {
        return yxejkub(this, list, z10, continuation);
    }
}
