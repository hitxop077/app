package com.aa.crypto;

import com.aa.crypto.dto.SerializedKeyPair;
import com.aa.crypto.exceptions.CryptoException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface CryptoService {
    String decrypt(String str, String str2, String str3, String str4, String str5) throws CryptoException;

    String encrypt(String str, String str2, String str3, String str4, String str5) throws CryptoException;

    String generateEncodedNonce();

    SerializedKeyPair generateKeyPair();

    boolean isValidNonce(String str);

    boolean isValidPublicKey(String str);
}
