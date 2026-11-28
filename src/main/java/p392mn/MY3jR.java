package p392mn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.LNd998w;
import p482pn.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public final List njNibPNp;
    public final int vo5p9AUA;

    /* JADX INFO: renamed from: mn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C1566MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ MY3jR gmzPK;
        public ImageView njNibPNp;
        public TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1566MY3jR(MY3jR mY3jR, View ItemView) {
            super(ItemView);
            Intrinsics.checkNotNullParameter(ItemView, "ItemView");
            this.gmzPK = mY3jR;
            View view = this.itemView;
            if (view != null) {
                this.njNibPNp = (ImageView) view.findViewById(LNd998w.image_iv);
                this.vo5p9AUA = (TextView) this.itemView.findViewById(LNd998w.label_tv);
            }
        }

        public final TextView getTextView() {
            return this.vo5p9AUA;
        }

        public final ImageView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    public MY3jR(List pointers, int i10) {
        Intrinsics.checkNotNullParameter(pointers, "pointers");
        this.njNibPNp = pointers;
        this.vo5p9AUA = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C1566MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Lx1jI lx1jI = (Lx1jI) this.njNibPNp.get(i10);
        ImageView imageViewN84TFkA9 = holder.n84TFkA9();
        if (imageViewN84TFkA9 != null) {
            imageViewN84TFkA9.setImageResource(lx1jI.getImageUri());
        }
        TextView textView = holder.getTextView();
        if (textView != null) {
            textView.setText(lx1jI.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public C1566MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.vo5p9AUA, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C1566MY3jR(this, viewInflate);
    }
}
