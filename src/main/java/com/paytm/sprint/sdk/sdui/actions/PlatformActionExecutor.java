package com.paytm.sprint.sdk.sdui.actions;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.sprint.sdk.BottomSheetDismissPolicyKt;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.SprintActivity;
import com.paytm.sprint.sdk.SprintBottomSheetFragment;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintDeeplinkHandlerKt;
import com.paytm.sprint.sdk.SprintDialogFragment;
import com.paytm.sprint.sdk.SprintModalHeightCache;
import com.paytm.sprint.sdk.SprintModalHeightCacheKt;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintPlatformUI;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.delegates.CustomActionRegistry;
import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.platform.PlatformContextHolder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001J\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J0\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0018J4\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001fJ\u000e\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0011Jh\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010\u00112\b\u0010&\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001f2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0086@¢\u0006\u0002\u0010,Jh\u0010-\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010\u00112\b\u0010&\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001f2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0086@¢\u0006\u0002\u0010,J\u000e\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0011J\b\u00100\u001a\u00020\u000bH\u0007J\u000e\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u000202J\u0010\u00103\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u0006\u00104\u001a\u00020\u000bJ\u001c\u00105\u001a\u00020\u000b2\f\u00106\u001a\b\u0012\u0004\u0012\u000208072\u0006\u00109\u001a\u00020\u0011J\u000e\u0010:\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0011J\u0016\u0010<\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0011J:\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010?2\u0006\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u00112\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001fH\u0086@¢\u0006\u0002\u0010CJ\n\u0010D\u001a\u0004\u0018\u00010\u000eH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006F"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/PlatformActionExecutor;", "", "<init>", "()V", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setFragmentActivity", "", "activity", "getFragmentActivity", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "showToast", "message", "", "isLong", "", "showDialog", "title", "confirmText", "cancelText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openSprintUI", "layout", "Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "data", "Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "params", "", "openSprintDeeplink", "deeplinkUrl", "openSprintDialog", "layoutUrl", "dataUrl", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "dataType", "resultKey", "parentStateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "parentActionDispatcher", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openSprintBottomSheet", "openDeeplink", "url", "goBack", "options", "Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "suppressCloseTransition", "finishHost", "vibrate", "pattern", "", "", "type", "copyToClipboard", "value", "log", "level", "executeCustomAction", "Lcom/paytm/sprint/sdk/ResponseResult;", "delegateKey", "method", "args", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlatformContext", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlatformActionExecutor {
    private static WeakReference<Context> appContextRef;
    private FragmentActivity fragmentActivity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/PlatformActionExecutor$Companion;", "", "<init>", "()V", "appContextRef", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "initialize", "", "context", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void initialize(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            PlatformActionExecutor.appContextRef = new WeakReference(context.getApplicationContext());
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.PlatformActionExecutor$openSprintBottomSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.PlatformActionExecutor", f = "ActionExecutor.android.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {275}, m = "openSprintBottomSheet", n = {"this", "layoutUrl", "dataUrl", "resultKey", "parentStateProvider", "parentActionDispatcher", "activity", "sprintModel", "model", "cacheKey"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlatformActionExecutor.this.openSprintBottomSheet(null, null, null, null, null, null, null, null, null, this);
        }
    }

    private final Context getContext() {
        WeakReference<Context> weakReference = appContextRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private final PlatformContext getPlatformContext() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity != null) {
            return new PlatformContext(fragmentActivity);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openSprintBottomSheet$lambda$10(final FragmentActivity fragmentActivity, final SprintBottomSheetFragment sprintBottomSheetFragment, final String str, final String str2, final PlatformActionExecutor platformActionExecutor) {
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        final FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        try {
            sprintBottomSheetFragment.show(supportFragmentManager, "SprintBottomSheet");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Opening SprintBottomSheet: layout=");
            sb2.append(str);
            sb2.append(", data=");
            sb2.append(str2);
        } catch (IllegalStateException unused) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.paytm.sprint.sdk.sdui.actions.Jg4Z0Io9
                @Override // java.lang.Runnable
                public final void run() {
                    PlatformActionExecutor.openSprintBottomSheet$lambda$10$lambda$9(fragmentActivity, sprintBottomSheetFragment, supportFragmentManager, str, str2, platformActionExecutor);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openSprintBottomSheet$lambda$10$lambda$9(FragmentActivity fragmentActivity, SprintBottomSheetFragment sprintBottomSheetFragment, FragmentManager fragmentManager, String str, String str2, PlatformActionExecutor platformActionExecutor) {
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        try {
            sprintBottomSheetFragment.show(fragmentManager, "SprintBottomSheet");
        } catch (IllegalStateException e10) {
            e10.getMessage();
            platformActionExecutor.showToast("Error opening bottom sheet: " + e10.getMessage(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openSprintDialog$lambda$6(final FragmentActivity fragmentActivity, final SprintDialogFragment sprintDialogFragment, final String str, final String str2, final PlatformActionExecutor platformActionExecutor) {
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        final FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        try {
            sprintDialogFragment.show(supportFragmentManager, "SprintDialog");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Opening SprintDialog: layout=");
            sb2.append(str);
            sb2.append(", data=");
            sb2.append(str2);
        } catch (IllegalStateException unused) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.paytm.sprint.sdk.sdui.actions.AXWzg4r
                @Override // java.lang.Runnable
                public final void run() {
                    PlatformActionExecutor.openSprintDialog$lambda$6$lambda$5(fragmentActivity, sprintDialogFragment, supportFragmentManager, str, str2, platformActionExecutor);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openSprintDialog$lambda$6$lambda$5(FragmentActivity fragmentActivity, SprintDialogFragment sprintDialogFragment, FragmentManager fragmentManager, String str, String str2, PlatformActionExecutor platformActionExecutor) {
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        try {
            sprintDialogFragment.show(fragmentManager, "SprintDialog");
        } catch (IllegalStateException e10) {
            e10.getMessage();
            platformActionExecutor.showToast("Error opening dialog: " + e10.getMessage(), false);
        }
    }

    public static /* synthetic */ void showToast$default(PlatformActionExecutor platformActionExecutor, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        platformActionExecutor.showToast(str, z10);
    }

    private final void suppressCloseTransition(FragmentActivity activity) {
        if (Build.VERSION.SDK_INT >= 34) {
            activity.overrideActivityTransition(1, 0, 0);
        } else {
            activity.overridePendingTransition(0, 0);
        }
    }

    public final boolean copyToClipboard(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Context context = getContext();
        if (context == null) {
            return false;
        }
        try {
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Copied Text", value));
            return true;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final Object executeCustomAction(String str, String str2, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
        return CustomActionRegistry.INSTANCE.execute(getPlatformContext(), str, str2, map, continuation);
    }

    public final void finishHost() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity != null) {
            fragmentActivity.finish();
            Reflection.getOrCreateKotlinClass(fragmentActivity.getClass()).getSimpleName();
        }
    }

    public final PlatformContext getFragmentActivity() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity != null) {
            return new PlatformContext(fragmentActivity);
        }
        return null;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use goBack(options) so future platform behaviour needs no new overloads.", replaceWith = @ReplaceWith(expression = "goBack(ActionOptions())", imports = {}))
    public final void goBack() {
        goBack(new ActionOptions(false, (AndroidActionOptions) null, (IosActionOptions) null, 7, (DefaultConstructorMarker) null));
    }

    public final void log(String message, String level) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(level, "level");
        String lowerCase = level.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 100:
                str = "d";
                break;
            case 101:
                str = "e";
                break;
            case 105:
                str = "i";
                break;
            case 119:
                str = "w";
                break;
            case 3237038:
                str = p497q7.SFMiYa.KEY_SEATS_INFO;
                break;
            case 3641990:
                str = "warn";
                break;
            case 95458899:
                str = "debug";
                break;
            case 96784904:
                str = AddMoneyConstants.THIRD_PARTY_ERROR;
                break;
            case 1124446108:
                str = "warning";
                break;
            default:
                return;
        }
        lowerCase.equals(str);
    }

    public final void openDeeplink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(url, "sprint://back")) {
            goBack();
            return;
        }
        Context context = this.fragmentActivity;
        if (context == null) {
            context = getContext();
        }
        if (context != null) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
                if (Intrinsics.areEqual(context, getContext())) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                Unit unit = Unit.INSTANCE;
            } catch (Exception e10) {
                String message = e10.getMessage();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Error opening deeplink: ");
                sb2.append(message);
            }
        }
    }

    public final void openSprintDeeplink(String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        PlatformContext fragmentActivity = getFragmentActivity();
        if (fragmentActivity == null && (fragmentActivity = PlatformContextHolder.INSTANCE.getContext()) == null) {
            throw new IllegalStateException("PlatformContext not initialized. Call SprintSDK.init(context, config) first.");
        }
        if (!StringsKt.contains$default((CharSequence) deeplinkUrl, (CharSequence) "://", false, 2, (Object) null)) {
            deeplinkUrl = "paytmmp://sprint?data=" + deeplinkUrl;
        }
        Pair<Boolean, String> pairHandleDeeplinkWithError = SprintDeeplinkHandlerKt.handleDeeplinkWithError(fragmentActivity, deeplinkUrl);
        boolean zBooleanValue = pairHandleDeeplinkWithError.component1().booleanValue();
        String strComponent2 = pairHandleDeeplinkWithError.component2();
        if (zBooleanValue) {
            return;
        }
        if (strComponent2 == null) {
            strComponent2 = "Failed to launch screen from deeplink";
        }
        showToast(strComponent2, false);
        throw new IllegalStateException("Failed to launch Sprint screen from deeplink: " + strComponent2);
    }

    public final Object openSprintDialog(final String str, final String str2, String str3, String str4, String str5, Map<String, String> map, String str6, StateProvider stateProvider, ActionDispatcher actionDispatcher, Continuation<? super Unit> continuation) {
        final PlatformActionExecutor platformActionExecutor = this;
        final FragmentActivity fragmentActivity = platformActionExecutor.fragmentActivity;
        if (fragmentActivity == null) {
            return Unit.INSTANCE;
        }
        try {
            final SprintDialogFragment sprintDialogFragmentNewInstance$default = SprintDialogFragment.Companion.newInstance$default(SprintDialogFragment.INSTANCE, fragmentActivity, SprintModelParcelable.INSTANCE.fromSprintModel(new SprintModel(new LayoutConfig(str, (String) null, str3, (String) null, MapsKt.emptyMap(), 2, (DefaultConstructorMarker) null), new DataConfig(str2, null, str4, null, MapsKt.emptyMap(), null, 34, null), str5, map, null, null, null, null, null, 496, null)), str6, stateProvider, actionDispatcher, null, 32, null);
            Handler handler = new Handler(Looper.getMainLooper());
            try {
                Runnable runnable = new Runnable() { // from class: com.paytm.sprint.sdk.sdui.actions.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlatformActionExecutor.openSprintDialog$lambda$6(fragmentActivity, sprintDialogFragmentNewInstance$default, str, str2, platformActionExecutor);
                    }
                };
                platformActionExecutor = platformActionExecutor;
                handler.post(runnable);
            } catch (Exception e10) {
                e = e10;
                platformActionExecutor = platformActionExecutor;
                e.getMessage();
                platformActionExecutor.showToast("Error opening dialog: " + e.getMessage(), false);
            }
        } catch (Exception e11) {
            e = e11;
        }
        return Unit.INSTANCE;
    }

    public final void openSprintUI(LayoutConfig layout, DataConfig data, String title, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = this.fragmentActivity;
        if (context == null) {
            context = getContext();
        }
        if (context != null) {
            try {
                Intent intentCreateIntent = SprintActivity.INSTANCE.createIntent(context, SprintModelParcelable.INSTANCE.fromSprintModel(new SprintModel(layout, data, title, params, null, null, null, null, null, 496, null)));
                if (Intrinsics.areEqual(context, getContext())) {
                    intentCreateIntent.addFlags(268435456);
                }
                context.startActivity(intentCreateIntent);
                String layoutUrl = layout.getLayoutUrl();
                String layoutType = layout.getLayoutType();
                String str = "auto";
                if (layoutType == null) {
                    layoutType = "auto";
                }
                String dataUrl = data.getDataUrl();
                String dataType = data.getDataType();
                if (dataType != null) {
                    str = dataType;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Opening SprintUI: layout=");
                sb2.append(layoutUrl);
                sb2.append(" (");
                sb2.append(layoutType);
                sb2.append("), data=");
                sb2.append(dataUrl);
                sb2.append(" (");
                sb2.append(str);
                sb2.append(")");
            } catch (Exception e10) {
                e10.getMessage();
                showToast("Error opening screen: " + e10.getMessage(), false);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void setFragmentActivity(Object activity) {
        this.fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
    }

    public final Object showDialog(String str, String str2, String str3, String str4, Continuation<? super Boolean> continuation) {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        Result.Companion companion = Result.INSTANCE;
        vI3TfJlk.resumeWith(Result.m429constructorimpl(Boxing.boxBoolean(true)));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void showToast(String message, boolean isLong) {
        Intrinsics.checkNotNullParameter(message, "message");
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        SprintPlatformUI platformUI = config != null ? config.getPlatformUI() : null;
        if (platformUI != null) {
            platformUI.showToast(message, isLong);
            return;
        }
        Context context = getContext();
        if (context != null) {
            Toast.makeText(context, message, isLong ? 1 : 0).show();
        }
    }

    public final void vibrate(List<Long> pattern, String type) {
        Vibrator defaultVibrator;
        VibrationEffect vibrationEffectCreateWaveform;
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = getContext();
        if (context != null) {
            try {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 31) {
                    Object systemService = context.getSystemService("vibrator_manager");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                    defaultVibrator = com.paytm.android.pd.scanner.ui.AXWzg4r.eszJ2B0a(systemService).getDefaultVibrator();
                } else {
                    Object systemService2 = context.getSystemService("vibrator");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                    defaultVibrator = (Vibrator) systemService2;
                }
                Intrinsics.checkNotNull(defaultVibrator);
                if (i10 >= 26) {
                    String lowerCase = type.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != -1349088399) {
                        if (iHashCode != 99152071) {
                            vibrationEffectCreateWaveform = (iHashCode == 102970646 && lowerCase.equals("light")) ? VibrationEffect.createOneShot(50L, -1) : VibrationEffect.createOneShot(100L, -1);
                        } else if (lowerCase.equals("heavy")) {
                            vibrationEffectCreateWaveform = VibrationEffect.createOneShot(200L, -1);
                        }
                    } else if (lowerCase.equals("custom")) {
                        long[] longArray = CollectionsKt.toLongArray(pattern);
                        int length = longArray.length;
                        int[] iArr = new int[length];
                        for (int i11 = 0; i11 < length; i11++) {
                            iArr[i11] = -1;
                        }
                        vibrationEffectCreateWaveform = VibrationEffect.createWaveform(longArray, iArr, -1);
                    }
                    defaultVibrator.vibrate(vibrationEffectCreateWaveform);
                } else {
                    Long l10 = (Long) CollectionsKt.firstOrNull((List) pattern);
                    defaultVibrator.vibrate(l10 != null ? l10.longValue() : 100L);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Exception e10) {
                String message = e10.getMessage();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Error vibrating: ");
                sb2.append(message);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public final void goBack(ActionOptions options) {
        boolean zIsFinishing;
        Intrinsics.checkNotNullParameter(options, "options");
        Objects.toString(options);
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity != null) {
            AndroidActionOptions android2 = options.getAndroid();
            if (android2 != null) {
                zIsFinishing = true;
                if (android2.getFinishActivity()) {
                    fragmentActivity.finish();
                    Reflection.getOrCreateKotlinClass(fragmentActivity.getClass()).getSimpleName();
                } else {
                    fragmentActivity.getOnBackPressedDispatcher().q1ORKN();
                    Reflection.getOrCreateKotlinClass(fragmentActivity.getClass()).getSimpleName();
                    zIsFinishing = fragmentActivity.isFinishing();
                }
            } else {
                fragmentActivity.getOnBackPressedDispatcher().q1ORKN();
                Reflection.getOrCreateKotlinClass(fragmentActivity.getClass()).getSimpleName();
                zIsFinishing = fragmentActivity.isFinishing();
            }
            if (options.getAnimated() || !zIsFinishing) {
                return;
            }
            suppressCloseTransition(fragmentActivity);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0124  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object openSprintBottomSheet(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, StateProvider stateProvider, ActionDispatcher actionDispatcher, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        FragmentActivity fragmentActivity;
        PlatformActionExecutor platformActionExecutor;
        SprintModelParcelable sprintModelParcelableFromSprintModel;
        String str7;
        String str8;
        String str9;
        Integer num;
        StateProvider stateProvider2;
        ActionDispatcher actionDispatcher2;
        SprintModel sprintModel;
        String str10;
        final PlatformActionExecutor platformActionExecutor2;
        String str11;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object height = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(height);
                fragmentActivity = this.fragmentActivity;
                if (fragmentActivity == null) {
                    return Unit.INSTANCE;
                }
                try {
                    SprintModel sprintModel2 = new SprintModel(new LayoutConfig(str, (String) null, str3, (String) null, MapsKt.emptyMap(), 2, (DefaultConstructorMarker) null), new DataConfig(str2, null, str4, null, MapsKt.emptyMap(), null, 34, null), str5, map, null, null, null, null, null, 496, null);
                    sprintModelParcelableFromSprintModel = SprintModelParcelable.INSTANCE.fromSprintModel(sprintModel2);
                    if (Intrinsics.areEqual(sprintModel2.getExtras().get(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY), "wrap_content")) {
                        SprintModalHeightCache sprintModalHeightCache = SprintModalHeightCache.INSTANCE;
                        String strGenerateCacheKey = sprintModalHeightCache.generateCacheKey(sprintModel2, "bs");
                        anonymousClass1.L$0 = this;
                        str7 = str;
                        anonymousClass1.L$1 = str7;
                        str8 = str2;
                        anonymousClass1.L$2 = str8;
                        str9 = str6;
                        anonymousClass1.L$3 = str9;
                        anonymousClass1.L$4 = stateProvider;
                        anonymousClass1.L$5 = actionDispatcher;
                        anonymousClass1.L$6 = fragmentActivity;
                        anonymousClass1.L$7 = sprintModel2;
                        anonymousClass1.L$8 = sprintModelParcelableFromSprintModel;
                        anonymousClass1.L$9 = strGenerateCacheKey;
                        anonymousClass1.label = 1;
                        height = sprintModalHeightCache.getHeight(fragmentActivity, strGenerateCacheKey, anonymousClass1);
                        if (height == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        platformActionExecutor = this;
                        sprintModel = sprintModel2;
                        str10 = strGenerateCacheKey;
                        stateProvider2 = stateProvider;
                        actionDispatcher2 = actionDispatcher;
                    } else {
                        str7 = str;
                        str8 = str2;
                        str9 = str6;
                        num = null;
                        platformActionExecutor = this;
                        stateProvider2 = stateProvider;
                        actionDispatcher2 = actionDispatcher;
                    }
                    final FragmentActivity fragmentActivity2 = fragmentActivity;
                    String str12 = str9;
                    final SprintBottomSheetFragment sprintBottomSheetFragmentNewInstance = SprintBottomSheetFragment.INSTANCE.newInstance(fragmentActivity2, sprintModelParcelableFromSprintModel, str12, stateProvider2, actionDispatcher2, num);
                    platformActionExecutor2 = platformActionExecutor;
                    final String str13 = str7;
                    final String str14 = str8;
                    platformActionExecutor = platformActionExecutor2;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.paytm.sprint.sdk.sdui.actions.JmXmcSi
                        @Override // java.lang.Runnable
                        public final void run() {
                            PlatformActionExecutor.openSprintBottomSheet$lambda$10(fragmentActivity2, sprintBottomSheetFragmentNewInstance, str13, str14, platformActionExecutor2);
                        }
                    });
                } catch (Exception e10) {
                    e = e10;
                    platformActionExecutor = this;
                    e.getMessage();
                    platformActionExecutor.showToast("Error opening bottom sheet: " + e.getMessage(), false);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str10 = (String) anonymousClass1.L$9;
            sprintModelParcelableFromSprintModel = (SprintModelParcelable) anonymousClass1.L$8;
            sprintModel = (SprintModel) anonymousClass1.L$7;
            fragmentActivity = (FragmentActivity) anonymousClass1.L$6;
            actionDispatcher2 = (ActionDispatcher) anonymousClass1.L$5;
            stateProvider2 = (StateProvider) anonymousClass1.L$4;
            String str15 = (String) anonymousClass1.L$3;
            str8 = (String) anonymousClass1.L$2;
            String str16 = (String) anonymousClass1.L$1;
            platformActionExecutor = (PlatformActionExecutor) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(height);
                str9 = str15;
                str7 = str16;
            } catch (Exception e11) {
                e = e11;
                e.getMessage();
                platformActionExecutor.showToast("Error opening bottom sheet: " + e.getMessage(), false);
                return Unit.INSTANCE;
            }
            platformActionExecutor = platformActionExecutor2;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.paytm.sprint.sdk.sdui.actions.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    PlatformActionExecutor.openSprintBottomSheet$lambda$10(fragmentActivity2, sprintBottomSheetFragmentNewInstance, str13, str14, platformActionExecutor2);
                }
            });
        } catch (Exception e12) {
            e = e12;
            platformActionExecutor = platformActionExecutor2;
            e.getMessage();
            platformActionExecutor.showToast("Error opening bottom sheet: " + e.getMessage(), false);
        }
        Integer num2 = (Integer) height;
        String str17 = sprintModel.getExtras().get("screen");
        if (str17 == null) {
            str17 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
        if (num2 != null) {
            str11 = num2.intValue() + "px";
            if (str11 == null) {
                str11 = "miss";
            }
        } else {
            str11 = "miss";
        }
        SprintModalHeightCacheKt.logModalHeight("[bs key=" + str10 + " screen=" + str17 + cGjUweLtXwkulA.telcCodOEaS + str11);
        num = (Integer) height;
        final FragmentActivity fragmentActivity3 = fragmentActivity;
        String str18 = str9;
        final SprintBottomSheetFragment sprintBottomSheetFragmentNewInstance2 = SprintBottomSheetFragment.INSTANCE.newInstance(fragmentActivity3, sprintModelParcelableFromSprintModel, str18, stateProvider2, actionDispatcher2, num);
        platformActionExecutor2 = platformActionExecutor;
        final String str19 = str7;
        final String str110 = str8;
        return Unit.INSTANCE;
    }
}
