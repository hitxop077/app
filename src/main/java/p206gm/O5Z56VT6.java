package p206gm;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.common.entity.cst.CJRCSTRaiseIssue;
import net.one97.paytm.common.entity.replacement.CJRReplacementReason;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.widgets.GU39Hcg;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p237hm.QChIE25g;
import p451om.MY3jR;
import p451om.N1vNRFSd;
import p497q7.Lx1jI;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0002^_B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010%\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0014¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00100\u001a\u00020 H\u0002¢\u0006\u0004\b1\u00102J!\u00103\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b3\u00104J!\u00105\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b5\u00104R$\u0010<\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010H\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020I0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010GR\u001c\u0010O\u001a\b\u0012\u0002\b\u0003\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010\\\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[¨\u0006`"}, d2 = {"Lgm/O5Z56VT6;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "enable", "zECWbFJ", "(Z)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "ncaY0ovd", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", Item.KEY_TAG, "Lnet/one97/paytm/DuA2vx;", "progressBarHandler", "iscstUpdated", "kizXFy", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lnet/one97/paytm/DuA2vx;Z)V", "v", "onClick", "(Landroid/view/View;)V", "", "position", "oBgel", "(I)Landroid/os/Bundle;", "nZA6mbkU", "(Landroid/content/Context;)V", "message", "eKMa02P", "(Landroid/content/Context;Ljava/lang/String;)V", "yhZm6", "(Landroid/content/Context;I)V", "zQo6G", "njNibPNp", "Ljava/lang/Boolean;", "tGEOvI2", "()Ljava/lang/Boolean;", "setCstUpdated", "(Ljava/lang/Boolean;)V", "cstUpdated", "vo5p9AUA", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "mOrderedCart", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "gmzPK", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "mOrderSummary", "", "Lnet/one97/paytm/common/entity/cst/CSTAttributes;", "zYD7SXW6", "Ljava/util/List;", "mCSTAttributes", "", "xINpNt2d", "mHelpTopics", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "fdmP9GD", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "mAdapter", "vskcqLTQ", "Landroid/view/View;", "mProgressBar", "pz7TsV", "Z", "mEnabledPurchasedDealIssues", "dNE3s", "Lnet/one97/paytm/DuA2vx;", "getMProgressBarHandler", "()Lnet/one97/paytm/DuA2vx;", "setMProgressBarHandler", "(Lnet/one97/paytm/DuA2vx;)V", "mProgressBarHandler", "i2VlO", "MY3jR", "AAnYcst", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class O5Z56VT6 extends W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public DuA2vx mProgressBarHandler;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RecyclerView.GU39Hcg mAdapter;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CJROrderSummary mOrderSummary;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJROrderedCart mOrderedCart;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public View mProgressBar;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public List mCSTAttributes;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Boolean cstUpdated = Boolean.FALSE;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public List mHelpTopics = new ArrayList();

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean mEnabledPurchasedDealIssues = true;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ O5Z56VT6 gmzPK;
        public final ImageView njNibPNp;
        public final TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(final O5Z56VT6 o5z56vt6, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.gmzPK = o5z56vt6;
            View viewFindViewById = itemView.findViewById(VVpVRy.icon);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            ImageView imageView = (ImageView) viewFindViewById;
            this.njNibPNp = imageView;
            View viewFindViewById2 = itemView.findViewById(VVpVRy.option);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            imageView.setVisibility(8);
            itemView.setOnClickListener(new View.OnClickListener() { // from class: gm.AXWzg4r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    O5Z56VT6.AAnYcst.bsO5Vo(o5z56vt6, this, view);
                }
            });
        }

        public static final void bsO5Vo(O5Z56VT6 o5z56vt6, AAnYcst aAnYcst, View view) {
            Boolean cstUpdated = o5z56vt6.getCstUpdated();
            Intrinsics.checkNotNull(cstUpdated);
            if (cstUpdated.booleanValue()) {
                o5z56vt6.yhZm6(o5z56vt6.getContext(), aAnYcst.getAdapterPosition());
            } else {
                o5z56vt6.zQo6G(o5z56vt6.getContext(), aAnYcst.getAdapterPosition());
            }
        }

        public final TextView sMxPLer() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: renamed from: gm.O5Z56VT6$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 eszJ2B0a(CJROrderSummary orderSummary) {
            Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
            O5Z56VT6 o5z56vt6 = new O5Z56VT6();
            o5z56vt6.mOrderSummary = orderSummary;
            return o5z56vt6;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.GU39Hcg {
        public RFQ3AA8() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return O5Z56VT6.this.mHelpTopics.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(AAnYcst holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.sMxPLer().setText(O5Z56VT6.this.mHelpTopics.get(i10).toString());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            View viewInflate = LayoutInflater.from(o5z56vt6.getContext()).inflate(SFMiYa.content_recharge_help_options_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AAnYcst(o5z56vt6, viewInflate);
        }
    }

    public final void eKMa02P(Context context, String message) {
        String string = context.getString(Gyx10a.recharge_need_help);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(Gyx10a.f4007ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        QChIE25g.INSTANCE.eszJ2B0a(string, string2, null, CollectionsKt.listOf(message), null).show(getChildFragmentManager(), QChIE25g.class.getName());
    }

    public final void kizXFy(Context context, FragmentManager fragmentManager, String tag, DuA2vx progressBarHandler, boolean iscstUpdated) {
        Intrinsics.checkNotNullParameter(progressBarHandler, "progressBarHandler");
        this.cstUpdated = Boolean.valueOf(iscstUpdated);
        this.mProgressBarHandler = progressBarHandler;
        if (context == null) {
            return;
        }
        int i10 = 0;
        if (this.mEnabledPurchasedDealIssues) {
            CJROrderSummary cJROrderSummary = this.mOrderSummary;
            if (cJROrderSummary == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                cJROrderSummary = null;
            }
            ArrayList<CJROrderedCart> orderedCartList = cJROrderSummary.getOrderedCartList();
            if ((orderedCartList != null ? orderedCartList.size() : 0) != 1) {
                nZA6mbkU(context);
                if (isAdded() || isVisible() || fragmentManager == null) {
                    return;
                }
                if (tag == null) {
                    tag = O5Z56VT6.class.getSimpleName();
                }
                super.show(fragmentManager, tag);
                return;
            }
        }
        CJROrderSummary cJROrderSummary2 = this.mOrderSummary;
        if (cJROrderSummary2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
            cJROrderSummary2 = null;
        }
        ArrayList<CJROrderedCart> orderedCartList2 = cJROrderSummary2.getOrderedCartList();
        if (orderedCartList2 != null) {
            int i11 = 0;
            for (Object obj : orderedCartList2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                long id2 = ((CJROrderedCart) obj).getId();
                CJROrderedCart cJROrderedCart = this.mOrderedCart;
                if (cJROrderedCart == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOrderedCart");
                    cJROrderedCart = null;
                }
                if (id2 == cJROrderedCart.getId()) {
                    i10 = i11;
                }
                i11 = i12;
            }
        }
        yhZm6(context, i10);
    }

    public final void nZA6mbkU(Context context) {
        ArrayList<CJROrderedCart> orderedCartList;
        try {
            HashMap map = new HashMap();
            map.put("screenName", "/order history page");
            map.put("contact_us_current_screen_type", "order_hostory");
            Ql.AAnYcst.eszJ2B0a.zDWsfFRp("contact_us_clicked", map, context);
        } catch (Throwable unused) {
        }
        List list = this.mHelpTopics;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any>");
        ArrayList arrayList = (ArrayList) list;
        arrayList.clear();
        CJROrderSummary cJROrderSummary = this.mOrderSummary;
        if (cJROrderSummary == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
            cJROrderSummary = null;
        }
        if (cJROrderSummary != null && (orderedCartList = cJROrderSummary.getOrderedCartList()) != null) {
            Iterator<T> it2 = orderedCartList.iterator();
            while (it2.hasNext()) {
                arrayList.add(((CJROrderedCart) it2.next()).getName());
            }
        }
        RecyclerView.GU39Hcg gU39Hcg = this.mAdapter;
        if (gU39Hcg != null) {
            gU39Hcg.notifyDataSetChanged();
        }
    }

    public final void ncaY0ovd(CJROrderedCart orderedCart) {
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        this.mOrderedCart = orderedCart;
    }

    public final Bundle oBgel(int position) {
        Bundle bundle = new Bundle();
        CJROrderSummary cJROrderSummary = this.mOrderSummary;
        CJROrderSummary cJROrderSummary2 = null;
        if (cJROrderSummary == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
            cJROrderSummary = null;
        }
        ArrayList<CJROrderedCart> orderedCartList = cJROrderSummary.getOrderedCartList();
        CJROrderedCart cJROrderedCart = orderedCartList != null ? orderedCartList.get(position) : null;
        if (cJROrderedCart != null) {
            CJROrderSummary cJROrderSummary3 = this.mOrderSummary;
            if (cJROrderSummary3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                cJROrderSummary3 = null;
            }
            cJROrderedCart.setOrderId(cJROrderSummary3.getId());
        }
        if (cJROrderedCart != null) {
            CJROrderSummary cJROrderSummary4 = this.mOrderSummary;
            if (cJROrderSummary4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
            } else {
                cJROrderSummary2 = cJROrderSummary4;
            }
            cJROrderedCart.setCreatedAt(cJROrderSummary2.getCreatedAt());
        }
        bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart);
        CJRReplacementReason cJRReplacementReason = new CJRReplacementReason();
        cJRReplacementReason.setParentIssueId(p497q7.SFMiYa.CST_RECENT_ORDERS);
        bundle.putSerializable("intent_extra_cst_order_reasons", cJRReplacementReason);
        return bundle;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.close_button;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, NUIvmoc.CustomOredrSummaryBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(SFMiYa.fragment_recharge_need_help_bottom_sheet, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(VVpVRy.container_progress_bar);
        this.mProgressBar = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(this.mHelpTopics.size() == 0 ? 0 : 8);
        }
        ImageView imageView = (ImageView) view.findViewById(VVpVRy.close_button);
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(VVpVRy.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.mAdapter = rfq3aa8;
        if (recyclerView != null) {
            recyclerView.setAdapter(rfq3aa8);
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Bv3FS.divider);
        if (drawableOsx7Pl0E != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            drawableOsx7Pl0E.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(context2, JQAVH.color_f3f7f8), PorterDuff.Mode.SRC_IN);
        }
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new GU39Hcg(1, drawableOsx7Pl0E, true));
        }
    }

    /* JADX INFO: renamed from: tGEOvI2, reason: from getter */
    public final Boolean getCstUpdated() {
        return this.cstUpdated;
    }

    public final void yhZm6(Context context, int position) {
        Resources resources;
        Resources resources2;
        if (Lx1jI.eGN7m5(context)) {
            Bundle bundleOBgel = oBgel(position);
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            cJRRechargeUtilities.getUpdatedCstOrderIssueIntent((Activity) context, bundleOBgel, this.mProgressBarHandler);
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
                return;
            }
            return;
        }
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        N1vNRFSd n1vNRFSd = N1vNRFSd.NO_CONNECTION;
        MY3jR mY3jR = MY3jR.OS_HELP;
        String string = null;
        String string2 = (context == null || (resources2 = context.getResources()) == null) ? null : resources2.getString(Gyx10a.no_connection);
        if (context != null && (resources = context.getResources()) != null) {
            string = resources.getString(Gyx10a.no_internet);
        }
        zQB7k.z3luKc(context, n1vNRFSd, mY3jR, string2, string);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.dismiss();
        }
    }

    public final void zECWbFJ(boolean enable) {
        this.mEnabledPurchasedDealIssues = enable;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x025e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0265  */
    /* JADX WARN: Code duplicated, block: B:161:0x026a  */
    /* JADX WARN: Code duplicated, block: B:165:0x0283  */
    /* JADX WARN: Code duplicated, block: B:168:0x028d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0292  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:175:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    public final void zQo6G(Context context, int position) {
        CJROrderedCart cJROrderedCart;
        CJROrderSummary cJROrderSummary;
        CJROrderSummary cJROrderSummary2;
        boolean z10;
        CJROrderSummary cJROrderSummary3;
        CJROrderSummary cJROrderSummary4;
        CJROrderSummary cJROrderSummary5;
        GTMLoader gTMLoader;
        CJROrderSummary cJROrderSummary6;
        int iHashCode;
        if (context == null || this.mHelpTopics.isEmpty()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(p497q7.SFMiYa.INTENT_EXTRA_IS_DEEP_LINK, true);
        if (this.mEnabledPurchasedDealIssues) {
            CJROrderSummary cJROrderSummary7 = this.mOrderSummary;
            if (cJROrderSummary7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                cJROrderSummary7 = null;
            }
            ArrayList<CJROrderedCart> orderedCartList = cJROrderSummary7.getOrderedCartList();
            if ((orderedCartList != null ? orderedCartList.size() : 1) == 1) {
                cJROrderedCart = this.mOrderedCart;
                if (cJROrderedCart == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOrderedCart");
                    cJROrderedCart = null;
                }
                cJROrderSummary = this.mOrderSummary;
                if (cJROrderSummary == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                    cJROrderSummary2 = null;
                } else {
                    cJROrderSummary2 = cJROrderSummary;
                }
                cJROrderedCart.setOrderId(cJROrderSummary2.getId());
                bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart);
                if (this.mHelpTopics.get(0) instanceof CJRReplacementReason) {
                    Object obj = this.mHelpTopics.get(position);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.common.entity.replacement.CJRReplacementReason");
                    bundle.putSerializable("intent_extra_cst_order_reasons", (CJRReplacementReason) obj);
                    bundle.putInt(p497q7.SFMiYa.INTENT_EXTRA_CST_ISSUES_LEVEL_NUMBER, 3);
                } else if (this.mHelpTopics.get(0) instanceof CJRCSTRaiseIssue) {
                    CJRReplacementReason cJRReplacementReason = new CJRReplacementReason();
                    cJRReplacementReason.setIssueText(p497q7.SFMiYa.CHAT_UPDATES_NAV_CLICKED_ORDERS);
                    cJRReplacementReason.setId(p497q7.SFMiYa.CST_RECENT_ORDERS);
                    CJRReplacementReason cJRReplacementReason2 = new CJRReplacementReason();
                    cJRReplacementReason2.setIssueText(this.mHelpTopics.get(position).toString());
                    bundle.putSerializable(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_REASONS_L2, cJRReplacementReason2);
                    bundle.putInt(p497q7.SFMiYa.INTENT_EXTRA_CST_ISSUES_LEVEL_NUMBER, 3);
                    bundle.putSerializable("intent_extra_cst_order_reasons", cJRReplacementReason);
                    bundle.putSerializable(p497q7.SFMiYa.INTENT_EXTRA_CST_ATTRIBUTES, (Serializable) this.mCSTAttributes);
                    Object obj2 = this.mHelpTopics.get(position);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.common.entity.cst.CJRCSTRaiseIssue");
                    bundle.putInt(p497q7.SFMiYa.INTENT_EXTRA_CST_ISSUES_NODE_NUMBER, ((CJRCSTRaiseIssue) obj2).getNode().getId());
                }
                CJRRechargeUtilities.INSTANCE.getCstOrderIssueIntent(context, bundle);
            } else {
                CJROrderSummary cJROrderSummary8 = this.mOrderSummary;
                if (cJROrderSummary8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                    cJROrderSummary8 = null;
                }
                ArrayList<CJROrderedCart> orderedCartList2 = cJROrderSummary8.getOrderedCartList();
                CJROrderedCart cJROrderedCart2 = orderedCartList2 != null ? orderedCartList2.get(position) : null;
                CJROrderSummaryProductDetail productDetail = cJROrderedCart2 != null ? cJROrderedCart2.getProductDetail() : null;
                if (cJROrderedCart2 != null) {
                    CJROrderSummary cJROrderSummary9 = this.mOrderSummary;
                    if (cJROrderSummary9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                        cJROrderSummary9 = null;
                    }
                    cJROrderedCart2.setOrderId(cJROrderSummary9.getId());
                }
                if (TextUtils.isEmpty(cJROrderedCart2 != null ? cJROrderedCart2.getItemStatus() : null)) {
                    z10 = false;
                } else {
                    String itemStatus = cJROrderedCart2 != null ? cJROrderedCart2.getItemStatus() : null;
                    if (itemStatus == null || ((iHashCode = itemStatus.hashCode()) == 49 ? !itemStatus.equals("1") : !(iHashCode == 50 ? itemStatus.equals("2") : iHashCode == 1570 ? itemStatus.equals("13") : iHashCode == 1572 ? itemStatus.equals("15") : iHashCode == 1600 && itemStatus.equals("22")))) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                boolean z11 = z10;
                if (productDetail != null && productDetail.getVerticalId() == 4) {
                    GTMLoader gTMLoader2 = GTMLoader.eszJ2B0a;
                    if (gTMLoader2.xAepMXB()) {
                        gTMLoader = gTMLoader2;
                        if (StringsKt.equals("15", cJROrderedCart2.getItemStatus(), true)) {
                            String strWZvYQ = gTMLoader.wZvYQ();
                            if (strWZvYQ == null || StringsKt.isBlank(strWZvYQ)) {
                                String string = getResources().getString(Gyx10a.order_state_15_message);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                eKMa02P(context, string);
                            } else {
                                eKMa02P(context, strWZvYQ);
                            }
                        }
                    } else {
                        gTMLoader = gTMLoader2;
                    }
                    if (gTMLoader.sxIF4R1() && StringsKt.equals("2", cJROrderedCart2.getItemStatus(), true)) {
                        String strOqgjooY = gTMLoader.oqgjooY();
                        if (strOqgjooY == null || StringsKt.isBlank(strOqgjooY)) {
                            String string2 = getResources().getString(Gyx10a.order_state_2_message);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            eKMa02P(context, string2);
                        } else {
                            eKMa02P(context, strOqgjooY);
                        }
                    } else if (gTMLoader.tV9jQB5() && StringsKt.equals("22", cJROrderedCart2.getItemStatus(), true)) {
                        String strAkPTh9t = gTMLoader.akPTh9t();
                        if (strAkPTh9t == null || StringsKt.isBlank(strAkPTh9t)) {
                            String string3 = getResources().getString(Gyx10a.order_state_22_message);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            eKMa02P(context, string3);
                        } else {
                            eKMa02P(context, strAkPTh9t);
                        }
                    } else {
                        bundle.putString("From", "");
                        CJROrderSummary cJROrderSummary10 = this.mOrderSummary;
                        if (cJROrderSummary10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                            cJROrderSummary6 = null;
                        } else {
                            cJROrderSummary6 = cJROrderSummary10;
                        }
                        bundle.putString(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_ID, cJROrderSummary6.getId());
                        bundle.putInt("extra_intent_item_position", position);
                        bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart2);
                        CJRRechargeUtilities.INSTANCE.getCstOrderIssueIntent(context, bundle);
                    }
                } else {
                    GTMLoader gTMLoader3 = GTMLoader.eszJ2B0a;
                    if (gTMLoader3.pjLCAo()) {
                        if ((productDetail != null && productDetail.getVerticalId() == 16) && z11) {
                            CJROrderSummary cJROrderSummary11 = this.mOrderSummary;
                            if (cJROrderSummary11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                                cJROrderSummary11 = null;
                            }
                            Date dateZDWsfFRp = Qq2TyU2J.zDWsfFRp(cJROrderSummary11.getCreatedAt());
                            if (new Date((dateZDWsfFRp != null ? dateZDWsfFRp.getTime() : 0L) + ((long) 900000)).compareTo(new Date(System.currentTimeMillis())) == -1) {
                                bundle.putString("From", "");
                                CJROrderSummary cJROrderSummary12 = this.mOrderSummary;
                                if (cJROrderSummary12 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                                    cJROrderSummary5 = null;
                                } else {
                                    cJROrderSummary5 = cJROrderSummary12;
                                }
                                bundle.putString(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_ID, cJROrderSummary5.getId());
                                bundle.putInt("extra_intent_item_position", position);
                                bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart2);
                                CJRRechargeUtilities.INSTANCE.getCstOrderIssueIntent(context, bundle);
                            } else {
                                String strO2Yc6s8 = gTMLoader3.o2Yc6s8();
                                if (strO2Yc6s8 == null || StringsKt.isBlank(strO2Yc6s8)) {
                                    String string4 = getResources().getString(Gyx10a.vertical_16_message);
                                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                    eKMa02P(context, string4);
                                } else {
                                    eKMa02P(context, strO2Yc6s8);
                                }
                            }
                        } else {
                            bundle.putString("From", "");
                            cJROrderSummary3 = this.mOrderSummary;
                            if (cJROrderSummary3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                                cJROrderSummary4 = null;
                            } else {
                                cJROrderSummary4 = cJROrderSummary3;
                            }
                            bundle.putString(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_ID, cJROrderSummary4.getId());
                            bundle.putInt("extra_intent_item_position", position);
                            bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart2);
                            CJRRechargeUtilities.INSTANCE.getCstOrderIssueIntent(context, bundle);
                        }
                    } else {
                        bundle.putString("From", "");
                        cJROrderSummary3 = this.mOrderSummary;
                        if (cJROrderSummary3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                            cJROrderSummary4 = null;
                        } else {
                            cJROrderSummary4 = cJROrderSummary3;
                        }
                        bundle.putString(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_ID, cJROrderSummary4.getId());
                        bundle.putInt("extra_intent_item_position", position);
                        bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart2);
                        CJRRechargeUtilities.INSTANCE.getCstOrderIssueIntent(context, bundle);
                    }
                }
            }
        } else {
            cJROrderedCart = this.mOrderedCart;
            if (cJROrderedCart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOrderedCart");
                cJROrderedCart = null;
            }
            cJROrderSummary = this.mOrderSummary;
            if (cJROrderSummary == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOrderSummary");
                cJROrderSummary2 = null;
            } else {
                cJROrderSummary2 = cJROrderSummary;
            }
            cJROrderedCart.setOrderId(cJROrderSummary2.getId());
            bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart);
            if (this.mHelpTopics.get(0) instanceof CJRReplacementReason) {
                Object obj3 = this.mHelpTopics.get(position);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type net.one97.paytm.common.entity.replacement.CJRReplacementReason");
                bundle.putSerializable("intent_extra_cst_order_reasons", (CJRReplacementReason) obj3);
                bundle.putInt(p497q7.SFMiYa.INTENT_EXTRA_CST_ISSUES_LEVEL_NUMBER, 3);
            } else if (this.mHelpTopics.get(0) instanceof CJRCSTRaiseIssue) {
                CJRReplacementReason cJRReplacementReason3 = new CJRReplacementReason();
                cJRReplacementReason3.setIssueText(p497q7.SFMiYa.CHAT_UPDATES_NAV_CLICKED_ORDERS);
                cJRReplacementReason3.setId(p497q7.SFMiYa.CST_RECENT_ORDERS);
                CJRReplacementReason cJRReplacementReason4 = new CJRReplacementReason();
                cJRReplacementReason4.setIssueText(this.mHelpTopics.get(position).toString());
                bundle.putSerializable(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_REASONS_L2, cJRReplacementReason4);
                bundle.putInt(p497q7.SFMiYa.INTENT_EXTRA_CST_ISSUES_LEVEL_NUMBER, 3);
                bundle.putSerializable("intent_extra_cst_order_reasons", cJRReplacementReason3);
                bundle.putSerializable(p497q7.SFMiYa.INTENT_EXTRA_CST_ATTRIBUTES, (Serializable) this.mCSTAttributes);
                Object obj4 = this.mHelpTopics.get(position);
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type net.one97.paytm.common.entity.cst.CJRCSTRaiseIssue");
                bundle.putInt(p497q7.SFMiYa.INTENT_EXTRA_CST_ISSUES_NODE_NUMBER, ((CJRCSTRaiseIssue) obj4).getNode().getId());
            }
            CJRRechargeUtilities.INSTANCE.getCstOrderIssueIntent(context, bundle);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
