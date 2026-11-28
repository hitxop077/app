package fe722t;

import android.content.Context;
import android.os.Build;
import app.metrics.analytics.NativeCrypto;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.util.Base64;
import javax.crypto.NoSuchPaddingException;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZKBAd {
    public static final ZKBAd eszJ2B0a = new ZKBAd();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(Context context, byte[] bArr, ContinuationImpl continuationImpl) throws NoSuchPaddingException, NoSuchAlgorithmException, SignatureException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, InvalidAlgorithmParameterException {
        MHwrO mHwrO;
        ZKBAd zKBAd;
        if (continuationImpl instanceof MHwrO) {
            mHwrO = (MHwrO) continuationImpl;
            int i10 = mHwrO.OIII1llI0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mHwrO.OIII1llI0 = i10 - Integer.MIN_VALUE;
            } else {
                mHwrO = new MHwrO(this, continuationImpl);
            }
        } else {
            mHwrO = new MHwrO(this, continuationImpl);
        }
        Object objJdF33N = mHwrO.IIO011l0l1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mHwrO.OIII1llI0;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objJdF33N);
            GMtmhHQ gMtmhHQ = GMtmhHQ.eszJ2B0a;
            mHwrO.OI0Ol00lIIll = this;
            mHwrO.O010OlO1O1 = bArr;
            mHwrO.OIII1llI0 = 1;
            objJdF33N = gMtmhHQ.jdF33N(context, mHwrO);
            if (objJdF33N == coroutine_suspended) {
                return coroutine_suspended;
            }
            zKBAd = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = mHwrO.O010OlO1O1;
            zKBAd = mHwrO.OI0Ol00lIIll;
            ResultKt.throwOnFailure(objJdF33N);
        }
        zKBAd.getClass();
        Signature signature = Signature.getInstance((String) NativeCrypto.oZ7qYn.getValue());
        signature.initSign((PrivateKey) objJdF33N);
        signature.update(bArr);
        byte[] bArrSign = signature.sign();
        return Build.VERSION.SDK_INT >= 26 ? Base64.getEncoder().encodeToString(bArrSign) : android.util.Base64.encodeToString(bArrSign, 2);
    }

    public final Object eszJ2B0a(Context context, String str, OTtpwH oTtpwH) {
        return aXYSYCVY(context, str.getBytes(Charsets.UTF_8), oTtpwH);
    }
}
