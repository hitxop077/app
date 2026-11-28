package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.c;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XuBSeWFS implements WOb5wBB {
    public final String fdmP9GD;
    public final JnqQe gmzPK;
    public final String njNibPNp = "AddMoneyToGvStatusPresenter";
    public final Cp3LsT0 vo5p9AUA;
    public final String xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements DuP75 {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            Cp3LsT0 cp3LsT0 = XuBSeWFS.this.vo5p9AUA;
            if (cp3LsT0 != null) {
                cp3LsT0.updateGvBalance(-1.0d);
            }
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBCashWallet");
            NTSBUX ntsbux = (NTSBUX) pBNetworkDataModel;
            if (ntsbux.a() != null) {
                CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
                double addMoneyAndGvCombineBalance = cJRWalletUtility.getAddMoneyAndGvCombineBalance(ntsbux.a());
                AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                cJRWalletUtility.setPrefWalletAndGvBalance(companion.getAddMoneyListener().getApplicationContext(), addMoneyAndGvCombineBalance);
                Double paytmBalance = cJRWalletUtility.getPaytmBalance(ntsbux.a());
                double dDoubleValue = paytmBalance != null ? paytmBalance.doubleValue() : 0.0d;
                String strD = ntsbux.a().d();
                Intrinsics.checkNotNullExpressionValue(strD, "getWalletGrade(...)");
                if (!p497q7.IJQvNt.aXYSYCVY(strD)) {
                    cJRWalletUtility.setWalletGrade(companion.getAddMoneyListener().getApplicationContext(), ntsbux.a().d());
                }
                Cp3LsT0 cp3LsT0 = XuBSeWFS.this.vo5p9AUA;
                if (cp3LsT0 != null) {
                    cp3LsT0.updateGvBalance(dDoubleValue);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements DuP75 {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            Cp3LsT0 cp3LsT0 = XuBSeWFS.this.vo5p9AUA;
            if (cp3LsT0 != null) {
                cp3LsT0.showLoader(false);
            }
            XuBSeWFS.this.zPJpxWz();
        }

        /* JADX WARN: Code duplicated, block: B:48:0x0110  */
        /* JADX WARN: Code duplicated, block: B:67:0x014d  */
        /* JADX WARN: Code duplicated, block: B:89:0x01bf  */
        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            String ppiDetailsId;
            String str;
            String str2;
            String str3;
            String paymentBank;
            String paymentMethod;
            String str4;
            String str5;
            String str6;
            Cp3LsT0 cp3LsT0;
            Cp3LsT0 cp3LsT1;
            String str7;
            Cp3LsT0 cp3LsT2 = XuBSeWFS.this.vo5p9AUA;
            if (cp3LsT2 != null) {
                cp3LsT2.showLoader(false);
            }
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBOrderSummary");
            PBOrderSummary pBOrderSummary = (PBOrderSummary) pBNetworkDataModel;
            CJROrderedCart cJROrderedCart = pBOrderSummary.getOrderedCartList().get(0);
            Intrinsics.checkNotNullExpressionValue(cJROrderedCart, "get(...)");
            CJROrderedCart cJROrderedCart2 = cJROrderedCart;
            CJROrderSummaryProductDetail productDetail = cJROrderedCart2.getProductDetail();
            Intrinsics.checkNotNullExpressionValue(productDetail, "getProductDetail(...)");
            String strUTIfLNK0 = XuBSeWFS.this.uTIfLNK0(productDetail);
            int orderStatus = pBOrderSummary.getOrderStatus();
            String itemStatus = cJROrderedCart2.getItemStatus();
            Intrinsics.checkNotNullExpressionValue(itemStatus, "getItemStatus(...)");
            double totalPrice = cJROrderedCart2.getTotalPrice();
            String id2 = pBOrderSummary.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            if (cJROrderedCart2.getFullFillmentOject() != null) {
                try {
                    ppiDetailsId = cJROrderedCart2.getFullFillmentOject().getPpiDetailsId();
                    try {
                        cJROrderedCart2.getFullFillmentOject().getBalance();
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                    }
                } catch (Exception e11) {
                    e = e11;
                    ppiDetailsId = null;
                }
            } else {
                ppiDetailsId = null;
            }
            if (TextUtils.isEmpty(ppiDetailsId)) {
                ppiDetailsId = c.eszJ2B0a.sMxPLer(pBOrderSummary.getCreatedAt());
            }
            String str8 = ppiDetailsId;
            String strRtsRj = c.eszJ2B0a.rtsRj(pBOrderSummary.getCreatedAt());
            if (cJROrderedCart2.getRechargeConfiguration() != null) {
                Map<String, String> rechargeConfiguration = cJROrderedCart2.getRechargeConfiguration();
                if (rechargeConfiguration == null || (str = rechargeConfiguration.get("comment")) == null) {
                    str = "";
                }
                Map<String, String> rechargeConfiguration2 = cJROrderedCart2.getRechargeConfiguration();
                if (rechargeConfiguration2 == null || (str2 = rechargeConfiguration2.get("name")) == null) {
                    str2 = "";
                }
                Map<String, String> rechargeConfiguration3 = cJROrderedCart2.getRechargeConfiguration();
                str3 = (rechargeConfiguration3 == null || (str7 = rechargeConfiguration3.get(AddMoneyDeepLinkConstant.QUERY_PARAMETER_TARGET_MOBILE)) == null) ? "" : str7;
            } else {
                str = "";
                str2 = str;
                str3 = str2;
            }
            if (pBOrderSummary.getPaymentInfo() == null) {
                paymentBank = "";
                paymentMethod = paymentBank;
                str4 = paymentMethod;
            } else {
                ArrayList<CJROrderSummaryPayment> paymentInfo = pBOrderSummary.getPaymentInfo();
                Integer numValueOf = paymentInfo != null ? Integer.valueOf(paymentInfo.size()) : null;
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 0) {
                    CJROrderSummaryPayment cJROrderSummaryPayment = pBOrderSummary.getPaymentInfo().get(0);
                    Intrinsics.checkNotNullExpressionValue(cJROrderSummaryPayment, "get(...)");
                    CJROrderSummaryPayment cJROrderSummaryPayment2 = cJROrderSummaryPayment;
                    String bankTransactionId = cJROrderSummaryPayment2.getBankTransactionId();
                    paymentBank = cJROrderSummaryPayment2.getPaymentBank();
                    paymentMethod = cJROrderSummaryPayment2.getPaymentMethod();
                    str4 = bankTransactionId;
                } else {
                    paymentBank = "";
                    paymentMethod = paymentBank;
                    str4 = paymentMethod;
                }
            }
            String paymentText = pBOrderSummary.getPaymentText();
            if (orderStatus == 1) {
                str5 = str;
                str6 = str2;
                cp3LsT0 = XuBSeWFS.this.vo5p9AUA;
                if (cp3LsT0 != null) {
                    cp3LsT0.onPendingOrder(totalPrice, str5, id2, str8, strRtsRj, str6, str3, paymentBank, paymentMethod, str4, paymentText);
                }
            } else if (orderStatus == 2) {
                String str9 = str;
                if (StringsKt.contains$default((CharSequence) AddMoneyConstants.FULLFILLMENT_PENDING_STATUS, (CharSequence) itemStatus, false, 2, (Object) null)) {
                    Cp3LsT0 cp3LsT3 = XuBSeWFS.this.vo5p9AUA;
                    if (cp3LsT3 != null) {
                        cp3LsT3.onFullfillmentFailedOrder(totalPrice, str9, id2, str8, strRtsRj, str2, str3, paymentBank, paymentMethod, str4);
                    }
                } else {
                    String str10 = str2;
                    if (StringsKt.contains$default((CharSequence) AddMoneyConstants.FULLFILLMENT_SUCCESS_STATUS, (CharSequence) itemStatus, false, 2, (Object) null)) {
                        Cp3LsT0 cp3LsT4 = XuBSeWFS.this.vo5p9AUA;
                        if (cp3LsT4 != null) {
                            cp3LsT4.onSuccessfulOrder(strUTIfLNK0, totalPrice, str9, id2, str8, strRtsRj, str10, str3, paymentBank, paymentMethod, str4);
                        }
                    } else if (StringsKt.contains$default((CharSequence) AddMoneyConstants.FULLFILLMENT_FAILED_STATUS, (CharSequence) itemStatus, false, 2, (Object) null)) {
                        cp3LsT1 = XuBSeWFS.this.vo5p9AUA;
                        if (cp3LsT1 != null) {
                            paymentText = XuBSeWFS.this.vo5p9AUA.getFullFillmentFailedMessage();
                            cp3LsT1.onFailedOrder(totalPrice, str9, id2, str8, strRtsRj, str10, str3, paymentBank, paymentMethod, str4, paymentText);
                        }
                    } else {
                        cp3LsT1 = XuBSeWFS.this.vo5p9AUA;
                        if (cp3LsT1 != null) {
                            cp3LsT1.onFailedOrder(totalPrice, str9, id2, str8, strRtsRj, str10, str3, paymentBank, paymentMethod, str4, paymentText);
                        }
                    }
                }
            } else if (orderStatus == 3) {
                str5 = str;
                str6 = str2;
                cp3LsT0 = XuBSeWFS.this.vo5p9AUA;
                if (cp3LsT0 != null) {
                    cp3LsT0.onPendingOrder(totalPrice, str5, id2, str8, strRtsRj, str6, str3, paymentBank, paymentMethod, str4, paymentText);
                }
            } else if (orderStatus == 4 || orderStatus == 5 || orderStatus == 8) {
                String str11 = str;
                String str12 = str2;
                Cp3LsT0 cp3LsT5 = XuBSeWFS.this.vo5p9AUA;
                if (cp3LsT5 != null) {
                    cp3LsT5.onFailedOrder(totalPrice, str11, id2, str8, strRtsRj, str12, str3, paymentBank, paymentMethod, str4, paymentText);
                }
            } else {
                Cp3LsT0 cp3LsT6 = XuBSeWFS.this.vo5p9AUA;
                if (cp3LsT6 != null) {
                    cp3LsT6.onPendingOrder(totalPrice, str, id2, str8, strRtsRj, str2, str3, paymentBank, paymentMethod, str4, paymentText);
                }
            }
            XuBSeWFS.this.zPJpxWz();
        }
    }

    public XuBSeWFS(Cp3LsT0 cp3LsT0, JnqQe jnqQe, String str, String str2, boolean z10) {
        this.xINpNt2d = str;
        this.fdmP9GD = str2;
        this.vo5p9AUA = cp3LsT0;
        this.gmzPK = jnqQe;
        this.zYD7SXW6 = z10;
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void destroy() {
        JnqQe jnqQe = this.gmzPK;
        if (jnqQe != null) {
            jnqQe.a(this.njNibPNp);
        }
    }

    public final void rjljd6i() {
        Cp3LsT0 cp3LsT0 = this.vo5p9AUA;
        if (cp3LsT0 != null) {
            cp3LsT0.showLoader(true);
        }
        JnqQe jnqQe = this.gmzPK;
        if (jnqQe != null) {
            jnqQe.uTIfLNK0(new MY3jR(), this.njNibPNp, this.xINpNt2d, this.zYD7SXW6);
        }
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void start() {
        rjljd6i();
    }

    public final String uTIfLNK0(CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        if (cJROrderSummaryProductDetail == null) {
            return "";
        }
        CJRAttributes attributes = cJROrderSummaryProductDetail.getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
        if (TextUtils.isEmpty(attributes.getRedemptionPointPrice())) {
            return "";
        }
        String redemptionPointPrice = attributes.getRedemptionPointPrice();
        Intrinsics.checkNotNullExpressionValue(redemptionPointPrice, "getRedemptionPointPrice(...)");
        return redemptionPointPrice;
    }

    public final void zPJpxWz() {
        JnqQe jnqQe = this.gmzPK;
        if (jnqQe != null) {
            jnqQe.mK94T(new AAnYcst(), this.njNibPNp);
        }
    }
}
