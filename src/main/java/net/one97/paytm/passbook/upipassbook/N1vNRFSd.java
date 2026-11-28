package net.one97.paytm.passbook.upipassbook;

import Mj.UpiSinglePspBankAccount;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.paytm.passbook.utility.YcaGN;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 A2\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J'\u0010\"\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010%R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006D"}, d2 = {"Lnet/one97/paytm/passbook/upipassbook/N1vNRFSd;", "Landroidx/fragment/app/VVpVRy;", "<init>", "()V", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lnet/one97/paytm/passbook/upipassbook/N1vNRFSd$AAnYcst;", "onButtonClick", "zQo6G", "(Lnet/one97/paytm/passbook/upipassbook/N1vNRFSd$AAnYcst;)V", "wPmIc", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cl", "LMj/AXWzg4r;", "bank", "", "isDefault", "oBgel", "(Landroidx/constraintlayout/widget/ConstraintLayout;LMj/AXWzg4r;Z)V", "njNibPNp", "LMj/AXWzg4r;", "defaultBank", "vo5p9AUA", "Landroidx/constraintlayout/widget/ConstraintLayout;", "newBankConstraintLayout", "gmzPK", "defaultBankConstraintLayout", "Landroid/widget/ImageView;", "zYD7SXW6", "Landroid/widget/ImageView;", "newBankIV", "xINpNt2d", "defaultBankIV", "fdmP9GD", "Lnet/one97/paytm/passbook/upipassbook/N1vNRFSd$AAnYcst;", "vskcqLTQ", "newBank", "Landroid/widget/TextView;", "pz7TsV", "Landroid/widget/TextView;", "proceedButtonTV", "dNE3s", "Landroid/view/View;", "uthDefaultAccountLayout", "", "i2VlO", "I", "bankImgDimen", "zigsCJW", "MY3jR", "AAnYcst", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends androidx.fragment.app.VVpVRy {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public View uthDefaultAccountLayout;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AAnYcst onButtonClick;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ConstraintLayout defaultBankConstraintLayout;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final int bankImgDimen;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public UpiSinglePspBankAccount defaultBank;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView proceedButtonTV;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ConstraintLayout newBankConstraintLayout;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public UpiSinglePspBankAccount newBank;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView defaultBankIV;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ImageView newBankIV;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ca3iT = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY();

        void eszJ2B0a();
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.upipassbook.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final N1vNRFSd eszJ2B0a(UpiSinglePspBankAccount defaultBank, UpiSinglePspBankAccount upiSinglePspBankAccount) {
            Intrinsics.checkNotNullParameter(defaultBank, "defaultBank");
            Intrinsics.checkNotNullParameter(upiSinglePspBankAccount, fsCaRAQgJwKsm.esETJbkYHW);
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            Bundle bundle = new Bundle();
            bundle.putSerializable("default_bank", defaultBank);
            bundle.putSerializable("new_bank", upiSinglePspBankAccount);
            n1vNRFSd.setArguments(bundle);
            return n1vNRFSd;
        }
    }

    public N1vNRFSd() {
        this.bankImgDimen = BgOcqi.eszJ2B0a.osx7Pl0E() ? net.one97.paytm.passbook.VVpVRy.dimen_29dp : net.one97.paytm.passbook.VVpVRy.dimen_42dp;
    }

    public static final void dxmdhl6(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.dismissAllowingStateLoss();
    }

    public static final void oXxpXY(N1vNRFSd n1vNRFSd, View view) {
        String string = n1vNRFSd.getString(net.one97.paytm.passbook.Gyx10a.passbook_receive_money_popup_proceed);
        if (string != null) {
            TextView textView = n1vNRFSd.proceedButtonTV;
            if (string.equals(textView != null ? textView.getText() : null)) {
                AAnYcst aAnYcst = n1vNRFSd.onButtonClick;
                if (aAnYcst != null) {
                    aAnYcst.eszJ2B0a();
                    return;
                }
                return;
            }
        }
        AAnYcst aAnYcst2 = n1vNRFSd.onButtonClick;
        if (aAnYcst2 != null) {
            aAnYcst2.aXYSYCVY();
        }
    }

    public static final void tGEOvI2(N1vNRFSd n1vNRFSd, View view) {
        ImageView imageView = n1vNRFSd.newBankIV;
        if (imageView != null) {
            imageView.setImageDrawable(imageView.getResources().getDrawable(net.one97.paytm.passbook.SFMiYa.success_themed));
            imageView.clearColorFilter();
        }
        ImageView imageView2 = n1vNRFSd.defaultBankIV;
        if (imageView2 != null) {
            imageView2.setImageDrawable(imageView2.getResources().getDrawable(net.one97.paytm.passbook.SFMiYa.radio_off));
            YcaGN.eszJ2B0a.aXYSYCVY(imageView2, net.one97.paytm.passbook.Bv3FS.iconNeutralStrong);
        }
        TextView textView = n1vNRFSd.proceedButtonTV;
        if (textView != null) {
            textView.setText(n1vNRFSd.getString(net.one97.paytm.passbook.Gyx10a.passbook_receive_money_popup_change_default));
        }
    }

    public static final void zECWbFJ(N1vNRFSd n1vNRFSd, View view) {
        ImageView imageView = n1vNRFSd.defaultBankIV;
        if (imageView != null) {
            imageView.setImageDrawable(imageView.getResources().getDrawable(net.one97.paytm.passbook.SFMiYa.success_themed));
            imageView.clearColorFilter();
        }
        ImageView imageView2 = n1vNRFSd.newBankIV;
        if (imageView2 != null) {
            imageView2.setImageDrawable(imageView2.getResources().getDrawable(net.one97.paytm.passbook.SFMiYa.radio_off));
            YcaGN.eszJ2B0a.aXYSYCVY(imageView2, net.one97.paytm.passbook.Bv3FS.iconNeutralStrong);
        }
        TextView textView = n1vNRFSd.proceedButtonTV;
        if (textView != null) {
            textView.setText(n1vNRFSd.getString(net.one97.paytm.passbook.Gyx10a.passbook_receive_money_popup_proceed));
        }
    }

    public final void oBgel(ConstraintLayout cl2, UpiSinglePspBankAccount bank, boolean isDefault) {
        TextView textView = (TextView) cl2.findViewById(net.one97.paytm.passbook.U080F.bank_name);
        if (textView != null) {
            textView.setText(bank.getBank());
        }
        TextView textView2 = (TextView) cl2.findViewById(net.one97.paytm.passbook.U080F.bank_account_no);
        if (textView2 != null) {
            Context context = getContext();
            textView2.setText(context != null ? UvR31Td.zDWsfFRp(context, bank.getDisplayAccountNumber()) : null);
        }
        ImageView imageView = (ImageView) cl2.findViewById(net.one97.paytm.passbook.U080F.bank_icon);
        if (imageView != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context2 = cl2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRZPJpxWz = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), bank.getLogoUrl(), null, 2, null).zPJpxWz(Integer.valueOf(net.one97.paytm.passbook.SFMiYa.pass_upi_icon));
            int i10 = this.bankImgDimen;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRZPJpxWz.nZaGFW(i10, i10).q1ORKN(), imageView, null, 2, null);
        }
        if (isDefault) {
            this.defaultBankConstraintLayout = cl2;
            ImageView imageView2 = (ImageView) cl2.findViewById(net.one97.paytm.passbook.U080F.radio_default);
            if (imageView2 != null) {
                this.defaultBankIV = imageView2;
                imageView2.setImageDrawable(getResources().getDrawable(net.one97.paytm.passbook.SFMiYa.success_themed));
                imageView2.clearColorFilter();
            }
            TextView textView3 = (TextView) cl2.findViewById(net.one97.paytm.passbook.U080F.tv_cur_default);
            if (textView3 != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(textView3, false, 1, null);
            }
        } else {
            this.newBankConstraintLayout = cl2;
            ImageView imageView3 = (ImageView) cl2.findViewById(net.one97.paytm.passbook.U080F.radio_default);
            if (imageView3 != null) {
                this.newBankIV = imageView3;
                imageView3.setImageDrawable(getResources().getDrawable(net.one97.paytm.passbook.SFMiYa.radio_off));
                YcaGN.eszJ2B0a.aXYSYCVY(imageView3, net.one97.paytm.passbook.Bv3FS.iconNeutralStrong);
            }
            TextView textView4 = (TextView) cl2.findViewById(net.one97.paytm.passbook.U080F.tv_cur_default);
            if (textView4 != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(textView4);
            }
        }
        ConstraintLayout constraintLayout = this.defaultBankConstraintLayout;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    N1vNRFSd.zECWbFJ(this.njNibPNp, view);
                }
            });
        }
        ConstraintLayout constraintLayout2 = this.newBankConstraintLayout;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    N1vNRFSd.tGEOvI2(this.njNibPNp, view);
                }
            });
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("default_bank") : null;
        this.defaultBank = serializable instanceof UpiSinglePspBankAccount ? (UpiSinglePspBankAccount) serializable : null;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("new_bank") : null;
        this.newBank = serializable2 instanceof UpiSinglePspBankAccount ? (UpiSinglePspBankAccount) serializable2 : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(net.one97.paytm.passbook.SFMiYa.pass_upi_popup_round_corner);
        }
        this.uthDefaultAccountLayout = inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.layout_popup_receive_money, container, false);
        wPmIc();
        return this.uthDefaultAccountLayout;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        int i10 = (int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.85d);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(i10, -2);
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = manager.rtsRj();
            uvR31TdRtsRj.ivfTYNl(this, tag);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void wPmIc() {
        View view;
        ConstraintLayout constraintLayout;
        View view2;
        ConstraintLayout constraintLayout2;
        TextView textView;
        AppCompatImageView appCompatImageView;
        View view3 = this.uthDefaultAccountLayout;
        if (view3 != null && (appCompatImageView = (AppCompatImageView) view3.findViewById(net.one97.paytm.passbook.U080F.iv_popup_close)) != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    N1vNRFSd.dxmdhl6(this.njNibPNp, view4);
                }
            });
        }
        View view4 = this.uthDefaultAccountLayout;
        if (view4 != null && (textView = (TextView) view4.findViewById(net.one97.paytm.passbook.U080F.tv_popup_content)) != null) {
            int i10 = net.one97.paytm.passbook.Gyx10a.passbook_receive_money_popup_desc;
            UpiSinglePspBankAccount upiSinglePspBankAccount = this.newBank;
            String bank = upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getBank() : null;
            UpiSinglePspBankAccount upiSinglePspBankAccount2 = this.newBank;
            textView.setText(getString(i10, bank, "", upiSinglePspBankAccount2 != null ? upiSinglePspBankAccount2.getDisplayAccountNumber() : null));
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount3 = this.defaultBank;
        if (upiSinglePspBankAccount3 != null && (view2 = this.uthDefaultAccountLayout) != null && (constraintLayout2 = (ConstraintLayout) view2.findViewById(net.one97.paytm.passbook.U080F.item_default_bank)) != null) {
            oBgel(constraintLayout2, upiSinglePspBankAccount3, true);
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount4 = this.newBank;
        if (upiSinglePspBankAccount4 != null && (view = this.uthDefaultAccountLayout) != null && (constraintLayout = (ConstraintLayout) view.findViewById(net.one97.paytm.passbook.U080F.item_new_bank)) != null) {
            oBgel(constraintLayout, upiSinglePspBankAccount4, false);
        }
        View view5 = this.uthDefaultAccountLayout;
        TextView textView2 = view5 != null ? (TextView) view5.findViewById(net.one97.paytm.passbook.U080F.brn_proceed) : null;
        this.proceedButtonTV = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    N1vNRFSd.oXxpXY(this.njNibPNp, view6);
                }
            });
        }
    }

    public final void zQo6G(AAnYcst onButtonClick) {
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        this.onButtonClick = onButtonClick;
    }
}
