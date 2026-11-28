package net.one97.paytm.bank.network;

import android.content.Context;
import com.paytmbank.networkmodule.PBNetworkModuleProvider;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import com.paytmbank.oauth.deb.DeviceBindingHandler;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.S9Hj6Bxi;
import p497q7.Bv3FS;
import p497q7.LNd998w;
import p497q7.XR9Xco;
import p497q7.ZQB7k;
import p585t5.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements PBNetworkModuleProvider {
    public static MY3jR aXYSYCVY;
    public static final C1591MY3jR eszJ2B0a = new C1591MY3jR(null);

    /* JADX INFO: renamed from: net.one97.paytm.bank.network.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1591MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.bank.network.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1592MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $secretCode;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1592MY3jR(String str, Continuation<? super C1592MY3jR> continuation) {
                super(2, continuation);
                this.$secretCode = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1592MY3jR(this.$secretCode, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = MY3jR.aXYSYCVY;
                if (mY3jR != null) {
                    String str = this.$secretCode;
                    CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
                    PBNetworkModule.init(companion.aXYSYCVY(), str, "1", "1", mY3jR, false, companion.aXYSYCVY().getHasAfterHomeSettleExecuted());
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1592MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ C1591MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            String str = p480pl.MY3jR.mTWLV() ? "VVR" : "690mw4l105f61a99844c20ui56ni3s78d";
            if (MY3jR.aXYSYCVY == null) {
                MY3jR.aXYSYCVY = new MY3jR();
            }
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C1592MY3jR(str, null), 3, null);
        }

        public C1591MY3jR() {
        }
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public long currentTrueTimeMillis() {
        return ZQB7k.eszJ2B0a.ivfTYNl();
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public boolean getAppTemperVerdict(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return JQAVH.eszJ2B0a.ivfTYNl(context);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public boolean getCloneEnvironmentVerdict(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return JQAVH.eszJ2B0a.osx7Pl0E(context);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public Map getDefaultParamsV2AsMap(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map mapDUI84 = Bv3FS.dUI84(context, z10);
        Intrinsics.checkNotNullExpressionValue(mapDUI84, "getDefaultParamsV2AsMap(...)");
        return mapDUI84;
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public Boolean getDeviceBindingStatus() {
        if (CJRJarvisApplication.INSTANCE.aXYSYCVY().isAppLaunching()) {
            return null;
        }
        return Boolean.valueOf(DeviceBindingHandler.INSTANCE.isDebExist());
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public int getIntegrityLevel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return JQAVH.eszJ2B0a.rjljd6i(context);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public int getMinCoresReqForBrotli() {
        return GTMLoader.pGHyP().pIeOLUO0("minCoreReqForBrotli", 0);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public String getSimRegistryInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XR9Xco.eszJ2B0a.osx7Pl0E(context);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public String getUniqueDeviceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strRrOpSI = LNd998w.rrOpSI(context);
        Intrinsics.checkNotNullExpressionValue(strRrOpSI, "getUniqueDeviceId(...)");
        return strRrOpSI;
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public String getUserAgent() {
        return S9Hj6Bxi.eszJ2B0a.zDWsfFRp(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public boolean isCallActive(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return JQAVH.eszJ2B0a.mTWLV(context);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleProvider
    public void logSignalEvent(Context context, String category, String action, String label, String label2, String label3, String transactionId, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(label2, "label2");
        Intrinsics.checkNotNullParameter(label3, "label3");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        net.one97.paytm.gtm.LNd998w.ksKCnVS(context, category, action, label, label2, label3, transactionId, value, screenName, verticalId);
    }
}
