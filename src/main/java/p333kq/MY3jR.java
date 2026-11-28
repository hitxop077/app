package p333kq;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.scanner.utils.AXWzg4r;
import p497q7.SFMiYa;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR extends HicDZW {
    public Switch njNibPNp;
    public LinearLayout vo5p9AUA;

    /* JADX INFO: renamed from: kq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1529MY3jR implements CompoundButton.OnCheckedChangeListener {
        public C1529MY3jR() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            p454op.MY3jR.d3penA(MY3jR.this.getActivity(), z10);
        }
    }

    public static String ekiPo(Context context) {
        return AXWzg4r.aXYSYCVY(context.getApplicationContext()).bsO5Vo("kyc_state", "", true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.njNibPNp = (Switch) getView().findViewById(R.id.refund_toggle_button);
        this.vo5p9AUA = (LinearLayout) getView().findViewById(R.id.root_layout);
        this.njNibPNp.setChecked(p454op.MY3jR.zPJpxWz(getActivity()));
        this.njNibPNp.setOnCheckedChangeListener(new C1529MY3jR());
        this.vo5p9AUA.setVisibility(8);
        try {
            SFMiYa.AAnYcst[] aAnYcstArrValues = SFMiYa.AAnYcst.values();
            String strEkiPo = ekiPo(getActivity().getApplicationContext());
            String str = "";
            for (SFMiYa.AAnYcst aAnYcst : aAnYcstArrValues) {
                if (strEkiPo != null && (strEkiPo.equalsIgnoreCase(aAnYcst.getWalletUserState()) || strEkiPo.equalsIgnoreCase(aAnYcst.getv2UserState()))) {
                    str = aAnYcst.getv2UserState();
                }
            }
            String[] strArrSplit = GTMLoader.pGHyP().aXYSYCVY().split(",");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return;
            }
            for (String str2 : strArrSplit) {
                if (str2.equalsIgnoreCase(str)) {
                    this.vo5p9AUA.setVisibility(0);
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_add_money_refund, (ViewGroup) null);
    }
}
