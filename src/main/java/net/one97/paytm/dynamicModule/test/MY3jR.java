package net.one97.paytm.dynamicModule.test;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR extends RecyclerView.GU39Hcg {
    public InterfaceC1621MY3jR gmzPK;
    public Context njNibPNp;
    public ArrayList vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RecyclerView.GMtmhHQ {
        public TextView njNibPNp;
        public Switch vo5p9AUA;

        public AAnYcst(View view) {
            super(view);
            this.njNibPNp = (TextView) view.findViewById(R.id.tv_module_name);
            this.vo5p9AUA = (Switch) view.findViewById(R.id.sw_toggle_install);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.dynamicModule.test.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1621MY3jR {
        void eszJ2B0a(boolean z10, String str);
    }

    public MY3jR(Context context, ArrayList arrayList, InterfaceC1621MY3jR interfaceC1621MY3jR) {
        this.njNibPNp = context;
        this.vo5p9AUA = arrayList;
        this.gmzPK = interfaceC1621MY3jR;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        final AAnYcst aAnYcst = (AAnYcst) gMtmhHQ;
        aAnYcst.njNibPNp.setText(((p228hd.AAnYcst) this.vo5p9AUA.get(i10)).eszJ2B0a());
        aAnYcst.vo5p9AUA.setChecked(((p228hd.AAnYcst) this.vo5p9AUA.get(i10)).aXYSYCVY());
        aAnYcst.vo5p9AUA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: hd.MY3jR
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.zPJpxWz(aAnYcst, compoundButton, z10);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new AAnYcst(LayoutInflater.from(this.njNibPNp).inflate(R.layout.item_module, viewGroup, false));
    }

    public void qLLw0g(ArrayList arrayList) {
        this.vo5p9AUA = arrayList;
        notifyDataSetChanged();
    }

    public final /* synthetic */ void zPJpxWz(AAnYcst aAnYcst, CompoundButton compoundButton, boolean z10) {
        if (compoundButton.isPressed()) {
            this.gmzPK.eszJ2B0a(z10, aAnYcst.njNibPNp.getText().toString());
        }
    }
}
