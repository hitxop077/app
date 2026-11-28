package Di;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends RecyclerView.GU39Hcg {
    public String dNE3s;
    public String fdmP9GD;
    public String gmzPK;
    public int i2VlO;
    public final ArrayList njNibPNp;
    public String pz7TsV;
    public MY3jR vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final Li.U080F njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Li.U080F binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.njNibPNp = binding;
        }

        public final Li.U080F n84TFkA9() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void asrpyB(int i10, JQAVH jqavh, boolean z10);
    }

    public RFQ3AA8(ArrayList dataSet, MY3jR mListener) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.njNibPNp = dataSet;
        this.vo5p9AUA = mListener;
        this.gmzPK = "";
        this.zYD7SXW6 = "";
        this.xINpNt2d = "";
        this.fdmP9GD = "";
        this.vskcqLTQ = "";
        this.pz7TsV = "";
        this.dNE3s = "";
    }

    public static final void q1ORKN(RFQ3AA8 rfq3aa8, int i10, View view) {
        MY3jR mY3jR = rfq3aa8.vo5p9AUA;
        Object obj = rfq3aa8.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        mY3jR.asrpyB(i10, (JQAVH) obj, false);
    }

    public static final void uTIfLNK0(RFQ3AA8 rfq3aa8, int i10, View view) {
        rfq3aa8.i2VlO = i10;
        rfq3aa8.notifyDataSetChanged();
        MY3jR mY3jR = rfq3aa8.vo5p9AUA;
        Object obj = rfq3aa8.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        mY3jR.asrpyB(i10, (JQAVH) obj, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst viewHolder, int i10) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        qLLw0g(viewHolder.n84TFkA9(), i10);
    }

    public final void qLLw0g(Li.U080F u080f, final int i10) {
        u080f.vo5p9AUA.setSelected(false);
        if (i10 == this.njNibPNp.size() - 1) {
            u080f.fdmP9GD.setVisibility(4);
        }
        this.gmzPK = ((JQAVH) this.njNibPNp.get(i10)).getAddress1();
        this.zYD7SXW6 = ((JQAVH) this.njNibPNp.get(i10)).getAddress2();
        this.xINpNt2d = ((JQAVH) this.njNibPNp.get(i10)).getState();
        this.fdmP9GD = ((JQAVH) this.njNibPNp.get(i10)).getPin();
        this.vskcqLTQ = ((JQAVH) this.njNibPNp.get(i10)).getCity();
        this.pz7TsV = ((JQAVH) this.njNibPNp.get(i10)).getName();
        this.dNE3s = ((JQAVH) this.njNibPNp.get(i10)).getMobile();
        String str = this.gmzPK;
        if (!TextUtils.isEmpty(this.zYD7SXW6)) {
            str = str + "," + this.zYD7SXW6;
        }
        if (!TextUtils.isEmpty(this.vskcqLTQ)) {
            str = str + "," + this.vskcqLTQ;
        }
        if (!TextUtils.isEmpty(this.xINpNt2d)) {
            str = str + "," + this.xINpNt2d;
        }
        if (!TextUtils.isEmpty(this.fdmP9GD)) {
            str = str + "," + this.fdmP9GD;
        }
        u080f.xINpNt2d.setText(str);
        u080f.gmzPK.setText(this.pz7TsV);
        u080f.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Di.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.q1ORKN(this.njNibPNp, i10, view);
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: Di.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.uTIfLNK0(this.njNibPNp, i10, view);
            }
        };
        if (i10 == this.i2VlO) {
            u080f.vo5p9AUA.setChecked(true);
        } else if (u080f.vo5p9AUA.isChecked()) {
            u080f.vo5p9AUA.setChecked(false);
        }
        u080f.vo5p9AUA.setOnClickListener(onClickListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Li.U080F u080fELbhX59K = Li.U080F.eLbhX59K(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(u080fELbhX59K, "inflate(...)");
        return new AAnYcst(u080fELbhX59K);
    }
}
