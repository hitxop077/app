package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.v2.CJRProductAttributes;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.PGMetaData;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 b2\u00020\u0001:\u0001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u001d\u0010\u0018\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u001d\u0010\u001c\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u0019R\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u00109\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104R\u0018\u0010;\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00104R\u0018\u0010=\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00104R\u0018\u0010?\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00104R\u0018\u0010A\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010,R\u0018\u0010C\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00104R\u0018\u0010E\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010(R\u0018\u0010G\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010,R\u0018\u0010I\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00104R\u0018\u0010K\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00104R\u0018\u0010M\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00104R\u0018\u0010O\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010,R\u0018\u0010Q\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00104R\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010]\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u00104R\u0018\u0010_\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u00104R\u0018\u0010a\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010X¨\u0006d"}, d2 = {"Lnet/one97/paytm/recharge/common/utils/SFMiYa;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "zECWbFJ", "awwDYus", "", "Lnet/one97/paytm/common/entity/shopping/CJRCartProduct;", "cart", "ncaY0ovd", "(Ljava/util/List;)V", "zQo6G", "items", "kizXFy", "nZA6mbkU", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "njNibPNp", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "oXxpXY", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "oBgel", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;)V", "rechargeCart", "Landroid/widget/ImageView;", "vo5p9AUA", "Landroid/widget/ImageView;", p497q7.SFMiYa.UTILITY_KEY_OPERATOR_IMAGE, "Landroidx/constraintlayout/widget/Group;", "gmzPK", "Landroidx/constraintlayout/widget/Group;", "group_insurance", "zYD7SXW6", "group_coupons_count", "xINpNt2d", "group_other_items", "Landroid/widget/TextView;", "fdmP9GD", "Landroid/widget/TextView;", "title", "vskcqLTQ", "subTitle", "pz7TsV", "total_payment", "dNE3s", "subTotalAmount", "i2VlO", "conv_fee_desc", "zigsCJW", "conv_fees", "ca3iT", "group_conv_fee_sub_total", "bBHqyf", "conv_fee_disclaimer", "xnFvJEz", "cross", "cOkM2", "group_promocode", "sRtu3PUY", "promo_title", "ytgMq", "promo_details", "lw3QOa", "total_insurance_price", "qLTwSRg", "group_conv_fee_detail", "kEFka3", "what_is_conv_fees", "Landroidx/core/widget/NestedScrollView;", "nhkrxQ", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroidx/recyclerview/widget/RecyclerView;", "gzG2nSGx", "Landroidx/recyclerview/widget/RecyclerView;", "conv_fee_types", "aunfN", "coupons_items", "lxTJQA", "total_coupons", "c7YX1WU9", "total_coupons_price", "unpHX", "payment_details_view", "jac3rpKK", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SFMiYa extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public RecyclerView coupons_items;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView conv_fee_disclaimer;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public TextView total_coupons_price;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public Group group_promocode;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Group group_conv_fee_sub_total;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView subTotalAmount;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Group group_insurance;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public RecyclerView conv_fee_types;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView conv_fee_desc;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView what_is_conv_fees;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView total_insurance_price;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public TextView total_coupons;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public NestedScrollView nestedScrollView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public CJRRechargeCart rechargeCart;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView total_payment;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Group group_conv_fee_detail;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView promo_title;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public RecyclerView payment_details_view;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ImageView operator_image;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView subTitle;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Group group_other_items;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ImageView cross;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView promo_details;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Group group_coupons_count;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView conv_fees;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GU39Hcg {
        public final /* synthetic */ List vo5p9AUA;

        public AAnYcst(List list) {
            this.vo5p9AUA = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.vo5p9AUA.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(Cl.RFQ3AA8 holder, int i10) {
            Resources resources;
            Intrinsics.checkNotNullParameter(holder, "holder");
            PGMetaData pGMetaData = (PGMetaData) this.vo5p9AUA.get(i10);
            holder.sMxPLer().setText(pGMetaData.getDisplayValue());
            if (StringsKt.equals(pGMetaData.getType(), "percentage", true)) {
                String value = pGMetaData.getValue();
                holder.bsO5Vo().setText(value + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
                return;
            }
            if (!StringsKt.equals(pGMetaData.getType(), "amount", true)) {
                holder.bsO5Vo().setText(pGMetaData.getValue());
                return;
            }
            TextView textViewBsO5Vo = holder.bsO5Vo();
            Context context = SFMiYa.this.getContext();
            textViewBsO5Vo.setText((context == null || (resources = context.getResources()) == null) ? null : resources.getString(net.one97.paytm.recharge.Gyx10a.price_container_re, pGMetaData.getValue()));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public Cl.RFQ3AA8 onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(SFMiYa.this.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.payment_detail_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            Context contextRequireContext = SFMiYa.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return new Cl.RFQ3AA8(viewInflate, contextRequireContext);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.recharge.common.utils.SFMiYa$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.google.android.material.bottomsheet.RFQ3AA8 eszJ2B0a(CJRRechargeCart rechargeCart) {
            Intrinsics.checkNotNullParameter(rechargeCart, "rechargeCart");
            SFMiYa sFMiYa = new SFMiYa();
            Bundle bundle = new Bundle();
            bundle.putSerializable(p497q7.SFMiYa.CART_ITEM, rechargeCart);
            sFMiYa.setArguments(bundle);
            return sFMiYa;
        }

        public Companion() {
        }
    }

    public static final void eKMa02P(SFMiYa sFMiYa, View view) {
        if (sFMiYa.getContext() == null) {
            return;
        }
        RecyclerView recyclerView = sFMiYa.coupons_items;
        if (recyclerView == null || recyclerView.getVisibility() != 0) {
            RecyclerView recyclerView2 = sFMiYa.coupons_items;
            if (recyclerView2 != null) {
                ExtensionsKt.qLLw0g(recyclerView2);
            }
            TextView textView = sFMiYa.total_coupons;
            Intrinsics.checkNotNull(textView);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(sFMiYa.requireContext(), net.one97.paytm.recharge.Bv3FS.chevron_up_dark), (Drawable) null);
            return;
        }
        RecyclerView recyclerView3 = sFMiYa.coupons_items;
        Intrinsics.checkNotNull(recyclerView3);
        ExtensionsKt.eszJ2B0a(recyclerView3);
        TextView textView2 = sFMiYa.total_coupons;
        Intrinsics.checkNotNull(textView2);
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(sFMiYa.requireContext(), net.one97.paytm.recharge.Bv3FS.chevron_down_dark), (Drawable) null);
    }

    public static final void tGEOvI2(SFMiYa sFMiYa, View view) {
        sFMiYa.dismiss();
    }

    public static final void yhZm6(SFMiYa sFMiYa, View view) {
        NestedScrollView nestedScrollView = sFMiYa.nestedScrollView;
        if (nestedScrollView != null) {
            nestedScrollView.rJCQt16(130);
        }
    }

    public final void awwDYus() {
        String promoCode = oXxpXY().getCart().getCartItems().get(0).getPromoCode();
        if (promoCode == null || StringsKt.isBlank(promoCode)) {
            return;
        }
        Group group = this.group_promocode;
        if (group != null) {
            ExtensionsKt.qLLw0g(group);
        }
        TextView textView = this.promo_title;
        if (textView != null) {
            textView.setText(promoCode);
        }
        TextView textView2 = this.promo_details;
        if (textView2 != null) {
            textView2.setText(oXxpXY().getCart().getCartItems().get(0).getPromoText());
        }
    }

    public final void kizXFy(List items) {
        RecyclerView recyclerView = this.coupons_items;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        Integer numValueOf = Integer.valueOf(items.size());
        Unit unit = null;
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            TextView textView = this.total_coupons;
            if (textView != null) {
                textView.setText(getResources().getString(net.one97.paytm.recharge.Gyx10a.deals_selected, String.valueOf(iIntValue)));
            }
            Resources resources = getResources();
            int i10 = net.one97.paytm.recharge.Gyx10a.price_container_re;
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            Iterator it2 = items.iterator();
            double d10 = 0.0d;
            while (it2.hasNext()) {
                String price = ((CJRCartProduct) it2.next()).getPrice();
                Intrinsics.checkNotNullExpressionValue(price, "getPrice(...)");
                d10 += Double.parseDouble(price);
            }
            String string = resources.getString(i10, aAnYcst.uYRSwDm(String.valueOf(d10)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (Intrinsics.areEqual(string, "0")) {
                TextView textView2 = this.total_coupons_price;
                if (textView2 != null) {
                    textView2.setText(getResources().getString(net.one97.paytm.recharge.Gyx10a.free));
                }
            } else {
                TextView textView3 = this.total_coupons_price;
                if (textView3 != null) {
                    textView3.setText(string);
                }
            }
            Group group = this.group_coupons_count;
            if (group != null) {
                ExtensionsKt.qLLw0g(group);
            }
            TextView textView4 = this.total_coupons;
            if (textView4 != null) {
                textView4.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.recharge.common.utils.VVpVRy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SFMiYa.eKMa02P(this.njNibPNp, view);
                    }
                });
            }
            Context context = getContext();
            if (context != null) {
                RecyclerView recyclerView2 = this.coupons_items;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(new Cl.LNd998w(items, context, Cl.W7Cnq5.COUPONS));
                }
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        Group group2 = this.group_coupons_count;
        if (group2 != null) {
            ExtensionsKt.eszJ2B0a(group2);
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void nZA6mbkU(List items) {
        Context context;
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = this.payment_details_view;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        Integer numValueOf = Integer.valueOf(items.size());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null || (context = getContext()) == null || (recyclerView = this.payment_details_view) == null) {
            return;
        }
        recyclerView.setAdapter(new Cl.LNd998w(items, context, Cl.W7Cnq5.RECHARGE_ITEMS));
    }

    public final void ncaY0ovd(List cart) {
        Resources resources;
        String string = null;
        if ((cart.size() > 0 ? cart : null) != null) {
            Group group = this.group_insurance;
            if (group != null) {
                ExtensionsKt.qLLw0g(group);
            }
            Iterator it2 = cart.iterator();
            double d10 = 0.0d;
            while (it2.hasNext()) {
                String price = ((CJRCartProduct) it2.next()).getPrice();
                Intrinsics.checkNotNullExpressionValue(price, "getPrice(...)");
                d10 += Double.parseDouble(price);
            }
            TextView textView = this.total_insurance_price;
            if (textView != null) {
                Context context = getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    string = resources.getString(net.one97.paytm.recharge.Gyx10a.price_container_re, p481pm.AAnYcst.eszJ2B0a.uYRSwDm(String.valueOf(d10)));
                }
                textView.setText(string);
            }
        }
    }

    public final void oBgel(CJRRechargeCart cJRRechargeCart) {
        Intrinsics.checkNotNullParameter(cJRRechargeCart, "<set-?>");
        this.rechargeCart = cJRRechargeCart;
    }

    public final CJRRechargeCart oXxpXY() {
        CJRRechargeCart cJRRechargeCart = this.rechargeCart;
        if (cJRRechargeCart != null) {
            return cJRRechargeCart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rechargeCart");
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(p497q7.SFMiYa.CART_ITEM) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.common.entity.CJRRechargeCart");
        oBgel((CJRRechargeCart) serializable);
        setStyle(0, net.one97.paytm.recharge.NUIvmoc.CustomBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return getLayoutInflater().inflate(net.one97.paytm.recharge.SFMiYa.recharge_conv_detail_sheet, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        zECWbFJ();
    }

    public final void zECWbFJ() {
        Group group;
        Resources resources;
        String string;
        String string2;
        Resources resources2;
        String string3;
        String aggregatePGConvFee;
        Resources resources3;
        String string4;
        Resources resources4;
        String string5;
        Resources resources5;
        String string6;
        String finalPrice;
        ArrayList<CJRCartProduct> cartItems;
        CJRCartProduct cJRCartProduct;
        Map<String, String> configurationList;
        String string7;
        CJRProductAttributes cJRProductAttributes;
        CJRProductAttributes cJRProductAttributes2;
        Group group2;
        ImageView imageView;
        Context applicationContext = CJRRechargeUtilities.INSTANCE.getApplicationContext();
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        HashMap mapPXVfQS = gTMLoader.pXVfQS();
        HashMap mapBaBvqf = gTMLoader.baBvqf();
        HashMap mapF4bPf = gTMLoader.f4bPf();
        View view = getView();
        this.operator_image = view != null ? (ImageView) view.findViewById(net.one97.paytm.recharge.VVpVRy.operator_image) : null;
        View view2 = getView();
        this.group_insurance = view2 != null ? (Group) view2.findViewById(net.one97.paytm.recharge.VVpVRy.group_insurance) : null;
        View view3 = getView();
        this.group_coupons_count = view3 != null ? (Group) view3.findViewById(net.one97.paytm.recharge.VVpVRy.group_coupons_count) : null;
        View view4 = getView();
        this.group_other_items = view4 != null ? (Group) view4.findViewById(net.one97.paytm.recharge.VVpVRy.group_other_items) : null;
        View view5 = getView();
        this.title = view5 != null ? (TextView) view5.findViewById(net.one97.paytm.recharge.VVpVRy.title) : null;
        View view6 = getView();
        this.subTitle = view6 != null ? (TextView) view6.findViewById(net.one97.paytm.recharge.VVpVRy.subTitle) : null;
        View view7 = getView();
        this.total_payment = view7 != null ? (TextView) view7.findViewById(net.one97.paytm.recharge.VVpVRy.total_payment) : null;
        View view8 = getView();
        this.subTotalAmount = view8 != null ? (TextView) view8.findViewById(net.one97.paytm.recharge.VVpVRy.subTotalAmount) : null;
        View view9 = getView();
        this.conv_fee_desc = view9 != null ? (TextView) view9.findViewById(net.one97.paytm.recharge.VVpVRy.conv_fee_desc) : null;
        View view10 = getView();
        this.conv_fees = view10 != null ? (TextView) view10.findViewById(net.one97.paytm.recharge.VVpVRy.conv_fees) : null;
        View view11 = getView();
        this.group_conv_fee_sub_total = view11 != null ? (Group) view11.findViewById(net.one97.paytm.recharge.VVpVRy.group_conv_fee_sub_total) : null;
        View view12 = getView();
        this.conv_fee_disclaimer = view12 != null ? (TextView) view12.findViewById(net.one97.paytm.recharge.VVpVRy.conv_fee_disclaimer) : null;
        View view13 = getView();
        this.cross = view13 != null ? (ImageView) view13.findViewById(net.one97.paytm.recharge.VVpVRy.cross) : null;
        View view14 = getView();
        this.group_promocode = view14 != null ? (Group) view14.findViewById(net.one97.paytm.recharge.VVpVRy.group_promocode) : null;
        View view15 = getView();
        this.promo_title = view15 != null ? (TextView) view15.findViewById(net.one97.paytm.recharge.VVpVRy.promo_title) : null;
        View view16 = getView();
        this.promo_details = view16 != null ? (TextView) view16.findViewById(net.one97.paytm.recharge.VVpVRy.promo_details) : null;
        View view17 = getView();
        this.total_insurance_price = view17 != null ? (TextView) view17.findViewById(net.one97.paytm.recharge.VVpVRy.total_insurance_price) : null;
        View view18 = getView();
        this.group_conv_fee_detail = view18 != null ? (Group) view18.findViewById(net.one97.paytm.recharge.VVpVRy.group_conv_fee_detail) : null;
        View view19 = getView();
        this.what_is_conv_fees = view19 != null ? (TextView) view19.findViewById(net.one97.paytm.recharge.VVpVRy.what_is_conv_fees) : null;
        View view20 = getView();
        this.nestedScrollView = view20 != null ? (NestedScrollView) view20.findViewById(net.one97.paytm.recharge.VVpVRy.nestedScrollView) : null;
        View view21 = getView();
        this.conv_fee_types = view21 != null ? (RecyclerView) view21.findViewById(net.one97.paytm.recharge.VVpVRy.conv_fee_types) : null;
        View view22 = getView();
        this.coupons_items = view22 != null ? (RecyclerView) view22.findViewById(net.one97.paytm.recharge.VVpVRy.coupons_items) : null;
        View view23 = getView();
        this.total_coupons = view23 != null ? (TextView) view23.findViewById(net.one97.paytm.recharge.VVpVRy.total_coupons) : null;
        View view24 = getView();
        this.total_coupons_price = view24 != null ? (TextView) view24.findViewById(net.one97.paytm.recharge.VVpVRy.total_coupons_price) : null;
        View view25 = getView();
        this.group_coupons_count = view25 != null ? (Group) view25.findViewById(net.one97.paytm.recharge.VVpVRy.group_coupons_count) : null;
        View view26 = getView();
        this.payment_details_view = view26 != null ? (RecyclerView) view26.findViewById(net.one97.paytm.recharge.VVpVRy.payment_details_view) : null;
        ArrayList<CJRCartProduct> cartItems2 = oXxpXY().getCart().getCartItems();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<CJRCartProduct> it2 = cartItems2.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            CJRCartProduct next = it2.next();
            if (!TextUtils.isEmpty(next.getVerticalId()) && mapPXVfQS != null && mapPXVfQS.containsKey(next.getVerticalId()) && AL02fFI.nyeBEo((String) mapPXVfQS.get(next.getVerticalId()), applicationContext)) {
                Intrinsics.checkNotNull(next);
                arrayList2.add(next);
            } else if (!TextUtils.isEmpty(next.getVerticalId()) && mapBaBvqf != null && mapBaBvqf.containsKey(next.getVerticalId()) && AL02fFI.nyeBEo((String) mapBaBvqf.get(next.getVerticalId()), applicationContext)) {
                Intrinsics.checkNotNull(next);
                arrayList3.add(next);
            } else if (TextUtils.isEmpty(next.getVerticalId()) || mapF4bPf == null || !mapF4bPf.containsKey(next.getVerticalId()) || !AL02fFI.nyeBEo((String) mapF4bPf.get(next.getVerticalId()), applicationContext)) {
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
            }
        }
        nZA6mbkU(arrayList);
        kizXFy(arrayList2);
        ncaY0ovd(CollectionsKt.toList(arrayList3));
        zQo6G();
        awwDYus();
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        Iterator it3 = arrayList.iterator();
        double d10 = 0.0d;
        while (it3.hasNext()) {
            String price = ((CJRCartProduct) it3.next()).getPrice();
            Intrinsics.checkNotNullExpressionValue(price, "getPrice(...)");
            d10 += Double.parseDouble(price);
        }
        String strUYRSwDm = aAnYcst.uYRSwDm(String.valueOf(d10));
        String imageUrl = oXxpXY().getCart().getCartItems().get(0).getImageUrl();
        if (imageUrl != null && (imageView = this.operator_image) != null) {
            ExtensionsKt.eLbhX59K(imageView, imageUrl);
        }
        Group group3 = this.group_insurance;
        if (((group3 != null && group3.getVisibility() == 0) || ((group = this.group_coupons_count) != null && group.getVisibility() == 0)) && (group2 = this.group_other_items) != null) {
            ExtensionsKt.qLLw0g(group2);
        }
        CJRCart cart = oXxpXY().getCart();
        ArrayList<CJRCartProduct> cartItems3 = cart != null ? cart.getCartItems() : null;
        Intrinsics.checkNotNull(cartItems3);
        CJRCartProduct cJRCartProduct2 = cartItems3.get(0);
        String paytTypeDisplayLabel = (cJRCartProduct2 == null || (cJRProductAttributes2 = cJRCartProduct2.getmProductAttrubutes()) == null) ? null : cJRProductAttributes2.getPaytTypeDisplayLabel();
        String operatorDisplayLabel = (cJRCartProduct2 == null || (cJRProductAttributes = cJRCartProduct2.getmProductAttrubutes()) == null) ? null : cJRProductAttributes.getOperatorDisplayLabel();
        String brand = cJRCartProduct2 != null ? cJRCartProduct2.getBrand() : null;
        if (paytTypeDisplayLabel == null || StringsKt.isBlank(paytTypeDisplayLabel)) {
            TextView textView = this.title;
            if (textView != null) {
                if (operatorDisplayLabel == null || operatorDisplayLabel.length() == 0) {
                    operatorDisplayLabel = brand;
                }
                textView.setText(operatorDisplayLabel);
            }
        } else {
            TextView textView2 = this.title;
            if (textView2 != null) {
                Context context = getContext();
                if (context != null) {
                    int i10 = net.one97.paytm.recharge.Gyx10a.payment_of;
                    if (operatorDisplayLabel == null || operatorDisplayLabel.length() == 0) {
                        operatorDisplayLabel = brand;
                    }
                    string7 = context.getString(i10, paytTypeDisplayLabel, operatorDisplayLabel);
                } else {
                    string7 = null;
                }
                textView2.setText(string7);
            }
        }
        TextView textView3 = this.subTitle;
        if (textView3 != null) {
            CJRCart cart2 = oXxpXY().getCart();
            textView3.setText((cart2 == null || (cartItems = cart2.getCartItems()) == null || (cJRCartProduct = cartItems.get(0)) == null || (configurationList = cJRCartProduct.getConfigurationList()) == null) ? null : configurationList.get("recharge_number"));
        }
        TextView textView4 = this.total_payment;
        if (textView4 != null) {
            Context context2 = getContext();
            if (context2 == null || (resources5 = context2.getResources()) == null) {
                string5 = null;
            } else {
                int i11 = net.one97.paytm.recharge.Gyx10a.price_container_re;
                p481pm.AAnYcst aAnYcst2 = p481pm.AAnYcst.eszJ2B0a;
                CJRCart cart3 = oXxpXY().getCart();
                if (cart3 == null || (finalPrice = cart3.getFinalPrice()) == null || (string6 = Double.valueOf(Double.parseDouble(finalPrice)).toString()) == null) {
                    string6 = "";
                }
                string5 = resources5.getString(i11, aAnYcst2.uYRSwDm(string6));
            }
            textView4.setText(string5);
        }
        TextView textView5 = this.subTotalAmount;
        if (textView5 != null) {
            Context context3 = getContext();
            if (context3 == null || (resources4 = context3.getResources()) == null) {
                string4 = null;
            } else {
                string4 = resources4.getString(net.one97.paytm.recharge.Gyx10a.price_container_re, p481pm.AAnYcst.eszJ2B0a.uYRSwDm(strUYRSwDm == null ? "" : strUYRSwDm));
            }
            textView5.setText(string4);
        }
        CJRCart cart4 = oXxpXY().getCart();
        if (cart4 != null && cart4.isConvFeeFlow()) {
            CJRCart cart5 = oXxpXY().getCart();
            String aggregatePGConvFee2 = cart5 != null ? cart5.getAggregatePGConvFee() : null;
            if (aggregatePGConvFee2 != null && !StringsKt.isBlank(aggregatePGConvFee2) && !StringsKt.equals("0", aggregatePGConvFee2, true)) {
                p481pm.AAnYcst aAnYcst3 = p481pm.AAnYcst.eszJ2B0a;
                if (strUYRSwDm == null) {
                    strUYRSwDm = "";
                }
                String strUYRSwDm2 = aAnYcst3.uYRSwDm(strUYRSwDm);
                Context context4 = getContext();
                SpannableString spannableString = new SpannableString((context4 == null || (resources3 = context4.getResources()) == null) ? null : resources3.getString(net.one97.paytm.recharge.Gyx10a.conv_fees_sub_total, strUYRSwDm2));
                spannableString.setSpan(new RelativeSizeSpan(0.8f), spannableString.length() - (strUYRSwDm2.length() + 3), spannableString.length(), 33);
                TextView textView6 = this.conv_fee_desc;
                if (textView6 != null) {
                    textView6.setText(spannableString);
                }
                TextView textView7 = this.conv_fees;
                if (textView7 != null) {
                    Context context5 = getContext();
                    if (context5 == null || (resources2 = context5.getResources()) == null) {
                        string2 = null;
                    } else {
                        int i12 = net.one97.paytm.recharge.Gyx10a.price_container_re;
                        CJRCart cart6 = oXxpXY().getCart();
                        if (cart6 == null || (aggregatePGConvFee = cart6.getAggregatePGConvFee()) == null || (string3 = Double.valueOf(Double.parseDouble(aggregatePGConvFee)).toString()) == null) {
                            string3 = "";
                        }
                        string2 = resources2.getString(i12, aAnYcst3.uYRSwDm(string3));
                    }
                    textView7.setText(string2);
                }
                Group group4 = this.group_conv_fee_sub_total;
                if (group4 != null) {
                    ExtensionsKt.qLLw0g(group4);
                }
            }
        }
        if (getContext() != null) {
            TextView textView8 = this.conv_fee_disclaimer;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView8 != null ? textView8.getText() : null);
            Context context6 = getContext();
            String str = (context6 == null || (resources = context6.getResources()) == null || (string = resources.getString(net.one97.paytm.recharge.Gyx10a.important_string)) == null) ? "" : string;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str, 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0 && iIndexOf$default < str.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), net.one97.paytm.recharge.JQAVH.color_ffa400)), iIndexOf$default, str.length(), 33);
            }
            TextView textView9 = this.conv_fee_disclaimer;
            if (textView9 != null) {
                textView9.setText(spannableStringBuilder);
            }
        }
        ImageView imageView2 = this.cross;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.recharge.common.utils.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view27) {
                    SFMiYa.tGEOvI2(this.njNibPNp, view27);
                }
            });
        }
    }

    public final void zQo6G() {
        ArrayList<CJRCartProduct> cartItems;
        CJRCartProduct cJRCartProduct;
        List<PGMetaData> list;
        CJRCart cart = oXxpXY().getCart();
        if (cart == null || (cartItems = cart.getCartItems()) == null || (cJRCartProduct = cartItems.get(0)) == null || (list = cJRCartProduct.getmPGMetaData()) == null) {
            return;
        }
        if (list.size() <= 0) {
            list = null;
        }
        if (list != null) {
            Group group = this.group_conv_fee_detail;
            if (group != null) {
                ExtensionsKt.qLLw0g(group);
            }
            TextView textView = this.what_is_conv_fees;
            if (textView != null) {
                ExtensionsKt.qLLw0g(textView);
            }
            TextView textView2 = this.what_is_conv_fees;
            if (textView2 != null) {
                textView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.recharge.common.utils.Bv3FS
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SFMiYa.yhZm6(this.njNibPNp, view);
                    }
                });
            }
            RecyclerView recyclerView = this.conv_fee_types;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            }
            RecyclerView recyclerView2 = this.conv_fee_types;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(new AAnYcst(list));
            }
        }
    }
}
