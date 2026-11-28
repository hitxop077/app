package net.one97.paytm.smssdk.consent.fetch;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.smssdk.JQAVH;
import p482pn.ConsentStatus;
import p482pn.ConsentStatusResponse;
import p482pn.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements net.one97.paytm.smssdk.consent.fetch.MY3jR {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eszJ2B0a(null, this);
        }
    }

    public AAnYcst() {
        String simpleName = AAnYcst.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.eszJ2B0a = simpleName;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.paytm.smssdk.consent.fetch.MY3jR
    public Object eszJ2B0a(List list, Continuation continuation) {
        MY3jR mY3jR;
        AAnYcst aAnYcst;
        ConsentStatusResponse response;
        List<XbU7b> preferences;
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
        Object consentFromUps = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        LinkedHashMap linkedHashMap = null;
        if (i11 == 0) {
            ResultKt.throwOnFailure(consentFromUps);
            if (list.isEmpty()) {
                return null;
            }
            JQAVH jqavh = JQAVH.eszJ2B0a;
            if (jqavh.c1pvtY() == null) {
                return new p238hn.MY3jR(-4, null, 2, null);
            }
            list.toString();
            p056bn.MY3jR mY3jRMTWLV = jqavh.mTWLV();
            mY3jR.L$0 = this;
            mY3jR.label = 1;
            consentFromUps = mY3jRMTWLV.getConsentFromUps(list, mY3jR);
            if (consentFromUps == coroutine_suspended) {
                return coroutine_suspended;
            }
            aAnYcst = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (AAnYcst) mY3jR.L$0;
            ResultKt.throwOnFailure(consentFromUps);
        }
        p238hn.MY3jR mY3jR2 = (p238hn.MY3jR) consentFromUps;
        String str = aAnYcst.eszJ2B0a;
        Objects.toString(mY3jR2);
        if (mY3jR2.getStatusCode() == 200) {
            ConsentStatus consentStatus = mY3jR2.getConsentStatus();
            if (consentStatus != null && (response = consentStatus.getResponse()) != null && (preferences = response.getPreferences()) != null) {
                List<XbU7b> list2 = preferences;
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                for (XbU7b xbU7b : list2) {
                    Pair pair = TuplesKt.to(xbU7b.getKey(), Boxing.boxBoolean(xbU7b.getValue()));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
            }
            if (linkedHashMap != null) {
                JQAVH.eszJ2B0a.d3penA(linkedHashMap);
            }
        }
        return mY3jR2;
    }
}
