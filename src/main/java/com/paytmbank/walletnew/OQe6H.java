package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.wallet.CJRSubWallet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\fJ\u0015\u0010\t\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0007\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/paytmbank/walletnew/OQe6H;", "Lnet/one97/paytm/common/entity/wallet/CJRSubWallet;", "Lcom/paytmbank/walletnew/walletlibalias/BaseCJRSubWallet;", "Lcom/paytmbank/walletnew/walletwrapper/WalletIJRDataModel;", "<init>", "()V", "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "()D", "b", "mEffectiveBalance", "", "(D)V", "mSlfdBalance", "", "status", "(Ljava/lang/String;)V", p497q7.SFMiYa.DEBIT_BANK, "c", "Ljava/lang/String;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OQe6H extends CJRSubWallet implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("effectiveBalance")
    private double mEffectiveBalance;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName(AddMoneyConstants.EXTRA_SLFD_BALANCE)
    private double mSlfdBalance;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("status")
    private String status;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getMEffectiveBalance() {
        return this.mEffectiveBalance;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getMSlfdBalance() {
        return this.mSlfdBalance;
    }

    public final void a(double mEffectiveBalance) {
        this.mEffectiveBalance = mEffectiveBalance;
    }

    public final void b(double mSlfdBalance) {
        this.mSlfdBalance = mSlfdBalance;
    }

    public final void a(String status) {
        this.status = status;
    }
}
