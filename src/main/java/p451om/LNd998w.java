package p451om;

import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public String aXYSYCVY;
    public String dUI84;
    public LinkedList eLbhX59K;
    public String eszJ2B0a;
    public Integer ivfTYNl;
    public Stack jAM6dcNA;
    public List mTWLV;
    public String oZ7qYn;
    public Integer osx7Pl0E;
    public StringBuilder oyaOvpOs;
    public Integer q1ORKN;
    public Integer qLLw0g;
    public String rJCQt16;
    public String rjljd6i;
    public String rtsRj;
    public Integer uTIfLNK0;
    public String uYRSwDm;
    public String yxejkub;
    public String zDWsfFRp;
    public Integer zPJpxWz;

    public LNd998w() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public static /* synthetic */ LNd998w eLbhX59K(LNd998w lNd998w, String str, String str2, LinkedList linkedList, String str3, Integer num, Integer num2, String str4, String str5, String str6, Integer num3, Integer num4, Integer num5, Integer num6, String str7, String str8, List list, String str9, Stack stack, String str10, StringBuilder sb2, int i10, Object obj) {
        StringBuilder sb3;
        String str11;
        String str12 = (i10 & 1) != 0 ? lNd998w.eszJ2B0a : str;
        String str13 = (i10 & 2) != 0 ? lNd998w.aXYSYCVY : str2;
        LinkedList linkedList2 = (i10 & 4) != 0 ? lNd998w.eLbhX59K : linkedList;
        String str14 = (i10 & 8) != 0 ? lNd998w.zDWsfFRp : str3;
        Integer num7 = (i10 & 16) != 0 ? lNd998w.ivfTYNl : num;
        Integer num8 = (i10 & 32) != 0 ? lNd998w.osx7Pl0E : num2;
        String str15 = (i10 & 64) != 0 ? lNd998w.dUI84 : str4;
        String str16 = (i10 & 128) != 0 ? lNd998w.oZ7qYn : str5;
        String str17 = (i10 & 256) != 0 ? lNd998w.rjljd6i : str6;
        Integer num9 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lNd998w.zPJpxWz : num3;
        Integer num10 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lNd998w.qLLw0g : num4;
        Integer num11 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lNd998w.q1ORKN : num5;
        Integer num12 = (i10 & 4096) != 0 ? lNd998w.uTIfLNK0 : num6;
        String str18 = (i10 & 8192) != 0 ? lNd998w.uYRSwDm : str7;
        String str19 = str12;
        String str20 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? lNd998w.yxejkub : str8;
        List list2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? lNd998w.mTWLV : list;
        String str21 = (i10 & 65536) != 0 ? lNd998w.rJCQt16 : str9;
        Stack stack2 = (i10 & 131072) != 0 ? lNd998w.jAM6dcNA : stack;
        String str22 = (i10 & 262144) != 0 ? lNd998w.rtsRj : str10;
        if ((i10 & 524288) != 0) {
            str11 = str22;
            sb3 = lNd998w.oyaOvpOs;
        } else {
            sb3 = sb2;
            str11 = str22;
        }
        return lNd998w.aXYSYCVY(str19, str13, linkedList2, str14, num7, num8, str15, str16, str17, num9, num10, num11, num12, str18, str20, list2, str21, stack2, str11, sb3);
    }

    public final LNd998w aXYSYCVY(String str, String str2, LinkedList logs, String str3, Integer num, Integer num2, String str4, String str5, String str6, Integer num3, Integer num4, Integer num5, Integer num6, String str7, String str8, List list, String str9, Stack stack, String str10, StringBuilder sb2) {
        Intrinsics.checkNotNullParameter(logs, "logs");
        return new LNd998w(str, str2, logs, str3, num, num2, str4, str5, str6, num3, num4, num5, num6, str7, str8, list, str9, stack, str10, sb2);
    }

    public final LinkedList dUI84() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, lNd998w.dUI84) && Intrinsics.areEqual(this.oZ7qYn, lNd998w.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, lNd998w.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, lNd998w.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, lNd998w.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, lNd998w.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, lNd998w.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, lNd998w.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, lNd998w.yxejkub) && Intrinsics.areEqual(this.mTWLV, lNd998w.mTWLV) && Intrinsics.areEqual(this.rJCQt16, lNd998w.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, lNd998w.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, lNd998w.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, lNd998w.oyaOvpOs);
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a = null;
        this.aXYSYCVY = null;
        this.rJCQt16 = null;
        this.eLbhX59K.clear();
        this.dUI84 = null;
        this.zDWsfFRp = null;
        this.ivfTYNl = null;
        this.osx7Pl0E = null;
        this.oyaOvpOs = null;
        this.rtsRj = null;
        Stack stack = this.jAM6dcNA;
        if (stack != null) {
            stack.clear();
        }
        this.zPJpxWz = null;
        this.qLLw0g = null;
        this.q1ORKN = null;
        this.uTIfLNK0 = null;
        this.jAM6dcNA = null;
        List list = this.mTWLV;
        if (list != null && (list instanceof ArrayList)) {
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            ((ArrayList) list).clear();
        }
        this.mTWLV = null;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.dUI84;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.oZ7qYn;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rjljd6i;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.zPJpxWz;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.qLLw0g;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.q1ORKN;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.uTIfLNK0;
        int iHashCode12 = (iHashCode11 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str7 = this.uYRSwDm;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.yxejkub;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List list = this.mTWLV;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.rJCQt16;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Stack stack = this.jAM6dcNA;
        int iHashCode17 = (iHashCode16 + (stack == null ? 0 : stack.hashCode())) * 31;
        String str10 = this.rtsRj;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        StringBuilder sb2 = this.oyaOvpOs;
        return iHashCode18 + (sb2 != null ? sb2.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final void jAM6dcNA(Integer num) {
        this.ivfTYNl = num;
    }

    public final void mTWLV(String str) {
        this.zDWsfFRp = str;
    }

    public final void n84TFkA9(String str) {
        this.uYRSwDm = str;
    }

    public final String oZ7qYn() {
        return this.rtsRj;
    }

    public final StringBuilder osx7Pl0E() {
        return this.oyaOvpOs;
    }

    public final void oyaOvpOs(String str) {
        this.dUI84 = str;
    }

    public final void q1ORKN(String str) {
        this.eszJ2B0a = str;
    }

    public final void qLLw0g(String str) {
        this.rJCQt16 = str;
    }

    public final void rJCQt16(Integer num) {
        this.osx7Pl0E = num;
    }

    public final void rjljd6i(Stack stack) {
        this.jAM6dcNA = stack;
    }

    public final void rtsRj(List list) {
        this.mTWLV = list;
    }

    public String toString() {
        return "CRUFlowModel(errorType=" + this.eszJ2B0a + ", actionType=" + this.aXYSYCVY + ", logs=" + this.eLbhX59K + ", requestBody=" + this.zDWsfFRp + ", requestTimeout=" + this.ivfTYNl + ", requestRetryCount=" + this.osx7Pl0E + ", tag=" + this.dUI84 + ", orderId=" + this.oZ7qYn + ", isFastForward=" + this.rjljd6i + ", prefetch=" + this.zPJpxWz + ", amountEditable=" + this.qLLw0g + ", proceedDirectlyToPG=" + this.q1ORKN + ", deferredCheckout=" + this.uTIfLNK0 + ", verifyErrorCode=" + this.uYRSwDm + ", variantType=" + this.yxejkub + ", stackTrace=" + this.mTWLV + ", alertType=" + this.rJCQt16 + ", actionList=" + this.jAM6dcNA + ", otherDetails=" + this.rtsRj + ", journeyStackTrace=" + ((Object) this.oyaOvpOs) + ")";
    }

    public final void uTIfLNK0(StringBuilder sb2) {
        this.oyaOvpOs = sb2;
    }

    public final void uYRSwDm(String str) {
        this.oZ7qYn = str;
    }

    public final void yxejkub(String str) {
        this.rtsRj = str;
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public final void zPJpxWz(String str) {
        this.aXYSYCVY = str;
    }

    public LNd998w(String str, String str2, LinkedList logs, String str3, Integer num, Integer num2, String str4, String str5, String str6, Integer num3, Integer num4, Integer num5, Integer num6, String str7, String str8, List list, String str9, Stack stack, String str10, StringBuilder sb2) {
        Intrinsics.checkNotNullParameter(logs, "logs");
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = logs;
        this.zDWsfFRp = str3;
        this.ivfTYNl = num;
        this.osx7Pl0E = num2;
        this.dUI84 = str4;
        this.oZ7qYn = str5;
        this.rjljd6i = str6;
        this.zPJpxWz = num3;
        this.qLLw0g = num4;
        this.q1ORKN = num5;
        this.uTIfLNK0 = num6;
        this.uYRSwDm = str7;
        this.yxejkub = str8;
        this.mTWLV = list;
        this.rJCQt16 = str9;
        this.jAM6dcNA = stack;
        this.rtsRj = str10;
        this.oyaOvpOs = sb2;
    }

    public /* synthetic */ LNd998w(String str, String str2, LinkedList linkedList, String str3, Integer num, Integer num2, String str4, String str5, String str6, Integer num3, Integer num4, Integer num5, Integer num6, String str7, String str8, List list, String str9, Stack stack, String str10, StringBuilder sb2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? new LinkedList() : linkedList, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? -1 : num, (i10 & 32) != 0 ? -1 : num2, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : num4, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num5, (i10 & 4096) != 0 ? null : num6, (i10 & 8192) != 0 ? null : str7, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str8, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : list, (i10 & 65536) != 0 ? "" : str9, (i10 & 131072) != 0 ? null : stack, (i10 & 262144) == 0 ? str10 : "", (i10 & 524288) != 0 ? new StringBuilder() : sb2);
    }
}
