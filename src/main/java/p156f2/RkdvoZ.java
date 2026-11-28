package p156f2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.utils.GU39Hcg;
import com.paytm.android.chat.utils.JmXmcSi;
import java.util.List;
import p217h2.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RkdvoZ extends RecyclerView.GU39Hcg {
    public LNd998w gmzPK;
    public List njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ RFQ3AA8 njNibPNp;

        public AAnYcst(RFQ3AA8 rfq3aa8) {
            this.njNibPNp = rfq3aa8;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (JmXmcSi.eszJ2B0a() && this.njNibPNp.njNibPNp.gmzPK.getVisibility() == 0) {
                this.njNibPNp.njNibPNp.gmzPK.setChecked(!this.njNibPNp.njNibPNp.gmzPK.isChecked());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eszJ2B0a(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ int njNibPNp;

        public MY3jR(int i10) {
            this.njNibPNp = i10;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            ((Qq2TyU2J) RkdvoZ.this.njNibPNp.get(this.njNibPNp)).eLbhX59K(z10);
            String str = "";
            for (int i10 = 0; i10 < RkdvoZ.this.njNibPNp.size(); i10++) {
                if (((Qq2TyU2J) RkdvoZ.this.njNibPNp.get(i10)).aXYSYCVY()) {
                    str = str + ((Qq2TyU2J) RkdvoZ.this.njNibPNp.get(i10)).eszJ2B0a() + ",";
                }
            }
            RkdvoZ.this.gmzPK.eszJ2B0a(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final M2.JmXmcSi njNibPNp;

        public RFQ3AA8(M2.JmXmcSi jmXmcSi) {
            super(jmXmcSi.getRoot());
            this.njNibPNp = jmXmcSi;
        }
    }

    public RkdvoZ(List list, boolean z10) {
        this.njNibPNp = list;
        this.vo5p9AUA = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) gMtmhHQ;
        String strOsx7Pl0E = GU39Hcg.osx7Pl0E(null, ((Qq2TyU2J) this.njNibPNp.get(i10)).eszJ2B0a());
        rfq3aa8.njNibPNp.zYD7SXW6.setText(strOsx7Pl0E);
        rfq3aa8.njNibPNp.gmzPK.setChecked(((Qq2TyU2J) this.njNibPNp.get(i10)).aXYSYCVY());
        rfq3aa8.njNibPNp.gmzPK.setContentDescription(strOsx7Pl0E);
        rfq3aa8.njNibPNp.gmzPK.setOnCheckedChangeListener(new MY3jR(i10));
        rfq3aa8.itemView.setOnClickListener(new AAnYcst(rfq3aa8));
        if (this.vo5p9AUA) {
            rfq3aa8.njNibPNp.gmzPK.setVisibility(8);
        } else {
            rfq3aa8.njNibPNp.gmzPK.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new RFQ3AA8(M2.JmXmcSi.eLbhX59K(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void zPJpxWz(LNd998w lNd998w) {
        this.gmzPK = lNd998w;
    }
}
