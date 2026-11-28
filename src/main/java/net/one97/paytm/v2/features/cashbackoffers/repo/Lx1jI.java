package net.one97.paytm.v2.features.cashbackoffers.repo;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.net.URLEncoder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.JmXmcSi;
import net.one97.paytm.common.entity.vipcashback.CampaignData;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Lx1jI implements net.one97.paytm.v2.repo.W7Cnq5 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Lx1jI(Context appContext) {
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
        Intrinsics.checkNotNullParameter(dealIdsList, "dealIdsList");
        AfGFIA afGFIA = new AfGFIA();
        try {
            Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
            String strRjljd6i = n1vNRFSd.rjljd6i();
            Zp.RFQ3AA8.HicDZW.MY3jR mY3jR = Zp.RFQ3AA8.HicDZW.eszJ2B0a;
            String str4 = (strRjljd6i + "&statusList=" + mY3jR.oZ7qYn() + "," + mY3jR.zDWsfFRp() + "&") + "pageSize=20&";
            if (TextUtils.isEmpty(str4)) {
                return afGFIA;
            }
            String str5 = "";
            if (str == null || str.length() == 0) {
                str3 = "";
            } else {
                str3 = "excludedIds=" + str + "&";
            }
            if (str2 != null && str2.length() != 0) {
                str5 = "beforeTime=" + str2 + "&";
            }
            String str6 = str4 + str3 + str5;
            if (!TextUtils.isEmpty(dealIdsList)) {
                str6 = n1vNRFSd.pIeOLUO0() + "?dealIds=" + dealIdsList;
            }
            try {
                CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str6, CommonMethods.eszJ2B0a.gOqrBax(), new CashbackAllCards(), null, afGFIA, "DealLanding", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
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
    public ZKBAd ivfTYNl(String str, int i10, int i11) {
        AfGFIA afGFIA = new AfGFIA();
        try {
            String strXAepMXB = Tp.N1vNRFSd.eszJ2B0a.xAepMXB();
            if (!TextUtils.isEmpty(strXAepMXB)) {
                String str2 = strXAepMXB + "?after_id" + SFMiYa.EQUAL_TO + i10 + "&page_number" + SFMiYa.EQUAL_TO + "1&page_size=20&page_offset" + SFMiYa.EQUAL_TO + i11;
                if (!TextUtils.isEmpty(str)) {
                    String strEncode = URLEncoder.encode(str, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                    str2 = str2 + "&offer_tag" + SFMiYa.EQUAL_TO + StringsKt.replace$default(strEncode, ku.XbU7b.ANY_NON_NULL_MARKER, "%20", false, 4, (Object) null);
                }
                try {
                    CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str2, CommonMethods.eszJ2B0a.gOqrBax(), new CampaignData(), null, afGFIA, "CashbackLanding", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
                    return afGFIA;
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd zDWsfFRp(String offersTag) {
        Intrinsics.checkNotNullParameter(offersTag, "offersTag");
        return new AfGFIA();
    }
}
