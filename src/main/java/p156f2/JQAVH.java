package p156f2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.utils.Lx1jI;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH extends Gyx10a {
    public final MY3jR njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final ImageView gmzPK;
        public final View njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ JQAVH zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(final JQAVH jqavh, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.zYD7SXW6 = jqavh;
            this.njNibPNp = view;
            this.vo5p9AUA = (TextView) view.findViewById(JmXmcSi.categoryTitle);
            this.gmzPK = (ImageView) view.findViewById(JmXmcSi.groupImageView);
            View viewFindViewById = view.findViewById(JmXmcSi.dot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Bv3FS.qLLw0g(viewFindViewById);
            view.setOnClickListener(new View.OnClickListener() { // from class: f2.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    JQAVH.AAnYcst.bsO5Vo(this.njNibPNp, jqavh, view2);
                }
            });
        }

        public static final void bsO5Vo(AAnYcst aAnYcst, JQAVH jqavh, View view) {
            int bindingAdapterPosition = aAnYcst.getBindingAdapterPosition();
            List currentList = jqavh.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            Item item = (Item) CollectionsKt.getOrNull(currentList, bindingAdapterPosition);
            if (item != null) {
                jqavh.njNibPNp.fl0uGCpi(item);
            }
        }

        public final void sMxPLer(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.vo5p9AUA.setText(item.getmName());
            Context context = this.njNibPNp.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(Lx1jI.eLbhX59K(context, false, false, 6, null), item.getmImageUrl(), null, 2, null), this.gmzPK, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void fl0uGCpi(Item item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(MY3jR listener) {
        super(new Bv3FS());
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Jg4Z0Io9.item_floating_nav_multi, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new AAnYcst(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Item item = (Item) getItem(i10);
        Intrinsics.checkNotNull(item);
        holder.sMxPLer(item);
    }
}
