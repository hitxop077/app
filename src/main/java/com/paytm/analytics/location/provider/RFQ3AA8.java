package com.paytm.analytics.location.provider;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.paytm.paicommon.HicDZW;
import com.paytm.paicommon.JmXmcSi;
import g2e9ul.LNd998w;
import g2e9ul.XbU7b;
import java.lang.ref.WeakReference;
import java.util.Date;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import p176fn.XDu.zkhTrzmEWKTQ;
import p282j6.Bv3FS;
import p466p6.JQAVH;
import p466p6.LocationEvent;
import p466p6.LocationStateEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class RFQ3AA8 implements p375m6.MY3jR {
    public g2e9ul.AAnYcst aXYSYCVY;
    public com.paytm.paicommon.schedulers.MY3jR dUI84;
    public WeakReference eLbhX59K;
    public JQAVH eszJ2B0a;
    public HicDZW ivfTYNl;
    public com.paytm.paicommon.provider.AAnYcst oZ7qYn;
    public com.paytm.paicommon.provider.MY3jR osx7Pl0E;
    public p282j6.RFQ3AA8 rjljd6i;
    public p496q6.RFQ3AA8 zDWsfFRp;
    public LNd998w zPJpxWz = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class AAnYcst extends LNd998w {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ LocationResult $locationResult;
            int label;
            final /* synthetic */ RFQ3AA8 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(RFQ3AA8 rfq3aa8, LocationResult locationResult, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = rfq3aa8;
                this.$locationResult = locationResult;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$locationResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    try {
                        if (!Intrinsics.areEqual(this.this$0.rtsRj().aXYSYCVY().getIsLocationEnable(), Boxing.boxBoolean(false)) && this.this$0.bsO5Vo().pXVfQS()) {
                            WeakReference weakReference = this.this$0.eLbhX59K;
                            Context context = weakReference != null ? (Context) weakReference.get() : null;
                            if (context != null) {
                                for (Location location : this.$locationResult.q1ORKN()) {
                                    RFQ3AA8 rfq3aa8 = this.this$0;
                                    Intrinsics.checkNotNull(location);
                                    rfq3aa8.mK94T(location, context);
                                }
                            }
                            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                            p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.SIGNAL;
                            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfig piacommon stopLocationUpdates start   >>> ", new Object[0]);
                            return Unit.INSTANCE;
                        }
                        Bv3FS bv3FS2 = Bv3FS.eszJ2B0a;
                        p6.LNd998w.MY3jR mY3jR2 = p6.LNd998w.MY3jR.SIGNAL;
                        bv3FS2.zDWsfFRp(mY3jR2).oZ7qYn("location results null", new Object[0]);
                        Unit unit = Unit.INSTANCE;
                        bv3FS2.zDWsfFRp(mY3jR2).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR2) + ")(methodQueue) [run] updateConfig piacommon stopLocationUpdates start   >>> ", new Object[0]);
                        return unit;
                    } catch (Exception e10) {
                        Bv3FS bv3FS3 = Bv3FS.eszJ2B0a;
                        p6.LNd998w.MY3jR mY3jR3 = p6.LNd998w.MY3jR.SIGNAL;
                        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS3.zDWsfFRp(mY3jR3);
                        p466p6.LNd998w lNd998w = p466p6.LNd998w.eszJ2B0a;
                        c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR3) + ")(methodQueue) [run] updateConfig piacommon locationCallback else   >>> " + e10.getMessage(), new Object[0]);
                        e10.getMessage();
                        bv3FS3.zDWsfFRp(mY3jR3).eLbhX59K(e10);
                        bv3FS3.zDWsfFRp(mY3jR3).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR3) + ")(methodQueue) [run] updateConfig piacommon stopLocationUpdates start   >>> ", new Object[0]);
                    }
                } finally {
                    Bv3FS bv3FS4 = Bv3FS.eszJ2B0a;
                    p6.LNd998w.MY3jR mY3jR4 = p6.LNd998w.MY3jR.SIGNAL;
                    bv3FS4.zDWsfFRp(mY3jR4).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR4) + ")(methodQueue) [run] updateConfig piacommon stopLocationUpdates start   >>> ", new Object[0]);
                    this.this$0.oZ7qYn();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst() {
        }

        @Override // g2e9ul.LNd998w
        public void onLocationResult(LocationResult locationResult) {
            Intrinsics.checkNotNullParameter(locationResult, "locationResult");
            if (RFQ3AA8.this.ivfTYNl == null) {
                return;
            }
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, JmXmcSi.eszJ2B0a.eLbhX59K(), null, new MY3jR(RFQ3AA8.this, locationResult, null), 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Location $location;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Location location, RFQ3AA8 rfq3aa8, Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$location = location;
            this.this$0 = rfq3aa8;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$location, this.this$0, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Location location = this.$location;
            if (location != null) {
                try {
                    this.this$0.mK94T(location, this.$context);
                } catch (Exception e10) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).eLbhX59K(e10);
                }
            } else {
                this.this$0.fk0tr(this.$context);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.analytics.location.provider.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C0906RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ LocationRequest $mLocationRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0906RFQ3AA8(LocationRequest locationRequest, Continuation<? super C0906RFQ3AA8> continuation) {
            super(2, continuation);
            this.$mLocationRequest = locationRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new C0906RFQ3AA8(this.$mLocationRequest, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            g2e9ul.AAnYcst aAnYcst = RFQ3AA8.this.aXYSYCVY;
            if (aAnYcst != null) {
                aAnYcst.aXYSYCVY(this.$mLocationRequest, RFQ3AA8.this.zPJpxWz, Looper.getMainLooper());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C0906RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void n84TFkA9(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final Unit oyaOvpOs(RFQ3AA8 rfq3aa8, Context context, Location location) {
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, JmXmcSi.eszJ2B0a.eLbhX59K(), null, new MY3jR(location, rfq3aa8, context, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // p375m6.MY3jR
    public void aXYSYCVY(p496q6.RFQ3AA8 signalLocationCallback) {
        Intrinsics.checkNotNullParameter(signalLocationCallback, "signalLocationCallback");
        this.zDWsfFRp = signalLocationCallback;
    }

    public final HicDZW bsO5Vo() {
        HicDZW hicDZW = this.ivfTYNl;
        if (hicDZW != null) {
            return hicDZW;
        }
        Intrinsics.throwUninitializedPropertyAccessException("instance");
        return null;
    }

    public final com.paytm.paicommon.provider.AAnYcst c1pvtY() {
        com.paytm.paicommon.provider.AAnYcst aAnYcst = this.oZ7qYn;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushEventProvider");
        return null;
    }

    @Override // p375m6.MY3jR
    public synchronized void dUI84(com.paytm.paicommon.provider.MY3jR configProvider, com.paytm.paicommon.schedulers.MY3jR jobScheduler, com.paytm.paicommon.provider.AAnYcst pushEventProvider, p282j6.RFQ3AA8 configPreferenceStore) {
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        Intrinsics.checkNotNullParameter(pushEventProvider, "pushEventProvider");
        Intrinsics.checkNotNullParameter(configPreferenceStore, "configPreferenceStore");
        nyeBEo(configProvider);
        jdF33N(jobScheduler);
        gA0EO(pushEventProvider);
        eTQUrp(configPreferenceStore);
        HicDZW hicDZWOsx7Pl0E = Bv3FS.eszJ2B0a.osx7Pl0E(p6.LNd998w.MY3jR.SIGNAL);
        if (hicDZWOsx7Pl0E != null) {
            wtGiK9b(hicDZWOsx7Pl0E);
        }
    }

    public final void eImdmIyv(int i10) {
        long jIntValue;
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.SIGNAL;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(mY3jR);
        p466p6.LNd998w lNd998w = p466p6.LNd998w.eszJ2B0a;
        c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] scheduleLocationJob>>>> ", new Object[0]);
        if (this.osx7Pl0E == null) {
            return;
        }
        Integer locationSchedulingTime = rtsRj().aXYSYCVY().getLocationSchedulingTime();
        long j10 = 900000;
        if ((locationSchedulingTime != null ? locationSchedulingTime.intValue() : 0) <= 0) {
            jIntValue = 900000;
        } else {
            Integer locationSchedulingTime2 = rtsRj().aXYSYCVY().getLocationSchedulingTime();
            jIntValue = (locationSchedulingTime2 != null ? locationSchedulingTime2.intValue() : 0) * 1000;
        }
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] scheduleLocationJob>>>> " + jIntValue, new Object[0]);
        if (i10 == 1) {
            j10 = 1800000;
        } else if (i10 == 3) {
            j10 = 0;
        } else if (i10 != 4) {
            j10 = jIntValue;
        }
        if (this.dUI84 != null) {
            com.paytm.analytics.location.schedulers.MY3jR.eszJ2B0a.aXYSYCVY(j10, sMxPLer());
        }
    }

    @Override // p375m6.MY3jR
    public synchronized JQAVH eLbhX59K() {
        z3luKc();
        return this.eszJ2B0a;
    }

    @Override // p375m6.MY3jR
    public synchronized void eszJ2B0a() {
        if (this.dUI84 != null) {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.SIGNAL;
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfig piacommon stopLocationJob start   >>> ", new Object[0]);
            com.paytm.analytics.location.schedulers.MY3jR.eszJ2B0a.eLbhX59K(sMxPLer());
        }
    }

    public final void fk0tr(Context context) {
        LocationRequest locationRequestQLLw0g = LocationRequest.qLLw0g();
        Intrinsics.checkNotNullExpressionValue(locationRequestQLLw0g, "create(...)");
        locationRequestQLLw0g.mam7B(60000L);
        locationRequestQLLw0g.c8t6q(30000L);
        locationRequestQLLw0g.rJf1uA1G(100);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(methodQueue) [run] startLocationUpdates>>>> ", new Object[0]);
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = XbU7b.aXYSYCVY(context);
        }
        this.eLbhX59K = new WeakReference(context);
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, JmXmcSi.eszJ2B0a.zDWsfFRp(), null, new C0906RFQ3AA8(locationRequestQLLw0g, null), 2, null);
    }

    public final void gA0EO(com.paytm.paicommon.provider.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.oZ7qYn = aAnYcst;
    }

    @Override // p375m6.MY3jR
    public synchronized boolean ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final p282j6.RFQ3AA8 jAM6dcNA() {
        p282j6.RFQ3AA8 rfq3aa8 = this.rjljd6i;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configPreferenceStore");
        return null;
    }

    public final void jdF33N(com.paytm.paicommon.schedulers.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.dUI84 = mY3jR;
    }

    public synchronized void mK94T(Location location, Context context) {
        try {
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(context, "context");
            if (Intrinsics.areEqual(location.getProvider(), "fused")) {
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.SIGNAL;
                bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("New location found", new Object[0]);
                LocationEvent locationEvent = new LocationEvent(null, null, null, 7, null);
                locationEvent.aXYSYCVY(Double.valueOf(location.getLongitude()));
                locationEvent.eszJ2B0a(Double.valueOf(location.getLatitude()));
                locationEvent.eLbhX59K(Float.valueOf(location.getSpeed()));
                JQAVH jqavh = new JQAVH(Float.valueOf((float) location.getLatitude()), Float.valueOf((float) location.getLongitude()), Long.valueOf(new Date().getTime()), null, null, 24, null);
                this.eszJ2B0a = jqavh;
                jqavh.osx7Pl0E(Boolean.valueOf(zDWsfFRp(context)));
                jAM6dcNA().eLbhX59K(this.eszJ2B0a);
                c1pvtY().qLLw0g(context, new p466p6.Lx1jI("location_event", locationEvent, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -4, 63, null), this.eszJ2B0a, mY3jR, "analytics-10.86.4-1");
                p496q6.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
                if (rfq3aa8 != null) {
                    JQAVH jqavh2 = this.eszJ2B0a;
                    if (jqavh2 != null && rfq3aa8 != null) {
                        rfq3aa8.eszJ2B0a(jqavh2);
                    }
                    this.zDWsfFRp = null;
                }
                bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("location event pushed to event handler", new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void nyeBEo(com.paytm.paicommon.provider.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.osx7Pl0E = mY3jR;
    }

    @Override // p375m6.MY3jR
    public void oZ7qYn() {
        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).oZ7qYn("location update stopped", new Object[0]);
        g2e9ul.AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp(this.zPJpxWz);
        }
    }

    @Override // p375m6.MY3jR
    public synchronized void osx7Pl0E(final Context context) {
        Boolean isLocationOnForegroundOnly;
        Task taskQLLw0g;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.SIGNAL;
                p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(mY3jR);
                p466p6.LNd998w lNd998w = p466p6.LNd998w.eszJ2B0a;
                c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] getFusedLocation>>>> ", new Object[0]);
                if (this.ivfTYNl == null) {
                    return;
                }
                p375m6.MY3jR mY3jRYiLiUsMh = bsO5Vo().yiLiUsMh();
                mY3jRYiLiUsMh.zPJpxWz(context, false, false, bsO5Vo().bzHsCEa());
                boolean zBooleanValue = (bsO5Vo().kOOHmYh().eLbhX59K().aXYSYCVY().getIsLocationOnForegroundOnly() == null || (isLocationOnForegroundOnly = bsO5Vo().kOOHmYh().eLbhX59K().aXYSYCVY().getIsLocationOnForegroundOnly()) == null) ? false : isLocationOnForegroundOnly.booleanValue();
                boolean zOyaOvpOs = com.paytm.paicommon.util.RFQ3AA8.qLLw0g.eLbhX59K(context).oyaOvpOs();
                bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] getFusedLocation>>>> isLocationOnForegroundOnly >>> " + zBooleanValue, new Object[0]);
                boolean z10 = mY3jRYiLiUsMh.ivfTYNl(context) && mY3jRYiLiUsMh.zDWsfFRp(context) && ((zBooleanValue && zOyaOvpOs) || !zBooleanValue);
                bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] getFusedLocation>>>> success >>> " + z10, new Object[0]);
                if (!z10) {
                    return;
                }
                bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] getFusedLocation>>>> success after return >>> " + z10, new Object[0]);
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = XbU7b.aXYSYCVY(context);
                }
                g2e9ul.AAnYcst aAnYcst = this.aXYSYCVY;
                if (aAnYcst != null && (taskQLLw0g = aAnYcst.qLLw0g()) != null) {
                    final Function1 function1 = new Function1() { // from class: com.paytm.analytics.location.provider.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RFQ3AA8.oyaOvpOs(this.njNibPNp, context, (Location) obj);
                        }
                    };
                    taskQLLw0g.oZ7qYn(new OnSuccessListener() { // from class: com.paytm.analytics.location.provider.AAnYcst
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj) {
                            RFQ3AA8.n84TFkA9(function1, obj);
                        }
                    });
                }
            } catch (Exception e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).eLbhX59K(e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p375m6.MY3jR
    public synchronized void qLLw0g(Context context, int i10, String[] permissions, int[] grantResults) {
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            try {
                if (this.ivfTYNl == null) {
                    return;
                }
                int length = permissions.length;
                for (int i11 = 0; i11 < length; i11++) {
                    if (StringsKt.equals(permissions[i11], "android.permission.ACCESS_COARSE_LOCATION", true) || StringsKt.equals(permissions[i11], "android.permission.ACCESS_FINE_LOCATION", true)) {
                        if (grantResults[i11] == 0 && p096d2.MY3jR.eszJ2B0a.aXYSYCVY(context)) {
                            if (bsO5Vo().baBvqf() == null || Intrinsics.areEqual(bsO5Vo().baBvqf(), Boolean.TRUE)) {
                                osx7Pl0E(context);
                                Boolean isLocationOnForegroundOnly = bsO5Vo().kOOHmYh().eLbhX59K().aXYSYCVY().getIsLocationOnForegroundOnly();
                                if (isLocationOnForegroundOnly != null ? isLocationOnForegroundOnly.booleanValue() : false) {
                                    Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).oZ7qYn("onRequestPermissionsResult - isLocationOnForegroundOnly is false so not running any location job", new Object[0]);
                                } else {
                                    bsO5Vo().yiLiUsMh().rjljd6i();
                                }
                            }
                            return;
                        }
                    }
                }
            } catch (Exception e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).eLbhX59K(e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p375m6.MY3jR
    public synchronized void rjljd6i() {
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(methodQueue) [run] startLocationService>>>> ", new Object[0]);
        eImdmIyv(2);
    }

    public final com.paytm.paicommon.provider.MY3jR rtsRj() {
        com.paytm.paicommon.provider.MY3jR mY3jR = this.osx7Pl0E;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configProvider");
        return null;
    }

    public final com.paytm.paicommon.schedulers.MY3jR sMxPLer() {
        com.paytm.paicommon.schedulers.MY3jR mY3jR = this.dUI84;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("jobScheduler");
        return null;
    }

    public final void wtGiK9b(HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<set-?>");
        this.ivfTYNl = hicDZW;
    }

    public final void z3luKc() {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = jAM6dcNA().oZ7qYn();
        }
    }

    @Override // p375m6.MY3jR
    public synchronized boolean zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            if (locationManager == null) {
                return false;
            }
            return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p375m6.MY3jR
    public synchronized void zPJpxWz(Context context, boolean z10, boolean z11, String sdkVersion) {
        JQAVH jqavh;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            try {
                z3luKc();
                boolean zZDWsfFRp = zDWsfFRp(context);
                JQAVH jqavh2 = this.eszJ2B0a;
                if (!(jqavh2 != null ? Intrinsics.areEqual(jqavh2.getGpslastState(), Boolean.valueOf(zZDWsfFRp)) : false)) {
                    c1pvtY().qLLw0g(context, new p466p6.Lx1jI("location_state_event", new LocationStateEvent(Boolean.valueOf(zZDWsfFRp), Boolean.valueOf(ivfTYNl(context)), Boolean.valueOf(z10)), null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -4, 63, null), this.eszJ2B0a, p6.LNd998w.MY3jR.SIGNAL, sdkVersion);
                    JQAVH jqavh3 = this.eszJ2B0a;
                    if (jqavh3 != null) {
                        jqavh3.osx7Pl0E(Boolean.valueOf(zZDWsfFRp));
                    }
                    jAM6dcNA().eLbhX59K(this.eszJ2B0a);
                    p496q6.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
                    if (rfq3aa8 != null && (jqavh = this.eszJ2B0a) != null) {
                        if (jqavh != null && rfq3aa8 != null) {
                            rfq3aa8.eszJ2B0a(jqavh);
                        }
                        this.zDWsfFRp = null;
                    }
                }
            } catch (Exception e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).eLbhX59K(e10);
                e10.getMessage();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void eTQUrp(p282j6.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, zkhTrzmEWKTQ.OneOd);
        this.rjljd6i = rfq3aa8;
    }
}
