package p719xl;

import Al.AAnYcst;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public final AdapterView.OnItemClickListener gmzPK;
    public final Context njNibPNp;
    public final List vo5p9AUA;

    public MY3jR(Context context, List options, AdapterView.OnItemClickListener onItemClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        this.njNibPNp = context;
        this.vo5p9AUA = options;
        this.gmzPK = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        p777zl.AAnYcst aAnYcst = (p777zl.AAnYcst) this.vo5p9AUA.get(i10);
        holder.c1pvtY().setText(aAnYcst.zDWsfFRp());
        holder.sMxPLer().setText(aAnYcst.eszJ2B0a());
        holder.getIcon().setImageResource(aAnYcst.aXYSYCVY());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.njNibPNp).inflate(SFMiYa.automatic_option_list_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new AAnYcst(viewInflate, this.gmzPK);
    }
}
