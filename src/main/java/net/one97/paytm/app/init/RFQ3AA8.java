package net.one97.paytm.app.init;

import Ac.SFMiYa;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.network.speed.InternetSpeed11;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;
import net.one97.paytm.receiver.CJRPhoneIncomingOutgoingStateReceiver;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.storefront.client.internal.SFContainerImpl;
import p497q7.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public final QLaNltKD aXYSYCVY;
    public final String eLbhX59K;
    public final CJRJarvisApplication eszJ2B0a;
    public boolean ivfTYNl;
    public CJRPhoneIncomingOutgoingStateReceiver zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ac.GU39Hcg.values().length];
            try {
                iArr[Ac.GU39Hcg.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ac.GU39Hcg.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ac.GU39Hcg.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Ac.GU39Hcg.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Ac.GU39Hcg.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Application.ActivityLifecycleCallbacks {
        public int njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ RFQ3AA8 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = rfq3aa8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.ivfTYNl = false;
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            RFQ3AA8.this.ivfTYNl = true;
            CJRJarvisApplication.INSTANCE.dUI84("setupActivityTracker : onActivityCreated:");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if ((activity instanceof AJRMainActivity) && !RFQ3AA8.this.ivfTYNl) {
                CJRJarvisApplication.INSTANCE.dUI84("setupActivityTracker : onActivityDestroyed:");
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(RFQ3AA8.this.aXYSYCVY, Q5YIo.eLbhX59K(), null, new MY3jR(RFQ3AA8.this, null), 2, null);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.njNibPNp++;
            RFQ3AA8.this.ivfTYNl = true;
            CJRJarvisApplication.INSTANCE.dUI84("setupActivityTracker : onActivityStarted:");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i10 = this.njNibPNp - 1;
            this.njNibPNp = i10;
            if (i10 == 0) {
                CJRJarvisApplication.INSTANCE.dUI84("setupActivityTracker : onActivityStopped:");
                net.one97.paytm.home.LNd998w.eszJ2B0a.osx7Pl0E();
                RFQ3AA8.this.eszJ2B0a.unregisterActivityLifecycleCallbacks(this);
            } else {
                CJRJarvisApplication.INSTANCE.dUI84("setupActivityTracker : onActivityStopped: called but activeActivities = " + i10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.app.init.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1586RFQ3AA8 implements SFMiYa.AAnYcst {
        public final /* synthetic */ net.one97.paytm.app.MY3jR aXYSYCVY;

        /* JADX INFO: renamed from: net.one97.paytm.app.init.RFQ3AA8$RFQ3AA8$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[Ac.GU39Hcg.values().length];
                try {
                    iArr[Ac.GU39Hcg.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Ac.GU39Hcg.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Ac.GU39Hcg.ON_RESUME.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Ac.GU39Hcg.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Ac.GU39Hcg.ON_STOP.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                eszJ2B0a = iArr;
            }
        }

        public C1586RFQ3AA8(net.one97.paytm.app.MY3jR mY3jR) {
            this.aXYSYCVY = mY3jR;
        }

        @Override // Ac.SFMiYa.AAnYcst
        public void eszJ2B0a(Ac.GU39Hcg event) {
            VI3TfJlk.MY3jR mY3jRQ1ORKN;
            Intrinsics.checkNotNullParameter(event, "event");
            int i10 = MY3jR.eszJ2B0a[event.ordinal()];
            if (i10 == 1) {
                CJRJarvisApplication.INSTANCE.dUI84("Paytm App created");
                RFQ3AA8.this.eszJ2B0a.registerActivityLifecycleCallbacks(RFQ3AA8.this.eszJ2B0a.activityLifecycleCallbacks);
                RFQ3AA8.this.qLLw0g();
            } else if (i10 == 2) {
                String unused = RFQ3AA8.this.eLbhX59K;
                CJRJarvisApplication.INSTANCE.dUI84("Paytm On App Foreground");
                RFQ3AA8.this.oZ7qYn();
            } else if (i10 == 3) {
                CJRJarvisApplication.INSTANCE.dUI84("Paytm On App resume");
            } else if (i10 == 4) {
                CJRJarvisApplication.INSTANCE.dUI84("Paytm On App Pause");
            } else if (i10 == 5) {
                CJRJarvisApplication.INSTANCE.dUI84("Paytm On App Stop");
                String unused2 = RFQ3AA8.this.eLbhX59K;
                RFQ3AA8.this.rjljd6i();
            }
            net.one97.paytm.app.MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR == null || (mY3jRQ1ORKN = RFQ3AA8.this.q1ORKN(event)) == null) {
                return;
            }
            mY3jR.eLbhX59K(mY3jRQ1ORKN);
        }
    }

    public RFQ3AA8(CJRJarvisApplication app2, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = scope;
        this.eLbhX59K = "CJRJarvisApplication";
    }

    public final void dUI84(net.one97.paytm.app.MY3jR mY3jR) {
        new SFMiYa(this.eszJ2B0a, new C1586RFQ3AA8(mY3jR));
    }

    public final void oZ7qYn() {
        MoneyTransferImplProvider moneyTransferImplProviderEszJ2B0a;
        this.eszJ2B0a.setAppInForegroundState(true);
        this.eszJ2B0a.setAppInBackgroundState(false);
        this.eszJ2B0a.setCurrentLaunchStateIsBackground(false);
        XbU7b.eszJ2B0a.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY);
        p497q7.LNd998w.cNOKsX(false);
        p497q7.LNd998w.asrpyB(this.eszJ2B0a, q7.LNd998w.MY3jR.BACKGROUND, GTMLoader.pGHyP().r5PETn("appLaunchSessionTT", 120L));
        aedbszp.MY3jR.aXYSYCVY(this.eszJ2B0a).zDWsfFRp(new Intent("ACTION_ON_APP_FOREGROUND"));
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this.eszJ2B0a, EventType.APP_IN_FOREGROUND, null);
        this.zDWsfFRp = new CJRPhoneIncomingOutgoingStateReceiver();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PHONE_STATE");
        if (Build.VERSION.SDK_INT >= 26) {
            this.eszJ2B0a.registerReceiver(this.zDWsfFRp, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null, 4);
        } else {
            this.eszJ2B0a.registerReceiver(this.zDWsfFRp, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null);
        }
        Zb.MY3jR.eszJ2B0a.dUI84(false);
        if (this.eszJ2B0a.getIsFirebaseRemoteConfigLoaded()) {
            this.eszJ2B0a.syncAppManagerDataInternal();
        }
        if (!this.eszJ2B0a.getIsFirstLaunch()) {
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            if (!TextUtils.isEmpty(p497q7.LNd998w.d3penA(companion.aXYSYCVY())) && p497q7.LNd998w.iQPti(companion.aXYSYCVY()) && !this.eszJ2B0a.getIsExitFromDoublePress()) {
                new net.one97.paytm.homepage.utils.Lx1jI(-1, "", "").z3luKc(SFContainerImpl.REFRESH_TAG);
            }
        }
        if (!this.eszJ2B0a.getIsFirstLaunch()) {
            ChatDeepLinkHandler.eszJ2B0a.htsFy(this.eszJ2B0a);
        }
        if (!this.eszJ2B0a.getIsFirstLaunch() && p497q7.LNd998w.iQPti(CJRJarvisApplication.INSTANCE.aXYSYCVY()) && (moneyTransferImplProviderEszJ2B0a = MoneyTransferImplProvider.INSTANCE.eszJ2B0a()) != null) {
            moneyTransferImplProviderEszJ2B0a.rCZ0V();
        }
        this.eszJ2B0a.setExitFromDoublePress(false);
        RkdvoZ.eszJ2B0a.eLbhX59K(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        InternetSpeed11.INSTANCE.registerConnectionChangedListener();
        zPJpxWz("APP_FOREGROUND");
        Activity activityZDWsfFRp = this.eszJ2B0a.activityLifecycleCallbacks.zDWsfFRp();
        if (activityZDWsfFRp != null) {
            net.one97.paytm.landingpage.utils.LNd998w lNd998w = net.one97.paytm.landingpage.utils.LNd998w.eszJ2B0a;
            CJRJarvisApplication cJRJarvisApplication = this.eszJ2B0a;
            lNd998w.oZ7qYn(cJRJarvisApplication, cJRJarvisApplication.getIsFirstLaunch(), this.eszJ2B0a.getHasAfterHomeSettleExecuted(), this.eszJ2B0a.getIsDeepLinkLaunch(), this.eszJ2B0a.getLastBGTime(), activityZDWsfFRp);
        }
    }

    public final VI3TfJlk.MY3jR q1ORKN(Ac.GU39Hcg gU39Hcg) {
        if (gU39Hcg == null) {
            return null;
        }
        int i10 = AAnYcst.eszJ2B0a[gU39Hcg.ordinal()];
        if (i10 == 1) {
            return VI3TfJlk.MY3jR.ON_CREATE;
        }
        if (i10 == 2) {
            return VI3TfJlk.MY3jR.ON_START;
        }
        if (i10 == 3) {
            return VI3TfJlk.MY3jR.ON_RESUME;
        }
        if (i10 == 4) {
            return VI3TfJlk.MY3jR.ON_PAUSE;
        }
        if (i10 != 5) {
            return null;
        }
        return VI3TfJlk.MY3jR.ON_STOP;
    }

    public final void qLLw0g() {
        this.eszJ2B0a.registerActivityLifecycleCallbacks(new LNd998w());
    }

    public final void rjljd6i() {
        if (this.eszJ2B0a.getIsAppInForegroundState()) {
            this.eszJ2B0a.setAppInBackgroundState(true);
            this.eszJ2B0a.setAppInForegroundState(false);
        }
        p497q7.LNd998w.cNOKsX(true);
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this.eszJ2B0a, EventType.APP_IN_BACKGROUND, null);
        this.eszJ2B0a.handleAppLaunchInBackground();
        this.eszJ2B0a.unregisterReceiver(this.zDWsfFRp);
        ChatDeepLinkHandler.eszJ2B0a.zlPyDfl(this.eszJ2B0a);
        RkdvoZ.eszJ2B0a.aXYSYCVY(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        MoneyTransferImplProvider moneyTransferImplProviderEszJ2B0a = MoneyTransferImplProvider.INSTANCE.eszJ2B0a();
        if (moneyTransferImplProviderEszJ2B0a != null) {
            moneyTransferImplProviderEszJ2B0a.iQPti();
        }
        zPJpxWz("APP_BACKGROUND");
        this.eszJ2B0a.setLastBGTime(System.currentTimeMillis());
    }

    public final void zPJpxWz(String str) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(str);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, this.eszJ2B0a);
    }
}
