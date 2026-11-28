package H0;

import android.util.SparseArray;
import com.google.android.gms.internal.mlkit_vision_barcode.ARNUWjfH;
import com.google.android.gms.internal.mlkit_vision_barcode.AYbzSm;
import com.google.android.gms.internal.mlkit_vision_barcode.AqSRMSe;
import com.google.android.gms.internal.mlkit_vision_barcode.BcXKTU;
import com.google.android.gms.internal.mlkit_vision_barcode.DRzC8y;
import com.google.android.gms.internal.mlkit_vision_barcode.DuVCDEy;
import com.google.android.gms.internal.mlkit_vision_barcode.HczC1qz;
import com.google.android.gms.internal.mlkit_vision_barcode.HpuKe;
import com.google.android.gms.internal.mlkit_vision_barcode.NwDeEAw;
import com.google.android.gms.internal.mlkit_vision_barcode.PRSqf;
import com.google.android.gms.internal.mlkit_vision_barcode.RsBhoBTN;
import com.google.android.gms.internal.mlkit_vision_barcode.SBUCIPYw;
import com.google.android.gms.internal.mlkit_vision_barcode.SDBZv;
import com.google.android.gms.internal.mlkit_vision_barcode.W1m5t;
import com.google.android.gms.internal.mlkit_vision_barcode.ZCzuqC;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final SparseArray aXYSYCVY;
    public static final AtomicReference eLbhX59K;
    public static final SparseArray eszJ2B0a;
    public static final Map zDWsfFRp;

    static {
        SparseArray sparseArray = new SparseArray();
        eszJ2B0a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        aXYSYCVY = sparseArray2;
        eLbhX59K = new AtomicReference();
        sparseArray.put(-1, RsBhoBTN.FORMAT_UNKNOWN);
        sparseArray.put(1, RsBhoBTN.FORMAT_CODE_128);
        sparseArray.put(2, RsBhoBTN.FORMAT_CODE_39);
        sparseArray.put(4, RsBhoBTN.FORMAT_CODE_93);
        sparseArray.put(8, RsBhoBTN.FORMAT_CODABAR);
        sparseArray.put(16, RsBhoBTN.FORMAT_DATA_MATRIX);
        sparseArray.put(32, RsBhoBTN.FORMAT_EAN_13);
        sparseArray.put(64, RsBhoBTN.FORMAT_EAN_8);
        sparseArray.put(128, RsBhoBTN.FORMAT_ITF);
        sparseArray.put(256, RsBhoBTN.FORMAT_QR_CODE);
        sparseArray.put(ConstantsKt.MINIMUM_BLOCK_SIZE, RsBhoBTN.FORMAT_UPC_A);
        sparseArray.put(RedirectTrail.MAX_SERIALIZED_LEN, RsBhoBTN.FORMAT_UPC_E);
        sparseArray.put(EmiUtil.EMI_PLAN_REQUEST_CODE, RsBhoBTN.FORMAT_PDF417);
        sparseArray.put(4096, RsBhoBTN.FORMAT_AZTEC);
        sparseArray2.put(0, HczC1qz.TYPE_UNKNOWN);
        sparseArray2.put(1, HczC1qz.TYPE_CONTACT_INFO);
        sparseArray2.put(2, HczC1qz.TYPE_EMAIL);
        sparseArray2.put(3, HczC1qz.TYPE_ISBN);
        sparseArray2.put(4, HczC1qz.TYPE_PHONE);
        sparseArray2.put(5, HczC1qz.TYPE_PRODUCT);
        sparseArray2.put(6, HczC1qz.TYPE_SMS);
        sparseArray2.put(7, HczC1qz.TYPE_TEXT);
        sparseArray2.put(8, HczC1qz.TYPE_URL);
        sparseArray2.put(9, HczC1qz.TYPE_WIFI);
        sparseArray2.put(10, HczC1qz.TYPE_GEO);
        sparseArray2.put(11, HczC1qz.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, HczC1qz.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        zDWsfFRp = map;
        map.put(1, DuVCDEy.CODE_128);
        map.put(2, DuVCDEy.CODE_39);
        map.put(4, DuVCDEy.CODE_93);
        map.put(8, DuVCDEy.CODABAR);
        map.put(16, DuVCDEy.DATA_MATRIX);
        map.put(32, DuVCDEy.EAN_13);
        map.put(64, DuVCDEy.EAN_8);
        map.put(128, DuVCDEy.ITF);
        map.put(256, DuVCDEy.QR_CODE);
        map.put(Integer.valueOf(ConstantsKt.MINIMUM_BLOCK_SIZE), DuVCDEy.UPC_A);
        map.put(Integer.valueOf(RedirectTrail.MAX_SERIALIZED_LEN), DuVCDEy.UPC_E);
        map.put(Integer.valueOf(EmiUtil.EMI_PLAN_REQUEST_CODE), DuVCDEy.PDF417);
        map.put(4096, DuVCDEy.AZTEC);
    }

    public static HczC1qz aXYSYCVY(int i10) {
        HczC1qz hczC1qz = (HczC1qz) aXYSYCVY.get(i10);
        return hczC1qz == null ? HczC1qz.TYPE_UNKNOWN : hczC1qz;
    }

    public static DRzC8y eLbhX59K(D0.AAnYcst aAnYcst) {
        int iEszJ2B0a = aAnYcst.eszJ2B0a();
        BcXKTU bcXKTU = new BcXKTU();
        if (iEszJ2B0a == 0) {
            bcXKTU.osx7Pl0E(zDWsfFRp.values());
        } else {
            for (Map.Entry entry : zDWsfFRp.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & iEszJ2B0a) != 0) {
                    bcXKTU.ivfTYNl((DuVCDEy) entry.getValue());
                }
            }
        }
        ZCzuqC zCzuqC = new ZCzuqC();
        zCzuqC.aXYSYCVY(bcXKTU.dUI84());
        return zCzuqC.eLbhX59K();
    }

    public static RsBhoBTN eszJ2B0a(int i10) {
        RsBhoBTN rsBhoBTN = (RsBhoBTN) eszJ2B0a.get(i10);
        return rsBhoBTN == null ? RsBhoBTN.FORMAT_UNKNOWN : rsBhoBTN;
    }

    public static void ivfTYNl(AYbzSm aYbzSm, final NwDeEAw nwDeEAw) {
        aYbzSm.osx7Pl0E(new AqSRMSe() { // from class: H0.MY3jR
            @Override // com.google.android.gms.internal.mlkit_vision_barcode.AqSRMSe
            public final PRSqf zza() {
                W1m5t w1m5t = new W1m5t();
                ARNUWjfH aRNUWjfH = AAnYcst.osx7Pl0E() ? ARNUWjfH.TYPE_THICK : ARNUWjfH.TYPE_THIN;
                NwDeEAw nwDeEAw2 = nwDeEAw;
                w1m5t.ivfTYNl(aRNUWjfH);
                HpuKe hpuKe = new HpuKe();
                hpuKe.aXYSYCVY(nwDeEAw2);
                w1m5t.oZ7qYn(hpuKe.eLbhX59K());
                return SDBZv.ivfTYNl(w1m5t);
            }
        }, SBUCIPYw.ON_DEVICE_BARCODE_LOAD);
    }

    public static boolean osx7Pl0E() {
        AtomicReference atomicReference = eLbhX59K;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean zELbhX59K = U080F.eLbhX59K(B0.HicDZW.eLbhX59K().aXYSYCVY());
        atomicReference.set(Boolean.valueOf(zELbhX59K));
        return zELbhX59K;
    }

    public static String zDWsfFRp() {
        return true != osx7Pl0E() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning";
    }
}
