package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class BcXKTU implements AjKBk {
    @Override // com.google.android.play.core.integrity.AjKBk
    public final ApiException eszJ2B0a(Bundle bundle) {
        int i10 = bundle.getInt(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (i10 == 0) {
            return null;
        }
        return new AAnYcst(i10, bundle.getBoolean("is.error.remediable"), null);
    }
}
