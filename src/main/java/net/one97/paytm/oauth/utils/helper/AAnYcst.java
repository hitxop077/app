package net.one97.paytm.oauth.utils.helper;

import com.google.gson.Gson;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.ErrorUtility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.CJRDeviceBindingInfoV2;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.PSPInfo;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.asynctask.SilentDebPollingWorker;
import net.one97.paytm.oauth.utils.Gyx10a;
import net.one97.paytm.oauth.utils.Jg4Z0Io9;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import org.json.JSONObject;
import p475pg.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final QChIE25g aXYSYCVY = new RFQ3AA8(QChIE25g.mK94T);
    public static final int eLbhX59K = 8;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.utils.helper.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1713AAnYcst implements p497q7.XbU7b {
        public final /* synthetic */ Lx1jI aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ Ref.ObjectRef ivfTYNl;
        public final /* synthetic */ Function1 zDWsfFRp;

        /* JADX INFO: renamed from: net.one97.paytm.oauth.utils.helper.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<p475pg.JQAVH, Unit> $callback;
            final /* synthetic */ Lx1jI $errorType;
            final /* synthetic */ String $pspIDs;
            final /* synthetic */ String $verticalId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(String str, Lx1jI lx1jI, String str2, Function1<? super p475pg.JQAVH, Unit> function1, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$verticalId = str;
                this.$errorType = lx1jI;
                this.$pspIDs = str2;
                this.$callback = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(Function1 function1, p475pg.JQAVH jqavh) {
                function1.invoke(jqavh);
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$verticalId, this.$errorType, this.$pspIDs, this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                    String str = this.$verticalId;
                    final Function1<p475pg.JQAVH, Unit> function1 = this.$callback;
                    Function1 function2 = new Function1() { // from class: net.one97.paytm.oauth.utils.helper.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AAnYcst.C1713AAnYcst.MY3jR.invokeSuspend$lambda$0(function1, (p475pg.JQAVH) obj2);
                        }
                    };
                    Lx1jI lx1jI = this.$errorType;
                    String str2 = this.$pspIDs;
                    this.label = 1;
                    if (aAnYcst.eszJ2B0a(str, function2, lx1jI, false, str2, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C1713AAnYcst(String str, Lx1jI lx1jI, String str2, Function1 function1, Ref.ObjectRef objectRef) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = lx1jI;
            this.eLbhX59K = str2;
            this.zDWsfFRp = function1;
            this.ivfTYNl = objectRef;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, pg.JQAVH] */
        @Override // p497q7.XbU7b
        public void onFailure(p497q7.N1vNRFSd data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (data.aXYSYCVY()) {
                this.ivfTYNl.element = new p475pg.JQAVH(false, Lx1jI.NOT_LOGGED_IN, null, null, 12, null);
            }
            this.zDWsfFRp.invoke(this.ivfTYNl.element);
        }

        @Override // p497q7.XbU7b
        public void onSuccess(boolean z10) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY())), null, null, new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Lx1jI fdmP9GD;
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ QLaNltKD vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Ref.ObjectRef zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.oauth.utils.helper.AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1714AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<p475pg.JQAVH, Unit> $callback;
            final /* synthetic */ Lx1jI $errorType;
            final /* synthetic */ String $pspIDs;
            final /* synthetic */ String $verticalId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1714AAnYcst(String str, Lx1jI lx1jI, String str2, Function1<? super p475pg.JQAVH, Unit> function1, Continuation<? super C1714AAnYcst> continuation) {
                super(2, continuation);
                this.$verticalId = str;
                this.$errorType = lx1jI;
                this.$pspIDs = str2;
                this.$callback = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(Function1 function1, p475pg.JQAVH jqavh) {
                function1.invoke(jqavh);
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1714AAnYcst(this.$verticalId, this.$errorType, this.$pspIDs, this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                    String str = this.$verticalId;
                    final Function1<p475pg.JQAVH, Unit> function1 = this.$callback;
                    Function1 function2 = new Function1() { // from class: net.one97.paytm.oauth.utils.helper.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AAnYcst.MY3jR.C1714AAnYcst.invokeSuspend$lambda$0(function1, (p475pg.JQAVH) obj2);
                        }
                    };
                    Lx1jI lx1jI = this.$errorType;
                    String str2 = this.$pspIDs;
                    this.label = 1;
                    if (aAnYcst.eLbhX59K(str, function2, lx1jI, str2, this) == coroutine_suspended) {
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
                return ((C1714AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.utils.helper.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1715MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<p475pg.JQAVH, Unit> $callback;
            final /* synthetic */ Lx1jI $errorType;
            final /* synthetic */ String $pspIDs;
            final /* synthetic */ String $verticalId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1715MY3jR(String str, Lx1jI lx1jI, String str2, Function1<? super p475pg.JQAVH, Unit> function1, Continuation<? super C1715MY3jR> continuation) {
                super(2, continuation);
                this.$verticalId = str;
                this.$errorType = lx1jI;
                this.$pspIDs = str2;
                this.$callback = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(Function1 function1, p475pg.JQAVH jqavh) {
                function1.invoke(jqavh);
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1715MY3jR(this.$verticalId, this.$errorType, this.$pspIDs, this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                    String str = this.$verticalId;
                    final Function1<p475pg.JQAVH, Unit> function1 = this.$callback;
                    Function1 function2 = new Function1() { // from class: net.one97.paytm.oauth.utils.helper.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AAnYcst.MY3jR.C1715MY3jR.invokeSuspend$lambda$0(function1, (p475pg.JQAVH) obj2);
                        }
                    };
                    Lx1jI lx1jI = this.$errorType;
                    String str2 = this.$pspIDs;
                    this.label = 1;
                    if (aAnYcst.eLbhX59K(str, function2, lx1jI, str2, this) == coroutine_suspended) {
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
                return ((C1715MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(boolean z10, QLaNltKD qLaNltKD, Function1 function1, Ref.ObjectRef objectRef, String str, Lx1jI lx1jI, String str2) {
            this.njNibPNp = z10;
            this.vo5p9AUA = qLaNltKD;
            this.gmzPK = function1;
            this.zYD7SXW6 = objectRef;
            this.xINpNt2d = str;
            this.fdmP9GD = lx1jI;
            this.vskcqLTQ = str2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (!Intrinsics.areEqual(networkCustomError != null ? Integer.valueOf(networkCustomError.getStatusCode()) : null, net.one97.paytm.oauth.utils.QChIE25g.oZ7qYn)) {
                this.gmzPK.invoke(this.zYD7SXW6.element);
            } else if (this.njNibPNp) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.vo5p9AUA, null, null, new C1715MY3jR(this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.gmzPK, null), 3, null);
            } else {
                this.gmzPK.invoke(this.zYD7SXW6.element);
            }
        }

        /* JADX WARN: Type inference failed for: r0v8, types: [T, pg.JQAVH] */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJRUserInfoV2)) {
                this.gmzPK.invoke(this.zYD7SXW6.element);
                return;
            }
            CJRUserInfoV2 cJRUserInfoV2 = (CJRUserInfoV2) iJRPaytmDataModel;
            int responseCode = cJRUserInfoV2.getResponseCode();
            Integer num = net.one97.paytm.oauth.utils.QChIE25g.zPJpxWz;
            if (num != null && responseCode == num.intValue()) {
                if (this.njNibPNp) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.vo5p9AUA, null, null, new C1714AAnYcst(this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.gmzPK, null), 3, null);
                    return;
                } else {
                    this.gmzPK.invoke(this.zYD7SXW6.element);
                    return;
                }
            }
            if (cJRUserInfoV2.getDeviceBindingInfo() != null) {
                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                AAnYcst.eszJ2B0a.zDWsfFRp(cJRUserInfoV2.getDeviceBindingInfo());
                this.zYD7SXW6.element = Gyx10a.oyaOvpOs(Gyx10a.eszJ2B0a, this.xINpNt2d, this.vskcqLTQ, null, false, 12, null);
                this.gmzPK.invoke(this.zYD7SXW6.element);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements QChIE25g {
        public RFQ3AA8(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getLocalizedMessage();
        }
    }

    public static /* synthetic */ Object aXYSYCVY(AAnYcst aAnYcst, String str, Function1 function1, Lx1jI lx1jI, boolean z10, String str2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return aAnYcst.eszJ2B0a(str, function1, lx1jI, z10, str2, continuation);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, pg.JQAVH] */
    public final Object eLbhX59K(String str, Function1 function1, Lx1jI lx1jI, String str2, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new p475pg.JQAVH(false, lx1jI, null, null, 12, null);
        OauthModule.rJCQt16(new C1713AAnYcst(str, lx1jI, str2, function1, objectRef), ErrorUtility.AUTH);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [T, pg.JQAVH] */
    public final Object eszJ2B0a(String str, Function1 function1, Lx1jI lx1jI, boolean z10, String str2, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new p475pg.JQAVH(false, lx1jI, null, null, 12, null);
        p323kg.RFQ3AA8.uTIfLNK0(new MY3jR(z10, YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY())), function1, objectRef, str, lx1jI, str2), "psp_deb_info", p261ig.LNd998w.bsO5Vo().cNOKsX());
        return Unit.INSTANCE;
    }

    public final void ivfTYNl(ArrayList arrayList) {
        String pspId;
        JSONObject jSONObject = new JSONObject();
        Gson gson = new Gson();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                PSPInfo pSPInfo = (PSPInfo) next;
                try {
                    String json = gson.toJson(pSPInfo);
                    if (StringsKt.equals(pSPInfo.getPspId(), Ac.RFQ3AA8.GTM_POSTPAID_OCL, true)) {
                        pspId = pSPInfo.getPspId().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(pspId, "toLowerCase(...)");
                    } else {
                        pspId = pSPInfo.getPspId();
                    }
                    jSONObject.put(pspId, new JSONObject(json));
                } catch (Exception unused) {
                }
            }
        }
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        oAuthPreferenceHelper.supclA(string);
    }

    public final void zDWsfFRp(CJRDeviceBindingInfoV2 cJRDeviceBindingInfoV2) {
        if (cJRDeviceBindingInfoV2 != null) {
            OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
            String deviceId = cJRDeviceBindingInfoV2.getDeviceId();
            if (deviceId == null) {
                deviceId = "";
            }
            oAuthPreferenceHelper.wZvYQ(deviceId);
            eszJ2B0a.ivfTYNl(cJRDeviceBindingInfoV2.getPspInfoList());
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("device_binding_service", "", jg4Z0Io9.uTIfLNK0("Updated") + " ,pspInfoList:" + oAuthPreferenceHelper.rJCQt16(), jg4Z0Io9.uYRSwDm("Input"), "v2_user_refreshed", 0, (String) null, 96, (DefaultConstructorMarker) null));
        }
    }
}
