package com.google.android.gms.internal.mlkit_vision_barcode;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum RsBhoBTN implements AM305 {
    FORMAT_UNKNOWN(0),
    FORMAT_CODE_128(1),
    FORMAT_CODE_39(2),
    FORMAT_CODE_93(4),
    FORMAT_CODABAR(8),
    FORMAT_DATA_MATRIX(16),
    FORMAT_EAN_13(32),
    FORMAT_EAN_8(64),
    FORMAT_ITF(128),
    FORMAT_QR_CODE(256),
    FORMAT_UPC_A(ConstantsKt.MINIMUM_BLOCK_SIZE),
    FORMAT_UPC_E(RedirectTrail.MAX_SERIALIZED_LEN),
    FORMAT_PDF417(EmiUtil.EMI_PLAN_REQUEST_CODE),
    FORMAT_AZTEC(4096);

    private final int zzp;

    RsBhoBTN(int i10) {
        this.zzp = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.AM305
    public final int zza() {
        return this.zzp;
    }
}
