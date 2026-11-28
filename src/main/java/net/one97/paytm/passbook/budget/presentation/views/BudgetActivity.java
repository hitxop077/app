package net.one97.paytm.passbook.budget.presentation.views;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import com.paytm.utility.permission.VVpVRy;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.budget.presentation.ui.GU39Hcg;
import net.one97.paytm.passbook.budget.presentation.viewmodel.BudgetFlowViewModel;
import net.one97.paytm.passbook.utility.B7egvu;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/passbook/budget/presentation/views/BudgetActivity;", "Lnet/one97/paytm/passbook/base/BaseActivity;", "<init>", "()V", "", "message", "", "isError", "", "showBudgetSnackbar", "(Ljava/lang/String;Z)V", "isPostNotificationsGranted", "()Z", "", "getStatusBarColor", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/passbook/budget/presentation/viewmodel/BudgetFlowViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lnet/one97/paytm/passbook/budget/presentation/viewmodel/BudgetFlowViewModel;", "viewModel", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public final class BudgetActivity extends Hilt_BudgetActivity {
    private static final String EXTRA_OPEN_CATEGORY_TAG = "openCategoryTag";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(BudgetFlowViewModel.class), new LNd998w(this), new RFQ3AA8(this), new N1vNRFSd(null, this));

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ String vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ BudgetActivity njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.budget.presentation.views.BudgetActivity$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1728MY3jR extends FunctionReferenceImpl implements Function0 {
                public C1728MY3jR(Object obj) {
                    super(0, obj, BudgetActivity.class, "isPostNotificationsGranted", "isPostNotificationsGranted()Z", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(((BudgetActivity) this.receiver).isPostNotificationsGranted());
                }
            }

            public MY3jR(BudgetActivity budgetActivity, String str) {
                this.njNibPNp = budgetActivity;
                this.vo5p9AUA = str;
            }

            public static final Unit dUI84(BudgetActivity budgetActivity) {
                budgetActivity.finish();
                return Unit.INSTANCE;
            }

            public static final Unit oZ7qYn(BudgetActivity budgetActivity, String message, boolean z10) {
                Intrinsics.checkNotNullParameter(message, "message");
                budgetActivity.showBudgetSnackbar(message, z10);
                return Unit.INSTANCE;
            }

            public static final Unit qLLw0g() {
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(BudgetActivity budgetActivity) {
                if (!budgetActivity.isPostNotificationsGranted()) {
                    RNKsLmd.eszJ2B0a.oG3PNj(budgetActivity, new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.views.LNd998w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BudgetActivity.AAnYcst.MY3jR.zPJpxWz();
                        }
                    }, new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.views.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BudgetActivity.AAnYcst.MY3jR.qLLw0g();
                        }
                    });
                }
                return Unit.INSTANCE;
            }

            public static final Unit zPJpxWz() {
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                osx7Pl0E((SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void osx7Pl0E(SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-83503033, i10, -1, "net.one97.paytm.passbook.budget.presentation.views.BudgetActivity.onCreate.<anonymous>.<anonymous> (BudgetActivity.kt:32)");
                }
                BudgetFlowViewModel viewModel = this.njNibPNp.getViewModel();
                sFMiYa.rJCQt16(111593416);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final BudgetActivity budgetActivity = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.views.MY3jR
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BudgetActivity.AAnYcst.MY3jR.dUI84(budgetActivity);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(111595032);
                boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                final BudgetActivity budgetActivity2 = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function2() { // from class: net.one97.paytm.passbook.budget.presentation.views.AAnYcst
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BudgetActivity.AAnYcst.MY3jR.oZ7qYn(budgetActivity2, (String) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function2 function2 = (Function2) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(111599370);
                boolean zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                final BudgetActivity budgetActivity3 = this.njNibPNp;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.views.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BudgetActivity.AAnYcst.MY3jR.rjljd6i(budgetActivity3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function0 function1 = (Function0) objSgXstV3;
                sFMiYa.uYRSwDm();
                BudgetActivity budgetActivity4 = this.njNibPNp;
                sFMiYa.rJCQt16(111628760);
                boolean zANB31q4 = sFMiYa.aNB31q(budgetActivity4);
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV4 == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new C1728MY3jR(budgetActivity4);
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                GU39Hcg.oZ7qYn(viewModel, function0, function2, function1, (Function0) ((KFunction) objSgXstV4), this.vo5p9AUA, sFMiYa, 0, 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
        }

        public AAnYcst(String str) {
            this.vo5p9AUA = str;
        }

        public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-766955829, i10, -1, "net.one97.paytm.passbook.budget.presentation.views.BudgetActivity.onCreate.<anonymous> (BudgetActivity.kt:31)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-83503033, true, new MY3jR(BudgetActivity.this, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.budget.presentation.views.BudgetActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent aXYSYCVY(Companion companion, Context context, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return companion.eszJ2B0a(context, str);
        }

        public final Intent eszJ2B0a(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) BudgetActivity.class);
            if (str != null) {
                intent.putExtra(BudgetActivity.EXTRA_OPEN_CATEGORY_TAG, str);
            }
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BudgetFlowViewModel getViewModel() {
        return (BudgetFlowViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPostNotificationsGranted() {
        return VVpVRy.eLbhX59K(this, "android.permission.POST_NOTIFICATIONS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBudgetSnackbar(String message, boolean isError) {
        B7egvu.eszJ2B0a.osx7Pl0E(this, message, isError ? net.one97.paytm.passbook.SFMiYa.ic_failed_themed : net.one97.paytm.passbook.SFMiYa.icon_flat_checkmark_circle_success, UvR31Td.dUI84(this, isError ? Bv3FS.backgroundNegativeStrong : Bv3FS.backgroundPositiveStrong), customStatusbarEnabled());
    }

    @Override // net.one97.paytm.passbook.base.BaseActivity
    public int getStatusBarColor() {
        return Bv3FS.surface4;
    }

    @Override // net.one97.paytm.passbook.budget.presentation.views.Hilt_BudgetActivity, net.one97.paytm.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-766955829, true, new AAnYcst(intent != null ? intent.getStringExtra(EXTRA_OPEN_CATEGORY_TAG) : null)), 1, null);
    }
}
