package net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment;

import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.UpiPluginChooseBankAccountActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 02\u00020\u00012\u00020\u00022\u00020\u0003:\u00011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001f\u001a\u00020\u00062\u001a\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u001cj\b\u0012\u0004\u0012\u00020\u000b`\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/AXWzg4r;", "Lsd/HicDZW;", "", "Ltj/MY3jR$MY3jR;", "<init>", "()V", "", "mEx3H", "fNlKEW8", "k1LND7E1", "lF33E", "", "action", "eventLabel", "oXxpXY", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "refIds", "dJso1", "(Ljava/util/ArrayList;)V", "Lmp/W7Cnq5;", "njNibPNp", "Lmp/W7Cnq5;", "binding", "vo5p9AUA", "Ljava/util/ArrayList;", "mSelectedBankIds", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "gmzPK", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "Lik/RFQ3AA8;", "zYD7SXW6", "Lik/RFQ3AA8;", "eventFluxSubscriber", "xINpNt2d", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AXWzg4r extends p562sd.HicDZW implements p775zj.AAnYcst, p599tj.MY3jR.InterfaceC2265MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p394mp.W7Cnq5 binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList mSelectedBankIds = new ArrayList();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public p265ik.RFQ3AA8 eventFluxSubscriber;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.AXWzg4r$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AXWzg4r eszJ2B0a() {
            return new AXWzg4r();
        }

        public Companion() {
        }
    }

    private final void fNlKEW8() {
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf;
        List<UpiSinglePspBankAccount> bankAccountList;
        List<UpiSinglePspBankAccount> bankAccountList2;
        UpiSinglePspBankAccount selectedBankAccount;
        if (getActivity() == null) {
            return;
        }
        if (getActivity() instanceof UpiPluginChooseBankAccountActivity) {
            UpiPluginChooseBankAccountActivity upiPluginChooseBankAccountActivity = (UpiPluginChooseBankAccountActivity) getActivity();
            String strNimiGA = upiPluginChooseBankAccountActivity != null ? upiPluginChooseBankAccountActivity.getRedirectUrl() : null;
            if (!TextUtils.isEmpty(strNimiGA)) {
                if (Intrinsics.areEqual(strNimiGA, "paytmmp://self_destroy") || Intrinsics.areEqual(strNimiGA, "AUTH_UPI_ONBOARDING_REDIRECT_ACCOUNT_LIST")) {
                    requireActivity().setResult(-1, requireActivity().getIntent());
                    requireActivity().finish();
                    return;
                }
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(getActivity(), strNimiGA);
            }
        }
        Intent intent = new Intent();
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf2 = this.userUpiDetails;
        if (itX6BnZf2 != null) {
            if ((itX6BnZf2 != null ? itX6BnZf2.getBankAccountList() : null) != null && (itX6BnZf = this.userUpiDetails) != null && (bankAccountList = itX6BnZf.getBankAccountList()) != null && (!bankAccountList.isEmpty())) {
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf3 = this.userUpiDetails;
                if (itX6BnZf3 != null && (selectedBankAccount = itX6BnZf3.getSelectedBankAccount()) != null) {
                    intent.putExtra("selected_bank", CollectionsKt.arrayListOf(selectedBankAccount));
                }
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf4 = this.userUpiDetails;
                if (itX6BnZf4 != null && (bankAccountList2 = itX6BnZf4.getBankAccountList()) != null) {
                    intent.putExtra("bank_account_list", CollectionsKt.arrayListOf(bankAccountList2));
                }
            }
        }
        requireActivity().setResult(-1, intent);
        requireActivity().finish();
    }

    private final void lF33E() {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.uTIfLNK0();
    }

    private final void mEx3H() {
        if (getActivity() != null) {
            UpiPluginChooseBankAccountActivity upiPluginChooseBankAccountActivity = (UpiPluginChooseBankAccountActivity) getActivity();
            O0DWnU.eszJ2B0a("UPI_MAPPER", "handleFinishCall:: isRegistration " + (upiPluginChooseBankAccountActivity != null ? Boolean.valueOf(upiPluginChooseBankAccountActivity.getIsAddDefaultBank()) : null));
            UpiPluginChooseBankAccountActivity upiPluginChooseBankAccountActivity2 = (UpiPluginChooseBankAccountActivity) getActivity();
            if (upiPluginChooseBankAccountActivity2 == null || !upiPluginChooseBankAccountActivity2.getIsAddDefaultBank()) {
                fNlKEW8();
            } else {
                k1LND7E1();
            }
        }
    }

    private final void oXxpXY(String action, String eventLabel) {
        if (getActivity() != null) {
            Context context = getContext();
            UpiPluginChooseBankAccountActivity upiPluginChooseBankAccountActivity = (UpiPluginChooseBankAccountActivity) getActivity();
            Qq2TyU2J.aXYSYCVY(context, "mapper_in_bank_linking_flow", action, upiPluginChooseBankAccountActivity != null ? upiPluginChooseBankAccountActivity.lxTJQA() : null, eventLabel, "", "", "TPAP_UPI");
        }
    }

    public static final void wPmIc(AXWzg4r aXWzg4r, View view) {
        aXWzg4r.mSelectedBankIds.isEmpty();
    }

    @Override // p599tj.MY3jR.InterfaceC2265MY3jR
    public void dJso1(ArrayList refIds) {
        if (refIds != null) {
            this.mSelectedBankIds = refIds;
        }
    }

    public final void k1LND7E1() {
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf;
        List<UpiSinglePspBankAccount> bankAccountList;
        UpiSinglePspBankAccount selectedBankAccount;
        if (getActivity() == null) {
            return;
        }
        if (getActivity() instanceof UpiPluginChooseBankAccountActivity) {
            UpiPluginChooseBankAccountActivity upiPluginChooseBankAccountActivity = (UpiPluginChooseBankAccountActivity) getActivity();
            String accountType = null;
            String strNimiGA = upiPluginChooseBankAccountActivity != null ? upiPluginChooseBankAccountActivity.getRedirectUrl() : null;
            UpiPluginChooseBankAccountActivity upiPluginChooseBankAccountActivity2 = (UpiPluginChooseBankAccountActivity) getActivity();
            Integer numValueOf = upiPluginChooseBankAccountActivity2 != null ? Integer.valueOf(upiPluginChooseBankAccountActivity2.kbvYIwF()) : null;
            if (TextUtils.isEmpty(strNimiGA)) {
                Wj.AAnYcst aAnYcstIvfTYNl = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Intent intentZDWsfFRp = aAnYcstIvfTYNl.zDWsfFRp(contextRequireContext);
                if (intentZDWsfFRp != null) {
                    intentZDWsfFRp.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, this.userUpiDetails);
                    intentZDWsfFRp.putExtra("is_from_on_boarding", true);
                    intentZDWsfFRp.putExtra("on_boarding_flow", numValueOf);
                    intentZDWsfFRp.putExtra("mpin_set", true);
                    net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf2 = this.userUpiDetails;
                    if ((itX6BnZf2 != null ? itX6BnZf2.getBankAccountList() : null) != null && (itX6BnZf = this.userUpiDetails) != null && (bankAccountList = itX6BnZf.getBankAccountList()) != null && (!bankAccountList.isEmpty())) {
                        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf3 = this.userUpiDetails;
                        if (itX6BnZf3 != null && (selectedBankAccount = itX6BnZf3.getSelectedBankAccount()) != null) {
                            accountType = selectedBankAccount.getAccountType();
                        }
                        intentZDWsfFRp.putExtra("account_type_linked", accountType);
                    }
                    startActivity(intentZDWsfFRp);
                }
            } else {
                if (Intrinsics.areEqual(strNimiGA, "paytmmp://self_destroy") || Intrinsics.areEqual(strNimiGA, "AUTH_UPI_ONBOARDING_REDIRECT_ACCOUNT_LIST")) {
                    requireActivity().setResult(-1, requireActivity().getIntent());
                    requireActivity().finish();
                    return;
                }
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(getActivity(), strNimiGA);
            }
        }
        requireActivity().setResult(-1);
        requireActivity().finish();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(p363lp.XbU7b.fragment_upi_plugin_choose_bank, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        lF33E();
        p394mp.W7Cnq5 w7Cnq5ELbhX59K = p394mp.W7Cnq5.eLbhX59K(inflater);
        this.binding = w7Cnq5ELbhX59K;
        p394mp.W7Cnq5 w7Cnq5 = null;
        if (w7Cnq5ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5ELbhX59K = null;
        }
        w7Cnq5ELbhX59K.zYD7SXW6.setLayoutManager(new LinearLayoutManager(getActivity()));
        p394mp.W7Cnq5 w7Cnq6 = this.binding;
        if (w7Cnq6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq6 = null;
        }
        RecyclerView recyclerView = w7Cnq6.zYD7SXW6;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        recyclerView.setAdapter(new p599tj.MY3jR(fragmentActivityRequireActivity, this));
        p394mp.W7Cnq5 w7Cnq7 = this.binding;
        if (w7Cnq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq7 = null;
        }
        RecyclerView recyclerView2 = w7Cnq7.zYD7SXW6;
        net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        recyclerView2.addItemDecoration(new p629uj.MY3jR(gyx10a.rjljd6i(20.0f, fragmentActivityRequireActivity2)));
        p394mp.W7Cnq5 w7Cnq8 = this.binding;
        if (w7Cnq8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            w7Cnq5 = w7Cnq8;
        }
        w7Cnq5.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.wPmIc(this.njNibPNp, view);
            }
        });
        if (UpiGTMLoader.pv6OM().bBHqyf() && this.eventFluxSubscriber == null) {
            p265ik.RFQ3AA8 rfq3aa8EszJ2B0a = p265ik.RFQ3AA8.zYD7SXW6.eszJ2B0a(new p296jk.AAnYcst() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.O5Z56VT6
                @Override // p296jk.AAnYcst
                public final void eszJ2B0a(H5MapperUpiEventModel h5MapperUpiEventModel) {
                    AXWzg4r.dxmdhl6(this.eszJ2B0a, h5MapperUpiEventModel);
                }
            });
            this.eventFluxSubscriber = rfq3aa8EszJ2B0a;
            if (rfq3aa8EszJ2B0a != null) {
                rfq3aa8EszJ2B0a.dUI84();
            }
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }

    public static final void dxmdhl6(AXWzg4r aXWzg4r, H5MapperUpiEventModel h5MapperUpiEventModel) {
        if (h5MapperUpiEventModel != null) {
            aXWzg4r.oXxpXY("h5_closed", h5MapperUpiEventModel.getIsSeeded() ? YiyAhAFssd.nlkQvrowrThWX : "user_seeded_no");
        }
        aXWzg4r.mEx3H();
    }
}
