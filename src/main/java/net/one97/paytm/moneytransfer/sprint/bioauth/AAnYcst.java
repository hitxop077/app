package net.one97.paytm.moneytransfer.sprint.bioauth;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.HTDmd;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.sprint.sdk.SprintBottomSheetFragment;
import com.paytm.sprint.sdk.SprintL2ScreenKt;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintScreenHostApi;
import com.paytm.sprint.sdk.SprintScreenKt;
import com.paytm.sprint.sdk.SprintScreenUiState;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.actions.PlatformContextKt;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.moneytransfer.sprint.host.SprintHostViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0015¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lnet/one97/paytm/moneytransfer/sprint/bioauth/AAnYcst;", "Lcom/paytm/sprint/sdk/SprintBottomSheetFragment;", "<init>", "()V", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "", "resultKey", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "parentStateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "parentActionDispatcher", "Lkotlin/Function1;", "", "", "onSheetContentHeight", "Lcom/paytm/sprint/sdk/sdui/actions/SheetHeightCacheInfo;", "onSheetHeightCache", "SheetContent", "(Lcom/paytm/sprint/sdk/SprintModel;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/SFMiYa;I)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "method", "zECWbFJ", "(Ljava/lang/String;)V", "njNibPNp", "Ljava/lang/String;", "dismissMethod", "", "vo5p9AUA", "Z", "dismissedBySwipe", "gmzPK", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends SprintBottomSheetFragment {
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String dismissMethod = "back_press";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean dismissedBySwipe;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1681AAnYcst implements Function2 {
        public final /* synthetic */ List dNE3s;
        public final /* synthetic */ ActionDispatcher fdmP9GD;
        public final /* synthetic */ DefaultStateProvider gmzPK;
        public final /* synthetic */ SprintModel njNibPNp;
        public final /* synthetic */ BioActivationSheetViewModel pz7TsV;
        public final /* synthetic */ AAnYcst vo5p9AUA;
        public final /* synthetic */ androidx.lifecycle.O5Z56VT6 vskcqLTQ;
        public final /* synthetic */ StateProvider xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ SprintScreenHostApi $api;
            final /* synthetic */ BioActivationSheetViewModel $hostVm;
            final /* synthetic */ DefaultStateProvider $l2StateProvider;
            int label;

            /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1682AAnYcst implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ DefaultStateProvider njNibPNp;

                public C1682AAnYcst(DefaultStateProvider defaultStateProvider) {
                    this.njNibPNp = defaultStateProvider;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Map map, Continuation continuation) {
                    W7Cnq5.aXYSYCVY(this.njNibPNp, map);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1683MY3jR extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;

                public C1683MY3jR(Continuation<? super C1683MY3jR> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1683MY3jR c1683MY3jR = new C1683MY3jR(continuation);
                    c1683MY3jR.L$0 = obj;
                    return c1683MY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(SprintScreenUiState sprintScreenUiState, Continuation<? super Boolean> continuation) {
                    return ((C1683MY3jR) create(sprintScreenUiState, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) this.L$0;
                    return Boxing.boxBoolean((sprintScreenUiState.isLoading() || sprintScreenUiState.getComponent() == null) ? false : true);
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$RFQ3AA8 */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
                public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1684MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
                    public static final class C1685MY3jR extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public C1685MY3jR(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C1684MY3jR.this.emit(null, this);
                        }
                    }

                    public C1684MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                        this.njNibPNp = jqavh;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
                        C1685MY3jR c1685MY3jR;
                        if (continuation instanceof C1685MY3jR) {
                            c1685MY3jR = (C1685MY3jR) continuation;
                            int i10 = c1685MY3jR.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c1685MY3jR.label = i10 - Integer.MIN_VALUE;
                            } else {
                                c1685MY3jR = new C1685MY3jR(continuation);
                            }
                        } else {
                            c1685MY3jR = new C1685MY3jR(continuation);
                        }
                        Object obj2 = c1685MY3jR.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = c1685MY3jR.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                            Map map = (Map) obj;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                            for (Map.Entry entry : map.entrySet()) {
                                linkedHashMap.put(entry.getKey(), (String) entry.getValue());
                            }
                            c1685MY3jR.label = 1;
                            if (jqavh.emit(linkedHashMap, c1685MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                public RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW) {
                    this.njNibPNp = hicDZW;
                }

                @Override // kotlinx.coroutines.flow.HicDZW
                public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                    Object objCollect = this.njNibPNp.collect(new C1684MY3jR(jqavh), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BioActivationSheetViewModel bioActivationSheetViewModel, DefaultStateProvider defaultStateProvider, SprintScreenHostApi sprintScreenHostApi, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$hostVm = bioActivationSheetViewModel;
                this.$l2StateProvider = defaultStateProvider;
                this.$api = sprintScreenHostApi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$hostVm, this.$l2StateProvider, this.$api, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0088, code lost:
            
                if (r11.collect(r1, r10) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 == r2) goto L16
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L16:
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L8b
                L1a:
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L4c
                L1e:
                    kotlin.ResultKt.throwOnFailure(r11)
                    net.one97.paytm.moneytransfer.sprint.bioauth.BioActivationSheetViewModel r11 = r10.$hostVm
                    r11.kwniG()
                    com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider r11 = r10.$l2StateProvider
                    net.one97.paytm.moneytransfer.sprint.bioauth.BioActivationSheetViewModel r1 = r10.$hostVm
                    kotlinx.coroutines.flow.CWlPQz9u r1 = r1.getUiState()
                    java.lang.Object r1 = r1.getValue()
                    java.util.Map r1 = (java.util.Map) r1
                    net.one97.paytm.moneytransfer.sprint.bioauth.W7Cnq5.eszJ2B0a(r11, r1)
                    com.paytm.sprint.sdk.SprintScreenHostApi r11 = r10.$api
                    kotlinx.coroutines.flow.CWlPQz9u r11 = r11.getUiState()
                    net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$MY3jR r1 = new net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$MY3jR
                    r4 = 0
                    r1.<init>(r4)
                    r10.label = r3
                    java.lang.Object r11 = kotlinx.coroutines.flow.Lx1jI.eTQUrp(r11, r1, r10)
                    if (r11 != r0) goto L4c
                    goto L8a
                L4c:
                    com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider r11 = r10.$l2StateProvider
                    net.one97.paytm.moneytransfer.sprint.bioauth.BioActivationSheetViewModel r1 = r10.$hostVm
                    kotlinx.coroutines.flow.CWlPQz9u r1 = r1.getUiState()
                    java.lang.Object r1 = r1.getValue()
                    java.util.Map r1 = (java.util.Map) r1
                    net.one97.paytm.moneytransfer.sprint.bioauth.W7Cnq5.eszJ2B0a(r11, r1)
                    com.paytm.sprint.sdk.SprintScreenHostApi r3 = r10.$api
                    net.one97.paytm.moneytransfer.sprint.bioauth.BioActivationSheetViewModel r11 = r10.$hostVm
                    kotlinx.coroutines.flow.CWlPQz9u r11 = r11.getUiState()
                    net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$RFQ3AA8 r5 = new net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$RFQ3AA8
                    r5.<init>(r11)
                    r8 = 8
                    r9 = 0
                    java.lang.String r4 = "hostUi"
                    java.lang.String r6 = "hostUi"
                    r7 = 0
                    com.paytm.sprint.sdk.SprintScreenHostApi.DefaultImpls.bindHostNamespaceToDataProviderRevalidation$default(r3, r4, r5, r6, r7, r8, r9)
                    net.one97.paytm.moneytransfer.sprint.bioauth.BioActivationSheetViewModel r11 = r10.$hostVm
                    kotlinx.coroutines.flow.CWlPQz9u r11 = r11.getUiState()
                    net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$AAnYcst r1 = new net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst$AAnYcst$MY3jR$AAnYcst
                    com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider r3 = r10.$l2StateProvider
                    r1.<init>(r3)
                    r10.label = r2
                    java.lang.Object r11 = r11.collect(r1, r10)
                    if (r11 != r0) goto L8b
                L8a:
                    return r0
                L8b:
                    kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException
                    r11.<init>()
                    throw r11
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst.C1681AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C1681AAnYcst(SprintModel sprintModel, AAnYcst aAnYcst, DefaultStateProvider defaultStateProvider, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, androidx.lifecycle.O5Z56VT6 o5z56vt6, BioActivationSheetViewModel bioActivationSheetViewModel, List list) {
            this.njNibPNp = sprintModel;
            this.vo5p9AUA = aAnYcst;
            this.gmzPK = defaultStateProvider;
            this.zYD7SXW6 = str;
            this.xINpNt2d = stateProvider;
            this.fdmP9GD = actionDispatcher;
            this.vskcqLTQ = o5z56vt6;
            this.pz7TsV = bioActivationSheetViewModel;
            this.dNE3s = list;
        }

        public static final boolean dUI84(final AAnYcst aAnYcst, DefaultStateProvider defaultStateProvider, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, androidx.lifecycle.O5Z56VT6 o5z56vt6, Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof Action.GoBack) {
                aAnYcst.zECWbFJ("back_press");
                return true;
            }
            if (!(action instanceof Action.SubmitDialog)) {
                return false;
            }
            SprintL2ScreenKt.handleSubmitDialog((Action.SubmitDialog) action, defaultStateProvider, str, stateProvider, actionDispatcher, o5z56vt6, new Function0() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AAnYcst.C1681AAnYcst.oZ7qYn(aAnYcst);
                }
            });
            return true;
        }

        public static final Unit oZ7qYn(AAnYcst aAnYcst) {
            aAnYcst.zECWbFJ("back_press");
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(AAnYcst aAnYcst) {
            aAnYcst.zECWbFJ("back_press");
            return Unit.INSTANCE;
        }

        public static final Unit rjljd6i(BioActivationSheetViewModel bioActivationSheetViewModel, DefaultStateProvider defaultStateProvider, androidx.lifecycle.O5Z56VT6 o5z56vt6, SprintScreenHostApi api) {
            Intrinsics.checkNotNullParameter(api, "api");
            if (bioActivationSheetViewModel == null) {
                return Unit.INSTANCE;
            }
            W7Cnq5.aXYSYCVY(defaultStateProvider, (Map) bioActivationSheetViewModel.getUiState().getValue());
            kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6, null, null, new MY3jR(bioActivationSheetViewModel, defaultStateProvider, api, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            ivfTYNl((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2115946356, i10, -1, "net.one97.paytm.moneytransfer.sprint.bioauth.BioActivationBottomSheetFragment.SheetContent.<anonymous> (BioActivationBottomSheetFragment.kt:107)");
            }
            SprintModel sprintModel = this.njNibPNp;
            sFMiYa.rJCQt16(1753277411);
            boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA);
            final AAnYcst aAnYcst = this.vo5p9AUA;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AAnYcst.C1681AAnYcst.osx7Pl0E(aAnYcst);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(1753324124);
            boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.aNB31q(this.gmzPK) | sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.aNB31q(this.xINpNt2d) | sFMiYa.aNB31q(this.fdmP9GD) | sFMiYa.aNB31q(this.vskcqLTQ);
            final AAnYcst aAnYcst2 = this.vo5p9AUA;
            final DefaultStateProvider defaultStateProvider = this.gmzPK;
            final String str = this.zYD7SXW6;
            final StateProvider stateProvider = this.xINpNt2d;
            final ActionDispatcher actionDispatcher = this.fdmP9GD;
            final androidx.lifecycle.O5Z56VT6 o5z56vt6 = this.vskcqLTQ;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(AAnYcst.C1681AAnYcst.dUI84(aAnYcst2, defaultStateProvider, str, stateProvider, actionDispatcher, o5z56vt6, (Action) obj));
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            Function1 function1 = (Function1) objSgXstV2;
            sFMiYa.uYRSwDm();
            DefaultStateProvider defaultStateProvider2 = this.gmzPK;
            sFMiYa.rJCQt16(1753284810);
            boolean zANB31q3 = sFMiYa.aNB31q(this.pz7TsV) | sFMiYa.aNB31q(this.gmzPK) | sFMiYa.aNB31q(this.vskcqLTQ);
            final BioActivationSheetViewModel bioActivationSheetViewModel = this.pz7TsV;
            final DefaultStateProvider defaultStateProvider3 = this.gmzPK;
            final androidx.lifecycle.O5Z56VT6 o5z56vt7 = this.vskcqLTQ;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AAnYcst.C1681AAnYcst.rjljd6i(bioActivationSheetViewModel, defaultStateProvider3, o5z56vt7, (SprintScreenHostApi) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            SprintScreenKt.SprintScreen(sprintModel, null, function0, function1, null, null, defaultStateProvider2, (Function1) objSgXstV3, null, null, this.dNE3s, null, null, sFMiYa, SprintModel.$stable | (DefaultStateProvider.$stable << 18), 0, 6962);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends BottomSheetBehavior.W7Cnq5 {
        public RFQ3AA8() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 1) {
                AAnYcst.this.dismissedBySwipe = true;
            } else {
                if (i10 != 3) {
                    return;
                }
                AAnYcst.this.dismissedBySwipe = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    @Override // com.paytm.sprint.sdk.SprintBottomSheetFragment
    public void SheetContent(SprintModel model, String resultKey, StateProvider parentStateProvider, ActionDispatcher parentActionDispatcher, Function1 function1, Function1 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        DefaultStateProvider defaultStateProvider;
        CWlPQz9u uiState;
        Map map;
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
        Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
        sFMiYa.rJCQt16(409203764);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(409203764, i10, -1, "net.one97.paytm.moneytransfer.sprint.bioauth.BioActivationBottomSheetFragment.SheetContent (BioActivationBottomSheetFragment.kt:64)");
        }
        sFMiYa.rJCQt16(992130373);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = getActivity();
            if (objSgXstV == null) {
                objSgXstV = null;
            }
            sFMiYa.z3luKc(objSgXstV);
        }
        Object obj2 = (FragmentActivity) objSgXstV;
        sFMiYa.uYRSwDm();
        String str = model.getExtras().get("sheet_slot");
        if (str == null) {
            str = "";
        }
        String strELbhX59K = Jg4Z0Io9.eszJ2B0a.eLbhX59K(str);
        String str2 = strELbhX59K != null ? strELbhX59K : "";
        sFMiYa.rJCQt16(992137934);
        boolean zMTWLV = sFMiYa.mTWLV(str2) | sFMiYa.mTWLV(obj2);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
            Object objELbhX59K = Lf.MY3jR.eszJ2B0a.eLbhX59K(str2);
            objSgXstV2 = objELbhX59K instanceof BioActivationSheetViewModel ? (BioActivationSheetViewModel) objELbhX59K : null;
            sFMiYa.z3luKc(objSgXstV2);
        }
        BioActivationSheetViewModel bioActivationSheetViewModel = (BioActivationSheetViewModel) objSgXstV2;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(992196631);
        boolean zMTWLV2 = sFMiYa.mTWLV(bioActivationSheetViewModel);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zMTWLV2) {
            defaultStateProvider = new DefaultStateProvider();
            if (bioActivationSheetViewModel != null) {
                W7Cnq5.aXYSYCVY(defaultStateProvider, map);
            }
            sFMiYa.z3luKc(defaultStateProvider);
            obj = defaultStateProvider;
        } else {
            obj = objSgXstV3;
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                defaultStateProvider = new DefaultStateProvider();
                if (bioActivationSheetViewModel != null && (uiState = bioActivationSheetViewModel.getUiState()) != null && (map = (Map) uiState.getValue()) != null) {
                    W7Cnq5.aXYSYCVY(defaultStateProvider, map);
                }
                sFMiYa.z3luKc(defaultStateProvider);
                obj = defaultStateProvider;
            }
        }
        DefaultStateProvider defaultStateProvider2 = (DefaultStateProvider) obj;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(992203609);
        boolean zMTWLV3 = sFMiYa.mTWLV(bioActivationSheetViewModel);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (zMTWLV3 || objSgXstV4 == mY3jR.eszJ2B0a()) {
            Object objListOf = bioActivationSheetViewModel != null ? CollectionsKt.listOf(new U080F(bioActivationSheetViewModel)) : null;
            objSgXstV4 = objListOf == null ? CollectionsKt.emptyList() : objListOf;
            sFMiYa.z3luKc(objSgXstV4);
        }
        List list = (List) objSgXstV4;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(992208470);
        Object objSgXstV5 = sFMiYa.sgXstV();
        if (objSgXstV5 == mY3jR.eszJ2B0a()) {
            objSgXstV5 = androidx.lifecycle.IMpOqqn.eszJ2B0a(this);
            sFMiYa.z3luKc(objSgXstV5);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.LksRT6.aXYSYCVY(new HTDmd[]{PlatformContextKt.getLocalFragmentActivity().zDWsfFRp(obj2), PlatformContextKt.getLocalOnSheetContentHeight().zDWsfFRp(function1), PlatformContextKt.getLocalOnSheetHeightCache().zDWsfFRp(function2)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2115946356, true, new C1681AAnYcst(model, this, defaultStateProvider2, resultKey, parentStateProvider, parentActionDispatcher, (androidx.lifecycle.O5Z56VT6) objSgXstV5, bioActivationSheetViewModel, list), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    @Override // com.paytm.sprint.sdk.SprintBottomSheetFragment, androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (Intrinsics.areEqual(this.dismissMethod, "back_press")) {
            this.dismissMethod = this.dismissedBySwipe ? "swipe_down" : "outside_tap";
        }
        this.dismissedBySwipe = false;
        super.onCancel(dialog);
    }

    @Override // com.paytm.sprint.sdk.SprintBottomSheetFragment, com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.getBehavior().addBottomSheetCallback(new RFQ3AA8());
        return bottomSheetDialog;
    }

    @Override // com.paytm.sprint.sdk.SprintBottomSheetFragment, androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Map<String, String> extras;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SprintModelParcelable model = getModel();
        String str = (model == null || (extras = model.getExtras()) == null) ? null : extras.get("sheet_slot");
        if (str == null) {
            str = "";
        }
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        String strELbhX59K = jg4Z0Io9.eLbhX59K(str);
        String str2 = strELbhX59K != null ? strELbhX59K : "";
        if (!StringsKt.isBlank(str2)) {
            SprintHostViewModel sprintHostViewModelELbhX59K = Lf.MY3jR.eszJ2B0a.eLbhX59K(str2);
            BioActivationSheetViewModel bioActivationSheetViewModel = sprintHostViewModelELbhX59K instanceof BioActivationSheetViewModel ? (BioActivationSheetViewModel) sprintHostViewModelELbhX59K : null;
            if (bioActivationSheetViewModel != null) {
                bioActivationSheetViewModel.gUh8W(this.dismissMethod);
            }
        }
        super.onDismiss(dialog);
        if (!StringsKt.isBlank(str2)) {
            Mf.LNd998w.eszJ2B0a.eszJ2B0a(str2, Mf.RFQ3AA8.MY3jR.eszJ2B0a);
            Lf.MY3jR.eszJ2B0a.aXYSYCVY(str2);
        }
        if (!StringsKt.isBlank(str)) {
            jg4Z0Io9.aXYSYCVY(str);
        }
        this.dismissMethod = "back_press";
        this.dismissedBySwipe = false;
    }

    public final void zECWbFJ(String method) {
        this.dismissMethod = method;
        dismiss();
    }
}
