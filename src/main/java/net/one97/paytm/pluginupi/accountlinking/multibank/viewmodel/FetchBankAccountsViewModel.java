package net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel;

import Mj.UpiMultiPspBankAccount;
import Mj.UpiProfileDetail;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p419nj.CreateProfileResponseModel;
import p419nj.CreateProfileResponseStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002'(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/multibank/viewmodel/FetchBankAccountsViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "mCommonRepository", "Loj/RFQ3AA8;", "mPluginMBLRepository", "Lnk/MY3jR;", "mMapperSeedingRepository", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;Loj/RFQ3AA8;Lnk/MY3jR;)V", "", "onboardPsp", "ifscList", "screenName", "", "mdZSo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "source", "psp", "n40GqHTQ", "(Ljava/lang/String;Ljava/lang/String;)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "vo5p9AUA", "Loj/RFQ3AA8;", "gmzPK", "Lnk/MY3jR;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/pluginupi/accountlinking/multibank/viewmodel/FetchBankAccountsViewModel$AAnYcst;", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "_mblAccountsModel", "Landroidx/lifecycle/ZKBAd;", "xINpNt2d", "Landroidx/lifecycle/ZKBAd;", "pRC4y", "()Landroidx/lifecycle/ZKBAd;", "mblAccountModel", "fdmP9GD", "MY3jR", "AAnYcst", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FetchBankAccountsViewModel extends Q5YIo {
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p420nk.MY3jR mMapperSeedingRepository;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final N1vNRFSd mCommonRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final p448oj.RFQ3AA8 mPluginMBLRepository;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final ZKBAd mblAccountModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA _mblAccountsModel;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel.FetchBankAccountsViewModel$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1863AAnYcst implements AAnYcst {
            public final boolean eszJ2B0a;

            public C1863AAnYcst(boolean z10) {
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1863AAnYcst) && this.eszJ2B0a == ((C1863AAnYcst) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "LOADING(loading=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements AAnYcst {
            public static final LNd998w eszJ2B0a = new LNd998w();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements AAnYcst {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            public MY3jR(String errorCode, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.eszJ2B0a = errorCode;
                this.aXYSYCVY = errorMessage;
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
                return "ERROR(errorCode=" + this.eszJ2B0a + ", errorMessage=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements AAnYcst {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $ifscList;
        final /* synthetic */ String $onboardPsp;
        final /* synthetic */ String $screenName;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ FetchBankAccountsViewModel eszJ2B0a;

            public MY3jR(FetchBankAccountsViewModel fetchBankAccountsViewModel, String str) {
                this.eszJ2B0a = fetchBankAccountsViewModel;
                this.aXYSYCVY = str;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(SFMiYa sFMiYa) {
                UpiProfileDetail profileDetail;
                O0DWnU.eszJ2B0a("ONB_MBL", "[FetchBankAccountsViewModel] onSuccess");
                this.eszJ2B0a.mCommonRepository.dUI84();
                if (!(sFMiYa instanceof CreateProfileResponseModel)) {
                    this.eszJ2B0a._mblAccountsModel.setValue(new AAnYcst.MY3jR("", ""));
                    return;
                }
                CreateProfileResponseStatus respDetails = ((CreateProfileResponseModel) sFMiYa).getRespDetails();
                ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts = (respDetails == null || (profileDetail = respDetails.getProfileDetail()) == null) ? null : profileDetail.getUpiMultiPspBankAccounts();
                if (upiMultiPspBankAccounts == null || upiMultiPspBankAccounts.isEmpty()) {
                    this.eszJ2B0a._mblAccountsModel.setValue(AAnYcst.RFQ3AA8.eszJ2B0a);
                } else {
                    FetchBankAccountsViewModel.ueK9oLv(this.eszJ2B0a, this.aXYSYCVY, null, 2, null);
                    this.eszJ2B0a._mblAccountsModel.setValue(AAnYcst.LNd998w.eszJ2B0a);
                }
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                O0DWnU.eszJ2B0a("ONB_MBL", "[FetchBankAccountsViewModel] onError");
                if (n1vNRFSd == null) {
                    this.eszJ2B0a._mblAccountsModel.setValue(new AAnYcst.MY3jR("", ""));
                    return;
                }
                AfGFIA afGFIA = this.eszJ2B0a._mblAccountsModel;
                String str = n1vNRFSd.getmErrorCode();
                if (str == null) {
                    str = "";
                }
                String alertMessage = n1vNRFSd.getAlertMessage();
                afGFIA.setValue(new AAnYcst.MY3jR(str, alertMessage != null ? alertMessage : ""));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, String str2, String str3, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$onboardPsp = str;
            this.$ifscList = str2;
            this.$screenName = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FetchBankAccountsViewModel.this.new RFQ3AA8(this.$onboardPsp, this.$ifscList, this.$screenName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FetchBankAccountsViewModel.this.mPluginMBLRepository.eszJ2B0a(new MY3jR(FetchBankAccountsViewModel.this, this.$onboardPsp), this.$onboardPsp, this.$ifscList, true, this.$screenName);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public FetchBankAccountsViewModel(N1vNRFSd mCommonRepository, p448oj.RFQ3AA8 mPluginMBLRepository, p420nk.MY3jR mMapperSeedingRepository) {
        Intrinsics.checkNotNullParameter(mCommonRepository, "mCommonRepository");
        Intrinsics.checkNotNullParameter(mPluginMBLRepository, "mPluginMBLRepository");
        Intrinsics.checkNotNullParameter(mMapperSeedingRepository, "mMapperSeedingRepository");
        this.mCommonRepository = mCommonRepository;
        this.mPluginMBLRepository = mPluginMBLRepository;
        this.mMapperSeedingRepository = mMapperSeedingRepository;
        AfGFIA afGFIA = new AfGFIA();
        this._mblAccountsModel = afGFIA;
        this.mblAccountModel = afGFIA;
    }

    public static /* synthetic */ void ueK9oLv(FetchBankAccountsViewModel fetchBankAccountsViewModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        fetchBankAccountsViewModel.n40GqHTQ(str, str2);
    }

    public final void mdZSo(String onboardPsp, String ifscList, String screenName) {
        Intrinsics.checkNotNullParameter(onboardPsp, "onboardPsp");
        Intrinsics.checkNotNullParameter(ifscList, "ifscList");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        O0DWnU.eszJ2B0a("ONB_MBL", "[FetchBankAccountsViewModel] callMblCreateProfile {onboardPsp: " + onboardPsp + "}");
        this._mblAccountsModel.setValue(new AAnYcst.C1863AAnYcst(true));
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(onboardPsp, ifscList, screenName, null), 3, null);
    }

    public final void n40GqHTQ(String source, String psp) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(psp, "psp");
        this.mCommonRepository.yxejkub(new LNd998w(), "token_call", source, psp);
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final ZKBAd getMblAccountModel() {
        return this.mblAccountModel;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }
}
