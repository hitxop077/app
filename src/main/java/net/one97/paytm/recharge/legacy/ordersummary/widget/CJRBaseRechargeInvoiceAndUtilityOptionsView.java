package net.one97.paytm.recharge.legacy.ordersummary.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import fc6oya3h.RFQ3AA8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.GU39Hcg;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u00002\u00020\u0001:\u0001,B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u001c¨\u0006-"}, d2 = {"Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeInvoiceAndUtilityOptionsView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "", "", "options", "", "optionIcons", "Landroid/view/View$OnClickListener;", "onItemSelectListener", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Landroid/view/View$OnClickListener;)V", "", "eLbhX59K", "()V", "Landroid/graphics/drawable/Drawable;", "getDividerDrawable", "()Landroid/graphics/drawable/Drawable;", "Landroid/widget/LinearLayout$LayoutParams;", "params", "eszJ2B0a", "(Landroid/widget/LinearLayout$LayoutParams;)V", "getAdapterItem", "()I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "aXYSYCVY", "(Landroidx/recyclerview/widget/RecyclerView;)V", "njNibPNp", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "vo5p9AUA", "getOptionIcons", "gmzPK", "Landroid/view/View$OnClickListener;", "getOnItemSelectListener", "()Landroid/view/View$OnClickListener;", "zYD7SXW6", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRBaseRechargeInvoiceAndUtilityOptionsView extends FrameLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final View.OnClickListener onItemSelectListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final List options;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final List optionIcons;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GU39Hcg {
        public AAnYcst() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            List<String> options = CJRBaseRechargeInvoiceAndUtilityOptionsView.this.getOptions();
            if (options != null) {
                return options.size();
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(MY3jR holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            ImageView icon = holder.getIcon();
            List<Integer> optionIcons = CJRBaseRechargeInvoiceAndUtilityOptionsView.this.getOptionIcons();
            Intrinsics.checkNotNull(optionIcons);
            icon.setImageResource(optionIcons.get(i10).intValue());
            TextView textViewN84TFkA9 = holder.n84TFkA9();
            List<String> options = CJRBaseRechargeInvoiceAndUtilityOptionsView.this.getOptions();
            Intrinsics.checkNotNull(options);
            textViewN84TFkA9.setText(options.get(i10));
            holder.itemView.setId(CJRBaseRechargeInvoiceAndUtilityOptionsView.this.getOptionIcons().get(i10).intValue());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            CJRBaseRechargeInvoiceAndUtilityOptionsView cJRBaseRechargeInvoiceAndUtilityOptionsView = CJRBaseRechargeInvoiceAndUtilityOptionsView.this;
            View viewInflate = LayoutInflater.from(cJRBaseRechargeInvoiceAndUtilityOptionsView.getContext()).inflate(CJRBaseRechargeInvoiceAndUtilityOptionsView.this.getAdapterItem(), parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MY3jR(cJRBaseRechargeInvoiceAndUtilityOptionsView, viewInflate);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public ImageView gmzPK;
        public final ImageView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ CJRBaseRechargeInvoiceAndUtilityOptionsView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CJRBaseRechargeInvoiceAndUtilityOptionsView cJRBaseRechargeInvoiceAndUtilityOptionsView, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = cJRBaseRechargeInvoiceAndUtilityOptionsView;
            View viewFindViewById = itemView.findViewById(VVpVRy.icon);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.njNibPNp = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(VVpVRy.option);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(VVpVRy.textView57);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
            this.gmzPK = (ImageView) viewFindViewById3;
            itemView.setOnClickListener(cJRBaseRechargeInvoiceAndUtilityOptionsView.getOnItemSelectListener());
        }

        public final ImageView getIcon() {
            return this.njNibPNp;
        }

        public final TextView n84TFkA9() {
            return this.vo5p9AUA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRBaseRechargeInvoiceAndUtilityOptionsView(Context context, List list, List list2, View.OnClickListener onClickListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.options = list;
        this.optionIcons = list2;
        this.onItemSelectListener = onClickListener;
        setBackgroundColor(-1);
        eLbhX59K();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        eszJ2B0a(layoutParams);
        setLayoutParams(layoutParams);
        this.recyclerView = new RecyclerView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutParams(layoutParams2);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(context));
        }
        addView(this.recyclerView);
        RecyclerView recyclerView4 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView4);
        aXYSYCVY(recyclerView4);
    }

    public void aXYSYCVY(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.setAdapter(new AAnYcst());
        Drawable dividerDrawable = getDividerDrawable();
        if (dividerDrawable != null) {
            dividerDrawable.setColorFilter(RFQ3AA8.eLbhX59K(getContext(), JQAVH.color_f3f7f8), PorterDuff.Mode.SRC_IN);
        }
        recyclerView.addItemDecoration(new GU39Hcg(1, dividerDrawable, true));
    }

    public void eLbhX59K() {
        setPadding(Lx1jI.bsO5Vo(20), Lx1jI.bsO5Vo(20), Lx1jI.bsO5Vo(5), Lx1jI.bsO5Vo(11));
    }

    public void eszJ2B0a(LinearLayout.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public int getAdapterItem() {
        return SFMiYa.content_base_recharge_order_extra_option_item;
    }

    public Drawable getDividerDrawable() {
        return RFQ3AA8.osx7Pl0E(getContext(), Bv3FS.passbook_divider);
    }

    public final View.OnClickListener getOnItemSelectListener() {
        return this.onItemSelectListener;
    }

    public final List<Integer> getOptionIcons() {
        return this.optionIcons;
    }

    public final List<String> getOptions() {
        return this.options;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }
}
