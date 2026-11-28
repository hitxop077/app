package Os;

import Er.ZKBAd;
import kotlin.jvm.internal.ShortCompanionObject;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.Kuh1mAB7;
import p497q7.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements JQAVH {
    public static final LNd998w bBHqyf;
    public static final LNd998w cOkM2;
    public static final LNd998w ca3iT;
    public static final short[] dNE3s;
    public static final LNd998w i2VlO;
    public static final short[] pz7TsV;
    public static final short[] vskcqLTQ;
    public static final LNd998w xnFvJEz;
    public static final LNd998w zigsCJW;
    public final MY3jR fdmP9GD;
    public final int gmzPK;
    public final String njNibPNp;
    public final int vo5p9AUA;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    static {
        short[] sArr = {4643, 13363, 20579, 25843, 29227, 31145, 32103, 32525, 32689, 32745, 32762, 32766, ShortCompanionObject.MAX_VALUE};
        vskcqLTQ = sArr;
        short[] sArr2 = {5638, 15915, 23689, 28571, 31116, 32217, 32613, 32731, 32760, 32766, ShortCompanionObject.MAX_VALUE};
        pz7TsV = sArr2;
        short[] sArr3 = {9142, 23462, 30338, 32361, 32725, 32765, ShortCompanionObject.MAX_VALUE};
        dNE3s = sArr3;
        i2VlO = new LNd998w("frodokem640aes", 640, 15, 2, sArr, new ZKBAd(128), new RFQ3AA8.MY3jR(640, SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE));
        zigsCJW = new LNd998w("frodokem640shake", 640, 15, 2, sArr, new ZKBAd(128), new RFQ3AA8.AAnYcst(640, SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE));
        ca3iT = new LNd998w("frodokem976aes", 976, 16, 3, sArr2, new ZKBAd(256), new RFQ3AA8.MY3jR(976, 65536));
        bBHqyf = new LNd998w("frodokem976shake", 976, 16, 3, sArr2, new ZKBAd(256), new RFQ3AA8.AAnYcst(976, 65536));
        xnFvJEz = new LNd998w("frodokem1344aes", 1344, 16, 4, sArr3, new ZKBAd(256), new RFQ3AA8.MY3jR(1344, 65536));
        cOkM2 = new LNd998w("frodokem1344shake", 1344, 16, 4, sArr3, new ZKBAd(256), new RFQ3AA8.AAnYcst(1344, 65536));
    }

    public LNd998w(String str, int i10, int i11, int i12, short[] sArr, Kuh1mAB7 kuh1mAB7, RFQ3AA8 rfq3aa8) {
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = i12;
        this.xINpNt2d = i12 * 64;
        this.fdmP9GD = new MY3jR(i10, i11, i12, sArr, kuh1mAB7, rfq3aa8);
    }
}
