package Yl;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.widgets.widget.CJRProceedWidgetV8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class SFMiYa extends p562sd.HicDZW {
    public static int fdmP9GD = 0;
    public static int pz7TsV = 2;
    public static int vskcqLTQ = 1;
    public static String xINpNt2d = "SFMiYa";
    public View.OnClickListener njNibPNp;
    public CJRProceedWidgetV8 vo5p9AUA;
    public boolean gmzPK = false;
    public int zYD7SXW6 = fdmP9GD;

    public void catQJwg() {
        CJRProceedWidgetV8 cJRProceedWidgetV8 = this.vo5p9AUA;
        if (cJRProceedWidgetV8 != null) {
            cJRProceedWidgetV8.zDWsfFRp();
        }
    }

    public void ekiPo(View.OnClickListener onClickListener) {
        this.njNibPNp = onClickListener;
    }

    public void fNlKEW8() {
        CJRProceedWidgetV8 cJRProceedWidgetV8 = this.vo5p9AUA;
        if (cJRProceedWidgetV8 != null) {
            cJRProceedWidgetV8.osx7Pl0E();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof View.OnClickListener) {
            this.njNibPNp = (View.OnClickListener) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            if (getArguments().containsKey(p497q7.SFMiYa.KEY_TYPE)) {
                this.zYD7SXW6 = getArguments().getInt(p497q7.SFMiYa.KEY_TYPE);
            }
            if (getArguments().containsKey("hasNoOfflineTickets")) {
                this.gmzPK = getArguments().getBoolean("hasNoOfflineTickets");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(net.one97.paytm.recharge.SFMiYa.layout_offline_data, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.njNibPNp = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        if (aAnYcstRtsRj.rjljd6i() == null) {
            aAnYcstRtsRj.n84TFkA9(new p451om.LNd998w());
        }
        aAnYcstRtsRj.rjljd6i().q1ORKN(p451om.N1vNRFSd.NO_CONNECTION.name());
        ZQB7k.eszJ2B0a.eTQUrp(aAnYcstRtsRj);
        TextView textView = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.no_connection_header);
        TextView textView2 = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.no_connection_msg);
        TextView textView3 = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.see_offline_ticket);
        CJRProceedWidgetV8 cJRProceedWidgetV8 = (CJRProceedWidgetV8) view.findViewById(net.one97.paytm.recharge.VVpVRy.retry_button);
        this.vo5p9AUA = cJRProceedWidgetV8;
        cJRProceedWidgetV8.setProceedBtnText(getString(Gyx10a.recharge_retry_bill_payment));
        this.vo5p9AUA.setOnClickListener(this.njNibPNp);
        int i10 = this.zYD7SXW6;
        if (i10 == vskcqLTQ) {
            if (this.gmzPK) {
                textView.setText(getString(Gyx10a.no_offline_header_msg));
                textView2.setText(getString(Gyx10a.no_offline_msg));
                textView3.setVisibility(8);
            }
            textView3.setOnClickListener(this.njNibPNp);
            return;
        }
        if (i10 == pz7TsV) {
            textView3.setVisibility(8);
            return;
        }
        textView3.setVisibility(8);
        if (p025am.MY3jR.INSTANCE.validateIsAlreadyClicked(this)) {
            return;
        }
        textView3.setOnClickListener(this.njNibPNp);
    }
}
