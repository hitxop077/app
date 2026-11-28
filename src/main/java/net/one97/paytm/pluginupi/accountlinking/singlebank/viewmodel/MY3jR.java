package net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel;

import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiSinglePspBankAccount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.H8UuVVi;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.Lx1jI;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements p568sj.MY3jR {
    public final net.one97.paytm.pluginupi.common.repository.MY3jR aXYSYCVY;
    public final String dUI84;
    public final p420nk.MY3jR eLbhX59K;
    public final p326kj.MY3jR eszJ2B0a;
    public net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR ivfTYNl;
    public String mTWLV;
    public final Rj.AAnYcst oZ7qYn;
    public String osx7Pl0E;
    public ItX6BnZf q1ORKN;
    public ItX6BnZf qLLw0g;
    public String rJCQt16;
    public final String rjljd6i;
    public ArrayList uTIfLNK0;
    public final String uYRSwDm;
    public String yxejkub;
    public p568sj.AAnYcst zDWsfFRp;
    public String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            p568sj.AAnYcst aAnYcst;
            net.one97.paytm.pluginupi.accountlinking.common.data.model.MY3jR.C1860MY3jR accountDetails;
            String str;
            if (MY3jR.this.zDWsfFRp == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.accountlinking.common.data.model.MY3jR)) {
                p568sj.AAnYcst aAnYcst2 = MY3jR.this.zDWsfFRp;
                if (aAnYcst2 != null) {
                    aAnYcst2.roOlr(null, "");
                    return;
                }
                return;
            }
            net.one97.paytm.pluginupi.accountlinking.common.data.model.MY3jR mY3jR = (net.one97.paytm.pluginupi.accountlinking.common.data.model.MY3jR) sFMiYa;
            if (Lx1jI.uYRSwDm(mY3jR.getRespCode())) {
                p568sj.AAnYcst aAnYcst3 = MY3jR.this.zDWsfFRp;
                if (aAnYcst3 != null) {
                    aAnYcst3.roOlr(mY3jR.getRespCode(), mY3jR.getRespMessage());
                    return;
                }
                return;
            }
            if (StringsKt.equals(mY3jR.getStatus(), "SUCCESS", true) && StringsKt.equals("0", mY3jR.getRespCode(), true)) {
                if (mY3jR.getAccountDetails() == null || mY3jR.getAccountDetails().getAccounts() == null) {
                    p568sj.AAnYcst aAnYcst4 = MY3jR.this.zDWsfFRp;
                    if (aAnYcst4 != null) {
                        aAnYcst4.roOlr(mY3jR.getRespCode(), mY3jR.getRespMessage());
                        return;
                    }
                    return;
                }
                ArrayList<UpiMultiPspBankAccount> accounts = mY3jR.getAccountDetails().getAccounts();
                MY3jR.this.uTIfLNK0 = UpiUtilsKT.eszJ2B0a.yxejkub(accounts == null ? new ArrayList<>() : accounts);
                MY3jR mY3jR2 = MY3jR.this;
                mY3jR2.q1ORKN = mY3jR2.htsFy(accounts);
                if (accounts == null || accounts.size() <= 0) {
                    p568sj.AAnYcst aAnYcst5 = MY3jR.this.zDWsfFRp;
                    if (aAnYcst5 != null) {
                        aAnYcst5.jbLylZb7(MY3jR.this.zPJpxWz, MY3jR.this.dUI84, mY3jR.getRespCode());
                        return;
                    }
                    return;
                }
                p568sj.AAnYcst aAnYcst6 = MY3jR.this.zDWsfFRp;
                if (aAnYcst6 != null) {
                    aAnYcst6.kTQyJgB(MY3jR.this.q1ORKN);
                    return;
                }
                return;
            }
            if (mY3jR.getAccountDetails() != null && mY3jR.getAccountDetails().isAutoBankLinkingOnFailure()) {
                MY3jR.this.yxejkub = mY3jR.getAccountDetails().getAutoBankLinkingIfsc();
                if (UpiGTMLoader.pv6OM().hPPIn()) {
                    p568sj.AAnYcst aAnYcst7 = MY3jR.this.zDWsfFRp;
                    if (aAnYcst7 != null) {
                        String respCode = mY3jR.getRespCode();
                        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = MY3jR.this.ivfTYNl;
                        str = c1889MY3jR != null ? c1889MY3jR.accountProvider : null;
                        String autoBankLinkingIfsc = mY3jR.getAccountDetails().getAutoBankLinkingIfsc();
                        String respMessage = mY3jR.getRespMessage();
                        Intrinsics.checkNotNullExpressionValue(respMessage, "getRespMessage(...)");
                        aAnYcst7.e0iijGfH(respCode, str, autoBankLinkingIfsc, respMessage);
                        return;
                    }
                    return;
                }
                p568sj.AAnYcst aAnYcst8 = MY3jR.this.zDWsfFRp;
                if (aAnYcst8 != null) {
                    String respCode2 = mY3jR.getRespCode();
                    net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = MY3jR.this.ivfTYNl;
                    str = c1889MY3jR2 != null ? c1889MY3jR2.accountProvider : null;
                    String autoBankLinkingIfsc2 = mY3jR.getAccountDetails().getAutoBankLinkingIfsc();
                    String respMessage2 = mY3jR.getRespMessage();
                    Intrinsics.checkNotNullExpressionValue(respMessage2, "getRespMessage(...)");
                    aAnYcst8.adXMZ(respCode2, str, autoBankLinkingIfsc2, respMessage2);
                    return;
                }
                return;
            }
            if (StringsKt.equals("XH", mY3jR.getRespCode(), true) && (accountDetails = mY3jR.getAccountDetails()) != null && accountDetails.isAccountAlreadyLinked()) {
                p568sj.AAnYcst aAnYcst9 = MY3jR.this.zDWsfFRp;
                if (aAnYcst9 != null) {
                    aAnYcst9.ovlLw(MY3jR.this.zPJpxWz);
                    return;
                }
                return;
            }
            if (StringsKt.equals("XH", mY3jR.getRespCode(), true)) {
                p568sj.AAnYcst aAnYcst10 = MY3jR.this.zDWsfFRp;
                if (aAnYcst10 != null) {
                    aAnYcst10.jbLylZb7(MY3jR.this.zPJpxWz, MY3jR.this.dUI84, mY3jR.getRespCode());
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual("1006", mY3jR.getRespCode())) {
                p568sj.AAnYcst aAnYcst11 = MY3jR.this.zDWsfFRp;
                if (aAnYcst11 != null) {
                    aAnYcst11.roOlr(mY3jR.getRespCode(), mY3jR.getRespMessage());
                    return;
                }
                return;
            }
            Gyx10a.eszJ2B0a.d3penA();
            p568sj.AAnYcst aAnYcst12 = MY3jR.this.zDWsfFRp;
            if (aAnYcst12 != null) {
                aAnYcst12.roOlr(mY3jR.getRespCode(), mY3jR.getRespMessage());
            }
            if (MY3jR.this.oZ7qYn != Rj.AAnYcst.ADD_BANK || (aAnYcst = MY3jR.this.zDWsfFRp) == null) {
                return;
            }
            aAnYcst.gTWZq6s();
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            p568sj.AAnYcst aAnYcst;
            if (MY3jR.this.zDWsfFRp == null || (aAnYcst = MY3jR.this.zDWsfFRp) == null) {
                return;
            }
            aAnYcst.roOlr(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public LNd998w() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MY3jR.this.zDWsfFRp == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.accountlinking.common.data.model.AAnYcst)) {
                p568sj.AAnYcst aAnYcst = MY3jR.this.zDWsfFRp;
                if (aAnYcst != null) {
                    aAnYcst.qIFPdAS("", "", MY3jR.this.q1ORKN, MY3jR.this.zPJpxWz);
                    return;
                }
                return;
            }
            net.one97.paytm.pluginupi.accountlinking.common.data.model.AAnYcst aAnYcst2 = (net.one97.paytm.pluginupi.accountlinking.common.data.model.AAnYcst) sFMiYa;
            if (!StringsKt.equals(aAnYcst2.getStatus(), "SUCCESS", true) || !Intrinsics.areEqual("0", aAnYcst2.getRespCode())) {
                p568sj.AAnYcst aAnYcst3 = MY3jR.this.zDWsfFRp;
                if (aAnYcst3 != null) {
                    aAnYcst3.qIFPdAS(aAnYcst2.getRespCode(), aAnYcst2.getRespMessage(), MY3jR.this.q1ORKN, MY3jR.this.zPJpxWz);
                    return;
                }
                return;
            }
            if (aAnYcst2.getAccountDetails() != null && aAnYcst2.getAccountDetails().getProfileDetail() != null && aAnYcst2.getAccountDetails().getProfileDetail().getUpiMultiPspBankAccounts() != null && !aAnYcst2.getAccountDetails().getProfileDetail().getUpiMultiPspBankAccounts().isEmpty()) {
                MY3jR mY3jR = MY3jR.this;
                ArrayList<net.one97.paytm.pluginupi.accountlinking.common.data.model.AAnYcst.C1859AAnYcst> newAccountsAdded = aAnYcst2.getAccountDetails().getNewAccountsAdded();
                Intrinsics.checkNotNullExpressionValue(newAccountsAdded, "getNewAccountsAdded(...)");
                ArrayList arrayListBaBvqf = mY3jR.baBvqf(newAccountsAdded, aAnYcst2.getAccountDetails().getProfileDetail().getUpiMultiPspBankAccounts());
                MY3jR mY3jR2 = MY3jR.this;
                mY3jR2.q1ORKN = mY3jR2.htsFy(arrayListBaBvqf);
            }
            O0DWnU.eszJ2B0a("UPI_OB", "[SingleBankLinkingViewModel] Profile_State: " + MY3jR.this.oZ7qYn + " execution success");
            if (MY3jR.this.oZ7qYn == Rj.AAnYcst.ADD_BANK) {
                if (!MY3jR.this.aXYSYCVY.osx7Pl0E() || !MY3jR.this.aXYSYCVY.aXYSYCVY()) {
                    MY3jR.this.oFBLnx7();
                }
                MY3jR.this.pXVfQS();
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (MY3jR.this.zDWsfFRp == null) {
                return;
            }
            String str = (n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null) != null ? n1vNRFSd.getmErrorCode() : "";
            p568sj.AAnYcst aAnYcst = MY3jR.this.zDWsfFRp;
            if (aAnYcst != null) {
                aAnYcst.qIFPdAS(str, "", MY3jR.this.q1ORKN, MY3jR.this.zPJpxWz);
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1866MY3jR implements p296jk.MY3jR {
        public C1866MY3jR() {
        }

        @Override // p296jk.MY3jR
        public void aXYSYCVY(p358lk.MY3jR response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (MY3jR.this.zDWsfFRp == null) {
                return;
            }
            if (response.isSuccess()) {
                p568sj.AAnYcst aAnYcst = MY3jR.this.zDWsfFRp;
                if (aAnYcst != null) {
                    aAnYcst.kEFka3(response);
                    return;
                }
                return;
            }
            p568sj.AAnYcst aAnYcst2 = MY3jR.this.zDWsfFRp;
            if (aAnYcst2 != null) {
                aAnYcst2.lyNDS(response.getRespCode(), response.getRespMessage());
            }
        }

        @Override // p296jk.MY3jR
        public void eszJ2B0a(Hj.JQAVH status, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            p568sj.AAnYcst aAnYcst;
            Intrinsics.checkNotNullParameter(status, "status");
            if (MY3jR.this.zDWsfFRp == null || (aAnYcst = MY3jR.this.zDWsfFRp) == null) {
                return;
            }
            aAnYcst.lyNDS(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements JQAVH {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MY3jR.this.zDWsfFRp == null) {
                return;
            }
            if (!(sFMiYa instanceof H8UuVVi)) {
                p568sj.AAnYcst aAnYcst = MY3jR.this.zDWsfFRp;
                if (aAnYcst != null) {
                    aAnYcst.bJqVw("", "");
                    return;
                }
                return;
            }
            H8UuVVi h8UuVVi = (H8UuVVi) sFMiYa;
            if (StringsKt.equals(h8UuVVi.getStatus(), "SUCCESS", true) && StringsKt.equals("0", h8UuVVi.getRespCode(), true)) {
                p568sj.AAnYcst aAnYcst2 = MY3jR.this.zDWsfFRp;
                if (aAnYcst2 != null) {
                    aAnYcst2.bxY7oY(MY3jR.this.zPJpxWz);
                    return;
                }
                return;
            }
            p568sj.AAnYcst aAnYcst3 = MY3jR.this.zDWsfFRp;
            if (aAnYcst3 != null) {
                aAnYcst3.bJqVw(h8UuVVi.getRespCode(), h8UuVVi.getRespMessage());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            p568sj.AAnYcst aAnYcst;
            if (MY3jR.this.zDWsfFRp == null || (aAnYcst = MY3jR.this.zDWsfFRp) == null) {
                return;
            }
            aAnYcst.bJqVw(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            O0DWnU.eszJ2B0a("UPI_OB", "[SingleBankLinkingViewModel:getUpiAvailability] Availability state refresh");
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.eszJ2B0a("UPI_OB", "[SingleBankLinkingViewModel:getUpiAvailability] Availability state error");
        }
    }

    public MY3jR(p326kj.MY3jR repository, net.one97.paytm.pluginupi.common.repository.MY3jR commonRepository, p420nk.MY3jR mapperRepository, p568sj.AAnYcst aAnYcst, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, String mobileNum, Rj.AAnYcst mProfileState) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(commonRepository, "commonRepository");
        Intrinsics.checkNotNullParameter(mapperRepository, "mapperRepository");
        Intrinsics.checkNotNullParameter(mobileNum, "mobileNum");
        Intrinsics.checkNotNullParameter(mProfileState, "mProfileState");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = commonRepository;
        this.eLbhX59K = mapperRepository;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = c1889MY3jR;
        this.osx7Pl0E = str;
        this.dUI84 = mobileNum;
        this.oZ7qYn = mProfileState;
        this.rjljd6i = "SingleBankLinkingViewModel";
        this.uTIfLNK0 = new ArrayList();
        p568sj.AAnYcst aAnYcst2 = this.zDWsfFRp;
        this.uYRSwDm = aAnYcst2 != null ? aAnYcst2.getClass().getSimpleName() : "";
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.ivfTYNl;
        this.zPJpxWz = c1889MY3jR2 != null ? c1889MY3jR2.accountProvider : null;
        p568sj.AAnYcst aAnYcst3 = this.zDWsfFRp;
        if (aAnYcst3 != null) {
            aAnYcst3.setPresenter(this);
        }
    }

    @Override // p568sj.MY3jR
    public void aNB31q() {
        this.eszJ2B0a.dUI84(new N1vNRFSd(), this.yxejkub, this.rjljd6i);
    }

    public final ArrayList baBvqf(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            net.one97.paytm.pluginupi.accountlinking.common.data.model.AAnYcst.C1859AAnYcst c1859AAnYcst = (net.one97.paytm.pluginupi.accountlinking.common.data.model.AAnYcst.C1859AAnYcst) next;
            Iterator it3 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                Object next2 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                UpiMultiPspBankAccount upiMultiPspBankAccount = (UpiMultiPspBankAccount) next2;
                Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
                if (pspWiseLinkedDetails != null && pspWiseLinkedDetails.containsKey(c1859AAnYcst.getAccRefId())) {
                    arrayList3.add(upiMultiPspBankAccount);
                }
            }
        }
        return arrayList3;
    }

    @Override // p568sj.MY3jR
    public void dUI84(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider) {
        Intrinsics.checkNotNullParameter(accountProvider, "accountProvider");
        this.ivfTYNl = accountProvider;
        this.zPJpxWz = accountProvider.accountProvider;
        dhljW();
        this.q1ORKN = null;
    }

    @Override // p775zj.MY3jR
    public void destroy() {
        this.zDWsfFRp = null;
    }

    public final void dhljW() {
        String str;
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.ivfTYNl;
        if (c1889MY3jR == null || (str = this.osx7Pl0E) == null) {
            return;
        }
        this.qLLw0g = new ItX6BnZf.MY3jR(c1889MY3jR, str).eszJ2B0a();
    }

    @Override // p568sj.MY3jR
    public void fk0tr() {
        this.eLbhX59K.eLbhX59K(new C1866MY3jR());
    }

    public final ItX6BnZf htsFy(List list) {
        if (this.qLLw0g == null) {
            dhljW();
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                UpiMultiPspBankAccount upiMultiPspBankAccount = (UpiMultiPspBankAccount) it2.next();
                String prefferedAccRefId = upiMultiPspBankAccount.getPrefferedAccRefId();
                if (prefferedAccRefId == null) {
                    prefferedAccRefId = "";
                }
                arrayList.add(UpiUtilsKT.rjljd6i(prefferedAccRefId, upiMultiPspBankAccount));
            }
        }
        ItX6BnZf itX6BnZf = this.qLLw0g;
        if (itX6BnZf != null) {
            return new ItX6BnZf.MY3jR(itX6BnZf).dUI84(arrayList).eszJ2B0a();
        }
        return null;
    }

    public final void oFBLnx7() {
        UpiBankPspDetail pspLinkedAccount;
        List<UpiSinglePspBankAccount> bankAccountList;
        ItX6BnZf itX6BnZf = this.q1ORKN;
        UpiSinglePspBankAccount upiSinglePspBankAccount = null;
        if ((itX6BnZf != null ? itX6BnZf.getBankAccountList() : null) != null) {
            ItX6BnZf itX6BnZf2 = this.q1ORKN;
            List<UpiSinglePspBankAccount> bankAccountList2 = itX6BnZf2 != null ? itX6BnZf2.getBankAccountList() : null;
            Intrinsics.checkNotNull(bankAccountList2);
            if (!bankAccountList2.isEmpty()) {
                ItX6BnZf itX6BnZf3 = this.q1ORKN;
                if (itX6BnZf3 != null && (bankAccountList = itX6BnZf3.getBankAccountList()) != null) {
                    upiSinglePspBankAccount = bankAccountList.get(0);
                }
                if (upiSinglePspBankAccount != null && (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) != null) {
                    this.aXYSYCVY.qLLw0g(pspLinkedAccount.isMpinSet());
                }
            }
        }
        this.aXYSYCVY.zDWsfFRp(true);
        this.aXYSYCVY.q1ORKN(true);
        this.aXYSYCVY.eLbhX59K(true);
    }

    @Override // p568sj.MY3jR
    public void oZ7qYn() {
        p568sj.AAnYcst aAnYcst = this.zDWsfFRp;
        if (aAnYcst != null) {
            aAnYcst.i79wcYC(this.zPJpxWz, this.dUI84);
        }
        p326kj.MY3jR mY3jR = this.eszJ2B0a;
        LNd998w lNd998w = new LNd998w();
        String str = this.rjljd6i;
        ArrayList arrayList = this.uTIfLNK0;
        String str2 = this.osx7Pl0E;
        p568sj.AAnYcst aAnYcst2 = this.zDWsfFRp;
        mY3jR.osx7Pl0E(lNd998w, str, arrayList, str2, true, aAnYcst2 != null ? aAnYcst2.lxTJQA() : null, false);
    }

    @Override // p568sj.MY3jR
    public void osx7Pl0E() {
        p568sj.AAnYcst aAnYcst = this.zDWsfFRp;
        if (aAnYcst != null) {
            String str = this.zPJpxWz;
            String str2 = this.dUI84;
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.ivfTYNl;
            aAnYcst.jU0WYe(str, str2, c1889MY3jR != null ? c1889MY3jR.bankLogoUrl : null);
        }
        p326kj.MY3jR mY3jR = this.eszJ2B0a;
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.ivfTYNl;
        String str3 = c1889MY3jR2 != null ? c1889MY3jR2.ifsc : null;
        String str4 = this.osx7Pl0E;
        AAnYcst aAnYcst2 = new AAnYcst();
        String str5 = this.rjljd6i;
        String str6 = this.uYRSwDm;
        p568sj.AAnYcst aAnYcst3 = this.zDWsfFRp;
        mY3jR.ivfTYNl(str3, str4, aAnYcst2, str5, str6, aAnYcst3 != null ? aAnYcst3.lxTJQA() : null, "", this.mTWLV, this.rJCQt16);
    }

    public final void pXVfQS() {
        zlPyDfl();
        this.aXYSYCVY.dUI84();
        p568sj.AAnYcst aAnYcst = this.zDWsfFRp;
        if (aAnYcst != null) {
            aAnYcst.s7zrvy2V(this.q1ORKN);
        }
    }

    @Override // p568sj.MY3jR
    public void sVizei(String psp) {
        Intrinsics.checkNotNullParameter(psp, "psp");
        this.rJCQt16 = psp;
    }

    @Override // p568sj.MY3jR
    public void sgXstV() {
        p568sj.AAnYcst aAnYcst = this.zDWsfFRp;
        if (aAnYcst != null) {
            aAnYcst.nZssKt();
        }
    }

    @Override // p775zj.MY3jR
    public void start() {
        dhljW();
        osx7Pl0E();
    }

    @Override // p568sj.MY3jR
    public void ydGaB1bU(String psp) {
        Intrinsics.checkNotNullParameter(psp, "psp");
        this.mTWLV = psp;
    }

    public void zlPyDfl() {
        this.aXYSYCVY.uTIfLNK0(new RFQ3AA8(), "", "");
    }
}
