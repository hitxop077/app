package com.paytm.android.chat.usecase.groups;

import android.net.Uri;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F implements SFMiYa {
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ Uri $uri;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Uri uri, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((String) obj, ((Number) obj2).intValue(), (Continuation<? super String>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Gyx10a.LNd998w {
            String str;
            String strELbhX59K;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String str2 = (String) this.L$0;
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = U080F.this.eszJ2B0a;
                this.L$0 = str2;
                this.label = 1;
                Object objZ3luKc = rfq3aa8.z3luKc(str2, this);
                if (objZ3luKc == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
                obj = objZ3luKc;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            G2.VI3TfJlk vI3TfJlk = (G2.VI3TfJlk) obj;
            if (vI3TfJlk == null) {
                String queryParameter = this.$uri.getQueryParameter(str);
                if (queryParameter != null) {
                    return queryParameter;
                }
                throw Gyx10a.LNd998w.INSTANCE;
            }
            p643v2.MY3jR mY3jRYdGaB1bU = vI3TfJlk.ydGaB1bU();
            if (mY3jRYdGaB1bU != null && (strELbhX59K = mY3jRYdGaB1bU.eLbhX59K()) != null) {
                return strELbhX59K;
            }
            String strIQPti = vI3TfJlk.iQPti();
            return strIQPti == null ? "" : strIQPti;
        }

        public final Object invoke(String str, int i10, Continuation<? super String> continuation) {
            AAnYcst aAnYcst = U080F.this.new AAnYcst(this.$uri, continuation);
            aAnYcst.L$0 = str;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return U080F.this.eszJ2B0a(null, this);
        }
    }

    public U080F(com.paytm.android.chat.data.repository.RFQ3AA8 repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.eszJ2B0a = repo;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.paytm.android.chat.usecase.groups.SFMiYa
    public Object eszJ2B0a(Uri uri, Continuation continuation) throws Gyx10a.MY3jR, Gyx10a.AAnYcst, Gyx10a.RFQ3AA8 {
        MY3jR mY3jR;
        String str;
        String str2;
        String str3;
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
        MY3jR mY3jR2 = mY3jR;
        Object obj = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Objects.toString(uri);
            String queryParameter = uri.getQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL);
            if (queryParameter == null) {
                throw Gyx10a.RFQ3AA8.INSTANCE;
            }
            String queryParameter2 = uri.getQueryParameter("channelCreatedAt");
            String queryParameter3 = uri.getQueryParameter("channelProfileUrl");
            if (queryParameter3 == null) {
                throw Gyx10a.MY3jR.INSTANCE;
            }
            String queryParameter4 = uri.getQueryParameter("name");
            String queryParameter5 = uri.getQueryParameter("templatizedName");
            if (queryParameter4 != null && !StringsKt.isBlank(queryParameter4)) {
                return new W7Cnq5(queryParameter4, queryParameter3, queryParameter2 != null ? queryParameter2 : "", queryParameter);
            }
            if (queryParameter5 == null || StringsKt.isBlank(queryParameter5)) {
                throw Gyx10a.AAnYcst.INSTANCE;
            }
            AAnYcst aAnYcst = new AAnYcst(uri, null);
            mY3jR2.L$0 = queryParameter;
            mY3jR2.L$1 = queryParameter2;
            mY3jR2.L$2 = queryParameter3;
            mY3jR2.label = 1;
            Object objMTWLV = com.paytm.android.chat.utils.GU39Hcg.mTWLV(queryParameter5, null, aAnYcst, mY3jR2, 2, null);
            if (objMTWLV == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = queryParameter;
            str2 = queryParameter2;
            obj = objMTWLV;
            str3 = queryParameter3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) mY3jR2.L$2;
            str2 = (String) mY3jR2.L$1;
            str = (String) mY3jR2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return new W7Cnq5((String) obj, str3, str2 != null ? str2 : "", str);
    }
}
