package Kf;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.moneytransfer.postpayment.view.MTPostTxnV2;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static final C0107MY3jR eszJ2B0a = new C0107MY3jR(null);

    /* JADX INFO: renamed from: Kf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0107MY3jR {
        public /* synthetic */ C0107MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0044  */
        /* JADX WARN: Code duplicated, block: B:22:0x0048 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x004a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0051  */
        /* JADX WARN: Code duplicated, block: B:28:0x005b  */
        /* JADX WARN: Code duplicated, block: B:29:0x005e  */
        /* JADX WARN: Code duplicated, block: B:32:0x0069  */
        /* JADX WARN: Code duplicated, block: B:34:0x0092  */
        /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:46:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:57:0x00df  */
        /* JADX WARN: Code duplicated, block: B:58:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:62:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:69:0x010a  */
        /* JADX WARN: Code duplicated, block: B:72:0x012b  */
        public final MTSDKPostPaymentResponse aXYSYCVY(IJRPaytmDataModel dataModel, String str, String uniqueKey, String str2, Integer num, boolean z10, Integer num2, long j10, String str3, String str4, boolean z11, boolean z12, boolean z13, boolean z14, String str5, String str6, boolean z15, boolean z16) {
            String str7;
            String str8;
            String str9;
            Object mobileAppData;
            CWlPQz9u cWlPQz9u;
            CWlPQz9u.MY3jR details;
            String strValueOf;
            CWlPQz9u.MY3jR details2;
            String status;
            CWlPQz9u.MY3jR details3;
            String rrn;
            CWlPQz9u.MY3jR details4;
            String message;
            CWlPQz9u.MY3jR details5;
            String seqNo;
            CWlPQz9u.MY3jR details6;
            String seqNo2;
            CWlPQz9u.MY3jR details7;
            String ifsc;
            CWlPQz9u.MY3jR.GU39Hcg payeeDetails;
            String amount;
            String flowType = str2;
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            if (uniqueKey.length() == 0) {
                return null;
            }
            if (flowType.equals(QrScanSessionLogger.ACTION_OTHERS)) {
                flowType = "P2P";
            }
            String str10 = flowType;
            String str11 = "UPI";
            if (z12) {
                str8 = "UPI_LITE";
            } else if (z11) {
                str8 = "CC_ON_UPI";
            } else {
                if (!z13) {
                    if (z15) {
                        str8 = GAConstants.GV;
                    } else {
                        str7 = "UPI";
                    }
                    if (z13) {
                        str11 = "BALANCE";
                    } else if (z15) {
                        str11 = "Giftvoucher Balance";
                    }
                    str9 = str11;
                    if (dataModel instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                        return null;
                    }
                    mobileAppData = ((net.one97.paytm.pluginupi.common.model.AAnYcst) dataModel).getMobileAppData();
                    if (mobileAppData instanceof CWlPQz9u) {
                        cWlPQz9u = (CWlPQz9u) mobileAppData;
                    } else {
                        cWlPQz9u = null;
                    }
                    MTPostTxnV2.INSTANCE.eszJ2B0a();
                    Objects.toString(cWlPQz9u);
                    if (cWlPQz9u == null) {
                        return new MTSDKPostPaymentResponse(str9, str10, String.valueOf(str5), "PENDING", j10, null, null, null, str, uniqueKey, uniqueKey, uniqueKey, num, num2, z10, str4, null, str7, z14, str6, Boolean.valueOf(z16));
                    }
                    details = cWlPQz9u.getDetails();
                    if (details != null || (amount = details.getAmount()) == null || (strValueOf = amount.toString()) == null) {
                        strValueOf = String.valueOf(str5);
                    }
                    String str12 = strValueOf;
                    details2 = cWlPQz9u.getDetails();
                    if (details2 != null) {
                        status = details2.getStatus();
                    } else {
                        status = null;
                    }
                    Intrinsics.checkNotNull(status);
                    details3 = cWlPQz9u.getDetails();
                    if (details3 != null) {
                        rrn = details3.getRrn();
                    } else {
                        rrn = null;
                    }
                    details4 = cWlPQz9u.getDetails();
                    if (details4 != null) {
                        message = details4.getMessage();
                    } else {
                        message = null;
                    }
                    details5 = cWlPQz9u.getDetails();
                    if (details5 != null) {
                        seqNo = details5.getSeqNo();
                    } else {
                        seqNo = null;
                    }
                    details6 = cWlPQz9u.getDetails();
                    if (details6 != null) {
                        seqNo2 = details6.getSeqNo();
                    } else {
                        seqNo2 = null;
                    }
                    C0107MY3jR c0107MY3jR = MY3jR.eszJ2B0a;
                    details7 = cWlPQz9u.getDetails();
                    if (details7 != null || (payeeDetails = details7.getPayeeDetails()) == null) {
                        ifsc = null;
                    } else {
                        ifsc = payeeDetails.getIfsc();
                    }
                    return new MTSDKPostPaymentResponse(str9, str10, str12, status, j10, rrn, null, message, str, uniqueKey, seqNo, seqNo2, num, num2, z10, str4, c0107MY3jR.eszJ2B0a(ifsc, str3), str7, z14, str6, Boolean.valueOf(z16));
                }
                str8 = "WALLET";
            }
            str7 = str8;
            if (z13) {
                str11 = "BALANCE";
            } else if (z15) {
                str11 = "Giftvoucher Balance";
            }
            str9 = str11;
            if (dataModel instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                return null;
            }
            mobileAppData = ((net.one97.paytm.pluginupi.common.model.AAnYcst) dataModel).getMobileAppData();
            if (mobileAppData instanceof CWlPQz9u) {
                cWlPQz9u = (CWlPQz9u) mobileAppData;
            } else {
                cWlPQz9u = null;
            }
            MTPostTxnV2.INSTANCE.eszJ2B0a();
            Objects.toString(cWlPQz9u);
            if (cWlPQz9u == null) {
                return new MTSDKPostPaymentResponse(str9, str10, String.valueOf(str5), "PENDING", j10, null, null, null, str, uniqueKey, uniqueKey, uniqueKey, num, num2, z10, str4, null, str7, z14, str6, Boolean.valueOf(z16));
            }
            details = cWlPQz9u.getDetails();
            if (details != null) {
                strValueOf = String.valueOf(str5);
            } else {
                strValueOf = String.valueOf(str5);
            }
            String str13 = strValueOf;
            details2 = cWlPQz9u.getDetails();
            if (details2 != null) {
                status = details2.getStatus();
            } else {
                status = null;
            }
            Intrinsics.checkNotNull(status);
            details3 = cWlPQz9u.getDetails();
            if (details3 != null) {
                rrn = details3.getRrn();
            } else {
                rrn = null;
            }
            details4 = cWlPQz9u.getDetails();
            if (details4 != null) {
                message = details4.getMessage();
            } else {
                message = null;
            }
            details5 = cWlPQz9u.getDetails();
            if (details5 != null) {
                seqNo = details5.getSeqNo();
            } else {
                seqNo = null;
            }
            details6 = cWlPQz9u.getDetails();
            if (details6 != null) {
                seqNo2 = details6.getSeqNo();
            } else {
                seqNo2 = null;
            }
            C0107MY3jR c0107MY3jR2 = MY3jR.eszJ2B0a;
            details7 = cWlPQz9u.getDetails();
            if (details7 != null) {
                ifsc = null;
            } else {
                ifsc = null;
            }
            return new MTSDKPostPaymentResponse(str9, str10, str13, status, j10, rrn, null, message, str, uniqueKey, seqNo, seqNo2, num, num2, z10, str4, c0107MY3jR2.eszJ2B0a(ifsc, str3), str7, z14, str6, Boolean.valueOf(z16));
        }

        public final String eszJ2B0a(String str, String str2) {
            if (str == null || str.length() == 0) {
                str = str2;
            }
            if (str == null || !StringsKt.equals(str, "UPI", true)) {
                return str;
            }
            return null;
        }

        public C0107MY3jR() {
        }
    }
}
