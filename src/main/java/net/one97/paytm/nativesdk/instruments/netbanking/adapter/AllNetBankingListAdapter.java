package net.one97.paytm.nativesdk.instruments.netbanking.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.IsDisabled;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.SectionWrapper;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003MNOBG\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020#H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020#2\u0006\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u001e2\b\u00101\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u001e2\b\u00101\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b4\u00103J\u0017\u00105\u001a\u00020\u001e2\b\u00101\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\u0016¢\u0006\u0004\b9\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010;R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010<R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010=R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010>R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R$\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\n0@j\b\u0012\u0004\u0012\u00020\n`A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER*\u0010H\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160G\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006P"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$NetBankingViewHolder;", "Landroid/widget/Filterable;", "Landroid/content/Context;", "mContext", "", "isFromEmiView", "isFromMandate", "", "Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/SectionWrapper;", "filteredSectionWrappers", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$CardTypeForFiltration;", "cardTypeFiltration", "Lnet/one97/paytm/nativesdk/instruments/netbanking/listeners/NetBankingProviderListner;", "netBankingProviderListener", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$ItemSelectionListener;", "listener", "<init>", "(Landroid/content/Context;ZZLjava/util/List;Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$CardTypeForFiltration;Lnet/one97/paytm/nativesdk/instruments/netbanking/listeners/NetBankingProviderListner;Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$ItemSelectionListener;)V", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "channelOptions", "", "type", "getBankNameText", "(Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;Ljava/lang/String;)Ljava/lang/String;", "holder", "payChannelOptions", "isOfferAvailable", "offerText", "", "setUpiEncouragementStripText", "(Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$NetBankingViewHolder;Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;ZLjava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$NetBankingViewHolder;", "position", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$NetBankingViewHolder;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroid/widget/Filter;", "getFilter", "()Landroid/widget/Filter;", "textFilter", "showCreditCardsOnly", "(Ljava/lang/String;)V", "showDebitCardsOnly", "showNBFCOnly", "getLastSelectedChannel", "()Ljava/lang/String;", "channel", "setLastSelectedChannel", "Landroid/content/Context;", "Z", "Ljava/util/List;", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$CardTypeForFiltration;", "Lnet/one97/paytm/nativesdk/instruments/netbanking/listeners/NetBankingProviderListner;", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$ItemSelectionListener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "sectionWrappers", "Ljava/util/ArrayList;", "channelCode", "Ljava/lang/String;", "", "Lkotlin/Pair;", "savedCardBankCodeSet", "Ljava/util/Set;", "getList", "()Ljava/util/List;", "list", "NetBankingViewHolder", "ItemSelectionListener", "CardTypeForFiltration", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AllNetBankingListAdapter extends RecyclerView.GU39Hcg implements Filterable {
    public static final int $stable = 8;
    private CardTypeForFiltration cardTypeFiltration;
    private String channelCode;
    private List<? extends SectionWrapper> filteredSectionWrappers;
    private boolean isFromEmiView;
    private boolean isFromMandate;
    private final ItemSelectionListener listener;
    private final Context mContext;
    private final NetBankingProviderListner netBankingProviderListener;
    private Set<Pair<String, String>> savedCardBankCodeSet;
    private final ArrayList<SectionWrapper> sectionWrappers;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$CardTypeForFiltration;", "", "<init>", "(Ljava/lang/String;I)V", "DEBIT_CARD", "CREDIT_CARD", SDKConstants.NBFC, "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CardTypeForFiltration {
        DEBIT_CARD,
        CREDIT_CARD,
        NBFC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CardTypeForFiltration> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$ItemSelectionListener;", "", "onScrolled", "", "itemSelected", "position", "", "openUpiPushView", "", "toggleCheckBoxState", "payChannelOptions", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ItemSelectionListener {
        void itemSelected(int position);

        void onScrolled();

        void openUpiPushView(String position);

        void toggleCheckBoxState(PayChannelOptions payChannelOptions);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b \u0010\u0013R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b+\u0010\u0011\u001a\u0004\b,\u0010\u0013R\u0017\u0010-\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010\u001eR\u0017\u0010/\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u0010\u0011\u001a\u0004\b0\u0010\u0013R\"\u00102\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b2\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$NetBankingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "ivBankIcon", "Landroid/widget/ImageView;", "getIvBankIcon", "()Landroid/widget/ImageView;", "bankLogoContainer", "Landroid/view/View;", "getBankLogoContainer", "()Landroid/view/View;", "Landroid/widget/TextView;", "tvBankName", "Landroid/widget/TextView;", "getTvBankName", "()Landroid/widget/TextView;", "tvDowntime", "getTvDowntime", "tvTitleName", "getTvTitleName", "ivGreenTick", "getIvGreenTick", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rlUpiPayOption", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getRlUpiPayOption", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rlUpiPayText", "getRlUpiPayText", "Landroid/widget/LinearLayout;", "llUpiCheckbox", "Landroid/widget/LinearLayout;", "getLlUpiCheckbox", "()Landroid/widget/LinearLayout;", "Landroid/widget/CheckBox;", "cbUpiConsent", "Landroid/widget/CheckBox;", "getCbUpiConsent", "()Landroid/widget/CheckBox;", "tvUpiCheckBox", "getTvUpiCheckBox", "clParentView", "getClParentView", "tvNoteSavedCardAvailable", "getTvNoteSavedCardAvailable", "", "isOfferAvailable", "Z", "()Z", "setOfferAvailable", "(Z)V", "", "offerText", "Ljava/lang/String;", "getOfferText", "()Ljava/lang/String;", "setOfferText", "(Ljava/lang/String;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NetBankingViewHolder extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private final View bankLogoContainer;
        private final CheckBox cbUpiConsent;
        private final ConstraintLayout clParentView;
        private boolean isOfferAvailable;
        private final ImageView ivBankIcon;
        private final ImageView ivGreenTick;
        private final LinearLayout llUpiCheckbox;
        private String offerText;
        private final ConstraintLayout rlUpiPayOption;
        private final TextView rlUpiPayText;
        private final TextView tvBankName;
        private final TextView tvDowntime;
        private final TextView tvNoteSavedCardAvailable;
        private final TextView tvTitleName;
        private final TextView tvUpiCheckBox;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetBankingViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.iv_bank_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivBankIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.bank_logo_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.bankLogoContainer = viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.tv_bank_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvBankName = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.tvDowntimeMessage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvDowntime = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.tv_title_subvention);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvTitleName = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R.id.iv_green_tick);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.ivGreenTick = (ImageView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R.id.upiPayOption);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.rlUpiPayOption = (ConstraintLayout) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R.id.upiPayText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.rlUpiPayText = (TextView) viewFindViewById8;
            View viewFindViewById9 = itemView.findViewById(R.id.llUpiCheckbox);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.llUpiCheckbox = (LinearLayout) viewFindViewById9;
            View viewFindViewById10 = itemView.findViewById(R.id.cbUpiCheckbox);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.cbUpiConsent = (CheckBox) viewFindViewById10;
            View viewFindViewById11 = itemView.findViewById(R.id.tvUpiCheckbox);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.tvUpiCheckBox = (TextView) viewFindViewById11;
            View viewFindViewById12 = itemView.findViewById(R.id.cl_parent_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.clParentView = (ConstraintLayout) viewFindViewById12;
            View viewFindViewById13 = itemView.findViewById(R.id.tvNoteSavedCardAvailable);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.tvNoteSavedCardAvailable = (TextView) viewFindViewById13;
            this.offerText = "";
        }

        public final View getBankLogoContainer() {
            return this.bankLogoContainer;
        }

        public final CheckBox getCbUpiConsent() {
            return this.cbUpiConsent;
        }

        public final ConstraintLayout getClParentView() {
            return this.clParentView;
        }

        public final ImageView getIvBankIcon() {
            return this.ivBankIcon;
        }

        public final ImageView getIvGreenTick() {
            return this.ivGreenTick;
        }

        public final LinearLayout getLlUpiCheckbox() {
            return this.llUpiCheckbox;
        }

        public final String getOfferText() {
            return this.offerText;
        }

        public final ConstraintLayout getRlUpiPayOption() {
            return this.rlUpiPayOption;
        }

        public final TextView getRlUpiPayText() {
            return this.rlUpiPayText;
        }

        public final TextView getTvBankName() {
            return this.tvBankName;
        }

        public final TextView getTvDowntime() {
            return this.tvDowntime;
        }

        public final TextView getTvNoteSavedCardAvailable() {
            return this.tvNoteSavedCardAvailable;
        }

        public final TextView getTvTitleName() {
            return this.tvTitleName;
        }

        public final TextView getTvUpiCheckBox() {
            return this.tvUpiCheckBox;
        }

        /* JADX INFO: renamed from: isOfferAvailable, reason: from getter */
        public final boolean getIsOfferAvailable() {
            return this.isOfferAvailable;
        }

        public final void setOfferAvailable(boolean z10) {
            this.isOfferAvailable = z10;
        }

        public final void setOfferText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.offerText = str;
        }
    }

    public AllNetBankingListAdapter(Context mContext, boolean z10, boolean z11, List<? extends SectionWrapper> filteredSectionWrappers, CardTypeForFiltration cardTypeForFiltration, NetBankingProviderListner netBankingProviderListener, ItemSelectionListener listener) {
        List<? extends SectionWrapper> listFilterCard;
        CardDetails cardDetails;
        String cardType;
        Set<Pair<String, String>> set;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(filteredSectionWrappers, "filteredSectionWrappers");
        Intrinsics.checkNotNullParameter(netBankingProviderListener, "netBankingProviderListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mContext = mContext;
        this.isFromEmiView = z10;
        this.isFromMandate = z11;
        this.filteredSectionWrappers = filteredSectionWrappers;
        this.cardTypeFiltration = cardTypeForFiltration;
        this.netBankingProviderListener = netBankingProviderListener;
        this.listener = listener;
        this.sectionWrappers = new ArrayList<>();
        if (this.isFromEmiView) {
            this.savedCardBankCodeSet = new HashSet();
            for (SavedInstruments savedInstruments : CardEmiUtils.getEmiEnabledCardListOfBank$default("", null, 2, null)) {
                String issuingBank = savedInstruments.getIssuingBank();
                if (issuingBank != null && (cardDetails = savedInstruments.getCardDetails()) != null && (cardType = cardDetails.getCardType()) != null && (set = this.savedCardBankCodeSet) != null) {
                    set.add(new Pair<>(issuingBank, cardType));
                }
            }
        }
        this.sectionWrappers.addAll(this.filteredSectionWrappers);
        CardTypeForFiltration cardTypeForFiltration2 = this.cardTypeFiltration;
        if (cardTypeForFiltration2 != null) {
            ArrayList<SectionWrapper> arrayList = this.sectionWrappers;
            Intrinsics.checkNotNull(cardTypeForFiltration2);
            listFilterCard = CardEmiUtils.filterCard(arrayList, cardTypeForFiltration2, null);
        } else {
            listFilterCard = this.filteredSectionWrappers;
        }
        this.filteredSectionWrappers = listFilterCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBankNameText(PayChannelOptions channelOptions, String type) {
        return channelOptions.getChannelNameRegional() + " " + type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$5(AllNetBankingListAdapter allNetBankingListAdapter, PayChannelOptions payChannelOptions, View view) {
        allNetBankingListAdapter.listener.toggleCheckBoxState(payChannelOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$6(AllNetBankingListAdapter allNetBankingListAdapter, int i10, View view) {
        allNetBankingListAdapter.listener.itemSelected(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$7(AllNetBankingListAdapter allNetBankingListAdapter, View view, MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            allNetBankingListAdapter.listener.onScrolled();
        }
        if (view != null) {
            return view.onTouchEvent(motionEvent);
        }
        return true;
    }

    private final void setUpiEncouragementStripText(NetBankingViewHolder holder, final PayChannelOptions payChannelOptions, boolean isOfferAvailable, String offerText) {
        if (!DirectPaymentBL.getInstance().isAddMoney() || DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            TextView rlUpiPayText = holder.getRlUpiPayText();
            Context context = this.mContext;
            String channelNameRegional = payChannelOptions.getChannelNameRegional();
            Intrinsics.checkNotNullExpressionValue(channelNameRegional, "getChannelNameRegional(...)");
            rlUpiPayText.setText(ViewKeyboardUtils.getUPIEncouragementStripSpannable$default(context, channelNameRegional, isOfferAvailable, new UpiEncouragementStripListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter.setUpiEncouragementStripText.2
                @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener
                public void onUpiPayOptionClicked() {
                    ItemSelectionListener itemSelectionListener = AllNetBankingListAdapter.this.listener;
                    String channelCode = payChannelOptions.getChannelCode();
                    Intrinsics.checkNotNullExpressionValue(channelCode, "getChannelCode(...)");
                    itemSelectionListener.openUpiPushView(channelCode);
                }
            }, false, 16, null));
            return;
        }
        TextView rlUpiPayText2 = holder.getRlUpiPayText();
        Context context2 = this.mContext;
        String channelNameRegional2 = payChannelOptions.getChannelNameRegional();
        Intrinsics.checkNotNullExpressionValue(channelNameRegional2, "getChannelNameRegional(...)");
        rlUpiPayText2.setText(ViewKeyboardUtils.getUPIEncouragementStripSpannable(context2, channelNameRegional2, isOfferAvailable, new UpiEncouragementStripListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter.setUpiEncouragementStripText.1
            @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener
            public void onUpiPayOptionClicked() {
                ItemSelectionListener itemSelectionListener = AllNetBankingListAdapter.this.listener;
                String channelCode = payChannelOptions.getChannelCode();
                Intrinsics.checkNotNullExpressionValue(channelCode, "getChannelCode(...)");
                itemSelectionListener.openUpiPushView(channelCode);
            }
        }, true));
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return new Filter() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter.getFilter.1

            /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter$getFilter$1$WhenMappings */
            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CardTypeForFiltration.values().length];
                    try {
                        iArr[CardTypeForFiltration.DEBIT_CARD.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CardTypeForFiltration.CREDIT_CARD.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CardTypeForFiltration.NBFC.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // android.widget.Filter
            public Filter.FilterResults performFiltering(CharSequence charSequence) {
                String string;
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                String string2 = charSequence.toString();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = string2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                ArrayList arrayList = new ArrayList();
                if (lowerCase.length() != 0) {
                    Iterator it2 = AllNetBankingListAdapter.this.sectionWrappers.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        SectionWrapper sectionWrapper = (SectionWrapper) next;
                        if (!sectionWrapper.isSectionHeader()) {
                            String emiType = sectionWrapper.childSections.getEmiType();
                            String str = "DEBIT_CARD";
                            if (StringsKt.equals("DEBIT_CARD", emiType, true)) {
                                string = AllNetBankingListAdapter.this.mContext.getString(R.string.pg_debit_card);
                            } else if (StringsKt.equals("CREDIT_CARD", emiType, true)) {
                                string = AllNetBankingListAdapter.this.mContext.getString(R.string.pg_credit_card);
                            } else {
                                string = StringsKt.equals(SDKConstants.NBFC, emiType, true) ? AllNetBankingListAdapter.this.mContext.getString(R.string.pg_nbfc) : "";
                            }
                            Intrinsics.checkNotNull(string);
                            AllNetBankingListAdapter allNetBankingListAdapter = AllNetBankingListAdapter.this;
                            PayChannelOptions childSections = sectionWrapper.childSections;
                            Intrinsics.checkNotNullExpressionValue(childSections, "childSections");
                            String bankNameText = allNetBankingListAdapter.getBankNameText(childSections, string);
                            Locale locale2 = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                            String lowerCase2 = bankNameText.toLowerCase(locale2);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) lowerCase, false, 2, (Object) null)) {
                                if (AllNetBankingListAdapter.this.cardTypeFiltration != null) {
                                    CardTypeForFiltration cardTypeForFiltration = AllNetBankingListAdapter.this.cardTypeFiltration;
                                    int i10 = cardTypeForFiltration == null ? -1 : WhenMappings.$EnumSwitchMapping$0[cardTypeForFiltration.ordinal()];
                                    if (i10 != 1) {
                                        if (i10 != 2) {
                                            str = i10 != 3 ? null : SDKConstants.NBFC;
                                        } else {
                                            str = "CREDIT_CARD";
                                        }
                                    }
                                    if (str == null) {
                                        arrayList.add(sectionWrapper);
                                    } else if (StringsKt.equals(str, sectionWrapper.childSections.getEmiType(), true)) {
                                        arrayList.add(sectionWrapper);
                                    }
                                } else {
                                    arrayList.add(sectionWrapper);
                                }
                            }
                        }
                    }
                } else if (AllNetBankingListAdapter.this.cardTypeFiltration != null) {
                    arrayList.clear();
                    ArrayList arrayList2 = AllNetBankingListAdapter.this.sectionWrappers;
                    CardTypeForFiltration cardTypeForFiltration2 = AllNetBankingListAdapter.this.cardTypeFiltration;
                    Intrinsics.checkNotNull(cardTypeForFiltration2);
                    arrayList.addAll(CardEmiUtils.filterCard(arrayList2, cardTypeForFiltration2, null));
                } else {
                    arrayList = AllNetBankingListAdapter.this.sectionWrappers;
                }
                Filter.FilterResults filterResults = new Filter.FilterResults();
                filterResults.values = arrayList;
                return filterResults;
            }

            @Override // android.widget.Filter
            public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                Intrinsics.checkNotNullParameter(filterResults, "filterResults");
                AllNetBankingListAdapter allNetBankingListAdapter = AllNetBankingListAdapter.this;
                Object obj = filterResults.values;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.nativesdk.instruments.netbanking.modal.SectionWrapper>");
                allNetBankingListAdapter.filteredSectionWrappers = (ArrayList) obj;
                AllNetBankingListAdapter.this.netBankingProviderListener.onListUpdate(AllNetBankingListAdapter.this.filteredSectionWrappers);
                if (AllNetBankingListAdapter.this.filteredSectionWrappers.isEmpty()) {
                    AllNetBankingListAdapter.this.netBankingProviderListener.onEmptyList(true);
                } else {
                    AllNetBankingListAdapter.this.netBankingProviderListener.onNonEmptyList();
                }
                AllNetBankingListAdapter.this.notifyDataSetChanged();
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.filteredSectionWrappers.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        return this.filteredSectionWrappers.get(position).isSectionHeader() ? 1 : 2;
    }

    /* JADX INFO: renamed from: getLastSelectedChannel, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    public final List<SectionWrapper> getList() {
        return this.filteredSectionWrappers;
    }

    public final void setLastSelectedChannel(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.channelCode = channel;
    }

    public final void showCreditCardsOnly(String textFilter) {
        CardTypeForFiltration cardTypeForFiltration = CardTypeForFiltration.CREDIT_CARD;
        this.cardTypeFiltration = cardTypeForFiltration;
        List<SectionWrapper> listFilterCard = CardEmiUtils.filterCard(this.sectionWrappers, cardTypeForFiltration, textFilter);
        this.filteredSectionWrappers = listFilterCard;
        this.netBankingProviderListener.onListUpdate(listFilterCard);
        if (this.filteredSectionWrappers.isEmpty()) {
            this.netBankingProviderListener.onEmptyList(true);
        } else {
            this.netBankingProviderListener.onNonEmptyList();
        }
        notifyDataSetChanged();
    }

    public final void showDebitCardsOnly(String textFilter) {
        CardTypeForFiltration cardTypeForFiltration = CardTypeForFiltration.DEBIT_CARD;
        this.cardTypeFiltration = cardTypeForFiltration;
        List<SectionWrapper> listFilterCard = CardEmiUtils.filterCard(this.sectionWrappers, cardTypeForFiltration, textFilter);
        this.filteredSectionWrappers = listFilterCard;
        this.netBankingProviderListener.onListUpdate(listFilterCard);
        if (this.filteredSectionWrappers.isEmpty()) {
            this.netBankingProviderListener.onEmptyList(true);
        } else {
            this.netBankingProviderListener.onNonEmptyList();
        }
        notifyDataSetChanged();
    }

    public final void showNBFCOnly(String textFilter) {
        CardTypeForFiltration cardTypeForFiltration = CardTypeForFiltration.NBFC;
        this.cardTypeFiltration = cardTypeForFiltration;
        List<SectionWrapper> listFilterCard = CardEmiUtils.filterCard(this.sectionWrappers, cardTypeForFiltration, textFilter);
        this.filteredSectionWrappers = listFilterCard;
        this.netBankingProviderListener.onListUpdate(listFilterCard);
        if (this.filteredSectionWrappers.isEmpty()) {
            this.netBankingProviderListener.onEmptyList(true);
        } else {
            this.netBankingProviderListener.onNonEmptyList();
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0478  */
    /* JADX WARN: Code duplicated, block: B:40:0x0212  */
    /* JADX WARN: Code duplicated, block: B:47:0x0293  */
    /* JADX WARN: Code duplicated, block: B:90:0x03f9  */
    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(NetBankingViewHolder holder, final int position) {
        Double perTxnLimit;
        Double perTxnLimit2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getRlUpiPayText().setMovementMethod(LinkMovementMethod.getInstance());
        final PayChannelOptions payChannelOptions = this.filteredSectionWrappers.get(position).childSections;
        if (payChannelOptions.getDownTimeBankInfo() == null) {
            holder.getTvDowntime().setVisibility(8);
        } else if (StringsKt.equals(payChannelOptions.getDownTimeBankInfo().getBankHealth(), "RED", true)) {
            String safeString = ExtensionsKt.getSafeString(payChannelOptions.getDownTimeBankInfo().getBankMessage(), this.mContext.getString(R.string.pg_bank_severe_health_message));
            if (safeString != null) {
                ViewKeyboardUtils.showDownTimeView(this.mContext, holder.getTvDowntime(), SafeColors.color(this.mContext, Kc.AAnYcst.backgroundNegativeWeak, R.color.pg_background_negative_weak), safeString);
            }
            if (payChannelOptions.getIsDisabled() == null) {
                payChannelOptions.setIsDisabled(new IsDisabled());
            }
            payChannelOptions.getIsDisabled().setStatus(true);
        } else if (StringsKt.equals(payChannelOptions.getDownTimeBankInfo().getBankHealth(), "YELLOW", true)) {
            String safeString2 = ExtensionsKt.getSafeString(payChannelOptions.getDownTimeBankInfo().getBankMessage(), this.mContext.getString(R.string.pg_bank_moderate_health_message));
            if (safeString2 != null) {
                ViewKeyboardUtils.showDownTimeView(this.mContext, holder.getTvDowntime(), SafeColors.color(this.mContext, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak), safeString2);
            }
        } else {
            holder.getTvDowntime().setVisibility(8);
        }
        String string = null;
        if (this.isFromMandate) {
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this.mContext), this.filteredSectionWrappers.get(position).childSections.getIconUrl(), null, 2, null);
            int i10 = R.drawable.ic_paytm_payments_bank;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), holder.getIvBankIcon(), null, 2, null);
            holder.getTvBankName().setText(payChannelOptions.getChannelNameRegional());
            if (DirectPaymentBL.getInstance().getSelectedMandateBank() == null || !DirectPaymentBL.getInstance().getSelectedMandateBank().equals(payChannelOptions.getChannelCode())) {
                holder.getTvBankName().setTypeface(Typeface.create(holder.getTvBankName().getTypeface(), 0));
                ExtensionsKt.gone(holder.getIvGreenTick());
            } else {
                holder.getTvBankName().setTypeface(holder.getTvBankName().getTypeface(), 1);
                holder.getIvGreenTick().setImageResource(R.drawable.ic_mandate_bank_selected);
                ExtensionsKt.visible(holder.getIvGreenTick());
            }
        } else {
            if (payChannelOptions.getBankData() != null) {
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this.mContext), this.filteredSectionWrappers.get(position).childSections.getBankData().getBankLogoUrl(), null, 2, null);
                int i11 = R.drawable.ic_paytm_payments_bank;
                VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), holder.getIvBankIcon(), null, 2, null);
            } else if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true) && DirectPaymentBL.getInstance().isWalletChecked() && this.filteredSectionWrappers.get(position).childSections.getIconUrl() != null) {
                String iconUrl = this.filteredSectionWrappers.get(position).childSections.getIconUrl();
                Intrinsics.checkNotNullExpressionValue(iconUrl, "getIconUrl(...)");
                if (StringsKt.contains$default((CharSequence) iconUrl, (CharSequence) "http", false, 2, (Object) null)) {
                    VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i3 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this.mContext), this.filteredSectionWrappers.get(position).childSections.getIconUrl(), null, 2, null);
                    int i12 = R.drawable.ic_paytm_payments_bank;
                    VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i3.aB0u11(Integer.valueOf(i12)).zPJpxWz(Integer.valueOf(i12)), holder.getIvBankIcon(), null, 2, null);
                } else if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null) {
                    holder.getIvBankIcon().setImageResource(R.drawable.ic_paytm_payments_bank);
                    Unit unit = Unit.INSTANCE;
                } else {
                    holder.getIvBankIcon().setImageResource(R.drawable.ic_paytm_payments_bank);
                    Unit unit2 = Unit.INSTANCE;
                }
            } else if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || TextUtils.isEmpty(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getIconBaseUrl())) {
                holder.getIvBankIcon().setImageResource(R.drawable.ic_paytm_payments_bank);
                Unit unit3 = Unit.INSTANCE;
            } else {
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i4 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this.mContext), DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getIconBaseUrl() + this.filteredSectionWrappers.get(position).childSections.getIconUrl(), null, 2, null);
                int i13 = R.drawable.ic_paytm_payments_bank;
                VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i4.aB0u11(Integer.valueOf(i13)).zPJpxWz(Integer.valueOf(i13)), holder.getIvBankIcon(), null, 2, null);
            }
            if (this.isFromEmiView) {
                holder.getTvBankName().setText(payChannelOptions.getBankNameToShow());
                if (StringsKt.equals(SDKConstants.BAJAJ_FINSERVER_CHANNEL_CODE, payChannelOptions.getChannelCode(), true)) {
                    holder.getTvBankName().setText(payChannelOptions.getChannelNameRegional());
                }
                BankData bankData = payChannelOptions.getBankData();
                if (TextUtils.isEmpty(bankData != null ? bankData.getTitle() : null)) {
                    ExtensionsKt.gone(holder.getTvTitleName());
                } else {
                    holder.getTvTitleName().setText(payChannelOptions.getBankData().getTitle());
                    ExtensionsKt.visible(holder.getTvTitleName());
                }
            } else {
                holder.getTvBankName().setText(payChannelOptions.getChannelNameRegional());
            }
            if (payChannelOptions.getDownTimeBankInfo() == null || !StringsKt.equals(payChannelOptions.getDownTimeBankInfo().getBankHealth(), "RED", true)) {
                holder.getTvBankName().setAlpha(1.0f);
                holder.getBankLogoContainer().setAlpha(1.0f);
            } else {
                holder.getTvBankName().setAlpha(0.4f);
                holder.getBankLogoContainer().setAlpha(0.4f);
                ExtensionsKt.gone(holder.getLlUpiCheckbox());
                ExtensionsKt.gone(holder.getIvGreenTick());
                ExtensionsKt.gone(holder.getRlUpiPayOption());
            }
            if (!TextUtils.isEmpty(payChannelOptions.getEmiType())) {
                ExtensionsKt.gone(holder.getLlUpiCheckbox());
                ExtensionsKt.gone(holder.getRlUpiPayOption());
            } else if (this.filteredSectionWrappers.get(position).greenTickVisible.get()) {
                holder.getTvBankName().setTypeface(holder.getTvBankName().getTypeface(), 1);
                ExtensionsKt.visible(holder.getIvGreenTick());
                if (UpiUtils.isToShowUpiConsent$default(payChannelOptions.getChannelCode(), null, null, 6, null)) {
                    ExtensionsKt.visible(holder.getLlUpiCheckbox());
                    holder.getCbUpiConsent().setChecked(true);
                    holder.getTvUpiCheckBox().setText(this.mContext.getString(R.string.pg_upi_consent_text, payChannelOptions.getChannelNameRegional()));
                    ExtensionsKt.gone(holder.getRlUpiPayOption());
                } else {
                    ExtensionsKt.gone(holder.getLlUpiCheckbox());
                    String channelCode = payChannelOptions.getChannelCode();
                    Intrinsics.checkNotNullExpressionValue(channelCode, "getChannelCode(...)");
                    VpaBankAccountDetail vpaBankAccountDetailIsToShowUpiPayOption = UpiUtils.isToShowUpiPayOption(channelCode, this.mContext);
                    if (!TextUtils.isEmpty((vpaBankAccountDetailIsToShowUpiPayOption == null || (perTxnLimit2 = vpaBankAccountDetailIsToShowUpiPayOption.getPerTxnLimit()) == null) ? null : perTxnLimit2.toString())) {
                        if (vpaBankAccountDetailIsToShowUpiPayOption != null && (perTxnLimit = vpaBankAccountDetailIsToShowUpiPayOption.getPerTxnLimit()) != null) {
                            string = perTxnLimit.toString();
                        }
                        if (PaymentCalcUtils.isUpiLimitLessThanDiffAmount(string)) {
                            ExtensionsKt.gone(holder.getRlUpiPayOption());
                        } else if (!PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
                            ExtensionsKt.gone(holder.getRlUpiPayOption());
                        } else {
                            ExtensionsKt.gone(holder.getRlUpiPayOption());
                        }
                    } else if (!PaymentCalcUtils.isUpiOverAllLimitExhaust() && DeviceInfoUtils.isPaytmApp(this.mContext) && PaymentModeUtils.isUpiPushEnabled() && vpaBankAccountDetailIsToShowUpiPayOption != null && GTMLoader.getBoolean(SDKConstants.PG_SHOULD_SHOW_UPI_ENCOURAGEMENT_STRIP, false)) {
                        ExtensionsKt.visible(holder.getRlUpiPayOption());
                        Intrinsics.checkNotNull(payChannelOptions);
                        setUpiEncouragementStripText(holder, payChannelOptions, false, "");
                        if (DirectPaymentBL.getInstance().isBankOffersAvailable() && MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.KEY_UPI_ENCOURAGEMENT_OFFER_TEXT)) {
                            String str = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.KEY_UPI_ENCOURAGEMENT_OFFER_TEXT);
                            Objects.requireNonNull(str);
                            if (StringsKt.equals(str, "Y", true)) {
                                ApplyPromoResponse.PaymentOffer paymentOffer = ApiSession.getInstance().getPaymentOffer(UpiUtils.buildUpiPaymentOption(vpaBankAccountDetailIsToShowUpiPayOption));
                                if (OfferPromoUtils.isFetchedOfferValid(paymentOffer)) {
                                    String promotext = paymentOffer.getPromotext();
                                    Intrinsics.checkNotNullExpressionValue(promotext, "getPromotext(...)");
                                    setUpiEncouragementStripText(holder, payChannelOptions, true, promotext);
                                }
                            }
                        }
                    } else {
                        ExtensionsKt.gone(holder.getRlUpiPayOption());
                    }
                }
                holder.getLlUpiCheckbox().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.adapter.MY3jR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AllNetBankingListAdapter.onBindViewHolder$lambda$5(this.njNibPNp, payChannelOptions, view);
                    }
                });
            } else {
                ExtensionsKt.gone(holder.getIvGreenTick());
                ExtensionsKt.gone(holder.getRlUpiPayOption());
                ExtensionsKt.gone(holder.getLlUpiCheckbox());
                holder.getTvBankName().setTypeface(Typeface.create(holder.getTvBankName().getTypeface(), 0));
            }
        }
        ExtensionsKt.gone(holder.getTvNoteSavedCardAvailable());
        if (this.isFromEmiView && this.savedCardBankCodeSet != null) {
            Pair pair = new Pair(payChannelOptions.getBankData().getBankCode(), payChannelOptions.getBankData().getCardType());
            Set<Pair<String, String>> set = this.savedCardBankCodeSet;
            if (set != null && set.contains(pair)) {
                ExtensionsKt.visible(holder.getTvNoteSavedCardAvailable());
            }
        }
        holder.getClParentView().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.adapter.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AllNetBankingListAdapter.onBindViewHolder$lambda$6(this.njNibPNp, position, view);
            }
        });
        holder.getClParentView().setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.adapter.RFQ3AA8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AllNetBankingListAdapter.onBindViewHolder$lambda$7(this.njNibPNp, view, motionEvent);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public NetBankingViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new NetBankingViewHolder(SdkThemeUtils.inflateSafely(context, R.layout.nativesdk_item_bank_provider_list, parent, false));
    }
}
