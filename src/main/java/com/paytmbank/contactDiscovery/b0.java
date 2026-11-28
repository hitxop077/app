package com.paytmbank.contactDiscovery;

import android.app.Application;
import android.content.Intent;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.RNKsLmd;
import com.google.android.exoplayer2.WRf.SMGb;
import com.paytmbank.contactDiscovery.b0;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactRecentResponse;
import com.paytmbank.walletnew.utilitycommon.common.model.ResponseItem;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import com.paytmbank.walletnew.walletforMT.WalletAPIManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Function;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import p072c8.ContactBeneficiaryProvider;
import p072c8.EzDLb;
import p072c8.PxxW8Q1;
import p072c8.QeEV5ji;
import p072c8.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class b0 extends Z {
    public p072c8.JmXmcSi bBHqyf;
    public p072c8.JmXmcSi cOkM2;
    public p072c8.JmXmcSi ca3iT;
    public AfGFIA dNE3s;
    public int fdmP9GD;
    public final Application gmzPK;
    public p072c8.JmXmcSi i2VlO;
    public AfGFIA kEFka3;
    public AfGFIA lw3QOa;
    public AfGFIA pz7TsV;
    public AfGFIA qLTwSRg;
    public p072c8.JmXmcSi sRtu3PUY;
    public boolean vskcqLTQ;
    public boolean xINpNt2d;
    public p072c8.JmXmcSi xnFvJEz;
    public Boolean ytgMq;
    public boolean zYD7SXW6;
    public p072c8.JmXmcSi zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f1820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f1821b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1823d;

        public AAnYcst(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1821b = obj;
            this.f1823d |= Integer.MIN_VALUE;
            return b0.this.ueK9oLv(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1824a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements WalletMTCallBack {
            public final /* synthetic */ b0 eszJ2B0a;

            public MY3jR(b0 b0Var) {
                this.eszJ2B0a = b0Var;
            }

            @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
            public void onError(PBNetworkCustomError pBNetworkCustomError) {
                String alertMessage;
                String alertTitle;
                this.eszJ2B0a.lJEvO().postValue(pBNetworkCustomError != null ? new NUIvmoc.MY3jR(pBNetworkCustomError) : null);
                ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
                if (contactInterfaceAXYSYCVY != null) {
                    contactInterfaceAXYSYCVY.sendHawkeyeCustomMessage(this.eszJ2B0a.gmzPK, "error_ContactUpdateRecent", "recent_payment", String.valueOf(pBNetworkCustomError), PBCommonNetworkCall.VerticalId.PB_CONTACT_DISCOVERY);
                }
                if ((pBNetworkCustomError != null ? pBNetworkCustomError.networkResponse : null) == null || pBNetworkCustomError.getStatusCode() == -1) {
                    alertMessage = "The server is taking too long to respond OR something is wrong with your internet connection. Please try again later.";
                    alertTitle = "Network/Connection error";
                } else {
                    alertTitle = pBNetworkCustomError.getAlertTitle();
                    if (alertTitle == null) {
                        alertTitle = "Something went wrong";
                    }
                    alertMessage = pBNetworkCustomError.getAlertMessage();
                    if (alertMessage == null) {
                        alertMessage = "Unexpected error occurred";
                    }
                }
                this.eszJ2B0a.nTsRtF9().postValue(new EzDLb(alertTitle, alertMessage));
            }

            @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
            public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
                ArrayList arrayList;
                if (pBNetworkDataModel instanceof ContactRecentResponse) {
                    ContactRecentResponse contactRecentResponse = (ContactRecentResponse) pBNetworkDataModel;
                    List<ResponseItem> responseItems = contactRecentResponse.getResponseItems();
                    if (responseItems != null) {
                        HashSet hashSet = new HashSet();
                        arrayList = new ArrayList();
                        for (Object obj : responseItems) {
                            if (hashSet.add(((ResponseItem) obj).getPhoneNumber())) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    ContactRecentResponse contactRecentResponse2 = new ContactRecentResponse(contactRecentResponse.getOrderId(), contactRecentResponse.getResponse(), contactRecentResponse.getStatusMessage(), contactRecentResponse.getRequestGuid(), contactRecentResponse.getStatus(), contactRecentResponse.getStatusCode());
                    List<ResponseItem> listEmptyList = arrayList;
                    if (arrayList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    contactRecentResponse2.setResponseItems(listEmptyList);
                    this.eszJ2B0a.lJEvO().postValue(new NUIvmoc.AAnYcst(contactRecentResponse2));
                    this.eszJ2B0a.pYrsb(contactRecentResponse2);
                }
            }
        }

        public LNd998w(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b0.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1824a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WalletAPIManager.INSTANCE.getUserTransactionHistoryForContactV2(b0.this.gmzPK, new MY3jR(b0.this));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1826a;

        public MY3jR(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b0.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1826a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                b0 b0Var = b0.this;
                this.f1826a = 1;
                if (b0Var.ueK9oLv(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ContactRecentResponse f1829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b0 f1830c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ContactRecentResponse contactRecentResponse, b0 b0Var, Continuation continuation) {
            super(2, continuation);
            this.f1829b = contactRecentResponse;
            this.f1830c = b0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new N1vNRFSd(this.f1829b, this.f1830c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1828a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                List listEszJ2B0a = p072c8.RFQ3AA8.eszJ2B0a.eszJ2B0a(this.f1829b);
                if (!listEszJ2B0a.isEmpty()) {
                    VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
                    Application application = this.f1830c.gmzPK;
                    this.f1828a = 1;
                    if (vVpVRy.eLbhX59K(application, listEszJ2B0a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f1832b;

        public RFQ3AA8(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List list, Continuation continuation) {
            return ((RFQ3AA8) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            RFQ3AA8 rfq3aa8 = b0.this.new RFQ3AA8(continuation);
            rfq3aa8.f1832b = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1831a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b0.this.m8rcW6().postValue(p072c8.RFQ3AA8.eszJ2B0a.aXYSYCVY((List) this.f1832b));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public XbU7b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.gmzPK = application;
        this.xINpNt2d = true;
        this.fdmP9GD = O5Z56VT6.LNd998w.PAY.b();
        this.pz7TsV = new AfGFIA();
        this.dNE3s = new AfGFIA();
        this.i2VlO = new p072c8.JmXmcSi();
        this.zigsCJW = new p072c8.JmXmcSi();
        this.ca3iT = new p072c8.JmXmcSi();
        this.bBHqyf = new p072c8.JmXmcSi();
        this.xnFvJEz = new p072c8.JmXmcSi();
        this.cOkM2 = new p072c8.JmXmcSi();
        this.sRtu3PUY = new p072c8.JmXmcSi();
        this.lw3QOa = new AfGFIA();
        this.qLTwSRg = new AfGFIA();
        this.kEFka3 = new AfGFIA();
    }

    public static /* synthetic */ void hk3cm(b0 b0Var, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = UvR31Td.red;
        }
        b0Var.t6NhO2(str, i10);
    }

    public static final Unit kHUok5hr(b0 b0Var, boolean z10, ContactBeneficiaryProvider contactBeneficiaryProvider) {
        b0Var.pz7TsV.postValue(new Pair(Boolean.valueOf(z10), new ArrayList(contactBeneficiaryProvider.getBeneficiariesList())));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void p5ixf7A(b0 b0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        b0Var.mO2eijT(z10, z11);
    }

    public static final Unit vY04b(b0 b0Var, boolean z10, ContactBeneficiaryProvider contactBeneficiaryProvider) {
        b0Var.pz7TsV.postValue(new Pair(Boolean.valueOf(z10), new ArrayList(contactBeneficiaryProvider.getBeneficiariesList())));
        return Unit.INSTANCE;
    }

    public final p072c8.JmXmcSi aaT6EaG() {
        return this.zigsCJW;
    }

    public final void bbHLTg0(String phoneNo, String str, boolean z10, ContactDetail contactDetail, String str2) {
        Intrinsics.checkNotNullParameter(phoneNo, "phoneNo");
        Z.q621agW(this, "contacts_clicked", cS1hSU(), null, 4, null);
        this.dNE3s.postValue(new Pair((contactDetail != null || phoneNo.length() <= 0) ? contactDetail : new ContactDetail(str, null, null, null, null, null, phoneNo, 0, null, null, null, 1982, null), str2));
    }

    public final String cS1hSU() {
        return p072c8.Lx1jI.SEARCH_PAGE.b();
    }

    public final AfGFIA dQccS3() {
        return this.dNE3s;
    }

    public final void fxjjp3L(boolean z10) {
        this.xnFvJEz.postValue(Boolean.valueOf(z10));
    }

    public final IDClkQ0 hOufK() {
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new LNd998w(null), 2, null);
    }

    public final void i8UtiT(Intent intent) {
        Serializable serializableExtra;
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        this.xINpNt2d = contactInterfaceAXYSYCVY != null && contactInterfaceAXYSYCVY.getBooleanFromGTM("pbIsWalletScrollBarEnabled", true);
        if (intent != null) {
            this.fdmP9GD = intent.getIntExtra("launch_from", O5Z56VT6.LNd998w.PAY.b());
            this.zYD7SXW6 = intent.getBooleanExtra("syncData", false);
            if (intent.hasExtra("deeplink_shouldOpenKeyboard")) {
                this.ytgMq = Boolean.valueOf(intent.getBooleanExtra("deeplink_shouldOpenKeyboard", true));
            }
            if (!intent.hasExtra("scannerDeeplinkP2MTParams") || (serializableExtra = intent.getSerializableExtra("scannerDeeplinkP2MTParams")) == null) {
                return;
            }
            HashMap map = serializableExtra instanceof HashMap ? (HashMap) serializableExtra : null;
            if (map != null) {
                hdY4U1I().putAll(map);
            }
        }
    }

    public final void lAA5v0F(boolean z10) {
        this.bBHqyf.postValue(Boolean.valueOf(z10));
    }

    public final AfGFIA lJEvO() {
        return this.lw3QOa;
    }

    public final Boolean lLajV96G() {
        return this.ytgMq;
    }

    public final int lRish() {
        return this.fdmP9GD;
    }

    public final AfGFIA m8rcW6() {
        return this.qLTwSRg;
    }

    public final void mO2eijT(boolean z10, final boolean z11) {
        int iB = O5Z56VT6.AAnYcst.PAY_RECENTS_WITH_PHONEBOOK.b();
        if (z10) {
            QeEV5ji.eszJ2B0a.eszJ2B0a(this.gmzPK, this.fdmP9GD, iB, O5Z56VT6.GU39Hcg.PHONEBOOK_SERVER_SYNC.b()).observeForever(new XbU7b(new Function1() { // from class: c8.VX4rr
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return b0.vY04b(this.njNibPNp, z11, (ContactBeneficiaryProvider) obj);
                }
            }));
        } else {
            QeEV5ji.eszJ2B0a.eszJ2B0a(this.gmzPK, this.fdmP9GD, iB, O5Z56VT6.GU39Hcg.PHONEBOOK_NO_SERVER_SYNC.b()).observeForever(new XbU7b(new Function1() { // from class: c8.ZnYtB8l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return b0.kHUok5hr(this.njNibPNp, z11, (ContactBeneficiaryProvider) obj);
                }
            }));
        }
    }

    public final AfGFIA nTsRtF9() {
        return this.kEFka3;
    }

    public final void pYrsb(ContactRecentResponse contactRecentResponse) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new N1vNRFSd(contactRecentResponse, this, null), 2, null);
    }

    public final p072c8.JmXmcSi rGuJugJ() {
        return this.sRtu3PUY;
    }

    public final void rJZoEBN() {
        this.zigsCJW.eLbhX59K();
    }

    public final AfGFIA rOicYIrx() {
        return this.pz7TsV;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (kotlinx.coroutines.flow.Lx1jI.qLLw0g((kotlinx.coroutines.flow.HicDZW) r7, r4, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ueK9oLv(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.paytmbank.contactDiscovery.b0.AAnYcst
            if (r0 == 0) goto L13
            r0 = r7
            com.paytmbank.contactDiscovery.b0$AAnYcst r0 = (com.paytmbank.contactDiscovery.b0.AAnYcst) r0
            int r1 = r0.f1823d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1823d = r1
            goto L18
        L13:
            com.paytmbank.contactDiscovery.b0$AAnYcst r0 = new com.paytmbank.contactDiscovery.b0$AAnYcst
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f1821b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f1823d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L62
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            java.lang.Object r2 = r0.f1820a
            com.paytmbank.contactDiscovery.b0 r2 = (com.paytmbank.contactDiscovery.b0) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            com.paytmbank.contactDiscovery.VVpVRy r7 = com.paytmbank.contactDiscovery.VVpVRy.eszJ2B0a
            android.app.Application r2 = r6.gmzPK
            r0.f1820a = r6
            r0.f1823d = r4
            java.lang.Object r7 = r7.zDWsfFRp(r2, r0)
            if (r7 != r1) goto L4e
            goto L61
        L4e:
            r2 = r6
        L4f:
            kotlinx.coroutines.flow.HicDZW r7 = (kotlinx.coroutines.flow.HicDZW) r7
            com.paytmbank.contactDiscovery.b0$RFQ3AA8 r4 = new com.paytmbank.contactDiscovery.b0$RFQ3AA8
            r5 = 0
            r4.<init>(r5)
            r0.f1820a = r5
            r0.f1823d = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.Lx1jI.qLLw0g(r7, r4, r0)
            if (r7 != r1) goto L62
        L61:
            return r1
        L62:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.contactDiscovery.b0.ueK9oLv(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean vtWRdB6() {
        return this.zYD7SXW6;
    }

    public final p072c8.JmXmcSi xaBTL6e() {
        return this.ca3iT;
    }

    public final void zY0gbzI() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new MY3jR(null), 2, null);
    }

    public final void znIff(boolean z10) {
        this.vskcqLTQ = z10;
        Z.q621agW(this, "allow_contact_access_clicked", cS1hSU(), null, 4, null);
        this.ca3iT.eLbhX59K();
    }

    public final void t6NhO2(String str, int i10) {
        Intrinsics.checkNotNullParameter(str, SMGb.oVypusvAGYcmfh);
        this.cOkM2.postValue(new Pair(str, Integer.valueOf(i10)));
    }
}
