package com.aa.cryptography.viewmodel;

import androidx.lifecycle.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CryptographyViewModel_HiltModules {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract Q5YIo binds(CryptographyViewModel cryptographyViewModel);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class KeyModule {
        private KeyModule() {
        }

        public static String provide() {
            return "com.aa.cryptography.viewmodel.CryptographyViewModel";
        }
    }

    private CryptographyViewModel_HiltModules() {
    }
}
