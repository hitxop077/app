package com.aa.cryptography.viewmodel;

import X9.HicDZW;
import X9.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CryptographyViewModel_HiltModules_KeyModule_ProvideFactory implements N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class InstanceHolder {
        private static final CryptographyViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new CryptographyViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static CryptographyViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static String provide() {
        return (String) HicDZW.ivfTYNl(CryptographyViewModel_HiltModules.KeyModule.provide());
    }

    @Override // p134eb.MY3jR
    public String get() {
        return provide();
    }
}
