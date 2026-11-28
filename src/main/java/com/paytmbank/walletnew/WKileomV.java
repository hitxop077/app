package com.paytmbank.walletnew;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.IStaticWidget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\u000fJ\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00062\u000e\u0010(\u001a\n\u0018\u00010&j\u0004\u0018\u0001`'H\u0002¢\u0006\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010:\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R$\u0010>\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u00103\"\u0004\b=\u00105R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010N\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010Z\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR$\u0010^\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010S\"\u0004\b]\u0010UR\"\u0010b\u001a\u00020_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010m\u001a\u0004\u0018\u00010f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006n"}, d2 = {"Lcom/paytmbank/walletnew/WKileomV;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "ekiPo", "", "errorMsg", "showErrorDialog", "(Ljava/lang/String;)V", "Landroid/view/View;", SFConstants.VIEW, p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "catQJwg", "fNlKEW8", "", "data", "lF33E", "(Ljava/lang/Double;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "oXxpXY", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Lcom/paytmbank/walletnew/r7;", "njNibPNp", "Lcom/paytmbank/walletnew/r7;", "viewModel", "Landroidx/constraintlayout/widget/ConstraintLayout;", "vo5p9AUA", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClViewPassbook", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setClViewPassbook", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "clViewPassbook", "gmzPK", "getClAddMoney", "setClAddMoney", "clAddMoney", "zYD7SXW6", "getClCstHelpDesk", "setClCstHelpDesk", "clCstHelpDesk", "Landroid/widget/TextView;", "xINpNt2d", "Landroid/widget/TextView;", "getTvUpdatedBalance", "()Landroid/widget/TextView;", "setTvUpdatedBalance", "(Landroid/widget/TextView;)V", "tvUpdatedBalance", "Lcom/paytmbank/walletnew/J7VuS2H;", "fdmP9GD", "Lcom/paytmbank/walletnew/J7VuS2H;", "getListener", "()Lcom/paytmbank/walletnew/J7VuS2H;", "setListener", "(Lcom/paytmbank/walletnew/J7VuS2H;)V", "listener", "Landroid/widget/ImageView;", "vskcqLTQ", "Landroid/widget/ImageView;", "getIvOpenCST", "()Landroid/widget/ImageView;", "setIvOpenCST", "(Landroid/widget/ImageView;)V", "ivOpenCST", "pz7TsV", "getIvOpenPassbook", "setIvOpenPassbook", "ivOpenPassbook", "dNE3s", "getIvOpenAddMoneyToWallet", "setIvOpenAddMoneyToWallet", "ivOpenAddMoneyToWallet", "", "i2VlO", "Z", "isScratchCardShown", "()Z", "setScratchCardShown", "(Z)V", "Landroid/widget/FrameLayout;", "zigsCJW", "Landroid/widget/FrameLayout;", "getAdvFrameLayout", "()Landroid/widget/FrameLayout;", "setAdvFrameLayout", "(Landroid/widget/FrameLayout;)V", "advFrameLayout", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WKileomV extends W8ZYB implements View.OnClickListener {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ImageView ivOpenAddMoneyToWallet;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public J7VuS2H listener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ConstraintLayout clAddMoney;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isScratchCardShown;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public r7 viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ImageView ivOpenPassbook;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ConstraintLayout clViewPassbook;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ImageView ivOpenCST;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView tvUpdatedBalance;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ConstraintLayout clCstHelpDesk;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public FrameLayout advFrameLayout;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[BhxfkcI.values().length];
            try {
                iArr[BhxfkcI.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BhxfkcI.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BhxfkcI.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final void dxmdhl6(WKileomV wKileomV, L6ItbIS result) {
        Intrinsics.checkNotNullParameter(result, "result");
        BhxfkcI bhxfkcIELbhX59K = result.eLbhX59K();
        int i10 = bhxfkcIELbhX59K == null ? -1 : MY3jR.eszJ2B0a[bhxfkcIELbhX59K.ordinal()];
        if (i10 == 2) {
            wKileomV.fNlKEW8();
        } else {
            if (i10 != 3) {
                return;
            }
            wKileomV.oXxpXY(result.aXYSYCVY());
        }
    }

    private final void ekiPo() {
        androidx.lifecycle.AfGFIA afGFIAJcL6PiUV;
        androidx.lifecycle.AfGFIA afGFIAAhxwvx7;
        r7 r7Var = this.viewModel;
        if (r7Var != null && (afGFIAAhxwvx7 = r7Var.ahxwvx7()) != null) {
            afGFIAAhxwvx7.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.UUkLID
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    WKileomV.k1LND7E1(this.njNibPNp, (L6ItbIS) obj);
                }
            });
        }
        r7 r7Var2 = this.viewModel;
        if (r7Var2 == null || (afGFIAJcL6PiUV = r7Var2.jcL6PiUV()) == null) {
            return;
        }
        afGFIAJcL6PiUV.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.BlcPEwBI
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                WKileomV.dxmdhl6(this.njNibPNp, (L6ItbIS) obj);
            }
        });
    }

    public static final void k1LND7E1(WKileomV wKileomV, L6ItbIS l6ItbIS) {
        BhxfkcI bhxfkcIELbhX59K = l6ItbIS != null ? l6ItbIS.eLbhX59K() : null;
        int i10 = bhxfkcIELbhX59K == null ? -1 : MY3jR.eszJ2B0a[bhxfkcIELbhX59K.ordinal()];
        if (i10 == 1) {
            TextView textView = wKileomV.tvUpdatedBalance;
            if (textView != null) {
                textView.setText(wKileomV.getString(KOcix7AQ.p2b_updated_balance, "--,--"));
                return;
            }
            return;
        }
        if (i10 == 2) {
            wKileomV.lF33E((Double) l6ItbIS.eszJ2B0a());
        } else {
            if (i10 != 3) {
                return;
            }
            wKileomV.oXxpXY(l6ItbIS != null ? l6ItbIS.aXYSYCVY() : null);
        }
    }

    public static final void mEx3H(WKileomV wKileomV, SanitizedResponseModel sanitizedResponseModel) {
        FrameLayout frameLayout = wKileomV.advFrameLayout;
        if (frameLayout != null) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            FragmentManager childFragmentManager = wKileomV.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            o5z56vt6.eszJ2B0a(childFragmentManager, frameLayout, sanitizedResponseModel.getRvWidgets(), "P2B_post_txn", sanitizedResponseModel.getGaListener());
        }
    }

    private final void showErrorDialog(String errorMsg) {
        String string = getString(KOcix7AQ.p2b_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(KOcix7AQ.p2b_default_error);
        if (TextUtils.isEmpty(errorMsg)) {
            errorMsg = string2;
        }
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(getContext());
        jmXmcSi.setTitle(string);
        jmXmcSi.zDWsfFRp(errorMsg);
        jmXmcSi.eLbhX59K(-1, getString(KOcix7AQ.p2b_ok), new View.OnClickListener() { // from class: com.paytmbank.walletnew.EKUrxa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WKileomV.wPmIc(jmXmcSi, view);
            }
        });
        jmXmcSi.show();
    }

    public static final void wPmIc(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public final void a(View view) {
        this.clViewPassbook = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.cl_view_passbook) : null;
        this.clCstHelpDesk = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.cl_cst_help) : null;
        this.clAddMoney = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.cl_add_money) : null;
        this.tvUpdatedBalance = view != null ? (TextView) view.findViewById(IN53Wicu.walletBalanceTv) : null;
        this.ivOpenCST = view != null ? (ImageView) view.findViewById(IN53Wicu.ic_help_arrow) : null;
        this.ivOpenPassbook = view != null ? (ImageView) view.findViewById(IN53Wicu.ic_arrow_view_passbook) : null;
        this.ivOpenAddMoneyToWallet = view != null ? (ImageView) view.findViewById(IN53Wicu.ic_arrow_add_money) : null;
        this.advFrameLayout = view != null ? (FrameLayout) view.findViewById(IN53Wicu.fl_adv) : null;
        ImageView imageView = this.ivOpenCST;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.ivOpenAddMoneyToWallet;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = this.ivOpenPassbook;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout = this.clViewPassbook;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout2 = this.clAddMoney;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout3 = this.clCstHelpDesk;
        if (constraintLayout3 != null) {
            constraintLayout3.setOnClickListener(this);
        }
        if (P2bListenerProvider.INSTANCE.getP2bInteractionListener().isWalletAddMoneyCTAEnabled()) {
            ConstraintLayout constraintLayout4 = this.clAddMoney;
            if (constraintLayout4 != null) {
                constraintLayout4.setVisibility(0);
            }
        } else {
            ConstraintLayout constraintLayout5 = this.clAddMoney;
            if (constraintLayout5 != null) {
                constraintLayout5.setVisibility(8);
            }
        }
        catQJwg();
    }

    public final void catQJwg() {
        androidx.lifecycle.AfGFIA afGFIACS1hSU;
        r7 r7Var = this.viewModel;
        if (r7Var == null || (afGFIACS1hSU = r7Var.cS1hSU()) == null) {
            return;
        }
        afGFIACS1hSU.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.QxefRTf2
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                WKileomV.mEx3H(this.njNibPNp, (SanitizedResponseModel) obj);
            }
        });
    }

    public final void fNlKEW8() {
        VaiTyLF vaiTyLF;
        androidx.lifecycle.AfGFIA afGFIAUGNMI;
        androidx.lifecycle.AfGFIA afGFIAJcL6PiUV;
        if (this.isScratchCardShown) {
            return;
        }
        this.isScratchCardShown = true;
        r7 r7Var = this.viewModel;
        L6ItbIS l6ItbIS = (r7Var == null || (afGFIAJcL6PiUV = r7Var.jcL6PiUV()) == null) ? null : (L6ItbIS) afGFIAJcL6PiUV.getValue();
        if (l6ItbIS == null || (vaiTyLF = (VaiTyLF) l6ItbIS.eszJ2B0a()) == null) {
            return;
        }
        IP2bInteractionListener p2bInteractionListener = P2bListenerProvider.INSTANCE.getP2bInteractionListener();
        r7 r7Var2 = this.viewModel;
        IStaticWidget iStaticWidget = (r7Var2 == null || (afGFIAUGNMI = r7Var2.uGNMI()) == null) ? null : (IStaticWidget) afGFIAUGNMI.getValue();
        Context context = getContext();
        FragmentActivity activity = getActivity();
        FragmentManager supportFragmentManager = activity != null ? activity.getSupportFragmentManager() : null;
        r7 r7Var3 = this.viewModel;
        String strKHUok5hr = r7Var3 != null ? r7Var3.kHUok5hr() : null;
        r7 r7Var4 = this.viewModel;
        p2bInteractionListener.onTransactionComplete(iStaticWidget, context, supportFragmentManager, strKHUok5hr, r7Var4 != null ? r7Var4.o8XBpFs() : null, vaiTyLF.b(), "PB_WALLET_P2B");
    }

    public final void lF33E(Double data) {
        if (data != null) {
            String strC1pvtY = CLofV.c1pvtY(String.valueOf(data.doubleValue()), "");
            TextView textView = this.tvUpdatedBalance;
            if (textView != null) {
                textView.setText(getString(KOcix7AQ.p2b_updated_balance, strC1pvtY));
            }
        }
    }

    public final void oXxpXY(PBNetworkCustomError error) {
        J7VuS2H j7VuS2H = this.listener;
        if (j7VuS2H != null) {
            j7VuS2H.hideLoader();
        }
        if (error == null) {
            showErrorDialog(null);
            return;
        }
        String strValueOf = String.valueOf(error.getStatusCode());
        if (StringsKt.equals("401", strValueOf, true) || StringsKt.equals("403", strValueOf, true) || StringsKt.equals("410", strValueOf, true)) {
            P2bListenerProvider.INSTANCE.getP2bInteractionListener().showSessionTimeoutAlert(getActivity(), null, null, new PBNetworkCustomError(), false, true);
        } else {
            showErrorDialog(error.getAlertMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof J7VuS2H) {
            this.listener = (J7VuS2H) context;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        J7VuS2H j7VuS2H;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = IN53Wicu.ic_arrow_add_money;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            J7VuS2H j7VuS2H2 = this.listener;
            if (j7VuS2H2 != null) {
                j7VuS2H2.a();
                return;
            }
            return;
        }
        int i11 = IN53Wicu.cl_add_money;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            J7VuS2H j7VuS2H3 = this.listener;
            if (j7VuS2H3 != null) {
                j7VuS2H3.a();
                return;
            }
            return;
        }
        int i12 = IN53Wicu.cl_cst_help;
        if (numValueOf == null || numValueOf.intValue() != i12) {
            int i13 = IN53Wicu.ic_help_arrow;
            if (numValueOf == null || numValueOf.intValue() != i13) {
                int i14 = IN53Wicu.ic_arrow_view_passbook;
                if (numValueOf != null && numValueOf.intValue() == i14) {
                    J7VuS2H j7VuS2H4 = this.listener;
                    if (j7VuS2H4 != null) {
                        j7VuS2H4.openPassbook();
                        return;
                    }
                    return;
                }
                int i15 = IN53Wicu.cl_view_passbook;
                if (numValueOf == null || numValueOf.intValue() != i15 || (j7VuS2H = this.listener) == null) {
                    return;
                }
                j7VuS2H.openPassbook();
                return;
            }
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM("p2bPostTxnCstDeeplink", "paytmmp://mini-app?aId=5bdde7c737ee423b98beb769b281df5e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49Y3N0X2Zsb3cifQ==&verticalId=2");
        Context contextRequireContext = requireContext();
        if (contextRequireContext == null || stringfromGTM == null) {
            return;
        }
        companion.getP2bInteractionListener().fireDeplink(contextRequireContext, stringfromGTM);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        r7 r7Var;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.p2b_bottom_navigation_fragment, container, false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            androidx.lifecycle.KpPYc30.MY3jR.C0606MY3jR c0606MY3jR = androidx.lifecycle.KpPYc30.MY3jR.Companion;
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            r7Var = (r7) new androidx.lifecycle.KpPYc30(activity, c0606MY3jR.eszJ2B0a(application)).eszJ2B0a(r7.class);
        } else {
            r7Var = null;
        }
        this.viewModel = r7Var;
        a(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ekiPo();
    }
}
