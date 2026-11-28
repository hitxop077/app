package net.one97.paytm.nativesdk.orflow.promo.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.VhGratificationItemBinding;
import net.one97.paytm.nativesdk.databinding.VhPromoItemBinding;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.promo.model.Gratification;
import net.one97.paytm.nativesdk.orflow.promo.model.Offer;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoListItem;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u001e\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/content/Context;", "mContext", "", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoListItem;", "mItemList", "Lnet/one97/paytm/nativesdk/widget/OnDelayClickListener;", "onClickListener", "<init>", "(Landroid/content/Context;Ljava/util/List;Lnet/one97/paytm/nativesdk/widget/OnDelayClickListener;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "Landroid/content/Context;", "Ljava/util/List;", "Lnet/one97/paytm/nativesdk/widget/OnDelayClickListener;", "Lnet/one97/paytm/nativesdk/databinding/VhPromoItemBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/VhPromoItemBinding;", "PromoItemViewHolder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoListAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private VhPromoItemBinding binding;
    private final Context mContext;
    private final List<PromoListItem> mItemList;
    private final OnDelayClickListener onClickListener;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoListAdapter$PromoItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/paytm/nativesdk/databinding/VhPromoItemBinding;", "mView", "<init>", "(Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoListAdapter;Lnet/one97/paytm/nativesdk/databinding/VhPromoItemBinding;)V", "", "populateView", "()V", "Lnet/one97/paytm/nativesdk/databinding/VhPromoItemBinding;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class PromoItemViewHolder extends RecyclerView.GMtmhHQ {
        private final VhPromoItemBinding mView;
        final /* synthetic */ PromoListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PromoItemViewHolder(PromoListAdapter promoListAdapter, VhPromoItemBinding mView) {
            super(mView.getRoot());
            Intrinsics.checkNotNullParameter(mView, "mView");
            this.this$0 = promoListAdapter;
            this.mView = mView;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
        public final void populateView() {
            List<Gratification> gratifications;
            Offer offer;
            Offer offer2;
            List list = this.this$0.mItemList;
            PromoListItem promoListItem = list != null ? (PromoListItem) list.get(getAdapterPosition()) : null;
            if (((promoListItem == null || (offer2 = promoListItem.getOffer()) == null) ? null : offer2.getTitle()) == null) {
                this.mView.tvOfferTitle.setVisibility(4);
                this.mView.tvOfferTitle.setText("");
            } else {
                TextView textView = this.mView.tvOfferTitle;
                Offer offer3 = promoListItem.getOffer();
                textView.setText(offer3 != null ? offer3.getTitle() : null);
                this.mView.tvOfferTitle.setVisibility(0);
            }
            if (((promoListItem == null || (offer = promoListItem.getOffer()) == null) ? null : offer.getIcon()) != null) {
                Offer offer4 = promoListItem.getOffer();
                Intrinsics.checkNotNull(offer4);
                String icon = offer4.getIcon();
                Intrinsics.checkNotNull(icon);
                if (icon.length() == 0) {
                    this.mView.ivOfferIcon.setVisibility(4);
                } else {
                    this.mView.ivOfferIcon.setVisibility(0);
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.this$0.mContext);
                    Offer offer5 = promoListItem.getOffer();
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, offer5 != null ? offer5.getIcon() : null, null, 2, null), this.mView.ivOfferIcon, null, 2, null);
                }
            } else {
                this.mView.ivOfferIcon.setVisibility(4);
            }
            this.mView.tvOfferText.setText(promoListItem != null ? promoListItem.getOfferText() : null);
            if (TextUtils.isEmpty(promoListItem != null ? promoListItem.getCode() : null)) {
                this.mView.tvOfferCode.setVisibility(4);
            } else {
                this.mView.tvOfferCode.setText(promoListItem != null ? promoListItem.getCode() : null);
                this.mView.tvOfferCode.setVisibility(0);
            }
            if (promoListItem != null) {
                promoListItem.getCode();
            }
            if (TextUtils.isEmpty(promoListItem != null ? promoListItem.getPromoErrorMsg() : null)) {
                this.mView.tvErrorMsg.setVisibility(8);
            } else {
                this.mView.tvErrorMsg.setVisibility(0);
                this.mView.tvErrorMsg.setText(promoListItem != null ? promoListItem.getPromoErrorMsg() : null);
            }
            this.mView.llGratification.setVisibility(4);
            LinearLayout linearLayout = this.mView.llGratification;
            Utility utility = Utility.INSTANCE;
            Context context = this.this$0.mContext;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            linearLayout.setPadding(0, 0, 0, ((int) utility.getDensity((Activity) context)) * 13);
            this.mView.llGratification.removeAllViews();
            if (promoListItem != null && (gratifications = promoListItem.getGratifications()) != null) {
                if (gratifications.size() <= 1) {
                    gratifications = null;
                }
                if (gratifications != null) {
                    PromoListAdapter promoListAdapter = this.this$0;
                    this.mView.llGratification.setVisibility(0);
                    LinearLayout linearLayout2 = this.mView.llGratification;
                    Context context2 = promoListAdapter.mContext;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    int density = ((int) utility.getDensity((Activity) context2)) * 7;
                    Context context3 = promoListAdapter.mContext;
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                    linearLayout2.setPadding(0, density, 0, (int) (13 * utility.getDensity((Activity) context3)));
                    Iterator<Gratification> it2 = gratifications.iterator();
                    while (it2.hasNext()) {
                        Gratification next = it2.next();
                        VhGratificationItemBinding vhGratificationItemBindingBind = VhGratificationItemBinding.bind(SdkThemeUtils.inflateSafely(promoListAdapter.mContext, R.layout.vh_gratification_item, this.mView.llGratification, false));
                        vhGratificationItemBindingBind.tvGratificationTitle.setText(next != null ? next.getTitle() : null);
                        vhGratificationItemBindingBind.tvGratificationMsg.setText(next != null ? next.getText() : null);
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(promoListAdapter.mContext), next != null ? next.getIcon() : null, null, 2, null), vhGratificationItemBindingBind.ivGratificationIcon, null, 2, null);
                        this.mView.llGratification.addView(vhGratificationItemBindingBind.getRoot());
                    }
                }
            }
            this.mView.tvApplyOffer.setTag(Integer.valueOf(getAdapterPosition()));
            this.mView.tvApplyOffer.setOnClickListener(this.this$0.onClickListener);
            this.mView.llOfferDetails.setTag(Integer.valueOf(getAdapterPosition()));
            this.mView.llOfferDetails.setOnClickListener(this.this$0.onClickListener);
            int adapterPosition = getAdapterPosition();
            List list2 = this.this$0.mItemList;
            Intrinsics.checkNotNull(list2);
            if (adapterPosition == list2.size() - 1) {
                this.mView.bottomSeparator.setVisibility(4);
            } else {
                this.mView.bottomSeparator.setVisibility(0);
            }
        }
    }

    public PromoListAdapter(Context mContext, List<PromoListItem> list, OnDelayClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.mContext = mContext;
        this.mItemList = list;
        this.onClickListener = onClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<PromoListItem> list = this.mItemList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((PromoItemViewHolder) holder).populateView();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.binding = VhPromoItemBinding.bind(SdkThemeUtils.inflateSafely(context, R.layout.vh_promo_item, parent, false));
        VhPromoItemBinding vhPromoItemBinding = this.binding;
        if (vhPromoItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vhPromoItemBinding = null;
        }
        return new PromoItemViewHolder(this, vhPromoItemBinding);
    }
}
