package net.one97.paytm.nativesdk.instruments.wallet_tp.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PayOptionRemainingLimit;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.databinding.NativeThirdPartyWalletLayoutBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.wallet_tp.adapter.TPWalletListAdapter;
import net.one97.paytm.nativesdk.instruments.wallet_tp.viewmodel.ThirdPartyWalletViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ThirdPartyWalletView extends PGBaseView implements TPWalletListAdapter.GridWalletOptionClickListener {
    private NativeThirdPartyWalletLayoutBinding binding;
    private FragmentManager fragmentManager;
    private ArrayList<PayChannelOptions> remainingWallet;
    private int remainingWalletCount;
    private ThirdPartyWalletViewModel thirdPartyWalletViewModel;
    private int totalWalletCount;
    private ArrayList<PayChannelOptions> tpWalletList;
    private TPWalletListAdapter tpWalletListAdapter;
    private PaymentModes tpWalletPaymentMode;
    private ArrayList<PayOptionRemainingLimit> tpWalletsRemainingLimit;

    public ThirdPartyWalletView(Context context, Instruments instruments, FragmentManager fragmentManager) {
        super(instruments, context);
        this.tpWalletList = new ArrayList<>();
        this.remainingWallet = new ArrayList<>();
        this.tpWalletsRemainingLimit = new ArrayList<>();
        this.remainingWalletCount = 0;
        this.totalWalletCount = 0;
        this.context = context;
        this.fragmentManager = fragmentManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getThirdPartyWalletView$0(View view) {
        if (this.thirdPartyWalletViewModel.isSelected) {
            return;
        }
        onThirdPartyWalletViewSelected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeOrAddWallet$1(PayChannelOptions payChannelOptions) {
        if (payChannelOptions.isSelected()) {
            payChannelOptions.setSelected(false);
            this.thirdPartyWalletViewModel.setLastChannelSelected(null);
            this.tpWalletListAdapter.setLastSelectedPosition(-1);
            clearChargesAndOffer();
        }
        this.tpWalletList.remove(payChannelOptions);
    }

    private void onThirdPartyWalletViewSelected() {
        DirectPaymentBL.getInstance().closeOpnedView();
        setSelected(true);
        removeOrAddWallet(false);
        PaytmBaseView.isOnceClicked = true;
        this.thirdPartyWalletViewModel.isSelected = true;
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        checkForScrollTo(this.binding.getRoot());
        this.binding.viewInnerLayout.setVisibility(0);
        changeArrowIcon(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOrAddWallet(boolean z10) {
        if (this.remainingWalletCount > 0) {
            if (z10) {
                this.tpWalletList.addAll(this.remainingWallet);
            } else {
                this.remainingWallet.forEach(new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.wallet_tp.view.AAnYcst
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.eszJ2B0a.lambda$removeOrAddWallet$1((PayChannelOptions) obj);
                    }
                });
            }
            this.tpWalletListAdapter.notifyDataSetChanged();
        }
    }

    public void changeArrowIcon(boolean z10) {
        if (z10) {
            this.binding.ivRightArrow.animate().rotation(180.0f).setDuration(300L).start();
        } else {
            this.binding.ivRightArrow.animate().rotation(0.0f).setDuration(300L).start();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        ThirdPartyWalletViewModel thirdPartyWalletViewModel = this.thirdPartyWalletViewModel;
        thirdPartyWalletViewModel.isSelected = false;
        thirdPartyWalletViewModel.setLastChannelSelected(null);
        this.binding.viewInnerLayout.setVisibility(8);
        Iterator<PayChannelOptions> it2 = this.tpWalletList.iterator();
        while (it2.hasNext()) {
            it2.next().setSelected(false);
        }
        TPWalletListAdapter tPWalletListAdapter = this.tpWalletListAdapter;
        if (tPWalletListAdapter != null) {
            tPWalletListAdapter.setLastSelectedPosition(-1);
        }
        this.tpWalletListAdapter.notifyDataSetChanged();
        this.thirdPartyWalletViewModel.deselectView();
        setSelected(false);
        changeArrowIcon(false);
        this.thirdPartyWalletViewModel.clearChargesAndOffer();
        DirectPaymentBL.getInstance().setPaytmBaseView(null);
    }

    public PaytmBaseView getThirdPartyWalletView() {
        this.binding = (NativeThirdPartyWalletLayoutBinding) W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.native_third_party_wallet_layout, null, true);
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.WALLETTP);
        this.tpWalletPaymentMode = instrument;
        this.thirdPartyWalletViewModel = new ThirdPartyWalletViewModel(this.context, this, instrument);
        setGetFocus(false);
        setMorePaymentOption(true);
        initializeChargesAndOfferDetailView(this.binding.inlineChargesAndOfferView, this.thirdPartyWalletViewModel.getChangesAndOfferDataListener(), ViewKeyboardUtils.getChargesAndOfferBottomView(), true);
        PaymentModes paymentModes = this.tpWalletPaymentMode;
        if (paymentModes != null && paymentModes.getPayChannelOptions() != null && !this.tpWalletPaymentMode.getPayChannelOptions().isEmpty()) {
            this.tpWalletList.addAll(this.tpWalletPaymentMode.getPayChannelOptions());
        }
        PaymentModes paymentModes2 = this.tpWalletPaymentMode;
        if (paymentModes2 != null && paymentModes2.getPayOptionRemainingLimits() != null && !this.tpWalletPaymentMode.getPayOptionRemainingLimits().isEmpty()) {
            this.tpWalletsRemainingLimit.addAll(this.tpWalletPaymentMode.getPayOptionRemainingLimits());
        }
        if (this.tpWalletList.size() - 3 > 0) {
            this.totalWalletCount = this.tpWalletList.size();
            this.remainingWalletCount = this.tpWalletList.size() - 3;
            ArrayList<PayChannelOptions> arrayList = this.remainingWallet;
            ArrayList<PayChannelOptions> arrayList2 = this.tpWalletList;
            arrayList.addAll(arrayList2.subList(3, arrayList2.size()));
        }
        String string = GTMLoader.getString(SDKConstants.PG_KEY_THIRD_PARTY_WALLET_BANNER_URL, "");
        if (string.isEmpty()) {
            if (this.tpWalletList.size() > 1) {
                this.binding.tvMore.setVisibility(0);
            }
            VVpVRy.zPJpxWz(this.context).pIeOLUO0(Integer.valueOf(R.drawable.mobikwik_wallet)).oFBLnx7(this.binding.ivTpBannerLogo);
        } else {
            if (this.tpWalletList.size() > 3) {
                this.binding.tvMore.setVisibility(0);
            }
            VVpVRy.zPJpxWz(this.context).pIeOLUO0(string).oFBLnx7(this.binding.ivTpBannerLogo);
        }
        TPWalletListAdapter tPWalletListAdapter = new TPWalletListAdapter(this.tpWalletList, this.tpWalletsRemainingLimit, this);
        this.tpWalletListAdapter = tPWalletListAdapter;
        this.binding.rvWalletsList.setAdapter(tPWalletListAdapter);
        this.binding.rvWalletsList.setLayoutManager(new LinearLayoutManager(this.context));
        this.binding.viewOuterLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.wallet_tp.view.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$getThirdPartyWalletView$0(view);
            }
        });
        if (!this.remainingWallet.isEmpty()) {
            this.binding.viewMoreOptionText.setVisibility(0);
            this.binding.viewMoreOptionText.setText(String.format(this.context.getString(R.string.pg_tp_add_more_option_text), this.remainingWalletCount + ""));
            this.binding.viewMoreOptionText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.chevron_down, 0);
        }
        this.binding.viewMoreOptionText.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.wallet_tp.view.ThirdPartyWalletView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ThirdPartyWalletView.this.remainingWalletCount > 0) {
                    if (ThirdPartyWalletView.this.tpWalletList.size() < ThirdPartyWalletView.this.totalWalletCount) {
                        ThirdPartyWalletView.this.removeOrAddWallet(true);
                        ThirdPartyWalletView.this.binding.viewMoreOptionText.setText(((PaytmBaseView) ThirdPartyWalletView.this).context.getString(R.string.pg_tp_add_less_option_text));
                        ThirdPartyWalletView.this.binding.viewMoreOptionText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.chevron_up, 0);
                        return;
                    }
                    ThirdPartyWalletView.this.removeOrAddWallet(false);
                    ThirdPartyWalletView.this.binding.viewMoreOptionText.setText(String.format(((PaytmBaseView) ThirdPartyWalletView.this).context.getString(R.string.pg_tp_add_more_option_text), ThirdPartyWalletView.this.remainingWalletCount + ""));
                    ThirdPartyWalletView.this.binding.viewMoreOptionText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.chevron_down, 0);
                }
            }
        });
        this.view = this.binding.getRoot();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return this.thirdPartyWalletViewModel.getVerifyResponseModel();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        if (this.thirdPartyWalletViewModel.getLastChannelSelected() != null) {
            this.thirdPartyWalletViewModel.goForTransaction(proceedButtonInfo.getTransactionProcessor());
        } else {
            Context context = this.context;
            ViewKeyboardUtils.showErrorInSnackBar(context, context.getString(R.string.pg_please_select_an_option_to_pay), this.context.getString(R.string.pg_no_option_selected), false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet_tp.adapter.TPWalletListAdapter.GridWalletOptionClickListener
    public void onWalletItemClick(int i10, int i11) {
        this.thirdPartyWalletViewModel.clearChargesAndOffer();
        this.thirdPartyWalletViewModel.setLastChannelSelected(this.tpWalletList.get(i10));
        if (i11 >= 0) {
            this.tpWalletList.get(i11).setSelected(false);
            this.tpWalletListAdapter.notifyItemChanged(i11);
        }
        this.tpWalletList.get(i10).setSelected(true);
        this.tpWalletListAdapter.notifyItemChanged(i10);
        fetchChargesAndOffer();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        onThirdPartyWalletViewSelected();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        TPWalletListAdapter tPWalletListAdapter = this.tpWalletListAdapter;
        if (tPWalletListAdapter != null) {
            tPWalletListAdapter.notifyDataSetChanged();
        }
    }
}
