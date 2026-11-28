package net.one97.paytm.v2.features.cashbackoffers.repo;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import net.one97.paytm.common.entity.vipcashback.CashbackMergeCardBase;
import net.one97.paytm.referral.model.Gyx10a;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.client.internal.SFFluxManager;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class HicDZW {
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $beforeId;
        final /* synthetic */ String $excludeIds;
        final /* synthetic */ String $pageSize;
        final /* synthetic */ String $rcg;
        final /* synthetic */ String $referralStatus;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HicDZW this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ JmXmcSi njNibPNp;

            public MY3jR(JmXmcSi jmXmcSi) {
                this.njNibPNp = jmXmcSi;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkError) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(networkError, "networkError");
                if (YcaGN.rjljd6i(this.njNibPNp)) {
                    this.njNibPNp.eLbhX59K(p720xm.MY3jR.osx7Pl0E.eszJ2B0a(networkError, i10));
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                if ((model instanceof Gyx10a) && YcaGN.rjljd6i(this.njNibPNp)) {
                    this.njNibPNp.eLbhX59K(p720xm.MY3jR.C2341MY3jR.eLbhX59K(p720xm.MY3jR.osx7Pl0E, model, false, 2, null));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String str2, String str3, String str4, String str5, HicDZW hicDZW, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$pageSize = str;
            this.$rcg = str2;
            this.$referralStatus = str3;
            this.$excludeIds = str4;
            this.$beforeId = str5;
            this.this$0 = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$pageSize, this.$rcg, this.$referralStatus, this.$excludeIds, this.$beforeId, this.this$0, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                String strYRhi0ouT = Tp.N1vNRFSd.eszJ2B0a.yRhi0ouT();
                String str2 = this.$pageSize;
                String str3 = this.$rcg;
                String str4 = this.$referralStatus;
                String str5 = "";
                if (this.$excludeIds.length() == 0) {
                    str = "";
                } else {
                    str = "&excludeIds=" + this.$excludeIds;
                }
                if (this.$beforeId.length() != 0) {
                    str5 = "&beforeId=" + this.$beforeId;
                }
                String str6 = strYRhi0ouT + str2 + "&rcgList=" + str3 + "&referralStatus=" + str4 + str + str5;
                Gyx10a gyx10a = new Gyx10a();
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str6).setRequestHeaders(companion.gOqrBax()).setModel(gyx10a).setScreenName(SFFluxManager.VERTICAL_NAME).setPaytmCommonApiListener(new MY3jR(jmXmcSi)).setRequestBody(null).build();
                if (p497q7.Lx1jI.eGN7m5(this.this$0.eszJ2B0a)) {
                    if (cJRCommonNetworkCallBuild != null) {
                        cJRCommonNetworkCallBuild.performNetworkRequest();
                    }
                } else if (YcaGN.rjljd6i(jmXmcSi)) {
                    jmXmcSi.eLbhX59K(p720xm.MY3jR.osx7Pl0E.eszJ2B0a(new NetworkCustomError(), -1));
                }
                Function0 function0 = new Function0() { // from class: net.one97.paytm.v2.features.cashbackoffers.repo.JQAVH
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $beforeTime;
        final /* synthetic */ String $excludedIds;
        final /* synthetic */ HashMap<String, String> $extraParamsMap;
        final /* synthetic */ String $remainingType;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HicDZW this$0;

        /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbackoffers.repo.HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2081MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ JmXmcSi njNibPNp;

            public C2081MY3jR(JmXmcSi jmXmcSi) {
                this.njNibPNp = jmXmcSi;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkError) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(networkError, "networkError");
                if ((model instanceof CashbackMergeCardBase) && YcaGN.rjljd6i(this.njNibPNp)) {
                    kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new net.one97.paytm.vipcashback.helper.XbU7b.MY3jR(model, networkError, i10)));
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                if ((model instanceof CashbackMergeCardBase) && YcaGN.rjljd6i(this.njNibPNp)) {
                    kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8(model)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, String str3, HashMap<String, String> map, HicDZW hicDZW, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$excludedIds = str;
            this.$beforeTime = str2;
            this.$remainingType = str3;
            this.$extraParamsMap = map;
            this.this$0 = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$excludedIds, this.$beforeTime, this.$remainingType, this.$extraParamsMap, this.this$0, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                String strR5PETn = Tp.N1vNRFSd.eszJ2B0a.r5PETn();
                if (!TextUtils.isEmpty(strR5PETn)) {
                    String str = strR5PETn + "?";
                    String str2 = this.$excludedIds;
                    String str3 = "";
                    String str4 = (str2 == null || str2.length() == 0) ? "" : "excludedIds=" + this.$excludedIds + "&";
                    String str5 = this.$beforeTime;
                    String str6 = (str5 == null || str5.length() == 0) ? "" : "beforeTime=" + this.$beforeTime + "&";
                    String str7 = this.$remainingType;
                    if (str7 != null && str7.length() != 0) {
                        str3 = "remainingTypes=" + this.$remainingType;
                    }
                    String str8 = str + str4 + str6 + str3;
                    HashMap<String, String> map = this.$extraParamsMap;
                    if (map != null && map.size() > 0) {
                        for (Map.Entry<String, String> entry : this.$extraParamsMap.entrySet()) {
                            str8 = str8 + "&" + ((Object) entry.getKey()) + SFMiYa.EQUAL_TO + ((Object) entry.getValue());
                        }
                    }
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str8).setRequestHeaders(companion.gOqrBax()).setModel(new CashbackMergeCardBase()).setScreenName(SFFluxManager.VERTICAL_NAME).setPaytmCommonApiListener(new C2081MY3jR(jmXmcSi)).setRequestBody(null).build();
                    if (p497q7.Lx1jI.eGN7m5(this.this$0.eszJ2B0a)) {
                        if (cJRCommonNetworkCallBuild != null) {
                            cJRCommonNetworkCallBuild.performNetworkRequest();
                        }
                    } else if (YcaGN.rjljd6i(jmXmcSi)) {
                        Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
                        kotlinx.coroutines.channels.Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(new net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd(cJRCommonNetworkCallBuild)));
                    }
                }
                Function0 function0 = new Function0() { // from class: net.one97.paytm.v2.features.cashbackoffers.repo.GU39Hcg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HicDZW(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    public Object aXYSYCVY(String str, String str2, String str3, HashMap map, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(str, str2, str3, map, this, null));
    }

    public Object eLbhX59K(String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new AAnYcst(str5, str, str2, str3, str4, this, null));
    }
}
