package Oe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.v3.components.PaytmRadioButtonV3;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.moneytransfer.databinding.VI3TfJlk;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public ArrayList njNibPNp;
    public Le.AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final VI3TfJlk njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        public static final void bsO5Vo(MY3jR mY3jR, AAnYcst aAnYcst, CompoundButton compoundButton, boolean z10) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            if (!z10 || mY3jR.getLayoutPosition() == -1 || mY3jR.getLayoutPosition() >= aAnYcst.zPJpxWz().size()) {
                return;
            }
            Le.AAnYcst aAnYcstRjljd6i = aAnYcst.rjljd6i();
            Object obj = aAnYcst.zPJpxWz().get(mY3jR.getLayoutPosition());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            aAnYcstRjljd6i.xcLzV((String) obj);
        }

        public final void sMxPLer(String reasons, int i10) {
            Intrinsics.checkNotNullParameter(reasons, "reasons");
            this.njNibPNp.gmzPK.setText(reasons);
            PaytmRadioButtonV3 rbReasons = this.njNibPNp.gmzPK;
            Intrinsics.checkNotNullExpressionValue(rbReasons, "rbReasons");
            ExtensionsKt.rJCQt16(rbReasons, null, reasons, 1, null);
            if (i10 == this.vo5p9AUA.zPJpxWz().size() - 1) {
                View divider = this.njNibPNp.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(divider, "divider");
                ZKBAd.eszJ2B0a(divider);
            } else {
                View divider2 = this.njNibPNp.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(divider2, "divider");
                ZKBAd.osx7Pl0E(divider2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final AAnYcst aAnYcst, VI3TfJlk vI3TfJlk) {
            super(vI3TfJlk.getRoot());
            Intrinsics.checkNotNullParameter(vI3TfJlk, lqJkkIVotwJU.yQfJ);
            this.vo5p9AUA = aAnYcst;
            this.njNibPNp = vI3TfJlk;
            vI3TfJlk.gmzPK.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Oe.MY3jR
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    AAnYcst.MY3jR.bsO5Vo(this.njNibPNp, aAnYcst, compoundButton, z10);
                }
            });
        }
    }

    public AAnYcst(ArrayList reasonList, Le.AAnYcst reasonCommonListeners) {
        Intrinsics.checkNotNullParameter(reasonList, "reasonList");
        Intrinsics.checkNotNullParameter(reasonCommonListeners, "reasonCommonListeners");
        this.njNibPNp = reasonList;
        this.vo5p9AUA = reasonCommonListeners;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof MY3jR) {
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((MY3jR) holder).sMxPLer((String) obj, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VI3TfJlk vI3TfJlkELbhX59K = VI3TfJlk.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkELbhX59K, "inflate(...)");
        return new MY3jR(this, vI3TfJlkELbhX59K);
    }

    public final void qLLw0g(ArrayList reasonList) {
        Intrinsics.checkNotNullParameter(reasonList, "reasonList");
        int size = this.njNibPNp.size();
        this.njNibPNp.clear();
        if (size != 0) {
            notifyItemRangeRemoved(0, size);
        }
        this.njNibPNp.addAll(reasonList);
        notifyItemRangeInserted(0, reasonList.size());
    }

    public final Le.AAnYcst rjljd6i() {
        return this.vo5p9AUA;
    }

    public final ArrayList zPJpxWz() {
        return this.njNibPNp;
    }
}
