package p115dm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.RecyclerView;
import fc6oya3h.RFQ3AA8;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public final int gmzPK;
    public final Context njNibPNp;
    public final List vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View njNibPNp;
        public final TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(VVpVRy.bullet);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            this.njNibPNp = viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(VVpVRy.message);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
        }

        public final TextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final View n84TFkA9() {
            return this.njNibPNp;
        }
    }

    public AAnYcst(Context context, List messages, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.njNibPNp = context;
        this.vo5p9AUA = messages;
        this.gmzPK = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        B7egvu.asrpyB(holder.n84TFkA9(), RFQ3AA8.zDWsfFRp(holder.itemView.getContext(), this.gmzPK));
        holder.bsO5Vo().setText((CharSequence) this.vo5p9AUA.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.njNibPNp).inflate(SFMiYa.recharge_order_summary_message_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(viewInflate);
    }
}
