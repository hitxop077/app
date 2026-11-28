package com.paytmbank.walletnew;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import com.google.gson.Gson;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.c;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class M extends AndroidViewModel {
    public androidx.databinding.JQAVH aunfN;
    public androidx.databinding.JQAVH bBHqyf;
    public double c7YX1WU9;
    public androidx.databinding.JQAVH cOkM2;
    public androidx.databinding.JQAVH ca3iT;
    public androidx.databinding.JQAVH dNE3s;
    public double egwiL;
    public androidx.databinding.JQAVH fdmP9GD;
    public U080F gmzPK;
    public androidx.databinding.JQAVH gzG2nSGx;
    public final String hPPIn;
    public androidx.databinding.JQAVH i2VlO;
    public double jac3rpKK;
    public androidx.databinding.JQAVH kEFka3;
    public androidx.databinding.JQAVH lw3QOa;
    public boolean lxTJQA;
    public androidx.databinding.JQAVH nhkrxQ;
    public FsJiNjAN njNibPNp;
    public androidx.databinding.JQAVH pz7TsV;
    public androidx.databinding.JQAVH qLTwSRg;
    public androidx.lifecycle.AfGFIA sRtu3PUY;
    public double unpHX;
    public Q1tGL vo5p9AUA;
    public androidx.databinding.JQAVH vskcqLTQ;
    public SubscriptionResponseBody xINpNt2d;
    public androidx.databinding.JQAVH xnFvJEz;
    public androidx.lifecycle.AfGFIA ytgMq;
    public PBOrderSummary zYD7SXW6;
    public androidx.databinding.JQAVH zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Qx6rZux1 {
        public final /* synthetic */ Context aXYSYCVY;

        public MY3jR(Context context) {
            this.aXYSYCVY = context;
        }

        @Override // com.paytmbank.walletnew.Qx6rZux1
        public void a() {
            M.this.vY04b(true);
            String prefWalletBalance = CJRWalletUtility.INSTANCE.getPrefWalletBalance(this.aXYSYCVY);
            if (TextUtils.isEmpty(prefWalletBalance)) {
                return;
            }
            androidx.lifecycle.AfGFIA afGFIAVZ7b2 = M.this.vZ7b2();
            Intrinsics.checkNotNull(prefWalletBalance);
            afGFIAVZ7b2.setValue(prefWalletBalance);
        }

        @Override // com.paytmbank.walletnew.Qx6rZux1
        public void a(String str, String str2) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.fdmP9GD = new androidx.databinding.JQAVH();
        this.vskcqLTQ = new androidx.databinding.JQAVH();
        this.pz7TsV = new androidx.databinding.JQAVH();
        this.dNE3s = new androidx.databinding.JQAVH();
        this.i2VlO = new androidx.databinding.JQAVH();
        this.zigsCJW = new androidx.databinding.JQAVH();
        this.ca3iT = new androidx.databinding.JQAVH();
        this.bBHqyf = new androidx.databinding.JQAVH();
        this.xnFvJEz = new androidx.databinding.JQAVH();
        this.cOkM2 = new androidx.databinding.JQAVH();
        this.sRtu3PUY = new androidx.lifecycle.AfGFIA();
        this.ytgMq = new androidx.lifecycle.AfGFIA();
        this.lw3QOa = new androidx.databinding.JQAVH();
        this.qLTwSRg = new androidx.databinding.JQAVH();
        this.kEFka3 = new androidx.databinding.JQAVH();
        this.nhkrxQ = new androidx.databinding.JQAVH();
        this.gzG2nSGx = new androidx.databinding.JQAVH();
        this.aunfN = new androidx.databinding.JQAVH();
        this.hPPIn = M.class.getSimpleName();
    }

    public final androidx.databinding.JQAVH aaT6EaG() {
        return this.xnFvJEz;
    }

    public final PBOrderSummary bbHLTg0() {
        return this.zYD7SXW6;
    }

    public final boolean cS1hSU() {
        Q1tGL q1tGL = this.vo5p9AUA;
        return q1tGL == Q1tGL.SUCCESS_DETAIL || q1tGL == Q1tGL.SUCCESS_INITIAL;
    }

    public final androidx.databinding.JQAVH dQccS3() {
        return this.pz7TsV;
    }

    public final double fxjjp3L() {
        return this.c7YX1WU9;
    }

    public final androidx.databinding.JQAVH hOufK() {
        return this.gzG2nSGx;
    }

    public final androidx.databinding.JQAVH hdY4U1I() {
        return this.kEFka3;
    }

    public final double hk3cm() {
        return this.jac3rpKK;
    }

    public final androidx.databinding.JQAVH i8UtiT() {
        return this.fdmP9GD;
    }

    public final androidx.databinding.JQAVH kHUok5hr() {
        return this.ca3iT;
    }

    public final androidx.databinding.JQAVH lAA5v0F() {
        return this.qLTwSRg;
    }

    public final androidx.databinding.JQAVH lLajV96G() {
        return this.zigsCJW;
    }

    public final androidx.databinding.JQAVH lRish() {
        return this.vskcqLTQ;
    }

    public final androidx.databinding.JQAVH m8rcW6() {
        return this.nhkrxQ;
    }

    public final androidx.lifecycle.AfGFIA mO2eijT() {
        return this.sRtu3PUY;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0163  */
    /* JADX WARN: Code duplicated, block: B:78:0x018a  */
    public final void mdZSo(Context context, SubscriptionResponseBody subscriptionResponseBody) {
        String string;
        Number balance;
        Intrinsics.checkNotNullParameter(context, "context");
        if (subscriptionResponseBody != null) {
            AddMoneyDetail addMoneyDetail = subscriptionResponseBody.getAddMoneyDetail();
            double dDoubleValue = (addMoneyDetail == null || (balance = addMoneyDetail.getBalance()) == null) ? 0.0d : balance.doubleValue();
            if (Double.compare(dDoubleValue, 0.0d) >= 0) {
                this.lxTJQA = true;
                androidx.lifecycle.AfGFIA afGFIA = this.ytgMq;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(dDoubleValue);
                afGFIA.setValue(sb2.toString());
            }
            if (!this.lxTJQA) {
                q621agW(getApplication());
            }
            this.xINpNt2d = subscriptionResponseBody;
            androidx.databinding.JQAVH jqavh = this.gzG2nSGx;
            Boolean bool = Boolean.FALSE;
            jqavh.set(bool);
            androidx.databinding.JQAVH jqavh2 = this.fdmP9GD;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = context.getString(KOcix7AQ.wallet_rs);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AddMoneyDetail addMoneyDetail2 = subscriptionResponseBody.getAddMoneyDetail();
            String str = String.format(string2, Arrays.copyOf(new Object[]{addMoneyDetail2 != null ? addMoneyDetail2.getAmount() : null}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            jqavh2.set(str);
            androidx.databinding.JQAVH jqavh3 = this.zigsCJW;
            c cVar = c.eszJ2B0a;
            SubscriptionDetail subscriptionDetail = subscriptionResponseBody.getSubscriptionDetail();
            jqavh3.set(cVar.dUI84(subscriptionDetail != null ? subscriptionDetail.getCreateTimestamp() : null, "hh:mm a, dd MMM yyyy"));
            androidx.databinding.JQAVH jqavh4 = this.ca3iT;
            String string3 = context.getString(KOcix7AQ.order_id);
            SubscriptionDetail subscriptionDetail2 = subscriptionResponseBody.getSubscriptionDetail();
            jqavh4.set(string3 + ": " + (subscriptionDetail2 != null ? subscriptionDetail2.getSubcriptionId() : null));
            AddMoneyDetail addMoneyDetail3 = subscriptionResponseBody.getAddMoneyDetail();
            if (!TextUtils.isEmpty(addMoneyDetail3 != null ? addMoneyDetail3.getWalletTxnId() : null)) {
                androidx.databinding.JQAVH jqavh5 = this.bBHqyf;
                String string4 = context.getString(KOcix7AQ.bank_transaction_id_);
                AddMoneyDetail addMoneyDetail4 = subscriptionResponseBody.getAddMoneyDetail();
                jqavh5.set(string4 + ": " + (addMoneyDetail4 != null ? addMoneyDetail4.getWalletTxnId() : null));
            }
            SubscriptionDetail subscriptionDetail3 = subscriptionResponseBody.getSubscriptionDetail();
            String bankName = subscriptionDetail3 != null ? subscriptionDetail3.getBankName() : null;
            SubscriptionDetail subscriptionDetail4 = subscriptionResponseBody.getSubscriptionDetail();
            String paymentMode = subscriptionDetail4 != null ? subscriptionDetail4.getPaymentMode() : null;
            if (paymentMode == null) {
                string = "";
            } else {
                int iHashCode = paymentMode.hashCode();
                if (iHashCode == 84238) {
                    string = "UPI";
                    if (!paymentMode.equals("UPI")) {
                        string = "";
                    }
                } else if (iHashCode != 2462282) {
                    if (iHashCode != 1280945827) {
                        if (iHashCode == 1878720662 && paymentMode.equals("CREDIT_CARD")) {
                            string = context.getString(KOcix7AQ.credit_card);
                        } else {
                            string = "";
                        }
                    } else if (paymentMode.equals("DEBIT_CARD")) {
                        string = context.getString(KOcix7AQ.debit_card);
                    } else {
                        string = "";
                    }
                } else if (paymentMode.equals("PPBL")) {
                    string = context.getString(KOcix7AQ.net_banking);
                } else {
                    string = "";
                }
            }
            Intrinsics.checkNotNull(string);
            if (TextUtils.isEmpty(bankName)) {
                bankName = "";
            } else if (!TextUtils.isEmpty(string)) {
                bankName = bankName + " - " + string;
            } else if (bankName == null) {
                bankName = "";
            }
            this.kEFka3.set(bankName);
            this.nhkrxQ.set(bool);
        }
    }

    public final void n40GqHTQ(U080F u080f) {
        this.gmzPK = u080f;
    }

    public final double p5ixf7A() {
        return this.egwiL;
    }

    public final void pRC4y(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.sRtu3PUY.postValue(Integer.valueOf(view.getId()));
    }

    public final U080F pYrsb() {
        return this.gmzPK;
    }

    public final void q621agW(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CjtBh.eszJ2B0a.eLbhX59K(getApplication(), new MY3jR(context));
    }

    public final androidx.databinding.JQAVH rGuJugJ() {
        return this.dNE3s;
    }

    public final androidx.databinding.JQAVH rOicYIrx() {
        return this.bBHqyf;
    }

    public final FsJiNjAN t6NhO2() {
        return this.njNibPNp;
    }

    public final void ueK9oLv(Q1tGL q1tGL) {
        this.vo5p9AUA = q1tGL;
    }

    public final void vY04b(boolean z10) {
        this.lxTJQA = z10;
    }

    public final androidx.lifecycle.AfGFIA vZ7b2() {
        return this.ytgMq;
    }

    public final double vtWRdB6() {
        return this.unpHX;
    }

    public final void wsnPLH(Context context, PBOrderSummary response) {
        String str;
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        CJRFullFillmentObject fullFillmentOject;
        ArrayList<CJROrderedCart> orderedCartList2;
        CJROrderedCart cJROrderedCart2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        PBOrderSummary pBOrderSummary = this.zYD7SXW6;
        if (pBOrderSummary != null && pBOrderSummary.getOrderedCartList() != null) {
            PBOrderSummary pBOrderSummary2 = this.zYD7SXW6;
            Double dValueOf = null;
            if (((pBOrderSummary2 == null || (orderedCartList2 = pBOrderSummary2.getOrderedCartList()) == null || (cJROrderedCart2 = orderedCartList2.get(0)) == null) ? null : cJROrderedCart2.getFullFillmentOject()) != null) {
                PBOrderSummary pBOrderSummary3 = this.zYD7SXW6;
                if (pBOrderSummary3 != null && (orderedCartList = pBOrderSummary3.getOrderedCartList()) != null && (cJROrderedCart = orderedCartList.get(0)) != null && (fullFillmentOject = cJROrderedCart.getFullFillmentOject()) != null) {
                    dValueOf = Double.valueOf(fullFillmentOject.getBalance());
                }
                Intrinsics.checkNotNull(dValueOf);
                if (Double.compare(dValueOf.doubleValue(), 0.0d) >= 0) {
                    this.lxTJQA = true;
                    androidx.lifecycle.AfGFIA afGFIA = this.ytgMq;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(dValueOf);
                    afGFIA.setValue(sb2.toString());
                }
            }
        }
        if (!this.lxTJQA) {
            q621agW(getApplication());
        }
        this.zYD7SXW6 = response;
        this.unpHX = response.getGrandTotal();
        if (response.getOrderedCartList() == null || response.getOrderedCartList().size() <= 0) {
            this.c7YX1WU9 = this.unpHX;
        } else {
            this.c7YX1WU9 = response.getOrderedCartList().get(0).getTotalPrice();
            Map<String, String> rechargeConfiguration = response.getOrderedCartList().get(0).getRechargeConfiguration();
            if (rechargeConfiguration != null) {
                try {
                    if (rechargeConfiguration.containsKey("conv_fee")) {
                        String str2 = rechargeConfiguration.get("conv_fee");
                        Intrinsics.checkNotNull(str2);
                        this.jac3rpKK = Double.parseDouble(str2);
                    } else if (rechargeConfiguration.containsKey("rcf")) {
                        String str3 = rechargeConfiguration.get("rcf");
                        Intrinsics.checkNotNull(str3);
                        this.jac3rpKK = Double.parseDouble(str3);
                    }
                    this.unpHX = this.c7YX1WU9 + this.jac3rpKK;
                    this.njNibPNp = (FsJiNjAN) new Gson().fromJson(new Gson().toJson(response.getOrderedCartList().get(0).getMetaDataResponse()), FsJiNjAN.class);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        if (this.jac3rpKK == 0.0d) {
            this.gzG2nSGx.set(Boolean.FALSE);
        } else {
            this.gzG2nSGx.set(Boolean.TRUE);
            this.egwiL = (this.jac3rpKK * ((double) 100)) / this.c7YX1WU9;
        }
        try {
            androidx.databinding.JQAVH jqavh = this.fdmP9GD;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = context.getString(KOcix7AQ.wallet_rs);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str4 = String.format(string, Arrays.copyOf(new Object[]{Integer.parseInt((String) StringsKt.split$default((CharSequence) String.valueOf(this.c7YX1WU9), new String[]{"."}, false, 0, 6, (Object) null).get(1)) == 0 ? Integer.valueOf((int) this.c7YX1WU9) : Double.valueOf(this.c7YX1WU9)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            jqavh.set(str4);
        } catch (Exception e11) {
            e11.getMessage();
        }
        androidx.databinding.JQAVH jqavh2 = this.vskcqLTQ;
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        int i10 = KOcix7AQ.wallet_rs;
        String string2 = context.getString(i10);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str5 = String.format(string2, Arrays.copyOf(new Object[]{new DecimalFormat("#########.##").format(this.unpHX)}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        jqavh2.set(str5);
        androidx.databinding.JQAVH jqavh3 = this.pz7TsV;
        String string3 = context.getString(i10);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str6 = String.format(string3, Arrays.copyOf(new Object[]{new DecimalFormat("#########.##").format(this.jac3rpKK)}, 1));
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        jqavh3.set(str6);
        c cVar = c.eszJ2B0a;
        if (cVar.eImdmIyv()) {
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.GTM_KEY_UAM_CC_CHARGES_PERCENTAGE);
            if (TextUtils.isEmpty(stringfromGTM)) {
                stringfromGTM = context.getString(KOcix7AQ.charges_);
            }
            androidx.databinding.JQAVH jqavh4 = this.dNE3s;
            Intrinsics.checkNotNull(stringfromGTM);
            String str7 = String.format(stringfromGTM, Arrays.copyOf(new Object[]{new DecimalFormat("#########").format(this.egwiL) + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE}, 1));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            jqavh4.set(str7);
        } else {
            String stringfromGTM2 = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.GTM_KEY_UAM_CC_CHARGES);
            if (TextUtils.isEmpty(stringfromGTM2)) {
                stringfromGTM2 = context.getString(KOcix7AQ.charges_without_percent);
            }
            this.dNE3s.set(stringfromGTM2);
        }
        this.cOkM2.set(response.getPaymentText());
        this.i2VlO.set(context.getString(KOcix7AQ.rupees_only, Si68Zh.aXYSYCVY(String.valueOf(this.c7YX1WU9))));
        this.zigsCJW.set(cVar.dUI84(response.getCreatedAt(), "hh:mm a, dd MMM yyyy"));
        if (response.getPaymentInfo() != null && response.getPaymentInfo().size() > 0) {
            CJROrderSummaryPayment cJROrderSummaryPayment = response.getPaymentInfo().get(0);
            this.ca3iT.set(context.getString(KOcix7AQ.order_id) + ": " + cJROrderSummaryPayment.getOrderId());
            if (!TextUtils.isEmpty(cJROrderSummaryPayment.getBankTransactionId())) {
                this.bBHqyf.set(context.getString(KOcix7AQ.bank_transaction_id_) + ": " + cJROrderSummaryPayment.getBankTransactionId());
            }
            String paymentBank = cJROrderSummaryPayment.getPaymentBank();
            if (StringsKt.equals(paymentBank, "ppbl", true)) {
                paymentBank = context.getString(KOcix7AQ.paytm_payment_bank);
            }
            String string4 = "";
            if (TextUtils.isEmpty(paymentBank)) {
                str = "";
            } else {
                str = paymentBank + " - ";
            }
            String paymentMethod = cJROrderSummaryPayment.getPaymentMethod();
            if (paymentMethod != null) {
                int iHashCode = paymentMethod.hashCode();
                if (iHashCode != 2144) {
                    if (iHashCode != 2175) {
                        if (iHashCode != 2484) {
                            if (iHashCode == 84238 && paymentMethod.equals("UPI")) {
                                string4 = "UPI";
                            }
                        } else if (paymentMethod.equals("NB")) {
                            string4 = context.getString(KOcix7AQ.net_banking);
                        }
                    } else if (paymentMethod.equals("DC")) {
                        string4 = context.getString(KOcix7AQ.debit_card);
                    }
                } else if (paymentMethod.equals("CC")) {
                    string4 = context.getString(KOcix7AQ.credit_card);
                }
            }
            this.kEFka3.set(str + string4);
        }
        if (response.getOrderedCartList() != null && response.getOrderedCartList().size() > 0) {
            CJROrderedCart cJROrderedCart3 = response.getOrderedCartList().get(0);
            if (TextUtils.isEmpty(cJROrderedCart3.getPromoCode())) {
                this.nhkrxQ.set(Boolean.FALSE);
            } else {
                this.nhkrxQ.set(Boolean.TRUE);
                this.lw3QOa.set(cJROrderedCart3.getPromoCode());
                this.qLTwSRg.set(cJROrderedCart3.getPromoText());
            }
        }
        if (cS1hSU()) {
            this.aunfN.set(context.getString(KOcix7AQ.net_paid));
        } else {
            this.aunfN.set(context.getString(KOcix7AQ.uam_p2b_net_payable));
        }
    }

    public final androidx.databinding.JQAVH xaBTL6e() {
        return this.lw3QOa;
    }

    public final androidx.databinding.JQAVH zY0gbzI() {
        return this.cOkM2;
    }

    public final androidx.databinding.JQAVH znIff() {
        return this.aunfN;
    }
}
