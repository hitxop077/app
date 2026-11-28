package net.one97.paytm.passbook.upipassbook.viewmodel;

import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\u00062\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u00062\u001a\u0010\u001e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001cj\n\u0012\u0006\u0012\u0004\u0018\u00010\n`\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0013J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0013J!\u0010%\u001a\u00020\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020$0\u0014¢\u0006\u0004\b%\u0010\u0018R$\u0010*\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\u00100\u00100&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R$\u0010.\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\u00100\u00100&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)R\u001e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u001e\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u001e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010)R8\u00106\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f0&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010)R4\u00108\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u001cj\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`\u001d0&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010)R$\u0010?\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00100@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0019\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040@8F¢\u0006\u0006\u001a\u0004\bD\u0010BR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00100@8F¢\u0006\u0006\u001a\u0004\bF\u0010BR\u0019\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100@8F¢\u0006\u0006\u001a\u0004\bH\u0010BR\u0019\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040@8F¢\u0006\u0006\u001a\u0004\bJ\u0010BR\u0019\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100@8F¢\u0006\u0006\u001a\u0004\bL\u0010BR3\u0010O\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f0@8F¢\u0006\u0006\u001a\u0004\bN\u0010BR/\u0010Q\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u001cj\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`\u001d0@8F¢\u0006\u0006\u001a\u0004\bP\u0010B¨\u0006R"}, d2 = {"Lnet/one97/paytm/passbook/upipassbook/viewmodel/UpiPassbookSharedViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "LMj/AXWzg4r;", "bank", "", "pYrsb", "(LMj/AXWzg4r;)V", "Ljava/util/HashMap;", "", "LLg/MY3jR;", "Lkotlin/collections/HashMap;", "balanceMap", "hdY4U1I", "(Ljava/util/HashMap;)V", "", "isPrimaryAccount", "q621agW", "(Z)V", "Lnet/one97/paytm/pluginupi/common/utils/GMtmhHQ;", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "response", "i8UtiT", "(Lnet/one97/paytm/pluginupi/common/utils/GMtmhHQ;)V", "status", "znIff", "(LLg/MY3jR;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "data", "kHUok5hr", "(Ljava/util/ArrayList;)V", "show", "bbHLTg0", "mO2eijT", "LMj/U080F;", "wsnPLH", "Landroidx/lifecycle/AfGFIA;", "kotlin.jvm.PlatformType", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "_isShowLoaderLiveData", "vo5p9AUA", "_bankAccountDetailsLiveData", "gmzPK", "_isUpiAccountErrorLiveData", "zYD7SXW6", "_defaultBankStatusLiveData", "xINpNt2d", "_defaultBankDetails", "fdmP9GD", "_isDefaultBankLiveData", "vskcqLTQ", "_balanceHistoryMap", "pz7TsV", "_eventForCheckBalanceLiveData", "dNE3s", "Ljava/lang/String;", "getUpiIdentifier", "()Ljava/lang/String;", "t6NhO2", "(Ljava/lang/String;)V", "upiIdentifier", "Landroidx/lifecycle/ZKBAd;", "hk3cm", "()Landroidx/lifecycle/ZKBAd;", "isShowLoaderLiveData", "pRC4y", "bankAccountDetailsLiveData", "p5ixf7A", "isUpiAccountErrorLiveData", "ueK9oLv", "defaultBankStatusLiveData", "n40GqHTQ", "defaultBankDetails", "vZ7b2", "isDefaultBankLiveData", "mdZSo", "balanceHistoryMap", "vY04b", "eventForCheckBalanceLiveData", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPassbookSharedViewModel extends Q5YIo {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String upiIdentifier;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AfGFIA _isDefaultBankLiveData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA _isUpiAccountErrorLiveData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA _isShowLoaderLiveData;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public AfGFIA _eventForCheckBalanceLiveData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AfGFIA _bankAccountDetailsLiveData;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA _balanceHistoryMap;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AfGFIA _defaultBankDetails;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AfGFIA _defaultBankStatusLiveData;

    public UpiPassbookSharedViewModel() {
        Boolean bool = Boolean.FALSE;
        this._isShowLoaderLiveData = new AfGFIA(bool);
        this._bankAccountDetailsLiveData = new AfGFIA();
        this._isUpiAccountErrorLiveData = new AfGFIA(bool);
        this._defaultBankStatusLiveData = new AfGFIA(null);
        this._defaultBankDetails = new AfGFIA();
        this._isDefaultBankLiveData = new AfGFIA(null);
        this._balanceHistoryMap = new AfGFIA(new HashMap());
        this._eventForCheckBalanceLiveData = new AfGFIA();
    }

    public final void bbHLTg0(boolean show) {
        this._isShowLoaderLiveData.postValue(Boolean.valueOf(show));
    }

    public final void hdY4U1I(HashMap balanceMap) {
        Intrinsics.checkNotNullParameter(balanceMap, "balanceMap");
        this._balanceHistoryMap.setValue(balanceMap);
    }

    public final ZKBAd hk3cm() {
        return this._isShowLoaderLiveData;
    }

    public final void i8UtiT(GMtmhHQ response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof GMtmhHQ.MY3jR) {
            this._isUpiAccountErrorLiveData.postValue(Boolean.TRUE);
            return;
        }
        if (!(response instanceof GMtmhHQ.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        GMtmhHQ.AAnYcst aAnYcst = (GMtmhHQ.AAnYcst) response;
        Boolean boolIsPrimary = ((UpiSinglePspBankAccount) aAnYcst.eLbhX59K()).isPrimary();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolIsPrimary, bool)) {
            this._defaultBankDetails.postValue(aAnYcst.eLbhX59K());
        }
        q621agW(Intrinsics.areEqual(((UpiSinglePspBankAccount) aAnYcst.eLbhX59K()).isPrimary(), bool));
        this._bankAccountDetailsLiveData.postValue(aAnYcst.eLbhX59K());
    }

    public final void kHUok5hr(ArrayList data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._eventForCheckBalanceLiveData.postValue(data);
    }

    public final void mO2eijT(boolean status) {
        this._defaultBankStatusLiveData.postValue(Boolean.valueOf(status));
    }

    public final ZKBAd mdZSo() {
        return this._balanceHistoryMap;
    }

    public final ZKBAd n40GqHTQ() {
        return this._defaultBankDetails;
    }

    public final ZKBAd p5ixf7A() {
        return this._isUpiAccountErrorLiveData;
    }

    public final ZKBAd pRC4y() {
        return this._bankAccountDetailsLiveData;
    }

    public final void pYrsb(UpiSinglePspBankAccount bank) {
        this._bankAccountDetailsLiveData.setValue(bank);
        this._isDefaultBankLiveData.setValue(null);
    }

    public final void q621agW(boolean isPrimaryAccount) {
        this._isDefaultBankLiveData.postValue(Boolean.valueOf(isPrimaryAccount));
    }

    public final void t6NhO2(String str) {
        this.upiIdentifier = str;
    }

    public final ZKBAd ueK9oLv() {
        return this._defaultBankStatusLiveData;
    }

    public final ZKBAd vY04b() {
        return this._eventForCheckBalanceLiveData;
    }

    public final ZKBAd vZ7b2() {
        return this._isDefaultBankLiveData;
    }

    public final void wsnPLH(GMtmhHQ response) {
        UpiRespDetails upiRespDetails;
        UpiProfileDetail upiProfileDetail;
        UpiSinglePspBankAccount primaryInstrument;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!(response instanceof GMtmhHQ.AAnYcst) || (upiRespDetails = ((UpiMultiPspProfileResponse) ((GMtmhHQ.AAnYcst) response).eLbhX59K()).getUpiRespDetails()) == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (primaryInstrument = upiProfileDetail.getPrimaryInstrument()) == null) {
            return;
        }
        this._defaultBankDetails.postValue(primaryInstrument);
    }

    public final void znIff(Lg.MY3jR status) {
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        String derivedAccRefId;
        HashMap map;
        Intrinsics.checkNotNullParameter(status, "status");
        AfGFIA afGFIA = this._bankAccountDetailsLiveData;
        if (afGFIA == null || (upiSinglePspBankAccount = (UpiSinglePspBankAccount) afGFIA.getValue()) == null || (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) == null) {
            return;
        }
        AfGFIA afGFIA2 = this._balanceHistoryMap;
        if (afGFIA2 != null && (map = (HashMap) afGFIA2.getValue()) != null) {
        }
        AfGFIA afGFIA3 = this._balanceHistoryMap;
        afGFIA3.postValue(afGFIA3.getValue());
    }
}
