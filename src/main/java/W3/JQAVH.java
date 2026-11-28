package W3;

import com.paytm.android.pd.scanner.usecase.LksRT6;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH implements W7Cnq5 {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public static final int uYRSwDm = 8;
    public final com.paytm.android.pd.common.manager.utility.MY3jR aXYSYCVY;
    public boolean dUI84;
    public final LksRT6 eLbhX59K;
    public final O3.RFQ3AA8 eszJ2B0a;
    public final String ivfTYNl;
    public boolean oZ7qYn;
    public Bv3FS osx7Pl0E;
    public final Lazy q1ORKN;
    public final Lazy qLLw0g;
    public boolean rjljd6i;
    public final H3.MY3jR zDWsfFRp;
    public String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p763z6.AAnYcst.values().length];
            try {
                iArr[p763z6.AAnYcst.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p763z6.AAnYcst.AVERAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p763z6.AAnYcst.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public JQAVH(O3.RFQ3AA8 communicator, com.paytm.android.pd.common.manager.utility.MY3jR utility, LksRT6 scannerPulseUseCase, H3.MY3jR configStore, String pulseScreenName) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(scannerPulseUseCase, "scannerPulseUseCase");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(pulseScreenName, "pulseScreenName");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = utility;
        this.eLbhX59K = scannerPulseUseCase;
        this.zDWsfFRp = configStore;
        this.ivfTYNl = pulseScreenName;
        this.osx7Pl0E = Bv3FS.BORDER_ONLY;
        this.zPJpxWz = "";
        this.qLLw0g = LazyKt.lazy(new Function0() { // from class: W3.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.qLLw0g(this.njNibPNp);
            }
        });
        this.q1ORKN = LazyKt.lazy(new Function0() { // from class: W3.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.q1ORKN(this.njNibPNp);
            }
        });
        String lowerCase = uYRSwDm().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        mTWLV(configStore.d3penA(), lowerCase);
        scannerPulseUseCase.uYRSwDm(this.zPJpxWz, pulseScreenName);
    }

    public static final p763z6.AAnYcst q1ORKN(JQAVH jqavh) {
        return jqavh.aXYSYCVY.dUI84();
    }

    public static final p763z6.MY3jR qLLw0g(JQAVH jqavh) {
        return jqavh.aXYSYCVY.zDWsfFRp();
    }

    @Override // W3.W7Cnq5
    public Bv3FS aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final boolean bsO5Vo() {
        O3.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        Bv3FS bv3FS = Bv3FS.PAYTM_BORDER_AND_BOUNDARY_AND_FALLBACK;
        if (!rfq3aa8.uTIfLNK0(bv3FS.getValue())) {
            return false;
        }
        this.osx7Pl0E = bv3FS;
        return true;
    }

    @Override // W3.W7Cnq5
    public boolean dUI84() {
        return this.zDWsfFRp.q1ORKN();
    }

    @Override // W3.W7Cnq5
    public boolean eLbhX59K() {
        return NUIvmoc.zDWsfFRp() && this.eszJ2B0a.aXYSYCVY("qrImgScaleAnimation");
    }

    @Override // W3.W7Cnq5
    public boolean eszJ2B0a() {
        return this.dUI84;
    }

    @Override // W3.W7Cnq5
    public boolean ivfTYNl() {
        return this.rjljd6i && NUIvmoc.zDWsfFRp();
    }

    public final boolean jAM6dcNA() {
        O3.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        Bv3FS bv3FS = Bv3FS.BORDER_AND_BOUNDARY_AND_FALLBACK_FOR_PAYTM_ONLY;
        if (!rfq3aa8.uTIfLNK0(bv3FS.getValue())) {
            return false;
        }
        this.osx7Pl0E = bv3FS;
        return true;
    }

    public final void mTWLV(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (yxejkub()) {
                this.rjljd6i = false;
                this.dUI84 = true;
                this.oZ7qYn = false;
            } else {
                if (bsO5Vo()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(this.osx7Pl0E.getValue());
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject(str2) : null;
                    if (jSONObjectOptJSONObject != null) {
                        this.rjljd6i = jSONObjectOptJSONObject.optBoolean("edge-qr", false);
                        this.dUI84 = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.LND_ANIM, false);
                        this.oZ7qYn = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.QR_DET_SCTR, false);
                    }
                } else if (jAM6dcNA()) {
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(this.osx7Pl0E.getValue());
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject(str2) : null;
                    if (jSONObjectOptJSONObject != null) {
                        this.rjljd6i = jSONObjectOptJSONObject.optBoolean("edge-qr", false);
                        this.dUI84 = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.LND_ANIM, false);
                        this.oZ7qYn = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.QR_DET_SCTR, false);
                    }
                } else if (n84TFkA9()) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(this.osx7Pl0E.getValue());
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject(str2) : null;
                    if (jSONObjectOptJSONObject != null) {
                        this.rjljd6i = jSONObjectOptJSONObject.optBoolean("edge-qr", false);
                        this.dUI84 = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.LND_ANIM, false);
                        this.oZ7qYn = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.QR_DET_SCTR, false);
                    }
                } else if (rJCQt16()) {
                    JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject(this.osx7Pl0E.getValue());
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optJSONObject(str2) : null;
                    if (jSONObjectOptJSONObject != null) {
                        this.rjljd6i = jSONObjectOptJSONObject.optBoolean("edge-qr", false);
                        this.dUI84 = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.LND_ANIM, false);
                        this.oZ7qYn = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.QR_DET_SCTR, false);
                    }
                } else if (oyaOvpOs()) {
                    this.rjljd6i = false;
                    this.oZ7qYn = false;
                    JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(this.osx7Pl0E.getValue());
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optJSONObject(str2) : null;
                    if (jSONObjectOptJSONObject != null) {
                        this.dUI84 = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.LND_ANIM, false);
                    }
                } else if (rtsRj()) {
                    this.rjljd6i = false;
                    JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject(this.osx7Pl0E.getValue());
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optJSONObject(str2) : null;
                    if (jSONObjectOptJSONObject != null) {
                        this.oZ7qYn = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.QR_DET_SCTR, false);
                        this.dUI84 = jSONObjectOptJSONObject.optBoolean(ScanPayGtmKeys.LND_ANIM, false);
                    }
                }
            }
            String value = (this.dUI84 || this.oZ7qYn || this.rjljd6i) ? this.osx7Pl0E.getValue() : "";
            this.zPJpxWz = value;
            StringsKt.trimIndent("\n                Animation config applied:\n                - Border Animation: " + this.dUI84 + "\n                - Fallback Burst Animation: " + this.oZ7qYn + "\n                - Boundary Detect Animation: " + this.rjljd6i + "\n                - GTM Key: " + value + "\n                ");
        } catch (Exception e10) {
            e10.getMessage();
            this.dUI84 = false;
            this.oZ7qYn = false;
            this.rjljd6i = false;
            this.zPJpxWz = "";
        }
    }

    public final boolean n84TFkA9() {
        O3.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        Bv3FS bv3FS = Bv3FS.DIFFERENT_ANIMATION_FOR_3PQR;
        if (!rfq3aa8.uTIfLNK0(bv3FS.getValue())) {
            return false;
        }
        this.osx7Pl0E = bv3FS;
        return true;
    }

    @Override // W3.W7Cnq5
    public boolean oZ7qYn() {
        return this.oZ7qYn && NUIvmoc.zDWsfFRp();
    }

    @Override // W3.W7Cnq5
    public String osx7Pl0E() {
        return this.zPJpxWz;
    }

    public final boolean oyaOvpOs() {
        O3.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        Bv3FS bv3FS = Bv3FS.BORDER_ONLY;
        if (!rfq3aa8.uTIfLNK0(bv3FS.getValue())) {
            return false;
        }
        this.osx7Pl0E = bv3FS;
        return true;
    }

    public final boolean rJCQt16() {
        O3.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        Bv3FS bv3FS = Bv3FS.BORDER_AND_BOUNDARY_AND_FALLBACK;
        if (!rfq3aa8.uTIfLNK0(bv3FS.getValue())) {
            return false;
        }
        this.osx7Pl0E = bv3FS;
        return true;
    }

    public final boolean rtsRj() {
        O3.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        Bv3FS bv3FS = Bv3FS.BORDER_AND_FALLBACK;
        if (!rfq3aa8.uTIfLNK0(bv3FS.getValue())) {
            return false;
        }
        this.osx7Pl0E = bv3FS;
        return true;
    }

    public final p763z6.MY3jR uTIfLNK0() {
        return (p763z6.MY3jR) this.qLLw0g.getValue();
    }

    public final p763z6.AAnYcst uYRSwDm() {
        return (p763z6.AAnYcst) this.q1ORKN.getValue();
    }

    public final boolean yxejkub() {
        String strK1RnCK1W = this.eszJ2B0a.k1RnCK1W();
        return strK1RnCK1W == null || strK1RnCK1W.length() == 0;
    }

    @Override // W3.W7Cnq5
    public boolean zDWsfFRp() {
        int i10 = AAnYcst.eszJ2B0a[uYRSwDm().ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2 || i10 == 3) {
            return uTIfLNK0() == p763z6.MY3jR.HIGH;
        }
        throw new NoWhenBranchMatchedException();
    }
}
