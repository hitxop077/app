package Tp;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.helper.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 implements AAnYcst {
    @Override // Tp.AAnYcst
    public boolean getBoolean(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        eszJ2B0a("CashbackKmpGtmSourceImpl -> getBoolean key : " + key);
        HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        if (hicDZWELbhX59K != null) {
            z10 = hicDZWELbhX59K.getBooleanFromGTM(key, z10);
        }
        eszJ2B0a("CashbackKmpGtmSourceImpl ->  getBoolean value : " + z10);
        return z10;
    }

    @Override // Tp.AAnYcst
    public int getInt(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        eszJ2B0a("CashbackKmpGtmSourceImpl -> getInt key : " + key);
        HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        if (hicDZWELbhX59K != null) {
            i10 = hicDZWELbhX59K.getIntFromGTM(key, i10);
        }
        eszJ2B0a("CashbackKmpGtmSourceImpl ->  getInt value : " + i10);
        return i10;
    }

    @Override // Tp.AAnYcst
    public String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        eszJ2B0a("CashbackKmpGtmSourceImpl ->  getString key : " + key);
        HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        String stringFromGTM = hicDZWELbhX59K != null ? hicDZWELbhX59K.getStringFromGTM(key) : null;
        eszJ2B0a("CashbackKmpGtmSourceImpl ->  getString value : " + stringFromGTM);
        return stringFromGTM;
    }

    public final void eszJ2B0a(String str) {
    }
}
