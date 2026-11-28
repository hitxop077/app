package com.paytmbank.walletnew;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyCommonDestinationView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J=\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\bj\b\u0012\u0004\u0012\u00020\u0005`\tH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\u0004R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/paytmbank/walletnew/GKyyOiH;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "", GAUtil.EVENT, "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "", "xINpNt2d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "layoutDest", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "d", "f", "Lcom/paytmbank/walletnew/utilitycommon/AddMoneyCommonDestinationView;", BaseViewModel.PaymentType.CARD, "Lcom/paytmbank/walletnew/IGmZk;", "destinationType", "oXxpXY", "(Lcom/paytmbank/walletnew/utilitycommon/AddMoneyCommonDestinationView;Lcom/paytmbank/walletnew/IGmZk;)V", "lF33E", "(Lcom/paytmbank/walletnew/IGmZk;Lcom/paytmbank/walletnew/utilitycommon/AddMoneyCommonDestinationView;)V", "h", "Lcom/paytmbank/walletnew/x0;", "njNibPNp", "Lcom/paytmbank/walletnew/x0;", "viewModel", "Lcom/paytmbank/walletnew/j4;", "vo5p9AUA", "Lcom/paytmbank/walletnew/j4;", "binding", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GKyyOiH extends OkJT6HP {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public x0 viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public j4 binding;

    public static final void dxmdhl6(GKyyOiH gKyyOiH, AddMoneyCommonDestinationView addMoneyCommonDestinationView, View view) {
        gKyyOiH.oXxpXY(addMoneyCommonDestinationView, IGmZk.TO_GIFTVOUCHER);
        gKyyOiH.xINpNt2d("custom_event", GAConstants.PPI_OPTION_CHANGED, CollectionsKt.arrayListOf(GAConstants.GV));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void oBgel(GKyyOiH gKyyOiH, View view) {
        FragmentActivity activity = gKyyOiH.getActivity();
        String[] strArr = new String[4];
        strArr[0] = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
        strArr[1] = "";
        strArr[2] = "";
        x0 x0Var = gKyyOiH.viewModel;
        if (x0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            x0Var = null;
        }
        strArr[3] = x0Var.hE6Cgm().get();
        MkXy0K3.zDWsfFRp(activity, "add_money", "add_money_wallet_activate", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, CollectionsKt.arrayListOf(strArr), null);
        new TPlO3().show(gKyyOiH.getChildFragmentManager(), TPlO3.class.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void wPmIc(GKyyOiH gKyyOiH, View view) {
        FragmentActivity activity = gKyyOiH.getActivity();
        String[] strArr = new String[4];
        strArr[0] = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
        strArr[1] = "";
        strArr[2] = "";
        x0 x0Var = gKyyOiH.viewModel;
        if (x0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            x0Var = null;
        }
        strArr[3] = x0Var.hE6Cgm().get();
        MkXy0K3.zDWsfFRp(activity, "add_money", "add_money_wallet_activate", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, CollectionsKt.arrayListOf(strArr), null);
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addMoneyListener.checkDeepLinking(context, "paytmmp://min_kyc?featuretype=popup");
    }

    private final void xINpNt2d(String event, String action, ArrayList labels) {
        String strOZ7qYn = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
        x0 x0Var = this.viewModel;
        if (x0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            x0Var = null;
        }
        V5yw5Kcl.uTIfLNK0(this, event, action, labels, strOZ7qYn, (String) x0Var.hE6Cgm().get(), GAConstants.WALLET_HOME_SCREEN_NAME, null, 64, null);
    }

    public static final void zECWbFJ(GKyyOiH gKyyOiH, AddMoneyCommonDestinationView addMoneyCommonDestinationView, View view) {
        gKyyOiH.xINpNt2d("custom_event", GAConstants.PPI_OPTION_CHANGED, CollectionsKt.arrayListOf("Wallet"));
        gKyyOiH.oXxpXY(addMoneyCommonDestinationView, IGmZk.TO_WALLET);
    }

    public final void d() {
        h();
        f();
    }

    public final void f() {
        LinearLayout linearLayout;
        Context context = getContext();
        IGmZk iGmZk = IGmZk.TO_GIFTVOUCHER;
        final AddMoneyCommonDestinationView addMoneyCommonDestinationView = new AddMoneyCommonDestinationView(context, iGmZk);
        x0 x0Var = this.viewModel;
        x0 x0Var2 = null;
        if (x0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            x0Var = null;
        }
        String str = (String) x0Var.hdY4U1I().get();
        if (str != null && str.length() != 0) {
            x0 x0Var3 = this.viewModel;
            if (x0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                x0Var3 = null;
            }
            addMoneyCommonDestinationView.setSubTitle((String) x0Var3.hdY4U1I().get());
        }
        addMoneyCommonDestinationView.setRadioButtonContentDescription(getString(KOcix7AQ.am_ab_gv_bottom_bs_selected));
        x0 x0Var4 = this.viewModel;
        if (x0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            x0Var2 = x0Var4;
        }
        if (x0Var2.uahdTd().getValue() == iGmZk) {
            addMoneyCommonDestinationView.setRadioButtonEnable(true);
        }
        addMoneyCommonDestinationView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.DJWNzF9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GKyyOiH.dxmdhl6(this.njNibPNp, addMoneyCommonDestinationView, view);
            }
        });
        j4 j4Var = this.binding;
        if (j4Var == null || (linearLayout = j4Var.f3465b) == null) {
            return;
        }
        linearLayout.addView(addMoneyCommonDestinationView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        LinearLayout linearLayout;
        if (getActivity() != null) {
            boolean zZPJpxWz = com.paytmbank.walletnew.utilitycommon.XbU7b.zPJpxWz();
            CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            String walletGrade = cJRWalletUtility.getWalletGrade(activity);
            Context context = getContext();
            IGmZk iGmZk = IGmZk.TO_WALLET;
            final AddMoneyCommonDestinationView addMoneyCommonDestinationView = new AddMoneyCommonDestinationView(context, iGmZk);
            x0 x0Var = this.viewModel;
            x0 x0Var2 = null;
            if (x0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                x0Var = null;
            }
            String str = (String) x0Var.ahGz5t().get();
            if (str != null && str.length() != 0) {
                addMoneyCommonDestinationView.setSubTitle(str);
            }
            addMoneyCommonDestinationView.setRadioButtonContentDescription(getString(KOcix7AQ.am_ab_wallet_bs_selected));
            if (zZPJpxWz) {
                FragmentActivity activity2 = getActivity();
                String[] strArr = new String[4];
                strArr[0] = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
                strArr[1] = "";
                strArr[2] = "";
                x0 x0Var3 = this.viewModel;
                if (x0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    x0Var2 = x0Var3;
                }
                strArr[3] = x0Var2.hE6Cgm().get();
                MkXy0K3.zDWsfFRp(activity2, "add_money", "add_money_wallet_status", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, CollectionsKt.arrayListOf(strArr), "Inactive");
                String string = getString(KOcix7AQ.now_acivate_wallet);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                addMoneyCommonDestinationView.setOtherText(string);
                addMoneyCommonDestinationView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.WPmPMv
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GKyyOiH.wPmIc(this.njNibPNp, view);
                    }
                });
                addMoneyCommonDestinationView.setDisabled(true);
            } else if (Intrinsics.areEqual("Non Wallet Account", walletGrade)) {
                FragmentActivity activity3 = getActivity();
                String[] strArr2 = new String[4];
                strArr2[0] = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
                strArr2[1] = "";
                strArr2[2] = "";
                x0 x0Var4 = this.viewModel;
                if (x0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    x0Var2 = x0Var4;
                }
                strArr2[3] = x0Var2.hE6Cgm().get();
                MkXy0K3.zDWsfFRp(activity3, "add_money", "add_money_wallet_status", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, CollectionsKt.arrayListOf(strArr2), "Inactive");
                String string2 = getString(KOcix7AQ.now_acivate_wallet);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                addMoneyCommonDestinationView.setOtherText(string2);
                addMoneyCommonDestinationView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Ccdi8Piu
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GKyyOiH.oBgel(this.njNibPNp, view);
                    }
                });
            } else {
                x0 x0Var5 = this.viewModel;
                if (x0Var5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    x0Var2 = x0Var5;
                }
                if (x0Var2.uahdTd().getValue() == iGmZk) {
                    addMoneyCommonDestinationView.setRadioButtonEnable(true);
                }
                addMoneyCommonDestinationView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.NnlU3j2H
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GKyyOiH.zECWbFJ(this.njNibPNp, addMoneyCommonDestinationView, view);
                    }
                });
            }
            addMoneyCommonDestinationView.setHorizontalLineVisible();
            j4 j4Var = this.binding;
            if (j4Var == null || (linearLayout = j4Var.f3465b) == null) {
                return;
            }
            linearLayout.addView(addMoneyCommonDestinationView);
        }
    }

    public final void lF33E(IGmZk destinationType, AddMoneyCommonDestinationView card) {
        LinearLayout linearLayout;
        j4 j4Var = this.binding;
        if (j4Var == null || (linearLayout = j4Var.f3465b) == null) {
            return;
        }
        int childCount = linearLayout.getChildCount() - 1;
        if (childCount >= 0) {
            int i10 = 0;
            while (true) {
                View childAt = linearLayout.getChildAt(i10);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.AddMoneyCommonDestinationView");
                ((AddMoneyCommonDestinationView) childAt).setRadioButtonEnable(false);
                if (i10 == childCount) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        card.setRadioButtonEnable(true);
    }

    public final void oXxpXY(AddMoneyCommonDestinationView card, IGmZk destinationType) {
        lF33E(destinationType, card);
        x0 x0Var = this.viewModel;
        if (x0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            x0Var = null;
        }
        x0Var.uahdTd().postValue(destinationType);
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup layoutDest, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PUGL0nwi.MY3jR mY3jR = PUGL0nwi.zDWsfFRp;
            FragmentActivity activity2 = getActivity();
            this.viewModel = (x0) new androidx.lifecycle.KpPYc30(activity, mY3jR.eszJ2B0a(activity2 != null ? activity2.getApplication() : null, this)).eszJ2B0a(x0.class);
        }
        androidx.databinding.VI3TfJlk vI3TfJlkOZ7qYn = androidx.databinding.W7Cnq5.oZ7qYn(inflater, UpCEL.layout_new_addmoney_selectdestination, layoutDest, false);
        Intrinsics.checkNotNull(vI3TfJlkOZ7qYn, "null cannot be cast to non-null type com.paytmbank.walletnew.databinding.LayoutNewAddmoneySelectdestinationBinding");
        this.binding = (j4) vI3TfJlkOZ7qYn;
        d();
        j4 j4Var = this.binding;
        if (j4Var != null) {
            return j4Var.getRoot();
        }
        return null;
    }
}
