package net.one97.paytm.passbook.v2.home.ui.cardlist;

import android.content.Context;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ int $addedAccounts;
        final /* synthetic */ Context $context;
        final /* synthetic */ int $totalAccounts;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, int i10, int i11, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$addedAccounts = i10;
            this.$totalAccounts = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$addedAccounts, this.$totalAccounts, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(this.$context, "total_balance_updated", CollectionsKt.arrayListOf(String.valueOf(this.$addedAccounts), String.valueOf(this.$totalAccounts), null, null, "carousel view"));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0288  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x014b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:88:0x015b  */
    /* JADX WARN: Code duplicated, block: B:91:0x017a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    /* JADX WARN: Code duplicated, block: B:96:0x027c  */
    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, final String totalBalance, final int i10, final int i11, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        boolean z11;
        androidx.compose.ui.JQAVH jqavh3;
        Context context;
        boolean z12;
        boolean z13;
        boolean z14;
        Object objSgXstV;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final boolean z15;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(totalBalance, "totalBalance");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1822082645);
        int i15 = i13 & 1;
        if (i15 != 0) {
            i14 = i12 | 6;
            jqavh2 = jqavh;
        } else if ((i12 & 6) == 0) {
            jqavh2 = jqavh;
            i14 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i12;
        } else {
            jqavh2 = jqavh;
            i14 = i12;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(totalBalance) ? 32 : 16;
        }
        if ((i13 & 4) != 0) {
            i14 |= 384;
        } else if ((i12 & 384) == 0) {
            i14 |= sFMiYaMK94T.n84TFkA9(i10) ? 256 : 128;
        }
        if ((i13 & 8) != 0) {
            i14 |= 3072;
        } else if ((i12 & 3072) == 0) {
            i14 |= sFMiYaMK94T.n84TFkA9(i11) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i16 = i13 & 16;
        if (i16 == 0) {
            if ((i12 & 24576) == 0) {
                z11 = z10;
                i14 |= sFMiYaMK94T.rtsRj(z11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i14 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i16 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1822082645, i14, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.BalanceRow (Balance.kt:30)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                sFMiYaMK94T.rJCQt16(1566751062);
                boolean zANB31q = sFMiYaMK94T.aNB31q(context);
                if ((i14 & 896) == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z16 = zANB31q | z12;
                if ((i14 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z16 | z13;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z14 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(context, i10, i11, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                int i17 = (i14 >> 3) & 14;
                CWlPQz9u.dUI84(totalBalance, (Function2) objSgXstV, sFMiYaMK94T, i17);
                androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_16, sFMiYaMK94T, 0), 0.0f, 11, null);
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/account-section-total-balance-label");
                String strELbhX59K = yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.passbook_total_balance, new Object[]{" "}, sFMiYaMK94T, 0);
                int i18 = net.one97.paytm.passbook.Bv3FS.textNeutralModerate;
                HTDmd.aXYSYCVY(strELbhX59K, jqavhEszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i18, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
                int i19 = i17 | 196608 | ((i14 >> 9) & 112);
                boolean z17 = z11;
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                net.one97.paytm.passbook.v2.home.ui.component.LNd998w.zDWsfFRp(totalBalance, z17, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr(), CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i18, sFMiYaMK94T, 0), "net.one97.paytm:id/account-section-total-balance-txt", null, sFMiYaMK94T, i19, 64);
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.passbook_available_accounts, new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-account-count-txt"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i18, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z15 = z17;
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                z15 = z11;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Lx1jI.eLbhX59K(jqavh4, totalBalance, i10, i11, z15, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 24576;
        z11 = z10;
        if ((i14 & 9363) == 9362) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i16 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1822082645, i14, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.BalanceRow (Balance.kt:30)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(1566751062);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(context);
            if ((i14 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z18 = zANB31q2 | z12;
            if ((i14 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z18 | z13;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z14) {
                objSgXstV = new MY3jR(context, i10, i11, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(context, i10, i11, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            int i110 = (i14 >> 3) & 14;
            CWlPQz9u.dUI84(totalBalance, (Function2) objSgXstV, sFMiYaMK94T, i110);
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_16, sFMiYaMK94T, 0), 0.0f, 11, null);
            UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(mY3jR4, "net.one97.paytm:id/account-section-total-balance-label");
            String strELbhX59K2 = yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.passbook_total_balance, new Object[]{" "}, sFMiYaMK94T, 0);
            int i111 = net.one97.paytm.passbook.Bv3FS.textNeutralModerate;
            HTDmd.aXYSYCVY(strELbhX59K2, jqavhEszJ2B0a2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i111, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
            int i112 = i110 | 196608 | ((i14 >> 9) & 112);
            boolean z19 = z11;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            net.one97.paytm.passbook.v2.home.ui.component.LNd998w.zDWsfFRp(totalBalance, z19, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr(), CPitRVD.ivfTYNl(bcXKTU2, mY3jR4, 1.0f, false, 2, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i111, sFMiYaMK94T, 0), "net.one97.paytm:id/account-section-total-balance-txt", null, sFMiYaMK94T, i112, 64);
            HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.passbook_available_accounts, new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-account-count-txt"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i111, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z15 = z19;
            jqavh4 = jqavh6;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i16 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1822082645, i14, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.BalanceRow (Balance.kt:30)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(1566751062);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(context);
            if ((i14 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z110 = zANB31q3 | z12;
            if ((i14 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z110 | z13;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z14) {
                objSgXstV = new MY3jR(context, i10, i11, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(context, i10, i11, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            int i113 = (i14 >> 3) & 14;
            CWlPQz9u.dUI84(totalBalance, (Function2) objSgXstV, sFMiYaMK94T, i113);
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_16, sFMiYaMK94T, 0), 0.0f, 11, null);
            UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(mY3jR6, "net.one97.paytm:id/account-section-total-balance-label");
            String strELbhX59K3 = yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.passbook_total_balance, new Object[]{" "}, sFMiYaMK94T, 0);
            int i114 = net.one97.paytm.passbook.Bv3FS.textNeutralModerate;
            HTDmd.aXYSYCVY(strELbhX59K3, jqavhEszJ2B0a3, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i114, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
            int i115 = i113 | 196608 | ((i14 >> 9) & 112);
            boolean z111 = z11;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            net.one97.paytm.passbook.v2.home.ui.component.LNd998w.zDWsfFRp(totalBalance, z111, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr(), CPitRVD.ivfTYNl(bcXKTU3, mY3jR6, 1.0f, false, 2, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i114, sFMiYaMK94T, 0), "net.one97.paytm:id/account-section-total-balance-txt", null, sFMiYaMK94T, i115, 64);
            HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.passbook_available_accounts, new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-account-count-txt"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i114, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z15 = z111;
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Lx1jI.eLbhX59K(jqavh4, totalBalance, i10, i11, z15, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, String str, int i10, int i11, boolean z10, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        aXYSYCVY(jqavh, str, i10, i11, z10, sFMiYa, FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }
}
