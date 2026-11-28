package Zo;

import Mj.UpiCredsAllowed;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: renamed from: Zo.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010&J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010&J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010&J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010&J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010&J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010&J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010&J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010&J\u0018\u00101\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010&J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010&J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010&J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010&J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010&J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010&J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010&J\u0012\u0010:\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0018\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b>\u00102J\u0010\u0010?\u001a\u00020\u001dHÆ\u0003¢\u0006\u0004\b?\u0010@J\u0012\u0010A\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u0010&J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010&JÒ\u0002\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bG\u0010&J\u0010\u0010I\u001a\u00020HHÖ\u0001¢\u0006\u0004\bI\u0010JJ\u001a\u0010N\u001a\u00020M2\b\u0010L\u001a\u0004\u0018\u00010KHÖ\u0003¢\u0006\u0004\bN\u0010OR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010P\u001a\u0004\bQ\u0010&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010P\u001a\u0004\bR\u0010&R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010P\u001a\u0004\bS\u0010&R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010P\u001a\u0004\bT\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010P\u001a\u0004\bU\u0010&R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010P\u001a\u0004\bV\u0010&R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010P\u001a\u0004\bW\u0010&R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010P\u001a\u0004\bX\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010P\u001a\u0004\bY\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010P\u001a\u0004\bZ\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010P\u001a\u0004\b[\u0010&R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\\\u001a\u0004\b]\u00102R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010P\u001a\u0004\b^\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010P\u001a\u0004\b_\u0010&R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010P\u001a\u0004\b`\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010P\u001a\u0004\ba\u0010&R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010P\u001a\u0004\bb\u0010&R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010P\u001a\u0004\bc\u0010&R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010P\u001a\u0004\bd\u0010&R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010e\u001a\u0004\bf\u0010;R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010g\u001a\u0004\bh\u0010=R\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\\\u001a\u0004\bi\u00102R\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010j\u001a\u0004\bk\u0010@R\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010l\u001a\u0004\bm\u0010BR\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010P\u001a\u0004\bn\u0010&R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010P\u001a\u0004\bo\u0010&¨\u0006p"}, d2 = {"LZo/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "amount", "payeeAccountVpa", "payeeAccountName", "comments", "payeeMcc", CJRQRScanResultModel.KEY_PAYEE_TYPE, "category", SDKConstants.PAYER_VPA, "payerIfsc", "payerBankName", "payerBankAcc", "", "LMj/JQAVH;", "bankCreds", "startDate", "endDate", "umn", "refId", "refUrl", "refCategory", HicDZW.KEY_ACC_REF_ID, "Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$MY3jR;", "amountValidationError", "Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$AAnYcst;", "dateValidationError", "operationsAllowed", "LBo/AAnYcst;", "mandateConfirmationUiModel", "LZo/N1vNRFSd;", "updateInfo", "maxDebitAmount", "npicTrust", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$MY3jR;Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$AAnYcst;Ljava/util/List;LBo/AAnYcst;LZo/N1vNRFSd;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/util/List;", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "()Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$MY3jR;", "component21", "()Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$AAnYcst;", "component22", "component23", "()LBo/AAnYcst;", "component24", "()LZo/N1vNRFSd;", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$MY3jR;Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$AAnYcst;Ljava/util/List;LBo/AAnYcst;LZo/N1vNRFSd;Ljava/lang/String;Ljava/lang/String;)LZo/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAmount", "getPayeeAccountVpa", "getPayeeAccountName", "getComments", "getPayeeMcc", "getPayeeType", "getCategory", "getPayerVpa", "getPayerIfsc", "getPayerBankName", "getPayerBankAcc", "Ljava/util/List;", "getBankCreds", "getStartDate", "getEndDate", "getUmn", "getRefId", "getRefUrl", "getRefCategory", "getAccRefId", "Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$MY3jR;", "getAmountValidationError", "Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa$AAnYcst;", "getDateValidationError", "getOperationsAllowed", "LBo/AAnYcst;", "getMandateConfirmationUiModel", "LZo/N1vNRFSd;", "getUpdateInfo", "getMaxDebitAmount", "getNpicTrust", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CreateMandateUiModelPlugin extends SFMiYa {

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("amountValidationError")
    private final net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR amountValidationError;

    @SerializedName("creds")
    private final List<UpiCredsAllowed> bankCreds;

    @SerializedName("category")
    private final String category;

    @SerializedName("comments")
    private final String comments;

    @SerializedName("dateValidationError")
    private final net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst dateValidationError;

    @SerializedName("endDate")
    private final String endDate;

    @SerializedName("mandateConfirmationUiModel")
    private final Bo.AAnYcst mandateConfirmationUiModel;

    @SerializedName("maxDebitAmount")
    private final String maxDebitAmount;

    @SerializedName("npic_trust")
    private final String npicTrust;

    @SerializedName("operationsAllowed")
    private final List<String> operationsAllowed;

    @SerializedName("payeeAccountName")
    private final String payeeAccountName;

    @SerializedName("payeeAccountVpa")
    private final String payeeAccountVpa;

    @SerializedName("payeeMcc")
    private final String payeeMcc;

    @SerializedName(CJRQRScanResultModel.KEY_PAYEE_TYPE)
    private final String payeeType;

    @SerializedName("payerBankAcc")
    private final String payerBankAcc;

    @SerializedName("payerBankName")
    private final String payerBankName;

    @SerializedName("payerIfsc")
    private final String payerIfsc;

    @SerializedName(SDKConstants.PAYER_VPA)
    private final String payerVpa;

    @SerializedName("refCategory")
    private final String refCategory;

    @SerializedName("refId")
    private final String refId;

    @SerializedName("refUrl")
    private final String refUrl;

    @SerializedName("startDate")
    private final String startDate;

    @SerializedName("umn")
    private final String umn;

    @SerializedName("updateInfo")
    private final UpdateInfo updateInfo;

    public /* synthetic */ CreateMandateUiModelPlugin(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, String str12, String str13, String str14, String str15, String str16, String str17, String str18, net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR mY3jR, net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst aAnYcst, List list2, Bo.AAnYcst aAnYcst2, UpdateInfo updateInfo, String str19, String str20, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) != 0 ? "" : str7, (i10 & 128) != 0 ? "" : str8, (i10 & 256) != 0 ? "" : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : list, (i10 & 4096) != 0 ? "" : str12, (i10 & 8192) != 0 ? "" : str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? "" : str14, (32768 & i10) != 0 ? "" : str15, (65536 & i10) != 0 ? "" : str16, (131072 & i10) != 0 ? "" : str17, (262144 & i10) != 0 ? "" : str18, (524288 & i10) != 0 ? null : mY3jR, (1048576 & i10) != 0 ? null : aAnYcst, list2, aAnYcst2, (8388608 & i10) != 0 ? null : updateInfo, (16777216 & i10) != 0 ? null : str19, (i10 & 33554432) != 0 ? null : str20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateMandateUiModelPlugin copy$default(CreateMandateUiModelPlugin createMandateUiModelPlugin, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, String str12, String str13, String str14, String str15, String str16, String str17, String str18, net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR mY3jR, net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst aAnYcst, List list2, Bo.AAnYcst aAnYcst2, UpdateInfo updateInfo, String str19, String str20, int i10, Object obj) {
        String str21;
        String str22;
        String str23 = (i10 & 1) != 0 ? createMandateUiModelPlugin.amount : str;
        String str24 = (i10 & 2) != 0 ? createMandateUiModelPlugin.payeeAccountVpa : str2;
        String str25 = (i10 & 4) != 0 ? createMandateUiModelPlugin.payeeAccountName : str3;
        String str26 = (i10 & 8) != 0 ? createMandateUiModelPlugin.comments : str4;
        String str27 = (i10 & 16) != 0 ? createMandateUiModelPlugin.payeeMcc : str5;
        String str28 = (i10 & 32) != 0 ? createMandateUiModelPlugin.payeeType : str6;
        String str29 = (i10 & 64) != 0 ? createMandateUiModelPlugin.category : str7;
        String str30 = (i10 & 128) != 0 ? createMandateUiModelPlugin.payerVpa : str8;
        String str31 = (i10 & 256) != 0 ? createMandateUiModelPlugin.payerIfsc : str9;
        String str32 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? createMandateUiModelPlugin.payerBankName : str10;
        String str33 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? createMandateUiModelPlugin.payerBankAcc : str11;
        List list3 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? createMandateUiModelPlugin.bankCreds : list;
        String str34 = (i10 & 4096) != 0 ? createMandateUiModelPlugin.startDate : str12;
        String str35 = (i10 & 8192) != 0 ? createMandateUiModelPlugin.endDate : str13;
        String str36 = str23;
        String str37 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? createMandateUiModelPlugin.umn : str14;
        String str38 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? createMandateUiModelPlugin.refId : str15;
        String str39 = (i10 & 65536) != 0 ? createMandateUiModelPlugin.refUrl : str16;
        String str40 = (i10 & 131072) != 0 ? createMandateUiModelPlugin.refCategory : str17;
        String str41 = (i10 & 262144) != 0 ? createMandateUiModelPlugin.accRefId : str18;
        net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR mY3jR2 = (i10 & 524288) != 0 ? createMandateUiModelPlugin.amountValidationError : mY3jR;
        net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst aAnYcst3 = (i10 & 1048576) != 0 ? createMandateUiModelPlugin.dateValidationError : aAnYcst;
        List list4 = (i10 & 2097152) != 0 ? createMandateUiModelPlugin.operationsAllowed : list2;
        Bo.AAnYcst aAnYcst4 = (i10 & 4194304) != 0 ? createMandateUiModelPlugin.mandateConfirmationUiModel : aAnYcst2;
        UpdateInfo updateInfo2 = (i10 & 8388608) != 0 ? createMandateUiModelPlugin.updateInfo : updateInfo;
        String str42 = (i10 & 16777216) != 0 ? createMandateUiModelPlugin.maxDebitAmount : str19;
        if ((i10 & 33554432) != 0) {
            str22 = str42;
            str21 = createMandateUiModelPlugin.npicTrust;
        } else {
            str21 = str20;
            str22 = str42;
        }
        return createMandateUiModelPlugin.copy(str36, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, list3, str34, str35, str37, str38, str39, str40, str41, mY3jR2, aAnYcst3, list4, aAnYcst4, updateInfo2, str22, str21);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPayerBankName() {
        return this.payerBankName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPayerBankAcc() {
        return this.payerBankAcc;
    }

    public final List<UpiCredsAllowed> component12() {
        return this.bankCreds;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getRefUrl() {
        return this.refUrl;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getRefCategory() {
        return this.refCategory;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayeeAccountVpa() {
        return this.payeeAccountVpa;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR getAmountValidationError() {
        return this.amountValidationError;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst getDateValidationError() {
        return this.dateValidationError;
    }

    public final List<String> component22() {
        return this.operationsAllowed;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Bo.AAnYcst getMandateConfirmationUiModel() {
        return this.mandateConfirmationUiModel;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final UpdateInfo getUpdateInfo() {
        return this.updateInfo;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getMaxDebitAmount() {
        return this.maxDebitAmount;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getNpicTrust() {
        return this.npicTrust;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayeeAccountName() {
        return this.payeeAccountName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getComments() {
        return this.comments;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayeeType() {
        return this.payeeType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayerIfsc() {
        return this.payerIfsc;
    }

    public final CreateMandateUiModelPlugin copy(String amount, String payeeAccountVpa, String payeeAccountName, String comments, String payeeMcc, String payeeType, String category, String payerVpa, String payerIfsc, String payerBankName, String payerBankAcc, List<UpiCredsAllowed> bankCreds, String startDate, String endDate, String umn, String refId, String refUrl, String refCategory, String accRefId, net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR amountValidationError, net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst dateValidationError, List<String> operationsAllowed, Bo.AAnYcst mandateConfirmationUiModel, UpdateInfo updateInfo, String maxDebitAmount, String npicTrust) {
        Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
        return new CreateMandateUiModelPlugin(amount, payeeAccountVpa, payeeAccountName, comments, payeeMcc, payeeType, category, payerVpa, payerIfsc, payerBankName, payerBankAcc, bankCreds, startDate, endDate, umn, refId, refUrl, refCategory, accRefId, amountValidationError, dateValidationError, operationsAllowed, mandateConfirmationUiModel, updateInfo, maxDebitAmount, npicTrust);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateMandateUiModelPlugin)) {
            return false;
        }
        CreateMandateUiModelPlugin createMandateUiModelPlugin = (CreateMandateUiModelPlugin) other;
        return Intrinsics.areEqual(this.amount, createMandateUiModelPlugin.amount) && Intrinsics.areEqual(this.payeeAccountVpa, createMandateUiModelPlugin.payeeAccountVpa) && Intrinsics.areEqual(this.payeeAccountName, createMandateUiModelPlugin.payeeAccountName) && Intrinsics.areEqual(this.comments, createMandateUiModelPlugin.comments) && Intrinsics.areEqual(this.payeeMcc, createMandateUiModelPlugin.payeeMcc) && Intrinsics.areEqual(this.payeeType, createMandateUiModelPlugin.payeeType) && Intrinsics.areEqual(this.category, createMandateUiModelPlugin.category) && Intrinsics.areEqual(this.payerVpa, createMandateUiModelPlugin.payerVpa) && Intrinsics.areEqual(this.payerIfsc, createMandateUiModelPlugin.payerIfsc) && Intrinsics.areEqual(this.payerBankName, createMandateUiModelPlugin.payerBankName) && Intrinsics.areEqual(this.payerBankAcc, createMandateUiModelPlugin.payerBankAcc) && Intrinsics.areEqual(this.bankCreds, createMandateUiModelPlugin.bankCreds) && Intrinsics.areEqual(this.startDate, createMandateUiModelPlugin.startDate) && Intrinsics.areEqual(this.endDate, createMandateUiModelPlugin.endDate) && Intrinsics.areEqual(this.umn, createMandateUiModelPlugin.umn) && Intrinsics.areEqual(this.refId, createMandateUiModelPlugin.refId) && Intrinsics.areEqual(this.refUrl, createMandateUiModelPlugin.refUrl) && Intrinsics.areEqual(this.refCategory, createMandateUiModelPlugin.refCategory) && Intrinsics.areEqual(this.accRefId, createMandateUiModelPlugin.accRefId) && Intrinsics.areEqual(this.amountValidationError, createMandateUiModelPlugin.amountValidationError) && Intrinsics.areEqual(this.dateValidationError, createMandateUiModelPlugin.dateValidationError) && Intrinsics.areEqual(this.operationsAllowed, createMandateUiModelPlugin.operationsAllowed) && Intrinsics.areEqual(this.mandateConfirmationUiModel, createMandateUiModelPlugin.mandateConfirmationUiModel) && Intrinsics.areEqual(this.updateInfo, createMandateUiModelPlugin.updateInfo) && Intrinsics.areEqual(this.maxDebitAmount, createMandateUiModelPlugin.maxDebitAmount) && Intrinsics.areEqual(this.npicTrust, createMandateUiModelPlugin.npicTrust);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR getAmountValidationError() {
        return this.amountValidationError;
    }

    public final List<UpiCredsAllowed> getBankCreds() {
        return this.bankCreds;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getComments() {
        return this.comments;
    }

    public final net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst getDateValidationError() {
        return this.dateValidationError;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final Bo.AAnYcst getMandateConfirmationUiModel() {
        return this.mandateConfirmationUiModel;
    }

    public final String getMaxDebitAmount() {
        return this.maxDebitAmount;
    }

    public final String getNpicTrust() {
        return this.npicTrust;
    }

    public final List<String> getOperationsAllowed() {
        return this.operationsAllowed;
    }

    public final String getPayeeAccountName() {
        return this.payeeAccountName;
    }

    public final String getPayeeAccountVpa() {
        return this.payeeAccountVpa;
    }

    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    public final String getPayeeType() {
        return this.payeeType;
    }

    public final String getPayerBankAcc() {
        return this.payerBankAcc;
    }

    public final String getPayerBankName() {
        return this.payerBankName;
    }

    public final String getPayerIfsc() {
        return this.payerIfsc;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getRefCategory() {
        return this.refCategory;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getRefUrl() {
        return this.refUrl;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getUmn() {
        return this.umn;
    }

    public final UpdateInfo getUpdateInfo() {
        return this.updateInfo;
    }

    public int hashCode() {
        String str = this.amount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payeeAccountVpa;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payeeAccountName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.comments;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payeeMcc;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payeeType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.category;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.payerVpa;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.payerIfsc;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.payerBankName;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.payerBankAcc;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<UpiCredsAllowed> list = this.bankCreds;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        String str12 = this.startDate;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.endDate;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.umn;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.refId;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.refUrl;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.refCategory;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.accRefId;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR mY3jR = this.amountValidationError;
        int iHashCode20 = (iHashCode19 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst aAnYcst = this.dateValidationError;
        int iHashCode21 = (iHashCode20 + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        List<String> list2 = this.operationsAllowed;
        int iHashCode22 = (((iHashCode21 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.mandateConfirmationUiModel.hashCode()) * 31;
        UpdateInfo updateInfo = this.updateInfo;
        int iHashCode23 = (iHashCode22 + (updateInfo == null ? 0 : updateInfo.hashCode())) * 31;
        String str19 = this.maxDebitAmount;
        int iHashCode24 = (iHashCode23 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.npicTrust;
        return iHashCode24 + (str20 != null ? str20.hashCode() : 0);
    }

    public String toString() {
        return "CreateMandateUiModelPlugin(amount=" + this.amount + ", payeeAccountVpa=" + this.payeeAccountVpa + ", payeeAccountName=" + this.payeeAccountName + ", comments=" + this.comments + ", payeeMcc=" + this.payeeMcc + ", payeeType=" + this.payeeType + ", category=" + this.category + ", payerVpa=" + this.payerVpa + ", payerIfsc=" + this.payerIfsc + ", payerBankName=" + this.payerBankName + ", payerBankAcc=" + this.payerBankAcc + ", bankCreds=" + this.bankCreds + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", umn=" + this.umn + ", refId=" + this.refId + ", refUrl=" + this.refUrl + ", refCategory=" + this.refCategory + ", accRefId=" + this.accRefId + ", amountValidationError=" + this.amountValidationError + ", dateValidationError=" + this.dateValidationError + ", operationsAllowed=" + this.operationsAllowed + ", mandateConfirmationUiModel=" + this.mandateConfirmationUiModel + ", updateInfo=" + this.updateInfo + ", maxDebitAmount=" + this.maxDebitAmount + ", npicTrust=" + this.npicTrust + ")";
    }

    public CreateMandateUiModelPlugin(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<UpiCredsAllowed> list, String str12, String str13, String str14, String str15, String str16, String str17, String str18, net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR mY3jR, net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst aAnYcst, List<String> list2, Bo.AAnYcst mandateConfirmationUiModel, UpdateInfo updateInfo, String str19, String str20) {
        Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
        this.amount = str;
        this.payeeAccountVpa = str2;
        this.payeeAccountName = str3;
        this.comments = str4;
        this.payeeMcc = str5;
        this.payeeType = str6;
        this.category = str7;
        this.payerVpa = str8;
        this.payerIfsc = str9;
        this.payerBankName = str10;
        this.payerBankAcc = str11;
        this.bankCreds = list;
        this.startDate = str12;
        this.endDate = str13;
        this.umn = str14;
        this.refId = str15;
        this.refUrl = str16;
        this.refCategory = str17;
        this.accRefId = str18;
        this.amountValidationError = mY3jR;
        this.dateValidationError = aAnYcst;
        this.operationsAllowed = list2;
        this.mandateConfirmationUiModel = mandateConfirmationUiModel;
        this.updateInfo = updateInfo;
        this.maxDebitAmount = str19;
        this.npicTrust = str20;
    }
}
