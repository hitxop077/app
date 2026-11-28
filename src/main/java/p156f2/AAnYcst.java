package p156f2;

import M2.VI3TfJlk;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.utils.JmXmcSi;
import java.util.List;
import p217h2.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AAnYcst extends RecyclerView.GU39Hcg {
    public final Context gmzPK;
    public List njNibPNp;
    public RFQ3AA8 vo5p9AUA;
    public String zYD7SXW6 = "";
    public String xINpNt2d = "";

    /* JADX INFO: renamed from: f2.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1361AAnYcst extends RecyclerView.GMtmhHQ {
        public final VI3TfJlk njNibPNp;

        public C1361AAnYcst(VI3TfJlk vI3TfJlk) {
            super(vI3TfJlk.getRoot());
            this.njNibPNp = vI3TfJlk;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ int njNibPNp;

        public MY3jR(int i10) {
            this.njNibPNp = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!JmXmcSi.eszJ2B0a() || ((QLaNltKD) AAnYcst.this.njNibPNp.get(this.njNibPNp)).isSelect()) {
                return;
            }
            ((QLaNltKD) AAnYcst.this.njNibPNp.get(this.njNibPNp)).setSelect(true);
            AAnYcst.this.vo5p9AUA.eszJ2B0a((QLaNltKD) AAnYcst.this.njNibPNp.get(this.njNibPNp));
            AAnYcst.this.notifyItemChanged(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a(QLaNltKD qLaNltKD);
    }

    public AAnYcst(Context context, List list) {
        this.gmzPK = context;
        this.njNibPNp = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public void jAM6dcNA(String str) {
        this.xINpNt2d = str;
    }

    public void mTWLV(RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA = rfq3aa8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        qLLw0g(gMtmhHQ, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new C1361AAnYcst(VI3TfJlk.eLbhX59K(LayoutInflater.from(this.gmzPK), viewGroup, false));
    }

    public final int q1ORKN(String str, String str2) {
        if (str == null) {
            return -1;
        }
        return str.toLowerCase().indexOf(str2.toLowerCase());
    }

    public final void qLLw0g(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        C1361AAnYcst c1361AAnYcst = (C1361AAnYcst) gMtmhHQ;
        if (this.zYD7SXW6.isEmpty() || ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName() == null) {
            c1361AAnYcst.njNibPNp.xINpNt2d.setText(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName());
        } else {
            int iQ1ORKN = q1ORKN(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName(), this.zYD7SXW6);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName());
            if (iQ1ORKN != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(1), iQ1ORKN, this.zYD7SXW6.length() + iQ1ORKN, 34);
            }
            c1361AAnYcst.njNibPNp.xINpNt2d.setText(spannableStringBuilder);
        }
        if (((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone() == null || "".equals(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone())) {
            c1361AAnYcst.njNibPNp.gmzPK.setUI(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtPic(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone());
        } else {
            String[] strArrSplit = ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone().split(",");
            if (strArrSplit.length > 0) {
                c1361AAnYcst.njNibPNp.gmzPK.setUI(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtPic(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtName(), strArrSplit[0]);
            } else {
                c1361AAnYcst.njNibPNp.gmzPK.setUI(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtPic(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone());
            }
        }
        c1361AAnYcst.njNibPNp.zYD7SXW6.setVisibility(((QLaNltKD) this.njNibPNp.get(i10)).isSelect() ? 0 : 8);
        c1361AAnYcst.itemView.setOnClickListener(new MY3jR(i10));
        String str = this.xINpNt2d;
        if (str == null || "".equals(str)) {
            return;
        }
        for (String str2 : this.xINpNt2d.split(",")) {
            if (((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactId() != null && str2.equals(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactId())) {
                c1361AAnYcst.njNibPNp.zYD7SXW6.setVisibility(0);
            }
        }
    }

    public void rJCQt16(String str) {
        this.zYD7SXW6 = str;
    }

    public void uTIfLNK0(List list) {
        this.njNibPNp = list;
        notifyDataSetChanged();
    }
}
