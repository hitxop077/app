package net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VaiTyLF;
import androidx.recyclerview.widget.GridLayoutManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.UpiPluginNoBankAccountViewModel;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001<B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J7\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004R\u0016\u0010.\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/ZKBAd;", "Lsd/HicDZW;", "Ltj/LNd998w$MY3jR;", "<init>", "()V", "", "oBgel", "Ljava/util/ArrayList;", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "Lkotlin/collections/ArrayList;", "list", "oXxpXY", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "tGEOvI2", "(Ljava/util/List;)V", "initView", "dxmdhl6", "", "responseCode", "", "zQo6G", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "position", "bankProvider", "zJbzlQN", "(ILnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "cOkM2", "rjEcYLh", "njNibPNp", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "provider", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginNoBankAccountViewModel;", "vo5p9AUA", "Lkotlin/Lazy;", "mEx3H", "()Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginNoBankAccountViewModel;", "viewModel", "Lmp/JQAVH;", "gmzPK", "Lmp/JQAVH;", "viewBinding", "zYD7SXW6", "Ljava/lang/String;", "xINpNt2d", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZKBAd extends p562sd.HicDZW implements tj.LNd998w.MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public p394mp.JQAVH viewBinding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR provider;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String responseCode;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final VaiTyLF invoke() {
            return (VaiTyLF) this.$ownerProducer.invoke();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.ZKBAd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZKBAd eszJ2B0a(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bank, String responseCode) {
            Intrinsics.checkNotNullParameter(bank, "bank");
            Intrinsics.checkNotNullParameter(responseCode, "responseCode");
            ZKBAd zKBAd = new ZKBAd();
            Bundle bundle = new Bundle();
            bundle.putSerializable("selected_bank", bank);
            bundle.putString("response_code", responseCode);
            zKBAd.setArguments(bundle);
            return zKBAd;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return BgOcqi.eLbhX59K(this.$owner$delegate).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (mY3jR = (giothpj5.MY3jR) function0.invoke()) != null) {
                return mY3jR;
            }
            VaiTyLF vaiTyLFELbhX59K = BgOcqi.eLbhX59K(this.$owner$delegate);
            androidx.lifecycle.SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof androidx.lifecycle.SFMiYa ? (androidx.lifecycle.SFMiYa) vaiTyLFELbhX59K : null;
            return sFMiYa != null ? sFMiYa.getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
        }
    }

    public ZKBAd() {
        Function0 function0 = new Function0() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZKBAd.yhZm6(this.njNibPNp);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new LNd998w(new RFQ3AA8(this)));
        this.viewModel = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(UpiPluginNoBankAccountViewModel.class), new N1vNRFSd(lazy), new XbU7b(null, lazy), function0);
    }

    private final void dxmdhl6() {
        if (getActivity() == null || !isAdded()) {
            return;
        }
        Uj.N1vNRFSd.INSTANCE.eszJ2B0a().showNow(getChildFragmentManager(), Uj.N1vNRFSd.class.getName());
    }

    private final void initView() {
        p394mp.JQAVH jqavh = this.viewBinding;
        String str = null;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            jqavh = null;
        }
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.provider;
        if (c1889MY3jR != null) {
            if (c1889MY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("provider");
            }
            jqavh.gmzPK.vo5p9AUA.setText(getString(p363lp.GU39Hcg.upi_account_change_bottom_bar_text, p497q7.LNd998w.fk0tr(getContext())));
        }
        if (this.responseCode != null) {
            ConstraintLayout root = jqavh.xINpNt2d.getRoot();
            String str2 = this.responseCode;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("responseCode");
            } else {
                str = str2;
            }
            root.setVisibility(zQo6G(str) ? 0 : 8);
        }
        jqavh.xINpNt2d.getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.ItX6BnZf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZKBAd.lF33E(this.njNibPNp, view);
            }
        });
        jqavh.gmzPK.getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.GMtmhHQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZKBAd.wPmIc(this.njNibPNp, view);
            }
        });
    }

    public static final void lF33E(ZKBAd zKBAd, View view) {
        String strEeLOeo0r = UpiGTMLoader.pv6OM().eeLOeo0r();
        O0DWnU.eszJ2B0a("UPI_Deeplink_Opened", strEeLOeo0r);
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(zKBAd.getActivity(), strEeLOeo0r);
    }

    private final UpiPluginNoBankAccountViewModel mEx3H() {
        return (UpiPluginNoBankAccountViewModel) this.viewModel.getValue();
    }

    private final void oBgel() {
        mEx3H().q621agW();
        mEx3H().wsnPLH().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZKBAd.zECWbFJ(this.njNibPNp, (List) obj);
            }
        }));
    }

    private final ArrayList oXxpXY(ArrayList list) {
        Iterator it2 = list.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it2.next();
            String iin = c1889MY3jR.getIin();
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.provider;
            if (c1889MY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("provider");
                c1889MY3jR2 = null;
            }
            if (!Intrinsics.areEqual(iin, c1889MY3jR2.getIin())) {
                if (i10 >= 4) {
                    break;
                }
                arrayList.add(c1889MY3jR);
                i10++;
            }
        }
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR3 = new net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR();
        if (getContext() != null) {
            Context context = getContext();
            c1889MY3jR3.accountProvider = context != null ? context.getString(p363lp.GU39Hcg.upi_others) : null;
            arrayList.add(c1889MY3jR3);
        }
        return arrayList;
    }

    private final void tGEOvI2(List list) {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        p394mp.JQAVH jqavh = this.viewBinding;
        p394mp.JQAVH jqavh2 = null;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            jqavh = null;
        }
        jqavh.zYD7SXW6.setLayoutManager(new GridLayoutManager(getContext(), 5));
        p394mp.JQAVH jqavh3 = this.viewBinding;
        if (jqavh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            jqavh2 = jqavh3;
        }
        jqavh2.zYD7SXW6.setAdapter(new p599tj.LNd998w(list, this));
    }

    public static final void wPmIc(ZKBAd zKBAd, View view) {
        zKBAd.dxmdhl6();
    }

    public static final KpPYc30.RFQ3AA8 yhZm6(ZKBAd zKBAd) {
        Ak.MY3jR.C0004MY3jR c0004MY3jR = Ak.MY3jR.eLbhX59K;
        Context contextRequireContext = zKBAd.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Ak.MY3jR mY3jREszJ2B0a = c0004MY3jR.eszJ2B0a(contextRequireContext);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        Context contextRequireContext2 = zKBAd.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(mY3jR, contextRequireContext2, null, 2, null);
        Application application = zKBAd.requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return new p659vj.AAnYcst(mY3jREszJ2B0a, n1vNRFSdELbhX59K, application);
    }

    public static final Unit zECWbFJ(ZKBAd zKBAd, List list) {
        if (list != null) {
            zKBAd.tGEOvI2(zKBAd.oXxpXY((ArrayList) list));
        }
        return Unit.INSTANCE;
    }

    private final boolean zQo6G(String responseCode) {
        List listIu8f9oI = UpiGTMLoader.pv6OM().iu8f9oI();
        return listIu8f9oI.isEmpty() || !listIu8f9oI.contains(responseCode);
    }

    @Override // tj.LNd998w.MY3jR
    public void cOkM2() {
        Fragment parentFragment = getParentFragment();
        Gyx10a gyx10a = parentFragment instanceof Gyx10a ? (Gyx10a) parentFragment : null;
        if (gyx10a != null) {
            gyx10a.eYV4OT();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("selected_bank") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
        this.provider = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializable;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("response_code") : null;
        Intrinsics.checkNotNull(string, "null cannot be cast to non-null type kotlin.String");
        this.responseCode = string;
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "screen_open", "", "", "", "/bank_account_not_found", "TPAP_UPI");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(p363lp.XbU7b.fragment_upi_plugin_no_bank_account_found, container, false);
        this.viewBinding = p394mp.JQAVH.eszJ2B0a(viewInflate);
        initView();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        oBgel();
    }

    @Override // tj.LNd998w.MY3jR
    public void zJbzlQN(int position, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bankProvider) {
        Intrinsics.checkNotNullParameter(bankProvider, "bankProvider");
        Fragment parentFragment = getParentFragment();
        Gyx10a gyx10a = parentFragment instanceof Gyx10a ? (Gyx10a) parentFragment : null;
        if (gyx10a != null) {
            gyx10a.wfoNLtWI(bankProvider);
        }
        Fragment parentFragment2 = getParentFragment();
        Gyx10a gyx10a2 = parentFragment2 instanceof Gyx10a ? (Gyx10a) parentFragment2 : null;
        if (gyx10a2 != null) {
            gyx10a2.zqnm7T("top_bank_selected");
        }
    }

    @Override // tj.LNd998w.MY3jR
    public void rjEcYLh() {
    }
}
