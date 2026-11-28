package net.one97.paytm.pluginupi.selectbank.viewmodel;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.network.JQAVH;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.selectbank.data.models.BankIfscDetails;
import net.one97.paytm.pluginupi.selectbank.usecase.N1vNRFSd;
import p497q7.SFMiYa;
import p776zk.AccountProviderDto;
import p776zk.UpiPluginIfscDetailsDto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 j2\u00020\u0001:\u0001kB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00060\rR\u00020\u000e2\n\u0010\u000f\u001a\u00060\rR\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u001c\u001a\u00020\n2\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\fJ\u0015\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0012¢\u0006\u0004\b&\u0010\u0015J\r\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010\fJ\r\u0010(\u001a\u00020!¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\n2\b\b\u0002\u0010*\u001a\u00020!¢\u0006\u0004\b+\u0010$J\u0015\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R&\u0010;\u001a\u0012\u0012\u0004\u0012\u00020706j\b\u0012\u0004\u0012\u000207`88\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R&\u0010=\u001a\u0012\u0012\u0004\u0012\u00020706j\b\u0012\u0004\u0012\u000207`88\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020G0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010@R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020G0B8\u0006¢\u0006\f\n\u0004\bJ\u0010D\u001a\u0004\bK\u0010FR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020!0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010@R\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020!0B8\u0006¢\u0006\f\n\u0004\bO\u0010D\u001a\u0004\bP\u0010FR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020!0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010@R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020!0B8\u0006¢\u0006\f\n\u0004\b\\\u0010D\u001a\u0004\b]\u0010FR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020!0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010@R\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020!0B8\u0006¢\u0006\f\n\u0004\ba\u0010D\u001a\u0004\bb\u0010FR\"\u0010i\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010\u0015¨\u0006l"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginBankLAPViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/selectbank/usecase/RFQ3AA8;", "upiPluginFetchBanksUseCase", "Lnet/one97/paytm/pluginupi/selectbank/usecase/N1vNRFSd;", "upiPluginFetchIfscDetailsUseCase", "LAk/MY3jR;", "upiPluginSelectBankRepository", "<init>", "(Lnet/one97/paytm/pluginupi/selectbank/usecase/RFQ3AA8;Lnet/one97/paytm/pluginupi/selectbank/usecase/N1vNRFSd;LAk/MY3jR;)V", "", "p5ixf7A", "()V", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR;", "accountProviderDetails", "znIff", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;)Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;", "", "searchString", "pYrsb", "(Ljava/lang/String;)V", "hk3cm", "ifsc", "t6NhO2", "Lnet/one97/paytm/pluginupi/common/network/JQAVH;", "Lzk/AAnYcst;", "result", "vtWRdB6", "(Lnet/one97/paytm/pluginupi/common/network/JQAVH;)V", "dQccS3", "(Ljava/lang/String;)Ljava/lang/String;", "lAA5v0F", "", "value", "rOicYIrx", "(Z)V", "text", "lRish", "vY04b", "lLajV96G", "()Z", "isSkip", "i8UtiT", "Landroid/os/Bundle;", "arguments", "rGuJugJ", "(Landroid/os/Bundle;)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/selectbank/usecase/RFQ3AA8;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/selectbank/usecase/N1vNRFSd;", "gmzPK", "LAk/MY3jR;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "Lkotlin/collections/ArrayList;", "zYD7SXW6", "Ljava/util/ArrayList;", "topBankList", "xINpNt2d", "allBankList", "Lkotlinx/coroutines/flow/ItX6BnZf;", "fdmP9GD", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_searchString", "Lkotlinx/coroutines/flow/CWlPQz9u;", "vskcqLTQ", "Lkotlinx/coroutines/flow/CWlPQz9u;", "kHUok5hr", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/AAnYcst;", "pz7TsV", "_state", "dNE3s", "fxjjp3L", "state", "i2VlO", "_showCautionPopup", "zigsCJW", "zY0gbzI", "showCautionPopup", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/MY3jR;", "ca3iT", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/MY3jR;", "xaBTL6e", "()Lnet/one97/paytm/pluginupi/selectbank/viewmodel/MY3jR;", "cS1hSU", "(Lnet/one97/paytm/pluginupi/selectbank/viewmodel/MY3jR;)V", "uiScreenType", "bBHqyf", "_bacKPressed", "xnFvJEz", "getBacKPressed", "bacKPressed", "cOkM2", "_scrollToTop", "sRtu3PUY", "mO2eijT", "scrollToTop", "ytgMq", "Ljava/lang/String;", "bbHLTg0", "()Ljava/lang/String;", "aaT6EaG", "preferredPSP", "lw3QOa", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginBankLAPViewModel extends Q5YIo {
    public static final int qLTwSRg = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final ItX6BnZf _bacKPressed;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final ItX6BnZf _scrollToTop;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public MY3jR uiScreenType;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final CWlPQz9u state;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final ItX6BnZf _searchString;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Ak.MY3jR upiPluginSelectBankRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final ItX6BnZf _showCautionPopup;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8 upiPluginFetchBanksUseCase;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final ItX6BnZf _state;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final CWlPQz9u scrollToTop;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public N1vNRFSd upiPluginFetchIfscDetailsUseCase;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final CWlPQz9u searchString;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ArrayList allBankList;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final CWlPQz9u bacKPressed;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String preferredPSP;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ArrayList topBankList;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final CWlPQz9u showCautionPopup;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = UpiPluginBankLAPViewModel.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.AAnYcst respDetails;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JQAVH jqavh = (JQAVH) this.L$0;
            if (jqavh instanceof JQAVH.RFQ3AA8) {
                UpiPluginBankLAPViewModel.this.cS1hSU(MY3jR.LNd998w.eszJ2B0a);
                AccountProviderDto accountProviderDto = (AccountProviderDto) ((JQAVH.RFQ3AA8) jqavh).eszJ2B0a();
                if (accountProviderDto != null && (respDetails = accountProviderDto.getRespDetails()) != null) {
                    UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = UpiPluginBankLAPViewModel.this;
                    net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.AAnYcst aAnYcstZnIff = upiPluginBankLAPViewModel.znIff(respDetails);
                    List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list = aAnYcstZnIff.topProviders;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider>");
                    upiPluginBankLAPViewModel.topBankList = (ArrayList) list;
                    List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list2 = aAnYcstZnIff.providers;
                    Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider>");
                    upiPluginBankLAPViewModel.allBankList = (ArrayList) list2;
                    upiPluginBankLAPViewModel._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, upiPluginBankLAPViewModel.topBankList, upiPluginBankLAPViewModel.allBankList, null, null, null, false, false, null, false, false, false, 4089, null));
                }
            } else if (jqavh instanceof JQAVH.MY3jR) {
                UpiPluginBankLAPViewModel.this.cS1hSU(MY3jR.AAnYcst.eszJ2B0a);
                UpiPluginBankLAPViewModel.this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, ((JQAVH.MY3jR) jqavh).aXYSYCVY(), null, null, false, false, null, false, false, false, 4087, null));
            } else {
                if (!(jqavh instanceof JQAVH.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                UpiPluginBankLAPViewModel.this.cS1hSU(MY3jR.RFQ3AA8.eszJ2B0a);
                UpiPluginBankLAPViewModel.this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(true, null, null, null, null, null, false, false, null, false, false, false, 4094, null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = UpiPluginBankLAPViewModel.this.new LNd998w(continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpiPluginBankLAPViewModel.this.vtWRdB6((JQAVH) this.L$0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = UpiPluginBankLAPViewModel.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpiPluginBankLAPViewModel.this.vtWRdB6((JQAVH) this.L$0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UpiPluginBankLAPViewModel(net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8 upiPluginFetchBanksUseCase, N1vNRFSd upiPluginFetchIfscDetailsUseCase, Ak.MY3jR upiPluginSelectBankRepository) {
        Intrinsics.checkNotNullParameter(upiPluginFetchBanksUseCase, "upiPluginFetchBanksUseCase");
        Intrinsics.checkNotNullParameter(upiPluginFetchIfscDetailsUseCase, "upiPluginFetchIfscDetailsUseCase");
        Intrinsics.checkNotNullParameter(upiPluginSelectBankRepository, "upiPluginSelectBankRepository");
        this.upiPluginFetchBanksUseCase = upiPluginFetchBanksUseCase;
        this.upiPluginFetchIfscDetailsUseCase = upiPluginFetchIfscDetailsUseCase;
        this.upiPluginSelectBankRepository = upiPluginSelectBankRepository;
        this.topBankList = new ArrayList();
        this.allBankList = new ArrayList();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a("");
        this._searchString = itX6BnZfEszJ2B0a;
        this.searchString = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, null, false, false, null, false, false, false, 4095, null));
        this._state = itX6BnZfEszJ2B0a2;
        this.state = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        Boolean bool = Boolean.FALSE;
        ItX6BnZf itX6BnZfEszJ2B0a3 = FsJiNjAN.eszJ2B0a(bool);
        this._showCautionPopup = itX6BnZfEszJ2B0a3;
        this.showCautionPopup = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a3);
        this.uiScreenType = MY3jR.C1898MY3jR.eszJ2B0a;
        ItX6BnZf itX6BnZfEszJ2B0a4 = FsJiNjAN.eszJ2B0a(bool);
        this._bacKPressed = itX6BnZfEszJ2B0a4;
        this.bacKPressed = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a4);
        ItX6BnZf itX6BnZfEszJ2B0a5 = FsJiNjAN.eszJ2B0a(bool);
        this._scrollToTop = itX6BnZfEszJ2B0a5;
        this.scrollToTop = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a5);
        this.preferredPSP = "";
    }

    public static /* synthetic */ void vZ7b2(UpiPluginBankLAPViewModel upiPluginBankLAPViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        upiPluginBankLAPViewModel.i8UtiT(z10);
    }

    public final void aaT6EaG(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preferredPSP = str;
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final String getPreferredPSP() {
        return this.preferredPSP;
    }

    public final void cS1hSU(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.uiScreenType = mY3jR;
    }

    public final String dQccS3(String ifsc) {
        Object obj;
        Object next;
        String str;
        Object next2;
        String str2;
        String str3;
        String str4;
        String strSubstring;
        Iterator it2 = this.allBankList.iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) next).ifsc, ifsc, true));
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) next;
        String str5 = "";
        if (c1889MY3jR == null || (str = c1889MY3jR.bankLogoUrl) == null) {
            str = "";
        }
        if (str.length() > 0) {
            return str;
        }
        Iterator it3 = this.allBankList.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            str4 = ((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) next2).ifsc;
            strSubstring = ifsc.substring(0, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } while (!StringsKt.equals(str4, strSubstring, true));
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) next2;
        if (c1889MY3jR2 == null || (str2 = c1889MY3jR2.bankLogoUrl) == null) {
            str2 = "";
        }
        if (str2.length() > 0) {
            return str2;
        }
        for (Object obj2 : this.allBankList) {
            String str6 = ((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj2).ifsc;
            String strSubstring2 = ifsc.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (StringsKt.equals(str6, strSubstring2, true)) {
                obj = obj2;
                break;
            }
        }
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR3 = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj;
        if (c1889MY3jR3 != null && (str3 = c1889MY3jR3.bankLogoUrl) != null) {
            str5 = str3;
        }
        if (str5.length() != 0) {
            return str5;
        }
        String strSubstring3 = ifsc.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return "https://static.xyzabc.com/upi/images/bank-logo/" + strSubstring3 + ".png";
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final CWlPQz9u getState() {
        return this.state;
    }

    public final void hk3cm(String searchString) {
        O0DWnU.eszJ2B0a("UpiPluginTAG", "checkIfValidIfsc: " + searchString);
        if (!Ek.RFQ3AA8.eszJ2B0a.eLbhX59K(searchString)) {
            O0DWnU.eszJ2B0a("UpiPluginTAG", "checkIfValidIfsc: " + searchString + " not ValidIfsc");
            this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, null, false, true, null, false, false, false, 3967, null));
            return;
        }
        O0DWnU.eszJ2B0a("UpiPluginTAG", "checkIfValidIfsc: " + searchString + " isValidIfsc");
        if (searchString.length() == 11) {
            t6NhO2(searchString);
            return;
        }
        O0DWnU.eszJ2B0a("UpiPluginTAG", "checkIfValidIfsc: " + searchString + " ValidIfscEntered");
        this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, null, true, false, null, false, false, false, 4031, null));
    }

    public final void i8UtiT(boolean isSkip) {
        if (!UpiGTMLoader.pv6OM().vOPeUOp() || !lLajV96G()) {
            this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, null, false, false, null, true, isSkip, false, 2559, null));
            return;
        }
        int iOsx7Pl0E = this.upiPluginSelectBankRepository.osx7Pl0E();
        long jDUI84 = this.upiPluginSelectBankRepository.dUI84();
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        if (!(iOsx7Pl0E == 0 && jDUI84 == 0) && (iOsx7Pl0E >= 2 || TimeUnit.SECONDS.toDays(seconds - jDUI84) <= 0)) {
            this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, null, false, false, null, true, isSkip, false, 2559, null));
        } else {
            this._showCautionPopup.setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final CWlPQz9u getSearchString() {
        return this.searchString;
    }

    public final void lAA5v0F() {
        p5ixf7A();
    }

    public final boolean lLajV96G() {
        Context contextEszJ2B0a = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eszJ2B0a();
        return (contextEszJ2B0a == null || net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, contextEszJ2B0a, null, 2, null).osx7Pl0E()) ? false : true;
    }

    public final void lRish(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        O0DWnU.eszJ2B0a("UpiPluginTAG", "onSearchStringChange: " + text);
        this._searchString.setValue(text);
        Dk.AAnYcst.eszJ2B0a.eLbhX59K().setValue(Boolean.valueOf(text.length() > 0));
        pYrsb(text);
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final CWlPQz9u getScrollToTop() {
        return this.scrollToTop;
    }

    public final void p5ixf7A() {
        Lx1jI.ydGaB1bU(Lx1jI.rrOpSI(this.upiPluginFetchBanksUseCase.ivfTYNl(), new AAnYcst(null)), CuakH3s9.eszJ2B0a(this));
    }

    public final void pYrsb(String searchString) {
        if (searchString.length() == 0) {
            O0DWnU.eszJ2B0a("UpiPluginTAG", "filterBank searchString is empty");
            this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, this.topBankList, this.allBankList, null, null, null, false, false, null, false, false, false, 4089, null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Ek.RFQ3AA8.eszJ2B0a.zDWsfFRp(this.allBankList, searchString, arrayList);
        if (!arrayList.isEmpty()) {
            this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, arrayList, false, false, null, false, false, false, 4063, null));
        } else {
            if (!Dk.MY3jR.eszJ2B0a.q1ORKN()) {
                this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, null, false, true, null, false, false, false, 3967, null));
                return;
            }
            String upperCase = searchString.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            hk3cm(upperCase);
        }
    }

    public final void rGuJugJ(Bundle arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.preferredPSP = arguments.getString("upi_plugin_extra_preferred_psp", "");
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        mY3jR.n84TFkA9(arguments.getBoolean(SFMiYa.EXTRA_UPI_SHOW_DO_IT_LATER, false));
        mY3jR.jAM6dcNA(arguments.getBoolean("hideTopBanks", false));
        mY3jR.nyeBEo(arguments.getBoolean("showIfscCodeCta", false));
        mY3jR.mTWLV(arguments.getBoolean("isDeviceBinded", true));
        mY3jR.jdF33N(arguments.getString("upi_bank_linking_source", "NA"));
        mY3jR.rJCQt16(arguments.getString("feature_type", ""));
        mY3jR.sMxPLer(arguments.getInt("source", -1));
        mY3jR.eImdmIyv(arguments.getString("lapPageTitle", ""));
        mY3jR.c1pvtY(arguments.getString("lapPageSubTitle", ""));
        mY3jR.oyaOvpOs(arguments.getBoolean("initiateCompleteFlow", true));
        mY3jR.mK94T(arguments.getString("lapPrimaryVPA", ""));
        mY3jR.yxejkub(arguments.getBoolean("is_bank_transfer_flow", false));
        mY3jR.bsO5Vo(arguments.getBoolean("upi_plugin_multi_bank_internal_flow", false));
        mY3jR.wtGiK9b(arguments.getBoolean("IS_SLIDER_LAP", false));
        mY3jR.rtsRj(arguments.getBoolean("LAP_ENABLE_IFSC_SEARCH", false));
        mY3jR.eTQUrp(arguments.getBoolean("LAP_SHOW_BANK_SECTION_HEADERS", true));
        O0DWnU.zDWsfFRp("UPI_LAP", "{\npreferredPSP = " + this.preferredPSP + ",\nmShowDoItLater= " + mY3jR.zDWsfFRp() + "\nhideTopBanks= " + mY3jR.aXYSYCVY() + "\ninitiateCompleteBankLinkingFlow= " + mY3jR.eLbhX59K() + "\nprimaryVpa= " + mY3jR.dUI84() + "\nisBankTransferFlow= " + mY3jR.qLLw0g() + "\nisSliderLap= " + mY3jR.uYRSwDm() + "\nisIfscSearchEnabled= " + mY3jR.q1ORKN() + "\nshowBankListHeader= " + mY3jR.oZ7qYn() + "\n}");
    }

    public final void rOicYIrx(boolean value) {
        this._scrollToTop.setValue(Boolean.valueOf(value));
    }

    public final void t6NhO2(String ifsc) {
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        Context applicationContext = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null;
        if (applicationContext != null) {
            if (ECK8f.eszJ2B0a.zDWsfFRp(applicationContext, "getBank_v1_ob")) {
                Lx1jI.ydGaB1bU(Lx1jI.rrOpSI(this.upiPluginFetchIfscDetailsUseCase.ivfTYNl(ifsc), new RFQ3AA8(null)), CuakH3s9.eszJ2B0a(this));
            } else {
                Lx1jI.ydGaB1bU(Lx1jI.rrOpSI(this.upiPluginFetchIfscDetailsUseCase.zDWsfFRp(ifsc), new LNd998w(null)), CuakH3s9.eszJ2B0a(this));
            }
        }
    }

    public final void vY04b() {
        this._showCautionPopup.setValue(Boolean.FALSE);
    }

    public final void vtWRdB6(JQAVH result) {
        BankIfscDetails response;
        if (result instanceof JQAVH.RFQ3AA8) {
            UpiPluginIfscDetailsDto upiPluginIfscDetailsDto = (UpiPluginIfscDetailsDto) ((JQAVH.RFQ3AA8) result).eszJ2B0a();
            if (upiPluginIfscDetailsDto == null || (response = upiPluginIfscDetailsDto.getResponse()) == null) {
                return;
            }
            response.setBankLogoUrl(dQccS3(response.getIfscCode()));
            this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, response, null, false, false, null, false, false, false, 4079, null));
            return;
        }
        if (result instanceof JQAVH.MY3jR) {
            this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, null, false, false, ((JQAVH.MY3jR) result).aXYSYCVY(), false, false, false, 3839, null));
        } else {
            if (!(result instanceof JQAVH.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            this._state.setValue(new net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst(false, null, null, null, null, null, false, false, null, false, false, true, 2047, null));
        }
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final MY3jR getUiScreenType() {
        return this.uiScreenType;
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final CWlPQz9u getShowCautionPopup() {
        return this.showCautionPopup;
    }

    public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.AAnYcst znIff(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.AAnYcst accountProviderDetails) {
        List arrayList;
        if (Dk.MY3jR.eszJ2B0a.qLLw0g() || !UpiGTMLoader.pv6OM().ca3iT() || !this.upiPluginFetchBanksUseCase.osx7Pl0E()) {
            return accountProviderDetails;
        }
        Set<String> set = CollectionsKt.toSet(CollectionsKt.take(this.upiPluginFetchBanksUseCase.zDWsfFRp(), UpiGTMLoader.pv6OM().gSaZIdj()));
        CollectionsKt.joinToString$default(set, ",", null, null, 0, null, null, 62, null);
        if (set.isEmpty()) {
            return accountProviderDetails;
        }
        List arrayList2 = new ArrayList();
        List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list = accountProviderDetails.topProviders;
        if (list == null || (arrayList = CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList();
        }
        for (String str : set) {
            List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list2 = accountProviderDetails.topProviders;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list2) {
                    if (Intrinsics.areEqual(((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj).ifsc, str)) {
                        arrayList3.add(obj);
                    }
                }
                new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it2.next();
                    c1889MY3jR.isFromSMSIfscMatched = true;
                    arrayList2.add(c1889MY3jR);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        if (Intrinsics.areEqual(((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj2).ifsc, str)) {
                            arrayList4.add(obj2);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(Boolean.valueOf(arrayList.remove((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it3.next())));
                    }
                }
            }
            List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list3 = accountProviderDetails.providers;
            if (list3 != null) {
                ArrayList arrayList6 = new ArrayList();
                for (Object obj3 : list3) {
                    if (Intrinsics.areEqual(((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj3).ifsc, str)) {
                        arrayList6.add(obj3);
                    }
                }
                new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                Iterator it4 = arrayList6.iterator();
                if (it4.hasNext()) {
                    net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it4.next();
                    c1889MY3jR2.isFromSMSIfscMatched = true;
                    arrayList2.add(c1889MY3jR2);
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj4 : arrayList) {
                        if (Intrinsics.areEqual(((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj4).ifsc, str)) {
                            arrayList7.add(obj4);
                        }
                    }
                    ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
                    Iterator it5 = arrayList7.iterator();
                    while (it5.hasNext()) {
                        arrayList8.add(Boolean.valueOf(arrayList.remove((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it5.next())));
                    }
                }
            }
        }
        List<net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR> list4 = accountProviderDetails.topProviders;
        int size = list4 != null ? list4.size() : 0;
        if (size <= 0 || size <= arrayList2.size()) {
            arrayList2 = CollectionsKt.toMutableList((Collection) CollectionsKt.take(arrayList2, size));
        } else {
            List listTake = CollectionsKt.take(arrayList, Math.max(0, size - arrayList2.size()));
            if (UpiGTMLoader.pv6OM().zigsCJW()) {
                arrayList2.addAll(listTake);
            } else {
                ArrayList arrayList9 = new ArrayList();
                arrayList9.addAll(arrayList2);
                arrayList2.clear();
                arrayList2.addAll(listTake);
                arrayList2.addAll(arrayList9);
            }
        }
        List list5 = arrayList2;
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
        Iterator it6 = list5.iterator();
        while (it6.hasNext()) {
            arrayList10.add(((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it6.next()).accountProvider);
        }
        CollectionsKt.joinToString$default(CollectionsKt.toList(arrayList10), "\n", null, null, 0, null, null, 62, null);
        accountProviderDetails.topProviders = arrayList2;
        return accountProviderDetails;
    }
}
