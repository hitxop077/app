package net.one97.paytm.nativesdk.instruments.wallet_tp.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PayOptionRemainingLimit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002%&BA\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\u001b2\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u0018J\u0015\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 R&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010!R&\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010!R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0016\u0010#\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter$TPWalletItemHolder;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "Lkotlin/collections/ArrayList;", "tpWalletList", "Lnet/one97/paytm/nativesdk/common/model/PayOptionRemainingLimit;", "walletLimitList", "Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter$GridWalletOptionClickListener;", "listener", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter$GridWalletOptionClickListener;)V", "tpWalletPayOption", "", "isLimitExhausted", "(Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;)Z", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter$TPWalletItemHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter$TPWalletItemHolder;I)V", "getLastSelectedPosition", "setLastSelectedPosition", "(I)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter$GridWalletOptionClickListener;", "mSelectedPosition", "I", "TPWalletItemHolder", "GridWalletOptionClickListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TPWalletListAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private GridWalletOptionClickListener listener;
    private int mSelectedPosition;
    private ArrayList<PayChannelOptions> tpWalletList;
    private ArrayList<PayOptionRemainingLimit> walletLimitList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter$GridWalletOptionClickListener;", "", "onWalletItemClick", "", "position", "", "oldPosition", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface GridWalletOptionClickListener {
        void onWalletItemClick(int position, int oldPosition);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter$TPWalletItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/view/View;", "mView", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/wallet_tp/adapter/TPWalletListAdapter;Landroid/view/View;)V", "", "position", "", "updateBankSelection", "(I)V", "bindView", "Landroid/view/View;", "Landroid/widget/TextView;", "mTvWalletName", "Landroid/widget/TextView;", "mTvWalletLimitExhaust", "Landroid/widget/ImageView;", "mIvWalletIcon", "Landroid/widget/ImageView;", "Landroid/widget/RadioButton;", "mRbWallet", "Landroid/widget/RadioButton;", "divider", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TPWalletItemHolder extends RecyclerView.GMtmhHQ {
        private final View divider;
        private final ImageView mIvWalletIcon;
        private final RadioButton mRbWallet;
        private final TextView mTvWalletLimitExhaust;
        private final TextView mTvWalletName;
        private final View mView;
        final /* synthetic */ TPWalletListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TPWalletItemHolder(TPWalletListAdapter tPWalletListAdapter, View mView) {
            super(mView);
            Intrinsics.checkNotNullParameter(mView, "mView");
            this.this$0 = tPWalletListAdapter;
            this.mView = mView;
            View viewFindViewById = mView.findViewById(R.id.tv_wallet_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mTvWalletName = (TextView) viewFindViewById;
            View viewFindViewById2 = mView.findViewById(R.id.tv_wallet_limit_exhaust);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mTvWalletLimitExhaust = (TextView) viewFindViewById2;
            View viewFindViewById3 = mView.findViewById(R.id.iv_wallet_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.mIvWalletIcon = (ImageView) viewFindViewById3;
            View viewFindViewById4 = mView.findViewById(R.id.rb_wallet);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.mRbWallet = (RadioButton) viewFindViewById4;
            View viewFindViewById5 = mView.findViewById(R.id.wallet_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.divider = viewFindViewById5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void updateBankSelection(int position) {
            GridWalletOptionClickListener gridWalletOptionClickListener = this.this$0.listener;
            if (gridWalletOptionClickListener != null) {
                gridWalletOptionClickListener.onWalletItemClick(position, this.this$0.mSelectedPosition);
            }
        }

        public final void bindView(final int position) {
            PayChannelOptions payChannelOptions = (PayChannelOptions) this.this$0.tpWalletList.get(position);
            if (payChannelOptions != null) {
                TPWalletListAdapter tPWalletListAdapter = this.this$0;
                this.mTvWalletName.setText(payChannelOptions.getChannelDisplayName());
                if (tPWalletListAdapter.isLimitExhausted(payChannelOptions)) {
                    this.mView.setClickable(false);
                    this.mView.setActivated(false);
                    this.mView.setAlpha(0.4f);
                    this.mTvWalletLimitExhaust.setVisibility(0);
                } else {
                    this.mView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.wallet_tp.adapter.MY3jR
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.njNibPNp.updateBankSelection(position);
                        }
                    });
                }
                if (TextUtils.isEmpty(payChannelOptions.getBankLogoUrl())) {
                    VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                    Context context = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), Integer.valueOf(R.drawable.ic_paytm_payments_bank), null, 2, null), this.mIvWalletIcon, null, 2, null);
                } else {
                    VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
                    Context context2 = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), payChannelOptions.getBankLogoUrl(), null, 2, null).aB0u11(Integer.valueOf(R.drawable.ic_paytm_payments_bank)), this.mIvWalletIcon, null, 2, null);
                }
                if (payChannelOptions.isSelected()) {
                    this.mRbWallet.setChecked(true);
                    tPWalletListAdapter.mSelectedPosition = position;
                } else {
                    this.mRbWallet.setChecked(false);
                }
            }
            if (position == this.this$0.tpWalletList.size() - 1) {
                this.divider.setVisibility(8);
            } else {
                this.divider.setVisibility(0);
            }
        }
    }

    public TPWalletListAdapter(ArrayList<PayChannelOptions> tpWalletList, ArrayList<PayOptionRemainingLimit> walletLimitList, GridWalletOptionClickListener gridWalletOptionClickListener) {
        Intrinsics.checkNotNullParameter(tpWalletList, "tpWalletList");
        Intrinsics.checkNotNullParameter(walletLimitList, "walletLimitList");
        this.tpWalletList = tpWalletList;
        this.walletLimitList = walletLimitList;
        this.listener = gridWalletOptionClickListener;
        this.mSelectedPosition = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLimitExhausted(PayChannelOptions tpWalletPayOption) {
        String remainingLimit;
        if (this.walletLimitList.isEmpty()) {
            return false;
        }
        for (PayOptionRemainingLimit payOptionRemainingLimit : this.walletLimitList) {
            String channelCode = payOptionRemainingLimit.getChannelCode();
            if (channelCode != null && channelCode.length() != 0 && StringsKt.equals(payOptionRemainingLimit.getChannelCode(), tpWalletPayOption.getChannelCode(), false) && (remainingLimit = payOptionRemainingLimit.getRemainingLimit()) != null && remainingLimit.length() != 0 && PaymentCalcUtils.isLimitExhaust(payOptionRemainingLimit.getRemainingLimit())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.tpWalletList.size();
    }

    /* JADX INFO: renamed from: getLastSelectedPosition, reason: from getter */
    public final int getMSelectedPosition() {
        return this.mSelectedPosition;
    }

    public final void setLastSelectedPosition(int position) {
        this.mSelectedPosition = position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(TPWalletItemHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindView(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public TPWalletItemHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.tp_wallet_layout_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new TPWalletItemHolder(this, viewInflate);
    }
}
