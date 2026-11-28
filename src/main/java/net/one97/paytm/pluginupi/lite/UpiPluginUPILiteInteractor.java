package net.one97.paytm.pluginupi.lite;

import Jj.UpiPluginLiteSyncApiResponse;
import Mj.UpiCredsAllowed;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class UpiPluginUPILiteInteractor {
    public static final String aXYSYCVY;
    public static boolean bsO5Vo;
    public static final Lazy c1pvtY;
    public static final String dUI84;
    public static final Lazy eImdmIyv;
    public static final kotlinx.coroutines.QChIE25g eLbhX59K;
    public static final Lazy eTQUrp;
    public static final UpiPluginUPILiteInteractor eszJ2B0a;
    public static final String ivfTYNl;
    public static kotlinx.coroutines.UjGBKKw jAM6dcNA;
    public static final Lazy mK94T;
    public static Pair mTWLV;
    public static String n84TFkA9;
    public static final int nyeBEo;
    public static boolean oZ7qYn;
    public static final String osx7Pl0E;
    public static String oyaOvpOs;
    public static final Map q1ORKN;
    public static final Map qLLw0g;
    public static final Lazy rJCQt16;
    public static boolean rjljd6i;
    public static final kotlinx.coroutines.QLaNltKD rtsRj;
    public static long sMxPLer;
    public static final CopyOnWriteArrayList uTIfLNK0;
    public static Double uYRSwDm;
    public static Map yxejkub;
    public static final String zDWsfFRp;
    public static boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function2 eszJ2B0a;

        public AAnYcst(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                this.eszJ2B0a.invoke(null, UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "List keys not found", XVd5q.eszJ2B0a.pv6OM(), null, null, 12, null));
                return;
            }
            String strWzitIAJ8 = UpiPluginUPILiteInteractor.eszJ2B0a.wzitIAJ8();
            UpiPluginListKeysResponse upiPluginListKeysResponse = (UpiPluginListKeysResponse) sFMiYa;
            ListKeyServiceData respDetails = upiPluginListKeysResponse.getRespDetails();
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(strWzitIAJ8, "ListKeys found -> " + (respDetails != null ? respDetails.getServiceResponse() : null));
            Function2 function2 = this.eszJ2B0a;
            ListKeyServiceData respDetails2 = upiPluginListKeysResponse.getRespDetails();
            function2.invoke(respDetails2 != null ? respDetails2.getServiceResponse() : null, null);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(UpiPluginUPILiteInteractor.eszJ2B0a.wzitIAJ8(), "ListKeys onError");
            this.eszJ2B0a.invoke(null, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $activity;
        final /* synthetic */ Boolean $isAutoPayRequested;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(Context context, Boolean bool, Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
            this.$activity = context;
            this.$isAutoPayRequested = bool;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5(final Context context, final Boolean bool, net.one97.paytm.pluginupi.common.utils.GMtmhHQ gMtmhHQ) {
            if (gMtmhHQ instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
                UpiPluginUPILiteInteractor.nTsRtF9(" failed to getLrnDetails - error -> " + ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) gMtmhHQ).eLbhX59K()).getAlertMessage());
                UpiPluginUPILiteInteractor.lJEvO(bool, context, false, "LRN_Fetch_Failed");
                return Unit.INSTANCE;
            }
            if (gMtmhHQ instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
                UpiPluginUPILiteInteractor.nTsRtF9("lrn details fetched successfully");
                UpiPluginUPILiteInteractor.m8rcW6(bool, context, "LRN_Fetched");
                final UpiLrnDetails upiLrnDetails = (UpiLrnDetails) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K();
                Pair pairAJzbOa5L = UpiPluginUPILiteInteractor.aJzbOa5L(UpiPluginUPILiteInteractor.eszJ2B0a, upiLrnDetails, false, false, false, false, 14, null);
                boolean zBooleanValue = ((Boolean) pairAJzbOa5L.component1()).booleanValue();
                String str = (String) pairAJzbOa5L.component2();
                if (!zBooleanValue) {
                    UpiPluginUPILiteInteractor.nTsRtF9("lite sync failed as validation issue in field " + str);
                    UpiPluginUPILiteInteractor.lJEvO(bool, context, false, "LRN_Validation_Failed");
                    return Unit.INSTANCE;
                }
                if (!net.one97.paytm.pluginupi.common.utils.VVpVRy.jdF33N(context).booleanValue()) {
                    String status = upiLrnDetails.getStatus();
                    XVd5q.MY3jR mY3jR = XVd5q.MY3jR.eszJ2B0a;
                    if (!Intrinsics.areEqual(status, mY3jR.zPJpxWz()) && !Intrinsics.areEqual(upiLrnDetails.getStatus(), mY3jR.rjljd6i())) {
                        UpiPluginUPILiteInteractor.nTsRtF9("incorrect LRN status - " + upiLrnDetails.getStatus() + " - exiting sync");
                        UpiPluginUPILiteInteractor.lJEvO(bool, context, false, "LRN_Status_Invalid");
                        return Unit.INSTANCE;
                    }
                }
                UpiPluginAuthHelper upiPluginAuthHelper = UpiPluginAuthHelper.eszJ2B0a;
                String accRefId = upiLrnDetails.getAccRefId();
                Intrinsics.checkNotNull(accRefId);
                upiPluginAuthHelper.oyaOvpOs(accRefId, new Function2() { // from class: net.one97.paytm.pluginupi.lite.HTDmd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiPluginUPILiteInteractor.AXWzg4r.invokeSuspend$lambda$5$lambda$4(upiLrnDetails, bool, context, ((Boolean) obj).booleanValue(), (String) obj2);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5$lambda$4(final UpiLrnDetails upiLrnDetails, final Boolean bool, final Context context, boolean z10, String str) {
            if (z10) {
                UpiPluginUPILiteInteractor.nTsRtF9("device binding found, continue..");
                UpiPluginUPILiteInteractor.m8rcW6(bool, context, "Device_Binding_Ok");
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                String accRefId = upiLrnDetails.getAccRefId();
                Intrinsics.checkNotNull(accRefId);
                upiPluginUPILiteInteractor.hdY4U1I(accRefId, new Function1() { // from class: net.one97.paytm.pluginupi.lite.HUx1xD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiPluginUPILiteInteractor.AXWzg4r.invokeSuspend$lambda$5$lambda$4$lambda$3(upiLrnDetails, context, bool, ((Boolean) obj).booleanValue());
                    }
                });
            } else {
                UpiPluginUPILiteInteractor.nTsRtF9("device binding not found, hence exiting sync");
                UpiPluginUPILiteInteractor.lJEvO(bool, context, false, "Device_Binding_Not_Found");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5$lambda$4$lambda$3(final UpiLrnDetails upiLrnDetails, final Context context, final Boolean bool, boolean z10) {
            if (z10) {
                UpiPluginUPILiteInteractor.nTsRtF9("liteBinded status is true - checking  if sync required");
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                String accRefId = upiLrnDetails.getAccRefId();
                Intrinsics.checkNotNull(accRefId);
                upiPluginUPILiteInteractor.jAMNa31d(accRefId, new Function1() { // from class: net.one97.paytm.pluginupi.lite.EfnyevO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiPluginUPILiteInteractor.AXWzg4r.invokeSuspend$lambda$5$lambda$4$lambda$3$lambda$1(context, upiLrnDetails, bool, ((Boolean) obj).booleanValue());
                    }
                });
            } else {
                UpiPluginUPILiteInteractor.nTsRtF9("lite is not binded performing create lrn");
                UpiPluginUPILiteInteractor.lJEvO(bool, context, false, "Lite_Not_Binded");
                if (context instanceof Activity) {
                    UpiPluginUPILiteInteractor.eszJ2B0a.pe41HzYS((Activity) context, new Function2() { // from class: net.one97.paytm.pluginupi.lite.FOuNY
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UpiPluginUPILiteInteractor.AXWzg4r.invokeSuspend$lambda$5$lambda$4$lambda$3$lambda$2(((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5$lambda$4$lambda$3$lambda$1(Context context, UpiLrnDetails upiLrnDetails, Boolean bool, boolean z10) {
            if (z10) {
                UpiPluginUPILiteInteractor.nTsRtF9("Sync is required as per CL, - starting syncLiteRemotely()");
                UpiPluginUPILiteInteractor.m8rcW6(bool, context, "Calling_Sync_Remotely");
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                String accRefId = upiLrnDetails.getAccRefId();
                Intrinsics.checkNotNull(accRefId);
                String lrn = upiLrnDetails.getLrn();
                Intrinsics.checkNotNull(lrn);
                upiPluginUPILiteInteractor.xaBTL6e(context, accRefId, lrn, upiLrnDetails.getVpa(), new Function2() { // from class: net.one97.paytm.pluginupi.lite.C7hy1o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiPluginUPILiteInteractor.AXWzg4r.invokeSuspend$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0(((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                    }
                });
            } else {
                UpiPluginUPILiteInteractor.nTsRtF9("lite sync not required as per CL. - exit sync");
                UpiPluginUPILiteInteractor.lJEvO(bool, context, false, "Sync_Not_Required");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0(boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String message;
            String string;
            String str;
            if (z10) {
                UpiPluginUPILiteInteractor.nTsRtF9("syncLiteRemotely completed successfully");
            } else {
                if (n1vNRFSd == null || (message = n1vNRFSd.getAlertMessage()) == null) {
                    message = n1vNRFSd != null ? n1vNRFSd.getMessage() : null;
                    if (message == null) {
                        message = "unknown error";
                    }
                }
                if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null || (string = str.toString()) == null) {
                    string = SDKConstants.UNKNOWN;
                }
                UpiPluginUPILiteInteractor.nTsRtF9("syncLiteRemotely failed - errorMsg: " + message + ", errorCode: " + string);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5$lambda$4$lambda$3$lambda$2(boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AXWzg4r(this.$activity, this.$isAutoPayRequested, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpiPluginUPILiteInteractor.eszJ2B0a.n40GqHTQ("started silent lite sync");
            net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst(UpiPluginUPILiteInteractor.zDWsfFRp, UpiPluginUPILiteInteractor.ivfTYNl, null, null, null, null, 60, null);
            net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
            final Context context = this.$activity;
            final Boolean bool = this.$isAutoPayRequested;
            gU39Hcg.oyaOvpOs(context, aAnYcst, new Function1() { // from class: net.one97.paytm.pluginupi.lite.GJpNs6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return UpiPluginUPILiteInteractor.AXWzg4r.invokeSuspend$lambda$5(context, bool, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRef;
        final /* synthetic */ Function1<String, Unit> $callback;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $balance;
            final /* synthetic */ Function1<String, Unit> $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Function1<? super String, Unit> function1, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$balance = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$callback, this.$balance, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.invoke(this.$balance);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Bv3FS(String str, Function1<? super String, Unit> function1, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$accRef = str;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Bv3FS bv3FS = new Bv3FS(this.$accRef, this.$callback, continuation);
            bv3FS.L$0 = obj;
            return bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Continuation continuation;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            String str2 = this.$accRef;
            if (str2 == null || str2.length() == 0) {
                str = null;
                continuation = null;
            } else {
                str = (String) UpiPluginUPILiteInteractor.eszJ2B0a.yeAakhkZ().n84TFkA9(this.$accRef).first;
                continuation = null;
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new MY3jR(this.$callback, str, continuation), 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class GU39Hcg implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function1 eszJ2B0a;

        public GU39Hcg(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            UpiProfileDetail upiProfileDetail;
            UpiLrnDetails upiLrnDetails;
            if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                this.eszJ2B0a.invoke(null);
                return;
            }
            UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
            String accRefId = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (upiLrnDetails = upiProfileDetail.getUpiLrnDetails()) == null) ? null : upiLrnDetails.getAccRefId();
            if (accRefId == null || accRefId.length() == 0) {
                this.eszJ2B0a.invoke(null);
            } else {
                this.eszJ2B0a.invoke(accRefId);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.invoke(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $activity;
        final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $activity;
            final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
                final /* synthetic */ boolean $status;
                final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd $syncError;
                int label;

                /* JADX INFO: renamed from: net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor$Gyx10a$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1881MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
                    final /* synthetic */ boolean $status;
                    final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd $syncError;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C1881MY3jR(Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, Continuation<? super C1881MY3jR> continuation) {
                        super(2, continuation);
                        this.$callback = function2;
                        this.$status = z10;
                        this.$syncError = n1vNRFSd;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1881MY3jR(this.$callback, this.$status, this.$syncError, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.$callback.invoke(Boxing.boxBoolean(this.$status), this.$syncError);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C1881MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AAnYcst(Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.$callback = function2;
                    this.$status = z10;
                    this.$syncError = n1vNRFSd;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.$callback, this.$status, this.$syncError, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.MNBnd mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                        C1881MY3jR c1881MY3jR = new C1881MY3jR(this.$callback, this.$status, this.$syncError, null);
                        this.label = 1;
                        if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, c1881MY3jR, this) == coroutine_suspended) {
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
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor$Gyx10a$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1882MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
                final /* synthetic */ String $error;
                int label;

                /* JADX INFO: renamed from: net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor$Gyx10a$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1883MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
                    final /* synthetic */ String $error;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C1883MY3jR(Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, String str, Continuation<? super C1883MY3jR> continuation) {
                        super(2, continuation);
                        this.$callback = function2;
                        this.$error = str;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1883MY3jR(this.$callback, this.$error, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.$callback.invoke(Boxing.boxBoolean(false), UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "lite sync failed as validation issue in field " + this.$error, XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C1883MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C1882MY3jR(Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, String str, Continuation<? super C1882MY3jR> continuation) {
                    super(2, continuation);
                    this.$callback = function2;
                    this.$error = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1882MY3jR(this.$callback, this.$error, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.MNBnd mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                        C1883MY3jR c1883MY3jR = new C1883MY3jR(this.$callback, this.$error, null);
                        this.label = 1;
                        if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, c1883MY3jR, this) == coroutine_suspended) {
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
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1882MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Context context, Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$activity = context;
                this.$callback = function2;
                this.$coroutineScope = qLaNltKD;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1(final Function2 function2, final kotlinx.coroutines.QLaNltKD qLaNltKD, Context context, net.one97.paytm.pluginupi.common.utils.GMtmhHQ gMtmhHQ) {
                if (gMtmhHQ instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
                    function2.invoke(Boolean.FALSE, ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) gMtmhHQ).eLbhX59K());
                    return Unit.INSTANCE;
                }
                if (gMtmhHQ instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                    upiPluginUPILiteInteractor.n40GqHTQ("lrn details fetched successfully");
                    UpiLrnDetails upiLrnDetails = (UpiLrnDetails) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K();
                    Pair pairAJzbOa5L = UpiPluginUPILiteInteractor.aJzbOa5L(upiPluginUPILiteInteractor, upiLrnDetails, false, false, false, false, 14, null);
                    boolean zBooleanValue = ((Boolean) pairAJzbOa5L.component1()).booleanValue();
                    String str = (String) pairAJzbOa5L.component2();
                    if (!zBooleanValue) {
                        upiPluginUPILiteInteractor.n40GqHTQ("lite sync failed as validation issue in field " + str);
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C1882MY3jR(function2, str, null), 3, null);
                        return Unit.INSTANCE;
                    }
                    String accRefId = upiLrnDetails.getAccRefId();
                    Intrinsics.checkNotNull(accRefId);
                    String lrn = upiLrnDetails.getLrn();
                    Intrinsics.checkNotNull(lrn);
                    String vpa = upiLrnDetails.getVpa();
                    Intrinsics.checkNotNull(vpa);
                    upiPluginUPILiteInteractor.xaBTL6e(context, accRefId, lrn, vpa, new Function2() { // from class: net.one97.paytm.pluginupi.lite.IDClkQ0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UpiPluginUPILiteInteractor.Gyx10a.MY3jR.invokeSuspend$lambda$1$lambda$0(qLaNltKD, function2, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                        }
                    });
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1$lambda$0(kotlinx.coroutines.QLaNltKD qLaNltKD, Function2 function2, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                UpiPluginUPILiteInteractor.eszJ2B0a.n40GqHTQ("sending success callback to caller - syncLiteRemotely");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AAnYcst(function2, z10, n1vNRFSd, null), 3, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$activity, this.$callback, this.$coroutineScope, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst(UpiPluginUPILiteInteractor.zDWsfFRp, UpiPluginUPILiteInteractor.ivfTYNl, null, null, null, null, 60, null);
                net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
                final Context context = this.$activity;
                final Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2 = this.$callback;
                final kotlinx.coroutines.QLaNltKD qLaNltKD = this.$coroutineScope;
                gU39Hcg.oyaOvpOs(context, aAnYcst, new Function1() { // from class: net.one97.paytm.pluginupi.lite.PI2oT3rO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UpiPluginUPILiteInteractor.Gyx10a.MY3jR.invokeSuspend$lambda$1(function2, qLaNltKD, context, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj2);
                    }
                });
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Gyx10a(Context context, Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$activity = context;
            this.$callback = function2;
            this.$coroutineScope = qLaNltKD;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Gyx10a(this.$activity, this.$callback, this.$coroutineScope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                MY3jR mY3jR = new MY3jR(this.$activity, this.$callback, this.$coroutineScope, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class H8UuVVi implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ Function2 aXYSYCVY;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId dUI84;
        public final /* synthetic */ UpiLrnDetails eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String q1ORKN;
        public final /* synthetic */ boolean qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ String uTIfLNK0;
        public final /* synthetic */ PaytmActivity zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public H8UuVVi(String str, Function2 function2, UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, String str6, boolean z10, String str7, String str8) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = function2;
            this.eLbhX59K = upiLrnDetails;
            this.zDWsfFRp = paytmActivity;
            this.ivfTYNl = str2;
            this.osx7Pl0E = str3;
            this.dUI84 = verticalId;
            this.oZ7qYn = str4;
            this.rjljd6i = str5;
            this.zPJpxWz = str6;
            this.qLLw0g = z10;
            this.q1ORKN = str7;
            this.uTIfLNK0 = str8;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            UpiPluginUPILiteInteractor.zqwV0(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, 0, 8192, null);
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            Function2 function2 = this.aXYSYCVY;
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            if (str == null) {
                str = XVd5q.eszJ2B0a.iQPti();
            }
            function2.invoke(null, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, str, "1006", null, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class HicDZW implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ PaytmActivity aXYSYCVY;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ Function2 ivfTYNl;
        public final /* synthetic */ kotlinx.coroutines.QLaNltKD zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2<String, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
            final /* synthetic */ String $error;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Function2<? super String, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$callback = function2;
                this.$error = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$callback, this.$error, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                upiPluginUPILiteInteractor.n40GqHTQ("getLiteBalanceWithOB() -> device binding failed");
                Function2<String, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2 = this.$callback;
                String strIQPti = this.$error;
                if (strIQPti == null) {
                    strIQPti = XVd5q.eszJ2B0a.iQPti();
                }
                function2.invoke(null, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, strIQPti, "1006", null, null, 12, null));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public HicDZW(String str, PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, kotlinx.coroutines.QLaNltKD qLaNltKD, Function2 function2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = paytmActivity;
            this.eLbhX59K = verticalId;
            this.zDWsfFRp = qLaNltKD;
            this.ivfTYNl = function2;
        }

        public static final Unit ivfTYNl(Function2 function2, String str, CJRCommonNetworkCall.VerticalId verticalId, kotlinx.coroutines.QLaNltKD qLaNltKD, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (z10) {
                UpiPluginUPILiteInteractor.rxiMtKDl(str, verticalId, qLaNltKD, function2);
            } else {
                UpiPluginUPILiteInteractor.eszJ2B0a.n40GqHTQ("getLiteBalanceWithOB() -> failed to create lrn");
                function2.invoke(null, n1vNRFSd);
            }
            return Unit.INSTANCE;
        }

        public static final Unit zDWsfFRp(PaytmActivity paytmActivity, final String str, final CJRCommonNetworkCall.VerticalId verticalId, final kotlinx.coroutines.QLaNltKD qLaNltKD, final Function2 function2, boolean z10) {
            if (z10) {
                UpiPluginUPILiteInteractor.rxiMtKDl(str, verticalId, qLaNltKD, function2);
            } else {
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                upiPluginUPILiteInteractor.n40GqHTQ("getLiteBalanceWithOB() -> lite not binded , starting create lrn");
                upiPluginUPILiteInteractor.pe41HzYS(paytmActivity, new Function2() { // from class: net.one97.paytm.pluginupi.lite.IvVqPzQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiPluginUPILiteInteractor.HicDZW.ivfTYNl(function2, str, verticalId, qLaNltKD, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            final String str = this.eszJ2B0a;
            final PaytmActivity paytmActivity = this.aXYSYCVY;
            final CJRCommonNetworkCall.VerticalId verticalId = this.eLbhX59K;
            final kotlinx.coroutines.QLaNltKD qLaNltKD = this.zDWsfFRp;
            final Function2 function2 = this.ivfTYNl;
            upiPluginUPILiteInteractor.hykDcAq(str, new Function1() { // from class: net.one97.paytm.pluginupi.lite.CpUzy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPluginUPILiteInteractor.HicDZW.zDWsfFRp(paytmActivity, str, verticalId, qLaNltKD, function2, ((Boolean) obj).booleanValue());
                }
            });
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zDWsfFRp, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new MY3jR(this.ivfTYNl, str, null), 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd $balanceError;
        final /* synthetic */ Function2<String, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(Function2<? super String, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$callback = function2;
            this.$balanceError = n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$callback, this.$balanceError, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$callback.invoke(null, this.$balanceError);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRef;
        final /* synthetic */ Context $appContext;
        final /* synthetic */ String $arpc;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Jg4Z0Io9(Context context, String str, String str2, Continuation<? super Jg4Z0Io9> continuation) {
            super(2, continuation);
            this.$appContext = context;
            this.$accRef = str;
            this.$arpc = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Jg4Z0Io9(this.$appContext, this.$accRef, this.$arpc, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                Context context = this.$appContext;
                String str = this.$accRef;
                String str2 = this.$arpc;
                this.label = 1;
                if (upiPluginUPILiteInteractor.kYt7w(context, str, str2, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Jg4Z0Io9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRef;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(String str, Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
            this.$accRef = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JmXmcSi(this.$accRef, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                String str = this.$accRef;
                this.label = 1;
                obj = upiPluginUPILiteInteractor.e0iijGfH(str, "TPAP_MONEYTRANSFER", this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pairSVizei = UpiUtilsKT.eszJ2B0a.sVizei((String) obj);
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            if (rfq3aa8Osx7Pl0E != null) {
                rfq3aa8Osx7Pl0E.z3luKc("Lite Balance Updated", "upi_lite", "Lite_balance_fetched_success", pairSVizei != null ? (String) pairSVizei.getFirst() : null, pairSVizei != null ? (String) pairSVizei.getSecond() : null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LNd998w implements p083ck.MY3jR {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId eLbhX59K;
        public final /* synthetic */ PaytmActivity eszJ2B0a;
        public final /* synthetic */ Function4 ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ UpiLrnDetails osx7Pl0E;
        public final /* synthetic */ String q1ORKN;
        public final /* synthetic */ String qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ String uTIfLNK0;
        public final /* synthetic */ String uYRSwDm;
        public final /* synthetic */ DeviceIntegrityObserver yxejkub;
        public final /* synthetic */ Boolean zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public LNd998w(PaytmActivity paytmActivity, String str, CJRCommonNetworkCall.VerticalId verticalId, Boolean bool, Function4 function4, UpiLrnDetails upiLrnDetails, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, DeviceIntegrityObserver deviceIntegrityObserver) {
            this.eszJ2B0a = paytmActivity;
            this.aXYSYCVY = str;
            this.eLbhX59K = verticalId;
            this.zDWsfFRp = bool;
            this.ivfTYNl = function4;
            this.osx7Pl0E = upiLrnDetails;
            this.dUI84 = str2;
            this.oZ7qYn = str3;
            this.rjljd6i = str4;
            this.zPJpxWz = str5;
            this.qLLw0g = str6;
            this.q1ORKN = str7;
            this.uTIfLNK0 = str8;
            this.uYRSwDm = str9;
            this.yxejkub = deviceIntegrityObserver;
        }

        public static final Unit zDWsfFRp(PaytmActivity paytmActivity, String str, String str2, UpiLrnDetails upiLrnDetails, String str3, String str4, String str5, String str6, String str7, CJRCommonNetworkCall.VerticalId verticalId, String str8, String str9, DeviceIntegrityObserver deviceIntegrityObserver, Function4 function4, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2) {
            if (z11) {
                UpiPluginUPILiteInteractor.eszJ2B0a.asrpyB(paytmActivity, str, str2, upiLrnDetails, str3, str4, str5, str6, str7, verticalId, str8, str9, deviceIntegrityObserver, function4);
            } else {
                UpiPluginUPILiteInteractor.r1Qlf(UpiPluginUPILiteInteractor.eszJ2B0a, null, n1vNRFSd, z10, function4, 1, null);
            }
            return Unit.INSTANCE;
        }

        @Override // p083ck.MY3jR
        public void eszJ2B0a(final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, final boolean z10) {
            UpiPluginUPILiteInteractor.bsO5Vo = false;
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            UpiPluginUPILiteInteractor.i8UtiT(upiPluginUPILiteInteractor, this.eszJ2B0a, "ARQC Failed error message -> " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null), "error_lite_txn", this.aXYSYCVY, this.eLbhX59K, null, 32, null);
            if (!Intrinsics.areEqual(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, XVd5q.AAnYcst.eszJ2B0a.uYRSwDm()) || !UpiGTMLoader.pv6OM().c7YX1WU9()) {
                UpiPluginUPILiteInteractor.r1Qlf(upiPluginUPILiteInteractor, null, n1vNRFSd, z10, this.ivfTYNl, 1, null);
                return;
            }
            if (this.zDWsfFRp.booleanValue()) {
                net.one97.paytm.pluginupi.common.utils.VVpVRy.ivfTYNl(this.eszJ2B0a, "out of sync");
            }
            PaytmActivity paytmActivity = this.eszJ2B0a;
            UpiLrnDetails upiLrnDetails = this.osx7Pl0E;
            String accRefId = upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null;
            Intrinsics.checkNotNull(accRefId);
            String lrn = this.osx7Pl0E.getLrn();
            Intrinsics.checkNotNull(lrn);
            final String str = this.dUI84;
            final PaytmActivity paytmActivity2 = this.eszJ2B0a;
            final String str2 = this.oZ7qYn;
            final String str3 = this.rjljd6i;
            final UpiLrnDetails upiLrnDetails2 = this.osx7Pl0E;
            final String str4 = this.zPJpxWz;
            final String str5 = this.qLLw0g;
            final String str6 = this.q1ORKN;
            final String str7 = this.uTIfLNK0;
            final CJRCommonNetworkCall.VerticalId verticalId = this.eLbhX59K;
            final String str8 = this.uYRSwDm;
            final String str9 = this.aXYSYCVY;
            final DeviceIntegrityObserver deviceIntegrityObserver = this.yxejkub;
            final Function4 function4 = this.ivfTYNl;
            upiPluginUPILiteInteractor.lLajV96G(0, paytmActivity, accRefId, lrn, str, new Function2() { // from class: net.one97.paytm.pluginupi.lite.HUwff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiPluginUPILiteInteractor.LNd998w.zDWsfFRp(paytmActivity2, str2, str3, upiLrnDetails2, str4, str5, str, str6, str7, verticalId, str8, str9, deviceIntegrityObserver, function4, n1vNRFSd, z10, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        }

        @Override // p083ck.MY3jR
        public void onSuccess(String str) {
            List listSplit$default;
            UpiPluginUPILiteInteractor.bsO5Vo = false;
            if (str != null) {
                try {
                    listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
                } catch (Exception unused) {
                    UpiPluginUPILiteInteractor.i8UtiT(UpiPluginUPILiteInteractor.eszJ2B0a, this.eszJ2B0a, "ARQC logging - exception in getting timestamp from ARQC success block", "error_lite_txn", this.aXYSYCVY, this.eLbhX59K, null, 32, null);
                }
            } else {
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                PaytmActivity paytmActivity = this.eszJ2B0a;
                String str2 = this.aXYSYCVY;
                CJRCommonNetworkCall.VerticalId verticalId = this.eLbhX59K;
                String str3 = listSplit$default.size() > 1 ? (String) listSplit$default.get(listSplit$default.size() - 1) : null;
                if (str3 != null) {
                    UpiPluginUPILiteInteractor.i8UtiT(UpiPluginUPILiteInteractor.eszJ2B0a, paytmActivity, "ARQC generated with timestamp -> " + str3, "error_lite_txn", str2, verticalId, null, 32, null);
                } else {
                    UpiPluginUPILiteInteractor.i8UtiT(UpiPluginUPILiteInteractor.eszJ2B0a, paytmActivity, "ARQC logging - timestamp is null in ARQC success block", "error_lite_txn", str2, verticalId, null, 32, null);
                }
            }
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            upiPluginUPILiteInteractor.e13FQ6();
            if (this.zDWsfFRp.booleanValue()) {
                net.one97.paytm.pluginupi.common.utils.VVpVRy.ivfTYNl(this.eszJ2B0a, "arqc success");
            }
            UpiPluginUPILiteInteractor.r1Qlf(upiPluginUPILiteInteractor, str, null, false, this.ivfTYNl, 6, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LksRT6 implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ Function2 eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ PaytmActivity ivfTYNl;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ boolean q1ORKN;
        public final /* synthetic */ String qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ String uTIfLNK0;
        public final /* synthetic */ String uYRSwDm;
        public final /* synthetic */ UpiLrnDetails zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public LksRT6(int i10, String str, Function2 function2, UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, String str6, boolean z10, String str7, String str8) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = function2;
            this.zDWsfFRp = upiLrnDetails;
            this.ivfTYNl = paytmActivity;
            this.osx7Pl0E = str2;
            this.dUI84 = str3;
            this.oZ7qYn = verticalId;
            this.rjljd6i = str4;
            this.zPJpxWz = str5;
            this.qLLw0g = str6;
            this.q1ORKN = z10;
            this.uTIfLNK0 = str7;
            this.uYRSwDm = str8;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            UpiPluginUPILiteInteractor.o8XBpFs(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.eszJ2B0a - 1);
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            Function2 function2 = this.eLbhX59K;
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            if (str == null) {
                str = XVd5q.eszJ2B0a.iQPti();
            }
            function2.invoke(null, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, str, "1006", null, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $balance;
        final /* synthetic */ Function2<String, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Lx1jI(String str, Function2<? super String, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$balance = str;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$balance, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpiPluginUPILiteInteractor.eszJ2B0a.n40GqHTQ("getLiteBalanceWithOB() -> balance is fetched successfully -> " + this.$balance);
            this.$callback.invoke(this.$balance, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRefParam;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$accRefParam = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$accRefParam, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                    String str = this.$accRefParam;
                    this.label = 1;
                    obj = upiPluginUPILiteInteractor.e0iijGfH(str, "", this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                String str2 = (String) obj;
                if (str2 == null || StringsKt.isBlank(str2)) {
                    UpiPluginUPILiteInteractor.eszJ2B0a.p5ixf7A(null);
                } else {
                    UpiPluginUPILiteInteractor.eszJ2B0a.p5ixf7A(str2);
                }
                if (!UpiPluginUPILiteInteractor.rjljd6i) {
                    Pair pairSVizei = UpiUtilsKT.eszJ2B0a.sVizei(str2);
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E != null) {
                        rfq3aa8Osx7Pl0E.z3luKc("Lite Balance Updated", "upi_lite", "Lite_balance_fetched_success", pairSVizei != null ? (String) pairSVizei.getFirst() : null, pairSVizei != null ? (String) pairSVizei.getSecond() : null);
                    }
                    UpiPluginUPILiteInteractor.rjljd6i = true;
                }
            } catch (Exception e10) {
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor2 = UpiPluginUPILiteInteractor.eszJ2B0a;
                upiPluginUPILiteInteractor2.p5ixf7A(null);
                upiPluginUPILiteInteractor2.n40GqHTQ("asyncLiteBalance -> fetchAndNotifyBalance -> Exception is ::  " + e10.getMessage());
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class N1vNRFSd implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ PaytmActivity aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ UpiLrnDetails eszJ2B0a;
        public final /* synthetic */ LNd998w ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String q1ORKN;
        public final /* synthetic */ String qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ String uTIfLNK0;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public N1vNRFSd(UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str, CJRCommonNetworkCall.VerticalId verticalId, LNd998w lNd998w, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.eszJ2B0a = upiLrnDetails;
            this.aXYSYCVY = paytmActivity;
            this.eLbhX59K = str;
            this.zDWsfFRp = verticalId;
            this.ivfTYNl = lNd998w;
            this.osx7Pl0E = str2;
            this.dUI84 = str3;
            this.oZ7qYn = str4;
            this.rjljd6i = str5;
            this.zPJpxWz = str6;
            this.qLLw0g = str7;
            this.q1ORKN = str8;
            this.uTIfLNK0 = str9;
        }

        public static final Unit ivfTYNl(PaytmActivity paytmActivity, String str, CJRCommonNetworkCall.VerticalId verticalId, LNd998w lNd998w, UpiLrnDetails upiLrnDetails, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String alertMessage;
            String str10;
            UpiPluginUPILiteInteractor.bsO5Vo = true;
            if (z10) {
                UpiPluginUPILiteInteractor.eszJ2B0a.n40GqHTQ("lite binding successful - start token flow now");
                UpiPluginUPILiteInteractor.oG3PNj(str, lNd998w, paytmActivity, upiLrnDetails, str2, str3, verticalId, str4, str5, str6, str7, str8, str9, 1);
            } else {
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                UpiPluginUPILiteInteractor.i8UtiT(upiPluginUPILiteInteractor, paytmActivity, "ARQC - Failed to bind lite", "error_lite_txn", str, verticalId, null, 32, null);
                String str11 = "";
                if (n1vNRFSd == null || (alertMessage = n1vNRFSd.getAlertMessage()) == null) {
                    alertMessage = "";
                }
                if (n1vNRFSd != null && (str10 = n1vNRFSd.getmErrorCode()) != null) {
                    str11 = str10;
                }
                p083ck.MY3jR.aXYSYCVY(lNd998w, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, alertMessage, str11, null, null, 12, null), false, 2, null);
            }
            return Unit.INSTANCE;
        }

        public static final Unit zDWsfFRp(final PaytmActivity paytmActivity, final String str, final CJRCommonNetworkCall.VerticalId verticalId, final LNd998w lNd998w, final UpiLrnDetails upiLrnDetails, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, boolean z10) {
            if (!z10 || UpiPluginUPILiteInteractor.eszJ2B0a.tLvuDX9()) {
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                UpiPluginUPILiteInteractor.i8UtiT(upiPluginUPILiteInteractor, paytmActivity, "ARQC - lite is not binded performing create lrn", "error_lite_txn", str, verticalId, null, 32, null);
                UpiPluginUPILiteInteractor.bsO5Vo = false;
                upiPluginUPILiteInteractor.pe41HzYS(paytmActivity, new Function2() { // from class: net.one97.paytm.pluginupi.lite.ANa7XE
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiPluginUPILiteInteractor.N1vNRFSd.ivfTYNl(paytmActivity, str, verticalId, lNd998w, upiLrnDetails, str2, str3, str4, str5, str6, str7, str8, str9, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                    }
                });
            } else {
                UpiPluginUPILiteInteractor.oG3PNj(str, lNd998w, paytmActivity, upiLrnDetails, str2, str3, verticalId, str4, str5, str6, str7, str8, str9, 1);
            }
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            UpiPluginUPILiteInteractor.bsO5Vo = true;
            UpiPluginUPILiteInteractor.sMxPLer = System.currentTimeMillis();
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            UpiLrnDetails upiLrnDetails = this.eszJ2B0a;
            String accRefId = upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null;
            Intrinsics.checkNotNull(accRefId);
            final PaytmActivity paytmActivity = this.aXYSYCVY;
            final String str = this.eLbhX59K;
            final CJRCommonNetworkCall.VerticalId verticalId = this.zDWsfFRp;
            final LNd998w lNd998w = this.ivfTYNl;
            final UpiLrnDetails upiLrnDetails2 = this.eszJ2B0a;
            final String str2 = this.osx7Pl0E;
            final String str3 = this.dUI84;
            final String str4 = this.oZ7qYn;
            final String str5 = this.rjljd6i;
            final String str6 = this.zPJpxWz;
            final String str7 = this.qLLw0g;
            final String str8 = this.q1ORKN;
            final String str9 = this.uTIfLNK0;
            upiPluginUPILiteInteractor.hykDcAq(accRefId, new Function1() { // from class: net.one97.paytm.pluginupi.lite.LzHtV
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPluginUPILiteInteractor.N1vNRFSd.zDWsfFRp(paytmActivity, str, verticalId, lNd998w, upiLrnDetails2, str2, str3, str4, str5, str6, str7, str8, str9, ((Boolean) obj).booleanValue());
                }
            });
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            UpiPluginUPILiteInteractor.i8UtiT(upiPluginUPILiteInteractor, this.aXYSYCVY, "ARQC - device binding failed -> " + str, "error_lite_txn", this.eLbhX59K, this.zDWsfFRp, null, 32, null);
            LNd998w lNd998w = this.ivfTYNl;
            String string = this.aXYSYCVY.getString(p363lp.GU39Hcg.upi_plugin_device_binding_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (str == null) {
                str = "";
            }
            p083ck.MY3jR.aXYSYCVY(lNd998w, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, string, str, null, null, 12, null), false, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class NUIvmoc implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ int dUI84;
        public final /* synthetic */ Function2 eLbhX59K;
        public final /* synthetic */ Boolean eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public NUIvmoc(Boolean bool, Context context, Function2 function2, String str, String str2, String str3, int i10) {
            this.eszJ2B0a = bool;
            this.aXYSYCVY = context;
            this.eLbhX59K = function2;
            this.zDWsfFRp = str;
            this.ivfTYNl = str2;
            this.osx7Pl0E = str3;
            this.dUI84 = i10;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            UpiPluginUPILiteInteractor.rGuJugJ("device binding success");
            UpiPluginUPILiteInteractor.lRish(this.eszJ2B0a, this.aXYSYCVY, "Device_Binding_Success");
            UpiPluginUPILiteInteractor.cS1hSU(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.eszJ2B0a, this.ivfTYNl, this.osx7Pl0E, this.dUI84, 0, 128, null);
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            UpiPluginUPILiteInteractor.rGuJugJ("sending callback - device binding failed -> " + str);
            UpiPluginUPILiteInteractor.dQccS3(this.eszJ2B0a, this.aXYSYCVY, false, "Device_Binding_Failed");
            Function2 function2 = this.eLbhX59K;
            Boolean bool = Boolean.FALSE;
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            if (str == null) {
                str = XVd5q.eszJ2B0a.iQPti();
            }
            function2.invoke(bool, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, str, "1006", null, null, 12, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRef;
        final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ Boolean $isAutoPayRequested;
        final /* synthetic */ String $lrn;
        final /* synthetic */ int $retryCount;
        final /* synthetic */ int $syncFlowCount;
        final /* synthetic */ String $vpa;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements p083ck.AAnYcst {
            public final /* synthetic */ Context aXYSYCVY;
            public final /* synthetic */ Boolean dUI84;
            public final /* synthetic */ String eLbhX59K;
            public final /* synthetic */ int eszJ2B0a;
            public final /* synthetic */ String ivfTYNl;
            public final /* synthetic */ int oZ7qYn;
            public final /* synthetic */ Function2 osx7Pl0E;
            public final /* synthetic */ String zDWsfFRp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements p083ck.AAnYcst {
                public final /* synthetic */ String aXYSYCVY;
                public final /* synthetic */ String dUI84;
                public final /* synthetic */ Function2 eLbhX59K;
                public final /* synthetic */ Context eszJ2B0a;
                public final /* synthetic */ int ivfTYNl;
                public final /* synthetic */ String osx7Pl0E;
                public final /* synthetic */ Boolean zDWsfFRp;

                /* JADX INFO: renamed from: net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor$O5Z56VT6$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1884MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ String $accRef;
                    final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
                    final /* synthetic */ Context $context;
                    final /* synthetic */ Boolean $isAutoPayRequested;
                    final /* synthetic */ String $lrn;
                    final /* synthetic */ net.one97.paytm.pluginupi.common.model.SFMiYa $response;
                    final /* synthetic */ int $retryCount;
                    final /* synthetic */ String $vpa;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C1884MY3jR(Context context, String str, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, int i10, String str2, String str3, Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, Boolean bool, Continuation<? super C1884MY3jR> continuation) {
                        super(2, continuation);
                        this.$context = context;
                        this.$accRef = str;
                        this.$response = sFMiYa;
                        this.$retryCount = i10;
                        this.$lrn = str2;
                        this.$vpa = str3;
                        this.$callback = function2;
                        this.$isAutoPayRequested = bool;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1884MY3jR(this.$context, this.$accRef, this.$response, this.$retryCount, this.$lrn, this.$vpa, this.$callback, this.$isAutoPayRequested, continuation);
                    }

                    /* JADX WARN: Code duplicated, block: B:19:0x0066 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
                    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
                    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        boolean zRJZoEBN;
                        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdOZuW0;
                        int i10;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = this.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj);
                            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                            if (upiPluginUPILiteInteractor.dSqtT()) {
                                Context context = this.$context;
                                String str = this.$accRef;
                                String arpc = ((UpiPluginLiteSyncApiResponse) this.$response).getArpc();
                                this.label = 1;
                                obj = upiPluginUPILiteInteractor.kYt7w(context, str, arpc, this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                zRJZoEBN = upiPluginUPILiteInteractor.rJZoEBN(this.$context, this.$accRef, ((UpiPluginLiteSyncApiResponse) this.$response).getArpc());
                            }
                            if (!zRJZoEBN || (i10 = this.$retryCount) <= 0) {
                                if (zRJZoEBN) {
                                    UpiPluginUPILiteInteractor.dQccS3(this.$isAutoPayRequested, this.$context, true, "CL_Sync_Success");
                                } else {
                                    UpiPluginUPILiteInteractor.dQccS3(this.$isAutoPayRequested, this.$context, false, "CL_Sync_Failed");
                                }
                                Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2 = this.$callback;
                                Boolean boolBoxBoolean = Boxing.boxBoolean(zRJZoEBN);
                                if (zRJZoEBN) {
                                    n1vNRFSdOZuW0 = null;
                                } else {
                                    n1vNRFSdOZuW0 = UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "Lite Sync failed from NPCI", XVd5q.eszJ2B0a.nZaGFW(), null, null, 12, null);
                                }
                                function2.invoke(boolBoxBoolean, n1vNRFSdOZuW0);
                            } else {
                                UpiPluginUPILiteInteractor.eszJ2B0a.lLajV96G(i10 - 1, this.$context, this.$accRef, this.$lrn, this.$vpa, this.$callback);
                            }
                            return Unit.INSTANCE;
                        }
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        zRJZoEBN = ((Boolean) obj).booleanValue();
                        if (zRJZoEBN) {
                            if (zRJZoEBN) {
                                UpiPluginUPILiteInteractor.dQccS3(this.$isAutoPayRequested, this.$context, true, "CL_Sync_Success");
                            } else {
                                UpiPluginUPILiteInteractor.dQccS3(this.$isAutoPayRequested, this.$context, false, "CL_Sync_Failed");
                            }
                            Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function3 = this.$callback;
                            Boolean boolBoxBoolean2 = Boxing.boxBoolean(zRJZoEBN);
                            if (zRJZoEBN) {
                                n1vNRFSdOZuW0 = null;
                            } else {
                                n1vNRFSdOZuW0 = UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "Lite Sync failed from NPCI", XVd5q.eszJ2B0a.nZaGFW(), null, null, 12, null);
                            }
                            function3.invoke(boolBoxBoolean2, n1vNRFSdOZuW0);
                        } else {
                            if (zRJZoEBN) {
                                UpiPluginUPILiteInteractor.dQccS3(this.$isAutoPayRequested, this.$context, true, "CL_Sync_Success");
                            } else {
                                UpiPluginUPILiteInteractor.dQccS3(this.$isAutoPayRequested, this.$context, false, "CL_Sync_Failed");
                            }
                            Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function4 = this.$callback;
                            Boolean boolBoxBoolean3 = Boxing.boxBoolean(zRJZoEBN);
                            if (zRJZoEBN) {
                                n1vNRFSdOZuW0 = null;
                            } else {
                                n1vNRFSdOZuW0 = UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "Lite Sync failed from NPCI", XVd5q.eszJ2B0a.nZaGFW(), null, null, 12, null);
                            }
                            function4.invoke(boolBoxBoolean3, n1vNRFSdOZuW0);
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C1884MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                public AAnYcst(Context context, String str, Function2 function2, Boolean bool, int i10, String str2, String str3) {
                    this.eszJ2B0a = context;
                    this.aXYSYCVY = str;
                    this.eLbhX59K = function2;
                    this.zDWsfFRp = bool;
                    this.ivfTYNl = i10;
                    this.osx7Pl0E = str2;
                    this.dUI84 = str3;
                }

                @Override // p083ck.AAnYcst
                public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                    upiPluginUPILiteInteractor.n40GqHTQ("inside syncLiteCheckStatus api call  -> success()");
                    if (sFMiYa instanceof UpiPluginLiteSyncApiResponse) {
                        if (!((UpiPluginLiteSyncApiResponse) sFMiYa).getDeregisteredArpc()) {
                            upiPluginUPILiteInteractor.n40GqHTQ("sync lite remotely - successful -> now doing sync lite using npci");
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu().plus(UpiPluginUPILiteInteractor.eLbhX59K)), null, null, new C1884MY3jR(this.eszJ2B0a, this.aXYSYCVY, sFMiYa, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.eLbhX59K, this.zDWsfFRp, null), 3, null);
                        } else {
                            upiPluginUPILiteInteractor.n40GqHTQ("deregister case -> sync lite remotely");
                            upiPluginUPILiteInteractor.jcL6PiUV(this.eszJ2B0a, this.aXYSYCVY);
                            UpiPluginUPILiteInteractor.dQccS3(this.zDWsfFRp, this.eszJ2B0a, false, "User_Deregistered");
                            this.eLbhX59K.invoke(Boolean.FALSE, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, "user is deregistered", XVd5q.eszJ2B0a.yRhi0ouT(), null, null, 12, null));
                        }
                    }
                }

                @Override // p083ck.AAnYcst
                public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                    int i10 = this.ivfTYNl;
                    if (i10 > 0) {
                        UpiPluginUPILiteInteractor.eszJ2B0a.lLajV96G(i10 - 1, this.eszJ2B0a, this.aXYSYCVY, this.osx7Pl0E, this.dUI84, this.eLbhX59K);
                    } else {
                        UpiPluginUPILiteInteractor.dQccS3(this.zDWsfFRp, this.eszJ2B0a, false, "Check_Status_Failed");
                        this.eLbhX59K.invoke(Boolean.FALSE, n1vNRFSd);
                    }
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor$O5Z56VT6$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1885MY3jR implements UpiPluginAuthHelper.MY3jR {
                public final /* synthetic */ Context aXYSYCVY;
                public final /* synthetic */ String dUI84;
                public final /* synthetic */ Function2 eLbhX59K;
                public final /* synthetic */ int eszJ2B0a;
                public final /* synthetic */ Boolean ivfTYNl;
                public final /* synthetic */ int oZ7qYn;
                public final /* synthetic */ String osx7Pl0E;
                public final /* synthetic */ String zDWsfFRp;

                public C1885MY3jR(int i10, Context context, Function2 function2, String str, Boolean bool, String str2, String str3, int i11) {
                    this.eszJ2B0a = i10;
                    this.aXYSYCVY = context;
                    this.eLbhX59K = function2;
                    this.zDWsfFRp = str;
                    this.ivfTYNl = bool;
                    this.osx7Pl0E = str2;
                    this.dUI84 = str3;
                    this.oZ7qYn = i11;
                }

                @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
                public void eszJ2B0a() {
                    UpiPluginUPILiteInteractor.aaT6EaG(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.eszJ2B0a - 1);
                }

                @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
                public void fail(String str) {
                    UpiPluginUPILiteInteractor.dQccS3(this.ivfTYNl, this.aXYSYCVY, false, "Device_Binding_Failed");
                    Function2 function2 = this.eLbhX59K;
                    Boolean bool = Boolean.FALSE;
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                    if (str == null) {
                        str = XVd5q.eszJ2B0a.iQPti();
                    }
                    function2.invoke(bool, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, str, "1006", null, null, 12, null));
                }
            }

            public MY3jR(int i10, Context context, String str, String str2, String str3, Function2 function2, Boolean bool, int i11) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = context;
                this.eLbhX59K = str;
                this.zDWsfFRp = str2;
                this.ivfTYNl = str3;
                this.osx7Pl0E = function2;
                this.dUI84 = bool;
                this.oZ7qYn = i11;
            }

            @Override // p083ck.AAnYcst
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UpiPluginUPILiteInteractor.rGuJugJ("syncUpiLite api call - inside success()");
                UpiPluginLiteSyncApiResponse upiPluginLiteSyncApiResponse = sFMiYa != null ? (UpiPluginLiteSyncApiResponse) sFMiYa : null;
                if (upiPluginLiteSyncApiResponse != null && upiPluginLiteSyncApiResponse.getRequestId().length() != 0 && !Intrinsics.areEqual(upiPluginLiteSyncApiResponse.getStatus(), "FAILURE")) {
                    UpiPluginUPILiteInteractor.lRish(this.dUI84, this.aXYSYCVY, "Sync_API_Success");
                    UpiPluginUPILiteInteractor.rGuJugJ("starting syncLiteCheckStatus api call");
                    UpiPluginUPILiteInteractor.eszJ2B0a.fJF5ikJ().ivfTYNl(new AAnYcst(this.aXYSYCVY, this.eLbhX59K, this.osx7Pl0E, this.dUI84, this.eszJ2B0a, this.zDWsfFRp, this.ivfTYNl), upiPluginLiteSyncApiResponse.getRequestId());
                    return;
                }
                int i10 = this.eszJ2B0a;
                if (i10 > 0) {
                    UpiPluginUPILiteInteractor.eszJ2B0a.lLajV96G(i10 - 1, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
                    return;
                }
                UpiPluginUPILiteInteractor.dQccS3(this.dUI84, this.aXYSYCVY, false, "Sync_API_Failed");
                this.osx7Pl0E.invoke(Boolean.FALSE, UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "sync failure status :: " + (upiPluginLiteSyncApiResponse != null ? upiPluginLiteSyncApiResponse.getStatus() : null) + "respCode : " + (upiPluginLiteSyncApiResponse != null ? upiPluginLiteSyncApiResponse.getResponseCode() : null) + "respMessage : " + (upiPluginLiteSyncApiResponse != null ? upiPluginLiteSyncApiResponse.getResponseMessage() : null), XVd5q.eszJ2B0a.gbFHS2(), null, null, 12, null));
            }

            /* JADX WARN: Code duplicated, block: B:19:0x004b A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:20:0x004d A[Catch: Exception -> 0x005e, TryCatch #0 {Exception -> 0x005e, blocks: (B:17:0x0045, B:23:0x0059, B:20:0x004d), top: B:45:0x0045 }] */
            /* JADX WARN: Code duplicated, block: B:21:0x0056  */
            /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: Exception -> 0x005e, TRY_LEAVE, TryCatch #0 {Exception -> 0x005e, blocks: (B:17:0x0045, B:23:0x0059, B:20:0x004d), top: B:45:0x0045 }] */
            /* JADX WARN: Code duplicated, block: B:25:0x005e  */
            @Override // p083ck.AAnYcst
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                Object objValueOf;
                String string;
                String alertMessage;
                String strGbFHS2;
                String alertMessage2;
                int i10;
                String message = null;
                if (Intrinsics.areEqual(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, "1006") && (i10 = this.oZ7qYn) > 0) {
                    String str = this.eLbhX59K;
                    Context context = this.aXYSYCVY;
                    UpiPluginUPILiteInteractor.vtWRdB6(str, context, true, new C1885MY3jR(i10, context, this.osx7Pl0E, str, this.dUI84, this.zDWsfFRp, this.ivfTYNl, this.eszJ2B0a));
                    return;
                }
                int i11 = this.eszJ2B0a;
                if (i11 > 0) {
                    UpiPluginUPILiteInteractor.eszJ2B0a.lLajV96G(i11 - 1, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
                    return;
                }
                if (n1vNRFSd != null) {
                    try {
                        objValueOf = n1vNRFSd.getmErrorCode();
                        if (objValueOf == null) {
                            if (n1vNRFSd != null) {
                                objValueOf = Integer.valueOf(n1vNRFSd.getStatusCode());
                            } else {
                                objValueOf = null;
                            }
                        }
                        if (objValueOf != null) {
                            string = objValueOf.toString();
                        } else {
                            string = null;
                        }
                    } catch (Exception unused) {
                    }
                } else {
                    if (n1vNRFSd != null) {
                        objValueOf = Integer.valueOf(n1vNRFSd.getStatusCode());
                    } else {
                        objValueOf = null;
                    }
                    if (objValueOf != null) {
                        string = objValueOf.toString();
                    } else {
                        string = null;
                    }
                }
                UpiPluginUPILiteInteractor.dQccS3(this.dUI84, this.aXYSYCVY, false, "Sync_API_Error");
                Function2 function2 = this.osx7Pl0E;
                Boolean bool = Boolean.FALSE;
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                if (n1vNRFSd == null || (alertMessage = n1vNRFSd.getAlertMessage()) == null) {
                    alertMessage = "Something went wrong";
                }
                if (n1vNRFSd == null || (strGbFHS2 = n1vNRFSd.getmErrorCode()) == null) {
                    strGbFHS2 = XVd5q.eszJ2B0a.gbFHS2();
                }
                if (n1vNRFSd != null && (alertMessage2 = n1vNRFSd.getAlertMessage()) != null) {
                    message = alertMessage2;
                } else if (n1vNRFSd != null) {
                    message = n1vNRFSd.getMessage();
                }
                function2.invoke(bool, upiPluginUPILiteInteractor.bJd1xA(alertMessage, strGbFHS2, string, message));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public O5Z56VT6(Context context, Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, String str, Boolean bool, String str2, String str3, int i10, int i11, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = function2;
            this.$accRef = str;
            this.$isAutoPayRequested = bool;
            this.$lrn = str2;
            this.$vpa = str3;
            this.$retryCount = i10;
            this.$syncFlowCount = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(final Function2 function2, final Context context, final String str, final Boolean bool, final String str2, final String str3, final int i10, final int i11, net.one97.paytm.pluginupi.common.utils.GMtmhHQ gMtmhHQ) {
            if (gMtmhHQ instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
                UpiPluginUPILiteInteractor.rGuJugJ(" failed to getLrnDetails - error -> " + ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) gMtmhHQ).eLbhX59K()).getAlertMessage());
                UpiPluginUPILiteInteractor.dQccS3(bool, context, false, "LRN_Fetch_Failed");
                function2.invoke(Boolean.FALSE, UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "failed to fetch LRN details", XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
                return Unit.INSTANCE;
            }
            if (gMtmhHQ instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
                UpiPluginUPILiteInteractor.rGuJugJ("lrn details fetched successfully");
                UpiPluginUPILiteInteractor.lRish(bool, context, "LRN_Fetched");
                UpiLrnDetails upiLrnDetails = (UpiLrnDetails) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K();
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                Pair pairAJzbOa5L = UpiPluginUPILiteInteractor.aJzbOa5L(upiPluginUPILiteInteractor, upiLrnDetails, false, false, false, false, 14, null);
                boolean zBooleanValue = ((Boolean) pairAJzbOa5L.component1()).booleanValue();
                String str4 = (String) pairAJzbOa5L.component2();
                if (!zBooleanValue) {
                    UpiPluginUPILiteInteractor.rGuJugJ("lrn block validation failed - error -> " + str4);
                    UpiPluginUPILiteInteractor.dQccS3(bool, context, false, "LRN_Validation_Failed");
                    Boolean bool2 = Boolean.FALSE;
                    if (str4 == null) {
                        str4 = "LRN validation failed";
                    }
                    function2.invoke(bool2, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, str4, XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
                    return Unit.INSTANCE;
                }
                if (!net.one97.paytm.pluginupi.common.utils.VVpVRy.jdF33N(context).booleanValue()) {
                    String status = upiLrnDetails.getStatus();
                    XVd5q.MY3jR mY3jR = XVd5q.MY3jR.eszJ2B0a;
                    if (!Intrinsics.areEqual(status, mY3jR.zPJpxWz()) && !Intrinsics.areEqual(upiLrnDetails.getStatus(), mY3jR.rjljd6i())) {
                        UpiPluginUPILiteInteractor.dQccS3(bool, context, false, "LRN_Status_Invalid");
                        function2.invoke(Boolean.FALSE, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, "incorrect lrn status -> " + upiLrnDetails.getStatus() + " - exiting sync", XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
                        return Unit.INSTANCE;
                    }
                }
                upiPluginUPILiteInteractor.hdY4U1I(str, new Function1() { // from class: net.one97.paytm.pluginupi.lite.FtzTzIH2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiPluginUPILiteInteractor.O5Z56VT6.invokeSuspend$lambda$1$lambda$0(function2, str2, str3, bool, context, i10, str, i11, ((Boolean) obj).booleanValue());
                    }
                });
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(Function2 function2, String str, String str2, Boolean bool, Context context, int i10, String str3, int i11, boolean z10) {
            if (z10) {
                invokeSuspend$lambda$1$liteIsBindedFlow(str, str2, bool, context, i10, str3, function2, i11);
            } else {
                UpiPluginUPILiteInteractor.dQccS3(bool, context, false, "Lite_Not_Binded");
                function2.invoke(Boolean.FALSE, UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "lite not binded", XVd5q.eszJ2B0a.pIeOLUO0(), null, null, 12, null));
            }
            return Unit.INSTANCE;
        }

        private static final void invokeSuspend$lambda$1$liteIsBindedFlow(String str, String str2, Boolean bool, Context context, int i10, String str3, Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, int i11) {
            UpiPluginUPILiteInteractor.rGuJugJ("starting syncUpiLite api call");
            UpiPluginUPILiteInteractor.lRish(bool, context, "Sync_API_Called");
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            upiPluginUPILiteInteractor.fJF5ikJ().osx7Pl0E(new MY3jR(i10, context, str3, str, str2, function2, bool, i11), str, str2, upiPluginUPILiteInteractor.wzitIAJ8());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new O5Z56VT6(this.$context, this.$callback, this.$accRef, this.$isAutoPayRequested, this.$lrn, this.$vpa, this.$retryCount, this.$syncFlowCount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpiPluginUPILiteInteractor.rGuJugJ("started syncLiteRemotely()");
            net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst(UpiPluginUPILiteInteractor.zDWsfFRp, UpiPluginUPILiteInteractor.ivfTYNl, null, null, null, null, 60, null);
            net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
            final Context context = this.$context;
            final Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2 = this.$callback;
            final String str = this.$accRef;
            final Boolean bool = this.$isAutoPayRequested;
            final String str2 = this.$lrn;
            final String str3 = this.$vpa;
            final int i10 = this.$retryCount;
            final int i11 = this.$syncFlowCount;
            gU39Hcg.oyaOvpOs(context, aAnYcst, new Function1() { // from class: net.one97.paytm.pluginupi.lite.IGmZk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return UpiPluginUPILiteInteractor.O5Z56VT6.invokeSuspend$lambda$1(function2, context, str, bool, str2, str3, i10, i11, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function2 eszJ2B0a;

        public RFQ3AA8(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.IMpOqqn)) {
                this.eszJ2B0a.invoke(null, UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "Invalid API response in success block - token is null", XVd5q.eszJ2B0a.asrpyB(), null, null, 12, null));
            } else {
                net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(UpiPluginUPILiteInteractor.eszJ2B0a.wzitIAJ8(), "getToken success-> identity");
                this.eszJ2B0a.invoke(((net.one97.paytm.pluginupi.common.model.IMpOqqn) sFMiYa).getUpiToken(), null);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(UpiPluginUPILiteInteractor.eszJ2B0a.wzitIAJ8(), "getToken onError");
            this.eszJ2B0a.invoke(null, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class SFMiYa implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function2 eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ Function2 eszJ2B0a;

            public MY3jR(Function2 function2) {
                this.eszJ2B0a = function2;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.IMpOqqn)) {
                    this.eszJ2B0a.invoke(Boolean.FALSE, UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "Token not found", XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
                    return;
                }
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                boolean zM7KrVcu = upiPluginUPILiteInteractor.yeAakhkZ().m7KrVcu(((net.one97.paytm.pluginupi.common.model.IMpOqqn) sFMiYa).getUpiToken());
                this.eszJ2B0a.invoke(Boolean.valueOf(zM7KrVcu), zM7KrVcu ? UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, "User is not registered", XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null) : null);
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                UpiPluginUPILiteInteractor.eszJ2B0a.n40GqHTQ("getToken onError");
                this.eszJ2B0a.invoke(Boolean.FALSE, n1vNRFSd);
            }
        }

        public SFMiYa(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                this.eszJ2B0a.invoke(Boolean.FALSE, UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "List keys not found", XVd5q.eszJ2B0a.pv6OM(), null, null, 12, null));
            } else {
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                net.one97.paytm.pluginupi.common.repository.MY3jR.uYRSwDm(upiPluginUPILiteInteractor.o2Yc6s8(), new MY3jR(this.eszJ2B0a), upiPluginUPILiteInteractor.wzitIAJ8(), UpiPluginUPILiteInteractor.zDWsfFRp, null, 8, null);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UpiPluginUPILiteInteractor.eszJ2B0a.n40GqHTQ("ListKeys onError");
            this.eszJ2B0a.invoke(Boolean.FALSE, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class U080F implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function2 eszJ2B0a;

        public U080F(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (sFMiYa instanceof Jj.GU39Hcg) {
                this.eszJ2B0a.invoke(((Jj.GU39Hcg) sFMiYa).getRespXML(), null);
            } else {
                this.eszJ2B0a.invoke(null, UpiPluginUPILiteInteractor.oZuW0(UpiPluginUPILiteInteractor.eszJ2B0a, "Xml payload for register not received", null, null, null, 14, null));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.invoke(null, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public VI3TfJlk(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.aXYSYCVY(UpiPluginUPILiteInteractor.eszJ2B0a.wzitIAJ8(), "Coroutine exception: " + th2.getMessage());
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(th2);
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Context contextEszJ2B0a = mY3jR.eszJ2B0a();
            if (contextEszJ2B0a != null) {
                mY3jR.eLbhX59K().rtsRj(contextEszJ2B0a, "", "UpiPluginUPILiteInteractor", "coroutineExceptionCrash", "Coroutine exception: " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRef;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(String str, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$accRef = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$accRef, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$accRef;
            if (str == null || str.length() == 0) {
                return null;
            }
            return (String) UpiPluginUPILiteInteractor.eszJ2B0a.yeAakhkZ().n84TFkA9(this.$accRef).first;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class W7Cnq5 implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ LNd998w eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ UpiLrnDetails ivfTYNl;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String q1ORKN;
        public final /* synthetic */ String qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ String uTIfLNK0;
        public final /* synthetic */ String uYRSwDm;
        public final /* synthetic */ PaytmActivity zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public W7Cnq5(int i10, String str, LNd998w lNd998w, PaytmActivity paytmActivity, UpiLrnDetails upiLrnDetails, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = lNd998w;
            this.zDWsfFRp = paytmActivity;
            this.ivfTYNl = upiLrnDetails;
            this.osx7Pl0E = str2;
            this.dUI84 = str3;
            this.oZ7qYn = verticalId;
            this.rjljd6i = str4;
            this.zPJpxWz = str5;
            this.qLLw0g = str6;
            this.q1ORKN = str7;
            this.uTIfLNK0 = str8;
            this.uYRSwDm = str9;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            UpiPluginUPILiteInteractor.oG3PNj(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.eszJ2B0a - 1);
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            LNd998w lNd998w = this.eLbhX59K;
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            String string = this.zDWsfFRp.getString(p363lp.GU39Hcg.upi_plugin_token_device_binding_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (str == null) {
                str = "";
            }
            p083ck.MY3jR.aXYSYCVY(lNd998w, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, string, str, null, null, 12, null), false, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XR9Xco extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRef;
        final /* synthetic */ String $arpc;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XR9Xco(Context context, String str, String str2, Continuation<? super XR9Xco> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$accRef = str;
            this.$arpc = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XR9Xco(this.$context, this.$accRef, this.$arpc, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(UpiPluginUPILiteInteractor.eszJ2B0a.rJZoEBN(this.$context, this.$accRef, this.$arpc));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((XR9Xco) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XbU7b implements net.one97.paytm.pluginupi.common.utils.JQAVH.RFQ3AA8 {
        public final /* synthetic */ Ref.LongRef aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ Ref.LongRef eLbhX59K;
        public final /* synthetic */ Ref.LongRef eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ Function4 qLLw0g;
        public final /* synthetic */ UpiLrnDetails rjljd6i;
        public final /* synthetic */ PaytmActivity zDWsfFRp;
        public final /* synthetic */ N1vNRFSd zPJpxWz;

        public XbU7b(Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, PaytmActivity paytmActivity, String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, UpiLrnDetails upiLrnDetails, N1vNRFSd n1vNRFSd, Function4 function4) {
            this.eszJ2B0a = longRef;
            this.aXYSYCVY = longRef2;
            this.eLbhX59K = longRef3;
            this.zDWsfFRp = paytmActivity;
            this.ivfTYNl = str;
            this.osx7Pl0E = str2;
            this.dUI84 = str3;
            this.oZ7qYn = verticalId;
            this.rjljd6i = upiLrnDetails;
            this.zPJpxWz = n1vNRFSd;
            this.qLLw0g = function4;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.JQAVH.RFQ3AA8
        public void aXYSYCVY(net.one97.paytm.pluginupi.common.network.N1vNRFSd error, net.one97.paytm.pluginupi.common.utils.JQAVH.N1vNRFSd result) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(result, "result");
            this.eszJ2B0a.element = result.eLbhX59K();
            this.aXYSYCVY.element = result.eszJ2B0a();
            this.eLbhX59K.element = result.aXYSYCVY();
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            UpiPluginUPILiteInteractor.yxejkub = net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.sVizei();
            UpiPluginUPILiteInteractor.r1Qlf(UpiPluginUPILiteInteractor.eszJ2B0a, null, error, false, this.qLLw0g, 5, null);
        }

        @Override // net.one97.paytm.pluginupi.common.utils.JQAVH.RFQ3AA8
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.utils.JQAVH.N1vNRFSd result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.eszJ2B0a.element = result.eLbhX59K();
            this.aXYSYCVY.element = result.eszJ2B0a();
            this.eLbhX59K.element = result.aXYSYCVY();
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            UpiPluginUPILiteInteractor.yxejkub = net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.sVizei();
            UpiPluginUPILiteInteractor.nZaGFW(this.zDWsfFRp, this.ivfTYNl, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz);
        }
    }

    static {
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = new UpiPluginUPILiteInteractor();
        eszJ2B0a = upiPluginUPILiteInteractor;
        aXYSYCVY = "CL_LIB";
        VI3TfJlk vI3TfJlk = new VI3TfJlk(kotlinx.coroutines.QChIE25g.mK94T);
        eLbhX59K = vI3TfJlk;
        zDWsfFRp = Reflection.getOrCreateKotlinClass(UpiPluginUPILiteInteractor.class).getSimpleName();
        ivfTYNl = "LITE";
        osx7Pl0E = "credBlocks";
        dUI84 = AddMoneyConstants.THIRD_PARTY_ERROR;
        oZ7qYn = true;
        qLLw0g = new LinkedHashMap();
        q1ORKN = new LinkedHashMap();
        uTIfLNK0 = new CopyOnWriteArrayList();
        mTWLV = new Pair(0, 0);
        rJCQt16 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.ECK8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpiPluginUPILiteInteractor.pYrsb();
            }
        });
        jAM6dcNA = kotlinx.coroutines.Q5YIo.aXYSYCVY();
        rtsRj = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()).plus(vI3TfJlk));
        upiPluginUPILiteInteractor.xtDvlagA();
        sMxPLer = -1L;
        c1pvtY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.CuakH3s9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpiPluginUPILiteInteractor.ajI4U();
            }
        });
        eImdmIyv = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.BcXKTU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpiPluginUPILiteInteractor.pRC4y();
            }
        });
        mK94T = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.AjKBk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpiPluginUPILiteInteractor.mO2eijT();
            }
        });
        eTQUrp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.Wg91SLQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpiPluginUPILiteInteractor.mnnFu();
            }
        });
        nyeBEo = 8;
    }

    public static final void aB0u11(final UpiLrnDetails upiLrnDetails, final LNd998w lNd998w, final PaytmActivity paytmActivity, final String str, final CJRCommonNetworkCall.VerticalId verticalId, String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9) {
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
        Pair pairAJzbOa5L = aJzbOa5L(upiPluginUPILiteInteractor, upiLrnDetails, false, false, false, false, 26, null);
        boolean zBooleanValue = ((Boolean) pairAJzbOa5L.component1()).booleanValue();
        String str10 = (String) pairAJzbOa5L.component2();
        if (!zBooleanValue) {
            upiPluginUPILiteInteractor.n40GqHTQ("error in data field " + str10);
            int i10 = p363lp.GU39Hcg.upi_plugin_lrn_block_validation_failed_for;
            if (str10 == null) {
                str10 = "";
            }
            String string = paytmActivity.getString(i10, str10);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            p083ck.MY3jR.aXYSYCVY(lNd998w, oZuW0(upiPluginUPILiteInteractor, string, XVd5q.eszJ2B0a.cNOKsX(), null, null, 12, null), false, 2, null);
            return;
        }
        final String strG6RGH0 = upiPluginUPILiteInteractor.g6RGH0();
        i8UtiT(upiPluginUPILiteInteractor, paytmActivity, "getARQC() -Timestamp generated -> " + strG6RGH0, "error_lite_txn", str, verticalId, null, 32, null);
        Zj.N1vNRFSd.eszJ2B0a.eszJ2B0a("Token Api Success -> timestamp (" + strG6RGH0 + ") to  UpiPluginGetMpin.getArqcCredentialIntent()");
        final String strOsx7Pl0E = net.one97.paytm.pluginupi.common.utils.ZTkvew3.osx7Pl0E(net.one97.paytm.pluginupi.common.utils.VVpVRy.uYRSwDm(str2));
        if (strOsx7Pl0E != null && strOsx7Pl0E.length() != 0) {
            String accRefId = upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null;
            Intrinsics.checkNotNull(accRefId);
            String value = verticalId.value;
            Intrinsics.checkNotNullExpressionValue(value, "value");
            upiPluginUPILiteInteractor.fDw2PHn(accRefId, value, androidx.lifecycle.IMpOqqn.eszJ2B0a(paytmActivity), new Function1() { // from class: net.one97.paytm.pluginupi.lite.VaiTyLF
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPluginUPILiteInteractor.sgCXktTD(strOsx7Pl0E, paytmActivity, str, verticalId, lNd998w, str9, str3, str4, str5, upiLrnDetails, strG6RGH0, str6, str7, str8, (String) obj);
                }
            });
            return;
        }
        i8UtiT(upiPluginUPILiteInteractor, paytmActivity, "GetARQC() - formatted amount is null or empty - original : " + str2 + " | formatted : " + strOsx7Pl0E, "error_lite_txn", str, verticalId, null, 32, null);
        String string2 = paytmActivity.getString(p363lp.GU39Hcg.upi_plugin_formatted_amount_is_null);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        p083ck.MY3jR.aXYSYCVY(lNd998w, oZuW0(upiPluginUPILiteInteractor, string2, XVd5q.eszJ2B0a.oFBLnx7(), null, null, 12, null), false, 2, null);
    }

    public static /* synthetic */ Pair aJzbOa5L(UpiPluginUPILiteInteractor upiPluginUPILiteInteractor, UpiLrnDetails upiLrnDetails, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        if ((i10 & 8) != 0) {
            z12 = true;
        }
        if ((i10 & 16) != 0) {
            z13 = true;
        }
        return upiPluginUPILiteInteractor.mbqfW(upiLrnDetails, z10, z11, z12, z13);
    }

    public static final void aaT6EaG(Context context, Function2 function2, String str, Boolean bool, String str2, String str3, int i10, int i11) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY().plus(eLbhX59K), null, new O5Z56VT6(context, function2, str, bool, str2, str3, i10, i11, null), 2, null);
    }

    public static final net.one97.paytm.pluginupi.common.repository.N1vNRFSd ajI4U() {
        return Vj.MY3jR.zDWsfFRp(null, eszJ2B0a.yeAakhkZ());
    }

    public static /* synthetic */ void ax4dV(UpiPluginUPILiteInteractor upiPluginUPILiteInteractor, String str, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = zDWsfFRp;
        }
        upiPluginUPILiteInteractor.zgyCN88q(str, function2);
    }

    public static final Unit cNOKsX(LNd998w lNd998w, net.one97.paytm.pluginupi.common.network.N1vNRFSd error, boolean z10) {
        Intrinsics.checkNotNullParameter(error, "error");
        lNd998w.eszJ2B0a(error, z10);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void cS1hSU(Context context, Function2 function2, String str, Boolean bool, String str2, String str3, int i10, int i11, int i12, Object obj) {
        aaT6EaG(context, function2, str, bool, str2, str3, i10, (i12 & 128) != 0 ? 2 : i11);
    }

    public static final void dQccS3(Boolean bool, Context context, boolean z10, String str) {
        if (bool.booleanValue()) {
            lRish(bool, context, str);
            String strUTIfLNK0 = net.one97.paytm.pluginupi.common.utils.VVpVRy.uTIfLNK0(context);
            rGuJugJ("AutoPay journey completed - success: " + z10 + ", journey: " + strUTIfLNK0);
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
            Intrinsics.checkNotNull(strUTIfLNK0);
            i8UtiT(upiPluginUPILiteInteractor, context, strUTIfLNK0, z10 ? "autopay_sync_success" : "autopay_sync_failure", "syncLiteRemotelyWithRetry", null, null, 48, null);
            net.one97.paytm.pluginupi.common.utils.VVpVRy.oZ7qYn(context);
        }
    }

    public static final Unit eeGvX4e(final Function2 function2, final UpiLrnDetails upiLrnDetails, final String str, final PaytmActivity paytmActivity, final String str2, String str3, String str4, final boolean z10, final String str5, final String str6, final String str7, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
            eszJ2B0a.n40GqHTQ("getInstrumentForAccRefId failed");
            function2.invoke(null, ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) it2).eLbhX59K());
            return Unit.INSTANCE;
        }
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            final UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2).eLbhX59K();
            final String strG6RGH0 = eszJ2B0a.g6RGH0();
            net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
            String vpa = upiLrnDetails.getVpa();
            Intrinsics.checkNotNull(vpa);
            String vpa2 = upiLrnDetails.getVpa();
            Intrinsics.checkNotNull(vpa2);
            String lrn = upiLrnDetails.getLrn();
            Intrinsics.checkNotNull(lrn);
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str);
            String accRefId = upiLrnDetails.getAccRefId();
            Intrinsics.checkNotNull(accRefId);
            ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(net.one97.paytm.pluginupi.common.utils.NUIvmoc.Pay.getType());
            ArrayList<UpiCredsAllowed> upiCredsAllowed = upiLrnDetails.getUpiCredsAllowed();
            net.one97.paytm.pluginupi.common.model.LNd998w lNd998w = new net.one97.paytm.pluginupi.common.model.LNd998w("Lite Top Up", null, str, null, upiSinglePspBankAccount.getBank(), null, false, false, null, null, null, false, false, null, 16362, null);
            final Handler handler = new Handler(Looper.getMainLooper());
            w7Cnq5.uTIfLNK0(paytmActivity, str2, vpa, vpa2, lrn, arrayListArrayListOf, accRefId, str3, arrayListArrayListOf2, strG6RGH0, upiCredsAllowed, lNd998w, (36864 & 4096) != 0 ? null : null, (36864 & 8192) != 0 ? false : false, (36864 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str4, (36864 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : null, new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor$topUpLite$startCLFlow$1$1
                @Override // android.os.ResultReceiver
                public void onReceiveResult(int resultCode, Bundle resultData) {
                    Intrinsics.checkNotNullParameter(resultData, "resultData");
                    super.onReceiveResult(resultCode, resultData);
                    String string = resultData.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
                    if (string != null && string.length() != 0) {
                        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                        upiPluginUPILiteInteractor.n40GqHTQ("CL lib error -> " + string);
                        String strR5PETn = upiPluginUPILiteInteractor.r5PETn(string);
                        function2.invoke(strR5PETn, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, "CL lib error ->" + string + " | salt -> " + UpiPluginUPILiteInteractor.oyaOvpOs + " | trust -> " + UpiPluginUPILiteInteractor.n84TFkA9, strR5PETn, null, null, 12, null));
                        upiPluginUPILiteInteractor.fxjjp3L(null, null);
                        return;
                    }
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor2 = UpiPluginUPILiteInteractor.eszJ2B0a;
                    upiPluginUPILiteInteractor2.fxjjp3L(null, null);
                    Pair pairMTWLV = net.one97.paytm.pluginupi.common.network.XbU7b.eszJ2B0a.mTWLV(resultData, strG6RGH0);
                    String str8 = (String) pairMTWLV.component1();
                    String str9 = (String) pairMTWLV.component2();
                    if (str8 == null || str8.length() == 0) {
                        Function2 function3 = function2;
                        XVd5q xVd5q = XVd5q.eszJ2B0a;
                        function3.invoke(xVd5q.ax4dV(), UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor2, "mpin is empty", xVd5q.ax4dV(), null, null, 12, null));
                    } else {
                        if (str9 == null || str9.length() == 0) {
                            upiPluginUPILiteInteractor2.n40GqHTQ("arqc is null or empty");
                            Function2 function4 = function2;
                            XVd5q xVd5q2 = XVd5q.eszJ2B0a;
                            function4.invoke(xVd5q2.pGHyP(), UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor2, "arqc is empty", xVd5q2.pGHyP(), null, null, 12, null));
                            return;
                        }
                        upiPluginUPILiteInteractor2.n40GqHTQ("ARQC is generated for top up");
                        UpiPluginUPILiteDataModel upiPluginUPILiteDataModel = new UpiPluginUPILiteDataModel(upiLrnDetails.getAccRefId(), str, str2, str8, null, str9, upiLrnDetails.getVpa(), z10 ? XVd5q.eszJ2B0a.rCZ0V() : XVd5q.eszJ2B0a.aB0u11(), upiLrnDetails.getLrn(), str5, upiLrnDetails.getLogoUrl(), upiSinglePspBankAccount, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(paytmActivity), null, str6, upiLrnDetails.getSubTitle(), null, 73744, null);
                        function2.invoke(XVd5q.eszJ2B0a.supclA(), null);
                        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().nyeBEo(paytmActivity, upiPluginUPILiteDataModel, str7);
                    }
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static final Unit gGesuy64(int i10, UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, W7Cnq5 w7Cnq5, LNd998w lNd998w, String str4, String str5, String str6, String str7, String str8, String str9, String str10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd != null || str10 == null) {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
            upiPluginUPILiteInteractor.n40GqHTQ("token api call error -> " + n1vNRFSd + " | retryCount -> " + i10);
            if (!Intrinsics.areEqual(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, "1006") || i10 <= 0) {
                p083ck.MY3jR.aXYSYCVY(lNd998w, n1vNRFSd, false, 2, null);
            } else {
                upiPluginUPILiteInteractor.n40GqHTQ("starting device binding flow in token api call flow");
                UpiPluginAuthHelper.eszJ2B0a.z3luKc(paytmActivity, str, str2, (400 & 8) != 0 ? null : str3, (400 & 16) != 0 ? false : false, (400 & 32) != 0, (400 & 64) != 0 ? false : true, (400 & 128) != 0 ? null : null, (400 & 256) != 0 ? null : null, (400 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : verticalId, (400 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null, w7Cnq5);
            }
        } else {
            eszJ2B0a.n40GqHTQ("token api call -> success() -> startCLFlow()");
            aB0u11(upiLrnDetails, lNd998w, paytmActivity, str3, verticalId, str4, str5, str6, str7, str2, str8, str9, str10);
        }
        return Unit.INSTANCE;
    }

    public static final Unit gbFHS2(String str, String str2) {
        if (str2 == null || StringsKt.isBlank(str2)) {
            eszJ2B0a.p5ixf7A(null);
        } else {
            Intrinsics.checkNotNull(str);
            oFBLnx7(str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit h50zL1N(final Function2 function2, final UpiLrnDetails upiLrnDetails, final String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        Context applicationContext;
        Context applicationContext2;
        if (n1vNRFSd == null) {
            if (str != null && str.length() != 0) {
                ax4dV(eszJ2B0a, null, new Function2() { // from class: net.one97.paytm.pluginupi.lite.DrXCNOo9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiPluginUPILiteInteractor.xAepMXB(function2, str, upiLrnDetails, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                    }
                }, 1, null);
                return Unit.INSTANCE;
            }
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            if (rfq3aa8Osx7Pl0E != null && (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) != null) {
                i8UtiT(eszJ2B0a, applicationContext, "getIdentity() : listKeys is null or empty", XVd5q.eszJ2B0a.k1RnCK1W(), null, null, null, 56, null);
            }
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
            XVd5q xVd5q = XVd5q.eszJ2B0a;
            function2.invoke(null, upiPluginUPILiteInteractor.bJd1xA("List keys is null or empty", xVd5q.ajI4U(), xVd5q.ajI4U(), "List keys is null or empty"));
            return Unit.INSTANCE;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E2 != null && (applicationContext2 = rfq3aa8Osx7Pl0E2.getApplicationContext()) != null) {
            i8UtiT(eszJ2B0a, applicationContext2, "getIdentity() : fetchListKeys failed => errorCode: " + n1vNRFSd.getmErrorCode() + ", message: " + n1vNRFSd.getAlertMessage(), XVd5q.eszJ2B0a.k1RnCK1W(), null, null, null, 56, null);
        }
        function2.invoke(null, n1vNRFSd);
        return Unit.INSTANCE;
    }

    public static final Unit hk3cm(String str) {
        Context applicationContext;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null) {
            eszJ2B0a.n40GqHTQ("logout() -> getAccRefForLiteFromLocalProfileData() -> context is null");
        } else {
            eszJ2B0a.jcL6PiUV(applicationContext, str);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void i8UtiT(UpiPluginUPILiteInteractor upiPluginUPILiteInteractor, Context context, String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "clsync";
        }
        String str5 = str2;
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        upiPluginUPILiteInteractor.vY04b(context, str, str5, str3, (i10 & 16) != 0 ? null : verticalId, (i10 & 32) != 0 ? null : str4);
    }

    public static final void iH2Sq1o7(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(z10));
    }

    public static final Unit iqeJCB(final Function2 function2, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
            function2.invoke(Boolean.FALSE, ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) it2).eLbhX59K());
            return Unit.INSTANCE;
        }
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            eszJ2B0a.iQJlO((UpiLrnDetails) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2).eLbhX59K(), new Function2() { // from class: net.one97.paytm.pluginupi.lite.D4KLUvX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiPluginUPILiteInteractor.yRR2N(function2, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit jQ1un5PA(kotlinx.coroutines.QLaNltKD qLaNltKD, Function2 function2, String str) {
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
        upiPluginUPILiteInteractor.n40GqHTQ("getLiteBalanceWithOB() -> balance -> " + str);
        if (str != null && str.length() != 0) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new Lx1jI(str, function2, null), 2, null);
            return Unit.INSTANCE;
        }
        upiPluginUPILiteInteractor.n40GqHTQ("getLiteBalanceWithOB() -> balance is null or empty");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new JQAVH(function2, oZuW0(upiPluginUPILiteInteractor, "balance is null or empty", XVd5q.eszJ2B0a.gbFHS2(), null, null, 12, null), null), 2, null);
        return Unit.INSTANCE;
    }

    public static final void k1RnCK1W(Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, final PaytmActivity paytmActivity, final CJRCommonNetworkCall.VerticalId verticalId, String str, DeviceIntegrityObserver deviceIntegrityObserver, long j10, final String str2, final LNd998w lNd998w, String str3, String str4, UpiLrnDetails upiLrnDetails, N1vNRFSd n1vNRFSd, Function4 function4) {
        net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.f4bPf(new net.one97.paytm.pluginupi.common.utils.JQAVH.LNd998w(paytmActivity, verticalId, str, deviceIntegrityObserver, "ARQC", qLLw0g, q1ORKN, j10, longRef.element, longRef2.element, longRef3.element, false, false, null, net.one97.paytm.pluginupi.common.utils.NUIvmoc.Pay, new Function5() { // from class: net.one97.paytm.pluginupi.lite.VX4rr
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return UpiPluginUPILiteInteractor.pIeOLUO0(paytmActivity, verticalId, str2, (String) obj, ((Long) obj2).longValue(), ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Boolean) obj5).booleanValue());
            }
        }, null, new Function2() { // from class: net.one97.paytm.pluginupi.lite.ZnYtB8l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return UpiPluginUPILiteInteractor.cNOKsX(lNd998w, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj, ((Boolean) obj2).booleanValue());
            }
        }), new XbU7b(longRef, longRef2, longRef3, paytmActivity, str2, str3, str4, verticalId, upiLrnDetails, n1vNRFSd, function4));
    }

    public static final void kuaYnerb(boolean z10) {
        oZ7qYn = z10;
        eszJ2B0a.n40GqHTQ("isUpiLiteSupported init from npci service done -> " + z10);
    }

    public static final void kwniG(final String str, final PaytmActivity paytmActivity, final UpiLrnDetails upiLrnDetails, final Function2 function2, final String str2, final String str3, final String str4, final boolean z10, final String str5, final String str6, final String str7) {
        net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst(zDWsfFRp, str, null, null, null, null, 60, null);
        eszJ2B0a.n40GqHTQ("starting UpiPluginSdkInteractor.getInstrumentForAccRefId");
        net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
        String accRefId = upiLrnDetails.getAccRefId();
        Intrinsics.checkNotNull(accRefId);
        gU39Hcg.yxejkub(paytmActivity, accRefId, aAnYcst, new Function1() { // from class: net.one97.paytm.pluginupi.lite.ROakya
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginUPILiteInteractor.eeGvX4e(function2, upiLrnDetails, str2, paytmActivity, str3, str7, str4, z10, str5, str6, str, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
            }
        });
    }

    public static final void lJEvO(Boolean bool, Context context, boolean z10, String str) {
        if (bool.booleanValue()) {
            m8rcW6(bool, context, str);
            String strUTIfLNK0 = net.one97.paytm.pluginupi.common.utils.VVpVRy.uTIfLNK0(context);
            nTsRtF9("AutoPay journey completed - success: " + z10 + ", journey: " + strUTIfLNK0);
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
            Intrinsics.checkNotNull(strUTIfLNK0);
            i8UtiT(upiPluginUPILiteInteractor, context, strUTIfLNK0, z10 ? "autopay_sync_success" : "autopay_sync_failure", "syncLiteSilently", null, null, 48, null);
            net.one97.paytm.pluginupi.common.utils.VVpVRy.oZ7qYn(context);
        }
    }

    public static final void lRish(Boolean bool, Context context, String str) {
        if (bool.booleanValue()) {
            net.one97.paytm.pluginupi.common.utils.VVpVRy.osx7Pl0E(context, "SYNC", str);
        }
    }

    public static final Unit leZeY(String str, Function2 function2, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (str2 != null) {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
            upiPluginUPILiteInteractor.n40GqHTQ("inside invokeCreateLrn() ->getIdentity() -> registerForUpiLite() -> xmlPayload is okay");
            boolean zZnIff = upiPluginUPILiteInteractor.znIff(str, str2);
            upiPluginUPILiteInteractor.n40GqHTQ("inside invokeCreateLrn() ->getIdentity() -> registerForUpiLite() -> npci=registerUpiLite()  status -> " + zZnIff + " ");
            function2.invoke(Boolean.valueOf(zZnIff), null);
        } else {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor2 = eszJ2B0a;
            upiPluginUPILiteInteractor2.n40GqHTQ("inside invokeCreateLrn() ->getIdentity() -> registerForUpiLite() -> xmlPayload is null");
            function2.invoke(Boolean.FALSE, upiPluginUPILiteInteractor2.bJd1xA("registerForUpiLite - xmlPayload is null", XVd5q.eszJ2B0a.ajI4U(), n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null));
        }
        return Unit.INSTANCE;
    }

    public static final void m8rcW6(Boolean bool, Context context, String str) {
        if (bool.booleanValue()) {
            net.one97.paytm.pluginupi.common.utils.VVpVRy.osx7Pl0E(context, "EAS", str);
        }
    }

    public static final p630uk.AAnYcst mO2eijT() {
        return Vj.MY3jR.rjljd6i(null, eszJ2B0a.yeAakhkZ());
    }

    public static final p083ck.RFQ3AA8 mnnFu() {
        return Vj.MY3jR.ivfTYNl();
    }

    public static final void nTsRtF9(String str) {
        eszJ2B0a.n40GqHTQ("syncLiteSilently() : " + str);
    }

    public static final void nZaGFW(final PaytmActivity paytmActivity, final String str, final Ref.LongRef longRef, final Ref.LongRef longRef2, final Ref.LongRef longRef3, final String str2, final String str3, final CJRCommonNetworkCall.VerticalId verticalId, final UpiLrnDetails upiLrnDetails, final N1vNRFSd n1vNRFSd) {
        paytmActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.lite.FtRxP0tp
            @Override // java.lang.Runnable
            public final void run() {
                UpiPluginUPILiteInteractor.rE2D9ww(paytmActivity, str, longRef, longRef2, longRef3, str2, str3, verticalId, upiLrnDetails, n1vNRFSd);
            }
        });
    }

    public static final void o8XBpFs(final String str, final Function2 function2, final UpiLrnDetails upiLrnDetails, final PaytmActivity paytmActivity, final String str2, final String str3, final CJRCommonNetworkCall.VerticalId verticalId, final String str4, final String str5, final String str6, final boolean z10, final String str7, final String str8, final int i10) {
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
        upiPluginUPILiteInteractor.n40GqHTQ("starting token api call");
        final LksRT6 lksRT6 = new LksRT6(i10, str, function2, upiLrnDetails, paytmActivity, str2, str3, verticalId, str4, str5, str6, z10, str7, str8);
        upiPluginUPILiteInteractor.zgyCN88q(str, new Function2() { // from class: net.one97.paytm.pluginupi.lite.KpPYc30
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return UpiPluginUPILiteInteractor.ouycaSm(i10, lksRT6, function2, upiLrnDetails, paytmActivity, str2, str3, str, verticalId, str4, str5, str6, z10, str7, str8, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
            }
        });
    }

    public static final void oFBLnx7(String str) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new MY3jR(str, null), 3, null);
    }

    public static final void oG3PNj(final String str, final LNd998w lNd998w, final PaytmActivity paytmActivity, final UpiLrnDetails upiLrnDetails, final String str2, final String str3, final CJRCommonNetworkCall.VerticalId verticalId, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final int i10) {
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
        upiPluginUPILiteInteractor.n40GqHTQ("starting token api call");
        final W7Cnq5 w7Cnq5 = new W7Cnq5(i10, str, lNd998w, paytmActivity, upiLrnDetails, str2, str3, verticalId, str4, str5, str6, str7, str8, str9);
        upiPluginUPILiteInteractor.zgyCN88q(str, new Function2() { // from class: net.one97.paytm.pluginupi.lite.Q5YIo
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return UpiPluginUPILiteInteractor.gGesuy64(i10, upiLrnDetails, paytmActivity, str2, str3, str, verticalId, w7Cnq5, lNd998w, str4, str5, str6, str7, str8, str9, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
            }
        });
    }

    public static /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd oZuW0(UpiPluginUPILiteInteractor upiPluginUPILiteInteractor, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        return upiPluginUPILiteInteractor.bJd1xA(str, str2, str3, str4);
    }

    public static final Unit ouycaSm(int i10, LksRT6 lksRT6, Function2 function2, UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, String str6, boolean z10, String str7, String str8, String str9, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd != null || str9 == null) {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
            upiPluginUPILiteInteractor.n40GqHTQ("token api call error -> " + n1vNRFSd + " | retryCount -> " + i10 + " ");
            if (!Intrinsics.areEqual(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, "1006") || i10 <= 0) {
                function2.invoke(null, n1vNRFSd);
            } else {
                upiPluginUPILiteInteractor.n40GqHTQ("starting device binding flow in token api call flow");
                uGNMI(upiLrnDetails, paytmActivity, str, str2, str3, verticalId, true, lksRT6);
            }
        } else {
            eszJ2B0a.n40GqHTQ("token api call -> success() -> startCLFlow()");
            kwniG(str2, paytmActivity, upiLrnDetails, function2, str4, str5, str6, z10, str7, str8, str9);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void pGHyP(UpiPluginUPILiteInteractor upiPluginUPILiteInteractor, String str, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = zDWsfFRp;
        }
        upiPluginUPILiteInteractor.rCZ0V(str, function2);
    }

    public static final Unit pIeOLUO0(PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, long j10, long j11, long j12, boolean z10) {
        if (str2 != null) {
            p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, verticalId.value, "security_info", CollectionsKt.arrayListOf(str2, j10 == 0 ? "-1" : net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10), j11 == 0 ? "-1" : net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11), j12 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j12) : "-1"), null, "arqc_interface", verticalId.value);
        }
        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str, z10 ? p688wj.N1vNRFSd.SUCCESS : p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(j10), Long.valueOf(j11), Long.valueOf(j12), "security_info");
        }
        return Unit.INSTANCE;
    }

    public static final net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd pRC4y() {
        return Vj.MY3jR.eLbhX59K();
    }

    public static final p539rk.W7Cnq5 pYrsb() {
        return Vj.MY3jR.aXYSYCVY(null, null);
    }

    public static final void pv6OM(PaytmActivity paytmActivity, String str, String str2, String str3, String str4, String str5, UpiLrnDetails upiLrnDetails, String str6, LNd998w lNd998w, String str7, CJRCommonNetworkCall.VerticalId verticalId, String str8, String str9) {
        net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
        String accRefId = upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null;
        Intrinsics.checkNotNull(accRefId);
        String lrn = upiLrnDetails.getLrn();
        Intrinsics.checkNotNull(lrn);
        Intent intentAXYSYCVY = w7Cnq5.aXYSYCVY(paytmActivity, str, str2, str3, str4, str5, accRefId, lrn, eszJ2B0a.pfHToxF(paytmActivity, upiLrnDetails, str6, lNd998w, str7, verticalId.name()), CollectionsKt.arrayListOf(str8), CollectionsKt.arrayListOf(str9), upiLrnDetails.getUpiCredsAllowed(), str6);
        if (intentAXYSYCVY != null) {
            paytmActivity.startActivity(intentAXYSYCVY);
        }
    }

    public static final Unit pwNLHN6(final Function2 function2, final UpiLrnDetails upiLrnDetails, boolean z10, String str) {
        Context applicationContext;
        String strIQPti = str;
        if (z10) {
            pGHyP(eszJ2B0a, null, new Function2() { // from class: net.one97.paytm.pluginupi.lite.ZQB7k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiPluginUPILiteInteractor.h50zL1N(function2, upiLrnDetails, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            }, 1, null);
            return Unit.INSTANCE;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null && (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) != null) {
            i8UtiT(eszJ2B0a, applicationContext, "getIdentity() : device not binded => " + strIQPti, XVd5q.eszJ2B0a.k1RnCK1W(), null, null, null, 56, null);
        }
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
        if (strIQPti == null) {
            strIQPti = XVd5q.eszJ2B0a.iQPti();
        }
        function2.invoke(null, oZuW0(upiPluginUPILiteInteractor, strIQPti, "1006", null, null, 12, null));
        return Unit.INSTANCE;
    }

    public static final void q621agW(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(z10));
    }

    public static /* synthetic */ void r1Qlf(UpiPluginUPILiteInteractor upiPluginUPILiteInteractor, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, Function4 function4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            n1vNRFSd = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        upiPluginUPILiteInteractor.k3b39g5(str, n1vNRFSd, z10, function4);
    }

    public static final void rE2D9ww(PaytmActivity paytmActivity, String str, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, UpiLrnDetails upiLrnDetails, N1vNRFSd n1vNRFSd) {
        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str, p688wj.N1vNRFSd.SUCCESS, null, null, Long.valueOf(longRef.element), Long.valueOf(longRef2.element), Long.valueOf(longRef3.element), "security_info");
        }
        UpiPluginAuthHelper.eszJ2B0a.z3luKc(paytmActivity, str2, str3, (400 & 8) != 0 ? null : str, (400 & 16) != 0 ? false : false, (400 & 32) != 0, (400 & 64) != 0 ? false : false, (400 & 128) != 0 ? null : null, (400 & 256) != 0 ? null : null, (400 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : verticalId, (400 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null, n1vNRFSd);
    }

    public static final void rGuJugJ(String str) {
        eszJ2B0a.n40GqHTQ("syncLiteRemotelyWithRetry() : " + str);
    }

    public static final Unit rOicYIrx(UpiPluginAuthHelper.MY3jR mY3jR, Context context, boolean z10, String str) {
        if (str == null || str.length() == 0) {
            mY3jR.fail(UpiPluginAuthHelper.eszJ2B0a.gA0EO());
            return Unit.INSTANCE;
        }
        UpiPluginAuthHelper.eszJ2B0a.z3luKc(context instanceof PaytmActivity ? (PaytmActivity) context : null, str, ivfTYNl, (400 & 8) != 0 ? null : zDWsfFRp, (400 & 16) != 0 ? false : false, (400 & 32) != 0, (400 & 64) != 0 ? false : z10, (400 & 128) != 0 ? null : null, (400 & 256) != 0 ? null : null, (400 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : null, (400 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : null, mY3jR);
        return Unit.INSTANCE;
    }

    public static final void rxiMtKDl(String str, CJRCommonNetworkCall.VerticalId verticalId, final kotlinx.coroutines.QLaNltKD qLaNltKD, final Function2 function2) {
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
        String value = verticalId.value;
        Intrinsics.checkNotNullExpressionValue(value, "value");
        upiPluginUPILiteInteractor.fDw2PHn(str, value, qLaNltKD, new Function1() { // from class: net.one97.paytm.pluginupi.lite.IJQvNt
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginUPILiteInteractor.jQ1un5PA(qLaNltKD, function2, (String) obj);
            }
        });
    }

    public static final Unit sgCXktTD(String str, PaytmActivity paytmActivity, String str2, CJRCommonNetworkCall.VerticalId verticalId, LNd998w lNd998w, String str3, String str4, String str5, String str6, UpiLrnDetails upiLrnDetails, String str7, String str8, String str9, String str10, String str11) {
        String strOsx7Pl0E = net.one97.paytm.pluginupi.common.utils.ZTkvew3.osx7Pl0E(net.one97.paytm.pluginupi.common.utils.VVpVRy.uYRSwDm(str11));
        Double doubleOrNull = strOsx7Pl0E != null ? StringsKt.toDoubleOrNull(strOsx7Pl0E) : null;
        Double doubleOrNull2 = StringsKt.toDoubleOrNull(str);
        uYRSwDm = doubleOrNull;
        if (doubleOrNull == null || doubleOrNull2 == null || doubleOrNull.doubleValue() >= doubleOrNull2.doubleValue()) {
            pv6OM(paytmActivity, str3, str, str4, str5, str6, upiLrnDetails, str7, lNd998w, str8, verticalId, str9, str10);
        } else {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
            i8UtiT(upiPluginUPILiteInteractor, paytmActivity, "GetARQC() - liteBalance is less than ARQC amount", "error_lite_txn", str2, verticalId, null, 32, null);
            String string = paytmActivity.getString(p363lp.GU39Hcg.upi_plugin_lite_balance_is_less);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            p083ck.MY3jR.aXYSYCVY(lNd998w, oZuW0(upiPluginUPILiteInteractor, string, XVd5q.eszJ2B0a.e13FQ6(), null, null, 12, null), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit tF6en9aP(final Function2 function2, UpiLrnDetails upiLrnDetails, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (str != null) {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
            upiPluginUPILiteInteractor.n40GqHTQ("inside invokeCreateLrn() identity is found");
            final String accRefId = upiLrnDetails.getAccRefId();
            if (accRefId != null) {
                upiPluginUPILiteInteractor.n40GqHTQ("inside invokeCreateLrn() ->getIdentity() -> registerForUpiLite()");
                upiPluginUPILiteInteractor.bbHLTg0(str, accRefId, new Function2() { // from class: net.one97.paytm.pluginupi.lite.CPitRVD
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpiPluginUPILiteInteractor.leZeY(accRefId, function2, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor2 = eszJ2B0a;
        upiPluginUPILiteInteractor2.n40GqHTQ("inside invokeCreateLrn() identity is null");
        upiPluginUPILiteInteractor2.n40GqHTQ("inside invokeCreateLrn() " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null));
        function2.invoke(Boolean.FALSE, n1vNRFSd);
        return Unit.INSTANCE;
    }

    public static final Unit u4hrVG5i(LNd998w lNd998w, PaytmActivity paytmActivity, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, CJRCommonNetworkCall.VerticalId verticalId, String str, DeviceIntegrityObserver deviceIntegrityObserver, long j10, String str2, String str3, String str4, UpiLrnDetails upiLrnDetails, N1vNRFSd n1vNRFSd, Function4 function4, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
            if (UpiGTMLoader.pv6OM().lxTJQA()) {
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = eszJ2B0a;
                String string = paytmActivity.getString(p363lp.GU39Hcg.upi_lite_arqc_failed_to_bind_lite);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                XVd5q xVd5q = XVd5q.eszJ2B0a;
                p083ck.MY3jR.aXYSYCVY(lNd998w, upiPluginUPILiteInteractor.bJd1xA(string, xVd5q.ajI4U(), xVd5q.rE2D9ww(), ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) it2).eLbhX59K()).getmErrorCode()), false, 2, null);
            } else {
                k1RnCK1W(longRef, longRef2, longRef3, paytmActivity, verticalId, str, deviceIntegrityObserver, j10, str2, lNd998w, str3, str4, upiLrnDetails, n1vNRFSd, function4);
            }
        }
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            k1RnCK1W(longRef, longRef2, longRef3, paytmActivity, verticalId, str, deviceIntegrityObserver, j10, str2, lNd998w, str3, str4, upiLrnDetails, n1vNRFSd, function4);
        }
        return Unit.INSTANCE;
    }

    public static final void uGNMI(UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, UpiPluginAuthHelper.MY3jR mY3jR) {
        UpiPluginAuthHelper.eszJ2B0a.z3luKc(paytmActivity, str, str2, (400 & 8) != 0 ? null : str3, (400 & 16) != 0 ? false : false, (400 & 32) != 0 ? true : !z10, (400 & 64) != 0 ? false : z10, (400 & 128) != 0 ? null : null, (400 & 256) != 0 ? null : null, (400 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : verticalId, (400 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : upiLrnDetails.getAccRefId(), mY3jR);
    }

    public static final Unit vBYu1(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(z10));
        return Unit.INSTANCE;
    }

    public static final void vtWRdB6(String str, final Context context, final boolean z10, final UpiPluginAuthHelper.MY3jR mY3jR) {
        UpiPluginAuthHelper.eszJ2B0a.nyeBEo(str, new Function1() { // from class: net.one97.paytm.pluginupi.lite.AL02fFI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginUPILiteInteractor.rOicYIrx(mY3jR, context, z10, (String) obj);
            }
        });
    }

    public static final Unit xAepMXB(Function2 function2, String str, UpiLrnDetails upiLrnDetails, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        Context applicationContext;
        if (n1vNRFSd != null || str2 == null) {
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            if (rfq3aa8Osx7Pl0E != null && (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) != null) {
                i8UtiT(eszJ2B0a, applicationContext, "getIdentity() : fetchToken failed => errorCode: " + (n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null) + ", message: " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null), XVd5q.eszJ2B0a.k1RnCK1W(), null, null, null, 56, null);
            }
            function2.invoke(null, n1vNRFSd);
        } else {
            eszJ2B0a.tV9jQB5(str, str2, upiLrnDetails, function2);
        }
        return Unit.INSTANCE;
    }

    public static final Unit yRR2N(Function2 function2, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        function2.invoke(Boolean.valueOf(z10), n1vNRFSd);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void zqwV0(String str, Function2 function2, UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, String str6, boolean z10, String str7, String str8, int i10, int i11, Object obj) {
        o8XBpFs(str, function2, upiLrnDetails, paytmActivity, str2, str3, verticalId, str4, str5, str6, z10, str7, str8, (i11 & 8192) != 0 ? 1 : i10);
    }

    public final void ahxwvx7(boolean z10) {
        if (!z10) {
            try {
                if (((Number) mTWLV.getFirst()).intValue() > 1 || ((Number) mTWLV.getSecond()).intValue() > 1) {
                    net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
                    Xj.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K();
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
                    Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
                    Context applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext);
                    aAnYcstELbhX59K.f4bPf(applicationContext, "lite_register", "upiLite", "lite_register", "Lite_register_failed = identifier_count = " + mTWLV.getFirst() + " | xml_payload_count " + mTWLV.getSecond(), "TPAP_MONEYTRANSFER", null);
                }
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.O0DWnU.eLbhX59K("CL_LIB", "updateLiteRegisterCount failed: " + e10.getMessage(), e10);
                return;
            }
        }
        mTWLV = new Pair(0, 0);
    }

    public final void asrpyB(final PaytmActivity activityContext, final String txnId, String amount, final UpiLrnDetails upiLrnDetails, String payeeVpa, String payeeName, String payerVpa, String txnType, final String pspName, final CJRCommonNetworkCall.VerticalId verticalId, final String flow, final String screenName, final DeviceIntegrityObserver deviceIntegrityObserver, final Function4 callback) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        yeAakhkZ().hOK23P5(activityContext);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        final Ref.LongRef longRef3 = new Ref.LongRef();
        yxejkub = null;
        if (Zj.MY3jR.eszJ2B0a.eszJ2B0a(Zj.MY3jR.EnumC0261MY3jR.SKIP_MPIN)) {
            callback.invoke("mockedARQC", null, Boolean.FALSE, null);
            return;
        }
        Boolean boolWtGiK9b = net.one97.paytm.pluginupi.common.utils.VVpVRy.wtGiK9b(activityContext);
        if (boolWtGiK9b.booleanValue()) {
            net.one97.paytm.pluginupi.common.utils.VVpVRy.ivfTYNl(activityContext, "arqc called");
        }
        if (bsO5Vo && !eS7gMnr()) {
            i8UtiT(this, activityContext, "ARQC - Duplicate callback - request found sending error", "error_lite_txn", screenName, verticalId, null, 32, null);
            String string = activityContext.getString(p363lp.GU39Hcg.upi_lite_duplicate_arqc_request_error_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            r1Qlf(this, null, oZuW0(this, string, XVd5q.eszJ2B0a.zlPyDfl(), null, null, 12, null), false, callback, 5, null);
            return;
        }
        vY04b(activityContext, "ARQC - txnId: " + txnId + " \n amount: " + amount + " \n lrn: " + upiLrnDetails + " \n payeeVpa: " + payeeVpa + " \n payeeName: " + payeeName + " \n payerVpa: " + payerVpa + " \n txnType : " + txnType, "error_lite_txn", screenName, verticalId, k85yoboL(pjLCAo(), tLvuDX9()));
        Pair pairQTUhfZ = qTUhfZ(activityContext, upiLrnDetails);
        boolean zBooleanValue = ((Boolean) pairQTUhfZ.component1()).booleanValue();
        String str = (String) pairQTUhfZ.component2();
        if (zBooleanValue) {
            final LNd998w lNd998w = new LNd998w(activityContext, screenName, verticalId, boolWtGiK9b, callback, upiLrnDetails, payerVpa, txnId, amount, payeeVpa, payeeName, txnType, pspName, flow, deviceIntegrityObserver);
            final N1vNRFSd n1vNRFSd = new N1vNRFSd(upiLrnDetails, activityContext, screenName, verticalId, lNd998w, pspName, flow, amount, payeeVpa, payerVpa, payeeName, txnId, txnType);
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.rtsRj(activityContext, null, new Function1() { // from class: net.one97.paytm.pluginupi.lite.FjjWA4N
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPluginUPILiteInteractor.u4hrVG5i(lNd998w, activityContext, longRef, longRef2, longRef3, verticalId, txnId, deviceIntegrityObserver, jCurrentTimeMillis, screenName, pspName, flow, upiLrnDetails, n1vNRFSd, callback, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                }
            });
        } else {
            n40GqHTQ("ARQC Data validation failed - error in data field " + str);
            r1Qlf(this, null, oZuW0(this, str, XVd5q.eszJ2B0a.qCP0O(), null, null, 12, null), false, callback, 5, null);
        }
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd bJd1xA(String str, String str2, String str3, String str4) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(str);
        n1vNRFSd.setmErrorCode(str2);
        n1vNRFSd.setValue(str4);
        n1vNRFSd.setUniqueReference(str3);
        return n1vNRFSd;
    }

    public final String bYzRfh(String str) {
        if (str != null) {
            if ((!StringsKt.isBlank(str) ? str : null) != null) {
                return eszJ2B0a.yeAakhkZ().oyaOvpOs(str);
            }
        }
        return null;
    }

    public final void bbHLTg0(String identity, String accRef, Function2 callback) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Pair pair = mTWLV;
        mTWLV = Pair.copy$default(pair, null, Integer.valueOf(((Number) pair.getSecond()).intValue() + 1), 1, null);
        nCkWf().oZ7qYn("IDENTITY", accRef, identity, new U080F(callback), aXYSYCVY);
    }

    public final void cSo0B(String accRef, String vpa, String bankName, Function2 result) {
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(result, "result");
        rD35B(new UpiLrnDetails(null, null, accRef, vpa, null, null, null, bankName, null, null, null, 1907, null), result);
    }

    public final boolean dSqtT() {
        return UpiGTMLoader.pv6OM().fRUMnd();
    }

    public final Object e0iijGfH(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new VVpVRy(str, null), continuation);
    }

    public final void e13FQ6() {
        qLLw0g.clear();
        q1ORKN.clear();
    }

    public final void eGN7m5(PaytmActivity paytmActivity, String txnId, String amount, UpiLrnDetails lrnBlock, String payerVpa, String payeeName, boolean z10, String logoUrl, String pspName, CJRCommonNetworkCall.VerticalId verticalId, String flowName, String screenName, String str, Function2 callback) {
        Intrinsics.checkNotNullParameter(paytmActivity, "paytmActivity");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(lrnBlock, "lrnBlock");
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(logoUrl, "logoUrl");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        yeAakhkZ().hOK23P5(paytmActivity);
        n40GqHTQ("inside topUpLite() in upi lite interactor");
        String strOsx7Pl0E = net.one97.paytm.pluginupi.common.utils.ZTkvew3.osx7Pl0E(net.one97.paytm.pluginupi.common.utils.VVpVRy.uYRSwDm(amount));
        if (strOsx7Pl0E != null && strOsx7Pl0E.length() != 0) {
            Pair pairAJzbOa5L = aJzbOa5L(this, lrnBlock, false, false, false, false, 30, null);
            boolean zBooleanValue = ((Boolean) pairAJzbOa5L.component1()).booleanValue();
            String str2 = (String) pairAJzbOa5L.component2();
            if (zBooleanValue) {
                uGNMI(lrnBlock, paytmActivity, pspName, flowName, screenName, verticalId, false, new H8UuVVi(screenName, callback, lrnBlock, paytmActivity, pspName, flowName, verticalId, txnId, strOsx7Pl0E, str, z10, payeeName, logoUrl));
                return;
            }
            callback.invoke(null, oZuW0(this, str2 + " validation issue", XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
            return;
        }
        i8UtiT(this, paytmActivity, "formatted amount is null or empty - original : " + amount + " | formatted : " + strOsx7Pl0E, "error_lite_txn", screenName, verticalId, null, 32, null);
        callback.invoke(null, oZuW0(this, "formatted amount is null or empty - original : " + amount + " | formatted : " + strOsx7Pl0E, XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
    }

    public final boolean eS7gMnr() {
        return (sMxPLer + ((long) UpiGTMLoader.pv6OM().bsO5Vo())) - System.currentTimeMillis() > 0;
    }

    public final void elpzZmY(PaytmActivity activity, String accRef, String pspName, CJRCommonNetworkCall.VerticalId verticalId, String flow, String screenName, kotlinx.coroutines.QLaNltKD coroutineScope, Function2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        yeAakhkZ().hOK23P5(activity);
        UpiPluginAuthHelper.eszJ2B0a.z3luKc(activity, pspName, flow, (400 & 8) != 0 ? null : screenName, (400 & 16) != 0 ? false : false, (400 & 32) != 0, (400 & 64) != 0 ? false : false, (400 & 128) != 0 ? null : null, (400 & 256) != 0 ? null : null, (400 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : verticalId, (400 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : null, new HicDZW(accRef, activity, verticalId, coroutineScope, callback));
    }

    public final void fDw2PHn(String str, String vertical, kotlinx.coroutines.QLaNltKD coroutineScope, Function1 callback) {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(coroutineScope, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Bv3FS(str, callback, null), 2, null);
    }

    public final p083ck.RFQ3AA8 fJF5ikJ() {
        Object value = eTQUrp.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (p083ck.RFQ3AA8) value;
    }

    public final void fxjjp3L(String str, String str2) {
        oyaOvpOs = str;
        n84TFkA9 = str2;
    }

    public final String g6RGH0() {
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        Context applicationContext = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null;
        if (applicationContext == null || !net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(applicationContext, "arqc_locale")) {
            String strBsO5Vo = net.one97.paytm.pluginupi.common.utils.ZTkvew3.bsO5Vo(null);
            Intrinsics.checkNotNullExpressionValue(strBsO5Vo, "getCurrentDateAndTimeForUPILiteISTFormat(...)");
            return strBsO5Vo;
        }
        String strSMxPLer = net.one97.paytm.pluginupi.common.utils.ZTkvew3.sMxPLer(null);
        Intrinsics.checkNotNullExpressionValue(strSMxPLer, "getCurrentDateAndTimeFor…eISTFormatWithLocale(...)");
        return strSMxPLer;
    }

    public final void gUh8W(Context context, String accRef, String arpc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(arpc, "arpc");
        if (!dSqtT()) {
            rJZoEBN(context, accRef, arpc);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(rtsRj, null, null, new Jg4Z0Io9(context, accRef, arpc, null), 3, null);
    }

    public final Double hFmLjv() {
        return uYRSwDm;
    }

    public final void hOufK(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Boolean boolWtGiK9b = net.one97.paytm.pluginupi.common.utils.VVpVRy.wtGiK9b(activity);
        nTsRtF9("starting syncLiteSilently from " + activity.getClass().getName() + ", isAutoPayRequested: " + boolWtGiK9b);
        m8rcW6(boolWtGiK9b, activity, "Sync_Silently_Called");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new AXWzg4r(activity, boolWtGiK9b, null), 3, null);
    }

    public final void hdY4U1I(String str, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str == null || StringsKt.isBlank(str)) {
            callback.invoke(Boolean.FALSE);
        } else {
            yeAakhkZ().gA0EO(str, new rk.W7Cnq5.LNd998w() { // from class: net.one97.paytm.pluginupi.lite.ZIAa4n
                @Override // rk.W7Cnq5.LNd998w
                public final void eszJ2B0a(boolean z10) {
                    UpiPluginUPILiteInteractor.q621agW(callback, z10);
                }
            });
        }
    }

    public final void hykDcAq(String accRef, final Function1 callback) {
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(callback, "callback");
        hdY4U1I(accRef, new Function1() { // from class: net.one97.paytm.pluginupi.lite.TPlO3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginUPILiteInteractor.vBYu1(callback, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void iQJlO(final UpiLrnDetails lrnDetails, final Function2 callback) {
        Intrinsics.checkNotNullParameter(lrnDetails, "lrnDetails");
        Intrinsics.checkNotNullParameter(callback, "callback");
        n40GqHTQ("inside invokeCreateLrn() ");
        Pair pairAJzbOa5L = aJzbOa5L(this, lrnDetails, false, false, false, false, 30, null);
        boolean zBooleanValue = ((Boolean) pairAJzbOa5L.component1()).booleanValue();
        String str = (String) pairAJzbOa5L.component2();
        if (!zBooleanValue) {
            n40GqHTQ("inside invokeCreateLrn() invalid lrn data ");
            callback.invoke(Boolean.FALSE, oZuW0(this, "invalid data of field " + str, XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
            return;
        }
        if (Intrinsics.areEqual(lrnDetails.getStatus(), "ACTIVE")) {
            n40GqHTQ("profile data is valid  - getIdentity ");
            rD35B(lrnDetails, new Function2() { // from class: net.one97.paytm.pluginupi.lite.PNhZ1c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiPluginUPILiteInteractor.tF6en9aP(callback, lrnDetails, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
            return;
        }
        n40GqHTQ("inside invokeCreateLrn() invalid lrn status ");
        callback.invoke(Boolean.FALSE, oZuW0(this, "incorrect lrn status " + lrnDetails.getStatus(), XVd5q.eszJ2B0a.ajI4U(), null, null, 12, null));
    }

    public final void iQPti(List list, Function2 function2) {
        String str;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                str = null;
                break;
            }
            net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) it2.next();
            if (StringsKt.equals("IDENTITY", gyx10a.getSubtype(), true)) {
                str = gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String();
                break;
            }
        }
        if (str == null) {
            function2.invoke(null, bJd1xA("Not able to fetch credentials", XVd5q.eszJ2B0a.ajI4U(), "INT_IDENTITY", "IDENTITY_PARSE_ERROR"));
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, "identity->failure");
            return;
        }
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, "identity->found :: " + str);
        function2.invoke(str, null);
    }

    public final net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd ixFdeR() {
        return (net.one97.paytm.pluginupi.common.repository.local.N1vNRFSd) eImdmIyv.getValue();
    }

    public final void jAMNa31d(String accRef, final Function1 callback) {
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(callback, "callback");
        yeAakhkZ().wtGiK9b(accRef, new rk.W7Cnq5.LNd998w() { // from class: net.one97.paytm.pluginupi.lite.Db8eU7XV
            @Override // rk.W7Cnq5.LNd998w
            public final void eszJ2B0a(boolean z10) {
                UpiPluginUPILiteInteractor.iH2Sq1o7(callback, z10);
            }
        });
    }

    public final boolean jcL6PiUV(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return false;
        }
        boolean zGOqrBax = yeAakhkZ().gOqrBax(str);
        if (zGOqrBax) {
            net.one97.paytm.pluginupi.common.utils.VVpVRy.rrOpSI(context, Boolean.TRUE);
            net.one97.paytm.pluginupi.common.utils.VVpVRy.m7KrVcu(context, null);
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            zPJpxWz = false;
        }
        return zGOqrBax;
    }

    public final void jwHWK(Function1 function1) {
        ixFdeR().mK94T(new GU39Hcg(function1));
    }

    public final void k3b39g5(String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, Function4 function4) {
        function4.invoke(str, n1vNRFSd, Boolean.valueOf(z10), yRhi0ouT());
    }

    public final String k85yoboL(String str, boolean z10) {
        if (str == null || StringsKt.isBlank(str)) {
            str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        return "isLiteKeysExpired -> " + z10 + " | lastTimeStampSaved -> " + str;
    }

    public final void kHUok5hr() {
        uYRSwDm = null;
    }

    public final Object kYt7w(Context context, String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(jAM6dcNA, new XR9Xco(context, str, str2, null), continuation);
    }

    public final boolean ksKCnVS(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return yeAakhkZ().jdF33N(str);
    }

    public final void lAA5v0F(Context activity, kotlinx.coroutines.QLaNltKD coroutineScope, Function2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(coroutineScope, null, null, new Gyx10a(activity, callback, coroutineScope, null), 3, null);
    }

    public final void lLajV96G(int i10, Context context, String accRef, String lrn, String str, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Boolean boolWtGiK9b = net.one97.paytm.pluginupi.common.utils.VVpVRy.wtGiK9b(context);
        rGuJugJ("starting from " + context.getClass().getName() + ", isAutoPayRequested: " + boolWtGiK9b);
        lRish(boolWtGiK9b, context, "Sync_Remotely_Called");
        vtWRdB6(accRef, context, false, new NUIvmoc(boolWtGiK9b, context, callback, accRef, lrn, str, i10));
    }

    public final Pair mbqfW(UpiLrnDetails upiLrnDetails, boolean z10, boolean z11, boolean z12, boolean z13) {
        String lrn;
        String vpa;
        String accRefId;
        if (upiLrnDetails == null) {
            return TuplesKt.to(Boolean.FALSE, "lrnblock is null");
        }
        if (z10 && ((accRefId = upiLrnDetails.getAccRefId()) == null || accRefId.length() == 0)) {
            return TuplesKt.to(Boolean.FALSE, p524r4.HicDZW.KEY_ACC_REF_ID);
        }
        if (z11 && ((vpa = upiLrnDetails.getVpa()) == null || vpa.length() == 0)) {
            return TuplesKt.to(Boolean.FALSE, "vpa");
        }
        if (z12 && ((lrn = upiLrnDetails.getLrn()) == null || lrn.length() == 0)) {
            return TuplesKt.to(Boolean.FALSE, PayUtility.LRN);
        }
        return (!z13 || pCNha(upiLrnDetails)) ? TuplesKt.to(Boolean.TRUE, null) : TuplesKt.to(Boolean.FALSE, "credBlock");
    }

    public final void mdZSo(Context context, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        n40GqHTQ("UpiPluginUPILiteInteractor -> isUserRegistered called");
        if (!net.one97.paytm.pluginupi.common.utils.VVpVRy.fk0tr(context).booleanValue()) {
            net.one97.paytm.pluginupi.common.repository.MY3jR.zPJpxWz(o2Yc6s8(), new SFMiYa(callback), aXYSYCVY, zDWsfFRp, null, 8, null);
        } else {
            n40GqHTQ("user is already registered");
            callback.invoke(Boolean.TRUE, null);
        }
    }

    public final void n40GqHTQ(String str) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, Thread.currentThread().getName() + " -> " + str);
    }

    public final p630uk.AAnYcst nCkWf() {
        return (p630uk.AAnYcst) mK94T.getValue();
    }

    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd o2Yc6s8() {
        return (net.one97.paytm.pluginupi.common.repository.N1vNRFSd) c1pvtY.getValue();
    }

    public final boolean owktvLvb(String accRef) {
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        return yeAakhkZ().nyeBEo(accRef);
    }

    public final void p5ixf7A(String str) {
        try {
            Iterator it2 = uTIfLNK0.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                ((Function1) it2.next()).invoke(str);
            }
            uTIfLNK0.clear();
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Xj.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K();
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
            Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
            Context applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            aAnYcstELbhX59K.f4bPf(applicationContext, "lite_balance_callback", "upiLite", "lite_balance", e10.getMessage(), "TPAP_MONEYTRANSFER", null);
        }
    }

    public final boolean pCNha(UpiLrnDetails upiLrnDetails) {
        String credsAllowedSubtype;
        String credsAllowedDType;
        String credsAllowedDLength;
        Iterator<UpiCredsAllowed> it2 = upiLrnDetails.getUpiCredsAllowed().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            UpiCredsAllowed next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            UpiCredsAllowed upiCredsAllowed = next;
            String credsAllowedType = upiCredsAllowed.getCredsAllowedType();
            if (credsAllowedType == null || credsAllowedType.length() == 0 || (credsAllowedSubtype = upiCredsAllowed.getCredsAllowedSubtype()) == null || credsAllowedSubtype.length() == 0 || (credsAllowedDType = upiCredsAllowed.getCredsAllowedDType()) == null || credsAllowedDType.length() == 0 || (credsAllowedDLength = upiCredsAllowed.getCredsAllowedDLength()) == null || credsAllowedDLength.length() == 0) {
                return false;
            }
        }
        return true;
    }

    public final void pe41HzYS(Activity activity, final Function2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        yeAakhkZ().hOK23P5(activity);
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.oyaOvpOs(activity, new net.one97.paytm.pluginupi.AAnYcst(zDWsfFRp, ivfTYNl, null, null, null, null, 60, null), new Function1() { // from class: net.one97.paytm.pluginupi.lite.B7egvu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginUPILiteInteractor.iqeJCB(callback, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
            }
        });
    }

    public final CLRemoteResultReceiver pfHToxF(final Activity activityContext, final UpiLrnDetails lrnBlock, final String timestamp, final p083ck.MY3jR arqcCallback, final String flow, final String verticalId) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(lrnBlock, "lrnBlock");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(arqcCallback, "arqcCallback");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        final Handler handler = new Handler(Looper.getMainLooper());
        return new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor$getCLRemoteResultReceiverForARQC$1

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ UpiLrnDetails $lrnBlock;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(UpiLrnDetails upiLrnDetails, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$lrnBlock = upiLrnDetails;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.$lrnBlock, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                        String accRefId = this.$lrnBlock.getAccRefId();
                        this.label = 1;
                        obj = upiPluginUPILiteInteractor.e0iijGfH(accRefId, "TPAP_MONEYTRANSFER", this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Pair pairSVizei = UpiUtilsKT.eszJ2B0a.sVizei((String) obj);
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E != null) {
                        rfq3aa8Osx7Pl0E.z3luKc("Lite Balance Updated", "upi_lite", "Lite_balance_fetched_success", pairSVizei != null ? (String) pairSVizei.getFirst() : null, pairSVizei != null ? (String) pairSVizei.getSecond() : null);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) {
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                super.onReceiveResult(resultCode, resultData);
                String string = resultData.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
                if (string != null && string.length() != 0) {
                    String string2 = resultData.getString("errorCode");
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                    UpiPluginUPILiteInteractor.i8UtiT(upiPluginUPILiteInteractor, activityContext, "ARQC Error Msg -" + string + " | errorCode - " + string2, "error_lite_txn", null, null, null, 56, null);
                    p083ck.MY3jR.aXYSYCVY(arqcCallback, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor, string, string, null, null, 12, null), false, 2, null);
                    net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E != null) {
                        Xj.RFQ3AA8.d3penA(rfq3aa8Osx7Pl0E, "Lite Balance Updated", "upi_lite", "Lite_balance_fetched_failed", null, null, new String[]{string}, 24, null);
                    }
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2 = mY3jR.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E2 != null) {
                        Xj.RFQ3AA8.d3penA(rfq3aa8Osx7Pl0E2, "CL Error", flow, "arqc_aborted", verticalId, null, new String[]{string, string2}, 16, null);
                        return;
                    }
                    return;
                }
                String str = (String) net.one97.paytm.pluginupi.common.network.XbU7b.eszJ2B0a.mTWLV(resultData, timestamp).getSecond();
                if (str == null || str.length() == 0) {
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor2 = UpiPluginUPILiteInteractor.eszJ2B0a;
                    UpiPluginUPILiteInteractor.i8UtiT(upiPluginUPILiteInteractor2, activityContext, "ARQC - CLRemoteResultReceiver -> CL lib provided -> arqc is null or empty", "error_lite_txn", null, null, null, 56, null);
                    p083ck.MY3jR mY3jR2 = arqcCallback;
                    String string3 = activityContext.getString(p363lp.GU39Hcg.upi_plugin_arqc_is_null);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    p083ck.MY3jR.aXYSYCVY(mY3jR2, UpiPluginUPILiteInteractor.oZuW0(upiPluginUPILiteInteractor2, string3, XVd5q.eszJ2B0a.zgyCN88q(), null, null, 12, null), false, 2, null);
                    return;
                }
                net.one97.paytm.pluginupi.common.utils.VVpVRy.rrOpSI(activityContext, Boolean.TRUE);
                UpiPluginUPILiteInteractor.i8UtiT(UpiPluginUPILiteInteractor.eszJ2B0a, activityContext, "ARQC - CLRemoteResultReceiver - arqc generated with timestamp -> " + timestamp, "error_lite_txn", null, null, null, 56, null);
                arqcCallback.onSuccess(str);
                net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.osx7Pl0E("arqc");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new MY3jR(lrnBlock, null), 3, null);
            }
        });
    }

    public final String pjLCAo() {
        Context applicationContext;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null) {
            return null;
        }
        return net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext).bsO5Vo("upi_lite_keys_timestamp", "", false);
    }

    public final void qCP0O() {
        yxejkub = null;
        net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.wtGiK9b();
    }

    public final Pair qTUhfZ(Activity activity, UpiLrnDetails upiLrnDetails) {
        if (upiLrnDetails == null) {
            i8UtiT(this, activity, "ARQC - lrn block is null", null, null, null, null, 60, null);
            return TuplesKt.to(Boolean.FALSE, activity.getString(p363lp.GU39Hcg.upi_plugin_lrn_block_is_null));
        }
        if (upiLrnDetails.getAccRefId() != null && upiLrnDetails.getLrn() != null) {
            if (pCNha(upiLrnDetails)) {
                return TuplesKt.to(Boolean.TRUE, "");
            }
            i8UtiT(this, activity, "ARQC - Cred block validation failed", null, null, null, null, 60, null);
            return TuplesKt.to(Boolean.FALSE, activity.getString(p363lp.GU39Hcg.upi_plugin_cred_block_is_invalid));
        }
        i8UtiT(this, activity, "ARQC - Cannot be null : accref : " + upiLrnDetails.getAccRefId() + " | lrn :" + upiLrnDetails.getLrn(), null, null, null, null, 60, null);
        return TuplesKt.to(Boolean.FALSE, activity.getString(p363lp.GU39Hcg.upi_plugin_lrn_block_accref_or_lrn_null));
    }

    public final String r5PETn(String str) {
        if (str != null) {
            XVd5q.AAnYcst aAnYcst = XVd5q.AAnYcst.eszJ2B0a;
            if (Intrinsics.areEqual(str, aAnYcst.uYRSwDm())) {
                return aAnYcst.q1ORKN();
            }
        }
        return str == null ? XVd5q.AAnYcst.eszJ2B0a.qLLw0g() : str;
    }

    public final void rCZ0V(String str, Function2 function2) {
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdO2Yc6s8 = o2Yc6s8();
        if (n1vNRFSdO2Yc6s8 != null) {
            net.one97.paytm.pluginupi.common.repository.MY3jR.zPJpxWz(n1vNRFSdO2Yc6s8, new AAnYcst(function2), aXYSYCVY, str, null, 8, null);
        }
    }

    public final void rD35B(final UpiLrnDetails upiLrnDetails, final Function2 function2) {
        Context applicationContext;
        Pair pair = mTWLV;
        mTWLV = Pair.copy$default(pair, Integer.valueOf(((Number) pair.getFirst()).intValue() + 1), null, 2, null);
        String accRefId = upiLrnDetails.getAccRefId();
        if (accRefId != null && accRefId.length() != 0) {
            UpiPluginAuthHelper.eszJ2B0a.oyaOvpOs(accRefId, new Function2() { // from class: net.one97.paytm.pluginupi.lite.ZTkvew3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiPluginUPILiteInteractor.pwNLHN6(function2, upiLrnDetails, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
            return;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null && (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) != null) {
            i8UtiT(eszJ2B0a, applicationContext, "getIdentity() : accRef is null or empty", XVd5q.eszJ2B0a.k1RnCK1W(), null, null, null, 56, null);
        }
        XVd5q xVd5q = XVd5q.eszJ2B0a;
        function2.invoke(null, bJd1xA("lrnDetails - accRef is null or empty", xVd5q.ajI4U(), xVd5q.ajI4U(), "lrnDetails - accRef is null or empty"));
    }

    public final boolean rJZoEBN(Context context, String accRef, String arpc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(arpc, "arpc");
        n40GqHTQ("starting  UPILiteInteractor -> syncUpiLite()  from " + context.getClass().getName());
        boolean zYiLiUsMh = yeAakhkZ().yiLiUsMh(accRef, arpc);
        net.one97.paytm.pluginupi.common.utils.VVpVRy.rrOpSI(context, Boolean.valueOf(zYiLiUsMh ^ true));
        if (zYiLiUsMh) {
            net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.osx7Pl0E("sync");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new JmXmcSi(accRef, null), 3, null);
            return zYiLiUsMh;
        }
        i8UtiT(this, context, "sycn lite failed :: " + arpc, null, null, null, null, 60, null);
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            Xj.RFQ3AA8.d3penA(rfq3aa8Osx7Pl0E, "Lite Balance Updated", "upi_lite", "Lite_balance_fetched_failed", null, null, new String[]{"sync_failed"}, 24, null);
        }
        return zYiLiUsMh;
    }

    public final Pair supclA(boolean z10, double d10, double d11, double d12, boolean z11) {
        Pair pair;
        n40GqHTQ("checkIfLiteAutoPayShouldExecute()");
        double d13 = z10 ? d11 - d12 : d12 + d11;
        if (z10) {
            if (d11 < d10) {
                pair = new Pair(Boolean.TRUE, Boolean.FALSE);
            } else if (d13 < d10) {
                Boolean bool = Boolean.TRUE;
                pair = new Pair(bool, bool);
            } else {
                Boolean bool2 = Boolean.FALSE;
                pair = new Pair(bool2, bool2);
            }
        } else if (z11) {
            if (d11 >= d10) {
                Boolean bool3 = Boolean.FALSE;
                pair = new Pair(bool3, bool3);
            } else if (d13 < d10) {
                pair = new Pair(Boolean.TRUE, Boolean.FALSE);
            } else {
                Boolean bool4 = Boolean.TRUE;
                pair = new Pair(bool4, bool4);
            }
        } else if (d11 >= d10) {
            Boolean bool5 = Boolean.FALSE;
            pair = new Pair(bool5, bool5);
        } else if (d13 < d10) {
            pair = new Pair(Boolean.TRUE, Boolean.FALSE);
        } else {
            Boolean bool6 = Boolean.FALSE;
            pair = new Pair(bool6, bool6);
        }
        n40GqHTQ("autoPayRequired -> " + pair.getFirst() + " | considerTxnStatusForAutoPay -> " + pair.getSecond());
        return pair;
    }

    public final Map sxIF4R1() {
        return yxejkub;
    }

    public final void t6NhO2(Bundle bundle, Function2 function2) throws JSONException {
        String string = bundle.getString("errorCode");
        String string2 = bundle.getString(dUI84);
        if (string2 != null && string2.length() > 0) {
            n40GqHTQ("identity->parse error :: CL lib error -> " + string2);
            function2.invoke(null, bJd1xA("CL lib error ->" + string2, r5PETn(string2), string, string2));
            return;
        }
        Serializable serializable = bundle.getSerializable(osx7Pl0E);
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) serializable;
        map.remove("clVersion");
        ArrayList arrayList = new ArrayList();
        for (Object obj : map.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            JSONObject jSONObject = new JSONObject((String) value);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
            jSONObject2.put("Binding", jSONObject.keys().next());
            map.put((String) key, jSONObject2.toString());
        }
        Gson gson = new Gson();
        for (Object obj2 : map.keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
            String str = (String) obj2;
            try {
                net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, (String) map.get(str));
                net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) gson.fromJson((String) map.get(str), net.one97.paytm.pluginupi.common.model.Gyx10a.class);
                gyx10a.setSubtype(str);
                arrayList.add(gyx10a);
            } catch (JsonSyntaxException e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            }
        }
        iQPti(arrayList, function2);
    }

    public final boolean tLvuDX9() {
        Context applicationContext;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null || !UpiGTMLoader.pv6OM().wAaBOFLE(applicationContext)) {
            return false;
        }
        String strPjLCAo = eszJ2B0a.pjLCAo();
        if (strPjLCAo == null || strPjLCAo.length() == 0) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Date date = new Date(Long.parseLong(strPjLCAo));
            Date date2 = new Date(jCurrentTimeMillis);
            String str = aXYSYCVY;
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(str, "from " + date + " toDate " + date2);
            int iZPJpxWz = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.zPJpxWz(date, date2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("days ");
            sb2.append(iZPJpxWz);
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("UpiRegistrationRepository", sb2.toString());
            int iOZuW0 = UpiGTMLoader.pv6OM().oZuW0();
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(str, "expiryDays " + iOZuW0);
            return iZPJpxWz > iOZuW0;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, "exception is ::" + e10.getMessage());
            return false;
        }
    }

    public final void tV9jQB5(String str, String str2, UpiLrnDetails upiLrnDetails, final Function2 function2) {
        Context applicationContext;
        Context applicationContext2;
        if (yeAakhkZ() != null) {
            p539rk.W7Cnq5 w7Cnq5YeAakhkZ = yeAakhkZ();
            Boolean boolValueOf = w7Cnq5YeAakhkZ != null ? Boolean.valueOf(w7Cnq5YeAakhkZ.eTQUrp()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                try {
                    Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E != null && (applicationContext2 = rfq3aa8Osx7Pl0E.getApplicationContext()) != null) {
                        p746yj.Qq2TyU2J.zDWsfFRp(applicationContext2, XVd5q.eszJ2B0a.k1RnCK1W(), "identity_invocation", String.valueOf(((Number) mTWLV.getFirst()).intValue()), String.valueOf(((Number) mTWLV.getSecond()).intValue()), "listkeys_" + str.length(), "token_" + str2.length(), null, "lite_binding", "upi");
                    }
                } catch (Exception e10) {
                    net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                }
                p539rk.W7Cnq5 w7Cnq5YeAakhkZ2 = yeAakhkZ();
                if (w7Cnq5YeAakhkZ2 != null) {
                    String strFIz14cTt = net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt();
                    String strG6RGH0 = g6RGH0();
                    final Handler handler = new Handler(Looper.getMainLooper());
                    w7Cnq5YeAakhkZ2.jAM6dcNA(strFIz14cTt, str, str2, 4, upiLrnDetails, strG6RGH0, new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor$getIdentityCredentials$2
                        @Override // android.os.ResultReceiver
                        public void onReceiveResult(int resultCode, Bundle resultData) throws JSONException {
                            Context applicationContext3;
                            Intrinsics.checkNotNullParameter(resultData, "resultData");
                            super.onReceiveResult(resultCode, resultData);
                            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(upiPluginUPILiteInteractor.wzitIAJ8(), "identity->parse data");
                            upiPluginUPILiteInteractor.ueK9oLv(resultCode, resultData);
                            upiPluginUPILiteInteractor.t6NhO2(resultData, function2);
                            try {
                                Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                                if (rfq3aa8Osx7Pl0E2 == null || (applicationContext3 = rfq3aa8Osx7Pl0E2.getApplicationContext()) == null) {
                                    return;
                                }
                                p746yj.Qq2TyU2J.zDWsfFRp(applicationContext3, XVd5q.eszJ2B0a.k1RnCK1W(), "identity_completion", String.valueOf(resultData.size()), "", "", "", "", "lite_binding", "upi");
                            } catch (Exception e11) {
                                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e11);
                            }
                        }
                    }));
                    return;
                }
                return;
            }
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E2 != null && (applicationContext = rfq3aa8Osx7Pl0E2.getApplicationContext()) != null) {
            i8UtiT(eszJ2B0a, applicationContext, "getIdentityCredentials() : NPCI Service not connected", XVd5q.eszJ2B0a.k1RnCK1W(), null, null, null, 56, null);
        }
        XVd5q.AAnYcst aAnYcst = XVd5q.AAnYcst.eszJ2B0a;
        function2.invoke(null, bJd1xA("Npci Service not connected", aAnYcst.qLLw0g(), aAnYcst.qLLw0g(), "SERVICE_NOT_CONNECTED"));
    }

    public final void ueK9oLv(int i10, Bundle bundle) {
        Context applicationContext;
        try {
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            if (rfq3aa8Osx7Pl0E == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null) {
                return;
            }
            i8UtiT(eszJ2B0a, applicationContext, "getIdentityCredentials() : CL callback => resultCode: " + i10 + ", bundle: " + bundle, XVd5q.eszJ2B0a.k1RnCK1W(), null, null, null, 56, null);
        } catch (Exception e10) {
            n40GqHTQ("logIdentityResultData() : Exception while logging => " + e10.getMessage());
        }
    }

    public final void vY04b(Context context, String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4) {
        n40GqHTQ("HAWKEYE_MESSAGE -> " + str);
        Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
        if (verticalId != null) {
            str = "verticalID -> " + verticalId.name() + " | " + str;
        }
        aAnYcstELbhX59K.f4bPf(context, "", str3, str2, str, verticalId != null ? verticalId.name() : null, str4);
    }

    public final void vZ7b2() {
        n40GqHTQ("UpiPluginUPILiteInteractor -> logout() ");
        jwHWK(new Function1() { // from class: net.one97.paytm.pluginupi.lite.Ctz0A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPluginUPILiteInteractor.hk3cm((String) obj);
            }
        });
    }

    public final boolean wsnPLH() {
        return oZ7qYn;
    }

    public final String wzitIAJ8() {
        return aXYSYCVY;
    }

    public final void xaBTL6e(Context context, String accRef, String lrn, String str, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        Intrinsics.checkNotNullParameter(callback, "callback");
        lLajV96G(UpiGTMLoader.pv6OM().vtWRdB6(), context, accRef, lrn, str, callback);
    }

    public final void xtDvlagA() {
        yeAakhkZ().z3luKc(new rk.W7Cnq5.LNd998w() { // from class: net.one97.paytm.pluginupi.lite.MCUSO
            @Override // rk.W7Cnq5.LNd998w
            public final void eszJ2B0a(boolean z10) {
                UpiPluginUPILiteInteractor.kuaYnerb(z10);
            }
        });
    }

    public final Map yRhi0ouT() {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strOFBLnx7 = net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.oFBLnx7();
            if (strOFBLnx7 != null) {
                linkedHashMap.put("integrityChecksJson", strOFBLnx7);
            }
            if (linkedHashMap.isEmpty()) {
                return null;
            }
            return linkedHashMap;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final p539rk.W7Cnq5 yeAakhkZ() {
        return (p539rk.W7Cnq5) rJCQt16.getValue();
    }

    public final void zY0gbzI() {
        net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
        Context applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        mY3jR.aXYSYCVY(applicationContext).wtGiK9b("upi_lite_keys_timestamp", String.valueOf(System.currentTimeMillis()), false);
    }

    public final void zgyCN88q(String str, Function2 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        net.one97.paytm.pluginupi.common.repository.MY3jR.uYRSwDm(o2Yc6s8(), new RFQ3AA8(result), aXYSYCVY, str, null, 8, null);
    }

    public final void zlPyDfl(JSONObject response, Function1 callback) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CopyOnWriteArrayList copyOnWriteArrayList = uTIfLNK0;
        if (copyOnWriteArrayList.size() > 1) {
            copyOnWriteArrayList.add(callback);
            return;
        }
        copyOnWriteArrayList.add(callback);
        try {
            final String string = response.getJSONObject("lrnDetails").getString(p524r4.HicDZW.KEY_ACC_REF_ID);
            if (string != null && string.length() != 0) {
                oFBLnx7(string);
                return;
            }
            jwHWK(new Function1() { // from class: net.one97.paytm.pluginupi.lite.OhhnIqrf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPluginUPILiteInteractor.gbFHS2(string, (String) obj);
                }
            });
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            n40GqHTQ("asyncLiteBalance -> Exception is ::  " + e10.getMessage());
            p5ixf7A(null);
        }
    }

    public final boolean znIff(String accRef, String xmlPayload) {
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(xmlPayload, "xmlPayload");
        boolean zRrOpSI = yeAakhkZ().rrOpSI(accRef, xmlPayload);
        byte[] bytes = null;
        if (zRrOpSI) {
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
            gU39Hcg.oZ7qYn();
            gU39Hcg.osx7Pl0E("lite_register");
            zPJpxWz = true;
            zY0gbzI();
            return zRrOpSI;
        }
        try {
            String strValueOf = String.valueOf(oZ7qYn);
            Zj.N1vNRFSd n1vNRFSd = Zj.N1vNRFSd.eszJ2B0a;
            String strAXYSYCVY = n1vNRFSd.aXYSYCVY();
            if (strAXYSYCVY != null) {
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                bytes = strAXYSYCVY.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Xj.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K();
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
            Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
            Context applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            aAnYcstELbhX59K.f4bPf(applicationContext, "", strValueOf, "lite_ob", strEncodeToString, "TPAP_MONEYTRANSFER", null);
            n1vNRFSd.eLbhX59K();
            return zRrOpSI;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            return zRrOpSI;
        }
    }
}
