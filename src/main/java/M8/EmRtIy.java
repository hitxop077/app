package M8;

import android.view.View;
import android.view.ViewGroup;
import com.paytmbank.ppssdk.model.BankPPSBalanceState;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.view.widget.BankMTPpsSecondaryCardView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class EmRtIy implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public EmRtIy(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlinx.coroutines.flow.JQAVH
    public final Object emit(Object obj, Continuation continuation) {
        BankPPSBalanceState bankPPSBalanceState = (BankPPSBalanceState) obj;
        NkLCk nkLCk = null;
        NkLCk nkLCk2 = null;
        if (bankPPSBalanceState instanceof BankPPSBalanceState.ShowLoader) {
            NkLCk nkLCk3 = this.njNibPNp.njNibPNp;
            if (nkLCk3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                nkLCk3 = null;
            }
            MkXy0K3 mkXy0K3 = nkLCk3.pz7TsV;
            if (mkXy0K3 != null) {
                BankMTPpsSecondaryCardView bankMTPpsSecondaryCardView = mkXy0K3.vo5p9AUA;
                String str = bankMTPpsSecondaryCardView.ai.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String;
                bankMTPpsSecondaryCardView.dUI84();
                AliKj1I aliKj1I = bankMTPpsSecondaryCardView.cbvParentBinding;
                if (aliKj1I != null) {
                    BankPpsExtensions.INSTANCE.show(aliKj1I.xINpNt2d);
                }
                BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                AliKj1I aliKj1I2 = bankMTPpsSecondaryCardView.cbvParentBinding;
                bankMTPpsUtils.startWalletLoader(aliKj1I2 != null ? aliKj1I2.zYD7SXW6 : null);
            }
        } else if (!Intrinsics.areEqual(bankPPSBalanceState, HQRREN.eszJ2B0a)) {
            if (Intrinsics.areEqual(bankPPSBalanceState, BankPPSBalanceState.EmptyStateBankPPS.INSTANCE)) {
                NkLCk nkLCk4 = this.njNibPNp.njNibPNp;
                if (nkLCk4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                } else {
                    nkLCk2 = nkLCk4;
                }
                MkXy0K3 mkXy0K4 = nkLCk2.pz7TsV;
                if (mkXy0K4 != null) {
                    BankMTPpsSecondaryCardView bankMTPpsSecondaryCardView2 = mkXy0K4.vo5p9AUA;
                    String str2 = bankMTPpsSecondaryCardView2.ai.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String;
                    bankMTPpsSecondaryCardView2.uTIfLNK0();
                    View view = bankMTPpsSecondaryCardView2.cbButtonView;
                    if (view != null) {
                        BankPpsExtensions.INSTANCE.show(view);
                    }
                    View view2 = bankMTPpsSecondaryCardView2.cbvTextView;
                    if (view2 != null) {
                        BankPpsExtensions.INSTANCE.gone(view2);
                    }
                    ViewGroup viewGroup = bankMTPpsSecondaryCardView2.cbvParent;
                    if (viewGroup != null) {
                        viewGroup.removeView(bankMTPpsSecondaryCardView2.cbvTextView);
                    }
                }
            } else {
                if (!(bankPPSBalanceState instanceof BankPPSBalanceState.ShowBankPPSBalance)) {
                    throw new NoWhenBranchMatchedException();
                }
                NkLCk nkLCk5 = this.njNibPNp.njNibPNp;
                if (nkLCk5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannersAdapter");
                } else {
                    nkLCk = nkLCk5;
                }
                MkXy0K3 mkXy0K5 = nkLCk.pz7TsV;
                if (mkXy0K5 != null) {
                    mkXy0K5.vo5p9AUA.qLLw0g(((BankPPSBalanceState.ShowBankPPSBalance) bankPPSBalanceState).getBalance());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
