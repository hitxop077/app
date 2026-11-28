package p701x2;

import G2.VI3TfJlk;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.bean.RegistrationStatus;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.utils.AppUtilKt;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import p217h2.RFQ3AA8;
import p217h2.TPlO3;
import p249i3.AAnYcst;
import p249i3.N1vNRFSd;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements AAnYcst, RFQ3AA8, N1vNRFSd, XbU7b {
    public final U080F eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.values().length];
            try {
                iArr[N1vNRFSd.SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N1vNRFSd.SHOW_PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N1vNRFSd.SHOW_VPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[N1vNRFSd.MASKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public LNd998w(U080F channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.eszJ2B0a = channel;
    }

    @Override // p701x2.RFQ3AA8
    public boolean aXYSYCVY(String str) {
        TPlO3 tPlO3N84TFkA9;
        VI3TfJlk vI3TfJlkRtsRj;
        if ((str == null && this.eszJ2B0a.gGesuy64()) || (tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy())) == null || (vI3TfJlkRtsRj = tPlO3N84TFkA9.rtsRj()) == null) {
            return false;
        }
        return vI3TfJlkRtsRj.sgCXktTD();
    }

    @Override // p701x2.N1vNRFSd
    public UserType dUI84(String str) {
        UserType userTypeWtGiK9b;
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        return (tPlO3N84TFkA9 == null || (userTypeWtGiK9b = tPlO3N84TFkA9.wtGiK9b()) == null) ? UserType.CUSTOMER : userTypeWtGiK9b;
    }

    @Override // p701x2.N1vNRFSd
    public String eLbhX59K(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.bsO5Vo();
        }
        return null;
    }

    @Override // p701x2.N1vNRFSd
    public VI3TfJlk eszJ2B0a(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.rtsRj();
        }
        return null;
    }

    @Override // p701x2.AAnYcst
    public String ivfTYNl(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.qLLw0g();
        }
        return null;
    }

    @Override // p701x2.AAnYcst
    public String jAM6dcNA(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.eImdmIyv();
        }
        return null;
    }

    @Override // p701x2.AAnYcst
    public String mTWLV(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.c1pvtY();
        }
        return null;
    }

    public TPlO3 n84TFkA9(String str, Map membersData) {
        Intrinsics.checkNotNullParameter(membersData, "membersData");
        if (str != null) {
            return (TPlO3) membersData.get(str);
        }
        if (membersData.size() == 1) {
            return (TPlO3) ((Map.Entry) membersData.entrySet().iterator().next()).getValue();
        }
        return null;
    }

    @Override // p701x2.AAnYcst
    public String oZ7qYn(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.oyaOvpOs();
        }
        return null;
    }

    @Override // p701x2.N1vNRFSd
    public boolean osx7Pl0E(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.z3luKc();
        }
        return false;
    }

    public RFQ3AA8 oyaOvpOs(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.rjljd6i();
        }
        return null;
    }

    @Override // p701x2.XbU7b
    public ChatPayeeUser q1ORKN(String str) {
        VI3TfJlk vI3TfJlkRtsRj;
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 == null || (vI3TfJlkRtsRj = tPlO3N84TFkA9.rtsRj()) == null) {
            return null;
        }
        return vI3TfJlkRtsRj.f4bPf();
    }

    @Override // p701x2.N1vNRFSd
    public RegistrationStatus qLLw0g(String str) {
        RegistrationStatus registrationStatusMK94T;
        List listOFBLnx7;
        if (str == null && this.eszJ2B0a.gGesuy64()) {
            return RegistrationStatus.COMPLETE;
        }
        if (this.eszJ2B0a.aXYSYCVY() == CPCSyncState.UNSYNCED && (listOFBLnx7 = this.eszJ2B0a.oFBLnx7()) != null && listOFBLnx7.size() == 1) {
            return RegistrationStatus.COMPLETE;
        }
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        return (tPlO3N84TFkA9 == null || (registrationStatusMK94T = tPlO3N84TFkA9.mK94T()) == null) ? RegistrationStatus.COMPLETE : registrationStatusMK94T;
    }

    @Override // p701x2.N1vNRFSd
    public TPlO3 rJCQt16(String str) {
        return n84TFkA9(str, this.eszJ2B0a.htsFy());
    }

    @Override // p701x2.AAnYcst
    public String rjljd6i(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.n84TFkA9();
        }
        return null;
    }

    @Override // p701x2.AAnYcst
    public String rtsRj(String str) {
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 != null) {
            return tPlO3N84TFkA9.jdF33N();
        }
        return null;
    }

    @Override // p701x2.RFQ3AA8
    public boolean uTIfLNK0(String str) {
        TPlO3 tPlO3N84TFkA9;
        VI3TfJlk vI3TfJlkRtsRj;
        if ((str == null && this.eszJ2B0a.gGesuy64()) || (tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy())) == null || (vI3TfJlkRtsRj = tPlO3N84TFkA9.rtsRj()) == null) {
            return false;
        }
        return vI3TfJlkRtsRj.rE2D9ww();
    }

    @Override // p701x2.N1vNRFSd
    public String uYRSwDm(String str) {
        VI3TfJlk vI3TfJlkRtsRj;
        TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
        if (tPlO3N84TFkA9 == null || (vI3TfJlkRtsRj = tPlO3N84TFkA9.rtsRj()) == null) {
            return null;
        }
        return vI3TfJlkRtsRj.aXYSYCVY();
    }

    @Override // p701x2.N1vNRFSd
    public boolean yxejkub(String str) {
        return AAnYcst.aXYSYCVY(this.eszJ2B0a, n84TFkA9(str, this.eszJ2B0a.htsFy()), str) == N1vNRFSd.MASKED;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.STORE) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (r0.equals("p2c::merchant") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2BK.BANK) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.VPAM) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        r0 = x2.XbU7b.MY3jR.eszJ2B0a(r5, null, 1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if ((r0 instanceof net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        r2 = r5.eszJ2B0a;
        r2 = x2.LNd998w.MY3jR.eszJ2B0a[p249i3.AAnYcst.aXYSYCVY(r2, n84TFkA9(r6, r2.htsFy()), r6).ordinal()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r2 == 1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r2 == 2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (r2 == 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006e, code lost:
    
        if (r2 != 4) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        return p249i3.AAnYcst.dUI84(((net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser) r0).getVpa());
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        r6 = zPJpxWz(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        if (r6 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008d, code lost:
    
        return ((net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser) r0).getVpa();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        return ((net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser) r0).getVpa();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0097, code lost:
    
        if ((r0 instanceof net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0099, code lost:
    
        r6 = rJCQt16(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
    
        if (r6 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009f, code lost:
    
        r6 = r6.zPJpxWz();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a3, code lost:
    
        if (r6 != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a6, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ad, code lost:
    
        return ((net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser) r0).getBankName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ae, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b5, code lost:
    
        if (r0.equals("p2c::vertical") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00be, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2P.MERCHANT) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c7, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2P.USER) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ce, code lost:
    
        return x2.AAnYcst.MY3jR.aXYSYCVY(r5, null, 1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d5, code lost:
    
        if (r0.equals("p2p::group") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d8, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.VPA) == false) goto L68;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p701x2.AAnYcst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String zDWsfFRp(java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p701x2.LNd998w.zDWsfFRp(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000f  */
    @Override // p701x2.AAnYcst
    public String zPJpxWz(String str) {
        Object objM429constructorimpl;
        String strGA0EO;
        String strQ1ORKN;
        try {
            Result.Companion companion = Result.INSTANCE;
            TPlO3 tPlO3N84TFkA9 = n84TFkA9(str, this.eszJ2B0a.htsFy());
            if (tPlO3N84TFkA9 == null || (strGA0EO = Bv3FS.gA0EO(tPlO3N84TFkA9.bsO5Vo())) == null) {
                strQ1ORKN = null;
            } else {
                String strGA0EO2 = Bv3FS.gA0EO(tPlO3N84TFkA9.oyaOvpOs());
                String strGA0EO3 = Bv3FS.gA0EO(tPlO3N84TFkA9.uTIfLNK0());
                boolean zOFBLnx7 = N2.MY3jR.eszJ2B0a().eImdmIyv().oFBLnx7();
                strQ1ORKN = AppUtilKt.q1ORKN(strGA0EO3, zOFBLnx7, strGA0EO);
                if (strGA0EO2 == null || !(Intrinsics.areEqual(strGA0EO2, strGA0EO) || Intrinsics.areEqual(strGA0EO2, strQ1ORKN) || Bv3FS.mTWLV(strGA0EO2))) {
                    int i10 = MY3jR.eszJ2B0a[AAnYcst.aXYSYCVY(this.eszJ2B0a, tPlO3N84TFkA9, str).ordinal()];
                    if (i10 != 1 && i10 != 2 && i10 != 3) {
                        if (i10 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        strQ1ORKN = N2.MY3jR.eszJ2B0a().eImdmIyv().aXYSYCVY() ? AAnYcst.dUI84(strQ1ORKN) : AppUtilKt.q1ORKN(strGA0EO3, zOFBLnx7, AAnYcst.osx7Pl0E(strGA0EO));
                    }
                } else {
                    strQ1ORKN = null;
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(strQ1ORKN);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }
}
