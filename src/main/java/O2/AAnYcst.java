package O2;

import X9.HicDZW;
import X9.JQAVH;
import X9.XbU7b;
import android.app.Application;
import androidx.lifecycle.KpPYc30;
import com.paytm.android.chat.activity.APCChat;
import com.paytm.android.chat.activity.APCFullScreenSharedFilesActivity;
import com.paytm.android.chat.activity.APCProfile;
import com.paytm.android.chat.activity.APCShareSplit;
import com.paytm.android.chat.activity.ArqY6z;
import com.paytm.android.chat.activity.ChatSearchActivity;
import com.paytm.android.chat.activity.ChatSearchSendContactsActivity;
import com.paytm.android.chat.activity.ChatSelectContactsSendActivity;
import com.paytm.android.chat.activity.FOuNY;
import com.paytm.android.chat.activity.GroupChannelActivity;
import com.paytm.android.chat.activity.HUwff;
import com.paytm.android.chat.activity.Kuh1mAB7;
import com.paytm.android.chat.activity.LV4CzgpJ;
import com.paytm.android.chat.activity.OhhnIqrf;
import com.paytm.android.chat.activity.PaytmChatMainActivity;
import com.paytm.android.chat.activity.SendOrAddContactsActivity;
import com.paytm.android.chat.activity.SiyNFU;
import com.paytm.android.chat.activity.Sk4GIh;
import com.paytm.android.chat.activity.VX4rr;
import com.paytm.android.chat.activity.groups.APCAddMembersActivity;
import com.paytm.android.chat.activity.groups.APCContactsSelectionActivity;
import com.paytm.android.chat.activity.groups.APCSplitDetailActivity;
import com.paytm.android.chat.activity.groups.APCSplitPaymentActivity;
import com.paytm.android.chat.activity.groups.ItX6BnZf;
import com.paytm.android.chat.activity.groups.QChIE25g;
import com.paytm.android.chat.activity.groups.ZnYtB8l;
import com.paytm.android.chat.base.N1vNRFSd;
import com.paytm.android.chat.data.Xad7syi;
import com.paytm.android.chat.data.mapper.Bv3FS;
import com.paytm.android.chat.di.modules.AXWzg4r;
import com.paytm.android.chat.di.modules.GU39Hcg;
import com.paytm.android.chat.di.modules.JmXmcSi;
import com.paytm.android.chat.di.modules.Lx1jI;
import com.paytm.android.chat.di.modules.O5Z56VT6;
import com.paytm.android.chat.di.modules.SFMiYa;
import com.paytm.android.chat.di.modules.U080F;
import com.paytm.android.chat.di.modules.VI3TfJlk;
import com.paytm.android.chat.di.modules.W7Cnq5;
import com.paytm.android.chat.fragment.Gyx10a;
import com.paytm.android.chat.fragment.NUIvmoc;
import com.paytm.android.chat.managers.connectivity.VVpVRy;
import com.paytm.android.chat.usecase.Jg4Z0Io9;
import com.paytm.android.chat.usecase.channel.BgOcqi;
import com.paytm.android.chat.usecase.channel.GMtmhHQ;
import com.paytm.android.chat.usecase.channel.I1KGSb0S;
import com.paytm.android.chat.usecase.channel.QLaNltKD;
import com.paytm.android.chat.usecase.channel.UvR31Td;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.android.chat.viewmodels.AjKBk;
import com.paytm.android.chat.viewmodels.DuA2vx;
import com.paytm.android.chat.viewmodels.EzDLb;
import com.paytm.android.chat.viewmodels.FtzTzIH2;
import com.paytm.android.chat.viewmodels.I8loLBkM;
import com.paytm.android.chat.viewmodels.IvVqPzQ;
import com.paytm.android.chat.viewmodels.KeEzd6Yp;
import com.paytm.android.chat.viewmodels.QeEV5ji;
import com.paytm.android.chat.viewmodels.S9Hj6Bxi;
import com.paytm.android.chat.viewmodels.VPCChat;
import com.paytm.android.chat.viewmodels.VPCChatHome;
import com.paytm.android.chat.viewmodels.VPCContactSelectionVM;
import com.paytm.android.chat.viewmodels.VPCContactsSearchVM;
import com.paytm.android.chat.viewmodels.VPCFullScreenVM;
import com.paytm.android.chat.viewmodels.VPCProfile;
import com.paytm.android.chat.viewmodels.VPCShareSplit;
import com.paytm.android.chat.viewmodels.VPCSplitDetailVM;
import com.paytm.android.chat.viewmodels.VPCSplitPaymentVM;
import com.paytm.android.chat.viewmodels.Wg91SLQ;
import com.paytm.android.chat.viewmodels.ZIAa4n;
import p126e3.LNd998w;
import p156f2.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: O2.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0132AAnYcst implements O2.MY3jR.InterfaceC0133MY3jR {
        @Override // O2.MY3jR.InterfaceC0133MY3jR
        public O2.MY3jR eszJ2B0a(Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            HicDZW.aXYSYCVY(application);
            HicDZW.aXYSYCVY(aAnYcst);
            HicDZW.aXYSYCVY(vVpVRy);
            return new MY3jR(new com.paytm.android.chat.di.modules.MY3jR(), new GU39Hcg(), new Lx1jI(), application, aAnYcst, vVpVRy);
        }

        public C0132AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements O2.MY3jR {
        public JQAVH aB0u11;
        public JQAVH aNB31q;
        public final GU39Hcg aXYSYCVY;
        public JQAVH ajI4U;
        public JQAVH akPTh9t;
        public JQAVH asrpyB;
        public JQAVH ax4dV;
        public JQAVH bJd1xA;
        public JQAVH bYzRfh;
        public JQAVH baBvqf;
        public JQAVH bsO5Vo;
        public JQAVH bzHsCEa;
        public JQAVH c1pvtY;
        public JQAVH cNOKsX;
        public JQAVH cSo0B;
        public JQAVH ceTXybVl;
        public JQAVH cn2fu;
        public JQAVH d3penA;
        public JQAVH dUI84;
        public JQAVH dhljW;
        public JQAVH e0iijGfH;
        public JQAVH e13FQ6;
        public JQAVH eImdmIyv;
        public final MY3jR eLbhX59K = this;
        public JQAVH eTQUrp;
        public JQAVH egsKh;
        public JQAVH elpzZmY;
        public final com.paytm.android.chat.AAnYcst eszJ2B0a;
        public JQAVH f4bPf;
        public S9Hj6Bxi fDw2PHn;
        public JQAVH fIz14cTt;
        public DuA2vx fJF5ikJ;
        public Bv3FS fk0tr;
        public EzDLb g6RGH0;
        public JQAVH gA0EO;
        public JQAVH gGesuy64;
        public JQAVH gOqrBax;
        public JQAVH gbFHS2;
        public JQAVH h50zL1N;
        public JQAVH hFmLjv;
        public JQAVH hOK23P5;
        public JQAVH htsFy;
        public JQAVH iQPti;
        public JQAVH ivfTYNl;
        public JQAVH ixFdeR;
        public JQAVH jAM6dcNA;
        public JQAVH jNLC3lHE;
        public JQAVH jQ1un5PA;
        public JQAVH jdF33N;
        public JQAVH jwHWK;
        public JQAVH k1RnCK1W;
        public JQAVH k3b39g5;
        public JQAVH k85yoboL;
        public JQAVH kOOHmYh;
        public JQAVH kuaYnerb;
        public JQAVH m7KrVcu;
        public JQAVH mK94T;
        public JQAVH mTWLV;
        public JQAVH myMyVU;
        public JQAVH n84TFkA9;
        public JQAVH nCkWf;
        public JQAVH nZaGFW;
        public JQAVH nyeBEo;
        public com.paytm.android.chat.data.paging.AAnYcst o2Yc6s8;
        public JQAVH oFBLnx7;
        public JQAVH oG3PNj;
        public JQAVH oZ7qYn;
        public JQAVH oZuW0;
        public JQAVH oqgjooY;
        public JQAVH osx7Pl0E;
        public JQAVH oyaOvpOs;
        public com.paytm.android.chat.work.AAnYcst pGHyP;
        public JQAVH pIeOLUO0;
        public JQAVH pXVfQS;
        public JQAVH pfHToxF;
        public JQAVH pjLCAo;
        public JQAVH pv6OM;
        public JQAVH pwNLHN6;
        public JQAVH q1ORKN;
        public JQAVH qCP0O;
        public JQAVH qLLw0g;
        public JQAVH r5PETn;
        public JQAVH rCZ0V;
        public JQAVH rD35B;
        public JQAVH rE2D9ww;
        public JQAVH rJCQt16;
        public JQAVH rjljd6i;
        public JQAVH rrOpSI;
        public JQAVH rtsRj;
        public JQAVH rxiMtKDl;
        public JQAVH sMxPLer;
        public JQAVH sVizei;
        public JQAVH sgCXktTD;
        public JQAVH sgXstV;
        public JQAVH supclA;
        public JQAVH sxIF4R1;
        public JQAVH tV9jQB5;
        public JQAVH u4hrVG5i;
        public JQAVH uTIfLNK0;
        public JQAVH uYRSwDm;
        public JQAVH wZvYQ;
        public JQAVH wtGiK9b;
        public JQAVH wzitIAJ8;
        public JQAVH xAepMXB;
        public JQAVH xtDvlagA;
        public JQAVH yRhi0ouT;
        public JQAVH ydGaB1bU;
        public JQAVH yeAakhkZ;
        public JQAVH yiLiUsMh;
        public JQAVH yxejkub;
        public JQAVH z3luKc;
        public JQAVH zDWsfFRp;
        public JQAVH zPJpxWz;
        public JQAVH zgyCN88q;
        public JQAVH zlPyDfl;

        public MY3jR(com.paytm.android.chat.di.modules.MY3jR mY3jR, GU39Hcg gU39Hcg, Lx1jI lx1jI, Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = gU39Hcg;
            d3penA(mY3jR, gU39Hcg, lx1jI, application, aAnYcst, vVpVRy);
            f4bPf(mY3jR, gU39Hcg, lx1jI, application, aAnYcst, vVpVRy);
            myMyVU(mY3jR, gU39Hcg, lx1jI, application, aAnYcst, vVpVRy);
            sgXstV(mY3jR, gU39Hcg, lx1jI, application, aAnYcst, vVpVRy);
            ydGaB1bU(mY3jR, gU39Hcg, lx1jI, application, aAnYcst, vVpVRy);
        }

        public final APCAddMembersActivity aNB31q(APCAddMembersActivity aPCAddMembersActivity) {
            N1vNRFSd.zDWsfFRp(aPCAddMembersActivity, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(aPCAddMembersActivity, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(aPCAddMembersActivity, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(aPCAddMembersActivity, this.eszJ2B0a);
            com.paytm.android.chat.activity.groups.Bv3FS.eLbhX59K(aPCAddMembersActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            com.paytm.android.chat.activity.groups.Bv3FS.aXYSYCVY(aPCAddMembersActivity, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            com.paytm.android.chat.activity.groups.Bv3FS.eszJ2B0a(aPCAddMembersActivity, (R2.N1vNRFSd) this.nyeBEo.get());
            return aPCAddMembersActivity;
        }

        @Override // O2.MY3jR
        public void aXYSYCVY(SendOrAddContactsActivity sendOrAddContactsActivity) {
            zlPyDfl(sendOrAddContactsActivity);
        }

        public final Gyx10a akPTh9t(Gyx10a gyx10a) {
            com.paytm.android.chat.base.HicDZW.eszJ2B0a(gyx10a, this.eszJ2B0a);
            com.paytm.android.chat.base.HicDZW.aXYSYCVY(gyx10a, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            NUIvmoc.osx7Pl0E(gyx10a, (R2.N1vNRFSd) this.nyeBEo.get());
            NUIvmoc.oZ7qYn(gyx10a, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            NUIvmoc.eszJ2B0a(gyx10a, (Q2.RFQ3AA8) this.d3penA.get());
            NUIvmoc.dUI84(gyx10a, (S2.MY3jR) this.gA0EO.get());
            NUIvmoc.eLbhX59K(gyx10a, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            NUIvmoc.zDWsfFRp(gyx10a, (com.paytm.android.chat.GU39Hcg) this.iQPti.get());
            NUIvmoc.ivfTYNl(gyx10a, (com.paytm.android.chat.utils.notification.RFQ3AA8) this.bzHsCEa.get());
            NUIvmoc.aXYSYCVY(gyx10a, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            NUIvmoc.rjljd6i(gyx10a, (LNd998w) this.qLLw0g.get());
            return gyx10a;
        }

        public final PaytmChatMainActivity baBvqf(PaytmChatMainActivity paytmChatMainActivity) {
            SiyNFU.aXYSYCVY(paytmChatMainActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            SiyNFU.eszJ2B0a(paytmChatMainActivity, (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zPJpxWz.get());
            return paytmChatMainActivity;
        }

        @Override // O2.MY3jR
        public void bsO5Vo(APCAddMembersActivity aPCAddMembersActivity) {
            aNB31q(aPCAddMembersActivity);
        }

        public final p156f2.RFQ3AA8 bzHsCEa(p156f2.RFQ3AA8 rfq3aa8) {
            p156f2.N1vNRFSd.zDWsfFRp(rfq3aa8, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            p156f2.N1vNRFSd.eszJ2B0a(rfq3aa8, (Q2.RFQ3AA8) this.d3penA.get());
            p156f2.N1vNRFSd.eLbhX59K(rfq3aa8, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            p156f2.N1vNRFSd.aXYSYCVY(rfq3aa8, this.eszJ2B0a);
            return rfq3aa8;
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.usecase.messaging.MY3jR c1pvtY() {
            return (com.paytm.android.chat.usecase.messaging.MY3jR) this.yxejkub.get();
        }

        public X9.GU39Hcg ceTXybVl(com.paytm.android.chat.di.modules.MY3jR mY3jR, GU39Hcg gU39Hcg, Lx1jI lx1jI, Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            X9.GU39Hcg.AAnYcst aAnYcstAXYSYCVY = X9.GU39Hcg.aXYSYCVY(3);
            aAnYcstAXYSYCVY.eLbhX59K(VPCSplitDetailVM.class, this.bYzRfh);
            aAnYcstAXYSYCVY.eLbhX59K(VPCSplitPaymentVM.class, this.e0iijGfH);
            aAnYcstAXYSYCVY.eLbhX59K(VPCShareSplit.class, this.xtDvlagA);
            return aAnYcstAXYSYCVY.aXYSYCVY();
        }

        public final void d3penA(com.paytm.android.chat.di.modules.MY3jR mY3jR, GU39Hcg gU39Hcg, Lx1jI lx1jI, Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            this.zDWsfFRp = XbU7b.eszJ2B0a(application);
            X9.N1vNRFSd n1vNRFSdEszJ2B0a = XbU7b.eszJ2B0a(aAnYcst);
            this.ivfTYNl = n1vNRFSdEszJ2B0a;
            this.osx7Pl0E = com.paytm.android.chat.di.modules.XbU7b.eszJ2B0a(mY3jR, this.zDWsfFRp, n1vNRFSdEszJ2B0a);
            this.dUI84 = com.paytm.android.chat.di.modules.HicDZW.eszJ2B0a(gU39Hcg);
            com.paytm.android.chat.di.modules.JQAVH jqavhEszJ2B0a = com.paytm.android.chat.di.modules.JQAVH.eszJ2B0a(gU39Hcg);
            this.oZ7qYn = jqavhEszJ2B0a;
            com.paytm.android.chat.data.repository.datastores.sharedPreference.N1vNRFSd n1vNRFSdEszJ2B0a2 = com.paytm.android.chat.data.repository.datastores.sharedPreference.N1vNRFSd.eszJ2B0a(this.osx7Pl0E, jqavhEszJ2B0a);
            this.rjljd6i = n1vNRFSdEszJ2B0a2;
            JQAVH jqavhAXYSYCVY = X9.LNd998w.aXYSYCVY(n1vNRFSdEszJ2B0a2);
            this.zPJpxWz = jqavhAXYSYCVY;
            this.qLLw0g = X9.LNd998w.aXYSYCVY(p126e3.XbU7b.eszJ2B0a(this.osx7Pl0E, this.ivfTYNl, jqavhAXYSYCVY));
            this.q1ORKN = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.managers.file.LNd998w.eszJ2B0a(this.osx7Pl0E, this.oZ7qYn));
            com.paytm.android.chat.di.modules.LNd998w lNd998wEszJ2B0a = com.paytm.android.chat.di.modules.LNd998w.eszJ2B0a(mY3jR, this.zDWsfFRp);
            this.uTIfLNK0 = lNd998wEszJ2B0a;
            JQAVH jqavhAXYSYCVY2 = X9.LNd998w.aXYSYCVY(Xad7syi.eszJ2B0a(this.ivfTYNl, lNd998wEszJ2B0a, this.oZ7qYn));
            this.uYRSwDm = jqavhAXYSYCVY2;
            JQAVH jqavhAXYSYCVY3 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.messaging.RFQ3AA8.eszJ2B0a(this.ivfTYNl, jqavhAXYSYCVY2));
            this.yxejkub = jqavhAXYSYCVY3;
            JQAVH jqavhAXYSYCVY4 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.network.GU39Hcg.eszJ2B0a(this.osx7Pl0E, this.dUI84, this.qLLw0g, this.q1ORKN, this.uYRSwDm, jqavhAXYSYCVY3));
            this.mTWLV = jqavhAXYSYCVY4;
            this.rJCQt16 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.data.repository.datastores.remote.AAnYcst.eszJ2B0a(jqavhAXYSYCVY4));
            JQAVH jqavhAXYSYCVY5 = X9.LNd998w.aXYSYCVY(O5Z56VT6.eszJ2B0a(lx1jI, this.osx7Pl0E));
            this.jAM6dcNA = jqavhAXYSYCVY5;
            this.rtsRj = X9.LNd998w.aXYSYCVY(SFMiYa.aXYSYCVY(lx1jI, jqavhAXYSYCVY5));
            this.oyaOvpOs = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.di.modules.VVpVRy.aXYSYCVY(lx1jI, this.jAM6dcNA));
            this.n84TFkA9 = X9.LNd998w.aXYSYCVY(JmXmcSi.eszJ2B0a(lx1jI, this.jAM6dcNA));
            this.bsO5Vo = X9.LNd998w.aXYSYCVY(VI3TfJlk.eszJ2B0a(lx1jI, this.jAM6dcNA));
            this.sMxPLer = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.di.modules.Bv3FS.aXYSYCVY(lx1jI, this.jAM6dcNA));
            this.c1pvtY = X9.LNd998w.aXYSYCVY(U080F.eszJ2B0a(lx1jI, this.jAM6dcNA));
            this.eImdmIyv = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.di.modules.NUIvmoc.eszJ2B0a(lx1jI, this.jAM6dcNA));
            this.mK94T = X9.LNd998w.aXYSYCVY(AXWzg4r.eszJ2B0a(lx1jI, this.jAM6dcNA));
            this.eTQUrp = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.di.modules.Gyx10a.eszJ2B0a(lx1jI, this.jAM6dcNA));
            this.nyeBEo = X9.LNd998w.aXYSYCVY(R2.XbU7b.eszJ2B0a(this.osx7Pl0E, this.ivfTYNl));
        }

        @Override // O2.MY3jR
        public void dUI84(APCChat aPCChat) {
            fIz14cTt(aPCChat);
        }

        public final com.paytm.android.chat.adapter.MY3jR dhljW(com.paytm.android.chat.adapter.MY3jR mY3jR) {
            XR9Xco.eszJ2B0a(mY3jR, (Q2.RFQ3AA8) this.d3penA.get());
            XR9Xco.zDWsfFRp(mY3jR, (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zPJpxWz.get());
            XR9Xco.aXYSYCVY(mY3jR, this.eszJ2B0a);
            XR9Xco.eLbhX59K(mY3jR, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            return mY3jR;
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.data.MY3jR eImdmIyv() {
            return (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get();
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.managers.dataprovider.MY3jR eLbhX59K() {
            return (com.paytm.android.chat.managers.dataprovider.MY3jR) this.k1RnCK1W.get();
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.AAnYcst eTQUrp() {
            return this.eszJ2B0a;
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.GU39Hcg egsKh() {
            return (com.paytm.android.chat.GU39Hcg) this.iQPti.get();
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.usecase.channel.HicDZW eszJ2B0a() {
            return (com.paytm.android.chat.usecase.channel.HicDZW) this.pv6OM.get();
        }

        public final void f4bPf(com.paytm.android.chat.di.modules.MY3jR mY3jR, GU39Hcg gU39Hcg, Lx1jI lx1jI, Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            this.wtGiK9b = X9.LNd998w.aXYSYCVY(W7Cnq5.eszJ2B0a(mY3jR));
            this.jdF33N = new X9.RFQ3AA8();
            JQAVH jqavhAXYSYCVY = X9.LNd998w.aXYSYCVY(S2.AAnYcst.eszJ2B0a());
            this.gA0EO = jqavhAXYSYCVY;
            Bv3FS bv3FSEszJ2B0a = Bv3FS.eszJ2B0a(this.wtGiK9b, this.zPJpxWz, this.qLLw0g, this.uYRSwDm, this.ivfTYNl, this.jdF33N, jqavhAXYSYCVY);
            this.fk0tr = bv3FSEszJ2B0a;
            JQAVH jqavhAXYSYCVY2 = com.paytm.android.chat.data.mapper.VVpVRy.aXYSYCVY(bv3FSEszJ2B0a);
            this.z3luKc = jqavhAXYSYCVY2;
            JQAVH jqavhAXYSYCVY3 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.data.repository.datastores.local.RFQ3AA8.eszJ2B0a(this.rtsRj, this.oyaOvpOs, this.n84TFkA9, this.bsO5Vo, this.sMxPLer, this.c1pvtY, this.eImdmIyv, this.mK94T, this.eTQUrp, this.nyeBEo, this.zPJpxWz, jqavhAXYSYCVY2, this.uYRSwDm, this.oZ7qYn, this.dUI84));
            this.egsKh = jqavhAXYSYCVY3;
            X9.RFQ3AA8.eszJ2B0a(this.jdF33N, X9.LNd998w.aXYSYCVY(com.paytm.android.chat.data.repository.N1vNRFSd.eszJ2B0a(this.rJCQt16, jqavhAXYSYCVY3, this.zPJpxWz, this.ivfTYNl, this.yxejkub)));
            this.ceTXybVl = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.contact.RFQ3AA8.eszJ2B0a(this.osx7Pl0E, this.ivfTYNl, this.zPJpxWz));
            this.d3penA = X9.LNd998w.aXYSYCVY(Q2.AAnYcst.eszJ2B0a());
            I1KGSb0S i1KGSb0SEszJ2B0a = I1KGSb0S.eszJ2B0a(this.jdF33N, this.zPJpxWz, this.gA0EO, this.yxejkub);
            this.f4bPf = i1KGSb0SEszJ2B0a;
            JQAVH jqavhAXYSYCVY4 = X9.LNd998w.aXYSYCVY(i1KGSb0SEszJ2B0a);
            this.myMyVU = jqavhAXYSYCVY4;
            this.sgXstV = X9.LNd998w.aXYSYCVY(QLaNltKD.eszJ2B0a(this.jdF33N, this.gA0EO, this.zPJpxWz, this.uYRSwDm, jqavhAXYSYCVY4, this.yxejkub, this.nyeBEo));
            this.ydGaB1bU = X9.LNd998w.aXYSYCVY(GMtmhHQ.eszJ2B0a(this.jdF33N, this.uYRSwDm, this.ivfTYNl, this.yxejkub));
            this.aNB31q = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.channel.VI3TfJlk.eszJ2B0a(this.jdF33N, this.myMyVU, this.yxejkub));
            this.fIz14cTt = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.di.modules.RFQ3AA8.eszJ2B0a(mY3jR));
            this.sVizei = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.managers.connectivity.MY3jR.eszJ2B0a(this.osx7Pl0E));
            X9.N1vNRFSd n1vNRFSdEszJ2B0a = XbU7b.eszJ2B0a(vVpVRy);
            this.m7KrVcu = n1vNRFSdEszJ2B0a;
            com.paytm.android.chat.managers.connectivity.Bv3FS bv3FSEszJ2B0a2 = com.paytm.android.chat.managers.connectivity.Bv3FS.eszJ2B0a(n1vNRFSdEszJ2B0a);
            this.rrOpSI = bv3FSEszJ2B0a2;
            JQAVH jqavhAXYSYCVY5 = X9.LNd998w.aXYSYCVY(bv3FSEszJ2B0a2);
            this.hOK23P5 = jqavhAXYSYCVY5;
            this.yiLiUsMh = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.managers.connectivity.XbU7b.eszJ2B0a(this.jdF33N, this.gA0EO, this.osx7Pl0E, this.nyeBEo, this.uYRSwDm, this.ivfTYNl, this.zPJpxWz, this.sgXstV, this.ydGaB1bU, this.aNB31q, this.oZ7qYn, this.yxejkub, this.fIz14cTt, this.qLLw0g, this.sVizei, jqavhAXYSYCVY5));
            JQAVH jqavhAXYSYCVY6 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.utils.notification.GU39Hcg.eszJ2B0a(this.osx7Pl0E));
            this.gOqrBax = jqavhAXYSYCVY6;
            this.bzHsCEa = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.utils.notification.LNd998w.eszJ2B0a(this.osx7Pl0E, this.yiLiUsMh, this.jdF33N, jqavhAXYSYCVY6, this.gA0EO, this.zPJpxWz, this.uYRSwDm, this.ivfTYNl, this.nyeBEo, this.q1ORKN, this.qLLw0g, this.yxejkub, this.dUI84));
            JQAVH jqavhAXYSYCVY7 = X9.LNd998w.aXYSYCVY(p097d3.RFQ3AA8.eszJ2B0a(this.ivfTYNl, this.uYRSwDm, this.zPJpxWz, this.osx7Pl0E));
            this.jNLC3lHE = jqavhAXYSYCVY7;
            this.kOOHmYh = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.eventflux.XbU7b.eszJ2B0a(this.ivfTYNl, this.uYRSwDm, this.nyeBEo, this.jdF33N, this.qLLw0g, this.zPJpxWz, jqavhAXYSYCVY7, this.oZ7qYn, this.osx7Pl0E));
            this.wZvYQ = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.eventflux.RFQ3AA8.eszJ2B0a(this.nyeBEo, this.ivfTYNl, this.uYRSwDm, this.osx7Pl0E, this.jNLC3lHE, this.oZ7qYn, this.jdF33N, this.zPJpxWz));
        }

        public final APCChat fIz14cTt(APCChat aPCChat) {
            N1vNRFSd.zDWsfFRp(aPCChat, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(aPCChat, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(aPCChat, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(aPCChat, this.eszJ2B0a);
            Kuh1mAB7.qLLw0g(aPCChat, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            Kuh1mAB7.ivfTYNl(aPCChat, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            Kuh1mAB7.aXYSYCVY(aPCChat, (R2.N1vNRFSd) this.nyeBEo.get());
            Kuh1mAB7.rjljd6i(aPCChat, (S2.MY3jR) this.gA0EO.get());
            Kuh1mAB7.zPJpxWz(aPCChat, (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zPJpxWz.get());
            Kuh1mAB7.osx7Pl0E(aPCChat, (com.paytm.android.chat.GU39Hcg) this.iQPti.get());
            Kuh1mAB7.eszJ2B0a(aPCChat, (Q2.RFQ3AA8) this.d3penA.get());
            Kuh1mAB7.dUI84(aPCChat, (com.paytm.android.chat.utils.notification.RFQ3AA8) this.bzHsCEa.get());
            Kuh1mAB7.eLbhX59K(aPCChat, (com.paytm.android.chat.usecase.prefetch.MY3jR) this.zlPyDfl.get());
            Kuh1mAB7.zDWsfFRp(aPCChat, (com.paytm.android.chat.managers.messaging.RFQ3AA8) this.baBvqf.get());
            Kuh1mAB7.oZ7qYn(aPCChat, gbFHS2());
            return aPCChat;
        }

        @Override // O2.MY3jR
        public void fk0tr(ChatSearchActivity chatSearchActivity) {
            jNLC3lHE(chatSearchActivity);
        }

        @Override // O2.MY3jR
        public UvR31Td gA0EO() {
            return (UvR31Td) this.sgXstV.get();
        }

        public final APCSplitPaymentActivity gOqrBax(APCSplitPaymentActivity aPCSplitPaymentActivity) {
            N1vNRFSd.zDWsfFRp(aPCSplitPaymentActivity, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(aPCSplitPaymentActivity, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(aPCSplitPaymentActivity, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(aPCSplitPaymentActivity, this.eszJ2B0a);
            ZnYtB8l.ivfTYNl(aPCSplitPaymentActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            ZnYtB8l.eLbhX59K(aPCSplitPaymentActivity, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            ZnYtB8l.zDWsfFRp(aPCSplitPaymentActivity, (com.paytm.android.chat.GU39Hcg) this.iQPti.get());
            ZnYtB8l.osx7Pl0E(aPCSplitPaymentActivity, (LNd998w) this.qLLw0g.get());
            ZnYtB8l.eszJ2B0a(aPCSplitPaymentActivity, (Q2.RFQ3AA8) this.d3penA.get());
            ZnYtB8l.aXYSYCVY(aPCSplitPaymentActivity, (R2.N1vNRFSd) this.nyeBEo.get());
            return aPCSplitPaymentActivity;
        }

        public com.paytm.android.chat.usecase.U080F gbFHS2() {
            return new com.paytm.android.chat.usecase.U080F((com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zPJpxWz.get(), (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get(), com.paytm.android.chat.di.modules.JQAVH.eLbhX59K(this.aXYSYCVY));
        }

        @Override // O2.MY3jR
        public Q2.RFQ3AA8 getAccessibilityManager() {
            return (Q2.RFQ3AA8) this.d3penA.get();
        }

        public final APCShareSplit hOK23P5(APCShareSplit aPCShareSplit) {
            N1vNRFSd.zDWsfFRp(aPCShareSplit, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(aPCShareSplit, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(aPCShareSplit, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(aPCShareSplit, this.eszJ2B0a);
            HUwff.aXYSYCVY(aPCShareSplit, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            HUwff.eszJ2B0a(aPCShareSplit, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            return aPCShareSplit;
        }

        public final GroupChannelActivity htsFy(GroupChannelActivity groupChannelActivity) {
            com.paytm.android.chat.activity.EzDLb.eLbhX59K(groupChannelActivity, (com.paytm.android.chat.data.repository.RFQ3AA8) this.jdF33N.get());
            com.paytm.android.chat.activity.EzDLb.ivfTYNl(groupChannelActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            com.paytm.android.chat.activity.EzDLb.eszJ2B0a(groupChannelActivity, (com.paytm.android.chat.managers.connectivity.LNd998w) this.yiLiUsMh.get());
            com.paytm.android.chat.activity.EzDLb.aXYSYCVY(groupChannelActivity, (com.paytm.android.chat.utils.notification.RFQ3AA8) this.bzHsCEa.get());
            com.paytm.android.chat.activity.EzDLb.zDWsfFRp(groupChannelActivity, (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zPJpxWz.get());
            return groupChannelActivity;
        }

        @Override // O2.MY3jR
        public void ivfTYNl(p156f2.SFMiYa sFMiYa) {
            oqgjooY(sFMiYa);
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.utils.notification.RFQ3AA8 jAM6dcNA() {
            return (com.paytm.android.chat.utils.notification.RFQ3AA8) this.bzHsCEa.get();
        }

        public final ChatSearchActivity jNLC3lHE(ChatSearchActivity chatSearchActivity) {
            N1vNRFSd.zDWsfFRp(chatSearchActivity, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(chatSearchActivity, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(chatSearchActivity, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(chatSearchActivity, this.eszJ2B0a);
            FOuNY.osx7Pl0E(chatSearchActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            FOuNY.aXYSYCVY(chatSearchActivity, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            FOuNY.eszJ2B0a(chatSearchActivity, (R2.N1vNRFSd) this.nyeBEo.get());
            FOuNY.zDWsfFRp(chatSearchActivity, (S2.MY3jR) this.gA0EO.get());
            FOuNY.ivfTYNl(chatSearchActivity, (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zPJpxWz.get());
            FOuNY.eLbhX59K(chatSearchActivity, (com.paytm.android.chat.GU39Hcg) this.iQPti.get());
            return chatSearchActivity;
        }

        @Override // O2.MY3jR
        public void jdF33N(APCContactsSelectionActivity aPCContactsSelectionActivity) {
            sVizei(aPCContactsSelectionActivity);
        }

        public final ChatSearchSendContactsActivity kOOHmYh(ChatSearchSendContactsActivity chatSearchSendContactsActivity) {
            Sk4GIh.eLbhX59K(chatSearchSendContactsActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            Sk4GIh.aXYSYCVY(chatSearchSendContactsActivity, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            Sk4GIh.eszJ2B0a(chatSearchSendContactsActivity, (R2.N1vNRFSd) this.nyeBEo.get());
            return chatSearchSendContactsActivity;
        }

        public final APCFullScreenSharedFilesActivity m7KrVcu(APCFullScreenSharedFilesActivity aPCFullScreenSharedFilesActivity) {
            N1vNRFSd.zDWsfFRp(aPCFullScreenSharedFilesActivity, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(aPCFullScreenSharedFilesActivity, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(aPCFullScreenSharedFilesActivity, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(aPCFullScreenSharedFilesActivity, this.eszJ2B0a);
            VX4rr.eLbhX59K(aPCFullScreenSharedFilesActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            VX4rr.eszJ2B0a(aPCFullScreenSharedFilesActivity, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            VX4rr.aXYSYCVY(aPCFullScreenSharedFilesActivity, (com.paytm.android.chat.GU39Hcg) this.iQPti.get());
            return aPCFullScreenSharedFilesActivity;
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mK94T() {
            return (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zPJpxWz.get();
        }

        @Override // O2.MY3jR
        public void mTWLV(ChatSelectContactsSendActivity chatSelectContactsSendActivity) {
            wZvYQ(chatSelectContactsSendActivity);
        }

        public final void myMyVU(com.paytm.android.chat.di.modules.MY3jR mY3jR, GU39Hcg gU39Hcg, Lx1jI lx1jI, Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            JQAVH jqavhAXYSYCVY = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.di.modules.AAnYcst.eszJ2B0a(mY3jR, this.jdF33N));
            this.akPTh9t = jqavhAXYSYCVY;
            this.oqgjooY = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.connectivity.AAnYcst.eszJ2B0a(this.osx7Pl0E, this.jdF33N, this.bzHsCEa, this.zPJpxWz, this.kOOHmYh, this.wZvYQ, this.qLLw0g, this.uYRSwDm, jqavhAXYSYCVY, this.ivfTYNl, this.yxejkub, this.fIz14cTt, this.dUI84));
            com.paytm.android.chat.managers.channel.LNd998w lNd998wEszJ2B0a = com.paytm.android.chat.managers.channel.LNd998w.eszJ2B0a(this.jdF33N, this.gA0EO, this.yiLiUsMh, this.dUI84, this.oZ7qYn, this.ivfTYNl, this.zPJpxWz);
            this.htsFy = lNd998wEszJ2B0a;
            this.dhljW = X9.LNd998w.aXYSYCVY(lNd998wEszJ2B0a);
            com.paytm.android.chat.managers.messaging.AAnYcst aAnYcstEszJ2B0a = com.paytm.android.chat.managers.messaging.AAnYcst.eszJ2B0a(this.jdF33N, this.dUI84);
            this.pXVfQS = aAnYcstEszJ2B0a;
            JQAVH jqavhAXYSYCVY2 = X9.LNd998w.aXYSYCVY(aAnYcstEszJ2B0a);
            this.baBvqf = jqavhAXYSYCVY2;
            this.zlPyDfl = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.prefetch.RFQ3AA8.eszJ2B0a(this.dhljW, jqavhAXYSYCVY2, this.yxejkub, this.dUI84));
            this.oFBLnx7 = X9.LNd998w.aXYSYCVY(BgOcqi.eszJ2B0a(this.yiLiUsMh, this.jdF33N, this.zPJpxWz, this.yxejkub, this.oZ7qYn));
            this.gbFHS2 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.mapper.RFQ3AA8.eszJ2B0a(this.jdF33N, this.oZ7qYn));
            this.supclA = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.W7Cnq5.eszJ2B0a(this.osx7Pl0E, this.uYRSwDm, this.zPJpxWz, this.ivfTYNl, this.qLLw0g, this.nyeBEo, this.oZ7qYn));
            com.paytm.android.chat.usecase.channel.GU39Hcg gU39HcgEszJ2B0a = com.paytm.android.chat.usecase.channel.GU39Hcg.eszJ2B0a(this.jdF33N, this.uYRSwDm, this.zPJpxWz);
            this.cn2fu = gU39HcgEszJ2B0a;
            this.qCP0O = X9.LNd998w.aXYSYCVY(gU39HcgEszJ2B0a);
            this.e13FQ6 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.messaging.Bv3FS.eszJ2B0a(this.jdF33N));
            com.paytm.android.chat.usecase.messaging.XbU7b xbU7bEszJ2B0a = com.paytm.android.chat.usecase.messaging.XbU7b.eszJ2B0a(this.jdF33N, this.uYRSwDm);
            this.ajI4U = xbU7bEszJ2B0a;
            JQAVH jqavhAXYSYCVY3 = X9.LNd998w.aXYSYCVY(xbU7bEszJ2B0a);
            this.yRhi0ouT = jqavhAXYSYCVY3;
            this.iQPti = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.Lx1jI.eszJ2B0a(this.gA0EO, this.jdF33N, this.oqgjooY, this.nyeBEo, this.zlPyDfl, this.oFBLnx7, this.gbFHS2, this.supclA, this.qCP0O, this.zPJpxWz, this.e13FQ6, this.ivfTYNl, this.yxejkub, this.uYRSwDm, jqavhAXYSYCVY3, this.dUI84, this.oZ7qYn));
            this.rCZ0V = com.paytm.android.chat.di.modules.N1vNRFSd.eszJ2B0a(mY3jR);
            com.paytm.android.chat.work.AAnYcst aAnYcstEszJ2B0a2 = com.paytm.android.chat.work.AAnYcst.eszJ2B0a(this.jdF33N, this.zPJpxWz, this.ceTXybVl);
            this.pGHyP = aAnYcstEszJ2B0a2;
            JQAVH jqavhAXYSYCVY4 = com.paytm.android.chat.work.RFQ3AA8.aXYSYCVY(aAnYcstEszJ2B0a2);
            this.zgyCN88q = jqavhAXYSYCVY4;
            this.ax4dV = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.managers.syncing.AAnYcst.eszJ2B0a(this.jdF33N, this.yiLiUsMh, this.rCZ0V, this.ceTXybVl, jqavhAXYSYCVY4, this.uYRSwDm, this.yRhi0ouT, this.q1ORKN, this.gA0EO, this.yxejkub, this.oZ7qYn));
            JQAVH jqavhAXYSYCVY5 = X9.LNd998w.aXYSYCVY(Jg4Z0Io9.eszJ2B0a(this.yxejkub, this.zPJpxWz, this.egsKh, this.uYRSwDm, this.oZ7qYn));
            this.asrpyB = jqavhAXYSYCVY5;
            this.k1RnCK1W = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.managers.dataprovider.AAnYcst.eszJ2B0a(this.jdF33N, this.yiLiUsMh, this.sgXstV, this.bzHsCEa, this.uYRSwDm, this.kOOHmYh, this.qLLw0g, this.gA0EO, this.ax4dV, this.zPJpxWz, this.jNLC3lHE, this.qCP0O, jqavhAXYSYCVY5, this.oZ7qYn));
            JQAVH jqavhAXYSYCVY6 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.data.DuA2vx.eszJ2B0a(this.jdF33N, this.yiLiUsMh, this.sgXstV, this.zPJpxWz, this.uYRSwDm, this.ax4dV, this.ydGaB1bU, this.yxejkub, this.dUI84));
            this.pIeOLUO0 = jqavhAXYSYCVY6;
            this.cNOKsX = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.XbU7b.eszJ2B0a(this.jdF33N, this.ax4dV, this.yiLiUsMh, this.gA0EO, this.ceTXybVl, this.zPJpxWz, this.bzHsCEa, jqavhAXYSYCVY6, this.q1ORKN, this.ivfTYNl, this.oZ7qYn));
            this.u4hrVG5i = com.paytm.android.chat.usecase.groups.HicDZW.eszJ2B0a(this.jdF33N);
        }

        @Override // O2.MY3jR
        public void n84TFkA9(APCProfile aPCProfile) {
            rrOpSI(aPCProfile);
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.data.repository.RFQ3AA8 nyeBEo() {
            return (com.paytm.android.chat.data.repository.RFQ3AA8) this.jdF33N.get();
        }

        public X9.GU39Hcg oFBLnx7(com.paytm.android.chat.di.modules.MY3jR mY3jR, GU39Hcg gU39Hcg, Lx1jI lx1jI, Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            X9.GU39Hcg.AAnYcst aAnYcstAXYSYCVY = X9.GU39Hcg.aXYSYCVY(6);
            aAnYcstAXYSYCVY.eLbhX59K(VPCChatHome.class, this.gGesuy64);
            aAnYcstAXYSYCVY.eLbhX59K(VPCFullScreenVM.class, this.jwHWK);
            aAnYcstAXYSYCVY.eLbhX59K(VPCContactsSearchVM.class, this.r5PETn);
            aAnYcstAXYSYCVY.eLbhX59K(VPCContactSelectionVM.class, this.pfHToxF);
            aAnYcstAXYSYCVY.eLbhX59K(VPCChat.class, this.jQ1un5PA);
            aAnYcstAXYSYCVY.eLbhX59K(VPCProfile.class, this.ixFdeR);
            return aAnYcstAXYSYCVY.aXYSYCVY();
        }

        @Override // O2.MY3jR
        public void oZ7qYn(p156f2.RFQ3AA8 rfq3aa8) {
            bzHsCEa(rfq3aa8);
        }

        public final p156f2.SFMiYa oqgjooY(p156f2.SFMiYa sFMiYa) {
            p156f2.O5Z56VT6.eszJ2B0a(sFMiYa, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            return sFMiYa;
        }

        @Override // O2.MY3jR
        public R2.N1vNRFSd osx7Pl0E() {
            return (R2.N1vNRFSd) this.nyeBEo.get();
        }

        @Override // O2.MY3jR
        public void oyaOvpOs(GroupChannelActivity groupChannelActivity) {
            htsFy(groupChannelActivity);
        }

        public final PayButtonView pXVfQS(PayButtonView payButtonView) {
            p372m3.HicDZW.aXYSYCVY(payButtonView, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            p372m3.HicDZW.eszJ2B0a(payButtonView, this.eszJ2B0a);
            return payButtonView;
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.RFQ3AA8 q1ORKN() {
            return (com.paytm.android.chat.RFQ3AA8) this.pIeOLUO0.get();
        }

        @Override // O2.MY3jR
        public void qLLw0g(APCShareSplit aPCShareSplit) {
            hOK23P5(aPCShareSplit);
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.N1vNRFSd rJCQt16() {
            return (com.paytm.android.chat.N1vNRFSd) this.cNOKsX.get();
        }

        @Override // O2.MY3jR
        public void rjljd6i(APCSplitDetailActivity aPCSplitDetailActivity) {
            yiLiUsMh(aPCSplitDetailActivity);
        }

        public final APCProfile rrOpSI(APCProfile aPCProfile) {
            N1vNRFSd.zDWsfFRp(aPCProfile, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(aPCProfile, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(aPCProfile, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(aPCProfile, this.eszJ2B0a);
            OhhnIqrf.zDWsfFRp(aPCProfile, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            OhhnIqrf.aXYSYCVY(aPCProfile, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            OhhnIqrf.eszJ2B0a(aPCProfile, (R2.N1vNRFSd) this.nyeBEo.get());
            OhhnIqrf.eLbhX59K(aPCProfile, (com.paytm.android.chat.GU39Hcg) this.iQPti.get());
            OhhnIqrf.ivfTYNl(aPCProfile, (LNd998w) this.qLLw0g.get());
            return aPCProfile;
        }

        @Override // O2.MY3jR
        public void rtsRj(com.paytm.android.chat.adapter.MY3jR mY3jR) {
            dhljW(mY3jR);
        }

        @Override // O2.MY3jR
        public void sMxPLer(ChatSearchSendContactsActivity chatSearchSendContactsActivity) {
            kOOHmYh(chatSearchSendContactsActivity);
        }

        public final APCContactsSelectionActivity sVizei(APCContactsSelectionActivity aPCContactsSelectionActivity) {
            N1vNRFSd.zDWsfFRp(aPCContactsSelectionActivity, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(aPCContactsSelectionActivity, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(aPCContactsSelectionActivity, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(aPCContactsSelectionActivity, this.eszJ2B0a);
            ItX6BnZf.zDWsfFRp(aPCContactsSelectionActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            ItX6BnZf.aXYSYCVY(aPCContactsSelectionActivity, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            ItX6BnZf.eszJ2B0a(aPCContactsSelectionActivity, (R2.N1vNRFSd) this.nyeBEo.get());
            ItX6BnZf.eLbhX59K(aPCContactsSelectionActivity, (com.paytm.android.chat.GU39Hcg) this.iQPti.get());
            return aPCContactsSelectionActivity;
        }

        public final void sgXstV(com.paytm.android.chat.di.modules.MY3jR mY3jR, GU39Hcg gU39Hcg, Lx1jI lx1jI, Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            this.aB0u11 = X9.LNd998w.aXYSYCVY(this.u4hrVG5i);
            com.paytm.android.chat.usecase.channel.Lx1jI lx1jIEszJ2B0a = com.paytm.android.chat.usecase.channel.Lx1jI.eszJ2B0a(this.zPJpxWz, this.qLLw0g);
            this.sgCXktTD = lx1jIEszJ2B0a;
            this.pv6OM = X9.LNd998w.aXYSYCVY(lx1jIEszJ2B0a);
            this.nZaGFW = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.RFQ3AA8.eszJ2B0a(this.jdF33N));
            com.paytm.android.chat.usecase.groups.VI3TfJlk vI3TfJlkEszJ2B0a = com.paytm.android.chat.usecase.groups.VI3TfJlk.eszJ2B0a(this.jdF33N);
            this.rE2D9ww = vI3TfJlkEszJ2B0a;
            JQAVH jqavhAXYSYCVY = X9.LNd998w.aXYSYCVY(vI3TfJlkEszJ2B0a);
            this.oG3PNj = jqavhAXYSYCVY;
            this.gGesuy64 = AjKBk.eszJ2B0a(this.jdF33N, this.ax4dV, this.yiLiUsMh, this.nyeBEo, this.uYRSwDm, this.q1ORKN, this.sgXstV, this.gA0EO, this.ydGaB1bU, this.qLLw0g, this.nZaGFW, jqavhAXYSYCVY, this.zPJpxWz, this.yxejkub, this.dUI84, this.oZ7qYn, this.ivfTYNl);
            this.jwHWK = FtzTzIH2.eszJ2B0a(this.jdF33N, this.ivfTYNl);
            this.r5PETn = IvVqPzQ.eszJ2B0a(this.ceTXybVl, this.ivfTYNl, this.dUI84);
            this.pfHToxF = ZIAa4n.eszJ2B0a(this.jdF33N, this.ceTXybVl, this.uYRSwDm, this.ivfTYNl, this.oZ7qYn, this.nyeBEo);
            com.paytm.android.chat.data.paging.AAnYcst aAnYcstEszJ2B0a = com.paytm.android.chat.data.paging.AAnYcst.eszJ2B0a(this.jdF33N);
            this.o2Yc6s8 = aAnYcstEszJ2B0a;
            this.cSo0B = com.paytm.android.chat.data.paging.RFQ3AA8.aXYSYCVY(aAnYcstEszJ2B0a);
            this.bJd1xA = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.O5Z56VT6.eszJ2B0a(this.jdF33N, this.qLLw0g, this.zPJpxWz, this.oZ7qYn));
            this.oZuW0 = com.paytm.android.chat.usecase.moneytransfer.RFQ3AA8.eszJ2B0a(this.ivfTYNl);
            this.rD35B = com.paytm.android.chat.usecase.moneytransfer.XbU7b.eszJ2B0a(this.ivfTYNl);
            com.paytm.android.chat.usecase.moneytransfer.NUIvmoc nUIvmocEszJ2B0a = com.paytm.android.chat.usecase.moneytransfer.NUIvmoc.eszJ2B0a(this.ivfTYNl, this.nyeBEo);
            this.pwNLHN6 = nUIvmocEszJ2B0a;
            this.h50zL1N = com.paytm.android.chat.usecase.moneytransfer.Bv3FS.eszJ2B0a(this.oZuW0, this.rD35B, nUIvmocEszJ2B0a, this.ivfTYNl);
            this.xAepMXB = com.paytm.android.chat.usecase.moneytransfer.U080F.eszJ2B0a(this.jdF33N);
            p097d3.XbU7b xbU7bEszJ2B0a = p097d3.XbU7b.eszJ2B0a(this.osx7Pl0E, this.nyeBEo, this.ivfTYNl);
            this.tV9jQB5 = xbU7bEszJ2B0a;
            this.sxIF4R1 = X9.LNd998w.aXYSYCVY(xbU7bEszJ2B0a);
            this.hFmLjv = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.channel.N1vNRFSd.eszJ2B0a(this.jdF33N, this.zPJpxWz));
            com.paytm.android.chat.usecase.messaging.HicDZW hicDZWEszJ2B0a = com.paytm.android.chat.usecase.messaging.HicDZW.eszJ2B0a(this.jdF33N);
            this.elpzZmY = hicDZWEszJ2B0a;
            JQAVH jqavhAXYSYCVY2 = X9.LNd998w.aXYSYCVY(hicDZWEszJ2B0a);
            this.rxiMtKDl = jqavhAXYSYCVY2;
            this.jQ1un5PA = Wg91SLQ.eszJ2B0a(this.jdF33N, this.ax4dV, this.yiLiUsMh, this.z3luKc, this.cSo0B, this.qLLw0g, this.gA0EO, this.uYRSwDm, this.bJd1xA, this.h50zL1N, this.xAepMXB, this.nyeBEo, this.sxIF4R1, this.baBvqf, this.zPJpxWz, this.zlPyDfl, this.yxejkub, this.dUI84, this.oZ7qYn, this.ivfTYNl, this.ydGaB1bU, this.hFmLjv, this.q1ORKN, this.yRhi0ouT, jqavhAXYSYCVY2, this.supclA);
            this.k85yoboL = com.paytm.android.chat.usecase.groups.Bv3FS.eszJ2B0a(this.nZaGFW, this.ivfTYNl, this.uYRSwDm, this.zPJpxWz);
        }

        @Override // O2.MY3jR
        public LNd998w uTIfLNK0() {
            return (LNd998w) this.qLLw0g.get();
        }

        @Override // O2.MY3jR
        public com.paytm.android.chat.managers.connectivity.JQAVH uYRSwDm() {
            return (com.paytm.android.chat.managers.connectivity.JQAVH) this.hOK23P5.get();
        }

        public final ChatSelectContactsSendActivity wZvYQ(ChatSelectContactsSendActivity chatSelectContactsSendActivity) {
            ArqY6z.aXYSYCVY(chatSelectContactsSendActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            ArqY6z.eszJ2B0a(chatSelectContactsSendActivity, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            return chatSelectContactsSendActivity;
        }

        @Override // O2.MY3jR
        public void wtGiK9b(APCFullScreenSharedFilesActivity aPCFullScreenSharedFilesActivity) {
            m7KrVcu(aPCFullScreenSharedFilesActivity);
        }

        public final void ydGaB1bU(com.paytm.android.chat.di.modules.MY3jR mY3jR, GU39Hcg gU39Hcg, Lx1jI lx1jI, Application application, com.paytm.android.chat.AAnYcst aAnYcst, VVpVRy vVpVRy) {
            JQAVH jqavhAXYSYCVY = X9.LNd998w.aXYSYCVY(this.k85yoboL);
            this.pjLCAo = jqavhAXYSYCVY;
            this.ixFdeR = QeEV5ji.eszJ2B0a(this.ivfTYNl, this.gA0EO, this.jdF33N, this.yiLiUsMh, this.ax4dV, this.ydGaB1bU, this.bJd1xA, this.h50zL1N, this.xAepMXB, this.nyeBEo, this.sxIF4R1, this.uYRSwDm, this.qLLw0g, this.ceTXybVl, this.zPJpxWz, this.nZaGFW, jqavhAXYSYCVY, this.yxejkub, this.oZ7qYn, this.dUI84);
            X9.GU39Hcg gU39HcgOFBLnx7 = oFBLnx7(mY3jR, gU39Hcg, lx1jI, application, aAnYcst, vVpVRy);
            this.yeAakhkZ = gU39HcgOFBLnx7;
            this.nCkWf = X9.LNd998w.aXYSYCVY(p434o3.W7Cnq5.eszJ2B0a(gU39HcgOFBLnx7));
            JQAVH jqavhAXYSYCVY2 = X9.LNd998w.aXYSYCVY(com.paytm.android.chat.usecase.splits.AAnYcst.eszJ2B0a(this.zPJpxWz, this.qLLw0g, this.jdF33N, this.dUI84));
            this.wzitIAJ8 = jqavhAXYSYCVY2;
            EzDLb ezDLbEszJ2B0a = EzDLb.eszJ2B0a(this.jdF33N, this.sxIF4R1, this.ax4dV, this.bJd1xA, this.h50zL1N, this.xAepMXB, this.nyeBEo, jqavhAXYSYCVY2, this.yiLiUsMh, this.zPJpxWz, this.dUI84, this.ivfTYNl);
            this.g6RGH0 = ezDLbEszJ2B0a;
            this.bYzRfh = I8loLBkM.eLbhX59K(ezDLbEszJ2B0a);
            S9Hj6Bxi s9Hj6BxiEszJ2B0a = S9Hj6Bxi.eszJ2B0a(this.jdF33N, this.zPJpxWz, this.qLLw0g, this.ivfTYNl);
            this.fDw2PHn = s9Hj6BxiEszJ2B0a;
            this.e0iijGfH = KeEzd6Yp.eLbhX59K(s9Hj6BxiEszJ2B0a);
            DuA2vx duA2vxEszJ2B0a = DuA2vx.eszJ2B0a(this.jdF33N, this.oZ7qYn, this.dUI84, this.wzitIAJ8, this.qLLw0g, this.nyeBEo, this.ivfTYNl);
            this.fJF5ikJ = duA2vxEszJ2B0a;
            this.xtDvlagA = com.paytm.android.chat.viewmodels.ArqY6z.eLbhX59K(duA2vxEszJ2B0a);
            X9.GU39Hcg gU39HcgCeTXybVl = ceTXybVl(mY3jR, gU39Hcg, lx1jI, application, aAnYcst, vVpVRy);
            this.kuaYnerb = gU39HcgCeTXybVl;
            this.k3b39g5 = X9.LNd998w.aXYSYCVY(p434o3.LNd998w.eszJ2B0a(gU39HcgCeTXybVl));
        }

        public final APCSplitDetailActivity yiLiUsMh(APCSplitDetailActivity aPCSplitDetailActivity) {
            N1vNRFSd.zDWsfFRp(aPCSplitDetailActivity, (KpPYc30.RFQ3AA8) this.nCkWf.get());
            N1vNRFSd.eszJ2B0a(aPCSplitDetailActivity, (p434o3.RFQ3AA8) this.k3b39g5.get());
            N1vNRFSd.eLbhX59K(aPCSplitDetailActivity, (com.paytm.android.chat.data.MY3jR) this.uYRSwDm.get());
            N1vNRFSd.aXYSYCVY(aPCSplitDetailActivity, this.eszJ2B0a);
            QChIE25g.aXYSYCVY(aPCSplitDetailActivity, (com.paytm.android.chat.contact.GU39Hcg) this.ceTXybVl.get());
            QChIE25g.eszJ2B0a(aPCSplitDetailActivity, (R2.N1vNRFSd) this.nyeBEo.get());
            QChIE25g.zDWsfFRp(aPCSplitDetailActivity, (S2.MY3jR) this.gA0EO.get());
            QChIE25g.eLbhX59K(aPCSplitDetailActivity, (com.paytm.android.chat.GU39Hcg) this.iQPti.get());
            QChIE25g.ivfTYNl(aPCSplitDetailActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            return aPCSplitDetailActivity;
        }

        @Override // O2.MY3jR
        public void yxejkub(PayButtonView payButtonView) {
            pXVfQS(payButtonView);
        }

        @Override // O2.MY3jR
        public void z3luKc(APCSplitPaymentActivity aPCSplitPaymentActivity) {
            gOqrBax(aPCSplitPaymentActivity);
        }

        @Override // O2.MY3jR
        public void zDWsfFRp(PaytmChatMainActivity paytmChatMainActivity) {
            baBvqf(paytmChatMainActivity);
        }

        @Override // O2.MY3jR
        public void zPJpxWz(Gyx10a gyx10a) {
            akPTh9t(gyx10a);
        }

        public final SendOrAddContactsActivity zlPyDfl(SendOrAddContactsActivity sendOrAddContactsActivity) {
            LV4CzgpJ.eszJ2B0a(sendOrAddContactsActivity, (com.paytm.android.chat.managers.syncing.MY3jR) this.ax4dV.get());
            return sendOrAddContactsActivity;
        }
    }

    public static O2.MY3jR.InterfaceC0133MY3jR eszJ2B0a() {
        return new C0132AAnYcst();
    }
}
