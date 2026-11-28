package net.one97.paytm.nativesdk.transcation.viewmodel;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.transcation.listners.TranscationStatusListner;
import net.one97.paytm.nativesdk.transcation.view.TranscationStatus;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class TranscationStatusViewmodel extends BaseViewModel {
    private String amount;
    public JQAVH decimalAmount;
    private TranscationStatusListner listner;
    private Context mContext;
    public JQAVH rsAmount;
    private String status;
    public JQAVH transcationStatus;

    public TranscationStatusViewmodel(Context context, String str, TranscationStatusListner transcationStatusListner) {
        super(context, null);
        this.rsAmount = new JQAVH();
        this.decimalAmount = new JQAVH();
        this.transcationStatus = new JQAVH();
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.mContext = context;
            this.amount = jSONObject.getString(SDKConstants.AI_TXN_AMOUNT);
            this.status = jSONObject.getString("STATUS");
        } catch (Exception unused) {
            this.amount = MerchantBL.getMerchantInstance().getAmount();
            this.status = "invalid";
        }
        this.listner = transcationStatusListner;
        setAmountToView();
        setTranscationStatus();
    }

    private void setAmountToView() {
        if (!this.amount.contains(".")) {
            this.rsAmount.set(this.mContext.getString(R.string.pg_rupee_symbol) + " " + this.amount);
            this.decimalAmount.set(".00");
            return;
        }
        JQAVH jqavh = this.rsAmount;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mContext.getString(R.string.pg_rupee_symbol));
        sb2.append(" ");
        String str = this.amount;
        sb2.append(str.substring(0, str.indexOf(".")));
        jqavh.set(sb2.toString());
        JQAVH jqavh2 = this.decimalAmount;
        String str2 = this.amount;
        jqavh2.set(str2.substring(str2.indexOf("."), this.amount.length()));
    }

    private void setTranscationStatus() {
        String str = this.status;
        TranscationStatus transcationStatus = TranscationStatus.TXN_SUCCESS;
        if (str.equalsIgnoreCase(transcationStatus.name())) {
            this.transcationStatus.set(this.mContext.getString(R.string.pg_paid_successfully));
            this.listner.onTranscationStatus(transcationStatus.getStatus());
            return;
        }
        String str2 = this.status;
        TranscationStatus transcationStatus2 = TranscationStatus.TXN_FAILURE;
        if (str2.equalsIgnoreCase(transcationStatus2.name())) {
            this.transcationStatus.set(this.mContext.getString(R.string.pg_failure));
            this.listner.onTranscationStatus(transcationStatus2.getStatus());
            return;
        }
        String str3 = this.status;
        TranscationStatus transcationStatus3 = TranscationStatus.PENDING;
        if (str3.equalsIgnoreCase(transcationStatus3.name())) {
            this.transcationStatus.set(this.mContext.getString(R.string.pg_pending));
            this.listner.onTranscationStatus(transcationStatus3.getStatus());
        } else {
            this.transcationStatus.set(this.status);
            this.listner.onTranscationStatus(TranscationStatus.UNKNOWN.getStatus());
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
