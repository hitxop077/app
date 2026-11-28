package com.paytmbank.contactDiscovery;

import android.app.Application;
import android.content.Intent;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.contactDiscovery.a0;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p072c8.ContactBeneficiaryProvider;
import p072c8.PxxW8Q1;
import p072c8.QeEV5ji;
import p072c8.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class a0 extends Z {
    public p072c8.JmXmcSi bBHqyf;
    public p072c8.JmXmcSi cOkM2;
    public p072c8.JmXmcSi ca3iT;
    public String dNE3s;
    public boolean fdmP9GD;
    public final Application gmzPK;
    public AfGFIA i2VlO;
    public Boolean lw3QOa;
    public boolean pz7TsV;
    public p072c8.JmXmcSi sRtu3PUY;
    public int vskcqLTQ;
    public boolean xINpNt2d;
    public p072c8.JmXmcSi xnFvJEz;
    public p072c8.JmXmcSi ytgMq;
    public boolean zYD7SXW6;
    public p072c8.JmXmcSi zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.gmzPK = application;
        this.fdmP9GD = true;
        this.vskcqLTQ = O5Z56VT6.LNd998w.PAY.b();
        this.dNE3s = p072c8.U080F.OTHER.b();
        this.i2VlO = new AfGFIA();
        this.zigsCJW = new p072c8.JmXmcSi();
        this.ca3iT = new p072c8.JmXmcSi();
        this.bBHqyf = new p072c8.JmXmcSi();
        this.xnFvJEz = new p072c8.JmXmcSi();
        this.cOkM2 = new p072c8.JmXmcSi();
        this.sRtu3PUY = new p072c8.JmXmcSi();
        this.ytgMq = new p072c8.JmXmcSi();
    }

    public static final void n40GqHTQ(a0 a0Var, ContactBeneficiaryProvider it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        a0Var.i2VlO.postValue(new ArrayList(it2.getBeneficiariesList()));
    }

    public static /* synthetic */ void ueK9oLv(a0 a0Var, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = UvR31Td.red;
        }
        a0Var.vZ7b2(str, i10);
    }

    public static /* synthetic */ void vY04b(a0 a0Var, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        a0Var.hk3cm(str, str2);
    }

    public static final void znIff(a0 a0Var, ContactBeneficiaryProvider it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        a0Var.i2VlO.postValue(new ArrayList(it2.getBeneficiariesList()));
    }

    public final p072c8.JmXmcSi bbHLTg0() {
        return this.ca3iT;
    }

    public final p072c8.JmXmcSi dQccS3() {
        return this.cOkM2;
    }

    public final AfGFIA fxjjp3L() {
        return this.i2VlO;
    }

    public final void hk3cm(String action, String label) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        wsnPLH(action, lRish(), label);
    }

    public final void i8UtiT(ContactDetail contact, String recipientStatus) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(recipientStatus, "recipientStatus");
        pYrsb("contacts_clicked", CollectionsKt.arrayListOf(contact.getImageSource().getSource(), recipientStatus));
    }

    public final Boolean kHUok5hr() {
        return this.lw3QOa;
    }

    public final p072c8.JmXmcSi lAA5v0F() {
        return this.sRtu3PUY;
    }

    public final p072c8.JmXmcSi lLajV96G() {
        return this.zigsCJW;
    }

    public final String lRish() {
        return (this.pz7TsV ? p072c8.Lx1jI.CONTACT_SEARCH_PAGE_V4 : p072c8.Lx1jI.CONTACT_SEARCH_PAGE).b();
    }

    public final void mO2eijT(boolean z10) {
        this.pz7TsV = z10;
    }

    public final void p5ixf7A(String phoneNo, String str, ContactDetail contactDetail) {
        Intrinsics.checkNotNullParameter(phoneNo, "phoneNo");
        this.ytgMq.postValue(new Triple(phoneNo, str, contactDetail));
    }

    public final void pRC4y(Intent intent) {
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        this.fdmP9GD = contactInterfaceAXYSYCVY != null && contactInterfaceAXYSYCVY.getBooleanFromGTM("pbIsWalletScrollBarEnabled", true);
        if (intent != null) {
            this.vskcqLTQ = intent.getIntExtra("launch_from", O5Z56VT6.LNd998w.PAY.b());
            this.zYD7SXW6 = intent.getBooleanExtra("syncData", false);
            this.xINpNt2d = intent.getBooleanExtra("isFromViewAll", false);
            if (intent.hasExtra("flowType")) {
                String stringExtra = intent.getStringExtra("flowType");
                if (stringExtra == null) {
                    stringExtra = p072c8.U080F.OTHER.b();
                }
                this.dNE3s = stringExtra;
            }
            if (intent.hasExtra("deeplink_shouldOpenKeyboard")) {
                this.lw3QOa = Boolean.valueOf(intent.getBooleanExtra("deeplink_shouldOpenKeyboard", true));
            }
        }
    }

    public final void pYrsb(String action, ArrayList labels) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(labels, "labels");
        mdZSo(action, labels, lRish());
    }

    public final void rGuJugJ() {
        this.zigsCJW.eLbhX59K();
    }

    public final p072c8.JmXmcSi rOicYIrx() {
        return this.xnFvJEz;
    }

    public final void t6NhO2(boolean z10) {
        int iB = O5Z56VT6.AAnYcst.PHONEBOOK.b();
        if (z10) {
            QeEV5ji.eszJ2B0a.eszJ2B0a(this.gmzPK, O5Z56VT6.LNd998w.CONTACT_ONLY_WITH_RESULT.b(), iB, O5Z56VT6.GU39Hcg.PHONEBOOK_SERVER_SYNC.b()).observeForever(new RNKsLmd() { // from class: c8.ZTkvew3
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    a0.n40GqHTQ(this.njNibPNp, (ContactBeneficiaryProvider) obj);
                }
            });
        } else {
            QeEV5ji.eszJ2B0a.eszJ2B0a(this.gmzPK, O5Z56VT6.LNd998w.CONTACT_ONLY_WITH_RESULT.b(), iB, O5Z56VT6.GU39Hcg.PHONEBOOK_NO_SERVER_SYNC.b()).observeForever(new RNKsLmd() { // from class: c8.ZQB7k
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    a0.znIff(this.njNibPNp, (ContactBeneficiaryProvider) obj);
                }
            });
        }
    }

    public final void vZ7b2(String s10, int i10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        this.cOkM2.postValue(new Pair(s10, Integer.valueOf(i10)));
    }

    public final String vtWRdB6() {
        return this.dNE3s;
    }

    public final p072c8.JmXmcSi xaBTL6e() {
        return this.ytgMq;
    }

    public final void zY0gbzI(boolean z10) {
        this.xnFvJEz.postValue(Boolean.valueOf(z10));
    }
}
