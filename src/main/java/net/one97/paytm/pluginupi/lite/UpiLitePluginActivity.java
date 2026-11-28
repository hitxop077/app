package net.one97.paytm.pluginupi.lite;

import android.content.Intent;
import android.os.Bundle;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J#\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/pluginupi/lite/UpiLitePluginActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "gmzPK", "(Landroid/content/Intent;)V", "", "message", "xnFvJEz", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "vo5p9AUA", "onDestroy", "result", "source", "sRtu3PUY", "(Ljava/lang/String;Ljava/lang/String;)V", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Lnet/one97/paytm/pluginupi/lite/UpiLitePluginActivity;", "saveInstanceForBackCaller", "lastAction", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiLitePluginActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String lastAction;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = "UpiLitePlugin";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public UpiLitePluginActivity saveInstanceForBackCaller;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.eventflux.Lx1jI.MY3jR {
        public final /* synthetic */ String aXYSYCVY;

        public AAnYcst(String str) {
            this.aXYSYCVY = str;
        }

        @Override // net.one97.paytm.pluginupi.eventflux.Lx1jI.MY3jR
        public void eszJ2B0a(com.paytm.eventflux.sdk.GU39Hcg gU39Hcg) {
            UpiLitePluginActivity.this.xnFvJEz("UpiLitePluginActivity -> event job cancelled");
            net.one97.paytm.pluginupi.eventflux.Lx1jI.xINpNt2d.eszJ2B0a().eLbhX59K();
            if (gU39Hcg instanceof p289jd.RFQ3AA8) {
                UpiLitePluginActivity upiLitePluginActivity = UpiLitePluginActivity.this;
                String strEszJ2B0a = ((p289jd.RFQ3AA8) gU39Hcg).eszJ2B0a();
                if (strEszJ2B0a == null) {
                    strEszJ2B0a = "";
                }
                upiLitePluginActivity.sRtu3PUY(strEszJ2B0a, this.aXYSYCVY);
                return;
            }
            UpiLitePluginActivity.this.sRtu3PUY(UPILiteSDKInteractor.eszJ2B0a.pjLCAo(new UPILiteSDKInteractor.Response(false, null, "Invalid event data type -> " + gU39Hcg, "INT-111", 3, null)), this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Xj.N1vNRFSd {
        public LNd998w() {
        }

        @Override // Xj.N1vNRFSd
        public void responseData(String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            UpiLitePluginActivity.ytgMq(UpiLitePluginActivity.this, response, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpiLitePluginActivity.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                this.label = 1;
                obj = uPILiteSDKInteractor.k85yoboL(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            UpiLitePluginActivity.this.xnFvJEz("UpiLitePluginActivity -> isUpiLiteSupported ->  " + zBooleanValue);
            UpiLitePluginActivity.ytgMq(UpiLitePluginActivity.this, String.valueOf(zBooleanValue), null, 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Xj.N1vNRFSd {
        public RFQ3AA8() {
        }

        @Override // Xj.N1vNRFSd
        public void responseData(String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            UpiLitePluginActivity.ytgMq(UpiLitePluginActivity.this, response, null, 2, null);
        }
    }

    public static final Unit fdmP9GD(UpiLitePluginActivity upiLitePluginActivity, String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("UpiPlugin", "GET_ARQC -> response -> " + response);
        ytgMq(upiLitePluginActivity, response, null, 2, null);
        return Unit.INSTANCE;
    }

    private final void gmzPK(Intent intent) {
        UPILiteSDKInteractor uPILiteSDKInteractor;
        String string;
        xnFvJEz("UpiLitePluginActivity -> performAction() -> action -> " + intent.getStringExtra("action") + " | data ->" + intent.getStringExtra("data"));
        if (intent.hasExtra("action")) {
            String stringExtra = intent.getStringExtra("action");
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(this.TAG, stringExtra);
            String stringExtra2 = intent.getStringExtra("data");
            if (stringExtra2 == null) {
                ytgMq(this, UPILiteSDKInteractor.eszJ2B0a.pjLCAo(new UPILiteSDKInteractor.Response(false, null, "unable to perform " + stringExtra + " as passed data is null", "INT-111", 3, null)), null, 2, null);
                return;
            }
            UPILiteSDKInteractor uPILiteSDKInteractor2 = UPILiteSDKInteractor.eszJ2B0a;
            JsonObject jsonObjectKuaYnerb = uPILiteSDKInteractor2.kuaYnerb(stringExtra2);
            if (jsonObjectKuaYnerb == null) {
                ytgMq(this, uPILiteSDKInteractor2.pjLCAo(new UPILiteSDKInteractor.Response(false, null, "unable to perform " + stringExtra + " as passed data contains error in parsing", "INT-111", 3, null)), null, 2, null);
                return;
            }
            xnFvJEz("UpiLitePluginActivity -> action -> " + stringExtra);
            if (Intrinsics.areEqual(this.lastAction, stringExtra)) {
                xnFvJEz("UpiLitePluginActivity -> same as last action -> " + stringExtra);
                ytgMq(this, uPILiteSDKInteractor2.pjLCAo(new UPILiteSDKInteractor.Response(false, null, " same as last action", "INT-111", 3, null)), null, 2, null);
                return;
            }
            this.lastAction = stringExtra;
            if (stringExtra != null) {
                switch (stringExtra.hashCode()) {
                    case -1757315434:
                        uPILiteSDKInteractor = uPILiteSDKInteractor2;
                        if (stringExtra.equals("isLiteSupported")) {
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new MY3jR(null), 3, null);
                            return;
                        }
                        break;
                    case -1045506307:
                        uPILiteSDKInteractor = uPILiteSDKInteractor2;
                        if (stringExtra.equals("checkArqcStatus")) {
                            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rjljd6i(this, stringExtra2, new RFQ3AA8());
                            return;
                        }
                        break;
                    case -296520147:
                        uPILiteSDKInteractor = uPILiteSDKInteractor2;
                        if (stringExtra.equals("updateARPC")) {
                            uPILiteSDKInteractor.iqeJCB(jsonObjectKuaYnerb, this, new Function1() { // from class: net.one97.paytm.pluginupi.lite.QChIE25g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return UpiLitePluginActivity.i2VlO(this.njNibPNp, (String) obj);
                                }
                            });
                            return;
                        }
                        break;
                    case -75710887:
                        uPILiteSDKInteractor = uPILiteSDKInteractor2;
                        if (stringExtra.equals("getARQC")) {
                            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("UpiPlugin", "GET_ARQC");
                            uPILiteSDKInteractor.yRhi0ouT(jsonObjectKuaYnerb, this, new Function1() { // from class: net.one97.paytm.pluginupi.lite.UjGBKKw
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return UpiLitePluginActivity.fdmP9GD(this.njNibPNp, (String) obj);
                                }
                            });
                            return;
                        }
                        break;
                    case 21116443:
                        uPILiteSDKInteractor = uPILiteSDKInteractor2;
                        if (stringExtra.equals("onboarding")) {
                            String strOwktvLvb = uPILiteSDKInteractor.owktvLvb(jsonObjectKuaYnerb, "source");
                            if (strOwktvLvb == null || strOwktvLvb.length() == 0) {
                                ytgMq(this, uPILiteSDKInteractor.pjLCAo(new UPILiteSDKInteractor.Response(false, null, "source is not available", "INT-111", 3, null)), null, 2, null);
                                return;
                            }
                            String strC8t6q = UpiGTMLoader.pv6OM().c8t6q();
                            if (strC8t6q == null || strC8t6q.length() == 0) {
                                sRtu3PUY(uPILiteSDKInteractor.pjLCAo(new UPILiteSDKInteractor.Response(false, null, "deeplink is null or empty from GTM", "INT-111", 3, null)), strOwktvLvb);
                                return;
                            }
                            String str = strC8t6q + "&flowName=" + strOwktvLvb;
                            xnFvJEz("deepLinkWithSource -> " + str);
                            try {
                                net.one97.paytm.pluginupi.eventflux.Lx1jI.xINpNt2d.aXYSYCVY(new AAnYcst(strOwktvLvb)).zDWsfFRp();
                                break;
                            } catch (Exception e10) {
                                String localizedMessage = e10.getLocalizedMessage();
                                if (localizedMessage == null || (string = localizedMessage.toString()) == null) {
                                    string = "exception in event flux subscriber";
                                }
                                xnFvJEz(string);
                            }
                            xnFvJEz("launching deeplink -> PaytmUpiPluginSdk.paytmOperationHandler.handleDeeplink(this, deepLinkWithSource)");
                            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(this, str);
                            return;
                        }
                        break;
                    case 1178502203:
                        uPILiteSDKInteractor = uPILiteSDKInteractor2;
                        if (stringExtra.equals("performLiteTxn")) {
                            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().n84TFkA9(this, stringExtra2, new LNd998w());
                            return;
                        }
                        break;
                    case 1627165544:
                        if (stringExtra.equals("checkUpiLiteBalance")) {
                            UPILiteSDKInteractor.rE2D9ww(uPILiteSDKInteractor2, jsonObjectKuaYnerb, this, false, new Function1() { // from class: net.one97.paytm.pluginupi.lite.I1KGSb0S
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return UpiLitePluginActivity.xINpNt2d(this.njNibPNp, (String) obj);
                                }
                            }, 4, null);
                            return;
                        }
                        uPILiteSDKInteractor = uPILiteSDKInteractor2;
                        break;
                    default:
                        uPILiteSDKInteractor = uPILiteSDKInteractor2;
                        break;
                }
            } else {
                uPILiteSDKInteractor = uPILiteSDKInteractor2;
            }
            ytgMq(this, uPILiteSDKInteractor.pjLCAo(new UPILiteSDKInteractor.Response(false, null, "Invalid action -> " + stringExtra, "INT-111", 3, null)), null, 2, null);
        }
    }

    public static final Unit i2VlO(UpiLitePluginActivity upiLitePluginActivity, String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ytgMq(upiLitePluginActivity, response, null, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit xINpNt2d(UpiLitePluginActivity upiLitePluginActivity, String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ytgMq(upiLitePluginActivity, response, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xnFvJEz(String message) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("LitePlugin", message);
    }

    public static /* synthetic */ void ytgMq(UpiLitePluginActivity upiLitePluginActivity, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        upiLitePluginActivity.sRtu3PUY(str, str2);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        this.saveInstanceForBackCaller = this;
        super.onCreate(savedInstanceState);
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("UpiPlugin", " UpiLitePluginActivity -> callingPackage -> " + getCallingPackage());
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("UpiPlugin", " UpiLitePluginActivity -> performAction");
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        gmzPK(intent);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.lastAction = null;
        super.onDestroy();
    }

    public final void sRtu3PUY(String result, String source) {
        xnFvJEz("UpiLitePluginActivity -> sendResultBack -> result -> " + result);
        setResult(-1, new Intent().putExtra("payload", result));
        xnFvJEz("UpiLitePluginActivity -> sendResultBack -> setResult() completed");
        if (!Intrinsics.areEqual(source, "AioSDK")) {
            vo5p9AUA();
            xnFvJEz("UpiLitePluginActivity -> sendResultBack -> backToCaller() completed");
        }
        finish();
        xnFvJEz("UpiLitePluginActivity -> sendResultBack -> finish() completed");
    }

    public final void vo5p9AUA() {
        try {
            UpiLitePluginActivity upiLitePluginActivity = this.saveInstanceForBackCaller;
            if (upiLitePluginActivity == null) {
                xnFvJEz("UpiLitePluginActivity -> backToCaller -> saveInstanceForBackCaller is null");
                return;
            }
            Intent intent = upiLitePluginActivity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            intent.setFlags(5373952);
            upiLitePluginActivity.startActivity(intent);
            xnFvJEz("UpiLitePluginActivity -> backToCaller -> saveInstanceForBackCaller -> startActivity");
        } catch (Exception e10) {
            xnFvJEz("UpiLitePluginActivity -> backToCaller -> exception -> " + e10.getLocalizedMessage());
        }
    }
}
