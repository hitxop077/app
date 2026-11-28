package com.paytm.android.pd.tomobilenew.usecase;

import android.content.Context;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.SuggestionExperiment;
import p524r4.SuggestionRuleConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a implements VI3TfJlk {
    public final Context aXYSYCVY;
    public final Gson eLbhX59K;
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;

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
            return Gyx10a.this.eszJ2B0a(null, this);
        }
    }

    public Gyx10a(com.paytm.android.pd.common.repo.MY3jR pdRepo, Context context, Gson gson) {
        Intrinsics.checkNotNullParameter(pdRepo, "pdRepo");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.eszJ2B0a = pdRepo;
        this.aXYSYCVY = context;
        this.eLbhX59K = gson;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.paytm.android.pd.tomobilenew.usecase.VI3TfJlk
    public Object eszJ2B0a(VX4rr vX4rr, Continuation continuation) {
        MY3jR mY3jR;
        Gyx10a gyx10a;
        VX4rr vX4rr2;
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
        Object objZDWsfFRp = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZDWsfFRp);
            com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.osx7Pl0E();
            com.paytm.android.pd.common.repo.MY3jR mY3jR2 = this.eszJ2B0a;
            mY3jR.L$0 = this;
            mY3jR.L$1 = vX4rr;
            mY3jR.label = 1;
            objZDWsfFRp = mY3jR2.zDWsfFRp(mY3jR);
            if (objZDWsfFRp == coroutine_suspended) {
                return coroutine_suspended;
            }
            gyx10a = this;
            vX4rr2 = vX4rr;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vX4rr2 = (VX4rr) mY3jR.L$1;
            gyx10a = (Gyx10a) mY3jR.L$0;
            ResultKt.throwOnFailure(objZDWsfFRp);
        }
        com.paytm.android.pd.common.network.N1vNRFSd n1vNRFSd = (com.paytm.android.pd.common.network.N1vNRFSd) objZDWsfFRp;
        if (!(n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR)) {
            if (!(n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.ivfTYNl(MapsKt.hashMapOf(TuplesKt.to("isFallback", SDKConstants.FALSE)));
            return (List) ((com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst) n1vNRFSd).eszJ2B0a();
        }
        if (vX4rr2 != null) {
            vX4rr2.aXYSYCVY(new ZnYtB8l("config_miss", null, null, null, null, DrXCNOo9.osx7Pl0E(((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eszJ2B0a()), null, null, false, 478, null));
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpen = gyx10a.aXYSYCVY.getAssets().open("fallback_suggestion_experiments.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                SuggestionRuleConfig suggestionRuleConfig = (SuggestionRuleConfig) gyx10a.eLbhX59K.fromJson(text, SuggestionRuleConfig.class);
                List<SuggestionExperiment> suggestionExperiments = suggestionRuleConfig != null ? suggestionRuleConfig.getSuggestionExperiments() : null;
                com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.ivfTYNl(MapsKt.hashMapOf(TuplesKt.to("isFallback", "true")));
                List<SuggestionExperiment> list = suggestionExperiments;
                if (list != null && !list.isEmpty()) {
                    suggestionExperiments.toString();
                    return suggestionExperiments;
                }
                return CollectionsKt.emptyList();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th4));
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
                objM429constructorimpl = CollectionsKt.emptyList();
            }
            return (List) objM429constructorimpl;
        }
    }
}
