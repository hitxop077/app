package net.one97.paytm.nativesdk.instruments.netbanking.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.emi.banklist.EmiBankListFragment;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 '2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003()'B[\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\u001b2\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u0018J\u0015\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 R&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010!R6\u0010\n\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010#R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0016\u0010%\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$MajorBankItemHolder;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "Lkotlin/collections/ArrayList;", "mOptionItemList", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "majorBankName", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$GridBankOptionClickListener;", "listener", "", "forEmiBanks", "<init>", "(Ljava/util/ArrayList;Ljava/util/HashMap;Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$GridBankOptionClickListener;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$MajorBankItemHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$MajorBankItemHolder;I)V", "getLastSelectedPosition", "setLastSelectedPosition", "(I)V", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$GridBankOptionClickListener;", "Z", "mSelectedPosition", "I", "Companion", "MajorBankItemHolder", "GridBankOptionClickListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MajorBankListAdapter extends RecyclerView.GU39Hcg {
    private boolean forEmiBanks;
    private GridBankOptionClickListener listener;
    private ArrayList<PayChannelOptions> mOptionItemList;
    private int mSelectedPosition;
    private HashMap<String, String> majorBankName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$Companion;", "", "<init>", "()V", "shouldClearIconBackground", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "viewAllLabel", "", "applyViewAllIconBackground", "", "container", "Landroid/view/View;", BaseViewModel.PaymentType.CARD, "Landroidx/cardview/widget/CardView;", "isViewAll", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void applyViewAllIconBackground(View container, CardView card, boolean isViewAll) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(card, "card");
            if (isViewAll) {
                container.setBackground(null);
                container.setBackgroundTintList(null);
                card.setCardBackgroundColor(0);
            } else {
                container.setBackgroundResource(R.drawable.bank_logo_circle_bg);
                container.setBackgroundTintList(null);
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                card.setCardBackgroundColor(SafeColors.color(context, Kc.AAnYcst.backgroundUniversalLight, R.color.pg_background_universal_light));
            }
        }

        public final boolean shouldClearIconBackground(PayChannelOptions item, String viewAllLabel) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewAllLabel, "viewAllLabel");
            return (item instanceof EmiBankListFragment.SearchOption) || Intrinsics.areEqual(item.getChannelDisplayName(), viewAllLabel);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$GridBankOptionClickListener;", "", "onBankItemClick", "", "position", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface GridBankOptionClickListener {
        void onBankItemClick(int position);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter$MajorBankItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/view/View;", "mView", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/MajorBankListAdapter;Landroid/view/View;)V", "", "isSelected", "isSearchOption", "isSubvention", "", "updateBankSelection", "(ZZZ)V", "", "position", "bindView", "(I)V", "Landroid/view/View;", "Landroid/widget/TextView;", "mTvBankName", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "mIvBankIcon", "Landroid/widget/ImageView;", "mBankLogoContainer", "Landroidx/cardview/widget/CardView;", "mBankLogoCard", "Landroidx/cardview/widget/CardView;", "mIvBankSelected", "mCardType", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class MajorBankItemHolder extends RecyclerView.GMtmhHQ {
        private final CardView mBankLogoCard;
        private final View mBankLogoContainer;
        private final TextView mCardType;
        private final ImageView mIvBankIcon;
        private final ImageView mIvBankSelected;
        private final TextView mTvBankName;
        private final View mView;
        final /* synthetic */ MajorBankListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MajorBankItemHolder(MajorBankListAdapter majorBankListAdapter, View mView) {
            super(mView);
            Intrinsics.checkNotNullParameter(mView, "mView");
            this.this$0 = majorBankListAdapter;
            this.mView = mView;
            View viewFindViewById = mView.findViewById(R.id.tv_bank_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mTvBankName = (TextView) viewFindViewById;
            View viewFindViewById2 = mView.findViewById(R.id.iv_bank_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mIvBankIcon = (ImageView) viewFindViewById2;
            View viewFindViewById3 = mView.findViewById(R.id.bank_logo_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.mBankLogoContainer = viewFindViewById3;
            View viewFindViewById4 = mView.findViewById(R.id.bank_logo_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.mBankLogoCard = (CardView) viewFindViewById4;
            View viewFindViewById5 = mView.findViewById(R.id.iv_selected_bank_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.mIvBankSelected = (ImageView) viewFindViewById5;
            View viewFindViewById6 = mView.findViewById(R.id.tv_card_type);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.mCardType = (TextView) viewFindViewById6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindView$lambda$2(MajorBankListAdapter majorBankListAdapter, int i10, View view) {
            GridBankOptionClickListener gridBankOptionClickListener = majorBankListAdapter.listener;
            if (gridBankOptionClickListener != null) {
                gridBankOptionClickListener.onBankItemClick(i10);
            }
        }

        private final void updateBankSelection(boolean isSelected, boolean isSearchOption, boolean isSubvention) {
            this.mBankLogoContainer.setForeground(null);
            if (isSelected && isSearchOption) {
                ExtensionsKt.visible(this.mIvBankSelected);
                Drawable background = this.mBankLogoContainer.getBackground();
                if (background != null) {
                    background.setLevel(1);
                }
                TextView textView = this.mTvBankName;
                textView.setTypeface(textView.getTypeface(), 1);
                if (this.mCardType.getVisibility() == 0) {
                    TextView textView2 = this.mCardType;
                    textView2.setTypeface(textView2.getTypeface(), 1);
                    return;
                }
                return;
            }
            ExtensionsKt.gone(this.mIvBankSelected);
            Drawable background2 = this.mBankLogoContainer.getBackground();
            if (background2 != null) {
                background2.setLevel(2);
            }
            TextView textView3 = this.mTvBankName;
            textView3.setTypeface(Typeface.create(textView3.getTypeface(), 0));
            if (this.mCardType.getVisibility() == 0) {
                TextView textView4 = this.mCardType;
                textView4.setTypeface(Typeface.create(textView4.getTypeface(), 0));
            }
        }

        public final void bindView(final int position) {
            Body body;
            Body body2;
            String channelCode;
            Object obj = this.this$0.mOptionItemList.get(position);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            PayChannelOptions payChannelOptions = (PayChannelOptions) obj;
            if (payChannelOptions instanceof EmiBankListFragment.SearchOption) {
                Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this.mView.getContext(), R.drawable.ic_action_search);
                if (drawableOsx7Pl0E != null) {
                    Context context = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    kvnq9ju.MY3jR.uYRSwDm(drawableOsx7Pl0E, SafeColors.color(context, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
                    this.mIvBankIcon.setImageDrawable(drawableOsx7Pl0E);
                }
            } else if (payChannelOptions.isFromEmi() && !TextUtils.isEmpty(payChannelOptions.getIconUrl())) {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context context2 = this.mView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), payChannelOptions.getIconUrl(), null, 2, null), this.mIvBankIcon, null, 2, null);
            } else if (!TextUtils.isEmpty(payChannelOptions.getIconUrl())) {
                CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (!TextUtils.isEmpty((cjPayMethodResponse == null || (body2 = cjPayMethodResponse.getBody()) == null) ? null : body2.getIconBaseUrl())) {
                    VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
                    Context context3 = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR2.eszJ2B0a(context3);
                    CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                    String iconBaseUrl = (cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null) ? null : body.getIconBaseUrl();
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, iconBaseUrl + payChannelOptions.getIconUrl(), null, 2, null), this.mIvBankIcon, null, 2, null);
                }
            }
            String string = this.mView.getContext().getString(R.string.pg_view_all);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Companion companion = MajorBankListAdapter.INSTANCE;
            boolean zShouldClearIconBackground = companion.shouldClearIconBackground(payChannelOptions, string);
            if (Intrinsics.areEqual(payChannelOptions.getChannelDisplayName(), string)) {
                Drawable drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(this.mView.getContext(), R.drawable.ic_forward_arrow);
                if (drawableOsx7Pl0E2 != null) {
                    this.mIvBankIcon.setImageDrawable(drawableOsx7Pl0E2);
                }
                TextView textView = this.mTvBankName;
                Context context4 = this.mView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView.setTextColor(SafeColors.color(context4, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            } else {
                TextView textView2 = this.mTvBankName;
                Context context5 = this.mView.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                textView2.setTextColor(SafeColors.color(context5, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong));
            }
            companion.applyViewAllIconBackground(this.mBankLogoContainer, this.mBankLogoCard, zShouldClearIconBackground);
            View view = this.mView;
            final MajorBankListAdapter majorBankListAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.adapter.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MajorBankListAdapter.MajorBankItemHolder.bindView$lambda$2(majorBankListAdapter, position, view2);
                }
            });
            if (payChannelOptions.getChannelDisplayName() != null) {
                this.mTvBankName.setText(payChannelOptions.getChannelDisplayName());
            } else if (!ExtensionsKt.isNotNullNotBlank(payChannelOptions.getEmiType()) || payChannelOptions.getChannelName() == null) {
                TextView textView3 = this.mTvBankName;
                HashMap map = this.this$0.majorBankName;
                if (map == null || (channelCode = (String) map.get(payChannelOptions.getChannelCode())) == null) {
                    channelCode = payChannelOptions.getChannelCode();
                }
                textView3.setText(channelCode);
            } else {
                this.mTvBankName.setText(payChannelOptions.getChannelName());
            }
            if (payChannelOptions.getDownTimeBankInfo() == null || !StringsKt.equals(payChannelOptions.getDownTimeBankInfo().getBankHealth(), "RED", true)) {
                this.mView.setAlpha(1.0f);
            } else {
                this.mView.setAlpha(0.4f);
            }
            ExtensionsKt.gone(this.mCardType);
            if (!ExtensionsKt.isNotNullNotBlank(payChannelOptions.getEmiType()) || (payChannelOptions instanceof EmiBankListFragment.SearchOption)) {
                ExtensionsKt.gone(this.mCardType);
            } else if (Intrinsics.areEqual("CREDIT_CARD", payChannelOptions.getEmiType())) {
                ExtensionsKt.visible(this.mCardType);
                this.mCardType.setText(this.mView.getContext().getString(R.string.pg_credit_card));
            } else if (Intrinsics.areEqual("DEBIT_CARD", payChannelOptions.getEmiType())) {
                ExtensionsKt.visible(this.mCardType);
                this.mCardType.setText(this.mView.getContext().getString(R.string.pg_debit_card));
            } else {
                ExtensionsKt.gone(this.mCardType);
            }
            updateBankSelection(payChannelOptions.isSelected(), true ^ (payChannelOptions instanceof EmiBankListFragment.SearchOption), payChannelOptions.isSubvention());
        }
    }

    public MajorBankListAdapter(ArrayList<PayChannelOptions> mOptionItemList, HashMap<String, String> map, GridBankOptionClickListener gridBankOptionClickListener, boolean z10) {
        Intrinsics.checkNotNullParameter(mOptionItemList, "mOptionItemList");
        this.mOptionItemList = mOptionItemList;
        this.majorBankName = map;
        this.listener = gridBankOptionClickListener;
        this.forEmiBanks = z10;
        this.mSelectedPosition = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.mOptionItemList.size();
    }

    /* JADX INFO: renamed from: getLastSelectedPosition, reason: from getter */
    public final int getMSelectedPosition() {
        return this.mSelectedPosition;
    }

    public final void setLastSelectedPosition(int position) {
        this.mSelectedPosition = position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(MajorBankItemHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindView(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public MajorBankItemHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.top_bank_layout_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MajorBankItemHolder(this, viewInflate);
    }

    public /* synthetic */ MajorBankListAdapter(ArrayList arrayList, HashMap map, GridBankOptionClickListener gridBankOptionClickListener, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(arrayList, map, gridBankOptionClickListener, (i10 & 8) != 0 ? false : z10);
    }
}
