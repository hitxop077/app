package net.one97.paytm.phoenix.bridgeHandlers;

import java.util.ArrayList;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public final Fi.RFQ3AA8 aXYSYCVY;
    public final H5Event eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.bridgeHandlers.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1819AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $filter;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1819AAnYcst(String str, Continuation<? super C1819AAnYcst> continuation) {
            super(2, continuation);
            this.$filter = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C1819AAnYcst(this.$filter, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = AAnYcst.this;
                String str = this.$filter;
                this.label = 1;
                if (aAnYcst.aXYSYCVY(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1819AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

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
            return AAnYcst.this.aXYSYCVY(null, this);
        }
    }

    public AAnYcst(H5Event event, Fi.RFQ3AA8 mBridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mBridgeContext, "mBridgeContext");
        this.eszJ2B0a = event;
        this.aXYSYCVY = mBridgeContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(String str, Continuation continuation) throws JSONException {
        MY3jR mY3jR;
        AAnYcst aAnYcst;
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
        Object smartReminderWithCategory = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(smartReminderWithCategory);
            SFUtils sFUtils = SFUtils.INSTANCE;
            mY3jR.L$0 = this;
            mY3jR.label = 1;
            smartReminderWithCategory = sFUtils.getSmartReminderWithCategory(str, mY3jR);
            if (smartReminderWithCategory == coroutine_suspended) {
                return coroutine_suspended;
            }
            aAnYcst = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (AAnYcst) mY3jR.L$0;
            ResultKt.throwOnFailure(smartReminderWithCategory);
        }
        ArrayList arrayList = (ArrayList) smartReminderWithCategory;
        Objects.toString(arrayList);
        if (arrayList.isEmpty()) {
            aAnYcst.zDWsfFRp("Unable to find items with filter", Fi.AAnYcst.NOT_FOUND);
        } else {
            try {
                String json$default = SFGsonUtils.toJson$default(SFGsonUtils.INSTANCE, arrayList, false, 2, null);
                if (json$default != null) {
                    JSONObject jSONObjectPut = new JSONObject().put("data", json$default);
                    PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
                    H5Event h5Event = aAnYcst.eszJ2B0a;
                    Intrinsics.checkNotNull(jSONObjectPut);
                    companion.eTQUrp(h5Event, jSONObjectPut, aAnYcst.aXYSYCVY);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e10) {
                e10.toString();
                aAnYcst.zDWsfFRp("Error in parsing data", Fi.AAnYcst.UNKNOWN_ERROR);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    public final void eLbhX59K() throws JSONException {
        JSONObject params = this.eszJ2B0a.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        if (BridgeHandlerUtils.eszJ2B0a.rjljd6i(jSONObjectOptJSONObject)) {
            zDWsfFRp("data must not be empty", Fi.AAnYcst.INVALID_PARAM);
            return;
        }
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE) : null;
        if (strOptString == null || strOptString.length() == 0) {
            zDWsfFRp("Please pass valid Input param", Fi.AAnYcst.INVALID_PARAM);
        } else {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C1819AAnYcst(strOptString, null), 3, null);
        }
    }

    public final void zDWsfFRp(String str, Fi.AAnYcst aAnYcst) throws JSONException {
        PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(this.eszJ2B0a, aAnYcst, str, this.aXYSYCVY);
    }
}
