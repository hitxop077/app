package net.one97.paytm.v2.features.merchantvoucher;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucherListModal;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.repo.W7Cnq5;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.utils.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 implements W7Cnq5 {
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public Object aXYSYCVY(String str, Continuation continuation) {
        return Lx1jI.ivfTYNl(new MY3jR(null));
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd eLbhX59K(String filter, String pageNo) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(pageNo, "pageNo");
        AfGFIA afGFIA = new AfGFIA();
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        String strOZ7qYn = XbU7b.eszJ2B0a.oZ7qYn(filter, pageNo, true);
        if (strOZ7qYn == null) {
            strOZ7qYn = "";
        }
        commonUtility.yxejkub(methodType, strOZ7qYn, CommonMethods.eszJ2B0a.gOqrBax(), new CashbackVoucherListModal(), null, afGFIA, "voucherlist", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd eszJ2B0a(String str, String str2, Boolean bool, String dealIdsList) {
        Intrinsics.checkNotNullParameter(dealIdsList, "dealIdsList");
        return new AfGFIA();
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd ivfTYNl(String str, int i10, int i11) {
        return new AfGFIA();
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd zDWsfFRp(String offersTag) {
        Intrinsics.checkNotNullParameter(offersTag, "offersTag");
        return new AfGFIA();
    }
}
