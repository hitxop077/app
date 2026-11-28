package net.one97.paytm.passbook.uthdetails.data;

import Ac.HicDZW;
import Hg.PassbookTransactionHistoryResponse;
import android.content.Context;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst implements net.one97.paytm.passbook.uthdetails.data.MY3jR {
    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aXYSYCVY;
    public final Context eszJ2B0a;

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
            return AAnYcst.this.eszJ2B0a(null, null, null, null, null, null, null, 0, this);
        }
    }

    public AAnYcst(Context appContext, net.one97.paytm.passbook.caching.db.uthListing.AAnYcst cache) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.eszJ2B0a = appContext;
        this.aXYSYCVY = cache;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.paytm.passbook.uthdetails.data.MY3jR
    public Object eszJ2B0a(String str, String str2, Long l10, String str3, String str4, String str5, String str6, int i10, Continuation continuation) {
        MY3jR mY3jR;
        AAnYcst aAnYcst;
        List listSplit$default;
        PassbookTransactionHistoryResponse passbookTransactionHistoryResponseEszJ2B0a;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i11 = mY3jR.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i11 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objJdF33N = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = mY3jR.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objJdF33N);
                String str7 = (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{SFMiYa.COLON}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.getOrNull(listSplit$default, 0);
                if (str7 != null && str7.length() != 0) {
                    net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst2 = this.aXYSYCVY;
                    mY3jR.L$0 = this;
                    mY3jR.label = 1;
                    objJdF33N = aAnYcst2.jdF33N(str7, mY3jR);
                    if (objJdF33N == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aAnYcst = this;
                }
                return null;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (AAnYcst) mY3jR.L$0;
            ResultKt.throwOnFailure(objJdF33N);
            ROakya rOakya = (ROakya) objJdF33N;
            if (rOakya != null && (passbookTransactionHistoryResponseEszJ2B0a = p081ci.MY3jR.eszJ2B0a.eszJ2B0a(rOakya, aAnYcst.eszJ2B0a)) != null) {
                return p597th.AAnYcst.zDWsfFRp.aXYSYCVY(passbookTransactionHistoryResponseEszJ2B0a);
            }
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
        return null;
    }
}
