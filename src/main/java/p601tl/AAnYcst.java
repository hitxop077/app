package p601tl;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.quick_pay.DeleteQuickPayResponse;
import net.one97.paytm.common.entity.quick_pay.QuickPayAddResponse;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.quick_pay.SupportingData;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.quickpay.activity.QuickPaymentEditActivity;
import net.one97.paytm.quickpay.activity.SetReminderActivity;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.OhhnIqrf;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AAnYcst extends W7Cnq5 implements View.OnClickListener {
    public RelativeLayout bBHqyf;
    public FragmentManager ca3iT;
    public RelativeLayout fdmP9GD;
    public View gmzPK;
    public p570sl.RFQ3AA8 njNibPNp;
    public Context vo5p9AUA;
    public ProgressDialog vskcqLTQ;
    public RelativeLayout xINpNt2d;
    public StandingInstructionList zYD7SXW6;
    public String zigsCJW;
    public final int pz7TsV = 1;
    public final int dNE3s = 4;
    public int i2VlO = 0;
    public String xnFvJEz = "Something went wrong";
    public String cOkM2 = "Error";

    /* JADX INFO: renamed from: tl.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2267AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ String njNibPNp;

        public C2267AAnYcst(String str) {
            this.njNibPNp = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            AAnYcst.this.removeProgressDialog();
            N1vNRFSd.eszJ2B0a(AAnYcst.this.vo5p9AUA, AAnYcst.this.cOkM2, AAnYcst.this.xnFvJEz);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            AAnYcst.this.removeProgressDialog();
            if (!(iJRPaytmDataModel instanceof QuickPayAddResponse)) {
                N1vNRFSd.eszJ2B0a(AAnYcst.this.vo5p9AUA, AAnYcst.this.cOkM2, AAnYcst.this.xnFvJEz);
                return;
            }
            QuickPayAddResponse quickPayAddResponse = (QuickPayAddResponse) iJRPaytmDataModel;
            if (quickPayAddResponse.getResponseCode() != 200) {
                String responseMessage = quickPayAddResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    responseMessage = AAnYcst.this.xnFvJEz;
                }
                N1vNRFSd.eszJ2B0a(AAnYcst.this.vo5p9AUA, AAnYcst.this.cOkM2, responseMessage);
                return;
            }
            AAnYcst.this.zYD7SXW6.setStartDate(this.njNibPNp);
            Toast.makeText(AAnYcst.this.vo5p9AUA, AAnYcst.this.i2VlO == 4 ? "Reminder deleted Successfully" : "Reminder disabled Successfully", 1).show();
            p540rl.MY3jR.eszJ2B0a(AAnYcst.this.vo5p9AUA, AAnYcst.this.zYD7SXW6);
            net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().jAM6dcNA(AAnYcst.this.zYD7SXW6);
            if (AAnYcst.this.i2VlO == 4 && AAnYcst.this.njNibPNp != null) {
                AAnYcst.this.njNibPNp.eszJ2B0a(4);
            }
            AAnYcst.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements p570sl.AAnYcst {
        public MY3jR() {
        }

        @Override // p570sl.AAnYcst
        public void eszJ2B0a(int i10) {
            if (i10 == 1) {
                AAnYcst.this.yhZm6();
            } else {
                AAnYcst.this.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements PaytmCommonApiListener {
        public RFQ3AA8() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            AAnYcst.this.removeProgressDialog();
            N1vNRFSd.eszJ2B0a(AAnYcst.this.vo5p9AUA, AAnYcst.this.cOkM2, AAnYcst.this.xnFvJEz);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            AAnYcst.this.removeProgressDialog();
            if (!(iJRPaytmDataModel instanceof DeleteQuickPayResponse)) {
                N1vNRFSd.eszJ2B0a(AAnYcst.this.vo5p9AUA, AAnYcst.this.cOkM2, AAnYcst.this.xnFvJEz);
                return;
            }
            DeleteQuickPayResponse deleteQuickPayResponse = (DeleteQuickPayResponse) iJRPaytmDataModel;
            if (deleteQuickPayResponse.getResponseCode() != 200) {
                String responseMessage = deleteQuickPayResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    responseMessage = AAnYcst.this.xnFvJEz;
                }
                N1vNRFSd.eszJ2B0a(AAnYcst.this.vo5p9AUA, AAnYcst.this.cOkM2, responseMessage);
                return;
            }
            AAnYcst.this.zYD7SXW6.setStatus(JQAVH.DEACTIVATE.getStatus());
            p540rl.MY3jR.eszJ2B0a(AAnYcst.this.vo5p9AUA, AAnYcst.this.zYD7SXW6);
            net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().jAM6dcNA(AAnYcst.this.zYD7SXW6);
            AAnYcst.this.dismiss();
            if (AAnYcst.this.njNibPNp != null) {
                AAnYcst.this.njNibPNp.eszJ2B0a(2);
            }
            Toast.makeText(AAnYcst.this.vo5p9AUA, "Deleted Successfully", 1).show();
        }
    }

    private void eKMa02P(String str, String str2, String str3) {
        try {
            LNd998w.tLvuDX9(this.vo5p9AUA, Ac.RFQ3AA8.GTM_EVENT_CATEGORY_MYPAYMENTS, str, str2, str3, null, Ac.RFQ3AA8.GTM_APPVIEW_SUCCESS_SCREEN_LOADS, "homescreen");
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    private void initViews() {
        this.fdmP9GD = (RelativeLayout) this.gmzPK.findViewById(R.id.rlDisableReminder);
        this.xINpNt2d = (RelativeLayout) this.gmzPK.findViewById(R.id.rlDeleteReminder);
        this.bBHqyf = (RelativeLayout) this.gmzPK.findViewById(R.id.rlSet);
    }

    public static AAnYcst ncaY0ovd(p570sl.RFQ3AA8 rfq3aa8, StandingInstructionList standingInstructionList, FragmentManager fragmentManager) {
        AAnYcst aAnYcst = new AAnYcst();
        aAnYcst.njNibPNp = rfq3aa8;
        aAnYcst.zigsCJW = standingInstructionList.getId();
        aAnYcst.zYD7SXW6 = standingInstructionList;
        aAnYcst.ca3iT = fragmentManager;
        return aAnYcst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeProgressDialog() {
        ProgressDialog progressDialog = this.vskcqLTQ;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.vskcqLTQ.dismiss();
        this.vskcqLTQ = null;
    }

    private void showProgressDialog(Context context, String str) {
        if (context == null) {
            return;
        }
        ProgressDialog progressDialog = this.vskcqLTQ;
        if (progressDialog == null || !progressDialog.isShowing()) {
            ProgressDialog progressDialog2 = new ProgressDialog(context);
            this.vskcqLTQ = progressDialog2;
            try {
                progressDialog2.setProgressStyle(0);
                this.vskcqLTQ.setMessage(str);
                this.vskcqLTQ.setCancelable(false);
                this.vskcqLTQ.setCanceledOnTouchOutside(false);
                this.vskcqLTQ.show();
            } catch (Exception unused) {
            }
        }
    }

    public final void awwDYus() {
        this.fdmP9GD.setVisibility(8);
        boolean enablePaymentsReminder = this.zYD7SXW6.getEnablePaymentsReminder();
        this.xINpNt2d.setVisibility(enablePaymentsReminder ? 0 : 8);
        this.bBHqyf.setVisibility(enablePaymentsReminder ? 8 : 0);
    }

    public final void kizXFy() {
        eKMa02P("set_reminder_option_clicked", "edit", this.zYD7SXW6.getSupportingData().getTagName());
        Intent intent = new Intent(this.vo5p9AUA, (Class<?>) SetReminderActivity.class);
        intent.putExtra("is_update", true);
        intent.putExtra(SFMiYa.TAG_URL, this.zYD7SXW6.getSupportingData().getTagUrl());
        intent.putExtra(SFMiYa.TAG_NAME, this.zYD7SXW6.getSupportingData().getTagName());
        intent.putExtra("si_id", Long.parseLong(this.zigsCJW));
        Context context = this.vo5p9AUA;
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, 1002);
        }
    }

    public final void nZA6mbkU(int i10) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("updateQuickPaymentUrl");
        if (URLUtil.isValidUrl(strMO2eijT)) {
            String str = strMO2eijT + "?siId=" + this.zYD7SXW6.getId() + "&type=QUICK_PAYMENTS";
            HashMap map = new HashMap();
            map.put("Authorization", O0DWnU.oZ7qYn(this.vo5p9AUA));
            map.put("Content-Type", "application/json");
            try {
                this.zYD7SXW6.setType("QUICK_PAYMENTS");
                if (i10 == 4) {
                    this.i2VlO = 4;
                    this.zYD7SXW6.setEnablePaymentsReminder(false);
                    this.zYD7SXW6.setMarkedAsPaid(false);
                    this.zYD7SXW6.setReminderDateIndex(null);
                    this.zYD7SXW6.setReminderFrequency(null);
                    this.zYD7SXW6.setReminderDayOfWeek(null);
                    this.zYD7SXW6.setReminderFrequency(null);
                } else if (i10 == 1) {
                    this.i2VlO = 1;
                    this.zYD7SXW6.setEnablePaymentsReminder(false);
                }
                String startDate = this.zYD7SXW6.getStartDate();
                this.zYD7SXW6.getNextReminderDate();
                this.zYD7SXW6.setStartDate(null);
                this.zYD7SXW6.setNextReminderDate(null);
                JSONObject jSONObject = new JSONObject(new Gson().toJson(this.zYD7SXW6));
                if (p497q7.LNd998w.dhljW(this.vo5p9AUA)) {
                    Context context = this.vo5p9AUA;
                    showProgressDialog(context, context.getResources().getString(R.string.upi_intent_loading_text));
                    dismiss();
                    LNd998w.aXYSYCVY(this.vo5p9AUA, str, new C2267AAnYcst(startDate), map, null, CJRCommonNetworkCall.MethodType.PUT, jSONObject.toString(), new QuickPayAddResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.vo5p9AUA = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.ivCross) {
            dismiss();
            return;
        }
        if (id2 == R.id.rlEdit) {
            Intent intent = new Intent(this.vo5p9AUA, (Class<?>) QuickPaymentEditActivity.class);
            intent.putExtra("entity", this.zYD7SXW6);
            Context context = this.vo5p9AUA;
            if (context instanceof Activity) {
                ((Activity) context).startActivityForResult(intent, 1001);
            }
            dismiss();
            return;
        }
        if (id2 == R.id.rlDisableReminder) {
            nZA6mbkU(1);
            return;
        }
        if (id2 == R.id.rlDeleteReminder) {
            nZA6mbkU(4);
            return;
        }
        if (id2 != R.id.rlDeleteFastforwardPayment) {
            if (id2 == R.id.rlSet) {
                kizXFy();
                dismiss();
                return;
            }
            return;
        }
        MY3jR mY3jR = new MY3jR();
        SupportingData supportingData = this.zYD7SXW6.getSupportingData();
        String beneficiaryName = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        String tagName = supportingData != null ? this.zYD7SXW6.getSupportingData().getTagName() : SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        if (this.zYD7SXW6.getSupportingData() != null) {
            beneficiaryName = this.zYD7SXW6.getSupportingData().getBeneficiaryName();
        }
        p601tl.MY3jR mY3jRWPmIc = p601tl.MY3jR.wPmIc(mY3jR, tagName, beneficiaryName, 1);
        OhhnIqrf.eszJ2B0a(AAnYcst.class, "confirmDeleteBotoomSheet");
        mY3jRWPmIc.show(this.ca3iT.rtsRj(), (String) null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.quick_pay_bottom_edit_payment, (ViewGroup) null);
        this.gmzPK = viewInflate;
        viewInflate.findViewById(R.id.ivCross).setOnClickListener(this);
        this.gmzPK.findViewById(R.id.rlEdit).setOnClickListener(this);
        this.gmzPK.findViewById(R.id.rlDisableReminder).setOnClickListener(this);
        this.gmzPK.findViewById(R.id.rlDeleteReminder).setOnClickListener(this);
        this.gmzPK.findViewById(R.id.rlDeleteFastforwardPayment).setOnClickListener(this);
        this.gmzPK.findViewById(R.id.rlSet).setOnClickListener(this);
        initViews();
        this.zYD7SXW6 = p540rl.MY3jR.ivfTYNl(this.vo5p9AUA);
        awwDYus();
        return this.gmzPK;
    }

    public final void yhZm6() {
        HashMap map = new HashMap();
        map.put("Authorization", O0DWnU.oZ7qYn(this.vo5p9AUA));
        map.put("Content-Type", "application/json");
        String str = GTMLoader.pGHyP().mO2eijT("deactivateQuickPaymentUrl") + "?siId=" + this.zYD7SXW6.getId() + "&siType=QUICK_PAYMENTS";
        if (p497q7.LNd998w.dhljW(this.vo5p9AUA)) {
            Context context = this.vo5p9AUA;
            showProgressDialog(context, context.getResources().getString(R.string.loading_edit_bottomheet));
            LNd998w.aXYSYCVY(this.vo5p9AUA, str, new RFQ3AA8(), map, null, CJRCommonNetworkCall.MethodType.PUT, null, new DeleteQuickPayResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }
}
