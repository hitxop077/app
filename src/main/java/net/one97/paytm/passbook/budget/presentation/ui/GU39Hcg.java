package net.one97.paytm.passbook.budget.presentation.ui;

import Qg.CategoryBudgetItem;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.SvaBAkIt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.budget.presentation.ui.components.O5Z56VT6;
import net.one97.paytm.passbook.budget.presentation.viewmodel.BudgetFlowViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function0 {
        public AAnYcst(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "initialize", "initialize()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1976invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1976invoke() {
            ((BudgetFlowViewModel) this.receiver).zqwV0();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $onFinish;
        final /* synthetic */ Function2<String, Boolean, Unit> $showSnackbar;
        final /* synthetic */ FjjWA4N $successAmount$delegate;
        final /* synthetic */ BudgetFlowViewModel $viewModel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ FjjWA4N gmzPK;
            public final /* synthetic */ Function2 njNibPNp;
            public final /* synthetic */ Function0 vo5p9AUA;

            public MY3jR(Function2 function2, Function0 function0, FjjWA4N fjjWA4N) {
                this.njNibPNp = function2;
                this.vo5p9AUA = function0;
                this.gmzPK = fjjWA4N;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Wg.MY3jR mY3jR, Continuation continuation) {
                if (mY3jR instanceof Wg.MY3jR.AAnYcst) {
                    this.njNibPNp.invoke(((Wg.MY3jR.AAnYcst) mY3jR).eszJ2B0a(), Boxing.boxBoolean(true));
                } else if (mY3jR instanceof Wg.MY3jR.LNd998w) {
                    this.njNibPNp.invoke(((Wg.MY3jR.LNd998w) mY3jR).eszJ2B0a(), Boxing.boxBoolean(false));
                } else if (mY3jR instanceof Wg.MY3jR.RFQ3AA8) {
                    GU39Hcg.qLLw0g(this.gmzPK, Boxing.boxDouble(((Wg.MY3jR.RFQ3AA8) mY3jR).eszJ2B0a()));
                } else {
                    if (!Intrinsics.areEqual(mY3jR, Wg.MY3jR.C0220MY3jR.eszJ2B0a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.vo5p9AUA.invoke();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Bv3FS(BudgetFlowViewModel budgetFlowViewModel, Function2<? super String, ? super Boolean, Unit> function2, Function0<Unit> function0, FjjWA4N fjjWA4N, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$viewModel = budgetFlowViewModel;
            this.$showSnackbar = function2;
            this.$onFinish = function0;
            this.$successAmount$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Bv3FS(this.$viewModel, this.$showSnackbar, this.$onFinish, this.$successAmount$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Qq2TyU2J qq2TyU2JRJZoEBN = this.$viewModel.getEvents();
                MY3jR mY3jR = new MY3jR(this.$showSnackbar, this.$onFinish, this.$successAmount$delegate);
                this.label = 1;
                if (qq2TyU2JRJZoEBN.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.budget.presentation.ui.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1724GU39Hcg extends FunctionReferenceImpl implements Function0 {
        public C1724GU39Hcg(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "dismissModifySheet", "dismissModifySheet()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1977invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1977invoke() {
            ((BudgetFlowViewModel) this.receiver).cS1hSU();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class HicDZW extends FunctionReferenceImpl implements Function0 {
        public HicDZW(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "onDeleteConfirmed", "onDeleteConfirmed()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1978invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1978invoke() {
            ((BudgetFlowViewModel) this.receiver).mpAwBV();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class JQAVH extends FunctionReferenceImpl implements Function0 {
        public JQAVH(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "dismissDeleteSheet", "dismissDeleteSheet()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1979invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1979invoke() {
            ((BudgetFlowViewModel) this.receiver).aaT6EaG();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w extends FunctionReferenceImpl implements Function0 {
        public LNd998w(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "onCategorySave", "onCategorySave()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1980invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1980invoke() {
            ((BudgetFlowViewModel) this.receiver).mbqfW();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class Lx1jI extends FunctionReferenceImpl implements Function0 {
        public Lx1jI(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "onReminderSkip", "onReminderSkip()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1981invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1981invoke() {
            ((BudgetFlowViewModel) this.receiver).rFPiQv6();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $openCategoryTag;
        final /* synthetic */ BudgetFlowViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, BudgetFlowViewModel budgetFlowViewModel, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$openCategoryTag = str;
            this.$viewModel = budgetFlowViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$openCategoryTag, this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$openCategoryTag;
            if (str != null) {
                this.$viewModel.yFlnvGrD(str);
            }
            this.$viewModel.zqwV0();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class N1vNRFSd extends FunctionReferenceImpl implements Function0 {
        public N1vNRFSd(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "dismissCategorySheet", "dismissCategorySheet()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1982invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1982invoke() {
            ((BudgetFlowViewModel) this.receiver).rGuJugJ();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
        public RFQ3AA8(Object obj) {
            super(1, obj, BudgetFlowViewModel.class, "onCategoryAmountChanged", "onCategoryAmountChanged(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((BudgetFlowViewModel) this.receiver).mnnFu(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class SFMiYa extends FunctionReferenceImpl implements Function0 {
        public SFMiYa(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "onSetupProceed", "onSetupProceed()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1983invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1983invoke() {
            ((BudgetFlowViewModel) this.receiver).xh7Miikf();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class U080F extends FunctionReferenceImpl implements Function0 {
        public U080F(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "onModifyClicked", "onModifyClicked()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1984invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1984invoke() {
            ((BudgetFlowViewModel) this.receiver).j7Fl83();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class VI3TfJlk {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Wg.RFQ3AA8.values().length];
            try {
                iArr[Wg.RFQ3AA8.Setup.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Wg.RFQ3AA8.Landing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class VVpVRy extends FunctionReferenceImpl implements Function1 {
        public VVpVRy(Object obj) {
            super(1, obj, BudgetFlowViewModel.class, "onSetupAmountChanged", "onSetupAmountChanged(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((BudgetFlowViewModel) this.receiver).lfkSI(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class W7Cnq5 extends FunctionReferenceImpl implements Function0 {
        public W7Cnq5(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "onDeleteClicked", "onDeleteClicked()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1985invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1985invoke() {
            ((BudgetFlowViewModel) this.receiver).ygu2r();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function0 {
        public XbU7b(Object obj) {
            super(0, obj, BudgetFlowViewModel.class, "onEditBudget", "onEditBudget()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1986invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1986invoke() {
            ((BudgetFlowViewModel) this.receiver).ytuWpJ();
        }
    }

    public static final boolean bsO5Vo(QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final boolean c1pvtY(QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final Double eImdmIyv(FjjWA4N fjjWA4N) {
        return (Double) fjjWA4N.getValue();
    }

    public static final Wg.N1vNRFSd jAM6dcNA(QwG7ExJ qwG7ExJ) {
        return (Wg.N1vNRFSd) qwG7ExJ.getValue();
    }

    public static final Unit mTWLV(BudgetFlowViewModel budgetFlowViewModel, Function0 function0) {
        budgetFlowViewModel.xtQACAHT("back");
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(BudgetFlowViewModel budgetFlowViewModel, Function0 function0, Function2 function2, Function0 function1, Function0 function3, String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(budgetFlowViewModel, function0, function2, function1, function3, str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r5v68 */
    public static final void oZ7qYn(final BudgetFlowViewModel viewModel, Function0 function0, final Function2 showSnackbar, final Function0 onRequestNotificationPermission, final Function0 isNotificationPermissionGranted, String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        String str2;
        final FjjWA4N fjjWA4N;
        Object bv3FS;
        int i13;
        boolean z10;
        boolean z11;
        int i14;
        int i15;
        final Function0 onFinish = function0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(showSnackbar, "showSnackbar");
        Intrinsics.checkNotNullParameter(onRequestNotificationPermission, "onRequestNotificationPermission");
        Intrinsics.checkNotNullParameter(isNotificationPermissionGranted, "isNotificationPermissionGranted");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-758771407);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(viewModel) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onFinish) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(showSnackbar) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onRequestNotificationPermission) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(isNotificationPermissionGranted) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        int i16 = i11 & 32;
        if (i16 != 0) {
            i12 |= 196608;
            str2 = str;
        } else {
            str2 = str;
            if ((i10 & 196608) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str2) ? 131072 : 65536;
            }
        }
        if ((i12 & 74899) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i16 != 0) {
                str2 = null;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-758771407, i12, -1, "net.one97.paytm.passbook.budget.presentation.ui.BudgetFlowRoute (BudgetFlowRoute.kt:30)");
            }
            QwG7ExJ qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(viewModel.getScreen(), null, sFMiYaMK94T, 0, 1);
            QwG7ExJ qwG7ExJAXYSYCVY2 = SvaBAkIt.aXYSYCVY(viewModel.getSetupState(), null, sFMiYaMK94T, 0, 1);
            QwG7ExJ qwG7ExJAXYSYCVY3 = SvaBAkIt.aXYSYCVY(viewModel.getLandingState(), null, sFMiYaMK94T, 0, 1);
            QwG7ExJ qwG7ExJAXYSYCVY4 = SvaBAkIt.aXYSYCVY(viewModel.getCategorySheet(), null, sFMiYaMK94T, 0, 1);
            QwG7ExJ qwG7ExJAXYSYCVY5 = SvaBAkIt.aXYSYCVY(viewModel.getShowModifySheet(), null, sFMiYaMK94T, 0, 1);
            QwG7ExJ qwG7ExJAXYSYCVY6 = SvaBAkIt.aXYSYCVY(viewModel.getShowDeleteSheet(), null, sFMiYaMK94T, 0, 1);
            QwG7ExJ qwG7ExJAXYSYCVY7 = SvaBAkIt.aXYSYCVY(viewModel.getDeleteInProgress(), null, sFMiYaMK94T, 0, 1);
            QwG7ExJ qwG7ExJAXYSYCVY8 = SvaBAkIt.aXYSYCVY(viewModel.getShowReminderSheet(), null, sFMiYaMK94T, 0, 1);
            sFMiYaMK94T.rJCQt16(-1123199235);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            FjjWA4N fjjWA4N2 = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-1123196962);
            boolean zANB31q = ((458752 & i12) == 131072) | sFMiYaMK94T.aNB31q(viewModel);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(str2, viewModel, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(-1123192215);
            int i17 = i12 & 112;
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(viewModel) | ((i12 & 896) == 256) | (i17 == 32);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                int i18 = i12;
                fjjWA4N = fjjWA4N2;
                i13 = i18;
                z10 = true;
                bv3FS = new Bv3FS(viewModel, showSnackbar, onFinish, fjjWA4N, null);
                onFinish = onFinish;
                sFMiYaMK94T.z3luKc(bv3FS);
            } else {
                i13 = i12;
                fjjWA4N = fjjWA4N2;
                bv3FS = objSgXstV3;
                z10 = true;
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(viewModel, (Function2) bv3FS, sFMiYaMK94T, i13 & 14);
            boolean z12 = rjljd6i(qwG7ExJAXYSYCVY) == Wg.RFQ3AA8.Setup ? z10 : false;
            sFMiYaMK94T.rJCQt16(-1123175162);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(viewModel) | (i17 == 32 ? z10 : false);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zANB31q3 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.ui.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GU39Hcg.q1ORKN(viewModel, onFinish);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.activity.compose.MY3jR.eszJ2B0a(z12, (Function0) objSgXstV4, sFMiYaMK94T, 0, 0);
            int i19 = VI3TfJlk.eszJ2B0a[rjljd6i(qwG7ExJAXYSYCVY).ordinal()];
            if (i19 == z10) {
                z11 = z10;
                i14 = 0;
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                sFMiYaMK94T.rJCQt16(-1123170623);
                Wg.LNd998w lNd998wZPJpxWz = zPJpxWz(qwG7ExJAXYSYCVY2);
                sFMiYaMK94T.rJCQt16(-1123168302);
                boolean zANB31q4 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zANB31q4 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new VVpVRy(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                Function1 function1 = (Function1) ((KFunction) objSgXstV5);
                sFMiYaMK94T.rJCQt16(-1123166484);
                boolean zANB31q5 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zANB31q5 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = new SFMiYa(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function2 = (Function0) ((KFunction) objSgXstV6);
                sFMiYaMK94T.rJCQt16(-1123164651);
                boolean zANB31q6 = (i17 == 32 ? z11 : false) | sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zANB31q6 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.ui.AAnYcst
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GU39Hcg.uTIfLNK0(viewModel, onFinish);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.passbook.budget.presentation.ui.screens.GU39Hcg.aXYSYCVY(lNd998wZPJpxWz, function1, function2, (Function0) objSgXstV7, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                if (i19 != 2) {
                    sFMiYaMK94T.rJCQt16(-1123171576);
                    sFMiYaMK94T.uYRSwDm();
                    throw new NoWhenBranchMatchedException();
                }
                sFMiYaMK94T.rJCQt16(-1123159771);
                Wg.AAnYcst aAnYcstUYRSwDm = uYRSwDm(qwG7ExJAXYSYCVY3);
                sFMiYaMK94T.rJCQt16(-1123157523);
                boolean zANB31q7 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (zANB31q7 || objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = new U080F(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function3 = (Function0) ((KFunction) objSgXstV8);
                sFMiYaMK94T.rJCQt16(-1123154203);
                boolean zANB31q8 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (zANB31q8 || objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = new Function1() { // from class: net.one97.paytm.passbook.budget.presentation.ui.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GU39Hcg.yxejkub(viewModel, (CategoryBudgetItem) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                Function1 function4 = (Function1) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1123151581);
                boolean zANB31q9 = sFMiYaMK94T.aNB31q(viewModel) | (i17 == 32);
                Object objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (zANB31q9 || objSgXstV10 == mY3jR.eszJ2B0a()) {
                    objSgXstV10 = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.ui.LNd998w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GU39Hcg.mTWLV(viewModel, onFinish);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                Function0 function5 = (Function0) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1123147320);
                boolean zANB31q10 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (zANB31q10 || objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = new AAnYcst(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                sFMiYaMK94T.uYRSwDm();
                z11 = true;
                i14 = 0;
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                net.one97.paytm.passbook.budget.presentation.ui.screens.XbU7b.dUI84(aAnYcstUYRSwDm, function3, function4, function5, (Function0) ((KFunction) objSgXstV11), sFMiYaMK94T, 0);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            }
            Double dEImdmIyv = eImdmIyv(fjjWA4N);
            sFMiYaMK94T.rJCQt16(-1123142329);
            if (dEImdmIyv != null) {
                double dDoubleValue = dEImdmIyv.doubleValue();
                sFMiYaMK94T.rJCQt16(524721997);
                ?? r10 = (sFMiYaMK94T.aNB31q(viewModel) ? 1 : 0) | ((57344 & i13) == i15 ? z11 : i14);
                Object objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (r10 != 0 || objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.ui.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GU39Hcg.rJCQt16(viewModel, isNotificationPermissionGranted, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                sFMiYaMK94T.uYRSwDm();
                O5Z56VT6.eLbhX59K(dDoubleValue, (Function0) objSgXstV12, null, sFMiYaMK94T, 0, 4);
            }
            sFMiYaMK94T.uYRSwDm();
            Wg.N1vNRFSd n1vNRFSdJAM6dcNA = jAM6dcNA(qwG7ExJAXYSYCVY4);
            sFMiYaMK94T.rJCQt16(-1123126860);
            if (n1vNRFSdJAM6dcNA != null) {
                sFMiYaMK94T.rJCQt16(524737268);
                boolean zANB31q11 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zANB31q11 || objSgXstV13 == mY3jR.eszJ2B0a()) {
                    objSgXstV13 = new RFQ3AA8(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                Function1 function6 = (Function1) ((KFunction) objSgXstV13);
                sFMiYaMK94T.rJCQt16(524739083);
                boolean zANB31q12 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (zANB31q12 || objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new LNd998w(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function7 = (Function0) ((KFunction) objSgXstV14);
                sFMiYaMK94T.rJCQt16(524740721);
                boolean zANB31q13 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (zANB31q13 || objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new N1vNRFSd(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.passbook.budget.presentation.ui.components.VI3TfJlk.yxejkub(n1vNRFSdJAM6dcNA, function6, function7, (Function0) ((KFunction) objSgXstV15), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1123118516);
            if (oyaOvpOs(qwG7ExJAXYSYCVY5)) {
                sFMiYaMK94T.rJCQt16(-1123116438);
                boolean zANB31q14 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (zANB31q14 || objSgXstV16 == mY3jR.eszJ2B0a()) {
                    objSgXstV16 = new XbU7b(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function8 = (Function0) ((KFunction) objSgXstV16);
                sFMiYaMK94T.rJCQt16(-1123114899);
                boolean zANB31q15 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (zANB31q15 || objSgXstV17 == mY3jR.eszJ2B0a()) {
                    objSgXstV17 = new W7Cnq5(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV17);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function9 = (Function0) ((KFunction) objSgXstV17);
                sFMiYaMK94T.rJCQt16(-1123113232);
                boolean zANB31q16 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (zANB31q16 || objSgXstV18 == mY3jR.eszJ2B0a()) {
                    objSgXstV18 = new C1724GU39Hcg(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV18);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.passbook.budget.presentation.ui.components.VI3TfJlk.mK94T(function8, function9, (Function0) ((KFunction) objSgXstV18), sFMiYaMK94T, i14);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1123111412);
            if (bsO5Vo(qwG7ExJAXYSYCVY6)) {
                boolean zSMxPLer = sMxPLer(qwG7ExJAXYSYCVY7);
                sFMiYaMK94T.rJCQt16(-1123107857);
                boolean zANB31q17 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (zANB31q17 || objSgXstV19 == mY3jR.eszJ2B0a()) {
                    objSgXstV19 = new HicDZW(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV19);
                }
                sFMiYaMK94T.uYRSwDm();
                Function0 function10 = (Function0) ((KFunction) objSgXstV19);
                sFMiYaMK94T.rJCQt16(-1123106128);
                boolean zANB31q18 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV20 = sFMiYaMK94T.sgXstV();
                if (zANB31q18 || objSgXstV20 == mY3jR.eszJ2B0a()) {
                    objSgXstV20 = new JQAVH(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV20);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.passbook.budget.presentation.ui.components.VI3TfJlk.bsO5Vo(zSMxPLer, function10, (Function0) ((KFunction) objSgXstV20), sFMiYaMK94T, i14);
            }
            sFMiYaMK94T.uYRSwDm();
            if (c1pvtY(qwG7ExJAXYSYCVY8)) {
                sFMiYaMK94T.rJCQt16(-1123097184);
                ?? r11 = (sFMiYaMK94T.aNB31q(viewModel) ? 1 : 0) | ((i13 & 7168) == 2048 ? z11 : i14);
                Object objSgXstV21 = sFMiYaMK94T.sgXstV();
                if (r11 != 0 || objSgXstV21 == mY3jR.eszJ2B0a()) {
                    objSgXstV21 = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.ui.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GU39Hcg.rtsRj(viewModel, onRequestNotificationPermission);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV21);
                }
                Function0 function11 = (Function0) objSgXstV21;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1123093044);
                boolean zANB31q19 = sFMiYaMK94T.aNB31q(viewModel);
                Object objSgXstV22 = sFMiYaMK94T.sgXstV();
                if (zANB31q19 || objSgXstV22 == mY3jR.eszJ2B0a()) {
                    objSgXstV22 = new Lx1jI(viewModel);
                    sFMiYaMK94T.z3luKc(objSgXstV22);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.passbook.budget.presentation.ui.components.VI3TfJlk.ceTXybVl(function11, (Function0) ((KFunction) objSgXstV22), sFMiYaMK94T, i14);
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            str2 = str2;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str3 = str2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.budget.presentation.ui.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.n84TFkA9(viewModel, onFinish, showSnackbar, onRequestNotificationPermission, isNotificationPermissionGranted, str3, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean oyaOvpOs(QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final Unit q1ORKN(BudgetFlowViewModel budgetFlowViewModel, Function0 function0) {
        if (!budgetFlowViewModel.nuVNgEgU("device_back")) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(FjjWA4N fjjWA4N, Double d10) {
        fjjWA4N.setValue(d10);
    }

    public static final Unit rJCQt16(BudgetFlowViewModel budgetFlowViewModel, Function0 function0, FjjWA4N fjjWA4N) {
        qLLw0g(fjjWA4N, null);
        budgetFlowViewModel.jG8vLKI(((Boolean) function0.invoke()).booleanValue());
        return Unit.INSTANCE;
    }

    public static final Wg.RFQ3AA8 rjljd6i(QwG7ExJ qwG7ExJ) {
        return (Wg.RFQ3AA8) qwG7ExJ.getValue();
    }

    public static final Unit rtsRj(BudgetFlowViewModel budgetFlowViewModel, Function0 function0) {
        budgetFlowViewModel.ywA25jds();
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final boolean sMxPLer(QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final Unit uTIfLNK0(BudgetFlowViewModel budgetFlowViewModel, Function0 function0) {
        if (!budgetFlowViewModel.nuVNgEgU("back_arrow_clicked")) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Wg.AAnYcst uYRSwDm(QwG7ExJ qwG7ExJ) {
        return (Wg.AAnYcst) qwG7ExJ.getValue();
    }

    public static final Unit yxejkub(BudgetFlowViewModel budgetFlowViewModel, CategoryBudgetItem it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String tag = it2.getTag();
        if (tag == null) {
            tag = "";
        }
        budgetFlowViewModel.aJzbOa5L(tag);
        return Unit.INSTANCE;
    }

    public static final Wg.LNd998w zPJpxWz(QwG7ExJ qwG7ExJ) {
        return (Wg.LNd998w) qwG7ExJ.getValue();
    }
}
