package p451om;

import android.os.Bundle;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public N1vNRFSd aXYSYCVY;
    public String dUI84;
    public String eLbhX59K;
    public XbU7b eszJ2B0a;
    public String ivfTYNl;
    public String oZ7qYn;
    public String osx7Pl0E;
    public HashMap q1ORKN;
    public LNd998w qLLw0g;
    public String rjljd6i;
    public String uTIfLNK0;
    public Bundle uYRSwDm;
    public Object yxejkub;
    public CJRCommonNetworkCall.UserFacing zDWsfFRp;
    public String zPJpxWz;

    public AAnYcst(XbU7b xbU7b, N1vNRFSd n1vNRFSd, String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, String str3, String str4, String str5, String str6, String str7, LNd998w lNd998w, HashMap actionsMap, String str8, Bundle bundle, Object obj) {
        Intrinsics.checkNotNullParameter(actionsMap, "actionsMap");
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = str;
        this.zDWsfFRp = userFacing;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
        this.dUI84 = str4;
        this.oZ7qYn = str5;
        this.rjljd6i = str6;
        this.zPJpxWz = str7;
        this.qLLw0g = lNd998w;
        this.q1ORKN = actionsMap;
        this.uTIfLNK0 = str8;
        this.uYRSwDm = bundle;
        this.yxejkub = obj;
    }

    public final AAnYcst aXYSYCVY(XbU7b xbU7b, N1vNRFSd n1vNRFSd, String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, String str3, String str4, String str5, String str6, String str7, LNd998w lNd998w, HashMap actionsMap, String str8, Bundle bundle, Object obj) {
        Intrinsics.checkNotNullParameter(actionsMap, "actionsMap");
        return new AAnYcst(xbU7b, n1vNRFSd, str, userFacing, str2, str3, str4, str5, str6, str7, lNd998w, actionsMap, str8, bundle, obj);
    }

    public final void bsO5Vo(String str) {
        this.zPJpxWz = str;
    }

    public final void c1pvtY(String str) {
        this.eLbhX59K = str;
    }

    public final String dUI84() {
        return this.ivfTYNl;
    }

    public final void eImdmIyv(CJRCommonNetworkCall.UserFacing userFacing) {
        this.zDWsfFRp = userFacing;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && this.zDWsfFRp == aAnYcst.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aAnYcst.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, aAnYcst.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, aAnYcst.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, aAnYcst.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, aAnYcst.yxejkub);
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a = null;
        this.aXYSYCVY = null;
        this.eLbhX59K = null;
        this.ivfTYNl = null;
        this.osx7Pl0E = null;
        this.dUI84 = null;
        this.oZ7qYn = null;
        this.rjljd6i = null;
        this.zPJpxWz = null;
        LNd998w lNd998w = this.qLLw0g;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a();
        }
        this.qLLw0g = null;
        this.uYRSwDm = null;
    }

    public int hashCode() {
        XbU7b xbU7b = this.eszJ2B0a;
        int iHashCode = (xbU7b == null ? 0 : xbU7b.hashCode()) * 31;
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31;
        String str = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CJRCommonNetworkCall.UserFacing userFacing = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (userFacing == null ? 0 : userFacing.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dUI84;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.oZ7qYn;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rjljd6i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.zPJpxWz;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        LNd998w lNd998w = this.qLLw0g;
        int iHashCode11 = (((iHashCode10 + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31) + this.q1ORKN.hashCode()) * 31;
        String str8 = this.uTIfLNK0;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Bundle bundle = this.uYRSwDm;
        int iHashCode13 = (iHashCode12 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Object obj = this.yxejkub;
        return iHashCode13 + (obj != null ? obj.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.dUI84;
    }

    public final void jAM6dcNA(String str) {
        this.ivfTYNl = str;
    }

    public final void mK94T(XbU7b xbU7b) {
        this.eszJ2B0a = xbU7b;
    }

    public final void mTWLV(String str) {
        this.dUI84 = str;
    }

    public final void n84TFkA9(LNd998w lNd998w) {
        this.qLLw0g = lNd998w;
    }

    public final Bundle oZ7qYn() {
        return this.uYRSwDm;
    }

    public final String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final void oyaOvpOs(Bundle bundle) {
        this.uYRSwDm = bundle;
    }

    public final String q1ORKN() {
        return this.rjljd6i;
    }

    public final String qLLw0g() {
        return this.uTIfLNK0;
    }

    public final void rJCQt16(String str) {
        this.osx7Pl0E = str;
    }

    public final LNd998w rjljd6i() {
        return this.qLLw0g;
    }

    public final void rtsRj(N1vNRFSd n1vNRFSd) {
        this.aXYSYCVY = n1vNRFSd;
    }

    public final void sMxPLer(String str) {
        this.rjljd6i = str;
    }

    public String toString() {
        return "CJRRechargeErrorModel(verticalName=" + this.eszJ2B0a + ", errorType=" + this.aXYSYCVY + ", url=" + this.eLbhX59K + ", userFacing=" + this.zDWsfFRp + ", errorMsg=" + this.ivfTYNl + ", errorCode=" + this.osx7Pl0E + ", categoryId=" + this.dUI84 + ", transcationId=" + this.oZ7qYn + ", screenName=" + this.rjljd6i + ", productId=" + this.zPJpxWz + ", flowName=" + this.qLLw0g + ", actionsMap=" + this.q1ORKN + ", rechargeItemCategoryId=" + this.uTIfLNK0 + ", extras=" + this.uYRSwDm + ", extraObj=" + this.yxejkub + ")";
    }

    public final String uTIfLNK0() {
        return this.eLbhX59K;
    }

    public final CJRCommonNetworkCall.UserFacing uYRSwDm() {
        return this.zDWsfFRp;
    }

    public final XbU7b yxejkub() {
        return this.eszJ2B0a;
    }

    public final HashMap zDWsfFRp() {
        return this.q1ORKN;
    }

    public final String zPJpxWz() {
        return this.zPJpxWz;
    }

    public /* synthetic */ AAnYcst(XbU7b xbU7b, N1vNRFSd n1vNRFSd, String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, String str3, String str4, String str5, String str6, String str7, LNd998w lNd998w, HashMap map, String str8, Bundle bundle, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : xbU7b, (i10 & 2) != 0 ? null : n1vNRFSd, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : userFacing, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : lNd998w, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? new HashMap() : map, (i10 & 4096) != 0 ? null : str8, (i10 & 8192) != 0 ? null : bundle, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : obj);
    }
}
