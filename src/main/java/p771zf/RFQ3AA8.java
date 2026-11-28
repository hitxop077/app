package p771zf;

import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Af.MY3jR.values().length];
            try {
                iArr[Af.MY3jR.SSE_RECEIVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Af.MY3jR.SSE_SUMMARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Af.MY3jR.SSE_FULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Af.MY3jR.CHECK_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final List aXYSYCVY;
        public final N1vNRFSd eszJ2B0a;

        public MY3jR(N1vNRFSd nextState, List effects) {
            Intrinsics.checkNotNullParameter(nextState, "nextState");
            Intrinsics.checkNotNullParameter(effects, "effects");
            this.eszJ2B0a = nextState;
            this.aXYSYCVY = effects;
        }

        public final N1vNRFSd aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final List eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Result(nextState=" + this.eszJ2B0a + ", effects=" + this.aXYSYCVY + ")";
        }
    }

    public final MY3jR aXYSYCVY(N1vNRFSd n1vNRFSd) {
        if (!n1vNRFSd.osx7Pl0E() || n1vNRFSd.ivfTYNl()) {
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("common_pay_initiated_without_eas_session", n1vNRFSd.eLbhX59K())));
        }
        ArrayList arrayList = new ArrayList();
        if (n1vNRFSd.oZ7qYn()) {
            arrayList.add(new zf.MY3jR.Bv3FS("common_pay_initiated", n1vNRFSd.eLbhX59K()));
        }
        if (n1vNRFSd.rjljd6i()) {
            arrayList.add(new p771zf.MY3jR.C2399MY3jR(n1vNRFSd.eLbhX59K()));
        }
        return new MY3jR(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : SetsKt.emptySet(), (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), arrayList);
    }

    public final MY3jR dUI84(N1vNRFSd n1vNRFSd, zf.AAnYcst.JQAVH jqavh) {
        String upperCase = StringsKt.trim((CharSequence) jqavh.eLbhX59K()).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (!Intrinsics.areEqual(upperCase, "SUCCESS")) {
            Pair pairRjljd6i = rjljd6i(zPJpxWz(n1vNRFSd, jqavh.zDWsfFRp()), Af.MY3jR.SSE_SUMMARY, jqavh.zDWsfFRp(), jqavh.eLbhX59K());
            return new MY3jR((N1vNRFSd) pairRjljd6i.component1(), (List) pairRjljd6i.component2());
        }
        String strZDWsfFRp = jqavh.zDWsfFRp();
        Af.MY3jR mY3jR = Af.MY3jR.SSE_SUMMARY;
        String strAXYSYCVY = LNd998w.aXYSYCVY(strZDWsfFRp, mY3jR, jqavh.eLbhX59K(), jqavh.aXYSYCVY(), jqavh.eszJ2B0a());
        Pair pairRjljd6i2 = rjljd6i(zPJpxWz(n1vNRFSd, jqavh.zDWsfFRp()), mY3jR, jqavh.zDWsfFRp(), jqavh.eLbhX59K());
        N1vNRFSd n1vNRFSd2 = (N1vNRFSd) pairRjljd6i2.component1();
        List list = (List) pairRjljd6i2.component2();
        if (n1vNRFSd2.uYRSwDm()) {
            return new MY3jR(n1vNRFSd2, CollectionsKt.plus((Collection<? extends zf.MY3jR.AAnYcst>) list, new zf.MY3jR.AAnYcst("terminal_locked", n1vNRFSd2.eLbhX59K())));
        }
        if (n1vNRFSd2.qLLw0g().contains(strAXYSYCVY)) {
            return new MY3jR(n1vNRFSd2, CollectionsKt.plus((Collection<? extends zf.MY3jR.AAnYcst>) list, new zf.MY3jR.AAnYcst("duplicate_sse_summary_success", n1vNRFSd2.eLbhX59K())));
        }
        boolean zAreEqual = Intrinsics.areEqual(upperCase, "SUCCESS");
        N1vNRFSd n1vNRFSdEszJ2B0a = n1vNRFSd2.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd2.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd2.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd2.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd2.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd2.ivfTYNl : SetsKt.plus((Set<? extends String>) n1vNRFSd2.qLLw0g(), strAXYSYCVY), (29856 & 32) != 0 ? n1vNRFSd2.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd2.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd2.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd2.rjljd6i : n1vNRFSd2.uTIfLNK0() || zAreEqual, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd2.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd2.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd2.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd2.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd2.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd2.yxejkub : null);
        return new MY3jR(n1vNRFSdEszJ2B0a, CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends zf.MY3jR.LNd998w>) list, new zf.MY3jR.LNd998w(zAreEqual)), (Iterable) (zAreEqual ? CollectionsKt.listOf(new p771zf.MY3jR.C2399MY3jR(n1vNRFSdEszJ2B0a.eLbhX59K())) : CollectionsKt.emptyList())));
    }

    public final MY3jR eLbhX59K(N1vNRFSd n1vNRFSd, String str) {
        if (!n1vNRFSd.osx7Pl0E() || n1vNRFSd.ivfTYNl()) {
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("polling_error_no_lifecycle", n1vNRFSd.eLbhX59K())));
        }
        if (n1vNRFSd.uYRSwDm() || n1vNRFSd.uTIfLNK0()) {
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{new zf.MY3jR.AAnYcst("polling_error_suppressed_after_sse_success", n1vNRFSd.eLbhX59K()), new p771zf.MY3jR.C2399MY3jR(n1vNRFSd.eLbhX59K()), new zf.MY3jR.Bv3FS("polling_error_after_sse_success", n1vNRFSd.eLbhX59K())}));
        }
        return n1vNRFSd.dUI84() ? new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("polling_error_already_surfaced", n1vNRFSd.eLbhX59K()))) : new MY3jR(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : true, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{new zf.MY3jR.Bv3FS("polling_error", n1vNRFSd.eLbhX59K()), new p771zf.MY3jR.C2399MY3jR(n1vNRFSd.eLbhX59K()), new zf.MY3jR.GU39Hcg(str, null, n1vNRFSd.eLbhX59K(), 2, null)}));
    }

    public final MY3jR eszJ2B0a(N1vNRFSd n1vNRFSd, String str, String str2) {
        if (n1vNRFSd.uYRSwDm()) {
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("polling_arm_suppressed_terminal_locked", n1vNRFSd.eLbhX59K())));
        }
        if (n1vNRFSd.oZ7qYn()) {
            return new MY3jR(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : true, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), CollectionsKt.listOf(new zf.MY3jR.AAnYcst("polling_already_started", n1vNRFSd.eLbhX59K())));
        }
        return (Intrinsics.areEqual(str2, "sse_received") || (Intrinsics.areEqual(str2, "common_pay_ack") && (str == null || Intrinsics.areEqual(str, "92") || Intrinsics.areEqual(str, "91") || Intrinsics.areEqual(str, "RB")))) ? new MY3jR(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : true, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : true, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), CollectionsKt.listOf(new zf.MY3jR.JQAVH(str2, n1vNRFSd.eLbhX59K()))) : new MY3jR(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : true, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), CollectionsKt.listOf(new zf.MY3jR.AAnYcst("common pay success non concluded", n1vNRFSd.eLbhX59K())));
    }

    public final MY3jR ivfTYNl(N1vNRFSd n1vNRFSd) {
        return !n1vNRFSd.q1ORKN() ? new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("shadow_cap_no_active_lane", n1vNRFSd.eLbhX59K()))) : new MY3jR(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{new zf.MY3jR.W7Cnq5(null, "TIMEOUT", n1vNRFSd.rJCQt16(), n1vNRFSd.eLbhX59K()), new zf.MY3jR.VVpVRy("shadow_cap_reached", n1vNRFSd.eLbhX59K()), new zf.MY3jR.Bv3FS("shadow_cap_reached", n1vNRFSd.eLbhX59K()), new p771zf.MY3jR.C2399MY3jR(n1vNRFSd.eLbhX59K())}));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x014f  */
    public final MY3jR osx7Pl0E(N1vNRFSd n1vNRFSd, zf.AAnYcst.GU39Hcg gU39Hcg) {
        String upperCase;
        String string;
        String strAXYSYCVY = LNd998w.aXYSYCVY(gU39Hcg.ivfTYNl(), gU39Hcg.eLbhX59K(), gU39Hcg.zDWsfFRp(), gU39Hcg.aXYSYCVY(), gU39Hcg.eszJ2B0a());
        Pair pairRjljd6i = rjljd6i(zPJpxWz(n1vNRFSd, gU39Hcg.ivfTYNl()), gU39Hcg.eLbhX59K(), gU39Hcg.ivfTYNl(), gU39Hcg.zDWsfFRp());
        N1vNRFSd n1vNRFSd2 = (N1vNRFSd) pairRjljd6i.component1();
        List list = (List) pairRjljd6i.component2();
        if (n1vNRFSd2.qLLw0g().contains(strAXYSYCVY)) {
            return new MY3jR(n1vNRFSd2, CollectionsKt.plus((Collection<? extends zf.MY3jR.AAnYcst>) list, new zf.MY3jR.AAnYcst("duplicate_sse_full_or_terminal_final", n1vNRFSd2.eLbhX59K())));
        }
        if (n1vNRFSd2.q1ORKN() && LNd998w.eszJ2B0a(gU39Hcg.zDWsfFRp()) && gU39Hcg.eLbhX59K() != n1vNRFSd2.rJCQt16()) {
            N1vNRFSd n1vNRFSdEszJ2B0a = n1vNRFSd2.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd2.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd2.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd2.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd2.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd2.ivfTYNl : SetsKt.plus((Set<? extends String>) n1vNRFSd2.qLLw0g(), strAXYSYCVY), (29856 & 32) != 0 ? n1vNRFSd2.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd2.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd2.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd2.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd2.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd2.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd2.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd2.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd2.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd2.yxejkub : null);
            return new MY3jR(n1vNRFSdEszJ2B0a, CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{new zf.MY3jR.W7Cnq5(gU39Hcg.eLbhX59K(), StringsKt.trim((CharSequence) gU39Hcg.zDWsfFRp()).toString(), n1vNRFSd2.rJCQt16(), n1vNRFSdEszJ2B0a.eLbhX59K()), new zf.MY3jR.VVpVRy("shadow_loser_terminal", n1vNRFSdEszJ2B0a.eLbhX59K()), new zf.MY3jR.Bv3FS("shadow_loser_terminal", n1vNRFSdEszJ2B0a.eLbhX59K()), new p771zf.MY3jR.C2399MY3jR(n1vNRFSdEszJ2B0a.eLbhX59K())})));
        }
        if (n1vNRFSd2.uYRSwDm()) {
            String strMTWLV = n1vNRFSd2.mTWLV();
            if (strMTWLV == null || (string = StringsKt.trim((CharSequence) strMTWLV).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            if (Intrinsics.areEqual(upperCase, "SUCCESS")) {
                String upperCase2 = StringsKt.trim((CharSequence) gU39Hcg.zDWsfFRp()).toString().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                if (!Intrinsics.areEqual(upperCase2, "FAILURE") || gU39Hcg.eLbhX59K() != Af.MY3jR.SSE_FULL) {
                    if (strMTWLV != null && LNd998w.eLbhX59K(gU39Hcg.zDWsfFRp()) <= LNd998w.eLbhX59K(strMTWLV)) {
                        return new MY3jR(n1vNRFSd2.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd2.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd2.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd2.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd2.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd2.ivfTYNl : SetsKt.plus((Set<? extends String>) n1vNRFSd2.qLLw0g(), strAXYSYCVY), (29856 & 32) != 0 ? n1vNRFSd2.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd2.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd2.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd2.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd2.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd2.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd2.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd2.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd2.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd2.yxejkub : null), CollectionsKt.plus((Collection<? extends zf.MY3jR.AAnYcst>) list, new zf.MY3jR.AAnYcst("stale_after_terminal", n1vNRFSd2.eLbhX59K())));
                    }
                }
            } else if (strMTWLV != null) {
                return new MY3jR(n1vNRFSd2.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd2.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd2.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd2.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd2.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd2.ivfTYNl : SetsKt.plus((Set<? extends String>) n1vNRFSd2.qLLw0g(), strAXYSYCVY), (29856 & 32) != 0 ? n1vNRFSd2.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd2.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd2.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd2.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd2.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd2.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd2.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd2.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd2.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd2.yxejkub : null), CollectionsKt.plus((Collection<? extends zf.MY3jR.AAnYcst>) list, new zf.MY3jR.AAnYcst("stale_after_terminal", n1vNRFSd2.eLbhX59K())));
            }
        }
        if (!LNd998w.eszJ2B0a(gU39Hcg.zDWsfFRp())) {
            return new MY3jR(n1vNRFSd2.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd2.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd2.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd2.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd2.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd2.ivfTYNl : SetsKt.plus((Set<? extends String>) n1vNRFSd2.qLLw0g(), strAXYSYCVY), (29856 & 32) != 0 ? n1vNRFSd2.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd2.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd2.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd2.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd2.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd2.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd2.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd2.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd2.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd2.yxejkub : null), CollectionsKt.plus((Collection<? extends zf.MY3jR.RFQ3AA8>) list, zf.MY3jR.RFQ3AA8.eszJ2B0a));
        }
        if (n1vNRFSd2.zDWsfFRp() && !n1vNRFSd2.uYRSwDm()) {
            N1vNRFSd n1vNRFSdEszJ2B0a2 = n1vNRFSd2.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd2.eszJ2B0a : true, (29856 & 2) != 0 ? n1vNRFSd2.aXYSYCVY : StringsKt.trim((CharSequence) gU39Hcg.zDWsfFRp()).toString(), (29856 & 4) != 0 ? n1vNRFSd2.eLbhX59K : gU39Hcg.eLbhX59K(), (29856 & 8) != 0 ? n1vNRFSd2.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd2.ivfTYNl : SetsKt.plus((Set<? extends String>) n1vNRFSd2.qLLw0g(), strAXYSYCVY), (29856 & 32) != 0 ? n1vNRFSd2.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd2.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd2.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd2.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd2.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd2.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd2.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd2.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd2.uYRSwDm : true, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd2.yxejkub : gU39Hcg.eLbhX59K());
            return new MY3jR(n1vNRFSdEszJ2B0a2, CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{zf.MY3jR.N1vNRFSd.eszJ2B0a, new zf.MY3jR.XbU7b(gU39Hcg.eLbhX59K(), n1vNRFSdEszJ2B0a2.eLbhX59K())})));
        }
        N1vNRFSd n1vNRFSdEszJ2B0a3 = n1vNRFSd2.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd2.eszJ2B0a : true, (29856 & 2) != 0 ? n1vNRFSd2.aXYSYCVY : StringsKt.trim((CharSequence) gU39Hcg.zDWsfFRp()).toString(), (29856 & 4) != 0 ? n1vNRFSd2.eLbhX59K : gU39Hcg.eLbhX59K(), (29856 & 8) != 0 ? n1vNRFSd2.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd2.ivfTYNl : SetsKt.plus((Set<? extends String>) n1vNRFSd2.qLLw0g(), strAXYSYCVY), (29856 & 32) != 0 ? n1vNRFSd2.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd2.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd2.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd2.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd2.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd2.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd2.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd2.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd2.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd2.yxejkub : null);
        String strZDWsfFRp = gU39Hcg.zDWsfFRp();
        Locale locale = Locale.ROOT;
        String lowerCase = strZDWsfFRp.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        zf.MY3jR.VVpVRy vVpVRy = new zf.MY3jR.VVpVRy("terminal_" + lowerCase, n1vNRFSdEszJ2B0a3.eLbhX59K());
        String lowerCase2 = gU39Hcg.zDWsfFRp().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return new MY3jR(n1vNRFSdEszJ2B0a3, CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{zf.MY3jR.N1vNRFSd.eszJ2B0a, vVpVRy, new zf.MY3jR.Bv3FS("terminal_" + lowerCase2, n1vNRFSdEszJ2B0a3.eLbhX59K()), new p771zf.MY3jR.C2399MY3jR(n1vNRFSdEszJ2B0a3.eLbhX59K())})));
    }

    public final MY3jR qLLw0g(N1vNRFSd state, p771zf.AAnYcst event) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof zf.AAnYcst.LNd998w) {
            zf.AAnYcst.LNd998w lNd998w = (zf.AAnYcst.LNd998w) event;
            String strAXYSYCVY = lNd998w.aXYSYCVY();
            String string = strAXYSYCVY != null ? StringsKt.trim((CharSequence) strAXYSYCVY).toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() <= 0) {
                string = state.eLbhX59K();
            }
            return new MY3jR(state.eszJ2B0a((29856 & 1) != 0 ? state.eszJ2B0a : false, (29856 & 2) != 0 ? state.aXYSYCVY : null, (29856 & 4) != 0 ? state.eLbhX59K : null, (29856 & 8) != 0 ? state.zDWsfFRp : false, (29856 & 16) != 0 ? state.ivfTYNl : null, (29856 & 32) != 0 ? state.osx7Pl0E : true, (29856 & 64) != 0 ? state.dUI84 : false, (29856 & 128) != 0 ? state.oZ7qYn : string == null ? state.eLbhX59K() : string, (29856 & 256) != 0 ? state.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? state.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? state.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? state.q1ORKN : false, (29856 & 4096) != 0 ? state.uTIfLNK0 : lNd998w.eszJ2B0a(), (29856 & 8192) != 0 ? state.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? state.yxejkub : null), CollectionsKt.listOf(new zf.MY3jR.Lx1jI(string)));
        }
        if (Intrinsics.areEqual(event, p771zf.AAnYcst.C2398AAnYcst.eszJ2B0a)) {
            return aXYSYCVY(state);
        }
        if (event instanceof zf.AAnYcst.MY3jR) {
            return eszJ2B0a(state, ((zf.AAnYcst.MY3jR) event).eszJ2B0a(), "common_pay_ack");
        }
        if (Intrinsics.areEqual(event, zf.AAnYcst.HicDZW.eszJ2B0a)) {
            return eszJ2B0a(state, null, "sse_received");
        }
        if (event instanceof zf.AAnYcst.RFQ3AA8) {
            return new MY3jR(state.eszJ2B0a((29856 & 1) != 0 ? state.eszJ2B0a : false, (29856 & 2) != 0 ? state.aXYSYCVY : null, (29856 & 4) != 0 ? state.eLbhX59K : null, (29856 & 8) != 0 ? state.zDWsfFRp : false, (29856 & 16) != 0 ? state.ivfTYNl : null, (29856 & 32) != 0 ? state.osx7Pl0E : false, (29856 & 64) != 0 ? state.dUI84 : false, (29856 & 128) != 0 ? state.oZ7qYn : null, (29856 & 256) != 0 ? state.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? state.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? state.qLLw0g : true, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? state.q1ORKN : false, (29856 & 4096) != 0 ? state.uTIfLNK0 : false, (29856 & 8192) != 0 ? state.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? state.yxejkub : null), CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{new zf.MY3jR.VVpVRy(((zf.AAnYcst.RFQ3AA8) event).eszJ2B0a(), state.eLbhX59K()), new zf.MY3jR.Bv3FS("debit_aborted", state.eLbhX59K()), new p771zf.MY3jR.C2399MY3jR(state.eLbhX59K())}));
        }
        if (Intrinsics.areEqual(event, zf.AAnYcst.XbU7b.eszJ2B0a)) {
            return zDWsfFRp(state);
        }
        if (event instanceof zf.AAnYcst.N1vNRFSd) {
            return eLbhX59K(state, ((zf.AAnYcst.N1vNRFSd) event).eszJ2B0a());
        }
        if (event instanceof zf.AAnYcst.Lx1jI) {
            zf.AAnYcst.Lx1jI lx1jI = (zf.AAnYcst.Lx1jI) event;
            return oZ7qYn(state, lx1jI.eszJ2B0a(), lx1jI.aXYSYCVY());
        }
        if (event instanceof zf.AAnYcst.JQAVH) {
            return dUI84(state, (zf.AAnYcst.JQAVH) event);
        }
        if (event instanceof zf.AAnYcst.GU39Hcg) {
            return osx7Pl0E(state, (zf.AAnYcst.GU39Hcg) event);
        }
        if (Intrinsics.areEqual(event, zf.AAnYcst.W7Cnq5.eszJ2B0a)) {
            return ivfTYNl(state);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Pair rjljd6i(N1vNRFSd n1vNRFSd, Af.MY3jR mY3jR, String str, String str2) {
        if (n1vNRFSd.uYRSwDm()) {
            return TuplesKt.to(n1vNRFSd, CollectionsKt.emptyList());
        }
        if (n1vNRFSd.oZ7qYn()) {
            return TuplesKt.to(n1vNRFSd, CollectionsKt.emptyList());
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        if (string.length() == 0) {
            string = n1vNRFSd.eLbhX59K();
        }
        int i10 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            return TuplesKt.to(n1vNRFSd, CollectionsKt.emptyList());
        }
        if (i10 == 2) {
            return !n1vNRFSd.zPJpxWz() ? TuplesKt.to(n1vNRFSd, CollectionsKt.emptyList()) : TuplesKt.to(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : true, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), CollectionsKt.listOf(new zf.MY3jR.JQAVH("sse_summary_signal", string)));
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return TuplesKt.to(n1vNRFSd, CollectionsKt.emptyList());
            }
            throw new NoWhenBranchMatchedException();
        }
        if (LNd998w.eszJ2B0a(str2)) {
            return TuplesKt.to(n1vNRFSd, CollectionsKt.emptyList());
        }
        return !n1vNRFSd.zPJpxWz() ? TuplesKt.to(n1vNRFSd, CollectionsKt.emptyList()) : TuplesKt.to(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : true, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), CollectionsKt.listOf(new zf.MY3jR.JQAVH("sse_full_signal", string)));
    }

    public final MY3jR zDWsfFRp(N1vNRFSd n1vNRFSd) {
        if (!n1vNRFSd.osx7Pl0E() || n1vNRFSd.ivfTYNl()) {
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("polling_timeout_no_lifecycle", n1vNRFSd.eLbhX59K())));
        }
        if (n1vNRFSd.uYRSwDm() || n1vNRFSd.uTIfLNK0()) {
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{new zf.MY3jR.AAnYcst("polling_timeout_suppressed_after_sse_success", n1vNRFSd.eLbhX59K()), new p771zf.MY3jR.C2399MY3jR(n1vNRFSd.eLbhX59K()), new zf.MY3jR.Bv3FS("polling_timeout_after_sse_success", n1vNRFSd.eLbhX59K())}));
        }
        return n1vNRFSd.rjljd6i() ? new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("polling_timer_already_shown", n1vNRFSd.eLbhX59K()))) : new MY3jR(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : true, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), CollectionsKt.listOf(new zf.MY3jR.HicDZW(n1vNRFSd.eLbhX59K())));
    }

    public final N1vNRFSd zPJpxWz(N1vNRFSd n1vNRFSd, String str) {
        String string = StringsKt.trim((CharSequence) str).toString();
        return string.length() > 0 ? n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : string, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : false, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null) : n1vNRFSd;
    }

    public final MY3jR oZ7qYn(N1vNRFSd n1vNRFSd, String str, boolean z10) {
        if (!n1vNRFSd.osx7Pl0E() || n1vNRFSd.ivfTYNl()) {
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("sse_transport_no_lifecycle", n1vNRFSd.eLbhX59K())));
        }
        if (n1vNRFSd.uYRSwDm() || n1vNRFSd.uTIfLNK0()) {
            zf.MY3jR.AAnYcst aAnYcst = new zf.MY3jR.AAnYcst("sse_transport_suppressed_after_sse_success", n1vNRFSd.eLbhX59K());
            String strELbhX59K = n1vNRFSd.eLbhX59K();
            String str2 = HKdYpEQOaC.jlNrGmHVpM;
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf((Object[]) new p771zf.MY3jR[]{aAnYcst, new zf.MY3jR.VVpVRy(str2, strELbhX59K), new zf.MY3jR.Bv3FS(str2, n1vNRFSd.eLbhX59K()), new p771zf.MY3jR.C2399MY3jR(n1vNRFSd.eLbhX59K())}));
        }
        if (z10) {
            return new MY3jR(n1vNRFSd, CollectionsKt.listOf(new zf.MY3jR.AAnYcst("sse_transport_retryable", n1vNRFSd.eLbhX59K())));
        }
        List listMutableListOf = CollectionsKt.mutableListOf(new zf.MY3jR.VVpVRy("sse_transport_failed", n1vNRFSd.eLbhX59K()));
        if (n1vNRFSd.oZ7qYn() || n1vNRFSd.zPJpxWz()) {
            listMutableListOf.add(new zf.MY3jR.AAnYcst("sse_failed_polling_fallback", n1vNRFSd.eLbhX59K()));
        } else {
            if (!n1vNRFSd.dUI84()) {
                listMutableListOf.add(new zf.MY3jR.GU39Hcg("SSE_TRANSPORT_FAILED", str, n1vNRFSd.eLbhX59K()));
                return new MY3jR(n1vNRFSd.eszJ2B0a((29856 & 1) != 0 ? n1vNRFSd.eszJ2B0a : false, (29856 & 2) != 0 ? n1vNRFSd.aXYSYCVY : null, (29856 & 4) != 0 ? n1vNRFSd.eLbhX59K : null, (29856 & 8) != 0 ? n1vNRFSd.zDWsfFRp : false, (29856 & 16) != 0 ? n1vNRFSd.ivfTYNl : null, (29856 & 32) != 0 ? n1vNRFSd.osx7Pl0E : false, (29856 & 64) != 0 ? n1vNRFSd.dUI84 : false, (29856 & 128) != 0 ? n1vNRFSd.oZ7qYn : null, (29856 & 256) != 0 ? n1vNRFSd.rjljd6i : false, (29856 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : false, (29856 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : false, (29856 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : true, (29856 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : false, (29856 & 8192) != 0 ? n1vNRFSd.uYRSwDm : false, (29856 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : null), listMutableListOf);
            }
            listMutableListOf.add(new zf.MY3jR.AAnYcst("sse_transport_error_already_surfaced", n1vNRFSd.eLbhX59K()));
        }
        return new MY3jR(n1vNRFSd, listMutableListOf);
    }
}
