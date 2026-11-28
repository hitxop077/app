package net.one97.paytm.nativesdk.orflow.promo.view.nb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.SectionIndexer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.VhPromoNbItemBinding;
import net.one97.paytm.nativesdk.databinding.VhPromoTopbanksBinding;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoEmptyNbListView;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0003234B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010\u001eJ\u0017\u0010%\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010\u001eJ\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b+\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010-R\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010-¨\u00065"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/widget/SectionIndexer;", "Landroid/widget/Filterable;", "Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "filteredSectionWrappers", "Lnet/one97/paytm/nativesdk/instruments/netbanking/listeners/NetBankingProviderListner;", "netBankingProviderListner", "Landroid/view/View$OnClickListener;", "onClickListener", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/instruments/netbanking/listeners/NetBankingProviderListner;Landroid/view/View$OnClickListener;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "", "", "getSections", "()[Ljava/lang/String;", "sectionIndex", "getPositionForSection", "getSectionForPosition", "Landroid/widget/Filter;", "getFilter", "()Landroid/widget/Filter;", "getFilteredList", "()Ljava/util/ArrayList;", "getMasterList", "Landroid/content/Context;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/instruments/netbanking/listeners/NetBankingProviderListner;", "Landroid/view/View$OnClickListener;", "sectionWrappers", "mSectionPositions", "SectionViewHolder", "NetBankingViewHolder", "PromoTopBanksViewHolder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoAllNetBankingAdapter extends RecyclerView.GU39Hcg implements SectionIndexer, Filterable {
    public static final int $stable = 8;
    private ArrayList<PromoPayOptionAdapterParam> filteredSectionWrappers;
    private final Context mContext;
    private ArrayList<Integer> mSectionPositions;
    private final NetBankingProviderListner netBankingProviderListner;
    private final View.OnClickListener onClickListener;
    private final ArrayList<PromoPayOptionAdapterParam> sectionWrappers;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$NetBankingViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/BaseViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "context", "Landroid/content/Context;", "binding", "Lnet/one97/paytm/nativesdk/databinding/VhPromoNbItemBinding;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/databinding/VhPromoNbItemBinding;)V", "bindView", "", "sectionWrapper", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NetBankingViewHolder extends BaseViewHolder<PromoPayOptionAdapterParam> {
        private final VhPromoNbItemBinding binding;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$NetBankingViewHolder$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$NetBankingViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final NetBankingViewHolder create(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                VhPromoNbItemBinding vhPromoNbItemBindingBind = VhPromoNbItemBinding.bind(SdkThemeUtils.inflateSafely(context, R.layout.vh_promo_nb_item, parent, false));
                Intrinsics.checkNotNull(vhPromoNbItemBindingBind);
                return new NetBankingViewHolder(context, vhPromoNbItemBindingBind);
            }

            private Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public NetBankingViewHolder(Context context, VhPromoNbItemBinding binding) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(binding, "binding");
            View root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(context, root);
            this.binding = binding;
        }

        @Override // net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder
        public void bindView(PromoPayOptionAdapterParam sectionWrapper) {
            if (sectionWrapper == null) {
                return;
            }
            BaseDataModel data = sectionWrapper.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PayChannelOptions");
            PayChannelOptions payChannelOptions = (PayChannelOptions) data;
            if (sectionWrapper.isSelected()) {
                this.binding.imgGreenTick.setImageDrawable(SdkThemeUtils.getDrawable(getMContext(), R.drawable.ic_selected_bank));
                this.binding.imgGreenTick.setVisibility(0);
            } else {
                this.binding.imgGreenTick.setVisibility(8);
            }
            this.binding.tvBankName.setText(payChannelOptions.getChannelNameRegional());
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(getMContext()), DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getIconBaseUrl() + payChannelOptions.getIconUrl(), null, 2, null);
            int i10 = R.drawable.ic_paytm_payments_bank;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), this.binding.ivBankIcon, null, 2, null);
            if (TextUtils.isEmpty(sectionWrapper.getPromoErrorMessage())) {
                this.binding.tvErrorMessage.setVisibility(8);
            } else {
                this.binding.tvErrorMessage.setVisibility(0);
                this.binding.tvErrorMessage.setText(sectionWrapper.getPromoErrorMessage());
            }
            this.binding.nbItemParent.setTag(Integer.valueOf(getAdapterPosition()));
            this.binding.nbItemParent.setOnClickListener(getMOnClickListener());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$PromoTopBanksViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/BaseViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "context", "Landroid/content/Context;", "binding", "Lnet/one97/paytm/nativesdk/databinding/VhPromoTopbanksBinding;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/databinding/VhPromoTopbanksBinding;)V", "mTopBanksAdapter", "Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoTopBanksAdapter;", "bindView", "", TooltipItemAddressModel.TYPE_ITEM, "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PromoTopBanksViewHolder extends BaseViewHolder<PromoPayOptionAdapterParam> {
        private final VhPromoTopbanksBinding binding;
        private PromoTopBanksAdapter mTopBanksAdapter;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$PromoTopBanksViewHolder$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$PromoTopBanksViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final PromoTopBanksViewHolder create(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                VhPromoTopbanksBinding vhPromoTopbanksBindingBind = VhPromoTopbanksBinding.bind(SdkThemeUtils.inflateSafely(context, R.layout.vh_promo_topbanks, parent, false));
                Intrinsics.checkNotNull(vhPromoTopbanksBindingBind);
                return new PromoTopBanksViewHolder(context, vhPromoTopbanksBindingBind);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PromoPayOptionAdapterParam.NetworkCallState.values().length];
                try {
                    iArr[PromoPayOptionAdapterParam.NetworkCallState.Default.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public PromoTopBanksViewHolder(Context context, VhPromoTopbanksBinding binding) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(binding, "binding");
            View root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(context, root);
            this.binding = binding;
        }

        @Override // net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder
        public void bindView(PromoPayOptionAdapterParam item) {
            if (item == null || item.getNbTopBankList() == null) {
                return;
            }
            if (!item.isSelected()) {
                Iterator<PromoPayOptionAdapterParam> it2 = item.getNbTopBankList().iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    it2.next().setSelected(false);
                }
            }
            PromoTopBanksAdapter promoTopBanksAdapter = this.mTopBanksAdapter;
            if (promoTopBanksAdapter == null) {
                Context mContext = getMContext();
                ArrayList<PromoPayOptionAdapterParam> nbTopBankList = item.getNbTopBankList();
                Intrinsics.checkNotNullExpressionValue(nbTopBankList, "getNbTopBankList(...)");
                View.OnClickListener mOnClickListener = getMOnClickListener();
                Intrinsics.checkNotNull(mOnClickListener);
                this.mTopBanksAdapter = new PromoTopBanksAdapter(mContext, nbTopBankList, mOnClickListener);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getMContext());
                linearLayoutManager.setOrientation(0);
                RecyclerView recyclerView = this.binding.topBankLayout;
                if (recyclerView != null) {
                    recyclerView.setLayoutManager(linearLayoutManager);
                }
                RecyclerView recyclerView2 = this.binding.topBankLayout;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(this.mTopBanksAdapter);
                }
            } else if (promoTopBanksAdapter != null) {
                promoTopBanksAdapter.notifyDataSetChanged();
            }
            PromoPayOptionAdapterParam.NetworkCallState networkCallState = item.getNetworkCallState();
            if ((networkCallState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[networkCallState.ordinal()]) == 1) {
                this.binding.tvSelectOtherBank.setVisibility(0);
            } else {
                this.binding.tvSelectOtherBank.setVisibility(8);
            }
            if (TextUtils.isEmpty(item.getPromoErrorMessage())) {
                this.binding.tvPromoError.setVisibility(8);
            } else {
                this.binding.tvPromoError.setVisibility(0);
                this.binding.tvPromoError.setText(item.getPromoErrorMessage());
            }
            this.binding.tvSelectOtherBank.setOnClickListener(getMOnClickListener());
        }
    }

    public PromoAllNetBankingAdapter(Context mContext, ArrayList<PromoPayOptionAdapterParam> filteredSectionWrappers, NetBankingProviderListner netBankingProviderListner, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(filteredSectionWrappers, "filteredSectionWrappers");
        Intrinsics.checkNotNullParameter(netBankingProviderListner, "netBankingProviderListner");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.mContext = mContext;
        this.filteredSectionWrappers = filteredSectionWrappers;
        this.netBankingProviderListner = netBankingProviderListner;
        this.onClickListener = onClickListener;
        ArrayList<PromoPayOptionAdapterParam> arrayList = new ArrayList<>();
        this.sectionWrappers = arrayList;
        this.mSectionPositions = new ArrayList<>();
        arrayList.addAll(this.filteredSectionWrappers);
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return new Filter() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.nb.PromoAllNetBankingAdapter.getFilter.1
            @Override // android.widget.Filter
            public Filter.FilterResults performFiltering(CharSequence charSequence) {
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                String lowerCase = charSequence.toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() == 0) {
                    PromoAllNetBankingAdapter promoAllNetBankingAdapter = PromoAllNetBankingAdapter.this;
                    promoAllNetBankingAdapter.filteredSectionWrappers = promoAllNetBankingAdapter.sectionWrappers;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = PromoAllNetBankingAdapter.this.sectionWrappers.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam = (PromoPayOptionAdapterParam) next;
                        if (promoPayOptionAdapterParam.getVIEWTYPE() != 7 && promoPayOptionAdapterParam.getVIEWTYPE() != 9 && promoPayOptionAdapterParam.getVIEWTYPE() != 10) {
                            BaseDataModel data = promoPayOptionAdapterParam.getData();
                            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PayChannelOptions");
                            String channelNameRegional = ((PayChannelOptions) data).getChannelNameRegional();
                            Intrinsics.checkNotNullExpressionValue(channelNameRegional, "getChannelNameRegional(...)");
                            String lowerCase2 = channelNameRegional.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) lowerCase, false, 2, (Object) null)) {
                                arrayList.add(promoPayOptionAdapterParam);
                            }
                        }
                    }
                    PromoAllNetBankingAdapter.this.filteredSectionWrappers = arrayList;
                }
                Filter.FilterResults filterResults = new Filter.FilterResults();
                filterResults.values = PromoAllNetBankingAdapter.this.filteredSectionWrappers;
                return filterResults;
            }

            @Override // android.widget.Filter
            public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                Intrinsics.checkNotNullParameter(filterResults, "filterResults");
                PromoAllNetBankingAdapter promoAllNetBankingAdapter = PromoAllNetBankingAdapter.this;
                Object obj = filterResults.values;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam>");
                promoAllNetBankingAdapter.filteredSectionWrappers = (ArrayList) obj;
                if (PromoAllNetBankingAdapter.this.filteredSectionWrappers.size() <= 0) {
                    PromoAllNetBankingAdapter.this.netBankingProviderListner.onEmptyList(true);
                } else {
                    PromoAllNetBankingAdapter.this.netBankingProviderListner.onNonEmptyList();
                }
                PromoAllNetBankingAdapter.this.notifyDataSetChanged();
            }
        };
    }

    public final ArrayList<PromoPayOptionAdapterParam> getFilteredList() {
        return this.filteredSectionWrappers;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.filteredSectionWrappers.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        return this.filteredSectionWrappers.get(position).getVIEWTYPE();
    }

    public final ArrayList<PromoPayOptionAdapterParam> getMasterList() {
        return this.sectionWrappers;
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int sectionIndex) {
        Integer num = this.mSectionPositions.get(sectionIndex);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        return num.intValue();
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int position) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((BaseViewHolder) holder).bindView(this.filteredSectionWrappers.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        BaseViewHolder baseViewHolderCreate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 7) {
            baseViewHolderCreate = PromoTopBanksViewHolder.INSTANCE.create(this.mContext, parent);
        } else if (viewType != 9) {
            baseViewHolderCreate = viewType != 10 ? NetBankingViewHolder.INSTANCE.create(this.mContext, parent) : PromoEmptyNbListView.INSTANCE.create(this.mContext, parent);
        } else {
            baseViewHolderCreate = SectionViewHolder.INSTANCE.create(this.mContext, parent);
        }
        if (baseViewHolderCreate != null) {
            baseViewHolderCreate.setOnClickListener(this.onClickListener);
        }
        return baseViewHolderCreate;
    }

    @Override // android.widget.SectionIndexer
    public String[] getSections() {
        ArrayList arrayList = new ArrayList(26);
        this.mSectionPositions = new ArrayList<>(26);
        int size = this.filteredSectionWrappers.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.filteredSectionWrappers.get(i10).getVIEWTYPE() == 1) {
                BaseDataModel data = this.filteredSectionWrappers.get(i10).getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PayChannelOptions");
                String upperCase = String.valueOf(((PayChannelOptions) data).getChannelNameRegional().charAt(0)).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (!arrayList.contains(upperCase)) {
                    arrayList.add(upperCase);
                    this.mSectionPositions.add(Integer.valueOf(i10));
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$SectionViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/BaseViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "context", "Landroid/content/Context;", SFConstants.VIEW, "Landroid/view/View;", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "bindView", "", TooltipItemAddressModel.TYPE_ITEM, "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SectionViewHolder extends BaseViewHolder<PromoPayOptionAdapterParam> {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$SectionViewHolder$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter$SectionViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final SectionViewHolder create(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new SectionViewHolder(context, BaseViewHolder.INSTANCE.getView(parent, R.layout.vh_promo_nb_title));
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionViewHolder(Context context, View view) {
            super(context, view);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder
        public void bindView(PromoPayOptionAdapterParam item) {
        }
    }
}
