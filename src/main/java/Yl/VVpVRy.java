package Yl;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R6\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR6\u0010!\u001a\"\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006#"}, d2 = {"LYl/VVpVRy;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onClick", "(Landroid/view/View;)V", "", "njNibPNp", "Ljava/lang/String;", "mProductName", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "vo5p9AUA", "Ljava/util/HashMap;", "mMapKey", "gmzPK", "mMapValue", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VVpVRy extends p562sd.W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public HashMap mMapValue;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String mProductName;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public HashMap mMapKey;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GU39Hcg {
        public final /* synthetic */ RecyclerView vo5p9AUA;

        public AAnYcst(RecyclerView recyclerView) {
            this.vo5p9AUA = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            HashMap map = VVpVRy.this.mMapKey;
            if (map != null) {
                return map.size();
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(MY3jR holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            TextView textViewBsO5Vo = holder.bsO5Vo();
            HashMap map = VVpVRy.this.mMapKey;
            Intrinsics.checkNotNull(map);
            textViewBsO5Vo.setText((CharSequence) map.get(Integer.valueOf(i10)));
            TextView textViewSMxPLer = holder.sMxPLer();
            HashMap map2 = VVpVRy.this.mMapValue;
            Intrinsics.checkNotNull(map2);
            textViewSMxPLer.setText((CharSequence) map2.get(Integer.valueOf(i10)));
            HashMap map3 = VVpVRy.this.mMapKey;
            if (map3 == null || i10 != map3.size() - 1) {
                return;
            }
            holder.n84TFkA9().setVisibility(8);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            VVpVRy vVpVRy = VVpVRy.this;
            View viewInflate = LayoutInflater.from(this.vo5p9AUA.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.content_mm_qr_detail, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MY3jR(vVpVRy, viewInflate);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ VVpVRy zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(VVpVRy vVpVRy, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = vVpVRy;
            View viewFindViewById = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_value);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_key);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.row_divider);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.view.View");
            this.gmzPK = viewFindViewById3;
        }

        public final TextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final View n84TFkA9() {
            return this.gmzPK;
        }

        public final TextView sMxPLer() {
            return this.njNibPNp;
        }
    }

    public static final void oXxpXY(VVpVRy vVpVRy) {
        Window window;
        Dialog dialog = vVpVRy.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawableResource(net.one97.paytm.recharge.JQAVH.color_translucent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = net.one97.paytm.recharge.VVpVRy.img_dialog_close;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() == null) {
            throw new RuntimeException("Argument expected");
        }
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        this.mProductName = arguments.getString("operator");
        Bundle arguments2 = getArguments();
        Intrinsics.checkNotNull(arguments2);
        Serializable serializable = arguments2.getSerializable("EXTRA_MAP_KEY");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.Int, kotlin.String>");
        this.mMapKey = (HashMap) serializable;
        Bundle arguments3 = getArguments();
        Intrinsics.checkNotNull(arguments3);
        Serializable serializable2 = arguments3.getSerializable("EXTRA_MAP_VALUE");
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type java.util.HashMap<kotlin.Int, kotlin.String>");
        this.mMapValue = (HashMap) serializable2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.clearFlags(2);
        }
        new Handler().postDelayed(new Runnable() { // from class: Yl.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                VVpVRy.oXxpXY(this.njNibPNp);
            }
        }, 300L);
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.bottom_sheet_mm_qr_ticket_detail, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((ImageView) view.findViewById(net.one97.paytm.recharge.VVpVRy.img_dialog_close)).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.txt_type);
        Context context = getContext();
        textView.setText(context != null ? context.getString(Gyx10a.metro_details, this.mProductName) : null);
        View viewFindViewById = view.findViewById(net.one97.paytm.recharge.VVpVRy.recycler_view);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(new AAnYcst(recyclerView));
    }
}
