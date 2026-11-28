package net.one97.paytm.bank.appmanager;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.commontools.BankCommonToolsManager;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.appmanager.api.BankManagerApiCallback;
import com.paytmbank.commontools.appmanager.model.AppManagerHawkEyeModel;
import com.paytmbank.commontools.appmanager.model.RawKeyManagerModel;
import com.paytmbank.commontools.bankcachemanager.BankCacheManager;
import com.paytmbank.commontools.modulesmanager.BankModulesManager;
import com.paytmbank.commontools.securesharedprefs.LastSharedPrefData;
import com.paytmbank.commontools.securesharedprefs.SharedPrefType;
import com.paytmbank.commontools.utils.BankModulesInitChecksResponse;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.utils.PBNetworkAppUtility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements BankAppManagerDataProvider {
    public static MY3jR aXYSYCVY;
    public static final C1588MY3jR eszJ2B0a = new C1588MY3jR(null);
    public static final String eLbhX59K = "AppManagerTag";
    public static final String zDWsfFRp = "bankAppManagerApiTimeout";

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[SharedPrefType.values().length];
            try {
                iArr[SharedPrefType.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SharedPrefType.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SharedPrefType.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SharedPrefType.LONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SharedPrefType.FLOAT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.bank.appmanager.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1588MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.bank.appmanager.MY3jR$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class AAnYcst implements BankModulesInitChecksResponse {
            public final /* synthetic */ Function1 eszJ2B0a;

            public AAnYcst(Function1 function1) {
                this.eszJ2B0a = function1;
            }

            @Override // com.paytmbank.commontools.utils.BankModulesInitChecksResponse
            public void onError(String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                this.eszJ2B0a.invoke(Boolean.FALSE);
            }

            @Override // com.paytmbank.commontools.utils.BankModulesInitChecksResponse
            public void onSuccess() {
                this.eszJ2B0a.invoke(Boolean.TRUE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.bank.appmanager.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class C1589MY3jR extends SuspendLambda implements Function2 {
            int label;

            public C1589MY3jR(Continuation<? super C1589MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1589MY3jR(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        BankCacheManager bankCacheManager = BankCacheManager.INSTANCE;
                        this.label = 1;
                        if (bankCacheManager.userLogout(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1589MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ C1588MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY() {
            BankCommonToolsManager.INSTANCE.checkAndMigrateSharedPrefData();
        }

        public final void eLbhX59K(Context context, Function1 isBankModulesReady) {
            Intrinsics.checkNotNullParameter(isBankModulesReady, "isBankModulesReady");
            BankModulesManager.INSTANCE.initBankModules(new AAnYcst(isBankModulesReady), (context == null || !(context instanceof AppCompatActivity)) ? null : (AppCompatActivity) context, true);
        }

        public final void eszJ2B0a() {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C1589MY3jR(null), 3, null);
        }

        public final void zDWsfFRp() {
            String unused = MY3jR.eLbhX59K;
            if (MY3jR.aXYSYCVY == null) {
                MY3jR.aXYSYCVY = new MY3jR();
            }
            MY3jR mY3jR = MY3jR.aXYSYCVY;
            if (mY3jR != null) {
                BankCommonToolsManager.INSTANCE.init(mY3jR);
            }
        }

        public C1588MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements PBNetworkCommonApiListener {
        public final /* synthetic */ BankManagerApiCallback njNibPNp;

        public RFQ3AA8(BankManagerApiCallback bankManagerApiCallback) {
            this.njNibPNp = bankManagerApiCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            String message;
            String unused = MY3jR.eLbhX59K;
            if (pBNetworkCustomError != null) {
                pBNetworkCustomError.getMessage();
            }
            BankManagerApiCallback bankManagerApiCallback = this.njNibPNp;
            String strValueOf = String.valueOf(i10);
            if (pBNetworkCustomError == null || (message = pBNetworkCustomError.getMessage()) == null) {
                message = "";
            }
            bankManagerApiCallback.onError(strValueOf, message);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel == null) {
                BankManagerApiCallback bankManagerApiCallback = this.njNibPNp;
                String unused = MY3jR.eLbhX59K;
                bankManagerApiCallback.onError("", "Response not found");
                return;
            }
            BankManagerApiCallback bankManagerApiCallback2 = this.njNibPNp;
            if (!(pBNetworkDataModel instanceof TempRawKeyManagerModel)) {
                String unused2 = MY3jR.eLbhX59K;
                bankManagerApiCallback2.onError("", "Invalid response");
                return;
            }
            TempRawKeyManagerModel tempRawKeyManagerModel = (TempRawKeyManagerModel) pBNetworkDataModel;
            if (!Intrinsics.areEqual(tempRawKeyManagerModel.getStatus(), "SUCCESS")) {
                String unused3 = MY3jR.eLbhX59K;
                tempRawKeyManagerModel.getMessage();
                String message = tempRawKeyManagerModel.getMessage();
                if (message == null) {
                    message = "response status is not success";
                }
                bankManagerApiCallback2.onError("", message);
                return;
            }
            if (tempRawKeyManagerModel.getResponse() == null) {
                String unused4 = MY3jR.eLbhX59K;
                bankManagerApiCallback2.onError("", "response is null");
                return;
            }
            String unused5 = MY3jR.eLbhX59K;
            tempRawKeyManagerModel.getResponse().getList().size();
            String status = tempRawKeyManagerModel.getStatus();
            String message2 = tempRawKeyManagerModel.getMessage();
            bankManagerApiCallback2.onSuccess(new RawKeyManagerModel(status, message2 != null ? message2 : "", tempRawKeyManagerModel.getResponse()));
        }
    }

    public static final void ivfTYNl() {
        eszJ2B0a.aXYSYCVY();
    }

    public static final void osx7Pl0E(Context context, Function1 function1) {
        eszJ2B0a.eLbhX59K(context, function1);
    }

    public static final void zDWsfFRp() {
        eszJ2B0a.eszJ2B0a();
    }

    /* JADX INFO: Removed unreachable split cross block B:21:0x00b8 */
    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public void fetchAppManagerData(String url, Map headers, BankManagerApiCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(callback);
            Context applicationContext = getApplicationContext();
            if (applicationContext != null) {
                try {
                    PBCommonNetworkCall pBCommonNetworkCallBuild = new PBCommonNetworkCallBuilder().setUrl(url).setRequestHeaders(headers).setType(PBCommonNetworkCall.MethodType.GET).setVerticalId(PBCommonNetworkCall.VerticalId.PB_BANK_APP_MANAGER).setContext(applicationContext).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setTimeOut(getIntFromGTM(zDWsfFRp, 120000)).setPaytmBankCommonApiListener(rfq3aa8).setModel(new TempRawKeyManagerModel(null, null, null, 7, null)).setShouldSkipCache(true).setScreenName("bankAppManagerInit").setRetryCount(0).build();
                    if (PBNetworkAppUtility.isNetworkAvailable(applicationContext)) {
                        pBCommonNetworkCallBuild.performNetworkRequest();
                    } else {
                        rfq3aa8.handleErrorCode(-1, null, new PBNetworkCustomError());
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    rfq3aa8.handleErrorCode(-1, null, new PBNetworkCustomError(e10.getMessage()));
                }
            }
        } catch (Exception e11) {
            e11.getMessage();
            callback.onError("", "Exception: " + e11.getMessage());
        }
    }

    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public boolean getBooleanFromGTM(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, z10);
    }

    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public int getIntFromGTM(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().pIeOLUO0(key, i10);
    }

    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public long getLongFromGTM(String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().r5PETn(key, j10);
    }

    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public int getRoomDbBusyTimeout() {
        return p497q7.Lx1jI.iqeJCB();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a3 A[Catch: Exception -> 0x006e, TryCatch #1 {Exception -> 0x006e, blocks: (B:8:0x0061, B:10:0x0067, B:17:0x0078, B:20:0x00cc, B:31:0x00f5, B:33:0x00fd, B:35:0x010d, B:36:0x015c, B:37:0x0161, B:38:0x0162, B:40:0x016a, B:42:0x017b, B:19:0x00a3), top: B:70:0x0061 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x00a3, please report this as an issue */
    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public List getSharedPrefData(List requiredPrefList) {
        Iterator it2;
        C6.AAnYcst aAnYcstOsx7Pl0E;
        String str;
        long jDoubleValue;
        float fDoubleValue;
        Intrinsics.checkNotNullParameter(requiredPrefList, "requiredPrefList");
        dUI84("getSharedPrefData: " + requiredPrefList.size() + " currentThread: " + Thread.currentThread());
        ArrayList arrayList = new ArrayList();
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            Iterator it3 = requiredPrefList.iterator();
            while (it3.hasNext()) {
                LastSharedPrefData lastSharedPrefData = (LastSharedPrefData) it3.next();
                dUI84("getSharedPrefData:: checking for item: " + lastSharedPrefData.getKey());
                try {
                    String prefKey = lastSharedPrefData.getPrefKey();
                    U080F u080fEszJ2B0a = prefKey != null ? U080F.Companion.eszJ2B0a(prefKey) : null;
                    if (u080fEszJ2B0a != null) {
                        dUI84("Using privatekey for key: " + lastSharedPrefData.getKey());
                        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
                        CJRCommonNetworkCall.VerticalId verticalIdI8UtiT = p497q7.Lx1jI.i8UtiT(lastSharedPrefData.getVerticalId());
                        Intrinsics.checkNotNullExpressionValue(verticalIdI8UtiT, "getVerticalId(...)");
                        aAnYcstOsx7Pl0E = mY3jR.dUI84(applicationContext, verticalIdI8UtiT, u080fEszJ2B0a);
                        if (aAnYcstOsx7Pl0E == null) {
                            dUI84("Using generickey for key: " + lastSharedPrefData.getKey());
                            C6.AAnYcst.MY3jR mY3jR2 = C6.AAnYcst.aXYSYCVY;
                            CJRCommonNetworkCall.VerticalId verticalIdI8UtiT2 = p497q7.Lx1jI.i8UtiT(lastSharedPrefData.getVerticalId());
                            Intrinsics.checkNotNullExpressionValue(verticalIdI8UtiT2, "getVerticalId(...)");
                            aAnYcstOsx7Pl0E = mY3jR2.osx7Pl0E(applicationContext, verticalIdI8UtiT2);
                        }
                    } else {
                        dUI84("Using generickey for key: " + lastSharedPrefData.getKey());
                        C6.AAnYcst.MY3jR mY3jR3 = C6.AAnYcst.aXYSYCVY;
                        CJRCommonNetworkCall.VerticalId verticalIdI8UtiT3 = p497q7.Lx1jI.i8UtiT(lastSharedPrefData.getVerticalId());
                        Intrinsics.checkNotNullExpressionValue(verticalIdI8UtiT3, "getVerticalId(...)");
                        aAnYcstOsx7Pl0E = mY3jR3.osx7Pl0E(applicationContext, verticalIdI8UtiT3);
                    }
                    int i10 = AAnYcst.eszJ2B0a[lastSharedPrefData.getSharedPrefType().ordinal()];
                    if (i10 != 1) {
                        int iDoubleValue = 0;
                        boolean zBooleanValue = false;
                        if (i10 == 2) {
                            it2 = it3;
                            if (lastSharedPrefData.getDefaultValue() instanceof Double) {
                                Object defaultValue = lastSharedPrefData.getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Double");
                                iDoubleValue = (int) ((Double) defaultValue).doubleValue();
                            }
                            int iRJCQt16 = aAnYcstOsx7Pl0E.rJCQt16(lastSharedPrefData.getKey(), iDoubleValue, lastSharedPrefData.getFromCommon());
                            arrayList.add(Integer.valueOf(iRJCQt16));
                            dUI84("getSharedPrefData:: currentItem item:: key = " + lastSharedPrefData.getKey() + " || type = $" + lastSharedPrefData.getSharedPrefType().name() + " || defaultValue = " + iDoubleValue + " || value = " + iRJCQt16 + " || list = " + arrayList.size());
                        } else if (i10 == 3) {
                            it2 = it3;
                            if (lastSharedPrefData.getDefaultValue() instanceof Boolean) {
                                Object defaultValue2 = lastSharedPrefData.getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue2, "null cannot be cast to non-null type kotlin.Boolean");
                                zBooleanValue = ((Boolean) defaultValue2).booleanValue();
                            }
                            boolean zQLLw0g = aAnYcstOsx7Pl0E.qLLw0g(lastSharedPrefData.getKey(), zBooleanValue, lastSharedPrefData.getFromCommon());
                            arrayList.add(Boolean.valueOf(zQLLw0g));
                            dUI84("getSharedPrefData:: currentItem item:: key = " + lastSharedPrefData.getKey() + " || type = $" + lastSharedPrefData.getSharedPrefType().name() + " || defaultValue = " + zBooleanValue + " || value = " + zQLLw0g + " || list = " + arrayList.size());
                        } else if (i10 != 4) {
                            if (i10 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (lastSharedPrefData.getDefaultValue() instanceof Double) {
                                Object defaultValue3 = lastSharedPrefData.getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue3, "null cannot be cast to non-null type kotlin.Double");
                                fDoubleValue = (float) ((Double) defaultValue3).doubleValue();
                            } else {
                                fDoubleValue = 0.0f;
                            }
                            float fUTIfLNK0 = aAnYcstOsx7Pl0E.uTIfLNK0(lastSharedPrefData.getKey(), fDoubleValue, lastSharedPrefData.getFromCommon());
                            arrayList.add(Float.valueOf(fUTIfLNK0));
                            dUI84("getSharedPrefData:: currentItem item:: key = " + lastSharedPrefData.getKey() + " || type = $" + lastSharedPrefData.getSharedPrefType().name() + " || defaultValue = " + fDoubleValue + " || value = " + fUTIfLNK0 + " || list = " + arrayList.size());
                            e.getMessage();
                        } else {
                            if (lastSharedPrefData.getDefaultValue() instanceof Double) {
                                Object defaultValue4 = lastSharedPrefData.getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue4, "null cannot be cast to non-null type kotlin.Double");
                                jDoubleValue = (long) ((Double) defaultValue4).doubleValue();
                            } else {
                                jDoubleValue = 0;
                            }
                            long jRtsRj = aAnYcstOsx7Pl0E.rtsRj(lastSharedPrefData.getKey(), jDoubleValue, lastSharedPrefData.getFromCommon());
                            arrayList.add(Long.valueOf(jRtsRj));
                            it2 = it3;
                            try {
                                dUI84("getSharedPrefData:: currentItem item:: key = " + lastSharedPrefData.getKey() + " || type = $" + lastSharedPrefData.getSharedPrefType().name() + " || defaultValue = " + jDoubleValue + " || value = " + jRtsRj + " || list = " + arrayList.size());
                            } catch (Exception e10) {
                                e = e10;
                                e.getMessage();
                            }
                        }
                    } else {
                        it2 = it3;
                        if (lastSharedPrefData.getDefaultValue() instanceof String) {
                            Object defaultValue5 = lastSharedPrefData.getDefaultValue();
                            Intrinsics.checkNotNull(defaultValue5, "null cannot be cast to non-null type kotlin.String");
                            str = (String) defaultValue5;
                        } else {
                            str = "";
                        }
                        String strBsO5Vo = aAnYcstOsx7Pl0E.bsO5Vo(lastSharedPrefData.getKey(), str, lastSharedPrefData.getFromCommon());
                        if (strBsO5Vo == null) {
                            strBsO5Vo = str;
                        }
                        arrayList.add(strBsO5Vo);
                        dUI84("getSharedPrefData:: currentItem item:: key = " + lastSharedPrefData.getKey() + " || type = $" + lastSharedPrefData.getSharedPrefType().name() + " || defaultValue = " + str + " || value = " + strBsO5Vo + " || list = " + arrayList.size());
                    }
                } catch (Exception e11) {
                    e = e11;
                    it2 = it3;
                }
                it3 = it2;
            }
        }
        dUI84("returning resultList: " + arrayList.size());
        return arrayList;
    }

    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public String getStringFromGTM(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
    }

    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public String getUserMobile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p497q7.Lx1jI.jQ1un5PA(context);
    }

    @Override // com.paytmbank.commontools.appmanager.BankAppManagerDataProvider
    public void logHawkEyeEvent(AppManagerHawkEyeModel hawkEyeModel) {
        Intrinsics.checkNotNullParameter(hawkEyeModel, "hawkEyeModel");
        PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
        pBHawkEyePayload.setVerticalName(PBCommonNetworkCall.VerticalId.PB_BANK_APP_MANAGER.toString());
        pBHawkEyePayload.setScreenName(hawkEyeModel.getScreenName());
        pBHawkEyePayload.setFlownName(hawkEyeModel.getFlowName());
        pBHawkEyePayload.setCustomMessage(hawkEyeModel.getCustomMessage());
        pBHawkEyePayload.setCustomMessage1(hawkEyeModel.getCustomMessage1());
        pBHawkEyePayload.setErrorMsg(hawkEyeModel.getErrorMsg());
        pBHawkEyePayload.setUri(hawkEyeModel.getUri());
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            hawkEyeModel.getFlowName();
            hawkEyeModel.getCustomMessage();
            hawkEyeModel.getCustomMessage1();
            hawkEyeModel.getErrorMsg();
            hawkEyeModel.getUri();
            hawkEyeModel.getScreenName();
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, PBHawkeyeErrorHandler.EventType.LocalError.getStringValue(), applicationContext, true);
        }
    }

    public final void dUI84(String str) {
    }
}
