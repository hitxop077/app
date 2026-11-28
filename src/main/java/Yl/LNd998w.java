package Yl;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.common.utils.BgOcqi;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.paytm.recharge.model.utility.CJRUtilityAlertV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LNd998w extends p562sd.W7Cnq5 implements View.OnClickListener {
    public CJRActiveMetroTicketModel njNibPNp = null;
    public ProgressDialog vo5p9AUA = null;
    public AAnYcst gmzPK = null;
    public String zYD7SXW6 = null;
    public boolean xINpNt2d = false;
    public final int fdmP9GD = 109;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void nMgzJAb(String str, CJRActiveMetroTicketModel cJRActiveMetroTicketModel);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Ml.JQAVH {
        public MY3jR() {
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            LNd998w.this.removeProgressDialog();
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            if (cJRRechargeUtilities.isAuthError(networkCustomError)) {
                cJRRechargeUtilities.handleError(str, LNd998w.this.getActivity(), LNd998w.this, networkCustomError, true, 109, obj);
                return;
            }
            LNd998w.this.dismiss();
            if (networkCustomError != null) {
                cJRRechargeUtilities.handleError(str, LNd998w.this.getActivity(), null, networkCustomError, true, 3, obj);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            if (iJRPaytmDataModel != null) {
                CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) iJRPaytmDataModel;
                cJRActiveMetroTicketModel.setProductType(LNd998w.this.njNibPNp.getProductType());
                cJRActiveMetroTicketModel.setSource(LNd998w.this.njNibPNp.getSource());
                cJRActiveMetroTicketModel.setDestination(LNd998w.this.njNibPNp.getDestination());
                cJRActiveMetroTicketModel.setBalanceAmount(LNd998w.this.njNibPNp.getBalanceAmount());
                if (CJRMetroUtils.RFQ3AA8.TRIP_PASS.getValue().equalsIgnoreCase(LNd998w.this.njNibPNp.getProductType()) || CJRMetroUtils.MY3jR.TRIPPASS_10.getValue().equalsIgnoreCase(LNd998w.this.njNibPNp.getProductType()) || CJRMetroUtils.MY3jR.TRIPPASS_30.getValue().equalsIgnoreCase(LNd998w.this.njNibPNp.getProductType()) || CJRMetroUtils.MY3jR.TRIPPASS_45.getValue().equalsIgnoreCase(LNd998w.this.njNibPNp.getProductType()) || CJRMetroUtils.MY3jR.TRIPPASS.getValue().equalsIgnoreCase(LNd998w.this.njNibPNp.getProductType()) || CJRMetroUtils.RFQ3AA8.TP.getValue().equalsIgnoreCase(LNd998w.this.njNibPNp.getProductType())) {
                    try {
                        cJRActiveMetroTicketModel.setBalanceTrip_2(cJRActiveMetroTicketModel.getQrCodes().get(0).getBalanceTrip_2());
                    } catch (Exception e10) {
                        CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
                    }
                }
                CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
                companion.egsKh(cJRActiveMetroTicketModel, CJRRechargeUtilities.INSTANCE.getApplicationContext());
                net.one97.paytm.recharge.metro.utils.AAnYcst.xINpNt2d.eszJ2B0a(cJRActiveMetroTicketModel.getProductId(), companion.bsO5Vo(Collections.singletonList(cJRActiveMetroTicketModel)));
                if (LNd998w.this.gmzPK != null) {
                    LNd998w.this.gmzPK.nMgzJAb(LNd998w.this.getArguments().getString("operator"), cJRActiveMetroTicketModel);
                }
            } else {
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                if (cJRRechargeUtilities.getApplicationContext() != null && LNd998w.this.getActivity() != null && LNd998w.this.isAdded()) {
                    Toast.makeText(cJRRechargeUtilities.getApplicationContext(), LNd998w.this.getString(Gyx10a.try_again), 1).show();
                }
            }
            LNd998w.this.removeProgressDialog();
            LNd998w.this.dismiss();
        }
    }

    public static /* synthetic */ Unit lF33E(LNd998w lNd998w) {
        lNd998w.getClass();
        Ql.AAnYcst.eszJ2B0a.ivfTYNl(lNd998w.getActivity(), Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_CATEGORY_MUMBAI_METRO_QR, Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_QR_TICKET, "", "", "", "utility");
        return null;
    }

    public void aVvcBYIN() {
        ProgressDialog progressDialog = this.vo5p9AUA;
        if (progressDialog == null) {
            this.vo5p9AUA = ProgressDialog.show(getContext(), "", getString(Gyx10a.please_wait), true);
        } else {
            progressDialog.show();
        }
    }

    public void oBgel(AAnYcst aAnYcst) {
        this.gmzPK = aAnYcst;
    }

    public final void oXxpXY() {
        aVvcBYIN();
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        if (aAnYcstRtsRj.rjljd6i() == null) {
            aAnYcstRtsRj.n84TFkA9(new p451om.LNd998w());
        }
        aAnYcstRtsRj.rjljd6i().q1ORKN(p451om.N1vNRFSd.UNDEFINED.name());
        aAnYcstRtsRj.rjljd6i().zPJpxWz(p451om.MY3jR.METRO_GENERATE_TICKET.name());
        net.one97.paytm.recharge.metro.utils.MY3jR.eszJ2B0a("metro_generate_ticket", getContext(), this.njNibPNp.getPassId(), this.njNibPNp.getOrderId(), new MY3jR(), aAnYcstRtsRj);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 109) {
            if (i11 != 0) {
                oXxpXY();
            } else {
                BgOcqi.eszJ2B0a.zDWsfFRp(109);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == net.one97.paytm.recharge.VVpVRy.cancel_action) {
            dismiss();
            return;
        }
        if (id2 == net.one97.paytm.recharge.VVpVRy.btn_confirm) {
            if (!p497q7.Lx1jI.eGN7m5(getContext())) {
                p497q7.Lx1jI.vX83xAS8(getContext(), getContext().getString(Gyx10a.title_connection_problem), getContext().getString(Gyx10a.msg_connection_problem));
            } else {
                if (p025am.MY3jR.INSTANCE.validateIsAlreadyClicked(this)) {
                    return;
                }
                oXxpXY();
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, NUIvmoc.CustomOredrSummaryBottomSheetDialogTheme);
        p481pm.MY3jR.eszJ2B0a(new Function0() { // from class: Yl.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.lF33E(this.njNibPNp);
            }
        });
        if (getArguments() == null) {
            throw new RuntimeException("Argument expected");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(net.one97.paytm.recharge.SFMiYa.layout_generate_ticket_bottomsheet_dialog, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.title);
        TextView textView2 = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.heading);
        TextView textView3 = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.message);
        ImageView imageView = (ImageView) view.findViewById(net.one97.paytm.recharge.VVpVRy.cancel_action);
        TextView textView4 = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.btn_confirm);
        Bundle arguments = getArguments();
        this.njNibPNp = (CJRActiveMetroTicketModel) arguments.getSerializable(p497q7.SFMiYa.EXTRA_ACTIVE_METRO_TICKETS);
        CJRUtilityAlertV2 cJRUtilityAlertV2 = arguments.containsKey("extra_home_data") ? (CJRUtilityAlertV2) getArguments().getSerializable("extra_home_data") : null;
        if (arguments.containsKey("operator")) {
            this.zYD7SXW6 = getArguments().getString("operator");
        }
        if (arguments.containsKey("is_cancellable")) {
            this.xINpNt2d = arguments.getBoolean("is_cancellable");
        }
        textView.setText(CJRMetroUtils.eszJ2B0a.qLLw0g(getContext(), this.njNibPNp.getProductType(), this.njNibPNp.getSource(), this.njNibPNp.getDestination(), this.njNibPNp.getBalanceAmount(), false));
        if (cJRUtilityAlertV2 == null || TextUtils.isEmpty(cJRUtilityAlertV2.getHeading())) {
            textView2.setText(getContext().getString(Gyx10a.metro_confirmation_substitle));
        } else {
            textView2.setText(cJRUtilityAlertV2.getHeading());
        }
        if (cJRUtilityAlertV2 == null || TextUtils.isEmpty(cJRUtilityAlertV2.getPositive_btn_txt())) {
            textView4.setText(getContext().getString(Gyx10a.confirm_re));
        } else {
            textView4.setText(cJRUtilityAlertV2.getPositive_btn_txt());
        }
        if (!CJRMetroUtils.RFQ3AA8.SVP.getValue().equalsIgnoreCase(this.njNibPNp.getProductType())) {
            int balanceTrip_2 = this.njNibPNp.getBalanceTrip_2() - 1;
            String string = getContext().getString(Gyx10a.remaining_trips, Integer.valueOf(balanceTrip_2));
            int iIndexOf = string.indexOf(String.valueOf(balanceTrip_2));
            SpannableString spannableString = new SpannableString(string);
            if (iIndexOf != -1) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf, string.length(), 33);
            }
            textView3.setText(spannableString);
        } else if (cJRUtilityAlertV2 == null || TextUtils.isEmpty(cJRUtilityAlertV2.getMessage())) {
            textView3.setText(getContext().getString(Gyx10a.metro_svp_confirmation_message, this.zYD7SXW6));
        } else {
            textView3.setText(cJRUtilityAlertV2.getMessage());
        }
        imageView.setOnClickListener(this);
        textView4.setOnClickListener(this);
    }

    public void removeProgressDialog() {
        try {
            this.vo5p9AUA.dismiss();
        } catch (IllegalStateException e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }
}
