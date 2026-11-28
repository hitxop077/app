package net.one97.paytm.nativesdk.instruments.emi.banklist;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.common.listeners.EmiBottomSheetToEmiViewCommunicator;
import net.one97.paytm.nativesdk.common.listeners.OnPlanSelectionListener;
import net.one97.paytm.nativesdk.databinding.FragmentEmiTenureListAsSelectionBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiCardListData;
import net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.BottomSheetTitleChangeListener;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.OpenItemBreakupBottomSheetListener;
import net.one97.storefront.utils.SFConstants;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010!j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiTenureListAsBankSelectionFragment;", "Lsd/W7Cnq5;", "Lnet/one97/paytm/nativesdk/common/listeners/EmiBottomSheetToEmiViewCommunicator;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiDetailsModel", "onItemBreakupInfoClicked", "(Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;)V", "Lnet/one97/paytm/nativesdk/databinding/FragmentEmiTenureListAsSelectionBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/FragmentEmiTenureListAsSelectionBinding;", "", "cardName", "Ljava/lang/String;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "bankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "planList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/listeners/OnPlanSelectionListener;", "planSelectionListener", "Lnet/one97/paytm/nativesdk/common/listeners/OnPlanSelectionListener;", "selectedPlan", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "", "selectedPosition", "I", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/OpenItemBreakupBottomSheetListener;", "mItemBreakupBottomSheetListener", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/OpenItemBreakupBottomSheetListener;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/BottomSheetTitleChangeListener;", "mTitleChangeListener", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/BottomSheetTitleChangeListener;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiTenureListAsBankSelectionFragment extends W7Cnq5 implements EmiBottomSheetToEmiViewCommunicator {
    private BankData bankData;
    private FragmentEmiTenureListAsSelectionBinding binding;
    private String cardName;
    private OpenItemBreakupBottomSheetListener mItemBreakupBottomSheetListener;
    private BottomSheetTitleChangeListener mTitleChangeListener;
    private ArrayList<EmiDetailsModel> planList;
    private OnPlanSelectionListener planSelectionListener;
    private EmiDetailsModel selectedPlan;
    private int selectedPosition = -1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiTenureListAsBankSelectionFragment$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/paytm/nativesdk/instruments/emi/banklist/EmiTenureListAsBankSelectionFragment;", "cardName", "", "bankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "planList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "Lkotlin/collections/ArrayList;", "planSelectionListener", "Lnet/one97/paytm/nativesdk/common/listeners/OnPlanSelectionListener;", "itemBreakupBottomSheetListener", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/OpenItemBreakupBottomSheetListener;", "titleChangeListener", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/BottomSheetTitleChangeListener;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EmiTenureListAsBankSelectionFragment newInstance(String cardName, BankData bankData, ArrayList<EmiDetailsModel> planList, OnPlanSelectionListener planSelectionListener, OpenItemBreakupBottomSheetListener itemBreakupBottomSheetListener, BottomSheetTitleChangeListener titleChangeListener) {
            Intrinsics.checkNotNullParameter(cardName, "cardName");
            Intrinsics.checkNotNullParameter(bankData, "bankData");
            Intrinsics.checkNotNullParameter(planList, "planList");
            Bundle bundle = new Bundle();
            bundle.putString("cardName", cardName);
            bundle.putParcelable("bankData", bankData);
            bundle.putParcelableArrayList("planList", planList);
            EmiTenureListAsBankSelectionFragment emiTenureListAsBankSelectionFragment = new EmiTenureListAsBankSelectionFragment();
            emiTenureListAsBankSelectionFragment.planSelectionListener = planSelectionListener;
            emiTenureListAsBankSelectionFragment.mItemBreakupBottomSheetListener = itemBreakupBottomSheetListener;
            emiTenureListAsBankSelectionFragment.mTitleChangeListener = titleChangeListener;
            emiTenureListAsBankSelectionFragment.setArguments(bundle);
            return emiTenureListAsBankSelectionFragment;
        }

        private Companion() {
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("cardName")) == null) {
            string = "";
        }
        this.cardName = string;
        Bundle arguments2 = getArguments();
        this.planList = arguments2 != null ? arguments2.getParcelableArrayList("planList") : null;
        Bundle arguments3 = getArguments();
        this.bankData = arguments3 != null ? (BankData) arguments3.getParcelable("bankData") : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        FragmentEmiTenureListAsSelectionBinding fragmentEmiTenureListAsSelectionBinding = (FragmentEmiTenureListAsSelectionBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_emi_tenure_list_as_selection, container, false);
        this.binding = fragmentEmiTenureListAsSelectionBinding;
        if (fragmentEmiTenureListAsSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEmiTenureListAsSelectionBinding = null;
        }
        return fragmentEmiTenureListAsSelectionBinding.getRoot();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.EmiBottomSheetToEmiViewCommunicator
    public void onItemBreakupInfoClicked(EmiDetailsModel emiDetailsModel) {
        OpenItemBreakupBottomSheetListener openItemBreakupBottomSheetListener = this.mItemBreakupBottomSheetListener;
        if (openItemBreakupBottomSheetListener != null) {
            OpenItemBreakupBottomSheetListener.openItemInfoBottomSheet$default(openItemBreakupBottomSheetListener, emiDetailsModel, false, false, 6, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        BottomSheetTitleChangeListener bottomSheetTitleChangeListener = this.mTitleChangeListener;
        if (bottomSheetTitleChangeListener != null) {
            String string2 = requireContext().getString(R.string.pg_select_an_emi_plan_bank_selection, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getAmount()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            bottomSheetTitleChangeListener.setBottomSheetTitleFromFragments(string2);
        }
        FragmentEmiTenureListAsSelectionBinding fragmentEmiTenureListAsSelectionBinding = this.binding;
        FragmentEmiTenureListAsSelectionBinding fragmentEmiTenureListAsSelectionBinding2 = null;
        if (fragmentEmiTenureListAsSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEmiTenureListAsSelectionBinding = null;
        }
        EmiDetailsBottomSheet emiDetailsBottomSheet = fragmentEmiTenureListAsSelectionBinding.emiTenureDetailsBankSelection;
        Context context = getContext();
        if (context != null) {
            int i10 = R.string.pg_plan_screen_bank_name;
            String str = this.cardName;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardName");
                str = null;
            }
            string = context.getString(i10, str);
            if (string == null) {
                string = "";
            }
        } else {
            string = "";
        }
        emiDetailsBottomSheet.setHeaderText(string);
        FragmentEmiTenureListAsSelectionBinding fragmentEmiTenureListAsSelectionBinding3 = this.binding;
        if (fragmentEmiTenureListAsSelectionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEmiTenureListAsSelectionBinding3 = null;
        }
        EmiDetailsBottomSheet emiDetailsBottomSheet2 = fragmentEmiTenureListAsSelectionBinding3.emiTenureDetailsBankSelection;
        Context context2 = getContext();
        emiDetailsBottomSheet2.setButtonText(context2 != null ? context2.getString(R.string.pg_proceed_to_select_card) : null);
        BankData bankData = this.bankData;
        if (bankData == null) {
            return;
        }
        if (bankData != null) {
            FragmentEmiTenureListAsSelectionBinding fragmentEmiTenureListAsSelectionBinding4 = this.binding;
            if (fragmentEmiTenureListAsSelectionBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentEmiTenureListAsSelectionBinding4 = null;
            }
            fragmentEmiTenureListAsSelectionBinding4.emiTenureDetailsBankSelection.setBankLogo(bankData.getBankLogoUrl(), bankData.getBankCode());
        }
        ArrayList<EmiDetailsModel> arrayList = this.planList;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() > 0) {
                BankData bankData2 = this.bankData;
                Intrinsics.checkNotNull(bankData2);
                EmiCardListData emiCardListData = new EmiCardListData(bankData2, this.planList, false, false, null, false, false, 0, null, null, false, false, 4092, null);
                emiCardListData.setSelectedPlanPosition(this.selectedPosition);
                FragmentEmiTenureListAsSelectionBinding fragmentEmiTenureListAsSelectionBinding5 = this.binding;
                if (fragmentEmiTenureListAsSelectionBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentEmiTenureListAsSelectionBinding5 = null;
                }
                fragmentEmiTenureListAsSelectionBinding5.emiTenureDetailsBankSelection.setShowOfferDisclaimer();
                FragmentEmiTenureListAsSelectionBinding fragmentEmiTenureListAsSelectionBinding6 = this.binding;
                if (fragmentEmiTenureListAsSelectionBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentEmiTenureListAsSelectionBinding6 = null;
                }
                fragmentEmiTenureListAsSelectionBinding6.emiTenureDetailsBankSelection.setEmiPlansList(emiCardListData, emiCardListData.getSelectedPlanPosition() != -1, null, new OnPlanSelectionListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.banklist.EmiTenureListAsBankSelectionFragment.onViewCreated.2
                    @Override // net.one97.paytm.nativesdk.common.listeners.OnPlanSelectionListener
                    public void onPlanSelected(EmiDetailsModel emiDetailsModel, int position) {
                        Intrinsics.checkNotNullParameter(emiDetailsModel, "emiDetailsModel");
                        EmiTenureListAsBankSelectionFragment.this.selectedPosition = position;
                    }
                }, this);
                FragmentEmiTenureListAsSelectionBinding fragmentEmiTenureListAsSelectionBinding7 = this.binding;
                if (fragmentEmiTenureListAsSelectionBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentEmiTenureListAsSelectionBinding2 = fragmentEmiTenureListAsSelectionBinding7;
                }
                fragmentEmiTenureListAsSelectionBinding2.emiTenureDetailsBankSelection.setSavedCardPlanSelectionListener(new SavedCardPlanSelectionLister() { // from class: net.one97.paytm.nativesdk.instruments.emi.banklist.EmiTenureListAsBankSelectionFragment.onViewCreated.3
                    @Override // net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister
                    public void onPlanSelected(Object card, EmiDetailsModel emiPlanDetails) {
                        Intrinsics.checkNotNullParameter(card, "card");
                        Intrinsics.checkNotNullParameter(emiPlanDetails, "emiPlanDetails");
                        OnPlanSelectionListener onPlanSelectionListener = EmiTenureListAsBankSelectionFragment.this.planSelectionListener;
                        if (onPlanSelectionListener != null) {
                            onPlanSelectionListener.onPlanSelected(emiPlanDetails, -1);
                        }
                    }
                });
            }
        }
    }
}
