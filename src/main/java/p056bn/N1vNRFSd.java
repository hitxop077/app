package p056bn;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static N1vNRFSd bsO5Vo;
    public static final MY3jR n84TFkA9 = new MY3jR(null);
    public final String aXYSYCVY;
    public final boolean dUI84;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final String ivfTYNl;
    public final String jAM6dcNA;
    public final boolean mTWLV;
    public final int oZ7qYn;
    public final String osx7Pl0E;
    public final String oyaOvpOs;
    public final List q1ORKN;
    public final List qLLw0g;
    public final int rJCQt16;
    public final List rjljd6i;
    public final boolean rtsRj;
    public final String uTIfLNK0;
    public final int uYRSwDm;
    public final List yxejkub;
    public final String zDWsfFRp;
    public final List zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public String ivfTYNl;
        public List rjljd6i;
        public boolean rtsRj;
        public String uTIfLNK0;
        public List yxejkub;
        public int eszJ2B0a = SFMiYa.SMS_UPLOAD_FREQUENCY;
        public String aXYSYCVY = "";
        public String eLbhX59K = "";
        public String zDWsfFRp = "";
        public String osx7Pl0E = "";
        public boolean dUI84 = true;
        public int oZ7qYn = SFMiYa.SMS_SDK_THROTTLE_LIMIT;
        public List zPJpxWz = CollectionsKt.emptyList();
        public List qLLw0g = CollectionsKt.emptyList();
        public List q1ORKN = CollectionsKt.emptyList();
        public int uYRSwDm = 168;
        public boolean mTWLV = true;
        public int rJCQt16 = 50;
        public String jAM6dcNA = "^(?![+]|91|0)(?![6-9]\\d{9}$).*";
        public String oyaOvpOs = SFMiYa.SMS_BATCH_REGEX_CONFIG_DEFAULT;

        public final AAnYcst aNB31q(int i10) {
            this.oZ7qYn = i10;
            return this;
        }

        public final N1vNRFSd aXYSYCVY() {
            if (N1vNRFSd.bsO5Vo == null) {
                N1vNRFSd.bsO5Vo = new N1vNRFSd(this, null);
            }
            N1vNRFSd n1vNRFSd = N1vNRFSd.bsO5Vo;
            Intrinsics.checkNotNull(n1vNRFSd);
            return n1vNRFSd;
        }

        public final List bsO5Vo() {
            return this.qLLw0g;
        }

        public final AAnYcst c1pvtY(String ingestUrl) {
            Intrinsics.checkNotNullParameter(ingestUrl, "ingestUrl");
            f4bPf(ingestUrl);
            return this;
        }

        public final void ceTXybVl(List list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.rjljd6i = list;
        }

        public final void d3penA(List list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.yxejkub = list;
        }

        public final List dUI84() {
            List list = this.rjljd6i;
            if (list != null) {
                return list;
            }
            Intrinsics.throwUninitializedPropertyAccessException("consentList");
            return null;
        }

        public final AAnYcst eImdmIyv(boolean z10) {
            this.mTWLV = z10;
            return this;
        }

        public final AAnYcst eLbhX59K(List consentList) {
            Intrinsics.checkNotNullParameter(consentList, "consentList");
            ceTXybVl(consentList);
            return this;
        }

        public final AAnYcst eTQUrp(boolean z10) {
            this.dUI84 = z10;
            return this;
        }

        public final AAnYcst egsKh(String senderIdRegex) {
            Intrinsics.checkNotNullParameter(senderIdRegex, "senderIdRegex");
            this.jAM6dcNA = senderIdRegex;
            return this;
        }

        public final AAnYcst eszJ2B0a(List appList) {
            Intrinsics.checkNotNullParameter(appList, "appList");
            this.q1ORKN = appList;
            return this;
        }

        public final void f4bPf(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.ivfTYNl = str;
        }

        public final AAnYcst fIz14cTt(int i10) {
            this.eszJ2B0a = i10;
            return this;
        }

        public final AAnYcst fk0tr(String regexAssetPath) {
            Intrinsics.checkNotNullParameter(regexAssetPath, "regexAssetPath");
            myMyVU(regexAssetPath);
            return this;
        }

        public final AAnYcst gA0EO(String regex) {
            Intrinsics.checkNotNullParameter(regex, "regex");
            this.aXYSYCVY = regex;
            return this;
        }

        public final AAnYcst ivfTYNl(List consentPrefArray) {
            Intrinsics.checkNotNullParameter(consentPrefArray, "consentPrefArray");
            d3penA(consentPrefArray);
            return this;
        }

        public final int jAM6dcNA() {
            return this.rJCQt16;
        }

        public final boolean jdF33N() {
            return this.rtsRj;
        }

        public final AAnYcst m7KrVcu(String upsUrlV2) {
            Intrinsics.checkNotNullParameter(upsUrlV2, "upsUrlV2");
            this.zDWsfFRp = upsUrlV2;
            return this;
        }

        public final boolean mK94T() {
            return this.mTWLV;
        }

        public final String mTWLV() {
            return this.oyaOvpOs;
        }

        public final void myMyVU(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.uTIfLNK0 = str;
        }

        public final String n84TFkA9() {
            return this.zDWsfFRp;
        }

        public final boolean nyeBEo() {
            return this.dUI84;
        }

        public final List oZ7qYn() {
            return this.zPJpxWz;
        }

        public final List osx7Pl0E() {
            return this.q1ORKN;
        }

        public final String oyaOvpOs() {
            return this.eLbhX59K;
        }

        public final String q1ORKN() {
            return this.aXYSYCVY;
        }

        public final String qLLw0g() {
            String str = this.ivfTYNl;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("ingestUrl");
            return null;
        }

        public final int rJCQt16() {
            return this.oZ7qYn;
        }

        public final List rjljd6i() {
            List list = this.yxejkub;
            if (list != null) {
                return list;
            }
            Intrinsics.throwUninitializedPropertyAccessException("consentPrefArray");
            return null;
        }

        public final AAnYcst rrOpSI(List whatsAppConsentList) {
            Intrinsics.checkNotNullParameter(whatsAppConsentList, "whatsAppConsentList");
            this.qLLw0g = whatsAppConsentList;
            return this;
        }

        public final int rtsRj() {
            return this.eszJ2B0a;
        }

        public final AAnYcst sMxPLer(int i10) {
            this.uYRSwDm = i10;
            return this;
        }

        public final AAnYcst sVizei(String upsUrl) {
            Intrinsics.checkNotNullParameter(upsUrl, "upsUrl");
            this.eLbhX59K = upsUrl;
            return this;
        }

        public final AAnYcst sgXstV(String smsBatchRegexConfig) {
            Intrinsics.checkNotNullParameter(smsBatchRegexConfig, "smsBatchRegexConfig");
            this.oyaOvpOs = smsBatchRegexConfig;
            return this;
        }

        public final String uTIfLNK0() {
            String str = this.uTIfLNK0;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("regexAssetPath");
            return null;
        }

        public final String uYRSwDm() {
            return this.osx7Pl0E;
        }

        public final AAnYcst wtGiK9b(boolean z10) {
            this.rtsRj = z10;
            return this;
        }

        public final AAnYcst ydGaB1bU(int i10) {
            this.rJCQt16 = i10;
            return this;
        }

        public final String yxejkub() {
            return this.jAM6dcNA;
        }

        public final AAnYcst z3luKc(String regexBody) {
            Intrinsics.checkNotNullParameter(regexBody, "regexBody");
            this.osx7Pl0E = regexBody;
            return this;
        }

        public final AAnYcst zDWsfFRp(List consentList) {
            Intrinsics.checkNotNullParameter(consentList, "consentList");
            this.zPJpxWz = consentList;
            return this;
        }

        public final int zPJpxWz() {
            return this.uYRSwDm;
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

    public /* synthetic */ N1vNRFSd(AAnYcst aAnYcst, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst);
    }

    public final int dUI84() {
        return this.uYRSwDm;
    }

    public final List eLbhX59K() {
        return this.q1ORKN;
    }

    public final List ivfTYNl() {
        return this.zPJpxWz;
    }

    public final boolean mTWLV() {
        return this.dUI84;
    }

    public final String oZ7qYn() {
        return this.ivfTYNl;
    }

    public final List osx7Pl0E() {
        return this.yxejkub;
    }

    public final int q1ORKN() {
        return this.rJCQt16;
    }

    public final int qLLw0g() {
        return this.oZ7qYn;
    }

    public final boolean rJCQt16() {
        return this.rtsRj;
    }

    public final String rjljd6i() {
        return this.jAM6dcNA;
    }

    public final int uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final List uYRSwDm() {
        return this.qLLw0g;
    }

    public final boolean yxejkub() {
        return this.mTWLV;
    }

    public final List zDWsfFRp() {
        return this.rjljd6i;
    }

    public final String zPJpxWz() {
        return this.oyaOvpOs;
    }

    public N1vNRFSd(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst.rtsRj();
        this.aXYSYCVY = aAnYcst.q1ORKN();
        this.eLbhX59K = aAnYcst.oyaOvpOs();
        this.ivfTYNl = aAnYcst.qLLw0g();
        this.osx7Pl0E = aAnYcst.uYRSwDm();
        this.dUI84 = aAnYcst.nyeBEo();
        this.oZ7qYn = aAnYcst.rJCQt16();
        this.rjljd6i = aAnYcst.dUI84();
        this.zPJpxWz = aAnYcst.oZ7qYn();
        this.qLLw0g = aAnYcst.bsO5Vo();
        this.q1ORKN = aAnYcst.osx7Pl0E();
        this.uTIfLNK0 = aAnYcst.uTIfLNK0();
        this.uYRSwDm = aAnYcst.zPJpxWz();
        this.yxejkub = aAnYcst.rjljd6i();
        this.mTWLV = aAnYcst.mK94T();
        this.zDWsfFRp = aAnYcst.n84TFkA9();
        this.rJCQt16 = aAnYcst.jAM6dcNA();
        this.jAM6dcNA = aAnYcst.yxejkub();
        this.rtsRj = aAnYcst.jdF33N();
        this.oyaOvpOs = aAnYcst.mTWLV();
    }
}
