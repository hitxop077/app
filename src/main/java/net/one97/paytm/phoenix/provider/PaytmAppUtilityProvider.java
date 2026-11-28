package net.one97.paytm.phoenix.provider;

import Jk.lHPv.dmEsJK;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.location.Location;
import android.net.Uri;
import android.os.DeadObjectException;
import android.telephony.TelephonyManager;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.locale.storage.LocaleDBContract;
import net.one97.paytm.utils.AppShortcuts;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p497q7.BgOcqi;
import p497q7.JmXmcSi;
import p497q7.XR9Xco;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ+\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u00182\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J5\u0010,\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u00100J!\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u0004052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u00107J!\u0010:\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\fJ\u0017\u0010=\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010\fJ\u001f\u0010?\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u001dH\u0016¢\u0006\u0004\bE\u0010\u0003J\u000f\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bJ\u0010KJ \u0010N\u001a\u00020.2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010M\u001a\u00020LH\u0096@¢\u0006\u0004\bN\u0010OJ\u001f\u0010S\u001a\u00020\n2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020\u0004H\u0016¢\u0006\u0004\bS\u0010TJE\u0010[\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020U2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00040V2\u001e\u0010Z\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0Y\u0012\u0004\u0012\u00020\u001d0XH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\nH\u0016¢\u0006\u0004\b`\u0010\u000e¨\u0006a"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmAppUtilityProvider;", "Lnet/one97/paytm/phoenix/provider/PhoenixAppUtilityProvider;", "<init>", "()V", "", "modes", "getModeMapping", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "getGoogleServiceStatus", "(Landroid/content/Context;)Z", "isBuildTypeLaunchTime", "()Z", "", "getVersionCode", "(Landroid/content/Context;)I", "getVersionName", "(Landroid/content/Context;)Ljava/lang/String;", "isStagingApp", "isUltraEnabled", "Ljava/util/ArrayList;", "Landroid/content/pm/ShortcutInfo;", "Lkotlin/collections/ArrayList;", "provideAlreadyExistingAppShortcuts", "(Landroid/content/Context;)Ljava/util/ArrayList;", "Landroid/app/Activity;", "activity", "", "showSessionTimeOutPopup", "(Landroid/app/Activity;)V", "Landroid/app/Application;", "getApplicationContext", "()Landroid/app/Application;", "LOi/MY3jR;", "containerProvider", "LNi/MY3jR;", "activityRequestResultHandler", "Lnet/one97/paytm/phoenix/manager/N1vNRFSd;", "handler", "", "Landroid/net/Uri;", "uriData", "getCropper", "(LOi/MY3jR;LNi/MY3jR;Lnet/one97/paytm/phoenix/manager/N1vNRFSd;Ljava/util/List;)V", "Lorg/json/JSONObject;", "getDefaultParams", "(Landroid/content/Context;)Lorg/json/JSONObject;", "deeplink", "Landroid/content/Intent;", "getIntentForMiniAppDeeplink", "(Ljava/lang/String;Landroid/content/Context;)Landroid/content/Intent;", "", "getLanguageSelected", "(Landroid/content/Context;)[Ljava/lang/String;", "Landroid/telephony/TelephonyManager;", "inTelephonyManger", "getUniqueDeviceId", "(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;", "isUserSignedIn", "isScreenRecordingAllowed", "screenshotMode", "handleScreenshotMode", "(Landroid/app/Activity;Ljava/lang/String;)V", "Landroid/location/Location;", "location", "updateLocationInPref", "(Landroid/content/Context;Landroid/location/Location;)V", "setWebViewDebuggableConfig", "Ljava/util/Date;", "getTrueTimeDate", "()Ljava/util/Date;", "", "getTrueTimeEpochMillis", "()J", "Lorg/json/JSONArray;", CJRConstants.KEY_KEYS, "getDefaultParamsByKeys", "(Landroid/content/Context;Lorg/json/JSONArray;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", SFConstants.VIEW, "feedbackType", "performHapticFeedback", "(Landroid/view/View;Ljava/lang/String;)Z", "Landroidx/activity/ComponentActivity;", "", "monitors", "Lkotlin/Function1;", "", "callback", "getDeviceIntegrityStatus", "(Landroidx/activity/ComponentActivity;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V", "Lnet/one97/paytm/phoenix/provider/ThreatDetectionStatus;", "getThreatDetectionStatus", "()Lnet/one97/paytm/phoenix/provider/ThreatDetectionStatus;", "fragmentDeferredFlowEnabled", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmAppUtilityProvider implements PhoenixAppUtilityProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider$getDefaultParamsByKeys$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lorg/json/JSONObject;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lorg/json/JSONObject;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider$getDefaultParamsByKeys$2", f = "PaytmAppUtilityProvider.kt", i = {0, 0}, l = {367}, m = "invokeSuspend", n = {"resultJson", "key"}, s = {"L$0", "L$2"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ JSONArray $keys;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ PaytmAppUtilityProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(JSONArray jSONArray, Context context, PaytmAppUtilityProvider paytmAppUtilityProvider, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$keys = jSONArray;
            this.$context = context;
            this.this$0 = paytmAppUtilityProvider;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:75:0x01c6 A[PHI: r0
  0x01c6: PHI (r0v18 kotlinx.coroutines.QLaNltKD) = 
  (r0v1 kotlinx.coroutines.QLaNltKD)
  (r0v2 kotlinx.coroutines.QLaNltKD)
  (r0v3 kotlinx.coroutines.QLaNltKD)
  (r0v4 kotlinx.coroutines.QLaNltKD)
  (r0v5 kotlinx.coroutines.QLaNltKD)
  (r0v6 kotlinx.coroutines.QLaNltKD)
  (r0v7 kotlinx.coroutines.QLaNltKD)
  (r0v8 kotlinx.coroutines.QLaNltKD)
  (r0v9 kotlinx.coroutines.QLaNltKD)
  (r0v10 kotlinx.coroutines.QLaNltKD)
  (r0v11 kotlinx.coroutines.QLaNltKD)
  (r0v12 kotlinx.coroutines.QLaNltKD)
  (r0v13 kotlinx.coroutines.QLaNltKD)
  (r0v14 kotlinx.coroutines.QLaNltKD)
  (r0v15 kotlinx.coroutines.QLaNltKD)
  (r0v16 kotlinx.coroutines.QLaNltKD)
  (r0v17 kotlinx.coroutines.QLaNltKD)
  (r0v19 kotlinx.coroutines.QLaNltKD)
 binds: [B:74:0x01c4, B:70:0x01ac, B:66:0x0194, B:62:0x017c, B:58:0x0163, B:54:0x0149, B:50:0x012f, B:46:0x0115, B:42:0x00fb, B:38:0x00e1, B:34:0x00c7, B:30:0x00ad, B:26:0x0093, B:22:0x0079, B:18:0x005f, B:14:0x0045, B:10:0x002b, B:4:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
        public static final Unit invokeSuspend$lambda$0(Map map, QLaNltKD qLaNltKD, Context context, PaytmAppUtilityProvider paytmAppUtilityProvider, String str) {
            QLaNltKD qLaNltKD2;
            ZTkvew3 zTkvew3AXYSYCVY;
            switch (str.hashCode()) {
                case -1877165340:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals(p497q7.SFMiYa.KEY_PACKAGE_NAME)) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$6(context, null), 3, null);
                    }
                    break;
                case -1600030548:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("resolution")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$4(context, null), 3, null);
                    }
                    break;
                case -639612295:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("appFirstInstallTime")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$9(context, null), 3, null);
                    }
                    break;
                case -621477912:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("true_time_epoch")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$13(null), 3, null);
                    }
                    break;
                case -470395285:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("build_type")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$8(null), 3, null);
                    }
                    break;
                case -251277621:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("isRooted")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$11(context, null), 3, null);
                    }
                    break;
                case 3556:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("os")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$3(null), 3, null);
                    }
                    break;
                case 109445:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("nul")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$18(context, null), 3, null);
                    }
                    break;
                case 113870:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("sid")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$16(context, null), 3, null);
                    }
                    break;
                case 114903:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("tkn")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$17(context, null), 3, null);
                    }
                    break;
                case 536499151:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("simSubscriptionId")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$5(context, null), 3, null);
                    }
                    break;
                case 607319360:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("s_lang_id")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$15(context, null), 3, null);
                    }
                    break;
                case 908408402:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals(Constants.RISK_CLIENT_IP)) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$10(context, null), 3, null);
                    }
                    break;
                case 1076188916:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("isGooglePlayServicesAvailable")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$7(paytmAppUtilityProvider, context, null), 3, null);
                    }
                    break;
                case 1647678884:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("s_language")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$14(context, null), 3, null);
                    }
                    break;
                case 1914058992:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("child_site_id")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$1(null), 3, null);
                    }
                    break;
                case 2058118255:
                    qLaNltKD2 = qLaNltKD;
                    if (!str.equals("true_time_date")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    } else {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$12(null), 3, null);
                    }
                    break;
                case 2100001043:
                    if (str.equals("site_id")) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$2(null), 3, null);
                        break;
                    }
                default:
                    qLaNltKD2 = qLaNltKD;
                    zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD2, null, null, new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(context, str, null), 3, null);
                    break;
            }
            map.put(str, zTkvew3AXYSYCVY);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$keys, this.$context, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0052  */
        /* JADX WARN: Code duplicated, block: B:13:0x0072 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0070 -> B:14:0x0073). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r8.L$2
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r3 = r8.L$1
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r8.L$0
                org.json.JSONObject r4 = (org.json.JSONObject) r4
                kotlin.ResultKt.throwOnFailure(r9)
                goto L73
            L1b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L23:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.QLaNltKD r9 = (kotlinx.coroutines.QLaNltKD) r9
                org.json.JSONObject r1 = new org.json.JSONObject
                r1.<init>()
                java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                r3.<init>()
                org.json.JSONArray r4 = r8.$keys
                android.content.Context r5 = r8.$context
                net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider r6 = r8.this$0
                net.one97.paytm.phoenix.provider.GU39Hcg r7 = new net.one97.paytm.phoenix.provider.GU39Hcg
                r7.<init>()
                Si.MY3jR.ivfTYNl(r4, r7)
                java.util.Set r9 = r3.entrySet()
                java.util.Iterator r9 = r9.iterator()
                r3 = r9
                r4 = r1
            L4c:
                boolean r9 = r3.hasNext()
                if (r9 == 0) goto L77
                java.lang.Object r9 = r3.next()
                java.util.Map$Entry r9 = (java.util.Map.Entry) r9
                java.lang.Object r1 = r9.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r9 = r9.getValue()
                kotlinx.coroutines.ZTkvew3 r9 = (kotlinx.coroutines.ZTkvew3) r9
                r8.L$0 = r4
                r8.L$1 = r3
                r8.L$2 = r1
                r8.label = r2
                java.lang.Object r9 = r9.rjljd6i(r8)
                if (r9 != r0) goto L73
                return r0
            L73:
                Si.MY3jR.oyaOvpOs(r4, r1, r9)
                goto L4c
            L77:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super JSONObject> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider$getDeviceIntegrityStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider$getDeviceIntegrityStatus$1", f = "PaytmAppUtilityProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ComponentActivity $activity;
        final /* synthetic */ Function1<Map<String, Boolean>, Unit> $callback;
        final /* synthetic */ List<M5.MY3jR> $monitorsEnum;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(ComponentActivity componentActivity, List<? extends M5.MY3jR> list, Function1<? super Map<String, Boolean>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activity = componentActivity;
            this.$monitorsEnum = list;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$activity, this.$monitorsEnum, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceIntegrityObserver deviceIntegrityObserverInit = DeviceIntegrityObserver.INSTANCE.init(this.$activity, this.$monitorsEnum);
            List<M5.MY3jR> list = this.$monitorsEnum;
            final Function1<Map<String, Boolean>, Unit> function1 = this.$callback;
            deviceIntegrityObserverInit.getDeviceIntegrityStatus(list, new O5.AAnYcst() { // from class: net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider.getDeviceIntegrityStatus.1.1
                @Override // O5.AAnYcst
                public void onResult(Map<M5.MY3jR, Boolean> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Set<Map.Entry<M5.MY3jR, Boolean>> setEntrySet = result.entrySet();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
                    Iterator<T> it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        Pair pair = TuplesKt.to(((M5.MY3jR) entry.getKey()).name(), Boolean.valueOf(Intrinsics.areEqual((Boolean) entry.getValue(), Boolean.TRUE)));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    function1.invoke(linkedHashMap);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getGoogleServiceStatus(Context context) {
        try {
            return uchv3v.N1vNRFSd.jAM6dcNA().rjljd6i(context) == 0;
        } catch (DeadObjectException e10) {
            e10.toString();
            return false;
        } catch (RuntimeException e11) {
            e11.toString();
            return false;
        }
    }

    private final String getModeMapping(String modes) {
        int iHashCode = modes.hashCode();
        if (iHashCode == -1297282981) {
            return !modes.equals("restricted") ? "Allowed" : "Restricted";
        }
        if (iHashCode != -911343192) {
            return (iHashCode == 1970279373 && modes.equals("secured")) ? "Secured" : "Allowed";
        }
        modes.equals("allowed");
        return "Allowed";
    }

    private final boolean isBuildTypeLaunchTime() {
        return StringsKt.equals("release", "launchtime", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSessionTimeOutPopup$lambda$0(JmXmcSi jmXmcSi, Activity activity, View view) {
        jmXmcSi.cancel();
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, activity, "paytmmp://login?screen=signOutLogin", null, null, 8, null);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public boolean fragmentDeferredFlowEnabled() {
        return GTMLoader.pGHyP().mK94T("fr_df", false);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public Application getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public void getCropper(Oi.MY3jR containerProvider, Ni.MY3jR activityRequestResultHandler, net.one97.paytm.phoenix.manager.N1vNRFSd handler, List<Uri> uriData) {
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        Intrinsics.checkNotNullParameter(activityRequestResultHandler, "activityRequestResultHandler");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(uriData, "uriData");
        PhoenixCropperProviderImpl phoenixCropperProviderImpl = PhoenixCropperProviderImpl.INSTANCE;
        phoenixCropperProviderImpl.setHandler(handler);
        FragmentActivity containerActivity = containerProvider.getContainerActivity();
        if (containerActivity != null) {
            activityRequestResultHandler.yxejkub(phoenixCropperProviderImpl.getCropImageIntent(containerActivity, uriData.get(0)), 1231, "paytmNavigateTo");
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public JSONObject getDefaultParams(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map mapZDWsfFRp = p497q7.Bv3FS.zDWsfFRp(context, false);
        mapZDWsfFRp.put("child_site_id", p497q7.Lx1jI.yiLiUsMh());
        mapZDWsfFRp.put("site_id", p497q7.Lx1jI.hykDcAq());
        mapZDWsfFRp.put("os", "android");
        mapZDWsfFRp.put("resolution", String.valueOf(p497q7.Lx1jI.uTIfLNK0(context)));
        mapZDWsfFRp.put("simSubscriptionId", XR9Xco.eszJ2B0a.osx7Pl0E(context));
        mapZDWsfFRp.put(p497q7.SFMiYa.KEY_PACKAGE_NAME, p497q7.Lx1jI.fDw2PHn(context));
        mapZDWsfFRp.put("isGooglePlayServicesAvailable", String.valueOf(getGoogleServiceStatus(context)));
        mapZDWsfFRp.put("build_type", p480pl.MY3jR.eLbhX59K());
        mapZDWsfFRp.put("appFirstInstallTime", String.valueOf(p497q7.MY3jR.eszJ2B0a.eszJ2B0a(context)));
        String strDUI84 = BgOcqi.dUI84(context);
        if (strDUI84 != null && !StringsKt.isBlank(strDUI84)) {
            mapZDWsfFRp.put("s_language", strDUI84);
            mapZDWsfFRp.put("s_lang_id", String.valueOf(LocaleDBContract.getLanguageIdFromLocale(strDUI84)));
        }
        String strR5PETn = p497q7.Lx1jI.r5PETn(context);
        if (strR5PETn != null && strR5PETn.length() != 0) {
            Intrinsics.checkNotNull(mapZDWsfFRp);
            mapZDWsfFRp.put(Constants.RISK_CLIENT_IP, strR5PETn);
        }
        mapZDWsfFRp.put("isRooted", String.valueOf(p497q7.LNd998w.qCP0O(context)));
        Intrinsics.checkNotNull(mapZDWsfFRp, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        return new JSONObject(mapZDWsfFRp);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public Object getDefaultParamsByKeys(Context context, JSONArray jSONArray, Continuation<? super JSONObject> continuation) {
        return YcaGN.dUI84(new AnonymousClass2(jSONArray, context, this, null), continuation);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public void getDeviceIntegrityStatus(ComponentActivity activity, Set<String> monitors, Function1<? super Map<String, Boolean>, Unit> callback) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(monitors, "monitors");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = monitors.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String str = (String) it2.next();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(M5.MY3jR.valueOf(str));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            M5.MY3jR mY3jR = (M5.MY3jR) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
            if (mY3jR != null) {
                arrayList.add(mY3jR);
            }
        }
        if (arrayList.isEmpty()) {
            callback.invoke(MapsKt.emptyMap());
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new AnonymousClass1(activity, arrayList, callback, null), 3, null);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public Intent getIntentForMiniAppDeeplink(String deeplink, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
        intentELbhX59K.setAction("android.intent.action.MAIN");
        intentELbhX59K.setData(Uri.EMPTY);
        intentELbhX59K.putExtra("urlToCheck", deeplink);
        return intentELbhX59K;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public String[] getLanguageSelected(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p624ud.AAnYcst.eszJ2B0a.ivfTYNl(context);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public ThreatDetectionStatus getThreatDetectionStatus() {
        net.one97.paytm.pps.NUIvmoc nUIvmoc = net.one97.paytm.pps.NUIvmoc.eszJ2B0a;
        return new ThreatDetectionStatus(nUIvmoc.mTWLV(), nUIvmoc.qLLw0g(), nUIvmoc.q1ORKN(), nUIvmoc.uTIfLNK0());
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public Date getTrueTimeDate() {
        return ZQB7k.eszJ2B0a.zDWsfFRp();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public long getTrueTimeEpochMillis() {
        return ZQB7k.eszJ2B0a.ivfTYNl();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public String getUniqueDeviceId(Context context, TelephonyManager inTelephonyManger) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strHOK23P5 = p497q7.LNd998w.hOK23P5(context, inTelephonyManger);
        Intrinsics.checkNotNullExpressionValue(strHOK23P5, "getUniqueDeviceId(...)");
        return strHOK23P5;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public int getVersionCode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CJRJarvisApplication.INSTANCE.aXYSYCVY().getCurrentVersionCodeNumber();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public String getVersionName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strANB31q = p497q7.Lx1jI.aNB31q(context);
        Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
        return strANB31q;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public void handleScreenshotMode(Activity activity, String screenshotMode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(screenshotMode, "screenshotMode");
        p497q7.Lx1jI.pYrsb(activity, q7.Lx1jI.AAnYcst.valueOf(getModeMapping(screenshotMode)));
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public boolean isScreenRecordingAllowed(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p497q7.Lx1jI.ytuWpJ(context);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public boolean isStagingApp() {
        return Lp.RFQ3AA8.eLbhX59K();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public boolean isUltraEnabled() {
        return CJRJarvisApplication.INSTANCE.ivfTYNl();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public boolean isUserSignedIn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p497q7.Lx1jI.ywA25jds(context);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public boolean performHapticFeedback(View view, String feedbackType) {
        p555s5.AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        switch (feedbackType) {
            case "success":
                aAnYcst = p555s5.AAnYcst.NOTIFICATION_SUCCESS;
                break;
            case "medium":
                aAnYcst = p555s5.AAnYcst.IMPACT_MEDIUM;
                break;
            case "error":
                aAnYcst = p555s5.AAnYcst.NOTIFICATION_ERROR;
                break;
            case "heavy":
                aAnYcst = p555s5.AAnYcst.IMPACT_HEAVY;
                break;
            case "light":
                aAnYcst = p555s5.AAnYcst.IMPACT_LIGHT;
                break;
            default:
                return false;
        }
        return p555s5.MY3jR.eszJ2B0a.eszJ2B0a(view, aAnYcst);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public ArrayList<ShortcutInfo> provideAlreadyExistingAppShortcuts(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AppShortcuts.osx7Pl0E(context);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public void setWebViewDebuggableConfig() {
        if (p480pl.MY3jR.zPJpxWz()) {
            WebView.setWebContentsDebuggingEnabled(false);
        } else {
            WebView.setWebContentsDebuggingEnabled(isBuildTypeLaunchTime());
        }
        isBuildTypeLaunchTime();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public void updateLocationInPref(Context context, Location location) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(location, "location");
        p497q7.Lx1jI.tsmgBj0M(context, location);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider
    public void showSessionTimeOutPopup(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, dmEsJK.bFAxcOERwrW);
        p227hc.LNd998w.rtsRj(activity, false);
        final JmXmcSi jmXmcSi = new JmXmcSi(activity);
        jmXmcSi.setTitle(activity.getResources().getString(R.string.jr_h5_sessionTimeOutTitle));
        jmXmcSi.zDWsfFRp(activity.getResources().getString(R.string.jr_h5_sessionTimeOutMessage));
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-3, activity.getResources().getString(R.string.jr_h5_OK), new View.OnClickListener() { // from class: net.one97.paytm.phoenix.provider.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmAppUtilityProvider.showSessionTimeOutPopup$lambda$0(jmXmcSi, activity, view);
            }
        });
        jmXmcSi.show();
    }
}
