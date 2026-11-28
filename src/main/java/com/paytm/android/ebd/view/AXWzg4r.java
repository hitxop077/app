package com.paytm.android.ebd.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.android.ebd.data.EBDConfirmBottomSheetData;
import com.paytm.android.pd.databinding.EbdConfirmBottomSheetBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r extends p562sd.W7Cnq5 {
    public IDClkQ0 bBHqyf;
    public IDClkQ0 ca3iT;
    public final Lazy dNE3s;
    public final Lazy fdmP9GD;
    public final Lazy gmzPK;
    public boolean i2VlO;
    public EbdConfirmBottomSheetBinding njNibPNp;
    public final Lazy pz7TsV;
    public final Lazy vo5p9AUA;
    public final Lazy vskcqLTQ;
    public final Lazy xINpNt2d;
    public final Lazy zYD7SXW6;
    public boolean zigsCJW;
    public static final MY3jR xnFvJEz = new MY3jR(null);
    public static final int cOkM2 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AXWzg4r.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AXWzg4r.this.i2VlO = true;
            androidx.fragment.app.H8UuVVi.eszJ2B0a(AXWzg4r.this, "MtEBDConfirmBottomSheetFragmentResultAPI", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", "edit_btn")));
            AXWzg4r.this.dismissAllowingStateLoss();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AXWzg4r eszJ2B0a(EBDConfirmBottomSheetData ebdConfirmBottomSheetData) {
            Intrinsics.checkNotNullParameter(ebdConfirmBottomSheetData, "ebdConfirmBottomSheetData");
            AXWzg4r aXWzg4r = new AXWzg4r(null);
            Bundle bundle = new Bundle();
            bundle.putParcelable("mtEnterBankDetailsConfirmBSModel", ebdConfirmBottomSheetData);
            aXWzg4r.setArguments(bundle);
            return aXWzg4r;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AXWzg4r.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AXWzg4r.this.zigsCJW = true;
            androidx.fragment.app.H8UuVVi.eszJ2B0a(AXWzg4r.this, "MtEBDConfirmBottomSheetFragmentResultAPI", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", "proceed_btn")));
            AXWzg4r.this.dismissAllowingStateLoss();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ AXWzg4r(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final PaytmButtonV3 aDAs2Wj(AXWzg4r aXWzg4r) {
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = aXWzg4r.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        return ebdConfirmBottomSheetBinding.proceedButton;
    }

    public static final TextView b2Rm3GCi(AXWzg4r aXWzg4r) {
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = aXWzg4r.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        return ebdConfirmBottomSheetBinding.bankVerifiedNameValue;
    }

    public static final TextView bbm3Ae8Q(AXWzg4r aXWzg4r) {
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = aXWzg4r.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        return ebdConfirmBottomSheetBinding.ifscValue;
    }

    public static final void dtqdTx(AXWzg4r aXWzg4r, DialogInterface dialogInterface) {
        if (aXWzg4r.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(p760z3.Bv3FS.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                frameLayout.setBackgroundColor(aXWzg4r.getResources().getColor(p760z3.HicDZW.transparent));
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setPeekHeight(200);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
            }
        }
    }

    public static final TextView eLTtT(AXWzg4r aXWzg4r) {
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = aXWzg4r.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        return ebdConfirmBottomSheetBinding.bankNameValue;
    }

    public static final void iQdQxA(AXWzg4r aXWzg4r, View view) {
        IDClkQ0 iDClkQ0 = aXWzg4r.bBHqyf;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        aXWzg4r.bBHqyf = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(aXWzg4r), null, null, aXWzg4r.new RFQ3AA8(null), 3, null);
    }

    public static final void ii763sXT(AXWzg4r aXWzg4r, View view) {
        aXWzg4r.dismissAllowingStateLoss();
    }

    public static final TextView sxFvHXY(AXWzg4r aXWzg4r) {
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = aXWzg4r.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        return ebdConfirmBottomSheetBinding.editBtn;
    }

    public static final void ujRx4Hw0(AXWzg4r aXWzg4r, View view) {
        IDClkQ0 iDClkQ0 = aXWzg4r.ca3iT;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        aXWzg4r.ca3iT = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(aXWzg4r), null, null, aXWzg4r.new AAnYcst(null), 3, null);
    }

    public static final Group verQq(AXWzg4r aXWzg4r) {
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = aXWzg4r.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        return ebdConfirmBottomSheetBinding.ifscGroup;
    }

    private final void wfoNLtWI() {
        eYV4OT().setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.ebd.view.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.ujRx4Hw0(this.njNibPNp, view);
            }
        });
        cHqesYC().setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.ebd.view.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.iQdQxA(this.njNibPNp, view);
            }
        });
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = this.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        ebdConfirmBottomSheetBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.ebd.view.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.ii763sXT(this.njNibPNp, view);
            }
        });
    }

    public static final TextView xUx1Ru(AXWzg4r aXWzg4r) {
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = aXWzg4r.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        return ebdConfirmBottomSheetBinding.bankAccountNumberValue;
    }

    public static final TextView zHXKq7(AXWzg4r aXWzg4r) {
        EbdConfirmBottomSheetBinding ebdConfirmBottomSheetBinding = aXWzg4r.njNibPNp;
        if (ebdConfirmBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdConfirmBottomSheetBinding = null;
        }
        return ebdConfirmBottomSheetBinding.bankVerifiedNameLabel;
    }

    public final TextView bPMWP() {
        return (TextView) this.gmzPK.getValue();
    }

    public final PaytmButtonV3 cHqesYC() {
        return (PaytmButtonV3) this.dNE3s.getValue();
    }

    public final TextView eYV4OT() {
        return (TextView) this.pz7TsV.getValue();
    }

    public final void egPsQi() {
        Bundle arguments = getArguments();
        EBDConfirmBottomSheetData eBDConfirmBottomSheetData = arguments != null ? (EBDConfirmBottomSheetData) arguments.getParcelable("mtEnterBankDetailsConfirmBSModel") : null;
        if (eBDConfirmBottomSheetData == null || !l67YuttP(eBDConfirmBottomSheetData)) {
            dismiss();
            return;
        }
        rVUZ0kT().setText(com.paytm.android.ebd.utils.HicDZW.yiLiUsMh(eBDConfirmBottomSheetData.getBankAccountNumber()));
        bPMWP().setText(eBDConfirmBottomSheetData.getBankName());
        k5jtefQd().setText(eBDConfirmBottomSheetData.getReceiverName());
        y2LsG().setText(eBDConfirmBottomSheetData.getIsReceiverNameBankVerified() ? getString(p760z3.VI3TfJlk.mt_new_ebd_bank_verified_name_confirmation_sheet) : getString(p760z3.VI3TfJlk.mt_new_ebd_receivers_name_confirmation_sheet));
        if (eBDConfirmBottomSheetData.getIsDefaultIfsc()) {
            xdu68().setVisibility(8);
        } else {
            oTNo2().setText(eBDConfirmBottomSheetData.getIfsc());
            xdu68().setVisibility(0);
        }
    }

    public final TextView k5jtefQd() {
        return (TextView) this.xINpNt2d.getValue();
    }

    public final boolean l67YuttP(EBDConfirmBottomSheetData eBDConfirmBottomSheetData) {
        if (eBDConfirmBottomSheetData == null || StringsKt.isBlank(com.paytm.android.ebd.utils.HicDZW.yiLiUsMh(eBDConfirmBottomSheetData.getBankAccountNumber())) || StringsKt.isBlank(eBDConfirmBottomSheetData.getBankName())) {
            return false;
        }
        return !StringsKt.isBlank(eBDConfirmBottomSheetData.getReceiverName());
    }

    public final TextView oTNo2() {
        return (TextView) this.zYD7SXW6.getValue();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, p760z3.Gyx10a.EBDBottomSheetDialogStyle);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytm.android.ebd.view.JQAVH
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AXWzg4r.dtqdTx(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(p760z3.VVpVRy.ebd_confirm_bottom_sheet, viewGroup, false);
        this.njNibPNp = EbdConfirmBottomSheetBinding.bind(viewInflate);
        egPsQi();
        wfoNLtWI();
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.zigsCJW || this.i2VlO) {
            return;
        }
        androidx.fragment.app.H8UuVVi.eszJ2B0a(this, "MtEBDConfirmBottomSheetFragmentResultAPI", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", "dismiss_btn")));
    }

    public final TextView rVUZ0kT() {
        return (TextView) this.vo5p9AUA.getValue();
    }

    public final Group xdu68() {
        return (Group) this.fdmP9GD.getValue();
    }

    public final TextView y2LsG() {
        return (TextView) this.vskcqLTQ.getValue();
    }

    public AXWzg4r() {
        this.vo5p9AUA = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.xUx1Ru(this.njNibPNp);
            }
        });
        this.gmzPK = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.eLTtT(this.njNibPNp);
            }
        });
        this.zYD7SXW6 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.bbm3Ae8Q(this.njNibPNp);
            }
        });
        this.xINpNt2d = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.b2Rm3GCi(this.njNibPNp);
            }
        });
        this.fdmP9GD = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.verQq(this.njNibPNp);
            }
        });
        this.vskcqLTQ = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.zHXKq7(this.njNibPNp);
            }
        });
        this.pz7TsV = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.sxFvHXY(this.njNibPNp);
            }
        });
        this.dNE3s = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.view.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.aDAs2Wj(this.njNibPNp);
            }
        });
    }
}
