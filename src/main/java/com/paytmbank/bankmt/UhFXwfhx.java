package com.paytmbank.bankmt;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class UhFXwfhx {
    public Queue aXYSYCVY;
    public ZKBAd eLbhX59K;
    public final Runnable ivfTYNl;
    public final androidx.lifecycle.RNKsLmd osx7Pl0E;
    public final SUkpKn2 eszJ2B0a = new SUkpKn2();
    public final Handler zDWsfFRp = new Handler(Looper.getMainLooper());

    public UhFXwfhx() {
        rjljd6i();
        this.ivfTYNl = new Runnable() { // from class: com.paytmbank.bankmt.Wl27nX2
            @Override // java.lang.Runnable
            public final void run() {
                UhFXwfhx.zDWsfFRp(this.njNibPNp);
            }
        };
        this.osx7Pl0E = new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.bankmt.Sk4GIh
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                UhFXwfhx.ivfTYNl(this.njNibPNp, (NetworkResource) obj);
            }
        };
    }

    public static final void ivfTYNl(UhFXwfhx uhFXwfhx, NetworkResource it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.getStatus() == EcP69.SUCCESS && (it2.getData() instanceof P2PCheckStatusResponseV2)) {
            uhFXwfhx.osx7Pl0E(HTDmd.eszJ2B0a.eszJ2B0a((P2PCheckStatusResponseV2) it2.getData()));
        } else if (it2.getStatus() == EcP69.ERROR) {
            it2.b();
            uhFXwfhx.eLbhX59K(null);
        }
    }

    public static final void zDWsfFRp(UhFXwfhx uhFXwfhx) {
        androidx.lifecycle.AfGFIA afGFIAOsx7Pl0E;
        uhFXwfhx.hashCode();
        ZKBAd zKBAd = uhFXwfhx.eLbhX59K;
        if (zKBAd != null && (afGFIAOsx7Pl0E = zKBAd.osx7Pl0E()) != null) {
            afGFIAOsx7Pl0E.observeForever(uhFXwfhx.osx7Pl0E);
        }
        Queue queue = uhFXwfhx.aXYSYCVY;
        if (queue != null) {
        }
        uhFXwfhx.qLLw0g();
    }

    public final void aXYSYCVY() {
        ZKBAd zKBAd = this.eLbhX59K;
        if (zKBAd != null) {
            zKBAd.zDWsfFRp();
        }
    }

    public final void dUI84(String str, String str2, String str3, String str4, String str5, String refId1) {
        Intrinsics.checkNotNullParameter(refId1, "refId1");
        Context contextZPJpxWz = NUIvmoc.zPJpxWz();
        this.eLbhX59K = contextZPJpxWz != null ? DfHk7.eszJ2B0a.eszJ2B0a(contextZPJpxWz, str, str2, str3, str4, str5, refId1) : null;
    }

    public final LinkedList eszJ2B0a(String str, String str2) {
        List listSplit$default = StringsKt.split$default((CharSequence) ((str == null || StringsKt.isBlank(str)) ? str2 : str), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.toLongOrNull((String) it2.next()));
        }
        return new LinkedList(CollectionsKt.toList(arrayList));
    }

    public final void oZ7qYn(IJRDataModel iJRDataModel) {
        this.eszJ2B0a.postValue(iJRDataModel);
        uTIfLNK0();
    }

    public final void osx7Pl0E(JnxaAci jnxaAci) {
        int iHashCode;
        O4Wup9pT response = jnxaAci.getResponse();
        String status = response != null ? response.getStatus() : null;
        if (status != null && ((iHashCode = status.hashCode()) == -1149187101 ? status.equals("SUCCESS") : iHashCode == -368591510 ? status.equals("FAILURE") : iHashCode == 1228132078 ? status.equals("TXN_SUCCESS") : iHashCode == 2008727669 && status.equals("TXN_FAILURE"))) {
            oZ7qYn(jnxaAci);
            return;
        }
        Queue queue = this.aXYSYCVY;
        if (queue == null || !queue.isEmpty()) {
            return;
        }
        oZ7qYn(jnxaAci);
    }

    public final SUkpKn2 q1ORKN() {
        qLLw0g();
        return this.eszJ2B0a;
    }

    public final void qLLw0g() {
        Long l10;
        Queue queue = this.aXYSYCVY;
        if (queue == null || (l10 = (Long) queue.peek()) == null) {
            return;
        }
        this.zDWsfFRp.postDelayed(this.ivfTYNl, l10.longValue() * ((long) 1000));
    }

    public final void rjljd6i() {
        String string;
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        LinkedList linkedListEszJ2B0a = null;
        String stringFromGTM = bankMTInterfaceEszJ2B0a != null ? bankMTInterfaceEszJ2B0a.getStringFromGTM("bank_mt_key_p2p_polling_frequency") : null;
        Context contextZPJpxWz = NUIvmoc.zPJpxWz();
        if (contextZPJpxWz != null && (string = contextZPJpxWz.getString(Kuh1mAB7.bank_mt_wallet_p2m_polling_frequency)) != null) {
            linkedListEszJ2B0a = eszJ2B0a(stringFromGTM, string);
        }
        this.aXYSYCVY = linkedListEszJ2B0a;
    }

    public final void uTIfLNK0() {
        this.zDWsfFRp.removeCallbacks(this.ivfTYNl);
        aXYSYCVY();
        this.eLbhX59K = null;
    }

    public final SUkpKn2 zPJpxWz() {
        return this.eszJ2B0a;
    }

    public final void eLbhX59K(CadWAic cadWAic) {
    }
}
