package Vo;

import Io.MandateTimeLineItem;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.databinding.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class W7Cnq5 extends RecyclerView.GU39Hcg {
    public final List njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final Qq2TyU2J njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(W7Cnq5 w7Cnq5, Qq2TyU2J binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = w7Cnq5;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(MandateTimeLineItem mandateTimeLineItem) {
            Intrinsics.checkNotNullParameter(mandateTimeLineItem, "mandateTimeLineItem");
            Qq2TyU2J qq2TyU2J = this.njNibPNp;
            W7Cnq5 w7Cnq5 = this.vo5p9AUA;
            qq2TyU2J.gmzPK.setText(mandateTimeLineItem.getMessage());
            qq2TyU2J.vo5p9AUA.setText(ZTkvew3.wtGiK9b(mandateTimeLineItem.getDate()));
            View verticalLine = qq2TyU2J.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(verticalLine, "verticalLine");
            ExtensionsKt.c1pvtY(verticalLine, getAdapterPosition() != w7Cnq5.njNibPNp.size() - 1);
            String status = mandateTimeLineItem.getStatus();
            if (Intrinsics.areEqual(status, Hj.MY3jR.PENDING.getType())) {
                qq2TyU2J.zYD7SXW6.setImageDrawable(new ColorDrawable(qq2TyU2J.getRoot().getContext().getColor(HicDZW.color_f5a109)));
            } else if (Intrinsics.areEqual(status, Hj.MY3jR.SUCCESS.getType())) {
                qq2TyU2J.zYD7SXW6.setImageDrawable(new ColorDrawable(qq2TyU2J.getRoot().getContext().getColor(HicDZW.color_21c179)));
            } else if (Intrinsics.areEqual(status, Hj.MY3jR.FAILURE.getType())) {
                qq2TyU2J.zYD7SXW6.setImageDrawable(new ColorDrawable(qq2TyU2J.getRoot().getContext().getColor(HicDZW.color_fd51549)));
            }
        }
    }

    public W7Cnq5(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.njNibPNp = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Qq2TyU2J qq2TyU2JELbhX59K = Qq2TyU2J.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(qq2TyU2JELbhX59K, "inflate(...)");
        return new MY3jR(this, qq2TyU2JELbhX59K);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.n84TFkA9((MandateTimeLineItem) this.njNibPNp.get(i10));
    }
}
