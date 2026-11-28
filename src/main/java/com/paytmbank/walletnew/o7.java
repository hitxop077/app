package com.paytmbank.walletnew;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class o7 extends AndroidViewModel {
    public final androidx.lifecycle.AfGFIA bBHqyf;
    public BeneficiaryEntity cOkM2;
    public final androidx.lifecycle.AfGFIA ca3iT;
    public androidx.lifecycle.AfGFIA dNE3s;
    public androidx.lifecycle.AfGFIA fdmP9GD;
    public androidx.lifecycle.AfGFIA gmzPK;
    public androidx.lifecycle.AfGFIA i2VlO;
    public final String kEFka3;
    public final androidx.lifecycle.AfGFIA lw3QOa;
    public SendMoneyToBankDataSource njNibPNp;
    public androidx.lifecycle.AfGFIA pz7TsV;
    public PxxW8Q1 qLTwSRg;
    public String sRtu3PUY;
    public androidx.lifecycle.AfGFIA vo5p9AUA;
    public Boolean vskcqLTQ;
    public androidx.lifecycle.AfGFIA xINpNt2d;
    public androidx.lifecycle.AfGFIA xnFvJEz;
    public String ytgMq;
    public androidx.lifecycle.AfGFIA zYD7SXW6;
    public androidx.lifecycle.AfGFIA zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            o7.this.fdmP9GD.setValue(0);
            o7.this.vo5p9AUA.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, pBNetworkCustomError, false, 2, null));
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            try {
                Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBKYCBeneficiaryBase");
                Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) pBNetworkDataModel;
                o7.this.fdmP9GD.setValue(Integer.valueOf(jg4Z0Io9.c()));
                if (jg4Z0Io9.b() != null && (StringsKt.equals(jg4Z0Io9.b().eszJ2B0a(), "B-1002", true) || StringsKt.equals(jg4Z0Io9.b().eszJ2B0a(), "B-1003", true))) {
                    o7.this.vo5p9AUA.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
                    return;
                }
                if (jg4Z0Io9.b() != null) {
                    o7.this.vo5p9AUA.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
                } else if (jg4Z0Io9.a() == null || jg4Z0Io9.a().size() <= 0) {
                    o7.this.vo5p9AUA.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
                } else {
                    o7.this.q621agW(jg4Z0Io9);
                }
            } catch (Exception unused) {
                o7.this.vo5p9AUA.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Qa.AXWzg4r {
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ o7 vo5p9AUA;

        public LNd998w(ArrayList arrayList, o7 o7Var) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = o7Var;
        }

        @Override // Qa.AXWzg4r
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ArrayList beneficiariesList) {
            Intrinsics.checkNotNullParameter(beneficiariesList, "beneficiariesList");
            if (beneficiariesList.size() > 0) {
                this.njNibPNp.removeAll(beneficiariesList);
            }
            int size = this.njNibPNp.size() + beneficiariesList.size();
            androidx.lifecycle.AfGFIA afGFIA = this.vo5p9AUA.vo5p9AUA;
            L6ItbIS.MY3jR mY3jR = L6ItbIS.ivfTYNl;
            afGFIA.setValue(L6ItbIS.MY3jR.eLbhX59K(mY3jR, Integer.valueOf(size), false, 2, null));
            this.vo5p9AUA.gmzPK.setValue(L6ItbIS.MY3jR.eLbhX59K(mY3jR, beneficiariesList, false, 2, null));
            this.vo5p9AUA.zYD7SXW6.setValue(L6ItbIS.MY3jR.eLbhX59K(mY3jR, this.njNibPNp, false, 2, null));
        }

        @Override // Qa.AXWzg4r
        public void onError(Throwable e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
        }

        @Override // Qa.AXWzg4r
        public void onSubscribe(Ra.RFQ3AA8 d10) {
            Intrinsics.checkNotNullParameter(d10, "d");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            o7.this.xaBTL6e().postValue(pBNetworkCustomError);
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            boolean z10;
            SSStvurU sSStvurU = (SSStvurU) pBNetworkDataModel;
            String message = null;
            if (sSStvurU == null || sSStvurU.a() == null) {
                o7.this.aaT6EaG().postValue(new Pair(Boolean.FALSE, null));
                return;
            }
            Iterator it2 = sSStvurU.a().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            loop0: while (true) {
                z10 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        break loop0;
                    }
                    net.one97.paytm.P2B.LNd998w lNd998w = (net.one97.paytm.P2B.LNd998w) it2.next();
                    if (lNd998w.isLimitApplicable()) {
                        message = lNd998w.getMessage();
                    }
                    if (z10 || lNd998w.isLimitApplicable()) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                o7.this.aaT6EaG().postValue(new Pair(Boolean.FALSE, message));
            } else {
                o7.this.cS1hSU().postValue(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Callable {
        public final /* synthetic */ ArrayList njNibPNp;

        public RFQ3AA8(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ArrayList call() {
            BeneficiaryEntity.OtherBank otherBank;
            ArrayList<BeneficiaryEntity.OtherBankAccount> arrayList;
            BeneficiaryEntity.OtherBankAccount otherBankAccount;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = this.njNibPNp.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                BeneficiaryEntity beneficiaryEntity = (BeneficiaryEntity) next;
                BeneficiaryEntity.InstrumentPreferences instrumentPreferences = beneficiaryEntity.instrumentPreferences;
                if (instrumentPreferences != null && (otherBank = instrumentPreferences.otherBank) != null && (arrayList = otherBank.accounts) != null && (otherBankAccount = arrayList.get(0)) != null && otherBankAccount.self) {
                    arrayList2.add(beneficiaryEntity);
                }
            }
            return arrayList2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.vo5p9AUA = new androidx.lifecycle.AfGFIA();
        this.gmzPK = new androidx.lifecycle.AfGFIA();
        this.zYD7SXW6 = new androidx.lifecycle.AfGFIA();
        this.xINpNt2d = new androidx.lifecycle.AfGFIA();
        this.fdmP9GD = new androidx.lifecycle.AfGFIA();
        this.vskcqLTQ = Boolean.FALSE;
        this.pz7TsV = new androidx.lifecycle.AfGFIA();
        this.dNE3s = new androidx.lifecycle.AfGFIA();
        this.i2VlO = new androidx.lifecycle.AfGFIA();
        this.zigsCJW = new androidx.lifecycle.AfGFIA();
        this.ca3iT = new androidx.lifecycle.AfGFIA();
        this.bBHqyf = new androidx.lifecycle.AfGFIA();
        this.xnFvJEz = new androidx.lifecycle.AfGFIA();
        this.lw3QOa = new androidx.lifecycle.AfGFIA();
        this.kEFka3 = o7.class.getName();
        this.njNibPNp = com.paytmbank.walletnew.p2b.data.source.MY3jR.zDWsfFRp.eszJ2B0a(application);
    }

    public final void a() {
        this.vo5p9AUA.setValue(L6ItbIS.MY3jR.zDWsfFRp(L6ItbIS.ivfTYNl, false, 1, null));
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.njNibPNp;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.fetchV4BeneficiaryList(new AAnYcst(), this.kEFka3);
        }
    }

    public final androidx.lifecycle.AfGFIA aaT6EaG() {
        return this.i2VlO;
    }

    public final androidx.lifecycle.AfGFIA cS1hSU() {
        return this.dNE3s;
    }

    public final androidx.lifecycle.AfGFIA dQccS3() {
        return this.gmzPK;
    }

    public final androidx.lifecycle.AfGFIA fxjjp3L() {
        return this.ca3iT;
    }

    public final androidx.lifecycle.AfGFIA hk3cm() {
        return this.vo5p9AUA;
    }

    public final void i8UtiT(ArrayList arrayList) {
        Qa.NUIvmoc.eLbhX59K(new RFQ3AA8(arrayList)).oZ7qYn(p014ab.MY3jR.zDWsfFRp()).zDWsfFRp(Pa.AAnYcst.zDWsfFRp()).rjljd6i(new LNd998w(arrayList, this));
    }

    public final androidx.lifecycle.AfGFIA lAA5v0F() {
        return this.zYD7SXW6;
    }

    public final androidx.lifecycle.AfGFIA lLajV96G() {
        return this.pz7TsV;
    }

    public final PxxW8Q1 lRish() {
        return this.qLTwSRg;
    }

    public final androidx.lifecycle.AfGFIA mO2eijT() {
        return this.xINpNt2d;
    }

    public final void n40GqHTQ(Integer num) {
        if (num == null || num.intValue() != 1) {
            this.ytgMq = null;
        } else {
            this.ytgMq = "bank";
        }
    }

    public final void pRC4y(Boolean bool) {
        this.vskcqLTQ = bool;
    }

    public final void pYrsb(Boolean bool) {
        if (bool != null) {
            this.xINpNt2d.setValue(bool);
        }
    }

    public final synchronized void q621agW(Jg4Z0Io9 jg4Z0Io9) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = jg4Z0Io9.a().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                BeneficiaryEntity beneficiaryEntity = (BeneficiaryEntity) it2.next();
                if (beneficiaryEntity.instrumentPreferences.otherBank != null) {
                    arrayList.add(beneficiaryEntity);
                }
            }
            if (arrayList.size() > 0) {
                i8UtiT(arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final androidx.lifecycle.AfGFIA rGuJugJ() {
        return this.xnFvJEz;
    }

    public final BeneficiaryEntity rOicYIrx() {
        return this.cOkM2;
    }

    public final androidx.lifecycle.AfGFIA t6NhO2() {
        return this.lw3QOa;
    }

    public final void ueK9oLv(String str) {
        this.sRtu3PUY = str;
    }

    public final void vY04b(String destinationAccNum, String destinationIfsc, double d10, double d11, String TAG) {
        Intrinsics.checkNotNullParameter(destinationAccNum, "destinationAccNum");
        Intrinsics.checkNotNullParameter(destinationIfsc, "destinationIfsc");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.njNibPNp;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.callWalletLimitApi(new MY3jR(), destinationAccNum, destinationIfsc, d10, d11, TAG);
        }
    }

    public final void vZ7b2(BeneficiaryEntity beneficiaryEntity) {
        this.cOkM2 = beneficiaryEntity;
    }

    public final String vtWRdB6() {
        return this.sRtu3PUY;
    }

    public final void wsnPLH(PxxW8Q1 pxxW8Q1) {
        this.qLTwSRg = pxxW8Q1;
    }

    public final androidx.lifecycle.AfGFIA xaBTL6e() {
        return this.zigsCJW;
    }

    public final androidx.lifecycle.AfGFIA zY0gbzI() {
        return this.bBHqyf;
    }

    public final void znIff(Boolean bool) {
        if (bool != null) {
            this.pz7TsV.setValue(bool);
        }
    }
}
