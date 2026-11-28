package com.google.firebase.sessions.settings;

import android.content.Context;
import androidx.datastore.core.HicDZW;
import com.google.firebase.sessions.Jg4Z0Io9;
import com.google.firebase.sessions.PGzD6265;
import com.google.firebase.sessions.XR9Xco;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import p183g.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public static final ReadOnlyProperty zDWsfFRp = androidx.datastore.preferences.MY3jR.aXYSYCVY(XR9Xco.eszJ2B0a.aXYSYCVY(), new o13po.AAnYcst(MY3jR.INSTANCE), null, null, 12, null);
    public final GU39Hcg aXYSYCVY;
    public final GU39Hcg eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final /* synthetic */ KProperty[] eszJ2B0a = {Reflection.property2(new PropertyReference2Impl(AAnYcst.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW aXYSYCVY(Context context) {
            return (HicDZW) XbU7b.zDWsfFRp.getValue(context, eszJ2B0a[0]);
        }

        public final XbU7b eLbhX59K() {
            Object objZPJpxWz = U080F.eszJ2B0a(p183g.RFQ3AA8.eszJ2B0a).zPJpxWz(XbU7b.class);
            Intrinsics.checkNotNullExpressionValue(objZPJpxWz, "Firebase.app[SessionsSettings::class.java]");
            return (XbU7b) objZPJpxWz;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.datastore.preferences.core.XbU7b invoke(androidx.datastore.core.LNd998w ex) throws Throwable {
            Intrinsics.checkNotNullParameter(ex, "ex");
            Jg4Z0Io9.eszJ2B0a.ivfTYNl();
            return androidx.datastore.preferences.core.W7Cnq5.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.dUI84(this);
        }
    }

    public XbU7b(GU39Hcg localOverrideSettings, GU39Hcg remoteSettings) {
        Intrinsics.checkNotNullParameter(localOverrideSettings, "localOverrideSettings");
        Intrinsics.checkNotNullParameter(remoteSettings, "remoteSettings");
        this.eszJ2B0a = localOverrideSettings;
        this.aXYSYCVY = remoteSettings;
    }

    public final double aXYSYCVY() {
        Double dEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if (dEszJ2B0a != null) {
            double dDoubleValue = dEszJ2B0a.doubleValue();
            if (ivfTYNl(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dEszJ2B0a2 = this.aXYSYCVY.eszJ2B0a();
        if (dEszJ2B0a2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dEszJ2B0a2.doubleValue();
        if (ivfTYNl(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.aXYSYCVY(r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object dUI84(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.google.firebase.sessions.settings.XbU7b.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r6
            com.google.firebase.sessions.settings.XbU7b$RFQ3AA8 r0 = (com.google.firebase.sessions.settings.XbU7b.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.settings.XbU7b$RFQ3AA8 r0 = new com.google.firebase.sessions.settings.XbU7b$RFQ3AA8
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            com.google.firebase.sessions.settings.XbU7b r2 = (com.google.firebase.sessions.settings.XbU7b) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.google.firebase.sessions.settings.GU39Hcg r6 = r5.eszJ2B0a
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.aXYSYCVY(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            com.google.firebase.sessions.settings.GU39Hcg r6 = r2.aXYSYCVY
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.aXYSYCVY(r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.XbU7b.dUI84(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long eLbhX59K() {
        Duration durationZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        if (durationZDWsfFRp != null) {
            long rawValue = durationZDWsfFRp.getRawValue();
            if (osx7Pl0E(rawValue)) {
                return rawValue;
            }
        }
        Duration durationZDWsfFRp2 = this.aXYSYCVY.zDWsfFRp();
        if (durationZDWsfFRp2 != null) {
            long rawValue2 = durationZDWsfFRp2.getRawValue();
            if (osx7Pl0E(rawValue2)) {
                return rawValue2;
            }
        }
        Duration.Companion companion = Duration.INSTANCE;
        return DurationKt.toDuration(30, DurationUnit.MINUTES);
    }

    public final boolean ivfTYNl(double d10) {
        return 0.0d <= d10 && d10 <= 1.0d;
    }

    public final boolean osx7Pl0E(long j10) {
        return Duration.m1836isPositiveimpl(j10) && Duration.m1831isFiniteimpl(j10);
    }

    public final boolean zDWsfFRp() {
        Boolean boolELbhX59K = this.eszJ2B0a.eLbhX59K();
        if (boolELbhX59K != null) {
            return boolELbhX59K.booleanValue();
        }
        Boolean boolELbhX59K2 = this.aXYSYCVY.eLbhX59K();
        if (boolELbhX59K2 != null) {
            return boolELbhX59K2.booleanValue();
        }
        return true;
    }

    public XbU7b(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, R.GU39Hcg gU39Hcg, com.google.firebase.sessions.AAnYcst aAnYcst) {
        this(new com.google.firebase.sessions.settings.AAnYcst(context), new com.google.firebase.sessions.settings.RFQ3AA8(coroutineContext2, gU39Hcg, aAnYcst, new LNd998w(aAnYcst, coroutineContext, null, 4, null), eLbhX59K.aXYSYCVY(context)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public XbU7b(p183g.W7Cnq5 firebaseApp, CoroutineContext blockingDispatcher, CoroutineContext backgroundDispatcher, R.GU39Hcg firebaseInstallationsApi) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Context contextQ1ORKN = firebaseApp.q1ORKN();
        Intrinsics.checkNotNullExpressionValue(contextQ1ORKN, "firebaseApp.applicationContext");
        this(contextQ1ORKN, blockingDispatcher, backgroundDispatcher, firebaseInstallationsApi, PGzD6265.eszJ2B0a.aXYSYCVY(firebaseApp));
    }
}
