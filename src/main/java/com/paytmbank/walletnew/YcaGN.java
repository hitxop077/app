package com.paytmbank.walletnew;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0004R\"\u0010\u001a\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/paytmbank/walletnew/YcaGN;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "f", "d", "", "njNibPNp", "Z", "isActivated", "()Z", "setActivated", "(Z)V", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "okGotItTv", "gmzPK", "underProcessTv", "zYD7SXW6", "itMayTakeTv", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "kycStatusCrossBtn", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class YcaGN extends OkJT6HP {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView underProcessTv;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isActivated;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView okGotItTv;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView kycStatusCrossBtn;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView itMayTakeTv;

    public static final void lF33E(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior.from((FrameLayout) viewFindViewById).setState(3);
    }

    public static final void wPmIc(YcaGN ycaGN, View view) {
        ycaGN.dismiss();
    }

    public final void d() {
        TextView textView = this.okGotItTv;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.O0DWnU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YcaGN.wPmIc(this.njNibPNp, view);
                }
            });
        }
        if (this.isActivated) {
            return;
        }
        f();
    }

    public final void f() {
        ImageView imageView;
        TextView textView = this.underProcessTv;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.add_money_activate_wallet_failed));
        }
        TextView textView2 = this.itMayTakeTv;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.addmoney_activate_wallet_please_try_again));
        }
        if (getContext() == null || (imageView = this.kycStatusCrossBtn) == null) {
            return;
        }
        imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.ic_failed_addmoney));
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmbank.walletnew.QLaNltKD
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                YcaGN.lF33E(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.wallet_activation_under_progress, container, false);
        this.okGotItTv = (TextView) viewInflate.findViewById(IN53Wicu.ok_got_it_tv);
        this.underProcessTv = (TextView) viewInflate.findViewById(IN53Wicu.under_process_tv);
        this.itMayTakeTv = (TextView) viewInflate.findViewById(IN53Wicu.it_may_take_tv);
        this.kycStatusCrossBtn = (ImageView) viewInflate.findViewById(IN53Wicu.kyc_status_cross_btn);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.isActivated = arguments != null ? arguments.getBoolean("is_activated", false) : false;
        d();
    }
}
