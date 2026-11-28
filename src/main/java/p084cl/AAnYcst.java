package p084cl;

import Tk.LNd998w;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import p054bl.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public final ArrayList njNibPNp;
    public final N1vNRFSd vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final LNd998w njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(AAnYcst aAnYcst, LNd998w binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = aAnYcst;
            this.njNibPNp = binding;
        }

        public static final void sMxPLer(AAnYcst aAnYcst, int i10, View view) {
            Object obj = aAnYcst.zPJpxWz().get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            p114dl.MY3jR mY3jR = (p114dl.MY3jR) obj;
            if (!Intrinsics.areEqual(mY3jR.zDWsfFRp(), "MORE")) {
                aAnYcst.vo5p9AUA.ajI4U(mY3jR);
                return;
            }
            aAnYcst.zPJpxWz().remove(i10);
            aAnYcst.notifyItemRemoved(i10);
            aAnYcst.vo5p9AUA.hvhb3();
        }

        public final void bsO5Vo(p114dl.MY3jR appDetails, final int i10) {
            Intrinsics.checkNotNullParameter(appDetails, "appDetails");
            this.njNibPNp.gmzPK.setText(appDetails.eLbhX59K());
            this.njNibPNp.vo5p9AUA.setImageDrawable(appDetails.aXYSYCVY());
            ConstraintLayout root = this.njNibPNp.getRoot();
            final AAnYcst aAnYcst = this.vo5p9AUA;
            root.setOnClickListener(new View.OnClickListener() { // from class: cl.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AAnYcst.MY3jR.sMxPLer(aAnYcst, i10, view);
                }
            });
        }
    }

    public AAnYcst(ArrayList apps, N1vNRFSd listener) {
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = apps;
        this.vo5p9AUA = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LNd998w lNd998wELbhX59K = LNd998w.eLbhX59K(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(lNd998wELbhX59K, "inflate(...)");
        return new MY3jR(this, lNd998wELbhX59K);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.bsO5Vo((p114dl.MY3jR) obj, i10);
    }

    public final ArrayList zPJpxWz() {
        return this.njNibPNp;
    }
}
