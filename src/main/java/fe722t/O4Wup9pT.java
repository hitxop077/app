package fe722t;

import android.content.Context;
import app.metrics.analytics.NativeCrypto;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O4Wup9pT {
    public static final O4Wup9pT eszJ2B0a = new O4Wup9pT();
    public static final byte[] aXYSYCVY = ((String) NativeCrypto.uYRSwDm.getValue()).getBytes(Charsets.UTF_8);

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(Context context, PublicKey publicKey, ContinuationImpl continuationImpl) throws NoSuchPaddingException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        SvaBAkIt svaBAkIt;
        PrivateKey privateKey;
        KeyAgreement keyAgreement;
        if (continuationImpl instanceof SvaBAkIt) {
            svaBAkIt = (SvaBAkIt) continuationImpl;
            int i10 = svaBAkIt.OIII1llI0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                svaBAkIt.OIII1llI0 = i10 - Integer.MIN_VALUE;
            } else {
                svaBAkIt = new SvaBAkIt(this, continuationImpl);
            }
        } else {
            svaBAkIt = new SvaBAkIt(this, continuationImpl);
        }
        Object objJdF33N = svaBAkIt.IIO011l0l1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = svaBAkIt.OIII1llI0;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objJdF33N);
            GMtmhHQ gMtmhHQ = GMtmhHQ.eszJ2B0a;
            svaBAkIt.OI0Ol00lIIll = context;
            svaBAkIt.O010OlO1O1 = publicKey;
            svaBAkIt.OIII1llI0 = 1;
            objJdF33N = gMtmhHQ.jdF33N(context, svaBAkIt);
            if (objJdF33N != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            publicKey = (PublicKey) svaBAkIt.O010OlO1O1;
            context = (Context) svaBAkIt.OI0Ol00lIIll;
            ResultKt.throwOnFailure(objJdF33N);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            privateKey = (PrivateKey) svaBAkIt.O010OlO1O1;
            publicKey = (PublicKey) svaBAkIt.OI0Ol00lIIll;
            ResultKt.throwOnFailure(objJdF33N);
        }
        if (((Boolean) objJdF33N).booleanValue()) {
            keyAgreement = KeyAgreement.getInstance((String) NativeCrypto.zDWsfFRp.getValue());
        } else {
            keyAgreement = KeyAgreement.getInstance((String) NativeCrypto.zDWsfFRp.getValue(), (String) NativeCrypto.osx7Pl0E.getValue());
        }
        keyAgreement.init(privateKey);
        keyAgreement.doPhase(publicKey, true);
        return keyAgreement.generateSecret();
        PrivateKey privateKey2 = (PrivateKey) objJdF33N;
        GMtmhHQ gMtmhHQ2 = GMtmhHQ.eszJ2B0a;
        svaBAkIt.OI0Ol00lIIll = publicKey;
        svaBAkIt.O010OlO1O1 = privateKey2;
        svaBAkIt.OIII1llI0 = 2;
        Object objUTIfLNK0 = gMtmhHQ2.uTIfLNK0(context, svaBAkIt);
        if (objUTIfLNK0 != coroutine_suspended) {
            objJdF33N = objUTIfLNK0;
            privateKey = privateKey2;
            if (((Boolean) objJdF33N).booleanValue()) {
                keyAgreement = KeyAgreement.getInstance((String) NativeCrypto.zDWsfFRp.getValue());
            } else {
                keyAgreement = KeyAgreement.getInstance((String) NativeCrypto.zDWsfFRp.getValue(), (String) NativeCrypto.osx7Pl0E.getValue());
            }
            keyAgreement.init(privateKey);
            keyAgreement.doPhase(publicKey, true);
            return keyAgreement.generateSecret();
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object eszJ2B0a(Context context, String str, ContinuationImpl continuationImpl) {
        O5Z56VT6 o5z56vt6;
        byte[] bArr;
        byte[] bArr2;
        if (continuationImpl instanceof O5Z56VT6) {
            o5z56vt6 = (O5Z56VT6) continuationImpl;
            int i10 = o5z56vt6.OIII1llI0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o5z56vt6.OIII1llI0 = i10 - Integer.MIN_VALUE;
            } else {
                o5z56vt6 = new O5Z56VT6(this, continuationImpl);
            }
        } else {
            o5z56vt6 = new O5Z56VT6(this, continuationImpl);
        }
        Object obj = o5z56vt6.IIO011l0l1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = o5z56vt6.OIII1llI0;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim((CharSequence) str).toString(), " ", "", false, 4, (Object) null), p497q7.SFMiYa.COLON, "", false, 4, (Object) null);
            int length = strReplace$default.length() / 2;
            byte[] bArr3 = new byte[length];
            for (int i12 = 0; i12 < length; i12++) {
                int i13 = i12 * 2;
                bArr3[i12] = (byte) Integer.parseInt(strReplace$default.substring(i13, i13 + 2), CharsKt.checkRadix(16));
            }
            int i14 = ((bArr3[0] & UByte.MAX_VALUE) << 8) | (bArr3[1] & UByte.MAX_VALUE);
            int i15 = i14 + 2;
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr3, 2, i15);
            int i16 = i14 + 14;
            byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(bArr3, i15, i16);
            byte[] bArrCopyOfRange3 = ArraysKt.copyOfRange(bArr3, i16, length);
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance((String) NativeCrypto.eLbhX59K.getValue()).generatePublic(new X509EncodedKeySpec(bArrCopyOfRange));
            o5z56vt6.OI0Ol00lIIll = bArrCopyOfRange2;
            o5z56vt6.O010OlO1O1 = bArrCopyOfRange3;
            o5z56vt6.OIII1llI0 = 1;
            Object objAXYSYCVY = aXYSYCVY(context, publicKeyGeneratePublic, o5z56vt6);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            bArr = bArrCopyOfRange3;
            obj = objAXYSYCVY;
            bArr2 = bArrCopyOfRange2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = o5z56vt6.O010OlO1O1;
            bArr2 = o5z56vt6.OI0Ol00lIIll;
            ResultKt.throwOnFailure(obj);
        }
        byte[] bArr4 = aXYSYCVY;
        Lazy lazy = NativeCrypto.zPJpxWz;
        Mac mac = Mac.getInstance((String) lazy.getValue());
        mac.init(new SecretKeySpec(new byte[32], (String) lazy.getValue()));
        byte[] bArrDoFinal = mac.doFinal((byte[]) obj);
        double d10 = 32;
        int iCeil = (int) Math.ceil(d10 / d10);
        byte[] bArr5 = new byte[iCeil * 32];
        byte[] bArrDoFinal2 = new byte[0];
        Mac mac2 = Mac.getInstance((String) lazy.getValue());
        mac2.init(new SecretKeySpec(bArrDoFinal, (String) lazy.getValue()));
        if (1 <= iCeil) {
            int i17 = 1;
            while (true) {
                mac2.reset();
                mac2.update(bArrDoFinal2);
                mac2.update(bArr4);
                mac2.update(new byte[]{(byte) i17});
                bArrDoFinal2 = mac2.doFinal();
                System.arraycopy(bArrDoFinal2, 0, bArr5, (i17 - 1) * 32, 32);
                if (i17 == iCeil) {
                    break;
                }
                i17++;
            }
        }
        return new String(NativeCrypto.eszJ2B0a.f4bPf(bArr, Arrays.copyOf(bArr5, 32), bArr2), Charsets.UTF_8);
    }
}
