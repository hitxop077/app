package M8;

import com.paytmbank.ppssdk.model.BankPPSTimerAndProgressState;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IWF8xU2q implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public IWF8xU2q(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return eszJ2B0a((BankPPSTimerAndProgressState) obj);
    }

    public final Unit eszJ2B0a(BankPPSTimerAndProgressState bankPPSTimerAndProgressState) {
        Objects.toString(bankPPSTimerAndProgressState);
        NkLCk nkLCk = null;
        if (bankPPSTimerAndProgressState instanceof BankPPSTimerAndProgressState.EmptyStateBankPPS) {
            NkLCk nkLCk2 = this.njNibPNp.njNibPNp;
            if (nkLCk2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                nkLCk2 = null;
            }
            PI2oT3rO pI2oT3rO = nkLCk2.fdmP9GD;
            if (pI2oT3rO != null) {
                pI2oT3rO.vo5p9AUA.sMxPLer();
            }
            NkLCk nkLCk3 = this.njNibPNp.njNibPNp;
            if (nkLCk3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            } else {
                nkLCk = nkLCk3;
            }
            PI2oT3rO pI2oT3rO2 = nkLCk.fdmP9GD;
            if (pI2oT3rO2 != null) {
                pI2oT3rO2.vo5p9AUA.eTQUrp();
            }
        } else if (bankPPSTimerAndProgressState instanceof BankPPSTimerAndProgressState.BankPPSTimerStarted) {
            NkLCk nkLCk4 = this.njNibPNp.njNibPNp;
            if (nkLCk4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            } else {
                nkLCk = nkLCk4;
            }
            PI2oT3rO pI2oT3rO3 = nkLCk.fdmP9GD;
            if (pI2oT3rO3 != null) {
                pI2oT3rO3.vo5p9AUA.f4bPf();
            }
        } else if (bankPPSTimerAndProgressState instanceof BankPPSTimerAndProgressState.BankPPSTimerFinished) {
            NkLCk nkLCk5 = this.njNibPNp.njNibPNp;
            if (nkLCk5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            } else {
                nkLCk = nkLCk5;
            }
            PI2oT3rO pI2oT3rO4 = nkLCk.fdmP9GD;
            if (pI2oT3rO4 != null) {
                pI2oT3rO4.vo5p9AUA.sMxPLer();
            }
        } else {
            if (!(bankPPSTimerAndProgressState instanceof BankPPSTimerAndProgressState.PendingProgressBarStateBankPPS)) {
                throw new NoWhenBranchMatchedException();
            }
            NkLCk nkLCk6 = this.njNibPNp.njNibPNp;
            if (nkLCk6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                nkLCk6 = null;
            }
            PI2oT3rO pI2oT3rO5 = nkLCk6.fdmP9GD;
            if (pI2oT3rO5 != null) {
                pI2oT3rO5.vo5p9AUA.sMxPLer();
            }
            NkLCk nkLCk7 = this.njNibPNp.njNibPNp;
            if (nkLCk7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
            } else {
                nkLCk = nkLCk7;
            }
            PI2oT3rO pI2oT3rO6 = nkLCk.fdmP9GD;
            if (pI2oT3rO6 != null) {
                pI2oT3rO6.vo5p9AUA.myMyVU();
            }
        }
        return Unit.INSTANCE;
    }
}
