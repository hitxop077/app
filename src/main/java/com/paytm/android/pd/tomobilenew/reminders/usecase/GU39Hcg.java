package com.paytm.android.pd.tomobilenew.reminders.usecase;

import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import java.math.BigDecimal;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import org.json.JSONArray;
import org.json.JSONObject;
import p554s4.ReminderDetails;
import p554s4.SetReminderH5Config;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg implements W7Cnq5 {
    public final O3.RFQ3AA8 aXYSYCVY;
    public final com.paytm.android.pd.common.repo.MY3jR eLbhX59K;
    public final H3.MY3jR eszJ2B0a;
    public final UjGBKKw ivfTYNl;
    public final UjGBKKw osx7Pl0E;
    public final Gson zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ ReminderPulseData $pulseData;
        final /* synthetic */ p554s4.O5Z56VT6 $selectionType;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Bundle $bundle;
            final /* synthetic */ Context $context;
            final /* synthetic */ SetReminderH5Config $setReminderData;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, SetReminderH5Config setReminderH5Config, Context context, Bundle bundle, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
                this.$setReminderData = setReminderH5Config;
                this.$context = context;
                this.$bundle = bundle;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$setReminderData, this.$context, this.$bundle, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                O3.RFQ3AA8 rfq3aa8 = this.this$0.aXYSYCVY;
                String url = this.$setReminderData.getUrl();
                rfq3aa8.bsO5Vo(this.$context, this.$setReminderData.getAid(), url, this.$bundle, true);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p554s4.O5Z56VT6 o5z56vt6, ReminderPulseData reminderPulseData, Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$selectionType = o5z56vt6;
            this.$pulseData = reminderPulseData;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new AAnYcst(this.$selectionType, this.$pulseData, this.$context, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x011c, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r15, r8, r14) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 300
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.usecase.GU39Hcg.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.oZ7qYn(null, this);
        }
    }

    public GU39Hcg(H3.MY3jR configStore, O3.RFQ3AA8 communicator, com.paytm.android.pd.common.repo.MY3jR repo, Gson gson, UjGBKKw defaultDispatcher, UjGBKKw mainDispatcher) {
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.eszJ2B0a = configStore;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = repo;
        this.zDWsfFRp = gson;
        this.ivfTYNl = defaultDispatcher;
        this.osx7Pl0E = mainDispatcher;
    }

    public static /* synthetic */ void qLLw0g(GU39Hcg gU39Hcg, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "LaunchH5ForSetReminder";
        }
        gU39Hcg.zPJpxWz(str, str2);
    }

    @Override // com.paytm.android.pd.tomobilenew.reminders.usecase.W7Cnq5
    public Object eszJ2B0a(Context context, p554s4.O5Z56VT6 o5z56vt6, ReminderPulseData reminderPulseData, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.ivfTYNl, new AAnYcst(o5z56vt6, reminderPulseData, context, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(p554s4.O5Z56VT6 o5z56vt6, Continuation continuation) {
        MY3jR mY3jR;
        GU39Hcg gU39Hcg;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objEszJ2B0a = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            Pair pairEszJ2B0a = p732y4.MY3jR.eszJ2B0a(o5z56vt6);
            String str = (String) pairEszJ2B0a.component1();
            String str2 = (String) pairEszJ2B0a.component2();
            com.paytm.android.pd.common.repo.MY3jR mY3jR2 = this.eLbhX59K;
            mY3jR.L$0 = this;
            mY3jR.L$1 = o5z56vt6;
            mY3jR.label = 1;
            objEszJ2B0a = mY3jR2.eszJ2B0a(str, str2, mY3jR);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            gU39Hcg = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o5z56vt6 = (p554s4.O5Z56VT6) mY3jR.L$1;
            gU39Hcg = (GU39Hcg) mY3jR.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        ReminderDetails reminderDetailsQ1ORKN = gU39Hcg.q1ORKN((p584t4.MY3jR) objEszJ2B0a);
        if (reminderDetailsQ1ORKN != null) {
            String json = gU39Hcg.zDWsfFRp.toJson(reminderDetailsQ1ORKN);
            Intrinsics.checkNotNull(json);
            return json;
        }
        String json2 = gU39Hcg.zDWsfFRp.toJson(o5z56vt6.getSearchSelectionData());
        Intrinsics.checkNotNull(json2);
        return json2;
    }

    public final ReminderDetails q1ORKN(p584t4.MY3jR mY3jR) {
        String strN84TFkA9;
        if (mY3jR == null || (strN84TFkA9 = mY3jR.n84TFkA9()) == null || strN84TFkA9.length() == 0) {
            return null;
        }
        String strN84TFkA10 = mY3jR.n84TFkA9();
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
        return new ReminderDetails(strN84TFkA10, numBsO5Vo, mY3jR.sMxPLer(), dELbhX59K, strJAM6dcNA, strRtsRj, strRJCQt16, strOyaOvpOs, strUYRSwDm, strMTWLV, strWtGiK9b, strDUI84, strNyeBEo, dQLLw0g, lQ1ORKN, lUTIfLNK0, strYxejkub, mY3jR.eTQUrp(), mY3jR.c1pvtY(), mY3jR.eImdmIyv(), mY3jR.mK94T(), mY3jR.oZ7qYn(), mY3jR.jdF33N(), mY3jR.zDWsfFRp(), strIvfTYNl, mY3jR.osx7Pl0E(), mY3jR.gA0EO());
    }

    public final Bundle rjljd6i(String str) {
        Object objM429constructorimpl;
        Bundle bundle = new Bundle();
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt instanceof Boolean) {
                    bundle.putBoolean(next, ((Boolean) objOpt).booleanValue());
                } else if (objOpt instanceof Byte) {
                    bundle.putByte(next, ((Number) objOpt).byteValue());
                } else if (objOpt instanceof Character) {
                    bundle.putChar(next, ((Character) objOpt).charValue());
                } else if (objOpt instanceof Short) {
                    bundle.putShort(next, ((Number) objOpt).shortValue());
                } else if (objOpt instanceof Integer) {
                    bundle.putInt(next, ((Number) objOpt).intValue());
                } else if (objOpt instanceof Long) {
                    bundle.putLong(next, ((Number) objOpt).longValue());
                } else if (objOpt instanceof Float) {
                    bundle.putFloat(next, ((Number) objOpt).floatValue());
                } else if (objOpt instanceof Double) {
                    bundle.putDouble(next, ((Number) objOpt).doubleValue());
                } else if (objOpt instanceof BigDecimal) {
                    bundle.putDouble(next, ((BigDecimal) objOpt).doubleValue());
                } else if (objOpt instanceof String) {
                    bundle.putString(next, (String) objOpt);
                } else if (objOpt instanceof CharSequence) {
                    bundle.putCharSequence(next, (CharSequence) objOpt);
                } else if (objOpt instanceof JSONArray) {
                    bundle.putString(next, ((JSONArray) objOpt).toString());
                } else if (objOpt instanceof JSONObject) {
                    bundle.putString(next, ((JSONObject) objOpt).toString());
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m436isSuccessimpl(objM429constructorimpl)) {
            qLLw0g(this, "Parsed staticH5Parameters successfully", null, 2, null);
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            qLLw0g(this, "Error parsing staticH5Parameters: " + thM432exceptionOrNullimpl.getMessage(), null, 2, null);
        }
        return bundle;
    }

    public final void zPJpxWz(String str, String str2) {
    }
}
