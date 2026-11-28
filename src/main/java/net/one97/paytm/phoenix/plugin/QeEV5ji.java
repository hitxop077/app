package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.util.Base64;
import android.webkit.URLUtil;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class QeEV5ji extends net.one97.paytm.phoenix.core.AAnYcst {
    public final kotlinx.coroutines.QChIE25g njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements MY3jR {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ ShortcutManager eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ Activity zDWsfFRp;

        public AAnYcst(H5Event h5Event, ShortcutManager shortcutManager, Activity activity, String str, String str2, String str3, String str4, String str5) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = shortcutManager;
            this.zDWsfFRp = activity;
            this.ivfTYNl = str;
            this.osx7Pl0E = str2;
            this.dUI84 = str3;
            this.oZ7qYn = str4;
            this.rjljd6i = str5;
        }

        @Override // net.one97.paytm.phoenix.plugin.QeEV5ji.MY3jR
        public void eszJ2B0a(Bitmap bitmap) throws JSONException {
            if (bitmap == null) {
                QeEV5ji.this.sendError(this.aXYSYCVY, Fi.AAnYcst.UNKNOWN_ERROR, "bitmap downloading failed");
            } else {
                QeEV5ji.this.rJCQt16(this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, bitmap);
                QeEV5ji.this.jAM6dcNA(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.osx7Pl0E);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public LNd998w(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixAppShortcutPlugin", th2 + " handled !");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface MY3jR {
        void eszJ2B0a(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
        final /* synthetic */ String $it;
        final /* synthetic */ MY3jR $listener;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
            final /* synthetic */ String $it;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String str, Ref.ObjectRef<Bitmap> objectRef, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$it = str;
                this.$bitmap = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$it, this.$bitmap, continuation);
            }

            /* JADX WARN: Type inference failed for: r5v7, types: [T, android.graphics.Bitmap] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.$it).openConnection());
                uRLConnection.setConnectTimeout(ModuleDescriptor.MODULE_VERSION);
                uRLConnection.setReadTimeout(ModuleDescriptor.MODULE_VERSION);
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("fetchBitmap", "load image length " + uRLConnection.getContentLength());
                this.$bitmap.element = BitmapFactory.decodeStream(uRLConnection.getInputStream());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(MY3jR mY3jR, Ref.ObjectRef<Bitmap> objectRef, String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$listener = mY3jR;
            this.$bitmap = objectRef;
            this.$it = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$listener, this.$bitmap, this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                MY3jR mY3jR = new MY3jR(this.$it, this.$bitmap, null);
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
            this.$listener.eszJ2B0a(this.$bitmap.element);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public QeEV5ji() {
        super("createAppShortcut");
        this.njNibPNp = new LNd998w(kotlinx.coroutines.QChIE25g.mK94T);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixAppUtilityProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixAppUtilityProvider == null) {
                sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'AppShortCutProvider'");
                return false;
            }
            FragmentActivity containerActivity = getContainerActivity();
            if (containerActivity != null) {
                return rtsRj(event, phoenixAppUtilityProvider, containerActivity);
            }
        }
        return false;
    }

    public final void jAM6dcNA(H5Event h5Event, ShortcutManager shortcutManager, Activity activity, String str) throws JSONException {
        if (shortcutManager.isRequestPinShortcutSupported()) {
            jjawpar2.GU39Hcg.eszJ2B0a();
            ShortcutInfo shortcutInfoBuild = jjawpar2.AAnYcst.eszJ2B0a(activity, str).build();
            Intrinsics.checkNotNullExpressionValue(shortcutInfoBuild, "build(...)");
            shortcutManager.requestPinShortcut(shortcutInfoBuild, PendingIntent.getBroadcast(activity, 0, shortcutManager.createShortcutResultIntent(shortcutInfoBuild), 67108864).getIntentSender());
            addDataInResult("success", Boolean.TRUE);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        }
    }

    public final void oyaOvpOs(String str, MY3jR mY3jR) {
        if (str != null) {
            if (StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), this.njNibPNp, null, new RFQ3AA8(mY3jR, new Ref.ObjectRef(), str, null), 2, null);
            } else {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "decodeByteArray(...)");
                mY3jR.eszJ2B0a(bitmapDecodeByteArray);
            }
        }
    }

    public final void rJCQt16(ShortcutManager shortcutManager, Activity activity, String str, String str2, String str3, String str4, String str5, Bitmap bitmap) {
        Intent intentForMiniAppDeeplink;
        ArrayList arrayList = new ArrayList();
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAppUtilityProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAppUtilityProvider != null) {
            intentForMiniAppDeeplink = phoenixAppUtilityProvider.getIntentForMiniAppDeeplink(str, activity);
            ArrayList<ShortcutInfo> arrayListProvideAlreadyExistingAppShortcuts = phoenixAppUtilityProvider.provideAlreadyExistingAppShortcuts(activity);
            if (arrayListProvideAlreadyExistingAppShortcuts != null) {
                Iterator<T> it2 = arrayListProvideAlreadyExistingAppShortcuts.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Sk4GIh.eszJ2B0a(it2.next()));
                }
            }
        } else {
            intentForMiniAppDeeplink = null;
        }
        jjawpar2.GU39Hcg.eszJ2B0a();
        ShortcutInfo.Builder builderEszJ2B0a = jjawpar2.AAnYcst.eszJ2B0a(activity, str2);
        if (str3 == null) {
            str3 = "";
        }
        ShortcutInfo.Builder shortLabel = builderEszJ2B0a.setShortLabel(str3);
        if (str4 == null) {
            str4 = "";
        }
        ShortcutInfo.Builder longLabel = shortLabel.setLongLabel(str4);
        if (str5 == null) {
            str5 = "";
        }
        ShortcutInfo.Builder icon = longLabel.setDisabledMessage(str5).setIcon(Icon.createWithBitmap(bitmap));
        Intrinsics.checkNotNull(intentForMiniAppDeeplink);
        ShortcutInfo shortcutInfoBuild = icon.setIntent(intentForMiniAppDeeplink).build();
        Intrinsics.checkNotNullExpressionValue(shortcutInfoBuild, "build(...)");
        arrayList.add(shortcutInfoBuild);
        shortcutManager.setDynamicShortcuts(arrayList);
    }

    public final boolean rtsRj(H5Event h5Event, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity) throws JSONException {
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("uniqueId") : null;
        String strOptString2 = params != null ? params.optString("shortLabel") : null;
        String strOptString3 = params != null ? params.optString("longLabel") : null;
        String strOptString4 = params != null ? params.optString("deeplink") : null;
        Object objOpt = params != null ? params.opt("disabledMessage") : null;
        String str = objOpt instanceof String ? (String) objOpt : null;
        if (str == null) {
            str = "disabled";
        }
        String str2 = str;
        String strOptString5 = params != null ? params.optString("image") : null;
        if (strOptString4 == null || StringsKt.isBlank(strOptString4) || strOptString == null || StringsKt.isBlank(strOptString) || strOptString2 == null || StringsKt.isBlank(strOptString2) || strOptString3 == null || StringsKt.isBlank(strOptString3) || StringsKt.isBlank(str2) || strOptString5 == null || StringsKt.isBlank(strOptString5)) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "Message empty!");
            return false;
        }
        if (URLUtil.isHttpUrl(strOptString5)) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "http url not allowed!");
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT < 26) {
                sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "Not supported");
                return false;
            }
            ShortcutManager shortcutManagerEszJ2B0a = jjawpar2.O5Z56VT6.eszJ2B0a(activity.getSystemService(jjawpar2.NUIvmoc.eszJ2B0a()));
            if (shortcutManagerEszJ2B0a == null) {
                return true;
            }
            oyaOvpOs(strOptString5, new AAnYcst(h5Event, shortcutManagerEszJ2B0a, activity, strOptString4, strOptString, strOptString2, strOptString3, str2));
            return true;
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixAppShortcutPlugin", String.valueOf(e10.getMessage()));
            sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "Not supported");
            return false;
        }
    }
}
