package net.one97.paytm.moneytransfer.sprint.bioauth;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.KpPYc30;
import com.paytm.sprint.sdk.BottomSheetDismissPolicyKt;
import com.paytm.sprint.sdk.SprintBottomSheetFragment;
import com.paytm.sprint.sdk.SprintModalHeightCache;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.actions.DefaultTemplateResolver;
import com.paytm.sprint.sdk.sdui.actions.DialogState;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ GU39Hcg $flow;
        final /* synthetic */ SprintModelParcelable $parcelable;
        final /* synthetic */ ActionDispatcher $parentActionDispatcher;
        final /* synthetic */ StateProvider $parentStateProvider;
        final /* synthetic */ SprintModel $sprintModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(FragmentActivity fragmentActivity, SprintModel sprintModel, SprintModelParcelable sprintModelParcelable, GU39Hcg gU39Hcg, StateProvider stateProvider, ActionDispatcher actionDispatcher, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$activity = fragmentActivity;
            this.$sprintModel = sprintModel;
            this.$parcelable = sprintModelParcelable;
            this.$flow = gU39Hcg;
            this.$parentStateProvider = stateProvider;
            this.$parentActionDispatcher = actionDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$activity, this.$sprintModel, this.$parcelable, this.$flow, this.$parentStateProvider, this.$parentActionDispatcher, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                FragmentActivity fragmentActivity = this.$activity;
                SprintModel sprintModel = this.$sprintModel;
                this.label = 1;
                obj = bv3FS.dUI84(fragmentActivity, sprintModel, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Bv3FS.eszJ2B0a.rjljd6i(this.$activity, SprintBottomSheetFragment.INSTANCE.newInstance(this.$activity, this.$parcelable, this.$flow.getResultKey(), this.$parentStateProvider, this.$parentActionDispatcher, (Integer) obj), this.$flow.getLogLabel());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ SprintModel $sprintModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(SprintModel sprintModel, FragmentActivity fragmentActivity, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$sprintModel = sprintModel;
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$sprintModel, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(this.$sprintModel.getExtras().get(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY), "wrap_content")) {
                    return null;
                }
                SprintModalHeightCache sprintModalHeightCache = SprintModalHeightCache.INSTANCE;
                String strGenerateCacheKey = sprintModalHeightCache.generateCacheKey(this.$sprintModel, "bs");
                FragmentActivity fragmentActivity = this.$activity;
                this.label = 1;
                obj = sprintModalHeightCache.getHeight(fragmentActivity, strGenerateCacheKey, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (Integer) obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit osx7Pl0E(DialogState it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(FragmentActivity fragmentActivity, SprintBottomSheetFragment sprintBottomSheetFragment, String str) {
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        try {
            sprintBottomSheetFragment.show(fragmentActivity.getSupportFragmentManager(), "SprintBottomSheet");
        } catch (IllegalStateException e10) {
            e10.getMessage();
        }
    }

    public static final void zPJpxWz(final FragmentActivity fragmentActivity, final String str, final SprintBottomSheetFragment sprintBottomSheetFragment) {
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        try {
            sprintBottomSheetFragment.show(fragmentActivity.getSupportFragmentManager(), "SprintBottomSheet");
        } catch (IllegalStateException unused) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    Bv3FS.qLLw0g(fragmentActivity, sprintBottomSheetFragment, str);
                }
            });
        }
    }

    public final Object dUI84(FragmentActivity fragmentActivity, SprintModel sprintModel, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new MY3jR(sprintModel, fragmentActivity, null), continuation);
    }

    public final Pair ivfTYNl(FragmentActivity fragmentActivity) {
        DefaultStateProvider defaultStateProvider = new DefaultStateProvider();
        return TuplesKt.to(defaultStateProvider, new ActionDispatcher(new ActionRegistryImpl(), defaultStateProvider, new DefaultTemplateResolver(null), androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity), new Function1() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.osx7Pl0E((DialogState) obj);
            }
        }, null, null, null, 192, null));
    }

    public final String oZ7qYn(FragmentActivity activity, p168ff.MY3jR sheetVariant, VVpVRy clientParams, Function1 onResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        Intrinsics.checkNotNullParameter(clientParams, "clientParams");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        return q1ORKN(activity, GU39Hcg.Companion.eszJ2B0a(sheetVariant), clientParams, onResult);
    }

    public final String q1ORKN(FragmentActivity fragmentActivity, GU39Hcg gU39Hcg, VVpVRy vVpVRy, Function1 function1) {
        if (!SprintSDK.INSTANCE.isInitialized()) {
            function1.invoke(Mf.RFQ3AA8.MY3jR.eszJ2B0a);
            return "";
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String cacheSlot = gU39Hcg.getCacheSlot();
        BioActivationSheetViewModel bioActivationSheetViewModel = (BioActivationSheetViewModel) new KpPYc30(fragmentActivity, new O5Z56VT6(SvaBAkIt.aXYSYCVY.eszJ2B0a().ivfTYNl(), vVpVRy, gU39Hcg.getSheetVariant())).aXYSYCVY(string, BioActivationSheetViewModel.class);
        BioActivationSheetViewModel.lRish(bioActivationSheetViewModel, null, 1, null);
        bioActivationSheetViewModel.uGNMI();
        Mf.LNd998w.zDWsfFRp(Mf.LNd998w.eszJ2B0a, string, function1, null, 4, null);
        Lf.MY3jR.eszJ2B0a.eszJ2B0a(string, bioActivationSheetViewModel);
        Jg4Z0Io9.eszJ2B0a.eszJ2B0a(cacheSlot, string);
        SprintModel sprintModelBuildSprintModel = gU39Hcg.buildSprintModel(cacheSlot);
        SprintModelParcelable sprintModelParcelableFromSprintModel = SprintModelParcelable.INSTANCE.fromSprintModel(sprintModelBuildSprintModel);
        Pair pairIvfTYNl = ivfTYNl(fragmentActivity);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(bioActivationSheetViewModel), null, null, new AAnYcst(fragmentActivity, sprintModelBuildSprintModel, sprintModelParcelableFromSprintModel, gU39Hcg, (StateProvider) pairIvfTYNl.component1(), (ActionDispatcher) pairIvfTYNl.component2(), null), 3, null);
        gU39Hcg.getLogLabel();
        return string;
    }

    public final void rjljd6i(final FragmentActivity fragmentActivity, final SprintBottomSheetFragment sprintBottomSheetFragment, final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.zPJpxWz(fragmentActivity, str, sprintBottomSheetFragment);
            }
        });
    }
}
