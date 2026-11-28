package p156f2;

import M2.AXWzg4r;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.utils.JmXmcSi;
import java.util.ArrayList;
import java.util.List;
import p217h2.BgOcqi;
import p217h2.QLaNltKD;
import p217h2.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class IMpOqqn extends RecyclerView.GU39Hcg {
    public LNd998w gmzPK;
    public List njNibPNp;
    public N1vNRFSd vo5p9AUA;
    public boolean xINpNt2d;
    public final Context zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ BgOcqi njNibPNp;

        public AAnYcst(BgOcqi bgOcqi) {
            this.njNibPNp = bgOcqi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!JmXmcSi.eszJ2B0a() || this.njNibPNp == null) {
                return;
            }
            IMpOqqn.this.gmzPK.eszJ2B0a(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eszJ2B0a(BgOcqi bgOcqi);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RkdvoZ.LNd998w {
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // f2.RkdvoZ.LNd998w
        public void eszJ2B0a(String str) {
            IMpOqqn.this.vo5p9AUA.eszJ2B0a(this.eszJ2B0a, str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void eszJ2B0a(int i10, String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final AXWzg4r njNibPNp;

        public RFQ3AA8(AXWzg4r aXWzg4r) {
            super(aXWzg4r.getRoot());
            this.njNibPNp = aXWzg4r;
        }
    }

    public IMpOqqn(Context context, List list) {
        this.zYD7SXW6 = context;
        this.njNibPNp = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) gMtmhHQ;
        BgOcqi sendContactBean = ((QLaNltKD) this.njNibPNp.get(i10)).getSendContactBean();
        rfq3aa8.njNibPNp.fdmP9GD.setText(sendContactBean.getContactName());
        rfq3aa8.njNibPNp.gmzPK.setUI(sendContactBean.getPtPic(), sendContactBean.getContactName(), sendContactBean.getPtName(), sendContactBean.getContactPhone());
        String[] strArrSplit = sendContactBean.getContactPhone().split(",");
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (i11 == 0) {
                arrayList.add(new Qq2TyU2J(strArrSplit[i11], true));
            } else {
                arrayList.add(new Qq2TyU2J(strArrSplit[i11], false));
            }
        }
        RkdvoZ rkdvoZ = new RkdvoZ(arrayList, this.xINpNt2d);
        rfq3aa8.njNibPNp.zYD7SXW6.setLayoutManager(new LinearLayoutManager(this.zYD7SXW6));
        rfq3aa8.njNibPNp.zYD7SXW6.setAdapter(rkdvoZ);
        rkdvoZ.zPJpxWz(new MY3jR(i10));
        if (this.xINpNt2d) {
            rfq3aa8.njNibPNp.xINpNt2d.setVisibility(0);
        } else {
            rfq3aa8.njNibPNp.xINpNt2d.setVisibility(8);
        }
        rfq3aa8.njNibPNp.xINpNt2d.setOnClickListener(new AAnYcst(sendContactBean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new RFQ3AA8(AXWzg4r.eLbhX59K(LayoutInflater.from(this.zYD7SXW6), viewGroup, false));
    }

    public void q1ORKN(LNd998w lNd998w) {
        this.gmzPK = lNd998w;
    }

    public void qLLw0g(boolean z10) {
        this.xINpNt2d = z10;
    }

    public void uTIfLNK0(N1vNRFSd n1vNRFSd) {
        this.vo5p9AUA = n1vNRFSd;
    }
}
