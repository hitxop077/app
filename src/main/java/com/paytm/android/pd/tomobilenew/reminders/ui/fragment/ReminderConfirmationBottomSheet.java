package com.paytm.android.pd.tomobilenew.reminders.ui.fragment;

import android.content.Context;
import android.view.Window;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.ui.platform.ComposeView;
import com.paytm.android.pd.common.BottomSheetBaseView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/ReminderConfirmationBottomSheet;", "Lcom/paytm/android/pd/common/BottomSheetBaseView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "eLbhX59K", "()I", "Lkotlin/Function0;", "", "composable", "setComposable", "(Lkotlin/jvm/functions/Function2;)V", "", "eszJ2B0a", "()Z", "rjljd6i", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReminderConfirmationBottomSheet extends BottomSheetBaseView {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ Function2 njNibPNp;

        public MY3jR(Function2 function2) {
            this.njNibPNp = function2;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(691884447, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.fragment.ReminderConfirmationBottomSheet.setComposable.<anonymous> (ReminderConfirmationBottomSheet.kt:59)");
            }
            this.njNibPNp.invoke(sFMiYa, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReminderConfirmationBottomSheet(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Window window = getMBottomSheetDialog().getWindow();
        if (window != null) {
            Context context2 = getMBottomSheetDialog().getContext();
            Intrinsics.checkNotNull(context2);
            window.setNavigationBarColor(context2.getColor(com.paytm.android.pd.tomobile.W7Cnq5.eTQUrp(context2, Kc.AAnYcst.surface2)));
        }
    }

    @Override // com.paytm.android.pd.common.BottomSheetBaseView
    public int eLbhX59K() {
        return p760z3.VVpVRy.reminder_confirmation_bottomsheet;
    }

    @Override // com.paytm.android.pd.common.BottomSheetBaseView
    public boolean eszJ2B0a() {
        return true;
    }

    @Override // com.paytm.android.pd.common.BottomSheetBaseView
    public boolean rjljd6i() {
        return true;
    }

    public final void setComposable(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> composable) {
        Intrinsics.checkNotNullParameter(composable, "composable");
        ((ComposeView) findViewById(p760z3.Bv3FS.compose_view)).setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(691884447, true, new MY3jR(composable)));
    }
}
