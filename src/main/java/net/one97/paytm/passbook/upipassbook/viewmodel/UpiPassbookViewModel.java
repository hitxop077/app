package net.one97.paytm.passbook.upipassbook.viewmodel;

import Mg.U080F;
import Mj.UpiSinglePspBankAccount;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.v2.home.domain.usecase.W7Cnq5;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\"J\u0015\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000f¢\u0006\u0004\b&\u0010\u0018J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R$\u00101\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u000b0\u000b0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R.\u00105\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020'03020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R$\u00107\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u000b0\u000b0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u0010:\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00100R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020'038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\"\u0010I\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u001a\"\u0004\bH\u0010\"R\"\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u001b0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00100R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\u000b0M8F¢\u0006\u0006\u001a\u0004\bN\u0010OR)\u0010R\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020'03020M8F¢\u0006\u0006\u001a\u0004\bQ\u0010OR\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000b0M8F¢\u0006\u0006\u001a\u0004\bS\u0010OR\u0019\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060M8F¢\u0006\u0006\u001a\u0004\bU\u0010OR\u001d\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u001b0M8F¢\u0006\u0006\u001a\u0004\bW\u0010O¨\u0006Y"}, d2 = {"Lnet/one97/paytm/passbook/upipassbook/viewmodel/UpiPassbookViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/W7Cnq5;", "pbgtmValueUseCase", "<init>", "(Lnet/one97/paytm/passbook/v2/home/domain/usecase/W7Cnq5;)V", "LMj/AXWzg4r;", "bank", "", "t6NhO2", "(LMj/AXWzg4r;)V", "", "isPrimaryAccount", "hk3cm", "(Ljava/lang/Boolean;)V", "", "mdZSo", "()Ljava/lang/String;", "LLg/MY3jR;", "status", "kHUok5hr", "(LLg/MY3jR;)V", "url", "mO2eijT", "(Ljava/lang/String;)V", "pYrsb", "()Z", "", "LLg/AAnYcst;", "list", "zY0gbzI", "(Ljava/util/List;)V", "change", "wsnPLH", "(Z)V", "enable", "znIff", Constants.EVENTS_BANK_NAME, "ueK9oLv", "LMg/U080F;", SFMiYa.KEY_DETAILS, "fxjjp3L", "(LMg/U080F;)V", "njNibPNp", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/W7Cnq5;", "Landroidx/lifecycle/AfGFIA;", "kotlin.jvm.PlatformType", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "_mPinSetLiveData", "Lkotlin/Pair;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "gmzPK", "_upperInstrumentItemList", "zYD7SXW6", "_requestMoneyLiveData", "xINpNt2d", "LLg/MY3jR;", "statusForCheckBalance", "fdmP9GD", "Ljava/util/List;", "upiBannerList", "vskcqLTQ", "_bankAccountLiveData", "pz7TsV", "Ljava/lang/Boolean;", "dNE3s", "Ljava/util/concurrent/CopyOnWriteArrayList;", "upiItemListTemp", "i2VlO", "Z", "p5ixf7A", "bbHLTg0", "isCCPassbook", "Landroidx/compose/ui/graphics/ANa7XE;", "zigsCJW", "_bankColorCode", "Landroidx/lifecycle/ZKBAd;", "vY04b", "()Landroidx/lifecycle/ZKBAd;", "mPinSetLiveData", "vZ7b2", "upperInstrumentItemList", "i8UtiT", "requestMoneyLiveData", "pRC4y", "bankAccountLiveData", "n40GqHTQ", "bankColorCode", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPassbookViewModel extends Q5YIo {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CopyOnWriteArrayList upiItemListTemp;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public List upiBannerList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA _upperInstrumentItemList;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isCCPassbook;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final W7Cnq5 pbgtmValueUseCase;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Boolean isPrimaryAccount;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AfGFIA _mPinSetLiveData;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA _bankAccountLiveData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Lg.MY3jR statusForCheckBalance;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AfGFIA _requestMoneyLiveData;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public AfGFIA _bankColorCode;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $bankName;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$bankName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpiPassbookViewModel.this.new MY3jR(this.$bankName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AfGFIA afGFIA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AfGFIA afGFIA2 = UpiPassbookViewModel.this._bankColorCode;
                W7Cnq5 w7Cnq5 = UpiPassbookViewModel.this.pbgtmValueUseCase;
                String str = this.$bankName;
                this.L$0 = afGFIA2;
                this.label = 1;
                Object objEszJ2B0a = w7Cnq5.eszJ2B0a(str, this);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                afGFIA = afGFIA2;
                obj = objEszJ2B0a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                afGFIA = (AfGFIA) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            afGFIA.setValue(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UpiPassbookViewModel(W7Cnq5 pbgtmValueUseCase) {
        Intrinsics.checkNotNullParameter(pbgtmValueUseCase, "pbgtmValueUseCase");
        this.pbgtmValueUseCase = pbgtmValueUseCase;
        Boolean bool = Boolean.FALSE;
        this._mPinSetLiveData = new AfGFIA(bool);
        this._upperInstrumentItemList = new AfGFIA();
        this._requestMoneyLiveData = new AfGFIA(bool);
        this._bankAccountLiveData = new AfGFIA();
        this.upiItemListTemp = new CopyOnWriteArrayList(new ArrayList());
        this._bankColorCode = new AfGFIA();
    }

    public final void bbHLTg0(boolean z10) {
        this.isCCPassbook = z10;
    }

    public final void fxjjp3L(U080F details) {
        if (this.upiItemListTemp.size() == 0) {
            this.upiItemListTemp = new CopyOnWriteArrayList(CollectionsKt.arrayListOf(details));
        } else {
            this.upiItemListTemp.set(0, details);
        }
    }

    public final void hk3cm(Boolean isPrimaryAccount) {
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        this.isPrimaryAccount = isPrimaryAccount;
        ZKBAd zKBAdPRC4y = pRC4y();
        if (zKBAdPRC4y == null || (upiSinglePspBankAccount = (UpiSinglePspBankAccount) zKBAdPRC4y.getValue()) == null) {
            return;
        }
        fxjjp3L(new U080F(this.isCCPassbook ? 16 : 6, new Lg.RFQ3AA8(upiSinglePspBankAccount, this.isPrimaryAccount, this.statusForCheckBalance, this.upiBannerList, (List) n40GqHTQ().getValue())));
        this._upperInstrumentItemList.setValue(new Pair(Boolean.FALSE, this.upiItemListTemp));
    }

    public final ZKBAd i8UtiT() {
        return this._requestMoneyLiveData;
    }

    public final void kHUok5hr(Lg.MY3jR status) {
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        this.statusForCheckBalance = status;
        ZKBAd zKBAdPRC4y = pRC4y();
        if (zKBAdPRC4y != null && (upiSinglePspBankAccount = (UpiSinglePspBankAccount) zKBAdPRC4y.getValue()) != null) {
            fxjjp3L(new U080F(this.isCCPassbook ? 16 : 6, new Lg.RFQ3AA8(upiSinglePspBankAccount, this.isPrimaryAccount, this.statusForCheckBalance, this.upiBannerList, (List) n40GqHTQ().getValue())));
            this._upperInstrumentItemList.setValue(new Pair(Boolean.FALSE, this.upiItemListTemp));
        }
        AfGFIA afGFIA = this._upperInstrumentItemList;
        afGFIA.setValue(afGFIA.getValue());
    }

    public final void mO2eijT(String url) {
        if (url != null) {
            U080F u080f = new U080F(13, new Mg.MY3jR(url, 2, null, null, 0, 28, null));
            if (this.upiItemListTemp.size() == 2) {
                this.upiItemListTemp.set(1, u080f);
            } else if (this.upiItemListTemp.size() < 2) {
                this.upiItemListTemp.add(u080f);
            }
            this._upperInstrumentItemList.setValue(new Pair(Boolean.FALSE, this.upiItemListTemp));
        }
    }

    public final String mdZSo() {
        String derivedAccRefId;
        String strReplace$default;
        UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) pRC4y().getValue();
        if (upiSinglePspBankAccount == null || (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) == null || (strReplace$default = StringsKt.replace$default(GTMLoader.eszJ2B0a.hFmLjv(), HicDZW.KEY_ACC_REF_ID, derivedAccRefId, false, 4, (Object) null)) == null) {
            return null;
        }
        return strReplace$default;
    }

    public final ZKBAd n40GqHTQ() {
        return this._bankColorCode;
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final boolean getIsCCPassbook() {
        return this.isCCPassbook;
    }

    public final ZKBAd pRC4y() {
        return this._bankAccountLiveData;
    }

    public final boolean pYrsb() {
        return GTMLoader.eszJ2B0a.l7N8t();
    }

    public final void t6NhO2(UpiSinglePspBankAccount bank) {
        this._bankAccountLiveData.setValue(bank);
        if (bank != null) {
            fxjjp3L(new U080F(this.isCCPassbook ? 16 : 6, new Lg.RFQ3AA8(bank, this.isPrimaryAccount, this.statusForCheckBalance, this.upiBannerList, (List) n40GqHTQ().getValue())));
            this._upperInstrumentItemList.setValue(new Pair(Boolean.FALSE, this.upiItemListTemp));
        }
    }

    public final void ueK9oLv(String bankName) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(bankName, null), 3, null);
    }

    public final ZKBAd vY04b() {
        return this._mPinSetLiveData;
    }

    public final ZKBAd vZ7b2() {
        return this._upperInstrumentItemList;
    }

    public final void wsnPLH(boolean change) {
        this._mPinSetLiveData.setValue(Boolean.valueOf(change));
    }

    public final void zY0gbzI(List list) {
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        Intrinsics.checkNotNullParameter(list, "list");
        this.upiBannerList = list;
        AfGFIA afGFIA = this._bankAccountLiveData;
        if (afGFIA != null && (upiSinglePspBankAccount = (UpiSinglePspBankAccount) afGFIA.getValue()) != null) {
            fxjjp3L(new U080F(this.isCCPassbook ? 16 : 6, new Lg.RFQ3AA8(upiSinglePspBankAccount, this.isPrimaryAccount, this.statusForCheckBalance, this.upiBannerList, (List) n40GqHTQ().getValue())));
            this._upperInstrumentItemList.setValue(new Pair(Boolean.FALSE, this.upiItemListTemp));
        }
        AfGFIA afGFIA2 = this._upperInstrumentItemList;
        afGFIA2.setValue(afGFIA2.getValue());
    }

    public final void znIff(boolean enable) {
        this._requestMoneyLiveData.setValue(Boolean.valueOf(enable));
    }
}
