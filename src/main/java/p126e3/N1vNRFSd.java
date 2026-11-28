package p126e3;

import Yc.W7Cnq5;
import android.content.Context;
import com.paytm.android.chat.AAnYcst;
import com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR;
import com.paytm.android.chat.utils.NUIvmoc;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p217h2.RFQ3AA8;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements LNd998w {
    public final AAnYcst aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final Context eszJ2B0a;

    public N1vNRFSd(Context context, AAnYcst chatCommunicator, MY3jR sharedPrefUtil) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(sharedPrefUtil, "sharedPrefUtil");
        this.eszJ2B0a = context;
        this.aXYSYCVY = chatCommunicator;
        this.eLbhX59K = sharedPrefUtil;
    }

    @Override // p126e3.LNd998w
    public boolean aXYSYCVY() {
        String strGOqrBax;
        return (!Lx1jI.ywA25jds(this.eszJ2B0a) || (strGOqrBax = LNd998w.gOqrBax(this.eszJ2B0a)) == null || StringsKt.isBlank(strGOqrBax)) ? false : true;
    }

    @Override // p126e3.LNd998w
    public String dUI84() {
        return Lx1jI.wsnPLH(this.eszJ2B0a);
    }

    @Override // p126e3.LNd998w
    public RFQ3AA8 eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new RFQ3AA8(W7Cnq5.eLbhX59K(name));
    }

    @Override // p126e3.LNd998w
    public boolean eszJ2B0a() {
        return Lx1jI.eGN7m5(this.eszJ2B0a);
    }

    @Override // p126e3.LNd998w
    public String getString(int i10) {
        String string = this.eszJ2B0a.getResources().getString(i10);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p126e3.LNd998w
    public Object ivfTYNl(String str, Continuation continuation) {
        String strELbhX59K = Lx1jI.eLbhX59K(this.eszJ2B0a, str);
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "addDefaultParamsWithoutSSO(...)");
        return strELbhX59K;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r2.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.STORE) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r2.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.VPAM) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        return getString(com.paytm.android.chat.LksRT6.chat_pinned_subtitle_store_v2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        if (r2.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2P.MERCHANT) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        if (r2.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2P.USER) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005b, code lost:
    
        return getString(com.paytm.android.chat.LksRT6.chat_pinned_subtitle_customer_v2);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p126e3.LNd998w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String mTWLV(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L5c
            int r0 = r2.hashCode()
            switch(r0) {
                case -1291414663: goto L4c;
                case -803607946: goto L43;
                case 55966151: goto L33;
                case 474319559: goto L23;
                case 1732312992: goto L1a;
                case 1941468006: goto La;
                default: goto L9;
            }
        L9:
            goto L5c
        La:
            java.lang.String r0 = "p2c::vpa"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L13
            goto L5c
        L13:
            int r2 = com.paytm.android.chat.LksRT6.chat_pinned_subtitle_vpa_user_v2
            java.lang.String r2 = r1.getString(r2)
            return r2
        L1a:
            java.lang.String r0 = "p2c::store"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L3c
            goto L5c
        L23:
            java.lang.String r0 = "p2bk::bank"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L2c
            goto L5c
        L2c:
            int r2 = com.paytm.android.chat.LksRT6.chat_pinned_subtitle_bank_user
            java.lang.String r2 = r1.getString(r2)
            return r2
        L33:
            java.lang.String r0 = "p2c::vpam"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L3c
            goto L5c
        L3c:
            int r2 = com.paytm.android.chat.LksRT6.chat_pinned_subtitle_store_v2
            java.lang.String r2 = r1.getString(r2)
            return r2
        L43:
            java.lang.String r0 = "p2p::merchant"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L5c
            goto L55
        L4c:
            java.lang.String r0 = "p2p::user"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L55
            goto L5c
        L55:
            int r2 = com.paytm.android.chat.LksRT6.chat_pinned_subtitle_customer_v2
            java.lang.String r2 = r1.getString(r2)
            return r2
        L5c:
            int r2 = com.paytm.android.chat.LksRT6.chat_pinned_default_subtitle
            java.lang.String r2 = r1.getString(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p126e3.N1vNRFSd.mTWLV(java.lang.String):java.lang.String");
    }

    @Override // p126e3.LNd998w
    public String oZ7qYn(int i10) {
        return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(this.eszJ2B0a, i10));
    }

    @Override // p126e3.LNd998w
    public boolean osx7Pl0E() {
        Boolean boolAjI4U = LNd998w.ajI4U(this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(boolAjI4U, "isUltraModeEnabled(...)");
        return boolAjI4U.booleanValue();
    }

    @Override // p126e3.LNd998w
    public String q1ORKN(int i10, String arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        String string = this.eszJ2B0a.getResources().getString(i10, arg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p126e3.LNd998w
    public String qLLw0g(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strEszJ2B0a = VVpVRy.eszJ2B0a(url, Boolean.valueOf(osx7Pl0E()));
        Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "appendDarkModeParam(...)");
        return strEszJ2B0a;
    }

    @Override // p126e3.LNd998w
    public boolean rjljd6i(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return com.paytm.utility.permission.VVpVRy.eLbhX59K(this.eszJ2B0a, permission);
    }

    @Override // p126e3.LNd998w
    public String uTIfLNK0(long j10) {
        String strZPJpxWz = NUIvmoc.zPJpxWz(j10, this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(strZPJpxWz, "getMessageDate(...)");
        return strZPJpxWz;
    }

    @Override // p126e3.LNd998w
    public Object uYRSwDm(String str, HashMap map, Function2 function2, int i10, Continuation continuation) {
        this.aXYSYCVY.cn2fu(this.eszJ2B0a, str, map, function2, i10);
        return Unit.INSTANCE;
    }

    @Override // p126e3.LNd998w
    public String yxejkub() {
        String strK3b39g5 = Lx1jI.k3b39g5(this.eszJ2B0a);
        return strK3b39g5 == null ? "" : strK3b39g5;
    }

    @Override // p126e3.LNd998w
    public String zDWsfFRp(int i10, String... arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        String string = this.eszJ2B0a.getResources().getString(i10, Arrays.copyOf(arg, arg.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p126e3.LNd998w
    public void zPJpxWz() {
        this.eLbhX59K.rJCQt16(this.eszJ2B0a);
    }
}
