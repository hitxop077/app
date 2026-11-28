package com.paytm.android.pd.tomobilenew.usecase;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p524r4.SuggestionExperiment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg implements W7Cnq5 {
    public final VI3TfJlk eszJ2B0a;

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
            return GU39Hcg.this.eszJ2B0a(null, null, this);
        }
    }

    public GU39Hcg(VI3TfJlk getSuggestionExperimentsFromRemote) {
        Intrinsics.checkNotNullParameter(getSuggestionExperimentsFromRemote, "getSuggestionExperimentsFromRemote");
        this.eszJ2B0a = getSuggestionExperimentsFromRemote;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.paytm.android.pd.tomobilenew.usecase.W7Cnq5
    public Object eszJ2B0a(String str, VX4rr vX4rr, Continuation continuation) {
        MY3jR mY3jR;
        String str2;
        Object next;
        Object next2;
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
            VI3TfJlk vI3TfJlk = this.eszJ2B0a;
            mY3jR.L$0 = this;
            mY3jR.L$1 = str;
            mY3jR.label = 1;
            objEszJ2B0a = vI3TfJlk.eszJ2B0a(vX4rr, mY3jR);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) mY3jR.L$1;
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        List list = (List) objEszJ2B0a;
        if (list.isEmpty()) {
            return null;
        }
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.takeLast(str2, 2));
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        JQAVH.aXYSYCVY("Last two digits: " + iIntValue, null, 2, null);
        List list2 = list;
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            String range = ((SuggestionExperiment) next).getRange();
            if (range != null) {
                List listSplit$default = StringsKt.split$default((CharSequence) range, new String[]{Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                Iterator it3 = listSplit$default.iterator();
                while (it3.hasNext()) {
                    Integer intOrNull2 = StringsKt.toIntOrNull((String) it3.next());
                    if (intOrNull2 != null) {
                        arrayList.add(intOrNull2);
                    }
                }
                if (arrayList.size() == 2) {
                    int iIntValue2 = ((Number) arrayList.get(0)).intValue();
                    if (iIntValue <= ((Number) arrayList.get(1)).intValue() && iIntValue2 <= iIntValue) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        SuggestionExperiment suggestionExperiment = (SuggestionExperiment) next;
        if (suggestionExperiment != null) {
            return suggestionExperiment;
        }
        Iterator it4 = list2.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (((SuggestionExperiment) next2).getRange() != null);
        SuggestionExperiment suggestionExperiment2 = (SuggestionExperiment) next2;
        if (suggestionExperiment2 != null) {
            return suggestionExperiment2;
        }
        JQAVH.aXYSYCVY("Falling back to first config as no matching config found for user: " + str2, null, 2, null);
        return (SuggestionExperiment) CollectionsKt.firstOrNull(list);
    }
}
