package net.one97.paytm.coins.repository;

import Tp.N1vNRFSd;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import org.json.JSONException;
import org.json.JSONObject;
import p653vc.CheckBalanceApiModel;
import p653vc.PaytmCoinsPassBookModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements net.one97.paytm.coins.repository.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ AfGFIA $data;
        final /* synthetic */ Ref.ObjectRef<String> $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Ref.ObjectRef<String> objectRef, AfGFIA afGFIA, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$url = objectRef;
            this.$data = afGFIA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$url, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, this.$url.element, CommonMethods.eszJ2B0a.gOqrBax(), new CashbackAllCards(), null, this.$data, "PointsPassbookLanding", CJRCommonNetworkCall.UserFacing.USER_FACING, 1, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.coins.repository.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1605MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<String> $_url;
        final /* synthetic */ AfGFIA $data;
        final /* synthetic */ JSONObject $jsonObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1605MY3jR(Ref.ObjectRef<String> objectRef, JSONObject jSONObject, AfGFIA afGFIA, Continuation<? super C1605MY3jR> continuation) {
            super(2, continuation);
            this.$_url = objectRef;
            this.$jsonObject = jSONObject;
            this.$data = afGFIA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1605MY3jR(this.$_url, this.$jsonObject, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.POST, this.$_url.element, CommonMethods.eszJ2B0a.fIz14cTt(), new CheckBalanceApiModel(null, 1, null), this.$jsonObject.toString(), this.$data, "PaytmCoinLandingActivity", CJRCommonNetworkCall.UserFacing.USER_FACING, 0, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1605MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<String> $_body;
        final /* synthetic */ Ref.ObjectRef<String> $_url;
        final /* synthetic */ AfGFIA $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, AfGFIA afGFIA, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$_url = objectRef;
            this.$_body = objectRef2;
            this.$data = afGFIA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$_url, this.$_body, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.POST, this.$_url.element, CommonMethods.eszJ2B0a.fIz14cTt(), new PaytmCoinsPassBookModel(null, 1, null), this.$_body.element, this.$data, "PaytmCoinLandingActivity", CJRCommonNetworkCall.UserFacing.USER_FACING, 0, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.one97.paytm.coins.repository.AAnYcst
    public ZKBAd aXYSYCVY() throws JSONException {
        AfGFIA afGFIA = new AfGFIA();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String strOqgjooY = N1vNRFSd.eszJ2B0a.oqgjooY();
        T t10 = strOqgjooY;
        if (strOqgjooY == null) {
            t10 = "";
        }
        objectRef.element = t10;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ScanNPayPaymentsConstants.BODY, new JSONObject());
        jSONObject.put("request", jSONObject2);
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C1605MY3jR(objectRef, jSONObject, afGFIA, null), 3, null);
        return afGFIA;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    @Override // net.one97.paytm.coins.repository.AAnYcst
    public ZKBAd eLbhX59K(int i10) {
        AfGFIA afGFIA = new AfGFIA();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = N1vNRFSd.eszJ2B0a.htsFy();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = ivfTYNl(i10);
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(objectRef, objectRef2, afGFIA, null), 3, null);
        return afGFIA;
    }

    @Override // net.one97.paytm.coins.repository.AAnYcst
    public ZKBAd eszJ2B0a(String merchantTransactionId) {
        Intrinsics.checkNotNullParameter(merchantTransactionId, "merchantTransactionId");
        AfGFIA afGFIA = new AfGFIA();
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, N1vNRFSd.eszJ2B0a.akPTh9t() + merchantTransactionId + "?sso_token=" + net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getSSOToken(), CommonMethods.eszJ2B0a.baBvqf(), new CJROrderSummary(), null, afGFIA, "PointPassBookDetailPage", CJRCommonNetworkCall.UserFacing.USER_FACING, 0, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    public final String ivfTYNl(int i10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("request", jSONObject2);
        jSONObject2.put(ScanNPayPaymentsConstants.BODY, jSONObject3);
        jSONObject3.put("pageNum", i10);
        jSONObject3.put(CJRConstants.PAGE_SIZE, 20);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v8, types: [T, java.lang.String] */
    @Override // net.one97.paytm.coins.repository.AAnYcst
    public ZKBAd zDWsfFRp(Long l10, String str) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = N1vNRFSd.eszJ2B0a.rjljd6i() + "&redemptionTypes=COINS&statusList=" + Zp.RFQ3AA8.HicDZW.eszJ2B0a.osx7Pl0E() + "&pageSize=10";
        if (l10 != null) {
            long jLongValue = l10.longValue();
            objectRef.element = objectRef.element + "&beforeTime=" + jLongValue;
        }
        if (str != null && str.length() != 0) {
            objectRef.element = objectRef.element + "&excludedIds=" + str;
        }
        AfGFIA afGFIA = new AfGFIA();
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(objectRef, afGFIA, null), 3, null);
        return afGFIA;
    }
}
