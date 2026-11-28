package com.paytmbank.walletnew.utilitycommon;

import android.util.Base64;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\fJ\"\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J \u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0011J\"\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0011J\f\u0010\u0016\u001a\u00020\u0005*\u00020\u0011H\u0002J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0002¨\u0006\u0018"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/WalletNetworkDataEncryption;", "", "<init>", "()V", "generateRandomBytes", "", "length", "", "aesEncrypt", "Lcom/paytmbank/walletnew/utilitycommon/WalletEncryptedResult;", "data", "skipToJson", "", "aes256Encrypt", "key", "iv", "aesDecrypt", "", "encryptedData", "aes256Decrypt", "encryptRSA", "text", "hexStringToByteArray", "getPubKey", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletNetworkDataEncryption {
    public static final WalletNetworkDataEncryption INSTANCE = new WalletNetworkDataEncryption();

    private WalletNetworkDataEncryption() {
    }

    private final byte[] aes256Decrypt(byte[] data, byte[] key, byte[] iv) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(key, Constants.ALGTHM_TYPE_AES), new IvParameterSpec(iv));
        try {
            return cipher.doFinal(data);
        } catch (Exception unused) {
            return null;
        }
    }

    private final byte[] aes256Encrypt(byte[] data, byte[] key, byte[] iv) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, new SecretKeySpec(key, Constants.ALGTHM_TYPE_AES), new IvParameterSpec(iv));
        try {
            return cipher.doFinal(data);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ WalletEncryptedResult aesEncrypt$default(WalletNetworkDataEncryption walletNetworkDataEncryption, Object obj, boolean z10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return walletNetworkDataEncryption.aesEncrypt(obj, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence aesEncrypt$lambda$0(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence aesEncrypt$lambda$1(byte b10) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence aesEncrypt$lambda$2(byte b10) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final byte[] generateRandomBytes(int length) {
        byte[] bArr = new byte[length];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    private final String getPubKey() {
        return AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("bank_p2p_api_public_key");
    }

    private final byte[] hexStringToByteArray(String str) {
        byte[] bArr = new byte[str.length() / 2];
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, str.length()), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                String strSubstring = str.substring(first, first + 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                bArr[first / 2] = (byte) Integer.parseInt(strSubstring, 16);
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return bArr;
    }

    public final String aesDecrypt(String encryptedData, String key, String iv) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(iv, "iv");
        byte[] bArrDecode = Base64.decode(encryptedData, 2);
        byte[] bArrHexStringToByteArray = hexStringToByteArray(key);
        byte[] bArrHexStringToByteArray2 = hexStringToByteArray(iv);
        Intrinsics.checkNotNull(bArrDecode);
        byte[] bArrAes256Decrypt = aes256Decrypt(bArrDecode, bArrHexStringToByteArray, bArrHexStringToByteArray2);
        if (bArrAes256Decrypt != null) {
            try {
                return new String(bArrAes256Decrypt, Charsets.UTF_8);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final WalletEncryptedResult aesEncrypt(Object data, boolean skipToJson) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bytes;
        Intrinsics.checkNotNullParameter(data, "data");
        String strJoinToString$default = ArraysKt.joinToString$default(generateRandomBytes(5), (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: o9.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WalletNetworkDataEncryption.aesEncrypt$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        byte[] bArrGenerateRandomBytes = generateRandomBytes(8);
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[16];
        char[] charArray = strJoinToString$default.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        System.arraycopy(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(charArray, bArrGenerateRandomBytes, ModuleDescriptor.MODULE_VERSION, 256)).getEncoded(), 0, bArr, 0, 32);
        System.arraycopy(bArr, 16, bArr2, 0, 16);
        String strJoinToString$default2 = ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: o9.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WalletNetworkDataEncryption.aesEncrypt$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        String strJoinToString$default3 = ArraysKt.joinToString$default(bArr2, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: o9.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WalletNetworkDataEncryption.aesEncrypt$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        if (skipToJson) {
            bytes = data.toString().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else {
            try {
                String json = new Gson().toJson(data);
                Intrinsics.checkNotNull(json);
                bytes = json.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } catch (Exception unused) {
                return null;
            }
        }
        byte[] bArrAes256Encrypt = aes256Encrypt(bytes, bArr, bArr2);
        if (bArrAes256Encrypt == null) {
            return null;
        }
        String strEncodeToString = Base64.encodeToString(bArrAes256Encrypt, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return new WalletEncryptedResult(strEncodeToString, strJoinToString$default2, strJoinToString$default3);
    }

    public final String encryptRSA(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(getPubKey(), 2)));
            Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPPadding");
            cipher.init(1, publicKeyGeneratePublic);
            byte[] bytes = text.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Base64.encodeToString(cipher.doFinal(bytes), 2);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
