package com.google.firebase.sessions.api;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p349lb.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Map aXYSYCVY = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eLbhX59K(this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.api.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0895MY3jR {
        public com.google.firebase.sessions.api.AAnYcst aXYSYCVY;
        public final p349lb.MY3jR eszJ2B0a;

        public C0895MY3jR(p349lb.MY3jR mutex, com.google.firebase.sessions.api.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(mutex, "mutex");
            this.eszJ2B0a = mutex;
            this.aXYSYCVY = aAnYcst;
        }

        public final com.google.firebase.sessions.api.AAnYcst aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void eLbhX59K(com.google.firebase.sessions.api.AAnYcst aAnYcst) {
            this.aXYSYCVY = aAnYcst;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0895MY3jR)) {
                return false;
            }
            C0895MY3jR c0895MY3jR = (C0895MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0895MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0895MY3jR.aXYSYCVY);
        }

        public final p349lb.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            com.google.firebase.sessions.api.AAnYcst aAnYcst = this.aXYSYCVY;
            return iHashCode + (aAnYcst == null ? 0 : aAnYcst.hashCode());
        }

        public String toString() {
            return "Dependency(mutex=" + this.eszJ2B0a + ", subscriber=" + this.aXYSYCVY + ')';
        }

        public /* synthetic */ C0895MY3jR(p349lb.MY3jR mY3jR, com.google.firebase.sessions.api.AAnYcst aAnYcst, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(mY3jR, (i10 & 2) != 0 ? null : aAnYcst);
        }
    }

    public static final void eszJ2B0a(com.google.firebase.sessions.api.AAnYcst.MY3jR subscriberName) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        if (subscriberName == com.google.firebase.sessions.api.AAnYcst.MY3jR.PERFORMANCE) {
            throw new IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
        }
        Map dependencies = aXYSYCVY;
        if (dependencies.containsKey(subscriberName)) {
            Objects.toString(subscriberName);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        dependencies.put(subscriberName, new C0895MY3jR(W7Cnq5.eszJ2B0a(true), null, 2, 0 == true ? 1 : 0));
        Objects.toString(subscriberName);
    }

    public static final void ivfTYNl(com.google.firebase.sessions.api.AAnYcst subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        com.google.firebase.sessions.api.AAnYcst.MY3jR mY3jRAXYSYCVY = subscriber.aXYSYCVY();
        C0895MY3jR c0895MY3jRAXYSYCVY = eszJ2B0a.aXYSYCVY(mY3jRAXYSYCVY);
        if (c0895MY3jRAXYSYCVY.aXYSYCVY() != null) {
            Objects.toString(mY3jRAXYSYCVY);
            return;
        }
        c0895MY3jRAXYSYCVY.eLbhX59K(subscriber);
        Objects.toString(mY3jRAXYSYCVY);
        p349lb.MY3jR.C1543MY3jR.eLbhX59K(c0895MY3jRAXYSYCVY.eszJ2B0a(), null, 1, null);
    }

    public final C0895MY3jR aXYSYCVY(com.google.firebase.sessions.api.AAnYcst.MY3jR mY3jR) {
        Map dependencies = aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        Object obj = dependencies.get(mY3jR);
        if (obj != null) {
            Intrinsics.checkNotNullExpressionValue(obj, "dependencies.getOrElse(s…load time.\"\n      )\n    }");
            return (C0895MY3jR) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + mY3jR + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0071  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a1 -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object eLbhX59K(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.google.firebase.sessions.api.MY3jR.AAnYcst
            if (r0 == 0) goto L13
            r0 = r11
            com.google.firebase.sessions.api.MY3jR$AAnYcst r0 = (com.google.firebase.sessions.api.MY3jR.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.api.MY3jR$AAnYcst r0 = new com.google.firebase.sessions.api.MY3jR$AAnYcst
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r2 = r0.L$5
            java.lang.Object r5 = r0.L$4
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.L$3
            lb.MY3jR r6 = (p349lb.MY3jR) r6
            java.lang.Object r7 = r0.L$2
            com.google.firebase.sessions.api.AAnYcst$MY3jR r7 = (com.google.firebase.sessions.api.AAnYcst.MY3jR) r7
            java.lang.Object r8 = r0.L$1
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.L$0
            java.util.Map r9 = (java.util.Map) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto La2
        L40:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L48:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.Map r11 = com.google.firebase.sessions.api.MY3jR.aXYSYCVY
            java.lang.String r2 = "dependencies"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r5 = r11.size()
            int r5 = kotlin.collections.MapsKt.mapCapacity(r5)
            r2.<init>(r5)
            java.util.Set r11 = r11.entrySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r8 = r11
            r5 = r2
        L6b:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto Lb5
            java.lang.Object r11 = r8.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r6 = r11.getKey()
            r7 = r6
            com.google.firebase.sessions.api.AAnYcst$MY3jR r7 = (com.google.firebase.sessions.api.AAnYcst.MY3jR) r7
            java.lang.Object r11 = r11.getValue()
            com.google.firebase.sessions.api.MY3jR$MY3jR r11 = (com.google.firebase.sessions.api.MY3jR.C0895MY3jR) r11
            lb.MY3jR r6 = r11.eszJ2B0a()
            r0.L$0 = r5
            r0.L$1 = r8
            r0.L$2 = r7
            r0.L$3 = r6
            r0.L$4 = r5
            r0.L$5 = r2
            r0.label = r3
            java.lang.Object r11 = r6.osx7Pl0E(r4, r0)
            if (r11 != r1) goto La1
            return r1
        La1:
            r9 = r5
        La2:
            com.google.firebase.sessions.api.MY3jR r11 = com.google.firebase.sessions.api.MY3jR.eszJ2B0a     // Catch: java.lang.Throwable -> Lb0
            com.google.firebase.sessions.api.AAnYcst r11 = r11.zDWsfFRp(r7)     // Catch: java.lang.Throwable -> Lb0
            r6.dUI84(r4)
            r5.put(r2, r11)
            r5 = r9
            goto L6b
        Lb0:
            r11 = move-exception
            r6.dUI84(r4)
            throw r11
        Lb5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.api.MY3jR.eLbhX59K(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final com.google.firebase.sessions.api.AAnYcst zDWsfFRp(com.google.firebase.sessions.api.AAnYcst.MY3jR subscriberName) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        com.google.firebase.sessions.api.AAnYcst aAnYcstAXYSYCVY = aXYSYCVY(subscriberName).aXYSYCVY();
        if (aAnYcstAXYSYCVY != null) {
            return aAnYcstAXYSYCVY;
        }
        throw new IllegalStateException("Subscriber " + subscriberName + " has not been registered.");
    }
}
