package com.paytm.android.pd.tomobilenew.usecase;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p554s4.ReminderDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class EY5bX implements ZKBAd {
    public final com.paytm.android.pd.tomobilenew.reminders.usecase.W7Cnq5 aXYSYCVY;
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EY5bX.this.eszJ2B0a(null, null, null, this);
        }
    }

    public EY5bX(com.paytm.android.pd.common.repo.MY3jR repo, com.paytm.android.pd.tomobilenew.reminders.usecase.W7Cnq5 launchH5ForSetReminder) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(launchH5ForSetReminder, "launchH5ForSetReminder");
        this.eszJ2B0a = repo;
        this.aXYSYCVY = launchH5ForSetReminder;
    }

    public final p554s4.O5Z56VT6 aXYSYCVY(String str, p584t4.MY3jR mY3jR) {
        Double dELbhX59K = mY3jR.eLbhX59K();
        String strNyeBEo = mY3jR.nyeBEo();
        String strJAM6dcNA = mY3jR.jAM6dcNA();
        Integer numBsO5Vo = mY3jR.bsO5Vo();
        String strRJCQt16 = mY3jR.rJCQt16();
        String strRtsRj = mY3jR.rtsRj();
        String strOyaOvpOs = mY3jR.oyaOvpOs();
        String strUYRSwDm = mY3jR.uYRSwDm();
        String strMTWLV = mY3jR.mTWLV();
        String strWtGiK9b = mY3jR.wtGiK9b();
        String strDUI84 = mY3jR.dUI84();
        Double dQLLw0g = mY3jR.qLLw0g();
        Long lQ1ORKN = mY3jR.q1ORKN();
        Long lUTIfLNK0 = mY3jR.uTIfLNK0();
        String strYxejkub = mY3jR.yxejkub();
        String strIvfTYNl = mY3jR.ivfTYNl();
        String strZDWsfFRp = mY3jR.zDWsfFRp();
        return new s4.O5Z56VT6.N1vNRFSd(new ReminderDetails(str, numBsO5Vo, mY3jR.sMxPLer(), dELbhX59K, strJAM6dcNA, strRtsRj, strRJCQt16, strOyaOvpOs, strUYRSwDm, strMTWLV, strWtGiK9b, strDUI84, strNyeBEo, dQLLw0g, lQ1ORKN, lUTIfLNK0, strYxejkub, mY3jR.eTQUrp(), mY3jR.c1pvtY(), mY3jR.eImdmIyv(), mY3jR.mK94T(), mY3jR.oZ7qYn(), mY3jR.jdF33N(), strZDWsfFRp, strIvfTYNl, mY3jR.osx7Pl0E(), mY3jR.gA0EO()));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cd, code lost:
    
        if (r11.eszJ2B0a(r10, r13, r12, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        if (r13.eszJ2B0a(r10, r11, r12, r0) == r1) goto L49;
     */
    @Override // com.paytm.android.pd.tomobilenew.usecase.ZKBAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object eszJ2B0a(android.content.Context r10, p554s4.O5Z56VT6 r11, com.paytm.android.pd.tomobilenew.reminders.usecase.ReminderPulseData r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.usecase.EY5bX.eszJ2B0a(android.content.Context, s4.O5Z56VT6, com.paytm.android.pd.tomobilenew.reminders.usecase.Gyx10a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
