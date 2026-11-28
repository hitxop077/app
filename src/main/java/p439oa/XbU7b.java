package p439oa;

import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p738ya.LNd998w;
import p738ya.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {
    public static final p738ya.XbU7b eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LNd998w {
        public AAnYcst() {
            super(4096);
        }

        @Override // p738ya.LNd998w
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public char[] dUI84() {
            return new char[EmiUtil.EMI_PLAN_REQUEST_CODE];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends N1vNRFSd {
        @Override // p738ya.XbU7b
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public char[] nTsRtF9() {
            return new char[EmiUtil.EMI_PLAN_REQUEST_CODE];
        }
    }

    static {
        eszJ2B0a = N1vNRFSd.eszJ2B0a() ? new MY3jR() : new AAnYcst();
    }

    public static final p738ya.XbU7b eszJ2B0a() {
        return eszJ2B0a;
    }
}
