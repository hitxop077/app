package p249i3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import p217h2.TPlO3;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {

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

    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    public static final N1vNRFSd aXYSYCVY(U080F channel, TPlO3 tPlO3, String str) {
        String vpa;
        Intrinsics.checkNotNullParameter(channel, "channel");
        com.paytm.android.chat.data.MY3jR mY3jREImdmIyv = N2.MY3jR.eszJ2B0a().eImdmIyv();
        RFQ3AA8 rfq3aa8 = zDWsfFRp(channel.fIz14cTt()) ? RFQ3AA8.VPA : RFQ3AA8.CUST_ID;
        String strBsO5Vo = null;
        if (!mY3jREImdmIyv.aXYSYCVY()) {
            N1vNRFSd n1vNRFSdIvfTYNl = ivfTYNl(channel, tPlO3);
            channel.fIz14cTt();
            if (tPlO3 != null) {
                tPlO3.z3luKc();
            }
            if (tPlO3 != null) {
                tPlO3.nyeBEo();
            }
            rjljd6i(tPlO3 != null ? tPlO3.bsO5Vo() : null);
            Objects.toString(rfq3aa8);
            Objects.toString(n1vNRFSdIvfTYNl);
            return n1vNRFSdIvfTYNl;
        }
        boolean z10 = false;
        boolean z11 = tPlO3 != null && tPlO3.z3luKc();
        if (((tPlO3 != null && !tPlO3.nyeBEo()) || (tPlO3 != null && tPlO3.eTQUrp())) && (tPlO3 == null || !tPlO3.z3luKc())) {
            z10 = true;
        }
        RFQ3AA8 rfq3aa9 = RFQ3AA8.VPA;
        if (rfq3aa8 == rfq3aa9) {
            ChatPayeeUser chatPayeeUserQ1ORKN = channel.oG3PNj().q1ORKN(str);
            VpaChatPayeeUser vpaChatPayeeUser = chatPayeeUserQ1ORKN instanceof VpaChatPayeeUser ? (VpaChatPayeeUser) chatPayeeUserQ1ORKN : null;
            if (vpaChatPayeeUser != null) {
                vpa = vpaChatPayeeUser.getVpa();
            } else {
                vpa = null;
            }
        } else {
            vpa = null;
        }
        GU39Hcg gU39HcgEszJ2B0a = rfq3aa8 == rfq3aa9 ? eszJ2B0a(vpa, mY3jREImdmIyv.supclA()) : GU39Hcg.NONE;
        N1vNRFSd n1vNRFSdEszJ2B0a = LNd998w.eszJ2B0a.eszJ2B0a(new W7Cnq5(rfq3aa8, z11, z10, gU39HcgEszJ2B0a));
        channel.fIz14cTt();
        if (vpa != null) {
            strBsO5Vo = vpa;
        } else if (tPlO3 != null) {
            strBsO5Vo = tPlO3.bsO5Vo();
        }
        rjljd6i(strBsO5Vo);
        oZ7qYn(rfq3aa8, gU39HcgEszJ2B0a, z11, z10, n1vNRFSdEszJ2B0a);
        Objects.toString(rfq3aa8);
        Objects.toString(gU39HcgEszJ2B0a);
        Objects.toString(n1vNRFSdEszJ2B0a);
        return n1vNRFSdEszJ2B0a;
    }

    public static final String dUI84(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Vf.MY3jR mY3jRIvfTYNl = Vf.AAnYcst.eszJ2B0a.ivfTYNl(raw);
        String strAXYSYCVY = mY3jRIvfTYNl != null ? mY3jRIvfTYNl.aXYSYCVY() : null;
        if (strAXYSYCVY == null) {
            rjljd6i(raw);
        }
        return strAXYSYCVY == null ? raw : strAXYSYCVY;
    }

    public static /* synthetic */ N1vNRFSd eLbhX59K(U080F u080f, TPlO3 tPlO3, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        return aXYSYCVY(u080f, tPlO3, str);
    }

    public static final GU39Hcg eszJ2B0a(String str, String paytmHandlesCsv) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(paytmHandlesCsv, "paytmHandlesCsv");
        if (str == null || StringsKt.isBlank(str) || !StringsKt.contains$default((CharSequence) str, '@', false, 2, (Object) null)) {
            return GU39Hcg.NONE;
        }
        String lowerCase2 = StringsKt.substringAfterLast$default(str, '@', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) paytmHandlesCsv, new char[]{'|'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            String string = StringsKt.trim((CharSequence) it2.next()).toString();
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                arrayList.add(lowerCase);
            }
        }
        return arrayList.contains(lowerCase2) ? GU39Hcg.PAYTM : GU39Hcg.NON_PAYTM;
    }

    public static final N1vNRFSd ivfTYNl(U080F u080f, TPlO3 tPlO3) {
        if (zDWsfFRp(u080f.fIz14cTt())) {
            return N1vNRFSd.SHOW;
        }
        return ((tPlO3 == null || !tPlO3.z3luKc()) && (tPlO3 == null || tPlO3.nyeBEo()) && !(tPlO3 != null && tPlO3.eTQUrp() && N2.MY3jR.eszJ2B0a().eImdmIyv().bJd1xA())) ? N1vNRFSd.MASKED : N1vNRFSd.SHOW;
    }

    public static final String oZ7qYn(RFQ3AA8 rfq3aa8, GU39Hcg gU39Hcg, boolean z10, boolean z11, N1vNRFSd n1vNRFSd) {
        int i10 = MY3jR.eszJ2B0a[n1vNRFSd.ordinal()];
        if (i10 == 1) {
            RFQ3AA8 rfq3aa9 = RFQ3AA8.CUST_ID;
            if (rfq3aa8 == rfq3aa9 && z10) {
                return "saved-contact";
            }
            return rfq3aa8 == rfq3aa9 ? "user-typed-number" : "paytm-vpa-of-saved-contact";
        }
        if (i10 == 2) {
            return "non-paytm-vpa-of-saved-contact:show-phone-instead";
        }
        if (i10 == 3) {
            return "user-typed-vpa";
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (gU39Hcg == GU39Hcg.NONE && rfq3aa8 == RFQ3AA8.VPA) {
            return "vpa-flavor-unknown:fail-safe";
        }
        if (gU39Hcg != GU39Hcg.PAYTM || z10) {
            return (z10 || z11) ? "fail-safe" : "stranger-or-qr-scan";
        }
        return "paytm-vpa-of-stranger(typed-does-not-exempt)";
    }

    public static final String osx7Pl0E(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (phoneNumber.length() <= 6) {
            return phoneNumber;
        }
        String strRepeat = StringsKt.repeat("X", phoneNumber.length() - 6);
        return StringsKt.take(phoneNumber, 3) + strRepeat + StringsKt.takeLast(phoneNumber, 3);
    }

    public static final String rjljd6i(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return "<none>";
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '@', 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            return "…" + StringsKt.takeLast(str, 4);
        }
        String strSubstring = str.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strTakeLast = StringsKt.takeLast(strSubstring, 4);
        String strSubstring2 = str.substring(iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return "…" + strTakeLast + strSubstring2;
    }

    public static final boolean zDWsfFRp(String str) {
        return Intrinsics.areEqual(str, ChannelCustomType.Types.P2C.VPA) || Intrinsics.areEqual(str, ChannelCustomType.Types.P2C.VPAM);
    }
}
