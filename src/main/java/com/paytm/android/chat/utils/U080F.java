package com.paytm.android.chat.utils;

import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.view.PayButtonView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p217h2.ChannelPayStatusFilter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class U080F {
    public static final String aXYSYCVY(p672w2.U080F channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        ChannelMetaData channelMetaDataPXVfQS = channel.pXVfQS();
        if (channelMetaDataPXVfQS != null) {
            return channelMetaDataPXVfQS.getChannelPayStatus();
        }
        return null;
    }

    public static final String dUI84(p672w2.U080F channel, com.paytm.android.chat.bean.jsonbean.U080F u080f) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        com.paytm.android.chat.data.MY3jR mY3jREImdmIyv = N2.MY3jR.eszJ2B0a().eImdmIyv();
        ChannelPayStatusFilter channelPayStatusFilterR5PETn = mY3jREImdmIyv.r5PETn();
        Map mapJNLC3lHE = mY3jREImdmIyv.jNLC3lHE();
        if (!channelPayStatusFilterR5PETn.getEnableNewPayLogic() || mapJNLC3lHE.isEmpty()) {
            return osx7Pl0E(u080f);
        }
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("0", eLbhX59K(u080f)), TuplesKt.to("1", aXYSYCVY(channel)), TuplesKt.to("2", zDWsfFRp(channel)), TuplesKt.to("3", osx7Pl0E(u080f)));
        List list = (List) mapJNLC3lHE.get(mapJNLC3lHE.containsKey(channel.fIz14cTt()) ? channel.fIz14cTt() : "default");
        if (list == null) {
            return null;
        }
        Iterator it2 = list.iterator();
        String str = null;
        while (it2.hasNext() && ((str = (String) mapMapOf.get((String) it2.next())) == null || str.length() == 0)) {
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    public static final String eLbhX59K(com.paytm.android.chat.bean.jsonbean.U080F u080f) {
        HashMap<String, p217h2.SFMiYa> userExtraDataMap;
        p217h2.SFMiYa sFMiYa;
        if (u080f == null || (userExtraDataMap = u080f.getUserExtraDataMap()) == null || (sFMiYa = userExtraDataMap.get("1")) == null) {
            return null;
        }
        return sFMiYa.getMasterPayStatus();
    }

    public static final PayButtonView.Type eszJ2B0a(p672w2.U080F u080f) {
        Map mapJAM6dcNA = N2.MY3jR.eszJ2B0a().eImdmIyv().jAM6dcNA();
        Integer numNyeBEo = u080f.nyeBEo();
        String string = numNyeBEo != null ? numNyeBEo.toString() : null;
        if (string == null) {
            string = "default";
        }
        String str = (String) mapJAM6dcNA.get(string);
        if (str == null) {
            str = (String) mapJAM6dcNA.get("default");
        }
        if (Intrinsics.areEqual(str, "pay")) {
            return PayButtonView.Type.PAY_BUTTON;
        }
        return Intrinsics.areEqual(str, ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EBD) ? PayButtonView.Type.EBD_BUTTON : PayButtonView.Type.PAY_BUTTON;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00af, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.VPA) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b8, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.STORE) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c1, code lost:
    
        if (r0.equals("p2c::merchant") == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00e2, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.VPAM) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00eb, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2P.MERCHANT) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00f4, code lost:
    
        if (r0.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2P.USER) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00fd, code lost:
    
        if (r0.equals("p2p::self") != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0101, code lost:
    
        return com.paytm.android.chat.view.PayButtonView.Type.PAY_BUTTON;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.paytm.android.chat.view.PayButtonView.Type ivfTYNl(p672w2.U080F r5) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.utils.U080F.ivfTYNl(w2.U080F):com.paytm.android.chat.view.PayButtonView$Type");
    }

    public static final boolean oZ7qYn(p672w2.U080F channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        String strFIz14cTt = channel.fIz14cTt();
        if (strFIz14cTt == null) {
            return true;
        }
        int iHashCode = strFIz14cTt.hashCode();
        if (iHashCode == 55966151) {
            return !strFIz14cTt.equals(ChannelCustomType.Types.P2C.VPAM);
        }
        if (iHashCode != 474319559) {
            return (iHashCode == 1941468006 && strFIz14cTt.equals(ChannelCustomType.Types.P2C.VPA)) ? false : true;
        }
        return !strFIz14cTt.equals(ChannelCustomType.Types.P2BK.BANK);
    }

    public static final String osx7Pl0E(com.paytm.android.chat.bean.jsonbean.U080F u080f) {
        HashMap<String, p217h2.SFMiYa> userExtraDataMap;
        p217h2.SFMiYa sFMiYa;
        if (u080f == null || (userExtraDataMap = u080f.getUserExtraDataMap()) == null || (sFMiYa = userExtraDataMap.get("1")) == null) {
            return null;
        }
        return sFMiYa.getPayStatus();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5 A[RETURN] */
    public static final boolean rjljd6i(p672w2.U080F channel, com.paytm.android.chat.bean.jsonbean.U080F u080f) {
        String str;
        HashMap<String, p217h2.SFMiYa> userExtraDataMap;
        p217h2.SFMiYa sFMiYa;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (channel.gGesuy64()) {
            return true;
        }
        String strFIz14cTt = channel.fIz14cTt();
        String replyStatus = null;
        if (!N2.MY3jR.eszJ2B0a().c1pvtY().eszJ2B0a(strFIz14cTt) && x2.RFQ3AA8.MY3jR.eszJ2B0a(channel.oG3PNj(), null, 1, null)) {
            return false;
        }
        if (u080f != null && (userExtraDataMap = u080f.getUserExtraDataMap()) != null && (sFMiYa = userExtraDataMap.get("1")) != null) {
            replyStatus = sFMiYa.getReplyStatus();
        }
        if (replyStatus != null) {
            if (Intrinsics.areEqual(replyStatus, "1")) {
                return true;
            }
            return Intrinsics.areEqual(replyStatus, "0") && Intrinsics.areEqual(strFIz14cTt, "p2c::self_transfer");
        }
        if (strFIz14cTt != null) {
            switch (strFIz14cTt.hashCode()) {
                case -1291487494:
                    if (strFIz14cTt.equals("p2p::self")) {
                        return true;
                    }
                    break;
                case -1291414663:
                    if (strFIz14cTt.equals(ChannelCustomType.Types.P2P.USER)) {
                        return true;
                    }
                    break;
                case -803607946:
                    if (strFIz14cTt.equals(ChannelCustomType.Types.P2P.MERCHANT)) {
                        return true;
                    }
                    break;
                case -396921769:
                    str = "p2c::vertical";
                    strFIz14cTt.equals(str);
                    break;
                case 55966151:
                    if (strFIz14cTt.equals(ChannelCustomType.Types.P2C.VPAM)) {
                        return true;
                    }
                    break;
                case 474319559:
                    if (strFIz14cTt.equals(ChannelCustomType.Types.P2BK.BANK)) {
                        return true;
                    }
                    break;
                case 701327165:
                    if (strFIz14cTt.equals("p2c::self_transfer")) {
                        return true;
                    }
                    break;
                case 1081923241:
                    str = "p2c::merchant";
                    strFIz14cTt.equals(str);
                    break;
                case 1732312992:
                    if (strFIz14cTt.equals(ChannelCustomType.Types.P2C.STORE)) {
                        return true;
                    }
                    break;
                case 1941468006:
                    if (strFIz14cTt.equals(ChannelCustomType.Types.P2C.VPA)) {
                        return true;
                    }
                    break;
            }
        }
        return false;
    }

    public static final String zDWsfFRp(p672w2.U080F channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        MPCMessagePreview mPCMessagePreviewGOqrBax = channel.gOqrBax();
        if (mPCMessagePreviewGOqrBax != null) {
            return mPCMessagePreviewGOqrBax.getMessagePayStatus();
        }
        return null;
    }
}
