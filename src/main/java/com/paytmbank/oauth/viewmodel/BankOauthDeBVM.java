package com.paytmbank.oauth.viewmodel;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.oauth.utils.OAuthUtils;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p765z8.Bv3FS;
import p765z8.DebStatusAPIModel;
import p765z8.InitiateDebAPIModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class BankOauthDeBVM extends Q5YIo {
    public static final MY3jR dNE3s = new MY3jR(null);
    public final ZKBAd fdmP9GD;
    public final AfGFIA gmzPK;
    public final AfGFIA njNibPNp;
    public final ZKBAd pz7TsV;
    public final ZKBAd vo5p9AUA;
    public final AfGFIA vskcqLTQ;
    public final AfGFIA xINpNt2d;
    public final ZKBAd zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public final String eszJ2B0a;

        /* JADX INFO: renamed from: com.paytmbank.oauth.viewmodel.BankOauthDeBVM$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1271AAnYcst extends AAnYcst {
            public final N1vNRFSd aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1271AAnYcst(N1vNRFSd debError) {
                super(debError.eszJ2B0a(), null);
                Intrinsics.checkNotNullParameter(debError, "debError");
                this.aXYSYCVY = debError;
            }

            public final N1vNRFSd aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1271AAnYcst) && Intrinsics.areEqual(this.aXYSYCVY, ((C1271AAnYcst) obj).aXYSYCVY);
            }

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "DeBErrorState(debError=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends AAnYcst {
            public final String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GU39Hcg(String msg) {
                super("SuccessDone", null);
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.aXYSYCVY = msg;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof GU39Hcg) && Intrinsics.areEqual(this.aXYSYCVY, ((GU39Hcg) obj).aXYSYCVY);
            }

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "SuccessDone(msg=" + this.aXYSYCVY + ")";
            }

            public /* synthetic */ GU39Hcg(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "" : str);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends AAnYcst {
            public final boolean aXYSYCVY;
            public final String eLbhX59K;
            public final String ivfTYNl;
            public final String zDWsfFRp;

            public /* synthetic */ LNd998w(boolean z10, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3);
            }

            public final String aXYSYCVY() {
                return this.ivfTYNl;
            }

            public final String eLbhX59K() {
                return this.zDWsfFRp;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LNd998w)) {
                    return false;
                }
                LNd998w lNd998w = (LNd998w) obj;
                return this.aXYSYCVY == lNd998w.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl);
            }

            public int hashCode() {
                return (((((Boolean.hashCode(this.aXYSYCVY) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
            }

            public final String ivfTYNl() {
                return this.eLbhX59K;
            }

            public String toString() {
                return "ProceedToSend(initApi=" + this.aXYSYCVY + ", ssId=" + this.eLbhX59K + ", iccId=" + this.zDWsfFRp + ", carrier=" + this.ivfTYNl + ")";
            }

            public final boolean zDWsfFRp() {
                return this.aXYSYCVY;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(boolean z10, String ssId, String iccId, String carrier) {
                super("ProceedToSend", null);
                Intrinsics.checkNotNullParameter(ssId, "ssId");
                Intrinsics.checkNotNullParameter(iccId, "iccId");
                Intrinsics.checkNotNullParameter(carrier, "carrier");
                this.aXYSYCVY = z10;
                this.eLbhX59K = ssId;
                this.zDWsfFRp = iccId;
                this.ivfTYNl = carrier;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final boolean aXYSYCVY;
            public final String eLbhX59K;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(boolean z10, String onScreen) {
                super(null, 1, 0 == true ? 1 : 0);
                Intrinsics.checkNotNullParameter(onScreen, "onScreen");
                this.aXYSYCVY = z10;
                this.eLbhX59K = onScreen;
            }

            public final boolean aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final String eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MY3jR)) {
                    return false;
                }
                MY3jR mY3jR = (MY3jR) obj;
                return this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.aXYSYCVY) * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return "DISMISS(close=" + this.aXYSYCVY + ", onScreen=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends AAnYcst {
            public static final N1vNRFSd aXYSYCVY = new N1vNRFSd();

            public N1vNRFSd() {
                super("SelectOnMultiSimDevice", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AAnYcst {
            public static final RFQ3AA8 aXYSYCVY = new RFQ3AA8();

            public RFQ3AA8() {
                super(null, 1, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends AAnYcst {
            public final InitiateDebAPIModel aXYSYCVY;
            public final Bv3FS eLbhX59K;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W7Cnq5(InitiateDebAPIModel initSmsData, Bv3FS inputData) {
                super("StartVerifyingMobile", null);
                Intrinsics.checkNotNullParameter(initSmsData, "initSmsData");
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                this.aXYSYCVY = initSmsData;
                this.eLbhX59K = inputData;
            }

            public final InitiateDebAPIModel aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final Bv3FS eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof W7Cnq5)) {
                    return false;
                }
                W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
                return Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K);
            }

            public int hashCode() {
                return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return "StartVerifyingMobile(initSmsData=" + this.aXYSYCVY + ", inputData=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends AAnYcst {
            public static final XbU7b aXYSYCVY = new XbU7b();

            public XbU7b() {
                super("ShowSuccess", null);
            }
        }

        public /* synthetic */ AAnYcst(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public /* synthetic */ AAnYcst(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ String $mobile;
        public final /* synthetic */ String $operator;
        public final /* synthetic */ String $simIdentifier;
        public int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PBNetworkCommonApiListener {
            public final /* synthetic */ BankOauthDeBVM njNibPNp;

            public MY3jR(BankOauthDeBVM bankOauthDeBVM) {
                this.njNibPNp = bankOauthDeBVM;
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                this.njNibPNp.gmzPK.setValue(new LNd998w.AAnYcst(false));
                Pair pairOsx7Pl0E = pBNetworkCustomError != null ? C8.LNd998w.eszJ2B0a.osx7Pl0E(pBNetworkCustomError) : new Pair("", "");
                this.njNibPNp.gmzPK.setValue(new LNd998w.MY3jR((String) pairOsx7Pl0E.getFirst(), (String) pairOsx7Pl0E.getSecond()));
                Object first = pairOsx7Pl0E.getFirst();
                Object second = pairOsx7Pl0E.getSecond();
                Objects.toString(first);
                Objects.toString(second);
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
                this.njNibPNp.gmzPK.setValue(new LNd998w.AAnYcst(false));
                if (pBNetworkDataModel == null) {
                    this.njNibPNp.gmzPK.setValue(new LNd998w.MY3jR("", ""));
                    return;
                }
                BankOauthDeBVM bankOauthDeBVM = this.njNibPNp;
                if (!(pBNetworkDataModel instanceof InitiateDebAPIModel)) {
                    bankOauthDeBVM.gmzPK.setValue(new LNd998w.MY3jR("", ""));
                    return;
                }
                pBNetworkDataModel.toString();
                InitiateDebAPIModel initiateDebAPIModel = (InitiateDebAPIModel) pBNetworkDataModel;
                if (StringsKt.equals("success", initiateDebAPIModel.getStatus(), true)) {
                    bankOauthDeBVM.gmzPK.setValue(new LNd998w.RFQ3AA8(initiateDebAPIModel));
                    return;
                }
                AfGFIA afGFIA = bankOauthDeBVM.gmzPK;
                String responseCode = initiateDebAPIModel.getResponseCode();
                if (responseCode == null) {
                    responseCode = "";
                }
                String message = initiateDebAPIModel.getMessage();
                afGFIA.setValue(new LNd998w.MY3jR(responseCode, message != null ? message : ""));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Context context, String str, String str2, String str3, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$mobile = str;
            this.$simIdentifier = str2;
            this.$operator = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankOauthDeBVM.this.new GU39Hcg(this.$context, this.$mobile, this.$simIdentifier, this.$operator, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BankOauthDeBVM.this.gmzPK.setValue(new LNd998w.AAnYcst(true));
            p558s8.AAnYcst.eszJ2B0a.aXYSYCVY(this.$context, new MY3jR(BankOauthDeBVM.this), this.$mobile, this.$simIdentifier, this.$operator);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends LNd998w {
            public final boolean eszJ2B0a;

            public AAnYcst(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "Loading(isLoading=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends LNd998w {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String responseCode, String responseMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(responseCode, "responseCode");
                Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
                this.eszJ2B0a = responseCode;
                this.aXYSYCVY = responseMessage;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MY3jR)) {
                    return false;
                }
                MY3jR mY3jR = (MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Error(responseCode=" + this.eszJ2B0a + ", responseMessage=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends LNd998w {
            public final InitiateDebAPIModel eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(InitiateDebAPIModel initApiResData) {
                super(null);
                Intrinsics.checkNotNullParameter(initApiResData, "initApiResData");
                this.eszJ2B0a = initApiResData;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
            }

            public final InitiateDebAPIModel eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Success(initApiResData=" + this.eszJ2B0a + ")";
            }
        }

        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }

        public final void aXYSYCVY(String str) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd {
        public final String eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends N1vNRFSd {
            public static final AAnYcst aXYSYCVY = new AAnYcst();

            public AAnYcst() {
                super("InterveneFailed", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends N1vNRFSd {
            public static final GU39Hcg aXYSYCVY = new GU39Hcg();

            public GU39Hcg() {
                super("SimMismatch", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends N1vNRFSd {
            public final InitiateDebAPIModel aXYSYCVY;
            public final Bv3FS eLbhX59K;

            public HicDZW(InitiateDebAPIModel initiateDebAPIModel, Bv3FS bv3FS) {
                super("SmsSendingFailed", null);
                this.aXYSYCVY = initiateDebAPIModel;
                this.eLbhX59K = bv3FS;
            }

            public final InitiateDebAPIModel aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final Bv3FS eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof HicDZW)) {
                    return false;
                }
                HicDZW hicDZW = (HicDZW) obj;
                return Intrinsics.areEqual(this.aXYSYCVY, hicDZW.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, hicDZW.eLbhX59K);
            }

            public int hashCode() {
                InitiateDebAPIModel initiateDebAPIModel = this.aXYSYCVY;
                int iHashCode = (initiateDebAPIModel == null ? 0 : initiateDebAPIModel.hashCode()) * 31;
                Bv3FS bv3FS = this.eLbhX59K;
                return iHashCode + (bv3FS != null ? bv3FS.hashCode() : 0);
            }

            public String toString() {
                return "SmsSendingFailed(initSmsData=" + this.aXYSYCVY + ", inputData=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH extends N1vNRFSd {
            public static final JQAVH aXYSYCVY = new JQAVH();

            public JQAVH() {
                super(SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN, null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends N1vNRFSd {
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final String zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(String ssId, String iccId, String carrier) {
                super("MultiSimMismatch", null);
                Intrinsics.checkNotNullParameter(ssId, "ssId");
                Intrinsics.checkNotNullParameter(iccId, "iccId");
                Intrinsics.checkNotNullParameter(carrier, "carrier");
                this.aXYSYCVY = ssId;
                this.eLbhX59K = iccId;
                this.zDWsfFRp = carrier;
            }

            public final String aXYSYCVY() {
                return this.zDWsfFRp;
            }

            public final String eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LNd998w)) {
                    return false;
                }
                LNd998w lNd998w = (LNd998w) obj;
                return Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp);
            }

            public int hashCode() {
                return (((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
            }

            public String toString() {
                return "MultiSimMismatch(ssId=" + this.aXYSYCVY + ", iccId=" + this.eLbhX59K + ", carrier=" + this.zDWsfFRp + ")";
            }

            public final String zDWsfFRp() {
                return this.aXYSYCVY;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Lx1jI extends N1vNRFSd {
            public final String aXYSYCVY;
            public final String eLbhX59K;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Lx1jI(String errorCode, String errorMsg) {
                super("VerificationFailed", null);
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                this.aXYSYCVY = errorCode;
                this.eLbhX59K = errorMsg;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final String eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Lx1jI)) {
                    return false;
                }
                Lx1jI lx1jI = (Lx1jI) obj;
                return Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lx1jI.eLbhX59K);
            }

            public int hashCode() {
                return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return "VerificationFailed(errorCode=" + this.aXYSYCVY + ", errorMsg=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends N1vNRFSd {
            public static final MY3jR aXYSYCVY = new MY3jR();

            public MY3jR() {
                super("AirplaneModeOn", null);
            }
        }

        /* JADX INFO: renamed from: com.paytmbank.oauth.viewmodel.BankOauthDeBVM$N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1272N1vNRFSd extends N1vNRFSd {
            public static final C1272N1vNRFSd aXYSYCVY = new C1272N1vNRFSd();

            public C1272N1vNRFSd() {
                super("NetworkFailed", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends N1vNRFSd {
            public static final RFQ3AA8 aXYSYCVY = new RFQ3AA8();

            public RFQ3AA8() {
                super("MaxLimitReach", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends N1vNRFSd {
            public static final W7Cnq5 aXYSYCVY = new W7Cnq5();

            public W7Cnq5() {
                super("NoSimCard", null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends N1vNRFSd {
            public static final XbU7b aXYSYCVY = new XbU7b();

            public XbU7b() {
                super("NetworkTimeout", null);
            }
        }

        public /* synthetic */ N1vNRFSd(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public N1vNRFSd(String str) {
            this.eszJ2B0a = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public AAnYcst(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "Loading(isLoading=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String responseCode, String responseMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(responseCode, "responseCode");
                Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
                this.eszJ2B0a = responseCode;
                this.aXYSYCVY = responseMessage;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MY3jR)) {
                    return false;
                }
                MY3jR mY3jR = (MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Error(responseCode=" + this.eszJ2B0a + ", responseMessage=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: renamed from: com.paytmbank.oauth.viewmodel.BankOauthDeBVM$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1273RFQ3AA8 extends RFQ3AA8 {
            public final DebStatusAPIModel eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1273RFQ3AA8(DebStatusAPIModel success) {
                super(null);
                Intrinsics.checkNotNullParameter(success, "success");
                this.eszJ2B0a = success;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1273RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((C1273RFQ3AA8) obj).eszJ2B0a);
            }

            public final DebStatusAPIModel eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Success(success=" + this.eszJ2B0a + ")";
            }
        }

        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ p765z8.RFQ3AA8 $deBRequestDataModel;
        public int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PBNetworkCommonApiListener {
            public final /* synthetic */ BankOauthDeBVM njNibPNp;

            public MY3jR(BankOauthDeBVM bankOauthDeBVM) {
                this.njNibPNp = bankOauthDeBVM;
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                this.njNibPNp.xINpNt2d.setValue(new RFQ3AA8.AAnYcst(false));
                Pair pairOsx7Pl0E = pBNetworkCustomError != null ? C8.LNd998w.eszJ2B0a.osx7Pl0E(pBNetworkCustomError) : new Pair("", "");
                this.njNibPNp.xINpNt2d.setValue(new RFQ3AA8.MY3jR((String) pairOsx7Pl0E.getFirst(), (String) pairOsx7Pl0E.getSecond()));
                Object first = pairOsx7Pl0E.getFirst();
                Object second = pairOsx7Pl0E.getSecond();
                Objects.toString(first);
                Objects.toString(second);
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
                this.njNibPNp.xINpNt2d.setValue(new RFQ3AA8.AAnYcst(false));
                if (pBNetworkDataModel == null) {
                    this.njNibPNp.xINpNt2d.setValue(new RFQ3AA8.MY3jR("", ""));
                    return;
                }
                BankOauthDeBVM bankOauthDeBVM = this.njNibPNp;
                if (!(pBNetworkDataModel instanceof DebStatusAPIModel)) {
                    bankOauthDeBVM.xINpNt2d.setValue(new RFQ3AA8.MY3jR("", ""));
                    return;
                }
                pBNetworkDataModel.toString();
                DebStatusAPIModel debStatusAPIModel = (DebStatusAPIModel) pBNetworkDataModel;
                if (StringsKt.equals("COMPLETED", debStatusAPIModel.getWorkflowStatus(), true) || StringsKt.equals("IN_PROGRESS", debStatusAPIModel.getWorkflowStatus(), true)) {
                    bankOauthDeBVM.xINpNt2d.setValue(new RFQ3AA8.C1273RFQ3AA8(debStatusAPIModel));
                    return;
                }
                AfGFIA afGFIA = bankOauthDeBVM.xINpNt2d;
                String responseCode = debStatusAPIModel.getResponseCode();
                if (responseCode == null) {
                    responseCode = "";
                }
                String message = debStatusAPIModel.getMessage();
                afGFIA.setValue(new RFQ3AA8.MY3jR(responseCode, message != null ? message : ""));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Context context, p765z8.RFQ3AA8 rfq3aa8, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$deBRequestDataModel = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankOauthDeBVM.this.new W7Cnq5(this.$context, this.$deBRequestDataModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BankOauthDeBVM.this.xINpNt2d.setValue(new RFQ3AA8.AAnYcst(true));
            p558s8.AAnYcst.eszJ2B0a.eszJ2B0a(this.$context, new MY3jR(BankOauthDeBVM.this), this.$deBRequestDataModel);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends XbU7b {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            public AAnYcst() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends XbU7b {
            public final boolean eszJ2B0a;

            public MY3jR(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MY3jR) && this.eszJ2B0a == ((MY3jR) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "AskForPermission(isUserAgree=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends XbU7b {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

            public RFQ3AA8() {
                super(null);
            }
        }

        public /* synthetic */ XbU7b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public XbU7b() {
        }
    }

    public BankOauthDeBVM() {
        AfGFIA afGFIA = new AfGFIA(XbU7b.AAnYcst.eszJ2B0a);
        this.njNibPNp = afGFIA;
        this.vo5p9AUA = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA(new LNd998w.AAnYcst(false));
        this.gmzPK = afGFIA2;
        this.zYD7SXW6 = afGFIA2;
        AfGFIA afGFIA3 = new AfGFIA(new RFQ3AA8.AAnYcst(false));
        this.xINpNt2d = afGFIA3;
        this.fdmP9GD = afGFIA3;
        AfGFIA afGFIA4 = new AfGFIA(AAnYcst.RFQ3AA8.aXYSYCVY);
        this.vskcqLTQ = afGFIA4;
        this.pz7TsV = afGFIA4;
    }

    public static /* synthetic */ void p5ixf7A(BankOauthDeBVM bankOauthDeBVM, AAnYcst aAnYcst, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        bankOauthDeBVM.hk3cm(aAnYcst, z10);
    }

    public final void hk3cm(AAnYcst uiNextScreen, boolean z10) {
        Intrinsics.checkNotNullParameter(uiNextScreen, "uiNextScreen");
        Objects.toString(uiNextScreen);
        AfGFIA afGFIA = this.vskcqLTQ;
        if (!z10 && OAuthUtils.eszJ2B0a.aXYSYCVY().isEmpty()) {
            uiNextScreen = new AAnYcst.C1271AAnYcst(N1vNRFSd.W7Cnq5.aXYSYCVY);
        }
        afGFIA.setValue(uiNextScreen);
    }

    public final ZKBAd i8UtiT() {
        return this.vo5p9AUA;
    }

    public final void mdZSo(Context context, p765z8.RFQ3AA8 deBRequestDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deBRequestDataModel, "deBRequestDataModel");
        dNE3s.aXYSYCVY("callDeBExecuteApi {deBRequestDataModel: " + deBRequestDataModel + "}");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(context, deBRequestDataModel, null), 3, null);
    }

    public final ZKBAd n40GqHTQ() {
        return this.fdmP9GD;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        dNE3s.aXYSYCVY("onCleared for VM: " + this);
    }

    public final void pRC4y(Context context, String mobile, String simIdentifier, String operator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(simIdentifier, "simIdentifier");
        Intrinsics.checkNotNullParameter(operator, "operator");
        dNE3s.aXYSYCVY("callDeBInitApi {mobile: " + mobile + ", simIdentifier: " + simIdentifier + ", operator: " + operator + "}");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(context, mobile, simIdentifier, operator, null), 3, null);
    }

    public final void pYrsb() {
        dNE3s.aXYSYCVY("resetting VM to initial state");
        this.gmzPK.setValue(new LNd998w.AAnYcst(false));
        this.njNibPNp.setValue(XbU7b.AAnYcst.eszJ2B0a);
        this.vskcqLTQ.setValue(AAnYcst.RFQ3AA8.aXYSYCVY);
        this.xINpNt2d.setValue(new RFQ3AA8.AAnYcst(false));
    }

    public final ZKBAd ueK9oLv() {
        return this.zYD7SXW6;
    }

    public final ZKBAd vY04b() {
        return this.pz7TsV;
    }

    public final void vZ7b2() {
        Object lNd998w;
        AfGFIA afGFIA = this.vskcqLTQ;
        if (OAuthUtils.eszJ2B0a.aXYSYCVY().isEmpty()) {
            lNd998w = new AAnYcst.C1271AAnYcst(N1vNRFSd.W7Cnq5.aXYSYCVY);
        } else {
            lNd998w = new AAnYcst.LNd998w(false, null, null, null, 15, null);
        }
        afGFIA.setValue(lNd998w);
    }

    public final void wsnPLH(XbU7b permissionState) {
        Intrinsics.checkNotNullParameter(permissionState, "permissionState");
        this.njNibPNp.setValue(permissionState);
    }
}
