package net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel;

import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiVpaDetails;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import p776zk.AccountProviderDto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002()B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0\u001c8\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 ¨\u0006*"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginFetchBankDataViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/selectbank/usecase/RFQ3AA8;", "upiPluginFetchBanksUseCase", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "upiPluginCommonRepository", "<init>", "(Lnet/one97/paytm/pluginupi/selectbank/usecase/RFQ3AA8;Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;)V", "", "ifsc", "", "mdZSo", "(Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "accountProvider", "", "showLap", "n40GqHTQ", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;Z)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/selectbank/usecase/RFQ3AA8;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginFetchBankDataViewModel$MY3jR;", "gmzPK", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_bankDataState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "zYD7SXW6", "Lkotlinx/coroutines/flow/CWlPQz9u;", "wsnPLH", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "bankDataState", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginFetchBankDataViewModel$AAnYcst;", "xINpNt2d", "_profileDataState", "fdmP9GD", "pRC4y", "profileDataState", "MY3jR", "AAnYcst", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginFetchBankDataViewModel extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final CWlPQz9u profileDataState;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ItX6BnZf _bankDataState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8 upiPluginFetchBanksUseCase;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final N1vNRFSd upiPluginCommonRepository;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final ItX6BnZf _profileDataState;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final CWlPQz9u bankDataState;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.UpiPluginFetchBankDataViewModel$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1867AAnYcst extends AAnYcst {
            public final boolean eszJ2B0a;

            public C1867AAnYcst(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1867AAnYcst) && this.eszJ2B0a == ((C1867AAnYcst) obj).eszJ2B0a;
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
        public static final class LNd998w extends AAnYcst {
            public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a;

            public LNd998w(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR) {
                super(null);
                this.eszJ2B0a = c1889MY3jR;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
            }

            public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.eszJ2B0a;
                if (c1889MY3jR == null) {
                    return 0;
                }
                return c1889MY3jR.hashCode();
            }

            public String toString() {
                return "VPANotFound(accountProvider=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR aXYSYCVY;
            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

            public MY3jR(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR) {
                super(null);
                this.eszJ2B0a = n1vNRFSd;
                this.aXYSYCVY = c1889MY3jR;
            }

            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd aXYSYCVY() {
                return this.eszJ2B0a;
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

            public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
                int iHashCode = (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode()) * 31;
                net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.aXYSYCVY;
                return iHashCode + (c1889MY3jR != null ? c1889MY3jR.hashCode() : 0);
            }

            public String toString() {
                return "Error(error=" + this.eszJ2B0a + ", accountProvider=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AAnYcst {
            public final String aXYSYCVY;
            public final boolean eLbhX59K;
            public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String vpa, boolean z10) {
                super(null);
                Intrinsics.checkNotNullParameter(vpa, "vpa");
                this.eszJ2B0a = c1889MY3jR;
                this.aXYSYCVY = vpa;
                this.eLbhX59K = z10;
            }

            public final boolean aXYSYCVY() {
                return this.eLbhX59K;
            }

            public final String eLbhX59K() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RFQ3AA8)) {
                    return false;
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K;
            }

            public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.eszJ2B0a;
                return ((((c1889MY3jR == null ? 0 : c1889MY3jR.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K);
            }

            public String toString() {
                return "VPAFound(accountProvider=" + this.eszJ2B0a + ", vpa=" + this.aXYSYCVY + ", showLap=" + this.eLbhX59K + ")";
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR aXYSYCVY;
        public final /* synthetic */ boolean eLbhX59K;

        public LNd998w(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, boolean z10) {
            this.aXYSYCVY = c1889MY3jR;
            this.eLbhX59K = z10;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            ArrayList arrayList;
            Object lNd998w;
            UpiProfileDetail upiProfileDetail;
            ArrayList<UpiVpaDetails> upiVpaDetails;
            if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                UpiPluginFetchBankDataViewModel.this._profileDataState.setValue(new AAnYcst.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), this.aXYSYCVY));
                return;
            }
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
            if (!StringsKt.equals("success", upiMultiPspProfileResponse.getStatus(), true)) {
                UpiPluginFetchBankDataViewModel.this._profileDataState.setValue(new AAnYcst.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), this.aXYSYCVY));
                return;
            }
            UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
            if (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (upiVpaDetails = upiProfileDetail.getUpiVpaDetails()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : upiVpaDetails) {
                    if (Intrinsics.areEqual(((UpiVpaDetails) obj).isPrimary(), Boolean.TRUE)) {
                        arrayList.add(obj);
                    }
                }
            }
            ItX6BnZf itX6BnZf = UpiPluginFetchBankDataViewModel.this._profileDataState;
            if (arrayList == null || arrayList.isEmpty()) {
                lNd998w = new AAnYcst.LNd998w(this.aXYSYCVY);
            } else {
                net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.aXYSYCVY;
                String name = ((UpiVpaDetails) arrayList.get(0)).getName();
                if (name == null) {
                    name = "";
                }
                lNd998w = new AAnYcst.RFQ3AA8(c1889MY3jR, name, this.eLbhX59K);
            }
            itX6BnZf.setValue(lNd998w);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UpiPluginFetchBankDataViewModel.this._profileDataState.setValue(new AAnYcst.MY3jR(n1vNRFSd, this.aXYSYCVY));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            public AAnYcst() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends MY3jR {
            public final boolean eszJ2B0a;

            public LNd998w(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LNd998w) && this.eszJ2B0a == ((LNd998w) obj).eszJ2B0a;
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

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.UpiPluginFetchBankDataViewModel$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1868MY3jR extends MY3jR {
            public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1868MY3jR(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider) {
                super(null);
                Intrinsics.checkNotNullParameter(accountProvider, "accountProvider");
                this.eszJ2B0a = accountProvider;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1868MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C1868MY3jR) obj).eszJ2B0a);
            }

            public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "BankFound(accountProvider=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

            public RFQ3AA8(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                super(null);
                this.eszJ2B0a = n1vNRFSd;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
            }

            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
                if (n1vNRFSd == null) {
                    return 0;
                }
                return n1vNRFSd.hashCode();
            }

            public String toString() {
                return "Error(error=" + this.eszJ2B0a + ")";
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $ifsc;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$ifsc = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = UpiPluginFetchBankDataViewModel.this.new RFQ3AA8(this.$ifsc, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.AAnYcst respDetails;
            List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.pluginupi.common.network.JQAVH jqavh = (net.one97.paytm.pluginupi.common.network.JQAVH) this.L$0;
            if (jqavh instanceof net.one97.paytm.pluginupi.common.network.JQAVH.RFQ3AA8) {
                AccountProviderDto accountProviderDto = (AccountProviderDto) ((net.one97.paytm.pluginupi.common.network.JQAVH.RFQ3AA8) jqavh).eszJ2B0a();
                if (accountProviderDto == null || (respDetails = accountProviderDto.getRespDetails()) == null || (list = respDetails.providers) == null) {
                    arrayList = null;
                } else {
                    String str = this.$ifsc;
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (Intrinsics.areEqual(((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj2).ifsc, str)) {
                            arrayList.add(obj2);
                        }
                    }
                }
                UpiPluginFetchBankDataViewModel.this._bankDataState.setValue((arrayList == null || arrayList.isEmpty()) ? MY3jR.AAnYcst.eszJ2B0a : new MY3jR.C1868MY3jR((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) arrayList.get(0)));
            } else if (jqavh instanceof net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR) {
                UpiPluginFetchBankDataViewModel.this._bankDataState.setValue(new MY3jR.RFQ3AA8(((net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR) jqavh).aXYSYCVY()));
            } else {
                if (!(jqavh instanceof net.one97.paytm.pluginupi.common.network.JQAVH.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                UpiPluginFetchBankDataViewModel.this._bankDataState.setValue(new MY3jR.LNd998w(true));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(net.one97.paytm.pluginupi.common.network.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UpiPluginFetchBankDataViewModel(net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8 upiPluginFetchBanksUseCase, N1vNRFSd upiPluginCommonRepository) {
        Intrinsics.checkNotNullParameter(upiPluginFetchBanksUseCase, "upiPluginFetchBanksUseCase");
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        this.upiPluginFetchBanksUseCase = upiPluginFetchBanksUseCase;
        this.upiPluginCommonRepository = upiPluginCommonRepository;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(new MY3jR.LNd998w(false));
        this._bankDataState = itX6BnZfEszJ2B0a;
        this.bankDataState = itX6BnZfEszJ2B0a;
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(new AAnYcst.C1867AAnYcst(false));
        this._profileDataState = itX6BnZfEszJ2B0a2;
        this.profileDataState = itX6BnZfEszJ2B0a2;
    }

    public final void mdZSo(String ifsc) {
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Lx1jI.ydGaB1bU(Lx1jI.rrOpSI(this.upiPluginFetchBanksUseCase.ivfTYNl(), new RFQ3AA8(ifsc, null)), CuakH3s9.eszJ2B0a(this));
    }

    public final void n40GqHTQ(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider, boolean showLap) {
        this._profileDataState.setValue(new AAnYcst.C1867AAnYcst(true));
        this.upiPluginCommonRepository.oZ7qYn(new LNd998w(accountProvider, showLap), "", "");
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final CWlPQz9u getProfileDataState() {
        return this.profileDataState;
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final CWlPQz9u getBankDataState() {
        return this.bankDataState;
    }
}
