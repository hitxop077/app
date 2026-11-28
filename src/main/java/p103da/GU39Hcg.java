package p103da;

import android.os.Build;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;
import p104db.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg {
    public final boolean aXYSYCVY;
    public final String dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final String oZ7qYn;
    public final JQAVH osx7Pl0E;
    public final String q1ORKN;
    public final JQAVH qLLw0g;
    public final String rjljd6i;
    public final boolean uTIfLNK0;
    public final boolean uYRSwDm;
    public final int zDWsfFRp;
    public final long zPJpxWz;

    public GU39Hcg(String method, boolean z10, boolean z11, int i10, long j10, JQAVH zone, String mapPath, String mapPerms, String prologueHex, long j11, JQAVH jqavh, String str, boolean z12, int i11) {
        long j12 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 0L : j11;
        JQAVH jniZone = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? JQAVH.AOT_OR_BOOT : jqavh;
        String jniPrologueHex = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "" : str;
        boolean z13 = (i11 & 4096) != 0 ? false : z12;
        boolean z14 = (i11 & 8192) == 0;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(mapPath, "mapPath");
        Intrinsics.checkNotNullParameter(mapPerms, "mapPerms");
        Intrinsics.checkNotNullParameter(prologueHex, "prologueHex");
        Intrinsics.checkNotNullParameter(jniZone, "jniZone");
        Intrinsics.checkNotNullParameter(jniPrologueHex, "jniPrologueHex");
        this.eszJ2B0a = method;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = i10;
        this.ivfTYNl = j10;
        this.osx7Pl0E = zone;
        this.dUI84 = mapPath;
        this.oZ7qYn = mapPerms;
        this.rjljd6i = prologueHex;
        this.zPJpxWz = j12;
        this.qLLw0g = jniZone;
        this.q1ORKN = jniPrologueHex;
        this.uTIfLNK0 = z13;
        this.uYRSwDm = z14;
    }

    public final String aXYSYCVY() {
        int iOrdinal = this.osx7Pl0E.ordinal();
        if (iOrdinal == 3) {
            return "entry in foreign lib '" + this.dUI84 + "'; ";
        }
        if (iOrdinal != 4) {
            if (iOrdinal != 5) {
                return iOrdinal != 6 ? "" : "entry not in any mapping; ";
            }
            return "entry backed by deleted/tmp file '" + this.dUI84 + "'; ";
        }
        if (this.osx7Pl0E != JQAVH.ANON_EXEC || Build.VERSION.SDK_INT < 29) {
            return "";
        }
        return "entry in unnamed exec anon page (" + this.oZ7qYn + "); ";
    }

    public final String eLbhX59K() {
        StringBuilder sb2 = new StringBuilder();
        if (this.uYRSwDm) {
            sb2.append("jmethodID in ART indices mode (debuggable/JVMTI); ArtMethod pointer inspection unavailable; ");
        } else {
            StringBuilder sb3 = new StringBuilder();
            if (this.aXYSYCVY && !this.eLbhX59K) {
                sb3.append("kAccNative set on a non-native method; ");
            }
            if (this.eLbhX59K && !this.aXYSYCVY) {
                sb3.append("kAccNative cleared on a native method; ");
            }
            String string = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
            sb2.append(aXYSYCVY());
            sb2.append(zDWsfFRp());
            if (sb2.length() == 0) {
                sb2.append("clean");
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && this.aXYSYCVY == gU39Hcg.aXYSYCVY && this.eLbhX59K == gU39Hcg.eLbhX59K && this.zDWsfFRp == gU39Hcg.zDWsfFRp && this.ivfTYNl == gU39Hcg.ivfTYNl && this.osx7Pl0E == gU39Hcg.osx7Pl0E && Intrinsics.areEqual(this.dUI84, gU39Hcg.dUI84) && Intrinsics.areEqual(this.oZ7qYn, gU39Hcg.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, gU39Hcg.rjljd6i) && this.zPJpxWz == gU39Hcg.zPJpxWz && this.qLLw0g == gU39Hcg.qLLw0g && Intrinsics.areEqual(this.q1ORKN, gU39Hcg.q1ORKN) && this.uTIfLNK0 == gU39Hcg.uTIfLNK0 && this.uYRSwDm == gU39Hcg.uYRSwDm;
    }

    public final boolean eszJ2B0a() {
        JQAVH jqavh;
        JQAVH jqavh2;
        boolean z10 = this.aXYSYCVY;
        if (z10 && !this.eLbhX59K) {
            return true;
        }
        if ((this.eLbhX59K && !z10) || (jqavh = this.osx7Pl0E) == (jqavh2 = JQAVH.FOREIGN_LIBRARY)) {
            return true;
        }
        JQAVH jqavh3 = JQAVH.ANON_EXEC;
        if (jqavh == jqavh3 && Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        if (!z10) {
            return false;
        }
        JQAVH jqavh4 = this.qLLw0g;
        if (jqavh4 == jqavh2 || jqavh4 == JQAVH.DELETED_OR_TMP) {
            return true;
        }
        return (jqavh4 == jqavh3 && Build.VERSION.SDK_INT >= 29) || this.uTIfLNK0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        boolean z10 = this.aXYSYCVY;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (iHashCode + r10) * 31;
        boolean z11 = this.eLbhX59K;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int iIhueSqAL = YEvqLi.ihueSqAL(this.q1ORKN, (this.qLLw0g.hashCode() + ((Long.hashCode(this.zPJpxWz) + YEvqLi.ihueSqAL(this.rjljd6i, YEvqLi.ihueSqAL(this.oZ7qYn, YEvqLi.ihueSqAL(this.dUI84, (this.osx7Pl0E.hashCode() + ((Long.hashCode(this.ivfTYNl) + Gyx10a.eszJ2B0a(this.zDWsfFRp, (i10 + r11) * 31, 31)) * 31)) * 31, 31), 31), 31)) * 31)) * 31, 31);
        boolean z12 = this.uTIfLNK0;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i11 = (iIhueSqAL + r12) * 31;
        boolean z13 = this.uYRSwDm;
        return i11 + (z13 ? 1 : z13);
    }

    public final String toString() {
        return "Result(method=" + this.eszJ2B0a + ", isNativeFlag=" + this.aXYSYCVY + ", expectedNative=" + this.eLbhX59K + ", accessFlags=" + this.zDWsfFRp + ", entryPoint=" + this.ivfTYNl + ", zone=" + this.osx7Pl0E + ", mapPath=" + this.dUI84 + ", mapPerms=" + this.oZ7qYn + ", prologueHex=" + this.rjljd6i + ", jniEntry=" + this.zPJpxWz + ", jniZone=" + this.qLLw0g + ", jniPrologueHex=" + this.q1ORKN + ", jniPrologueHooked=" + this.uTIfLNK0 + ", indicesMode=" + this.uYRSwDm + ")";
    }

    public final String zDWsfFRp() {
        if (!this.aXYSYCVY) {
            return "";
        }
        JQAVH jqavh = this.qLLw0g;
        if (jqavh != JQAVH.FOREIGN_LIBRARY && jqavh != JQAVH.DELETED_OR_TMP && ((jqavh != JQAVH.ANON_EXEC || Build.VERSION.SDK_INT < 29) && !this.uTIfLNK0)) {
            return "";
        }
        String string = Long.toString(this.zPJpxWz, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = "0x" + string;
        if (this.uTIfLNK0) {
            return "native impl inline-hooked (" + this.q1ORKN + ") @" + str + "; ";
        }
        return "native JNI pointer redirected -> " + this.qLLw0g + " @" + str + "; ";
    }
}
