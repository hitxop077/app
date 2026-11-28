package net.one97.paytm.nativesdk.instruments.emi.banklist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.databinding.FragmentEmiBankListBinding;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.netbanking.adapter.MajorBankListAdapter;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0003)*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010 \u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010!\u001a\u00020\u0015H\u0002J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\b\u0010$\u001a\u00020\u0015H\u0002J\u0006\u0010%\u001a\u00020\u0015J\u000e\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0007j\b\u0012\u0004\u0012\u00020\u000b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiBankListFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/FragmentEmiBankListBinding;", "mEmiBanksList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "Lkotlin/collections/ArrayList;", "emiBanks", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "onBankSelectedListener", "Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiBankListFragment$OnBankSelectedListener;", "baseViewActions", "Lnet/one97/paytm/nativesdk/common/listeners/BaseViewActions;", "selectedBank", "majorBanksAdapter", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter;", "mBankListCCPriority", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", SFConstants.VIEW, "onActivityCreated", "showMajorBanksList", "setOnBankSelectedListener", "bankSelectedListener", "invalidateSelectedMajorBank", "deselectSelectedBank", "showProceedLoading", "showLoader", "", "Companion", "OnBankSelectedListener", "SearchOption", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiBankListFragment extends Fragment {
    private BaseViewActions baseViewActions;
    private MajorBankListAdapter majorBanksAdapter;
    private OnBankSelectedListener onBankSelectedListener;
    private BankData selectedBank;
    private FragmentEmiBankListBinding viewBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final ArrayList<BankData> mEmiBanksList = new ArrayList<>();
    private final ArrayList<PayChannelOptions> emiBanks = new ArrayList<>();
    private ArrayList<BankData> mBankListCCPriority = new ArrayList<>();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiBankListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiBankListFragment;", "bankList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "Lkotlin/collections/ArrayList;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EmiBankListFragment newInstance(ArrayList<BankData> bankList) {
            Intrinsics.checkNotNullParameter(bankList, "bankList");
            EmiBankListFragment emiBankListFragment = new EmiBankListFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("bankList", bankList);
            emiBankListFragment.setArguments(bundle);
            return emiBankListFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\bj\b\u0012\u0004\u0012\u00020\u0005`\tH&J\b\u0010\n\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiBankListFragment$OnBankSelectedListener;", "", "onEmiBankSelected", "", "bankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "onViewAllBanksClicked", "emiBankList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "onBankPaymodeSelected", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnBankSelectedListener {
        void onBankPaymodeSelected();

        void onEmiBankSelected(BankData bankData);

        void onViewAllBanksClicked(ArrayList<BankData> emiBankList);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiBankListFragment$SearchOption;", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "name", "", "<init>", "(Ljava/lang/String;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SearchOption extends PayChannelOptions {
        public static final int $stable = 0;

        public SearchOption(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            setChannelCode(name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateSelectedMajorBank() {
        ConstraintLayout constraintLayout;
        this.selectedBank = null;
        FragmentEmiBankListBinding fragmentEmiBankListBinding = this.viewBinding;
        if (fragmentEmiBankListBinding != null && (constraintLayout = fragmentEmiBankListBinding.clProceedButtonContainer) != null) {
            ExtensionsKt.gone(constraintLayout);
        }
        OnBankSelectedListener onBankSelectedListener = this.onBankSelectedListener;
        if (onBankSelectedListener != null) {
            onBankSelectedListener.onEmiBankSelected(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$lambda$2(EmiBankListFragment emiBankListFragment, View view) {
        OnBankSelectedListener onBankSelectedListener;
        BankData bankData = emiBankListFragment.selectedBank;
        if (bankData == null || (onBankSelectedListener = emiBankListFragment.onBankSelectedListener) == null) {
            return;
        }
        onBankSelectedListener.onEmiBankSelected(bankData);
    }

    private final void showMajorBanksList() {
        RecyclerView recyclerView;
        this.emiBanks.clear();
        int i10 = 0;
        for (BankData bankData : this.mBankListCCPriority) {
            if (i10 < 3) {
                PayChannelOptions payChannelOptions = new PayChannelOptions();
                payChannelOptions.setChannelName(bankData.getBankName());
                payChannelOptions.setChannelCode(bankData.getBankCode());
                payChannelOptions.setIconUrl(bankData.getBankLogoUrl());
                payChannelOptions.setBankData(bankData);
                payChannelOptions.setEmiType(bankData.getCardType());
                payChannelOptions.setSubvention(Intrinsics.areEqual(SDKConstants.SUBVENTION, bankData.getType()) || Intrinsics.areEqual("ZERO_COST", bankData.getType()) || Intrinsics.areEqual("LOW_COST", bankData.getType()));
                payChannelOptions.setFromEmi(true);
                this.emiBanks.add(payChannelOptions);
                i10++;
            }
        }
        if (this.mBankListCCPriority.size() > 3) {
            this.emiBanks.add(new SearchOption("View All"));
        }
        MajorBankListAdapter majorBankListAdapter = new MajorBankListAdapter(this.emiBanks, null, new MajorBankListAdapter.GridBankOptionClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.banklist.EmiBankListFragment.showMajorBanksList.2
            @Override // net.one97.paytm.nativesdk.instruments.netbanking.adapter.MajorBankListAdapter.GridBankOptionClickListener
            public void onBankItemClick(int position) {
                BankData bankData2;
                ConstraintLayout constraintLayout;
                if (position < EmiBankListFragment.this.emiBanks.size()) {
                    Object obj = EmiBankListFragment.this.emiBanks.get(position);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    PayChannelOptions payChannelOptions2 = (PayChannelOptions) obj;
                    if (payChannelOptions2 instanceof SearchOption) {
                        OnBankSelectedListener onBankSelectedListener = EmiBankListFragment.this.onBankSelectedListener;
                        if (onBankSelectedListener != null) {
                            onBankSelectedListener.onViewAllBanksClicked(EmiBankListFragment.this.mEmiBanksList);
                        }
                        OnBankSelectedListener onBankSelectedListener2 = EmiBankListFragment.this.onBankSelectedListener;
                        if (onBankSelectedListener2 != null) {
                            onBankSelectedListener2.onBankPaymodeSelected();
                            return;
                        }
                        return;
                    }
                    MajorBankListAdapter majorBankListAdapter2 = EmiBankListFragment.this.majorBanksAdapter;
                    if (majorBankListAdapter2 != null && majorBankListAdapter2.getMSelectedPosition() == position) {
                        ((PayChannelOptions) EmiBankListFragment.this.emiBanks.get(position)).setSelected(false);
                        MajorBankListAdapter majorBankListAdapter3 = EmiBankListFragment.this.majorBanksAdapter;
                        if (majorBankListAdapter3 != null) {
                            majorBankListAdapter3.notifyItemChanged(position);
                        }
                        MajorBankListAdapter majorBankListAdapter4 = EmiBankListFragment.this.majorBanksAdapter;
                        if (majorBankListAdapter4 != null) {
                            majorBankListAdapter4.setLastSelectedPosition(-1);
                        }
                        EmiBankListFragment.this.invalidateSelectedMajorBank();
                        return;
                    }
                    if (payChannelOptions2.getBankData() != null) {
                        bankData2 = payChannelOptions2.getBankData();
                    } else {
                        BankData bankData3 = new BankData();
                        bankData3.setBankCode(payChannelOptions2.getChannelCode());
                        bankData3.setBankName(payChannelOptions2.getChannelName());
                        bankData3.setBankNameRegional(payChannelOptions2.getChannelNameRegional());
                        bankData3.setCardType(payChannelOptions2.getEmiType());
                        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null) {
                            bankData3.setBankLogoUrl(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getIconBaseUrl() + payChannelOptions2.getIconUrl());
                        }
                        bankData3.setBankNameToShow(payChannelOptions2.getBankNameToShow());
                        bankData2 = bankData3;
                    }
                    EmiBankListFragment.this.selectedBank = bankData2;
                    OnBankSelectedListener onBankSelectedListener3 = EmiBankListFragment.this.onBankSelectedListener;
                    if (onBankSelectedListener3 != null) {
                        onBankSelectedListener3.onBankPaymodeSelected();
                    }
                    FragmentEmiBankListBinding fragmentEmiBankListBinding = EmiBankListFragment.this.viewBinding;
                    if (fragmentEmiBankListBinding != null && (constraintLayout = fragmentEmiBankListBinding.clProceedButtonContainer) != null) {
                        ExtensionsKt.visible(constraintLayout);
                    }
                    MajorBankListAdapter majorBankListAdapter5 = EmiBankListFragment.this.majorBanksAdapter;
                    if (majorBankListAdapter5 != null) {
                        EmiBankListFragment emiBankListFragment = EmiBankListFragment.this;
                        if (majorBankListAdapter5.getMSelectedPosition() != -1) {
                            ((PayChannelOptions) emiBankListFragment.emiBanks.get(majorBankListAdapter5.getMSelectedPosition())).setSelected(false);
                            majorBankListAdapter5.notifyItemChanged(majorBankListAdapter5.getMSelectedPosition());
                        }
                        ((PayChannelOptions) emiBankListFragment.emiBanks.get(position)).setSelected(true);
                        majorBankListAdapter5.notifyItemChanged(position);
                        majorBankListAdapter5.setLastSelectedPosition(position);
                    }
                }
            }
        }, true);
        this.majorBanksAdapter = majorBankListAdapter;
        FragmentEmiBankListBinding fragmentEmiBankListBinding = this.viewBinding;
        if (fragmentEmiBankListBinding == null || (recyclerView = fragmentEmiBankListBinding.rvEmiMajorBankList) == null) {
            return;
        }
        recyclerView.setAdapter(majorBankListAdapter);
    }

    public final void deselectSelectedBank() {
        MajorBankListAdapter majorBankListAdapter = this.majorBanksAdapter;
        if (majorBankListAdapter != null && majorBankListAdapter.getMSelectedPosition() != -1) {
            this.emiBanks.get(majorBankListAdapter.getMSelectedPosition()).setSelected(false);
            majorBankListAdapter.notifyItemChanged(majorBankListAdapter.getMSelectedPosition());
        }
        invalidateSelectedMajorBank();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        TextView textView;
        TextView textView2;
        super.onActivityCreated(savedInstanceState);
        if (ExtensionsKt.isNotNullNotEmpty(this.mBankListCCPriority)) {
            showMajorBanksList();
            return;
        }
        String string = getString(R.string.pg_no_banks_available);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FragmentEmiBankListBinding fragmentEmiBankListBinding = this.viewBinding;
        if (fragmentEmiBankListBinding != null && (textView2 = fragmentEmiBankListBinding.tvErrorMessage) != null) {
            ExtensionsKt.visible(textView2);
        }
        FragmentEmiBankListBinding fragmentEmiBankListBinding2 = this.viewBinding;
        if (fragmentEmiBankListBinding2 == null || (textView = fragmentEmiBankListBinding2.tvErrorMessage) == null) {
            return;
        }
        textView.setText(string);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("bankList")) {
            return;
        }
        Bundle arguments2 = getArguments();
        ArrayList parcelableArrayList = arguments2 != null ? arguments2.getParcelableArrayList("bankList") : null;
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            return;
        }
        this.mEmiBanksList.clear();
        this.mEmiBanksList.addAll(parcelableArrayList);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (BankData bankData : this.mEmiBanksList) {
            if (Intrinsics.areEqual(bankData.getCardType(), "CREDIT_CARD")) {
                arrayList2.add(bankData);
            } else if (Intrinsics.areEqual(bankData.getCardType(), "DEBIT_CARD")) {
                arrayList.add(bankData);
            } else if (Intrinsics.areEqual(bankData.getCardType(), SDKConstants.NBFC)) {
                arrayList3.add(bankData);
            }
        }
        this.mBankListCCPriority.addAll(arrayList2);
        this.mBankListCCPriority.addAll(arrayList);
        this.mBankListCCPriority.addAll(arrayList3);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentEmiBankListBinding fragmentEmiBankListBindingInflate = FragmentEmiBankListBinding.inflate(inflater, container, false);
        this.viewBinding = fragmentEmiBankListBindingInflate;
        if (fragmentEmiBankListBindingInflate != null) {
            return fragmentEmiBankListBindingInflate.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentEmiBankListBinding fragmentEmiBankListBinding = this.viewBinding;
        if (fragmentEmiBankListBinding != null) {
            Intrinsics.checkNotNull(fragmentEmiBankListBinding);
            fragmentEmiBankListBinding.rvEmiMajorBankList.setHasFixedSize(true);
            FragmentEmiBankListBinding fragmentEmiBankListBinding2 = this.viewBinding;
            Intrinsics.checkNotNull(fragmentEmiBankListBinding2);
            fragmentEmiBankListBinding2.rvEmiMajorBankList.setLayoutManager(new GridLayoutManager(getContext(), 4));
            FragmentEmiBankListBinding fragmentEmiBankListBinding3 = this.viewBinding;
            Intrinsics.checkNotNull(fragmentEmiBankListBinding3);
            ProgressBar emiFetchSubventionBankProgressbar = fragmentEmiBankListBinding3.emiFetchSubventionBankProgressbar;
            Intrinsics.checkNotNullExpressionValue(emiFetchSubventionBankProgressbar, "emiFetchSubventionBankProgressbar");
            ExtensionsKt.gone(emiFetchSubventionBankProgressbar);
            FragmentEmiBankListBinding fragmentEmiBankListBinding4 = this.viewBinding;
            Intrinsics.checkNotNull(fragmentEmiBankListBinding4);
            fragmentEmiBankListBinding4.btnBankSelectProceed.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.banklist.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EmiBankListFragment.onViewCreated$lambda$3$lambda$2(this.njNibPNp, view2);
                }
            });
        }
    }

    public final void setOnBankSelectedListener(OnBankSelectedListener bankSelectedListener, BaseViewActions baseViewActions) {
        Intrinsics.checkNotNullParameter(bankSelectedListener, "bankSelectedListener");
        this.onBankSelectedListener = bankSelectedListener;
        this.baseViewActions = baseViewActions;
    }

    public final void showProceedLoading(boolean showLoader) {
        Button button;
        Button button2;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        Button button3;
        Button button4;
        LottieAnimationView lottieAnimationView3;
        LottieAnimationView lottieAnimationView4;
        if (showLoader) {
            FragmentEmiBankListBinding fragmentEmiBankListBinding = this.viewBinding;
            if (fragmentEmiBankListBinding != null && (lottieAnimationView4 = fragmentEmiBankListBinding.bankFlowDiscoveryLoading) != null) {
                ExtensionsKt.visible(lottieAnimationView4);
            }
            FragmentEmiBankListBinding fragmentEmiBankListBinding2 = this.viewBinding;
            if (fragmentEmiBankListBinding2 != null && (lottieAnimationView3 = fragmentEmiBankListBinding2.bankFlowDiscoveryLoading) != null) {
                ExtensionsKt.startLoaderAnimation(lottieAnimationView3);
            }
            FragmentEmiBankListBinding fragmentEmiBankListBinding3 = this.viewBinding;
            if (fragmentEmiBankListBinding3 != null && (button4 = fragmentEmiBankListBinding3.btnBankSelectProceed) != null) {
                button4.setText("");
            }
            FragmentEmiBankListBinding fragmentEmiBankListBinding4 = this.viewBinding;
            if (fragmentEmiBankListBinding4 == null || (button3 = fragmentEmiBankListBinding4.btnBankSelectProceed) == null) {
                return;
            }
            button3.setEnabled(false);
            return;
        }
        FragmentEmiBankListBinding fragmentEmiBankListBinding5 = this.viewBinding;
        if (fragmentEmiBankListBinding5 != null && (lottieAnimationView2 = fragmentEmiBankListBinding5.bankFlowDiscoveryLoading) != null) {
            ExtensionsKt.gone(lottieAnimationView2);
        }
        FragmentEmiBankListBinding fragmentEmiBankListBinding6 = this.viewBinding;
        if (fragmentEmiBankListBinding6 != null && (lottieAnimationView = fragmentEmiBankListBinding6.bankFlowDiscoveryLoading) != null) {
            ExtensionsKt.stopLoaderAnimation(lottieAnimationView);
        }
        FragmentEmiBankListBinding fragmentEmiBankListBinding7 = this.viewBinding;
        if (fragmentEmiBankListBinding7 != null && (button2 = fragmentEmiBankListBinding7.btnBankSelectProceed) != null) {
            button2.setText(getString(R.string.pg_proceed));
        }
        FragmentEmiBankListBinding fragmentEmiBankListBinding8 = this.viewBinding;
        if (fragmentEmiBankListBinding8 == null || (button = fragmentEmiBankListBinding8.btnBankSelectProceed) == null) {
            return;
        }
        button.setEnabled(true);
    }
}
