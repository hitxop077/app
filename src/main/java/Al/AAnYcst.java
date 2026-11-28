package Al;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends RecyclerView.GMtmhHQ {
    public final ImageView gmzPK;
    public final TextView njNibPNp;
    public final TextView vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(View view, final AdapterView.OnItemClickListener onItemClickListener) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(VVpVRy.title);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.njNibPNp = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(VVpVRy.description);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.vo5p9AUA = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(VVpVRy.icon);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        this.gmzPK = (ImageView) viewFindViewById3;
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Al.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AAnYcst.bsO5Vo(onItemClickListener, this, view2);
            }
        });
    }

    public static final void bsO5Vo(AdapterView.OnItemClickListener onItemClickListener, AAnYcst aAnYcst, View view) {
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, null, aAnYcst.getAdapterPosition(), 0L);
        }
    }

    public final TextView c1pvtY() {
        return this.njNibPNp;
    }

    public final ImageView getIcon() {
        return this.gmzPK;
    }

    public final TextView sMxPLer() {
        return this.vo5p9AUA;
    }
}
