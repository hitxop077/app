package com.paytm.paicommon.provider;

import android.content.Context;
import android.content.res.Resources;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.paytm.paicommon.HicDZW;
import com.paytm.paicommon.Jg4Z0Io9;
import com.paytm.paicommon.JmXmcSi;
import com.paytm.paicommon.util.N1vNRFSd;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.utils.SFConstants;
import p282j6.Bv3FS;
import p466p6.JQAVH;
import p466p6.LNd998w;
import p466p6.LanguageEvent;
import p466p6.RFQ3AA8;
import p497q7.VX4rr;
import p4g65ppv.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final com.paytm.paicommon.schedulers.MY3jR aXYSYCVY;
    public final p282j6.MY3jR eLbhX59K;
    public final com.paytm.paicommon.provider.MY3jR eszJ2B0a;
    public final Gson zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.paicommon.provider.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1184AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ LNd998w.MY3jR $sdkType;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1184AAnYcst(LNd998w.MY3jR mY3jR, AAnYcst aAnYcst, Continuation<? super C1184AAnYcst> continuation) {
            super(2, continuation);
            this.$sdkType = mY3jR;
            this.this$0 = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1184AAnYcst(this.$sdkType, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
        
            if (r13 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: p344l6.MY3jR -> L13
                r11 = r12
                goto L81
            L13:
                r11 = r12
                goto L87
            L15:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1d:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L30
            L21:
                kotlin.ResultKt.throwOnFailure(r13)
                r12.label = r3
                r4 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r13 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r12)
                if (r13 != r0) goto L30
                r11 = r12
                goto L80
            L30:
                j6.Bv3FS r13 = p282j6.Bv3FS.eszJ2B0a     // Catch: p344l6.MY3jR -> L13
                p6.LNd998w$MY3jR r1 = r12.$sdkType     // Catch: p344l6.MY3jR -> L13
                n6.AAnYcst$AAnYcst r13 = r13.zDWsfFRp(r1)     // Catch: p344l6.MY3jR -> L13
                p6.LNd998w r1 = p466p6.LNd998w.eszJ2B0a     // Catch: p344l6.MY3jR -> L13
                p6.LNd998w$MY3jR r4 = r12.$sdkType     // Catch: p344l6.MY3jR -> L13
                java.lang.String r1 = r1.eLbhX59K(r4)     // Catch: p344l6.MY3jR -> L13
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: p344l6.MY3jR -> L13
                r4.<init>()     // Catch: p344l6.MY3jR -> L13
                java.lang.String r5 = "("
                r4.append(r5)     // Catch: p344l6.MY3jR -> L13
                r4.append(r1)     // Catch: p344l6.MY3jR -> L13
                java.lang.String r1 = ") uploadPriorityEvents(): send signal events"
                r4.append(r1)     // Catch: p344l6.MY3jR -> L13
                java.lang.String r1 = r4.toString()     // Catch: p344l6.MY3jR -> L13
                r4 = 0
                java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: p344l6.MY3jR -> L13
                r13.eszJ2B0a(r1, r4)     // Catch: p344l6.MY3jR -> L13
                com.paytm.paicommon.schedulers.AAnYcst r5 = com.paytm.paicommon.schedulers.AAnYcst.eszJ2B0a     // Catch: p344l6.MY3jR -> L13
                com.paytm.paicommon.provider.AAnYcst r13 = r12.this$0     // Catch: p344l6.MY3jR -> L13
                com.paytm.paicommon.provider.MY3jR r13 = com.paytm.paicommon.provider.AAnYcst.aXYSYCVY(r13)     // Catch: p344l6.MY3jR -> L13
                p6.RFQ3AA8 r6 = r13.aXYSYCVY()     // Catch: p344l6.MY3jR -> L13
                com.paytm.paicommon.provider.AAnYcst r13 = r12.this$0     // Catch: p344l6.MY3jR -> L13
                j6.MY3jR r7 = com.paytm.paicommon.provider.AAnYcst.eszJ2B0a(r13)     // Catch: p344l6.MY3jR -> L13
                com.paytm.paicommon.provider.AAnYcst r13 = r12.this$0     // Catch: p344l6.MY3jR -> L13
                com.paytm.paicommon.schedulers.MY3jR r8 = com.paytm.paicommon.provider.AAnYcst.eLbhX59K(r13)     // Catch: p344l6.MY3jR -> L13
                p6.LNd998w$MY3jR r10 = r12.$sdkType     // Catch: p344l6.MY3jR -> L13
                r12.label = r2     // Catch: p344l6.MY3jR -> L13
                r9 = 1
                r11 = r12
                java.lang.Object r13 = r5.zDWsfFRp(r6, r7, r8, r9, r10, r11)     // Catch: p344l6.MY3jR -> L87
                if (r13 != r0) goto L81
            L80:
                return r0
            L81:
                java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch: p344l6.MY3jR -> L87
                boolean r3 = r13.booleanValue()     // Catch: p344l6.MY3jR -> L87
            L87:
                if (r3 != 0) goto La5
                p6.LNd998w$MY3jR r13 = r11.$sdkType
                p6.LNd998w$MY3jR r0 = p6.LNd998w.MY3jR.PUSH_SIGNAL
                if (r13 != r0) goto L98
                com.paytm.paicommon.util.LNd998w r0 = com.paytm.paicommon.util.LNd998w.eszJ2B0a
                java.lang.String r1 = "upload PriorityEvents failed"
                java.lang.String r2 = "jobScheduled"
                r0.aXYSYCVY(r1, r13, r2)
            L98:
                com.paytm.paicommon.provider.AAnYcst r13 = r11.this$0
                com.paytm.paicommon.schedulers.MY3jR r13 = com.paytm.paicommon.provider.AAnYcst.eLbhX59K(r13)
                r0 = 30000(0x7530, double:1.4822E-319)
                p6.LNd998w$MY3jR r2 = r11.$sdkType
                r13.zDWsfFRp(r0, r2)
            La5:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.paicommon.provider.AAnYcst.C1184AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1184AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ LNd998w.MY3jR $sdkType;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LNd998w.MY3jR mY3jR, Context context, AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$sdkType = mY3jR;
            this.$appContext = context;
            this.this$0 = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$sdkType, this.$appContext, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
        
            if (r6 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L67
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                r5.label = r3
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r6 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r5)
                if (r6 != r0) goto L2c
                goto L66
            L2c:
                j6.Bv3FS r6 = p282j6.Bv3FS.eszJ2B0a
                p6.LNd998w$MY3jR r1 = r5.$sdkType
                n6.AAnYcst$AAnYcst r6 = r6.zDWsfFRp(r1)
                p6.LNd998w r1 = p466p6.LNd998w.eszJ2B0a
                p6.LNd998w$MY3jR r3 = r5.$sdkType
                java.lang.String r1 = r1.eLbhX59K(r3)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "("
                r3.append(r4)
                r3.append(r1)
                java.lang.String r1 = ") uploadPriorityEvents(): send signal events"
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                r3 = 0
                java.lang.Object[] r3 = new java.lang.Object[r3]
                r6.eszJ2B0a(r1, r3)
                com.paytm.paicommon.XR9Xco r6 = com.paytm.paicommon.XR9Xco.eszJ2B0a
                android.content.Context r1 = r5.$appContext
                p6.LNd998w$MY3jR r3 = r5.$sdkType
                r5.label = r2
                java.lang.Object r6 = r6.eszJ2B0a(r1, r3, r5)
                if (r6 != r0) goto L67
            L66:
                return r0
            L67:
                androidx.work.XR9Xco$MY3jR r6 = (androidx.work.XR9Xco.MY3jR) r6
                boolean r6 = r6 instanceof androidx.work.XR9Xco.MY3jR.RFQ3AA8
                if (r6 != 0) goto L7a
                com.paytm.paicommon.provider.AAnYcst r6 = r5.this$0
                com.paytm.paicommon.schedulers.MY3jR r6 = com.paytm.paicommon.provider.AAnYcst.eLbhX59K(r6)
                r0 = 30000(0x7530, double:1.4822E-319)
                p6.LNd998w$MY3jR r2 = r5.$sdkType
                r6.zDWsfFRp(r0, r2)
            L7a:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.paicommon.provider.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(com.paytm.paicommon.provider.MY3jR configProvider, com.paytm.paicommon.schedulers.MY3jR jobScheduler, p282j6.MY3jR analyticsEventRepository) {
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        Intrinsics.checkNotNullParameter(analyticsEventRepository, "analyticsEventRepository");
        this.eszJ2B0a = configProvider;
        this.aXYSYCVY = jobScheduler;
        this.eLbhX59K = analyticsEventRepository;
        this.zDWsfFRp = new GsonBuilder().serializeSpecialFloatingPointValues().disableHtmlEscaping().create();
    }

    public final void dUI84(Context context, LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(JmXmcSi.eszJ2B0a.eLbhX59K()), null, null, new MY3jR(sdkType, context, this, null), 3, null);
    }

    public final void ivfTYNl(p466p6.Lx1jI signalEvent, JQAVH jqavh, LNd998w.MY3jR sdkType, String sdkVersion) {
        Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        try {
            zDWsfFRp(null, signalEvent, jqavh, sdkType, sdkVersion);
        } catch (Exception e10) {
            e10.getMessage();
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
        } catch (p344l6.MY3jR e11) {
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ") DoNotRetryException " + e11.getLocalizedMessage(), new Object[0]);
        }
    }

    public final void mTWLV(LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, JmXmcSi.eszJ2B0a.eLbhX59K(), null, new C1184AAnYcst(sdkType, this, null), 2, null);
    }

    public final Locale oZ7qYn(LNd998w.MY3jR mY3jR) {
        try {
            return XbU7b.eszJ2B0a(Resources.getSystem().getConfiguration()).eLbhX59K(0);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).zDWsfFRp(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")", new Object[0]);
            return null;
        }
    }

    public final String osx7Pl0E(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return this.zDWsfFRp.toJson(obj);
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            return "parsing failure";
        }
    }

    public final void q1ORKN(RFQ3AA8 config, JQAVH jqavh, p282j6.RFQ3AA8 configPreferenceStore, LNd998w.MY3jR sdkType, String sdkVersion) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(configPreferenceStore, "configPreferenceStore");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        try {
            if (config.getUserId() == null) {
                return;
            }
            Locale localeOZ7qYn = oZ7qYn(sdkType);
            String strQLLw0g = configPreferenceStore.qLLw0g();
            if (localeOZ7qYn != null) {
                if (strQLLw0g != null && strQLLw0g.length() != 0 && Intrinsics.areEqual(strQLLw0g, localeOZ7qYn.toString())) {
                    return;
                }
                configPreferenceStore.dUI84(localeOZ7qYn.toString());
                uYRSwDm(localeOZ7qYn, jqavh, sdkType, sdkVersion);
            }
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
        }
    }

    public final void qLLw0g(Context context, p466p6.Lx1jI signalEvent, JQAVH jqavh, LNd998w.MY3jR sdkType, String sdkVersion) {
        Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        try {
            if (zDWsfFRp(context, signalEvent, jqavh, sdkType, sdkVersion)) {
                try {
                    Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.SIGNAL).oZ7qYn("signalEvent.priority - >>>>>>" + signalEvent.getPriority(), new Object[0]);
                    if (zPJpxWz(signalEvent, sdkType, this.eszJ2B0a)) {
                        mTWLV(sdkType);
                    } else {
                        uTIfLNK0(sdkType);
                    }
                } catch (Exception e10) {
                    e = e10;
                    Exception exc = e;
                    exc.getMessage();
                    Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(exc, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
                } catch (p344l6.MY3jR e11) {
                    e = e11;
                    p344l6.MY3jR mY3jR = e;
                    Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ") DoNotRetryException " + mY3jR.getLocalizedMessage(), new Object[0]);
                }
            }
        } catch (Exception e12) {
            e = e12;
        } catch (p344l6.MY3jR e13) {
            e = e13;
        }
    }

    public final String rjljd6i(Context context) {
        int i10 = context.getResources().getConfiguration().uiMode & 48;
        if (i10 != 16) {
            return i10 != 32 ? "undefined" : SFConstants.UI_TYPE_DARK;
        }
        return "light";
    }

    public final void uTIfLNK0(LNd998w.MY3jR mY3jR) {
        Long lValueOf;
        Integer uploadFrequency = this.eszJ2B0a.aXYSYCVY().getUploadFrequency();
        if ((uploadFrequency != null ? uploadFrequency.intValue() : 0) <= 0) {
            lValueOf = 10000L;
        } else {
            Integer uploadFrequency2 = this.eszJ2B0a.aXYSYCVY().getUploadFrequency();
            lValueOf = uploadFrequency2 != null ? Long.valueOf(((long) uploadFrequency2.intValue()) * 1000) : null;
        }
        if (lValueOf != null) {
            this.aXYSYCVY.zDWsfFRp(lValueOf.longValue(), mY3jR);
        }
    }

    public final void uYRSwDm(Locale locale, JQAVH jqavh, LNd998w.MY3jR mY3jR, String str) {
        qLLw0g(null, new p466p6.Lx1jI("device_language", new LanguageEvent(locale.getLanguage(), locale.getISO3Language(), locale.getCountry(), locale.getISO3Country(), locale.getDisplayCountry(), locale.getDisplayName(), locale.toString(), locale.getDisplayLanguage()), null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -4, 63, null), jqavh, mY3jR, str);
    }

    public final void yxejkub(p466p6.Lx1jI lx1jI, RFQ3AA8 rfq3aa8, JQAVH jqavh, LNd998w.MY3jR mY3jR, String str) {
        try {
            p436o6.MY3jR.eszJ2B0a.osx7Pl0E(lx1jI.getEventType(), rfq3aa8, mY3jR);
        } catch (Exception e10) {
            e10.getMessage();
        }
        lx1jI.dhljW(osx7Pl0E(lx1jI.getPayload()));
        lx1jI.sgXstV(rfq3aa8.getDeviceId());
        lx1jI.f4bPf(rfq3aa8.getUserId());
        int messageVersion = rfq3aa8.getMessageVersion();
        if (messageVersion == null) {
            messageVersion = 0;
        }
        lx1jI.kOOHmYh(messageVersion);
        if (lx1jI.getDeviceDateTime() <= 0) {
            lx1jI.myMyVU(Jg4Z0Io9.eszJ2B0a.eszJ2B0a());
        }
        lx1jI.ceTXybVl(rfq3aa8.getClientName());
        lx1jI.fk0tr(rfq3aa8.getAppVersion());
        lx1jI.pXVfQS(rfq3aa8.getReleaseVersion());
        lx1jI.baBvqf(str);
        lx1jI.gA0EO(rfq3aa8.getAppLanguage());
        lx1jI.hOK23P5(rfq3aa8.getLastAppOpenDate());
        lx1jI.oqgjooY(rfq3aa8.getOsType());
        lx1jI.htsFy(rfq3aa8.getOsVersion());
        lx1jI.wZvYQ(rfq3aa8.getModel());
        lx1jI.z3luKc(rfq3aa8.getBrand());
        if (jqavh != null) {
            lx1jI.yiLiUsMh(String.valueOf(jqavh.getLatitude()));
            lx1jI.jNLC3lHE(String.valueOf(jqavh.getLongitude()));
        }
        lx1jI.jdF33N(rfq3aa8.getAdvertisementId());
        lx1jI.rrOpSI(rfq3aa8.getCom.paytm.contactsSdk.constant.ContactsConstant.IP java.lang.String());
        lx1jI.egsKh(rfq3aa8.getCarrier());
        lx1jI.d3penA(rfq3aa8.getConnectionType());
        lx1jI.gOqrBax(rfq3aa8.getLaunchSource());
        lx1jI.aNB31q(Integer.valueOf(p763z6.AAnYcst.Provider.eszJ2B0a().getCode()));
        Context contextJAM6dcNA = HicDZW.bsO5Vo.jAM6dcNA();
        if (contextJAM6dcNA != null) {
            lx1jI.sVizei(Integer.valueOf(p763z6.MY3jR.C2392MY3jR.eLbhX59K(p763z6.MY3jR.Companion, contextJAM6dcNA, false, 2, null).getCode()));
        }
    }

    public final boolean zDWsfFRp(Context context, p466p6.Lx1jI lx1jI, JQAVH jqavh, LNd998w.MY3jR mY3jR, String str) {
        HicDZW hicDZWEImdmIyv;
        if (lx1jI.getPayload() == null) {
            Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ") SignalSDKLog - Event discarded at paytm analytics , null event found", new Object[0]);
            return false;
        }
        Boolean boolValueOf = context != null ? Boolean.valueOf(p527r7.MY3jR.eszJ2B0a.eszJ2B0a(context)) : null;
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(mY3jR);
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ") SignalSDKLog - Accessibility status: " + boolValueOf, new Object[0]);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            lx1jI.wtGiK9b(bool);
        }
        lx1jI.bzHsCEa(context != null ? Boolean.valueOf(VX4rr.eszJ2B0a(context)) : null);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        lx1jI.fIz14cTt(aAnYcst.oyaOvpOs());
        aAnYcst.rtsRj();
        lx1jI.ydGaB1bU(aAnYcst.rtsRj());
        lx1jI.getDeviceSpecs();
        lx1jI.gbFHS2(aAnYcst.sMxPLer());
        if (this.eszJ2B0a.aXYSYCVY().getCustomDimension() != null && (lx1jI.getPayload() instanceof Map)) {
            p436o6.AAnYcst aAnYcst2 = p436o6.AAnYcst.eszJ2B0a;
            Object payload = lx1jI.getPayload();
            Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            Map map = (Map) payload;
            Map customDimension = this.eszJ2B0a.aXYSYCVY().getCustomDimension();
            if (customDimension == null) {
                customDimension = MapsKt.emptyMap();
            }
            lx1jI.dhljW(aAnYcst2.eszJ2B0a(map, customDimension));
        }
        lx1jI.akPTh9t(context != null ? rjljd6i(context) : null);
        yxejkub(lx1jI, this.eszJ2B0a.aXYSYCVY(), jqavh, mY3jR, str);
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        Map mapIvfTYNl = n1vNRFSd.ivfTYNl(lx1jI, this.eszJ2B0a.aXYSYCVY(), mY3jR);
        p466p6.Lx1jI lx1jI2 = mapIvfTYNl != null ? (p466p6.Lx1jI) mapIvfTYNl.get("normalEvent") : null;
        p466p6.Lx1jI lx1jI3 = mapIvfTYNl != null ? (p466p6.Lx1jI) mapIvfTYNl.get("sfevent") : null;
        p466p6.Lx1jI lx1jI4 = mapIvfTYNl != null ? (p466p6.Lx1jI) mapIvfTYNl.get("bankevent") : null;
        LNd998w.MY3jR mY3jR2 = LNd998w.MY3jR.SIGNAL;
        bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("normalEvent in PushEventProvider>>>> - >>>>>>" + lx1jI2, new Object[0]);
        bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("bankEvent in PushEventProvider>>>> - >>>>>>" + lx1jI4, new Object[0]);
        bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("sfEvent on PushEventProvider>>>> - >>>>>>" + lx1jI3, new Object[0]);
        if (lx1jI2 != null) {
            this.eLbhX59K.eLbhX59K(lx1jI2);
        }
        if (lx1jI3 != null) {
            this.eLbhX59K.eLbhX59K(lx1jI3);
        }
        if (lx1jI4 != null) {
            this.eLbhX59K.eLbhX59K(lx1jI4);
        }
        if (mY3jR != LNd998w.MY3jR.PUSH_SIGNAL && (Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY().getBankSignalOnSf(), bool) || Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY().getBankSignalOnVertical(), bool))) {
            RFQ3AA8 rfq3aa8AXYSYCVY = this.eszJ2B0a.aXYSYCVY();
            LNd998w.MY3jR mY3jR3 = LNd998w.MY3jR.BANK_SIGNAL;
            p466p6.Lx1jI lx1jIZDWsfFRp = n1vNRFSd.zDWsfFRp(lx1jI, rfq3aa8AXYSYCVY, mY3jR3);
            bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("bankSignalEvents on PushEventProvider>>>> - >>>>>>" + lx1jIZDWsfFRp, new Object[0]);
            if (lx1jIZDWsfFRp != null && context != null && (hicDZWEImdmIyv = aAnYcst.eImdmIyv(context.getApplicationContext(), mY3jR3)) != null) {
                hicDZWEImdmIyv.kOOHmYh().aXYSYCVY().eLbhX59K(lx1jIZDWsfFRp);
            }
        }
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ") SignalSDKLog - Event added to local DB - Type: " + lx1jI.getEventType() + " Payload: " + lx1jI.getPayload(), new Object[0]);
        lNd998w.eLbhX59K(mY3jR);
        lx1jI.getEventType();
        Objects.toString(lx1jI.getPayload());
        return true;
    }

    public final boolean zPJpxWz(p466p6.Lx1jI signalEvent, LNd998w.MY3jR sdkType, com.paytm.paicommon.provider.MY3jR configProvider) {
        Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Integer priority = signalEvent.getPriority();
        return priority != null && priority.intValue() == 100 && sdkType == LNd998w.MY3jR.PUSH_SIGNAL;
    }
}
