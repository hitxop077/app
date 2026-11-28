package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.Gyx10a, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0004\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0002j\b\u0012\u0004\u0012\u00020\u0011`\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0#2\u0006\u0010&\u001a\u00020\n¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0#2\u0006\u0010+\u001a\u00020\n¢\u0006\u0004\b,\u0010(J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0004\b-\u0010%J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0#¢\u0006\u0004\b.\u0010%J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0004\b/\u0010%J\u0013\u00100\u001a\b\u0012\u0004\u0012\u00020\b0#¢\u0006\u0004\b0\u0010%J\u0015\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0#¢\u0006\u0004\b1\u0010%J\u001d\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010#2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b3\u0010(J \u00104\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004HÆ\u0003¢\u0006\u0004\b4\u00105J$\u00106\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b6\u00105J \u00107\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u0004HÆ\u0003¢\u0006\u0004\b7\u00105J\u0012\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b:\u00109J\u0012\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b;\u00109J\u0012\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b>\u0010=J \u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0002j\b\u0012\u0004\u0012\u00020\u0011`\u0004HÆ\u0003¢\u0006\u0004\b?\u00105J\u0012\u0010@\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bB\u0010CJÐ\u0001\u0010D\u001a\u00020\u00002\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00042\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0002j\b\u0012\u0004\u0012\u00020\u0011`\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\nHÖ\u0001¢\u0006\u0004\bF\u00109J\u0010\u0010H\u001a\u00020GHÖ\u0001¢\u0006\u0004\bH\u0010IJ\u001a\u0010L\u001a\u00020\u000e2\b\u0010K\u001a\u0004\u0018\u00010JHÖ\u0003¢\u0006\u0004\bL\u0010MR2\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010N\u001a\u0004\bO\u00105\"\u0004\bP\u0010QR6\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010N\u001a\u0004\bR\u00105\"\u0004\bS\u0010QR2\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010N\u001a\u0004\bT\u00105\"\u0004\bU\u0010QR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010V\u001a\u0004\bW\u00109\"\u0004\bX\u0010YR$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010V\u001a\u0004\bZ\u00109\"\u0004\b[\u0010YR$\u0010\r\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010V\u001a\u0004\b\\\u00109\"\u0004\b]\u0010YR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010^\u001a\u0004\b\u000f\u0010=\"\u0004\b_\u0010`R$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010^\u001a\u0004\b\u0010\u0010=\"\u0004\ba\u0010`R2\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0002j\b\u0012\u0004\u0012\u00020\u0011`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010N\u001a\u0004\bb\u00105\"\u0004\bc\u0010QR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010d\u001a\u0004\be\u0010A\"\u0004\bf\u0010gR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010h\u001a\u0004\bi\u0010C\"\u0004\bj\u0010kR6\u0010n\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010lj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006p"}, d2 = {"LMj/Gyx10a;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Ljava/util/ArrayList;", "LMj/JmXmcSi;", "Lkotlin/collections/ArrayList;", "upiVpaDetails", "LMj/NUIvmoc;", "upiPspBindingDetails", "LMj/SFMiYa;", "upiMultiPspBankAccounts", "", "profileStatus", "upiLinkedMobileNumber", "countryCode", "", "isAnyAccMpinSet", "isLiteOnboardEligible", "LMj/W7Cnq5;", "upiCmIdDetails", "LMj/Bv3FS;", "upiLrnDetails", "LMj/LNd998w;", "upiCircleDetails", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/ArrayList;LMj/Bv3FS;LMj/LNd998w;)V", "", "generateAccRefIdSinglePspMap", "()V", p524r4.HicDZW.KEY_ACC_REF_ID, "multiPspInstrument", "LMj/AXWzg4r;", "convertMultiPspInstrumentToSinglePspInstrument", "(Ljava/lang/String;LMj/SFMiYa;)LMj/AXWzg4r;", "getSinglePspInstrumentByAccRefId", "(Ljava/lang/String;)LMj/AXWzg4r;", "", "getSinglePspInstrumentList", "()Ljava/util/List;", "pspName", "getInstrumentListForGivenPsp", "(Ljava/lang/String;)Ljava/util/List;", "getPrimaryInstrument", "()LMj/AXWzg4r;", "vpaName", "getInstrumentListForGivenVpa", "getBankAccountList", "getMultiPspBankAccountList", "getBankAccountAndCCList", "getAccountListExceptCCAndCL", "getCreditBankAccountList", "LMj/JQAVH;", "getCredBlockByAccrefId", "component1", "()Ljava/util/ArrayList;", "component2", "component3", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "component9", "component10", "()LMj/Bv3FS;", "component11", "()LMj/LNd998w;", "copy", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/ArrayList;LMj/Bv3FS;LMj/LNd998w;)LMj/Gyx10a;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getUpiVpaDetails", "setUpiVpaDetails", "(Ljava/util/ArrayList;)V", "getUpiPspBindingDetails", "setUpiPspBindingDetails", "getUpiMultiPspBankAccounts", "setUpiMultiPspBankAccounts", "Ljava/lang/String;", "getProfileStatus", "setProfileStatus", "(Ljava/lang/String;)V", "getUpiLinkedMobileNumber", "setUpiLinkedMobileNumber", "getCountryCode", "setCountryCode", "Ljava/lang/Boolean;", "setAnyAccMpinSet", "(Ljava/lang/Boolean;)V", "setLiteOnboardEligible", "getUpiCmIdDetails", "setUpiCmIdDetails", "LMj/Bv3FS;", "getUpiLrnDetails", "setUpiLrnDetails", "(LMj/Bv3FS;)V", "LMj/LNd998w;", "getUpiCircleDetails", "setUpiCircleDetails", "(LMj/LNd998w;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "accRefIdSinglePspInstrumentMap", "Ljava/util/HashMap;", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiProfileDetail extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;
    private HashMap<String, UpiSinglePspBankAccount> accRefIdSinglePspInstrumentMap;

    @SerializedName("countryCode")
    private String countryCode;

    @SerializedName("isAnyAccMpinSet")
    private Boolean isAnyAccMpinSet;

    @SerializedName("isLiteOnboardEligible")
    private Boolean isLiteOnboardEligible;

    @SerializedName("profileStatus")
    private String profileStatus;

    @SerializedName("circleDetails")
    private UpiCircleDetails upiCircleDetails;

    @SerializedName("cmIdDetails")
    private ArrayList<UpiCmIdDetails> upiCmIdDetails;

    @SerializedName("upiLinkedMobileNumber")
    private String upiLinkedMobileNumber;

    @SerializedName("lrnDetails")
    private UpiLrnDetails upiLrnDetails;

    @SerializedName("bankAccounts")
    private ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;

    @SerializedName("bindingDetails")
    private ArrayList<UpiPspBindingDetails> upiPspBindingDetails;

    @SerializedName("vpaDetails")
    private ArrayList<UpiVpaDetails> upiVpaDetails;

    public UpiProfileDetail() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiProfileDetail copy$default(UpiProfileDetail upiProfileDetail, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str, String str2, String str3, Boolean bool, Boolean bool2, ArrayList arrayList4, UpiLrnDetails upiLrnDetails, UpiCircleDetails upiCircleDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = upiProfileDetail.upiVpaDetails;
        }
        if ((i10 & 2) != 0) {
            arrayList2 = upiProfileDetail.upiPspBindingDetails;
        }
        if ((i10 & 4) != 0) {
            arrayList3 = upiProfileDetail.upiMultiPspBankAccounts;
        }
        if ((i10 & 8) != 0) {
            str = upiProfileDetail.profileStatus;
        }
        if ((i10 & 16) != 0) {
            str2 = upiProfileDetail.upiLinkedMobileNumber;
        }
        if ((i10 & 32) != 0) {
            str3 = upiProfileDetail.countryCode;
        }
        if ((i10 & 64) != 0) {
            bool = upiProfileDetail.isAnyAccMpinSet;
        }
        if ((i10 & 128) != 0) {
            bool2 = upiProfileDetail.isLiteOnboardEligible;
        }
        if ((i10 & 256) != 0) {
            arrayList4 = upiProfileDetail.upiCmIdDetails;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            upiLrnDetails = upiProfileDetail.upiLrnDetails;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            upiCircleDetails = upiProfileDetail.upiCircleDetails;
        }
        UpiLrnDetails upiLrnDetails2 = upiLrnDetails;
        UpiCircleDetails upiCircleDetails2 = upiCircleDetails;
        Boolean bool3 = bool2;
        ArrayList arrayList5 = arrayList4;
        String str4 = str3;
        Boolean bool4 = bool;
        String str5 = str2;
        ArrayList arrayList6 = arrayList3;
        return upiProfileDetail.copy(arrayList, arrayList2, arrayList6, str, str5, str4, bool4, bool3, arrayList5, upiLrnDetails2, upiCircleDetails2);
    }

    private final void generateAccRefIdSinglePspMap() {
        this.accRefIdSinglePspInstrumentMap = new HashMap<>();
        for (UpiMultiPspBankAccount upiMultiPspBankAccount : this.upiMultiPspBankAccounts) {
            Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
            if (pspWiseLinkedDetails != null) {
                for (Map.Entry<String, UpiBankPspDetail> entry : pspWiseLinkedDetails.entrySet()) {
                    HashMap<String, UpiSinglePspBankAccount> map = this.accRefIdSinglePspInstrumentMap;
                    if (map != null) {
                        map.put(entry.getKey(), convertMultiPspInstrumentToSinglePspInstrument(entry.getKey(), upiMultiPspBankAccount));
                    }
                }
            }
        }
    }

    public final ArrayList<UpiVpaDetails> component1() {
        return this.upiVpaDetails;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final UpiLrnDetails getUpiLrnDetails() {
        return this.upiLrnDetails;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final UpiCircleDetails getUpiCircleDetails() {
        return this.upiCircleDetails;
    }

    public final ArrayList<UpiPspBindingDetails> component2() {
        return this.upiPspBindingDetails;
    }

    public final ArrayList<UpiMultiPspBankAccount> component3() {
        return this.upiMultiPspBankAccounts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProfileStatus() {
        return this.profileStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUpiLinkedMobileNumber() {
        return this.upiLinkedMobileNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsAnyAccMpinSet() {
        return this.isAnyAccMpinSet;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsLiteOnboardEligible() {
        return this.isLiteOnboardEligible;
    }

    public final ArrayList<UpiCmIdDetails> component9() {
        return this.upiCmIdDetails;
    }

    public final UpiSinglePspBankAccount convertMultiPspInstrumentToSinglePspInstrument(String accRefId, UpiMultiPspBankAccount multiPspInstrument) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(multiPspInstrument, "multiPspInstrument");
        UpiSinglePspBankAccount upiSinglePspBankAccount = new UpiSinglePspBankAccount(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, 536870911, null);
        upiSinglePspBankAccount.setBank(multiPspInstrument.getBank());
        upiSinglePspBankAccount.setIfsc(multiPspInstrument.getIfsc());
        upiSinglePspBankAccount.setMaskedAccountNumber(multiPspInstrument.getMaskedAccountNumber());
        upiSinglePspBankAccount.setDisplayAccountNumber(multiPspInstrument.getDisplayAccountNumber());
        upiSinglePspBankAccount.setAccountType(multiPspInstrument.getAccountType());
        upiSinglePspBankAccount.setPrimary(multiPspInstrument.isPrimary());
        upiSinglePspBankAccount.setDerivedAccRefId(accRefId);
        upiSinglePspBankAccount.setPspToLink(multiPspInstrument.getPspToLink());
        upiSinglePspBankAccount.setName(multiPspInstrument.getName());
        upiSinglePspBankAccount.setTxnAllowed(multiPspInstrument.getTxnAllowed());
        upiSinglePspBankAccount.setAccPvdIfsc(multiPspInstrument.getAccPvdIfsc());
        upiSinglePspBankAccount.setPgBankCode(multiPspInstrument.getPgBankCode());
        upiSinglePspBankAccount.setBranchAddress(multiPspInstrument.getBranchAddress());
        upiSinglePspBankAccount.setWarningMessage(multiPspInstrument.getWarningMessage());
        upiSinglePspBankAccount.setLogoUrl(multiPspInstrument.getLogoUrl());
        upiSinglePspBankAccount.setUpiBankMetaData(multiPspInstrument.getUpiBankMetaData());
        upiSinglePspBankAccount.setAeba(multiPspInstrument.getAeba());
        upiSinglePspBankAccount.setSupportedRegMobFormats(multiPspInstrument.getSupportedRegMobFormats());
        upiSinglePspBankAccount.setCardType(multiPspInstrument.getCardType());
        upiSinglePspBankAccount.setCreditAccountReferenceNumber(multiPspInstrument.getCreditAccountReferenceNumber());
        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = multiPspInstrument.getPspWiseLinkedDetails();
        upiSinglePspBankAccount.setPspLinkedAccount(pspWiseLinkedDetails != null ? pspWiseLinkedDetails.get(accRefId) : null);
        upiSinglePspBankAccount.setUpiCreditLine(multiPspInstrument.isUpiCreditLine());
        upiSinglePspBankAccount.setSetMpinViaDebit(multiPspInstrument.getSetMpinViaDebit());
        upiSinglePspBankAccount.setPostpaidUser(multiPspInstrument.isPostpaidUser());
        upiSinglePspBankAccount.setDisplayBankName(multiPspInstrument.getDisplayBankName());
        upiSinglePspBankAccount.setBin(multiPspInstrument.getBin());
        return upiSinglePspBankAccount;
    }

    public final UpiProfileDetail copy(ArrayList<UpiVpaDetails> upiVpaDetails, ArrayList<UpiPspBindingDetails> upiPspBindingDetails, ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts, String profileStatus, String upiLinkedMobileNumber, String countryCode, Boolean isAnyAccMpinSet, Boolean isLiteOnboardEligible, ArrayList<UpiCmIdDetails> upiCmIdDetails, UpiLrnDetails upiLrnDetails, UpiCircleDetails upiCircleDetails) {
        Intrinsics.checkNotNullParameter(upiVpaDetails, "upiVpaDetails");
        Intrinsics.checkNotNullParameter(upiMultiPspBankAccounts, "upiMultiPspBankAccounts");
        Intrinsics.checkNotNullParameter(upiCmIdDetails, "upiCmIdDetails");
        return new UpiProfileDetail(upiVpaDetails, upiPspBindingDetails, upiMultiPspBankAccounts, profileStatus, upiLinkedMobileNumber, countryCode, isAnyAccMpinSet, isLiteOnboardEligible, upiCmIdDetails, upiLrnDetails, upiCircleDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiProfileDetail)) {
            return false;
        }
        UpiProfileDetail upiProfileDetail = (UpiProfileDetail) other;
        return Intrinsics.areEqual(this.upiVpaDetails, upiProfileDetail.upiVpaDetails) && Intrinsics.areEqual(this.upiPspBindingDetails, upiProfileDetail.upiPspBindingDetails) && Intrinsics.areEqual(this.upiMultiPspBankAccounts, upiProfileDetail.upiMultiPspBankAccounts) && Intrinsics.areEqual(this.profileStatus, upiProfileDetail.profileStatus) && Intrinsics.areEqual(this.upiLinkedMobileNumber, upiProfileDetail.upiLinkedMobileNumber) && Intrinsics.areEqual(this.countryCode, upiProfileDetail.countryCode) && Intrinsics.areEqual(this.isAnyAccMpinSet, upiProfileDetail.isAnyAccMpinSet) && Intrinsics.areEqual(this.isLiteOnboardEligible, upiProfileDetail.isLiteOnboardEligible) && Intrinsics.areEqual(this.upiCmIdDetails, upiProfileDetail.upiCmIdDetails) && Intrinsics.areEqual(this.upiLrnDetails, upiProfileDetail.upiLrnDetails) && Intrinsics.areEqual(this.upiCircleDetails, upiProfileDetail.upiCircleDetails);
    }

    public final List<UpiMultiPspBankAccount> getAccountListExceptCCAndCL() {
        ArrayList<UpiMultiPspBankAccount> arrayList = this.upiMultiPspBankAccounts;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            UpiMultiPspBankAccount upiMultiPspBankAccount = (UpiMultiPspBankAccount) obj;
            if (!Intrinsics.areEqual(upiMultiPspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.CREDIT.getType()) && (Intrinsics.areEqual(upiMultiPspBankAccount.isUpiCreditLine(), Boolean.FALSE) || upiMultiPspBankAccount.isUpiCreditLine() == null)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List<UpiSinglePspBankAccount> getBankAccountAndCCList() {
        List<UpiSinglePspBankAccount> singlePspInstrumentList = getSinglePspInstrumentList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : singlePspInstrumentList) {
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) obj;
            if (Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.SAVINGS.getType()) || Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.CURRENT.getType()) || Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.NRE.getType()) || Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.NRO.getType()) || Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.CREDIT.getType())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<UpiSinglePspBankAccount> getBankAccountList() {
        List<UpiSinglePspBankAccount> singlePspInstrumentList = getSinglePspInstrumentList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : singlePspInstrumentList) {
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) obj;
            if (Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.SAVINGS.getType()) || Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.CURRENT.getType()) || Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.NRE.getType()) || Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.NRO.getType())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final List<UpiCredsAllowed> getCredBlockByAccrefId(String accRefId) {
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        UpiBankPspDetail pspLinkedAccount;
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        HashMap<String, UpiSinglePspBankAccount> map = this.accRefIdSinglePspInstrumentMap;
        if (map == null || (upiSinglePspBankAccount = map.get(accRefId)) == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null) {
            return null;
        }
        return pspLinkedAccount.getUpiCredsAllowed();
    }

    public final List<UpiSinglePspBankAccount> getCreditBankAccountList() {
        List<UpiSinglePspBankAccount> singlePspInstrumentList = getSinglePspInstrumentList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : singlePspInstrumentList) {
            if (Intrinsics.areEqual(((UpiSinglePspBankAccount) obj).getAccountType(), Hj.NUIvmoc.MY3jR.CREDIT.getType())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<UpiSinglePspBankAccount> getInstrumentListForGivenPsp(String pspName) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        ArrayList arrayList = new ArrayList();
        for (UpiMultiPspBankAccount upiMultiPspBankAccount : this.upiMultiPspBankAccounts) {
            Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
            if (pspWiseLinkedDetails != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, UpiBankPspDetail> entry : pspWiseLinkedDetails.entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue().getPspName(), pspName)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                Iterator it2 = linkedHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList.add(convertMultiPspInstrumentToSinglePspInstrument((String) ((Map.Entry) it2.next()).getKey(), upiMultiPspBankAccount));
                }
            }
            Map<String, UpiBankPspDetail> pspWiseLinkedDetails2 = upiMultiPspBankAccount.getPspWiseLinkedDetails();
            if (pspWiseLinkedDetails2 != null) {
                for (Map.Entry<String, UpiBankPspDetail> entry2 : pspWiseLinkedDetails2.entrySet()) {
                    HashMap<String, UpiSinglePspBankAccount> map = this.accRefIdSinglePspInstrumentMap;
                    if (map != null) {
                        map.put(entry2.getKey(), convertMultiPspInstrumentToSinglePspInstrument(entry2.getKey(), upiMultiPspBankAccount));
                    }
                }
            }
        }
        return arrayList;
    }

    public final List<UpiSinglePspBankAccount> getInstrumentListForGivenVpa(String vpaName) {
        String pspName;
        List<UpiSinglePspBankAccount> instrumentListForGivenPsp;
        Intrinsics.checkNotNullParameter(vpaName, "vpaName");
        ArrayList<UpiVpaDetails> arrayList = this.upiVpaDetails;
        UpiVpaDetails upiVpaDetails = null;
        Object obj = null;
        if (arrayList != null) {
            for (Object obj2 : arrayList) {
                if (Intrinsics.areEqual(((UpiVpaDetails) obj2).getName(), vpaName)) {
                    obj = obj2;
                    break;
                }
            }
            upiVpaDetails = (UpiVpaDetails) obj;
        }
        return (upiVpaDetails == null || (pspName = upiVpaDetails.getPspName()) == null || (instrumentListForGivenPsp = getInstrumentListForGivenPsp(pspName)) == null) ? CollectionsKt.emptyList() : instrumentListForGivenPsp;
    }

    public final List<UpiMultiPspBankAccount> getMultiPspBankAccountList() {
        ArrayList<UpiMultiPspBankAccount> arrayList = this.upiMultiPspBankAccounts;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            UpiMultiPspBankAccount upiMultiPspBankAccount = (UpiMultiPspBankAccount) obj;
            if (Intrinsics.areEqual(upiMultiPspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.SAVINGS.getType()) || Intrinsics.areEqual(upiMultiPspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.CURRENT.getType()) || Intrinsics.areEqual(upiMultiPspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.NRE.getType()) || Intrinsics.areEqual(upiMultiPspBankAccount.getAccountType(), Hj.NUIvmoc.MY3jR.NRO.getType())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final UpiSinglePspBankAccount getPrimaryInstrument() {
        Object next;
        String prefferedAccRefId;
        Iterator<T> it2 = this.upiMultiPspBankAccounts.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((UpiMultiPspBankAccount) next).isPrimary(), Boolean.TRUE));
        UpiMultiPspBankAccount upiMultiPspBankAccount = (UpiMultiPspBankAccount) next;
        if (upiMultiPspBankAccount == null || (prefferedAccRefId = upiMultiPspBankAccount.getPrefferedAccRefId()) == null) {
            return null;
        }
        return convertMultiPspInstrumentToSinglePspInstrument(prefferedAccRefId, upiMultiPspBankAccount);
    }

    public final String getProfileStatus() {
        return this.profileStatus;
    }

    public final UpiSinglePspBankAccount getSinglePspInstrumentByAccRefId(String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        if (this.accRefIdSinglePspInstrumentMap == null) {
            generateAccRefIdSinglePspMap();
        }
        HashMap<String, UpiSinglePspBankAccount> map = this.accRefIdSinglePspInstrumentMap;
        if (map != null) {
            return map.get(accRefId);
        }
        return null;
    }

    public final List<UpiSinglePspBankAccount> getSinglePspInstrumentList() {
        LinkedHashMap linkedHashMap;
        ArrayList arrayList = new ArrayList();
        for (UpiMultiPspBankAccount upiMultiPspBankAccount : this.upiMultiPspBankAccounts) {
            Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
            if (pspWiseLinkedDetails != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, UpiBankPspDetail> entry : pspWiseLinkedDetails.entrySet()) {
                    if (Intrinsics.areEqual(entry.getKey(), upiMultiPspBankAccount.getPrefferedAccRefId())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                Iterator it2 = linkedHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList.add(convertMultiPspInstrumentToSinglePspInstrument((String) ((Map.Entry) it2.next()).getKey(), upiMultiPspBankAccount));
                }
            }
            Map<String, UpiBankPspDetail> pspWiseLinkedDetails2 = upiMultiPspBankAccount.getPspWiseLinkedDetails();
            if (pspWiseLinkedDetails2 != null) {
                for (Map.Entry<String, UpiBankPspDetail> entry2 : pspWiseLinkedDetails2.entrySet()) {
                    HashMap<String, UpiSinglePspBankAccount> map = this.accRefIdSinglePspInstrumentMap;
                    if (map != null) {
                        map.put(entry2.getKey(), convertMultiPspInstrumentToSinglePspInstrument(entry2.getKey(), upiMultiPspBankAccount));
                    }
                }
            }
        }
        return arrayList;
    }

    public final UpiCircleDetails getUpiCircleDetails() {
        return this.upiCircleDetails;
    }

    public final ArrayList<UpiCmIdDetails> getUpiCmIdDetails() {
        return this.upiCmIdDetails;
    }

    public final String getUpiLinkedMobileNumber() {
        return this.upiLinkedMobileNumber;
    }

    public final UpiLrnDetails getUpiLrnDetails() {
        return this.upiLrnDetails;
    }

    public final ArrayList<UpiMultiPspBankAccount> getUpiMultiPspBankAccounts() {
        return this.upiMultiPspBankAccounts;
    }

    public final ArrayList<UpiPspBindingDetails> getUpiPspBindingDetails() {
        return this.upiPspBindingDetails;
    }

    public final ArrayList<UpiVpaDetails> getUpiVpaDetails() {
        return this.upiVpaDetails;
    }

    public int hashCode() {
        int iHashCode = this.upiVpaDetails.hashCode() * 31;
        ArrayList<UpiPspBindingDetails> arrayList = this.upiPspBindingDetails;
        int iHashCode2 = (((iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + this.upiMultiPspBankAccounts.hashCode()) * 31;
        String str = this.profileStatus;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.upiLinkedMobileNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.countryCode;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isAnyAccMpinSet;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isLiteOnboardEligible;
        int iHashCode7 = (((iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + this.upiCmIdDetails.hashCode()) * 31;
        UpiLrnDetails upiLrnDetails = this.upiLrnDetails;
        int iHashCode8 = (iHashCode7 + (upiLrnDetails == null ? 0 : upiLrnDetails.hashCode())) * 31;
        UpiCircleDetails upiCircleDetails = this.upiCircleDetails;
        return iHashCode8 + (upiCircleDetails != null ? upiCircleDetails.hashCode() : 0);
    }

    public final Boolean isAnyAccMpinSet() {
        return this.isAnyAccMpinSet;
    }

    public final Boolean isLiteOnboardEligible() {
        return this.isLiteOnboardEligible;
    }

    public final void setAnyAccMpinSet(Boolean bool) {
        this.isAnyAccMpinSet = bool;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final void setLiteOnboardEligible(Boolean bool) {
        this.isLiteOnboardEligible = bool;
    }

    public final void setProfileStatus(String str) {
        this.profileStatus = str;
    }

    public final void setUpiCircleDetails(UpiCircleDetails upiCircleDetails) {
        this.upiCircleDetails = upiCircleDetails;
    }

    public final void setUpiCmIdDetails(ArrayList<UpiCmIdDetails> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.upiCmIdDetails = arrayList;
    }

    public final void setUpiLinkedMobileNumber(String str) {
        this.upiLinkedMobileNumber = str;
    }

    public final void setUpiLrnDetails(UpiLrnDetails upiLrnDetails) {
        this.upiLrnDetails = upiLrnDetails;
    }

    public final void setUpiMultiPspBankAccounts(ArrayList<UpiMultiPspBankAccount> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.upiMultiPspBankAccounts = arrayList;
    }

    public final void setUpiPspBindingDetails(ArrayList<UpiPspBindingDetails> arrayList) {
        this.upiPspBindingDetails = arrayList;
    }

    public final void setUpiVpaDetails(ArrayList<UpiVpaDetails> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.upiVpaDetails = arrayList;
    }

    public String toString() {
        return "UpiProfileDetail(upiVpaDetails=" + this.upiVpaDetails + ", upiPspBindingDetails=" + this.upiPspBindingDetails + ", upiMultiPspBankAccounts=" + this.upiMultiPspBankAccounts + ", profileStatus=" + this.profileStatus + ", upiLinkedMobileNumber=" + this.upiLinkedMobileNumber + ", countryCode=" + this.countryCode + ", isAnyAccMpinSet=" + this.isAnyAccMpinSet + ", isLiteOnboardEligible=" + this.isLiteOnboardEligible + ", upiCmIdDetails=" + this.upiCmIdDetails + ", upiLrnDetails=" + this.upiLrnDetails + ", upiCircleDetails=" + this.upiCircleDetails + ")";
    }

    public /* synthetic */ UpiProfileDetail(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str, String str2, String str3, Boolean bool, Boolean bool2, ArrayList arrayList4, UpiLrnDetails upiLrnDetails, UpiCircleDetails upiCircleDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ArrayList() : arrayList, (i10 & 2) != 0 ? new ArrayList() : arrayList2, (i10 & 4) != 0 ? new ArrayList() : arrayList3, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : bool, (i10 & 128) != 0 ? null : bool2, (i10 & 256) != 0 ? new ArrayList() : arrayList4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new UpiLrnDetails(null, null, null, null, null, null, null, null, null, null, null, 2047, null) : upiLrnDetails, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : upiCircleDetails);
    }

    public UpiProfileDetail(ArrayList<UpiVpaDetails> upiVpaDetails, ArrayList<UpiPspBindingDetails> arrayList, ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts, String str, String str2, String str3, Boolean bool, Boolean bool2, ArrayList<UpiCmIdDetails> upiCmIdDetails, UpiLrnDetails upiLrnDetails, UpiCircleDetails upiCircleDetails) {
        Intrinsics.checkNotNullParameter(upiVpaDetails, "upiVpaDetails");
        Intrinsics.checkNotNullParameter(upiMultiPspBankAccounts, "upiMultiPspBankAccounts");
        Intrinsics.checkNotNullParameter(upiCmIdDetails, "upiCmIdDetails");
        this.upiVpaDetails = upiVpaDetails;
        this.upiPspBindingDetails = arrayList;
        this.upiMultiPspBankAccounts = upiMultiPspBankAccounts;
        this.profileStatus = str;
        this.upiLinkedMobileNumber = str2;
        this.countryCode = str3;
        this.isAnyAccMpinSet = bool;
        this.isLiteOnboardEligible = bool2;
        this.upiCmIdDetails = upiCmIdDetails;
        this.upiLrnDetails = upiLrnDetails;
        this.upiCircleDetails = upiCircleDetails;
    }
}
