package com.paytm.sprint.sdk;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt;
import com.paytm.sprint.sdk.sdui.actions.PlatformActionExecutor;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¨\u0006\f"}, d2 = {"decodeBase64", "", "base64String", "", "launchSprintScreen", "", "context", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "model", "Lcom/paytm/sprint/sdk/SprintModel;", "launchSprintBottomSheet", "launchSprintDialog", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintDeeplinkHandler_androidKt {

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintDeeplinkHandler_androidKt$launchSprintBottomSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintDeeplinkHandler_androidKt$launchSprintBottomSheet$1", f = "SprintDeeplinkHandler.android.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"key"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ PlatformContext $context;
        final /* synthetic */ SprintModel $model;
        final /* synthetic */ SprintModelParcelable $parcelable;
        final /* synthetic */ ActionDispatcher $parentActionDispatcher;
        final /* synthetic */ StateProvider $parentStateProvider;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SprintModel sprintModel, FragmentActivity fragmentActivity, SprintModelParcelable sprintModelParcelable, StateProvider stateProvider, ActionDispatcher actionDispatcher, PlatformContext platformContext, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$model = sprintModel;
            this.$activity = fragmentActivity;
            this.$parcelable = sprintModelParcelable;
            this.$parentStateProvider = stateProvider;
            this.$parentActionDispatcher = actionDispatcher;
            this.$context = platformContext;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3(final FragmentActivity fragmentActivity, final SprintBottomSheetFragment sprintBottomSheetFragment, final PlatformContext platformContext, final SprintModel sprintModel) {
            if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                return;
            }
            try {
                sprintBottomSheetFragment.show(fragmentActivity.getSupportFragmentManager(), "SprintBottomSheet");
            } catch (IllegalStateException unused) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.paytm.sprint.sdk.AXWzg4r
                    @Override // java.lang.Runnable
                    public final void run() {
                        SprintDeeplinkHandler_androidKt.AnonymousClass1.invokeSuspend$lambda$3$lambda$2(fragmentActivity, sprintBottomSheetFragment, platformContext, sprintModel);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$lambda$2(FragmentActivity fragmentActivity, SprintBottomSheetFragment sprintBottomSheetFragment, PlatformContext platformContext, SprintModel sprintModel) {
            if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                return;
            }
            try {
                sprintBottomSheetFragment.show(fragmentActivity.getSupportFragmentManager(), "SprintBottomSheet");
            } catch (IllegalStateException e10) {
                e10.getMessage();
                SprintDeeplinkHandler_androidKt.launchSprintScreen(platformContext, sprintModel);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$model, this.$activity, this.$parcelable, this.$parentStateProvider, this.$parentActionDispatcher, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0078  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num;
            String str;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.$model.getExtras().get(COsHXoE.jnlFRyGnhbpH), "wrap_content")) {
                    SprintModalHeightCache sprintModalHeightCache = SprintModalHeightCache.INSTANCE;
                    String strGenerateCacheKey = sprintModalHeightCache.generateCacheKey(this.$model, "bs");
                    FragmentActivity fragmentActivity = this.$activity;
                    this.L$0 = strGenerateCacheKey;
                    this.label = 1;
                    obj = sprintModalHeightCache.getHeight(fragmentActivity, strGenerateCacheKey, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strGenerateCacheKey;
                } else {
                    num = null;
                }
                final SprintBottomSheetFragment sprintBottomSheetFragmentNewInstance = SprintBottomSheetFragment.INSTANCE.newInstance(this.$activity, this.$parcelable, "deeplinkResult", this.$parentStateProvider, this.$parentActionDispatcher, num);
                Handler handler = new Handler(Looper.getMainLooper());
                final FragmentActivity fragmentActivity2 = this.$activity;
                final PlatformContext platformContext = this.$context;
                final SprintModel sprintModel = this.$model;
                handler.post(new Runnable() { // from class: com.paytm.sprint.sdk.JmXmcSi
                    @Override // java.lang.Runnable
                    public final void run() {
                        SprintDeeplinkHandler_androidKt.AnonymousClass1.invokeSuspend$lambda$3(fragmentActivity2, sprintBottomSheetFragmentNewInstance, platformContext, sprintModel);
                    }
                });
                return Unit.INSTANCE;
            }
            num = (Integer) obj;
            String str3 = this.$model.getExtras().get("screen");
            if (str3 == null) {
                str3 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
            }
            if (num != null) {
                str2 = num.intValue() + "px";
                if (str2 == null) {
                    str2 = "miss";
                }
            } else {
                str2 = "miss";
            }
            SprintModalHeightCacheKt.logModalHeight("[bs key=" + str + " screen=" + str3 + "] launch seed pre-read=" + str2);
            final SprintBottomSheetFragment sprintBottomSheetFragmentNewInstance2 = SprintBottomSheetFragment.INSTANCE.newInstance(this.$activity, this.$parcelable, "deeplinkResult", this.$parentStateProvider, this.$parentActionDispatcher, num);
            Handler handler2 = new Handler(Looper.getMainLooper());
            final FragmentActivity fragmentActivity3 = this.$activity;
            final PlatformContext platformContext2 = this.$context;
            final SprintModel sprintModel2 = this.$model;
            handler2.post(new Runnable() { // from class: com.paytm.sprint.sdk.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    SprintDeeplinkHandler_androidKt.AnonymousClass1.invokeSuspend$lambda$3(fragmentActivity3, sprintBottomSheetFragmentNewInstance2, platformContext2, sprintModel2);
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintDeeplinkHandler_androidKt$launchSprintDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintDeeplinkHandler_androidKt$launchSprintDialog$1", f = "SprintDeeplinkHandler.android.kt", i = {0}, l = {121}, m = "invokeSuspend", n = {"key"}, s = {"L$0"})
    public static final class C24481 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ PlatformContext $context;
        final /* synthetic */ SprintModel $model;
        final /* synthetic */ SprintModelParcelable $parcelable;
        final /* synthetic */ ActionDispatcher $parentActionDispatcher;
        final /* synthetic */ StateProvider $parentStateProvider;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24481(SprintModel sprintModel, FragmentActivity fragmentActivity, SprintModelParcelable sprintModelParcelable, StateProvider stateProvider, ActionDispatcher actionDispatcher, PlatformContext platformContext, Continuation<? super C24481> continuation) {
            super(2, continuation);
            this.$model = sprintModel;
            this.$activity = fragmentActivity;
            this.$parcelable = sprintModelParcelable;
            this.$parentStateProvider = stateProvider;
            this.$parentActionDispatcher = actionDispatcher;
            this.$context = platformContext;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3(final FragmentActivity fragmentActivity, final SprintDialogFragment sprintDialogFragment, final PlatformContext platformContext, final SprintModel sprintModel) {
            if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                return;
            }
            try {
                sprintDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "SprintDialog");
            } catch (IllegalStateException unused) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.paytm.sprint.sdk.Jg4Z0Io9
                    @Override // java.lang.Runnable
                    public final void run() {
                        SprintDeeplinkHandler_androidKt.C24481.invokeSuspend$lambda$3$lambda$2(fragmentActivity, sprintDialogFragment, platformContext, sprintModel);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$lambda$2(FragmentActivity fragmentActivity, SprintDialogFragment sprintDialogFragment, PlatformContext platformContext, SprintModel sprintModel) {
            if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                return;
            }
            try {
                sprintDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "SprintDialog");
            } catch (IllegalStateException e10) {
                e10.getMessage();
                SprintDeeplinkHandler_androidKt.launchSprintScreen(platformContext, sprintModel);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24481(this.$model, this.$activity, this.$parcelable, this.$parentStateProvider, this.$parentActionDispatcher, this.$context, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0077  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num;
            String str;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.$model.getExtras().get("dialog_height"), "wrap_content")) {
                    SprintModalHeightCache sprintModalHeightCache = SprintModalHeightCache.INSTANCE;
                    String strGenerateCacheKey = sprintModalHeightCache.generateCacheKey(this.$model, "popup");
                    FragmentActivity fragmentActivity = this.$activity;
                    this.L$0 = strGenerateCacheKey;
                    this.label = 1;
                    obj = sprintModalHeightCache.getHeight(fragmentActivity, strGenerateCacheKey, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strGenerateCacheKey;
                } else {
                    num = null;
                }
                final SprintDialogFragment sprintDialogFragmentNewInstance = SprintDialogFragment.INSTANCE.newInstance(this.$activity, this.$parcelable, "deeplinkResult", this.$parentStateProvider, this.$parentActionDispatcher, num);
                Handler handler = new Handler(Looper.getMainLooper());
                final FragmentActivity fragmentActivity2 = this.$activity;
                final PlatformContext platformContext = this.$context;
                final SprintModel sprintModel = this.$model;
                handler.post(new Runnable() { // from class: com.paytm.sprint.sdk.XR9Xco
                    @Override // java.lang.Runnable
                    public final void run() {
                        SprintDeeplinkHandler_androidKt.C24481.invokeSuspend$lambda$3(fragmentActivity2, sprintDialogFragmentNewInstance, platformContext, sprintModel);
                    }
                });
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            num = (Integer) obj;
            String str3 = this.$model.getExtras().get("screen");
            if (str3 == null) {
                str3 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
            }
            if (num != null) {
                str2 = num.intValue() + "px";
                if (str2 == null) {
                    str2 = "miss";
                }
            } else {
                str2 = "miss";
            }
            SprintModalHeightCacheKt.logModalHeight("[popup key=" + str + " screen=" + str3 + "] launch seed pre-read=" + str2);
            final SprintDialogFragment sprintDialogFragmentNewInstance2 = SprintDialogFragment.INSTANCE.newInstance(this.$activity, this.$parcelable, "deeplinkResult", this.$parentStateProvider, this.$parentActionDispatcher, num);
            Handler handler2 = new Handler(Looper.getMainLooper());
            final FragmentActivity fragmentActivity3 = this.$activity;
            final PlatformContext platformContext2 = this.$context;
            final SprintModel sprintModel2 = this.$model;
            handler2.post(new Runnable() { // from class: com.paytm.sprint.sdk.XR9Xco
                @Override // java.lang.Runnable
                public final void run() {
                    SprintDeeplinkHandler_androidKt.C24481.invokeSuspend$lambda$3(fragmentActivity3, sprintDialogFragmentNewInstance2, platformContext2, sprintModel2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24481) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final byte[] decodeBase64(String base64String) {
        Intrinsics.checkNotNullParameter(base64String, "base64String");
        try {
            return Base64.decode$default(Base64.INSTANCE, base64String, 0, 0, 6, (Object) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final void launchSprintBottomSheet(PlatformContext context, SprintModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Context androidContext = context.getAndroidContext();
        FragmentActivity fragmentActivity = androidContext instanceof FragmentActivity ? (FragmentActivity) androidContext : null;
        if (fragmentActivity == null) {
            launchSprintScreen(context, model);
            return;
        }
        PlatformActionExecutor platformActionExecutor = new PlatformActionExecutor();
        platformActionExecutor.setFragmentActivity(fragmentActivity);
        Pair<StateProvider, ActionDispatcher> pairCreateDeeplinkParentContext = ActionExecutorKt.createDeeplinkParentContext(platformActionExecutor, androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity), null, null, new AnonymousClass1(model, fragmentActivity, SprintModelParcelable.INSTANCE.fromSprintModel(model), pairCreateDeeplinkParentContext.component1(), pairCreateDeeplinkParentContext.component2(), context, null), 3, null);
    }

    public static final void launchSprintDialog(PlatformContext context, SprintModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Context androidContext = context.getAndroidContext();
        FragmentActivity fragmentActivity = androidContext instanceof FragmentActivity ? (FragmentActivity) androidContext : null;
        if (fragmentActivity == null) {
            launchSprintScreen(context, model);
            return;
        }
        PlatformActionExecutor platformActionExecutor = new PlatformActionExecutor();
        platformActionExecutor.setFragmentActivity(fragmentActivity);
        Pair<StateProvider, ActionDispatcher> pairCreateDeeplinkParentContext = ActionExecutorKt.createDeeplinkParentContext(platformActionExecutor, androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity), null, null, new C24481(model, fragmentActivity, SprintModelParcelable.INSTANCE.fromSprintModel(model), pairCreateDeeplinkParentContext.component1(), pairCreateDeeplinkParentContext.component2(), context, null), 3, null);
    }

    public static final void launchSprintScreen(PlatformContext context, SprintModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intent intentCreateIntent = SprintActivity.INSTANCE.createIntent(context.getAndroidContext(), SprintModelParcelable.INSTANCE.fromSprintModel(model));
        intentCreateIntent.addFlags(268435456);
        context.getApplicationContext().startActivity(intentCreateIntent);
    }
}
