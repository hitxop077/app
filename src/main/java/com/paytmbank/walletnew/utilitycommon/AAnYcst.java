package com.paytmbank.walletnew.utilitycommon;

import android.content.Context;
import com.paytmbank.walletnew.A5leuy6;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.OeX8efFe;
import com.paytmbank.walletnew.U2kLoBH;
import com.paytmbank.walletnew.XyHtCm;
import com.paytmbank.walletnew.Zi6Nv;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends A5leuy6 {
    public static volatile AAnYcst oyaOvpOs;
    public static final MY3jR rtsRj = new MY3jR(null);
    public String aXYSYCVY = "";
    public ArrayList dUI84;
    public OeX8efFe eLbhX59K;
    public OeX8efFe ivfTYNl;
    public boolean jAM6dcNA;
    public List mTWLV;
    public ArrayList oZ7qYn;
    public List osx7Pl0E;
    public List q1ORKN;
    public List qLLw0g;
    public List rJCQt16;
    public OeX8efFe rjljd6i;
    public List uTIfLNK0;
    public List uYRSwDm;
    public List yxejkub;
    public OeX8efFe zDWsfFRp;
    public List zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a() {
            if (AAnYcst.oyaOvpOs == null) {
                synchronized (AAnYcst.class) {
                    try {
                        if (AAnYcst.oyaOvpOs == null) {
                            AAnYcst.oyaOvpOs = new AAnYcst();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            AAnYcst aAnYcst = AAnYcst.oyaOvpOs;
            Intrinsics.checkNotNull(aAnYcst);
            return aAnYcst;
        }

        public MY3jR() {
        }
    }

    public final OeX8efFe bsO5Vo() {
        return this.rjljd6i;
    }

    public final boolean c1pvtY() {
        return AZpXlk8.eszJ2B0a.osx7Pl0E(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext(), "isCreditCard", false, true);
    }

    public final List dUI84(boolean z10) {
        return !z10 ? this.mTWLV : this.rJCQt16;
    }

    public final boolean eImdmIyv() {
        return this.jAM6dcNA;
    }

    public final void eTQUrp() {
        if (this.oZ7qYn != null) {
            this.uTIfLNK0 = new ArrayList();
            ArrayList arrayList = this.oZ7qYn;
            Intrinsics.checkNotNull(arrayList);
            ListIterator listIterator = arrayList.listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            while (listIterator.hasNext()) {
                OeX8efFe oeX8efFe = (OeX8efFe) listIterator.next();
                if (Intrinsics.areEqual(oeX8efFe.qLLw0g(), "CREDIT_CARD")) {
                    List list = this.uTIfLNK0;
                    Intrinsics.checkNotNull(list);
                    list.add(oeX8efFe);
                }
            }
        }
    }

    public final List ivfTYNl(CJPayMethodResponse cJPayMethodResponse, String str) {
        if (cJPayMethodResponse == null) {
            return null;
        }
        cJPayMethodResponse.getCjrPayMethods();
        return null;
    }

    public final void jAM6dcNA(boolean z10) {
        this.jAM6dcNA = z10;
    }

    public final void jdF33N() {
        if (this.dUI84 != null) {
            this.zPJpxWz = new ArrayList();
            ArrayList arrayList = this.dUI84;
            Intrinsics.checkNotNull(arrayList);
            ListIterator listIterator = arrayList.listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            while (listIterator.hasNext()) {
                OeX8efFe oeX8efFe = (OeX8efFe) listIterator.next();
                if (Intrinsics.areEqual(oeX8efFe.qLLw0g(), "DEBIT_CARD")) {
                    List list = this.zPJpxWz;
                    Intrinsics.checkNotNull(list);
                    list.add(oeX8efFe);
                }
            }
        }
    }

    public final void mK94T() {
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
        this.osx7Pl0E = null;
        this.aXYSYCVY = "";
        this.ivfTYNl = null;
    }

    public final OeX8efFe mTWLV(String paymentDetails) {
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        List list = this.qLLw0g;
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            List list2 = this.qLLw0g;
            Intrinsics.checkNotNull(list2);
            if (Intrinsics.areEqual(((OeX8efFe) list2.get(i10)).q1ORKN(), paymentDetails)) {
                List list3 = this.qLLw0g;
                Intrinsics.checkNotNull(list3);
                return (OeX8efFe) list3.get(i10);
            }
        }
        return null;
    }

    public final void n84TFkA9(Context context) {
        if (this.zDWsfFRp == null && c1pvtY()) {
            OeX8efFe oeX8efFe = new OeX8efFe();
            this.zDWsfFRp = oeX8efFe;
            if (context != null) {
                oeX8efFe.zDWsfFRp(context.getString(KOcix7AQ.paytm_postpaid));
            }
            OeX8efFe oeX8efFe2 = this.zDWsfFRp;
            if (oeX8efFe2 != null) {
                oeX8efFe2.osx7Pl0E("");
            }
            OeX8efFe oeX8efFe3 = this.zDWsfFRp;
            if (oeX8efFe3 != null) {
                oeX8efFe3.oZ7qYn("PAYTM_DIGITAL_CREDIT");
            }
            uTIfLNK0("PAYTM_DIGITAL_CREDIT");
        }
    }

    public final void nyeBEo() {
        if (this.oZ7qYn != null) {
            this.q1ORKN = new ArrayList();
            ArrayList arrayList = this.oZ7qYn;
            Intrinsics.checkNotNull(arrayList);
            ListIterator listIterator = arrayList.listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            while (listIterator.hasNext()) {
                OeX8efFe oeX8efFe = (OeX8efFe) listIterator.next();
                if (Intrinsics.areEqual(oeX8efFe.qLLw0g(), "DEBIT_CARD")) {
                    List list = this.q1ORKN;
                    Intrinsics.checkNotNull(list);
                    list.add(oeX8efFe);
                }
            }
        }
    }

    public final void oZ7qYn(Context context, CJPayMethodResponse cJPayMethodResponse) {
        rjljd6i(context, false, ivfTYNl(cJPayMethodResponse, "MERCHANT_SAVED"), "MERCHANT_SAVED");
        rjljd6i(context, false, ivfTYNl(cJPayMethodResponse, "ADD_MONEY_SAVED"), "ADD_MONEY_SAVED");
    }

    public final List osx7Pl0E(String payMode) {
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        return StringsKt.equals(payMode, "DEBIT_CARD", true) ? this.zPJpxWz : this.qLLw0g;
    }

    public final boolean q1ORKN(Context context) {
        return Zi6Nv.eszJ2B0a(context) || Zi6Nv.aXYSYCVY(context);
    }

    public final void rJCQt16(Context context) {
        if (this.ivfTYNl == null && context != null && q1ORKN(context)) {
            OeX8efFe oeX8efFe = new OeX8efFe();
            this.ivfTYNl = oeX8efFe;
            oeX8efFe.zDWsfFRp(context.getString(KOcix7AQ.paytm_payment_bank_account));
            OeX8efFe oeX8efFe2 = this.ivfTYNl;
            if (oeX8efFe2 != null) {
                oeX8efFe2.osx7Pl0E("");
            }
            OeX8efFe oeX8efFe3 = this.ivfTYNl;
            if (oeX8efFe3 != null) {
                oeX8efFe3.oZ7qYn("NET_BANKING_PPBL");
            }
            OeX8efFe oeX8efFe4 = this.ivfTYNl;
            if (oeX8efFe4 != null) {
                oeX8efFe4.zPJpxWz("NB");
            }
            OeX8efFe oeX8efFe5 = this.ivfTYNl;
            if (oeX8efFe5 != null) {
                oeX8efFe5.aXYSYCVY("PPBL");
            }
        }
    }

    public final void rjljd6i(Context context, boolean z10, List list, String str) {
        if (list != null) {
            if (StringsKt.equals(str, "MERCHANT_SAVED", true)) {
                if (z10) {
                    this.uYRSwDm = new ArrayList();
                } else {
                    this.mTWLV = new ArrayList();
                }
            } else if (z10) {
                this.yxejkub = new ArrayList();
            } else {
                this.rJCQt16 = new ArrayList();
            }
            if (list.size() > 0) {
                XyHtCm.eszJ2B0a(list.get(0));
                OeX8efFe oeX8efFe = new OeX8efFe();
                if (context != null) {
                    oeX8efFe.zDWsfFRp(context.getString(KOcix7AQ.net_banking));
                }
                throw null;
            }
        }
    }

    public final OeX8efFe rtsRj(String paymentDetails) {
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        List list = this.zPJpxWz;
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            List list2 = this.zPJpxWz;
            Intrinsics.checkNotNull(list2);
            if (Intrinsics.areEqual(((OeX8efFe) list2.get(i10)).q1ORKN(), paymentDetails)) {
                List list3 = this.zPJpxWz;
                Intrinsics.checkNotNull(list3);
                return (OeX8efFe) list3.get(i10);
            }
        }
        return null;
    }

    public final void sMxPLer(String str) {
        if (Intrinsics.areEqual(str, "MERCHANT_SAVED")) {
            zDWsfFRp();
        } else {
            zDWsfFRp();
        }
        jdF33N();
        wtGiK9b();
        nyeBEo();
        eTQUrp();
    }

    public final U2kLoBH uTIfLNK0(String str) {
        List listELbhX59K = eLbhX59K();
        if (listELbhX59K != null && listELbhX59K.size() > 0) {
            Iterator it2 = listELbhX59K.iterator();
            while (it2.hasNext()) {
                XyHtCm.eszJ2B0a(it2.next());
                if (StringsKt.equals(null, str, true)) {
                    break;
                }
            }
        }
        return null;
    }

    public final List uYRSwDm(boolean z10) {
        return !z10 ? this.uYRSwDm : this.yxejkub;
    }

    public final void wtGiK9b() {
        if (this.dUI84 != null) {
            this.qLLw0g = new ArrayList();
            ArrayList arrayList = this.dUI84;
            Intrinsics.checkNotNull(arrayList);
            ListIterator listIterator = arrayList.listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            while (listIterator.hasNext()) {
                OeX8efFe oeX8efFe = (OeX8efFe) listIterator.next();
                if (Intrinsics.areEqual(oeX8efFe.qLLw0g(), "CREDIT_CARD")) {
                    List list = this.qLLw0g;
                    Intrinsics.checkNotNull(list);
                    list.add(oeX8efFe);
                }
            }
        }
    }

    public final void yxejkub(Context context) {
        rJCQt16(context);
        n84TFkA9(context);
        sMxPLer("MERCHANT_SAVED");
        sMxPLer("ADD_MONEY_SAVED");
        rjljd6i(context, true, ivfTYNl(eszJ2B0a(), "MERCHANT_SAVED"), "MERCHANT_SAVED");
        rjljd6i(context, true, ivfTYNl(eszJ2B0a(), "ADD_MONEY_SAVED"), "ADD_MONEY_SAVED");
    }

    public final void zPJpxWz(OeX8efFe oeX8efFe) {
        this.rjljd6i = oeX8efFe;
    }
}
