package com.paytm.android.chat;

import android.app.Application;
import android.telephony.TelephonyManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static volatile MY3jR osx7Pl0E;
    public final com.paytm.android.chat.AAnYcst aXYSYCVY;
    public final O2.MY3jR eLbhX59K;
    public final Application eszJ2B0a;
    public static final C0909MY3jR zDWsfFRp = new C0909MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p644v3.AAnYcst {
        public final /* synthetic */ com.paytm.android.chat.AAnYcst aXYSYCVY;
        public final /* synthetic */ Application eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;

        public AAnYcst(String str, com.paytm.android.chat.AAnYcst aAnYcst, Application application) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = application;
        }

        @Override // p644v3.AAnYcst
        public boolean aXYSYCVY() {
            return true;
        }

        @Override // p644v3.AAnYcst
        public boolean eLbhX59K() {
            return true;
        }

        @Override // p644v3.AAnYcst
        public String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // p644v3.AAnYcst
        public String n84TFkA9() {
            return this.aXYSYCVY.getBuildType();
        }

        @Override // p644v3.AAnYcst
        public String zDWsfFRp(String key, String str) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(key, "key");
            com.paytm.android.chat.AAnYcst aAnYcst = this.aXYSYCVY;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(aAnYcst.eLbhX59K(key, str));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            String str2 = (String) objM429constructorimpl;
            return str2 == null ? str : str2;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0909MY3jR {
        public /* synthetic */ C0909MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized void aXYSYCVY(Application application, com.paytm.android.chat.AAnYcst chatCommunicator, String serverAddress, com.paytm.android.chat.managers.connectivity.VVpVRy processLifecycleEventFlowProvider) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
            Intrinsics.checkNotNullParameter(serverAddress, "serverAddress");
            Intrinsics.checkNotNullParameter(processLifecycleEventFlowProvider, "processLifecycleEventFlowProvider");
            if (MY3jR.osx7Pl0E == null) {
                MY3jR.osx7Pl0E = new MY3jR(application, chatCommunicator, serverAddress, processLifecycleEventFlowProvider);
            }
        }

        public final boolean eLbhX59K() {
            return MY3jR.osx7Pl0E != null;
        }

        public final MY3jR eszJ2B0a() {
            MY3jR mY3jR = MY3jR.osx7Pl0E;
            if (mY3jR != null) {
                return mY3jR;
            }
            throw new IllegalStateException("Did you forgot to call ChatApplication.init() ?");
        }

        public C0909MY3jR() {
        }
    }

    public MY3jR(Application application, com.paytm.android.chat.AAnYcst chatCommunicator, String serverAddress, com.paytm.android.chat.managers.connectivity.VVpVRy processLifecycleEventFlowProvider) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(serverAddress, "serverAddress");
        Intrinsics.checkNotNullParameter(processLifecycleEventFlowProvider, "processLifecycleEventFlowProvider");
        this.eszJ2B0a = application;
        this.aXYSYCVY = chatCommunicator;
        com.paytm.android.chat.network.JQAVH.aXYSYCVY(serverAddress);
        O2.MY3jR mY3jREszJ2B0a = O2.AAnYcst.eszJ2B0a().eszJ2B0a(application, chatCommunicator, processLifecycleEventFlowProvider);
        this.eLbhX59K = mY3jREszJ2B0a;
        mY3jREszJ2B0a.eImdmIyv().q1ORKN();
        try {
            Result.Companion companion = Result.INSTANCE;
            osx7Pl0E(application, chatCommunicator);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        com.paytm.android.chat.work.LNd998w.eszJ2B0a(this.eszJ2B0a);
    }

    public static final MY3jR ivfTYNl() {
        return zDWsfFRp.eszJ2B0a();
    }

    public final Application eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final void osx7Pl0E(Application application, com.paytm.android.chat.AAnYcst aAnYcst) {
        Object systemService = application.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String strMTWLV = p497q7.LNd998w.mTWLV(application, (TelephonyManager) systemService);
        if (strMTWLV == null) {
            strMTWLV = "and_" + System.nanoTime();
        }
        p644v3.MY3jR.zPJpxWz.aXYSYCVY(application, new AAnYcst(strMTWLV, aAnYcst, application));
    }

    public final O2.MY3jR zDWsfFRp() {
        return this.eLbhX59K;
    }
}
