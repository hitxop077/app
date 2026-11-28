package net.one97.paytm.phoenix.containerBuilder;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.fragmented.Db8eU7XV;
import net.one97.paytm.phoenix.fragmented.KpPYc30;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataProvider;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends net.one97.paytm.phoenix.containerBuilder.MY3jR {
    public Boolean jAM6dcNA;
    public final ContainerType mTWLV;
    public boolean oyaOvpOs;
    public final String rJCQt16;
    public Boolean rtsRj;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PhoenixLaunchAppDataProvider phoenixLaunchAppDataProvider = (PhoenixLaunchAppDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixLaunchAppDataProvider.class.getName());
            if (phoenixLaunchAppDataProvider != null) {
                phoenixLaunchAppDataProvider.getAppData(LNd998w.this.eLbhX59K(), LNd998w.this.oZ7qYn());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LNd998w(AAnYcst containerLaunchType) {
        this(containerLaunchType, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(containerLaunchType, "containerLaunchType");
    }

    public final LNd998w c1pvtY(boolean z10) {
        this.rtsRj = Boolean.valueOf(z10);
        return this;
    }

    public final LNd998w eImdmIyv(boolean z10) {
        this.jAM6dcNA = Boolean.valueOf(z10);
        return this;
    }

    public final LNd998w mK94T(boolean z10) {
        this.oyaOvpOs = z10;
        return this;
    }

    @Override // net.one97.paytm.phoenix.containerBuilder.MY3jR
    public Bundle osx7Pl0E(PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        Bundle bundleOsx7Pl0E = super.osx7Pl0E(phoenixLaunchAnalytics);
        Boolean bool = this.jAM6dcNA;
        if (bool != null) {
            bundleOsx7Pl0E.putBoolean("ENABLE_ON_DEMAND_WEB_LOAD_START", bool.booleanValue());
        }
        Boolean bool2 = this.rtsRj;
        if (bool2 != null) {
            bundleOsx7Pl0E.putBoolean("ENABLE_DEFERRED_LAYOUT_INFLATION", bool2.booleanValue());
        }
        return bundleOsx7Pl0E;
    }

    public Db8eU7XV sMxPLer() {
        PhoenixLaunchAnalytics phoenixLaunchAnalyticsZPJpxWz = zPJpxWz();
        if (phoenixLaunchAnalyticsZPJpxWz != null) {
            phoenixLaunchAnalyticsZPJpxWz.m7KrVcu(eLbhX59K());
            String strUTIfLNK0 = uTIfLNK0();
            if (strUTIfLNK0 != null) {
                phoenixLaunchAnalyticsZPJpxWz.htsFy(strUTIfLNK0);
            }
            String strOZ7qYn = oZ7qYn();
            if (strOZ7qYn != null) {
                phoenixLaunchAnalyticsZPJpxWz.yiLiUsMh(strOZ7qYn);
            }
            phoenixLaunchAnalyticsZPJpxWz.hOK23P5(this.mTWLV);
            phoenixLaunchAnalyticsZPJpxWz.bzHsCEa(dUI84() instanceof AAnYcst.C1825AAnYcst);
            Boolean bool = this.jAM6dcNA;
            Boolean bool2 = Boolean.TRUE;
            phoenixLaunchAnalyticsZPJpxWz.kOOHmYh(Intrinsics.areEqual(bool, bool2));
            phoenixLaunchAnalyticsZPJpxWz.gOqrBax(Intrinsics.areEqual(this.rtsRj, bool2));
        } else {
            String strELbhX59K = eLbhX59K();
            boolean z10 = dUI84() instanceof AAnYcst.C1825AAnYcst;
            String strOZ7qYn2 = oZ7qYn();
            String strUTIfLNK1 = uTIfLNK0();
            ContainerType containerType = this.mTWLV;
            Boolean bool3 = this.jAM6dcNA;
            Boolean bool4 = Boolean.TRUE;
            phoenixLaunchAnalyticsZPJpxWz = new PhoenixLaunchAnalytics(strELbhX59K, z10, strOZ7qYn2, strUTIfLNK1, containerType, Intrinsics.areEqual(bool3, bool4), Intrinsics.areEqual(this.rtsRj, bool4));
        }
        if (!(dUI84() instanceof AAnYcst.MY3jR) && Intrinsics.areEqual(this.jAM6dcNA, Boolean.FALSE)) {
            YcaGN.eszJ2B0a.eszJ2B0a(N1vNRFSd.eszJ2B0a(), "making getMiniAppData call");
            Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(null), 3, null);
        }
        ContainerType containerType2 = this.mTWLV;
        ContainerType containerType3 = ContainerType.FRAGMENT;
        if (containerType2 == containerType3) {
            phoenixLaunchAnalyticsZPJpxWz.mTWLV();
        }
        super.eszJ2B0a(phoenixLaunchAnalyticsZPJpxWz);
        ivfTYNl().putSerializable("containerType", this.mTWLV);
        Db8eU7XV db8eU7XVEszJ2B0a = this.oyaOvpOs ? KpPYc30.INSTANCE.eszJ2B0a() : new Db8eU7XV();
        Qi.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
        if (aAnYcstZDWsfFRp != null) {
            db8eU7XVEszJ2B0a.mbWjAV(aAnYcstZDWsfFRp);
        }
        Qi.RFQ3AA8 rfq3aa8QLLw0g = qLLw0g();
        if (rfq3aa8QLLw0g != null) {
            db8eU7XVEszJ2B0a.pZi0n(rfq3aa8QLLw0g);
        }
        Qi.MY3jR mY3jRRjljd6i = rjljd6i();
        if (mY3jRRjljd6i != null) {
            db8eU7XVEszJ2B0a.iONTfh(mY3jRRjljd6i);
        }
        db8eU7XVEszJ2B0a.setArguments(ivfTYNl());
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String TAG = this.rJCQt16;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        ycaGN.eszJ2B0a(TAG, String.valueOf(db8eU7XVEszJ2B0a.getArguments()));
        if (this.mTWLV == containerType3) {
            phoenixLaunchAnalyticsZPJpxWz.yxejkub();
        }
        return db8eU7XVEszJ2B0a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(AAnYcst containerLaunchType, ContainerType containerType) {
        super(containerLaunchType);
        Intrinsics.checkNotNullParameter(containerLaunchType, "containerLaunchType");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        this.mTWLV = containerType;
        this.rJCQt16 = LNd998w.class.getSimpleName();
    }

    public /* synthetic */ LNd998w(AAnYcst aAnYcst, ContainerType containerType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, (i10 & 2) != 0 ? ContainerType.FRAGMENT : containerType);
    }
}
