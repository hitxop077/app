package net.one97.paytm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.RoboTextView;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.CJRMerchantEntity;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SvaBAkIt extends RecyclerView.GU39Hcg {
    public Context gmzPK;
    public List njNibPNp;
    public ArqY6z vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RecyclerView.GMtmhHQ {
        public RoboTextView gmzPK;
        public RoboTextView njNibPNp;
        public RoboTextView vo5p9AUA;

        public AAnYcst(View view) {
            super(view);
            this.njNibPNp = (RoboTextView) view.findViewById(R.id.linked_merchant_name);
            this.vo5p9AUA = (RoboTextView) view.findViewById(R.id.linked_merchant_logo);
            this.gmzPK = (RoboTextView) view.findViewById(R.id.delinkmerchant_tv);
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
            ArrayList arrayList = new ArrayList();
            arrayList.add(((CJRMerchantEntity) SvaBAkIt.this.njNibPNp.get(this.njNibPNp)).getClientName());
            SvaBAkIt.this.mTWLV("delink_clicked", arrayList);
            SvaBAkIt.this.vo5p9AUA.lLajV96G(((CJRMerchantEntity) SvaBAkIt.this.njNibPNp.get(this.njNibPNp)).getClientId(), ((CJRMerchantEntity) SvaBAkIt.this.njNibPNp.get(this.njNibPNp)).getClientName(), this.njNibPNp);
        }
    }

    public SvaBAkIt(List list, ArqY6z arqY6z, Context context) {
        this.njNibPNp = list;
        this.vo5p9AUA = arqY6z;
        this.gmzPK = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mTWLV(String str, ArrayList arrayList) {
        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this.gmzPK, "apps_linked_with_paytm", str, arrayList, null, "/apps_linked_with_paytm", "oauth", null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.njNibPNp;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst aAnYcst, int i10) {
        aAnYcst.njNibPNp.setText(((CJRMerchantEntity) this.njNibPNp.get(i10)).getClientName());
        aAnYcst.vo5p9AUA.setText(String.valueOf(((CJRMerchantEntity) this.njNibPNp.get(i10)).getClientName().trim().charAt(0)));
        aAnYcst.gmzPK.setOnClickListener(new MY3jR(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new AAnYcst(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.linked_merchant_item, viewGroup, false));
    }
}
