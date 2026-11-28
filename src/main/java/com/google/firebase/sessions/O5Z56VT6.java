package com.google.firebase.sessions;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: com.google.firebase.sessions.O5Z56VT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0892MY3jR extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public C0892MY3jR(Continuation<? super C0892MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.eszJ2B0a(null, this);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        
            if (r9 == r1) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v0, types: [R.GU39Hcg, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v1 */
        /* JADX WARN: Type inference failed for: r8v14 */
        /* JADX WARN: Type inference failed for: r8v15 */
        /* JADX WARN: Type inference failed for: r8v16 */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v2 */
        /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v3, types: [R.GU39Hcg] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object eszJ2B0a(R.GU39Hcg r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.google.firebase.sessions.O5Z56VT6.MY3jR.C0892MY3jR
                if (r0 == 0) goto L13
                r0 = r9
                com.google.firebase.sessions.O5Z56VT6$MY3jR$MY3jR r0 = (com.google.firebase.sessions.O5Z56VT6.MY3jR.C0892MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.google.firebase.sessions.O5Z56VT6$MY3jR$MY3jR r0 = new com.google.firebase.sessions.O5Z56VT6$MY3jR$MY3jR
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                java.lang.String r3 = ""
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L42
                if (r2 == r5) goto L3a
                if (r2 != r4) goto L32
                java.lang.Object r8 = r0.L$0
                java.lang.String r8 = (java.lang.String) r8
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L87
                goto L7f
            L32:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3a:
                java.lang.Object r8 = r0.L$0
                R.GU39Hcg r8 = (R.GU39Hcg) r8
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L69
                goto L5a
            L42:
                kotlin.ResultKt.throwOnFailure(r9)
                r9 = 0
                com.google.android.gms.tasks.Task r9 = r8.eszJ2B0a(r9)     // Catch: java.lang.Exception -> L69
                java.lang.String r2 = "firebaseInstallations.getToken(false)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: java.lang.Exception -> L69
                r0.L$0 = r8     // Catch: java.lang.Exception -> L69
                r0.label = r5     // Catch: java.lang.Exception -> L69
                java.lang.Object r9 = p380mb.AAnYcst.eszJ2B0a(r9, r0)     // Catch: java.lang.Exception -> L69
                if (r9 != r1) goto L5a
                goto L7e
            L5a:
                R.VVpVRy r9 = (R.VVpVRy) r9     // Catch: java.lang.Exception -> L69
                java.lang.String r9 = r9.aXYSYCVY()     // Catch: java.lang.Exception -> L69
                java.lang.String r2 = "{\n          firebaseInst…).await().token\n        }"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: java.lang.Exception -> L69
                r6 = r9
                r9 = r8
                r8 = r6
                goto L6b
            L69:
                r9 = r8
                r8 = r3
            L6b:
                com.google.android.gms.tasks.Task r9 = r9.getId()     // Catch: java.lang.Exception -> L87
                java.lang.String r2 = "firebaseInstallations.id"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: java.lang.Exception -> L87
                r0.L$0 = r8     // Catch: java.lang.Exception -> L87
                r0.label = r4     // Catch: java.lang.Exception -> L87
                java.lang.Object r9 = p380mb.AAnYcst.eszJ2B0a(r9, r0)     // Catch: java.lang.Exception -> L87
                if (r9 != r1) goto L7f
            L7e:
                return r1
            L7f:
                java.lang.String r0 = "{\n          firebaseInst…ions.id.await()\n        }"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)     // Catch: java.lang.Exception -> L87
                java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L87
                r3 = r9
            L87:
                com.google.firebase.sessions.O5Z56VT6 r9 = new com.google.firebase.sessions.O5Z56VT6
                r0 = 0
                r9.<init>(r3, r8, r0)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.O5Z56VT6.MY3jR.eszJ2B0a(R.GU39Hcg, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ O5Z56VT6(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public O5Z56VT6(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
    }
}
