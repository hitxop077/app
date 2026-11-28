package com.paytmbank.bankmt;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class b1 extends m0 {
    public String aunfN;
    public SUkpKn2 bBHqyf;
    public Long c7YX1WU9;
    public androidx.lifecycle.AfGFIA cOkM2;
    public androidx.lifecycle.AfGFIA ca3iT;
    public androidx.lifecycle.AfGFIA dNE3s;
    public final Handler dUMDR3;
    public final String egwiL;
    public SUkpKn2 fdmP9GD;
    public final Lazy gWHlGdCk;
    public P2PPostPaymentDataModel gmzPK;
    public String gzG2nSGx;
    public String hPPIn;
    public androidx.lifecycle.AfGFIA i2VlO;
    public String iAc5tE;
    public float iKLSkMU1;
    public JSONObject jac3rpKK;
    public long jjhZYMmG;
    public String kEFka3;
    public boolean kTQyJgB;
    public boolean lw3QOa;
    public String lxTJQA;
    public final Lazy mmRtg;
    public boolean nhkrxQ;
    public final RFQ3AA8 pl7gz;
    public String pz7TsV;
    public final androidx.lifecycle.RNKsLmd qIFPdAS;
    public String qLTwSRg;
    public boolean qfNLGfG;
    public UhFXwfhx rNBr2J6;
    public androidx.lifecycle.AfGFIA sRtu3PUY;
    public String tEbMphw;
    public String tsE7SX;
    public Long unpHX;
    public final Lazy utI2b6;
    public boolean vo5p9AUA;
    public SUkpKn2 vskcqLTQ;
    public String vzUOf;
    public ArrayList xDFeab8G;
    public SUkpKn2 xINpNt2d;
    public SUkpKn2 xnFvJEz;
    public androidx.lifecycle.AfGFIA ytgMq;
    public PPSTransactionResponse zYD7SXW6;
    public androidx.lifecycle.AfGFIA zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1520a;

        public AAnYcst(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b1.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1520a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b1.this.ygu2r();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1522a;

        public LNd998w(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b1.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Context contextZPJpxWz;
            PxxW8Q1 pxxW8Q1EszJ2B0a;
            Context contextZPJpxWz2;
            PxxW8Q1 pxxW8Q1EszJ2B0a2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1522a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (b1.this.kTQyJgB) {
                PPSTransactionResponse pPSTransactionResponseLRish = b1.this.lRish();
                if (pPSTransactionResponseLRish != null) {
                    b1 b1Var = b1.this;
                    if (!pPSTransactionResponseLRish.getIsFromDeeplink() && !pPSTransactionResponseLRish.getIsLinkBasedPayment() && pPSTransactionResponseLRish.getIsFromMobileNumber() && (contextZPJpxWz2 = NUIvmoc.zPJpxWz()) != null && (pxxW8Q1EszJ2B0a2 = PxxW8Q1.eszJ2B0a.eszJ2B0a()) != null) {
                        PPSTransactionResponse pPSTransactionResponseLRish2 = b1Var.lRish();
                        String strD = pPSTransactionResponseLRish2 != null ? pPSTransactionResponseLRish2.d() : null;
                        String phoneNumber = pPSTransactionResponseLRish.getPhoneNumber();
                        String merchantLogo = pPSTransactionResponseLRish.getMerchantLogo();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        PPSTransactionResponse pPSTransactionResponseLRish3 = b1Var.lRish();
                        pxxW8Q1EszJ2B0a2.ivfTYNl(contextZPJpxWz2, strD, phoneNumber, merchantLogo, jCurrentTimeMillis, pPSTransactionResponseLRish3 != null ? pPSTransactionResponseLRish3.n() : null, "wallet", PxxW8Q1.AAnYcst.NONE);
                    }
                }
            } else {
                P2PPostPaymentDataModel p2PPostPaymentDataModelHOufK = b1.this.hOufK();
                if (!p2PPostPaymentDataModelHOufK.getIsFromDeeplink() && !p2PPostPaymentDataModelHOufK.getIsLinkBasedPayment() && p2PPostPaymentDataModelHOufK.getIsFromMobileNumber() && (contextZPJpxWz = NUIvmoc.zPJpxWz()) != null && (pxxW8Q1EszJ2B0a = PxxW8Q1.eszJ2B0a.eszJ2B0a()) != null) {
                    pxxW8Q1EszJ2B0a.ivfTYNl(contextZPJpxWz, p2PPostPaymentDataModelHOufK.e(), p2PPostPaymentDataModelHOufK.getPhoneNumber(), p2PPostPaymentDataModelHOufK.getMerchantLogo(), System.currentTimeMillis(), p2PPostPaymentDataModelHOufK.r(), "wallet", PxxW8Q1.AAnYcst.NONE);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        SUCCESS,
        PENDING,
        FAILED;


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1528e = EnumEntriesKt.enumEntries(a());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends CountDownTimer {
        public final /* synthetic */ Application aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Application application, long j10) {
            super(j10, 1000L);
            this.aXYSYCVY = application;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            b1.this.rJZoEBN().postValue(Integer.valueOf(com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.EnumC1263MY3jR.ICON_LOADER.b()));
            if (!b1.this.kTQyJgB) {
                try {
                    P2PPostPaymentDataModel p2PPostPaymentDataModelHOufK = b1.this.hOufK();
                    S104V s104v = S104V.DEEMED;
                    ArrayList arrayList = b1.this.xDFeab8G;
                    boolean zHdY4U1I = b1.this.hdY4U1I();
                    float fAaT6EaG = b1.this.aaT6EaG();
                    Context applicationContext = this.aXYSYCVY.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    P2PPostPaymentDataModel.a(p2PPostPaymentDataModelHOufK, s104v, arrayList, null, zHdY4U1I, fAaT6EaG, applicationContext, 4, null);
                    return;
                } catch (Exception e10) {
                    String unused = b1.this.egwiL;
                    if (e10.getMessage() == null) {
                        e10.getLocalizedMessage();
                    }
                    Context contextZPJpxWz = NUIvmoc.zPJpxWz();
                    if (contextZPJpxWz != null) {
                        b1 b1Var = b1.this;
                        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
                        if (bankMTInterfaceEszJ2B0a != null) {
                            bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz, "p2p_post_txn_processing_ptc_parsing_ui_model", "P2PPostPaymentViewModel", "error: " + e10 + " bffModel: " + b1Var.hOufK(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                            Unit unit = Unit.INSTANCE;
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            try {
                PPSTransactionResponse pPSTransactionResponseLRish = b1.this.lRish();
                if (pPSTransactionResponseLRish != null) {
                    S104V s104v2 = S104V.DEEMED;
                    ArrayList arrayList2 = b1.this.xDFeab8G;
                    boolean zHdY4U1I2 = b1.this.hdY4U1I();
                    float fAaT6EaG2 = b1.this.aaT6EaG();
                    Context applicationContext2 = this.aXYSYCVY.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    PPSTransactionResponse.a(pPSTransactionResponseLRish, s104v2, arrayList2, null, zHdY4U1I2, fAaT6EaG2, applicationContext2, 4, null);
                }
            } catch (Exception e11) {
                String unused2 = b1.this.egwiL;
                if (e11.getMessage() == null) {
                    e11.getLocalizedMessage();
                }
                Context contextZPJpxWz2 = NUIvmoc.zPJpxWz();
                if (contextZPJpxWz2 != null) {
                    b1 b1Var2 = b1.this;
                    BankMTInterface bankMTInterfaceEszJ2B0a2 = NUIvmoc.eszJ2B0a();
                    if (bankMTInterfaceEszJ2B0a2 != null) {
                        bankMTInterfaceEszJ2B0a2.sendHawkeyeCustomMessage(contextZPJpxWz2, "p2p_post_txn_processing_bff_parsing_ui_model", "P2PPostPaymentViewModel", "error: " + e11 + " bffModel: " + b1Var2.lRish(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            b1.this.ahxwvx7().postValue(String.valueOf(j10 / 1000));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.gmzPK = new P2PPostPaymentDataModel(null, null, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null, false, false, false, null, null, false, null, false, false, false, null, false, false, 0.0d, false, null, false, false, false, null, null, false, null, null, null, null, false, null, null, false, null, null, false, false, -1, 524287, null);
        this.xINpNt2d = new SUkpKn2();
        this.fdmP9GD = new SUkpKn2();
        this.vskcqLTQ = new SUkpKn2();
        this.dNE3s = new androidx.lifecycle.AfGFIA();
        this.i2VlO = new androidx.lifecycle.AfGFIA();
        this.zigsCJW = new androidx.lifecycle.AfGFIA();
        this.ca3iT = new androidx.lifecycle.AfGFIA();
        this.bBHqyf = new SUkpKn2();
        this.xnFvJEz = new SUkpKn2();
        this.cOkM2 = new androidx.lifecycle.AfGFIA();
        this.sRtu3PUY = new androidx.lifecycle.AfGFIA();
        this.ytgMq = new androidx.lifecycle.AfGFIA();
        this.qLTwSRg = "";
        this.kEFka3 = "";
        this.gzG2nSGx = "";
        this.aunfN = "";
        this.lxTJQA = "";
        this.egwiL = "P2PPostPaymentViewModel";
        this.gWHlGdCk = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.OhhnIqrf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(b1.i8UtiT());
            }
        });
        this.mmRtg = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.MCUSO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(b1.vZ7b2());
            }
        });
        this.jjhZYMmG = System.currentTimeMillis();
        this.xDFeab8G = new ArrayList();
        this.iKLSkMU1 = 0.22f;
        this.pl7gz = new RFQ3AA8(application, o8XBpFs() * 1000);
        this.dUMDR3 = new Handler();
        this.utI2b6 = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.HUwff
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b1.cS1hSU(this.njNibPNp);
            }
        });
        this.qIFPdAS = new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.bankmt.LzHtV
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) throws JSONException {
                b1.znIff(this.njNibPNp, (IJRDataModel) obj);
            }
        };
    }

    public static final Runnable cS1hSU(final b1 b1Var) {
        return new Runnable() { // from class: com.paytmbank.bankmt.ANa7XE
            @Override // java.lang.Runnable
            public final void run() {
                b1.m8rcW6(this.njNibPNp);
            }
        };
    }

    public static final long i8UtiT() {
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        if (bankMTInterfaceEszJ2B0a != null) {
            return bankMTInterfaceEszJ2B0a.getIntegerFromGTM("bank_mt_key_p2p_timer_delay", 2);
        }
        return 2L;
    }

    public static final void m8rcW6(b1 b1Var) {
        b1Var.zigsCJW.postValue(Integer.valueOf(com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.EnumC1263MY3jR.CLOCK_LOADER.b()));
        b1Var.pl7gz.start();
    }

    public static /* synthetic */ void mO2eijT(b1 b1Var, IJRDataModel iJRDataModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iJRDataModel = b1Var.gmzPK.getResponse();
        }
        b1Var.zY0gbzI(iJRDataModel);
    }

    public static final long vZ7b2() {
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        if (bankMTInterfaceEszJ2B0a != null) {
            return bankMTInterfaceEszJ2B0a.getIntegerFromGTM("bank_mt_key_p2p_timer_duration", 45);
        }
        return 45L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        if (r0.equals("TXN_FAILURE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r0.equals("TXN_SUCCESS") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        if (r0.equals("PENDING") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r0.equals("FAILURE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        r7.wsnPLH();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004e, code lost:
    
        if (r0.equals("SUCCESS") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        r7.n40GqHTQ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r0.equals(com.paytm.android.chat.bean.jsonbean.TxNotifyData.PAYMENT_STATUS_TXN_PENDING) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        r7.mdZSo();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void znIff(com.paytmbank.bankmt.b1 r7, net.one97.paytm.common.entity.IJRDataModel r8) throws org.json.JSONException {
        /*
            boolean r0 = r8 instanceof com.paytmbank.bankmt.JnxaAci
            if (r0 == 0) goto L8c
            r7.zY0gbzI(r8)
            r0 = r8
            com.paytmbank.bankmt.JnxaAci r0 = (com.paytmbank.bankmt.JnxaAci) r0
            com.paytmbank.bankmt.O4Wup9pT r0 = r0.getResponse()
            if (r0 == 0) goto L15
            java.lang.String r0 = r0.getStatus()
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L62
            int r1 = r0.hashCode()
            switch(r1) {
                case -1882253182: goto L55;
                case -1149187101: goto L48;
                case -368591510: goto L3b;
                case 35394935: goto L32;
                case 1228132078: goto L29;
                case 2008727669: goto L20;
                default: goto L1f;
            }
        L1f:
            goto L62
        L20:
            java.lang.String r1 = "TXN_FAILURE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44
            goto L62
        L29:
            java.lang.String r1 = "TXN_SUCCESS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L51
            goto L62
        L32:
            java.lang.String r1 = "PENDING"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
            goto L62
        L3b:
            java.lang.String r1 = "FAILURE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44
            goto L62
        L44:
            r7.wsnPLH()
            return
        L48:
            java.lang.String r1 = "SUCCESS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L51
            goto L62
        L51:
            r7.n40GqHTQ()
            return
        L55:
            java.lang.String r1 = "TXN_PENDING"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
            goto L62
        L5e:
            r7.mdZSo()
            return
        L62:
            r7.mdZSo()
            android.content.Context r2 = com.paytmbank.bankmt.NUIvmoc.zPJpxWz()
            if (r2 == 0) goto L8b
            com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface r1 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()
            if (r1 == 0) goto L8b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Empty status received in response, response -> "
            r7.append(r0)
            r7.append(r8)
            java.lang.String r5 = r7.toString()
            com.paytmbank.networkmodule.PBCommonNetworkCall$VerticalId r6 = com.paytmbank.networkmodule.PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER
            java.lang.String r3 = "Txn_Status_API_Response"
            java.lang.String r4 = "P2PPostPaymentViewModel"
            r1.sendHawkeyeCustomMessage(r2, r3, r4, r5, r6)
        L8b:
            return
        L8c:
            r7.mdZSo()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.bankmt.b1.znIff(com.paytmbank.bankmt.b1, net.one97.paytm.common.entity.IJRDataModel):void");
    }

    public final void aJzbOa5L() {
        BankMTInterface bankMTInterfaceEszJ2B0a;
        PPSTransactionResponse pPSTransactionResponse;
        this.xDFeab8G.clear();
        try {
            if (!this.gmzPK.getIsUPICC() && ((pPSTransactionResponse = this.zYD7SXW6) == null || !pPSTransactionResponse.getIsUPICC())) {
                String strJ = this.gmzPK.j();
                if (strJ == null) {
                    PPSTransactionResponse pPSTransactionResponse2 = this.zYD7SXW6;
                    strJ = pPSTransactionResponse2 != null ? pPSTransactionResponse2.i() : null;
                }
                if (strJ != null) {
                    int iHashCode = strJ.hashCode();
                    if (iHashCode != -2019126977) {
                        if (iHashCode != 84238) {
                            if (iHashCode != 2462282) {
                                if (iHashCode != 378796732) {
                                    return;
                                }
                                if (!strJ.equals("BALANCE")) {
                                    return;
                                }
                            } else if (!strJ.equals("PPBL")) {
                                return;
                            }
                            this.xDFeab8G.add("PPBL");
                            return;
                        }
                        if (!strJ.equals("UPI")) {
                            return;
                        }
                    } else if (!strJ.equals("UPI_LITE")) {
                        return;
                    }
                    this.xDFeab8G.addAll(CollectionsKt.listOf((Object[]) new String[]{"PCI", "PPBL_UPI", "ISO"}));
                    return;
                }
                return;
            }
            this.xDFeab8G.addAll(CollectionsKt.listOf((Object[]) new String[]{"PCI", "PPBL_UPI_RUPAY", "ISO"}));
        } catch (Exception e10) {
            Context contextZPJpxWz = NUIvmoc.zPJpxWz();
            if (contextZPJpxWz == null || (bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a()) == null) {
                return;
            }
            String message = e10.getMessage();
            if (message == null) {
                message = e10.getLocalizedMessage();
            }
            String str = message;
            Intrinsics.checkNotNull(str);
            bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz, "p2p-post-txn-logo", "P2PPostPaymentViewModel", str, PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
        }
    }

    public final float aaT6EaG() {
        return this.iKLSkMU1;
    }

    public final androidx.lifecycle.AfGFIA ahxwvx7() {
        return this.cOkM2;
    }

    public final void bbHLTg0(MY3jR mY3jR) {
        SUkpKn2 sUkpKn2ZPJpxWz;
        q621agW();
        this.pl7gz.cancel();
        this.dUMDR3.removeCallbacks(zqwV0());
        UhFXwfhx uhFXwfhx = this.rNBr2J6;
        if (uhFXwfhx == null || (sUkpKn2ZPJpxWz = uhFXwfhx.zPJpxWz()) == null) {
            return;
        }
        sUkpKn2ZPJpxWz.removeObserver(this.qIFPdAS);
    }

    public final androidx.lifecycle.AfGFIA dQccS3() {
        return this.sRtu3PUY;
    }

    public final String eGN7m5() {
        return this.aunfN;
    }

    public final String eeGvX4e() {
        return this.gzG2nSGx;
    }

    public final BankPPSPostTransactionUIDataModel fxjjp3L(S104V state) {
        Intrinsics.checkNotNullParameter(state, "state");
        P2PPostPaymentDataModel p2PPostPaymentDataModel = this.gmzPK;
        ArrayList arrayList = this.xDFeab8G;
        boolean z10 = this.qfNLGfG;
        float f10 = this.iKLSkMU1;
        Context applicationContext = getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        P2PPostPaymentDataModel.a(p2PPostPaymentDataModel, state, arrayList, null, z10, f10, applicationContext, 4, null).toString();
        P2PPostPaymentDataModel p2PPostPaymentDataModel2 = this.gmzPK;
        ArrayList arrayList2 = this.xDFeab8G;
        boolean z11 = this.qfNLGfG;
        float f11 = this.iKLSkMU1;
        Context applicationContext2 = getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return P2PPostPaymentDataModel.a(p2PPostPaymentDataModel2, state, arrayList2, null, z11, f11, applicationContext2, 4, null);
    }

    public final androidx.lifecycle.AfGFIA gUh8W() {
        return this.dNE3s;
    }

    public final P2PPostPaymentDataModel hOufK() {
        return this.gmzPK;
    }

    public final boolean hdY4U1I() {
        return this.qfNLGfG;
    }

    public final void hk3cm() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new LNd998w(null), 2, null);
    }

    public final Long jcL6PiUV() {
        return this.c7YX1WU9;
    }

    public final void kHUok5hr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pz7TsV = str;
    }

    public final String kYt7w() {
        String str = this.pz7TsV;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("receiverPhoneNumber");
        return null;
    }

    public final Long kwniG() {
        return this.unpHX;
    }

    public final androidx.lifecycle.AfGFIA lJEvO() {
        return this.i2VlO;
    }

    public final void lLajV96G(Intent intent) throws JSONException {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        vY04b();
        this.jjhZYMmG = System.currentTimeMillis();
        this.vo5p9AUA = intent != null ? intent.getBooleanExtra("wallet_test_run", false) : false;
        this.lw3QOa = intent != null ? intent.getBooleanExtra("isMerchantTxnIdPresent", false) : false;
        this.kTQyJgB = intent != null ? intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_FROM_BFF, false) : false;
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra(ScanNPayPaymentsConstants.KEY_CONTACT_DISPLAY_NAME)) == null) {
            stringExtra = "";
        }
        this.qLTwSRg = stringExtra;
        if (intent == null || (stringExtra2 = intent.getStringExtra(ScanNPayPaymentsConstants.KEY_PHONE_NO)) == null) {
            stringExtra2 = "";
        }
        kHUok5hr(stringExtra2);
        this.qfNLGfG = intent != null ? intent.getBooleanExtra("isLottieAnimationEnabled", false) : false;
        this.iKLSkMU1 = intent != null ? intent.getFloatExtra("lottieAnimationProgressPercentage", 0.22f) : 0.22f;
        if (intent == null || (stringExtra3 = intent.getStringExtra("key_status_message")) == null) {
            stringExtra3 = "";
        }
        this.gzG2nSGx = stringExtra3;
        if (intent == null || (stringExtra4 = intent.getStringExtra("ref_Id")) == null) {
            stringExtra4 = "";
        }
        this.aunfN = stringExtra4;
        if (intent != null && (stringExtra5 = intent.getStringExtra("amount")) != null) {
            str = stringExtra5;
        }
        this.lxTJQA = str;
        this.c7YX1WU9 = Long.valueOf(intent != null ? intent.getLongExtra("timestamp", System.currentTimeMillis()) : System.currentTimeMillis());
        this.unpHX = intent != null ? Long.valueOf(intent.getLongExtra("start_time", System.currentTimeMillis())) : null;
        if (this.kTQyJgB) {
            vtWRdB6(intent);
            P2PPostPaymentDataModel p2PPostPaymentDataModel = new P2PPostPaymentDataModel(null, null, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null, false, false, false, null, null, false, null, false, false, false, null, false, false, 0.0d, false, null, false, false, false, null, null, false, null, null, null, null, false, null, null, false, null, null, false, false, -1, 524287, null);
            this.gmzPK = p2PPostPaymentDataModel;
            IDClkQ0.eszJ2B0a.ivfTYNl(intent, p2PPostPaymentDataModel);
            this.gmzPK.a(new P2PTxnInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null));
        } else {
            P2PPostPaymentDataModel p2PPostPaymentDataModel2 = new P2PPostPaymentDataModel(null, null, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null, false, false, false, null, null, false, null, false, false, false, null, false, false, 0.0d, false, null, false, false, false, null, null, false, null, null, null, null, false, null, null, false, null, null, false, false, -1, 524287, null);
            this.gmzPK = p2PPostPaymentDataModel2;
            IDClkQ0.eszJ2B0a.ivfTYNl(intent, p2PPostPaymentDataModel2);
        }
        t6NhO2(intent);
        mbqfW();
        mO2eijT(this, null, 1, null);
        ueK9oLv();
        Objects.toString(this.gmzPK);
    }

    public final PPSTransactionResponse lRish() {
        return this.zYD7SXW6;
    }

    public final void mbqfW() {
        PPSTransactionResponse pPSTransactionResponse;
        TxnDetails txnDetails;
        if (this.kTQyJgB && (pPSTransactionResponse = this.zYD7SXW6) != null && pPSTransactionResponse.getIsBackPressOfflinePG()) {
            pRC4y();
            PPSTransactionResponse pPSTransactionResponse2 = this.zYD7SXW6;
            if (pPSTransactionResponse2 == null || (txnDetails = pPSTransactionResponse2.getTxnDetails()) == null) {
                return;
            }
            txnDetails.a("PENDING");
            return;
        }
        if (this.gmzPK.getIsBackPressOfflinePG()) {
            pRC4y();
            P2PPostPaymentDataModel p2PPostPaymentDataModel = this.gmzPK;
            P2PTxnInfo p2PTxnInfo = new P2PTxnInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
            p2PTxnInfo.j("PENDING");
            p2PPostPaymentDataModel.a(p2PTxnInfo);
        }
    }

    public final void mdZSo() {
        bbHLTg0(MY3jR.PENDING);
        this.ca3iT.postValue(Boolean.TRUE);
        com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR mY3jR = com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "PENDING".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        mY3jR.rtsRj(lowerCase);
    }

    public final String mnnFu() {
        return this.iAc5tE;
    }

    public final void mpAwBV() {
        SUkpKn2 sUkpKn2Q1ORKN;
        UhFXwfhx uhFXwfhx = new UhFXwfhx();
        this.rNBr2J6 = uhFXwfhx;
        if (this.kTQyJgB) {
            PPSTransactionResponse pPSTransactionResponse = this.zYD7SXW6;
            String strH = pPSTransactionResponse != null ? pPSTransactionResponse.h() : null;
            PPSTransactionResponse pPSTransactionResponse2 = this.zYD7SXW6;
            String refId = pPSTransactionResponse2 != null ? pPSTransactionResponse2.getRefId() : null;
            PPSTransactionResponse pPSTransactionResponse3 = this.zYD7SXW6;
            String strC = pPSTransactionResponse3 != null ? pPSTransactionResponse3.c() : null;
            PPSTransactionResponse pPSTransactionResponse4 = this.zYD7SXW6;
            String qrCodeId = pPSTransactionResponse4 != null ? pPSTransactionResponse4.getQrCodeId() : null;
            PPSTransactionResponse pPSTransactionResponse5 = this.zYD7SXW6;
            uhFXwfhx.dUI84(strH, refId, strC, qrCodeId, pPSTransactionResponse5 != null ? pPSTransactionResponse5.getMerchantVPA() : null, this.aunfN);
        } else {
            uhFXwfhx.dUI84(this.gmzPK.i(), this.gmzPK.getRefId(), this.gmzPK.d(), this.gmzPK.getQrCodeId(), this.gmzPK.getMerchantVPA(), this.aunfN);
        }
        UhFXwfhx uhFXwfhx2 = this.rNBr2J6;
        if (uhFXwfhx2 == null || (sUkpKn2Q1ORKN = uhFXwfhx2.q1ORKN()) == null) {
            return;
        }
        sUkpKn2Q1ORKN.observeForever(this.qIFPdAS);
    }

    public final boolean mtvoSHYx() {
        return this.vo5p9AUA;
    }

    public final void n40GqHTQ() throws JSONException {
        bbHLTg0(MY3jR.SUCCESS);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(SDKConstants.PAY_METHOD, this.hPPIn);
        if (Intrinsics.areEqual(this.gmzPK.getPaymentMode(), "UPI")) {
            jSONObject.put(p524r4.HicDZW.KEY_ACC_REF_ID, this.gmzPK.getUid());
        }
        jSONObject.put("isAddNdPayRecentPayMode", this.gmzPK.getIsAddNdPayRecentPayMode());
        this.dNE3s.setValue(Boolean.TRUE);
        this.xINpNt2d.eLbhX59K();
        this.xnFvJEz.eLbhX59K();
        hk3cm();
        com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR mY3jR = com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "SUCCESS".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        mY3jR.rtsRj(lowerCase);
    }

    public final androidx.lifecycle.AfGFIA nTsRtF9() {
        return this.ca3iT;
    }

    public final long o8XBpFs() {
        return ((Number) this.mmRtg.getValue()).longValue();
    }

    @Override // com.paytmbank.bankmt.m0, androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        UhFXwfhx uhFXwfhx = this.rNBr2J6;
        if (uhFXwfhx != null) {
            uhFXwfhx.uTIfLNK0();
        }
    }

    public final BankPPSPostTransactionUIDataModel p5ixf7A(S104V state) {
        S104V s104v;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelA;
        Intrinsics.checkNotNullParameter(state, "state");
        PPSTransactionResponse pPSTransactionResponse = this.zYD7SXW6;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelA2 = null;
        if (pPSTransactionResponse != null) {
            ArrayList arrayList = this.xDFeab8G;
            boolean z10 = this.qfNLGfG;
            float f10 = this.iKLSkMU1;
            Context applicationContext = getApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            s104v = state;
            bankPPSPostTransactionUIDataModelA = PPSTransactionResponse.a(pPSTransactionResponse, s104v, arrayList, null, z10, f10, applicationContext, 4, null);
        } else {
            s104v = state;
            bankPPSPostTransactionUIDataModelA = null;
        }
        String.valueOf(bankPPSPostTransactionUIDataModelA);
        PPSTransactionResponse pPSTransactionResponse2 = this.zYD7SXW6;
        if (pPSTransactionResponse2 != null) {
            ArrayList arrayList2 = this.xDFeab8G;
            boolean z11 = this.qfNLGfG;
            float f11 = this.iKLSkMU1;
            Context applicationContext2 = getApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            bankPPSPostTransactionUIDataModelA2 = PPSTransactionResponse.a(pPSTransactionResponse2, s104v, arrayList2, null, z11, f11, applicationContext2, 4, null);
        }
        Intrinsics.checkNotNull(bankPPSPostTransactionUIDataModelA2);
        return bankPPSPostTransactionUIDataModelA2;
    }

    public final void pRC4y() {
        aJzbOa5L();
        this.zigsCJW.postValue(Integer.valueOf(com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.EnumC1263MY3jR.NO_LOADER.b()));
        mpAwBV();
        this.dUMDR3.postDelayed(zqwV0(), uGNMI() * ((long) 1000));
        ytuWpJ();
    }

    public final void q621agW() {
        PPSTransactionResponse pPSTransactionResponse;
        this.xDFeab8G.clear();
        if (this.gmzPK.getIsUPICC() || ((pPSTransactionResponse = this.zYD7SXW6) != null && pPSTransactionResponse.getIsUPICC())) {
            this.xDFeab8G.add("PPBL_UPI_RUPAY");
            return;
        }
        String strJ = this.gmzPK.j();
        if (strJ == null) {
            PPSTransactionResponse pPSTransactionResponse2 = this.zYD7SXW6;
            strJ = pPSTransactionResponse2 != null ? pPSTransactionResponse2.i() : null;
        }
        if (strJ != null) {
            int iHashCode = strJ.hashCode();
            if (iHashCode != -2019126977) {
                if (iHashCode != 84238) {
                    if (iHashCode != 2462282) {
                        if (iHashCode != 378796732 || !strJ.equals("BALANCE")) {
                            return;
                        }
                    } else if (!strJ.equals("PPBL")) {
                        return;
                    }
                    this.xDFeab8G.add("PPBL");
                    return;
                }
                if (!strJ.equals("UPI")) {
                    return;
                }
            } else if (!strJ.equals("UPI_LITE")) {
                return;
            }
            this.xDFeab8G.add("PPBL_UPI");
        }
    }

    public final androidx.lifecycle.AfGFIA rJZoEBN() {
        return this.zigsCJW;
    }

    public final void t6NhO2(Intent intent) {
        this.hPPIn = intent != null ? intent.getStringExtra("ga_selected_instrument") : null;
        this.tEbMphw = intent != null ? intent.getStringExtra("ga_shimmer_type") : null;
        this.vzUOf = intent != null ? intent.getStringExtra("ga_label_4") : null;
        this.tsE7SX = intent != null ? intent.getStringExtra("ga_label_6") : null;
        if (!this.kTQyJgB) {
            this.gmzPK.s(Intrinsics.areEqual("UPI_CC", this.hPPIn));
            return;
        }
        PPSTransactionResponse pPSTransactionResponse = this.zYD7SXW6;
        if (pPSTransactionResponse != null) {
            pPSTransactionResponse.a(Intrinsics.areEqual("UPI_CC", this.hPPIn));
        }
    }

    public final long uGNMI() {
        return ((Number) this.gWHlGdCk.getValue()).longValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void ueK9oLv() throws JSONException {
        String txnStatus;
        String str;
        TxnDetails txnDetails;
        String txnStatus2;
        if (this.kTQyJgB) {
            PPSTransactionResponse pPSTransactionResponse = this.zYD7SXW6;
            if (pPSTransactionResponse == null || (txnDetails = pPSTransactionResponse.getTxnDetails()) == null || (txnStatus2 = txnDetails.getTxnStatus()) == null) {
                return;
            }
            switch (txnStatus2.hashCode()) {
                case -1882253182:
                    if (!txnStatus2.equals(TxNotifyData.PAYMENT_STATUS_TXN_PENDING)) {
                    }
                    pRC4y();
                    break;
                case -1149187101:
                    if (!txnStatus2.equals("SUCCESS")) {
                    }
                    n40GqHTQ();
                    break;
                case -368591510:
                    if (!txnStatus2.equals("FAILURE")) {
                    }
                    wsnPLH();
                    break;
                case 35394935:
                    if (!txnStatus2.equals("PENDING")) {
                    }
                    pRC4y();
                    break;
                case 1228132078:
                    if (!txnStatus2.equals("TXN_SUCCESS")) {
                    }
                    n40GqHTQ();
                    break;
                case 2008727669:
                    if (!txnStatus2.equals("TXN_FAILURE")) {
                    }
                    wsnPLH();
                    break;
            }
        }
        P2PTxnInfo txnInfo = this.gmzPK.getTxnInfo();
        if (txnInfo == null || (txnStatus = txnInfo.getTxnStatus()) == null) {
            return;
        }
        switch (txnStatus.hashCode()) {
            case -1882253182:
                if (!txnStatus.equals(TxNotifyData.PAYMENT_STATUS_TXN_PENDING)) {
                }
                str = this.aunfN;
                if (str == null && str.length() != 0) {
                    pRC4y();
                } else {
                    this.nhkrxQ = true;
                    mdZSo();
                }
                break;
            case -1149187101:
                if (!txnStatus.equals("SUCCESS")) {
                }
                this.nhkrxQ = true;
                n40GqHTQ();
                break;
            case -368591510:
                if (!txnStatus.equals("FAILURE")) {
                }
                this.nhkrxQ = true;
                wsnPLH();
                break;
            case 35394935:
                if (!txnStatus.equals("PENDING")) {
                }
                str = this.aunfN;
                if (str == null) {
                }
                this.nhkrxQ = true;
                mdZSo();
                break;
            case 1228132078:
                if (!txnStatus.equals("TXN_SUCCESS")) {
                }
                this.nhkrxQ = true;
                n40GqHTQ();
                break;
            case 2008727669:
                if (!txnStatus.equals("TXN_FAILURE")) {
                }
                this.nhkrxQ = true;
                wsnPLH();
                break;
        }
    }

    public final void vY04b() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new AAnYcst(null), 2, null);
    }

    public final void vtWRdB6(Intent intent) {
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra(ScanNPayPaymentsConstants.KEY_BUNDLE) : null;
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.paytmbank.bankmt.moneytransfer.ppsNew.data.PPSTransactionResponse");
        PPSTransactionResponse pPSTransactionResponse = (PPSTransactionResponse) serializableExtra;
        this.zYD7SXW6 = pPSTransactionResponse;
        if (pPSTransactionResponse != null) {
            pPSTransactionResponse.a(intent);
        }
    }

    public final void wsnPLH() {
        bbHLTg0(MY3jR.FAILED);
        this.i2VlO.postValue(Boolean.TRUE);
        com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR mY3jR = com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "FAILURE".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        mY3jR.rtsRj(lowerCase);
    }

    public final String xaBTL6e() {
        return this.lxTJQA;
    }

    public final void ygu2r() {
        BankMTInterface bankMTInterfaceEszJ2B0a;
        if (this.kEFka3.length() == 0) {
            BankMTInterface bankMTInterfaceEszJ2B0a2 = NUIvmoc.eszJ2B0a();
            this.kEFka3 = String.valueOf(bankMTInterfaceEszJ2B0a2 != null ? bankMTInterfaceEszJ2B0a2.getStringFromGTM("bank_mt_scan&pay_repeat_cta_config_android", "{\"UPI_DEEPLINK\":9,\"LINK_PAYMENT\":9}") : null);
            try {
                this.jac3rpKK = new JSONObject(this.kEFka3);
            } catch (Exception unused) {
                Context contextZPJpxWz = NUIvmoc.zPJpxWz();
                if (contextZPJpxWz == null || (bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a()) == null) {
                    return;
                }
                bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz, "PPS_REPEAT_CTA_PARSING_ERROR", "P2P PPS", "Cannot Parse [" + this.kEFka3 + "] to JSONObject", PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
            }
        }
    }

    public final void ytuWpJ() {
        if (this.vo5p9AUA) {
            return;
        }
        this.fdmP9GD.eLbhX59K();
    }

    public final void zY0gbzI(IJRDataModel iJRDataModel) {
        TxnDetails txnDetails;
        TxnDetails txnDetails2;
        PPSTransactionResponse pPSTransactionResponse = this.zYD7SXW6;
        String txnStatus = null;
        if (Intrinsics.areEqual((pPSTransactionResponse == null || (txnDetails2 = pPSTransactionResponse.getTxnDetails()) == null) ? null : txnDetails2.getTxnStatus(), "TXN_SUCCESS")) {
            return;
        }
        PPSTransactionResponse pPSTransactionResponse2 = this.zYD7SXW6;
        if (pPSTransactionResponse2 != null && (txnDetails = pPSTransactionResponse2.getTxnDetails()) != null) {
            txnStatus = txnDetails.getTxnStatus();
        }
        if (Intrinsics.areEqual(txnStatus, "TXN_SUCCESS")) {
            return;
        }
        IDClkQ0 iDClkQ0 = IDClkQ0.eszJ2B0a;
        P2PPostPaymentDataModel p2PPostPaymentDataModel = this.gmzPK;
        Context applicationContext = getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        iDClkQ0.qLLw0g(iJRDataModel, p2PPostPaymentDataModel, applicationContext);
    }

    public final Runnable zqwV0() {
        return (Runnable) this.utI2b6.getValue();
    }

    public final void a() {
    }
}
