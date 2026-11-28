package Yh;

import Mj.UpiSinglePspBankAccount;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.upipassbook.viewmodel.UpiPassbookSharedViewModel;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS {
    public final UpiPassbookSharedViewModel aXYSYCVY;
    public final String eLbhX59K;
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void aXYSYCVY(String str, String str2, String accountType, String str3) {
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            Bv3FS.this.oZ7qYn().znIff(new Lg.MY3jR(false, str2, null, null, str, null, 40, null));
            Bv3FS.this.oZ7qYn().kHUok5hr(CollectionsKt.arrayListOf("Success"));
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void eszJ2B0a(String str, String str2, Integer num) {
            Bv3FS.this.oZ7qYn().znIff(new Lg.MY3jR(false, null, str, str2, null, null, 48, null));
            Bv3FS.this.oZ7qYn().kHUok5hr(CollectionsKt.arrayListOf("Failure", str2));
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestEnd() {
            Bv3FS.this.oZ7qYn().znIff(new Lg.MY3jR(false, null, null, null, null, null, 56, null));
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestStart() {
            Bv3FS.this.oZ7qYn().znIff(new Lg.MY3jR(true, null, null, null, null, null, 56, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(UpiSinglePspBankAccount upiSinglePspBankAccount);

        void eLbhX59K(HashMap map);

        void eszJ2B0a(ArrayList arrayList);

        FragmentActivity getContainerActivity();

        void ivfTYNl(boolean z10);

        RkdvoZ zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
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

    public Bv3FS(MY3jR listener, UpiPassbookSharedViewModel viewModel, String screenName) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = listener;
        this.aXYSYCVY = viewModel;
        this.eLbhX59K = screenName;
        rjljd6i();
    }

    public static final Unit q1ORKN(Bv3FS bv3FS, HashMap map) {
        if (map != null && !map.isEmpty()) {
            bv3FS.eszJ2B0a.eLbhX59K(map);
        }
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Bv3FS bv3FS, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            bv3FS.eszJ2B0a.ivfTYNl(false);
            bv3FS.eszJ2B0a.aXYSYCVY(null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(Bv3FS bv3FS, ArrayList arrayList) {
        bv3FS.eszJ2B0a.eszJ2B0a(arrayList);
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(Bv3FS bv3FS, GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        bv3FS.aXYSYCVY.i8UtiT(it2);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(Bv3FS bv3FS, UpiSinglePspBankAccount upiSinglePspBankAccount) {
        bv3FS.eszJ2B0a.ivfTYNl(false);
        bv3FS.eszJ2B0a.aXYSYCVY(upiSinglePspBankAccount);
        return Unit.INSTANCE;
    }

    public final void dUI84() {
        ZKBAd zKBAdPRC4y;
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        String derivedAccRefId;
        UpiPassbookSharedViewModel upiPassbookSharedViewModel = this.aXYSYCVY;
        if (upiPassbookSharedViewModel == null || (zKBAdPRC4y = upiPassbookSharedViewModel.pRC4y()) == null || (upiSinglePspBankAccount = (UpiSinglePspBankAccount) zKBAdPRC4y.getValue()) == null || (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) == null) {
            return;
        }
        osx7Pl0E(derivedAccRefId);
    }

    public final UpiPassbookSharedViewModel oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final void osx7Pl0E(String str) {
        FragmentActivity containerActivity = this.eszJ2B0a.getContainerActivity();
        if (containerActivity != null) {
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().ivfTYNl(str, containerActivity, this.eLbhX59K, new AAnYcst());
        }
    }

    public final void rjljd6i() {
        ZKBAd zKBAdVY04b;
        ZKBAd zKBAdMdZSo;
        ZKBAd zKBAdP5ixf7A;
        ZKBAd zKBAdPRC4y;
        UpiPassbookSharedViewModel upiPassbookSharedViewModel = this.aXYSYCVY;
        if (upiPassbookSharedViewModel != null && (zKBAdPRC4y = upiPassbookSharedViewModel.pRC4y()) != null) {
            zKBAdPRC4y.observe(this.eszJ2B0a.zDWsfFRp(), new RFQ3AA8(new Function1() { // from class: Yh.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.zPJpxWz(this.njNibPNp, (UpiSinglePspBankAccount) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiPassbookSharedViewModel2 = this.aXYSYCVY;
        if (upiPassbookSharedViewModel2 != null && (zKBAdP5ixf7A = upiPassbookSharedViewModel2.p5ixf7A()) != null) {
            zKBAdP5ixf7A.observe(this.eszJ2B0a.zDWsfFRp(), new RFQ3AA8(new Function1() { // from class: Yh.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.qLLw0g(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiPassbookSharedViewModel3 = this.aXYSYCVY;
        if (upiPassbookSharedViewModel3 != null && (zKBAdMdZSo = upiPassbookSharedViewModel3.mdZSo()) != null) {
            zKBAdMdZSo.observe(this.eszJ2B0a.zDWsfFRp(), new RFQ3AA8(new Function1() { // from class: Yh.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.q1ORKN(this.njNibPNp, (HashMap) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiPassbookSharedViewModel4 = this.aXYSYCVY;
        if (upiPassbookSharedViewModel4 == null || (zKBAdVY04b = upiPassbookSharedViewModel4.vY04b()) == null) {
            return;
        }
        zKBAdVY04b.observe(this.eszJ2B0a.zDWsfFRp(), new RFQ3AA8(new Function1() { // from class: Yh.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.uTIfLNK0(this.njNibPNp, (ArrayList) obj);
            }
        }));
    }

    public final void uYRSwDm(String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        this.eszJ2B0a.ivfTYNl(true);
        FragmentActivity containerActivity = this.eszJ2B0a.getContainerActivity();
        if (containerActivity != null) {
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().zDWsfFRp(containerActivity, accRefId, this.eLbhX59K, new Function1() { // from class: Yh.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.yxejkub(this.njNibPNp, (GMtmhHQ) obj);
                }
            });
        }
    }
}
