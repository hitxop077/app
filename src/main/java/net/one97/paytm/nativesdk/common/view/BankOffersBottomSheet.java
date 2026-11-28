package net.one97.paytm.nativesdk.common.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.model.lightWeightUnified.UnifiedOfferLightWeight;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView;
import net.one97.paytm.nativesdk.common.view.bankOffersNew.model.BankOffersListChildItem;
import net.one97.paytm.nativesdk.common.view.bankOffersNew.model.OfferDetails;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PostPaidTCBottomSheet;
import net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet;
import net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004#$%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/app/Dialog;", "dialog", "Landroid/view/View;", "composeView", "", "configureBankOffersSheetBehavior", "(Landroid/app/Dialog;Landroid/view/View;)V", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail;", "categoryOfferDetail", "Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/OfferDetails;", "getOfferDetailsFromCategoryList", "(Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail;)Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/OfferDetails;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/BankOffersListChildItem;", "Lkotlin/collections/ArrayList;", "bankOffersList", "Ljava/util/ArrayList;", "", "isSheetExpandedFlag", "Z", "Lkotlin/Function0;", "sheetExpander", "Lkotlin/jvm/functions/Function0;", "BankOffersAdapter", "BankOffersViewHolder", "BankOfferPgOverlayDealsAdapter", "BankOffers2ViewHolder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOffersBottomSheet extends p562sd.W7Cnq5 {
    public static final int $stable = 8;
    private final ArrayList<BankOffersListChildItem> bankOffersList = new ArrayList<>();
    private boolean isSheetExpandedFlag;
    private Function0<Unit> sheetExpander;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000eH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOfferPgOverlayDealsAdapter;", "Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffersAdapter;", "isHorizontalScroll", "", "function", "Lkotlin/Function0;", "", "<init>", "(ZLkotlin/jvm/functions/Function0;)V", "onCreateViewHolder", "Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffers2ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffersViewHolder;", "position", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BankOfferPgOverlayDealsAdapter extends BankOffersAdapter {
        public static final int $stable = 0;
        private final Function0<Unit> function;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankOfferPgOverlayDealsAdapter(boolean z10, Function0<Unit> function) {
            super(z10);
            Intrinsics.checkNotNullParameter(function, "function");
            this.function = function;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$0(BankOfferPgOverlayDealsAdapter bankOfferPgOverlayDealsAdapter, PaymentOffer paymentOffer, View view) {
            PGOverlay.PGOverlayCallback pGOverlayCallback = DirectPaymentBL.getInstance().getPGOverlayCallback();
            if (pGOverlayCallback != null) {
                pGOverlayCallback.onExpandBottomSheet();
            }
            for (String str : SDKConstants.TAGARRAY_INSTRUMENT_FRAG) {
                Context context = bankOfferPgOverlayDealsAdapter.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                Fragment fragmentIQPti = ((AppCompatActivity) context).getSupportFragmentManager().iQPti(str);
                if ((fragmentIQPti instanceof BaseInstrumentSheet) && ((BaseInstrumentSheet) fragmentIQPti).isAutoSelectPaymentInstrument(paymentOffer)) {
                    DirectPaymentBL.getInstance().setPgDealsOverlayFlowOfferSelected(paymentOffer);
                }
                bankOfferPgOverlayDealsAdapter.function.invoke();
            }
        }

        @Override // net.one97.paytm.nativesdk.common.view.BankOffersBottomSheet.BankOffersAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(BankOffersViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onBindViewHolder(holder, position);
            ArrayList<PaymentOffer> arrayList = this.paymentOffers;
            if (arrayList == null) {
                return;
            }
            PaymentOffer paymentOffer = arrayList.get(position);
            Intrinsics.checkNotNullExpressionValue(paymentOffer, "get(...)");
            final PaymentOffer paymentOffer2 = paymentOffer;
            if (getIsHorizontalScroll() || !(holder instanceof BankOffers2ViewHolder)) {
                return;
            }
            BankOffers2ViewHolder bankOffers2ViewHolder = (BankOffers2ViewHolder) holder;
            bankOffers2ViewHolder.tvApply.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.view.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BankOffersBottomSheet.BankOfferPgOverlayDealsAdapter.onBindViewHolder$lambda$0(this.njNibPNp, paymentOffer2, view);
                }
            });
            PaymentOffer pgDealsOverlayFlowOfferSelected = DirectPaymentBL.getInstance().getPgDealsOverlayFlowOfferSelected();
            if (pgDealsOverlayFlowOfferSelected == null || !Intrinsics.areEqual(pgDealsOverlayFlowOfferSelected, paymentOffer2)) {
                bankOffers2ViewHolder.tvApply.setText(R.string.pg_native_deals_select);
                bankOffers2ViewHolder.tvApply.setBackground(epklhjf.MY3jR.aXYSYCVY(getContext(), R.drawable.oval_blue_selectable));
                bankOffers2ViewHolder.tvApply.setTextColor(SafeColors.color(getContext(), Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            } else {
                bankOffers2ViewHolder.tvApply.setText(R.string.pg_native_deals_selected);
                bankOffers2ViewHolder.tvApply.setBackground(null);
                bankOffers2ViewHolder.tvApply.setTextColor(SafeColors.color(getContext(), Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong));
            }
            TextView textView = holder.tvOfferTerms;
            textView.setPaintFlags(textView.getPaintFlags() | 8);
        }

        @Override // net.one97.paytm.nativesdk.common.view.BankOffersBottomSheet.BankOffersAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public BankOffers2ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            int i10;
            Intrinsics.checkNotNullParameter(parent, "parent");
            setContext(parent.getContext());
            if (getIsHorizontalScroll()) {
                i10 = R.layout.layout_bank_offer_card_item;
            } else {
                i10 = R.layout.item_bank_offer2;
            }
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i10, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new BankOffers2ViewHolder(viewInflate);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffers2ViewHolder;", "Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffersViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "tvApply", "Landroid/widget/TextView;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BankOffers2ViewHolder extends BankOffersViewHolder {
        public static final int $stable = 8;
        public final TextView tvApply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankOffers2ViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.tv_apply);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvApply = (TextView) viewFindViewById;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0004\u0010\u0019R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001c8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0018¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffersAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffersViewHolder;", "", "isHorizontalScroll", "<init>", "(Z)V", "", "link", "", "openTermsAndConditionBottomSheet", "(Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffersViewHolder;", "holder", "position", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffersViewHolder;I)V", "getItemCount", "()I", "Z", "()Z", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;", "Lkotlin/collections/ArrayList;", "paymentOffers", "Ljava/util/ArrayList;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "eventSentOnce", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class BankOffersAdapter extends RecyclerView.GU39Hcg {
        public static final int $stable = 8;
        protected Context context;
        private boolean eventSentOnce;
        private final boolean isHorizontalScroll;
        protected ArrayList<PaymentOffer> paymentOffers;

        public BankOffersAdapter(boolean z10) {
            this.isHorizontalScroll = z10;
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            Body body = cjPayMethodResponse != null ? cjPayMethodResponse.getBody() : null;
            if (body != null) {
                this.paymentOffers = OfferPromoUtils.getFilteredOffer(body.getPaymentOffers());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$0(BankOffersAdapter bankOffersAdapter, PaymentOffer paymentOffer, View view) {
            bankOffersAdapter.openTermsAndConditionBottomSheet(paymentOffer.getTermsUrl());
        }

        private final void openTermsAndConditionBottomSheet(String link) {
            try {
                PostPaidTCBottomSheet postPaidTCBottomSheet = PostPaidTCBottomSheet.getInstance(link, true);
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                androidx.fragment.app.UvR31Td uvR31TdRtsRj = ((AppCompatActivity) context).getSupportFragmentManager().rtsRj();
                Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
                uvR31TdRtsRj.oZ7qYn("tAndCSheet");
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                if (((AppCompatActivity) context2).getSupportFragmentManager().ixFdeR()) {
                    return;
                }
                postPaidTCBottomSheet.show(uvR31TdRtsRj, (String) null);
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_TNC_LOADED, link));
                }
            } catch (IllegalStateException | NullPointerException unused) {
            }
        }

        public final Context getContext() {
            Context context = this.context;
            if (context != null) {
                return context;
            }
            Intrinsics.throwUninitializedPropertyAccessException("context");
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            ArrayList<PaymentOffer> arrayList = this.paymentOffers;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        /* JADX INFO: renamed from: isHorizontalScroll, reason: from getter */
        public final boolean getIsHorizontalScroll() {
            return this.isHorizontalScroll;
        }

        public final void setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(BankOffersViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            ArrayList<PaymentOffer> arrayList = this.paymentOffers;
            if (arrayList == null) {
                return;
            }
            PaymentOffer paymentOffer = arrayList.get(position);
            Intrinsics.checkNotNullExpressionValue(paymentOffer, "get(...)");
            final PaymentOffer paymentOffer2 = paymentOffer;
            if (this.isHorizontalScroll) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setStroke(2, SafeColors.color(getContext(), Kc.AAnYcst.borderOffset2Strong, R.color.pg_border_offset2_strong));
                gradientDrawable.setCornerRadius(getContext().getResources().getDimension(R.dimen.dimen_12dp));
                gradientDrawable.setColor(SafeColors.color(getContext(), Kc.AAnYcst.surface2, R.color.pg_surface_2));
                holder.itemView.setBackground(gradientDrawable);
            }
            holder.tvOfferTitle.setText(paymentOffer2.getOffer().getTitleRegional());
            holder.tvOfferInfo.setText(paymentOffer2.getOffer().getTextRegional());
            if (!this.isHorizontalScroll && !TextUtils.isEmpty(paymentOffer2.getTermTitle())) {
                holder.tvOfferTerms.setText(paymentOffer2.getTermTitle());
            }
            if (SDKUtility.isAppInvokeFlow() && !this.eventSentOnce) {
                this.eventSentOnce = true;
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_ALL_OFFER_DISPLAY, ""));
            }
            if (!TextUtils.isEmpty(paymentOffer2.getTermsUrl())) {
                holder.tvOfferTerms.setVisibility(0);
            }
            holder.tvOfferTerms.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.view.GU39Hcg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BankOffersBottomSheet.BankOffersAdapter.onBindViewHolder$lambda$0(this.njNibPNp, paymentOffer2, view);
                }
            });
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = holder.ivBankLogo.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), paymentOffer2.getOffer().getIcon(), null, 2, null), holder.ivBankLogo, null, 2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public BankOffersViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            setContext(parent.getContext());
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.isHorizontalScroll ? R.layout.layout_bank_offer_card_item : R.layout.item_bank_offer, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new BankOffersViewHolder(viewInflate);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/BankOffersBottomSheet$BankOffersViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/OfferDetails;", SDKConstants.KEY_OFFER_DETAILS, "", "onBind", "(Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/OfferDetails;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "setTncClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/widget/TextView;", "tvOfferTitle", "Landroid/widget/TextView;", "tvOfferInfo", "tvOfferTerms", "Landroid/widget/ImageView;", "ivBankLogo", "Landroid/widget/ImageView;", "", "eventSentOnce", "Z", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class BankOffersViewHolder extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private boolean eventSentOnce;
        public final ImageView ivBankLogo;
        public final TextView tvOfferInfo;
        public final TextView tvOfferTerms;
        public final TextView tvOfferTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankOffersViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.tv_offerTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvOfferTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.tv_offerInfo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvOfferInfo = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.tv_offerTerms);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvOfferTerms = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.iv_bankLogo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.ivBankLogo = (ImageView) viewFindViewById4;
        }

        public void onBind(OfferDetails offerDetails) {
            Intrinsics.checkNotNullParameter(offerDetails, "offerDetails");
            this.tvOfferTitle.setText(offerDetails.getBenefitText());
            this.tvOfferInfo.setText(offerDetails.getOfferDescription());
            if (!TextUtils.isEmpty(offerDetails.getOfferTncTitle())) {
                this.tvOfferTerms.setText(offerDetails.getOfferTncTitle());
            }
            if (SDKUtility.isAppInvokeFlow() && !this.eventSentOnce) {
                this.eventSentOnce = true;
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_ALL_OFFER_DISPLAY, ""));
            }
            if (!TextUtils.isEmpty(offerDetails.getOfferTncUrl())) {
                this.tvOfferTerms.setVisibility(0);
            }
            com.bumptech.glide.RFQ3AA8.oyaOvpOs(this.ivBankLogo.getContext()).qLLw0g(offerDetails.getBankLogo()).oZuW0(this.ivBankLogo);
        }

        public final void setTncClickListener(View.OnClickListener onClickListener) {
            this.tvOfferTerms.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureBankOffersSheetBehavior(Dialog dialog, final View composeView) {
        ViewGroup.LayoutParams layoutParams;
        final View viewFindViewById = dialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if ((viewFindViewById == null && (viewFindViewById = dialog.findViewById(R.id.design_bottom_sheet)) == null) || (layoutParams = viewFindViewById.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -1;
        viewFindViewById.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = composeView.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
        }
        layoutParams2.height = -1;
        layoutParams2.width = -1;
        composeView.setLayoutParams(layoutParams2);
        final int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (composeView.getResources().getDisplayMetrics().heightPixels * 0.7f), 1);
        viewFindViewById.post(new Runnable() { // from class: net.one97.paytm.nativesdk.common.view.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                BankOffersBottomSheet.configureBankOffersSheetBehavior$lambda$5(viewFindViewById, iCoerceAtLeast, this, composeView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureBankOffersSheetBehavior$lambda$5(View view, int i10, final BankOffersBottomSheet bankOffersBottomSheet, View view2) {
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setDraggable(true);
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setSkipCollapsed(false);
        bottomSheetBehaviorFrom.setFitToContents(false);
        bottomSheetBehaviorFrom.setPeekHeight(i10);
        bottomSheetBehaviorFrom.setState(4);
        bankOffersBottomSheet.sheetExpander = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankOffersBottomSheet.configureBankOffersSheetBehavior$lambda$5$lambda$4(bottomSheetBehaviorFrom);
            }
        };
        bottomSheetBehaviorFrom.addBottomSheetCallback(new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.paytm.nativesdk.common.view.BankOffersBottomSheet$configureBankOffersSheetBehavior$1$2
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                this.this$0.isSheetExpandedFlag = newState == 3;
            }
        });
        Object parent = view.getParent();
        View view3 = parent instanceof View ? (View) parent : null;
        if (view3 != null) {
            view3.requestLayout();
        }
        view2.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureBankOffersSheetBehavior$lambda$5$lambda$4(BottomSheetBehavior bottomSheetBehavior) {
        bottomSheetBehavior.setState(3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDialog$lambda$1(BankOffersBottomSheet bankOffersBottomSheet) {
        Function0<Unit> function0 = bankOffersBottomSheet.sheetExpander;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDialog$lambda$2(BankOffersBottomSheet bankOffersBottomSheet) {
        bankOffersBottomSheet.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails offerDetails;
        List<UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail> bankOfferDetails;
        OfferDetails offerDetailsFromCategoryList;
        super.onCreate(savedInstanceState);
        this.bankOffersList.clear();
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (ExtensionsKt.isValid(cjPayMethodResponse)) {
            Intrinsics.checkNotNull(cjPayMethodResponse);
            if (cjPayMethodResponse.getBody().getUnifiedOffers() == null) {
                return;
            }
            ArrayList<UnifiedOfferLightWeight> unifiedOffers = cjPayMethodResponse.getBody().getUnifiedOffers();
            Intrinsics.checkNotNull(unifiedOffers);
            Iterator<UnifiedOfferLightWeight> it2 = unifiedOffers.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                UnifiedOfferLightWeight next = it2.next();
                if (next != null && next.getCategoryOfferDetails() != null && !TextUtils.isEmpty(next.getCategoryTitle())) {
                    String categoryTitle = next.getCategoryTitle();
                    Intrinsics.checkNotNull(categoryTitle);
                    ArrayList arrayList = new ArrayList();
                    List<UnifiedOfferLightWeight.CategoryOfferDetail> categoryOfferDetails = next.getCategoryOfferDetails();
                    Intrinsics.checkNotNull(categoryOfferDetails);
                    for (UnifiedOfferLightWeight.CategoryOfferDetail categoryOfferDetail : categoryOfferDetails) {
                        if (categoryOfferDetail != null && (offerDetails = categoryOfferDetail.getOfferDetails()) != null && (bankOfferDetails = offerDetails.getBankOfferDetails()) != null && !bankOfferDetails.isEmpty() && (offerDetailsFromCategoryList = getOfferDetailsFromCategoryList(categoryOfferDetail)) != null) {
                            arrayList.add(offerDetailsFromCategoryList);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        this.bankOffersList.add(new BankOffersListChildItem(categoryTitle, arrayList));
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(final Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        ArrayList arrayList = new ArrayList(this.bankOffersList);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final View viewCreateBankOffersView = AndOfferComposeView.createBankOffersView(contextRequireContext, arrayList, new Function0() { // from class: net.one97.paytm.nativesdk.common.view.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.njNibPNp.isSheetExpandedFlag);
            }
        }, new Function0() { // from class: net.one97.paytm.nativesdk.common.view.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankOffersBottomSheet.setupDialog$lambda$1(this.njNibPNp);
            }
        }, new Function0() { // from class: net.one97.paytm.nativesdk.common.view.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankOffersBottomSheet.setupDialog$lambda$2(this.njNibPNp);
            }
        });
        dialog.setContentView(viewCreateBankOffersView);
        Object parent = viewCreateBankOffersView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.setBackgroundResource(R.drawable.native_top_round_corner);
        }
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.nativesdk.common.view.N1vNRFSd
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.eszJ2B0a.configureBankOffersSheetBehavior(dialog, viewCreateBankOffersView);
            }
        });
    }

    public final OfferDetails getOfferDetailsFromCategoryList(UnifiedOfferLightWeight.CategoryOfferDetail categoryOfferDetail) {
        UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails offerDetails;
        List<UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.EmiOfferDetail> emiOfferDetails;
        PaymentOffer paymentOffer;
        PaymentOffer paymentOffer2;
        OfferDetails offerDetails2 = null;
        if (categoryOfferDetail == null || (offerDetails = categoryOfferDetail.getOfferDetails()) == null) {
            return null;
        }
        String payMethod = categoryOfferDetail.getPayMethod();
        if (StringsKt.equals("EMI", payMethod, true) || StringsKt.equals(SDKConstants.EMI_DC, payMethod, true) || StringsKt.equals(aOrlEQzSQza.DFdnIFgpciyWjk, payMethod, true)) {
            List<UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail> bankOfferDetails = offerDetails.getBankOfferDetails();
            if ((bankOfferDetails == null || bankOfferDetails.isEmpty()) && (emiOfferDetails = offerDetails.getEmiOfferDetails()) != null && !emiOfferDetails.isEmpty()) {
                if (emiOfferDetails.size() == 1) {
                    UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.EmiOfferDetail emiOfferDetail = emiOfferDetails.get(0);
                    if (emiOfferDetail == null) {
                        return null;
                    }
                    offerDetails2 = new OfferDetails(OfferPromoUtils.constructTitleOfEmiOffer(emiOfferDetail, categoryOfferDetail.getBankName(), getContext()), categoryOfferDetail.getBankLogo(), emiOfferDetail.getOfferDescription(), emiOfferDetail.getTnc(), getString(R.string.pg_offer_t_n_c), null, 32, null);
                } else if (emiOfferDetails.size() > 1) {
                    OfferDetails offerDetails3 = new OfferDetails(getString(R.string.pg_benefit_text_offer_title_builder, categoryOfferDetail.getBenefitText(), categoryOfferDetail.getBankName()), categoryOfferDetail.getBankLogo(), getString(R.string.pg_multi_offer_offer_count, String.valueOf(bankOfferDetails != null ? bankOfferDetails.size() : 0)), null, null, null);
                    ArrayList arrayList = new ArrayList();
                    for (UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.EmiOfferDetail emiOfferDetail2 : emiOfferDetails) {
                        if (emiOfferDetail2 != null && (paymentOffer = OfferPromoUtils.getPaymentOffer(emiOfferDetail2, "", categoryOfferDetail.getBankName(), "", getContext())) != null) {
                            arrayList.add(paymentOffer);
                        }
                    }
                    offerDetails3.setAdditionalBankOffers(arrayList);
                    offerDetails2 = offerDetails3;
                }
            }
            if (offerDetails2 != null) {
                return offerDetails2;
            }
        }
        List<UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail> bankOfferDetails2 = offerDetails.getBankOfferDetails();
        if (bankOfferDetails2 != null && !bankOfferDetails2.isEmpty()) {
            if (bankOfferDetails2.size() == 1) {
                UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail bankOfferDetail = bankOfferDetails2.get(0);
                if (bankOfferDetail != null) {
                    return new OfferDetails(bankOfferDetail.getOfferTitle(), categoryOfferDetail.getBankLogo(), bankOfferDetail.getOfferDescription(), bankOfferDetail.getTnc(), getString(R.string.pg_offer_t_n_c), null, 32, null);
                }
            } else if (bankOfferDetails2.size() > 1) {
                OfferDetails offerDetails4 = new OfferDetails(getString(R.string.pg_benefit_text_offer_title_builder, categoryOfferDetail.getBenefitText(), categoryOfferDetail.getBankName()), categoryOfferDetail.getBankLogo(), getString(R.string.pg_multi_offer_offer_count, String.valueOf(bankOfferDetails2.size())), null, null, null);
                ArrayList arrayList2 = new ArrayList();
                for (UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail bankOfferDetail2 : bankOfferDetails2) {
                    if (bankOfferDetail2 != null && (paymentOffer2 = OfferPromoUtils.getPaymentOffer(bankOfferDetail2, categoryOfferDetail.getBankLogo(), getString(R.string.pg_offer_t_n_c))) != null) {
                        arrayList2.add(paymentOffer2);
                    }
                }
                offerDetails4.setAdditionalBankOffers(arrayList2);
                return offerDetails4;
            }
        }
        return offerDetails2;
    }
}
