package p156f2;

import M2.O5Z56VT6;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.utils.JmXmcSi;
import java.util.List;
import p217h2.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class LksRT6 extends RecyclerView.GU39Hcg {
    public final Context gmzPK;
    public List njNibPNp;
    public RFQ3AA8 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RecyclerView.GMtmhHQ {
        public final O5Z56VT6 njNibPNp;

        public AAnYcst(O5Z56VT6 o5z56vt6) {
            super(o5z56vt6.getRoot());
            this.njNibPNp = o5z56vt6;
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
            if (JmXmcSi.eszJ2B0a()) {
                LksRT6.this.vo5p9AUA.eszJ2B0a(this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a(int i10);
    }

    public LksRT6(Context context, List list) {
        this.gmzPK = context;
        this.njNibPNp = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        AAnYcst aAnYcst = (AAnYcst) gMtmhHQ;
        aAnYcst.njNibPNp.xINpNt2d.setText(TextUtils.isEmpty(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName()) ? ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtName() : ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName());
        if (((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone() == null || "".equals(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone())) {
            aAnYcst.njNibPNp.gmzPK.setUI(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtPic(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone());
        } else {
            String[] strArrSplit = ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone().split(",");
            if (strArrSplit.length > 0) {
                aAnYcst.njNibPNp.gmzPK.setUI(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtPic(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtName(), strArrSplit[0]);
            } else {
                aAnYcst.njNibPNp.gmzPK.setUI(((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtPic(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getPtName(), ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean().getContactPhone());
            }
        }
        aAnYcst.itemView.setOnClickListener(new MY3jR(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new AAnYcst(O5Z56VT6.eLbhX59K(LayoutInflater.from(this.gmzPK), viewGroup, false));
    }

    public void qLLw0g(RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA = rfq3aa8;
    }

    public void zPJpxWz(List list) {
        this.njNibPNp = list;
        notifyDataSetChanged();
    }
}
