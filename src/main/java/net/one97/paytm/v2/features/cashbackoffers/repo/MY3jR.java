package net.one97.paytm.v2.features.cashbackoffers.repo;

import android.content.Context;
import android.text.TextUtils;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.JmXmcSi;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements net.one97.paytm.v2.repo.W7Cnq5 {
    public static final C2082MY3jR aXYSYCVY = new C2082MY3jR(null);
    public static final int eLbhX59K = 8;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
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
            return ((AAnYcst) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbackoffers.repo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2082MY3jR {
        public /* synthetic */ C2082MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2082MY3jR() {
        }
    }

    public MY3jR(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public Object aXYSYCVY(String str, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new AAnYcst(null));
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd eLbhX59K(String filter, String pageNo) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(pageNo, "pageNo");
        return new AfGFIA();
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd eszJ2B0a(String str, String str2, Boolean bool, String dealIdsList) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(dealIdsList, "dealIdsList");
        AfGFIA afGFIA = new AfGFIA();
        try {
            String strRjljd6i = Tp.N1vNRFSd.eszJ2B0a.rjljd6i();
            Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
            String strEszJ2B0a = mY3jR.eszJ2B0a();
            String strOsx7Pl0E = mY3jR.osx7Pl0E();
            Zp.RFQ3AA8.HicDZW.MY3jR mY3jR2 = Zp.RFQ3AA8.HicDZW.eszJ2B0a;
            String str5 = strRjljd6i + "&redemptionTypes=" + strEszJ2B0a + ",UPI,PPBL," + strOsx7Pl0E + ",GV_CASHBACK,PG_CASHBACK&statusList=" + mY3jR2.osx7Pl0E() + "," + mY3jR2.ivfTYNl() + "&";
            if (TextUtils.isEmpty(str5)) {
                return afGFIA;
            }
            String str6 = "";
            if (str == null || str.length() == 0) {
                str3 = "";
            } else {
                str3 = "excludedIds=" + str + "&";
            }
            if (str2 == null || str2.length() == 0) {
                str4 = "";
            } else {
                str4 = "beforeTime=" + str2 + "&";
            }
            if (bool != null) {
                str6 = "isAggregationRequired=" + bool;
            }
            try {
                CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str5 + str3 + str4 + str6, CommonMethods.eszJ2B0a.gOqrBax(), new CashbackAllCards(), null, afGFIA, "DealLanding", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
                return afGFIA;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        e.getMessage();
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public AfGFIA ivfTYNl(String str, int i10, int i11) {
        return new AfGFIA();
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd zDWsfFRp(String offersTag) {
        Intrinsics.checkNotNullParameter(offersTag, "offersTag");
        return new AfGFIA();
    }
}
